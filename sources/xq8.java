// default package

import android.content.Context;
import android.view.ViewGroup;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class xq8 extends lc9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ yq8 d;

    public xq8(yq8 yq8Var, Context context) {
        this.d = yq8Var;
        this.c = context;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        return !((ar8) this.d.n.d.get(pd9Var.b())).a.current;
    }

    @Override // sc9
    public final int b() {
        return this.d.n.d.size();
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        lr8 lr8Var = (lr8) pd9Var.a;
        PremiumPreviewFragment premiumPreviewFragment = this.d.n;
        lr8Var.a((ar8) premiumPreviewFragment.d.get(i), i != b() - 1);
        lr8Var.c(premiumPreviewFragment.e == i, false);
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        wq8 wq8Var = new wq8(this, this.c);
        wq8Var.setCirclePaintProvider(new md8((Object) this, (Object) wq8Var, (byte) 8));
        return new wb9(wq8Var);
    }
}
