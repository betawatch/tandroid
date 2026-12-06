// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xxb extends qj8 {
    public final /* synthetic */ ct6 a;
    public final /* synthetic */ yxb b;

    public xxb(yxb yxbVar, ct6 ct6Var) {
        this.b = yxbVar;
        this.a = ct6Var;
    }

    @Override // qj8, wj8
    public final void L(int i, lmc lmcVar, boolean z, int i2, int i3, boolean z2) {
        jyb jybVar = this.b.a;
        ct6 ct6Var = this.a;
        if (ct6Var.h != null) {
            File file = new File(df4.A(4), Utilities.b.nextInt() + ".jpg");
            Point d1 = ul.d1();
            Bitmap H = rr5.H(ct6Var.h, null, (float) d1.x, (float) d1.y, true);
            try {
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(ct6Var.h);
            jybVar.D1 = new l4d(file2, file2, "");
            jybVar.E1 = H;
            jybVar.d2 = 0;
            jybVar.z0.requestLayout();
            jybVar.g1(false);
            jybVar.y1 = null;
            jybVar.n1();
        }
    }

    @Override // qj8, wj8
    public final boolean y() {
        return false;
    }
}
