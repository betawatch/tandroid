// default package

import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class vb2 extends LinearLayout implements as7 {
    public bf0 a;
    public af6 b;
    public int c;

    public final void a() {
        bf0 bf0Var = this.a;
        int i = this.c;
        TLRPC.TL_messages_stickerSet q0 = iw6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = iw6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 3) {
            bf0Var.o(er5.b(tL_messages_stickerSet.documents.get(2)), "104_104", "tgs", this.b, tL_messages_stickerSet);
        } else {
            iw6.d0(i).e1("tg_placeholders_android", false, tL_messages_stickerSet == null);
            bf0Var.setImageDrawable(this.b);
        }
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == es7.y0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        es7.f(this.c).b(this, es7.y0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.c).n(this, es7.y0);
    }
}
