// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public abstract class v4g extends j3g {
    private static final Map zzb = new ConcurrentHashMap();
    protected c7g zzc;
    private int zzd;

    public v4g() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = c7g.e;
    }

    public static d5g b(d5g d5gVar) {
        int size = d5gVar.size();
        return d5gVar.zzg(size == 0 ? 10 : size << 1);
    }

    public static Object c(Method method, v4g v4gVar, Object... objArr) {
        try {
            return method.invoke(v4gVar, objArr);
        } catch (IllegalAccessException e) {
            nhc.k("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            nhc.k("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static void e(Class cls, v4g v4gVar) {
        v4gVar.d();
        zzb.put(cls, v4gVar);
    }

    public static v4g k(Class cls) {
        Map map = zzb;
        v4g v4gVar = (v4g) map.get(cls);
        if (v4gVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                v4gVar = (v4g) map.get(cls);
            } catch (ClassNotFoundException e) {
                au3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (v4gVar != null) {
            return v4gVar;
        }
        try {
            v4g v4gVar2 = (v4g) ((v4g) g7g.a.allocateInstance(cls)).h(6, null);
            if (v4gVar2 != null) {
                map.put(cls, v4gVar2);
                return v4gVar2;
            }
            wzb.a();
            return null;
        } catch (InstantiationException e2) {
            ffa.o(e2);
            return null;
        }
    }

    @Override // j3g
    public final int a(t6g t6gVar) {
        if (g()) {
            int d = t6gVar.d(this);
            if (d >= 0) {
                return d;
            }
            wzb.b(le9.l(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = t6gVar.d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | d2;
            return d2;
        }
        wzb.b(le9.l(d2, "serialized size must be non-negative, was "));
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
        return q6g.c.a(getClass()).b(this, (v4g) obj);
    }

    public final void f() {
        this.zzd = (this.zzd & TLObject.FLAG_31) | ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final boolean g() {
        return (this.zzd & TLObject.FLAG_31) != 0;
    }

    public abstract Object h(int i, v4g v4gVar);

    public final int hashCode() {
        if (g()) {
            return q6g.c.a(getClass()).e(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int e = q6g.c.a(getClass()).e(this);
        this.zza = e;
        return e;
    }

    public final int i() {
        if (g()) {
            int d = q6g.c.a(getClass()).d(this);
            if (d >= 0) {
                return d;
            }
            wzb.b(le9.l(d, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int d2 = q6g.c.a(getClass()).d(this);
        if (d2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | d2;
            return d2;
        }
        wzb.b(le9.l(d2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final u4g j() {
        return (u4g) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = e6g.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        e6g.c(this, sb, 0);
        return sb.toString();
    }
}
