// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class zu2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nbf b;
    public final /* synthetic */ TLObject c;
    public final /* synthetic */ TLRPC.TL_error d;

    public /* synthetic */ zu2(nbf nbfVar, TLObject tLObject, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = nbfVar;
        this.c = tLObject;
        this.d = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_error tL_error = this.d;
        TLObject tLObject = this.c;
        nbf nbfVar = this.b;
        switch (b) {
            case 0:
                nbfVar.a(tLObject, tL_error);
                break;
            case 1:
                nbfVar.a(tLObject instanceof yid ? ((yid) tLObject).status : null, tL_error);
                break;
            case 2:
                nbfVar.a(tLObject instanceof dbd ? (dbd) tLObject : null, tL_error);
                break;
            default:
                nbfVar.a(tLObject, tL_error);
                break;
        }
    }
}
