// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wi1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ej1 b;

    public /* synthetic */ wi1(ej1 ej1Var, byte b) {
        this.a = b;
        this.b = ej1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        ej1 ej1Var = this.b;
        switch (b) {
            case 0:
                pm.h3(new xi1(ej1Var, tLObject, (byte) 0));
                break;
            case 1:
                if (loa.d(flb.b, tLObject)) {
                    pm.h3(new vi1(ej1Var, (byte) 5));
                    break;
                }
                break;
            case 2:
                pm.h3(new p11(ej1Var, jxbVar, (byte) 28));
                break;
            default:
                pm.h3(new zv0(ej1Var, jxbVar, tLObject, (byte) 20));
                break;
        }
    }
}
