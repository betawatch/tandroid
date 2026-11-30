// default package

import android.app.Activity;
import android.view.View;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class y79 extends f5a {
    public final /* synthetic */ a89 f2;
    public final /* synthetic */ v4a[] g2;
    public final /* synthetic */ b89 h2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y79(b89 b89Var, b89 b89Var2, Activity activity, Integer num, a89 a89Var, v4a[] v4aVarArr) {
        super(b89Var2, activity, false, num, 2, null);
        this.h2 = b89Var;
        this.f2 = a89Var;
        this.g2 = v4aVarArr;
    }

    @Override // f5a
    public final void o(View view, Long l, TLRPC.Document document, TL_stars.TL_starGiftUnique tL_starGiftUnique, Integer num) {
        int i;
        if (l != null) {
            b89 b89Var = this.h2;
            i = ((e) b89Var).currentAccount;
            qu6.d0(i).d2("animated_" + l);
            this.f2.a(true);
            v4a v4aVar = this.g2[0];
            if (v4aVar != null) {
                b89Var.n = null;
                v4aVar.dismiss();
            }
        }
    }

    @Override // f5a
    public final void q(o4a o4aVar, k89 k89Var) {
        int i;
        b89 b89Var = this.h2;
        i = ((e) b89Var).currentAccount;
        qu6.d0(i).d2(k89Var.f);
        this.f2.a(true);
        v4a v4aVar = this.g2[0];
        if (v4aVar != null) {
            b89Var.n = null;
            v4aVar.dismiss();
        }
    }
}
