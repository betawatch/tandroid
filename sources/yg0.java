// default package

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public abstract class yg0 implements nz2, k03, Serializable {
    private final nz2 completion;

    public yg0(nz2 nz2Var) {
        this.completion = nz2Var;
    }

    public nz2 create(nz2 nz2Var) {
        nz2Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    @Override // k03
    public k03 getCallerFrame() {
        nz2 nz2Var = this.completion;
        if (nz2Var instanceof k03) {
            return (k03) nz2Var;
        }
        return null;
    }

    public final nz2 getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int i;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        wb3 wb3Var = (wb3) getClass().getAnnotation(wb3.class);
        String str2 = null;
        if (wb3Var == null) {
            return null;
        }
        int v = wb3Var.v();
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
        int i2 = i >= 0 ? wb3Var.l()[i] : -1;
        so7 so7Var = ztd.b;
        so7 so7Var2 = ztd.a;
        if (so7Var == null) {
            try {
                so7 so7Var3 = new so7(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                ztd.b = so7Var3;
                so7Var = so7Var3;
            } catch (Exception unused2) {
                ztd.b = so7Var2;
                so7Var = so7Var2;
            }
        }
        if (so7Var != so7Var2 && (method = so7Var.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = so7Var.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
            Method method3 = so7Var.c;
            Object invoke3 = method3 != null ? method3.invoke(invoke2, null) : null;
            if (invoke3 instanceof String) {
                str2 = (String) invoke3;
            }
        }
        if (str2 == null) {
            str = wb3Var.c();
        } else {
            str = str2 + '/' + wb3Var.c();
        }
        return new StackTraceElement(str, wb3Var.m(), wb3Var.f(), i2);
    }

    public Object invokeSuspend(Object obj) {
        icf.b(obj);
        return emc.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // nz2
    public final void resumeWith(Object obj) {
        while (true) {
            yg0 yg0Var = this;
            nz2 nz2Var = yg0Var.completion;
            nz2Var.getClass();
            try {
                obj = yg0Var.invokeSuspend(obj);
                if (obj == j03.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new ap9(th);
            }
            yg0Var.releaseIntercepted();
            if (!(nz2Var instanceof yg0)) {
                nz2Var.resumeWith(obj);
                return;
            }
            this = nz2Var;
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

    public nz2 create(Object obj, nz2 nz2Var) {
        nz2Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
