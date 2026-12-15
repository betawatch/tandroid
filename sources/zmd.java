// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class zmd {
    public final Context a;
    public final String b;
    public final mld c;
    public final ze1 d;
    public final ksd e;

    public zmd(Context context, ze1 ze1Var, ksd ksdVar) {
        String k;
        boolean isEmpty = DesugarCollections.unmodifiableList(ze1Var.b).isEmpty();
        String str = ze1Var.a;
        if (isEmpty) {
            k = m6e.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(ze1Var.b);
            if (str == null) {
                hi6.j("applicationId cannot be null");
                throw null;
            }
            if (unmodifiableList == null) {
                hi6.j("namespaces cannot be null");
                throw null;
            }
            k = fza.k(new fza(str, unmodifiableList));
        }
        this.c = new mld(this);
        this.a = context.getApplicationContext();
        l7f.f(k);
        this.b = k;
        this.d = ze1Var;
        this.e = ksdVar;
    }
}
