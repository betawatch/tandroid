// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class va4 extends o4f {
    public final /* synthetic */ byte T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ va4(kf9 kf9Var, Context context, int i, int i2, boolean z, w7f w7fVar, wie wieVar, byte b) {
        super(kf9Var, context, i, i2, z, w7fVar, wieVar);
        this.T = b;
    }

    @Override // o4f, jf9
    public final boolean D(kg9 kg9Var) {
        switch (this.T) {
            case 0:
                return false;
            default:
                return super.D(kg9Var);
        }
    }

    @Override // o4f
    public final int I(int i) {
        switch (this.T) {
            case 1:
                if (i == aje.c5) {
                    return -15921907;
                }
                return aje.u0(i, this.x);
            default:
                return super.I(i);
        }
    }
}
