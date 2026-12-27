// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yea extends rq3 {
    public final /* synthetic */ gp3 o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yea(gp3 gp3Var, oo9 oo9Var, Activity activity, int i, int i2) {
        super(oo9Var, activity, i, i2, false, null);
        this.o0 = gp3Var;
    }

    @Override // wde
    public final void O(boolean z) {
        ArrayList arrayList;
        super.O(z);
        xea xeaVar = this.o0.r0;
        xeaVar.e(this.f0 || this.g0 || (arrayList = this.Z) == null || !arrayList.isEmpty(), z);
        xeaVar.d.setText(qo6.M0(2131747736, null));
        xeaVar.e.setVisibility(8);
    }
}
