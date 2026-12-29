// default package

import org.telegram.ui.ActionBar.e;
import org.telegram.ui.StickersActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wdb extends v4f {
    public final /* synthetic */ StickersActivity b;

    public wdb(StickersActivity stickersActivity) {
        this.b = stickersActivity;
    }

    @Override // v4f
    public final void g(juc jucVar, boolean z) {
        int i;
        StickersActivity stickersActivity = this.b;
        i = ((e) stickersActivity).currentAccount;
        zz6.e0(i).j2(stickersActivity.getParentActivity(), jucVar, 2, this.b, false, false);
    }

    @Override // v4f
    public final void h(juc jucVar) {
        int i;
        StickersActivity stickersActivity = this.b;
        i = ((e) stickersActivity).currentAccount;
        zz6.e0(i).j2(stickersActivity.getParentActivity(), jucVar, 0, this.b, false, false);
    }
}
