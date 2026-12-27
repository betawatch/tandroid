// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vk1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ el1 b;

    public /* synthetic */ vk1(el1 el1Var, byte b) {
        this.a = b;
        this.b = el1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        el1 el1Var = this.b;
        switch (b) {
            case 0:
                an.h3(new a31(el1Var, tLObject, (byte) 29));
                break;
            case 1:
                an.h3(new a31(el1Var, tL_error, (byte) 28));
                break;
            case 2:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    an.h3(new uk1(el1Var, (byte) 5));
                    break;
                }
                break;
            default:
                an.h3(new fy0(el1Var, tL_error, tLObject, (byte) 19));
                break;
        }
    }
}
