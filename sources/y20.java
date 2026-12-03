// default package

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class y20 extends f4a {
    public final /* synthetic */ g30 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y20(g30 g30Var, Activity activity, stb stbVar) {
        super(stbVar, activity, false);
        this.n0 = g30Var;
    }

    @Override // f4a
    public final boolean d(MotionEvent motionEvent) {
        if (this.n0.w2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}
