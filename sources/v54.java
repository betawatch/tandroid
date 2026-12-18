// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class v54 extends w74 {
    public final /* synthetic */ i84 L;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v54(i84 i84Var, Context context) {
        super(i84Var, context, 0);
        this.L = i84Var;
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        if (f != getTranslationY()) {
            super.setTranslationY(f);
            this.L.B0.invalidate();
        }
    }
}
