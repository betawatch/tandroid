// default package

import android.animation.TimeInterpolator;
import android.app.Activity;
import android.transition.TransitionManager;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class va4 extends FrameLayout {
    public final ua4 a;
    public final TransitionSet b;
    public boolean c;

    public va4(Activity activity) {
        super(activity);
        this.c = false;
        setWillNotDraw(false);
        ua4 ua4Var = new ua4(activity);
        this.a = ua4Var;
        addView(ua4Var, mgf.e(52, 52, 5));
        TransitionSet transitionSet = new TransitionSet();
        this.b = transitionSet;
        transitionSet.setOrdering(0);
        transitionSet.addTransition(new a6((byte) 1));
        transitionSet.setDuration(500L);
        transitionSet.setInterpolator((TimeInterpolator) m93.f);
    }

    public final void a(View.OnClickListener onClickListener, boolean z) {
        if (this.c) {
            return;
        }
        this.c = true;
        if (z) {
            TransitionManager.beginDelayedTransition(this, this.b);
        }
        ua4 ua4Var = this.a;
        ua4Var.w = j38.d4;
        ua4Var.n = -1;
        ua4Var.s = 0;
        ua4Var.r = cn.M(8.0f);
        ViewGroup.LayoutParams layoutParams = ua4Var.getLayoutParams();
        layoutParams.width = -1;
        ua4Var.setLayoutParams(layoutParams);
        cn.h3(new j34(this, onClickListener, (byte) 9), 500L);
    }

    public ua4 getEndCloseView() {
        return this.a;
    }
}
