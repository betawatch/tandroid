// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class vsf {
    public static tcf a;

    public static synchronized nsf a(bsf bsfVar) {
        nsf nsfVar;
        synchronized (vsf.class) {
            tcf tcfVar = a;
            if (tcfVar == null) {
                tcfVar = new tcf((byte) 4);
                a = tcfVar;
            }
            nsfVar = (nsf) tcfVar.c(bsfVar);
        }
        return nsfVar;
    }

    public static synchronized nsf b() {
        nsf a2;
        synchronized (vsf.class) {
            a2 = a(new bsf());
        }
        return a2;
    }
}
