// default package

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class vji {
    public static Context a;
    public static o6h b;

    public static o6h a(Context context) {
        o6h o6hVar;
        c7i.h(context);
        Log.d("vji", "preferredRenderer: null");
        o6h o6hVar2 = b;
        if (o6hVar2 != null) {
            return o6hVar2;
        }
        int i = y35.e;
        int c = y35.c(context, 13400000);
        if (c != 0) {
            throw new x35(c);
        }
        Log.i("vji", "Making Creator dynamically");
        ClassLoader classLoader = b(context).getClassLoader();
        try {
            c7i.h(classLoader);
            Class<?> loadClass = classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl");
            try {
                try {
                    IBinder iBinder = (IBinder) loadClass.newInstance();
                    if (iBinder == null) {
                        o6hVar = null;
                    } else {
                        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                        o6hVar = queryLocalInterface instanceof o6h ? (o6h) queryLocalInterface : new o6h(iBinder, "com.google.android.gms.maps.internal.ICreator", (byte) 6);
                    }
                    b = o6hVar;
                    try {
                        Context b2 = b(context);
                        b2.getClass();
                        xt7 xt7Var = new xt7(b2.getResources());
                        Parcel R = o6hVar.R();
                        aug.c(R, xt7Var);
                        R.writeInt(12451000);
                        o6hVar.V(R, 6);
                        return b;
                    } catch (RemoteException e) {
                        tag.k(e);
                        return null;
                    }
                } catch (InstantiationException unused) {
                    throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(loadClass.getName()));
                }
            } catch (IllegalAccessException unused2) {
                throw new IllegalStateException("Unable to call the default constructor of ".concat(loadClass.getName()));
            }
        } catch (ClassNotFoundException unused3) {
            fce.b("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl");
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
            context2 = lt3.c(context, lt3.b, "com.google.android.gms.maps_dynamite").a;
        } catch (Exception e) {
            try {
                if ("com.google.android.gms.maps_dynamite".equals("com.google.android.gms.maps_dynamite")) {
                    Log.e("vji", "Failed to load maps module, use pre-Chimera", e);
                    int i = y35.e;
                    context2 = context.createPackageContext("com.google.android.gms", 3);
                } else {
                    try {
                        Log.d("vji", "Attempting to load maps_dynamite again.");
                        context2 = lt3.c(context, lt3.b, "com.google.android.gms.maps_dynamite").a;
                    } catch (Exception e2) {
                        Log.e("vji", "Failed to load maps module, use pre-Chimera", e2);
                        int i2 = y35.e;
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
