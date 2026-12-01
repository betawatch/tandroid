// default package

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class yr2 implements o19 {
    public final /* synthetic */ byte a;

    public /* synthetic */ yr2(byte b) {
        this.a = b;
    }

    @Override // o19
    public final Object get() {
        switch (this.a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                return ExecutorsRegistrar.a();
            case 2:
                k56 k56Var = ExecutorsRegistrar.a;
                return new hf3(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new w63("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                k56 k56Var2 = ExecutorsRegistrar.a;
                return new hf3(Executors.newCachedThreadPool(new w63("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                k56 k56Var3 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new w63("Firebase Scheduler", 0, null));
            case 5:
            default:
                return null;
        }
    }
}
