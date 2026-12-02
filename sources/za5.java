// default package

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class za5 extends hf5 {
    public final /* synthetic */ ed5 R0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za5(ed5 ed5Var, LaunchActivity launchActivity, mc5 mc5Var, va5 va5Var, ArrayList arrayList, le2 le2Var, ed5 ed5Var2) {
        super(launchActivity, mc5Var, va5Var, arrayList, le2Var, ed5Var2);
        this.R0 = ed5Var;
    }

    @Override // hf5, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.R0.K4) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // hf5
    public final void g(boolean z) {
        ed5 ed5Var = this.R0;
        xb5 xb5Var = ed5Var.D1;
        mc5 mc5Var = ed5Var.F1;
        kd5 kd5Var = ed5Var.d4;
        za5 za5Var = ed5Var.P3;
        va5 va5Var = ed5Var.a4;
        ed5Var.h2 = z;
        if (ed5.r5) {
            if (z || !za5Var.b) {
                return;
            }
            ed5Var.c4.H(ed5Var.b4, false, true);
            return;
        }
        if (z) {
            ed5Var.Y1[0].d(1, false);
            za5Var.L0[0].d(2, false);
            if (!za5Var.b) {
                mc5Var.setVisibility(0);
                xb5Var.setVisibility(0);
            }
            ed5Var.G1(true, false);
            ed5Var.k1.requestLayout();
            if (va5Var.getVisibility() != 0) {
                va5Var.setVisibility(0);
                kd5Var.F(va5Var, true);
                kd5Var.G(va5Var, false);
            } else {
                kd5Var.F(va5Var, true);
                ed5Var.y0(true);
            }
        } else {
            if (za5Var.b) {
                xb5Var.setVisibility(8);
                mc5Var.setVisibility(8);
            } else {
                va5Var.setVisibility(8);
                kd5Var.F(va5Var, false);
            }
            if (va5Var.getVisibility() == 0) {
                for (int i = 0; i < va5Var.getChildCount(); i++) {
                    View childAt = va5Var.getChildAt(i);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((jd5) childAt).setProgressToFullscreen(za5Var.c);
                }
            }
        }
        ed5Var.w4.setVisibility(z ? 0 : 8);
        if (ed5Var.h2) {
            return;
        }
        ed5Var.y0(true);
    }

    @Override // hf5
    public final void j() {
        invalidate();
        ed5 ed5Var = this.R0;
        float f = ed5Var.J3;
        za5 za5Var = ed5Var.P3;
        ed5Var.F0 = ol.S0(Math.max(f, za5Var == null ? 0.0f : za5Var.c), 1.0f, xtb.w0(null, xtb.ah, false), xtb.w0(null, xtb.Xg, false));
        ed5Var.b.invalidate();
        ed5Var.p1(ed5Var.J3);
    }
}
