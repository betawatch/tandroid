// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class xo2 implements tv4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ xo2(byte b) {
        this.a = b;
    }

    @Override // tv4
    public final Object invoke(Object obj, Object obj2) {
        yo2 yo2Var;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                rz2 rz2Var = (rz2) obj2;
                str.getClass();
                rz2Var.getClass();
                if (str.length() == 0) {
                    return rz2Var.toString();
                }
                return str + ", " + rz2Var;
            case 1:
                tz2 tz2Var = (tz2) obj;
                rz2 rz2Var2 = (rz2) obj2;
                tz2Var.getClass();
                rz2Var2.getClass();
                tz2 minusKey = tz2Var.minusKey(rz2Var2.getKey());
                g54 g54Var = g54.a;
                if (minusKey == g54Var) {
                    return rz2Var2;
                }
                pl2 pl2Var = pl2.b;
                wz2 wz2Var = (wz2) minusKey.get(pl2Var);
                if (wz2Var == null) {
                    yo2Var = new yo2(rz2Var2, minusKey);
                } else {
                    tz2 minusKey2 = minusKey.minusKey(pl2Var);
                    if (minusKey2 == g54Var) {
                        return new yo2(wz2Var, rz2Var2);
                    }
                    yo2Var = new yo2(wz2Var, new yo2(rz2Var2, minusKey2));
                }
                return yo2Var;
            case 2:
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 3:
                return ((tz2) obj).plus((rz2) obj2);
            case 4:
                return ((tz2) obj).plus((rz2) obj2);
            case 5:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 6:
                return obj;
            case 7:
                if (obj == null) {
                    return null;
                }
                ffc.d();
                return null;
            default:
                return (tzb) obj;
        }
    }
}
