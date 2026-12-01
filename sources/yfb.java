// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class yfb extends l18 {
    public boolean t2;
    public final /* synthetic */ ugb u2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yfb(ugb ugbVar, Context context, boolean z, File file, boolean z2, boolean z3, tgb tgbVar, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, cdb cdbVar, int i3, int i4, kr6 kr6Var, em0 em0Var, d73 d73Var, y00 y00Var, jgb jgbVar) {
        super(context, z, file, z2, z3, tgbVar, activity, i, bitmap, bitmap2, i2, arrayList, cdbVar, i3, i4, kr6Var, em0Var, d73Var, y00Var, jgbVar);
        this.u2 = ugbVar;
    }

    @Override // n54
    public final void B(boolean z) {
        ugb ugbVar = this.u2;
        ugbVar.p1.a(true, z, ugbVar.j0);
    }

    @Override // n54
    public final void C() {
        ugb ugbVar = this.u2;
        ugbVar.w1.N0(false);
        ugbVar.d1.clearAnimation();
        ViewPropertyAnimator duration = ugbVar.d1.animate().alpha(0.0f).setDuration(180L);
        q53 q53Var = q53.g;
        duration.setInterpolator(q53Var).start();
        if (ugbVar.h0 != 2) {
            ugbVar.Z0.clearAnimation();
            ugbVar.Z0.animate().alpha(0.0f).setDuration(180L).setInterpolator(q53Var).start();
        }
        U0(o(), false);
    }

    public final void U0(boolean z, boolean z2) {
        ugb ugbVar = this.u2;
        mac macVar = ugbVar.q1;
        if (!z) {
            macVar.a(false, z2);
            ugbVar.q1.clearAnimation();
            ugbVar.q1.animate().alpha(0.0f).withEndAction(new k08(this, (byte) 1)).setDuration(180L).setInterpolator(q53.g).setStartDelay(z2 ? 500L : 0L).start();
        } else {
            macVar.setVisibility(0);
            ugbVar.q1.setAlpha(0.0f);
            ugbVar.q1.clearAnimation();
            ugbVar.q1.animate().alpha(1.0f).setDuration(180L).setInterpolator(q53.g).start();
        }
    }

    @Override // n54
    public final void d(boolean z) {
        ugb ugbVar = this.u2;
        ugbVar.p1.b(ugbVar.d1.getText());
        ugbVar.p1.a(false, z && this.t2, null);
    }

    @Override // n54
    public final void e(boolean z) {
        p54 p54Var;
        if (!o()) {
            z = false;
        }
        ugb ugbVar = this.u2;
        ugbVar.d1.clearAnimation();
        ViewPropertyAnimator duration = ugbVar.d1.animate().alpha(ugbVar.h0 == -1 ? 1.0f : 0.0f).setDuration(180L);
        q53 q53Var = q53.g;
        duration.setInterpolator(q53Var).start();
        ugbVar.Z0.clearAnimation();
        ViewPropertyAnimator animate = ugbVar.Z0.animate();
        int i = ugbVar.h0;
        animate.alpha((i == -1 || i == 2) ? 1.0f : 0.0f).setDuration(180L).setInterpolator(q53Var).start();
        U0(false, z);
        if (z && (p54Var = this.z0) != null) {
            B0(p54Var);
        }
        S0();
        this.f2 = true;
        this.t2 = false;
    }

    @Override // n54
    public final void f() {
        this.t2 = false;
        U0(o(), false);
        this.u2.p1.a(false, false, null);
    }

    @Override // n54
    public final void g() {
        this.t2 = true;
        this.u2.w1.N0(false);
        U0(false, false);
    }

    @Override // n54
    public final void j(boolean z) {
        this.u2.q1.a(z, false);
    }

    @Override // l18
    public final void o0() {
        ugb ugbVar = this.u2;
        ugbVar.d1.f.l();
        ugbVar.l0(0, false, true);
        p54 p54Var = this.z0;
        if (!(p54Var instanceof vqb) || this.A0) {
            return;
        }
        vqb vqbVar = (vqb) p54Var;
        if (vqbVar instanceof yc1) {
            yc1 yc1Var = (yc1) vqbVar;
            yc1Var.z();
            if (yc1Var.E0 == null) {
                return;
            }
        }
        this.A0 = true;
        vqbVar.q();
        View focusedView = vqbVar.getFocusedView();
        focusedView.requestFocus();
        gl.F3(focusedView);
    }

    @Override // n54
    public final void x() {
        this.u2.w1.N0(false);
    }

    @Override // l18
    public final void y0(boolean z) {
        ugb ugbVar = this.u2;
        jgb jgbVar = ugbVar.Y0;
        if (jgbVar != null) {
            jgbVar.x(6, z);
            m81 m81Var = ugbVar.k1;
            if (m81Var != null) {
                ((ak8) m81Var.c).a(ugbVar.Y0.j(), true);
            }
        }
        kgb kgbVar = ugbVar.d1;
        if (kgbVar != null) {
            kgbVar.e0 = z;
            kgbVar.M.b(z);
        }
    }
}
