// default package

import j$.util.concurrent.ConcurrentHashMap;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.util.Map;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public abstract class xy4 extends p3 {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, xy4> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected rjc unknownFields;

    public xy4() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = rjc.f;
    }

    public static xy4 d(Class cls) {
        xy4 xy4Var = defaultInstanceMap.get(cls);
        if (xy4Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                xy4Var = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                tu3.f("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (xy4Var != null) {
            return xy4Var;
        }
        try {
            xy4 xy4Var2 = (xy4) ((xy4) ckc.a.allocateInstance(cls)).c(6);
            if (xy4Var2 != null) {
                defaultInstanceMap.put(cls, xy4Var2);
                return xy4Var2;
            }
            irb.a();
            return null;
        } catch (InstantiationException e2) {
            gja.l(e2);
            return null;
        }
    }

    public static Object e(Method method, xy4 xy4Var, Object... objArr) {
        try {
            return method.invoke(xy4Var, objArr);
        } catch (IllegalAccessException e) {
            gfc.h("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            gfc.h("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static final boolean f(xy4 xy4Var, boolean z) {
        byte byteValue = ((Byte) xy4Var.c(1)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        q59 q59Var = q59.c;
        q59Var.getClass();
        boolean d = q59Var.a(xy4Var.getClass()).d(xy4Var);
        if (z) {
            xy4Var.c(2);
        }
        return d;
    }

    public static void j(Class cls, xy4 xy4Var) {
        xy4Var.h();
        defaultInstanceMap.put(cls, xy4Var);
    }

    @Override // p3
    public final int a(z2a z2aVar) {
        int g;
        int g2;
        if (g()) {
            if (z2aVar == null) {
                q59 q59Var = q59.c;
                q59Var.getClass();
                g2 = q59Var.a(getClass()).g(this);
            } else {
                g2 = z2aVar.g(this);
            }
            if (g2 >= 0) {
                return g2;
            }
            irb.b(ms9.j(g2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & ConnectionsManager.DEFAULT_DATACENTER_ID) != Integer.MAX_VALUE) {
            return i & ConnectionsManager.DEFAULT_DATACENTER_ID;
        }
        if (z2aVar == null) {
            q59 q59Var2 = q59.c;
            q59Var2.getClass();
            g = q59Var2.a(getClass()).g(this);
        } else {
            g = z2aVar.g(this);
        }
        k(g);
        return g;
    }

    @Override // p3
    public final void b(jn2 jn2Var) {
        q59 q59Var = q59.c;
        q59Var.getClass();
        z2a a = q59Var.a(getClass());
        ui9 ui9Var = jn2Var.a;
        if (ui9Var == null) {
            ui9Var = new ui9();
            Charset charset = wx5.a;
            ui9Var.a = jn2Var;
            jn2Var.a = ui9Var;
        }
        a.i(this, ui9Var);
    }

    public abstract Object c(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        q59 q59Var = q59.c;
        q59Var.getClass();
        return q59Var.a(getClass()).e(this, (xy4) obj);
    }

    public final boolean g() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public final void h() {
        this.memoizedSerializedSize &= ConnectionsManager.DEFAULT_DATACENTER_ID;
    }

    public final int hashCode() {
        if (g()) {
            q59 q59Var = q59.c;
            q59Var.getClass();
            return q59Var.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        q59 q59Var2 = q59.c;
        q59Var2.getClass();
        int f = q59Var2.a(getClass()).f(this);
        this.memoizedHashCode = f;
        return f;
    }

    public final xy4 i() {
        return (xy4) c(4);
    }

    public final void k(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = (this.memoizedSerializedSize & Integer.MIN_VALUE) | (i & ConnectionsManager.DEFAULT_DATACENTER_ID);
        } else {
            irb.b(ms9.j(i, "serialized size must be non-negative, was "));
        }
    }

    public final String toString() {
        String obj = super.toString();
        char[] cArr = ka7.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(obj);
        ka7.c(this, sb, 0);
        return sb.toString();
    }
}
