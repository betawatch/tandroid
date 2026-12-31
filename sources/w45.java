// default package

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class w45 extends bi0 {
    public final Set E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w45(int i, xf4 xf4Var, c55 c55Var, d55 d55Var, Context context, Looper looper) {
        super(context, looper, r5, i, new w6b((Object) c55Var, (byte) 11), new ina((Object) d55Var, (byte) 14), (String) xf4Var.e);
        pmi pmiVar;
        synchronized (pmi.g) {
            pmi pmiVar2 = pmi.h;
            if (pmiVar2 == null) {
                pmiVar2 = new pmi(context.getApplicationContext(), context.getMainLooper());
                pmi.h = pmiVar2;
            }
            pmiVar = pmiVar2;
        }
        Object obj = a55.d;
        z6i.h(c55Var);
        z6i.h(d55Var);
        Set set = (Set) xf4Var.c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                une.b("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.E = set;
    }
}
