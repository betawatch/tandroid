// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class y5a extends fn3 {
    public final /* synthetic */ vl3 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y5a(vl3 vl3Var, eg9 eg9Var, Activity activity, int i, int i2) {
        super(eg9Var, activity, i, i2, false, null);
        this.l0 = vl3Var;
    }

    @Override // tjc
    public final void O(boolean z) {
        ArrayList arrayList;
        super.O(z);
        x5a x5aVar = this.l0.o0;
        x5aVar.e(this.c0 || this.d0 || (arrayList = this.W) == null || !arrayList.isEmpty(), z);
        x5aVar.d.setText(ii6.M0(2131747813, null));
        x5aVar.e.setVisibility(8);
    }
}
