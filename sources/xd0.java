// default package

import android.app.Activity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xd0 extends fe0 {
    public final /* synthetic */ wd0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xd0(ge0 ge0Var, Activity activity, wd0 wd0Var) {
        super(ge0Var, activity);
        this.T = wd0Var;
    }

    @Override // fe0, android.view.View
    public final void invalidate() {
        super.invalidate();
        this.T.invalidate();
    }
}
