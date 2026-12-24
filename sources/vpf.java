// default package

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class vpf implements Callable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f2b b;

    public /* synthetic */ vpf(f2b f2bVar, byte b) {
        this.a = b;
        this.b = f2bVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.a) {
        }
        return this.b.a();
    }
}
