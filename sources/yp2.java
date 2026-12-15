// default package

import java.io.Serializable;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yp2 implements xmc, yl7 {
    public final /* synthetic */ bq2 a;

    @Override // yl7
    public final void a(String str) {
        bq2 bq2Var = this.a;
        bq2Var.getMessagesController().M0(Long.valueOf(-bq2Var.b));
        bq2Var.showDialog(new vp2(bq2Var.getParentActivity(), null, bq2Var.b, new ux1(bq2Var, str, (byte) 10)));
    }

    @Override // xmc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.c0((iic) obj);
    }
}
