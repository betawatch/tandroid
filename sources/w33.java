// default package

import android.content.Context;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class w33 implements m59 {
    public final /* synthetic */ byte a;
    public final t9 b;

    public /* synthetic */ w33(t9 t9Var, byte b) {
        this.a = b;
        this.b = t9Var;
    }

    @Override // m59
    public final Object get() {
        byte b = this.a;
        t9 t9Var = this.b;
        switch (b) {
            case 0:
                return new bl2(t9Var.a, (Object) new xlf(), (Object) new egi((byte) 29), (byte) 3);
            default:
                return new l2a(l2a.d, (Context) t9Var.a, "com.google.android.datatransport.events");
        }
    }
}
