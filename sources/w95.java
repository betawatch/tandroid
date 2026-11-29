// default package

import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class w95 extends a {
    public final /* synthetic */ oi2 H1;
    public final /* synthetic */ db5 I1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w95(db5 db5Var, LaunchActivity launchActivity, oi2 oi2Var) {
        super(launchActivity, null);
        this.I1 = db5Var;
        this.H1 = oi2Var;
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (getAdditionalSubtitleTextView().getVisibility() == 0) {
            canvas.save();
            canvas.translate(getSubtitleTextView().getLeft(), getSubtitleTextView().getY() - hm.L(1.0f));
            int alpha = (int) (getAdditionalSubtitleTextView().getAlpha() * 255.0f);
            oi2 oi2Var = this.H1;
            oi2Var.f = alpha;
            oi2Var.draw(canvas);
            canvas.restore();
            invalidate();
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.I1.b.invalidate();
        }
    }
}
