// default package

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class x20 extends e4a {
    public final /* synthetic */ f30 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x20(f30 f30Var, Activity activity, rtb rtbVar) {
        super(rtbVar, activity, false);
        this.n0 = f30Var;
    }

    @Override // e4a
    public final boolean d(MotionEvent motionEvent) {
        if (this.n0.w2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}
