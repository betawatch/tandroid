// default package

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class xh0 implements w05 {
    public final eue a;
    public u05 b = new kfi();
    public v05 c = new qii(14);
    public t05 d = new ez(12);
    public Executor e = dp3.a;
    public int f = -1;
    public int g = -1;

    public xh0(int i, boolean z) {
        this.a = new eue(i, z);
    }

    public bla a(int i, int i2) {
        return new bla(i, i2);
    }

    @Override // w05
    public final void b() {
        this.c.f();
    }

    @Override // w05
    public void c(q05 q05Var, x05 x05Var, long j) {
        try {
            int i = this.f;
            int i2 = x05Var.c;
            int i3 = x05Var.d;
            eue eueVar = this.a;
            if (i != i2 || this.g != i3 || !((ew5) eueVar.e()).hasNext()) {
                int i4 = x05Var.c;
                this.f = i4;
                this.g = i3;
                bla a = a(i4, i3);
                eueVar.c(q05Var, a.a, a.b);
            }
            x05 f = eueVar.f();
            kng.n(f.b, f.c, f.d);
            if (i()) {
                kng.f();
            }
            h(x05Var.a, j);
            this.b.y(x05Var);
            this.c.x(f, j);
        } catch (kmf | z05 e) {
            this.e.execute(new d20(this, e, (byte) 8));
        }
    }

    @Override // w05
    public void d(x05 x05Var) {
        eue eueVar = this.a;
        ArrayDeque arrayDeque = eueVar.b;
        if (arrayDeque.contains(x05Var)) {
            d7i.q(arrayDeque.contains(x05Var));
            arrayDeque.remove(x05Var);
            eueVar.a.add(x05Var);
            this.b.j();
        }
    }

    @Override // w05
    public final void e(Executor executor, ud3 ud3Var) {
        this.e = executor;
        this.d = ud3Var;
    }

    @Override // w05
    public final void f(yy6 yy6Var) {
        this.c = yy6Var;
    }

    @Override // w05
    public void flush() {
        eue eueVar = this.a;
        ArrayDeque arrayDeque = eueVar.a;
        ArrayDeque arrayDeque2 = eueVar.b;
        arrayDeque.addAll(arrayDeque2);
        arrayDeque2.clear();
        this.b.N();
        for (int i = 0; i < eueVar.c; i++) {
            this.b.j();
        }
    }

    @Override // w05
    public final void g(u05 u05Var) {
        this.b = u05Var;
        for (int i = 0; i < this.a.d(); i++) {
            u05Var.j();
        }
    }

    public abstract void h(int i, long j);

    public boolean i() {
        return true;
    }
}
