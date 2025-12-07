package example.bean;

public class Movie {
	private String title;
	private int length;
	private float rating;

	public Movie() {
		System.out.println("move class instantiated");
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public int getLength() {
		System.out.println("getting length");
		return length;
	}

	public void setLength(int length) {
		System.out.println("setting length");
		this.length = length;
	}

	public float getRating() {
		return rating;
	}

	public void setRating(float rating) {
		this.rating = rating;
	}
	

}
