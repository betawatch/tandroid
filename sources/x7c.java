// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class x7c extends jaa {
    public boolean f2;
    public final /* synthetic */ y7c g2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x7c(y7c y7cVar, y7c y7cVar2, Activity activity) {
        super(y7cVar2, activity, false, null, 3, null);
        this.g2 = y7cVar;
        this.f2 = true;
    }

    @Override // jaa
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        y7c y7cVar = this.g2;
        i = ((e) y7cVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(wkc.h(i).f0)) {
            my6 mediaDataController = y7cVar.getMediaDataController();
            i2 = ((e) y7cVar).currentAccount;
            TLRPC.TL_messages_stickerSet o0 = mediaDataController.o0(wkc.h(i2).f0);
            if ((o0 == null ? 0L : o0.set.id) == my6.r0(document)) {
                z = true;
            }
        }
        y7cVar.h0(l, z);
    }

    @Override // jaa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f2) {
            this.f2 = false;
            this.g2.f.r(null);
        }
    }
}
