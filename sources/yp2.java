// default package

import java.io.Serializable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class yp2 implements vmc, xl7 {
    public final /* synthetic */ bq2 a;

    @Override // xl7
    public final void a(String str) {
        bq2 bq2Var = this.a;
        bq2Var.getMessagesController().M0(Long.valueOf(-bq2Var.b));
        bq2Var.showDialog(new vp2(bq2Var.getParentActivity(), null, bq2Var.b, new ux1(bq2Var, str, (byte) 10)));
    }

    @Override // vmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.c0((gic) obj);
    }
}
