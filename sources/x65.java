// default package

import org.telegram.ui.LocalTranslate.LocalTranslate;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class x65 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rjf b;

    public /* synthetic */ x65(c cVar, rjf rjfVar) {
        this.a = (byte) 0;
        this.b = rjfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        rjf rjfVar = this.b;
        switch (b) {
            case 0:
                c.o("getSecretPhrase: password request closed without a result");
                rjfVar.a(null, "WALLET_SEND_CANCELLED");
                break;
            case 1:
                int i = LocalTranslate.a;
                rjfVar.a(null, Float.valueOf(0.0f));
                break;
            case 2:
                rjfVar.a(null, "CANCELLED");
                break;
            case 3:
                rjfVar.a(null, "EMPTY");
                break;
            case 4:
                rjfVar.a(Boolean.FALSE, null);
                break;
            case 5:
                rjfVar.a(Boolean.FALSE, "PRODUCT_NOT_FOUND");
                break;
            case 6:
                rjfVar.a(Boolean.FALSE, "PRODUCT_NO_ONETIME_OFFER_DETAILS");
                break;
            case 7:
                qe4.b("StarsController.buy onCanceled");
                pm.h3(new x65(rjfVar, (byte) 4));
                break;
            case 8:
                rjfVar.a(null, Boolean.FALSE);
                break;
            case 9:
                rjfVar.a(null, "Wallet engine is closed");
                break;
            case 10:
                rjfVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 11:
                rjfVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 12:
                rjfVar.a(null, "Recovery phrase is required");
                break;
            case 13:
                rjfVar.a(null, "Transaction hash is required");
                break;
            case 14:
                rjfVar.a(null, "NO_WALLET_ENGINE");
                break;
            case 15:
                rjfVar.a(null, "NO_WALLET_ENGINE");
                break;
            default:
                rjfVar.a(null, "NO_WALLET_ENGINE");
                break;
        }
    }

    public /* synthetic */ x65(rjf rjfVar, byte b) {
        this.a = b;
        this.b = rjfVar;
    }
}
