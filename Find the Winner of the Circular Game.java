class Find the Winner of the Circular Game {
    public int findTheWinner(int n, int k) {
      
        int winnerIndex = 0;

       
        for (int i = 2; i <= n; i++) {
            winnerIndex = (winnerIndex + k) % i;
        }

       
        return winnerIndex + 1;
    }
}