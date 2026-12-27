// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xtd extends st8 {
    public final /* synthetic */ t17 a;
    public final /* synthetic */ ytd b;

    public xtd(ytd ytdVar, t17 t17Var) {
        this.b = ytdVar;
        this.a = t17Var;
    }

    @Override // st8, yt8
    public final void L(int i, sje sjeVar, boolean z, int i2, int i3, boolean z2) {
        jud judVar = this.b.a;
        t17 t17Var = this.a;
        if (t17Var.h != null) {
            File file = new File(hk4.B(4), Utilities.b.nextInt() + ".jpg");
            Point f1 = an.f1();
            Bitmap H = nz5.H(t17Var.h, null, (float) f1.x, (float) f1.y, true);
            try {
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            File file2 = new File(t17Var.h);
            judVar.G1 = new h3f(file2, file2, "");
            judVar.H1 = H;
            judVar.g2 = 0;
            judVar.C0.requestLayout();
            judVar.o1(false);
            judVar.B1 = null;
            judVar.v1();
        }
    }

    @Override // st8, yt8
    public final boolean y() {
        return false;
    }
}
