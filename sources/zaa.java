// default package

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zaa implements j3d {
    public final Application a;
    public final i3d b;
    public final Bundle c;
    public final cg6 d;
    public final pq e;

    public zaa(Application application, yaa yaaVar, Bundle bundle) {
        i3d i3dVar;
        this.e = yaaVar.g();
        this.d = yaaVar.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            i3dVar = i3d.d;
            if (i3dVar == null) {
                i3dVar = new i3d(application);
                i3d.d = i3dVar;
            }
        } else {
            i3dVar = new i3d(null);
        }
        this.b = i3dVar;
    }

    @Override // j3d
    public final g3d h(Class cls, d73 d73Var) {
        AutoCloseable autoCloseable;
        Application application;
        d73Var.getClass();
        String str = (String) d73Var.b(twf.e);
        if (str == null) {
            qac.g("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        byte b = 1;
        byte b2 = 0;
        if (d73Var.b(h4e.a) != null && d73Var.b(h4e.b) != null) {
            Application application2 = (Application) d73Var.b(i3d.e);
            boolean isAssignableFrom = dn.class.isAssignableFrom(cls);
            Constructor a = (!isAssignableFrom || application2 == null) ? aba.a(cls, aba.b) : aba.a(cls, aba.a);
            return a == null ? this.b.h(cls, d73Var) : (!isAssignableFrom || application2 == null) ? aba.b(cls, a, h4e.a(d73Var)) : aba.b(cls, a, application2, h4e.a(d73Var));
        }
        if (this.d == null) {
            qac.g("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        cg6 cg6Var = this.d;
        if (cg6Var == null) {
            bid.c("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean isAssignableFrom2 = dn.class.isAssignableFrom(cls);
        Constructor a2 = (!isAssignableFrom2 || this.a == null) ? aba.a(cls, aba.b) : aba.a(cls, aba.a);
        if (a2 == null) {
            if (this.a != null) {
                return this.b.a(cls);
            }
            k3d k3dVar = k3d.b;
            if (k3dVar == null) {
                k3dVar = new k3d(b2);
                k3d.b = k3dVar;
            }
            return k3dVar.a(cls);
        }
        pq pqVar = this.e;
        pqVar.getClass();
        Bundle bundle = this.c;
        Bundle c = pqVar.c(str);
        Class[] clsArr = raa.f;
        raa a3 = rlf.a(c, bundle);
        saa saaVar = new saa(str, a3);
        saaVar.a(pqVar, cg6Var);
        bg6 bg6Var = ((mg6) cg6Var).b;
        if (bg6Var == bg6.b || bg6Var.compareTo(bg6.d) >= 0) {
            pqVar.g();
        } else {
            cg6Var.a(new th3(cg6Var, pqVar, b));
        }
        g3d b3 = (!isAssignableFrom2 || (application = this.a) == null) ? aba.b(cls, a2, a3) : aba.b(cls, a2, application, a3);
        b3.getClass();
        h3d h3dVar = b3.a;
        if (h3dVar.d) {
            h3d.a(saaVar);
            return b3;
        }
        synchronized (h3dVar.a) {
            autoCloseable = (AutoCloseable) h3dVar.b.put("androidx.lifecycle.savedstate.vm.tag", saaVar);
        }
        h3d.a(autoCloseable);
        return b3;
    }

    @Override // j3d
    public final /* synthetic */ g3d t(ym2 ym2Var, d73 d73Var) {
        return bxb.a(this, ym2Var, d73Var);
    }
}
