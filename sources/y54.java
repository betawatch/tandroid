// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class y54 extends x54 {
    public final /* synthetic */ z54 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y54(z54 z54Var, Context context, int i) {
        super(z54Var.s, context, i);
        this.S = z54Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.S.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
