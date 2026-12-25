// default package

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class vb5 extends dj0 {
    public final Set E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public vb5(int i, yl4 yl4Var, bc5 bc5Var, cc5 cc5Var, Context context, Looper looper) {
        super(context, looper, r5, i, new mkd((Object) bc5Var, (byte) 2), new ef9(cc5Var, (byte) 28), (String) yl4Var.e);
        n0g n0gVar;
        synchronized (n0g.g) {
            n0g n0gVar2 = n0g.h;
            if (n0gVar2 == null) {
                n0gVar2 = new n0g(context.getApplicationContext(), context.getMainLooper());
                n0g.h = n0gVar2;
            }
            n0gVar = n0gVar2;
        }
        Object obj = zb5.d;
        rjf.h(bc5Var);
        rjf.h(cc5Var);
        Set set = (Set) yl4Var.c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                qac.g("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.E = set;
    }
}
