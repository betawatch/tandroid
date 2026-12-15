// default package

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class w55 extends rh0 {
    public final Set E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w55(int i, eh4 eh4Var, d65 d65Var, e65 e65Var, Context context, Looper looper) {
        super(context, looper, r5, i, new o89((Object) d65Var, (byte) 23), new fv8(e65Var, (byte) 29), (String) eh4Var.e);
        pof pofVar;
        synchronized (pof.g) {
            pof pofVar2 = pof.h;
            if (pofVar2 == null) {
                pofVar2 = new pof(context.getApplicationContext(), context.getMainLooper());
                pof.h = pofVar2;
            }
            pofVar = pofVar2;
        }
        Object obj = b65.d;
        z6f.h(d65Var);
        z6f.h(e65Var);
        Set set = (Set) eh4Var.c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                irb.b("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.E = set;
    }
}
