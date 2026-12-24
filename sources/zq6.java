// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zq6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ or6 b;

    public /* synthetic */ zq6(or6 or6Var, byte b) {
        this.a = b;
        this.b = or6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        or6 or6Var = this.b;
        switch (b) {
            case 0:
                bm.g3(new xo6((Object) or6Var, (Object) tL_error, (byte) 2));
                break;
            default:
                bm.g3(new yq6(or6Var, tL_error, tLObject, (byte) 1));
                break;
        }
    }
}
