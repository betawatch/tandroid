// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xj7 extends d51 {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ oy0 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xj7(oy0 oy0Var, Context context, kqb kqbVar, byte b) {
        super(kqbVar, context, true);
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
                zj7 zj7Var = (zj7) oy0Var;
                z = zj7Var.i2 == 0.0f;
                zj7Var.i2 = f;
                if (z) {
                    zj7Var.j2 = new ch2(zj7Var, (byte) 2);
                    zj7Var.a1(false);
                    break;
                }
                break;
            default:
                jec jecVar = (jec) oy0Var;
                z = jecVar.n2 == 0.0f;
                jecVar.n2 = f;
                if (z) {
                    jecVar.o2 = new ch2(jecVar, (byte) 4);
                    jecVar.f1(false);
                    break;
                }
                break;
        }
        return f;
    }
}
