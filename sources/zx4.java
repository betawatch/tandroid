// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class zx4 extends gy4 {
    public final /* synthetic */ hy4 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zx4(hy4 hy4Var) {
        super(hy4Var);
        this.y = hy4Var;
    }

    @Override // gy4
    public final void F(boolean z) {
        hy4 hy4Var = this.y;
        t7 t7Var = hy4Var.H;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
        hy4Var.s.e(z, true);
    }

    @Override // gi9
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        teb tebVar = this.y.s;
        if (isEmpty) {
            tebVar.setStickerType(11);
            tebVar.d.setText(wi6.M0(2131745350, null));
        } else {
            tebVar.setStickerType(1);
            tebVar.d.setText(wi6.a0(null, null, 2131747763, this.f));
        }
    }
}
