// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class z6a extends sn3 {
    public final /* synthetic */ im3 o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z6a(im3 im3Var, ch9 ch9Var, Activity activity, int i, int i2) {
        super(ch9Var, activity, i, i2, false, null);
        this.o0 = im3Var;
    }

    @Override // f8f
    public final void O(boolean z) {
        ArrayList arrayList;
        super.O(z);
        y6a y6aVar = this.o0.r0;
        y6aVar.e(this.f0 || this.g0 || (arrayList = this.Z) == null || !arrayList.isEmpty(), z);
        y6aVar.d.setText(fj6.M0(2131747703, null));
        y6aVar.e.setVisibility(8);
    }
}
