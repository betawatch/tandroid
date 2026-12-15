// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yn6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zn6 b;

    public /* synthetic */ yn6(zn6 zn6Var, byte b) {
        this.a = b;
        this.b = zn6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zn6 zn6Var = this.b;
        switch (b) {
            case 0:
                if (bm.D1()) {
                    zn6Var.h.requestFocus();
                    break;
                }
                break;
            default:
                if (zn6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) zn6Var.getParent()).removeView(zn6Var);
                }
                zn6Var.c.setVisibility(0);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                zn6 zn6Var = this.b;
                zn6Var.c.setVisibility(8);
                int measuredWidth = (int) (zn6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (zn6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(cyb.v0(null, cyb.X5, false));
                zn6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / rv7.f2));
                zn6Var.d.setBackground(new BitmapDrawable(zn6Var.getContext().getResources(), createBitmap));
                zn6Var.d.setAlpha(0.0f);
                zn6Var.d.setVisibility(0);
                zn6Var.b.addView(zn6Var);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
