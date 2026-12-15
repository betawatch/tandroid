// default package

import android.content.Context;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vo7 extends o61 {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ wz0 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vo7(wz0 wz0Var, Context context, rxb rxbVar, byte b) {
        super(rxbVar, context, true);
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
                yo7 yo7Var = (yo7) wz0Var;
                z = yo7Var.e2 == 0.0f;
                yo7Var.e2 = f;
                if (z) {
                    yo7Var.f2 = new ej2(yo7Var, (byte) 2);
                    yo7Var.U0(false);
                    break;
                }
                break;
            default:
                rlc rlcVar = (rlc) wz0Var;
                z = rlcVar.j2 == 0.0f;
                rlcVar.j2 = f;
                if (z) {
                    rlcVar.k2 = new ej2(rlcVar, (byte) 4);
                    rlcVar.Z0(false);
                    break;
                }
                break;
        }
        return f;
    }
}
