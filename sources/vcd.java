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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class vcd extends w35 implements hdd {
    public mmb E;
    public final bt F;
    public Set G;
    public final zf4 H;
    public final bt I;
    public final mv5 J;
    public final zo3 K;
    public final ArrayList L;
    public Integer M;
    public final n17 N;
    public final ReentrantLock b;
    public final med c;
    public idd d;
    public final int e;
    public final Context f;
    public final Looper h;
    public final LinkedList n;
    public volatile boolean r;
    public final int s;
    public final short w;
    public final tcd x;
    public final s35 y;

    public vcd(Context context, ReentrantLock reentrantLock, Looper looper, zf4 zf4Var, bt btVar, ArrayList arrayList, ArrayList arrayList2, bt btVar2, int i, ArrayList arrayList3) {
        s35 s35Var = s35.e;
        mv5 mv5Var = wdd.a;
        this.d = null;
        this.n = new LinkedList();
        this.s = 120000;
        this.w = (short) 5000;
        this.G = new HashSet();
        this.K = new zo3((byte) 13);
        this.M = null;
        yc9 yc9Var = new yc9((Object) this, (byte) 20);
        this.f = context;
        this.b = reentrantLock;
        this.c = new med(looper, yc9Var);
        this.h = looper;
        int i2 = 0;
        this.x = new tcd(this, looper, (byte) 0);
        this.y = s35Var;
        this.e = -1;
        this.I = btVar;
        this.F = btVar2;
        this.L = arrayList3;
        this.N = new n17((byte) 2);
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            u35 u35Var = (u35) obj;
            med medVar = this.c;
            medVar.getClass();
            v2f.h(u35Var);
            synchronized (medVar.r) {
                ArrayList arrayList4 = medVar.b;
                if (arrayList4.contains(u35Var)) {
                    String valueOf = String.valueOf(u35Var);
                    StringBuilder sb = new StringBuilder(valueOf.length() + 62);
                    sb.append("registerConnectionCallbacks(): listener ");
                    sb.append(valueOf);
                    sb.append(" is already registered");
                    Log.w("GmsClientEvents", sb.toString());
                } else {
                    arrayList4.add(u35Var);
                }
            }
            if (medVar.a.p()) {
                le9 le9Var = medVar.n;
                le9Var.sendMessage(le9Var.obtainMessage(1, u35Var));
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            this.c.a((v35) obj2);
        }
        this.H = zf4Var;
        this.J = mv5Var;
    }

    public static int g(Collection collection, boolean z) {
        Iterator it = collection.iterator();
        boolean z2 = false;
        boolean z3 = false;
        while (it.hasNext()) {
            n35 n35Var = (n35) it.next();
            z2 |= n35Var.w();
            z3 |= n35Var instanceof jfd;
        }
        if (z2) {
            return (z3 && z) ? 2 : 1;
        }
        return 3;
    }

    @Override // w35
    public final boolean a(ffd ffdVar) {
        idd iddVar = this.d;
        return iddVar != null && iddVar.b(ffdVar);
    }

    @Override // w35
    public final void b() {
        idd iddVar = this.d;
        if (iddVar != null) {
            iddVar.f();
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
                v2f.j("Sign-in mode should have been set explicitly by auto-manage.", num != null);
            } else if (num == null) {
                this.M = Integer.valueOf(g(this.F.values(), false));
            } else if (num.intValue() == 2) {
                throw new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
            Integer num2 = this.M;
            v2f.h(num2);
            int intValue = num2.intValue();
            reentrantLock.lock();
            if (intValue == 3 || intValue == 1) {
                i2 = intValue;
            } else if (intValue != 2) {
                i2 = intValue;
                StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
                sb.append("Illegal sign-in mode: ");
                sb.append(i2);
                v2f.a(sb.toString(), z);
                i(i2);
                j();
                reentrantLock.unlock();
            }
            z = true;
            StringBuilder sb2 = new StringBuilder(String.valueOf(i2).length() + 22);
            sb2.append("Illegal sign-in mode: ");
            sb2.append(i2);
            v2f.a(sb2.toString(), z);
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
            this.N.Y();
            idd iddVar = this.d;
            if (iddVar != null) {
                iddVar.d();
            }
            Set set = (Set) this.K.b;
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((yb6) it.next()).b = null;
            }
            set.clear();
            LinkedList<hh0> linkedList = this.n;
            for (hh0 hh0Var : linkedList) {
                hh0Var.g.set(null);
                hh0Var.c();
            }
            linkedList.clear();
            if (this.d != null) {
                e();
                med medVar = this.c;
                medVar.e = false;
                medVar.f.incrementAndGet();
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
        tcd tcdVar = this.x;
        tcdVar.removeMessages(2);
        tcdVar.removeMessages(1);
        mmb mmbVar = this.E;
        if (mmbVar != null) {
            mmbVar.b();
            this.E = null;
        }
        return true;
    }

    @Override // hdd
    public final void f(ru2 ru2Var) {
        s35 s35Var = this.y;
        Context context = this.f;
        int i = ru2Var.b;
        s35Var.getClass();
        int i2 = m45.e;
        if (!(i == 18 ? true : i == 1 ? m45.d(context) : false)) {
            e();
        }
        if (this.r) {
            return;
        }
        med medVar = this.c;
        le9 le9Var = medVar.n;
        if (Looper.myLooper() != le9Var.getLooper()) {
            knb.g("onConnectionFailure must only be called on the Handler thread");
            return;
        }
        le9Var.removeMessages(1);
        synchronized (medVar.r) {
            ArrayList arrayList = medVar.d;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = medVar.f;
            int i3 = atomicInteger.get();
            int size = arrayList2.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                v35 v35Var = (v35) obj;
                if (!medVar.e || atomicInteger.get() != i3) {
                    break;
                } else if (arrayList.contains(v35Var)) {
                    v35Var.onConnectionFailed(ru2Var);
                }
            }
        }
        medVar.e = false;
        medVar.f.incrementAndGet();
    }

    @Override // hdd
    public final void g1(Bundle bundle) {
        while (true) {
            LinkedList linkedList = this.n;
            if (linkedList.isEmpty()) {
                med medVar = this.c;
                le9 le9Var = medVar.n;
                if (Looper.myLooper() != le9Var.getLooper()) {
                    knb.g("onConnectionSuccess must only be called on the Handler thread");
                    return;
                }
                synchronized (medVar.r) {
                    v2f.k(!medVar.h);
                    le9Var.removeMessages(1);
                    medVar.h = true;
                    ArrayList arrayList = medVar.c;
                    v2f.k(arrayList.isEmpty());
                    ArrayList arrayList2 = new ArrayList(medVar.b);
                    AtomicInteger atomicInteger = medVar.f;
                    int i = atomicInteger.get();
                    int size = arrayList2.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList2.get(i2);
                        i2++;
                        u35 u35Var = (u35) obj;
                        if (!medVar.e || !medVar.a.p() || atomicInteger.get() != i) {
                            break;
                        } else if (!arrayList.contains(u35Var)) {
                            u35Var.onConnected(bundle);
                        }
                    }
                    arrayList.clear();
                    medVar.h = false;
                }
                return;
            }
            hh0 hh0Var = (hh0) linkedList.remove();
            bt btVar = this.F;
            mo moVar = hh0Var.p;
            boolean containsKey = btVar.containsKey(hh0Var.o);
            String str = moVar != null ? moVar.c : "the API";
            StringBuilder sb = new StringBuilder(str.length() + 65);
            sb.append("GoogleApiClient is not configured to use ");
            sb.append(str);
            sb.append(" required for this call.");
            v2f.a(sb.toString(), containsKey);
            ReentrantLock reentrantLock = this.b;
            reentrantLock.lock();
            try {
                idd iddVar = this.d;
                if (iddVar == null) {
                    throw new IllegalStateException("GoogleApiClient is not connected yet.");
                }
                if (this.r) {
                    LinkedList linkedList2 = this.n;
                    linkedList2.add(hh0Var);
                    while (!linkedList2.isEmpty()) {
                        hh0 hh0Var2 = (hh0) linkedList2.remove();
                        n17 n17Var = this.N;
                        ((Set) n17Var.b).add(hh0Var2);
                        hh0Var2.g.set((tdd) n17Var.c);
                        hh0Var2.o(Status.h);
                    }
                    reentrantLock.unlock();
                } else {
                    iddVar.c(hh0Var);
                }
            } finally {
                this.b.unlock();
            }
        }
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
        bt btVar = this.F;
        Iterator it = ((vs) btVar.values()).iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            n35 n35Var = (n35) it.next();
            z |= n35Var.w();
            z2 |= n35Var instanceof jfd;
        }
        int intValue2 = this.M.intValue();
        ArrayList arrayList = this.L;
        ReentrantLock reentrantLock2 = this.b;
        if (intValue2 == 1) {
            reentrantLock = reentrantLock2;
            if (!z) {
                knb.g("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
                return;
            } else {
                if (z2) {
                    knb.g("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
                    return;
                }
                btVar = btVar;
            }
        } else {
            if (intValue2 == 2 && z) {
                bt btVar2 = new bt(0);
                bt btVar3 = new bt(0);
                Iterator it2 = ((xs) btVar.entrySet()).iterator();
                n35 n35Var2 = null;
                while (it2.hasNext()) {
                    Map.Entry entry = (Map.Entry) it2.next();
                    n35 n35Var3 = (n35) entry.getValue();
                    n35 n35Var4 = n35Var3;
                    n35Var4.getClass();
                    if (true == (n35Var4 instanceof jfd)) {
                        n35Var2 = n35Var3;
                    }
                    if (n35Var3.w()) {
                        btVar2.put((ko) entry.getKey(), n35Var3);
                    } else {
                        btVar3.put((ko) entry.getKey(), n35Var3);
                    }
                }
                v2f.j("CompositeGoogleApiClient should not be used without any APIs that require sign-in.", !btVar2.isEmpty());
                bt btVar4 = new bt(0);
                bt btVar5 = new bt(0);
                bt btVar6 = this.I;
                Iterator it3 = ((zs) btVar6.keySet()).iterator();
                while (it3.hasNext()) {
                    mo moVar = (mo) it3.next();
                    ko koVar = moVar.b;
                    if (btVar2.containsKey(koVar)) {
                        btVar4.put(moVar, (Boolean) btVar6.get(moVar));
                    } else {
                        if (!btVar3.containsKey(koVar)) {
                            knb.g("Each API in the isOptionalMap must have a corresponding client in the clients map.");
                            return;
                        }
                        btVar5.put(moVar, (Boolean) btVar6.get(moVar));
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    qed qedVar = (qed) arrayList.get(i2);
                    mo moVar2 = qedVar.a;
                    if (btVar4.containsKey(moVar2)) {
                        arrayList2.add(qedVar);
                    } else {
                        if (!btVar5.containsKey(moVar2)) {
                            knb.g("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
                            return;
                        }
                        arrayList3.add(qedVar);
                    }
                }
                this.d = new ted(this.f, this, reentrantLock2, this.h, this.y, btVar2, btVar3, this.H, this.J, n35Var2, arrayList2, arrayList3, btVar4, btVar5);
                return;
            }
            reentrantLock = reentrantLock2;
        }
        this.d = new add(this.f, this, reentrantLock, this.h, this.y, btVar, this.H, this.I, this.J, arrayList, this);
    }

    public final void j() {
        this.c.e = true;
        idd iddVar = this.d;
        v2f.h(iddVar);
        iddVar.a();
    }

    @Override // hdd
    public final void z0(int i) {
        if (i == 1) {
            if (!this.r) {
                this.r = true;
                if (this.E == null) {
                    try {
                        s35 s35Var = this.y;
                        Context applicationContext = this.f.getApplicationContext();
                        ucd ucdVar = new ucd(this);
                        s35Var.getClass();
                        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
                        intentFilter.addDataScheme("package");
                        mmb mmbVar = new mmb(ucdVar);
                        ds.n(applicationContext, mmbVar, intentFilter);
                        mmbVar.b = applicationContext;
                        if (!m45.d(applicationContext)) {
                            ucdVar.a();
                            mmbVar.b();
                            mmbVar = null;
                        }
                        this.E = mmbVar;
                    } catch (SecurityException unused) {
                    }
                }
                tcd tcdVar = this.x;
                tcdVar.sendMessageDelayed(tcdVar.obtainMessage(1), this.s);
                tcdVar.sendMessageDelayed(tcdVar.obtainMessage(2), this.w);
            }
            i = 1;
        }
        for (BasePendingResult basePendingResult : (BasePendingResult[]) ((Set) this.N.b).toArray(new BasePendingResult[0])) {
            basePendingResult.e(n17.f);
        }
        med medVar = this.c;
        le9 le9Var = medVar.n;
        if (Looper.myLooper() != le9Var.getLooper()) {
            knb.g("onUnintentionalDisconnection must only be called on the Handler thread");
            return;
        }
        le9Var.removeMessages(1);
        synchronized (medVar.r) {
            medVar.h = true;
            ArrayList arrayList = medVar.b;
            ArrayList arrayList2 = new ArrayList(arrayList);
            AtomicInteger atomicInteger = medVar.f;
            int i2 = atomicInteger.get();
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                u35 u35Var = (u35) obj;
                if (!medVar.e || atomicInteger.get() != i2) {
                    break;
                } else if (arrayList.contains(u35Var)) {
                    u35Var.onConnectionSuspended(i);
                }
            }
            medVar.c.clear();
            medVar.h = false;
        }
        medVar.e = false;
        medVar.f.incrementAndGet();
        if (i == 2) {
            j();
        }
    }
}
