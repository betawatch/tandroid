// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class y0b implements re {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c3b b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ y0b(c3b c3bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = c3bVar;
        this.c = tL_starGiftUnique;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        c3b c3bVar = this.b;
        switch (b) {
            case 0:
                d21 h = zeVar.h(-1, true, true);
                h.d();
                f7e f7eVar = new f7e();
                f7eVar.stargift = c3bVar.t1();
                f7eVar.resell_amount = TL_stars.StarsAmount.ofStars(0L);
                ConnectionsManager.getInstance(c3bVar.a).sendRequest(f7eVar, new zv8(c3bVar, h, tL_starGiftUnique, (byte) 16));
                break;
            default:
                e21.w(c3bVar.getContext(), "https://fragment.com/gift/" + tL_starGiftUnique.slug, false);
                break;
        }
    }
}
