// default package

import android.content.Context;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zn7 extends l61 {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ wz0 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zn7(wz0 wz0Var, Context context, ewb ewbVar, byte b) {
        super(ewbVar, context, true);
        this.m0 = b;
        this.n0 = wz0Var;
    }

    @Override // l61
    public final float b(float f, float f2) {
        boolean z;
        byte b = this.m0;
        wz0 wz0Var = this.n0;
        switch (b) {
            case 0:
                co7 co7Var = (co7) wz0Var;
                z = co7Var.e2 == 0.0f;
                co7Var.e2 = f;
                if (z) {
                    co7Var.f2 = new si2(co7Var, (byte) 2);
                    co7Var.U0(false);
                    break;
                }
                break;
            default:
                yjc yjcVar = (yjc) wz0Var;
                z = yjcVar.j2 == 0.0f;
                yjcVar.j2 = f;
                if (z) {
                    yjcVar.k2 = new si2(yjcVar, (byte) 4);
                    yjcVar.Z0(false);
                    break;
                }
                break;
        }
        return f;
    }
}
