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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class w5g implements j4g {
    public final Context a;
    public final w3g b;
    public final Looper c;
    public final b4g d;
    public final b4g e;
    public final Map f;
    public final p75 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public vu2 l = null;
    public vu2 m = null;
    public boolean n = false;
    public byte p = 0;

    public w5g(Context context, w3g w3gVar, ReentrantLock reentrantLock, Looper looper, v75 v75Var, bu buVar, bu buVar2, ai4 ai4Var, ry5 ry5Var, p75 p75Var, ArrayList arrayList, ArrayList arrayList2, bu buVar3, bu buVar4) {
        this.a = context;
        this.b = w3gVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = p75Var;
        this.d = new b4g(context, w3gVar, reentrantLock, looper, v75Var, buVar2, null, buVar4, null, arrayList2, new x6b((Object) this, (byte) 13));
        this.e = new b4g(context, w3gVar, reentrantLock, looper, v75Var, buVar, ai4Var, buVar3, ry5Var, arrayList, new afe(this, (byte) 10));
        bu buVar5 = new bu(0);
        Iterator it = ((zt) buVar2.keySet()).iterator();
        while (it.hasNext()) {
            buVar5.put((kp) it.next(), this.d);
        }
        Iterator it2 = ((zt) buVar.keySet()).iterator();
        while (it2.hasNext()) {
            buVar5.put((kp) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(buVar5);
    }

    @Override // j4g
    public final boolean a(h6g h6gVar) {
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
                    b4g b4gVar = this.e;
                    if (!(b4gVar.m instanceof n3g)) {
                        this.i.add(h6gVar);
                        if (this.p == 0) {
                            this.p = (byte) 1;
                        }
                        this.m = null;
                        b4gVar.d();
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

    @Override // j4g
    public final void b() {
        this.m = null;
        this.l = null;
        this.p = (byte) 0;
        this.d.b();
        this.e.b();
        h();
    }

    @Override // j4g
    public final void c(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.e.c(str.concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.d.c(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override // j4g
    public final void d() {
        this.p = (byte) 2;
        this.n = false;
        this.m = null;
        this.l = null;
        this.d.d();
        this.e.d();
    }

    @Override // j4g
    public final ji0 e(ji0 ji0Var) {
        b4g b4gVar = (b4g) this.f.get(ji0Var.o);
        dvh.i(b4gVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (b4gVar != this.e) {
            b4g b4gVar2 = this.d;
            b4gVar2.getClass();
            ji0Var.l();
            return b4gVar2.m.e(ji0Var);
        }
        if (i()) {
            p75 p75Var = this.j;
            ji0Var.o(new Status(4, null, p75Var == null ? null : PendingIntent.getActivity(this.a, System.identityHashCode(this.b), p75Var.m(), l5g.a | TLObject.FLAG_27), null));
            return ji0Var;
        }
        b4g b4gVar3 = this.e;
        b4gVar3.getClass();
        ji0Var.l();
        return b4gVar3.m.e(ji0Var);
    }

    @Override // j4g
    public final void f() {
        ReentrantLock reentrantLock = this.o;
        reentrantLock.lock();
        try {
            reentrantLock.lock();
            byte b = 0;
            boolean z = this.p == 2;
            reentrantLock.unlock();
            this.e.b();
            this.m = new vu2(4, null, null);
            if (z) {
                new gh9(this.c, (byte) 1).post(new u5g(this, b));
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
    @Override // j4g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g() {
        this.o.lock();
        try {
            boolean z = false;
            if (this.d.m instanceof n3g) {
                if (!(this.e.m instanceof n3g) && !i()) {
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
            ((h6g) it.next()).i.release();
        }
        set.clear();
    }

    public final boolean i() {
        vu2 vu2Var = this.m;
        return vu2Var != null && vu2Var.b == 4;
    }

    public final void j() {
        vu2 vu2Var;
        vu2 vu2Var2;
        vu2 vu2Var3 = this.l;
        b4g b4gVar = this.d;
        if (vu2Var3 == null || !vu2Var3.d()) {
            vu2 vu2Var4 = this.l;
            b4g b4gVar2 = this.e;
            if (vu2Var4 != null && (vu2Var2 = this.m) != null && vu2Var2.d()) {
                b4gVar2.b();
                vu2 vu2Var5 = this.l;
                dvh.h(vu2Var5);
                k(vu2Var5);
                return;
            }
            vu2 vu2Var6 = this.l;
            if (vu2Var6 == null || (vu2Var = this.m) == null) {
                return;
            }
            if (b4gVar2.n < b4gVar.n) {
                vu2Var6 = vu2Var;
            }
            k(vu2Var6);
            return;
        }
        vu2 vu2Var7 = this.m;
        if ((vu2Var7 == null || !vu2Var7.d()) && !i()) {
            vu2 vu2Var8 = this.m;
            if (vu2Var8 != null) {
                if (this.p == 1) {
                    h();
                    return;
                } else {
                    k(vu2Var8);
                    b4gVar.b();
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
                w3g w3gVar = this.b;
                dvh.h(w3gVar);
                w3gVar.a0(this.k);
            }
        }
        h();
        this.p = (byte) 0;
    }

    public final void k(vu2 vu2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.h(vu2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
