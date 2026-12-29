// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vs0 extends at0 {
    public final /* synthetic */ bt0 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vs0(bt0 bt0Var, Context context) {
        super(bt0Var, context);
        this.s = bt0Var;
    }

    @Override // at0, gh9
    public final void f() {
        super.f();
        scb scbVar = this.s.s;
        if (scbVar != null) {
            jfb jfbVar = this.e;
            scbVar.e(jfbVar != null && jfbVar.C, true);
        }
    }
}
