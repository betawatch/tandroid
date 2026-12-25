// default package

import android.content.Context;
import j$.util.function.IntConsumer$-CC;
import java.lang.ref.WeakReference;
import java.util.function.IntConsumer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class xd4 {
    public final WeakReference a;
    public final vd4 b;
    public final /* synthetic */ yd4 c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.function.IntConsumer, vd4] */
    public xd4(yd4 yd4Var, Context context) {
        this.c = yd4Var;
        this.a = new WeakReference(context);
        ?? r0 = new IntConsumer() { // from class: vd4
            @Override // java.util.function.IntConsumer
            public final void accept(int i) {
                yd4 yd4Var2 = xd4.this.c;
                if (yd4Var2.i0) {
                    return;
                }
                yd4Var2.n1(1, 19, Integer.valueOf(i));
            }

            public final /* synthetic */ IntConsumer andThen(IntConsumer intConsumer) {
                return IntConsumer$-CC.$default$andThen(this, intConsumer);
            }
        };
        this.b = r0;
        context.registerDeviceIdChangeListener(new wd4(yd4Var.v.a(yd4Var.t, null), (byte) 0), r0);
    }

    public final void a() {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        context.unregisterDeviceIdChangeListener(this.b);
    }
}
