// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public abstract class xxe extends zne {
    private static Map<Object, xxe> zzd = new ConcurrentHashMap();
    protected z9f zzb;
    private int zzc;

    public xxe() {
        this.zza = 0;
        this.zzb = z9f.f;
        this.zzc = -1;
    }

    public static Object e(Method method, xxe xxeVar, Object... objArr) {
        try {
            return method.invoke(xxeVar, objArr);
        } catch (IllegalAccessException e) {
            nic.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            nic.g("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static xxe f(Class cls) {
        xxe xxeVar = zzd.get(cls);
        if (xxeVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                xxeVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                dt3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (xxeVar != null) {
            return xxeVar;
        }
        try {
            xxe xxeVar2 = (xxe) ((xxe) saf.a.allocateInstance(cls)).d(6);
            if (xxeVar2 != null) {
                zzd.put(cls, xxeVar2);
                return xxeVar2;
            }
            rmb.c();
            return null;
        } catch (InstantiationException e2) {
            wka.k(e2);
            return null;
        }
    }

    public static void g(Class cls, xxe xxeVar) {
        zzd.put(cls, xxeVar);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [gye, jze] */
    public static jze i() {
        return gye.d;
    }

    @Override // zne
    public final void b(int i) {
        this.zzc = i;
    }

    @Override // zne
    public final int c() {
        return this.zzc;
    }

    public abstract Object d(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        o6f o6fVar = o6f.c;
        o6fVar.getClass();
        return o6fVar.a(getClass()).f(this, (xxe) obj);
    }

    public final int h() {
        int i = this.zzc;
        if (i != -1) {
            return i;
        }
        o6f o6fVar = o6f.c;
        o6fVar.getClass();
        int zzb = o6fVar.a(getClass()).zzb(this);
        this.zzc = zzb;
        return zzb;
    }

    public final int hashCode() {
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        o6f o6fVar = o6f.c;
        o6fVar.getClass();
        int g = o6fVar.a(getClass()).g(this);
        this.zza = g;
        return g;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        bvd.c(this, sb, 0);
        return sb.toString();
    }
}
