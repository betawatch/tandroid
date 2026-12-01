// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class w39 implements kr7 {
    public final int a;
    public final TLRPC.Document b;
    public final int c;
    public final z55 d;
    public boolean e;
    public boolean f;
    public boolean h;

    public w39(int i, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, int i2, z55 z55Var) {
        this.a = i;
        this.b = document;
        this.c = i2;
        this.d = z55Var;
        or7.f(i).a(this, or7.Y1);
        ud4.H(i);
        if (!ud4.L(document, null, true, true).exists()) {
            ud4.H(i).Z(document, tL_starGiftUnique, 3, 1);
        }
        a();
    }

    public final void a() {
        if (this.e || this.f) {
            return;
        }
        ud4.H(this.a);
        if (ud4.L(this.b, null, true, true).exists()) {
            this.f = true;
            or7.f(this.a).n(this, or7.Y1);
            ud4.H(this.a);
            Utilities.e.c(new yr8(this, ud4.L(this.b, null, true, true), (byte) 27));
        }
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == or7.Y1) {
            a();
        }
    }
}
