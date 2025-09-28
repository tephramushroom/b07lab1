public class Driver { 
	public static void main(String [] args) throws Exception{ 
//		Polynomial p = new Polynomial(); 
//		System.out.println(p.evaluate(3)); 
//		double [] c1 = {6,0,0,5}; 
//		Polynomial p1 = new Polynomial(c1); 
//		double [] c2 = {0,-2,0,0,-9}; 
//		Polynomial p2 = new Polynomial(c2); 
//		Polynomial s = p1.add(p2); 
//		System.out.println("s(0.1) = " + s.evaluate(0.1)); 
//		if(s.hasRoot(1)) 
//			System.out.println("1 is a root of s"); 
//		else
//			System.out.println("1 is not a root of s");
		
		
		//save to file
        double[] rep1 = {6, -2, 5};   // 6-2x+5x^3
        int[]    deg1 = {0, 1, 3};
        Polynomial p = new Polynomial(rep1, deg1);
        System.out.println("p from arrays:   saved-format =");
        p.saveToFile("C:\\Users\\mushroom\\Desktop\\p_out.txt"); 

        //construct from string
        Polynomial q = new Polynomial(new File("C:\\Users\\mushroom\\Desktop\\123.txt"));
        q.saveToFile("C:\\Users\\mushroom\\Desktop\\q_out.txt");

        //addition
        Polynomial sum = p.add(q);
        System.out.println("p + q  = (saved as sum_out.txt)");
        sum.saveToFile("C:\\Users\\mushroom\\Desktop\\sum_out.txt");

        //multiplication
        Polynomial prod = p.multiply(q);
        prod.saveToFile("C:\\Users\\mushroom\\Desktop\\prod_out.txt");

        //evaluation
        double x = 2.0;
        System.out.println("p(" + x + ") = " + p.evaluate(x));
        System.out.println("q(" + x + ") = " + q.evaluate(x));

        //hasRoot
        System.out.println("p.hasRoot(0) = " + p.hasRoot(0));
        System.out.println("(x-1)^2.hasRoot(1): "
                + new Polynomial(new double[]{1,-2,1}, new int[]{0,1,2}).hasRoot(1));	
	} 
} 
