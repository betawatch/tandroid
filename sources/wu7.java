// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wu7 extends f71 {
    public final /* synthetic */ byte p0;
    public final /* synthetic */ k01 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wu7(k01 k01Var, Context context, f6c f6cVar, byte b) {
        super(f6cVar, context, true);
        this.p0 = b;
        this.q0 = k01Var;
    }

    @Override // f71
    public final float b(float f, float f2) {
        boolean z;
        byte b = this.p0;
        k01 k01Var = this.q0;
        switch (b) {
            case 0:
                zu7 zu7Var = (zu7) k01Var;
                z = zu7Var.h2 == 0.0f;
                zu7Var.h2 = f;
                if (z) {
                    zu7Var.i2 = new hk2(zu7Var, (byte) 2);
                    zu7Var.U0(false);
                    break;
                }
                break;
            default:
                tuc tucVar = (tuc) k01Var;
                z = tucVar.m2 == 0.0f;
                tucVar.m2 = f;
                if (z) {
                    tucVar.n2 = new hk2(tucVar, (byte) 4);
                    tucVar.Z0(false);
                    break;
                }
                break;
        }
        return f;
    }
}
