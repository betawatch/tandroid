// default package

import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class wga implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oha b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ e d;
    public final /* synthetic */ xzd e;

    public /* synthetic */ wga(oha ohaVar, TLRPC.TL_error tL_error, e eVar, xzd xzdVar, byte b) {
        this.a = b;
        this.b = ohaVar;
        this.c = tL_error;
        this.d = eVar;
        this.e = xzdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xzd xzdVar = this.e;
        e eVar = this.d;
        TLRPC.TL_error tL_error = this.c;
        oha ohaVar = this.b;
        switch (b) {
            case 0:
                qk.c0(ohaVar.currentAccount, tL_error, eVar, xzdVar, new Object[0]);
                break;
            default:
                qk.c0(ohaVar.currentAccount, tL_error, eVar, xzdVar, new Object[0]);
                break;
        }
    }
}
