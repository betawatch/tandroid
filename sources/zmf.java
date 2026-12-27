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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class zmf extends o9f implements IInterface {
    public static final jr6 i = new jr6("MediaRouterProxy", null);
    public final z87 b;
    public final jg1 c;
    public final HashMap d;
    public final hof e;
    public final boolean f;

    public zmf(Context context, z87 z87Var, jg1 jg1Var, zi4 zi4Var) {
        super("com.google.android.gms.cast.framework.internal.IMediaRouter", (byte) 4);
        this.d = new HashMap();
        this.b = z87Var;
        this.c = jg1Var;
        int i2 = Build.VERSION.SDK_INT;
        jr6 jr6Var = i;
        if (i2 <= 32) {
            Log.i(jr6Var.a, jr6Var.d("Don't need to set MediaRouterParams for Android S v2 or below", new Object[0]));
            return;
        }
        jr6Var.b("Set up MediaRouterParams based on module flag and CastOptions for Android T or above", new Object[0]);
        this.e = new hof(jg1Var);
        Intent intent = new Intent(context, (Class<?>) cd7.class);
        intent.setPackage(context.getPackageName());
        boolean isEmpty = context.getPackageManager().queryBroadcastReceivers(intent, 0).isEmpty();
        this.f = !isEmpty;
        if (!isEmpty) {
            nfh.a(pbh.e0);
        }
        zi4Var.m(new String[]{"com.google.android.gms.cast.FLAG_OUTPUT_SWITCHER_ENABLED"}).addOnCompleteListener(new m7b(this, jg1Var, (byte) 18));
    }

    public final void T(fa7 fa7Var) {
        this.b.getClass();
        z87.b();
        ob5 c = z87.c();
        c.D = fa7Var;
        s63 s63Var = fa7Var != null ? new s63(c, fa7Var) : null;
        s63 s63Var2 = c.C;
        if (s63Var2 != null) {
            s63Var2.i();
        }
        c.C = s63Var;
        if (s63Var != null) {
            c.l();
        }
    }

    public final void U(r87 r87Var, int i2) {
        Set set = (Set) this.d.get(r87Var);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                this.b.a(r87Var, (s87) it.next(), i2);
            }
        }
    }

    public final void V(r87 r87Var) {
        Set set = (Set) this.d.get(r87Var);
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                this.b.h((s87) it.next());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o9f
    public final boolean d(int i2, Parcel parcel, Parcel parcel2) {
        xif xifVar = null;
        Bundle bundle = null;
        HashMap hashMap = this.d;
        int i3 = 0;
        z87 z87Var = this.b;
        switch (i2) {
            case 1:
                Bundle bundle2 = (Bundle) sqf.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.cast.framework.internal.IMediaRouterCallback");
                    xifVar = queryLocalInterface instanceof xif ? (xif) queryLocalInterface : new xif(readStrongBinder, "com.google.android.gms.cast.framework.internal.IMediaRouterCallback", (byte) 3);
                }
                sqf.b(parcel);
                r87 b = r87.b(bundle2);
                if (b != null) {
                    if (!hashMap.containsKey(b)) {
                        hashMap.put(b, new HashSet());
                    }
                    ((Set) hashMap.get(b)).add(new bkf(xifVar));
                }
                parcel2.writeNoException();
                return true;
            case 2:
                Bundle bundle3 = (Bundle) sqf.a(parcel, Bundle.CREATOR);
                int readInt = parcel.readInt();
                sqf.b(parcel);
                r87 b2 = r87.b(bundle3);
                if (b2 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        U(b2, readInt);
                    } else {
                        new mp9(Looper.getMainLooper(), (byte) 3).post(new is((Object) this, (Object) b2, readInt, (byte) 6));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 3:
                Bundle bundle4 = (Bundle) sqf.a(parcel, Bundle.CREATOR);
                sqf.b(parcel);
                r87 b3 = r87.b(bundle4);
                if (b3 != null) {
                    if (Looper.myLooper() == Looper.getMainLooper()) {
                        V(b3);
                    } else {
                        new mp9(Looper.getMainLooper(), (byte) 3).post(new dwf(this, b3, (byte) 17));
                    }
                }
                parcel2.writeNoException();
                return true;
            case 4:
                Bundle bundle5 = (Bundle) sqf.a(parcel, Bundle.CREATOR);
                int readInt2 = parcel.readInt();
                sqf.b(parcel);
                r87 b4 = r87.b(bundle5);
                if (b4 != null) {
                    z87Var.getClass();
                    z87.b();
                    ob5 c = z87.c();
                    ArrayList arrayList = c.j;
                    if (!b4.d()) {
                        if ((readInt2 & 2) != 0 || !c.p) {
                            b97 b97Var = c.u;
                            Object[] objArr = b97Var != null && b97Var.c && c.f();
                            int size = arrayList.size();
                            for (int i4 = 0; i4 < size; i4++) {
                                x87 x87Var = (x87) arrayList.get(i4);
                                if (((readInt2 & 1) != 0 && x87Var.d()) || ((objArr != false && !x87Var.d() && x87Var.c() != c.r) || !x87Var.h(b4))) {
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
                sqf.b(parcel);
                jr6 jr6Var = i;
                jr6Var.b("select route with routeId = %s", readString);
                z87Var.getClass();
                z87.b();
                ArrayList arrayList2 = z87.c().j;
                int size2 = arrayList2.size();
                int i5 = 0;
                while (true) {
                    if (i5 < size2) {
                        Object obj = arrayList2.get(i5);
                        i5++;
                        x87 x87Var2 = (x87) obj;
                        if (x87Var2.c.equals(readString)) {
                            jr6Var.b("media route is found and selected", new Object[0]);
                            z87.b();
                            z87.c().i(x87Var2, 3);
                        }
                    }
                }
                parcel2.writeNoException();
                return true;
            case 6:
                z87Var.getClass();
                z87.b();
                x87 x87Var3 = z87.c().v;
                if (x87Var3 == null) {
                    ujd.b("There is no default route.  The media router has not yet been fully initialized.");
                    return false;
                }
                z87.b();
                z87.c().i(x87Var3, 3);
                parcel2.writeNoException();
                return true;
            case 7:
                z87Var.getClass();
                z87.b();
                x87 x87Var4 = z87.c().v;
                if (x87Var4 == null) {
                    ujd.b("There is no default route.  The media router has not yet been fully initialized.");
                    return false;
                }
                boolean equals = z87.f().c.equals(x87Var4.c);
                parcel2.writeNoException();
                int i6 = sqf.a;
                parcel2.writeInt(equals ? 1 : 0);
                return true;
            case 8:
                String readString2 = parcel.readString();
                sqf.b(parcel);
                z87Var.getClass();
                z87.b();
                ArrayList arrayList3 = z87.c().j;
                int size3 = arrayList3.size();
                int i7 = 0;
                while (true) {
                    if (i7 < size3) {
                        Object obj2 = arrayList3.get(i7);
                        i7++;
                        x87 x87Var5 = (x87) obj2;
                        if (x87Var5.c.equals(readString2)) {
                            bundle = x87Var5.s;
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
                z87Var.getClass();
                String str = z87.f().c;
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
                        z87Var.h((s87) it2.next());
                    }
                }
                hashMap.clear();
                parcel2.writeNoException();
                return true;
            case 12:
                z87Var.getClass();
                z87.b();
                x87 x87Var6 = z87.c().w;
                if (x87Var6 != null && z87.f().c.equals(x87Var6.c)) {
                    i3 = 1;
                }
                parcel2.writeNoException();
                int i8 = sqf.a;
                parcel2.writeInt(i3);
                return true;
            case 13:
                int readInt3 = parcel.readInt();
                sqf.b(parcel);
                z87Var.getClass();
                z87.j(readInt3);
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
