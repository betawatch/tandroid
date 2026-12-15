// default package

import java.io.Serializable;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yp2 implements anc, am7 {
    public final /* synthetic */ bq2 a;

    @Override // am7
    public final void a(String str) {
        bq2 bq2Var = this.a;
        bq2Var.getMessagesController().M0(Long.valueOf(-bq2Var.b));
        bq2Var.showDialog(new vp2(bq2Var.getParentActivity(), null, bq2Var.b, new ux1(bq2Var, str, (byte) 10)));
    }

    @Override // anc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.c0((kic) obj);
    }
}
