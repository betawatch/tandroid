// default package

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vl3 extends m6a {
    public final l75 a1;
    public final l75 b1;
    public final /* synthetic */ om3 c1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vl3(om3 om3Var, Activity activity, om3 om3Var2, int i, int i2, int i3, long j, aj9 aj9Var) {
        super(activity, om3Var2, i, i2, i3, j, aj9Var);
        this.c1 = om3Var;
        this.a1 = new l75(2);
        this.b1 = new l75(8);
    }

    public final void T() {
        o45 o45Var;
        o45Var = ((e) this.c1).glassEngine;
        o45Var.g++;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        super.dispatchDraw(canvas);
        om3 om3Var = this.c1;
        if (om3Var.b0 != null || om3Var.a3 != 0) {
            int M = bm.M(54.0f);
            aVar = ((e) om3Var).actionBar;
            int M2 = ((bm.M(om3Var.a) + aVar.getMeasuredHeight()) - bm.M(2.0f)) - (om3Var.a3 != 0 ? M : 0);
            rm3 rm3Var = om3Var.L1;
            int c = M2 + (rm3Var != null ? (int) rm3Var.c(bm.M(7.0f)) : 0);
            int p1 = gyb.p1(0.7f, om3Var.getThemedColor(gyb.X5));
            l75 l75Var = this.a1;
            l75Var.b(p1);
            l75Var.c(c, 0);
            l75Var.setBounds(0, 0, getMeasuredWidth(), c + M);
            l75Var.draw(canvas);
        }
        if (om3Var.m4 > bm.M(32.0f)) {
            int p12 = gyb.p1(0.9f, om3Var.getThemedColor(gyb.X5));
            l75 l75Var2 = this.b1;
            l75Var2.b(p12);
            l75Var2.setBounds(0, getMeasuredHeight() - om3Var.m4, getMeasuredWidth(), getMeasuredHeight());
            l75Var2.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        o45 o45Var;
        super.setAlpha(f);
        o45Var = ((e) this.c1).glassEngine;
        o45Var.g();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        e5a e5aVar = this.c1.a0;
        if (e5aVar != null) {
            e5aVar.setTranslationY(f);
        }
    }

    @Override // htc
    public final void y(int i) {
        ko0 ko0Var = this.W;
        this.c1.B5(ko0Var != null && ko0Var.h(i) == 2);
    }
}
