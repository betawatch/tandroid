// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x2d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ vmc c;

    public /* synthetic */ x2d(WalletEngine2 walletEngine2, vmc vmcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = vmcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vmc vmcVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$emulateRotateKey$33(vmcVar);
                break;
            case 1:
                walletEngine2.lambda$prepareSendNFT$27(vmcVar);
                break;
            default:
                walletEngine2.lambda$balance$17(vmcVar);
                break;
        }
    }
}
