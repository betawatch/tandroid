// default package

import j$.util.function.Consumer$-CC;
import java.util.ArrayList;
import java.util.function.Consumer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ym7 implements Consumer {
    public final /* synthetic */ wp7 a;
    public final /* synthetic */ long b;

    public /* synthetic */ ym7(wp7 wp7Var, long j) {
        this.a = wp7Var;
        this.b = j;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        wp7 wp7Var = this.a;
        wp7Var.getClass();
        an.h3(new ik7(wp7Var, (ArrayList) obj, this.b, (byte) 3));
    }

    public final /* synthetic */ Consumer andThen(Consumer consumer) {
        return Consumer$-CC.$default$andThen(this, consumer);
    }
}
