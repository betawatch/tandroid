// default package

import java.io.Serializable;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wr2 implements cge, ks7 {
    public final /* synthetic */ as2 a;

    @Override // ks7
    public final void a(String str) {
        as2 as2Var = this.a;
        as2Var.getMessagesController().O0(Long.valueOf(-as2Var.b));
        as2Var.showDialog(new tr2(as2Var.getParentActivity(), null, as2Var.b, new ow1(as2Var, str, (byte) 11)));
    }

    @Override // cge
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.j0((zae) obj);
    }
}
