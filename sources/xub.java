// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class xub extends xd8 {
    public boolean j2;
    public final /* synthetic */ svb k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xub(svb svbVar, Context context, boolean z, File file, boolean z2, boolean z3, rvb rvbVar, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, bsb bsbVar, int i3, int i4, s17 s17Var, to0 to0Var, cb3 cb3Var, g30 g30Var, ivb ivbVar) {
        super(context, z, file, z2, z3, rvbVar, activity, i, bitmap, bitmap2, i2, arrayList, bsbVar, i3, i4, s17Var, to0Var, cb3Var, g30Var, ivbVar);
        this.k2 = svbVar;
    }

    @Override // hb4
    public final void B(boolean z) {
        svb svbVar = this.k2;
        svbVar.s1.a(true, z, svbVar.m0);
    }

    @Override // hb4
    public final void C() {
        svb svbVar = this.k2;
        svbVar.z1.I0(false);
        svbVar.g1.clearAnimation();
        ViewPropertyAnimator duration = svbVar.g1.animate().alpha(0.0f).setDuration(180L);
        m93 m93Var = m93.g;
        duration.setInterpolator(m93Var).start();
        if (svbVar.k0 != 2) {
            svbVar.c1.clearAnimation();
            svbVar.c1.animate().alpha(0.0f).setDuration(180L).setInterpolator(m93Var).start();
        }
        P0(o(), false);
    }

    public final void P0(boolean z, boolean z2) {
        svb svbVar = this.k2;
        qqc qqcVar = svbVar.t1;
        if (!z) {
            qqcVar.a(false, z2);
            svbVar.t1.clearAnimation();
            svbVar.t1.animate().alpha(0.0f).withEndAction(new uc8(this, (byte) 1)).setDuration(180L).setInterpolator(m93.g).setStartDelay(z2 ? 500L : 0L).start();
        } else {
            qqcVar.setVisibility(0);
            svbVar.t1.setAlpha(0.0f);
            svbVar.t1.clearAnimation();
            svbVar.t1.animate().alpha(1.0f).setDuration(180L).setInterpolator(m93.g).start();
        }
    }

    @Override // hb4
    public final void d(boolean z) {
        svb svbVar = this.k2;
        svbVar.s1.b(svbVar.g1.getText());
        svbVar.s1.a(false, z && this.j2, null);
    }

    @Override // hb4
    public final void e(boolean z) {
        jb4 jb4Var;
        if (!o()) {
            z = false;
        }
        svb svbVar = this.k2;
        svbVar.g1.clearAnimation();
        ViewPropertyAnimator duration = svbVar.g1.animate().alpha(svbVar.k0 == -1 ? 1.0f : 0.0f).setDuration(180L);
        m93 m93Var = m93.g;
        duration.setInterpolator(m93Var).start();
        svbVar.c1.clearAnimation();
        ViewPropertyAnimator animate = svbVar.c1.animate();
        int i = svbVar.k0;
        animate.alpha((i == -1 || i == 2) ? 1.0f : 0.0f).setDuration(180L).setInterpolator(m93Var).start();
        P0(false, z);
        if (z && (jb4Var = this.n0) != null) {
            v0(jb4Var);
        }
        N0();
        this.V1 = true;
        this.j2 = false;
    }

    @Override // hb4
    public final void f() {
        this.j2 = false;
        P0(o(), false);
        this.k2.s1.a(false, false, null);
    }

    @Override // hb4
    public final void g() {
        this.j2 = true;
        this.k2.z1.I0(false);
        P0(false, false);
    }

    @Override // xd8
    public final void i0() {
        svb svbVar = this.k2;
        svbVar.g1.f.l();
        svbVar.l0(0, false, true);
        jb4 jb4Var = this.n0;
        if (!(jb4Var instanceof d6c) || this.o0) {
            return;
        }
        d6c d6cVar = (d6c) jb4Var;
        if (d6cVar instanceof pf1) {
            pf1 pf1Var = (pf1) d6cVar;
            pf1Var.z();
            if (pf1Var.H0 == null) {
                return;
            }
        }
        this.o0 = true;
        d6cVar.q();
        View focusedView = d6cVar.getFocusedView();
        focusedView.requestFocus();
        cn.I3(focusedView);
    }

    @Override // hb4
    public final void j(boolean z) {
        this.k2.t1.a(z, false);
    }

    @Override // xd8
    public final void s0(boolean z) {
        svb svbVar = this.k2;
        ivb ivbVar = svbVar.b1;
        if (ivbVar != null) {
            ivbVar.x(6, z);
            eb1 eb1Var = svbVar.n1;
            if (eb1Var != null) {
                ((mw8) eb1Var.c).a(svbVar.b1.j(), true);
            }
        }
        jvb jvbVar = svbVar.g1;
        if (jvbVar != null) {
            jvbVar.h0 = z;
            jvbVar.P.b(z);
        }
    }

    @Override // hb4
    public final void x() {
        this.k2.z1.I0(false);
    }
}
