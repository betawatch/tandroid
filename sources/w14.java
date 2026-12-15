// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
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
