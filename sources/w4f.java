// default package

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class w4f implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xla b;

    public /* synthetic */ w4f(xla xlaVar, byte b) {
        this.a = b;
        this.b = xlaVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
        }
        return this.b.a();
    }
}
