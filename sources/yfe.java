// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class yfe extends o5e {
    private static final Map zzb = new ConcurrentHashMap();
    protected dse zzc;
    private int zzd;

    public yfe() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = dse.f;
    }

    public static final boolean c(yfe yfeVar, boolean z) {
        byte byteValue = ((Byte) yfeVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean e = eoe.c.a(yfeVar.getClass()).e(yfeVar);
        if (z) {
            yfeVar.d(2);
        }
        return e;
    }

    public static yfe h(Class cls) {
        Map map = zzb;
        yfe yfeVar = (yfe) map.get(cls);
        if (yfeVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                yfeVar = (yfe) map.get(cls);
            } catch (ClassNotFoundException e) {
                hu3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (yfeVar != null) {
            return yfeVar;
        }
        try {
            yfe yfeVar2 = (yfe) ((yfe) ite.a.allocateInstance(cls)).d(6);
            if (yfeVar2 != null) {
                map.put(cls, yfeVar2);
                return yfeVar2;
            }
            bqb.b();
            return null;
        } catch (InstantiationException e2) {
            zma.k(e2);
            return null;
        }
    }

    public static Object i(Method method, yfe yfeVar, Object... objArr) {
        try {
            return method.invoke(yfeVar, objArr);
        } catch (IllegalAccessException e) {
            ffc.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            ffc.g("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static void k(Class cls, yfe yfeVar) {
        yfeVar.j();
        zzb.put(cls, yfeVar);
    }

    @Override // o5e
    public final int b(woe woeVar) {
        if (m()) {
            int f = woeVar.f(this);
            if (f >= 0) {
                return f;
            }
            bqb.d(op9.k(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int f2 = woeVar.f(this);
        if (f2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | f2;
            return f2;
        }
        bqb.d(op9.k(f2, "serialized size must be non-negative, was "));
        return 0;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int f = eoe.c.a(getClass()).f(this);
            if (f >= 0) {
                return f;
            }
            bqb.d(op9.k(f, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int f2 = eoe.c.a(getClass()).f(this);
        if (f2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | f2;
            return f2;
        }
        bqb.d(op9.k(f2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return eoe.c.a(getClass()).c(this, (yfe) obj);
    }

    public final aee f() {
        return (aee) d(5);
    }

    public final aee g() {
        aee aeeVar = (aee) d(5);
        if (!aeeVar.a.equals(this)) {
            if (!aeeVar.b.m()) {
                yfe yfeVar = (yfe) aeeVar.a.d(4);
                eoe.c.a(yfeVar.getClass()).zzg(yfeVar, aeeVar.b);
                aeeVar.b = yfeVar;
            }
            yfe yfeVar2 = aeeVar.b;
            eoe.c.a(yfeVar2.getClass()).zzg(yfeVar2, this);
        }
        return aeeVar;
    }

    public final int hashCode() {
        if (m()) {
            return eoe.c.a(getClass()).d(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int d = eoe.c.a(getClass()).d(this);
        this.zza = d;
        return d;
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
        char[] cArr = bne.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        bne.c(this, sb, 0);
        return sb.toString();
    }
}
