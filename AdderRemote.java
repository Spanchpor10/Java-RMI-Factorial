import java.rmi.*;
import java.rmi.server.*;
public class AdderRemote extends UnicastRemoteObject implements Adder{
public AdderRemote() throws RemoteException{
super();
}
public int factorial(int x){
int fact=1,i;
for(i=2;i<=x;i++){
fact*=i;
}
return fact;
}
}