// default package

import android.app.Activity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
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
