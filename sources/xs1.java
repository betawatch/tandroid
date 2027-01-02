// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xs1 extends kf8 {
    public final /* synthetic */ n57 a;
    public final /* synthetic */ vp6 b;
    public final /* synthetic */ ys1 c;

    public xs1(ys1 ys1Var, n57 n57Var, vp6 vp6Var) {
        this.c = ys1Var;
        this.a = n57Var;
        this.b = vp6Var;
    }

    @Override // kf8, qf8
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        et1 et1Var = this.c.a;
        n57 n57Var = this.a;
        n57Var.q = true;
        vp6 vp6Var = this.b;
        byte b = 0;
        if (vp6Var.h != null || vp6Var.b) {
            ku1 ku1Var = et1Var.U;
            ws1 ws1Var = new ws1(n57Var, b);
            hm5 parentLayout = ku1Var.getParentLayout();
            int currentAccount = ku1Var.getCurrentAccount();
            jp5 jp5Var = new jp5(0, true, true);
            jp5Var.a = ku1Var;
            jp5Var.s(vp6Var);
            jp5Var.b = new po(currentAccount, ws1Var, parentLayout, jp5Var);
            return;
        }
        ile ileVar = new ile();
        h3c h3cVar = new h3c((byte) 0);
        ileVar.id = h3cVar;
        TLRPC.Photo photo = n57Var.k.action.photo;
        h3cVar.id = photo.id;
        h3cVar.access_hash = photo.access_hash;
        h3cVar.file_reference = photo.file_reference;
        et1Var.U.getConnectionsManager().sendRequest(ileVar, new ym(this, n57Var, (byte) 17));
    }

    @Override // kf8, qf8
    public final rf8 M(n57 n57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        return this.c.a.U.pb.M(this.a, fileLocation, i, z, false);
    }
}
