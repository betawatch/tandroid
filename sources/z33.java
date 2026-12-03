// default package

import android.content.Context;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class z33 implements e29 {
    public final /* synthetic */ byte a;
    public final oz3 b;

    public /* synthetic */ z33(oz3 oz3Var, byte b) {
        this.a = b;
        this.b = oz3Var;
    }

    @Override // e29
    public final Object get() {
        byte b = this.a;
        oz3 oz3Var = this.b;
        switch (b) {
            case 0:
                return new p17((Context) oz3Var.b, new khe(), new qdf((byte) 28), false, (byte) 26);
            default:
                String packageName = ((Context) oz3Var.b).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                h7d.j("Cannot return null from a non-@Nullable @Provides method");
                return null;
        }
    }
}
