// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class y35 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ggc b;

    public /* synthetic */ y35(c cVar, ggc ggcVar) {
        this.a = (byte) 0;
        this.b = ggcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ggc ggcVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                ggcVar.a(null, "WALLET_SEND_CANCELLED");
                break;
            case 1:
                ggcVar.a(null, "CANCELLED");
                break;
            case 2:
                ggcVar.a(null, "EMPTY");
                break;
            case 3:
                ggcVar.a(Boolean.FALSE, null);
                break;
            case 4:
                ggcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 5:
                ggcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 6:
                ed4.b("StarsController.buy onCanceled");
                hl.d3(new y35(ggcVar, (byte) 3));
                break;
            case 7:
                ggcVar.a(null, Boolean.FALSE);
                break;
            case 8:
                ggcVar.a(null, "Wallet engine is closed");
                break;
            case 9:
                ggcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 10:
                ggcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 11:
                ggcVar.a(null, "Recovery phrase is required");
                break;
            case 12:
                ggcVar.a(null, "Transaction hash is required");
                break;
            case 13:
                ggcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 14:
                ggcVar.a(null, "NO_WALLET_ENGINE");
                break;
            default:
                ggcVar.a(null, "NO_WALLET_ENGINE");
                break;
        }
    }

    public /* synthetic */ y35(ggc ggcVar, byte b) {
        this.a = b;
        this.b = ggcVar;
    }
}
