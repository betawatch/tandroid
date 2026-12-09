// default package

import android.os.StrictMode;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import java.util.Collections;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class vs2 implements g59 {
    public final /* synthetic */ byte a;

    public /* synthetic */ vs2(byte b) {
        this.a = b;
    }

    @Override // g59
    public final Object get() {
        switch (this.a) {
            case 0:
                return Collections.EMPTY_SET;
            case 1:
                return ExecutorsRegistrar.a();
            case 2:
                b86 b86Var = ExecutorsRegistrar.a;
                return new lg3(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), new z73("Firebase Lite", 0, new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build())), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 3:
                b86 b86Var2 = ExecutorsRegistrar.a;
                return new lg3(Executors.newCachedThreadPool(new z73("Firebase Blocking", 11, null)), (ScheduledExecutorService) ExecutorsRegistrar.d.get());
            case 4:
                b86 b86Var3 = ExecutorsRegistrar.a;
                return Executors.newSingleThreadScheduledExecutor(new z73("Firebase Scheduler", 0, null));
            case 5:
            default:
                return null;
        }
    }
}
