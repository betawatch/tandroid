// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wa2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eb2 b;

    public /* synthetic */ wa2(eb2 eb2Var, byte b) {
        this.a = b;
        this.b = eb2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        eb2 eb2Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new op1(eb2Var, tL_error, tLObject, (byte) 14));
                break;
            case 1:
                bm.g3(new ya2(eb2Var, (byte) 2));
                break;
            default:
                eb2Var.getClass();
                bm.g3(new ya2(eb2Var, (byte) 3));
                break;
        }
    }
}
