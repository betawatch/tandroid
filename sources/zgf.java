// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class zgf {
    public static Context a;
    public static b9e b;

    public static b9e a(Context context) {
        b9e b9eVar;
        l7f.h(context);
        Log.d("zgf", "preferredRenderer: null");
        b9e b9eVar2 = b;
        if (b9eVar2 != null) {
            return b9eVar2;
        }
        int i = y65.e;
        int c = y65.c(context, 13400000);
        if (c != 0) {
            throw new x65(c);
        }
        Log.i("zgf", "Making Creator dynamically");
        ClassLoader classLoader = b(context).getClassLoader();
        try {
            l7f.h(classLoader);
            Class<?> loadClass = classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl");
            try {
                try {
                    IBinder iBinder = (IBinder) loadClass.newInstance();
                    if (iBinder == null) {
                        b9eVar = null;
                    } else {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                        b9eVar = queryLocalInterface instanceof b9e ? (b9e) queryLocalInterface : new b9e(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                    }
                    b = b9eVar;
                    try {
                        Context b2 = b(context);
                        b2.getClass();
                        iz7 iz7Var = new iz7(b2.getResources());
                        Parcel R = b9eVar.R();
                        lwd.c(R, iz7Var);
                        R.writeInt(12451000);
                        b9eVar.V(R, 6);
                        return b;
                    } catch (RemoteException e) {
                        zad.g(e);
                        return null;
                    }
                } catch (InstantiationException unused) {
                    throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(loadClass.getName()));
                }
            } catch (IllegalAccessException unused2) {
                throw new IllegalStateException("Unable to call the default constructor of ".concat(loadClass.getName()));
            }
        } catch (ClassNotFoundException unused3) {
            trb.b("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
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
            context2 = wv3.c(context, wv3.b, "com.google.android.gms.maps_dynamite").a;
        } catch (Exception e) {
            try {
                if ("com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                    Log.e("zgf", "Failed to load maps module, use pre-Chimera", e);
                    int i = y65.e;
                    context2 = context.createPackageContext("com.google.android.gms", 3);
                } else {
                    try {
                        Log.d("zgf", "Attempting to load maps_dynamite again.");
                        context2 = wv3.c(context, wv3.b, "com.google.android.gms.maps_dynamite").a;
                    } catch (Exception e2) {
                        Log.e("zgf", "Failed to load maps module, use pre-Chimera", e2);
                        int i2 = y65.e;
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
