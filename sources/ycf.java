// default package

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ycf implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vsa b;

    public /* synthetic */ ycf(vsa vsaVar, byte b) {
        this.a = b;
        this.b = vsaVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
        }
        return this.b.a();
    }
}
