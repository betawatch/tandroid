// default package

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class zdd implements xdd, wdd, ocd {
    public pcd E;
    public View F;
    public int G;
    public int H;
    public boolean I;
    public final rb4 a;
    public final nnc b = new nnc(0.0f);
    public final onc c = new onc();
    public final onc d = new onc();
    public final qo e = new qo(new int[]{uv7.C});
    public final pn4 f;
    public final Runnable h;
    public boolean n;
    public rdd r;
    public byte s;
    public int w;
    public int x;
    public final ydd y;

    public zdd(Runnable runnable) {
        u3d u3dVar = new u3d(this, (byte) 2);
        pn4 pn4Var = new pn4();
        pn4Var.c = h46.a;
        pn4Var.d = new ra5(pn4Var, (byte) 28);
        pn4Var.b = u3dVar;
        Typeface typeface = bm.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        pn4Var.a = (long) (f * 250.0f * 1.1f);
        this.f = pn4Var;
        this.s = (byte) 1;
        this.y = new ydd(this, (byte) 0);
        this.h = runnable;
        this.a = new rb4(0, new ugc(this, runnable, (byte) 6), kb.w, 250L);
    }

    @Override // ocd
    public final void Q() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new ydd(this, (byte) 1));
        }
    }

    @Override // ocd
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
        pcd pcdVar = this.E;
        onc oncVar = this.d;
        return (pcdVar == null || this.H <= 0) ? oncVar.d.a : Math.max(this.G, oncVar.d.a);
    }

    public final float d() {
        pcd pcdVar = this.E;
        onc oncVar = this.c;
        return (pcdVar == null || this.H <= 0) ? oncVar.d.a : Math.max(this.G, oncVar.d.a);
    }

    public final int e() {
        return (this.E == null || this.H <= 0) ? Math.max(f(527).d, this.w) : Math.max(this.G, Math.max(f(527).d, this.w));
    }

    public final xw5 f(int i) {
        rdd rddVar = this.r;
        return rddVar != null ? rddVar.a.f(i) : xw5.e;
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
            ydd yddVar = this.y;
            bm.r(yddVar);
            this.s = z ? (byte) 3 : (byte) 2;
            j(this.r);
            if (z) {
                bm.g3(yddVar, 1000L);
            }
        }
    }

    public final void j(rdd rddVar) {
        k(rddVar, this.r != null);
    }

    public final void k(rdd rddVar, boolean z) {
        xw5 xw5Var;
        xw5 xw5Var2;
        int i;
        rb4 rb4Var;
        rdd b = b(rddVar);
        this.r = b;
        if (b != null) {
            odd oddVar = b.a;
            xw5Var = xw5.a(oddVar.f(647), oddVar.g(647));
            xw5Var2 = oddVar.f(8);
        } else {
            xw5Var = xw5.e;
            xw5Var2 = xw5Var;
        }
        pn4 pn4Var = this.f;
        h46 h46Var = (h46) pn4Var.c;
        boolean z2 = xw5Var2.d > 0;
        h46 h46Var2 = !z ? z2 ? h46.d : h46.a : z2 ? h46.c : h46.b;
        if (h46Var != h46Var2) {
            pn4Var.a(h46Var2, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && xw5Var2.d > 0) {
            this.w = 0;
        }
        xw5 a = xw5.a(xw5Var2, xw5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        xw5 a2 = xw5.a(xw5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        rb4 rb4Var2 = this.a;
        onc oncVar = this.d;
        onc oncVar2 = this.c;
        nnc nncVar = this.b;
        if (z) {
            if (nncVar.b(i5 > 0 ? 1.0f : 0.0f)) {
                i = i7;
                rb4Var = rb4Var2;
            } else {
                rb4Var = rb4Var2;
                i = i7;
                if (!oncVar2.b(i9, i8, i7, i6) && !oncVar.b(i4, i3, i2, i5)) {
                    if (h46Var != h46Var2) {
                        runnable.run();
                    }
                }
            }
            rb4Var.b();
            nncVar.c(false);
            oncVar2.c(false);
            oncVar.c(false);
            nncVar.c = i5 > 0 ? 1.0f : 0.0f;
            oncVar2.e(i9, i8, i, i6);
            oncVar.e(i4, i3, i2, i5);
            rb4 rb4Var3 = rb4Var;
            rb4Var3.c(0.0f);
            rb4Var3.a(1.0f);
        } else {
            rb4Var2.b();
            nncVar.d(i5 > 0 ? 1.0f : 0.0f);
            oncVar2.d(i9, i8, i7, i6);
            oncVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override // ocd
    public final void p(rdd rddVar) {
        rdd b = b(rddVar);
        this.G = b != null ? b.a.f(8).d : 0;
        this.h.run();
    }

    @Override // ocd
    public final void x() {
        this.H++;
    }

    public rdd b(rdd rddVar) {
        return rddVar;
    }
}
