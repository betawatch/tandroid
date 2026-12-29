// default package

import android.text.TextUtils;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class vy4 extends cz4 {
    public final /* synthetic */ dz4 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vy4(dz4 dz4Var) {
        super(dz4Var);
        this.y = dz4Var;
    }

    @Override // cz4
    public final void F(boolean z) {
        dz4 dz4Var = this.y;
        r7 r7Var = dz4Var.K;
        if (r7Var != null) {
            r7Var.setShowSearchProgress(z);
        }
        dz4Var.s.e(z, true);
    }

    @Override // gh9
    public final void f() {
        super.f();
        boolean isEmpty = TextUtils.isEmpty(this.f);
        scb scbVar = this.y.s;
        if (isEmpty) {
            scbVar.setStickerType(11);
            scbVar.d.setText(fj6.M0(2131745289, null));
        } else {
            scbVar.setStickerType(1);
            scbVar.d.setText(fj6.a0(null, null, 2131747702, this.f));
        }
    }
}
