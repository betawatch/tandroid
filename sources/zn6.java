// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zn6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ao6 b;

    public /* synthetic */ zn6(ao6 ao6Var, byte b) {
        this.a = b;
        this.b = ao6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        ao6 ao6Var = this.b;
        switch (b) {
            case 0:
                if (bm.D1()) {
                    ao6Var.h.requestFocus();
                    break;
                }
                break;
            default:
                if (ao6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ao6Var.getParent()).removeView(ao6Var);
                }
                ao6Var.c.setVisibility(0);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                ao6 ao6Var = this.b;
                ao6Var.c.setVisibility(8);
                int measuredWidth = (int) (ao6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (ao6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(eyb.v0(null, eyb.X5, false));
                ao6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / sv7.f2));
                ao6Var.d.setBackground(new BitmapDrawable(ao6Var.getContext().getResources(), createBitmap));
                ao6Var.d.setAlpha(0.0f);
                ao6Var.d.setVisibility(0);
                ao6Var.b.addView(ao6Var);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
