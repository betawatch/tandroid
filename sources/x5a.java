// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class x5a extends fn3 {
    public final /* synthetic */ vl3 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5a(vl3 vl3Var, dg9 dg9Var, Activity activity, int i, int i2) {
        super(dg9Var, activity, i, i2, false, null);
        this.l0 = vl3Var;
    }

    @Override // rjc
    public final void O(boolean z) {
        ArrayList arrayList;
        super.O(z);
        w5a w5aVar = this.l0.o0;
        w5aVar.e(this.c0 || this.d0 || (arrayList = this.W) == null || !arrayList.isEmpty(), z);
        w5aVar.d.setText(hi6.M0(2131747813, null));
        w5aVar.e.setVisibility(8);
    }
}
