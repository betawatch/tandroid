// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class zl7 extends k61 {
    public final /* synthetic */ byte p0;
    public final /* synthetic */ sz0 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zl7(sz0 sz0Var, Context context, wue wueVar, byte b) {
        super(wueVar, context, true);
        this.p0 = b;
        this.q0 = sz0Var;
    }

    @Override // k61
    public final float b(float f, float f2) {
        boolean z;
        byte b = this.p0;
        sz0 sz0Var = this.q0;
        switch (b) {
            case 0:
                bm7 bm7Var = (bm7) sz0Var;
                z = bm7Var.h2 == 0.0f;
                bm7Var.h2 = f;
                if (z) {
                    bm7Var.i2 = new ch2(bm7Var, (byte) 2);
                    bm7Var.V0(false);
                    break;
                }
                break;
            default:
                qif qifVar = (qif) sz0Var;
                z = qifVar.m2 == 0.0f;
                qifVar.m2 = f;
                if (z) {
                    qifVar.n2 = new ch2(qifVar, (byte) 4);
                    qifVar.a1(false);
                    break;
                }
                break;
        }
        return f;
    }
}
