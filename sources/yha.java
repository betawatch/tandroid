// default package

import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class yha {
    public final /* synthetic */ byte a;
    public final List b;
    public final vmc[] c;
    public final y35 d;

    public yha(List list, byte b) {
        this.a = b;
        switch (b) {
            case 1:
                this.b = list;
                this.c = new vmc[list.size()];
                y35 y35Var = new y35(new jzb((Object) this, (byte) 18));
                this.d = y35Var;
                y35Var.o(3);
                break;
            default:
                this.b = list;
                this.c = new vmc[list.size()];
                this.d = new y35(new jk9((Object) this, (byte) 29));
                break;
        }
    }

    public final void a(long j, ye8 ye8Var) {
        if (ye8Var.a() >= 9) {
            int m = ye8Var.m();
            int m2 = ye8Var.m();
            int A = ye8Var.A();
            if (m == 434 && m2 == 1195456820 && A == 3) {
                this.d.a(j, ye8Var);
            }
        }
    }

    public final void b(vf4 vf4Var, rrc rrcVar) {
        byte b = this.a;
        List list = this.b;
        vmc[] vmcVarArr = this.c;
        switch (b) {
            case 0:
                for (int i = 0; i < vmcVarArr.length; i++) {
                    rrcVar.a();
                    rrcVar.b();
                    vmc n1 = vf4Var.n1(rrcVar.d, 3);
                    ix4 ix4Var = (ix4) list.get(i);
                    String str = ix4Var.t;
                    alf.h("application/cea-608".equals(str) || "application/cea-708".equals(str), "Invalid closed caption MIME type provided: %s", str);
                    String str2 = ix4Var.a;
                    if (str2 == null) {
                        rrcVar.b();
                        str2 = rrcVar.e;
                    }
                    hx4 hx4Var = new hx4();
                    hx4Var.a = str2;
                    hx4Var.r = zt7.n("video/mp2t");
                    hx4Var.s = zt7.n(str);
                    hx4Var.e = ix4Var.e;
                    hx4Var.d = ix4Var.d;
                    hx4Var.S = ix4Var.T;
                    hx4Var.v = ix4Var.w;
                    xyb.t(hx4Var, n1);
                    vmcVarArr[i] = n1;
                }
                break;
            default:
                for (int i2 = 0; i2 < vmcVarArr.length; i2++) {
                    rrcVar.a();
                    rrcVar.b();
                    vmc n12 = vf4Var.n1(rrcVar.d, 3);
                    ix4 ix4Var2 = (ix4) list.get(i2);
                    String str3 = ix4Var2.t;
                    alf.h("application/cea-608".equals(str3) || "application/cea-708".equals(str3), "Invalid closed caption MIME type provided: %s", str3);
                    hx4 hx4Var2 = new hx4();
                    rrcVar.b();
                    hx4Var2.a = rrcVar.e;
                    hx4Var2.r = zt7.n("video/mp2t");
                    hx4Var2.s = zt7.n(str3);
                    hx4Var2.e = ix4Var2.e;
                    hx4Var2.d = ix4Var2.d;
                    hx4Var2.S = ix4Var2.T;
                    hx4Var2.v = ix4Var2.w;
                    xyb.t(hx4Var2, n12);
                    vmcVarArr[i2] = n12;
                }
                break;
        }
    }
}
