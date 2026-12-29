// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class w1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z6b b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ w1b(z6b z6bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = z6bVar;
        this.c = tL_starGiftUnique;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        z6b z6bVar = this.b;
        switch (b) {
            case 0:
                if (z6bVar instanceof xm9) {
                    ((xm9) z6bVar).t(tL_starGiftUnique);
                    break;
                }
                break;
            default:
                if (z6bVar instanceof xm9) {
                    ((xm9) z6bVar).t(tL_starGiftUnique);
                    break;
                }
                break;
        }
    }
}
