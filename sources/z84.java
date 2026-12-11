// default package

import android.content.Context;
import j$.util.function.IntConsumer$-CC;
import java.lang.ref.WeakReference;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class z84 {
    public final WeakReference a;
    public final y84 b;
    public final /* synthetic */ a94 c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.function.IntConsumer, y84] */
    public z84(a94 a94Var, Context context) {
        this.c = a94Var;
        this.a = new WeakReference(context);
        ?? r0 = new IntConsumer() { // from class: y84
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                a94 a94Var2 = z84.this.c;
                if (a94Var2.i0) {
                    return;
                }
                a94Var2.m1(1, 19, Integer.valueOf(i));
            }

            public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                return IntConsumer$-CC.$default$andThen(this, intConsumer);
            }
        };
        this.b = r0;
        context.registerDeviceIdChangeListener(new ng2(a94Var.v.a(a94Var.t, null), (byte) 1), r0);
    }

    public final void a() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.b);
    }
}
