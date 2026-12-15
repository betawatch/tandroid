// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jmc b;

    public /* synthetic */ z75(c cVar, jmc jmcVar) {
        this.a = (byte) 0;
        this.b = jmcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jmc jmcVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                jmcVar.a(null, "WALLET_SEND_CANCELLED");
                break;
            case 1:
                jmcVar.a(null, "CANCELLED");
                break;
            case 2:
                jmcVar.a(null, "EMPTY");
                break;
            case 3:
                jmcVar.a(Boolean.FALSE, null);
                break;
            case 4:
                jmcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 5:
                jmcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 6:
                zf4.b("StarsController.buy onCanceled");
                bm.f3(new z75(jmcVar, (byte) 3));
                break;
            case 7:
                jmcVar.a(null, Boolean.FALSE);
                break;
            case 8:
                jmcVar.a(null, "Wallet engine is closed");
                break;
            case 9:
                jmcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 10:
                jmcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 11:
                jmcVar.a(null, "Recovery phrase is required");
                break;
            case 12:
                jmcVar.a(null, "Transaction hash is required");
                break;
            case 13:
                jmcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 14:
                jmcVar.a(null, "NO_WALLET_ENGINE");
                break;
            default:
                jmcVar.a(null, "NO_WALLET_ENGINE");
                break;
        }
    }

    public /* synthetic */ z75(jmc jmcVar, byte b) {
        this.a = b;
        this.b = jmcVar;
    }
}
