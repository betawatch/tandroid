// default package

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class y20 extends n5a {
    public final /* synthetic */ g30 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y20(g30 g30Var, Activity activity, hvb hvbVar) {
        super(hvbVar, activity, false);
        this.n0 = g30Var;
    }

    @Override // n5a
    public final boolean d(MotionEvent motionEvent) {
        if (this.n0.w2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}
