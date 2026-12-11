// default package

import android.app.Activity;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class x4a extends um3 {
    public final /* synthetic */ am3 g0;
    public final /* synthetic */ hl3 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x4a(hl3 hl3Var, ye9 ye9Var, Activity activity, int i, int i2, am3 am3Var) {
        super(ye9Var, activity, i, i2);
        this.h0 = hl3Var;
        this.g0 = am3Var;
    }

    @Override // rhc
    public final void O(boolean z) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        super.O(z);
        p4a p4aVar = this.h0.j0;
        p4aVar.e(this.Z || this.a0 || (arrayList = this.S) == null || !arrayList.isEmpty() || (arrayList2 = this.T) == null || !arrayList2.isEmpty() || (arrayList3 = this.V) == null || !arrayList3.isEmpty() || (arrayList4 = this.U) == null || !arrayList4.isEmpty(), z);
        if (!TextUtils.isEmpty(this.e0)) {
            p4aVar.d.setText(jh6.M0(2131747829, null));
            p4aVar.e.setVisibility(8);
        } else {
            p4aVar.d.setText(jh6.M0(2131747893, null));
            p4aVar.e.setVisibility(0);
            p4aVar.e.setText(jh6.M0(2131747894, null));
        }
    }
}
