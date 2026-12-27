// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class wge extends iz4 {
    public final n7 O;
    public final /* synthetic */ xge P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wge(xge xgeVar, Context context, krd krdVar) {
        super(context, krdVar);
        this.P = xgeVar;
        n7 n7Var = this.r;
        this.O = n7Var;
        n7Var.setImeOptions(268435459);
        n7Var.setHint(qo6.M0(2131742784, null));
        n7Var.addTextChangedListener(new is6(this, (byte) 26));
        n7Var.setOnEditorActionListener(new vbe(this, (byte) 1));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.P.A0(motionEvent, this.O);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
