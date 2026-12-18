// default package

import android.app.Activity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class zc0 extends hd0 {
    public final /* synthetic */ yc0 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc0(id0 id0Var, Activity activity, yc0 yc0Var) {
        super(id0Var, activity);
        this.T = yc0Var;
    }

    @Override // hd0, android.view.View
    public final void invalidate() {
        super.invalidate();
        this.T.invalidate();
    }
}
