// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class zw4 extends gx4 {
    public final /* synthetic */ hx4 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zw4(hx4 hx4Var) {
        super(hx4Var);
        this.y = hx4Var;
    }

    @Override // gx4
    public final void F(boolean z) {
        hx4 hx4Var = this.y;
        t7 t7Var = hx4Var.H;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
        hx4Var.s.e(z, true);
    }

    @Override // ie9
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        pab pabVar = this.y.s;
        if (isEmpty) {
            pabVar.setStickerType(11);
            pabVar.d.setText(fg6.M0(2131745433, null));
        } else {
            pabVar.setStickerType(1);
            pabVar.d.setText(fg6.a0(null, null, 2131747845, this.f));
        }
    }
}
