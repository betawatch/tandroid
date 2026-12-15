// default package

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class z55 extends rh0 {
    public final Set E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z55(int i, hh4 hh4Var, g65 g65Var, h65 h65Var, Context context, Looper looper) {
        super(context, looper, r5, i, new s89((Object) g65Var, (byte) 23), new jv8(h65Var, (byte) 29), (String) hh4Var.e);
        bpf bpfVar;
        synchronized (bpf.g) {
            bpf bpfVar2 = bpf.h;
            if (bpfVar2 == null) {
                bpfVar2 = new bpf(context.getApplicationContext(), context.getMainLooper());
                bpf.h = bpfVar2;
            }
            bpfVar = bpfVar2;
        }
        Object obj = e65.d;
        l7f.h(g65Var);
        l7f.h(h65Var);
        Set set = (Set) hh4Var.c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                trb.b("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.E = set;
    }
}
