// default package

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class yr5 extends ms5 {
    public static yr5 g(HashMap hashMap) {
        Set entrySet = hashMap.entrySet();
        xr5 xr5Var = new xr5(entrySet != null ? entrySet.size() : 4);
        xr5Var.G(entrySet);
        return xr5Var.E();
    }

    @Override // ms5
    /* renamed from: f */
    public final cs5 values() {
        re9 re9Var = ((re9) this).n;
        us5 us5Var = re9Var.b;
        if (us5Var != null) {
            return us5Var;
        }
        ve9 d = re9Var.d();
        re9Var.b = d;
        return d;
    }

    @Override // ms5, java.util.Map
    public final Collection values() {
        re9 re9Var = ((re9) this).n;
        us5 us5Var = re9Var.b;
        if (us5Var != null) {
            return us5Var;
        }
        ve9 d = re9Var.d();
        re9Var.b = d;
        return d;
    }
}
