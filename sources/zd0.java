// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zd0 extends pia {
    public boolean i2;
    public final /* synthetic */ ge0 j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zd0(ge0 ge0Var, ge0 ge0Var2, Activity activity, int i) {
        super(ge0Var2, activity, false, null, 4, true, null, 16, i);
        this.j2 = ge0Var;
        this.i2 = true;
    }

    @Override // pia
    public final void n(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        TLRPC.TL_emojiList tL_emojiList;
        boolean z;
        int i2;
        boolean z2 = this.V;
        ge0 ge0Var = this.j2;
        if (z2) {
            i2 = ((e) ge0Var).currentAccount;
            tL_emojiList = c57.e0(i2).P1;
        } else {
            i = ((e) ge0Var).currentAccount;
            tL_emojiList = c57.e0(i).Q1;
        }
        if (tL_emojiList != null) {
            z = tL_emojiList.document_id.contains(Long.valueOf(document != null ? document.id : l != null ? l.longValue() : 0L));
        } else {
            z = false;
        }
        ge0Var.w0(z, l != null ? l.longValue() : 0L, document);
    }

    @Override // pia, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.i2) {
            this.i2 = false;
            this.j2.b.q(null);
        }
    }
}
