// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class yri {
    public static zbi a;

    public static synchronized qri a(eri eriVar) {
        qri qriVar;
        synchronized (yri.class) {
            zbi zbiVar = a;
            if (zbiVar == null) {
                zbiVar = new zbi((byte) 4);
                a = zbiVar;
            }
            qriVar = (qri) zbiVar.d(eriVar);
        }
        return qriVar;
    }

    public static synchronized qri b() {
        qri a2;
        synchronized (yri.class) {
            a2 = a(new eri());
        }
        return a2;
    }
}
