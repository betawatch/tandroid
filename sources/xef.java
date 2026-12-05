// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class xef {
    public static ubf a;

    public static synchronized cef a(hdf hdfVar) {
        cef cefVar;
        synchronized (xef.class) {
            ubf ubfVar = a;
            if (ubfVar == null) {
                ubfVar = new ubf((byte) 1);
                a = ubfVar;
            }
            cefVar = (cef) ubfVar.c(hdfVar);
        }
        return cefVar;
    }

    public abstract void b(Exception exc);
}
