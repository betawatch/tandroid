// default package

import android.view.View;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class vbg implements sbg, rbg, iag {
    public jag H;
    public View I;
    public int J;
    public int K;
    public boolean L;
    public final t84 a;
    public final ikf b = new ikf(0.0f);
    public final jkf c = new jkf();
    public final jkf d = new jkf();
    public final ep e = new ep(new int[]{jq7.C});
    public final ek4 f;
    public final Runnable h;
    public boolean n;
    public mbg r;
    public byte s;
    public int w;
    public int x;
    public final tbg y;

    public vbg(Runnable runnable) {
        owf owfVar = new owf(this, (byte) 4);
        ek4 ek4Var = new ek4();
        ek4Var.c = cz5.a;
        ek4Var.d = new rw5(ek4Var, (byte) 1);
        ek4Var.b = owfVar;
        ek4Var.a = (long) (pm.x0() * 250.0f * 1.1f);
        this.f = ek4Var;
        this.s = (byte) 1;
        byte b = 0;
        this.y = new tbg(this, b);
        this.h = runnable;
        this.a = new t84(0, new ubg(this, runnable, b), kb.w, 250L);
    }

    @Override // iag
    public final void W() {
        View view = this.I;
        if (view != null) {
            view.postOnAnimation(new tbg(this, (byte) 1));
        }
    }

    @Override // iag
    public final View Y() {
        return this.I;
    }

    public final void a() {
        boolean z = this.a.h;
        boolean z2 = this.n;
        ep epVar = this.e;
        if (!z2 && z) {
            this.n = true;
            epVar.d();
        }
        if (!this.n || z) {
            return;
        }
        this.n = false;
        epVar.e();
    }

    public final float c() {
        jag jagVar = this.H;
        jkf jkfVar = this.d;
        return (jagVar == null || this.K <= 0) ? jkfVar.d.a : Math.max(this.J, jkfVar.d.a);
    }

    public final float d() {
        jag jagVar = this.H;
        jkf jkfVar = this.c;
        return (jagVar == null || this.K <= 0) ? jkfVar.d.a : Math.max(this.J, jkfVar.d.a);
    }

    public final int e() {
        return (this.H == null || this.K <= 0) ? Math.max(f(527).d, this.w) : Math.max(this.J, Math.max(f(527).d, this.w));
    }

    public final wr5 f(int i) {
        mbg mbgVar = this.r;
        return mbgVar != null ? mbgVar.a.f(i) : wr5.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        pm.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + pm.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        if (this.w != 0) {
            tbg tbgVar = this.y;
            pm.r(tbgVar);
            this.s = z ? (byte) 3 : (byte) 2;
            j(this.r);
            if (z) {
                pm.i3(tbgVar, 1000L);
            }
        }
    }

    public final void j(mbg mbgVar) {
        k(mbgVar, this.r != null);
    }

    public final void k(mbg mbgVar, boolean z) {
        wr5 wr5Var;
        wr5 wr5Var2;
        int i;
        t84 t84Var;
        mbg b = b(mbgVar);
        this.r = b;
        if (b != null) {
            jbg jbgVar = b.a;
            wr5Var = wr5.a(jbgVar.f(647), jbgVar.g(647));
            wr5Var2 = jbgVar.f(8);
        } else {
            wr5Var = wr5.e;
            wr5Var2 = wr5Var;
        }
        ek4 ek4Var = this.f;
        cz5 cz5Var = (cz5) ek4Var.c;
        boolean z2 = wr5Var2.d > 0;
        cz5 cz5Var2 = !z ? z2 ? cz5.d : cz5.a : z2 ? cz5.c : cz5.b;
        if (cz5Var != cz5Var2) {
            ek4Var.a(cz5Var2, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && wr5Var2.d > 0) {
            this.w = 0;
        }
        wr5 a = wr5.a(wr5Var2, wr5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        wr5 a2 = wr5.a(wr5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        t84 t84Var2 = this.a;
        jkf jkfVar = this.d;
        jkf jkfVar2 = this.c;
        ikf ikfVar = this.b;
        if (z) {
            if (ikfVar.b(i5 > 0 ? 1.0f : 0.0f)) {
                i = i7;
                t84Var = t84Var2;
            } else {
                t84Var = t84Var2;
                i = i7;
                if (!jkfVar2.b(i9, i8, i7, i6) && !jkfVar.b(i4, i3, i2, i5)) {
                    if (cz5Var != cz5Var2) {
                        runnable.run();
                    }
                }
            }
            t84Var.b();
            ikfVar.c(false);
            jkfVar2.c(false);
            jkfVar.c(false);
            ikfVar.c = i5 > 0 ? 1.0f : 0.0f;
            jkfVar2.e(i9, i8, i, i6);
            jkfVar.e(i4, i3, i2, i5);
            t84 t84Var3 = t84Var;
            t84Var3.c(0.0f);
            t84Var3.a(1.0f);
        } else {
            t84Var2.b();
            ikfVar.d(i5 > 0 ? 1.0f : 0.0f);
            jkfVar2.d(i9, i8, i7, i6);
            jkfVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override // iag
    public final void q(mbg mbgVar) {
        mbg b = b(mbgVar);
        this.J = b != null ? b.a.f(8).d : 0;
        this.h.run();
    }

    @Override // iag
    public final void y() {
        this.K++;
    }

    public mbg b(mbg mbgVar) {
        return mbgVar;
    }
}
