// default package

import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public class zqd implements xqd, wqd, opd {
    public ppd H;
    public View I;
    public int J;
    public int K;
    public boolean L;
    public final ig4 a;
    public final vyc b = new vyc(0.0f);
    public final wyc c = new wyc();
    public final wyc d = new wyc();
    public final rp e = new rp(new int[]{j38.C});
    public final ns4 f;
    public final Runnable h;
    public boolean n;
    public rqd r;
    public byte s;
    public int w;
    public int x;
    public final yqd y;

    /* JADX WARN: Multi-variable type inference failed */
    public zqd(Runnable runnable) {
        x8d x8dVar = new x8d(this, (byte) 5);
        ns4 ns4Var = new ns4();
        ns4Var.c = ta6.a;
        ns4Var.d = new u46(ns4Var, (byte) 3);
        ns4Var.b = x8dVar;
        ns4Var.a = (long) (cn.x0() * 250.0f * 1.1f);
        this.f = ns4Var;
        this.s = (byte) 1;
        this.y = new yqd(this, (byte) 0);
        this.h = runnable;
        this.a = new ig4(0, new s8b(this, runnable, 0 == true ? 1 : 0, (byte) 10), kb.w, 250L);
    }

    @Override // opd
    public final void V() {
        View view = this.I;
        if (view != null) {
            view.postOnAnimation(new yqd(this, (byte) 1));
        }
    }

    @Override // opd
    public final View X() {
        return this.I;
    }

    public final void a() {
        boolean z = this.a.h;
        boolean z2 = this.n;
        rp rpVar = this.e;
        if (!z2 && z) {
            this.n = true;
            rpVar.d();
        }
        if (!this.n || z) {
            return;
        }
        this.n = false;
        rpVar.e();
    }

    public final float c() {
        ppd ppdVar = this.H;
        wyc wycVar = this.d;
        return (ppdVar == null || this.K <= 0) ? wycVar.d.a : Math.max(this.J, wycVar.d.a);
    }

    public final float d() {
        ppd ppdVar = this.H;
        wyc wycVar = this.c;
        return (ppdVar == null || this.K <= 0) ? wycVar.d.a : Math.max(this.J, wycVar.d.a);
    }

    public final int e() {
        return (this.H == null || this.K <= 0) ? Math.max(f(527).d, this.w) : Math.max(this.J, Math.max(f(527).d, this.w));
    }

    public final b36 f(int i) {
        rqd rqdVar = this.r;
        return rqdVar != null ? rqdVar.a.f(i) : b36.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        cn.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + cn.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        if (this.w != 0) {
            yqd yqdVar = this.y;
            cn.r(yqdVar);
            this.s = z ? (byte) 3 : (byte) 2;
            j(this.r);
            if (z) {
                cn.h3(yqdVar, 1000L);
            }
        }
    }

    public final void j(rqd rqdVar) {
        k(rqdVar, this.r != null);
    }

    public final void k(rqd rqdVar, boolean z) {
        b36 b36Var;
        b36 b36Var2;
        int i;
        ig4 ig4Var;
        rqd b = b(rqdVar);
        this.r = b;
        if (b != null) {
            oqd oqdVar = b.a;
            b36Var = b36.a(oqdVar.f(647), oqdVar.g(647));
            b36Var2 = oqdVar.f(8);
        } else {
            b36Var = b36.e;
            b36Var2 = b36Var;
        }
        ns4 ns4Var = this.f;
        ta6 ta6Var = (ta6) ns4Var.c;
        boolean z2 = b36Var2.d > 0;
        ta6 ta6Var2 = !z ? z2 ? ta6.d : ta6.a : z2 ? ta6.c : ta6.b;
        if (ta6Var != ta6Var2) {
            ns4Var.a(ta6Var2, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && b36Var2.d > 0) {
            this.w = 0;
        }
        b36 a = b36.a(b36Var2, b36.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        b36 a2 = b36.a(b36Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        ig4 ig4Var2 = this.a;
        wyc wycVar = this.d;
        wyc wycVar2 = this.c;
        vyc vycVar = this.b;
        if (z) {
            if (vycVar.b(i5 > 0 ? 1.0f : 0.0f)) {
                i = i7;
                ig4Var = ig4Var2;
            } else {
                ig4Var = ig4Var2;
                i = i7;
                if (!wycVar2.b(i9, i8, i7, i6) && !wycVar.b(i4, i3, i2, i5)) {
                    if (ta6Var != ta6Var2) {
                        runnable.run();
                    }
                }
            }
            ig4Var.b();
            vycVar.c(false);
            wycVar2.c(false);
            wycVar.c(false);
            vycVar.c = i5 > 0 ? 1.0f : 0.0f;
            wycVar2.e(i9, i8, i, i6);
            wycVar.e(i4, i3, i2, i5);
            ig4 ig4Var3 = ig4Var;
            ig4Var3.c(0.0f);
            ig4Var3.a(1.0f);
        } else {
            ig4Var2.b();
            vycVar.d(i5 > 0 ? 1.0f : 0.0f);
            wycVar2.d(i9, i8, i7, i6);
            wycVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override // opd
    public final void q(rqd rqdVar) {
        rqd b = b(rqdVar);
        this.J = b != null ? b.a.f(8).d : 0;
        this.h.run();
    }

    @Override // opd
    public final void z() {
        this.K++;
    }

    public rqd b(rqd rqdVar) {
        return rqdVar;
    }
}
