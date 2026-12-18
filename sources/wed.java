// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wed implements yvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ffd b;

    public /* synthetic */ wed(ffd ffdVar, byte b) {
        this.a = b;
        this.b = ffdVar;
    }

    @Override // yvc
    public final void a(Object obj) {
        byte b = this.a;
        ffd ffdVar = this.b;
        switch (b) {
            case 0:
                ffdVar.y0((String) obj);
                break;
            case 1:
                ffdVar.u0 = (TL_wallet.walletTransaction) obj;
                break;
            case 2:
                ffdVar.u0 = (TL_wallet.walletTransaction) obj;
                break;
            default:
                ffdVar.u0 = (TL_wallet.walletTransaction) obj;
                break;
        }
    }
}
