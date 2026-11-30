// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vn8 extends k99 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ wn8 d;

    public vn8(wn8 wn8Var, Context context) {
        this.d = wn8Var;
        this.c = context;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        return !((yn8) this.d.n.d.get(na9Var.b())).a.current;
    }

    @Override // r99
    public final int b() {
        return this.d.n.d.size();
    }

    @Override // r99
    public final void t(na9 na9Var, int i) {
        jo8 jo8Var = (jo8) na9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        jo8Var.a((yn8) premiumPreviewFragment.d.get(i), i != b() - 1);
        jo8Var.c(premiumPreviewFragment.e == i, false);
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        un8 un8Var = new un8(this, this.c);
        un8Var.setCirclePaintProvider(new ka8((Object) this, (Object) un8Var, (byte) 8));
        return new v89(un8Var);
    }
}
