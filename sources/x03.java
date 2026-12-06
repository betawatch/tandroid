// default package

import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class x03 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ Throwable b;
    public final /* synthetic */ Thread c;
    public final /* synthetic */ md1 d;
    public final /* synthetic */ z03 e;

    public x03(z03 z03Var, long j, Throwable th, Thread thread, md1 md1Var) {
        this.e = z03Var;
        this.a = j;
        this.b = th;
        this.c = thread;
        this.d = md1Var;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        long j = this.a;
        long j2 = j / 1000;
        z03 z03Var = this.e;
        String e = z03Var.e();
        if (e == null) {
            Log.e("FirebaseCrashlytics", "Tried to write a fatal exception while no session was open.", null);
            return Tasks.forResult(null);
        }
        z03Var.c.w();
        kha khaVar = z03Var.m;
        String concat = "Persisting fatal event for session ".concat(e);
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", concat, null);
        }
        khaVar.g(this.b, this.c, "crash", new l74(e, j2, g54.a), true);
        try {
            if (!new File((File) z03Var.g.c, ".ae" + j).createNewFile()) {
                throw new IOException("Create new file failed.");
            }
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Could not create app exception marker file.", e2);
        }
        md1 md1Var = this.d;
        z03Var.a(false, md1Var, false);
        z03Var.b(new v61().a, Boolean.FALSE);
        if (!z03Var.b.a()) {
            return Tasks.forResult(null);
        }
        Task task = ((TaskCompletionSource) ((AtomicReference) md1Var.h).get()).getTask();
        j23 j23Var = (j23) z03Var.e.b;
        in6 in6Var = new in6();
        in6Var.a = this;
        return task.onSuccessTask(j23Var, in6Var);
    }
}
