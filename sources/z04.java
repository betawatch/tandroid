// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
