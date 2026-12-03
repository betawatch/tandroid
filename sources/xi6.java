// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ xi6(gj6 gj6Var, String str, byte b) {
        this.a = b;
        this.b = gj6Var;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        gj6 gj6Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new zi6(gj6Var, tL_error, str, tLObject));
                break;
            default:
                pl.e3(new zi6(gj6Var, tL_error, tLObject, str));
                break;
        }
    }
}
