// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class y04 extends x04 {
    public final /* synthetic */ z04 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y04(z04 z04Var, Context context, int i) {
        super(z04Var.s, context, i);
        this.P = z04Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.P.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
