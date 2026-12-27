// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wye implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ jhe c;
    public final /* synthetic */ lkd d;
    public final /* synthetic */ String e;

    public /* synthetic */ wye(WalletEngine2 walletEngine2, jhe jheVar, lkd lkdVar, String str, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = jheVar;
        this.d = lkdVar;
        this.e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        String str = this.e;
        lkd lkdVar = this.d;
        jhe jheVar = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$prepareTonConnectTransfer$4(jheVar, lkdVar, str);
                break;
            case 1:
                walletEngine2.lambda$prepareTonConnectTransferPair$7(jheVar, lkdVar, str);
                break;
            default:
                walletEngine2.lambda$prepareSendNFT$28(jheVar, lkdVar, str);
                break;
        }
    }
}
