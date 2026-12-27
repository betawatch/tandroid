// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class zr4 implements ie9 {
    public final /* synthetic */ byte a;
    public final zo4 b;

    public /* synthetic */ zr4(zo4 zo4Var, byte b) {
        this.a = b;
        this.b = zo4Var;
    }

    @Override // je9
    public final Object get() {
        byte b = this.a;
        zo4 zo4Var = this.b;
        switch (b) {
            case 0:
                yq4 yq4Var = (yq4) zo4Var.b;
                yq4Var.getClass();
                jsa jsaVar = jsa.a;
                return jsa.a(yq4Var);
            default:
                return new bo6((Context) zo4Var.b);
        }
    }
}
