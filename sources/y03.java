// default package

import android.util.Log;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class y03 implements Callable {
    public final /* synthetic */ long a;
    public final /* synthetic */ z03 b;

    public y03(z03 z03Var, long j) {
        this.b = z03Var;
        this.a = j;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        ez6.j(1, "fatal").putLong("timestamp", this.a);
        ((zj5) this.b.k.a.a).getClass();
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
        return null;
    }
}
