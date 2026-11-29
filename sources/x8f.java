// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class x8f {
    public static Context a;
    public static i1e b;

    public static i1e a(Context context) {
        i1e i1eVar;
        hze.h(context);
        Log.d("x8f", "preferredRenderer: null");
        i1e i1eVar2 = b;
        if (i1eVar2 != null) {
            return i1eVar2;
        }
        int i = u25.e;
        int c = u25.c(context, 13400000);
        if (c != 0) {
            throw new t25(c);
        }
        Log.i("x8f", "Making Creator dynamically");
        ClassLoader classLoader = b(context).getClassLoader();
        try {
            hze.h(classLoader);
            Class<?> loadClass = classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl");
            try {
                try {
                    IBinder iBinder = (IBinder) loadClass.newInstance();
                    if (iBinder == null) {
                        i1eVar = null;
                    } else {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                        i1eVar = queryLocalInterface instanceof i1e ? (i1e) queryLocalInterface : new i1e(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                    }
                    b = i1eVar;
                    try {
                        Context b2 = b(context);
                        b2.getClass();
                        gt7 gt7Var = new gt7(b2.getResources());
                        Parcel R = i1eVar.R();
                        sod.c(R, gt7Var);
                        R.writeInt(12451000);
                        i1eVar.V(R, 6);
                        return b;
                    } catch (RemoteException e) {
                        w3d.k(e);
                        return null;
                    }
                } catch (InstantiationException unused) {
                    throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(loadClass.getName()));
                }
            } catch (IllegalAccessException unused2) {
                throw new IllegalStateException("Unable to call the default constructor of ".concat(loadClass.getName()));
            }
        } catch (ClassNotFoundException unused3) {
            okb.g("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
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
            context2 = eu3.c(context, eu3.b, "com.google.android.gms.maps_dynamite").a;
        } catch (Exception e) {
            try {
                if ("com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                    Log.e("x8f", "Failed to load maps module, use pre-Chimera", e);
                    int i = u25.e;
                    context2 = context.createPackageContext("com.google.android.gms", 3);
                } else {
                    try {
                        Log.d("x8f", "Attempting to load maps_dynamite again.");
                        context2 = eu3.c(context, eu3.b, "com.google.android.gms.maps_dynamite").a;
                    } catch (Exception e2) {
                        Log.e("x8f", "Failed to load maps module, use pre-Chimera", e2);
                        int i2 = u25.e;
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
