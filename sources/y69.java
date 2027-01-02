// default package

import android.os.Bundle;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class y69 implements o46 {
    public final /* synthetic */ byte a;
    public final Object b;

    public /* synthetic */ y69(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // o46
    public final void b(r46 r46Var, h46 h46Var) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                pt9 pt9Var = (pt9) obj;
                if (h46Var != h46.ON_CREATE) {
                    ig7.j("Next event must be ON_CREATE");
                    return;
                }
                r46Var.m().b(this);
                Bundle c = pt9Var.g().c("androidx.savedstate.Restarter");
                if (c != null) {
                    ArrayList<String> stringArrayList = c.getStringArrayList("classes_to_restore");
                    if (stringArrayList == null) {
                        fce.b("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
                        return;
                    }
                    int size = stringArrayList.size();
                    int i = 0;
                    while (i < size) {
                        String str = stringArrayList.get(i);
                        i++;
                        String str2 = str;
                        try {
                            Class<? extends U> asSubclass = Class.forName(str2, false, y69.class.getClassLoader()).asSubclass(nt9.class);
                            asSubclass.getClass();
                            try {
                                Constructor declaredConstructor = asSubclass.getDeclaredConstructor(null);
                                declaredConstructor.setAccessible(true);
                                try {
                                    Object newInstance = declaredConstructor.newInstance(null);
                                    newInstance.getClass();
                                    if (!(pt9Var instanceof rqf)) {
                                        fce.b("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner");
                                        return;
                                    }
                                    qqf f = ((rqf) pt9Var).f();
                                    cq g = pt9Var.g();
                                    f.getClass();
                                    LinkedHashMap linkedHashMap = f.a;
                                    Iterator it = new HashSet(linkedHashMap.keySet()).iterator();
                                    while (it.hasNext()) {
                                        String str3 = (String) it.next();
                                        str3.getClass();
                                        jqf jqfVar = (jqf) linkedHashMap.get(str3);
                                        jqfVar.getClass();
                                        o2i.a(jqfVar, g, pt9Var.m());
                                    }
                                    if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                                        g.g();
                                    }
                                } catch (Exception e) {
                                    o7f.g(b50.i("Failed to instantiate ", str2), e);
                                    return;
                                }
                            } catch (NoSuchMethodException e2) {
                                throw new IllegalStateException("Class " + asSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
                            }
                        } catch (ClassNotFoundException e3) {
                            o7f.g(tm6.p("Class ", str2, " wasn't found"), e3);
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                ov4[] ov4VarArr = (ov4[]) obj;
                if (ov4VarArr.length > 0) {
                    ov4 ov4Var = ov4VarArr[0];
                    throw null;
                }
                if (ov4VarArr.length <= 0) {
                    return;
                }
                ov4 ov4Var2 = ov4VarArr[0];
                throw null;
            default:
                if (h46Var == h46.ON_CREATE) {
                    r46Var.m().b(this);
                    ((kt9) obj).a();
                    return;
                } else {
                    throw new IllegalStateException(("Next event must be ON_CREATE, it was " + h46Var).toString());
                }
        }
    }
}
