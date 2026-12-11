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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class zgd implements ofd {
    public final Context a;
    public final bfd b;
    public final Looper c;
    public final gfd d;
    public final gfd e;
    public final Map f;
    public final h55 j;
    public Bundle k;
    public final ReentrantLock o;
    public final Set i = Collections.newSetFromMap(new WeakHashMap());
    public av2 l = null;
    public av2 m = null;
    public boolean n = false;
    public byte p = 0;

    public zgd(Context context, bfd bfdVar, ReentrantLock reentrantLock, Looper looper, m55 m55Var, ot otVar, ot otVar2, qg4 qg4Var, cx5 cx5Var, h55 h55Var, ArrayList arrayList, ArrayList arrayList2, ot otVar3, ot otVar4) {
        this.a = context;
        this.b = bfdVar;
        this.o = reentrantLock;
        this.c = looper;
        this.j = h55Var;
        this.d = new gfd(context, bfdVar, reentrantLock, looper, m55Var, otVar2, null, otVar4, null, arrayList2, new fu8(this, (byte) 28));
        this.e = new gfd(context, bfdVar, reentrantLock, looper, m55Var, otVar, qg4Var, otVar3, cx5Var, arrayList, new uj9((Object) this, (byte) 22));
        ot otVar5 = new ot(0);
        Iterator it = ((mt) otVar2.keySet()).iterator();
        while (it.hasNext()) {
            otVar5.put((xo) it.next(), this.d);
        }
        Iterator it2 = ((mt) otVar.keySet()).iterator();
        while (it2.hasNext()) {
            otVar5.put((xo) it2.next(), this.e);
        }
        this.f = DesugarCollections.unmodifiableMap(otVar5);
    }

    @Override // ofd
    public final void a() {
        this.p = (byte) 2;
        this.n = false;
        this.m = null;
        this.l = null;
        this.d.a();
        this.e.a();
    }

    @Override // ofd
    public final boolean b(khd khdVar) {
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
                    gfd gfdVar = this.e;
                    if (!(gfdVar.m instanceof sed)) {
                        this.i.add(khdVar);
                        if (this.p == 0) {
                            this.p = (byte) 1;
                        }
                        this.m = null;
                        gfdVar.a();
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

    @Override // ofd
    public final th0 c(th0 th0Var) {
        gfd gfdVar = (gfd) this.f.get(th0Var.o);
        f5f.i(gfdVar, "GoogleApiClient is not configured to use the API required for this call.");
        if (gfdVar != this.e) {
            gfd gfdVar2 = this.d;
            gfdVar2.getClass();
            th0Var.l();
            return gfdVar2.m.c(th0Var);
        }
        if (i()) {
            h55 h55Var = this.j;
            th0Var.o(new Status(4, null, h55Var == null ? null : PendingIntent.getActivity(this.a, System.identityHashCode(this.b), h55Var.m(), qgd.a | TLObject.FLAG_27), null));
            return th0Var;
        }
        gfd gfdVar3 = this.e;
        gfdVar3.getClass();
        th0Var.l();
        return gfdVar3.m.c(th0Var);
    }

    @Override // ofd
    public final void d() {
        this.m = null;
        this.l = null;
        this.p = (byte) 0;
        this.d.d();
        this.e.d();
        h();
    }

    @Override // ofd
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(":");
        this.e.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(":");
        this.d.e(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    @Override // ofd
    public final void f() {
        ReentrantLock reentrantLock = this.o;
        reentrantLock.lock();
        try {
            reentrantLock.lock();
            boolean z = this.p == 2;
            reentrantLock.unlock();
            this.e.d();
            this.m = new av2(4, null, null);
            if (z) {
                new vg9(this.c, (byte) 1).post(new osa((Object) this, (byte) 24));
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
    @Override // ofd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g() {
        this.o.lock();
        try {
            boolean z = false;
            if (this.d.m instanceof sed) {
                if (!(this.e.m instanceof sed) && !i()) {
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
            ((khd) it.next()).i.release();
        }
        set.clear();
    }

    public final boolean i() {
        av2 av2Var = this.m;
        return av2Var != null && av2Var.b == 4;
    }

    public final void j() {
        av2 av2Var;
        av2 av2Var2;
        av2 av2Var3 = this.l;
        gfd gfdVar = this.d;
        if (av2Var3 == null || !av2Var3.c()) {
            av2 av2Var4 = this.l;
            gfd gfdVar2 = this.e;
            if (av2Var4 != null && (av2Var2 = this.m) != null && av2Var2.c()) {
                gfdVar2.d();
                av2 av2Var5 = this.l;
                f5f.h(av2Var5);
                k(av2Var5);
                return;
            }
            av2 av2Var6 = this.l;
            if (av2Var6 == null || (av2Var = this.m) == null) {
                return;
            }
            if (gfdVar2.n < gfdVar.n) {
                av2Var6 = av2Var;
            }
            k(av2Var6);
            return;
        }
        av2 av2Var7 = this.m;
        if ((av2Var7 == null || !av2Var7.c()) && !i()) {
            av2 av2Var8 = this.m;
            if (av2Var8 != null) {
                if (this.p == 1) {
                    h();
                    return;
                } else {
                    k(av2Var8);
                    gfdVar.d();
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
                bfd bfdVar = this.b;
                f5f.h(bfdVar);
                bfdVar.e1(this.k);
            }
        }
        h();
        this.p = (byte) 0;
    }

    public final void k(av2 av2Var) {
        byte b = this.p;
        if (b != 1) {
            if (b != 2) {
                Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
                this.p = (byte) 0;
            }
            this.b.v(av2Var);
        }
        h();
        this.p = (byte) 0;
    }
}
