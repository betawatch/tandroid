// default package

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class yk3 extends y2a {
    public final w45 b1;
    public final w45 c1;
    public final /* synthetic */ rl3 d1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk3(rl3 rl3Var, Activity activity, rl3 rl3Var2, int i, int i2, int i3, long j, uu2 uu2Var) {
        super(activity, rl3Var2, i, i2, i3, j, uu2Var);
        this.d1 = rl3Var;
        this.b1 = new w45(2);
        this.c1 = new w45(8);
    }

    public final void S() {
        d25 d25Var;
        d25Var = ((e) this.d1).glassEngine;
        d25Var.g++;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        super.dispatchDraw(canvas);
        rl3 rl3Var = this.d1;
        if (rl3Var.b0 != null || rl3Var.a3 != 0) {
            int M = ol.M(54.0f);
            aVar = ((e) rl3Var).actionBar;
            int M2 = ((ol.M(rl3Var.a) + aVar.getMeasuredHeight()) - ol.M(2.0f)) - (rl3Var.a3 != 0 ? M : 0);
            ul3 ul3Var = rl3Var.L1;
            int c = M2 + (ul3Var != null ? (int) ul3Var.c(ol.M(7.0f)) : 0);
            int p1 = wtb.p1(0.7f, rl3Var.getThemedColor(wtb.d6));
            w45 w45Var = this.b1;
            w45Var.b(p1);
            w45Var.c(c, 0);
            w45Var.setBounds(0, 0, getMeasuredWidth(), c + M);
            w45Var.draw(canvas);
        }
        if (rl3Var.m4 > ol.M(32.0f)) {
            int p12 = wtb.p1(0.9f, rl3Var.getThemedColor(wtb.d6));
            w45 w45Var2 = this.c1;
            w45Var2.b(p12);
            w45Var2.setBounds(0, getMeasuredHeight() - rl3Var.m4, getMeasuredWidth(), getMeasuredHeight());
            w45Var2.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        d25 d25Var;
        super.setAlpha(f);
        d25Var = ((e) this.d1).glassEngine;
        d25Var.g();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        o1a o1aVar = this.d1.a0;
        if (o1aVar != null) {
            o1aVar.setTranslationY(f);
        }
    }

    @Override // voc
    public final void x(int i) {
        yn0 yn0Var = this.W;
        this.d1.A5(yn0Var != null && yn0Var.h(i) == 2);
    }
}
