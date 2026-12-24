// default package

import java.io.Serializable;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wp2 implements aqc, cn7 {
    public final /* synthetic */ zp2 a;

    @Override // cn7
    public final void a(String str) {
        zp2 zp2Var = this.a;
        zp2Var.getMessagesController().M0(Long.valueOf(-zp2Var.b));
        zp2Var.showDialog(new tp2(zp2Var.getParentActivity(), null, zp2Var.b, new nx1(zp2Var, str, (byte) 10)));
    }

    @Override // aqc
    public final void j(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.b0((ykc) obj);
    }
}
