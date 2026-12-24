// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class xac extends jca {
    public boolean f2;
    public final /* synthetic */ yac g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xac(yac yacVar, yac yacVar2, Activity activity) {
        super(yacVar2, activity, false, null, 3, null);
        this.g2 = yacVar;
        this.f2 = true;
    }

    @Override // jca
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        yac yacVar = this.g2;
        i = ((e) yacVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(znc.h(i).f0)) {
            uz6 mediaDataController = yacVar.getMediaDataController();
            i2 = ((e) yacVar).currentAccount;
            TLRPC.TL_messages_stickerSet p0 = mediaDataController.p0(znc.h(i2).f0);
            if ((p0 == null ? 0L : p0.set.id) == uz6.s0(document)) {
                z = true;
            }
        }
        yacVar.g0(l, z);
    }

    @Override // jca, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.f.q(null);
        }
    }
}
