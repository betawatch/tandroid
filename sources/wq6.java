// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wq6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fr6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ wq6(fr6 fr6Var, String str, byte b) {
        this.a = b;
        this.b = fr6Var;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        fr6 fr6Var = this.b;
        switch (b) {
            case 0:
                cm.f3(new yq6(fr6Var, tL_error, str, tLObject));
                break;
            default:
                cm.f3(new yq6(fr6Var, tL_error, tLObject, str));
                break;
        }
    }
}
