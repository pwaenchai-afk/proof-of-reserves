package com.upex.model;

import org.junit.Test;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.Map;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class TreeNodeTest {
    @Test
    public void validatesMatchingBalances() {
        TreeNode generated = node("BTC", "1.0", "ETH", "2.5");
        TreeNode published = node("BTC", "1.000", "ETH", "2.50");

        assertTrue(generated.validateEqualsBalances(published));
    }

    @Test
    public void rejectsMissingCoinInPublishedRoot() {
        TreeNode generated = node("BTC", "1.0", "ETH", "2.5");
        TreeNode published = node("BTC", "1.0");

        assertFalse(generated.validateEqualsBalances(published));
    }

    @Test
    public void rejectsExtraCoinInPublishedRoot() {
        TreeNode generated = node("BTC", "1.0");
        TreeNode published = node("BTC", "1.0", "ETH", "2.5");

        assertFalse(generated.validateEqualsBalances(published));
    }

    @Test
    public void rejectsNullAndDifferentBalances() {
        TreeNode generated = node("BTC", "1.0");

        assertFalse(generated.validateEqualsBalances(null));
        assertFalse(generated.validateEqualsBalances(node("BTC", "1.1")));
    }

    private static TreeNode node(String... coinAndAmountPairs) {
        Map<String, BigDecimal> balances = new LinkedHashMap<>();
        for (int i = 0; i < coinAndAmountPairs.length; i += 2) {
            balances.put(coinAndAmountPairs[i], new BigDecimal(coinAndAmountPairs[i + 1]));
        }

        TreeNode node = new TreeNode();
        node.setBalances(balances);
        return node;
    }
}
