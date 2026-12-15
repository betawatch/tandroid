// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class x46 extends a04 {
    public final /* synthetic */ j56 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x46(j56 j56Var, Context context, k46 k46Var) {
        super(k46Var, context, false, false);
        this.z1 = j56Var;
    }

    @Override // a04
    public final boolean z0(Integer num) {
        if (num.intValue() != 6) {
            return num.intValue() == 2;
        }
        td1 td1Var = this.z1.A1;
        return td1Var != null && td1Var.c();
    }
}
