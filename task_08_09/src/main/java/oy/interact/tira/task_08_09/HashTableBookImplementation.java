package oy.interact.tira.task_08_09;

import oy.interact.tira.factories.HashTableFactory;
import oy.interact.tira.util.Dictionary;
import oy.interact.tira.util.Pair;

public class HashTableBookImplementation extends BookBase {
    Dictionary<String, Integer> words;

    @Override
    protected void createDataStructure() {
        this.words = HashTableFactory.createHashTable();
    }

    @Override
    protected Pair<String, Integer>[] getAllWordCounts() {
        return words.toArray();
    }

    @Override
    public String getImplementationName() {
        return "Hashtable";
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
        Integer oldCount = words.add(word, 1);
        if (oldCount != null) {
            words.add(word, oldCount + 1);
        }
    }

    @Override
    protected void resetDataStructure() {
        if (words != null) {
            words.clear();
            words = null;
        }
    }

    @Override
    protected int uniqueWordCount() {
        return words.size();
    }
    
}
