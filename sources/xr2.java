// default package

import java.io.Serializable;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xr2 implements ohe, ys7 {
    public final /* synthetic */ bs2 a;

    @Override // ys7
    public final void a(String str) {
        bs2 bs2Var = this.a;
        bs2Var.getMessagesController().O0(Long.valueOf(-bs2Var.b));
        bs2Var.showDialog(new ur2(bs2Var.getParentActivity(), null, bs2Var.b, new pw1(bs2Var, str, (byte) 11)));
    }

    @Override // ohe
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.j0((lce) obj);
    }
}
