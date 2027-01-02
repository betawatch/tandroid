// default package

import android.os.Looper;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class xk6 {
    public static final dg5 a;

    static {
        Object obj;
        int i = web.a;
        try {
            System.getProperty("kotlinx.coroutines.fast.service.loader");
        } catch (SecurityException unused) {
        }
        try {
            byte b = 1;
            Iterator it = Arrays.asList(new ll()).iterator();
            it.getClass();
            Iterator it2 = q7a.a(new zs2(new r7a(it, b))).iterator();
            if (it2.hasNext()) {
                Object next = it2.next();
                if (it2.hasNext()) {
                    ((ll) next).getClass();
                    do {
                        ((ll) it2.next()).getClass();
                    } while (it2.hasNext());
                }
                obj = next;
            } else {
                obj = null;
            }
            if (((ll) obj) == null) {
                fce.b("Module with the Main dispatcher is missing. Add dependency providing the Main dispatcher, e.g. 'kotlinx-coroutines-android' and ensure it has the same version as 'kotlinx-coroutines-core'");
                return;
            }
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper != null) {
                a = new dg5(eg5.a(mainLooper), false);
            } else {
                fce.b("The main looper is not available");
            }
        } catch (Throwable th) {
            throw new ServiceConfigurationError(th.getMessage(), th);
        }
    }
}
