// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class vp7 extends ub4 {
    public final /* synthetic */ int F;
    public final /* synthetic */ mn0 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vp7(mn0 mn0Var, Context context, cq7 cq7Var, ysb ysbVar, zh7 zh7Var, int i) {
        super(context, cq7Var, ysbVar, zh7Var);
        this.G = mn0Var;
        this.F = i;
    }

    @Override // ub4, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !((gq7) this.G.c).y0(this.F) && super.onInterceptTouchEvent(motionEvent);
    }
}
