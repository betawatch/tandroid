// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yuc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ zec c;

    public /* synthetic */ yuc(WalletEngine2 walletEngine2, zec zecVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = zecVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zec zecVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(zecVar);
                break;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(zecVar);
                break;
            default:
                walletEngine2.lambda$balance$17(zecVar);
                break;
        }
    }
}
