// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class vfd implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ kyc c;
    public final /* synthetic */ String d;

    public /* synthetic */ vfd(WalletEngine2 walletEngine2, kyc kycVar, String str) {
        this.b = walletEngine2;
        this.c = kycVar;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.d;
        kyc kycVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$getTransactionByHash$42(str, kycVar);
                break;
            default:
                walletEngine2.lambda$previewSignMessage$10(kycVar, str);
                break;
        }
    }

    public /* synthetic */ vfd(WalletEngine2 walletEngine2, String str, kyc kycVar) {
        this.b = walletEngine2;
        this.d = str;
        this.c = kycVar;
    }
}
