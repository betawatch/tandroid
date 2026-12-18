// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class w15 extends d25 {
    public final /* synthetic */ e25 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w15(e25 e25Var) {
        super(e25Var);
        this.y = e25Var;
    }

    @Override // d25
    public final void F(boolean z) {
        e25 e25Var = this.y;
        t7 t7Var = e25Var.K;
        if (t7Var != null) {
            t7Var.setShowSearchProgress(z);
        }
        e25Var.s.e(z, true);
    }

    @Override // gn9
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        rkb rkbVar = this.y.s;
        if (isEmpty) {
            rkbVar.setStickerType(11);
            rkbVar.d.setText(on6.M0(2131745364, null));
        } else {
            rkbVar.setStickerType(1);
            rkbVar.d.setText(on6.a0(null, null, 2131747776, this.f));
        }
    }
}
