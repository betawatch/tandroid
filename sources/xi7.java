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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class xi7 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xi7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        ggd ggdVar;
        int i;
        switch (this.a) {
            case 0:
                oy oyVar = (oy) this.b;
                oyVar.d.set(true);
                try {
                    Process.setThreadPriority(10);
                    oyVar.a();
                    Binder.flushPendingCommands();
                    return null;
                } catch (Throwable th) {
                    try {
                        oyVar.c.set(true);
                        throw th;
                    } finally {
                        oyVar.b(null);
                    }
                }
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((kt) ((ShortcutInfoCompatSaverImpl) this.b).b.values()).iterator();
                while (true) {
                    nt ntVar = (nt) it;
                    if (!ntVar.hasNext()) {
                        return arrayList;
                    }
                    cna cnaVar = ((ina) ntVar.next()).c;
                    cna cnaVar2 = new cna();
                    cnaVar2.a = cnaVar.a;
                    cnaVar2.b = cnaVar.b;
                    Intent[] intentArr = cnaVar.c;
                    cnaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                    cnaVar2.d = cnaVar.d;
                    cnaVar2.e = cnaVar.e;
                    cnaVar2.f = cnaVar.f;
                    cnaVar2.g = cnaVar.g;
                    cnaVar2.h = cnaVar.h;
                    cnaVar2.k = cnaVar.k;
                    cnaVar2.l = cnaVar.l;
                    cnaVar2.m = cnaVar.m;
                    k98[] k98VarArr = cnaVar.i;
                    if (k98VarArr != null) {
                        cnaVar2.i = (k98[]) Arrays.copyOf(k98VarArr, k98VarArr.length);
                    }
                    if (cnaVar.j != null) {
                        cnaVar2.j = new HashSet(cnaVar.j);
                    }
                    PersistableBundle persistableBundle = cnaVar.n;
                    if (persistableBundle != null) {
                        cnaVar2.n = persistableBundle;
                    }
                    if (TextUtils.isEmpty(cnaVar2.e)) {
                        no5.i("Shortcut must have a non-empty label");
                        return null;
                    }
                    Intent[] intentArr2 = cnaVar2.c;
                    if (intentArr2 != null && intentArr2.length != 0) {
                        arrayList.add(cnaVar2);
                    }
                }
                no5.i("Shortcut must have an intent");
                return null;
            case 2:
                return BitmapFactory.decodeFile(((ina) this.b).b);
            case 3:
                wkd wkdVar = (wkd) this.b;
                vi0 vi0Var = wkdVar.d;
                synchronized (vi0Var.a) {
                    if (vi0Var.b != 3) {
                        boolean z = vi0Var.b == 1;
                        synchronized (vi0Var.a) {
                            ggdVar = vi0Var.i;
                        }
                        vi0 vi0Var2 = wkdVar.d;
                        if (ggdVar == null) {
                            vi0Var2.k(0);
                            gj0 gj0Var = qrd.h;
                            vi0Var2.j(op7.r1, gj0Var);
                            wkdVar.c(gj0Var);
                        } else {
                            String packageName = vi0Var2.g.getPackageName();
                            int i2 = 25;
                            int i3 = 3;
                            int i4 = 25;
                            while (true) {
                                if (i4 >= 3) {
                                    try {
                                        vfd vfdVar = (vfd) ggdVar;
                                        Parcel X = vfdVar.X();
                                        X.writeInt(i4);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = vfdVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            xod.g("BillingClient", "highestLevelSupportedForSubs: " + i4);
                                            i3 = readInt;
                                        } else {
                                            i4--;
                                            i3 = readInt;
                                        }
                                    } catch (Exception e) {
                                        xod.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z2 = e instanceof DeadObjectException;
                                        int i5 = z2 ? 91 : e instanceof RemoteException ? 90 : e instanceof SecurityException ? 92 : 42;
                                        String a = um8.c(i5, 42) ? yqd.a(e) : null;
                                        wkdVar.d.k(0);
                                        wkdVar.b(z2 ? qrd.h : qrd.f, i5, a, z);
                                        wkdVar.c(z2 ? qrd.h : qrd.f);
                                    }
                                } else {
                                    i4 = 0;
                                }
                            }
                            vi0Var2.k = i4 >= 3;
                            if (i4 < 3) {
                                xod.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i = 9;
                            } else {
                                i = 1;
                            }
                            while (true) {
                                if (i2 >= 3) {
                                    vfd vfdVar2 = (vfd) ggdVar;
                                    Parcel X2 = vfdVar2.X();
                                    X2.writeInt(i2);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = vfdVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        vi0Var2.l = i2;
                                        xod.g("BillingClient", "mHighestLevelSupportedForInApp: " + i2);
                                        i3 = readInt2;
                                    } else {
                                        i2--;
                                        i3 = readInt2;
                                    }
                                }
                            }
                            int i6 = vi0Var2.l;
                            vi0Var2.l = i6;
                            vi0Var2.w = i6 >= 26;
                            vi0Var2.v = i6 >= 24;
                            vi0Var2.u = i6 >= 21;
                            vi0Var2.t = i6 >= 20;
                            vi0Var2.s = i6 >= 19;
                            vi0Var2.r = i6 >= 17;
                            vi0Var2.q = i6 >= 16;
                            vi0Var2.p = i6 >= 15;
                            vi0Var2.o = i6 >= 14;
                            vi0Var2.n = i6 >= 9;
                            vi0Var2.m = i6 >= 6;
                            if (i6 < 3) {
                                xod.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i = 36;
                            }
                            vi0.p(vi0Var2, i3);
                            if (i3 != 0) {
                                gj0 gj0Var2 = qrd.a;
                                wkdVar.b(gj0Var2, i, null, z);
                                wkdVar.c(gj0Var2);
                            } else {
                                try {
                                    Long a2 = wkdVar.a(z);
                                    if (z) {
                                        npe s = fqe.s();
                                        s.b();
                                        fqe.r((fqe) s.b, 6);
                                        vye r = dze.r();
                                        r.c(false);
                                        r.d();
                                        if (a2 != null) {
                                            long longValue = a2.longValue();
                                            r.b();
                                            dze.p((dze) r.b, longValue);
                                        }
                                        vi0 vi0Var3 = wkdVar.d;
                                        s.b();
                                        fqe.q((fqe) s.b, (dze) r.a());
                                        vi0Var3.i((fqe) s.a());
                                    } else {
                                        oxe p = zxe.p();
                                        mqe s2 = fre.s();
                                        s2.b();
                                        fre.r((fre) s2.b, 0);
                                        p.b();
                                        zxe.n((zxe) p.b, (fre) s2.a());
                                        if (a2 != null) {
                                            long longValue2 = a2.longValue();
                                            p.b();
                                            zxe.o((zxe) p.b, longValue2);
                                        }
                                        wkdVar.d.h.y((zxe) p.a());
                                    }
                                } catch (Throwable th2) {
                                    xod.i("BillingClient", "Unable to log.", th2);
                                }
                                wkdVar.c(qrd.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return s46.c.a(((s5f) this.b).g);
            case 6:
                return s46.c.a(((f9f) this.b).g);
            case 7:
                return s46.c.a(((zbf) this.b).g);
            case 8:
                return s46.c.a(((glf) this.b).a);
            default:
                return s46.c.a(((rmf) this.b).g);
        }
    }
}
