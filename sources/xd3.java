// default package

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class xd3 implements em5, fm5 {
    public final d96 a;
    public final Context b;
    public final n59 c;
    public final Set d;
    public final Executor e;

    public xd3(Context context, String str, Set set, n59 n59Var, Executor executor) {
        this.a = new d96(new ss2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = n59Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        hm5 hm5Var = (hm5) this.a.get();
        if (!hm5Var.g(currentTimeMillis)) {
            return 1;
        }
        hm5Var.e();
        return 3;
    }

    public final Task b() {
        if (Build.VERSION.SDK_INT >= 24 ? kj0.k(this.b) : true) {
            return Tasks.call(this.e, new wd3(this, (byte) 0));
        }
        return Tasks.forResult("");
    }

    public final void c() {
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24 ? kj0.k(this.b) : true) {
            Tasks.call(this.e, new wd3(this, (byte) 1));
        } else {
            Tasks.forResult(null);
        }
    }
}
