// default package

import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class xof {
    public static final sr5 a = new sr5();
    public static final ju7 b = new ju7();
    public static final zn2 c = new zn2(26);

    public static final jba a(x63 x63Var) {
        x63Var.getClass();
        qba qbaVar = (qba) x63Var.b(a);
        if (qbaVar == null) {
            po6.j("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        doe doeVar = (doe) x63Var.b(b);
        if (doeVar == null) {
            po6.j("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) x63Var.b(c);
        String str = (String) x63Var.b(ihh.e);
        if (str == null) {
            po6.j("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        pba d = qbaVar.g().d();
        lba lbaVar = d instanceof lba ? (lba) d : null;
        if (lbaVar == null) {
            dld.b("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = c(doeVar).b;
        jba jbaVar = (jba) linkedHashMap.get(str);
        if (jbaVar != null) {
            return jbaVar;
        }
        Class[] clsArr = jba.f;
        lbaVar.a();
        Bundle bundle2 = lbaVar.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = lbaVar.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = lbaVar.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            lbaVar.c = null;
        }
        jba a2 = j6h.a(bundle3, bundle);
        linkedHashMap.put(str, a2);
        return a2;
    }

    public static final void b(qba qbaVar) {
        wf6 wf6Var = qbaVar.m().b;
        if (wf6Var != wf6.b && wf6Var != wf6.c) {
            po6.j("Failed requirement.");
        } else if (qbaVar.g().d() == null) {
            lba lbaVar = new lba(qbaVar.g(), (doe) qbaVar);
            qbaVar.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", lbaVar);
            qbaVar.m().a(new ln9(lbaVar, (byte) 2));
        }
    }

    public static final mba c(doe doeVar) {
        yhg yhgVar = new yhg();
        coe f = doeVar.f();
        x63 d = doeVar instanceof rq5 ? ((rq5) doeVar).d() : v63.b;
        f.getClass();
        d.getClass();
        return (mba) new sh8(f, yhgVar, d).P(cq9.a(mba.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
