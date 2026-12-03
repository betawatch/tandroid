// default package

import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class z95 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ z95(qf6 qf6Var, boolean z, int i) {
        this.a = (byte) 1;
        this.d = qf6Var;
        this.b = z;
        this.c = i;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.d;
        switch (b) {
            case 0:
                pl.e3(new rt1(obj, (Object) tLObject, this.c, this.b, (byte) 5));
                break;
            case 1:
                qf6 qf6Var = (qf6) obj;
                if (tLObject instanceof Vector) {
                    pl.e3(new rt1((Object) qf6Var, tLObject, this.b, this.c, (byte) 7));
                    break;
                }
                break;
            default:
                ((VoIPService) obj).lambda$startGroupCall$32(this.c, this.b, tLObject, tL_error);
                break;
        }
    }

    public /* synthetic */ z95(as7 as7Var, int i, boolean z, byte b) {
        this.a = b;
        this.d = as7Var;
        this.c = i;
        this.b = z;
    }
}
