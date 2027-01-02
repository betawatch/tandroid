// default package

import android.content.Context;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wz5 extends sx3 {
    public final /* synthetic */ g06 C1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz5(g06 g06Var, Context context, iz5 iz5Var) {
        super(iz5Var, context, false, false);
        this.C1 = g06Var;
    }

    @Override // sx3
    public final boolean A0(Integer num) {
        if (num.intValue() != 6) {
            return num.intValue() == 2;
        }
        bd1 bd1Var = this.C1.E1;
        return bd1Var != null && bd1Var.c();
    }
}
