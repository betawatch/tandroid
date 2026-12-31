// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yk3 extends qi4 {
    public final /* synthetic */ jl3 L0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk3(jl3 jl3Var, Context context, wue wueVar) {
        super(context, wueVar);
        this.L0 = jl3Var;
    }

    @Override // qi4
    public final void g() {
        jl3 jl3Var = this.L0;
        if (jl3Var.getMessagesController().R3()) {
            return;
        }
        try {
            performHapticFeedback(3, 1);
        } catch (Exception unused) {
        }
        c41 J = j41.b0(jl3Var).J(R.raw.filter_reorder, pm.X2(rf6.a0(null, null, 2131748580, rf6.M0(2131750730, null))), rf6.M0(2131746566, null), 5000, false, new qb3(this, (byte) 13));
        J.k(true);
        jl3Var.t3 = J;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        getParent().requestDisallowInterceptTouchEvent(true);
        this.L0.s3 = false;
        return super.onInterceptTouchEvent(motionEvent);
    }
}
