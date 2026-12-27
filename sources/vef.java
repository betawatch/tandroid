// default package

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class vef extends cef {
    public final lnd b;
    public final TaskCompletionSource c;
    public final mlb d;

    public vef(int i, lnd lndVar, TaskCompletionSource taskCompletionSource, mlb mlbVar) {
        super(i);
        this.c = taskCompletionSource;
        this.b = lndVar;
        this.d = mlbVar;
        if (i == 2 && lndVar.b) {
            po6.j("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override // xef
    public final void a(Status status) {
        this.c.trySetException(this.d.e(status));
    }

    @Override // xef
    public final void b(RuntimeException runtimeException) {
        this.c.trySetException(runtimeException);
    }

    @Override // xef
    public final void c(l8b l8bVar, boolean z) {
        Boolean valueOf = Boolean.valueOf(z);
        Map map = (Map) l8bVar.c;
        TaskCompletionSource taskCompletionSource = this.c;
        map.put(taskCompletionSource, valueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new x5b(l8bVar, taskCompletionSource));
    }

    @Override // xef
    public final void d(udf udfVar) {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            this.b.c(udfVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(xef.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override // cef
    public final ig4[] f(udf udfVar) {
        return this.b.a;
    }

    @Override // cef
    public final boolean g(udf udfVar) {
        return this.b.b;
    }

    @Override // cef
    public final int h(udf udfVar) {
        return this.b.c;
    }
}
