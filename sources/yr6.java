// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yr6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ js6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ yr6(js6 js6Var, String str, byte b) {
        this.a = b;
        this.b = js6Var;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        js6 js6Var = this.b;
        switch (b) {
            case 0:
                an.h3(new as6(js6Var, tL_error, str, tLObject));
                break;
            default:
                an.h3(new as6(js6Var, tL_error, tLObject, str));
                break;
        }
    }
}
