// default package

import android.app.Activity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zd0 extends he0 {
    public final /* synthetic */ yd0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zd0(ie0 ie0Var, Activity activity, yd0 yd0Var) {
        super(ie0Var, activity);
        this.T = yd0Var;
    }

    @Override // he0, android.view.View
    public final void invalidate() {
        super.invalidate();
        this.T.invalidate();
    }
}
