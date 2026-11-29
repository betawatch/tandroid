// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class w87 extends i92 {
    public final /* synthetic */ a97 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w87(a97 a97Var, Context context) {
        super(context, null, false, null);
        this.B0 = a97Var;
    }

    @Override // i92, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        a97 a97Var = this.B0;
        a97Var.X.i0(a97Var.c0.getAvatarImageView().getX(), a97Var.c0.getAvatarImageView().getY(), a97Var.c0.getAvatarImageView().getWidth(), a97Var.c0.getAvatarImageView().getHeight());
        if (a97Var.Z) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, a97Var.X.r(), a97Var.X.s());
            a97Var.X.h(canvas, null);
            canvas.restore();
        }
        if (a97Var.Y) {
            int r = (int) (a97Var.X.r() - (brb.T0.getIntrinsicWidth() / 2));
            int s = (int) (a97Var.X.s() - (brb.T0.getIntrinsicHeight() / 2));
            Drawable drawable = brb.T0;
            drawable.setBounds(r, s, drawable.getIntrinsicWidth() + r, brb.T0.getIntrinsicHeight() + s);
            brb.T0.draw(canvas);
        }
    }

    @Override // i92, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.B0.X.I();
    }

    @Override // i92, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.B0.X.K();
    }
}
