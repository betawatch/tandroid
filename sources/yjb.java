// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yjb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ elb b;

    public /* synthetic */ yjb(elb elbVar, byte b) {
        this.a = b;
        this.b = elbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        elb elbVar = this.b;
        switch (b) {
            case 0:
                elbVar.q0(tLObject);
                break;
            default:
                elbVar.r0(tLObject);
                break;
        }
    }
}
