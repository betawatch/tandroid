// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
