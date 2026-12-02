// default package

import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class zz2 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ Throwable b;
    public final /* synthetic */ Thread c;
    public final /* synthetic */ uc1 d;
    public final /* synthetic */ b03 e;

    public zz2(b03 b03Var, long j, Throwable th, Thread thread, uc1 uc1Var) {
        this.e = b03Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = uc1Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        long j = this.a;
        long j2 = j / 1000;
        b03 b03Var = this.e;
        String e = b03Var.e();
        if (e == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        b03Var.c.B();
        dfa dfaVar = b03Var.m;
        String concat = "Persisting fatal event for session ".concat(e);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        dfaVar.g(this.b, this.c, "crash", new m64(e, j2, g44.a), true);
        try {
            if (!new File((File) b03Var.g.c, ".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e2);
        }
        uc1 uc1Var = this.d;
        b03Var.a(false, uc1Var, false);
        b03Var.b(new d61().a, Boolean.FALSE);
        if (!b03Var.b.a()) {
            return Tasks.forResult(null);
        }
        Task task = ((TaskCompletionSource) ((AtomicReference) uc1Var.h).get()).getTask();
        l13 l13Var = (l13) b03Var.e.b;
        sed sedVar = new sed();
        sedVar.a = this;
        return task.onSuccessTask(l13Var, sedVar);
    }
}
