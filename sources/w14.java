// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class w14 extends f44 {
    public final /* synthetic */ r44 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w14(r44 r44Var, Context context) {
        super(r44Var, context, 2);
        this.I = r44Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (getTranslationY() != f) {
            super.setTranslationY(f);
            this.I.h0.invalidate();
        }
    }
}
