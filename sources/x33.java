// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class x33 implements e79 {
    public final /* synthetic */ byte a;
    public final t9 b;

    public /* synthetic */ x33(t9 t9Var, byte b) {
        this.a = b;
        this.b = t9Var;
    }

    @Override // e79
    public final Object get() {
        byte b = this.a;
        t9 t9Var = this.b;
        switch (b) {
            case 0:
                return new cl2(t9Var.a, (Object) new rpf(), (Object) new yji((byte) 29), (byte) 3);
            default:
                return new g4a(g4a.d, (Context) t9Var.a, "com.google.android.datatransport.events");
        }
    }
}
