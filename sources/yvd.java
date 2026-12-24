// default package

import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class yvd {
    public static final mo7 a = new mo7((byte) 25);
    public static final gpe b = new gpe();
    public static final nm5 c = new nm5(25);

    public static final i4a a(t43 t43Var) {
        t43Var.getClass();
        p4a p4aVar = (p4a) t43Var.b(a);
        if (p4aVar == null) {
            vi6.i("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        mvc mvcVar = (mvc) t43Var.b(b);
        if (mvcVar == null) {
            vi6.i("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) t43Var.b(c);
        String str = (String) t43Var.b(lif.e);
        if (str == null) {
            vi6.i("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        o4a d = p4aVar.g().d();
        k4a k4aVar = d instanceof k4a ? (k4a) d : null;
        if (k4aVar == null) {
            cub.b("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = c(mvcVar).b;
        i4a i4aVar = (i4a) linkedHashMap.get(str);
        if (i4aVar != null) {
            return i4aVar;
        }
        Class[] clsArr = i4a.f;
        k4aVar.a();
        Bundle bundle2 = k4aVar.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = k4aVar.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = k4aVar.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            k4aVar.c = null;
        }
        i4a a2 = adf.a(bundle3, bundle);
        linkedHashMap.put(str, a2);
        return a2;
    }

    public static final void b(p4a p4aVar) {
        da6 da6Var = p4aVar.m().b;
        if (da6Var != da6.b && da6Var != da6.c) {
            vi6.i("Failed requirement.");
        } else if (p4aVar.g().d() == null) {
            k4a k4aVar = new k4a(p4aVar.g(), (mvc) p4aVar);
            p4aVar.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", k4aVar);
            p4aVar.m().a(new xg9(k4aVar, (byte) 2));
        }
    }

    public static final l4a c(mvc mvcVar) {
        lif lifVar = new lif((byte) 25);
        lvc f = mvcVar.f();
        t43 d = mvcVar instanceof ml5 ? ((ml5) mvcVar).d() : r43.b;
        f.getClass();
        d.getClass();
        return (l4a) new on9(f, lifVar, d).D(pj9.a(l4a.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
