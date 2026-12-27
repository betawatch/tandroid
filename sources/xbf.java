// default package

import android.content.Context;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xbf extends zb5 implements jcf {
    public mzb H;
    public final pu I;
    public Set J;
    public final sl4 K;
    public final pu L;
    public final d46 M;
    public final gk3 N;
    public final ArrayList O;
    public Integer P;
    public final ea7 Q;
    public final ReentrantLock b;
    public final odf c;
    public kcf d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final vbf x;
    public final vb5 y;

    public xbf(Context context, ReentrantLock reentrantLock, Looper looper, sl4 sl4Var, pu puVar, ArrayList arrayList, ArrayList arrayList2, pu puVar2, int i, ArrayList arrayList3) {
        vb5 vb5Var = vb5.e;
        d46 d46Var = ycf.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.J = new HashSet();
        this.N = new gk3((byte) 19);
        this.P = null;
        qr8 qr8Var = new qr8((Object) this, (byte) 27);
        this.f = context;
        this.b = reentrantLock;
        this.c = new odf(looper, qr8Var);
        this.h = looper;
        int i2 = 0;
        this.x = new vbf(this, looper, (byte) 0);
        this.y = vb5Var;
        this.e = -1;
        this.L = puVar;
        this.I = puVar2;
        this.O = arrayList3;
        this.Q = new ea7((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            xb5 xb5Var = (xb5) obj;
            odf odfVar = this.c;
            odfVar.getClass();
            t2h.h(xb5Var);
            synchronized (odfVar.r) {
                ArrayList arrayList4 = odfVar.b;
                if (arrayList4.contains(xb5Var)) {
                    String valueOf = String.valueOf(xb5Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(xb5Var);
                }
            }
            if (odfVar.a.X0()) {
                mp9 mp9Var = odfVar.n;
                mp9Var.sendMessage(mp9Var.obtainMessage(1, xb5Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((yb5) obj2);
        }
        this.K = sl4Var;
        this.M = d46Var;
    }

    public static int g(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            rb5 rb5Var = (rb5) it.next();
            z2 |= rb5Var.w();
            z3 |= rb5Var instanceof oef;
        }
        if (z2) {
            return (z3 && z) ? 2 : 1;
        }
        return 3;
    }

    @Override // jcf
    public final void M(Bundle bundle) {
        while (true) {
            LinkedList linkedList = this.n;
            if (linkedList.isEmpty()) {
                odf odfVar = this.c;
                mp9 mp9Var = odfVar.n;
                if (Looper.myLooper() != mp9Var.getLooper()) {
                    ujd.b("onConnectionSuccess must only be called on the Handler thread");
                    return;
                }
                synchronized (odfVar.r) {
                    t2h.k(!odfVar.h);
                    mp9Var.removeMessages(1);
                    odfVar.h = true;
                    ArrayList arrayList = odfVar.c;
                    t2h.k(arrayList.isEmpty());
                    ArrayList arrayList2 = new ArrayList(odfVar.b);
                    AtomicInteger atomicInteger = odfVar.f;
                    int i = atomicInteger.get();
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        xb5 xb5Var = (xb5) obj;
                        if (!odfVar.e || !odfVar.a.X0() || atomicInteger.get() != i) {
                            break;
                        } else if (!arrayList.contains(xb5Var)) {
                            xb5Var.onConnected(bundle);
                        }
                    }
                    arrayList.clear();
                    odfVar.h = false;
                }
                return;
            }
            cj0 cj0Var = (cj0) linkedList.remove();
            pu puVar = this.I;
            zp zpVar = cj0Var.p;
            boolean containsKey = puVar.containsKey(cj0Var.o);
            String str = zpVar != null ? zpVar.c : "the API";
            StringBuilder sb = new StringBuilder(str.length() + 65);
            sb.append("GoogleApiClient is not configured to use ");
            sb.append(str);
            sb.append(" required for this call.");
            t2h.a(sb.toString(), containsKey);
            ReentrantLock reentrantLock = this.b;
            reentrantLock.lock();
            try {
                kcf kcfVar = this.d;
                if (kcfVar == null) {
                    throw new IllegalStateException("GoogleApiClient is not connected yet.");
                }
                if (this.r) {
                    LinkedList linkedList2 = this.n;
                    linkedList2.add(cj0Var);
                    while (!linkedList2.isEmpty()) {
                        cj0 cj0Var2 = (cj0) linkedList2.remove();
                        ea7 ea7Var = this.Q;
                        ((Set) ea7Var.b).add(cj0Var2);
                        cj0Var2.g.set((vcf) ea7Var.c);
                        cj0Var2.o(Status.h);
                    }
                    reentrantLock.unlock();
                } else {
                    kcfVar.b(cj0Var);
                }
            } finally {
                this.b.unlock();
            }
        }
    }

    @Override // zb5
    public final boolean a(kef kefVar) {
        kcf kcfVar = this.d;
        return kcfVar != null && kcfVar.c(kefVar);
    }

    @Override // zb5
    public final void b() {
        kcf kcfVar = this.d;
        if (kcfVar != null) {
            kcfVar.f();
        }
    }

    public final void c() {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            int i = this.e;
            Integer num = this.P;
            int i2 = 2;
            boolean z = false;
            if (i >= 0) {
                t2h.j("Sign-in mode should have been set explicitly by auto-manage.", num != null);
            } else if (num == null) {
                this.P = Integer.valueOf(g(this.I.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.P;
            t2h.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue == 3 || intValue == 1) {
                i2 = intValue;
            } else if (intValue != 2) {
                i2 = intValue;
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                sb.append("Illegal sign-in mode: ");
                sb.append(i2);
                t2h.a(sb.toString(), z);
                i(i2);
                j();
                reentrantLock.unlock();
            }
            z = true;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 22);
            sb2.append("Illegal sign-in mode: ");
            sb2.append(i2);
            t2h.a(sb2.toString(), z);
            i(i2);
            j();
            reentrantLock.unlock();
        } catch (Throwable th) {
            throw th;
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void d() {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            this.Q.M();
            kcf kcfVar = this.d;
            if (kcfVar != null) {
                kcfVar.d();
            }
            Set set = (Set) this.N.b;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((yk6) it.next()).b = null;
            }
            set.clear();
            LinkedList<cj0> linkedList = this.n;
            for (cj0 cj0Var : linkedList) {
                cj0Var.g.set(null);
                cj0Var.c();
            }
            linkedList.clear();
            if (this.d != null) {
                f();
                odf odfVar = this.c;
                odfVar.e = false;
                odfVar.f.incrementAndGet();
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            this.b.unlock();
            throw th;
        }
    }

    @Override // jcf
    public final void e(mx2 mx2Var) {
        vb5 vb5Var = this.y;
        Context context = this.f;
        int i = mx2Var.b;
        vb5Var.getClass();
        int i2 = qc5.e;
        if (!(i == 18 ? true : i == 1 ? qc5.d(context) : false)) {
            f();
        }
        if (this.r) {
            return;
        }
        odf odfVar = this.c;
        mp9 mp9Var = odfVar.n;
        if (Looper.myLooper() != mp9Var.getLooper()) {
            ujd.b("onConnectionFailure must only be called on the Handler thread");
            return;
        }
        mp9Var.removeMessages(1);
        synchronized (odfVar.r) {
            ArrayList arrayList = odfVar.d;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = odfVar.f;
            int i3 = atomicInteger.get();
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                yb5 yb5Var = (yb5) obj;
                if (!odfVar.e || atomicInteger.get() != i3) {
                    break;
                } else if (arrayList.contains(yb5Var)) {
                    yb5Var.onConnectionFailed(mx2Var);
                }
            }
        }
        odfVar.e = false;
        odfVar.f.incrementAndGet();
    }

    public final boolean f() {
        if (!this.r) {
            return false;
        }
        this.r = false;
        vbf vbfVar = this.x;
        vbfVar.removeMessages(2);
        vbfVar.removeMessages(1);
        mzb mzbVar = this.H;
        if (mzbVar != null) {
            mzbVar.b();
            this.H = null;
        }
        return true;
    }

    public final /* synthetic */ void h() {
        this.b.lock();
        try {
            if (this.r) {
                j();
            }
        } finally {
            this.b.unlock();
        }
    }

    public final void i(int i) {
        ReentrantLock reentrantLock;
        Integer num = this.P;
        if (num == null) {
            this.P = Integer.valueOf(i);
        } else if (num.intValue() != i) {
            int intValue = this.P.intValue();
            String str = intValue != 1 ? intValue != 2 ? intValue != 3 ? "UNKNOWN" : "SIGN_IN_MODE_NONE" : "SIGN_IN_MODE_OPTIONAL" : "SIGN_IN_MODE_REQUIRED";
            String str2 = i != 1 ? i != 2 ? i != 3 ? "UNKNOWN" : "SIGN_IN_MODE_NONE" : "SIGN_IN_MODE_OPTIONAL" : "SIGN_IN_MODE_REQUIRED";
            StringBuilder sb = new StringBuilder(str.length() + str2.length() + 51);
            sb.append("Cannot use sign-in mode: ");
            sb.append(str2);
            sb.append(". Mode was already set to ");
            sb.append(str);
            throw new IllegalStateException(sb.toString());
        }
        if (this.d != null) {
            return;
        }
        pu puVar = this.I;
        Iterator it = ((iu) puVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            rb5 rb5Var = (rb5) it.next();
            z |= rb5Var.w();
            z2 |= rb5Var instanceof oef;
        }
        int intValue2 = this.P.intValue();
        ArrayList arrayList = this.O;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 == 1) {
            reentrantLock = reentrantLock2;
            if (!z) {
                ujd.b("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            } else {
                if (z2) {
                    ujd.b("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
                puVar = puVar;
            }
        } else {
            if (intValue2 == 2 && z) {
                pu puVar2 = new pu(0);
                pu puVar3 = new pu(0);
                Iterator it2 = ((lu) puVar.entrySet()).iterator();
                rb5 rb5Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    rb5 rb5Var3 = (rb5) entry.getValue();
                    rb5 rb5Var4 = rb5Var3;
                    rb5Var4.getClass();
                    if (true == (rb5Var4 instanceof oef)) {
                        rb5Var2 = rb5Var3;
                    }
                    if (rb5Var3.w()) {
                        puVar2.put((xp) entry.getKey(), rb5Var3);
                    } else {
                        puVar3.put((xp) entry.getKey(), rb5Var3);
                    }
                }
                t2h.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !puVar2.isEmpty());
                pu puVar4 = new pu(0);
                pu puVar5 = new pu(0);
                pu puVar6 = this.L;
                Iterator it3 = ((nu) puVar6.keySet()).iterator();
                while (it3.hasNext()) {
                    zp zpVar = (zp) it3.next();
                    xp xpVar = zpVar.b;
                    if (puVar2.containsKey(xpVar)) {
                        puVar4.put(zpVar, (Boolean) puVar6.get(zpVar));
                    } else {
                        if (!puVar3.containsKey(xpVar)) {
                            ujd.b("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                            return;
                        }
                        puVar5.put(zpVar, (Boolean) puVar6.get(zpVar));
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    tdf tdfVar = (tdf) arrayList.get(i2);
                    zp zpVar2 = tdfVar.a;
                    if (puVar4.containsKey(zpVar2)) {
                        arrayList2.add(tdfVar);
                    } else {
                        if (!puVar5.containsKey(zpVar2)) {
                            ujd.b("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                            return;
                        }
                        arrayList3.add(tdfVar);
                    }
                }
                this.d = new xdf(this.f, this, reentrantLock2, this.h, this.y, puVar2, puVar3, this.K, this.M, rb5Var2, arrayList2, arrayList3, puVar4, puVar5);
                return;
            }
            reentrantLock = reentrantLock2;
        }
        this.d = new ccf(this.f, this, reentrantLock, this.h, this.y, puVar, this.K, this.L, this.M, arrayList, this);
    }

    public final void j() {
        this.c.e = true;
        kcf kcfVar = this.d;
        t2h.h(kcfVar);
        kcfVar.a();
    }

    @Override // jcf
    public final void s(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.H == null) {
                    try {
                        vb5 vb5Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        wbf wbfVar = new wbf(this);
                        vb5Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        mzb mzbVar = new mzb(wbfVar);
                        te.w(applicationContext, mzbVar, intentFilter, 2);
                        mzbVar.b = applicationContext;
                        if (!qc5.d(applicationContext)) {
                            wbfVar.a();
                            mzbVar.b();
                            mzbVar = null;
                        }
                        this.H = mzbVar;
                    } catch (SecurityException unused) {
                    }
                }
                vbf vbfVar = this.x;
                vbfVar.sendMessageDelayed(vbfVar.obtainMessage(1), this.s);
                vbfVar.sendMessageDelayed(vbfVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.Q.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(ea7.f);
        }
        odf odfVar = this.c;
        mp9 mp9Var = odfVar.n;
        if (Looper.myLooper() != mp9Var.getLooper()) {
            ujd.b("onUnintentionalDisconnection must only be called on the Handler thread");
            return;
        }
        mp9Var.removeMessages(1);
        synchronized (odfVar.r) {
            odfVar.h = true;
            ArrayList arrayList = odfVar.b;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = odfVar.f;
            int i2 = atomicInteger.get();
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                xb5 xb5Var = (xb5) obj;
                if (!odfVar.e || atomicInteger.get() != i2) {
                    break;
                } else if (arrayList.contains(xb5Var)) {
                    xb5Var.onConnectionSuspended(i);
                }
            }
            odfVar.c.clear();
            odfVar.h = false;
        }
        odfVar.e = false;
        odfVar.f.incrementAndGet();
        if (i == 2) {
            j();
        }
    }
}
