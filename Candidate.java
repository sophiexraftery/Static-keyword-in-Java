public class Candidate
{
	private String name;
	private String party;
	private int votes;

	private static int totalVotes = 0;

	public Candidate(String name, String party, int votes)
	{
		this.name = name;
		this.party = party;
		this.votes = votes;

		totalVotes += votes;
	}

	public void addVotes(int extraVotes)
	{
		votes += extraVotes;
		totalVotes += extraVotes;
	}

	public int getVotes()
	{
		return votes;
	}

	public String getName()
	{
		return name;
	}

	public static int getTotalVotes()
	{
		return totalVotes;
	}

	public String toString()
	{
		return "CANDIDATE DETAILS:\n" +
		       "Name: " + name + "\n" +
		       "Party: " + party + "\n" +
		       "Votes: " + votes + "\n";
	}
}