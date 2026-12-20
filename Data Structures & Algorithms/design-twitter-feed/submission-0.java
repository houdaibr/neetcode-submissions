class Twitter {
    int timestamp;
    class Tweet{
        int tweetId;
          int timestamp;
        Tweet next;
        Tweet(int tweetId, int timestamp){
            this.tweetId=tweetId;
            this.timestamp=timestamp;
            this.next=null;
        } 
    }
    Map<Integer,Set<Integer>> followes;
     Map<Integer,Tweet> tweets;
    PriorityQueue<Tweet>  max;

    public Twitter() {
        followes= new HashMap<>();
        tweets=new HashMap<>();

        
    }
    
    public void postTweet(int userId, int tweetId) {
        Tweet t= new Tweet(tweetId,timestamp);
            timestamp++;
                        Tweet old= tweets.get(userId);

        if(old!=null){
            
               t.next=old;
        }
        
          tweets.put(userId,t);

        
    }
    
    public List<Integer> getNewsFeed(int userId) {
        PriorityQueue<Tweet> max =
        new PriorityQueue<>((a, b) ->
            Integer.compare(b.timestamp, a.timestamp));
            Tweet ownTweets= tweets.get(userId);
            if(ownTweets!=null){
                max.offer(ownTweets);
            }
            List<Tweet> followingTweets = new ArrayList<>();
            Set<Integer> following= followes.get(userId);
            if(following!=null){
                 for(int id:following){
                Tweet t = tweets.get(id);
                     if(t!=null){
                 max.offer(t);
            }
            }
            }
           
     
        List<Integer> res= new ArrayList<>();
        
            while(!max.isEmpty() && res.size()<10){
                Tweet t= max.poll();
                res.add(t.tweetId);
                  // Add the next older tweet from the same user
        if (t.next != null) {
            max.offer(t.next);
        }
            
        }
        return res;



        
        
    }
    
    public void follow(int followerId, int followeeId) {
        if(followerId!=followeeId){
            
            followes.computeIfAbsent(followerId,k-> new HashSet<>()).add(followeeId);
            
           
            
        }


        
    }
    
    public void unfollow(int followerId, int followeeId) {
          if(followerId!=followeeId){
            
                      Set<Integer> followers=followes.get(followerId);
                      if(followers!=null){

            followers.remove(followeeId);
                      }
        }
        
    }
}

