// default package

import android.content.Context;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class y33 implements d29 {
    public final /* synthetic */ byte a;
    public final nz3 b;

    public /* synthetic */ y33(nz3 nz3Var, byte b) {
        this.a = b;
        this.b = nz3Var;
    }

    @Override // d29
    public final Object get() {
        byte b = this.a;
        nz3 nz3Var = this.b;
        switch (b) {
            case 0:
                return new n17((Context) nz3Var.b, new khe(), new qdf((byte) 28), false, (byte) 26);
            default:
                String packageName = ((Context) nz3Var.b).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                g7d.j("Cannot return null from a non-@Nullable @Provides method");
                return null;
        }
    }
}
