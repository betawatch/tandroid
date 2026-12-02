// default package

import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class vk3 implements oj, it4 {
    public final /* synthetic */ rl3 a;

    public /* synthetic */ vk3(rl3 rl3Var) {
        this.a = rl3Var;
    }

    public final void a(kk4 kk4Var) {
        rl3 rl3Var = this.a;
        if (rl3Var.s3) {
            yk3 yk3Var = rl3Var.D0;
            if (yk3Var != null) {
                yk3Var.D0.remove(kk4Var);
                yk3 yk3Var2 = rl3Var.D0;
                String obj = rl3Var.k0.getSearchField().getText().toString();
                View currentView = yk3Var2.getCurrentView();
                boolean z = TextUtils.isEmpty(yk3Var2.N0) ? true : !yk3Var2.h0;
                yk3Var2.N0 = obj;
                yk3Var2.O(currentView, yk3Var2.getCurrentPosition(), obj, z);
            }
            rl3Var.t5(true, null, null, false, true);
            rl3Var.Z.a.l(rl3Var.Y.r);
        }
    }

    @Override // oj
    public final void y(int i, int i2, boolean z) {
        rl3 rl3Var = this.a;
        ArrayList arrayList = rl3Var.K2;
        rl3Var.M2 = i;
        rl3Var.N2 = i2;
        rl3Var.O2 = false;
        if (rl3Var.E2 == null || arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            arrayList2.add(oj7.a(((Long) rl3Var.K2.get(i3)).longValue(), 0L));
        }
        rl3Var.E2.r(rl3Var, arrayList2, rl3Var.D1.getFieldText(), false, z, i, i2, null);
    }
}
