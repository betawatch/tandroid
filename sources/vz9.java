// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vz9 extends tl3 {
    public final /* synthetic */ hk3 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz9(hk3 hk3Var, u99 u99Var, Activity activity, int i, int i2) {
        super(u99Var, activity, i, i2, false, null);
        this.l0 = hk3Var;
    }

    @Override // ncc
    public final void O(boolean z) {
        ArrayList arrayList;
        super.O(z);
        uz9 uz9Var = this.l0.o0;
        uz9Var.e(this.c0 || this.d0 || (arrayList = this.W) == null || !arrayList.isEmpty(), z);
        uz9Var.d.setText(nd6.M0(2131747866, null));
        uz9Var.e.setVisibility(8);
    }
}
