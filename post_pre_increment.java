class post_pre_increment{
	public static void main(String args[]){
		int a,b,c,d,e,f;
		a=10;b=20;
		c= a++ + b++;
		d= ++a + ++b;
		e= a++ + ++b;
		f= ++a + b++;
		
		System.out.println(a + " "+ a++ + " " + ++a );
		System.out.println(b);
		System.out.println(c);
		System.out.println(d);
		System.out.println(e);
		System.out.println(f);
}
}