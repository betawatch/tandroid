// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class zoh extends mnh {
    private static final Map zzb = new ConcurrentHashMap();
    protected grh zzc;
    private int zzd;

    public zoh() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = grh.e;
    }

    public static hph b(hph hphVar) {
        int size = hphVar.size();
        return hphVar.zzg(size == 0 ? 10 : size << 1);
    }

    public static Object c(Method method, zoh zohVar, Object... objArr) {
        try {
            return method.invoke(zohVar, objArr);
        } catch (IllegalAccessException e) {
            mvd.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            mvd.h("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static void e(Class cls, zoh zohVar) {
        zohVar.d();
        zzb.put(cls, zohVar);
    }

    public static zoh k(Class cls) {
        Map map = zzb;
        zoh zohVar = (zoh) map.get(cls);
        if (zohVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zohVar = (zoh) map.get(cls);
            } catch (ClassNotFoundException e) {
                av3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (zohVar != null) {
            return zohVar;
        }
        try {
            zoh zohVar2 = (zoh) ((zoh) krh.a.allocateInstance(cls)).h(6, null);
            if (zohVar2 != null) {
                map.put(cls, zohVar2);
                return zohVar2;
            }
            ujd.a();
            return null;
        } catch (InstantiationException e2) {
            pfa.r(e2);
            return null;
        }
    }

    @Override // mnh
    public final int a(xqh xqhVar) {
        if (g()) {
            int e = xqhVar.e(this);
            if (e >= 0) {
                return e;
            }
            ujd.b(uwb.i(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = xqhVar.e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        ujd.b(uwb.i(e2, "serialized size must be non-negative, was "));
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
        return uqh.c.a(getClass()).c(this, (zoh) obj);
    }

    public final void f() {
        this.zzd = (this.zzd & TLObject.FLAG_31) | ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final boolean g() {
        return (this.zzd & TLObject.FLAG_31) != 0;
    }

    public abstract Object h(int i, zoh zohVar);

    public final int hashCode() {
        if (g()) {
            return uqh.c.a(getClass()).f(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int f = uqh.c.a(getClass()).f(this);
        this.zza = f;
        return f;
    }

    public final int i() {
        if (g()) {
            int e = uqh.c.a(getClass()).e(this);
            if (e >= 0) {
                return e;
            }
            ujd.b(uwb.i(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = uqh.c.a(getClass()).e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        ujd.b(uwb.i(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final yoh j() {
        return (yoh) h(5, null);
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = iqh.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        iqh.c(this, sb, 0);
        return sb.toString();
    }
}
