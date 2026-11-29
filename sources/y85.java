// default package

import android.graphics.Canvas;
import android.view.View;
import java.util.ArrayList;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class y85 extends gd5 {
    public final /* synthetic */ db5 R0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y85(db5 db5Var, LaunchActivity launchActivity, la5 la5Var, u85 u85Var, ArrayList arrayList, be2 be2Var, db5 db5Var2) {
        super(launchActivity, la5Var, u85Var, arrayList, be2Var, db5Var2);
        this.R0 = db5Var;
    }

    @Override // gd5, android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view == this.R0.O4) {
            return true;
        }
        return super.drawChild(canvas, view, j);
    }

    @Override // gd5
    public final void g(boolean z) {
        db5 db5Var = this.R0;
        w95 w95Var = db5Var.H1;
        la5 la5Var = db5Var.J1;
        jb5 jb5Var = db5Var.h4;
        y85 y85Var = db5Var.T3;
        u85 u85Var = db5Var.e4;
        db5Var.l2 = z;
        if (db5.v5) {
            if (z || !y85Var.b) {
                return;
            }
            db5Var.g4.H(db5Var.f4, false, true);
            return;
        }
        if (z) {
            db5Var.c2[0].d(1, false);
            y85Var.L0[0].d(2, false);
            if (!y85Var.b) {
                la5Var.setVisibility(0);
                w95Var.setVisibility(0);
            }
            db5Var.M1(true, false);
            db5Var.o1.requestLayout();
            if (u85Var.getVisibility() != 0) {
                u85Var.setVisibility(0);
                jb5Var.F(u85Var, true);
                jb5Var.G(u85Var, false);
            } else {
                jb5Var.F(u85Var, true);
                db5Var.E0(true);
            }
        } else {
            if (y85Var.b) {
                w95Var.setVisibility(8);
                la5Var.setVisibility(8);
            } else {
                u85Var.setVisibility(8);
                jb5Var.F(u85Var, false);
            }
            if (u85Var.getVisibility() == 0) {
                for (int i = 0; i < u85Var.getChildCount(); i++) {
                    View childAt = u85Var.getChildAt(i);
                    childAt.setAlpha(1.0f);
                    childAt.setScaleX(1.0f);
                    childAt.setScaleY(1.0f);
                    childAt.setTranslationX(0.0f);
                    childAt.setTranslationY(0.0f);
                    ((ib5) childAt).setProgressToFullscreen(y85Var.c);
                }
            }
        }
        db5Var.A4.setVisibility(z ? 0 : 8);
        if (db5Var.l2) {
            return;
        }
        db5Var.E0(true);
    }

    @Override // gd5
    public final void j() {
        invalidate();
        db5 db5Var = this.R0;
        float f = db5Var.N3;
        y85 y85Var = db5Var.T3;
        db5Var.H0 = hm.R0(Math.max(f, y85Var == null ? 0.0f : y85Var.c), 1.0f, brb.w0(null, brb.ah, false), brb.w0(null, brb.Xg, false));
        db5Var.b.invalidate();
        db5Var.v1(db5Var.N3);
    }
}
