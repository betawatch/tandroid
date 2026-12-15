// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zl6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ zl6(am6 am6Var, String str, String str2, byte b) {
        this.a = b;
        this.b = am6Var;
        this.c = str;
        this.d = str2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                bm.f3(new wl6(this.b, tL_error, this.c, this.d, tLObject));
                break;
            default:
                bm.f3(new wl6(this.b, tL_error, tLObject, this.c, this.d));
                break;
        }
    }
}
