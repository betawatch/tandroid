// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class vz5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wz5 b;

    public /* synthetic */ vz5(wz5 wz5Var, byte b) {
        this.a = b;
        this.b = wz5Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        wz5 wz5Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new hz5(wz5Var, tL_error, tLObject, (byte) 2));
                break;
            default:
                nm.h3(new va5(wz5Var, tL_error, (byte) 24));
                break;
        }
    }
}
