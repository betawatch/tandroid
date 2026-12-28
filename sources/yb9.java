// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yb9 extends kp4 {
    public final /* synthetic */ dc9 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb9(dc9 dc9Var, Context context, wie wieVar) {
        super(context, wieVar);
        this.b0 = dc9Var;
    }

    @Override // kp4
    public final int getAdditionalHeight() {
        t97 t97Var;
        dc9 dc9Var = this.b0;
        if (dc9Var.L.isEmpty() || (t97Var = dc9Var.N) == null) {
            return 0;
        }
        return nm.M(8.0f) + t97Var.getMeasuredHeight();
    }
}
