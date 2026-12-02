// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ya7 extends t92 {
    public final /* synthetic */ cb7 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya7(cb7 cb7Var, Context context) {
        super(context, null, false, null);
        this.B0 = cb7Var;
    }

    @Override // t92, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        cb7 cb7Var = this.B0;
        cb7Var.X.i0(cb7Var.c0.getAvatarImageView().getX(), cb7Var.c0.getAvatarImageView().getY(), cb7Var.c0.getAvatarImageView().getWidth(), cb7Var.c0.getAvatarImageView().getHeight());
        if (cb7Var.Z) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, cb7Var.X.r(), cb7Var.X.s());
            cb7Var.X.h(canvas, null);
            canvas.restore();
        }
        if (cb7Var.Y) {
            int r = (int) (cb7Var.X.r() - (xtb.T0.getIntrinsicWidth() / 2));
            int s = (int) (cb7Var.X.s() - (xtb.T0.getIntrinsicHeight() / 2));
            Drawable drawable = xtb.T0;
            drawable.setBounds(r, s, drawable.getIntrinsicWidth() + r, xtb.T0.getIntrinsicHeight() + s);
            xtb.T0.draw(canvas);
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
