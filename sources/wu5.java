// default package

import java.util.Collection;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class wu5 extends jv5 {
    public static wu5 j(HashMap hashMap) {
        Set entrySet = hashMap.entrySet();
        vu5 vu5Var = new vu5(entrySet != null ? entrySet.size() : 4);
        vu5Var.F(entrySet);
        return vu5Var.D();
    }

    @Override // jv5
    /* renamed from: i */
    public final av5 values() {
        return ((fj9) this).n.keySet();
    }

    @Override // jv5, java.util.Map
    public final Collection values() {
        return ((fj9) this).n.keySet();
    }
}
