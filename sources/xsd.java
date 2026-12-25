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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class xsd extends dc5 implements jtd {
    public tzb H;
    public final ru I;
    public Set J;
    public final yl4 K;
    public final ru L;
    public final k46 M;
    public final mo4 N;
    public final ArrayList O;
    public Integer P;
    public final la7 Q;
    public final ReentrantLock b;
    public final oud c;
    public ktd d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final vsd x;
    public final zb5 y;

    public xsd(Context context, ReentrantLock reentrantLock, Looper looper, yl4 yl4Var, ru ruVar, ArrayList arrayList, ArrayList arrayList2, ru ruVar2, int i, ArrayList arrayList3) {
        zb5 zb5Var = zb5.e;
        k46 k46Var = ytd.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.J = new HashSet();
        this.N = new mo4((byte) 13);
        this.P = null;
        kc5 kc5Var = new kc5();
        kc5Var.a = this;
        this.f = context;
        this.b = reentrantLock;
        this.c = new oud(looper, kc5Var);
        this.h = looper;
        int i2 = 0;
        this.x = new vsd(this, looper, (byte) 0);
        this.y = zb5Var;
        this.e = -1;
        this.L = ruVar;
        this.I = ruVar2;
        this.O = arrayList3;
        this.Q = new la7((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            bc5 bc5Var = (bc5) obj;
            oud oudVar = this.c;
            oudVar.getClass();
            rjf.h(bc5Var);
            synchronized (oudVar.r) {
                ArrayList arrayList4 = oudVar.b;
                if (arrayList4.contains(bc5Var)) {
                    String valueOf = String.valueOf(bc5Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(bc5Var);
                }
            }
            if (oudVar.a.a()) {
                rp9 rp9Var = oudVar.n;
                rp9Var.sendMessage(rp9Var.obtainMessage(1, bc5Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((cc5) obj2);
        }
        this.K = yl4Var;
        this.M = k46Var;
    }

    public static int g(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            vb5 vb5Var = (vb5) it.next();
            z2 |= vb5Var.w();
            z3 |= vb5Var instanceof nvd;
        }
        if (z2) {
            return (z3 && z) ? 2 : 1;
        }
        return 3;
    }

    @Override // jtd
    public final void O(Bundle bundle) {
        while (true) {
            LinkedList linkedList = this.n;
            if (linkedList.isEmpty()) {
                oud oudVar = this.c;
                rp9 rp9Var = oudVar.n;
                if (Looper.myLooper() != rp9Var.getLooper()) {
                    qac.g("onConnectionSuccess must only be called on the Handler thread");
                    return;
                }
                synchronized (oudVar.r) {
                    rjf.k(!oudVar.h);
                    rp9Var.removeMessages(1);
                    oudVar.h = true;
                    ArrayList arrayList = oudVar.c;
                    rjf.k(arrayList.isEmpty());
                    ArrayList arrayList2 = new ArrayList(oudVar.b);
                    AtomicInteger atomicInteger = oudVar.f;
                    int i = atomicInteger.get();
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        bc5 bc5Var = (bc5) obj;
                        if (!oudVar.e || !oudVar.a.a() || atomicInteger.get() != i) {
                            break;
                        } else if (!arrayList.contains(bc5Var)) {
                            bc5Var.onConnected(bundle);
                        }
                    }
                    arrayList.clear();
                    oudVar.h = false;
                }
                return;
            }
            fj0 fj0Var = (fj0) linkedList.remove();
            ru ruVar = this.I;
            bq bqVar = fj0Var.p;
            boolean containsKey = ruVar.containsKey(fj0Var.o);
            String str = bqVar != null ? bqVar.c : "the API";
            StringBuilder sb = new StringBuilder(str.length() + 65);
            sb.append("GoogleApiClient is not configured to use ");
            sb.append(str);
            sb.append(" required for this call.");
            rjf.a(sb.toString(), containsKey);
            ReentrantLock reentrantLock = this.b;
            reentrantLock.lock();
            try {
                ktd ktdVar = this.d;
                if (ktdVar == null) {
                    throw new IllegalStateException("GoogleApiClient is not connected yet.");
                }
                if (this.r) {
                    LinkedList linkedList2 = this.n;
                    linkedList2.add(fj0Var);
                    while (!linkedList2.isEmpty()) {
                        fj0 fj0Var2 = (fj0) linkedList2.remove();
                        la7 la7Var = this.Q;
                        ((Set) la7Var.b).add(fj0Var2);
                        fj0Var2.g.set((vtd) la7Var.c);
                        fj0Var2.o(Status.h);
                    }
                    reentrantLock.unlock();
                } else {
                    ktdVar.c(fj0Var);
                }
            } finally {
                this.b.unlock();
            }
        }
    }

    @Override // dc5
    public final boolean a(jvd jvdVar) {
        ktd ktdVar = this.d;
        return ktdVar != null && ktdVar.a(jvdVar);
    }

    @Override // dc5
    public final void b() {
        ktd ktdVar = this.d;
        if (ktdVar != null) {
            ktdVar.f();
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
                rjf.j("Sign-in mode should have been set explicitly by auto-manage.", num != null);
            } else if (num == null) {
                this.P = Integer.valueOf(g(this.I.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.P;
            rjf.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue == 3 || intValue == 1) {
                i2 = intValue;
            } else if (intValue != 2) {
                i2 = intValue;
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                sb.append("Illegal sign-in mode: ");
                sb.append(i2);
                rjf.a(sb.toString(), z);
                i(i2);
                k();
                reentrantLock.unlock();
            }
            z = true;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 22);
            sb2.append("Illegal sign-in mode: ");
            sb2.append(i2);
            rjf.a(sb2.toString(), z);
            i(i2);
            k();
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
            this.Q.U();
            ktd ktdVar = this.d;
            if (ktdVar != null) {
                ktdVar.d();
            }
            Set set = (Set) this.N.b;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((el6) it.next()).b = null;
            }
            set.clear();
            LinkedList<fj0> linkedList = this.n;
            for (fj0 fj0Var : linkedList) {
                fj0Var.g.set(null);
                fj0Var.c();
            }
            linkedList.clear();
            if (this.d != null) {
                e();
                oud oudVar = this.c;
                oudVar.e = false;
                oudVar.f.incrementAndGet();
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
        vsd vsdVar = this.x;
        vsdVar.removeMessages(2);
        vsdVar.removeMessages(1);
        tzb tzbVar = this.H;
        if (tzbVar != null) {
            tzbVar.b();
            this.H = null;
        }
        return true;
    }

    @Override // jtd
    public final void f(tx2 tx2Var) {
        zb5 zb5Var = this.y;
        Context context = this.f;
        int i = tx2Var.b;
        zb5Var.getClass();
        int i2 = uc5.e;
        if (!(i == 18 ? true : i == 1 ? uc5.d(context) : false)) {
            e();
        }
        if (this.r) {
            return;
        }
        oud oudVar = this.c;
        rp9 rp9Var = oudVar.n;
        if (Looper.myLooper() != rp9Var.getLooper()) {
            qac.g("onConnectionFailure must only be called on the Handler thread");
            return;
        }
        rp9Var.removeMessages(1);
        synchronized (oudVar.r) {
            ArrayList arrayList = oudVar.d;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = oudVar.f;
            int i3 = atomicInteger.get();
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                cc5 cc5Var = (cc5) obj;
                if (!oudVar.e || atomicInteger.get() != i3) {
                    break;
                } else if (arrayList.contains(cc5Var)) {
                    cc5Var.onConnectionFailed(tx2Var);
                }
            }
        }
        oudVar.e = false;
        oudVar.f.incrementAndGet();
    }

    public final /* synthetic */ void h() {
        this.b.lock();
        try {
            if (this.r) {
                k();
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
        ru ruVar = this.I;
        Iterator it = ((ku) ruVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            vb5 vb5Var = (vb5) it.next();
            z |= vb5Var.w();
            z2 |= vb5Var instanceof nvd;
        }
        int intValue2 = this.P.intValue();
        ArrayList arrayList = this.O;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 == 1) {
            reentrantLock = reentrantLock2;
            if (!z) {
                qac.g("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            } else {
                if (z2) {
                    qac.g("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
                ruVar = ruVar;
            }
        } else {
            if (intValue2 == 2 && z) {
                ru ruVar2 = new ru(0);
                ru ruVar3 = new ru(0);
                Iterator it2 = ((nu) ruVar.entrySet()).iterator();
                vb5 vb5Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    vb5 vb5Var3 = (vb5) entry.getValue();
                    vb5 vb5Var4 = vb5Var3;
                    vb5Var4.getClass();
                    if (true == (vb5Var4 instanceof nvd)) {
                        vb5Var2 = vb5Var3;
                    }
                    if (vb5Var3.w()) {
                        ruVar2.put((zp) entry.getKey(), vb5Var3);
                    } else {
                        ruVar3.put((zp) entry.getKey(), vb5Var3);
                    }
                }
                rjf.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !ruVar2.isEmpty());
                ru ruVar4 = new ru(0);
                ru ruVar5 = new ru(0);
                ru ruVar6 = this.L;
                Iterator it3 = ((pu) ruVar6.keySet()).iterator();
                while (it3.hasNext()) {
                    bq bqVar = (bq) it3.next();
                    zp zpVar = bqVar.b;
                    if (ruVar2.containsKey(zpVar)) {
                        ruVar4.put(bqVar, (Boolean) ruVar6.get(bqVar));
                    } else {
                        if (!ruVar3.containsKey(zpVar)) {
                            qac.g("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                            return;
                        }
                        ruVar5.put(bqVar, (Boolean) ruVar6.get(bqVar));
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    tud tudVar = (tud) arrayList.get(i2);
                    bq bqVar2 = tudVar.a;
                    if (ruVar4.containsKey(bqVar2)) {
                        arrayList2.add(tudVar);
                    } else {
                        if (!ruVar5.containsKey(bqVar2)) {
                            qac.g("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                            return;
                        }
                        arrayList3.add(tudVar);
                    }
                }
                this.d = new xud(this.f, this, reentrantLock2, this.h, this.y, ruVar2, ruVar3, this.K, this.M, vb5Var2, arrayList2, arrayList3, ruVar4, ruVar5);
                return;
            }
            reentrantLock = reentrantLock2;
        }
        this.d = new ctd(this.f, this, reentrantLock, this.h, this.y, ruVar, this.K, this.L, this.M, arrayList, this);
    }

    @Override // jtd
    public final void j(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.H == null) {
                    try {
                        zb5 zb5Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        wsd wsdVar = new wsd(this);
                        zb5Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        tzb tzbVar = new tzb(wsdVar);
                        ue.w(applicationContext, tzbVar, intentFilter, 2);
                        tzbVar.b = applicationContext;
                        if (!uc5.d(applicationContext)) {
                            wsdVar.a();
                            tzbVar.b();
                            tzbVar = null;
                        }
                        this.H = tzbVar;
                    } catch (SecurityException unused) {
                    }
                }
                vsd vsdVar = this.x;
                vsdVar.sendMessageDelayed(vsdVar.obtainMessage(1), this.s);
                vsdVar.sendMessageDelayed(vsdVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.Q.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(la7.f);
        }
        oud oudVar = this.c;
        rp9 rp9Var = oudVar.n;
        if (Looper.myLooper() != rp9Var.getLooper()) {
            qac.g("onUnintentionalDisconnection must only be called on the Handler thread");
            return;
        }
        rp9Var.removeMessages(1);
        synchronized (oudVar.r) {
            oudVar.h = true;
            ArrayList arrayList = oudVar.b;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = oudVar.f;
            int i2 = atomicInteger.get();
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                bc5 bc5Var = (bc5) obj;
                if (!oudVar.e || atomicInteger.get() != i2) {
                    break;
                } else if (arrayList.contains(bc5Var)) {
                    bc5Var.onConnectionSuspended(i);
                }
            }
            oudVar.c.clear();
            oudVar.h = false;
        }
        oudVar.e = false;
        oudVar.f.incrementAndGet();
        if (i == 2) {
            k();
        }
    }

    public final void k() {
        this.c.e = true;
        ktd ktdVar = this.d;
        rjf.h(ktdVar);
        ktdVar.b();
    }
}
