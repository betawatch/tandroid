// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class xh4 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vi4 b;

    public /* synthetic */ xh4(vi4 vi4Var, byte b) {
        this.a = b;
        this.b = vi4Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        byte b2 = 29;
        vi4 vi4Var = this.b;
        switch (b) {
            case 0:
                ul.e3(new h24(vi4Var, tLObject, (byte) 29));
                break;
            default:
                vi4Var.getClass();
                ul.e3(new ix2(vi4Var, tL_error, tLObject, b2));
                break;
        }
    }
}
