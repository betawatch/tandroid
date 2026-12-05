// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class wrf {
    public static ubf a;

    public static synchronized orf a(crf crfVar) {
        orf orfVar;
        synchronized (wrf.class) {
            ubf ubfVar = a;
            if (ubfVar == null) {
                ubfVar = new ubf((byte) 4);
                a = ubfVar;
            }
            orfVar = (orf) ubfVar.c(crfVar);
        }
        return orfVar;
    }

    public static synchronized orf b() {
        orf a2;
        synchronized (wrf.class) {
            a2 = a(new crf());
        }
        return a2;
    }
}
