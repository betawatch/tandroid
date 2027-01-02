// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wd0 implements dt2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wd0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // dt2
    public final void accept(Object obj) {
        boolean z;
        byte b = this.a;
        byte b2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                xd0 xd0Var = (xd0) obj3;
                td0 td0Var = (td0) obj2;
                yd0[] yd0VarArr = td0Var.i;
                sd0 sd0Var = td0Var.j;
                if (!xd0Var.I) {
                    if (!(obj instanceof x8d)) {
                        if (obj instanceof nlb) {
                            xd0Var.a(td0.a((jlb) sd0Var.c, (nlb) obj, yd0VarArr));
                            break;
                        }
                    } else {
                        xd0Var.a(td0.c((w8d) sd0Var.c, (x8d) obj, yd0VarArr));
                        break;
                    }
                }
                break;
            case 1:
                xjf xjfVar = (xjf) obj2;
                if (((yj0) obj3).a == 0) {
                    pm.h3(new xo0(xjfVar, b2));
                    break;
                }
                break;
            case 2:
                hp0 hp0Var = (hp0) obj2;
                if (((yj0) obj3).a == 0) {
                    pm.h3(new lz(hp0Var, (byte) 19));
                    break;
                }
                break;
            case 3:
                ((j8b) obj3).p0((r98) obj2, (Integer) obj);
                break;
            case 4:
                rw4 rw4Var = (rw4) obj2;
                int i = ((yj0) obj3).a;
                z = i == 0;
                pm.h3(new pq6((Object) rw4Var, z, (Object) (z ? null : vj0.i(i)), (byte) 28));
                break;
            default:
                de2 de2Var = (de2) obj2;
                int i2 = ((yj0) obj3).a;
                z = i2 == 0;
                pm.h3(new pq6((Object) de2Var, z, (Object) (z ? null : vj0.i(i2)), (byte) 29));
                break;
        }
    }
}
