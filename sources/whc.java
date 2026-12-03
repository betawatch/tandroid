// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class whc extends it4 {
    public final l7 L;
    public final /* synthetic */ xhc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public whc(xhc xhcVar, Context context, rtb rtbVar) {
        super(context, rtbVar);
        this.M = xhcVar;
        l7 l7Var = this.r;
        this.L = l7Var;
        l7Var.setImeOptions(268435459);
        l7Var.setHint(of6.M0(2131742977, null));
        l7Var.addTextChangedListener(new ol6(this, (byte) 22));
        l7Var.setOnEditorActionListener(new j(this, (byte) 28));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M.z0(motionEvent, this.L);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
