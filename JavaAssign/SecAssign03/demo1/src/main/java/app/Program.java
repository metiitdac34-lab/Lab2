package app;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import MetTours.LuxuryTax;

public class Program {

    public static void main(String[] args) throws  Throwable {
        String funname = args[0];
        Class<?> c = Class.forName("MetTours." + funname);
        Constructor<?>[] constructors = c.getConstructors();
        Constructor<?> constructor = constructors[0];

        Class<?>[] paramTypes = constructor.getParameterTypes();
        Object[] initArgs = new Object[paramTypes.length];
       
        for(int i =0;i<paramTypes.length;i++){
            if(paramTypes[i] == int.class)
               initArgs[i] = Integer.parseInt(args[i+2]);
            else
              throw new IllegalArgumentException("Unsupported params type0");
        }
        Object travObject = constructor.newInstance(initArgs);

        String methodName = args[1];
        if(methodName.equals("getDaysRentForCommon") || methodName.equals("getDaysRentForSeniors") || methodName.equals("getDaysRentForWomen")){
            Method travMethod = c.getMethod(methodName);
            LuxuryTax lx = travMethod.getAnnotation(LuxuryTax.class);
            double l = lx != null ? lx.tax() : 0.05;
            
            MethodHandle rentHandle = MethodHandles.lookup().unreflect(travMethod).bindTo(travObject);
            double res = (double) rentHandle.invoke();
            double taxamount = res * l;
            System.out.printf("Rent cost of %s for %s = %.2f%n", funname,methodName, res + taxamount);

        }   

    }
}
