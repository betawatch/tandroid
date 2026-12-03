// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class z04 extends y04 {
    public final /* synthetic */ a14 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z04(a14 a14Var, Context context, int i) {
        super(a14Var.s, context, i);
        this.P = a14Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.P.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
