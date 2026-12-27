// default package

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import j$.util.DesugarCollections;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class xdf implements kcf {
    public final Context a;
    public final xbf b;
    public final Looper c;
    public final ccf d;
    public final ccf e;
    public final Map f;
    public final rb5 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public mx2 l = null;
    public mx2 m = null;
    public boolean n = false;
    public byte p = 0;

    public xdf(Context context, xbf xbfVar, ReentrantLock reentrantLock, Looper looper, wb5 wb5Var, pu puVar, pu puVar2, sl4 sl4Var, d46 d46Var, rb5 rb5Var, ArrayList arrayList, ArrayList arrayList2, pu puVar3, pu puVar4) {
        this.a = context;
        this.b = xbfVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = rb5Var;
        this.d = new ccf(context, xbfVar, reentrantLock, looper, wb5Var, puVar2, null, puVar4, null, arrayList2, new hde((Object) this, (byte) 5));
        this.e = new ccf(context, xbfVar, reentrantLock, looper, wb5Var, puVar, sl4Var, puVar3, d46Var, arrayList, new qr8((Object) this, (byte) 29));
        pu puVar5 = new pu(0);
        Iterator it = ((nu) puVar2.keySet()).iterator();
        while (it.hasNext()) {
            puVar5.put((xp) it.next(), this.d);
        }
        Iterator it2 = ((nu) puVar.keySet()).iterator();
        while (it2.hasNext()) {
            puVar5.put((xp) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(puVar5);
    }

    @Override // kcf
    public final void a() {
        this.p = (byte) 2;
        this.n = false;
        this.m = null;
        this.l = null;
        this.d.a();
        this.e.a();
    }

    @Override // kcf
    public final cj0 b(cj0 cj0Var) {
        ccf ccfVar = (ccf) this.f.get(cj0Var.o);
        t2h.i(ccfVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (ccfVar != this.e) {
            ccf ccfVar2 = this.d;
            ccfVar2.getClass();
            cj0Var.l();
            return ccfVar2.m.b(cj0Var);
        }
        if (i()) {
            rb5 rb5Var = this.j;
            cj0Var.o(new Status(4, null, rb5Var == null ? null : PendingIntent.getActivity(this.a, System.identityHashCode(this.b), rb5Var.m(), mdf.a | TLObject.FLAG_27), null));
            return cj0Var;
        }
        ccf ccfVar3 = this.e;
        ccfVar3.getClass();
        cj0Var.l();
        return ccfVar3.m.b(cj0Var);
    }

    @Override // kcf
    public final boolean c(kef kefVar) {
        ReentrantLock reentrantLock;
        this.o.lock();
        try {
            reentrantLock = this.o;
            reentrantLock.lock();
            try {
                boolean z = true;
                boolean z2 = this.p == 2;
                reentrantLock.unlock();
                if (z2 || g()) {
                    ccf ccfVar = this.e;
                    if (!(ccfVar.m instanceof obf)) {
                        this.i.add(kefVar);
                        if (this.p == 0) {
                            this.p = (byte) 1;
                        }
                        this.m = null;
                        ccfVar.a();
                        return z;
                    }
                }
                z = false;
                return z;
            } finally {
                reentrantLock.unlock();
            }
        } finally {
            reentrantLock = this.o;
        }
    }

    @Override // kcf
    public final void d() {
        this.m = null;
        this.l = null;
        this.p = (byte) 0;
        this.d.d();
        this.e.d();
        h();
    }

    @Override // kcf
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.e.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.d.e(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override // kcf
    public final void f() {
        ReentrantLock reentrantLock = this.o;
        reentrantLock.lock();
        try {
            reentrantLock.lock();
            boolean z = this.p == 2;
            reentrantLock.unlock();
            this.e.d();
            this.m = new mx2(4, null, null);
            if (z) {
                new mp9(this.c, (byte) 1).post(new e2b((Object) this, (byte) 26));
            } else {
                h();
            }
        } catch (Throwable th) {
            throw th;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        if (r3.p == 1) goto L11;
     */
    @Override // kcf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g() {
        this.o.lock();
        try {
            boolean z = false;
            if (this.d.m instanceof obf) {
                if (!(this.e.m instanceof obf) && !i()) {
                }
                z = true;
            }
            return z;
        } finally {
            this.o.unlock();
        }
    }

    public final void h() {
        Set set = this.i;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((kef) it.next()).i.release();
        }
        set.clear();
    }

    public final boolean i() {
        mx2 mx2Var = this.m;
        return mx2Var != null && mx2Var.b == 4;
    }

    public final void j() {
        mx2 mx2Var;
        mx2 mx2Var2;
        mx2 mx2Var3 = this.l;
        ccf ccfVar = this.d;
        if (mx2Var3 == null || !mx2Var3.d()) {
            mx2 mx2Var4 = this.l;
            ccf ccfVar2 = this.e;
            if (mx2Var4 != null && (mx2Var2 = this.m) != null && mx2Var2.d()) {
                ccfVar2.d();
                mx2 mx2Var5 = this.l;
                t2h.h(mx2Var5);
                k(mx2Var5);
                return;
            }
            mx2 mx2Var6 = this.l;
            if (mx2Var6 == null || (mx2Var = this.m) == null) {
                return;
            }
            if (ccfVar2.n < ccfVar.n) {
                mx2Var6 = mx2Var;
            }
            k(mx2Var6);
            return;
        }
        mx2 mx2Var7 = this.m;
        if ((mx2Var7 == null || !mx2Var7.d()) && !i()) {
            mx2 mx2Var8 = this.m;
            if (mx2Var8 != null) {
                if (this.p == 1) {
                    h();
                    return;
                } else {
                    k(mx2Var8);
                    ccfVar.d();
                    return;
                }
            }
            return;
        }
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                this.p = (byte) 0;
            } else {
                xbf xbfVar = this.b;
                t2h.h(xbfVar);
                xbfVar.M(this.k);
            }
        }
        h();
        this.p = (byte) 0;
    }

    public final void k(mx2 mx2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.e(mx2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
