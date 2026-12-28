// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vs0 extends at0 {
    public final /* synthetic */ bt0 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vs0(bt0 bt0Var, Context context) {
        super(bt0Var, context);
        this.s = bt0Var;
    }

    @Override // at0, of9
    public final void f() {
        super.f();
        zab zabVar = this.s.s;
        if (zabVar != null) {
            qdb qdbVar = this.e;
            zabVar.e(qdbVar != null && qdbVar.C, true);
        }
    }
}
