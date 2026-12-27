// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v64 extends w84 {
    public final /* synthetic */ i94 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v64(i94 i94Var, Context context) {
        super(i94Var, context, 0);
        this.L = i94Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.L.B0.invalidate();
        }
    }
}
