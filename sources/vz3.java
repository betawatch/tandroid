// default package

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class vz3 extends jte {
    public final /* synthetic */ jte a;
    public final /* synthetic */ ThreadPoolExecutor b;

    public vz3(jte jteVar, ThreadPoolExecutor threadPoolExecutor) {
        this.a = jteVar;
        this.b = threadPoolExecutor;
    }

    @Override // jte
    public final void a(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.a(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // jte
    public final void b(t7d t7dVar) {
        ThreadPoolExecutor threadPoolExecutor = this.b;
        try {
            this.a.b(t7dVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
