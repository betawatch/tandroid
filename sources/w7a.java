// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class w7a extends fn3 {
    public final /* synthetic */ ul3 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w7a(ul3 ul3Var, bi9 bi9Var, Activity activity, int i, int i2) {
        super(bi9Var, activity, i, i2, false, null);
        this.l0 = ul3Var;
    }

    @Override // jmc
    public final void O(boolean z) {
        ArrayList arrayList;
        super.O(z);
        v7a v7aVar = this.l0.o0;
        v7aVar.e(this.c0 || this.d0 || (arrayList = this.W) == null || !arrayList.isEmpty(), z);
        v7aVar.d.setText(wi6.M0(2131747764, null));
        v7aVar.e.setVisibility(8);
    }
}
