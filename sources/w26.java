// default package

import android.content.Context;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class w26 extends iz3 {
    public final /* synthetic */ i36 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w26(i36 i36Var, Context context, j26 j26Var) {
        super(j26Var, context, false, false);
        this.z1 = i36Var;
    }

    @Override // iz3
    public final boolean z0(Integer num) {
        if (num.intValue() != 6) {
            return num.intValue() == 2;
        }
        ld1 ld1Var = this.z1.z1;
        return ld1Var != null && ld1Var.c();
    }
}
