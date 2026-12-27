// default package

import android.app.Application;
import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zne extends boe {
    public static zne d;
    public static final vqh e = new vqh(29);
    public final Application c;

    public zne(Application application) {
        super((byte) 0);
        this.c = application;
    }

    @Override // boe
    public final xne a(Class cls) {
        Application application = this.c;
        if (application != null) {
            return b(cls, application);
        }
        y5f.c("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        return null;
    }

    public final xne b(Class cls, Application application) {
        if (!bn.class.isAssignableFrom(cls)) {
            return izg.a(cls);
        }
        try {
            xne xneVar = (xne) cls.getConstructor(Application.class).newInstance(application);
            xneVar.getClass();
            return xneVar;
        } catch (IllegalAccessException e2) {
            jv9.c("Cannot create an instance of ", cls, e2);
            return null;
        } catch (InstantiationException e3) {
            jv9.c("Cannot create an instance of ", cls, e3);
            return null;
        } catch (NoSuchMethodException e4) {
            jv9.c("Cannot create an instance of ", cls, e4);
            return null;
        } catch (InvocationTargetException e5) {
            jv9.c("Cannot create an instance of ", cls, e5);
            return null;
        }
    }

    @Override // boe, aoe
    public final xne o(Class cls, x63 x63Var) {
        x63Var.getClass();
        if (this.c != null) {
            return a(cls);
        }
        Application application = (Application) x63Var.b(e);
        if (application != null) {
            return b(cls, application);
        }
        if (!bn.class.isAssignableFrom(cls)) {
            return izg.a(cls);
        }
        po6.j("CreationExtras must have an application by `APPLICATION_KEY`");
        return null;
    }
}
