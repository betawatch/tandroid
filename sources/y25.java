// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class y25 extends f35 {
    public final /* synthetic */ g35 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y25(g35 g35Var) {
        super(g35Var);
        this.y = g35Var;
    }

    @Override // f35
    public final void F(boolean z) {
        g35 g35Var = this.y;
        t7 t7Var = g35Var.K;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
        g35Var.s.e(z, true);
    }

    @Override // zn9
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        plb plbVar = this.y.s;
        if (isEmpty) {
            plbVar.setStickerType(11);
            plbVar.d.setText(uo6.M0(2131745322, null));
        } else {
            plbVar.setStickerType(1);
            plbVar.d.setText(uo6.a0(null, null, 2131747735, this.f));
        }
    }
}
