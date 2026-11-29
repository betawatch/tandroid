// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vu5 extends job {
    public final /* synthetic */ wu5 E;
    public final e14 x;
    public boolean y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vu5(wu5 wu5Var, Context context) {
        super(context);
        this.E = wu5Var;
        this.x = new e14(this, (byte) 16);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        e14 e14Var = this.x;
        hm.r(e14Var);
        if (this.y) {
            hm.d3(e14Var, 500L);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        hm.r(this.x);
    }
}
