// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xeb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tfb b;

    public /* synthetic */ xeb(tfb tfbVar, byte b) {
        this.a = b;
        this.b = tfbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        tfb tfbVar = this.b;
        switch (b) {
            case 0:
                an.h3(new ydb(tfbVar, tLObject, (byte) 1));
                break;
            case 1:
                an.h3(new ydb(tfbVar, tLObject, (byte) 2));
                break;
            case 2:
                an.h3(new ydb(tfbVar, tLObject, (byte) 3));
                break;
            case 3:
                an.h3(new ydb(tfbVar, tLObject, (byte) 4));
                break;
            default:
                an.h3(new ydb(tfbVar, tLObject, (byte) 0));
                break;
        }
    }
}
