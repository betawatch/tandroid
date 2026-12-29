// default package

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class yd3 implements gm5, hm5 {
    public final h96 a;
    public final Context b;
    public final f79 c;
    public final Set d;
    public final Executor e;

    public yd3(Context context, String str, Set set, f79 f79Var, Executor executor) {
        this.a = new h96(new ts2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = f79Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        jm5 jm5Var = (jm5) this.a.get();
        if (!jm5Var.g(currentTimeMillis)) {
            return 1;
        }
        jm5Var.e();
        return 3;
    }

    public final Task b() {
        if (Build.VERSION.SDK_INT >= 24 ? kj0.k(this.b) : true) {
            return Tasks.call(this.e, new xd3(this, (byte) 0));
        }
        return Tasks.forResult("");
    }

    public final void c() {
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24 ? kj0.k(this.b) : true) {
            Tasks.call(this.e, new xd3(this, (byte) 1));
        } else {
            Tasks.forResult(null);
        }
    }
}
