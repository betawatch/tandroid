// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class y46 extends b04 {
    public final /* synthetic */ k56 z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y46(k56 k56Var, Context context, l46 l46Var) {
        super(l46Var, context, false, false);
        this.z1 = k56Var;
    }

    @Override // b04
    public final boolean z0(Integer num) {
        if (num.intValue() != 6) {
            return num.intValue() == 2;
        }
        td1 td1Var = this.z1.A1;
        return td1Var != null && td1Var.c();
    }
}
