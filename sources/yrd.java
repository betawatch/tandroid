// default package

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class yrd implements gsd, wa5 {
    public final ReentrantLock a;
    public final Condition b;
    public final Context c;
    public final va5 d;
    public final rrd e;
    public final rt f;
    public final HashMap i = new HashMap();
    public final wk4 j;
    public final rt k;
    public final g36 l;
    public volatile wrd m;
    public int n;
    public final trd o;
    public final fsd p;

    public yrd(Context context, trd trdVar, ReentrantLock reentrantLock, Looper looper, va5 va5Var, rt rtVar, wk4 wk4Var, rt rtVar2, g36 g36Var, ArrayList arrayList, fsd fsdVar) {
        this.c = context;
        this.a = reentrantLock;
        this.d = va5Var;
        this.f = rtVar;
        this.j = wk4Var;
        this.k = rtVar2;
        this.l = g36Var;
        this.o = trdVar;
        this.p = fsdVar;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ptd) arrayList.get(i)).c = this;
        }
        this.e = new rrd(this, looper, (byte) 1);
        this.b = reentrantLock.newCondition();
        this.m = new zzb((Object) this, (byte) 7);
    }

    @Override // gsd
    public final void a() {
        this.m.a();
    }

    @Override // gsd
    public final fi0 b(fi0 fi0Var) {
        fi0Var.l();
        return this.m.b(fi0Var);
    }

    @Override // gsd
    public final boolean c(fud fudVar) {
        return false;
    }

    @Override // gsd
    public final void d() {
        if (this.m.A()) {
            this.i.clear();
        }
    }

    @Override // gsd
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mState=").println(this.m);
        Iterator it = ((pt) this.k.keySet()).iterator();
        while (it.hasNext()) {
            bp bpVar = (bp) it.next();
            printWriter.append((CharSequence) str).append((CharSequence) bpVar.c).println(":");
            oa5 oa5Var = (oa5) this.f.get(bpVar.b);
            mif.h(oa5Var);
            oa5Var.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    @Override // gsd
    public final boolean g() {
        return this.m instanceof krd;
    }

    public final void h() {
        this.a.lock();
        try {
            this.m = new zzb((Object) this, (byte) 7);
            this.m.E();
            this.b.signalAll();
        } finally {
            this.a.unlock();
        }
    }

    @Override // wa5
    public final void onConnected(Bundle bundle) {
        this.a.lock();
        try {
            this.m.d(bundle);
        } finally {
            this.a.unlock();
        }
    }

    @Override // wa5
    public final void onConnectionSuspended(int i) {
        this.a.lock();
        try {
            this.m.q(i);
        } finally {
            this.a.unlock();
        }
    }

    @Override // gsd
    public final void f() {
    }
}
