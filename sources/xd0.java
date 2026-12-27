// default package

import android.app.Activity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
