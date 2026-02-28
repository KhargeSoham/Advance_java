package advancejava;

public class throwdemo {

	public static void main(String[] args) {
		String s = null;
		try {
			System.out.println(s.length());
			NullPointerException e = new NullPointerException();
			throw e;
		}
		catch(NullPointerException e) {
			e.printStackTrace();
		}
	}

}
