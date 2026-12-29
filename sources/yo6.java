// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yo6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zo6 b;

    public /* synthetic */ yo6(zo6 zo6Var, byte b) {
        this.a = b;
        this.b = zo6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        zo6 zo6Var = this.b;
        switch (b) {
            case 0:
                if (nm.E1()) {
                    zo6Var.h.requestFocus();
                    break;
                }
                break;
            default:
                if (zo6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) zo6Var.getParent()).removeView(zo6Var);
                }
                zo6Var.c.setVisibility(0);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                zo6 zo6Var = this.b;
                zo6Var.c.setVisibility(8);
                int measuredWidth = (int) (zo6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (zo6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(yle.v0(null, yle.X5, false));
                zo6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / ex7.f2));
                zo6Var.d.setBackground(new BitmapDrawable(zo6Var.getContext().getResources(), createBitmap));
                zo6Var.d.setAlpha(0.0f);
                zo6Var.d.setVisibility(0);
                zo6Var.b.addView(zo6Var);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
