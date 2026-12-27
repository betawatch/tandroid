// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class z1e extends pja {
    public boolean i2;
    public final /* synthetic */ a2e j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1e(a2e a2eVar, a2e a2eVar2, Activity activity) {
        super(a2eVar2, activity, false, null, 3, null);
        this.j2 = a2eVar;
        this.i2 = true;
    }

    @Override // pja
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        int i2;
        a2e a2eVar = this.j2;
        i = ((e) a2eVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(mfe.h(i).i0)) {
            q57 mediaDataController = a2eVar.getMediaDataController();
            i2 = ((e) a2eVar).currentAccount;
            TLRPC.TL_messages_stickerSet p0 = mediaDataController.p0(mfe.h(i2).i0);
            if ((p0 == null ? 0L : p0.set.id) == q57.s0(document)) {
                z = true;
            }
        }
        a2eVar.o0(l, z);
    }

    @Override // pja, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.i2) {
            this.i2 = false;
            this.j2.f.q(null);
        }
    }
}
