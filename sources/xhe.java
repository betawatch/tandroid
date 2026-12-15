// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public abstract class xhe extends n7e {
    private static final Map zzb = new ConcurrentHashMap();
    protected cue zzc;
    private int zzd;

    public xhe() {
        this.zza = 0;
        this.zzd = -1;
        this.zzc = cue.f;
    }

    public static final boolean c(xhe xheVar, boolean z) {
        byte byteValue = ((Byte) xheVar.d(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean d = dqe.c.a(xheVar.getClass()).d(xheVar);
        if (z) {
            xheVar.d(2);
        }
        return d;
    }

    public static xhe h(Class cls) {
        Map map = zzb;
        xhe xheVar = (xhe) map.get(cls);
        if (xheVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                xheVar = (xhe) map.get(cls);
            } catch (ClassNotFoundException e) {
                wu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (xheVar != null) {
            return xheVar;
        }
        try {
            xhe xheVar2 = (xhe) ((xhe) hve.a.allocateInstance(cls)).d(6);
            if (xheVar2 != null) {
                map.put(cls, xheVar2);
                return xheVar2;
            }
            vrb.a();
            return null;
        } catch (InstantiationException e2) {
            mja.l(e2);
            return null;
        }
    }

    public static Object i(Method method, xhe xheVar, Object... objArr) {
        try {
            return method.invoke(xheVar, objArr);
        } catch (IllegalAccessException e) {
            rfc.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            rfc.h("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static void k(Class cls, xhe xheVar) {
        xheVar.j();
        zzb.put(cls, xheVar);
    }

    @Override // n7e
    public final int b(vqe vqeVar) {
        if (m()) {
            int e = vqeVar.e(this);
            if (e >= 0) {
                return e;
            }
            vrb.b(ss9.j(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = vqeVar.e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        vrb.b(ss9.j(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public abstract Object d(int i);

    public final int e() {
        if (m()) {
            int e = dqe.c.a(getClass()).e(this);
            if (e >= 0) {
                return e;
            }
            vrb.b(ss9.j(e, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd & ConnectionsManager.DEFAULT_DATACENTER_ID;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int e2 = dqe.c.a(getClass()).e(this);
        if (e2 >= 0) {
            this.zzd = (this.zzd & TLObject.FLAG_31) | e2;
            return e2;
        }
        vrb.b(ss9.j(e2, "serialized size must be non-negative, was "));
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return dqe.c.a(getClass()).b(this, (xhe) obj);
    }

    public final zfe f() {
        return (zfe) d(5);
    }

    public final zfe g() {
        zfe zfeVar = (zfe) d(5);
        if (!zfeVar.a.equals(this)) {
            if (!zfeVar.b.m()) {
                xhe xheVar = (xhe) zfeVar.a.d(4);
                dqe.c.a(xheVar.getClass()).zzg(xheVar, zfeVar.b);
                zfeVar.b = xheVar;
            }
            xhe xheVar2 = zfeVar.b;
            dqe.c.a(xheVar2.getClass()).zzg(xheVar2, this);
        }
        return zfeVar;
    }

    public final int hashCode() {
        if (m()) {
            return dqe.c.a(getClass()).c(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int c = dqe.c.a(getClass()).c(this);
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
        char[] cArr = ape.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        ape.c(this, sb, 0);
        return sb.toString();
    }
}
