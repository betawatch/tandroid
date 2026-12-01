// default package

import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vwa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a2b b;
    public final /* synthetic */ TL_stars.TL_starGiftUnique c;

    public /* synthetic */ vwa(a2b a2bVar, TL_stars.TL_starGiftUnique tL_starGiftUnique, byte b) {
        this.a = b;
        this.b = a2bVar;
        this.c = tL_starGiftUnique;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TL_stars.TL_starGiftUnique tL_starGiftUnique = this.c;
        a2b a2bVar = this.b;
        switch (b) {
            case 0:
                if (a2bVar instanceof zh9) {
                    ((zh9) a2bVar).q(tL_starGiftUnique);
                    break;
                }
                break;
            default:
                if (a2bVar instanceof zh9) {
                    ((zh9) a2bVar).q(tL_starGiftUnique);
                    break;
                }
                break;
        }
    }
}
