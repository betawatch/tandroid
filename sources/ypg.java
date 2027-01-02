// default package

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ypg extends tcg implements IInterface {
    public static final dg6 i = new dg6("MediaRouterProxy", null);
    public final sx6 b;
    public final he1 c;
    public final HashMap d;
    public final grg e;
    public final boolean f;

    public ypg(Context context, sx6 sx6Var, he1 he1Var, mb4 mb4Var) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", (byte) 4);
        this.d = new HashMap();
        this.b = sx6Var;
        this.c = he1Var;
        int i2 = Build.VERSION.SDK_INT;
        boolean z = false;
        dg6 dg6Var = i;
        if (i2 <= 32) {
            Log.i(dg6Var.a, dg6Var.d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]));
            return;
        }
        dg6Var.b("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.e = new grg(he1Var);
        Intent intent = new Intent(context, (Class<?>) v17.class);
        intent.setPackage(context.getPackageName());
        boolean isEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f = !isEmpty;
        if (!isEmpty) {
            kii.a(mei.e0);
        }
        mb4Var.m(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).addOnCompleteListener(new ubg(this, he1Var, z, (byte) 8));
    }

    public final void T(yy6 yy6Var) {
        this.b.getClass();
        sx6.b();
        x25 c = sx6.c();
        c.D = yy6Var;
        qg2 qg2Var = yy6Var != null ? new qg2(c, yy6Var) : null;
        qg2 qg2Var2 = c.C;
        if (qg2Var2 != null) {
            qg2Var2.i();
        }
        c.C = qg2Var;
        if (qg2Var != null) {
            c.l();
        }
    }

    public final void U(kx6 kx6Var, int i2) {
        Set set = (Set) this.d.get(kx6Var);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                this.b.a(kx6Var, (lx6) it.next(), i2);
            }
        }
    }

    public final void V(kx6 kx6Var) {
        Set set = (Set) this.d.get(kx6Var);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                this.b.h((lx6) it.next());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // tcg
    public final boolean d(int i2, Parcel parcel, Parcel parcel2) {
        xlg xlgVar = null;
        Bundle bundle = null;
        HashMap hashMap = this.d;
        int i3 = 0;
        sx6 sx6Var = this.b;
        switch (i2) {
            case 1:
                Bundle bundle2 = (Bundle) rtg.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    xlgVar = queryLocalInterface instanceof xlg ? (xlg) queryLocalInterface : new xlg(readStrongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", (byte) 3);
                }
                rtg.b(parcel);
                kx6 b = kx6.b(bundle2);
                if (b != null) {
                    if (!hashMap.containsKey(b)) {
                        hashMap.put(b, new HashSet());
                    }
                    ((Set) hashMap.get(b)).add(new cng(xlgVar));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                Bundle bundle3 = (Bundle) rtg.a(parcel, Bundle.CREATOR);
                int readInt = parcel.readInt();
                rtg.b(parcel);
                kx6 b2 = kx6.b(bundle3);
                if (b2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        U(b2, readInt);
                    } else {
                        new v99(Looper.getMainLooper(), (byte) 3).post(new xr((Object) this, (Object) b2, readInt, (byte) 6));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                Bundle bundle4 = (Bundle) rtg.a(parcel, Bundle.CREATOR);
                rtg.b(parcel);
                kx6 b3 = kx6.b(bundle4);
                if (b3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        V(b3);
                    } else {
                        new v99(Looper.getMainLooper(), (byte) 3).post(new azg(this, b3, (byte) 17));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                Bundle bundle5 = (Bundle) rtg.a(parcel, Bundle.CREATOR);
                int readInt2 = parcel.readInt();
                rtg.b(parcel);
                kx6 b4 = kx6.b(bundle5);
                if (b4 != null) {
                    sx6Var.getClass();
                    sx6.b();
                    x25 c = sx6.c();
                    ArrayList arrayList = c.j;
                    if (!b4.d()) {
                        if ((readInt2 & 2) != 0 || !c.p) {
                            ux6 ux6Var = c.u;
                            Object[] objArr = ux6Var != null && ux6Var.c && c.f();
                            int size = arrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                qx6 qx6Var = (qx6) arrayList.get(i4);
                                if (((readInt2 & 1) != 0 && qx6Var.d()) || ((objArr != false && !qx6Var.d() && qx6Var.c() != c.r) || !qx6Var.h(b4))) {
                                }
                            }
                        }
                        i3 = 1;
                    }
                }
                parcel2.writeNoException();
                parcel2.writeInt(i3);
                return true;
            case 5:
                String readString = parcel.readString();
                rtg.b(parcel);
                dg6 dg6Var = i;
                dg6Var.b("select route with routeId = %s", readString);
                sx6Var.getClass();
                sx6.b();
                ArrayList arrayList2 = sx6.c().j;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        qx6 qx6Var2 = (qx6) obj;
                        if (qx6Var2.c.equals(readString)) {
                            dg6Var.b("media route is found and selected", new Object[0]);
                            sx6.b();
                            sx6.c().i(qx6Var2, 3);
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                sx6Var.getClass();
                sx6.b();
                qx6 qx6Var3 = sx6.c().v;
                if (qx6Var3 == null) {
                    fce.b("There is no default route.  The media router has not yet been fully initialized.");
                    return false;
                }
                sx6.b();
                sx6.c().i(qx6Var3, 3);
                parcel2.writeNoException();
                return true;
            case 7:
                sx6Var.getClass();
                sx6.b();
                qx6 qx6Var4 = sx6.c().v;
                if (qx6Var4 == null) {
                    fce.b("There is no default route.  The media router has not yet been fully initialized.");
                    return false;
                }
                boolean equals = sx6.f().c.equals(qx6Var4.c);
                parcel2.writeNoException();
                int i6 = rtg.a;
                parcel2.writeInt(equals ? 1 : 0);
                return true;
            case 8:
                String readString2 = parcel.readString();
                rtg.b(parcel);
                sx6Var.getClass();
                sx6.b();
                ArrayList arrayList3 = sx6.c().j;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size3) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        qx6 qx6Var5 = (qx6) obj2;
                        if (qx6Var5.c.equals(readString2)) {
                            bundle = qx6Var5.s;
                        }
                    }
                }
                parcel2.writeNoException();
                if (bundle == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                bundle.writeToParcel(parcel2, 1);
                return true;
            case 9:
                sx6Var.getClass();
                String str = sx6.f().c;
                parcel2.writeNoException();
                parcel2.writeString(str);
                return true;
            case 10:
                parcel2.writeNoException();
                parcel2.writeInt(12451000);
                return true;
            case 11:
                Iterator it = hashMap.values().iterator();
                while (it.hasNext()) {
                    Iterator it2 = ((Set) it.next()).iterator();
                    while (it2.hasNext()) {
                        sx6Var.h((lx6) it2.next());
                    }
                }
                hashMap.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                sx6Var.getClass();
                sx6.b();
                qx6 qx6Var6 = sx6.c().w;
                if (qx6Var6 != null && sx6.f().c.equals(qx6Var6.c)) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                int i8 = rtg.a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                int readInt3 = parcel.readInt();
                rtg.b(parcel);
                sx6Var.getClass();
                sx6.j(readInt3);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
