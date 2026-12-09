// default package

import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class yg0 implements gz2, d03, Serializable {
    private final gz2 completion;

    public yg0(gz2 gz2Var) {
        this.completion = gz2Var;
    }

    public gz2 create(gz2 gz2Var) {
        gz2Var.getClass();
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public d03 getCallerFrame() {
        gz2 gz2Var = this.completion;
        if (gz2Var instanceof d03) {
            return (d03) gz2Var;
        }
        return null;
    }

    public final gz2 getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        int i;
        String str;
        Method method;
        Object invoke;
        Method method2;
        Object invoke2;
        pb3 pb3Var = (pb3) getClass().getAnnotation(pb3.class);
        String str2 = null;
        if (pb3Var == null) {
            return null;
        }
        int v = pb3Var.v();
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
        int i2 = i >= 0 ? pb3Var.l()[i] : -1;
        an7 an7Var = tod.b;
        an7 an7Var2 = tod.a;
        if (an7Var == null) {
            try {
                an7 an7Var3 = new an7(Class.class.getDeclaredMethod("getModule", null), getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod("name", null));
                tod.b = an7Var3;
                an7Var = an7Var3;
            } catch (Exception unused2) {
                tod.b = an7Var2;
                an7Var = an7Var2;
            }
        }
        if (an7Var != an7Var2 && (method = an7Var.a) != null && (invoke = method.invoke(getClass(), null)) != null && (method2 = an7Var.b) != null && (invoke2 = method2.invoke(invoke, null)) != null) {
            Method method3 = an7Var.c;
            Object invoke3 = method3 != null ? method3.invoke(invoke2, null) : null;
            if (invoke3 instanceof String) {
                str2 = (String) invoke3;
            }
        }
        if (str2 == null) {
            str = pb3Var.c();
        } else {
            str = str2 + '/' + pb3Var.c();
        }
        return new StackTraceElement(str, pb3Var.m(), pb3Var.f(), i2);
    }

    public Object invokeSuspend(Object obj) {
        f7f.b(obj);
        return whc.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // gz2
    public final void resumeWith(Object obj) {
        while (true) {
            yg0 yg0Var = this;
            gz2 gz2Var = yg0Var.completion;
            gz2Var.getClass();
            try {
                obj = yg0Var.invokeSuspend(obj);
                if (obj == c03.a) {
                    return;
                }
            } catch (Throwable th) {
                obj = new cm9(th);
            }
            yg0Var.releaseIntercepted();
            if (!(gz2Var instanceof yg0)) {
                gz2Var.resumeWith(obj);
                return;
            }
            this = gz2Var;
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

    public gz2 create(Object obj, gz2 gz2Var) {
        gz2Var.getClass();
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public void releaseIntercepted() {
    }
}
