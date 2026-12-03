// default package

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class zr5 extends ns5 {
    public static zr5 g(HashMap hashMap) {
        Set entrySet = hashMap.entrySet();
        yr5 yr5Var = new yr5(entrySet != null ? entrySet.size() : 4);
        yr5Var.G(entrySet);
        return yr5Var.E();
    }

    @Override // ns5
    /* renamed from: f */
    public final ds5 values() {
        se9 se9Var = ((se9) this).n;
        vs5 vs5Var = se9Var.b;
        if (vs5Var != null) {
            return vs5Var;
        }
        we9 d = se9Var.d();
        se9Var.b = d;
        return d;
    }

    @Override // ns5, java.util.Map
    public final Collection values() {
        se9 se9Var = ((se9) this).n;
        vs5 vs5Var = se9Var.b;
        if (vs5Var != null) {
            return vs5Var;
        }
        we9 d = se9Var.d();
        se9Var.b = d;
        return d;
    }
}
