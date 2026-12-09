// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vs1 extends sf2 {
    public final /* synthetic */ kw1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vs1(kw1 kw1Var, Context context) {
        super(context);
        this.f = kw1Var;
    }

    @Override // sf2
    public final void a(boolean z) {
        kw1 kw1Var = this.f;
        kw1Var.F5();
        kw1Var.D5();
        kw1Var.G5();
        kw1Var.H5();
        qt1 qt1Var = kw1Var.Vb;
        if (qt1Var != null) {
            qt1Var.setTranslationY(kw1Var.V9 + getCurrentHeight());
        }
        if (!z) {
            kw1Var.N7();
        } else {
            kw1Var.ca = true;
            kw1Var.Sc();
        }
    }
}
