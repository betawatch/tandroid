// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
