// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wk1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fl1 b;

    public /* synthetic */ wk1(fl1 fl1Var, byte b) {
        this.a = b;
        this.b = fl1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        fl1 fl1Var = this.b;
        switch (b) {
            case 0:
                an.h3(new b31(fl1Var, tLObject, (byte) 29));
                break;
            case 1:
                an.h3(new b31(fl1Var, tL_error, (byte) 28));
                break;
            case 2:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    an.h3(new vk1(fl1Var, (byte) 5));
                    break;
                }
                break;
            default:
                an.h3(new fy0(fl1Var, tL_error, tLObject, (byte) 19));
                break;
        }
    }
}
