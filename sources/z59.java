// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class z59 extends xl4 {
    public final /* synthetic */ e69 V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z59(e69 e69Var, Context context, wqb wqbVar) {
        super(context, wqbVar);
        this.V = e69Var;
    }

    @Override // xl4
    public final int getAdditionalHeight() {
        o57 o57Var;
        e69 e69Var = this.V;
        if (e69Var.I.isEmpty() || (o57Var = e69Var.K) == null) {
            return 0;
        }
        return hm.L(8.0f) + o57Var.getMeasuredHeight();
    }
}
