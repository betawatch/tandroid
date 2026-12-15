// default package

import android.content.Context;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class y25 extends vda {
    public final /* synthetic */ n35 q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y25(n35 n35Var, Context context, int i, TL_stars.StarGift starGift, long j, t25 t25Var, boolean z, boolean z2) {
        super(context, i, starGift, null, j, t25Var, z, z2);
        this.q2 = n35Var;
    }

    @Override // vda
    public final m41 U0() {
        n35 n35Var = this.q2;
        return new m41(n35Var.c, n35Var.H0);
    }
}
