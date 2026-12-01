// default package

import android.content.Context;
import j$.util.function.IntConsumer$-CC;
import java.lang.ref.WeakReference;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class y74 {
    public final WeakReference a;
    public final x74 b;
    public final /* synthetic */ z74 c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.function.IntConsumer, x74] */
    public y74(z74 z74Var, Context context) {
        this.c = z74Var;
        this.a = new WeakReference(context);
        ?? r0 = new IntConsumer() { // from class: x74
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                z74 z74Var2 = y74.this.c;
                if (z74Var2.i0) {
                    return;
                }
                z74Var2.m1(1, 19, Integer.valueOf(i));
            }

            public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                return IntConsumer$-CC.$default$andThen(this, intConsumer);
            }
        };
        this.b = r0;
        context.registerDeviceIdChangeListener(new sf2(z74Var.v.a(z74Var.t, null), (byte) 1), r0);
    }

    public final void a() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.b);
    }
}
