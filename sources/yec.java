// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yec extends tr4 {
    public final l7 L;
    public final /* synthetic */ zec M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yec(zec zecVar, Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.M = zecVar;
        l7 l7Var = this.r;
        this.L = l7Var;
        l7Var.setImeOptions(268435459);
        l7Var.setHint(nd6.M0(2131742959, null));
        l7Var.addTextChangedListener(new ti6(this, (byte) 23));
        l7Var.setOnEditorActionListener(new j(this, (byte) 29));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M.F0(motionEvent, this.L);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
