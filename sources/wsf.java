// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class wsf {
    public static Context a;
    public static qke b;

    public static qke a(Context context) {
        qke qkeVar;
        rjf.h(context);
        Log.d("wsf", "preferredRenderer: null");
        qke qkeVar2 = b;
        if (qkeVar2 != null) {
            return qkeVar2;
        }
        int i = uc5.e;
        int c = uc5.c(context, 13400000);
        if (c != 0) {
            throw new tc5(c);
        }
        Log.i("wsf", "Making Creator dynamically");
        ClassLoader classLoader = b(context).getClassLoader();
        try {
            rjf.h(classLoader);
            Class<?> loadClass = classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl");
            try {
                try {
                    IBinder iBinder = (IBinder) loadClass.newInstance();
                    if (iBinder == null) {
                        qkeVar = null;
                    } else {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                        qkeVar = queryLocalInterface instanceof qke ? (qke) queryLocalInterface : new qke(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                    }
                    b = qkeVar;
                    try {
                        Context b2 = b(context);
                        b2.getClass();
                        m68 m68Var = new m68(b2.getResources());
                        Parcel R = qkeVar.R();
                        a8e.c(R, m68Var);
                        R.writeInt(12451000);
                        qkeVar.V(R, 6);
                        return b;
                    } catch (RemoteException e) {
                        pod.k(e);
                        return null;
                    }
                } catch (InstantiationException unused) {
                    throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(loadClass.getName()));
                }
            } catch (IllegalAccessException unused2) {
                throw new IllegalStateException("Unable to call the default constructor of ".concat(loadClass.getName()));
            }
        } catch (ClassNotFoundException unused3) {
            qac.g("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
            return null;
        }
    }

    public static Context b(Context context) {
        Context context2;
        Context context3 = a;
        if (context3 != null) {
            return context3;
        }
        context.getApplicationContext();
        try {
            context2 = pz3.c(context, pz3.b, "com.google.android.gms.maps_dynamite").a;
        } catch (Exception e) {
            try {
                if ("com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                    Log.e("wsf", "Failed to load maps module, use pre-Chimera", e);
                    int i = uc5.e;
                    context2 = context.createPackageContext("com.google.android.gms", 3);
                } else {
                    try {
                        Log.d("wsf", "Attempting to load maps_dynamite again.");
                        context2 = pz3.c(context, pz3.b, "com.google.android.gms.maps_dynamite").a;
                    } catch (Exception e2) {
                        Log.e("wsf", "Failed to load maps module, use pre-Chimera", e2);
                        int i2 = uc5.e;
                        context2 = context.createPackageContext("com.google.android.gms", 3);
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
                context2 = null;
            }
        }
        a = context2;
        return context2;
    }
}
