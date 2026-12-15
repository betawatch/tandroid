// default package

import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class w2d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ WalletEngine2 b;
    public final /* synthetic */ byte[] c;
    public final /* synthetic */ hb5 d;
    public final /* synthetic */ String e;
    public final /* synthetic */ vmc f;

    public /* synthetic */ w2d(WalletEngine2 walletEngine2, byte[] bArr, hb5 hb5Var, String str, vmc vmcVar, byte b) {
        this.a = b;
        this.b = walletEngine2;
        this.c = bArr;
        this.d = hb5Var;
        this.e = str;
        this.f = vmcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vmc vmcVar = this.f;
        String str = this.e;
        hb5 hb5Var = this.d;
        byte[] bArr = this.c;
        WalletEngine2 walletEngine2 = this.b;
        switch (b) {
            case 0:
                walletEngine2.lambda$signMessage$14(bArr, hb5Var, str, vmcVar);
                break;
            default:
                walletEngine2.lambda$prepareTonConnectTransfer$5(bArr, hb5Var, str, vmcVar);
                break;
        }
    }
}
