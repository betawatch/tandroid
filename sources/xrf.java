// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class xrf extends lqf {
    private static final Map zzb = new ConcurrentHashMap();
    protected euf zzc;
    private int zzd;

    public xrf() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = euf.e;
    }

    public static fsf b(fsf fsfVar) {
        int size = fsfVar.size();
        return fsfVar.zzg(size == 0 ? 10 : size << 1);
    }

    public static Object c(Method method, xrf xrfVar, Object... objArr) {
        try {
            return method.invoke(xrfVar, objArr);
        } catch (IllegalAccessException e) {
            lec.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            lec.g("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static void e(Class cls, xrf xrfVar) {
        xrfVar.d();
        zzb.put(cls, xrfVar);
    }

    public static xrf k(Class cls) {
        Map map = zzb;
        xrf xrfVar = (xrf) map.get(cls);
        if (xrfVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                xrfVar = (xrf) map.get(cls);
            } catch (ClassNotFoundException e) {
                du3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (xrfVar != null) {
            return xrfVar;
        }
        try {
            xrf xrfVar2 = (xrf) ((xrf) iuf.a.allocateInstance(cls)).h(6, null);
            if (xrfVar2 != null) {
                map.put(cls, xrfVar2);
                return xrfVar2;
            }
            fpb.b();
            return null;
        } catch (InstantiationException e2) {
            dma.k(e2);
            return null;
        }
    }

    @Override // lqf
    public final int a(vtf vtfVar) {
        if (g()) {
            int e = vtfVar.e(this);
            if (e >= 0) {
                return e;
            }
            fpb.c(to9.k(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = vtfVar.e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        fpb.c(to9.k(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final void d() {
        this.zzd &= ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return stf.c.a(getClass()).b(this, (xrf) obj);
    }

    public final void f() {
        this.zzd = (this.zzd & TLObject.FLAG_31) | ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final boolean g() {
        return (this.zzd & TLObject.FLAG_31) != 0;
    }

    public abstract Object h(int i, xrf xrfVar);

    public final int hashCode() {
        if (g()) {
            return stf.c.a(getClass()).f(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int f = stf.c.a(getClass()).f(this);
        this.zza = f;
        return f;
    }

    public final int i() {
        if (g()) {
            int e = stf.c.a(getClass()).e(this);
            if (e >= 0) {
                return e;
            }
            fpb.c(to9.k(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = stf.c.a(getClass()).e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        fpb.c(to9.k(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final wrf j() {
        return (wrf) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = gtf.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        gtf.c(this, sb, 0);
        return sb.toString();
    }
}
