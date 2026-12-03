// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v48 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b68 b;

    public /* synthetic */ v48(b68 b68Var, byte b) {
        this.a = b;
        this.b = b68Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        b68 b68Var = this.b;
        switch (b) {
            case 0:
                b68Var.getClass();
                pl.e3(new vh7(b68Var, tL_error, tLObject, (byte) 22));
                break;
            case 1:
                b68Var.getClass();
                pl.e3(new sp7(b68Var, tL_error, (byte) 27));
                break;
            case 2:
                b68Var.getClass();
                pl.e3(new r48(b68Var, (byte) 5));
                break;
            default:
                pl.e3(new sp7(b68Var, tLObject, (byte) 26));
                break;
        }
    }
}
