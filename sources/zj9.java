// default package

import android.content.Context;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zj9 extends ht4 {
    public final /* synthetic */ ek9 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zj9(ek9 ek9Var, Context context, bqd bqdVar) {
        super(context, bqdVar);
        this.b0 = ek9Var;
    }

    @Override // ht4
    public final int getAdditionalHeight() {
        dg7 dg7Var;
        ek9 ek9Var = this.b0;
        if (ek9Var.L.isEmpty() || (dg7Var = ek9Var.N) == null) {
            return 0;
        }
        return an.M(8.0f) + dg7Var.getMeasuredHeight();
    }
}
