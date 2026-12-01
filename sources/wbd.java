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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class wbd extends b35 implements icd {
    public tlb E;
    public final os F;
    public Set G;
    public final df4 H;
    public final os I;
    public final ru5 J;
    public final eo3 K;
    public final ArrayList L;
    public Integer M;
    public final t07 N;
    public final ReentrantLock b;
    public final ndd c;
    public jcd d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final ubd x;
    public final x25 y;

    public wbd(Context context, ReentrantLock reentrantLock, Looper looper, df4 df4Var, os osVar, ArrayList arrayList, ArrayList arrayList2, os osVar2, int i, ArrayList arrayList3) {
        x25 x25Var = x25.e;
        ru5 ru5Var = xcd.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.G = new HashSet();
        this.K = new eo3((byte) 15);
        this.M = null;
        xm8 xm8Var = new xm8((Object) this, (byte) 27);
        this.f = context;
        this.b = reentrantLock;
        this.c = new ndd(looper, xm8Var);
        this.h = looper;
        int i2 = 0;
        this.x = new ubd(this, looper, (byte) 0);
        this.y = x25Var;
        this.e = -1;
        this.I = osVar;
        this.F = osVar2;
        this.L = arrayList3;
        this.N = new t07((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            z25 z25Var = (z25) obj;
            ndd nddVar = this.c;
            nddVar.getClass();
            x1f.h(z25Var);
            synchronized (nddVar.r) {
                ArrayList arrayList4 = nddVar.b;
                if (arrayList4.contains(z25Var)) {
                    String valueOf = String.valueOf(z25Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(z25Var);
                }
            }
            if (nddVar.a.t()) {
                vd9 vd9Var = nddVar.n;
                vd9Var.sendMessage(vd9Var.obtainMessage(1, z25Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((a35) obj2);
        }
        this.H = df4Var;
        this.J = ru5Var;
    }

    public static int f(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            s25 s25Var = (s25) it.next();
            z2 |= s25Var.w();
            z3 |= s25Var instanceof jed;
        }
        if (z2) {
            return (z3 && z) ? 2 : 1;
        }
        return 3;
    }

    @Override // icd
    public final void C0(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.E == null) {
                    try {
                        x25 x25Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        vbd vbdVar = new vbd(this);
                        x25Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        tlb tlbVar = new tlb(vbdVar);
                        qr.n(applicationContext, tlbVar, intentFilter);
                        tlbVar.b = applicationContext;
                        if (!r35.d(applicationContext)) {
                            vbdVar.a();
                            tlbVar.b();
                            tlbVar = null;
                        }
                        this.E = tlbVar;
                    } catch (SecurityException unused) {
                    }
                }
                ubd ubdVar = this.x;
                ubdVar.sendMessageDelayed(ubdVar.obtainMessage(1), this.s);
                ubdVar.sendMessageDelayed(ubdVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.N.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(t07.f);
        }
        ndd nddVar = this.c;
        vd9 vd9Var = nddVar.n;
        if (Looper.myLooper() != vd9Var.getLooper()) {
            rmb.g("onUnintentionalDisconnection must only be called on the Handler thread");
            return;
        }
        vd9Var.removeMessages(1);
        synchronized (nddVar.r) {
            nddVar.h = true;
            ArrayList arrayList = nddVar.b;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = nddVar.f;
            int i2 = atomicInteger.get();
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                z25 z25Var = (z25) obj;
                if (!nddVar.e || atomicInteger.get() != i2) {
                    break;
                } else if (arrayList.contains(z25Var)) {
                    z25Var.onConnectionSuspended(i);
                }
            }
            nddVar.c.clear();
            nddVar.h = false;
        }
        nddVar.e = false;
        nddVar.f.incrementAndGet();
        if (i == 2) {
            i();
        }
    }

    @Override // b35
    public final boolean a(fed fedVar) {
        jcd jcdVar = this.d;
        return jcdVar != null && jcdVar.b(fedVar);
    }

    @Override // b35
    public final void b() {
        jcd jcdVar = this.d;
        if (jcdVar != null) {
            jcdVar.f();
        }
    }

    public final void c() {
        ReentrantLock reentrantLock = this.b;
        reentrantLock.lock();
        try {
            int i = this.e;
            Integer num = this.M;
            int i2 = 2;
            boolean z = false;
            if (i >= 0) {
                x1f.j("Sign-in mode should have been set explicitly by auto-manage.", num != null);
            } else if (num == null) {
                this.M = Integer.valueOf(f(this.F.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.M;
            x1f.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue == 3 || intValue == 1) {
                i2 = intValue;
            } else if (intValue != 2) {
                i2 = intValue;
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                sb.append("Illegal sign-in mode: ");
                sb.append(i2);
                x1f.a(sb.toString(), z);
                h(i2);
                i();
                reentrantLock.unlock();
            }
            z = true;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 22);
            sb2.append("Illegal sign-in mode: ");
            sb2.append(i2);
            x1f.a(sb2.toString(), z);
            h(i2);
            i();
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
            this.N.Y();
            jcd jcdVar = this.d;
            if (jcdVar != null) {
                jcdVar.d();
            }
            Set set = (Set) this.K.b;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((eb6) it.next()).b = null;
            }
            set.clear();
            LinkedList<ug0> linkedList = this.n;
            for (ug0 ug0Var : linkedList) {
                ug0Var.g.set(null);
                ug0Var.c();
            }
            linkedList.clear();
            if (this.d != null) {
                e();
                ndd nddVar = this.c;
                nddVar.e = false;
                nddVar.f.incrementAndGet();
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            this.b.unlock();
            throw th;
        }
    }

    public final boolean e() {
        if (!this.r) {
            return false;
        }
        this.r = false;
        ubd ubdVar = this.x;
        ubdVar.removeMessages(2);
        ubdVar.removeMessages(1);
        tlb tlbVar = this.E;
        if (tlbVar != null) {
            tlbVar.b();
            this.E = null;
        }
        return true;
    }

    public final /* synthetic */ void g() {
        this.b.lock();
        try {
            if (this.r) {
                i();
            }
        } finally {
            this.b.unlock();
        }
    }

    public final void h(int i) {
        ReentrantLock reentrantLock;
        Integer num = this.M;
        if (num == null) {
            this.M = Integer.valueOf(i);
        } else if (num.intValue() != i) {
            int intValue = this.M.intValue();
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
        os osVar = this.F;
        Iterator it = ((is) osVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            s25 s25Var = (s25) it.next();
            z |= s25Var.w();
            z2 |= s25Var instanceof jed;
        }
        int intValue2 = this.M.intValue();
        ArrayList arrayList = this.L;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 == 1) {
            reentrantLock = reentrantLock2;
            if (!z) {
                rmb.g("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            } else {
                if (z2) {
                    rmb.g("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
                osVar = osVar;
            }
        } else {
            if (intValue2 == 2 && z) {
                os osVar2 = new os(0);
                os osVar3 = new os(0);
                Iterator it2 = ((ks) osVar.entrySet()).iterator();
                s25 s25Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    s25 s25Var3 = (s25) entry.getValue();
                    s25 s25Var4 = s25Var3;
                    s25Var4.getClass();
                    if (true == (s25Var4 instanceof jed)) {
                        s25Var2 = s25Var3;
                    }
                    if (s25Var3.w()) {
                        osVar2.put((wn) entry.getKey(), s25Var3);
                    } else {
                        osVar3.put((wn) entry.getKey(), s25Var3);
                    }
                }
                x1f.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !osVar2.isEmpty());
                os osVar4 = new os(0);
                os osVar5 = new os(0);
                os osVar6 = this.I;
                Iterator it3 = ((ms) osVar6.keySet()).iterator();
                while (it3.hasNext()) {
                    yn ynVar = (yn) it3.next();
                    wn wnVar = ynVar.b;
                    if (osVar2.containsKey(wnVar)) {
                        osVar4.put(ynVar, (Boolean) osVar6.get(ynVar));
                    } else {
                        if (!osVar3.containsKey(wnVar)) {
                            rmb.g("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                            return;
                        }
                        osVar5.put(ynVar, (Boolean) osVar6.get(ynVar));
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    rdd rddVar = (rdd) arrayList.get(i2);
                    yn ynVar2 = rddVar.a;
                    if (osVar4.containsKey(ynVar2)) {
                        arrayList2.add(rddVar);
                    } else {
                        if (!osVar5.containsKey(ynVar2)) {
                            rmb.g("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                            return;
                        }
                        arrayList3.add(rddVar);
                    }
                }
                this.d = new udd(this.f, this, reentrantLock2, this.h, this.y, osVar2, osVar3, this.H, this.J, s25Var2, arrayList2, arrayList3, osVar4, osVar5);
                return;
            }
            reentrantLock = reentrantLock2;
        }
        this.d = new bcd(this.f, this, reentrantLock, this.h, this.y, osVar, this.H, this.I, this.J, arrayList, this);
    }

    public final void i() {
        this.c.e = true;
        jcd jcdVar = this.d;
        x1f.h(jcdVar);
        jcdVar.a();
    }

    @Override // icd
    public final void j1(Bundle bundle) {
        while (true) {
            LinkedList linkedList = this.n;
            if (linkedList.isEmpty()) {
                ndd nddVar = this.c;
                vd9 vd9Var = nddVar.n;
                if (Looper.myLooper() != vd9Var.getLooper()) {
                    rmb.g("onConnectionSuccess must only be called on the Handler thread");
                    return;
                }
                synchronized (nddVar.r) {
                    x1f.k(!nddVar.h);
                    vd9Var.removeMessages(1);
                    nddVar.h = true;
                    ArrayList arrayList = nddVar.c;
                    x1f.k(arrayList.isEmpty());
                    ArrayList arrayList2 = new ArrayList(nddVar.b);
                    AtomicInteger atomicInteger = nddVar.f;
                    int i = atomicInteger.get();
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        z25 z25Var = (z25) obj;
                        if (!nddVar.e || !nddVar.a.t() || atomicInteger.get() != i) {
                            break;
                        } else if (!arrayList.contains(z25Var)) {
                            z25Var.onConnected(bundle);
                        }
                    }
                    arrayList.clear();
                    nddVar.h = false;
                }
                return;
            }
            ug0 ug0Var = (ug0) linkedList.remove();
            os osVar = this.F;
            yn ynVar = ug0Var.p;
            boolean containsKey = osVar.containsKey(ug0Var.o);
            String str = ynVar != null ? ynVar.c : "the API";
            StringBuilder sb = new StringBuilder(str.length() + 65);
            sb.append("GoogleApiClient is not configured to use ");
            sb.append(str);
            sb.append(" required for this call.");
            x1f.a(sb.toString(), containsKey);
            ReentrantLock reentrantLock = this.b;
            reentrantLock.lock();
            try {
                jcd jcdVar = this.d;
                if (jcdVar == null) {
                    throw new IllegalStateException("GoogleApiClient is not connected yet.");
                }
                if (this.r) {
                    LinkedList linkedList2 = this.n;
                    linkedList2.add(ug0Var);
                    while (!linkedList2.isEmpty()) {
                        ug0 ug0Var2 = (ug0) linkedList2.remove();
                        t07 t07Var = this.N;
                        ((Set) t07Var.b).add(ug0Var2);
                        ug0Var2.g.set((ucd) t07Var.c);
                        ug0Var2.o(Status.h);
                    }
                    reentrantLock.unlock();
                } else {
                    jcdVar.c(ug0Var);
                }
            } finally {
                this.b.unlock();
            }
        }
    }

    @Override // icd
    public final void v(zt2 zt2Var) {
        x25 x25Var = this.y;
        Context context = this.f;
        int i = zt2Var.b;
        x25Var.getClass();
        int i2 = r35.e;
        if (!(i == 18 ? true : i == 1 ? r35.d(context) : false)) {
            e();
        }
        if (this.r) {
            return;
        }
        ndd nddVar = this.c;
        vd9 vd9Var = nddVar.n;
        if (Looper.myLooper() != vd9Var.getLooper()) {
            rmb.g("onConnectionFailure must only be called on the Handler thread");
            return;
        }
        vd9Var.removeMessages(1);
        synchronized (nddVar.r) {
            ArrayList arrayList = nddVar.d;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = nddVar.f;
            int i3 = atomicInteger.get();
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                a35 a35Var = (a35) obj;
                if (!nddVar.e || atomicInteger.get() != i3) {
                    break;
                } else if (arrayList.contains(a35Var)) {
                    a35Var.onConnectionFailed(zt2Var);
                }
            }
        }
        nddVar.e = false;
        nddVar.f.incrementAndGet();
    }
}
