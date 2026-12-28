// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wa6 extends ct8 {
    public final /* synthetic */ gb6 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa6(gb6 gb6Var, Context context, wie wieVar) {
        super(wieVar, context, true);
        this.a0 = gb6Var;
    }

    @Override // android.view.View
    public final void invalidate() {
        if (this.a0.Z1) {
            return;
        }
        super.invalidate();
    }
}
