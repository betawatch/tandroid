// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wi6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fj6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ wi6(fj6 fj6Var, String str, byte b) {
        this.a = b;
        this.b = fj6Var;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        fj6 fj6Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new yi6(fj6Var, tL_error, str, tLObject));
                break;
            default:
                ol.d3(new yi6(fj6Var, tL_error, tLObject, str));
                break;
        }
    }
}
