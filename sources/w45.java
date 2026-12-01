// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w45 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lhc b;

    public /* synthetic */ w45(c cVar, lhc lhcVar) {
        this.a = (byte) 0;
        this.b = lhcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lhc lhcVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                lhcVar.a(null, "WALLET_SEND_CANCELLED");
                break;
            case 1:
                lhcVar.a(null, "CANCELLED");
                break;
            case 2:
                lhcVar.a(null, "EMPTY");
                break;
            case 3:
                lhcVar.a(Boolean.FALSE, null);
                break;
            case 4:
                lhcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 5:
                lhcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 6:
                ae4.b("StarsController.buy onCanceled");
                gl.d3(new w45(lhcVar, (byte) 3));
                break;
            case 7:
                lhcVar.a(null, Boolean.FALSE);
                break;
            case 8:
                lhcVar.a(null, "Wallet engine is closed");
                break;
            case 9:
                lhcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 10:
                lhcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 11:
                lhcVar.a(null, "Recovery phrase is required");
                break;
            case 12:
                lhcVar.a(null, "Transaction hash is required");
                break;
            case 13:
                lhcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 14:
                lhcVar.a(null, "NO_WALLET_ENGINE");
                break;
            default:
                lhcVar.a(null, "NO_WALLET_ENGINE");
                break;
        }
    }

    public /* synthetic */ w45(lhc lhcVar, byte b) {
        this.a = b;
        this.b = lhcVar;
    }
}
