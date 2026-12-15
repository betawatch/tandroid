// default package

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class yg0 implements qz2, n03, Serializable {
    private final qz2 completion;

    public yg0(qz2 qz2Var) {
        this.completion = qz2Var;
    }

    public qz2 create(qz2 qz2Var) {
        qz2Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public n03 getCallerFrame() {
        qz2 qz2Var = this.completion;
        if (qz2Var instanceof n03) {
            return (n03) qz2Var;
        }
        return null;
    }

    public final qz2 getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int i;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        bc3 bc3Var = (bc3) getClass().getAnnotation(bc3.class);
        String str2 = null;
        if (bc3Var == null) {
            return null;
        }
        int v = bc3Var.v();
        if (v > 1) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: 1, got " + v + ". Please update the Kotlin standard library.").toString());
        }
        try {
            Field declaredField = getClass().getDeclaredField("label");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(this);
            Integer num = obj instanceof Integer ? (Integer) obj : null;
            i = (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            i = -1;
        }
        int i2 = i >= 0 ? bc3Var.l()[i] : -1;
        on7 on7Var = qqd.b;
        on7 on7Var2 = qqd.a;
        if (on7Var == null) {
            try {
                on7 on7Var3 = new on7(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                qqd.b = on7Var3;
                on7Var = on7Var3;
            } catch (Exception unused2) {
                qqd.b = on7Var2;
                on7Var = on7Var2;
            }
        }
        if (on7Var != on7Var2 && (method = on7Var.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = on7Var.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
            Method method3 = on7Var.c;
            Object invoke3 = method3 != null ? method3.invoke(invoke2, null) : null;
            if (invoke3 instanceof String) {
                str2 = (String) invoke3;
            }
        }
        if (str2 == null) {
            str = bc3Var.c();
        } else {
            str = str2 + '/' + bc3Var.c();
        }
        return new StackTraceElement(str, bc3Var.m(), bc3Var.f(), i2);
    }

    public Object invokeSuspend(Object obj) {
        c9f.b(obj);
        return ojc.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // qz2
    public final void resumeWith(Object obj) {
        while (true) {
            yg0 yg0Var = this;
            qz2 qz2Var = yg0Var.completion;
            qz2Var.getClass();
            try {
                obj = yg0Var.invokeSuspend(obj);
                if (obj == m03.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new bn9(th);
            }
            yg0Var.releaseIntercepted();
            if (!(qz2Var instanceof yg0)) {
                qz2Var.resumeWith(obj);
                return;
            }
            this = qz2Var;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb.append(stackTraceElement);
        return sb.toString();
    }

    public qz2 create(Object obj, qz2 qz2Var) {
        qz2Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
