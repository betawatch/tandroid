// default package

import android.os.Bundle;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class ypd {
    public static final ol7 a = new ol7((byte) 25);
    public static final fje b = new fje();
    public static final zj5 c = new zj5(25);

    public static final q0a a(g43 g43Var) {
        g43Var.getClass();
        x0a x0aVar = (x0a) g43Var.b(a);
        if (x0aVar == null) {
            eg6.i("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        qpc qpcVar = (qpc) g43Var.b(b);
        if (qpcVar == null) {
            eg6.i("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle = (Bundle) g43Var.b(c);
        String str = (String) g43Var.b(lcf.e);
        if (str == null) {
            eg6.i("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        w0a d = x0aVar.g().d();
        s0a s0aVar = d instanceof s0a ? (s0a) d : null;
        if (s0aVar == null) {
            fpb.c("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = c(qpcVar).b;
        q0a q0aVar = (q0a) linkedHashMap.get(str);
        if (q0aVar != null) {
            return q0aVar;
        }
        Class[] clsArr = q0a.f;
        s0aVar.a();
        Bundle bundle2 = s0aVar.c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = s0aVar.c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = s0aVar.c;
        if (bundle5 != null && bundle5.isEmpty()) {
            s0aVar.c = null;
        }
        q0a a2 = z6f.a(bundle3, bundle);
        linkedHashMap.put(str, a2);
        return a2;
    }

    public static final void b(x0a x0aVar) {
        l76 l76Var = x0aVar.m().b;
        if (l76Var != l76.b && l76Var != l76.c) {
            eg6.i("Failed requirement.");
        } else if (x0aVar.g().d() == null) {
            s0a s0aVar = new s0a(x0aVar.g(), (qpc) x0aVar);
            x0aVar.g().f("androidx.lifecycle.internal.SavedStateHandlesProvider", s0aVar);
            x0aVar.m().a(new yc9(s0aVar, (byte) 2));
        }
    }

    public static final t0a c(qpc qpcVar) {
        lcf lcfVar = new lcf((byte) 25);
        ppc f = qpcVar.f();
        g43 d = qpcVar instanceof yi5 ? ((yi5) qpcVar).d() : e43.b;
        f.getClass();
        d.getClass();
        return (t0a) new ou9(f, lcfVar, d).t(rf9.a(t0a.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
