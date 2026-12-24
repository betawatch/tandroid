// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vic extends xja {
    public boolean i2;
    public final /* synthetic */ wic j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vic(wic wicVar, wic wicVar2, Activity activity) {
        super(wicVar2, activity, false, null, 3, null);
        this.j2 = wicVar;
        this.i2 = true;
    }

    @Override // xja
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        wic wicVar = this.j2;
        i = ((e) wicVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(hwc.h(i).i0)) {
            x57 mediaDataController = wicVar.getMediaDataController();
            i2 = ((e) wicVar).currentAccount;
            TLRPC.TL_messages_stickerSet p0 = mediaDataController.p0(hwc.h(i2).i0);
            if ((p0 == null ? 0L : p0.set.id) == x57.s0(document)) {
                z = true;
            }
        }
        wicVar.n0(l, z);
    }

    @Override // xja, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.i2) {
            this.i2 = false;
            this.j2.f.q(null);
        }
    }
}
