// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class z36 extends kz3 {
    public final /* synthetic */ l46 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z36(l46 l46Var, Context context, m36 m36Var) {
        super(m36Var, context, false, false);
        this.z1 = l46Var;
    }

    @Override // kz3
    public final boolean z0(Integer num) {
        if (num.intValue() != 6) {
            return num.intValue() == 2;
        }
        qd1 qd1Var = this.z1.z1;
        return qd1Var != null && qd1Var.c();
    }
}
