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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class yk7 implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yk7(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:183:0x0329, code lost:
    
        of6.i("Shortcut must have an intent");
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:?, code lost:
    
        return null;
     */
    @Override // java.util.concurrent.Callable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object call() {
        pjd pjdVar;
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
                    xpa xpaVar = ((eqa) ysVar.next()).c;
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
                        of6.i("Shortcut must have a non-empty label");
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
                hod hodVar = (hod) this.b;
                si0 si0Var = hodVar.e;
                synchronized (si0Var.a) {
                    if (si0Var.b != 3) {
                        boolean z = si0Var.b == 1;
                        synchronized (si0Var.a) {
                            pjdVar = si0Var.i;
                        }
                        si0 si0Var2 = hodVar.e;
                        if (pjdVar == null) {
                            si0Var2.k(0);
                            int i2 = hodVar.d;
                            ej0 ej0Var = avd.h;
                            si0Var2.j(es7.r1, i2, ej0Var);
                            hodVar.c(ej0Var);
                        } else {
                            String packageName = si0Var2.g.getPackageName();
                            int i3 = 25;
                            int i4 = 3;
                            int i5 = 25;
                            while (true) {
                                if (i5 >= 3) {
                                    try {
                                        ejd ejdVar = (ejd) pjdVar;
                                        Parcel X = ejdVar.X();
                                        X.writeInt(i5);
                                        X.writeString(packageName);
                                        X.writeString("subs");
                                        Parcel Y = ejdVar.Y(X, 1);
                                        int readInt = Y.readInt();
                                        Y.recycle();
                                        if (readInt == 0) {
                                            hsd.g("BillingClient", "highestLevelSupportedForSubs: " + i5);
                                            i4 = readInt;
                                        } else {
                                            i5--;
                                            i4 = readInt;
                                        }
                                    } catch (Exception e) {
                                        hsd.i("BillingClient", "Exception while checking if billing is supported; try to reconnect", e);
                                        boolean z2 = e instanceof DeadObjectException;
                                        int i6 = z2 ? 91 : e instanceof RemoteException ? 90 : e instanceof SecurityException ? 92 : 42;
                                        String a = op8.c(i6, 42) ? iud.a(e) : null;
                                        hodVar.e.k(0);
                                        hodVar.b(z2 ? avd.h : avd.f, i6, a, z);
                                        hodVar.c(z2 ? avd.h : avd.f);
                                    }
                                } else {
                                    i5 = 0;
                                }
                            }
                            si0Var2.k = i5 >= 3;
                            if (i5 < 3) {
                                hsd.g("BillingClient", "In-app billing API does not support subscription on this device.");
                                i = 9;
                            } else {
                                i = 1;
                            }
                            while (true) {
                                if (i3 >= 3) {
                                    ejd ejdVar2 = (ejd) pjdVar;
                                    Parcel X2 = ejdVar2.X();
                                    X2.writeInt(i3);
                                    X2.writeString(packageName);
                                    X2.writeString("inapp");
                                    Parcel Y2 = ejdVar2.Y(X2, 1);
                                    int readInt2 = Y2.readInt();
                                    Y2.recycle();
                                    if (readInt2 == 0) {
                                        si0Var2.l = i3;
                                        hsd.g("BillingClient", "mHighestLevelSupportedForInApp: " + i3);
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
                                hsd.h("BillingClient", "In-app billing API version 3 is not supported on this device.");
                                i = 36;
                            }
                            si0.p(si0Var2, i4);
                            if (i4 != 0) {
                                ej0 ej0Var2 = avd.a;
                                hodVar.b(ej0Var2, i, null, z);
                                hodVar.c(ej0Var2);
                            } else {
                                try {
                                    Long a2 = hodVar.a(z);
                                    if (z) {
                                        vse s = nte.s();
                                        s.b();
                                        nte.r((nte) s.b, 6);
                                        d2f r = l2f.r();
                                        int i8 = hodVar.d;
                                        r.c(i8 > 0);
                                        r.d(i8);
                                        if (a2 != null) {
                                            long longValue = a2.longValue();
                                            r.b();
                                            l2f.p((l2f) r.b, longValue);
                                        }
                                        si0 si0Var3 = hodVar.e;
                                        s.b();
                                        nte.q((nte) s.b, (l2f) r.a());
                                        si0Var3.i((nte) s.a());
                                    } else {
                                        w0f p = h1f.p();
                                        ute s2 = nue.s();
                                        s2.b();
                                        nue.r((nue) s2.b, 0);
                                        p.b();
                                        h1f.n((h1f) p.b, (nue) s2.a());
                                        if (a2 != null) {
                                            long longValue2 = a2.longValue();
                                            p.b();
                                            h1f.o((h1f) p.b, longValue2);
                                        }
                                        hodVar.e.h.F((h1f) p.a());
                                    }
                                } catch (Throwable th2) {
                                    hsd.i("BillingClient", "Unable to log.", th2);
                                }
                                hodVar.c(avd.g);
                            }
                        }
                    }
                }
                return null;
            case 4:
                return ((Context) this.b).getSharedPreferences("google_sdk_flags", 0);
            case 5:
                return s66.c.a(((c9f) this.b).g);
            case 6:
                return s66.c.a(((ocf) this.b).g);
            case 7:
                return s66.c.a(((iff) this.b).g);
            case 8:
                return s66.c.a(((pof) this.b).a);
            default:
                return s66.c.a(((aqf) this.b).g);
        }
    }
}
