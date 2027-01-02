// default package

import android.content.Context;
import android.opengl.EGL14;
import android.opengl.EGLDisplay;
import java.util.Arrays;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class w83 implements w05 {
    public final Context a;
    public final v83 b;
    public sc3 c;
    public final nl2 d;
    public u05 e;
    public v05 f;
    public EGLDisplay i;
    public int j = -1;
    public int k = -1;
    public t05 g = new an2((byte) 20);
    public Executor h = dp3.a;

    public w83(Context context, v83 v83Var, nl2 nl2Var) {
        this.a = context;
        this.b = v83Var;
        this.d = nl2Var;
        byte b = 17;
        this.e = new qii(b);
        this.f = new cri(b);
    }

    public final void a(int i, int i2) {
        if (this.i == null) {
            this.i = kng.p();
        }
        EGL14.eglGetCurrentContext();
        if (this.j == -1 || this.k == -1) {
            this.j = i;
            this.k = i2;
        }
        this.b.getClass();
        if (this.c == null) {
            inh.b(4, "initialCapacity");
            Object[] objArr = new Object[4];
            ko8 h = ko8.h(this.j, this.k);
            int b = sp5.b(4, 1);
            if (b > 4) {
                objArr = Arrays.copyOf(objArr, b);
            }
            objArr[0] = h;
            da9 o = xp5.o(1, objArr);
            da9 da9Var = da9.e;
            nl2 nl2Var = this.d;
            this.c = sc3.j(this.a, o, da9Var, nl2Var, nl2Var.c == 1 ? 2 : 0);
        }
    }

    @Override // w05
    public final void b() {
        this.f.f();
    }

    @Override // w05
    public final void c(q05 q05Var, x05 x05Var, long j) {
        try {
            a(x05Var.c, x05Var.d);
            this.c.getClass();
            throw null;
        } catch (kmf | z05 e) {
            this.h.execute(new ge2((Object) this, (Object) e, j, (byte) 20));
        }
    }

    @Override // w05
    public final void d(x05 x05Var) {
        this.e.y(x05Var);
        this.e.j();
    }

    @Override // w05
    public final void e(Executor executor, ud3 ud3Var) {
        this.g = ud3Var;
        this.h = executor;
    }

    @Override // w05
    public final void f(yy6 yy6Var) {
        this.f = yy6Var;
    }

    @Override // w05
    public final void flush() {
        sc3 sc3Var = this.c;
        if (sc3Var != null) {
            sc3Var.flush();
        }
        this.e.N();
        this.e.j();
    }

    @Override // w05
    public final void g(u05 u05Var) {
        this.e = u05Var;
        u05Var.j();
    }

    @Override // w05
    public final void release() {
        sc3 sc3Var = this.c;
        if (sc3Var != null) {
            sc3Var.release();
        }
        try {
            kng.d();
        } catch (z05 e) {
            throw new kmf(e);
        }
    }
}
