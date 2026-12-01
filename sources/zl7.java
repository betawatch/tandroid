// default package

import android.content.Context;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class zl7 extends o51 {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ zy0 n0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zl7(zy0 zy0Var, Context context, atb atbVar, byte b) {
        super(atbVar, context, true);
        this.m0 = b;
        this.n0 = zy0Var;
    }

    @Override // o51
    public final float b(float f, float f2) {
        boolean z;
        byte b = this.m0;
        zy0 zy0Var = this.n0;
        switch (b) {
            case 0:
                bm7 bm7Var = (bm7) zy0Var;
                z = bm7Var.e2 == 0.0f;
                bm7Var.e2 = f;
                if (z) {
                    bm7Var.f2 = new wh2(bm7Var, (byte) 2);
                    bm7Var.U0(false);
                    break;
                }
                break;
            default:
                ygc ygcVar = (ygc) zy0Var;
                z = ygcVar.j2 == 0.0f;
                ygcVar.j2 = f;
                if (z) {
                    ygcVar.k2 = new wh2(ygcVar, (byte) 4);
                    ygcVar.Z0(false);
                    break;
                }
                break;
        }
        return f;
    }
}
