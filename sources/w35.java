// default package

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public abstract class w35 extends gh0 {
    public final Set E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w35(int i, jg4 jg4Var, d45 d45Var, e45 e45Var, Context context, Looper looper) {
        super(context, looper, r5, i, new e59((Object) d45Var, (byte) 25), new ct8(e45Var, (byte) 27), (String) jg4Var.e);
        gmf gmfVar;
        synchronized (gmf.g) {
            gmf gmfVar2 = gmf.h;
            if (gmfVar2 == null) {
                gmfVar2 = new gmf(context.getApplicationContext(), context.getMainLooper());
                gmf.h = gmfVar2;
            }
            gmfVar = gmfVar2;
        }
        Object obj = b45.d;
        n4f.h(d45Var);
        n4f.h(e45Var);
        Set set = (Set) jg4Var.c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                xob.c("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.E = set;
    }
}
