// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
