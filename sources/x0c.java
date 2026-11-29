// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class x0c extends g4a {
    public boolean f2;
    public final /* synthetic */ y0c g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0c(y0c y0cVar, y0c y0cVar2, Activity activity) {
        super(y0cVar2, activity, false, null, 3, null);
        this.g2 = y0cVar;
        this.f2 = true;
    }

    @Override // g4a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        y0c y0cVar = this.g2;
        i = ((e) y0cVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(aec.h(i).f0)) {
            iu6 mediaDataController = y0cVar.getMediaDataController();
            i2 = ((e) y0cVar).currentAccount;
            TLRPC.TL_messages_stickerSet o0 = mediaDataController.o0(aec.h(i2).f0);
            if ((o0 == null ? 0L : o0.set.id) == iu6.r0(document)) {
                z = true;
            }
        }
        y0cVar.g0(l, z);
    }

    @Override // g4a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.f.r(null);
        }
    }
}
