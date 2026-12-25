// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class w54 extends v54 {
    public final /* synthetic */ x54 S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w54(x54 x54Var, Context context, int i) {
        super(x54Var.s, context, i);
        this.S = x54Var;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        this.S.d(motionEvent);
        return super.onTouchEvent(motionEvent);
    }
}
