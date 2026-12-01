// default package

import android.app.Activity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class z1a extends ei5 {
    public final /* synthetic */ fk3 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1a(fk3 fk3Var, tb9 tb9Var, Activity activity, int i) {
        super(tb9Var, activity, i);
        this.f0 = fk3Var;
    }

    @Override // oec
    public final void O(boolean z) {
        super.O(z);
        v1a v1aVar = this.f0.v0;
        v1aVar.e(false, z);
        v1aVar.d.setText(ve6.M0(2131747890, null));
        v1aVar.e.setVisibility(8);
    }
}
