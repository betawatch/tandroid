// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xi8 extends FrameLayout {
    public long a;
    public TL_stars.starGiftAttributeBackdrop b;
    public TL_stars.starGiftAttributePattern c;
    public final FrameLayout d;
    public final l75 e;
    public final xf0 f;
    public final p75 h;
    public TLRPC.Document n;

    public xi8(f6c f6cVar, Context context, boolean z) {
        super(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        l75 l75Var = new l75(f6cVar, frameLayout, false);
        this.e = l75Var;
        frameLayout.setBackground(l75Var);
        addView(frameLayout, zdf.e(-1, -1, v18.D1));
        nkf.b(frameLayout, 0.025f, 1.25f);
        xf0 xf0Var = new xf0(context);
        this.f = xf0Var;
        frameLayout.addView(xf0Var, zdf.d(80, 80.0f, 17, 0.0f, 12.0f, 0.0f, 12.0f));
        if (!z) {
            this.h = null;
            return;
        }
        p75 p75Var = new p75(context);
        this.h = p75Var;
        addView(p75Var, zdf.d(-2, -2.0f, 53, 0.0f, 2.0f, 1.0f, 0.0f));
    }

    public final void a(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i2;
        int i3;
        this.a = tL_starGiftUnique.id;
        if (i % 3 == 1) {
            i3 = cm.M(4.0f);
            i2 = cm.M(4.0f);
        } else {
            i2 = 0;
            i3 = 0;
        }
        setPadding(i3, 0, i2, 0);
        c(tL_starGiftUnique.getDocument(), tL_starGiftUnique);
        this.b = (TL_stars.starGiftAttributeBackdrop) afb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
        this.c = (TL_stars.starGiftAttributePattern) afb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = this.b;
        l75 l75Var = this.e;
        l75Var.e(stargiftattributebackdrop);
        l75Var.f(this.c);
    }

    public final void b(boolean z, boolean z2) {
        this.e.g(z, z2);
        float f = z ? 0.9f : 1.0f;
        xf0 xf0Var = this.f;
        if (z2) {
            xf0Var.animate().scaleX(f).scaleY(f).start();
            return;
        }
        xf0Var.animate().cancel();
        xf0Var.setScaleX(f);
        xf0Var.setScaleY(f);
    }

    public final void c(TLRPC.Document document, TL_stars.StarGift starGift) {
        xf0 xf0Var = this.f;
        if (document == null) {
            xf0Var.c();
            this.n = null;
        } else {
            if (this.n == document) {
                return;
            }
            this.n = document;
            TLRPC.PhotoSize x = kj4.x(document.thumbs, cm.M(100.0f), false, null, false);
            xf0Var.k(qy5.b(document), "100_100", qy5.c(x, document), "100_100", av3.f(document, j6c.U6, 0.3f, null), starGift);
        }
    }

    public long getGiftId() {
        return this.a;
    }
}
