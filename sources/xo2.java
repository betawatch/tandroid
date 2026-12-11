// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class xo2 implements rv4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ xo2(byte b) {
        this.a = b;
    }

    @Override // rv4
    public final Object invoke(Object obj, Object obj2) {
        yo2 yo2Var;
        switch (this.a) {
            case 0:
                String str = (String) obj;
                oz2 oz2Var = (oz2) obj2;
                str.getClass();
                oz2Var.getClass();
                if (str.length() == 0) {
                    return oz2Var.toString();
                }
                return str + ", " + oz2Var;
            case 1:
                qz2 qz2Var = (qz2) obj;
                oz2 oz2Var2 = (oz2) obj2;
                qz2Var.getClass();
                oz2Var2.getClass();
                qz2 minusKey = qz2Var.minusKey(oz2Var2.getKey());
                e54 e54Var = e54.a;
                if (minusKey == e54Var) {
                    return oz2Var2;
                }
                pl2 pl2Var = pl2.b;
                tz2 tz2Var = (tz2) minusKey.get(pl2Var);
                if (tz2Var == null) {
                    yo2Var = new yo2(oz2Var2, minusKey);
                } else {
                    qz2 minusKey2 = minusKey.minusKey(pl2Var);
                    if (minusKey2 == e54Var) {
                        return new yo2(tz2Var, oz2Var2);
                    }
                    yo2Var = new yo2(tz2Var, new yo2(oz2Var2, minusKey2));
                }
                return yo2Var;
            case 2:
                return Boolean.valueOf(((Boolean) obj).booleanValue());
            case 3:
                return ((qz2) obj).plus((oz2) obj2);
            case 4:
                return ((qz2) obj).plus((oz2) obj2);
            case 5:
                return Integer.valueOf(((Integer) obj).intValue() + 1);
            case 6:
                return obj;
            case 7:
                if (obj == null) {
                    return null;
                }
                odc.d();
                return null;
            default:
                return (ozb) obj;
        }
    }
}
