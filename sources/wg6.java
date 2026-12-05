// default package

import android.content.Context;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class wg6 extends hh6 {
    public boolean e0;
    public final /* synthetic */ gh6 f0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wg6(gh6 gh6Var, Context context, int i, long j, hvb hvbVar, boolean z, boolean z2) {
        super(context, i, j, false, hvbVar, false, z, z2);
        this.f0 = gh6Var;
        this.e0 = true;
    }

    @Override // hh6
    public final void J() {
        this.f0.B0(null);
    }

    @Override // hh6
    public final void N(ArrayList arrayList) {
        int i;
        gh6 gh6Var = this.f0;
        e97 e97Var = gh6Var.J0;
        if (e97Var != null && e97Var.D3()) {
            if (arrayList != null) {
                i = 0;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    bh6 bh6Var = (bh6) arrayList.get(i2);
                    if (bh6Var != null && !bjc.D(bh6Var.c)) {
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            if (this.e0 && i == 1) {
                gh6Var.q0 = ((bh6) arrayList.get(0)).a;
            }
            this.e0 = false;
            gh6Var.W.setVisibility(i != 1 ? 8 : 0);
        }
        super.N(arrayList);
    }
}
