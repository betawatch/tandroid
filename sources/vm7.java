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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class vm7 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ vm7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x0329, code lost:
    
        jh6.j("Shortcut must have an intent");
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:?, code lost:
    
        return null;
     */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() {
        cmd cmdVar;
        int i;
        switch (this.a) {
            case 0:
                ly lyVar = (ly) this.b;
                lyVar.d.set(true);
                try {
                    Process.setThreadPriority(10);
                    lyVar.a();
                    Binder.flushPendingCommands();
                    return null;
                } catch (Throwable th) {
                    try {
                        lyVar.c.set(true);
                        throw th;
                    } finally {
                        lyVar.b(null);
                    }
                }
            case 1:
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ht) ((ShortcutInfoCompatSaverImpl) this.b).b.values()).iterator();
                while (true) {
                    lt ltVar = (lt) it;
                    if (!ltVar.hasNext()) {
                        return arrayList;
                    }
                    nsa nsaVar = ((tsa) ltVar.next()).c;
                    nsa nsaVar2 = new nsa();
                    nsaVar2.a = nsaVar.a;
                    nsaVar2.b = nsaVar.b;
                    Intent[] intentArr = nsaVar.c;
                    nsaVar2.c = (Intent[]) Arrays.copyOf(intentArr, intentArr.length);
                    nsaVar2.d = nsaVar.d;
                    nsaVar2.e = nsaVar.e;
                    nsaVar2.f = nsaVar.f;
                    nsaVar2.g = nsaVar.g;
                    nsaVar2.h = nsaVar.h;
                    nsaVar2.k = nsaVar.k;
                    nsaVar2.l = nsaVar.l;
                    nsaVar2.m = nsaVar.m;
                    ve8[] ve8VarArr = nsaVar.i;
                    if (ve8VarArr != null) {
                        nsaVar2.i = (ve8[]) Arrays.copyOf(ve8VarArr, ve8VarArr.length);
                    }
                    if (nsaVar.j != null) {
                        nsaVar2.j = new HashSet(nsaVar.j);
                    }
                    PersistableBundle persistableBundle = nsaVar.n;
                    if (persistableBundle != null) {
                        nsaVar2.n = persistableBundle;
                    }
                    if (TextUtils.isEmpty(nsaVar2.e)) {
                        jh6.j("Shortcut must have a non-empty label");
                        return null;
                    }
                    Intent[] intentArr2 = nsaVar2.c;
                    if (intentArr2 != null && intentArr2.length != 0) {
                        arrayList.add(nsaVar2);
                    }
                }
                break;
            case 2:
                return BitmapFactory.decodeFile(((tsa) this.b).b);
            case 3:
                tqd tqdVar = (tqd) this.b;
                dj0 dj0Var = tqdVar.e;
                synchronized (dj0Var.a) {
                    if (dj0Var.b != 3) {
                        boolean z = dj0Var.b == 1;
                        synchronized (dj0Var.a) {
                            cmdVar = dj0Var.i;
                        }
                        dj0 dj0Var2 = tqdVar.e;
                        if (cmdVar == null) {
                            dj0Var2.k(0);
                            int i2 = tqdVar.d;
                            pj0 pj0Var = nxd.h;
                            dj0Var2.j(dv7.r1, i2, pj0Var);
                            tqdVar.c(pj0Var);
                        } else {
                            String packageName = dj0Var2.g.getPackageName();
                            int i3 = 25;
                            int i4 = 3;
                            int i5 = 25;
                            while (true) {
                                if (i5 >= 3) {
                                    try {
                                        rld rldVar = (rld) cmdVar;
                                        Parcel X = rldVar.X();
                                        X.writeInt(i5);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = rldVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            tud.g("BillingClient", "highestLevelSupportedForSubs: " + i5);
                                            i4 = readInt;
                                        } else {
                                            i5--;
                                            i4 = readInt;
                                        }
                                    } catch (Exception e) {
                                        tud.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z2 = e instanceof DeadObjectException;
                                        int i6 = z2 ? 91 : e instanceof RemoteException ? 90 : e instanceof SecurityException ? 92 : 42;
                                        String a = js8.c(i6, 42) ? vwd.a(e) : null;
                                        tqdVar.e.k(0);
                                        tqdVar.b(z2 ? nxd.h : nxd.f, i6, a, z);
                                        tqdVar.c(z2 ? nxd.h : nxd.f);
                                    }
                                } else {
                                    i5 = 0;
                                }
                            }
                            dj0Var2.k = i5 >= 3;
                            if (i5 < 3) {
                                tud.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i = 9;
                            } else {
                                i = 1;
                            }
                            while (true) {
                                if (i3 >= 3) {
                                    rld rldVar2 = (rld) cmdVar;
                                    Parcel X2 = rldVar2.X();
                                    X2.writeInt(i3);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = rldVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        dj0Var2.l = i3;
                                        tud.g("BillingClient", "mHighestLevelSupportedForInApp: " + i3);
                                        i4 = readInt2;
                                    } else {
                                        i3--;
                                        i4 = readInt2;
                                    }
                                }
                            }
                            int i7 = dj0Var2.l;
                            dj0Var2.l = i7;
                            dj0Var2.w = i7 >= 26;
                            dj0Var2.v = i7 >= 24;
                            dj0Var2.u = i7 >= 21;
                            dj0Var2.t = i7 >= 20;
                            dj0Var2.s = i7 >= 19;
                            dj0Var2.r = i7 >= 17;
                            dj0Var2.q = i7 >= 16;
                            dj0Var2.p = i7 >= 15;
                            dj0Var2.o = i7 >= 14;
                            dj0Var2.n = i7 >= 9;
                            dj0Var2.m = i7 >= 6;
                            if (i7 < 3) {
                                tud.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i = 36;
                            }
                            dj0.p(dj0Var2, i4);
                            if (i4 != 0) {
                                pj0 pj0Var2 = nxd.a;
                                tqdVar.b(pj0Var2, i, null, z);
                                tqdVar.c(pj0Var2);
                            } else {
                                try {
                                    Long a2 = tqdVar.a(z);
                                    if (z) {
                                        ive s = awe.s();
                                        s.b();
                                        awe.r((awe) s.b, 6);
                                        r4f r = z4f.r();
                                        int i8 = tqdVar.d;
                                        r.c(i8 > 0);
                                        r.d(i8);
                                        if (a2 != null) {
                                            long longValue = a2.longValue();
                                            r.b();
                                            z4f.p((z4f) r.b, longValue);
                                        }
                                        dj0 dj0Var3 = tqdVar.e;
                                        s.b();
                                        awe.q((awe) s.b, (z4f) r.a());
                                        dj0Var3.i((awe) s.a());
                                    } else {
                                        k3f p = v3f.p();
                                        hwe s2 = axe.s();
                                        s2.b();
                                        axe.r((axe) s2.b, 0);
                                        p.b();
                                        v3f.n((v3f) p.b, (axe) s2.a());
                                        if (a2 != null) {
                                            long longValue2 = a2.longValue();
                                            p.b();
                                            v3f.o((v3f) p.b, longValue2);
                                        }
                                        tqdVar.e.h.F((v3f) p.a());
                                    }
                                } catch (Throwable th2) {
                                    tud.i("BillingClient", "Unable to log.", th2);
                                }
                                tqdVar.c(nxd.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return o86.c.a(((pbf) this.b).g);
            case 6:
                return o86.c.a(((bff) this.b).g);
            case 7:
                return o86.c.a(((whf) this.b).g);
            case 8:
                return o86.c.a(((crf) this.b).a);
            default:
                return o86.c.a(((nsf) this.b).g);
        }
    }
}
