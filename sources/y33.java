// default package

import android.content.Context;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class y33 implements e29 {
    public final /* synthetic */ byte a;
    public final nz3 b;

    public /* synthetic */ y33(nz3 nz3Var, byte b) {
        this.a = b;
        this.b = nz3Var;
    }

    @Override // e29
    public final Object get() {
        byte b = this.a;
        nz3 nz3Var = this.b;
        switch (b) {
            case 0:
                return new o17((Context) nz3Var.b, new lhe(), new rdf((byte) 28), false, (byte) 26);
            default:
                String packageName = ((Context) nz3Var.b).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                h7d.j("Cannot return null from a non-@Nullable @Provides method");
                return null;
        }
    }
}
