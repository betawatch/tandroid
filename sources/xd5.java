// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class xd5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vwc b;

    public /* synthetic */ xd5(c cVar, vwc vwcVar) {
        this.a = (byte) 0;
        this.b = vwcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vwc vwcVar = this.b;
        switch (b) {
            case 0:
                c.o("getSecretPhrase: password request closed without a result");
                vwcVar.a(null, "WALLET_SEND_CANCELLED");
                break;
            case 1:
                vwcVar.a(null, "CANCELLED");
                break;
            case 2:
                vwcVar.a(null, "EMPTY");
                break;
            case 3:
                vwcVar.a(Boolean.FALSE, null);
                break;
            case 4:
                vwcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 5:
                vwcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 6:
                rk4.b("StarsController.buy onCanceled");
                cn.g3(new xd5(vwcVar, (byte) 3));
                break;
            case 7:
                vwcVar.a(null, Boolean.FALSE);
                break;
            case 8:
                vwcVar.a(null, "Wallet engine is closed");
                break;
            case 9:
                vwcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 10:
                vwcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 11:
                vwcVar.a(null, "Recovery phrase is required");
                break;
            case 12:
                vwcVar.a(null, "Transaction hash is required");
                break;
            case 13:
                vwcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 14:
                vwcVar.a(null, "NO_WALLET_ENGINE");
                break;
            default:
                vwcVar.a(null, "NO_WALLET_ENGINE");
                break;
        }
    }

    public /* synthetic */ xd5(vwc vwcVar, byte b) {
        this.a = b;
        this.b = vwcVar;
    }
}
