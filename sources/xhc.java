// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class xhc extends jt4 {
    public final l7 L;
    public final /* synthetic */ yhc M;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xhc(yhc yhcVar, Context context, stb stbVar) {
        super(context, stbVar);
        this.M = yhcVar;
        l7 l7Var = this.r;
        this.L = l7Var;
        l7Var.setImeOptions(268435459);
        l7Var.setHint(pf6.M0(2131742977, null));
        l7Var.addTextChangedListener(new pl6(this, (byte) 22));
        l7Var.setOnEditorActionListener(new j(this, (byte) 28));
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        this.M.z0(motionEvent, this.L);
        return super.onInterceptTouchEvent(motionEvent);
    }
}
