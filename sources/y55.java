// default package

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class y55 extends rh0 {
    public final Set E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public y55(int i, gh4 gh4Var, f65 f65Var, g65 g65Var, Context context, Looper looper) {
        super(context, looper, r5, i, new r89((Object) f65Var, (byte) 23), new iv8(g65Var, (byte) 29), (String) gh4Var.e);
        zof zofVar;
        synchronized (zof.g) {
            zof zofVar2 = zof.h;
            if (zofVar2 == null) {
                zofVar2 = new zof(context.getApplicationContext(), context.getMainLooper());
                zof.h = zofVar2;
            }
            zofVar = zofVar2;
        }
        Object obj = d65.d;
        j7f.h(f65Var);
        j7f.h(g65Var);
        Set set = (Set) gh4Var.c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                prb.b("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.E = set;
    }
}
