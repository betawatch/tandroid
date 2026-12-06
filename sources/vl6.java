// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.view.ViewGroup;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vl6 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wl6 b;

    public /* synthetic */ vl6(wl6 wl6Var, byte b) {
        this.a = b;
        this.b = wl6Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        byte b = this.a;
        wl6 wl6Var = this.b;
        switch (b) {
            case 0:
                if (ul.C1()) {
                    wl6Var.h.requestFocus();
                    break;
                }
                break;
            default:
                if (wl6Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) wl6Var.getParent()).removeView(wl6Var);
                }
                wl6Var.c.setVisibility(0);
                break;
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        switch (this.a) {
            case 0:
                wl6 wl6Var = this.b;
                wl6Var.c.setVisibility(8);
                int measuredWidth = (int) (wl6Var.b.getMeasuredWidth() / 10.0f);
                int measuredHeight = (int) (wl6Var.b.getMeasuredHeight() / 10.0f);
                Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                canvas.scale(0.1f, 0.1f);
                canvas.drawColor(svb.x0(null, svb.d6, false));
                wl6Var.b.draw(canvas);
                Utilities.stackBlurBitmap(createBitmap, Math.max(8, Math.max(measuredWidth, measuredHeight) / yt7.f2));
                wl6Var.d.setBackground(new BitmapDrawable(wl6Var.getContext().getResources(), createBitmap));
                wl6Var.d.setAlpha(0.0f);
                wl6Var.d.setVisibility(0);
                wl6Var.b.addView(wl6Var);
                break;
            default:
                super.onAnimationStart(animator);
                break;
        }
    }
}
