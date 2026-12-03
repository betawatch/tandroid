// default package

import android.content.Context;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
