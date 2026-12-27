// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wfb implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sgb b;

    public /* synthetic */ wfb(sgb sgbVar, byte b) {
        this.a = b;
        this.b = sgbVar;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        sgb sgbVar = this.b;
        switch (b) {
            case 0:
                an.h3(new xeb(sgbVar, tLObject, (byte) 1));
                break;
            case 1:
                an.h3(new xeb(sgbVar, tLObject, (byte) 2));
                break;
            case 2:
                an.h3(new xeb(sgbVar, tLObject, (byte) 3));
                break;
            case 3:
                an.h3(new xeb(sgbVar, tLObject, (byte) 4));
                break;
            default:
                an.h3(new xeb(sgbVar, tLObject, (byte) 0));
                break;
        }
    }
}
