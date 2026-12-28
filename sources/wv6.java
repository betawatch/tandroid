// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class wv6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ph0 d;

    public /* synthetic */ wv6(ph0 ph0Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = ph0Var;
        this.b = z;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ph0 ph0Var = this.d;
        switch (b) {
            case 0:
                nm.h3(new b81((sy6) ph0Var, tLObject, this.b, this.c, (byte) 4));
                break;
            default:
                nm.h3(new b81((gj7) ph0Var, tLObject, this.b, this.c, (byte) 6));
                break;
        }
    }
}
