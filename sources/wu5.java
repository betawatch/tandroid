// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wu5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yu5 b;

    public /* synthetic */ wu5(yu5 yu5Var, byte b) {
        this.a = b;
        this.b = yu5Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        yu5 yu5Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new ou5(yu5Var, tL_error, tLObject, (byte) 1));
                break;
            default:
                hl.d3(new qi5(yu5Var, tL_error, (byte) 12));
                break;
        }
    }
}
