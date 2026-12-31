// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class y16 extends fz3 {
    public final /* synthetic */ j26 C1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y16(j26 j26Var, Context context, k16 k16Var) {
        super(k16Var, context, false, false);
        this.C1 = j26Var;
    }

    @Override // fz3
    public final boolean z0(Integer num) {
        if (num.intValue() != 6) {
            return num.intValue() == 2;
        }
        hd1 hd1Var = this.C1.E1;
        return hd1Var != null && hd1Var.c();
    }
}
