// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xd0 implements au2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xd0(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // au2
    public final void accept(Object obj) {
        boolean z;
        byte b = this.a;
        byte b2 = 0;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                yd0 yd0Var = (yd0) obj3;
                ud0 ud0Var = (ud0) obj2;
                zd0[] zd0VarArr = ud0Var.i;
                td0 td0Var = ud0Var.j;
                if (!yd0Var.I) {
                    if (!(obj instanceof t8d)) {
                        if (obj instanceof lqb) {
                            yd0Var.a(ud0.a((iqb) td0Var.c, (lqb) obj, zd0VarArr));
                            break;
                        }
                    } else {
                        yd0Var.a(ud0.c((s8d) td0Var.c, (t8d) obj, zd0VarArr));
                        break;
                    }
                }
                break;
            case 1:
                yjf yjfVar = (yjf) obj2;
                if (((zj0) obj3).a == 0) {
                    pm.h3(new ap0(yjfVar, b2));
                    break;
                }
                break;
            case 2:
                kp0 kp0Var = (kp0) obj2;
                if (((zj0) obj3).a == 0) {
                    pm.h3(new mz(kp0Var, (byte) 19));
                    break;
                }
                break;
            case 3:
                ((sdb) obj3).p0((jc8) obj2, (Integer) obj);
                break;
            case 4:
                ly4 ly4Var = (ly4) obj2;
                int i = ((zj0) obj3).a;
                z = i == 0;
                pm.h3(new pv6((Object) ly4Var, z, (Object) (z ? null : wj0.i(i)), (byte) 28));
                break;
            default:
                ye2 ye2Var = (ye2) obj2;
                int i2 = ((zj0) obj3).a;
                z = i2 == 0;
                pm.h3(new pv6((Object) ye2Var, z, (Object) (z ? null : wj0.i(i2)), (byte) 29));
                break;
        }
    }
}
