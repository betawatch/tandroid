// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class w08 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x08 b;

    public /* synthetic */ w08(x08 x08Var, byte b) {
        this.a = b;
        this.b = x08Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        x08 x08Var = this.b;
        switch (b) {
            case 0:
                e18 e18Var = x08Var.d;
                if (!e18Var.Q) {
                    e18Var.b0 = 1.0f;
                    e18Var.h(1.0f);
                    break;
                }
                break;
            default:
                e18 e18Var2 = x08Var.d;
                if (!e18Var2.Q) {
                    sh5 sh5Var = x08Var.c;
                    if (sh5Var != null) {
                        sh5Var.run();
                    }
                    if (kha.q == 1 && e18Var2.y.getVisibility() != 0 && (editTextBoldCursor = e18Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        gl.F3(e18Var2.r);
                        break;
                    }
                }
                break;
        }
    }
}
