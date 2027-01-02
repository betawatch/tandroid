// default package

import android.graphics.RectF;
import java.util.function.IntSupplier;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xr8 implements IntSupplier {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fq7 b;

    public /* synthetic */ xr8(fq7 fq7Var, byte b) {
        this.a = b;
        this.b = fq7Var;
    }

    @Override // java.util.function.IntSupplier
    public final int getAsInt() {
        byte b = this.a;
        fq7 fq7Var = this.b;
        switch (b) {
            case 0:
                RectF rectF = ProfileActivity.o7;
                du8 du8Var = ((ProfileActivity) fq7Var).g1;
                if (du8Var == null || !du8Var.c) {
                    return 0;
                }
                return du8Var.f;
            default:
                return im2.f(((vq9) fq7Var).X, -1290001879, 1375731712);
        }
    }
}
