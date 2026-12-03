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
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class vf2 implements q22 {
    public final /* synthetic */ w22 a;
    public final /* synthetic */ TL_stories.TL_premium_boostsStatus b;
    public final /* synthetic */ stb c;
    public final /* synthetic */ uu2 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ bi1 f;
    public final /* synthetic */ xi1 h;

    public vf2(w22 w22Var, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, stb stbVar, uu2 uu2Var, long j, bi1 bi1Var, xi1 xi1Var) {
        this.a = w22Var;
        this.b = tL_premium_boostsStatus;
        this.c = stbVar;
        this.d = uu2Var;
        this.e = j;
        this.f = bi1Var;
        this.h = xi1Var;
    }

    @Override // q22
    public final void e0(Object obj) {
        uf2 uf2Var = new uf2(obj, null, true, (byte) 1);
        uf2Var.X1 = this.b;
        uf2Var.a.a = this.c;
        uf2Var.r1 = this.d;
        uf2Var.h1(this.e);
        uf2Var.K1 = new tf2(this.a, this.f, (byte) 1);
        yg0 yg0Var = new yg0();
        yg0Var.a = true;
        yg0Var.e = true;
        this.h.showAsSheet(uf2Var, yg0Var);
    }

    @Override // q22
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    @Override // q22
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        w22 w22Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = w22Var.p1.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            ls6 ls6Var = (ls6) selectedPhotos.values().iterator().next();
            String str = ls6Var.h;
            if (str == null) {
                str = ls6Var.I;
            }
            if (str != null) {
                File file = new File(qe4.A(4), Utilities.b.nextInt() + ".jpg");
                Point c1 = ol.c1();
                Bitmap H = cr5.H(str, null, (float) c1.x, (float) c1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                uf2 uf2Var = new uf2(new p2d(file, file, ""), H, false, (byte) 0);
                uf2Var.X1 = this.b;
                uf2Var.a.a = this.c;
                uf2Var.r1 = this.d;
                uf2Var.H1 = false;
                uf2Var.G1 = false;
                uf2Var.p1 = 0.2f;
                uf2Var.h1(this.e);
                uf2Var.K1 = new tf2(w22Var, this.f, (byte) 0);
                yg0 yg0Var = new yg0();
                yg0Var.a = true;
                yg0Var.e = true;
                this.h.showAsSheet(uf2Var, yg0Var);
                w22Var.dismiss();
            }
        } catch (Throwable th) {
            ve4.g(th, true);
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
