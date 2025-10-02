import java.rmi.*;

public class MyClient{
public static void main(String args[]){
try{
Adder stub=(Adder)Naming.lookup("rmi://localhost:5000/example");
System.out.println(stub.factorial(5));
}catch(Exception e){
System.out.println(e);
}
}
}
