package library;

public class Book {
	
	private String title;
	public String author;
	String inventoryNumber;
	protected String shelf;
	private boolean borrowed;
	private static int createdCount = 0;

	public Book(String title, String author) {
		this(title, author, "Без номера");
	}

	Book(String title, String author, String inventoryNumber) {
		this.title = title;
		this.author = author;
		this.inventoryNumber = inventoryNumber;
		this.shelf = "Не назначена";
		this.borrowed = false;

		createdCount++;
	}

	protected Book(String title) {
		this(title, "Неизвестен");	
	}

	private Book() {
		this("Демонстрирующая книга");
	}


	private boolean canBorrow() {
		return !borrowed;
	}

	public boolean borrow() {
		if (!canBorrow()) {
			return false;
		}

		borrowed = true;
		return true;
	}

	public boolean giveBack() {
		if (!borrowed) {
			return false;
		}

		borrowed = false;
		return true;
	}

	public String giveTitle() {
		return title;
	}

	public void printInfo() {
		System.out.println(giveTitle());
		System.out.println(author);
		System.out.println(inventoryNumber);
		System.out.println(shelf);
		System.out.println(borrowed ? "Выдана" : "Свободна");
	}

	void assignInventoryNumber(String number) {
		this.inventoryNumber = number;
	}

	protected void moveToShelf(String shelf) {
		this.shelf = shelf;
	}

	public static int getCreatedCount() {
		return createdCount;
	}

	public static Book createDemo() {
		return new Book();
	}

}