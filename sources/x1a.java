// default package

import android.app.Activity;
import java.util.ArrayList;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class x1a extends ql3 {
    public final /* synthetic */ fk3 l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1a(fk3 fk3Var, ub9 ub9Var, Activity activity, int i, int i2) {
        super(ub9Var, activity, i, i2, false, null);
        this.l0 = fk3Var;
    }

    @Override // qec
    public final void O(boolean z) {
        ArrayList arrayList;
        super.O(z);
        w1a w1aVar = this.l0.o0;
        w1aVar.e(this.c0 || this.d0 || (arrayList = this.W) == null || !arrayList.isEmpty(), z);
        w1aVar.d.setText(ue6.M0(2131747888, null));
        w1aVar.e.setVisibility(8);
    }
}
