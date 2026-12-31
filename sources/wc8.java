// default package

import android.view.KeyEvent;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wc8 implements qw4, m8, qk {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ad8 b;

    public /* synthetic */ wc8(ad8 ad8Var, byte b) {
        this.a = b;
        this.b = ad8Var;
    }

    @Override // qk
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        ad8 ad8Var = this.b;
        switch (b) {
            case 3:
                ad8Var.f0(ad8Var.b, ad8Var.c, z, i);
                ad8Var.finishFragment();
                break;
            default:
                ad8Var.f0(ad8Var.b, ad8Var.c, z, i);
                ad8Var.finishFragment();
                break;
        }
    }

    @Override // qw4
    public final boolean d(ds6 ds6Var) {
        byte b = this.a;
        ad8 ad8Var = this.b;
        switch (b) {
        }
        return ad8Var.b.containsValue(ds6Var);
    }

    @Override // m8
    public final void n(KeyEvent keyEvent) {
        ad8 ad8Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (ad8Var = this.b).O) != null && o8Var.isShowing()) {
            ad8Var.O.d(true);
        }
    }
}
