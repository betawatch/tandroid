// default package

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class w15 extends ih0 {
    public final Set E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w15(int i, c25 c25Var, d25 d25Var, q0c q0cVar, Context context, Looper looper) {
        super(context, looper, r5, i, new ha9((Object) c25Var, (byte) 22), new e29(d25Var, (byte) 23), (String) q0cVar.e);
        jhf jhfVar;
        synchronized (jhf.g) {
            jhf jhfVar2 = jhf.h;
            if (jhfVar2 == null) {
                jhfVar2 = new jhf(context.getApplicationContext(), context.getMainLooper());
                jhf.h = jhfVar2;
            }
            jhfVar = jhfVar2;
        }
        Object obj = a25.d;
        hze.h(c25Var);
        hze.h(d25Var);
        Set set = (Set) q0cVar.b;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                okb.g("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.E = set;
    }
}
