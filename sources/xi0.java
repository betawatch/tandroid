// default package

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class xi0 implements m95 {
    public final fpd a;
    public k95 b;
    public l95 c;
    public j95 d = new yz(12);
    public Executor e = bv3.a;
    public int f = -1;
    public int g = -1;

    public xi0(int i, boolean z) {
        this.a = new fpd(i, z);
        byte b = 14;
        this.b = new nch(b);
        this.c = new tfh(b);
    }

    public x4b a(int i, int i2) {
        return new x4b(i, i2);
    }

    @Override // m95
    public final void b() {
        this.c.h();
    }

    @Override // m95
    public void c(g95 g95Var, n95 n95Var, long j) {
        try {
            int i = this.f;
            int i2 = n95Var.c;
            int i3 = n95Var.d;
            fpd fpdVar = this.a;
            if (i != i2 || this.g != i3 || !((h76) fpdVar.e()).hasNext()) {
                int i4 = n95Var.c;
                this.f = i4;
                this.g = i3;
                x4b a = a(i4, i3);
                fpdVar.c(g95Var, a.a, a.b);
            }
            n95 f = fpdVar.f();
            qkf.n(f.b, f.c, f.d);
            if (i()) {
                qkf.f();
            }
            h(n95Var.a, j);
            this.b.M(n95Var);
            this.c.G0(f, j);
        } catch (lie | p95 e) {
            this.e.execute(new y20(this, e, (byte) 8));
        }
    }

    @Override // m95
    public void d(n95 n95Var) {
        fpd fpdVar = this.a;
        ArrayDeque arrayDeque = fpdVar.b;
        if (arrayDeque.contains(n95Var)) {
            v2h.q(arrayDeque.contains(n95Var));
            arrayDeque.remove(n95Var);
            fpdVar.a.add(n95Var);
            this.b.C();
        }
    }

    @Override // m95
    public final void e(Executor executor, ij3 ij3Var) {
        this.e = executor;
        this.d = ij3Var;
    }

    @Override // m95
    public final void f(fa7 fa7Var) {
        this.c = fa7Var;
    }

    @Override // m95
    public void flush() {
        fpd fpdVar = this.a;
        ArrayDeque arrayDeque = fpdVar.a;
        ArrayDeque arrayDeque2 = fpdVar.b;
        arrayDeque.addAll(arrayDeque2);
        arrayDeque2.clear();
        this.b.M0();
        for (int i = 0; i < fpdVar.c; i++) {
            this.b.C();
        }
    }

    @Override // m95
    public final void g(k95 k95Var) {
        this.b = k95Var;
        for (int i = 0; i < this.a.d(); i++) {
            k95Var.C();
        }
    }

    public abstract void h(int i, long j);

    public boolean i() {
        return true;
    }
}
