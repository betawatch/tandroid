// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v7b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c9b b;

    public /* synthetic */ v7b(c9b c9bVar, byte b) {
        this.a = b;
        this.b = c9bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        c9b c9bVar = this.b;
        switch (b) {
            case 0:
                c9bVar.i0(tLObject);
                break;
            default:
                c9bVar.j0(tLObject);
                break;
        }
    }
}
