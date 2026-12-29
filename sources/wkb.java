// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class wkb extends q78 {
    public boolean j2;
    public final /* synthetic */ rlb k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wkb(rlb rlbVar, Context context, boolean z, File file, boolean z2, boolean z3, qlb qlbVar, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, fib fibVar, int i3, int i4, tv6 tv6Var, tn0 tn0Var, y73 y73Var, p20 p20Var, hlb hlbVar) {
        super(context, z, file, z2, z3, qlbVar, activity, i, bitmap, bitmap2, i2, arrayList, fibVar, i3, i4, tv6Var, tn0Var, y73Var, p20Var, hlbVar);
        this.k2 = rlbVar;
    }

    @Override // m74
    public final void B(boolean z) {
        rlb rlbVar = this.k2;
        rlbVar.s1.a(true, z, rlbVar.m0);
    }

    @Override // m74
    public final void C() {
        rlb rlbVar = this.k2;
        rlbVar.z1.I0(false);
        rlbVar.g1.clearAnimation();
        ViewPropertyAnimator duration = rlbVar.g1.animate().alpha(0.0f).setDuration(180L);
        i63 i63Var = i63.g;
        duration.setInterpolator(i63Var).start();
        if (rlbVar.k0 != 2) {
            rlbVar.c1.clearAnimation();
            rlbVar.c1.animate().alpha(0.0f).setDuration(180L).setInterpolator(i63Var).start();
        }
        P0(o(), false);
    }

    public final void P0(boolean z, boolean z2) {
        rlb rlbVar = this.k2;
        j4f j4fVar = rlbVar.t1;
        if (!z) {
            j4fVar.a(false, z2);
            rlbVar.t1.clearAnimation();
            rlbVar.t1.animate().alpha(0.0f).withEndAction(new p68(this, (byte) 1)).setDuration(180L).setInterpolator(i63.g).setStartDelay(z2 ? 500L : 0L).start();
        } else {
            j4fVar.setVisibility(0);
            rlbVar.t1.setAlpha(0.0f);
            rlbVar.t1.clearAnimation();
            rlbVar.t1.animate().alpha(1.0f).setDuration(180L).setInterpolator(i63.g).start();
        }
    }

    @Override // m74
    public final void d(boolean z) {
        rlb rlbVar = this.k2;
        rlbVar.s1.b(rlbVar.g1.getText());
        rlbVar.s1.a(false, z && this.j2, null);
    }

    @Override // m74
    public final void e(boolean z) {
        o74 o74Var;
        if (!o()) {
            z = false;
        }
        rlb rlbVar = this.k2;
        rlbVar.g1.clearAnimation();
        ViewPropertyAnimator duration = rlbVar.g1.animate().alpha(rlbVar.k0 == -1 ? 1.0f : 0.0f).setDuration(180L);
        i63 i63Var = i63.g;
        duration.setInterpolator(i63Var).start();
        rlbVar.c1.clearAnimation();
        ViewPropertyAnimator animate = rlbVar.c1.animate();
        int i = rlbVar.k0;
        animate.alpha((i == -1 || i == 2) ? 1.0f : 0.0f).setDuration(180L).setInterpolator(i63Var).start();
        P0(false, z);
        if (z && (o74Var = this.n0) != null) {
            v0(o74Var);
        }
        N0();
        this.V1 = true;
        this.j2 = false;
    }

    @Override // m74
    public final void f() {
        this.j2 = false;
        P0(o(), false);
        this.k2.s1.a(false, false, null);
    }

    @Override // m74
    public final void g() {
        this.j2 = true;
        this.k2.z1.I0(false);
        P0(false, false);
    }

    @Override // q78
    public final void i0() {
        rlb rlbVar = this.k2;
        rlbVar.g1.f.l();
        rlbVar.l0(0, false, true);
        o74 o74Var = this.n0;
        if (!(o74Var instanceof pje) || this.o0) {
            return;
        }
        pje pjeVar = (pje) o74Var;
        if (pjeVar instanceof be1) {
            be1 be1Var = (be1) pjeVar;
            be1Var.z();
            if (be1Var.H0 == null) {
                return;
            }
        }
        this.o0 = true;
        pjeVar.q();
        View focusedView = pjeVar.getFocusedView();
        focusedView.requestFocus();
        nm.J3(focusedView);
    }

    @Override // m74
    public final void j(boolean z) {
        this.k2.t1.a(z, false);
    }

    @Override // q78
    public final void s0(boolean z) {
        rlb rlbVar = this.k2;
        hlb hlbVar = rlbVar.b1;
        if (hlbVar != null) {
            hlbVar.x(6, z);
            u91 u91Var = rlbVar.n1;
            if (u91Var != null) {
                ((pp8) u91Var.c).a(rlbVar.b1.j(), true);
            }
        }
        ilb ilbVar = rlbVar.g1;
        if (ilbVar != null) {
            ilbVar.h0 = z;
            ilbVar.P.b(z);
        }
    }

    @Override // m74
    public final void x() {
        this.k2.z1.I0(false);
    }
}
