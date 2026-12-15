// default package

import android.content.Context;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yo7 extends o61 {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ wz0 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ yo7(wz0 wz0Var, Context context, yxb yxbVar, byte b) {
        super(yxbVar, context, true);
        this.m0 = b;
        this.n0 = wz0Var;
    }

    @Override // o61
    public final float b(float f, float f2) {
        boolean z;
        byte b = this.m0;
        wz0 wz0Var = this.n0;
        switch (b) {
            case 0:
                bp7 bp7Var = (bp7) wz0Var;
                z = bp7Var.e2 == 0.0f;
                bp7Var.e2 = f;
                if (z) {
                    bp7Var.f2 = new ej2(bp7Var, (byte) 2);
                    bp7Var.U0(false);
                    break;
                }
                break;
            default:
                ylc ylcVar = (ylc) wz0Var;
                z = ylcVar.j2 == 0.0f;
                ylcVar.j2 = f;
                if (z) {
                    ylcVar.k2 = new ej2(ylcVar, (byte) 4);
                    ylcVar.Z0(false);
                    break;
                }
                break;
        }
        return f;
    }
}
