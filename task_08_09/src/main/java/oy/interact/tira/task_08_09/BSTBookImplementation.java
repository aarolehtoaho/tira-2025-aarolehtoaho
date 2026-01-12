package oy.interact.tira.task_08_09;

import oy.interact.tira.factories.BSTFactory;
import oy.interact.tira.util.Pair;
import oy.interact.tira.util.Tree;

public class BSTBookImplementation extends BookBase {
    Tree<String, Integer> words;

    @Override
    protected void createDataStructure() {
        this.words = BSTFactory.createStringIntegerBST();
    }

    @Override
    protected Pair<String, Integer>[] getAllWordCounts() {
        return words.toArray();
    }

    @Override
    public String getImplementationName() {
        return "BST";
    }

    @Override
    protected int getWordCount(String word) {
        Integer count = words.get(word);
        if (count == null) {
            count = 0;
        }
        return count;
    }

    @Override
    protected void insert(String word) {
        Integer count = words.get(word);
        if (count == null) {
            count = 1;
        } else {
            count++;
        }
        words.add(word, count);
    }

    @Override
    protected void resetDataStructure() {
        if (words != null) {
            words.clear();  
        }
        words = null;
    }

    @Override
    protected int uniqueWordCount() {
        return words.size();
    }
    
}
