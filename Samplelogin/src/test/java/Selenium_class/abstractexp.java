package Selenium_class;

abstract class abstractexp {
	abstract void demo1();
	static class Abstractexp2 extends abstractexp{
		void demo1(){
			String name;
			name="selva";
			System.out.println("name:"+name);
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Abstractexp2 ob = new Abstractexp2();
		ob.demo1();
	}

}
