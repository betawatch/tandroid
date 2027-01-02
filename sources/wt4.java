// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.GestureDetector;
import android.view.MotionEvent;
import java.security.SecureRandom;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wt4 implements GestureDetector.OnGestureListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bu4 b;

    /* JADX WARN: Multi-variable type inference failed */
    public wt4(bu4 bu4Var, int i) {
        this.b = bu4Var;
        this.a = i;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        bu4 bu4Var = this.b;
        ValueAnimator valueAnimator = bu4Var.g0;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            bu4Var.g0.cancel();
            bu4Var.g0 = null;
        }
        AnimatorSet animatorSet = bu4Var.h0;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            bu4Var.h0.cancel();
            bu4Var.h0 = null;
        }
        pm.r(bu4Var.i0);
        bu4Var.a = true;
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        this.b.g();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        rt4 rt4Var = this.b.b;
        if (this.a == 4) {
            rt4Var.d -= f * 0.5f;
            rt4Var.i -= f2 * 0.05f;
            return true;
        }
        rt4Var.d = (f * 0.5f) + rt4Var.d;
        rt4Var.i = (f2 * 0.05f) + rt4Var.i;
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        float measuredWidth = this.b.getMeasuredWidth() / 2.0f;
        SecureRandom secureRandom = Utilities.b;
        pm.i3(new vt4(this, ((measuredWidth - motionEvent.getX()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, ((measuredWidth - motionEvent.getY()) * (secureRandom.nextInt(30) + 40)) / measuredWidth, (byte) 0), 16L);
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }
}
