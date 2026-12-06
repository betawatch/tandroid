// default package

import android.widget.LinearLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zb2 extends LinearLayout implements ut7 {
    public gf0 a;
    public pf6 b;
    public int c;

    public final void a() {
        gf0 gf0Var = this.a;
        int i = this.c;
        TLRPC.TL_messages_stickerSet q0 = yw6.d0(i).q0("tg_placeholders_android");
        if (q0 == null) {
            q0 = yw6.d0(i).o0("tg_placeholders_android");
        }
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = q0;
        if (tL_messages_stickerSet != null && tL_messages_stickerSet.documents.size() >= 3) {
            gf0Var.o(sr5.b(tL_messages_stickerSet.documents.get(2)), "104_104", "tgs", this.b, tL_messages_stickerSet);
        } else {
            yw6.d0(i).e1("tg_placeholders_android", false, tL_messages_stickerSet == null);
            gf0Var.setImageDrawable(this.b);
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == yt7.A0 && "tg_placeholders_android".equals((String) objArr[0])) {
            a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
        yt7.f(this.c).b(this, yt7.A0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yt7.f(this.c).n(this, yt7.A0);
    }
}
