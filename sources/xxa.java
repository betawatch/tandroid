// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xxa extends AnimatorListenerAdapter {
    public final /* synthetic */ y59 a;
    public final /* synthetic */ View b;
    public final /* synthetic */ ra6[] c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ RectF e;
    public final /* synthetic */ jva f;
    public final /* synthetic */ fya h;

    public xxa(fya fyaVar, y59 y59Var, View view, ra6[] ra6VarArr, boolean[] zArr, RectF rectF, jva jvaVar) {
        this.h = fyaVar;
        this.a = y59Var;
        this.b = view;
        this.c = ra6VarArr;
        this.d = zArr;
        this.e = rectF;
        this.f = jvaVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        h36 h36Var;
        fya fyaVar = this.h;
        g94 g94Var = fyaVar.D1;
        g94Var.setVisibility(4);
        g94Var.setPaused(true);
        y59 y59Var = this.a;
        if (y59Var != null) {
            y59Var.k = true;
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        ra6 ra6Var = this.c[0];
        if (ra6Var != null) {
            ra6Var.setDrawStar(true);
        }
        super/*ny0*/.C();
        boolean[] zArr = this.d;
        if (!zArr[0]) {
            zArr[0] = true;
            RectF rectF = this.e;
            LaunchActivity.b0(rectF.centerX(), rectF.centerY(), 1.5f);
            try {
                fyaVar.c.performHapticFeedback(0, 1);
            } catch (Exception unused) {
            }
            jva jvaVar = this.f;
            if (jvaVar != null) {
                jvaVar.run();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.N1;
        if (launchActivity == null || (h36Var = launchActivity.z0) == null) {
            return;
        }
        h36Var.c(true);
    }
}
