package com.kmbeast.utils;

import java.util.*;

/**
 * Trie算法树替换敏感词实现类 - 带失败指针的AC自动机（性能更好）
 * Trie树（前缀树）是一种高效的数据结构，其核心优势在于能够共享敏感词的公共前缀，减少不必要的重复匹配。
 * 数学表达 ：
 * 设：S = {w₁, w₂, ..., wₙ} 为敏感词集合，T = t₁t₂...tₘ 为待检测文本，δ: Trie节点转移函数，F ⊆ Q 为接受状态（敏感词结束节点）
 * 匹配过程可表示为：
 * 对于文本T中的每个位置i，检查是否存在j使得：δ*(root, tᵢ...tⱼ) ∈ F，其中δ*表示状态转移的闭包。
 */
public class AhoCorasickFilter {

    // 敏感词典

    public final static List<String> sensitiveWords = Arrays.asList(
            // 违法犯罪类
            "暴力", "毒品", "贩毒", "吸毒", "走私", "黑市", "洗钱", "诈骗", "传销", "赌博",
            "赌场", "地下钱庄", "非法集资", "杀人", "抢劫", "绑架", "爆炸物", "炸弹",
            // 色情低俗类
            "色情", "黄色", "裸体", "援交", "嫖娼", "卖淫", "一夜情", "约炮", "性交",
            "做爱", "情色", "成人用品", "激情",
            // 侮辱谩骂类
            "傻逼", "傻X", "妈的", "操你", "草泥马", "滚蛋", "混蛋", "狗东西", "贱人",
            "废物", "垃圾人", "白痴", "脑残", "智障", "去死", "死全家", "畜生", "禽兽",
            "婊子", "臭婊", "王八蛋",
            // 欺诈骚扰类
            "免费领取", "内部消息", "稳赚不赔", "秒变富翁", "低价出售证件", "私房钱",
            "刷单返利", "兼职刷单", "高额回报", "快速致富",
            // 违禁交易类
            "发票", "枪支", "弹药", "管制刀具", "仿真枪", "假币", "假证", "办证",
            "代开发票", "高仿", "山寨证书"
    );

    private final AcNode root = new AcNode();

    private static class AcNode {
        Map<Character, AcNode> children = new HashMap<>();
        AcNode fail;
        boolean isEnd;
        int length; // 敏感词长度
    }

    public void addWord(String word) {
        AcNode node = root;
        for (char c : word.toCharArray()) {
            node.children.putIfAbsent(c, new AcNode());
            node = node.children.get(c);
        }
        node.isEnd = true;
        node.length = word.length();
    }

    public void buildFailurePointer() {
        Queue<AcNode> queue = new LinkedList<>();
        root.fail = null;
        queue.offer(root);

        while (!queue.isEmpty()) {
            AcNode p = queue.poll();
            for (Map.Entry<Character, AcNode> entry : p.children.entrySet()) {
                char c = entry.getKey();
                AcNode pc = entry.getValue();

                if (p == root) {
                    pc.fail = root;
                } else {
                    AcNode q = p.fail;
                    while (q != null) {
                        if (q.children.containsKey(c)) {
                            pc.fail = q.children.get(c);
                            break;
                        }
                        q = q.fail;
                    }
                    if (q == null) {
                        pc.fail = root;
                    }
                }
                queue.offer(pc);
            }
        }
    }

    public String filter(String text) {
        char[] chars = text.toCharArray();
        AcNode p = root;

        for (int i = 0; i < chars.length; i++) {
            char c = chars[i];
            while (p != root && !p.children.containsKey(c)) {
                p = p.fail;
            }
            if (p.children.containsKey(c)) {
                p = p.children.get(c);
            }
            if (p.isEnd) {
                // 替换敏感词
                int start = i - p.length + 1;
                Arrays.fill(chars, start, i + 1, '*');
                p = root; // 重置到根节点
            }
        }
        return new String(chars);
    }

}
