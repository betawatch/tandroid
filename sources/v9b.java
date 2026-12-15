// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class v9b extends AnimatorListenerAdapter {
    public final /* synthetic */ yd9 a;
    public final /* synthetic */ View b;
    public final /* synthetic */ dg6[] c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ RectF e;
    public final /* synthetic */ c7b f;
    public final /* synthetic */ dab h;

    public v9b(dab dabVar, yd9 yd9Var, View view, dg6[] dg6VarArr, boolean[] zArr, RectF rectF, c7b c7bVar) {
        this.h = dabVar;
        this.a = yd9Var;
        this.b = view;
        this.c = dg6VarArr;
        this.d = zArr;
        this.e = rectF;
        this.f = c7bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        q86 q86Var;
        dab dabVar = this.h;
        gc4 gc4Var = dabVar.A1;
        gc4Var.setVisibility(4);
        gc4Var.setPaused(true);
        yd9 yd9Var = this.a;
        if (yd9Var != null) {
            yd9Var.k = true;
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        dg6 dg6Var = this.c[0];
        if (dg6Var != null) {
            dg6Var.setDrawStar(true);
        }
        super/*vy0*/.F();
        boolean[] zArr = this.d;
        if (!zArr[0]) {
            zArr[0] = true;
            RectF rectF = this.e;
            LaunchActivity.a0(rectF.centerX(), rectF.centerY(), 1.5f);
            try {
                dabVar.c.performHapticFeedback(0, 1);
            } catch (Exception unused) {
            }
            c7b c7bVar = this.f;
            if (c7bVar != null) {
                c7bVar.run();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.I1;
        if (launchActivity == null || (q86Var = launchActivity.w0) == null) {
            return;
        }
        q86Var.c(true);
    }
}
