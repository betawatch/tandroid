// default package

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class x20 extends f4a {
    public final /* synthetic */ f30 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x20(f30 f30Var, Activity activity, stb stbVar) {
        super(stbVar, activity, false);
        this.n0 = f30Var;
    }

    @Override // f4a
    public final boolean d(MotionEvent motionEvent) {
        if (this.n0.w2 != 0) {
            return false;
        }
        return super.d(motionEvent);
    }
}
