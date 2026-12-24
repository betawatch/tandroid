// default package

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class xd3 implements om5, pm5 {
    public final m96 a;
    public final Context b;
    public final x79 c;
    public final Set d;
    public final Executor e;

    public xd3(Context context, String str, Set set, x79 x79Var, Executor executor) {
        this.a = new m96(new ft2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = x79Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        rm5 rm5Var = (rm5) this.a.get();
        if (!rm5Var.g(currentTimeMillis)) {
            return 1;
        }
        rm5Var.e();
        return 3;
    }

    public final Task b() {
        if (Build.VERSION.SDK_INT >= 24 ? ui0.k(this.b) : true) {
            return Tasks.call(this.e, new wd3(this, (byte) 0));
        }
        return Tasks.forResult("");
    }

    public final void c() {
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24 ? ui0.k(this.b) : true) {
            Tasks.call(this.e, new wd3(this, (byte) 1));
        } else {
            Tasks.forResult(null);
        }
    }
}
