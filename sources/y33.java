// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class y33 implements l39 {
    public final /* synthetic */ byte a;
    public final su5 b;

    public /* synthetic */ y33(su5 su5Var, byte b) {
        this.a = b;
        this.b = su5Var;
    }

    @Override // l39
    public final Object get() {
        byte b = this.a;
        su5 su5Var = this.b;
        switch (b) {
            case 0:
                return new z17((Context) su5Var.a, new aje(), new fff((byte) 28), false, (byte) 26);
            default:
                String packageName = ((Context) su5Var.a).getPackageName();
                if (packageName != null) {
                    return packageName;
                }
                b8d.i("Cannot return null from a non-@Nullable @Provides method");
                return null;
        }
    }
}
