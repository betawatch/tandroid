// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class v58 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x68 b;

    public /* synthetic */ v58(x68 x68Var, byte b) {
        this.a = b;
        this.b = x68Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        byte b2 = 4;
        x68 x68Var = this.b;
        switch (b) {
            case 0:
                x68Var.getClass();
                pm.h3(new ky7(x68Var, jxbVar, tLObject, b2));
                break;
            case 1:
                x68Var.getClass();
                pm.h3(new dr7(x68Var, jxbVar, (byte) 27));
                break;
            case 2:
                x68Var.getClass();
                pm.h3(new r58(x68Var, b2));
                break;
            default:
                pm.h3(new dr7(x68Var, tLObject, (byte) 26));
                break;
        }
    }
}
