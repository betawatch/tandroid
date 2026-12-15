// default package

import java.io.Serializable;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yp2 implements omc, ul7 {
    public final /* synthetic */ bq2 a;

    @Override // ul7
    public final void a(String str) {
        bq2 bq2Var = this.a;
        bq2Var.getMessagesController().M0(Long.valueOf(-bq2Var.b));
        bq2Var.showDialog(new vp2(bq2Var.getParentActivity(), null, bq2Var.b, new tx1(bq2Var, str, (byte) 10)));
    }

    @Override // omc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.c0((zhc) obj);
    }
}
