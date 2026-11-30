// default package

import java.io.Serializable;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xn2 implements lgc, sh7 {
    public final /* synthetic */ ao2 a;

    @Override // sh7
    public final void a(String str) {
        ao2 ao2Var = this.a;
        ao2Var.getMessagesController().M0(Long.valueOf(-ao2Var.b));
        ao2Var.showDialog(new un2(ao2Var.getParentActivity(), null, ao2Var.b, new ux1(ao2Var, str, (byte) 9)));
    }

    @Override // lgc
    public final void f(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.a0((acc) obj);
    }
}
