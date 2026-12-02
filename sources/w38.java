// default package

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class w38 extends AnimatorListenerAdapter {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x38 b;

    public /* synthetic */ w38(x38 x38Var, byte b) {
        this.a = b;
        this.b = x38Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        EditTextBoldCursor editTextBoldCursor;
        byte b = this.a;
        x38 x38Var = this.b;
        switch (b) {
            case 0:
                e48 e48Var = x38Var.d;
                if (!e48Var.Q) {
                    e48Var.b0 = 1.0f;
                    e48Var.h(1.0f);
                    break;
                }
                break;
            default:
                e48 e48Var2 = x38Var.d;
                if (!e48Var2.Q) {
                    ok5 ok5Var = x38Var.c;
                    if (ok5Var != null) {
                        ok5Var.run();
                    }
                    if (mka.p == 1 && e48Var2.y.getVisibility() != 0 && (editTextBoldCursor = e48Var2.r) != null) {
                        editTextBoldCursor.requestFocus();
                        ol.F3(e48Var2.r);
                        break;
                    }
                }
                break;
        }
    }
}
