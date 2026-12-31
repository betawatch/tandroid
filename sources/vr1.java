// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class vr1 extends fe2 {
    public final /* synthetic */ wu1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vr1(wu1 wu1Var, Context context) {
        super(context);
        this.f = wu1Var;
    }

    @Override // fe2
    public final void a(boolean z) {
        wu1 wu1Var = this.f;
        wu1Var.M5();
        wu1Var.K5();
        wu1Var.N5();
        wu1Var.O5();
        ms1 ms1Var = wu1Var.fc;
        if (ms1Var != null) {
            ms1Var.setTranslationY(wu1Var.ca + getCurrentHeight());
        }
        if (!z) {
            wu1Var.W7();
        } else {
            wu1Var.ma = true;
            wu1Var.jd();
        }
    }
}
