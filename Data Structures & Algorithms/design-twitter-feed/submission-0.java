class Twitter {

    class Tweet {
        int tweetid;
        int timestamp;
        Tweet(int tweetid, int timestamp){
            this.tweetid = tweetid;
            this.timestamp = timestamp;
        }
    }

    class TweetNode {
        int userId;
        int index;
        Tweet tweet;
        TweetNode(int userId, int index, Tweet tweet){
            this.userId = userId;
            this.index = index;
            this.tweet = tweet;
        }
    }

    int timestamp;
    Map<Integer, List<Tweet>> usertweets;
    Map<Integer, Set<Integer>> followers;

    public Twitter() {
        timestamp = 0;
        usertweets = new HashMap<>();
        followers = new HashMap<>();
    }
    
    public void postTweet(int userId, int tweetId) {
        usertweets.computeIfAbsent(userId, k->new ArrayList<>()).add(new Tweet(tweetId, timestamp++));
    }
    
    public List<Integer> getNewsFeed(int userId) {
        //Add current user and their followers
        Set<Integer> users = new HashSet<>();
        users.add(userId);
        users.addAll(followers.getOrDefault(userId, new HashSet<>()));

        //for each of the user from above set, get their latest tweet and put in Max heap so that they are sorted
        PriorityQueue<TweetNode> q = new PriorityQueue<>(
            (a,b) -> Integer.compare(b.tweet.timestamp, a.tweet.timestamp)
        );

        for(int user:users){
            if(usertweets.containsKey(user)){
                List<Tweet> tweets = usertweets.get(user);
                if(!tweets.isEmpty()){
                    int index = tweets.size()-1;
                    q.offer(new TweetNode(user, index, tweets.get(index)));
                }
            }
        }

        //Iterate through max heap and for each tweet retrieved get their previous index tweet and populate max heap until result size is 10
        List<Integer> result = new ArrayList<>();
        while(!q.isEmpty() && result.size() < 10){
            TweetNode node = q.poll();
            result.add(node.tweet.tweetid);
            int newIndex = node.index-1;
            if(newIndex >= 0){
                Tweet tweet = usertweets.get(node.userId).get(newIndex);
                q.offer(new TweetNode(node.userId, newIndex, tweet));
            }
        }
        return result;
    }
    
    public void follow(int followerId, int followeeId) {
        followers.computeIfAbsent(followerId, k->new HashSet<>()).add(followeeId);
    }
    
    public void unfollow(int followerId, int followeeId) {
        followers.getOrDefault(followerId, new HashSet<>()).remove(followeeId);
    }
}
