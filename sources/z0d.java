// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class z0d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ zkc c;

    public /* synthetic */ z0d(WalletEngine2 walletEngine2, zkc zkcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = zkcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        zkc zkcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(zkcVar);
                break;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(zkcVar);
                break;
            default:
                walletEngine2.lambda$balance$17(zkcVar);
                break;
        }
    }
}
