// default package

import android.content.Context;
import j$.util.function.IntConsumer$-CC;
import java.lang.ref.WeakReference;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class x74 {
    public final WeakReference a;
    public final w74 b;
    public final /* synthetic */ y74 c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.function.IntConsumer, w74] */
    public x74(y74 y74Var, Context context) {
        this.c = y74Var;
        this.a = new WeakReference(context);
        ?? r0 = new IntConsumer() { // from class: w74
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                y74 y74Var2 = x74.this.c;
                if (y74Var2.i0) {
                    return;
                }
                y74Var2.m1(1, 19, Integer.valueOf(i));
            }

            public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                return IntConsumer$-CC.$default$andThen(this, intConsumer);
            }
        };
        this.b = r0;
        context.registerDeviceIdChangeListener(new sf2(y74Var.v.a(y74Var.t, null), (byte) 1), r0);
    }

    public final void a() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.b);
    }
}
