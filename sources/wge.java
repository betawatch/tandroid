// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class wge {
    public static final sy2 a(sy2 sy2Var, sy2 sy2Var2, boolean z) {
        Boolean bool = Boolean.FALSE;
        boolean booleanValue = ((Boolean) sy2Var.fold(bool, new eo2((byte) 2))).booleanValue();
        boolean booleanValue2 = ((Boolean) sy2Var2.fold(bool, new eo2((byte) 2))).booleanValue();
        if (!booleanValue && !booleanValue2) {
            return sy2Var.plus(sy2Var2);
        }
        eo2 eo2Var = new eo2((byte) 3);
        z34 z34Var = z34.a;
        sy2 sy2Var3 = (sy2) sy2Var.fold(z34Var, eo2Var);
        Object obj = sy2Var2;
        if (booleanValue2) {
            obj = sy2Var2.fold(z34Var, new eo2((byte) 4));
        }
        return sy2Var3.plus((sy2) obj);
    }

    public static final sy2 b(az2 az2Var, sy2 sy2Var) {
        sy2 a = a(az2Var.c(), sy2Var, true);
        yd3 yd3Var = iq3.a;
        return (a == yd3Var || a.get(yk2.b) != null) ? a : a.plus(yd3Var);
    }

    public static final acc c(fy2 fy2Var, sy2 sy2Var, Object obj) {
        acc accVar = null;
        if ((fy2Var instanceof cz2) && sy2Var.get(bcc.a) != null) {
            cz2 cz2Var = (cz2) fy2Var;
            while (true) {
                if ((cz2Var instanceof gq3) || (cz2Var = cz2Var.getCallerFrame()) == null) {
                    break;
                }
                if (cz2Var instanceof acc) {
                    accVar = (acc) cz2Var;
                    break;
                }
            }
            if (accVar != null) {
                accVar.T(sy2Var, obj);
            }
        }
        return accVar;
    }
}
