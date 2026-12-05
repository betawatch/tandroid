// default package

import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z55 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yjc b;

    public /* synthetic */ z55(c cVar, yjc yjcVar) {
        this.a = (byte) 0;
        this.b = yjcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yjc yjcVar = this.b;
        switch (b) {
            case 0:
                c.m("getSecretPhrase: password request closed without a result");
                yjcVar.a(null, "WALLET_SEND_CANCELLED");
                break;
            case 1:
                yjcVar.a(null, "CANCELLED");
                break;
            case 2:
                yjcVar.a(null, "EMPTY");
                break;
            case 3:
                yjcVar.a(Boolean.FALSE, null);
                break;
            case 4:
                yjcVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 5:
                yjcVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 6:
                ef4.b("StarsController.buy onCanceled");
                pl.e3(new z55(yjcVar, (byte) 3));
                break;
            case 7:
                yjcVar.a(null, Boolean.FALSE);
                break;
            case 8:
                yjcVar.a(null, "Wallet engine is closed");
                break;
            case 9:
                yjcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 10:
                yjcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 11:
                yjcVar.a(null, "Recovery phrase is required");
                break;
            case 12:
                yjcVar.a(null, "Transaction hash is required");
                break;
            case 13:
                yjcVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 14:
                yjcVar.a(null, "NO_WALLET_ENGINE");
                break;
            default:
                yjcVar.a(null, "NO_WALLET_ENGINE");
                break;
        }
    }

    public /* synthetic */ z55(yjc yjcVar, byte b) {
        this.a = b;
        this.b = yjcVar;
    }
}
