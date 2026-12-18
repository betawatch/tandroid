// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewPropertyAnimator;
import java.io.File;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class vsb extends ic8 {
    public boolean h2;
    public final /* synthetic */ qtb i2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vsb(qtb qtbVar, Context context, boolean z, File file, boolean z2, boolean z3, ptb ptbVar, Activity activity, int i, Bitmap bitmap, Bitmap bitmap2, int i2, ArrayList arrayList, aqb aqbVar, int i3, int i4, h07 h07Var, tn0 tn0Var, y93 y93Var, f20 f20Var, gtb gtbVar) {
        super(context, z, file, z2, z3, ptbVar, activity, i, bitmap, bitmap2, i2, arrayList, aqbVar, i3, i4, h07Var, tn0Var, y93Var, f20Var, gtbVar);
        this.i2 = qtbVar;
    }

    @Override // aa4
    public final void B(boolean z) {
        qtb qtbVar = this.i2;
        qtbVar.s1.a(true, z, qtbVar.m0);
    }

    @Override // aa4
    public final void C() {
        qtb qtbVar = this.i2;
        qtbVar.z1.I0(false);
        qtbVar.g1.clearAnimation();
        ViewPropertyAnimator duration = qtbVar.g1.animate().alpha(0.0f).setDuration(180L);
        i83 i83Var = i83.g;
        duration.setInterpolator(i83Var).start();
        if (qtbVar.k0 != 2) {
            qtbVar.c1.clearAnimation();
            qtbVar.c1.animate().alpha(0.0f).setDuration(180L).setInterpolator(i83Var).start();
        }
        P0(o(), false);
    }

    public final void P0(boolean z, boolean z2) {
        qtb qtbVar = this.i2;
        koc kocVar = qtbVar.t1;
        if (!z) {
            kocVar.a(false, z2);
            qtbVar.t1.clearAnimation();
            qtbVar.t1.animate().alpha(0.0f).withEndAction(new gb8(this, (byte) 1)).setDuration(180L).setInterpolator(i83.g).setStartDelay(z2 ? 500L : 0L).start();
        } else {
            kocVar.setVisibility(0);
            qtbVar.t1.setAlpha(0.0f);
            qtbVar.t1.clearAnimation();
            qtbVar.t1.animate().alpha(1.0f).setDuration(180L).setInterpolator(i83.g).start();
        }
    }

    @Override // aa4
    public final void d(boolean z) {
        qtb qtbVar = this.i2;
        qtbVar.s1.b(qtbVar.g1.getText());
        qtbVar.s1.a(false, z && this.h2, null);
    }

    @Override // aa4
    public final void e(boolean z) {
        ca4 ca4Var;
        if (!o()) {
            z = false;
        }
        qtb qtbVar = this.i2;
        qtbVar.g1.clearAnimation();
        ViewPropertyAnimator duration = qtbVar.g1.animate().alpha(qtbVar.k0 == -1 ? 1.0f : 0.0f).setDuration(180L);
        i83 i83Var = i83.g;
        duration.setInterpolator(i83Var).start();
        qtbVar.c1.clearAnimation();
        ViewPropertyAnimator animate = qtbVar.c1.animate();
        int i = qtbVar.k0;
        animate.alpha((i == -1 || i == 2) ? 1.0f : 0.0f).setDuration(180L).setInterpolator(i83Var).start();
        P0(false, z);
        if (z && (ca4Var = this.n0) != null) {
            v0(ca4Var);
        }
        N0();
        this.T1 = true;
        this.h2 = false;
    }

    @Override // aa4
    public final void f() {
        this.h2 = false;
        P0(o(), false);
        this.i2.s1.a(false, false, null);
    }

    @Override // aa4
    public final void g() {
        this.h2 = true;
        this.i2.z1.I0(false);
        P0(false, false);
    }

    @Override // ic8
    public final void i0() {
        qtb qtbVar = this.i2;
        qtbVar.g1.f.l();
        qtbVar.l0(0, false, true);
        ca4 ca4Var = this.n0;
        if (!(ca4Var instanceof b4c) || this.o0) {
            return;
        }
        b4c b4cVar = (b4c) ca4Var;
        if (b4cVar instanceof pe1) {
            pe1 pe1Var = (pe1) b4cVar;
            pe1Var.z();
            if (pe1Var.H0 == null) {
                return;
            }
        }
        this.o0 = true;
        b4cVar.q();
        View focusedView = b4cVar.getFocusedView();
        focusedView.requestFocus();
        cm.H3(focusedView);
    }

    @Override // aa4
    public final void j(boolean z) {
        this.i2.t1.a(z, false);
    }

    @Override // ic8
    public final void s0(boolean z) {
        qtb qtbVar = this.i2;
        gtb gtbVar = qtbVar.b1;
        if (gtbVar != null) {
            gtbVar.x(6, z);
            ea1 ea1Var = qtbVar.n1;
            if (ea1Var != null) {
                ((zu8) ea1Var.c).a(qtbVar.b1.j(), true);
            }
        }
        htb htbVar = qtbVar.g1;
        if (htbVar != null) {
            htbVar.h0 = z;
            htbVar.P.b(z);
        }
    }

    @Override // aa4
    public final void x() {
        this.i2.z1.I0(false);
    }
}
