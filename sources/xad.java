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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xad implements fbd, b25 {
    public final ReentrantLock a;
    public final Condition b;
    public final Context c;
    public final a25 d;
    public final qad e;
    public final ps f;
    public final HashMap i = new HashMap();
    public final ie4 j;
    public final ps k;
    public final ut5 l;
    public volatile vad m;
    public int n;
    public final sad o;
    public final ebd p;

    public xad(Context context, sad sadVar, ReentrantLock reentrantLock, Looper looper, a25 a25Var, ps psVar, ie4 ie4Var, ps psVar2, ut5 ut5Var, ArrayList arrayList, ebd ebdVar) {
        this.c = context;
        this.a = reentrantLock;
        this.d = a25Var;
        this.f = psVar;
        this.j = ie4Var;
        this.k = psVar2;
        this.l = ut5Var;
        this.o = sadVar;
        this.p = ebdVar;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ncd) arrayList.get(i)).c = this;
        }
        this.e = new qad(this, looper, (byte) 1);
        this.b = reentrantLock.newCondition();
        this.m = new d39(this, (byte) 22);
    }

    @Override // fbd
    public final void a() {
        this.m.a();
    }

    @Override // fbd
    public final boolean b(cdd cddVar) {
        return false;
    }

    @Override // fbd
    public final jg0 c(jg0 jg0Var) {
        jg0Var.l();
        return this.m.c(jg0Var);
    }

    @Override // fbd
    public final void d() {
        if (this.m.m1()) {
            this.i.clear();
        }
    }

    @Override // fbd
    public final void e(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("mState=").println(this.m);
        Iterator it = ((ns) this.k.keySet()).iterator();
        while (it.hasNext()) {
            zn znVar = (zn) it.next();
            printWriter.append((CharSequence) str).append((CharSequence) znVar.c).println(":");
            v15 v15Var = (v15) this.f.get(znVar.b);
            r0f.h(v15Var);
            v15Var.e(str.concat("  "), fileDescriptor, printWriter, strArr);
        }
    }

    @Override // fbd
    public final boolean g() {
        return this.m instanceof jad;
    }

    public final void h() {
        this.a.lock();
        try {
            this.m = new d39(this, (byte) 22);
            this.m.H1();
            this.b.signalAll();
        } finally {
            this.a.unlock();
        }
    }

    @Override // b25
    public final void onConnected(Bundle bundle) {
        this.a.lock();
        try {
            this.m.J(bundle);
        } finally {
            this.a.unlock();
        }
    }

    @Override // b25
    public final void onConnectionSuspended(int i) {
        this.a.lock();
        try {
            this.m.F0(i);
        } finally {
            this.a.unlock();
        }
    }

    @Override // fbd
    public final void f() {
    }
}
