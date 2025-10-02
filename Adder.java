import java.rmi.*;
public interface Adder extends Remote{
public int factorial(int x) throws RemoteException;
}