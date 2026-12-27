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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class wt7 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wt7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        rif rifVar;
        int i;
        switch (this.a) {
            case 0:
                oz ozVar = (oz) this.b;
                ozVar.d.set(true);
                try {
                    Process.setThreadPriority(10);
                    ozVar.a();
                    Binder.flushPendingCommands();
                    return null;
                } catch (Throwable th) {
                    try {
                        ozVar.c.set(true);
                        throw th;
                    } finally {
                        ozVar.b(null);
                    }
                }
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((iu) ((ShortcutInfoCompatSaverImpl) this.b).b.values()).iterator();
                while (true) {
                    mu muVar = (mu) it;
                    if (!muVar.hasNext()) {
                        return arrayList;
                    }
                    u1b u1bVar = ((a2b) muVar.next()).c;
                    u1b u1bVar2 = new u1b();
                    u1bVar2.a = u1bVar.a;
                    u1bVar2.b = u1bVar.b;
                    Intent[] intentArr = u1bVar.c;
                    u1bVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                    u1bVar2.d = u1bVar.d;
                    u1bVar2.e = u1bVar.e;
                    u1bVar2.f = u1bVar.f;
                    u1bVar2.g = u1bVar.g;
                    u1bVar2.h = u1bVar.h;
                    u1bVar2.k = u1bVar.k;
                    u1bVar2.l = u1bVar.l;
                    u1bVar2.m = u1bVar.m;
                    sm8[] sm8VarArr = u1bVar.i;
                    if (sm8VarArr != null) {
                        u1bVar2.i = (sm8[]) Arrays.copyOf(sm8VarArr, sm8VarArr.length);
                    }
                    if (u1bVar.j != null) {
                        u1bVar2.j = new HashSet(u1bVar.j);
                    }
                    PersistableBundle persistableBundle = u1bVar.n;
                    if (persistableBundle != null) {
                        u1bVar2.n = persistableBundle;
                    }
                    if (TextUtils.isEmpty(u1bVar2.e)) {
                        no6.j("Shortcut must have a non-empty label");
                        return null;
                    }
                    Intent[] intentArr2 = u1bVar2.c;
                    if (intentArr2 != null && intentArr2.length != 0) {
                        arrayList.add(u1bVar2);
                    }
                }
                no6.j("Shortcut must have an intent");
                return null;
            case 2:
                return BitmapFactory.decodeFile(((a2b) this.b).b);
            case 3:
                fnf fnfVar = (fnf) this.b;
                nk0 nk0Var = fnfVar.d;
                synchronized (nk0Var.a) {
                    if (nk0Var.b != 3) {
                        boolean z = nk0Var.b == 1;
                        synchronized (nk0Var.a) {
                            rifVar = nk0Var.i;
                        }
                        nk0 nk0Var2 = fnfVar.d;
                        if (rifVar == null) {
                            nk0Var2.k(0);
                            yk0 yk0Var = auf.h;
                            nk0Var2.j(q28.r1, yk0Var);
                            fnfVar.c(yk0Var);
                        } else {
                            String packageName = nk0Var2.g.getPackageName();
                            int i2 = 25;
                            int i3 = 3;
                            int i4 = 25;
                            while (true) {
                                if (i4 >= 3) {
                                    try {
                                        gif gifVar = (gif) rifVar;
                                        Parcel X = gifVar.X();
                                        X.writeInt(i4);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = gifVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            grf.g("BillingClient", "highestLevelSupportedForSubs: " + i4);
                                            i3 = readInt;
                                        } else {
                                            i4--;
                                            i3 = readInt;
                                        }
                                    } catch (Exception e) {
                                        grf.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z2 = e instanceof DeadObjectException;
                                        int i5 = z2 ? 91 : e instanceof RemoteException ? 90 : e instanceof SecurityException ? 92 : 42;
                                        String a = g09.c(i5, 42) ? itf.a(e) : null;
                                        fnfVar.d.k(0);
                                        fnfVar.b(z2 ? auf.h : auf.f, i5, a, z);
                                        fnfVar.c(z2 ? auf.h : auf.f);
                                    }
                                } else {
                                    i4 = 0;
                                }
                            }
                            nk0Var2.k = i4 >= 3;
                            if (i4 < 3) {
                                grf.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i = 9;
                            } else {
                                i = 1;
                            }
                            while (true) {
                                if (i2 >= 3) {
                                    gif gifVar2 = (gif) rifVar;
                                    Parcel X2 = gifVar2.X();
                                    X2.writeInt(i2);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = gifVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        nk0Var2.l = i2;
                                        grf.g("BillingClient", "mHighestLevelSupportedForInApp: " + i2);
                                        i3 = readInt2;
                                    } else {
                                        i2--;
                                        i3 = readInt2;
                                    }
                                }
                            }
                            int i6 = nk0Var2.l;
                            nk0Var2.l = i6;
                            nk0Var2.w = i6 >= 26;
                            nk0Var2.v = i6 >= 24;
                            nk0Var2.u = i6 >= 21;
                            nk0Var2.t = i6 >= 20;
                            nk0Var2.s = i6 >= 19;
                            nk0Var2.r = i6 >= 17;
                            nk0Var2.q = i6 >= 16;
                            nk0Var2.p = i6 >= 15;
                            nk0Var2.o = i6 >= 14;
                            nk0Var2.n = i6 >= 9;
                            nk0Var2.m = i6 >= 6;
                            if (i6 < 3) {
                                grf.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i = 36;
                            }
                            nk0.p(nk0Var2, i3);
                            if (i3 != 0) {
                                yk0 yk0Var2 = auf.a;
                                fnfVar.b(yk0Var2, i, null, z);
                                fnfVar.c(yk0Var2);
                            } else {
                                try {
                                    Long a2 = fnfVar.a(z);
                                    if (z) {
                                        srg s = ksg.s();
                                        s.b();
                                        ksg.r((ksg) s.b, 6);
                                        a1h r = i1h.r();
                                        r.c(false);
                                        r.d();
                                        if (a2 != null) {
                                            long longValue = a2.longValue();
                                            r.b();
                                            i1h.p((i1h) r.b, longValue);
                                        }
                                        nk0 nk0Var3 = fnfVar.d;
                                        s.b();
                                        ksg.q((ksg) s.b, (i1h) r.a());
                                        nk0Var3.i((ksg) s.a());
                                    } else {
                                        tzg p = e0h.p();
                                        rsg s2 = ktg.s();
                                        s2.b();
                                        ktg.r((ktg) s2.b, 0);
                                        p.b();
                                        e0h.n((e0h) p.b, (ktg) s2.a());
                                        if (a2 != null) {
                                            long longValue2 = a2.longValue();
                                            p.b();
                                            e0h.o((e0h) p.b, longValue2);
                                        }
                                        fnfVar.d.h.N((e0h) p.a());
                                    }
                                } catch (Throwable th2) {
                                    grf.i("BillingClient", "Unable to log.", th2);
                                }
                                fnfVar.c(auf.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return qf6.c.a(((x7h) this.b).g);
            case 6:
                return qf6.c.a(((kbh) this.b).g);
            case 7:
                return qf6.c.a(((eeh) this.b).g);
            case 8:
                return qf6.c.a(((knh) this.b).a);
            default:
                return qf6.c.a(((woh) this.b).g);
        }
    }
}
