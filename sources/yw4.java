// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class yw4 extends p3 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, yw4> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected vec unknownFields;

    public yw4() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = vec.f;
    }

    public static yw4 d(Class cls) {
        yw4 yw4Var = defaultInstanceMap.get(cls);
        if (yw4Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                yw4Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                et3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (yw4Var != null) {
            return yw4Var;
        }
        try {
            yw4 yw4Var2 = (yw4) ((yw4) gfc.a.allocateInstance(cls)).c(6);
            if (yw4Var2 != null) {
                defaultInstanceMap.put(cls, yw4Var2);
                return yw4Var2;
            }
            qmb.c();
            return null;
        } catch (InstantiationException e2) {
            vka.k(e2);
            return null;
        }
    }

    public static Object e(Method method, yw4 yw4Var, Object... objArr) {
        try {
            return method.invoke(yw4Var, objArr);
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

    public static final boolean f(yw4 yw4Var, boolean z) {
        byte byteValue = ((Byte) yw4Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        g19 g19Var = g19.c;
        g19Var.getClass();
        boolean d = g19Var.a(yw4Var.getClass()).d(yw4Var);
        if (z) {
            yw4Var.c(2);
        }
        return d;
    }

    public static void j(Class cls, yw4 yw4Var) {
        yw4Var.h();
        defaultInstanceMap.put(cls, yw4Var);
    }

    @Override // p3
    public final int a(yy9 yy9Var) {
        int g;
        int g2;
        if (g()) {
            if (yy9Var == null) {
                g19 g19Var = g19.c;
                g19Var.getClass();
                g2 = g19Var.a(getClass()).g(this);
            } else {
                g2 = yy9Var.g(this);
            }
            if (g2 >= 0) {
                return g2;
            }
            qmb.g(mm9.j(g2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & ConnectionsManager.DEFAULT_DATACENTER_ID) != Integer.MAX_VALUE) {
            return i & ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        if (yy9Var == null) {
            g19 g19Var2 = g19.c;
            g19Var2.getClass();
            g = g19Var2.a(getClass()).g(this);
        } else {
            g = yy9Var.g(this);
        }
        k(g);
        return g;
    }

    @Override // p3
    public final void b(am2 am2Var) {
        g19 g19Var = g19.c;
        g19Var.getClass();
        yy9 a = g19Var.a(getClass());
        m25 m25Var = am2Var.a;
        if (m25Var == null) {
            m25Var = new m25(am2Var);
        }
        a.i(this, m25Var);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        g19 g19Var = g19.c;
        g19Var.getClass();
        return g19Var.a(getClass()).e(this, (yw4) obj);
    }

    public final boolean g() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public final void h() {
        this.memoizedSerializedSize &= ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final int hashCode() {
        if (g()) {
            g19 g19Var = g19.c;
            g19Var.getClass();
            return g19Var.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        g19 g19Var2 = g19.c;
        g19Var2.getClass();
        int f = g19Var2.a(getClass()).f(this);
        this.memoizedHashCode = f;
        return f;
    }

    public final yw4 i() {
        return (yw4) c(4);
    }

    public final void k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & Integer.MIN_VALUE) | (i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        } else {
            qmb.g(mm9.j(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = n77.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        n77.c(this, sb, 0);
        return sb.toString();
    }
}
