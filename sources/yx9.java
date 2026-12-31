// default package

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class yx9 implements oqf {
    public final Application a;
    public final nqf b;
    public final Bundle c;
    public final o66 d;
    public final cq e;

    public yx9(Application application, xx9 xx9Var, Bundle bundle) {
        nqf nqfVar;
        this.e = xx9Var.g();
        this.d = xx9Var.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            nqfVar = nqf.d;
            if (nqfVar == null) {
                nqfVar = new nqf(application);
                nqf.d = nqfVar;
            }
        } else {
            nqfVar = new nqf(null);
        }
        this.b = nqfVar;
    }

    @Override // oqf
    public final /* synthetic */ kqf I(ti2 ti2Var, m23 m23Var) {
        return loa.a(this, ti2Var, m23Var);
    }

    @Override // oqf
    public final kqf y(Class cls, m23 m23Var) {
        AutoCloseable autoCloseable;
        Application application;
        m23Var.getClass();
        String str = (String) m23Var.b(wii.e);
        if (str == null) {
            une.b("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        byte b = 1;
        byte b2 = 0;
        if (m23Var.b(pqg.a) != null && m23Var.b(pqg.b) != null) {
            Application application2 = (Application) m23Var.b(nqf.e);
            boolean isAssignableFrom = qm.class.isAssignableFrom(cls);
            Constructor a = (!isAssignableFrom || application2 == null) ? zx9.a(cls, zx9.b) : zx9.a(cls, zx9.a);
            return a == null ? this.b.y(cls, m23Var) : (!isAssignableFrom || application2 == null) ? zx9.b(cls, a, pqg.a(m23Var)) : zx9.b(cls, a, application2, pqg.a(m23Var));
        }
        if (this.d == null) {
            une.b("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        o66 o66Var = this.d;
        if (o66Var == null) {
            w7g.c("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean isAssignableFrom2 = qm.class.isAssignableFrom(cls);
        Constructor a2 = (!isAssignableFrom2 || this.a == null) ? zx9.a(cls, zx9.b) : zx9.a(cls, zx9.a);
        if (a2 == null) {
            if (this.a != null) {
                return this.b.a(cls);
            }
            pqf pqfVar = pqf.b;
            if (pqfVar == null) {
                pqfVar = new pqf(b2);
                pqf.b = pqfVar;
            }
            return pqfVar.a(cls);
        }
        cq cqVar = this.e;
        cqVar.getClass();
        Bundle bundle = this.c;
        Bundle c = cqVar.c(str);
        Class[] clsArr = qx9.f;
        qx9 a3 = s8i.a(c, bundle);
        rx9 rx9Var = new rx9(str, a3);
        rx9Var.a(cqVar, o66Var);
        n66 n66Var = ((y66) o66Var).b;
        if (n66Var == n66.b || n66Var.compareTo(n66.d) >= 0) {
            cqVar.g();
        } else {
            o66Var.a(new cd3(o66Var, cqVar, b));
        }
        kqf b3 = (!isAssignableFrom2 || (application = this.a) == null) ? zx9.b(cls, a2, a3) : zx9.b(cls, a2, application, a3);
        b3.getClass();
        lqf lqfVar = b3.a;
        if (lqfVar.d) {
            lqf.a(rx9Var);
            return b3;
        }
        synchronized (lqfVar.a) {
            autoCloseable = (AutoCloseable) lqfVar.b.put("androidx.lifecycle.savedstate.vm.tag", rx9Var);
        }
        lqf.a(autoCloseable);
        return b3;
    }
}
