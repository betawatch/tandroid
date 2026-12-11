// default package

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class waf implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jra b;

    public /* synthetic */ waf(jra jraVar, byte b) {
        this.a = b;
        this.b = jraVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
        }
        return this.b.a();
    }
}
