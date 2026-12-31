// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class x4f extends q5a {
    public boolean i2;
    public final /* synthetic */ y4f j2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x4f(y4f y4fVar, y4f y4fVar2, Activity activity) {
        super(y4fVar2, activity, false, null, 3, null);
        this.j2 = y4fVar;
        this.i2 = true;
    }

    @Override // q5a
    public final void n(View view, Long l, TLRPC.Document document, nxc nxcVar, Integer num) {
        int i;
        int i2;
        y4f y4fVar = this.j2;
        i = ((e) y4fVar).currentAccount;
        boolean z = false;
        if (!TextUtils.isEmpty(zhf.h(i).i0)) {
            cw6 mediaDataController = y4fVar.getMediaDataController();
            i2 = ((e) y4fVar).currentAccount;
            dpd p0 = mediaDataController.p0(zhf.h(i2).i0);
            if ((p0 == null ? 0L : p0.set.id) == cw6.s0(document)) {
                z = true;
            }
        }
        y4fVar.n0(l, z);
    }

    @Override // q5a, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.i2) {
            this.i2 = false;
            this.j2.f.q(null);
        }
    }
}
