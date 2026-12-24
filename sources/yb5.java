// default package

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public abstract class yb5 extends dj0 {
    public final Set E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yb5(int i, am4 am4Var, ec5 ec5Var, fc5 fc5Var, Context context, Looper looper) {
        super(context, looper, r5, i, new vld((Object) ec5Var, (byte) 2), new eg9(fc5Var, (byte) 28), (String) am4Var.e);
        w1g w1gVar;
        synchronized (w1g.g) {
            w1g w1gVar2 = w1g.h;
            if (w1gVar2 == null) {
                w1gVar2 = new w1g(context.getApplicationContext(), context.getMainLooper());
                w1g.h = w1gVar2;
            }
            w1gVar = w1gVar2;
        }
        Object obj = cc5.d;
        zkf.h(ec5Var);
        zkf.h(fc5Var);
        Set set = (Set) am4Var.c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                w5c.h("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.E = set;
    }
}
