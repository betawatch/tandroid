// default package

import java.io.Serializable;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class zm2 implements vjf, fg7 {
    public final /* synthetic */ dn2 a;

    @Override // fg7
    public final void a(String str) {
        dn2 dn2Var = this.a;
        dn2Var.getMessagesController().O0(Long.valueOf(-dn2Var.b));
        dn2Var.showDialog(new wm2(dn2Var.getParentActivity(), null, dn2Var.b, new aw1(dn2Var, str, (byte) 10)));
    }

    @Override // vjf
    public final void l(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        this.a.h0((zef) obj);
    }
}
