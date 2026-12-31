// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class w0i extends zqh {
    private static Map<Object, w0i> zzd = new ConcurrentHashMap();
    protected yci zzb;
    private int zzc;

    public w0i() {
        this.zza = 0;
        this.zzb = yci.f;
        this.zzc = -1;
    }

    public static Object e(Method method, w0i w0iVar, Object... objArr) {
        try {
            return method.invoke(w0iVar, objArr);
        } catch (IllegalAccessException e) {
            v8f.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            v8f.h("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static w0i f(Class cls) {
        w0i w0iVar = zzd.get(cls);
        if (w0iVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                w0iVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                lq3.e("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (w0iVar != null) {
            return w0iVar;
        }
        try {
            w0i w0iVar2 = (w0i) ((w0i) rdi.a.allocateInstance(cls)).d(6);
            if (w0iVar2 != null) {
                zzd.put(cls, w0iVar2);
                return w0iVar2;
            }
            une.a();
            return null;
        } catch (InstantiationException e2) {
            qba.p(e2);
            return null;
        }
    }

    public static void g(Class cls, w0i w0iVar) {
        zzd.put(cls, w0iVar);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [f1i, j2i] */
    public static j2i i() {
        return f1i.d;
    }

    @Override // zqh
    public final void b(int i) {
        this.zzc = i;
    }

    @Override // zqh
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
        o9i o9iVar = o9i.c;
        o9iVar.getClass();
        return o9iVar.a(getClass()).d(this, (w0i) obj);
    }

    public final int h() {
        int i = this.zzc;
        if (i != -1) {
            return i;
        }
        o9i o9iVar = o9i.c;
        o9iVar.getClass();
        int zzb = o9iVar.a(getClass()).zzb(this);
        this.zzc = zzb;
        return zzb;
    }

    public final int hashCode() {
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        o9i o9iVar = o9i.c;
        o9iVar.getClass();
        int g = o9iVar.a(getClass()).g(this);
        this.zza = g;
        return g;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        tyg.c(this, sb, 0);
        return sb.toString();
    }
}
