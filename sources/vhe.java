// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class vhe extends l7e {
    private static final Map zzb = new ConcurrentHashMap();
    protected aue zzc;
    private int zzd;

    public vhe() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = aue.f;
    }

    public static final boolean c(vhe vheVar, boolean z) {
        byte byteValue = ((Byte) vheVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean d = bqe.c.a(vheVar.getClass()).d(vheVar);
        if (z) {
            vheVar.d(2);
        }
        return d;
    }

    public static vhe h(Class cls) {
        Map map = zzb;
        vhe vheVar = (vhe) map.get(cls);
        if (vheVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                vheVar = (vhe) map.get(cls);
            } catch (ClassNotFoundException e) {
                wu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (vheVar != null) {
            return vheVar;
        }
        try {
            vhe vheVar2 = (vhe) ((vhe) fve.a.allocateInstance(cls)).d(6);
            if (vheVar2 != null) {
                map.put(cls, vheVar2);
                return vheVar2;
            }
            trb.a();
            return null;
        } catch (InstantiationException e2) {
            kja.l(e2);
            return null;
        }
    }

    public static Object i(Method method, vhe vheVar, Object... objArr) {
        try {
            return method.invoke(vheVar, objArr);
        } catch (IllegalAccessException e) {
            pfc.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            pfc.h("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static void k(Class cls, vhe vheVar) {
        vheVar.j();
        zzb.put(cls, vheVar);
    }

    @Override // l7e
    public final int b(tqe tqeVar) {
        if (m()) {
            int e = tqeVar.e(this);
            if (e >= 0) {
                return e;
            }
            trb.b(qs9.j(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = tqeVar.e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        trb.b(qs9.j(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int e = bqe.c.a(getClass()).e(this);
            if (e >= 0) {
                return e;
            }
            trb.b(qs9.j(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = bqe.c.a(getClass()).e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        trb.b(qs9.j(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return bqe.c.a(getClass()).b(this, (vhe) obj);
    }

    public final xfe f() {
        return (xfe) d(5);
    }

    public final xfe g() {
        xfe xfeVar = (xfe) d(5);
        if (!xfeVar.a.equals(this)) {
            if (!xfeVar.b.m()) {
                vhe vheVar = (vhe) xfeVar.a.d(4);
                bqe.c.a(vheVar.getClass()).zzg(vheVar, xfeVar.b);
                xfeVar.b = vheVar;
            }
            vhe vheVar2 = xfeVar.b;
            bqe.c.a(vheVar2.getClass()).zzg(vheVar2, this);
        }
        return xfeVar;
    }

    public final int hashCode() {
        if (m()) {
            return bqe.c.a(getClass()).c(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int c = bqe.c.a(getClass()).c(this);
        this.zza = c;
        return c;
    }

    public final void j() {
        this.zzd &= ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final void l() {
        this.zzd = (this.zzd & TLObject.FLAG_31) | ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final boolean m() {
        return (this.zzd & TLObject.FLAG_31) != 0;
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = yoe.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        yoe.c(this, sb, 0);
        return sb.toString();
    }
}
