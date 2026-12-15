// default package

import android.graphics.Typeface;
import android.provider.Settings;
import android.view.View;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public class vdd implements tdd, sdd, kcd {
    public lcd E;
    public View F;
    public int G;
    public int H;
    public boolean I;
    public final qb4 a;
    public final inc b = new inc(0.0f);
    public final jnc c = new jnc();
    public final jnc d = new jnc();
    public final qo e = new qo(new int[]{rv7.C});
    public final on4 f;
    public final Runnable h;
    public boolean n;
    public ndd r;
    public byte s;
    public int w;
    public int x;
    public final udd y;

    public vdd(Runnable runnable) {
        q3d q3dVar = new q3d(this, (byte) 2);
        on4 on4Var = new on4();
        on4Var.c = e46.a;
        on4Var.d = new wb5(on4Var, (byte) 27);
        on4Var.b = q3dVar;
        Typeface typeface = bm.a;
        float f = 1.0f;
        try {
            f = Settings.Global.getFloat(a.b.getContentResolver(), "animator_duration_scale", 1.0f);
        } catch (Exception unused) {
        }
        on4Var.a = (long) (f * 250.0f * 1.1f);
        this.f = on4Var;
        this.s = (byte) 1;
        this.y = new udd(this, (byte) 0);
        this.h = runnable;
        this.a = new qb4(0, new qgc(this, runnable, (byte) 6), kb.w, 250L);
    }

    @Override // kcd
    public final void Q() {
        View view = this.F;
        if (view != null) {
            view.postOnAnimation(new udd(this, (byte) 1));
        }
    }

    @Override // kcd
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
        lcd lcdVar = this.E;
        jnc jncVar = this.d;
        return (lcdVar == null || this.H <= 0) ? jncVar.d.a : Math.max(this.G, jncVar.d.a);
    }

    public final float d() {
        lcd lcdVar = this.E;
        jnc jncVar = this.c;
        return (lcdVar == null || this.H <= 0) ? jncVar.d.a : Math.max(this.G, jncVar.d.a);
    }

    public final int e() {
        return (this.E == null || this.H <= 0) ? Math.max(f(527).d, this.w) : Math.max(this.G, Math.max(f(527).d, this.w));
    }

    public final uw5 f(int i) {
        ndd nddVar = this.r;
        return nddVar != null ? nddVar.a.f(i) : uw5.e;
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
            udd uddVar = this.y;
            bm.r(uddVar);
            this.s = z ? (byte) 3 : (byte) 2;
            j(this.r);
            if (z) {
                bm.g3(uddVar, 1000L);
            }
        }
    }

    public final void j(ndd nddVar) {
        k(nddVar, this.r != null);
    }

    public final void k(ndd nddVar, boolean z) {
        uw5 uw5Var;
        uw5 uw5Var2;
        int i;
        qb4 qb4Var;
        ndd b = b(nddVar);
        this.r = b;
        if (b != null) {
            kdd kddVar = b.a;
            uw5Var = uw5.a(kddVar.f(647), kddVar.g(647));
            uw5Var2 = kddVar.f(8);
        } else {
            uw5Var = uw5.e;
            uw5Var2 = uw5Var;
        }
        on4 on4Var = this.f;
        e46 e46Var = (e46) on4Var.c;
        boolean z2 = uw5Var2.d > 0;
        e46 e46Var2 = !z ? z2 ? e46.d : e46.a : z2 ? e46.c : e46.b;
        if (e46Var != e46Var2) {
            on4Var.a(e46Var2, false);
        }
        byte b2 = this.s;
        if (b2 == 2) {
            this.w = 0;
        }
        if (b2 == 3 && uw5Var2.d > 0) {
            this.w = 0;
        }
        uw5 a = uw5.a(uw5Var2, uw5.b(0, 0, 0, this.w));
        int i2 = a.c;
        int i3 = a.b;
        int i4 = a.a;
        int i5 = a.d;
        uw5 a2 = uw5.a(uw5Var, a);
        int i6 = a2.d;
        int i7 = a2.c;
        int i8 = a2.b;
        int i9 = a2.a;
        Runnable runnable = this.h;
        qb4 qb4Var2 = this.a;
        jnc jncVar = this.d;
        jnc jncVar2 = this.c;
        inc incVar = this.b;
        if (z) {
            if (incVar.b(i5 > 0 ? 1.0f : 0.0f)) {
                i = i7;
                qb4Var = qb4Var2;
            } else {
                qb4Var = qb4Var2;
                i = i7;
                if (!jncVar2.b(i9, i8, i7, i6) && !jncVar.b(i4, i3, i2, i5)) {
                    if (e46Var != e46Var2) {
                        runnable.run();
                    }
                }
            }
            qb4Var.b();
            incVar.c(false);
            jncVar2.c(false);
            jncVar.c(false);
            incVar.c = i5 > 0 ? 1.0f : 0.0f;
            jncVar2.e(i9, i8, i, i6);
            jncVar.e(i4, i3, i2, i5);
            qb4 qb4Var3 = qb4Var;
            qb4Var3.c(0.0f);
            qb4Var3.a(1.0f);
        } else {
            qb4Var2.b();
            incVar.d(i5 > 0 ? 1.0f : 0.0f);
            jncVar2.d(i9, i8, i7, i6);
            jncVar.d(i4, i3, i2, i5);
            runnable.run();
        }
        a();
    }

    @Override // kcd
    public final void p(ndd nddVar) {
        ndd b = b(nddVar);
        this.G = b != null ? b.a.f(8).d : 0;
        this.h.run();
    }

    @Override // kcd
    public final void x() {
        this.H++;
    }

    public ndd b(ndd nddVar) {
        return nddVar;
    }
}
