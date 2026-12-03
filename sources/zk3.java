// default package

import android.app.Activity;
import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class zk3 extends z2a {
    public final y45 b1;
    public final y45 c1;
    public final /* synthetic */ sl3 d1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk3(sl3 sl3Var, Activity activity, sl3 sl3Var2, int i, int i2, int i3, long j, vu2 vu2Var) {
        super(activity, sl3Var2, i, i2, i3, j, vu2Var);
        this.d1 = sl3Var;
        this.b1 = new y45(2);
        this.c1 = new y45(8);
    }

    public final void S() {
        f25 f25Var;
        f25Var = ((e) this.d1).glassEngine;
        f25Var.g++;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        a aVar;
        super.dispatchDraw(canvas);
        sl3 sl3Var = this.d1;
        if (sl3Var.b0 != null || sl3Var.a3 != 0) {
            int M = pl.M(54.0f);
            aVar = ((e) sl3Var).actionBar;
            int M2 = ((pl.M(sl3Var.a) + aVar.getMeasuredHeight()) - pl.M(2.0f)) - (sl3Var.a3 != 0 ? M : 0);
            vl3 vl3Var = sl3Var.L1;
            int c = M2 + (vl3Var != null ? (int) vl3Var.c(pl.M(7.0f)) : 0);
            int p1 = wtb.p1(0.7f, sl3Var.getThemedColor(wtb.d6));
            y45 y45Var = this.b1;
            y45Var.b(p1);
            y45Var.c(c, 0);
            y45Var.setBounds(0, 0, getMeasuredWidth(), c + M);
            y45Var.draw(canvas);
        }
        if (sl3Var.m4 > pl.M(32.0f)) {
            int p12 = wtb.p1(0.9f, sl3Var.getThemedColor(wtb.d6));
            y45 y45Var2 = this.c1;
            y45Var2.b(p12);
            y45Var2.setBounds(0, getMeasuredHeight() - sl3Var.m4, getMeasuredWidth(), getMeasuredHeight());
            y45Var2.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        f25 f25Var;
        super.setAlpha(f);
        f25Var = ((e) this.d1).glassEngine;
        f25Var.g();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        super.setTranslationY(f);
        p1a p1aVar = this.d1.a0;
        if (p1aVar != null) {
            p1aVar.setTranslationY(f);
        }
    }

    @Override // woc
    public final void x(int i) {
        zn0 zn0Var = this.W;
        this.d1.A5(zn0Var != null && zn0Var.h(i) == 2);
    }
}
