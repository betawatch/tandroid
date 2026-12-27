// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zye implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ jhe c;

    public /* synthetic */ zye(WalletEngine2 walletEngine2, jhe jheVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = jheVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jhe jheVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(jheVar);
                break;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(jheVar);
                break;
            default:
                walletEngine2.lambda$balance$17(jheVar);
                break;
        }
    }
}
