// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xl9 extends ImageReceiver {
    public final /* synthetic */ byte Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xl9(View view, byte b) {
        super(view);
        this.Q1 = b;
    }

    @Override // org.telegram.messenger.ImageReceiver
    public final boolean g0(Drawable drawable, String str, int i, boolean z, int i2) {
        switch (this.Q1) {
            case 0:
                if (drawable instanceof vj9) {
                    ((vj9) drawable).J(0, false, true);
                }
                return super.g0(drawable, str, i, z, i2);
            default:
                boolean g0 = super.g0(drawable, str, i, z, i2);
                if (g0 && (drawable instanceof vj9)) {
                    vj9 vj9Var = (vj9) drawable;
                    vj9Var.J(0, false, true);
                    vj9Var.stop();
                }
                return g0;
        }
    }
}
