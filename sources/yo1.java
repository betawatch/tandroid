// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yo1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ov1 b;
    public final /* synthetic */ TLRPC.TL_attachMenuBot c;
    public final /* synthetic */ TLRPC.User d;

    public /* synthetic */ yo1(ov1 ov1Var, TLRPC.TL_attachMenuBot tL_attachMenuBot, TLRPC.User user, byte b) {
        this.a = b;
        this.b = ov1Var;
        this.c = tL_attachMenuBot;
        this.d = user;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        TLRPC.User user = this.d;
        TLRPC.TL_attachMenuBot tL_attachMenuBot = this.c;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new fp1(ov1Var, tL_error, tL_attachMenuBot, user));
                break;
            default:
                gl.d3(new fp1(ov1Var, tL_attachMenuBot, tL_error, user));
                break;
        }
    }
}
