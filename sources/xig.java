// default package

import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class xig {
    public static final d5i a;
    public static final d8i b;
    public static final ach c = new ach();

    static {
        byte b2 = 26;
        a = new d5i(b2);
        b = new d8i(b2);
    }

    public static final o3a a(a43 a43Var) {
        a43Var.getClass();
        v3a v3aVar = (v3a) a43Var.b(a);
        if (v3aVar == null) {
            ej6.j("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        oif oifVar = (oif) a43Var.b(b);
        if (oifVar == null) {
            ej6.j("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) a43Var.b(c);
        String str = (String) a43Var.b(jbi.e);
        if (str == null) {
            ej6.j("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        u3a d = v3aVar.g().d();
        q3a q3aVar = d instanceof q3a ? (q3a) d : null;
        if (q3aVar == null) {
            rfe.b("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = c(oifVar).b;
        o3a o3aVar = (o3a) linkedHashMap.get(str);
        if (o3aVar != null) {
            return o3aVar;
        }
        Class[] clsArr = o3a.f;
        q3aVar.a();
        Bundle bundle2 = q3aVar.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = q3aVar.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = q3aVar.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            q3aVar.c = null;
        }
        o3a a2 = r0i.a(bundle3, bundle);
        linkedHashMap.put(str, a2);
        return a2;
    }

    public static final void b(v3a v3aVar) {
        y96 y96Var = v3aVar.m().b;
        if (y96Var != y96.b && y96Var != y96.c) {
            ej6.j("Failed requirement.");
        } else if (v3aVar.g().d() == null) {
            q3a q3aVar = new q3a(v3aVar.g(), (oif) v3aVar);
            v3aVar.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", q3aVar);
            v3aVar.m().a(new zf9(q3aVar, (byte) 2));
        }
    }

    public static final r3a c(oif oifVar) {
        jbi jbiVar = new jbi((byte) 26);
        nif f = oifVar.f();
        a43 d = oifVar instanceof fl5 ? ((fl5) oifVar).d() : y33.b;
        f.getClass();
        d.getClass();
        return (r3a) new cc7(f, jbiVar, d).D(pi9.a(r3a.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
