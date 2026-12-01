// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class zgc extends qs4 {
    public final l7 L;
    public final /* synthetic */ ahc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zgc(ahc ahcVar, Context context, ysb ysbVar) {
        super(context, ysbVar);
        this.M = ahcVar;
        l7 l7Var = this.r;
        this.L = l7Var;
        l7Var.setImeOptions(268435459);
        l7Var.setHint(ve6.M0(2131742983, null));
        l7Var.addTextChangedListener(new vk6(this, (byte) 22));
        l7Var.setOnEditorActionListener(new j(this, (byte) 28));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M.z0(motionEvent, this.L);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
