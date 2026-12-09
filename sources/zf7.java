// default package

import j$.util.function.Consumer$-CC;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class zf7 implements Consumer {
    public final /* synthetic */ xi7 a;
    public final /* synthetic */ long b;

    public /* synthetic */ zf7(xi7 xi7Var, long j) {
        this.a = xi7Var;
        this.b = j;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        xi7 xi7Var = this.a;
        xi7Var.getClass();
        bm.f3(new qd7(xi7Var, (ArrayList) obj, this.b, (byte) 2));
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }
}
