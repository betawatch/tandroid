// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wn6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xn6 b;

    public /* synthetic */ wn6(xn6 xn6Var, byte b) {
        this.a = b;
        this.b = xn6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        xn6 xn6Var = this.b;
        switch (b) {
            case 0:
                if (bm.D1()) {
                    xn6Var.h.requestFocus();
                    break;
                }
                break;
            default:
                if (xn6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) xn6Var.getParent()).removeView(xn6Var);
                }
                xn6Var.c.setVisibility(0);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                xn6 xn6Var = this.b;
                xn6Var.c.setVisibility(8);
                int measuredWidth = (int) (xn6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (xn6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(vxb.v0(null, vxb.X5, false));
                xn6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / ov7.f2));
                xn6Var.d.setBackground(new BitmapDrawable(xn6Var.getContext().getResources(), createBitmap));
                xn6Var.d.setAlpha(0.0f);
                xn6Var.d.setVisibility(0);
                xn6Var.b.addView(xn6Var);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
