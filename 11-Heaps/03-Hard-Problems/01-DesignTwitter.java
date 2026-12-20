/**
 * Problem: Design a simplified Twitter supporting postTweet, getNewsFeed, follow, and unfollow
 * Difficulty: Medium
 * Pattern: K-Way Merge Max-Heap
 * Approach: Store per-user tweet list with monotonic timestamp; merge followees' latest tweets with a max-heap.
 * TC: O(K log K) for getNewsFeed (top 10), O(1) others
 * SC: O(U + T)
 */

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

class DesignTwitter {

    static class Tweet {
        int id, time;
        Tweet next;
        Tweet(int id, int time, Tweet next) { this.id = id; this.time = time; this.next = next; }
    }

    private int clock = 0;
    private final Map<Integer, Tweet> tweets = new HashMap<>();
    private final Map<Integer, Set<Integer>> following = new HashMap<>();

    void postTweet(int userId, int tweetId) {
        tweets.put(userId, new Tweet(tweetId, ++clock, tweets.get(userId)));
    }

    void follow(int followerId, int followeeId) {
        if (followerId == followeeId) return;
        following.computeIfAbsent(followerId, k -> new HashSet<>()).add(followeeId);
    }

    void unfollow(int followerId, int followeeId) {
        Set<Integer> set = following.get(followerId);
        if (set != null) set.remove(followeeId);
    }

    // Optimal: merge k latest tweet chains returning up to 10 most recent ids
    List<Integer> getNewsFeed(int userId) {
        PriorityQueue<Tweet> pq = new PriorityQueue<>((a, b) -> b.time - a.time);
        if (tweets.get(userId) != null) pq.offer(tweets.get(userId));
        Set<Integer> followees = following.get(userId);
        if (followees != null) {
            for (int f : followees) {
                if (tweets.get(f) != null) pq.offer(tweets.get(f));
            }
        }
        List<Integer> feed = new ArrayList<>();
        while (!pq.isEmpty() && feed.size() < 10) {
            Tweet t = pq.poll();
            feed.add(t.id);
            if (t.next != null) pq.offer(t.next);
        }
        return feed;
    }

    public static void main(String[] args) {
        DesignTwitter tw = new DesignTwitter();
        tw.postTweet(1, 5);
        System.out.println(tw.getNewsFeed(1));
        tw.follow(1, 2);
        tw.postTweet(2, 6);
        System.out.println(tw.getNewsFeed(1));
        tw.unfollow(1, 2);
        System.out.println(tw.getNewsFeed(1));
    }
}
