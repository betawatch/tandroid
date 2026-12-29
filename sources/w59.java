// default package

import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class w59 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ e b;
    public final /* synthetic */ TL_wallet.card c;

    public /* synthetic */ w59(e eVar, TL_wallet.card cardVar, byte b) {
        this.a = b;
        this.b = eVar;
        this.c = cardVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_wallet.card cardVar = this.c;
        e eVar = this.b;
        switch (b) {
            case 0:
                eVar.presentFragment(new gvf(eVar.getCurrentAccount(), cardVar.address));
                break;
            default:
                eVar.presentFragment(new gvf(eVar.getCurrentAccount(), cardVar.address));
                break;
        }
    }
}
