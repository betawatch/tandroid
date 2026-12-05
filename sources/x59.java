// default package

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class x59 implements nt7 {
    public final int a;
    public final TLRPC.Document b;
    public final int c;
    public final d75 d;
    public boolean e;
    public boolean f;
    public boolean h;

    public x59(int i, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, int i2, d75 d75Var) {
        this.a = i;
        this.b = document;
        this.c = i2;
        this.d = d75Var;
        rt7.f(i).a(this, rt7.a2);
        ze4.H(i);
        if (!ze4.L(document, null, true, true).exists()) {
            ze4.H(i).Z(document, tL_starGiftUnique, 3, 1);
        }
        a();
    }

    public final void a() {
        if (this.e || this.f) {
            return;
        }
        ze4.H(this.a);
        if (ze4.L(this.b, null, true, true).exists()) {
            this.f = true;
            rt7.f(this.a).n(this, rt7.a2);
            ze4.H(this.a);
            Utilities.e.b(new qy8(this, ze4.L(this.b, null, true, true), (byte) 7));
        }
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == rt7.a2) {
            a();
        }
    }
}
