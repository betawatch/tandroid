// default package

import java.io.Serializable;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class vn2 implements wjf, ui7 {
    public final /* synthetic */ zn2 a;

    @Override // ui7
    public final void a(String str) {
        zn2 zn2Var = this.a;
        zn2Var.getMessagesController().O0(Long.valueOf(-zn2Var.b));
        zn2Var.showDialog(new sn2(zn2Var.getParentActivity(), null, zn2Var.b, new mw1(zn2Var, str, (byte) 10)));
    }

    @Override // wjf
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.i0((aff) obj);
    }
}
