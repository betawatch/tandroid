// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wr6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hs6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ wr6(hs6 hs6Var, String str, byte b) {
        this.a = b;
        this.b = hs6Var;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        hs6 hs6Var = this.b;
        switch (b) {
            case 0:
                an.h3(new yr6(hs6Var, tL_error, str, tLObject));
                break;
            default:
                an.h3(new yr6(hs6Var, tL_error, tLObject, str));
                break;
        }
    }
}
