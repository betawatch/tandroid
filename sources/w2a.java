// default package

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class w2a implements dsc {
    public final Application a;
    public final csc b;
    public final Bundle c;
    public final s96 d;
    public final op e;

    public w2a(Application application, v2a v2aVar, Bundle bundle) {
        csc cscVar;
        this.e = v2aVar.g();
        this.d = v2aVar.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            cscVar = csc.H;
            if (cscVar == null) {
                cscVar = new csc(application);
                csc.H = cscVar;
            }
        } else {
            cscVar = new csc(null);
        }
        this.b = cscVar;
    }

    @Override // dsc
    public final asc e(Class cls, x43 x43Var) {
        AutoCloseable autoCloseable;
        Application application;
        x43Var.getClass();
        String str = (String) x43Var.b(cff.e);
        if (str == null) {
            vrb.b("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        byte b = 1;
        if (x43Var.b(qsd.a) != null && x43Var.b(qsd.b) != null) {
            Application application2 = (Application) x43Var.b(csc.I);
            boolean isAssignableFrom = cm.class.isAssignableFrom(cls);
            Constructor a = (!isAssignableFrom || application2 == null) ? x2a.a(cls, x2a.b) : x2a.a(cls, x2a.a);
            return a == null ? this.b.e(cls, x43Var) : (!isAssignableFrom || application2 == null) ? x2a.b(cls, a, qsd.a(x43Var)) : x2a.b(cls, a, application2, qsd.a(x43Var));
        }
        if (this.d == null) {
            vrb.b("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        s96 s96Var = this.d;
        if (s96Var == null) {
            rfc.g("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean isAssignableFrom2 = cm.class.isAssignableFrom(cls);
        Constructor a2 = (!isAssignableFrom2 || this.a == null) ? x2a.a(cls, x2a.b) : x2a.a(cls, x2a.a);
        if (a2 == null) {
            if (this.a != null) {
                return this.b.g(cls);
            }
            cm5 cm5Var = cm5.F;
            if (cm5Var == null) {
                cm5Var = new cm5((byte) 29);
                cm5.F = cm5Var;
            }
            return cm5Var.g(cls);
        }
        op opVar = this.e;
        opVar.getClass();
        Bundle bundle = this.c;
        Bundle c = opVar.c(str);
        Class[] clsArr = o2a.f;
        o2a a3 = u9f.a(c, bundle);
        p2a p2aVar = new p2a(str, a3);
        p2aVar.a(opVar, s96Var);
        r96 r96Var = ((ca6) s96Var).b;
        if (r96Var == r96.b || r96Var.compareTo(r96.d) >= 0) {
            opVar.g();
        } else {
            s96Var.a(new xe3(s96Var, opVar, b));
        }
        asc b2 = (!isAssignableFrom2 || (application = this.a) == null) ? x2a.b(cls, a2, a3) : x2a.b(cls, a2, application, a3);
        b2.getClass();
        bsc bscVar = b2.a;
        if (bscVar.d) {
            bsc.a(p2aVar);
            return b2;
        }
        synchronized (bscVar.a) {
            autoCloseable = (AutoCloseable) bscVar.b.put("androidx.lifecycle.savedstate.vm.tag", p2aVar);
        }
        bsc.a(autoCloseable);
        return b2;
    }

    @Override // dsc
    public final /* synthetic */ asc f(uk2 uk2Var, x43 x43Var) {
        return n4c.a(this, uk2Var, x43Var);
    }
}
