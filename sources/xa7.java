// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class xa7 extends t92 {
    public final /* synthetic */ bb7 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa7(bb7 bb7Var, Context context) {
        super(context, null, false, null);
        this.B0 = bb7Var;
    }

    @Override // t92, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        bb7 bb7Var = this.B0;
        bb7Var.X.i0(bb7Var.c0.getAvatarImageView().getX(), bb7Var.c0.getAvatarImageView().getY(), bb7Var.c0.getAvatarImageView().getWidth(), bb7Var.c0.getAvatarImageView().getHeight());
        if (bb7Var.Z) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, bb7Var.X.r(), bb7Var.X.s());
            bb7Var.X.h(canvas, null);
            canvas.restore();
        }
        if (bb7Var.Y) {
            int r = (int) (bb7Var.X.r() - (wtb.T0.getIntrinsicWidth() / 2));
            int s = (int) (bb7Var.X.s() - (wtb.T0.getIntrinsicHeight() / 2));
            Drawable drawable = wtb.T0;
            drawable.setBounds(r, s, drawable.getIntrinsicWidth() + r, wtb.T0.getIntrinsicHeight() + s);
            wtb.T0.draw(canvas);
        }
    }

    @Override // t92, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.B0.X.I();
    }

    @Override // t92, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.B0.X.K();
    }
}
