// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zda extends qq3 {
    public final /* synthetic */ fp3 o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zda(fp3 fp3Var, pn9 pn9Var, Activity activity, int i, int i2) {
        super(pn9Var, activity, i, i2, false, null);
        this.o0 = fp3Var;
    }

    @Override // kce
    public final void O(boolean z) {
        ArrayList arrayList;
        super.O(z);
        yda ydaVar = this.o0.r0;
        ydaVar.e(this.f0 || this.g0 || (arrayList = this.Z) == null || !arrayList.isEmpty(), z);
        ydaVar.d.setText(oo6.M0(2131747736, null));
        ydaVar.e.setVisibility(8);
    }
}
