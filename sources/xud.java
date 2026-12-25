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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class xud implements ktd {
    public final Context a;
    public final xsd b;
    public final Looper c;
    public final ctd d;
    public final ctd e;
    public final Map f;
    public final vb5 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public tx2 l = null;
    public tx2 m = null;
    public boolean n = false;
    public byte p = 0;

    public xud(Context context, xsd xsdVar, ReentrantLock reentrantLock, Looper looper, ac5 ac5Var, ru ruVar, ru ruVar2, yl4 yl4Var, k46 k46Var, vb5 vb5Var, ArrayList arrayList, ArrayList arrayList2, ru ruVar3, ru ruVar4) {
        this.a = context;
        this.b = xsdVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = vb5Var;
        this.d = new ctd(context, xsdVar, reentrantLock, looper, ac5Var, ruVar2, null, ruVar4, null, arrayList2, new ef9(this, (byte) 29));
        this.e = new ctd(context, xsdVar, reentrantLock, looper, ac5Var, ruVar, yl4Var, ruVar3, k46Var, arrayList, new r29((Object) this, (byte) 27));
        ru ruVar5 = new ru(0);
        Iterator it = ((pu) ruVar2.keySet()).iterator();
        while (it.hasNext()) {
            ruVar5.put((zp) it.next(), this.d);
        }
        Iterator it2 = ((pu) ruVar.keySet()).iterator();
        while (it2.hasNext()) {
            ruVar5.put((zp) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(ruVar5);
    }

    @Override // ktd
    public final boolean a(jvd jvdVar) {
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
                    ctd ctdVar = this.e;
                    if (!(ctdVar.m instanceof osd)) {
                        this.i.add(jvdVar);
                        if (this.p == 0) {
                            this.p = (byte) 1;
                        }
                        this.m = null;
                        ctdVar.b();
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

    @Override // ktd
    public final void b() {
        this.p = (byte) 2;
        this.n = false;
        this.m = null;
        this.l = null;
        this.d.b();
        this.e.b();
    }

    @Override // ktd
    public final fj0 c(fj0 fj0Var) {
        ctd ctdVar = (ctd) this.f.get(fj0Var.o);
        rjf.i(ctdVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (ctdVar != this.e) {
            ctd ctdVar2 = this.d;
            ctdVar2.getClass();
            fj0Var.l();
            return ctdVar2.m.c(fj0Var);
        }
        if (i()) {
            vb5 vb5Var = this.j;
            fj0Var.o(new Status(4, null, vb5Var == null ? null : PendingIntent.getActivity(this.a, System.identityHashCode(this.b), vb5Var.m(), mud.a | TLObject.FLAG_27), null));
            return fj0Var;
        }
        ctd ctdVar3 = this.e;
        ctdVar3.getClass();
        fj0Var.l();
        return ctdVar3.m.c(fj0Var);
    }

    @Override // ktd
    public final void d() {
        this.m = null;
        this.l = null;
        this.p = (byte) 0;
        this.d.d();
        this.e.d();
        h();
    }

    @Override // ktd
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.e.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.d.e(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override // ktd
    public final void f() {
        ReentrantLock reentrantLock = this.o;
        reentrantLock.lock();
        try {
            reentrantLock.lock();
            boolean z = this.p == 2;
            reentrantLock.unlock();
            this.e.d();
            this.m = new tx2(4, null, null);
            if (z) {
                new rp9(this.c, (byte) 1).post(new l2b((Object) this, (byte) 26));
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
    @Override // ktd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g() {
        this.o.lock();
        try {
            boolean z = false;
            if (this.d.m instanceof osd) {
                if (!(this.e.m instanceof osd) && !i()) {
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
            ((jvd) it.next()).i.release();
        }
        set.clear();
    }

    public final boolean i() {
        tx2 tx2Var = this.m;
        return tx2Var != null && tx2Var.b == 4;
    }

    public final void j() {
        tx2 tx2Var;
        tx2 tx2Var2;
        tx2 tx2Var3 = this.l;
        ctd ctdVar = this.d;
        if (tx2Var3 == null || !tx2Var3.d()) {
            tx2 tx2Var4 = this.l;
            ctd ctdVar2 = this.e;
            if (tx2Var4 != null && (tx2Var2 = this.m) != null && tx2Var2.d()) {
                ctdVar2.d();
                tx2 tx2Var5 = this.l;
                rjf.h(tx2Var5);
                k(tx2Var5);
                return;
            }
            tx2 tx2Var6 = this.l;
            if (tx2Var6 == null || (tx2Var = this.m) == null) {
                return;
            }
            if (ctdVar2.n < ctdVar.n) {
                tx2Var6 = tx2Var;
            }
            k(tx2Var6);
            return;
        }
        tx2 tx2Var7 = this.m;
        if ((tx2Var7 == null || !tx2Var7.d()) && !i()) {
            tx2 tx2Var8 = this.m;
            if (tx2Var8 != null) {
                if (this.p == 1) {
                    h();
                    return;
                } else {
                    k(tx2Var8);
                    ctdVar.d();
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
                xsd xsdVar = this.b;
                rjf.h(xsdVar);
                xsdVar.O(this.k);
            }
        }
        h();
        this.p = (byte) 0;
    }

    public final void k(tx2 tx2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.f(tx2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
