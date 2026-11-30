// default package

import java.io.Serializable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wn2 implements efc, pg7 {
    public final /* synthetic */ zn2 a;

    @Override // pg7
    public final void a(String str) {
        zn2 zn2Var = this.a;
        zn2Var.getMessagesController().M0(Long.valueOf(-zn2Var.b));
        zn2Var.showDialog(new tn2(zn2Var.getParentActivity(), null, zn2Var.b, new ux1(zn2Var, str, (byte) 9)));
    }

    @Override // efc
    public final void i(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.Z((tac) obj);
    }
}
