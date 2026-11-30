// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xz3 extends l24 {
    public final /* synthetic */ x24 I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xz3(x24 x24Var, Context context) {
        super(x24Var, context, 1);
        this.I = x24Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.I.K.invalidate();
        }
    }
}
