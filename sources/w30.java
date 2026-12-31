// default package

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class w30 extends v2a {
    public final /* synthetic */ e40 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w30(e40 e40Var, Activity activity, wue wueVar) {
        super(wueVar, activity, false);
        this.q0 = e40Var;
    }

    @Override // v2a
    public final boolean d(MotionEvent motionEvent) {
        if (this.q0.z2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}
