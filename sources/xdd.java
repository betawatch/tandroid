// default package

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class xdd implements vdd, udd, mcd {
    public ncd E;
    public View F;
    public int G;
    public int H;
    public boolean I;
    public final rb4 a;
    public final knc b = new knc(0.0f);
    public final lnc c = new lnc();
    public final lnc d = new lnc();
    public final qo e = new qo(new int[]{sv7.C});
    public final pn4 f;
    public final Runnable h;
    public boolean n;
    public pdd r;
    public byte s;
    public int w;
    public int x;
    public final wdd y;

    public xdd(Runnable runnable) {
        s3d s3dVar = new s3d(this, (byte) 2);
        pn4 pn4Var = new pn4();
        pn4Var.c = f46.a;
        pn4Var.d = new xb5(pn4Var, (byte) 27);
        pn4Var.b = s3dVar;
        Typeface typeface = bm.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        pn4Var.a = (long) (f * 250.0f * 1.1f);
        this.f = pn4Var;
        this.s = (byte) 1;
        this.y = new wdd(this, (byte) 0);
        this.h = runnable;
        this.a = new rb4(0, new sgc(this, runnable, (byte) 6), kb.w, 250L);
    }

    @Override // mcd
    public final void Q() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new wdd(this, (byte) 1));
        }
    }

    @Override // mcd
    public final View S() {
        return this.F;
    }

    public final void a() {
        boolean z = this.a.h;
        boolean z2 = this.n;
        qo qoVar = this.e;
        if (!z2 && z) {
            this.n = true;
            qoVar.d();
        }
        if (!this.n || z) {
            return;
        }
        this.n = false;
        qoVar.e();
    }

    public final float c() {
        ncd ncdVar = this.E;
        lnc lncVar = this.d;
        return (ncdVar == null || this.H <= 0) ? lncVar.d.a : Math.max(this.G, lncVar.d.a);
    }

    public final float d() {
        ncd ncdVar = this.E;
        lnc lncVar = this.c;
        return (ncdVar == null || this.H <= 0) ? lncVar.d.a : Math.max(this.G, lncVar.d.a);
    }

    public final int e() {
        return (this.E == null || this.H <= 0) ? Math.max(f(527).d, this.w) : Math.max(this.G, Math.max(f(527).d, this.w));
    }

    public final vw5 f(int i) {
        pdd pddVar = this.r;
        return pddVar != null ? pddVar.a.f(i) : vw5.e;
    }

    public final void g(int i) {
        if (this.w == i && this.s == 0) {
            return;
        }
        bm.r(this.y);
        this.x = Math.max(this.w, i);
        this.w = i;
        this.s = (byte) 0;
        j(this.r);
    }

    public final void h(int i) {
        if (i > 0) {
            g(i + bm.n);
        } else {
            i(true);
        }
    }

    public final void i(boolean z) {
        if (this.w != 0) {
            wdd wddVar = this.y;
            bm.r(wddVar);
            this.s = z ? (byte) 3 : (byte) 2;
            j(this.r);
            if (z) {
                bm.g3(wddVar, 1000L);
            }
        }
    }

    public final void j(pdd pddVar) {
        k(pddVar, this.r != null);
    }

    public final void k(pdd pddVar, boolean z) {
        vw5 vw5Var;
        vw5 vw5Var2;
        int i;
        rb4 rb4Var;
        pdd b = b(pddVar);
        this.r = b;
        if (b != null) {
            mdd mddVar = b.a;
            vw5Var = vw5.a(mddVar.f(647), mddVar.g(647));
            vw5Var2 = mddVar.f(8);
        } else {
            vw5Var = vw5.e;
            vw5Var2 = vw5Var;
        }
        pn4 pn4Var = this.f;
        f46 f46Var = (f46) pn4Var.c;
        boolean z2 = vw5Var2.d > 0;
        f46 f46Var2 = !z ? z2 ? f46.d : f46.a : z2 ? f46.c : f46.b;
        if (f46Var != f46Var2) {
            pn4Var.a(f46Var2, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && vw5Var2.d > 0) {
            this.w = 0;
        }
        vw5 a = vw5.a(vw5Var2, vw5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        vw5 a2 = vw5.a(vw5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        rb4 rb4Var2 = this.a;
        lnc lncVar = this.d;
        lnc lncVar2 = this.c;
        knc kncVar = this.b;
        if (z) {
            if (kncVar.b(i5 > 0 ? 1.0f : 0.0f)) {
                i = i7;
                rb4Var = rb4Var2;
            } else {
                rb4Var = rb4Var2;
                i = i7;
                if (!lncVar2.b(i9, i8, i7, i6) && !lncVar.b(i4, i3, i2, i5)) {
                    if (f46Var != f46Var2) {
                        runnable.run();
                    }
                }
            }
            rb4Var.b();
            kncVar.c(false);
            lncVar2.c(false);
            lncVar.c(false);
            kncVar.c = i5 > 0 ? 1.0f : 0.0f;
            lncVar2.e(i9, i8, i, i6);
            lncVar.e(i4, i3, i2, i5);
            rb4 rb4Var3 = rb4Var;
            rb4Var3.c(0.0f);
            rb4Var3.a(1.0f);
        } else {
            rb4Var2.b();
            kncVar.d(i5 > 0 ? 1.0f : 0.0f);
            lncVar2.d(i9, i8, i7, i6);
            lncVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override // mcd
    public final void p(pdd pddVar) {
        pdd b = b(pddVar);
        this.G = b != null ? b.a.f(8).d : 0;
        this.h.run();
    }

    @Override // mcd
    public final void x() {
        this.H++;
    }

    public pdd b(pdd pddVar) {
        return pddVar;
    }
}
