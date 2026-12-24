// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class v75 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vpc b;

    public /* synthetic */ v75(vpc vpcVar, byte b) {
        this.a = b;
        this.b = vpcVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        vpc vpcVar = this.b;
        switch (b) {
            case 0:
                bm.g3(new tv2(vpcVar, tLObject, tL_error, (byte) 1));
                break;
            case 1:
                bm.g3(new tv2(vpcVar, tLObject, tL_error, (byte) 2));
                break;
            default:
                bm.g3(new tv2(vpcVar, tLObject, tL_error, (byte) 3));
                break;
        }
    }
}
