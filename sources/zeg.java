// default package

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class zeg implements ffg {
    public boolean H;
    public hk5 I;
    public boolean J;
    public boolean K;
    public final ee4 L;
    public final cu M;
    public final jt5 N;
    public final hfg a;
    public final ReentrantLock b;
    public final Context c;
    public final f35 d;
    public ks2 e;
    public int f;
    public int n;
    public sia w;
    public boolean x;
    public boolean y;
    public boolean h = false;
    public final Bundle r = new Bundle();
    public final HashSet s = new HashSet();
    public final ArrayList O = new ArrayList();

    public zeg(hfg hfgVar, ee4 ee4Var, cu cuVar, f35 f35Var, jt5 jt5Var, ReentrantLock reentrantLock, Context context) {
        this.a = hfgVar;
        this.L = ee4Var;
        this.M = cuVar;
        this.d = f35Var;
        this.N = jt5Var;
        this.b = reentrantLock;
        this.c = context;
    }

    @Override // ffg
    public final ci0 b(ci0 ci0Var) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }

    public final void c() {
        if (this.n == 0) {
            if (!this.y || this.H) {
                ArrayList arrayList = new ArrayList();
                this.h = true;
                hfg hfgVar = this.a;
                cu cuVar = hfgVar.f;
                this.n = cuVar.c;
                Iterator it = ((au) cuVar.keySet()).iterator();
                while (it.hasNext()) {
                    mp mpVar = (mp) it.next();
                    if (!hfgVar.i.containsKey(mpVar)) {
                        arrayList.add((a35) cuVar.get(mpVar));
                    } else if (k()) {
                        e();
                    }
                }
                if (arrayList.isEmpty()) {
                    return;
                }
                this.O.add(ifg.a.submit(new weg(this, arrayList, (byte) 1)));
            }
        }
    }

    @Override // ffg
    public final void d(Bundle bundle) {
        if (j(1)) {
            if (bundle != null) {
                this.r.putAll(bundle);
            }
            if (k()) {
                e();
            }
        }
    }

    public final void e() {
        hfg hfgVar = this.a;
        hfgVar.a.lock();
        try {
            hfgVar.o.e();
            hfgVar.m = new teg(hfgVar);
            hfgVar.m.y();
            hfgVar.b.signalAll();
            hfgVar.a.unlock();
            ifg.a.execute(new g9g(this, (byte) 1));
            sia siaVar = this.w;
            if (siaVar != null) {
                if (this.J) {
                    hk5 hk5Var = this.I;
                    c7i.h(hk5Var);
                    boolean z = this.K;
                    try {
                        hgg hggVar = (hgg) siaVar.k();
                        Integer num = siaVar.I;
                        c7i.h(num);
                        int intValue = num.intValue();
                        Parcel c = hggVar.c();
                        ufg.c(c, hk5Var);
                        c.writeInt(intValue);
                        c.writeInt(z ? 1 : 0);
                        hggVar.d(c, 9);
                    } catch (RemoteException unused) {
                        Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
                    }
                }
                i(false);
            }
            Iterator it = hfgVar.i.keySet().iterator();
            while (it.hasNext()) {
                a35 a35Var = (a35) hfgVar.f.get((mp) it.next());
                c7i.h(a35Var);
                a35Var.c();
            }
            Bundle bundle = this.r;
            if (true == bundle.isEmpty()) {
                bundle = null;
            }
            hfgVar.p.s(bundle);
        } catch (Throwable th) {
            hfgVar.a.unlock();
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0013, code lost:
    
        if (r2.d.a(r3.b, null, null) != null) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(ks2 ks2Var, op opVar, boolean z) {
        jt5 jt5Var = opVar.a;
        if (z && !ks2Var.b()) {
        }
        if (this.e == null || Integer.MAX_VALUE < this.f) {
            this.e = ks2Var;
            this.f = ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        this.a.i.put(opVar.b, ks2Var);
    }

    public final void g() {
        this.y = false;
        hfg hfgVar = this.a;
        hfgVar.o.J = Collections.EMPTY_SET;
        Iterator it = this.s.iterator();
        while (it.hasNext()) {
            mp mpVar = (mp) it.next();
            HashMap hashMap = hfgVar.i;
            if (!hashMap.containsKey(mpVar)) {
                hashMap.put(mpVar, new ks2(17, null, null));
            }
        }
    }

    public final void h(ks2 ks2Var) {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        i(!ks2Var.b());
        hfg hfgVar = this.a;
        hfgVar.h();
        hfgVar.p.k(ks2Var);
    }

    public final void i(boolean z) {
        sia siaVar = this.w;
        if (siaVar != null) {
            if (siaVar.q() && z) {
                try {
                    hgg hggVar = (hgg) siaVar.k();
                    Integer num = siaVar.I;
                    c7i.h(num);
                    int intValue = num.intValue();
                    Parcel c = hggVar.c();
                    c.writeInt(intValue);
                    hggVar.d(c, 7);
                } catch (RemoteException unused) {
                    Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
                }
            }
            siaVar.c();
            c7i.h(this.L);
            this.I = null;
        }
    }

    public final boolean j(int i) {
        if (this.h == i) {
            return true;
        }
        cfg cfgVar = this.a.o;
        cfgVar.getClass();
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(cfgVar.f);
        printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(cfgVar.r);
        printWriter.append((CharSequence) " mWorkQueue.size()=").print(cfgVar.n.size());
        printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) cfgVar.Q.b).size());
        pfg pfgVar = cfgVar.d;
        if (pfgVar != null) {
            pfgVar.e("", null, printWriter, null);
        }
        Log.w("GACConnecting", stringWriter.toString());
        Log.w("GACConnecting", "Unexpected callback in ".concat(toString()));
        int i2 = this.n;
        StringBuilder sb = new StringBuilder(String.valueOf(i2).length() + 22);
        sb.append("mRemainingConnections=");
        sb.append(i2);
        Log.w("GACConnecting", sb.toString());
        String str = this.h ? "STEP_GETTING_REMOTE_SERVICE" : "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
        String str2 = i != 0 ? "STEP_GETTING_REMOTE_SERVICE" : "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
        StringBuilder sb2 = new StringBuilder(str2.length() + str.length() + 70);
        sb2.append("GoogleApiClient connecting is in step ");
        sb2.append(str);
        sb2.append(" but received callback for step ");
        sb2.append(str2);
        Log.e("GACConnecting", sb2.toString(), new Exception());
        h(new ks2(8, null, null));
        return false;
    }

    public final boolean k() {
        hfg hfgVar = this.a;
        int i = this.n - 1;
        this.n = i;
        if (i > 0) {
            return false;
        }
        if (i >= 0) {
            ks2 ks2Var = this.e;
            if (ks2Var == null) {
                return true;
            }
            hfgVar.n = this.f;
            h(ks2Var);
            return false;
        }
        cfg cfgVar = hfgVar.o;
        cfgVar.getClass();
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        printWriter.append((CharSequence) "").append((CharSequence) "mContext=").println(cfgVar.f);
        printWriter.append((CharSequence) "").append((CharSequence) "mResuming=").print(cfgVar.r);
        printWriter.append((CharSequence) " mWorkQueue.size()=").print(cfgVar.n.size());
        printWriter.append((CharSequence) " mUnconsumedApiCalls.size()=").println(((Set) cfgVar.Q.b).size());
        pfg pfgVar = cfgVar.d;
        if (pfgVar != null) {
            pfgVar.e("", null, printWriter, null);
        }
        Log.w("GACConnecting", stringWriter.toString());
        Log.wtf("GACConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
        h(new ks2(8, null, null));
        return false;
    }

    @Override // ffg
    public final void q(int i) {
        h(new ks2(8, null, null));
    }

    @Override // ffg
    public final boolean t() {
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((Future) arrayList.get(i)).cancel(true);
        }
        arrayList.clear();
        i(true);
        this.a.h();
        return true;
    }

    @Override // ffg
    public final void v(ks2 ks2Var, op opVar, boolean z) {
        if (j(1)) {
            f(ks2Var, opVar, z);
            if (k()) {
                e();
            }
        }
    }

    @Override // ffg
    public final void y() {
        hfg hfgVar = this.a;
        HashMap hashMap = hfgVar.i;
        cu cuVar = hfgVar.f;
        hashMap.clear();
        this.y = false;
        this.e = null;
        this.h = false;
        this.x = true;
        this.H = false;
        this.J = false;
        HashMap hashMap2 = new HashMap();
        cu cuVar2 = this.M;
        Iterator it = ((au) cuVar2.keySet()).iterator();
        while (it.hasNext()) {
            op opVar = (op) it.next();
            a35 a35Var = (a35) cuVar.get(opVar.b);
            c7i.h(a35Var);
            boolean booleanValue = ((Boolean) cuVar2.get(opVar)).booleanValue();
            if (a35Var.w()) {
                this.y = true;
                if (booleanValue) {
                    this.s.add(opVar.b);
                } else {
                    this.x = false;
                }
            }
            hashMap2.put(a35Var, new ueg(this, opVar, booleanValue));
        }
        if (this.y) {
            ee4 ee4Var = this.L;
            c7i.h(ee4Var);
            jt5 jt5Var = this.N;
            c7i.h(jt5Var);
            cfg cfgVar = hfgVar.o;
            ee4Var.h = Integer.valueOf(System.identityHashCode(cfgVar));
            yeg yegVar = new yeg(this);
            this.w = (sia) jt5Var.a(this.c, cfgVar.h, ee4Var, (uia) ee4Var.f, yegVar, yegVar);
        }
        this.n = cuVar.c;
        this.O.add(ifg.a.submit(new weg(this, hashMap2, (byte) 0)));
    }

    @Override // ffg
    public final void a() {
    }
}
