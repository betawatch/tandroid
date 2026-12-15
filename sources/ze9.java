// default package

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class ze9 implements u96 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ ze9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // u96
    public final void b(x96 x96Var, n96 n96Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s2a s2aVar = (s2a) obj;
                if (n96Var != n96.ON_CREATE) {
                    i57.a("Next event must be ON_CREATE");
                    return;
                }
                x96Var.m().b(this);
                Bundle c = s2aVar.g().c("androidx.savedstate.Restarter");
                if (c != null) {
                    ArrayList<String> stringArrayList = c.getStringArrayList("classes_to_restore");
                    if (stringArrayList == null) {
                        prb.b("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    int size = stringArrayList.size();
                    int i = 0;
                    while (i < size) {
                        String str = stringArrayList.get(i);
                        i++;
                        String str2 = str;
                        try {
                            Class<? extends U> asSubclass = Class.forName(str2, false, ze9.class.getClassLoader()).asSubclass(q2a.class);
                            asSubclass.getClass();
                            try {
                                Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                declaredConstructor.setAccessible(true);
                                try {
                                    Object newInstance = declaredConstructor.newInstance(null);
                                    newInstance.getClass();
                                    if (!(s2aVar instanceof bsc)) {
                                        prb.b("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                        return;
                                    }
                                    asc f = ((bsc) s2aVar).f();
                                    op g = s2aVar.g();
                                    f.getClass();
                                    LinkedHashMap linkedHashMap = f.a;
                                    Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                    while (it.hasNext()) {
                                        String str3 = (String) it.next();
                                        str3.getClass();
                                        wrc wrcVar = (wrc) linkedHashMap.get(str3);
                                        wrcVar.getClass();
                                        n3f.a(wrcVar, g, s2aVar.m());
                                    }
                                    if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                        g.g();
                                    }
                                } catch (Exception e) {
                                    nfc.h(o40.j("Failed to instantiate ", str2), e);
                                    return;
                                }
                            } catch (NoSuchMethodException e2) {
                                throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                            }
                        } catch (ClassNotFoundException e3) {
                            nfc.h(io4.x("Class ", str2, " wasn't found"), e3);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                vy4[] vy4VarArr = (vy4[]) obj;
                if (vy4VarArr.length > 0) {
                    vy4 vy4Var = vy4VarArr[0];
                    throw null;
                }
                if (vy4VarArr.length <= 0) {
                    return;
                }
                vy4 vy4Var2 = vy4VarArr[0];
                throw null;
            default:
                if (n96Var == n96.ON_CREATE) {
                    x96Var.m().b(this);
                    ((n2a) obj).a();
                    return;
                } else {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + n96Var).toString());
                }
        }
    }
}
