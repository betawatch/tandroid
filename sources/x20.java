// default package

import android.app.Activity;
import android.view.MotionEvent;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
