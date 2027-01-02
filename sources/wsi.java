// default package

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class wsi {
    public static final ssi a = new ssi();
    public static final usi b = new usi();

    public void a(long j, Object obj) {
        Object unmodifiableList;
        List list = (List) eui.g(obj, j);
        if (list instanceof qsi) {
            unmodifiableList = ((qsi) list).zzd();
        } else {
            if (ssi.c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof nti) && (list instanceof bsi)) {
                jqi jqiVar = (jqi) ((bsi) list);
                boolean z = jqiVar.a;
                if (z && z) {
                    jqiVar.a = false;
                    return;
                }
                return;
            }
            unmodifiableList = DesugarCollections.unmodifiableList(list);
        }
        eui.i(obj, j, unmodifiableList);
    }

    public abstract void b(long j, Object obj, Object obj2);
}
