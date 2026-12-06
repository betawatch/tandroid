// default package

import android.app.Application;
import android.os.Bundle;
import java.lang.reflect.Constructor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class y0a implements opc {
    public final Application a;
    public final npc b;
    public final Bundle c;
    public final m76 d;
    public final gp e;

    public y0a(Application application, x0a x0aVar, Bundle bundle) {
        npc npcVar;
        this.e = x0aVar.g();
        this.d = x0aVar.m();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            npcVar = npc.H;
            if (npcVar == null) {
                npcVar = new npc(application);
                npc.H = npcVar;
            }
        } else {
            npcVar = new npc(null);
        }
        this.b = npcVar;
    }

    @Override // opc
    public final lpc e(Class cls, g43 g43Var) {
        AutoCloseable autoCloseable;
        Application application;
        g43Var.getClass();
        String str = (String) g43Var.b(lcf.e);
        if (str == null) {
            fpb.c("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
            return null;
        }
        byte b = 1;
        if (g43Var.b(ypd.a) != null && g43Var.b(ypd.b) != null) {
            Application application2 = (Application) g43Var.b(npc.I);
            boolean isAssignableFrom = vl.class.isAssignableFrom(cls);
            Constructor a = (!isAssignableFrom || application2 == null) ? z0a.a(cls, z0a.b) : z0a.a(cls, z0a.a);
            return a == null ? this.b.e(cls, g43Var) : (!isAssignableFrom || application2 == null) ? z0a.b(cls, a, ypd.a(g43Var)) : z0a.b(cls, a, application2, ypd.a(g43Var));
        }
        if (this.d == null) {
            fpb.c("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            return null;
        }
        m76 m76Var = this.d;
        if (m76Var == null) {
            lec.f("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
            return null;
        }
        boolean isAssignableFrom2 = vl.class.isAssignableFrom(cls);
        Constructor a2 = (!isAssignableFrom2 || this.a == null) ? z0a.a(cls, z0a.b) : z0a.a(cls, z0a.a);
        if (a2 == null) {
            if (this.a != null) {
                return this.b.h(cls);
            }
            zj5 zj5Var = zj5.F;
            if (zj5Var == null) {
                zj5Var = new zj5((byte) 29);
                zj5.F = zj5Var;
            }
            return zj5Var.h(cls);
        }
        gp gpVar = this.e;
        gpVar.getClass();
        Bundle bundle = this.c;
        Bundle c = gpVar.c(str);
        Class[] clsArr = q0a.f;
        q0a a3 = z6f.a(c, bundle);
        r0a r0aVar = new r0a(str, a3);
        r0aVar.a(gpVar, m76Var);
        l76 l76Var = ((w76) m76Var).b;
        if (l76Var == l76.b || l76Var.compareTo(l76.d) >= 0) {
            gpVar.g();
        } else {
            m76Var.a(new ge3(m76Var, gpVar, b));
        }
        lpc b2 = (!isAssignableFrom2 || (application = this.a) == null) ? z0a.b(cls, a2, a3) : z0a.b(cls, a2, application, a3);
        b2.getClass();
        mpc mpcVar = b2.a;
        if (mpcVar.d) {
            mpc.a(r0aVar);
            return b2;
        }
        synchronized (mpcVar.a) {
            autoCloseable = (AutoCloseable) mpcVar.b.put("androidx.lifecycle.savedstate.vm.tag", r0aVar);
        }
        mpc.a(autoCloseable);
        return b2;
    }

    @Override // opc
    public final /* synthetic */ lpc i(ek2 ek2Var, g43 g43Var) {
        return pvb.a(this, ek2Var, g43Var);
    }
}
