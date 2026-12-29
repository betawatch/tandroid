// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wa4 extends f8f {
    public final /* synthetic */ byte T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wa4(ch9 ch9Var, Context context, int i, int i2, boolean z, nbf nbfVar, ule uleVar, byte b) {
        super(ch9Var, context, i, i2, z, nbfVar, uleVar);
        this.T = b;
    }

    @Override // f8f, bh9
    public final boolean D(ci9 ci9Var) {
        switch (this.T) {
            case 0:
                return false;
            default:
                return super.D(ci9Var);
        }
    }

    @Override // f8f
    public final int I(int i) {
        switch (this.T) {
            case 1:
                if (i == yle.c5) {
                    return -15921907;
                }
                return yle.u0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
