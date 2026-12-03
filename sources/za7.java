// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class za7 extends u92 {
    public final /* synthetic */ db7 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za7(db7 db7Var, Context context) {
        super(context, null, false, null);
        this.B0 = db7Var;
    }

    @Override // u92, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        db7 db7Var = this.B0;
        db7Var.X.i0(db7Var.c0.getAvatarImageView().getX(), db7Var.c0.getAvatarImageView().getY(), db7Var.c0.getAvatarImageView().getWidth(), db7Var.c0.getAvatarImageView().getHeight());
        if (db7Var.Z) {
            canvas.save();
            canvas.scale(0.9f, 0.9f, db7Var.X.r(), db7Var.X.s());
            db7Var.X.h(canvas, null);
            canvas.restore();
        }
        if (db7Var.Y) {
            int r = (int) (db7Var.X.r() - (wtb.T0.getIntrinsicWidth() / 2));
            int s = (int) (db7Var.X.s() - (wtb.T0.getIntrinsicHeight() / 2));
            Drawable drawable = wtb.T0;
            drawable.setBounds(r, s, drawable.getIntrinsicWidth() + r, wtb.T0.getIntrinsicHeight() + s);
            wtb.T0.draw(canvas);
        }
    }

    @Override // u92, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.B0.X.I();
    }

    @Override // u92, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.B0.X.K();
    }
}
