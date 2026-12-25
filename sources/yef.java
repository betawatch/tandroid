// default package

import android.content.Context;
import com.google.android.gms.tasks.TaskExecutors;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class yef {
    public static void a(String str, ec6 ec6Var, dc6 dc6Var) {
        b(str, ec6Var, dc6Var, false);
    }

    public static void b(String str, ec6 ec6Var, dc6 dc6Var, boolean z) {
        if (z) {
            try {
                Context context = a.b;
                synchronized (rt7.b) {
                    try {
                        rt7.d(context, TaskExecutors.MAIN_THREAD);
                    } finally {
                    }
                }
            } catch (IllegalStateException e) {
                if (!z) {
                    b(str, ec6Var, dc6Var, true);
                    return;
                } else {
                    dc6Var.j(e);
                    rk4.g(e, false);
                    return;
                }
            } catch (Exception e2) {
                dc6Var.j(e2);
                rk4.g(e2, true);
                return;
            } catch (Throwable th) {
                dc6Var.j(null);
                rk4.g(th, false);
                return;
            }
        }
        cff.a().d(str).addOnSuccessListener(new w55((Object) ec6Var, (byte) 24)).addOnFailureListener(new w55((Object) dc6Var, (byte) 25));
    }
}
