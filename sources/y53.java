// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class y53 implements uc9 {
    public final /* synthetic */ byte a;
    public final v9 b;

    public /* synthetic */ y53(v9 v9Var, byte b) {
        this.a = b;
        this.b = v9Var;
    }

    @Override // uc9
    public final Object get() {
        byte b = this.a;
        v9 v9Var = this.b;
        switch (b) {
            case 0:
                return new p97((Context) v9Var.a, new r9d(), new ipf((byte) 29), false, (byte) 29);
            default:
                String packageName = ((Context) v9Var.a).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                ild.c("Cannot return null from a non-@Nullable @Provides method");
                return null;
        }
    }
}
