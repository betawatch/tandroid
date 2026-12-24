// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xn6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fo6 b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ xn6(fo6 fo6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = fo6Var;
        this.c = bundle;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                fo6 fo6Var = this.b;
                if (tLObject == null) {
                    if (tL_error != null && tL_error.text != null) {
                        bm.g3(new n86(fo6Var, tL_error, (byte) 25));
                        break;
                    }
                } else {
                    bm.g3(new vn6(fo6Var, this.c, tLObject, (byte) 2));
                    break;
                }
                break;
            default:
                bm.g3(new hd5((Object) this.b, (Object) tL_error, (Object) this.c, (Object) tLObject, (byte) 17));
                break;
        }
    }
}
