// default package

import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.os.Binder;
import android.os.DeadObjectException;
import android.os.Parcel;
import android.os.PersistableBundle;
import android.os.Process;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.sharetarget.ShortcutInfoCompatSaverImpl;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class xk7 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xk7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x0329, code lost:
    
        nf6.i("Shortcut must have an intent");
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:?, code lost:
    
        return null;
     */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() {
        ojd ojdVar;
        int i;
        switch (this.a) {
            case 0:
                zx zxVar = (zx) this.b;
                zxVar.d.set(true);
                try {
                    Process.setThreadPriority(10);
                    zxVar.a();
                    Binder.flushPendingCommands();
                    return null;
                } catch (Throwable th) {
                    try {
                        zxVar.c.set(true);
                        throw th;
                    } finally {
                        zxVar.b(null);
                    }
                }
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((vs) ((ShortcutInfoCompatSaverImpl) this.b).b.values()).iterator();
                while (true) {
                    ys ysVar = (ys) it;
                    if (!ysVar.hasNext()) {
                        return arrayList;
                    }
                    wpa wpaVar = ((dqa) ysVar.next()).c;
                    wpa wpaVar2 = new wpa();
                    wpaVar2.a = wpaVar.a;
                    wpaVar2.b = wpaVar.b;
                    Intent[] intentArr = wpaVar.c;
                    wpaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                    wpaVar2.d = wpaVar.d;
                    wpaVar2.e = wpaVar.e;
                    wpaVar2.f = wpaVar.f;
                    wpaVar2.g = wpaVar.g;
                    wpaVar2.h = wpaVar.h;
                    wpaVar2.k = wpaVar.k;
                    wpaVar2.l = wpaVar.l;
                    wpaVar2.m = wpaVar.m;
                    ac8[] ac8VarArr = wpaVar.i;
                    if (ac8VarArr != null) {
                        wpaVar2.i = (ac8[]) Arrays.copyOf(ac8VarArr, ac8VarArr.length);
                    }
                    if (wpaVar.j != null) {
                        wpaVar2.j = new HashSet(wpaVar.j);
                    }
                    PersistableBundle persistableBundle = wpaVar.n;
                    if (persistableBundle != null) {
                        wpaVar2.n = persistableBundle;
                    }
                    if (TextUtils.isEmpty(wpaVar2.e)) {
                        nf6.i("Shortcut must have a non-empty label");
                        return null;
                    }
                    Intent[] intentArr2 = wpaVar2.c;
                    if (intentArr2 != null && intentArr2.length != 0) {
                        arrayList.add(wpaVar2);
                    }
                }
                break;
            case 2:
                return BitmapFactory.decodeFile(((dqa) this.b).b);
            case 3:
                god godVar = (god) this.b;
                si0 si0Var = godVar.e;
                synchronized (si0Var.a) {
                    if (si0Var.b != 3) {
                        boolean z = si0Var.b == 1;
                        synchronized (si0Var.a) {
                            ojdVar = si0Var.i;
                        }
                        si0 si0Var2 = godVar.e;
                        if (ojdVar == null) {
                            si0Var2.k(0);
                            int i2 = godVar.d;
                            ej0 ej0Var = zud.h;
                            si0Var2.j(ds7.r1, i2, ej0Var);
                            godVar.c(ej0Var);
                        } else {
                            String packageName = si0Var2.g.getPackageName();
                            int i3 = 25;
                            int i4 = 3;
                            int i5 = 25;
                            while (true) {
                                if (i5 >= 3) {
                                    try {
                                        djd djdVar = (djd) ojdVar;
                                        Parcel X = djdVar.X();
                                        X.writeInt(i5);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = djdVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            gsd.g("BillingClient", "highestLevelSupportedForSubs: " + i5);
                                            i4 = readInt;
                                        } else {
                                            i5--;
                                            i4 = readInt;
                                        }
                                    } catch (Exception e) {
                                        gsd.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z2 = e instanceof DeadObjectException;
                                        int i6 = z2 ? 91 : e instanceof RemoteException ? 90 : e instanceof SecurityException ? 92 : 42;
                                        String a = np8.c(i6, 42) ? hud.a(e) : null;
                                        godVar.e.k(0);
                                        godVar.b(z2 ? zud.h : zud.f, i6, a, z);
                                        godVar.c(z2 ? zud.h : zud.f);
                                    }
                                } else {
                                    i5 = 0;
                                }
                            }
                            si0Var2.k = i5 >= 3;
                            if (i5 < 3) {
                                gsd.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i = 9;
                            } else {
                                i = 1;
                            }
                            while (true) {
                                if (i3 >= 3) {
                                    djd djdVar2 = (djd) ojdVar;
                                    Parcel X2 = djdVar2.X();
                                    X2.writeInt(i3);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = djdVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        si0Var2.l = i3;
                                        gsd.g("BillingClient", "mHighestLevelSupportedForInApp: " + i3);
                                        i4 = readInt2;
                                    } else {
                                        i3--;
                                        i4 = readInt2;
                                    }
                                }
                            }
                            int i7 = si0Var2.l;
                            si0Var2.l = i7;
                            si0Var2.w = i7 >= 26;
                            si0Var2.v = i7 >= 24;
                            si0Var2.u = i7 >= 21;
                            si0Var2.t = i7 >= 20;
                            si0Var2.s = i7 >= 19;
                            si0Var2.r = i7 >= 17;
                            si0Var2.q = i7 >= 16;
                            si0Var2.p = i7 >= 15;
                            si0Var2.o = i7 >= 14;
                            si0Var2.n = i7 >= 9;
                            si0Var2.m = i7 >= 6;
                            if (i7 < 3) {
                                gsd.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i = 36;
                            }
                            si0.p(si0Var2, i4);
                            if (i4 != 0) {
                                ej0 ej0Var2 = zud.a;
                                godVar.b(ej0Var2, i, null, z);
                                godVar.c(ej0Var2);
                            } else {
                                try {
                                    Long a2 = godVar.a(z);
                                    if (z) {
                                        use s = mte.s();
                                        s.b();
                                        mte.r((mte) s.b, 6);
                                        c2f r = k2f.r();
                                        int i8 = godVar.d;
                                        r.c(i8 > 0);
                                        r.d(i8);
                                        if (a2 != null) {
                                            long longValue = a2.longValue();
                                            r.b();
                                            k2f.p((k2f) r.b, longValue);
                                        }
                                        si0 si0Var3 = godVar.e;
                                        s.b();
                                        mte.q((mte) s.b, (k2f) r.a());
                                        si0Var3.i((mte) s.a());
                                    } else {
                                        v0f p = g1f.p();
                                        tte s2 = mue.s();
                                        s2.b();
                                        mue.r((mue) s2.b, 0);
                                        p.b();
                                        g1f.n((g1f) p.b, (mue) s2.a());
                                        if (a2 != null) {
                                            long longValue2 = a2.longValue();
                                            p.b();
                                            g1f.o((g1f) p.b, longValue2);
                                        }
                                        godVar.e.h.F((g1f) p.a());
                                    }
                                } catch (Throwable th2) {
                                    gsd.i("BillingClient", "Unable to log.", th2);
                                }
                                godVar.c(zud.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return r66.c.a(((b9f) this.b).g);
            case 6:
                return r66.c.a(((ncf) this.b).g);
            case 7:
                return r66.c.a(((hff) this.b).g);
            case 8:
                return r66.c.a(((oof) this.b).a);
            default:
                return r66.c.a(((zpf) this.b).g);
        }
    }
}
