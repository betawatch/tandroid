// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class wvb extends wu5 {
    public final /* synthetic */ ewb a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wvb(ewb ewbVar, Context context) {
        super(context);
        this.a = ewbVar;
    }

    @Override // wu5, android.view.View
    public final void invalidate() {
        super.invalidate();
        s50 s50Var = this.a.J0;
        if (s50Var != null) {
            s50Var.m();
        }
    }
}
