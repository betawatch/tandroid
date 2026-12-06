// default package

import android.os.AsyncTask;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zgd {
    public if6 a;
    public boolean b = false;
    public boolean c = false;
    public boolean d = true;
    public boolean e = false;
    public Executor f;
    public volatile gy g;
    public volatile gy h;
    public final Semaphore i;
    public final Set j;

    public zgd(SignInHubActivity signInHubActivity, Set set) {
        signInHubActivity.getApplicationContext();
        this.i = new Semaphore(0);
        this.j = set;
    }

    public final void a() {
        if (this.h != null || this.g == null) {
            return;
        }
        this.g.getClass();
        if (this.f == null) {
            this.f = AsyncTask.THREAD_POOL_EXECUTOR;
        }
        gy gyVar = this.g;
        Executor executor = this.f;
        if (gyVar.b == 1) {
            gyVar.b = 2;
            executor.execute(gyVar.a);
            return;
        }
        int F = er8.F(gyVar.b);
        if (F == 1) {
            fpb.c("Cannot execute task: the task is already running.");
        } else if (F != 2) {
            fpb.c("We should never reach this state");
        } else {
            fpb.c("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
    }

    public final boolean b() {
        if (this.g == null) {
            return false;
        }
        boolean z = this.b;
        if (!z) {
            if (z) {
                c();
            } else {
                this.e = true;
            }
        }
        gy gyVar = this.h;
        gy gyVar2 = this.g;
        if (gyVar != null) {
            gyVar2.getClass();
            this.g = null;
            return false;
        }
        gyVar2.getClass();
        gy gyVar3 = this.g;
        gyVar3.c.set(true);
        boolean cancel = gyVar3.a.cancel(false);
        if (cancel) {
            this.h = this.g;
        }
        this.g = null;
        return cancel;
    }

    public final void c() {
        b();
        this.g = new gy(this);
        a();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        Class<?> cls = getClass();
        sb.append(cls.getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(cls)));
        sb.append(" id=0}");
        return sb.toString();
    }
}
