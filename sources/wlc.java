// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wlc extends mu4 {
    public final n7 L;
    public final /* synthetic */ xlc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wlc(xlc xlcVar, Context context, rxb rxbVar) {
        super(context, rxbVar);
        this.M = xlcVar;
        n7 n7Var = this.r;
        this.L = n7Var;
        n7Var.setImeOptions(268435459);
        n7Var.setHint(fi6.M0(2131742893, null));
        n7Var.addTextChangedListener(new nm6(this, (byte) 24));
        n7Var.setOnEditorActionListener(new vlc(this, (byte) 0));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M.z0(motionEvent, this.L);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
