// default package

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class xg9 implements ja6 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ xg9(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ja6
    public final void b(ma6 ma6Var, ca6 ca6Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                p4a p4aVar = (p4a) obj;
                if (ca6Var != ca6.ON_CREATE) {
                    o67.b("Next event must be ON_CREATE");
                    return;
                }
                ma6Var.m().b(this);
                Bundle c = p4aVar.g().c("androidx.savedstate.Restarter");
                if (c != null) {
                    ArrayList<String> stringArrayList = c.getStringArrayList("classes_to_restore");
                    if (stringArrayList == null) {
                        cub.b("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    int size = stringArrayList.size();
                    int i = 0;
                    while (i < size) {
                        String str = stringArrayList.get(i);
                        i++;
                        String str2 = str;
                        try {
                            Class<? extends U> asSubclass = Class.forName(str2, false, xg9.class.getClassLoader()).asSubclass(n4a.class);
                            asSubclass.getClass();
                            try {
                                Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                declaredConstructor.setAccessible(true);
                                try {
                                    Object newInstance = declaredConstructor.newInstance(null);
                                    newInstance.getClass();
                                    if (!(p4aVar instanceof mvc)) {
                                        cub.b("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                        return;
                                    }
                                    lvc f = ((mvc) p4aVar).f();
                                    op g = p4aVar.g();
                                    f.getClass();
                                    LinkedHashMap linkedHashMap = f.a;
                                    Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                    while (it.hasNext()) {
                                        String str3 = (String) it.next();
                                        str3.getClass();
                                        hvc hvcVar = (hvc) linkedHashMap.get(str3);
                                        hvcVar.getClass();
                                        u6f.a(hvcVar, g, p4aVar.m());
                                    }
                                    if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                        g.g();
                                    }
                                } catch (Exception e) {
                                    gic.h(o40.j("Failed to instantiate ", str2), e);
                                    return;
                                }
                            } catch (NoSuchMethodException e2) {
                                throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                            }
                        } catch (ClassNotFoundException e3) {
                            gic.h(ho4.x("Class ", str2, " wasn't found"), e3);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                cz4[] cz4VarArr = (cz4[]) obj;
                if (cz4VarArr.length > 0) {
                    cz4 cz4Var = cz4VarArr[0];
                    throw null;
                }
                if (cz4VarArr.length <= 0) {
                    return;
                }
                cz4 cz4Var2 = cz4VarArr[0];
                throw null;
            default:
                if (ca6Var == ca6.ON_CREATE) {
                    ma6Var.m().b(this);
                    ((k4a) obj).a();
                    return;
                } else {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + ca6Var).toString());
                }
        }
    }
}
