// default package

import android.content.Context;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zo7 extends o61 {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ wz0 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zo7(wz0 wz0Var, Context context, ayb aybVar, byte b) {
        super(aybVar, context, true);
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
                cp7 cp7Var = (cp7) wz0Var;
                z = cp7Var.e2 == 0.0f;
                cp7Var.e2 = f;
                if (z) {
                    cp7Var.f2 = new ej2(cp7Var, (byte) 2);
                    cp7Var.U0(false);
                    break;
                }
                break;
            default:
                amc amcVar = (amc) wz0Var;
                z = amcVar.j2 == 0.0f;
                amcVar.j2 = f;
                if (z) {
                    amcVar.k2 = new ej2(amcVar, (byte) 4);
                    amcVar.Z0(false);
                    break;
                }
                break;
        }
        return f;
    }
}
