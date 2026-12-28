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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class w3g extends y75 implements i4g {
    public vob H;
    public final bu I;
    public Set J;
    public final ai4 K;
    public final bu L;
    public final ry5 M;
    public final yd3 N;
    public final ArrayList O;
    public Integer P;
    public final v37 Q;
    public final ReentrantLock b;
    public final n5g c;
    public j4g d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final u3g x;
    public final u75 y;

    public w3g(Context context, ReentrantLock reentrantLock, Looper looper, ai4 ai4Var, bu buVar, ArrayList arrayList, ArrayList arrayList2, bu buVar2, int i, ArrayList arrayList3) {
        u75 u75Var = u75.e;
        ry5 ry5Var = x4g.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.J = new HashSet();
        this.N = new yd3();
        this.P = null;
        afe afeVar = new afe(this, (byte) 8);
        this.f = context;
        this.b = reentrantLock;
        this.c = new n5g(looper, afeVar);
        this.h = looper;
        int i2 = 0;
        this.x = new u3g(this, looper, (byte) 0);
        this.y = u75Var;
        this.e = -1;
        this.L = buVar;
        this.I = buVar2;
        this.O = arrayList3;
        this.Q = new v37((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            w75 w75Var = (w75) obj;
            n5g n5gVar = this.c;
            n5gVar.getClass();
            dvh.h(w75Var);
            synchronized (n5gVar.r) {
                ArrayList arrayList4 = n5gVar.b;
                if (arrayList4.contains(w75Var)) {
                    String valueOf = String.valueOf(w75Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(w75Var);
                }
            }
            if (n5gVar.a.c()) {
                gh9 gh9Var = n5gVar.n;
                gh9Var.sendMessage(gh9Var.obtainMessage(1, w75Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((x75) obj2);
        }
        this.K = ai4Var;
        this.M = ry5Var;
    }

    public static int f(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            p75 p75Var = (p75) it.next();
            z2 |= p75Var.w();
            z3 |= p75Var instanceof l6g;
        }
        if (z2) {
            return (z3 && z) ? 2 : 1;
        }
        return 3;
    }

    @Override // i4g
    public final void I(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.H == null) {
                    try {
                        u75 u75Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        v3g v3gVar = new v3g(this);
                        u75Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        vob vobVar = new vob(v3gVar);
                        pe.w(applicationContext, vobVar, intentFilter, 2);
                        vobVar.b = applicationContext;
                        if (!o85.d(applicationContext)) {
                            v3gVar.a();
                            vobVar.b();
                            vobVar = null;
                        }
                        this.H = vobVar;
                    } catch (SecurityException unused) {
                    }
                }
                u3g u3gVar = this.x;
                u3gVar.sendMessageDelayed(u3gVar.obtainMessage(1), this.s);
                u3gVar.sendMessageDelayed(u3gVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.Q.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(v37.f);
        }
        n5g n5gVar = this.c;
        gh9 gh9Var = n5gVar.n;
        if (Looper.myLooper() != gh9Var.getLooper()) {
            vce.b("onUnintentionalDisconnection must only be called on the Handler thread");
            return;
        }
        gh9Var.removeMessages(1);
        synchronized (n5gVar.r) {
            n5gVar.h = true;
            ArrayList arrayList = n5gVar.b;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = n5gVar.f;
            int i2 = atomicInteger.get();
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                w75 w75Var = (w75) obj;
                if (!n5gVar.e || atomicInteger.get() != i2) {
                    break;
                } else if (arrayList.contains(w75Var)) {
                    w75Var.onConnectionSuspended(i);
                }
            }
            n5gVar.c.clear();
            n5gVar.h = false;
        }
        n5gVar.e = false;
        n5gVar.f.incrementAndGet();
        if (i == 2) {
            j();
        }
    }

    @Override // y75
    public final boolean a(h6g h6gVar) {
        j4g j4gVar = this.d;
        return j4gVar != null && j4gVar.a(h6gVar);
    }

    @Override // i4g
    public final void a0(Bundle bundle) {
        while (true) {
            LinkedList linkedList = this.n;
            if (linkedList.isEmpty()) {
                n5g n5gVar = this.c;
                gh9 gh9Var = n5gVar.n;
                if (Looper.myLooper() != gh9Var.getLooper()) {
                    vce.b("onConnectionSuccess must only be called on the Handler thread");
                    return;
                }
                synchronized (n5gVar.r) {
                    dvh.k(!n5gVar.h);
                    gh9Var.removeMessages(1);
                    n5gVar.h = true;
                    ArrayList arrayList = n5gVar.c;
                    dvh.k(arrayList.isEmpty());
                    ArrayList arrayList2 = new ArrayList(n5gVar.b);
                    AtomicInteger atomicInteger = n5gVar.f;
                    int i = atomicInteger.get();
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        w75 w75Var = (w75) obj;
                        if (!n5gVar.e || !n5gVar.a.c() || atomicInteger.get() != i) {
                            break;
                        } else if (!arrayList.contains(w75Var)) {
                            w75Var.onConnected(bundle);
                        }
                    }
                    arrayList.clear();
                    n5gVar.h = false;
                }
                return;
            }
            ji0 ji0Var = (ji0) linkedList.remove();
            bu buVar = this.I;
            mp mpVar = ji0Var.p;
            boolean containsKey = buVar.containsKey(ji0Var.o);
            String str = mpVar != null ? mpVar.c : "the API";
            StringBuilder sb = new StringBuilder(str.length() + 65);
            sb.append("GoogleApiClient is not configured to use ");
            sb.append(str);
            sb.append(" required for this call.");
            dvh.a(sb.toString(), containsKey);
            ReentrantLock reentrantLock = this.b;
            reentrantLock.lock();
            try {
                j4g j4gVar = this.d;
                if (j4gVar == null) {
                    throw new IllegalStateException("GoogleApiClient is not connected yet.");
                }
                if (this.r) {
                    LinkedList linkedList2 = this.n;
                    linkedList2.add(ji0Var);
                    while (!linkedList2.isEmpty()) {
                        ji0 ji0Var2 = (ji0) linkedList2.remove();
                        v37 v37Var = this.Q;
                        ((Set) v37Var.b).add(ji0Var2);
                        ji0Var2.g.set((u4g) v37Var.c);
                        ji0Var2.o(Status.h);
                    }
                    reentrantLock.unlock();
                } else {
                    j4gVar.e(ji0Var);
                }
            } finally {
                this.b.unlock();
            }
        }
    }

    @Override // y75
    public final void b() {
        j4g j4gVar = this.d;
        if (j4gVar != null) {
            j4gVar.f();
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
                dvh.j("Sign-in mode should have been set explicitly by auto-manage.", num != null);
            } else if (num == null) {
                this.P = Integer.valueOf(f(this.I.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.P;
            dvh.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue == 3 || intValue == 1) {
                i2 = intValue;
            } else if (intValue != 2) {
                i2 = intValue;
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                sb.append("Illegal sign-in mode: ");
                sb.append(i2);
                dvh.a(sb.toString(), z);
                i(i2);
                j();
                reentrantLock.unlock();
            }
            z = true;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 22);
            sb2.append("Illegal sign-in mode: ");
            sb2.append(i2);
            dvh.a(sb2.toString(), z);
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
            j4g j4gVar = this.d;
            if (j4gVar != null) {
                j4gVar.b();
            }
            Set set = (Set) this.N.b;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((ve6) it.next()).b = null;
            }
            set.clear();
            LinkedList<ji0> linkedList = this.n;
            for (ji0 ji0Var : linkedList) {
                ji0Var.g.set(null);
                ji0Var.c();
            }
            linkedList.clear();
            if (this.d != null) {
                e();
                n5g n5gVar = this.c;
                n5gVar.e = false;
                n5gVar.f.incrementAndGet();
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
        u3g u3gVar = this.x;
        u3gVar.removeMessages(2);
        u3gVar.removeMessages(1);
        vob vobVar = this.H;
        if (vobVar != null) {
            vobVar.b();
            this.H = null;
        }
        return true;
    }

    public final /* synthetic */ void g() {
        this.b.lock();
        try {
            if (this.r) {
                j();
            }
        } finally {
            this.b.unlock();
        }
    }

    @Override // i4g
    public final void h(vu2 vu2Var) {
        u75 u75Var = this.y;
        Context context = this.f;
        int i = vu2Var.b;
        u75Var.getClass();
        int i2 = o85.e;
        if (!(i == 18 ? true : i == 1 ? o85.d(context) : false)) {
            e();
        }
        if (this.r) {
            return;
        }
        n5g n5gVar = this.c;
        gh9 gh9Var = n5gVar.n;
        if (Looper.myLooper() != gh9Var.getLooper()) {
            vce.b("onConnectionFailure must only be called on the Handler thread");
            return;
        }
        gh9Var.removeMessages(1);
        synchronized (n5gVar.r) {
            ArrayList arrayList = n5gVar.d;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = n5gVar.f;
            int i3 = atomicInteger.get();
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                x75 x75Var = (x75) obj;
                if (!n5gVar.e || atomicInteger.get() != i3) {
                    break;
                } else if (arrayList.contains(x75Var)) {
                    x75Var.onConnectionFailed(vu2Var);
                }
            }
        }
        n5gVar.e = false;
        n5gVar.f.incrementAndGet();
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
        bu buVar = this.I;
        Iterator it = ((ut) buVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            p75 p75Var = (p75) it.next();
            z |= p75Var.w();
            z2 |= p75Var instanceof l6g;
        }
        int intValue2 = this.P.intValue();
        ArrayList arrayList = this.O;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 == 1) {
            reentrantLock = reentrantLock2;
            if (!z) {
                vce.b("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            } else {
                if (z2) {
                    vce.b("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
                buVar = buVar;
            }
        } else {
            if (intValue2 == 2 && z) {
                bu buVar2 = new bu(0);
                bu buVar3 = new bu(0);
                Iterator it2 = ((xt) buVar.entrySet()).iterator();
                p75 p75Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    p75 p75Var3 = (p75) entry.getValue();
                    p75 p75Var4 = p75Var3;
                    p75Var4.getClass();
                    if (true == (p75Var4 instanceof l6g)) {
                        p75Var2 = p75Var3;
                    }
                    if (p75Var3.w()) {
                        buVar2.put((kp) entry.getKey(), p75Var3);
                    } else {
                        buVar3.put((kp) entry.getKey(), p75Var3);
                    }
                }
                dvh.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !buVar2.isEmpty());
                bu buVar4 = new bu(0);
                bu buVar5 = new bu(0);
                bu buVar6 = this.L;
                Iterator it3 = ((zt) buVar6.keySet()).iterator();
                while (it3.hasNext()) {
                    mp mpVar = (mp) it3.next();
                    kp kpVar = mpVar.b;
                    if (buVar2.containsKey(kpVar)) {
                        buVar4.put(mpVar, (Boolean) buVar6.get(mpVar));
                    } else {
                        if (!buVar3.containsKey(kpVar)) {
                            vce.b("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                            return;
                        }
                        buVar5.put(mpVar, (Boolean) buVar6.get(mpVar));
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    s5g s5gVar = (s5g) arrayList.get(i2);
                    mp mpVar2 = s5gVar.a;
                    if (buVar4.containsKey(mpVar2)) {
                        arrayList2.add(s5gVar);
                    } else {
                        if (!buVar5.containsKey(mpVar2)) {
                            vce.b("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                            return;
                        }
                        arrayList3.add(s5gVar);
                    }
                }
                this.d = new w5g(this.f, this, reentrantLock2, this.h, this.y, buVar2, buVar3, this.K, this.M, p75Var2, arrayList2, arrayList3, buVar4, buVar5);
                return;
            }
            reentrantLock = reentrantLock2;
        }
        this.d = new b4g(this.f, this, reentrantLock, this.h, this.y, buVar, this.K, this.L, this.M, arrayList, this);
    }

    public final void j() {
        this.c.e = true;
        j4g j4gVar = this.d;
        dvh.h(j4gVar);
        j4gVar.d();
    }
}
