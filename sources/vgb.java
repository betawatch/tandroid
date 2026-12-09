// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vgb extends ac6 {
    public final /* synthetic */ xgb u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vgb(xgb xgbVar, Context context, float f) {
        super(context, f);
        this.u0 = xgbVar;
    }

    @Override // android.view.View
    public final void invalidate() {
        this.u0.d.invalidate();
        super.invalidate();
    }
}
