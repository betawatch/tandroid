// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vac extends wt8 {
    public final /* synthetic */ a27 a;
    public final /* synthetic */ wac b;

    public vac(wac wacVar, a27 a27Var) {
        this.b = wacVar;
        this.a = a27Var;
    }

    @Override // wt8, cu8
    public final void L(int i, n0d n0dVar, boolean z, int i2, int i3, boolean z2) {
        hbc hbcVar = this.b.a;
        a27 a27Var = this.a;
        if (a27Var.h != null) {
            File file = new File(ok4.B(4), Utilities.b.nextInt() + ".jpg");
            Point f1 = cn.f1();
            Bitmap H = wz5.H(a27Var.h, null, (float) f1.x, (float) f1.y, true);
            try {
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(a27Var.h);
            hbcVar.G1 = new akd(file2, file2, "");
            hbcVar.H1 = H;
            hbcVar.g2 = 0;
            hbcVar.C0.requestLayout();
            hbcVar.o1(false);
            hbcVar.B1 = null;
            hbcVar.v1();
        }
    }

    @Override // wt8, cu8
    public final boolean y() {
        return false;
    }
}
