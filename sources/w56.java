// default package

import android.content.Context;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class w56 extends m4c {
    public final /* synthetic */ x56 H;
    public final x04 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w56(x56 x56Var, Context context) {
        super(context);
        this.H = x56Var;
        this.x = new x04(this, (byte) 18);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        x04 x04Var = this.x;
        cn.r(x04Var);
        if (this.y) {
            cn.h3(x04Var, 500L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cn.r(this.x);
    }
}
