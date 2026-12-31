// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wx0 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xx0 b;

    public /* synthetic */ wx0(xx0 xx0Var, byte b) {
        this.a = b;
        this.b = xx0Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        xx0 xx0Var = this.b;
        switch (b) {
            case 0:
                cy0 cy0Var = xx0Var.d;
                if (tLObject instanceof l8d) {
                    gg7.w1(cy0Var.L).d4((l8d) tLObject, false);
                }
                pm.h3(new bx0(cy0Var, (byte) 16));
                break;
            default:
                pm.h3(new zv0(xx0Var, tLObject, jxbVar, (byte) 2));
                break;
        }
    }
}
