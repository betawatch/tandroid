// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w4b implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s5b b;

    public /* synthetic */ w4b(s5b s5bVar, byte b) {
        this.a = b;
        this.b = s5bVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        s5b s5bVar = this.b;
        switch (b) {
            case 0:
                bm.f3(new y3b(s5bVar, tLObject, (byte) 1));
                break;
            case 1:
                bm.f3(new y3b(s5bVar, tLObject, (byte) 2));
                break;
            case 2:
                bm.f3(new y3b(s5bVar, tLObject, (byte) 3));
                break;
            case 3:
                bm.f3(new y3b(s5bVar, tLObject, (byte) 4));
                break;
            default:
                bm.f3(new y3b(s5bVar, tLObject, (byte) 0));
                break;
        }
    }
}
