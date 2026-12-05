// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class yle {
    public static hz2 a(hz2 hz2Var, iz2 iz2Var) {
        iz2Var.getClass();
        if (yv5.a(hz2Var.getKey(), iz2Var)) {
            return hz2Var;
        }
        return null;
    }

    public static jz2 b(hz2 hz2Var, iz2 iz2Var) {
        iz2Var.getClass();
        return yv5.a(hz2Var.getKey(), iz2Var) ? y44.a : hz2Var;
    }

    public static jz2 c(hz2 hz2Var, jz2 jz2Var) {
        jz2Var.getClass();
        return jz2Var == y44.a ? hz2Var : (jz2) jz2Var.fold(hz2Var, new oo2((byte) 1));
    }
}
