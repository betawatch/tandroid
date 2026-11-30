// default package

import android.content.Context;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class x0e extends n23 {
    public final rh7 b;

    public x0e(rh7 rh7Var) {
        super((byte) 4);
        this.b = rh7Var;
    }

    @Override // n23
    public final Object a(Object obj) {
        kn5 kn5Var = (kn5) obj;
        Context b = this.b.b();
        g15.b.getClass();
        return new xje(kn5Var, z15.a(b) >= 204700000 ? new krc(b, kn5Var) : new r31(b, kn5Var), zcf.c());
    }
}
