// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class yse extends v9a {
    public boolean i2;
    public final /* synthetic */ zse j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yse(zse zseVar, zse zseVar2, Activity activity) {
        super(zseVar2, activity, false, null, 3, null);
        this.j2 = zseVar;
        this.i2 = true;
    }

    @Override // v9a
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        zse zseVar = this.j2;
        i = ((e) zseVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(b6f.h(i).i0)) {
            sy6 mediaDataController = zseVar.getMediaDataController();
            i2 = ((e) zseVar).currentAccount;
            TLRPC.TL_messages_stickerSet p0 = mediaDataController.p0(b6f.h(i2).i0);
            if ((p0 == null ? 0L : p0.set.id) == sy6.s0(document)) {
                z = true;
            }
        }
        zseVar.o0(l, z);
    }

    @Override // v9a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.i2) {
            this.i2 = false;
            this.j2.f.q(null);
        }
    }
}
