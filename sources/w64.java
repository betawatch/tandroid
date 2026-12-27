// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class w64 extends x84 {
    public final /* synthetic */ j94 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w64(j94 j94Var, Context context) {
        super(j94Var, context, 0);
        this.L = j94Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.L.B0.invalidate();
        }
    }
}
