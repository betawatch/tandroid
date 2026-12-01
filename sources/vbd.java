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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class vbd extends c35 implements hcd {
    public slb E;
    public final os F;
    public Set G;
    public final ef4 H;
    public final os I;
    public final su5 J;
    public final fo3 K;
    public final ArrayList L;
    public Integer M;
    public final u07 N;
    public final ReentrantLock b;
    public final mdd c;
    public icd d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final tbd x;
    public final y25 y;

    public vbd(Context context, ReentrantLock reentrantLock, Looper looper, ef4 ef4Var, os osVar, ArrayList arrayList, ArrayList arrayList2, os osVar2, int i, ArrayList arrayList3) {
        y25 y25Var = y25.e;
        su5 su5Var = wcd.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.G = new HashSet();
        this.K = new fo3((byte) 15);
        this.M = null;
        wm8 wm8Var = new wm8((Object) this, (byte) 27);
        this.f = context;
        this.b = reentrantLock;
        this.c = new mdd(looper, wm8Var);
        this.h = looper;
        int i2 = 0;
        this.x = new tbd(this, looper, (byte) 0);
        this.y = y25Var;
        this.e = -1;
        this.I = osVar;
        this.F = osVar2;
        this.L = arrayList3;
        this.N = new u07((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            a35 a35Var = (a35) obj;
            mdd mddVar = this.c;
            mddVar.getClass();
            w1f.h(a35Var);
            synchronized (mddVar.r) {
                ArrayList arrayList4 = mddVar.b;
                if (arrayList4.contains(a35Var)) {
                    String valueOf = String.valueOf(a35Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(a35Var);
                }
            }
            if (mddVar.a.t()) {
                ud9 ud9Var = mddVar.n;
                ud9Var.sendMessage(ud9Var.obtainMessage(1, a35Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((b35) obj2);
        }
        this.H = ef4Var;
        this.J = su5Var;
    }

    public static int f(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            t25 t25Var = (t25) it.next();
            z2 |= t25Var.w();
            z3 |= t25Var instanceof ied;
        }
        if (z2) {
            return (z3 && z) ? 2 : 1;
        }
        return 3;
    }

    @Override // hcd
    public final void C0(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.E == null) {
                    try {
                        y25 y25Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        ubd ubdVar = new ubd(this);
                        y25Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        slb slbVar = new slb(ubdVar);
                        qr.n(applicationContext, slbVar, intentFilter);
                        slbVar.b = applicationContext;
                        if (!s35.d(applicationContext)) {
                            ubdVar.a();
                            slbVar.b();
                            slbVar = null;
                        }
                        this.E = slbVar;
                    } catch (SecurityException unused) {
                    }
                }
                tbd tbdVar = this.x;
                tbdVar.sendMessageDelayed(tbdVar.obtainMessage(1), this.s);
                tbdVar.sendMessageDelayed(tbdVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.N.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(u07.f);
        }
        mdd mddVar = this.c;
        ud9 ud9Var = mddVar.n;
        if (Looper.myLooper() != ud9Var.getLooper()) {
            qmb.g("onUnintentionalDisconnection must only be called on the Handler thread");
            return;
        }
        ud9Var.removeMessages(1);
        synchronized (mddVar.r) {
            mddVar.h = true;
            ArrayList arrayList = mddVar.b;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = mddVar.f;
            int i2 = atomicInteger.get();
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                a35 a35Var = (a35) obj;
                if (!mddVar.e || atomicInteger.get() != i2) {
                    break;
                } else if (arrayList.contains(a35Var)) {
                    a35Var.onConnectionSuspended(i);
                }
            }
            mddVar.c.clear();
            mddVar.h = false;
        }
        mddVar.e = false;
        mddVar.f.incrementAndGet();
        if (i == 2) {
            i();
        }
    }

    @Override // c35
    public final boolean a(eed eedVar) {
        icd icdVar = this.d;
        return icdVar != null && icdVar.b(eedVar);
    }

    @Override // c35
    public final void b() {
        icd icdVar = this.d;
        if (icdVar != null) {
            icdVar.f();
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
                w1f.j("Sign-in mode should have been set explicitly by auto-manage.", num != null);
            } else if (num == null) {
                this.M = Integer.valueOf(f(this.F.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.M;
            w1f.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue == 3 || intValue == 1) {
                i2 = intValue;
            } else if (intValue != 2) {
                i2 = intValue;
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                sb.append("Illegal sign-in mode: ");
                sb.append(i2);
                w1f.a(sb.toString(), z);
                h(i2);
                i();
                reentrantLock.unlock();
            }
            z = true;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 22);
            sb2.append("Illegal sign-in mode: ");
            sb2.append(i2);
            w1f.a(sb2.toString(), z);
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
            icd icdVar = this.d;
            if (icdVar != null) {
                icdVar.d();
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
                mdd mddVar = this.c;
                mddVar.e = false;
                mddVar.f.incrementAndGet();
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
        tbd tbdVar = this.x;
        tbdVar.removeMessages(2);
        tbdVar.removeMessages(1);
        slb slbVar = this.E;
        if (slbVar != null) {
            slbVar.b();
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
            t25 t25Var = (t25) it.next();
            z |= t25Var.w();
            z2 |= t25Var instanceof ied;
        }
        int intValue2 = this.M.intValue();
        ArrayList arrayList = this.L;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 == 1) {
            reentrantLock = reentrantLock2;
            if (!z) {
                qmb.g("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            } else {
                if (z2) {
                    qmb.g("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
                osVar = osVar;
            }
        } else {
            if (intValue2 == 2 && z) {
                os osVar2 = new os(0);
                os osVar3 = new os(0);
                Iterator it2 = ((ks) osVar.entrySet()).iterator();
                t25 t25Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    t25 t25Var3 = (t25) entry.getValue();
                    t25 t25Var4 = t25Var3;
                    t25Var4.getClass();
                    if (true == (t25Var4 instanceof ied)) {
                        t25Var2 = t25Var3;
                    }
                    if (t25Var3.w()) {
                        osVar2.put((wn) entry.getKey(), t25Var3);
                    } else {
                        osVar3.put((wn) entry.getKey(), t25Var3);
                    }
                }
                w1f.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !osVar2.isEmpty());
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
                            qmb.g("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                            return;
                        }
                        osVar5.put(ynVar, (Boolean) osVar6.get(ynVar));
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    qdd qddVar = (qdd) arrayList.get(i2);
                    yn ynVar2 = qddVar.a;
                    if (osVar4.containsKey(ynVar2)) {
                        arrayList2.add(qddVar);
                    } else {
                        if (!osVar5.containsKey(ynVar2)) {
                            qmb.g("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                            return;
                        }
                        arrayList3.add(qddVar);
                    }
                }
                this.d = new tdd(this.f, this, reentrantLock2, this.h, this.y, osVar2, osVar3, this.H, this.J, t25Var2, arrayList2, arrayList3, osVar4, osVar5);
                return;
            }
            reentrantLock = reentrantLock2;
        }
        this.d = new acd(this.f, this, reentrantLock, this.h, this.y, osVar, this.H, this.I, this.J, arrayList, this);
    }

    public final void i() {
        this.c.e = true;
        icd icdVar = this.d;
        w1f.h(icdVar);
        icdVar.a();
    }

    @Override // hcd
    public final void j1(Bundle bundle) {
        while (true) {
            LinkedList linkedList = this.n;
            if (linkedList.isEmpty()) {
                mdd mddVar = this.c;
                ud9 ud9Var = mddVar.n;
                if (Looper.myLooper() != ud9Var.getLooper()) {
                    qmb.g("onConnectionSuccess must only be called on the Handler thread");
                    return;
                }
                synchronized (mddVar.r) {
                    w1f.k(!mddVar.h);
                    ud9Var.removeMessages(1);
                    mddVar.h = true;
                    ArrayList arrayList = mddVar.c;
                    w1f.k(arrayList.isEmpty());
                    ArrayList arrayList2 = new ArrayList(mddVar.b);
                    AtomicInteger atomicInteger = mddVar.f;
                    int i = atomicInteger.get();
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        a35 a35Var = (a35) obj;
                        if (!mddVar.e || !mddVar.a.t() || atomicInteger.get() != i) {
                            break;
                        } else if (!arrayList.contains(a35Var)) {
                            a35Var.onConnected(bundle);
                        }
                    }
                    arrayList.clear();
                    mddVar.h = false;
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
            w1f.a(sb.toString(), containsKey);
            ReentrantLock reentrantLock = this.b;
            reentrantLock.lock();
            try {
                icd icdVar = this.d;
                if (icdVar == null) {
                    throw new IllegalStateException("GoogleApiClient is not connected yet.");
                }
                if (this.r) {
                    LinkedList linkedList2 = this.n;
                    linkedList2.add(ug0Var);
                    while (!linkedList2.isEmpty()) {
                        ug0 ug0Var2 = (ug0) linkedList2.remove();
                        u07 u07Var = this.N;
                        ((Set) u07Var.b).add(ug0Var2);
                        ug0Var2.g.set((tcd) u07Var.c);
                        ug0Var2.o(Status.h);
                    }
                    reentrantLock.unlock();
                } else {
                    icdVar.c(ug0Var);
                }
            } finally {
                this.b.unlock();
            }
        }
    }

    @Override // hcd
    public final void v(zt2 zt2Var) {
        y25 y25Var = this.y;
        Context context = this.f;
        int i = zt2Var.b;
        y25Var.getClass();
        int i2 = s35.e;
        if (!(i == 18 ? true : i == 1 ? s35.d(context) : false)) {
            e();
        }
        if (this.r) {
            return;
        }
        mdd mddVar = this.c;
        ud9 ud9Var = mddVar.n;
        if (Looper.myLooper() != ud9Var.getLooper()) {
            qmb.g("onConnectionFailure must only be called on the Handler thread");
            return;
        }
        ud9Var.removeMessages(1);
        synchronized (mddVar.r) {
            ArrayList arrayList = mddVar.d;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = mddVar.f;
            int i3 = atomicInteger.get();
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                b35 b35Var = (b35) obj;
                if (!mddVar.e || atomicInteger.get() != i3) {
                    break;
                } else if (arrayList.contains(b35Var)) {
                    b35Var.onConnectionFailed(zt2Var);
                }
            }
        }
        mddVar.e = false;
        mddVar.f.incrementAndGet();
    }
}
