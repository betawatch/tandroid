// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class xqi {
    public static zbi a;

    public static synchronized fqi a(ipi ipiVar) {
        fqi fqiVar;
        synchronized (xqi.class) {
            zbi zbiVar = a;
            if (zbiVar == null) {
                zbiVar = new zbi((byte) 3);
                a = zbiVar;
            }
            fqiVar = (fqi) zbiVar.d(ipiVar);
        }
        return fqiVar;
    }
}
