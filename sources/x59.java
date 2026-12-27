// default package

import android.graphics.RectF;
import java.util.function.IntSupplier;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x59 implements IntSupplier {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m28 b;

    public /* synthetic */ x59(m28 m28Var, byte b) {
        this.a = b;
        this.b = m28Var;
    }

    @Override // java.util.function.IntSupplier
    public final int getAsInt() {
        byte b = this.a;
        m28 m28Var = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                q89 q89Var = ((ProfileActivity) m28Var).g1;
                if (q89Var == null || !q89Var.c) {
                    return 0;
                }
                return q89Var.f;
            default:
                return fr2.f(((z7a) m28Var).X, -1290001879, 1375731712);
        }
    }
}
