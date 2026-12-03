// default package

import android.graphics.Bitmap;
import android.graphics.Point;
import android.text.Editable;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class xf2 implements q22 {
    public final /* synthetic */ eg2 a;

    public xf2(eg2 eg2Var) {
        this.a = eg2Var;
    }

    @Override // q22
    public final void e0(Object obj) {
        uf2 uf2Var = new uf2(obj, null, true, (byte) 3);
        eg2 eg2Var = this.a;
        uf2Var.X1 = eg2Var.U1;
        uf2Var.h1(eg2Var.q1.a());
        uf2Var.K1 = new wf2(this, 1 == true ? 1 : 0);
        eg2Var.L0(uf2Var);
    }

    @Override // q22
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // q22
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        eg2 eg2Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = eg2Var.N1.p1.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            ks6 ks6Var = (ks6) selectedPhotos.values().iterator().next();
            String str = ks6Var.h;
            if (str == null) {
                str = ks6Var.I;
            }
            if (str != null) {
                File file = new File(pe4.A(4), Utilities.b.nextInt() + ".jpg");
                Point c1 = ol.c1();
                Bitmap H = br5.H(str, null, (float) c1.x, (float) c1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                uf2 uf2Var = new uf2(new o2d(file, file, ""), H, false, (byte) 2);
                uf2Var.X1 = eg2Var.U1;
                uf2Var.H1 = false;
                uf2Var.G1 = false;
                uf2Var.p1 = 0.2f;
                uf2Var.h1(eg2Var.q1.a());
                uf2Var.K1 = new wf2(this, 0 == true ? 1 : 0);
                eg2Var.L0(uf2Var);
            }
        } catch (Throwable th) {
            ue4.g(th, true);
        }
    }

    @Override // q22
    public final boolean x() {
        return false;
    }

    @Override // q22
    public final boolean z0() {
        System.currentTimeMillis();
        return true;
    }

    @Override // q22
    public final void R() {
    }

    @Override // q22
    public final void b0() {
    }

    @Override // q22
    public final void p0(TLRPC.User user) {
    }

    @Override // q22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
