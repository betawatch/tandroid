// default package

import android.content.Context;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class zk7 extends d51 {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ oy0 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zk7(oy0 oy0Var, Context context, trb trbVar, byte b) {
        super(trbVar, context, true);
        this.m0 = b;
        this.n0 = oy0Var;
    }

    @Override // d51
    public final float b(float f, float f2) {
        boolean z;
        byte b = this.m0;
        oy0 oy0Var = this.n0;
        switch (b) {
            case 0:
                bl7 bl7Var = (bl7) oy0Var;
                z = bl7Var.i2 == 0.0f;
                bl7Var.i2 = f;
                if (z) {
                    bl7Var.j2 = new dh2(bl7Var, (byte) 2);
                    bl7Var.a1(false);
                    break;
                }
                break;
            default:
                qfc qfcVar = (qfc) oy0Var;
                z = qfcVar.n2 == 0.0f;
                qfcVar.n2 = f;
                if (z) {
                    qfcVar.o2 = new dh2(qfcVar, (byte) 4);
                    qfcVar.f1(false);
                    break;
                }
                break;
        }
        return f;
    }
}
