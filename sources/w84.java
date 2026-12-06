// default package

import android.content.Context;
import j$.util.function.IntConsumer$-CC;
import java.lang.ref.WeakReference;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class w84 {
    public final WeakReference a;
    public final v84 b;
    public final /* synthetic */ x84 c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.function.IntConsumer, v84] */
    public w84(x84 x84Var, Context context) {
        this.c = x84Var;
        this.a = new WeakReference(context);
        ?? r0 = new IntConsumer() { // from class: v84
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                x84 x84Var2 = w84.this.c;
                if (x84Var2.i0) {
                    return;
                }
                x84Var2.m1(1, 19, Integer.valueOf(i));
            }

            public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                return IntConsumer$-CC.$default$andThen(this, intConsumer);
            }
        };
        this.b = r0;
        context.registerDeviceIdChangeListener(new kg2(x84Var.v.a(x84Var.t, null), (byte) 1), r0);
    }

    public final void a() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.b);
    }
}
