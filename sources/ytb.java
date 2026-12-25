// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ytb extends xc8 {
    public boolean j2;
    public final /* synthetic */ uub k2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ytb(uub uubVar, Context context, boolean z, File file, boolean z2, boolean z3, tub tubVar, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, crb crbVar, int i3, int i4, d17 d17Var, so0 so0Var, ab3 ab3Var, g30 g30Var, jub jubVar) {
        super(context, z, file, z2, z3, tubVar, activity, i, bitmap, bitmap2, i2, arrayList, crbVar, i3, i4, d17Var, so0Var, ab3Var, g30Var, jubVar);
        this.k2 = uubVar;
    }

    @Override // fb4
    public final void B(boolean z) {
        uub uubVar = this.k2;
        uubVar.s1.a(true, z, uubVar.m0);
    }

    @Override // fb4
    public final void C() {
        uub uubVar = this.k2;
        uubVar.z1.I0(false);
        uubVar.g1.clearAnimation();
        ViewPropertyAnimator duration = uubVar.g1.animate().alpha(0.0f).setDuration(180L);
        k93 k93Var = k93.g;
        duration.setInterpolator(k93Var).start();
        if (uubVar.k0 != 2) {
            uubVar.c1.clearAnimation();
            uubVar.c1.animate().alpha(0.0f).setDuration(180L).setInterpolator(k93Var).start();
        }
        P0(o(), false);
    }

    public final void P0(boolean z, boolean z2) {
        uub uubVar = this.k2;
        hpc hpcVar = uubVar.t1;
        if (!z) {
            hpcVar.a(false, z2);
            uubVar.t1.clearAnimation();
            uubVar.t1.animate().alpha(0.0f).withEndAction(new vb8(this, (byte) 1)).setDuration(180L).setInterpolator(k93.g).setStartDelay(z2 ? 500L : 0L).start();
        } else {
            hpcVar.setVisibility(0);
            uubVar.t1.setAlpha(0.0f);
            uubVar.t1.clearAnimation();
            uubVar.t1.animate().alpha(1.0f).setDuration(180L).setInterpolator(k93.g).start();
        }
    }

    @Override // fb4
    public final void d(boolean z) {
        uub uubVar = this.k2;
        uubVar.s1.b(uubVar.g1.getText());
        uubVar.s1.a(false, z && this.j2, null);
    }

    @Override // fb4
    public final void e(boolean z) {
        hb4 hb4Var;
        if (!o()) {
            z = false;
        }
        uub uubVar = this.k2;
        uubVar.g1.clearAnimation();
        ViewPropertyAnimator duration = uubVar.g1.animate().alpha(uubVar.k0 == -1 ? 1.0f : 0.0f).setDuration(180L);
        k93 k93Var = k93.g;
        duration.setInterpolator(k93Var).start();
        uubVar.c1.clearAnimation();
        ViewPropertyAnimator animate = uubVar.c1.animate();
        int i = uubVar.k0;
        animate.alpha((i == -1 || i == 2) ? 1.0f : 0.0f).setDuration(180L).setInterpolator(k93Var).start();
        P0(false, z);
        if (z && (hb4Var = this.n0) != null) {
            v0(hb4Var);
        }
        N0();
        this.V1 = true;
        this.j2 = false;
    }

    @Override // fb4
    public final void f() {
        this.j2 = false;
        P0(o(), false);
        this.k2.s1.a(false, false, null);
    }

    @Override // fb4
    public final void g() {
        this.j2 = true;
        this.k2.z1.I0(false);
        P0(false, false);
    }

    @Override // xc8
    public final void i0() {
        uub uubVar = this.k2;
        uubVar.g1.f.l();
        uubVar.l0(0, false, true);
        hb4 hb4Var = this.n0;
        if (!(hb4Var instanceof w4c) || this.o0) {
            return;
        }
        w4c w4cVar = (w4c) hb4Var;
        if (w4cVar instanceof nf1) {
            nf1 nf1Var = (nf1) w4cVar;
            nf1Var.z();
            if (nf1Var.H0 == null) {
                return;
            }
        }
        this.o0 = true;
        w4cVar.q();
        View focusedView = w4cVar.getFocusedView();
        focusedView.requestFocus();
        cn.I3(focusedView);
    }

    @Override // fb4
    public final void j(boolean z) {
        this.k2.t1.a(z, false);
    }

    @Override // xc8
    public final void s0(boolean z) {
        uub uubVar = this.k2;
        jub jubVar = uubVar.b1;
        if (jubVar != null) {
            jubVar.x(6, z);
            cb1 cb1Var = uubVar.n1;
            if (cb1Var != null) {
                ((mv8) cb1Var.c).a(uubVar.b1.j(), true);
            }
        }
        kub kubVar = uubVar.g1;
        if (kubVar != null) {
            kubVar.h0 = z;
            kubVar.P.b(z);
        }
    }

    @Override // fb4
    public final void x() {
        this.k2.z1.I0(false);
    }
}
