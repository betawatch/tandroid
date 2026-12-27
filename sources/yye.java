// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yye implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ vg5 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ jhe f;

    public /* synthetic */ yye(WalletEngine2 walletEngine2, byte[] bArr, vg5 vg5Var, String str, jhe jheVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = vg5Var;
        this.e = str;
        this.f = jheVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jhe jheVar = this.f;
        String str = this.e;
        vg5 vg5Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, vg5Var, str, jheVar);
                break;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, vg5Var, str, jheVar);
                break;
        }
    }
}
