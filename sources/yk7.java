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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class yk7 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yk7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x0329, code lost:
    
        pf6.i("Shortcut must have an intent");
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
                ay ayVar = (ay) this.b;
                ayVar.d.set(true);
                try {
                    Process.setThreadPriority(10);
                    ayVar.a();
                    Binder.flushPendingCommands();
                    return null;
                } catch (Throwable th) {
                    try {
                        ayVar.c.set(true);
                        throw th;
                    } finally {
                        ayVar.b(null);
                    }
                }
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ws) ((ShortcutInfoCompatSaverImpl) this.b).b.values()).iterator();
                while (true) {
                    zs zsVar = (zs) it;
                    if (!zsVar.hasNext()) {
                        return arrayList;
                    }
                    xpa xpaVar = ((eqa) zsVar.next()).c;
                    xpa xpaVar2 = new xpa();
                    xpaVar2.a = xpaVar.a;
                    xpaVar2.b = xpaVar.b;
                    Intent[] intentArr = xpaVar.c;
                    xpaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                    xpaVar2.d = xpaVar.d;
                    xpaVar2.e = xpaVar.e;
                    xpaVar2.f = xpaVar.f;
                    xpaVar2.g = xpaVar.g;
                    xpaVar2.h = xpaVar.h;
                    xpaVar2.k = xpaVar.k;
                    xpaVar2.l = xpaVar.l;
                    xpaVar2.m = xpaVar.m;
                    bc8[] bc8VarArr = xpaVar.i;
                    if (bc8VarArr != null) {
                        xpaVar2.i = (bc8[]) Arrays.copyOf(bc8VarArr, bc8VarArr.length);
                    }
                    if (xpaVar.j != null) {
                        xpaVar2.j = new HashSet(xpaVar.j);
                    }
                    PersistableBundle persistableBundle = xpaVar.n;
                    if (persistableBundle != null) {
                        xpaVar2.n = persistableBundle;
                    }
                    if (TextUtils.isEmpty(xpaVar2.e)) {
                        pf6.i("Shortcut must have a non-empty label");
                        return null;
                    }
                    Intent[] intentArr2 = xpaVar2.c;
                    if (intentArr2 != null && intentArr2.length != 0) {
                        arrayList.add(xpaVar2);
                    }
                }
                break;
            case 2:
                return BitmapFactory.decodeFile(((eqa) this.b).b);
            case 3:
                god godVar = (god) this.b;
                ti0 ti0Var = godVar.e;
                synchronized (ti0Var.a) {
                    if (ti0Var.b != 3) {
                        boolean z = ti0Var.b == 1;
                        synchronized (ti0Var.a) {
                            ojdVar = ti0Var.i;
                        }
                        ti0 ti0Var2 = godVar.e;
                        if (ojdVar == null) {
                            ti0Var2.k(0);
                            int i2 = godVar.d;
                            fj0 fj0Var = zud.h;
                            ti0Var2.j(es7.r1, i2, fj0Var);
                            godVar.c(fj0Var);
                        } else {
                            String packageName = ti0Var2.g.getPackageName();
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
                                        String a = op8.c(i6, 42) ? hud.a(e) : null;
                                        godVar.e.k(0);
                                        godVar.b(z2 ? zud.h : zud.f, i6, a, z);
                                        godVar.c(z2 ? zud.h : zud.f);
                                    }
                                } else {
                                    i5 = 0;
                                }
                            }
                            ti0Var2.k = i5 >= 3;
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
                                        ti0Var2.l = i3;
                                        gsd.g("BillingClient", "mHighestLevelSupportedForInApp: " + i3);
                                        i4 = readInt2;
                                    } else {
                                        i3--;
                                        i4 = readInt2;
                                    }
                                }
                            }
                            int i7 = ti0Var2.l;
                            ti0Var2.l = i7;
                            ti0Var2.w = i7 >= 26;
                            ti0Var2.v = i7 >= 24;
                            ti0Var2.u = i7 >= 21;
                            ti0Var2.t = i7 >= 20;
                            ti0Var2.s = i7 >= 19;
                            ti0Var2.r = i7 >= 17;
                            ti0Var2.q = i7 >= 16;
                            ti0Var2.p = i7 >= 15;
                            ti0Var2.o = i7 >= 14;
                            ti0Var2.n = i7 >= 9;
                            ti0Var2.m = i7 >= 6;
                            if (i7 < 3) {
                                gsd.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i = 36;
                            }
                            ti0.p(ti0Var2, i4);
                            if (i4 != 0) {
                                fj0 fj0Var2 = zud.a;
                                godVar.b(fj0Var2, i, null, z);
                                godVar.c(fj0Var2);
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
                                        ti0 ti0Var3 = godVar.e;
                                        s.b();
                                        mte.q((mte) s.b, (k2f) r.a());
                                        ti0Var3.i((mte) s.a());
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
                return t66.c.a(((b9f) this.b).g);
            case 6:
                return t66.c.a(((ncf) this.b).g);
            case 7:
                return t66.c.a(((hff) this.b).g);
            case 8:
                return t66.c.a(((oof) this.b).a);
            default:
                return t66.c.a(((zpf) this.b).g);
        }
    }
}
