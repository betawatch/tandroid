// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class zj6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ak6 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    public /* synthetic */ zj6(ak6 ak6Var, String str, String str2, byte b) {
        this.a = b;
        this.b = ak6Var;
        this.c = str;
        this.d = str2;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                ul.e3(new wj6(this.b, tL_error, this.c, this.d, tLObject));
                break;
            default:
                ul.e3(new wj6(this.b, tL_error, tLObject, this.c, this.d));
                break;
        }
    }
}
