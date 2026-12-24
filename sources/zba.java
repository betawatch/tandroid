// default package

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class zba implements u4d {
    public final Application a;
    public final t4d b;
    public final Bundle c;
    public final fg6 d;
    public final pq e;

    public zba(Application application, yba ybaVar, Bundle bundle) {
        t4d t4dVar;
        this.e = ybaVar.g();
        this.d = ybaVar.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            t4dVar = t4d.d;
            if (t4dVar == null) {
                t4dVar = new t4d(application);
                t4d.d = t4dVar;
            }
        } else {
            t4dVar = new t4d(null);
        }
        this.b = t4dVar;
    }

    @Override // u4d
    public final r4d h(Class cls, f73 f73Var) {
        AutoCloseable autoCloseable;
        Application application;
        f73Var.getClass();
        String str = (String) f73Var.b(cyf.e);
        if (str == null) {
            w5c.h("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        byte b = 1;
        byte b2 = 0;
        if (f73Var.b(p5e.a) != null && f73Var.b(p5e.b) != null) {
            Application application2 = (Application) f73Var.b(t4d.e);
            boolean isAssignableFrom = dn.class.isAssignableFrom(cls);
            Constructor a = (!isAssignableFrom || application2 == null) ? aca.a(cls, aca.b) : aca.a(cls, aca.a);
            return a == null ? this.b.h(cls, f73Var) : (!isAssignableFrom || application2 == null) ? aca.b(cls, a, p5e.a(f73Var)) : aca.b(cls, a, application2, p5e.a(f73Var));
        }
        if (this.d == null) {
            w5c.h("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        fg6 fg6Var = this.d;
        if (fg6Var == null) {
            yid.d("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean isAssignableFrom2 = dn.class.isAssignableFrom(cls);
        Constructor a2 = (!isAssignableFrom2 || this.a == null) ? aca.a(cls, aca.b) : aca.a(cls, aca.a);
        if (a2 == null) {
            if (this.a != null) {
                return this.b.a(cls);
            }
            v4d v4dVar = v4d.b;
            if (v4dVar == null) {
                v4dVar = new v4d(b2);
                v4d.b = v4dVar;
            }
            return v4dVar.a(cls);
        }
        pq pqVar = this.e;
        pqVar.getClass();
        Bundle bundle = this.c;
        Bundle c = pqVar.c(str);
        Class[] clsArr = rba.f;
        rba a3 = ymf.a(c, bundle);
        sba sbaVar = new sba(str, a3);
        sbaVar.a(pqVar, fg6Var);
        eg6 eg6Var = ((pg6) fg6Var).b;
        if (eg6Var == eg6.b || eg6Var.compareTo(eg6.d) >= 0) {
            pqVar.g();
        } else {
            fg6Var.a(new vh3(fg6Var, pqVar, b));
        }
        r4d b3 = (!isAssignableFrom2 || (application = this.a) == null) ? aca.b(cls, a2, a3) : aca.b(cls, a2, application, a3);
        b3.getClass();
        s4d s4dVar = b3.a;
        if (s4dVar.d) {
            s4d.a(sbaVar);
            return b3;
        }
        synchronized (s4dVar.a) {
            autoCloseable = (AutoCloseable) s4dVar.b.put("androidx.lifecycle.savedstate.vm.tag", sbaVar);
        }
        s4d.a(autoCloseable);
        return b3;
    }

    @Override // u4d
    public final /* synthetic */ r4d t(an2 an2Var, f73 f73Var) {
        return xyb.a(this, an2Var, f73Var);
    }
}
