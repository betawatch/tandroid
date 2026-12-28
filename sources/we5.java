// default package

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class we5 extends fi5 {
    public final /* synthetic */ mg5 U0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we5(mg5 mg5Var, LaunchActivity launchActivity, qx qxVar, ov ovVar, ArrayList arrayList, ne2 ne2Var, mg5 mg5Var2) {
        super(launchActivity, qxVar, ovVar, arrayList, ne2Var, mg5Var2);
        this.U0 = mg5Var;
    }

    @Override // fi5, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.U0.N4) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // fi5
    public final void g(boolean z) {
        mg5 mg5Var = this.U0;
        a01 a01Var = mg5Var.G1;
        qx qxVar = mg5Var.I1;
        rg5 rg5Var = mg5Var.g4;
        we5 we5Var = mg5Var.S3;
        ov ovVar = mg5Var.d4;
        mg5Var.k2 = z;
        if (mg5.u5) {
            if (z || !we5Var.b) {
                return;
            }
            mg5Var.f4.H(mg5Var.e4, false, true);
            return;
        }
        if (z) {
            mg5Var.b2[0].d(1, false);
            we5Var.O0[0].d(2, false);
            if (!we5Var.b) {
                qxVar.setVisibility(0);
                a01Var.setVisibility(0);
            }
            mg5Var.H1(true, false);
            mg5Var.n1.requestLayout();
            if (ovVar.getVisibility() != 0) {
                ovVar.setVisibility(0);
                rg5Var.F(ovVar, true);
                rg5Var.G(ovVar, false);
            } else {
                rg5Var.F(ovVar, true);
                mg5Var.z0(true);
            }
        } else {
            if (we5Var.b) {
                a01Var.setVisibility(8);
                qxVar.setVisibility(8);
            } else {
                ovVar.setVisibility(8);
                rg5Var.F(ovVar, false);
            }
            if (ovVar.getVisibility() == 0) {
                for (int i = 0; i < ovVar.getChildCount(); i++) {
                    View childAt = ovVar.getChildAt(i);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((qg5) childAt).setProgressToFullscreen(we5Var.c);
                }
            }
        }
        mg5Var.z4.setVisibility(z ? 0 : 8);
        if (mg5Var.k2) {
            return;
        }
        mg5Var.z0(true);
    }

    @Override // fi5
    public final void j() {
        invalidate();
        mg5 mg5Var = this.U0;
        float f = mg5Var.M3;
        we5 we5Var = mg5Var.S3;
        mg5Var.I0 = nm.U0(Math.max(f, we5Var == null ? 0.0f : we5Var.c), 1.0f, aje.v0(null, aje.Sg, false), aje.v0(null, aje.Pg, false));
        mg5Var.b.invalidate();
        mg5Var.q1(mg5Var.M3);
    }
}
