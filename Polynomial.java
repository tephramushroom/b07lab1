import java.io.*;

public class Polynomial {
	double[] rep;
	int[] deg;
	
	public Polynomial() {
		rep = new double[0];
		deg = new int[0];
	}
	
	public Polynomial(File f) throws Exception{
		BufferedReader reader = new BufferedReader(new FileReader(f));
		String t = reader.readLine();
		reader.close();
		if(t==null||t.isEmpty()) {
			this.rep = new double[0];
			this.deg = new int[0];
        	return;
        }
		String text;
		if(t.charAt(0) == '-') text="-"+ t.substring(1).replace("-","+-");
		else text=t.replace("-", "+-");
		String[] parts = text.split("\\+");
		int[] deg2 = new int[parts.length];
		double[] rep2 = new double[parts.length];
		int index = 0;
		
		for(String part: parts) {
			String[] parts2 = part.split("x");
			if(parts2.length==1) {
				deg2[index]=0;
				rep2[index]=Double.parseDouble(parts2[0]);
			}
			else {
				if(parts2[1].isEmpty()) deg2[index] = 1;
				else deg2[index]=Integer.parseInt(parts2[1]);
				
				if(parts2[0].isEmpty()) rep2[index] = 1;
				else if(parts2[0].equals("-")) rep2[index] = -1;
				else rep2[index]=Double.parseDouble(parts2[0]);
			}
			index++;
		}
		this.rep = rep2;
		this.deg = deg2;
	}
	
	public Polynomial(double[] inp1, int[] inp2) {
		rep = new double[inp1.length];
		for(int i = 0; i<inp1.length; i++) {
			rep[i] = inp1[i];
		}
		deg = new int[inp2.length];
		for(int i = 0; i<inp2.length; i++) {
			deg[i] = inp2[i];
		}
	}
	
	public Polynomial add(Polynomial another) {
		int i=0,j=0;
		int l = rep.length+another.rep.length;
		double[] temprep = new double[l];
		int[] tempdeg = new int[l];
		int index=0;
		
		while(i<rep.length && j<another.rep.length) {
			if(deg[i]<another.deg[j]) {
				tempdeg[index]=deg[i];
				temprep[index]=rep[i];
				index++;
				i++;
			}
			else if(deg[i]>another.deg[j]) {
				tempdeg[index]=another.deg[j];
				temprep[index]=another.rep[j];
				index++;
				j++;
			}
			else {
				if(rep[i]+another.rep[j]!=0) {
					tempdeg[index]=deg[i];
					temprep[index]=rep[i]+another.rep[j];
					index++;
				}
				i++;
				j++;
			}
		}
		
		while(i<rep.length) {
			tempdeg[index]=deg[i];
			temprep[index]=rep[i];
			index++;
			i++;
		}
		while(j<another.rep.length) {
			tempdeg[index]=another.deg[j];
			temprep[index]=another.rep[j];
			index++;
			j++;
		}
		
		int[] resdeg = new int[index];
		double[] resrep = new double[index];
		for(int k=0;k<index;k++) {
			resdeg[k] = tempdeg[k];
			resrep[k] = temprep[k];
		}
		
		Polynomial res = new Polynomial(resrep,resdeg);
		return res;
	}
	
	public double evaluate(double x) {
		double res = 0;
		for(int i = 0; i<rep.length; i++) {
			res += rep[i]*Math.pow(x, deg[i]);
		}
		return res;
	}
	
	public boolean hasRoot(double r) {
		double res = evaluate(r);
		return (res==0);
	}
	
	private Polynomial multihelper(int index, Polynomial another) {
		int l = another.rep.length;
		int[] resdeg = new int[l];
		double[] resrep = new double[l];
		for(int i = 0; i<l;i++) {
			resdeg[i] = this.deg[index]+another.deg[i];
			resrep[i] = this.rep[index]*another.rep[i];
		}
		return new Polynomial(resrep,resdeg);
	}
	
	public Polynomial multiply(Polynomial another) {
		Polynomial res = new Polynomial();
		if(rep.length==0||another.rep.length==0) {
			return res;
		}
		for(int i=0;i<rep.length;i++) {
			Polynomial partial = this.multihelper(i, another);
			res = res.add(partial);
		}
		return res;
	}
	
	public void saveToFile(String s) throws FileNotFoundException{
		PrintStream output = new PrintStream(s);
		String res = "";
		for(int i=0;i<rep.length;i++) {
			if(i>0 && rep[i]>0) res += "+";//symbol
			
			if(deg[i]==0) res+=rep[i];
			
			else {
				if(rep[i]!=1 && rep[i]!=-1) res+=rep[i];
				if(rep[i]==-1) res+="-";//coefficient
			
				res+="x";
			
				if(deg[i]!=1) res+=deg[i];//degree
			}
		}
		output.print(res);
		output.close();
	}
}