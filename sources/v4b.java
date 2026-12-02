// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.RectF;
import android.view.View;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class v4b extends AnimatorListenerAdapter {
    public final /* synthetic */ m99 a;
    public final /* synthetic */ View b;
    public final /* synthetic */ nc6[] c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ RectF e;
    public final /* synthetic */ f2b f;
    public final /* synthetic */ d5b h;

    public v4b(d5b d5bVar, m99 m99Var, View view, nc6[] nc6VarArr, boolean[] zArr, RectF rectF, f2b f2bVar) {
        this.h = d5bVar;
        this.a = m99Var;
        this.b = view;
        this.c = nc6VarArr;
        this.d = zArr;
        this.e = rectF;
        this.f = f2bVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        a56 a56Var;
        d5b d5bVar = this.h;
        oa4 oa4Var = d5bVar.A1;
        oa4Var.setVisibility(4);
        oa4Var.setPaused(true);
        m99 m99Var = this.a;
        if (m99Var != null) {
            m99Var.k = true;
        }
        View view = this.b;
        if (view != null) {
            view.invalidate();
        }
        nc6 nc6Var = this.c[0];
        if (nc6Var != null) {
            nc6Var.setDrawStar(true);
        }
        super/*yx0*/.F();
        boolean[] zArr = this.d;
        if (!zArr[0]) {
            zArr[0] = true;
            RectF rectF = this.e;
            LaunchActivity.a0(rectF.centerX(), rectF.centerY(), 1.5f);
            try {
                d5bVar.c.performHapticFeedback(0, 1);
            } catch (Exception unused) {
            }
            f2b f2bVar = this.f;
            if (f2bVar != null) {
                f2bVar.run();
            }
        }
        LaunchActivity launchActivity = LaunchActivity.H1;
        if (launchActivity == null || (a56Var = launchActivity.w0) == null) {
            return;
        }
        a56Var.c(true);
    }
}
