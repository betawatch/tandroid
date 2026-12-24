// default package

import java.util.concurrent.atomic.AtomicBoolean;
import org.telegram.ui.Wallet.WalletEngine2;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xfd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ AtomicBoolean b;
    public final /* synthetic */ dyc c;

    public /* synthetic */ xfd(AtomicBoolean atomicBoolean, dyc dycVar, byte b) {
        this.a = b;
        this.b = atomicBoolean;
        this.c = dycVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        dyc dycVar = this.c;
        AtomicBoolean atomicBoolean = this.b;
        switch (b) {
            case 0:
                WalletEngine2.lambda$emulateSend$20(atomicBoolean, dycVar);
                break;
            case 1:
                WalletEngine2.lambda$emulateSendNFT$24(atomicBoolean, dycVar);
                break;
            default:
                WalletEngine2.lambda$emulateSendNFT$25(atomicBoolean, dycVar);
                break;
        }
    }
}
