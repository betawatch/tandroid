// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class wxe extends yne {
    private static Map<Object, wxe> zzd = new ConcurrentHashMap();
    protected y9f zzb;
    private int zzc;

    public wxe() {
        this.zza = 0;
        this.zzb = y9f.f;
        this.zzc = -1;
    }

    public static Object e(Method method, wxe wxeVar, Object... objArr) {
        try {
            return method.invoke(wxeVar, objArr);
        } catch (IllegalAccessException e) {
            kic.g("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            kic.g("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static wxe f(Class cls) {
        wxe wxeVar = zzd.get(cls);
        if (wxeVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                wxeVar = zzd.get(cls);
            } catch (ClassNotFoundException e) {
                et3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (wxeVar != null) {
            return wxeVar;
        }
        try {
            wxe wxeVar2 = (wxe) ((wxe) raf.a.allocateInstance(cls)).d(6);
            if (wxeVar2 != null) {
                zzd.put(cls, wxeVar2);
                return wxeVar2;
            }
            qmb.c();
            return null;
        } catch (InstantiationException e2) {
            vka.k(e2);
            return null;
        }
    }

    public static void g(Class cls, wxe wxeVar) {
        zzd.put(cls, wxeVar);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [fye, ize] */
    public static ize i() {
        return fye.d;
    }

    @Override // yne
    public final void b(int i) {
        this.zzc = i;
    }

    @Override // yne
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
        n6f n6fVar = n6f.c;
        n6fVar.getClass();
        return n6fVar.a(getClass()).f(this, (wxe) obj);
    }

    public final int h() {
        int i = this.zzc;
        if (i != -1) {
            return i;
        }
        n6f n6fVar = n6f.c;
        n6fVar.getClass();
        int zzb = n6fVar.a(getClass()).zzb(this);
        this.zzc = zzb;
        return zzb;
    }

    public final int hashCode() {
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        n6f n6fVar = n6f.c;
        n6fVar.getClass();
        int g = n6fVar.a(getClass()).g(this);
        this.zza = g;
        return g;
    }

    public final String toString() {
        String obj = super.toString();
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        avd.c(this, sb, 0);
        return sb.toString();
    }
}
