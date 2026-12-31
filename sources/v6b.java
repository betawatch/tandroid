// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class v6b extends bdf {
    public final /* synthetic */ StickersActivity b;

    public v6b(StickersActivity stickersActivity) {
        this.b = stickersActivity;
    }

    @Override // bdf
    public final void g(szc szcVar, boolean z) {
        int i;
        StickersActivity stickersActivity = this.b;
        i = ((e) stickersActivity).currentAccount;
        cw6.e0(i).j2(stickersActivity.getParentActivity(), szcVar, 2, this.b, false, false);
    }

    @Override // bdf
    public final void h(szc szcVar) {
        int i;
        StickersActivity stickersActivity = this.b;
        i = ((e) stickersActivity).currentAccount;
        cw6.e0(i).j2(stickersActivity.getParentActivity(), szcVar, 0, this.b, false, false);
    }
}
