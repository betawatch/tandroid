// default package

import android.content.Context;
import android.os.Build;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.Set;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class yf3 implements vq5, wq5 {
    public final ee6 a;
    public final Context b;
    public final vc9 c;
    public final Set d;
    public final Executor e;

    public yf3(Context context, String str, Set set, vc9 vc9Var, Executor executor) {
        this.a = new ee6(new mu2(context, str, (byte) 1));
        this.d = set;
        this.e = executor;
        this.c = vc9Var;
        this.b = context;
    }

    public final synchronized int a() {
        long currentTimeMillis = System.currentTimeMillis();
        yq5 yq5Var = (yq5) this.a.get();
        if (!yq5Var.g(currentTimeMillis)) {
            return 1;
        }
        yq5Var.e();
        return 3;
    }

    public final Task b() {
        if (Build.VERSION.SDK_INT >= 24 ? gj0.k(this.b) : true) {
            return Tasks.call(this.e, new xf3(this, (byte) 0));
        }
        return Tasks.forResult("");
    }

    public final void c() {
        if (this.d.size() <= 0) {
            Tasks.forResult(null);
            return;
        }
        if (Build.VERSION.SDK_INT >= 24 ? gj0.k(this.b) : true) {
            Tasks.call(this.e, new xf3(this, (byte) 1));
        } else {
            Tasks.forResult(null);
        }
    }
}
