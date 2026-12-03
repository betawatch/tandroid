// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class wq8 extends kc9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ xq8 d;

    public wq8(xq8 xq8Var, Context context) {
        this.d = xq8Var;
        this.c = context;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        return !((zq8) this.d.n.d.get(od9Var.b())).a.current;
    }

    @Override // rc9
    public final int b() {
        return this.d.n.d.size();
    }

    @Override // rc9
    public final void t(od9 od9Var, int i) {
        kr8 kr8Var = (kr8) od9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        kr8Var.a((zq8) premiumPreviewFragment.d.get(i), i != b() - 1);
        kr8Var.c(premiumPreviewFragment.e == i, false);
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        vq8 vq8Var = new vq8(this, this.c);
        vq8Var.setCirclePaintProvider(new ld8((Object) this, (Object) vq8Var, (byte) 8));
        return new vb9(vq8Var);
    }
}
