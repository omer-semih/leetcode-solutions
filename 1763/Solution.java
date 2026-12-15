class Solution {
    public String longestNiceSubstring(String s) {
		int[] indices = recursiveLNS(s,0,s.length()-1);
		return s.subString(indices[0],indices[1]+1);
    }

	private int[] recursiveLNS(String s, int left, int right) {
		HashSet<Character> hs = createCharSet(s, left, right);

		for(int i=left;i<=right;i++) {
			if(!(hs.contains(s.charAt(i).toLowerCase()) && hs.contains(s.charAt(i).toUpperCase()))) {
				int[] prefix = recursiveLNS(s,left,i-1);
				int[] suffix = recursiveLNS(s,i+1,right);

				if(prefix[1]-prefix[0] >= suffix[1]-suffix[0]) return prefix;
				else return suffix;
			}
			
			return new int[]{left,right};
		}


	}

	private HashSet<Character> createCharSet(String s, int left, int right) {
		HashSet<Character> hs = new HashSet<>();

		for(int i=left;i<=right;i++) {
			hs.add(s.charAt(i));
		}

		return hs;
	}

}