// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ys7 extends td4 {
    public final /* synthetic */ int F;
    public final /* synthetic */ ko0 G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ys7(ko0 ko0Var, Context context, et7 et7Var, rxb rxbVar, gi7 gi7Var, int i) {
        super(context, et7Var, rxbVar, gi7Var);
        this.G = ko0Var;
        this.F = i;
    }

    @Override // td4, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return !((jt7) this.G.c).X0(this.F) && super.onInterceptTouchEvent(motionEvent);
    }
}
