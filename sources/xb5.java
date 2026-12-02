// default package

import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class xb5 extends a {
    public final /* synthetic */ wi2 I1;
    public final /* synthetic */ ed5 J1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xb5(ed5 ed5Var, LaunchActivity launchActivity, wi2 wi2Var) {
        super(launchActivity, null);
        this.J1 = ed5Var;
        this.I1 = wi2Var;
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (getAdditionalSubtitleTextView().getVisibility() == 0) {
            canvas.save();
            canvas.translate(getSubtitleTextView().getLeft(), getSubtitleTextView().getY() - ol.M(1.0f));
            int alpha = (int) (getAdditionalSubtitleTextView().getAlpha() * 255.0f);
            wi2 wi2Var = this.I1;
            wi2Var.f = alpha;
            wi2Var.draw(canvas);
            canvas.restore();
            invalidate();
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.J1.b.invalidate();
        }
    }
}
