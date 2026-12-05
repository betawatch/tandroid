// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class vqf {
    public static ubf a;

    public static synchronized dqf a(gpf gpfVar) {
        dqf dqfVar;
        synchronized (vqf.class) {
            ubf ubfVar = a;
            if (ubfVar == null) {
                ubfVar = new ubf((byte) 3);
                a = ubfVar;
            }
            dqfVar = (dqf) ubfVar.c(gpfVar);
        }
        return dqfVar;
    }
}
