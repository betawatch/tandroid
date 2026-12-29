// default package

import org.telegram.tgnet.tl.TL_wallet;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class xuf implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gvf b;

    public /* synthetic */ xuf(gvf gvfVar, byte b) {
        this.a = b;
        this.b = gvfVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        gvf gvfVar = this.b;
        switch (b) {
            case 0:
                gvfVar.z0((String) obj);
                break;
            case 1:
                gvfVar.u0 = (TL_wallet.walletTransaction) obj;
                break;
            case 2:
                gvfVar.u0 = (TL_wallet.walletTransaction) obj;
                break;
            default:
                gvfVar.u0 = (TL_wallet.walletTransaction) obj;
                break;
        }
    }
}
