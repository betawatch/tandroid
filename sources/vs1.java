// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vs1 extends fw1 {
    public final /* synthetic */ yv1 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vs1(yv1 yv1Var, Context context, wie wieVar, sr1 sr1Var, kn0 kn0Var) {
        super(context, wieVar, sr1Var, kn0Var);
        this.Q = yv1Var;
    }

    @Override // fw1, android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        this.Q.Sd.s(3, i == 0, getMeasuredWidth() > 0);
    }
}
