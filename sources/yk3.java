// default package

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yk3 extends g4a {
    public final g55 b1;
    public final g55 c1;
    public final /* synthetic */ rl3 d1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk3(rl3 rl3Var, Activity activity, rl3 rl3Var2, int i, int i2, int i3, long j, p35 p35Var) {
        super(activity, rl3Var2, i, i2, i3, j, p35Var);
        this.d1 = rl3Var;
        this.b1 = new g55(2);
        this.c1 = new g55(8);
    }

    public final void S() {
        n25 n25Var;
        n25Var = ((e) this.d1).glassEngine;
        n25Var.g++;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        super.dispatchDraw(canvas);
        rl3 rl3Var = this.d1;
        if (rl3Var.b0 != null || rl3Var.a3 != 0) {
            int M = pl.M(54.0f);
            aVar = ((e) rl3Var).actionBar;
            int M2 = ((pl.M(rl3Var.a) + aVar.getMeasuredHeight()) - pl.M(2.0f)) - (rl3Var.a3 != 0 ? M : 0);
            ul3 ul3Var = rl3Var.L1;
            int c = M2 + (ul3Var != null ? (int) ul3Var.c(pl.M(7.0f)) : 0);
            int p1 = lvb.p1(0.7f, rl3Var.getThemedColor(lvb.d6));
            g55 g55Var = this.b1;
            g55Var.b(p1);
            g55Var.c(c, 0);
            g55Var.setBounds(0, 0, getMeasuredWidth(), c + M);
            g55Var.draw(canvas);
        }
        if (rl3Var.m4 > pl.M(32.0f)) {
            int p12 = lvb.p1(0.9f, rl3Var.getThemedColor(lvb.d6));
            g55 g55Var2 = this.c1;
            g55Var2.b(p12);
            g55Var2.setBounds(0, getMeasuredHeight() - rl3Var.m4, getMeasuredWidth(), getMeasuredHeight());
            g55Var2.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        n25 n25Var;
        super.setAlpha(f);
        n25Var = ((e) this.d1).glassEngine;
        n25Var.g();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        v2a v2aVar = this.d1.a0;
        if (v2aVar != null) {
            v2aVar.setTranslationY(f);
        }
    }

    @Override // mqc
    public final void x(int i) {
        zn0 zn0Var = this.W;
        this.d1.A5(zn0Var != null && zn0Var.h(i) == 2);
    }
}
