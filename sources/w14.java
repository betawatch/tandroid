// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class w14 extends v14 {
    public final /* synthetic */ x14 P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w14(x14 x14Var, Context context, int i) {
        super(x14Var.s, context, i);
        this.P = x14Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.P.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
