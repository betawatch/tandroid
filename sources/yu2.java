// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class yu2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w7f b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ TLRPC.TL_error d;

    public /* synthetic */ yu2(w7f w7fVar, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = w7fVar;
        this.c = tLObject;
        this.d = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.d;
        TLObject tLObject = this.c;
        w7f w7fVar = this.b;
        switch (b) {
            case 0:
                w7fVar.a(tLObject, tL_error);
                break;
            case 1:
                w7fVar.a(tLObject instanceof egd ? ((egd) tLObject).status : null, tL_error);
                break;
            case 2:
                w7fVar.a(tLObject instanceof j8d ? (j8d) tLObject : null, tL_error);
                break;
            default:
                w7fVar.a(tLObject, tL_error);
                break;
        }
    }
}
