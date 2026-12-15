// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class xgf {
    public static Context a;
    public static z8e b;

    public static z8e a(Context context) {
        z8e z8eVar;
        j7f.h(context);
        Log.d("xgf", "preferredRenderer: null");
        z8e z8eVar2 = b;
        if (z8eVar2 != null) {
            return z8eVar2;
        }
        int i = x65.e;
        int c = x65.c(context, 13400000);
        if (c != 0) {
            throw new w65(c);
        }
        Log.i("xgf", "Making Creator dynamically");
        ClassLoader classLoader = b(context).getClassLoader();
        try {
            j7f.h(classLoader);
            Class<?> loadClass = classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl");
            try {
                try {
                    IBinder iBinder = (IBinder) loadClass.newInstance();
                    if (iBinder == null) {
                        z8eVar = null;
                    } else {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                        z8eVar = queryLocalInterface instanceof z8e ? (z8e) queryLocalInterface : new z8e(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                    }
                    b = z8eVar;
                    try {
                        Context b2 = b(context);
                        b2.getClass();
                        hz7 hz7Var = new hz7(b2.getResources());
                        Parcel R = z8eVar.R();
                        jwd.c(R, hz7Var);
                        R.writeInt(12451000);
                        z8eVar.V(R, 6);
                        return b;
                    } catch (RemoteException e) {
                        xad.g(e);
                        return null;
                    }
                } catch (InstantiationException unused) {
                    throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(loadClass.getName()));
                }
            } catch (IllegalAccessException unused2) {
                throw new IllegalStateException("Unable to call the default constructor of ".concat(loadClass.getName()));
            }
        } catch (ClassNotFoundException unused3) {
            prb.b("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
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
            context2 = vv3.c(context, vv3.b, "com.google.android.gms.maps_dynamite").a;
        } catch (Exception e) {
            try {
                if ("com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                    Log.e("xgf", "Failed to load maps module, use pre-Chimera", e);
                    int i = x65.e;
                    context2 = context.createPackageContext("com.google.android.gms", 3);
                } else {
                    try {
                        Log.d("xgf", "Attempting to load maps_dynamite again.");
                        context2 = vv3.c(context, vv3.b, "com.google.android.gms.maps_dynamite").a;
                    } catch (Exception e2) {
                        Log.e("xgf", "Failed to load maps module, use pre-Chimera", e2);
                        int i2 = x65.e;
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
