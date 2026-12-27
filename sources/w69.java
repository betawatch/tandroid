// default package

import android.graphics.RectF;
import java.util.function.IntSupplier;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w69 implements IntSupplier {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a38 b;

    public /* synthetic */ w69(a38 a38Var, byte b) {
        this.a = b;
        this.b = a38Var;
    }

    @Override // java.util.function.IntSupplier
    public final int getAsInt() {
        byte b = this.a;
        a38 a38Var = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                p99 p99Var = ((ProfileActivity) a38Var).g1;
                if (p99Var == null || !p99Var.c) {
                    return 0;
                }
                return p99Var.f;
            default:
                return gr2.f(((y8a) a38Var).X, -1290001879, 1375731712);
        }
    }
}
