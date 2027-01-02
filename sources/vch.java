// default package

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ServiceConfigurationError;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class vch {
    public static final Object a(uw2 uw2Var, Object obj, Object obj2, bt4 bt4Var, iw2 iw2Var) {
        Object c = arg.c(uw2Var, obj2);
        try {
            qoa qoaVar = new qoa(iw2Var, uw2Var);
            oef.a(2, bt4Var);
            Object invoke = bt4Var.invoke(obj, qoaVar);
            arg.a(uw2Var, c);
            if (invoke == dx2.a) {
                iw2Var.getClass();
            }
            return invoke;
        } catch (Throwable th) {
            arg.a(uw2Var, c);
            throw th;
        }
    }

    public static sah b() {
        String str;
        ClassLoader classLoader = vch.class.getClassLoader();
        if (sah.class.equals(sah.class)) {
            str = "com.google.protobuf.BlazeGeneratedExtensionRegistryLiteLoader";
        } else {
            if (!sah.class.getPackage().equals(vch.class.getPackage())) {
                ld6.l(sah.class.getName());
                return null;
            }
            str = sah.class.getPackage().getName() + ".BlazeGenerated" + sah.class.getSimpleName() + "Loader";
        }
        try {
            try {
                try {
                    sr2.t(Class.forName(str, true, classLoader).getConstructor(null).newInstance(null));
                    throw null;
                } catch (IllegalAccessException e) {
                    throw new IllegalStateException(e);
                } catch (InstantiationException e2) {
                    throw new IllegalStateException(e2);
                }
            } catch (NoSuchMethodException e3) {
                throw new IllegalStateException(e3);
            } catch (InvocationTargetException e4) {
                throw new IllegalStateException(e4);
            }
        } catch (ClassNotFoundException unused) {
            try {
                Iterator it = Arrays.asList(new vch[0]).iterator();
                ArrayList arrayList = new ArrayList();
                while (it.hasNext()) {
                    try {
                        if (it.next() == null) {
                            throw null;
                        }
                        throw new ClassCastException();
                    } catch (ServiceConfigurationError e5) {
                        Logger.getLogger(h9h.class.getName()).logp(Level.SEVERE, "com.google.protobuf.GeneratedExtensionRegistryLoader", "load", "Unable to load ".concat(sah.class.getSimpleName()), (Throwable) e5);
                    }
                }
                if (arrayList.size() == 1) {
                    return (sah) arrayList.get(0);
                }
                if (arrayList.size() == 0) {
                    return null;
                }
                try {
                    return (sah) sah.class.getMethod("combine", Collection.class).invoke(null, arrayList);
                } catch (IllegalAccessException e6) {
                    d7a.q(e6);
                    return null;
                } catch (NoSuchMethodException e7) {
                    d7a.q(e7);
                    return null;
                } catch (InvocationTargetException e8) {
                    d7a.q(e8);
                    return null;
                }
            } catch (Throwable th) {
                throw new ServiceConfigurationError(th.getMessage(), th);
            }
        }
    }
}
