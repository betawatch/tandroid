// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vu1 extends wk9 {
    public final int[] q1;
    public ValueAnimator r1;
    public boolean s1;
    public final /* synthetic */ qx1 t1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vu1(qx1 qx1Var, qx1 qx1Var2, Activity activity, int i, bqd bqdVar) {
        super(3, i, bqdVar, activity, qx1Var2);
        this.t1 = qx1Var;
        this.q1 = new int[2];
        this.s1 = true;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        a aVar;
        super.onLayout(z, i, i2, i3, i4);
        aVar = ((e) this.t1).actionBar;
        t7 i5 = aVar.v(null).i(28);
        if (i5 != null) {
            int[] iArr = this.q1;
            getLocationInWindow(iArr);
            float x = getX();
            float width = getWidth() + x;
            i5.getLocationInWindow(iArr);
            float width2 = (i5.getWidth() / 2.0f) + iArr[0];
            int M = an.M(20.0f);
            boolean z2 = oo6.a0;
            float f = width2 + (M * (z2 ? -1 : 1));
            boolean z3 = this.s1;
            if (z2) {
                q(!z3, f - x);
            } else {
                q(!z3, f - width);
            }
            this.s1 = false;
        }
    }

    public final void q(boolean z, float f) {
        ValueAnimator valueAnimator = this.r1;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.r1 = null;
        }
        if (!z) {
            setBubbleOffset(f);
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.Y0, f);
        this.r1 = ofFloat;
        ofFloat.addUpdateListener(new uu1(this, (byte) 0));
        this.r1.setInterpolator(c93.h);
        this.r1.setDuration(420L);
        this.r1.start();
    }
}
