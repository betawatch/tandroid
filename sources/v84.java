// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class v84 extends kgf {
    public final /* synthetic */ byte T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v84(rb9 rb9Var, Context context, int i, int i2, boolean z, rjf rjfVar, wue wueVar, byte b) {
        super(rb9Var, context, i, i2, z, rjfVar, wueVar);
        this.T = b;
    }

    @Override // kgf, qb9
    public final boolean D(rc9 rc9Var) {
        switch (this.T) {
            case 0:
                return false;
            default:
                return super.D(rc9Var);
        }
    }

    @Override // kgf
    public final int I(int i) {
        switch (this.T) {
            case 1:
                if (i == ave.c5) {
                    return -15921907;
                }
                return ave.u0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
