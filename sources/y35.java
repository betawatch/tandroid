// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class y35 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kfc b;

    public /* synthetic */ y35(c cVar, kfc kfcVar) {
        this.a = (byte) 0;
        this.b = kfcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kfc kfcVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                kfcVar.a(null, "WALLET_SEND_CANCELLED");
                break;
            case 1:
                kfcVar.a(null, "CANCELLED");
                break;
            case 2:
                kfcVar.a(null, "EMPTY");
                break;
            case 3:
                kfcVar.a(Boolean.FALSE, null);
                break;
            case 4:
                kfcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 5:
                kfcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 6:
                fd4.b("StarsController.buy onCanceled");
                hm.c3(new y35(kfcVar, (byte) 3));
                break;
            case 7:
                kfcVar.a(null, Boolean.FALSE);
                break;
            case 8:
                kfcVar.a(null, "Wallet engine is closed");
                break;
            case 9:
                kfcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 10:
                kfcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 11:
                kfcVar.a(null, "Recovery phrase is required");
                break;
            case 12:
                kfcVar.a(null, "Transaction hash is required");
                break;
            case 13:
                kfcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 14:
                kfcVar.a(null, "NO_WALLET_ENGINE");
                break;
            default:
                kfcVar.a(null, "NO_WALLET_ENGINE");
                break;
        }
    }

    public /* synthetic */ y35(kfc kfcVar, byte b) {
        this.a = b;
        this.b = kfcVar;
    }
}
