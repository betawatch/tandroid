// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b2b b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ wwa(b2b b2bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = b2bVar;
        this.c = tL_starGiftUnique;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        b2b b2bVar = this.b;
        switch (b) {
            case 0:
                if (b2bVar instanceof zh9) {
                    ((zh9) b2bVar).q(tL_starGiftUnique);
                    break;
                }
                break;
            default:
                if (b2bVar instanceof zh9) {
                    ((zh9) b2bVar).q(tL_starGiftUnique);
                    break;
                }
                break;
        }
    }
}
