// default package

import android.content.Context;
import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class wkg {
    public final Context a;
    public final String b;
    public final mjg c;
    public final ne1 d;
    public final eqg e;

    public wkg(Context context, ne1 ne1Var, eqg eqgVar) {
        String a;
        boolean isEmpty = DesugarCollections.unmodifiableList(ne1Var.b).isEmpty();
        String str = ne1Var.a;
        if (isEmpty) {
            a = d7h.a(str);
        } else {
            List unmodifiableList = DesugarCollections.unmodifiableList(ne1Var.b);
            if (str == null) {
                qf6.j("applicationId cannot be null");
                throw null;
            }
            if (unmodifiableList == null) {
                qf6.j("namespaces cannot be null");
                throw null;
            }
            a = rpg.a(new rpg(str, unmodifiableList));
        }
        this.c = new mjg(this);
        this.a = context.getApplicationContext();
        z6i.f(a);
        this.b = a;
        this.d = ne1Var;
        this.e = eqgVar;
    }
}
