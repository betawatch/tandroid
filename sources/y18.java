// default package

import android.animation.ValueAnimator;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y18 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k28 b;

    public /* synthetic */ y18(k28 k28Var, byte b) {
        this.a = b;
        this.b = k28Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k28 k28Var = this.b;
        switch (b) {
            case 0:
                EditTextBoldCursor editTextBoldCursor = k28Var.r;
                if (!k28Var.Q && k28Var.isAttachedToWindow() && k28Var.y.getVisibility() != 0 && editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    hl.F3(editTextBoldCursor);
                    break;
                }
                break;
            default:
                ValueAnimator ofFloat = ValueAnimator.ofFloat(k28Var.b0, 0.0f);
                k28Var.T = ofFloat;
                ofFloat.addUpdateListener(new z18(k28Var, (byte) 0));
                ofFloat.addListener(new cf5((Object) k28Var, (byte) 23));
                ofFloat.setDuration(420L);
                ofFloat.setInterpolator(v43.h);
                ofFloat.start();
                break;
        }
    }
}
