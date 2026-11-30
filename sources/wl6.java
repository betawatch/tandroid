// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wl6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lm6 b;

    public /* synthetic */ wl6(lm6 lm6Var, byte b) {
        this.a = b;
        this.b = lm6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        lm6 lm6Var = this.b;
        switch (b) {
            case 0:
                hl.d3(new f66(lm6Var, tL_error, (byte) 27));
                break;
            default:
                hl.d3(new vl6(lm6Var, tL_error, tLObject, (byte) 1));
                break;
        }
    }
}
