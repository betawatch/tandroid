// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class y04 extends h34 {
    public final /* synthetic */ t34 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y04(t34 t34Var, Context context) {
        super(t34Var, context, 2);
        this.I = t34Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.I.h0.invalidate();
        }
    }
}
