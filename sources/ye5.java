// default package

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ye5 extends hi5 {
    public final /* synthetic */ og5 U0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ye5(og5 og5Var, LaunchActivity launchActivity, qx qxVar, ov ovVar, ArrayList arrayList, oe2 oe2Var, og5 og5Var2) {
        super(launchActivity, qxVar, ovVar, arrayList, oe2Var, og5Var2);
        this.U0 = og5Var;
    }

    @Override // hi5, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.U0.N4) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // hi5
    public final void g(boolean z) {
        og5 og5Var = this.U0;
        a01 a01Var = og5Var.G1;
        qx qxVar = og5Var.I1;
        tg5 tg5Var = og5Var.g4;
        ye5 ye5Var = og5Var.S3;
        ov ovVar = og5Var.d4;
        og5Var.k2 = z;
        if (og5.u5) {
            if (z || !ye5Var.b) {
                return;
            }
            og5Var.f4.H(og5Var.e4, false, true);
            return;
        }
        if (z) {
            og5Var.b2[0].d(1, false);
            ye5Var.O0[0].d(2, false);
            if (!ye5Var.b) {
                qxVar.setVisibility(0);
                a01Var.setVisibility(0);
            }
            og5Var.H1(true, false);
            og5Var.n1.requestLayout();
            if (ovVar.getVisibility() != 0) {
                ovVar.setVisibility(0);
                tg5Var.F(ovVar, true);
                tg5Var.G(ovVar, false);
            } else {
                tg5Var.F(ovVar, true);
                og5Var.z0(true);
            }
        } else {
            if (ye5Var.b) {
                a01Var.setVisibility(8);
                qxVar.setVisibility(8);
            } else {
                ovVar.setVisibility(8);
                tg5Var.F(ovVar, false);
            }
            if (ovVar.getVisibility() == 0) {
                for (int i = 0; i < ovVar.getChildCount(); i++) {
                    View childAt = ovVar.getChildAt(i);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((sg5) childAt).setProgressToFullscreen(ye5Var.c);
                }
            }
        }
        og5Var.z4.setVisibility(z ? 0 : 8);
        if (og5Var.k2) {
            return;
        }
        og5Var.z0(true);
    }

    @Override // hi5
    public final void j() {
        invalidate();
        og5 og5Var = this.U0;
        float f = og5Var.M3;
        ye5 ye5Var = og5Var.S3;
        og5Var.I0 = nm.U0(Math.max(f, ye5Var == null ? 0.0f : ye5Var.c), 1.0f, yle.v0(null, yle.Sg, false), yle.v0(null, yle.Pg, false));
        og5Var.b.invalidate();
        og5Var.q1(og5Var.M3);
    }
}
