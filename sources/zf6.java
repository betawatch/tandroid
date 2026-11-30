// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zf6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ig6 b;
    public final /* synthetic */ String c;

    public /* synthetic */ zf6(ig6 ig6Var, String str, byte b) {
        this.a = b;
        this.b = ig6Var;
        this.c = str;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        String str = this.c;
        ig6 ig6Var = this.b;
        switch (b) {
            case 0:
                gl.d3(new bg6(ig6Var, tL_error, str, tLObject));
                break;
            default:
                gl.d3(new bg6(ig6Var, tL_error, tLObject, str));
                break;
        }
    }
}
