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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class wf2 implements r22 {
    public final /* synthetic */ x22 a;
    public final /* synthetic */ TL_stories.TL_premium_boostsStatus b;
    public final /* synthetic */ stb c;
    public final /* synthetic */ vu2 d;
    public final /* synthetic */ long e;
    public final /* synthetic */ ci1 f;
    public final /* synthetic */ yi1 h;

    public wf2(x22 x22Var, TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus, stb stbVar, vu2 vu2Var, long j, ci1 ci1Var, yi1 yi1Var) {
        this.a = x22Var;
        this.b = tL_premium_boostsStatus;
        this.c = stbVar;
        this.d = vu2Var;
        this.e = j;
        this.f = ci1Var;
        this.h = yi1Var;
    }

    @Override // r22
    public final void e0(Object obj) {
        vf2 vf2Var = new vf2(obj, null, true, (byte) 1);
        vf2Var.X1 = this.b;
        vf2Var.a.a = this.c;
        vf2Var.r1 = this.d;
        vf2Var.h1(this.e);
        vf2Var.K1 = new uf2(this.a, this.f, (byte) 1);
        zg0 zg0Var = new zg0();
        zg0Var.a = true;
        zg0Var.e = true;
        this.h.showAsSheet(vf2Var, zg0Var);
    }

    @Override // r22
    public final void n(p1 p1Var) {
        p1Var.run();
    }

    @Override // r22
    public final void t0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        x22 x22Var = this.a;
        try {
            HashMap<Object, Object> selectedPhotos = x22Var.p1.getSelectedPhotos();
            if (selectedPhotos.isEmpty()) {
                return;
            }
            ms6 ms6Var = (ms6) selectedPhotos.values().iterator().next();
            String str = ms6Var.h;
            if (str == null) {
                str = ms6Var.I;
            }
            if (str != null) {
                File file = new File(qe4.A(4), Utilities.b.nextInt() + ".jpg");
                Point d1 = pl.d1();
                Bitmap H = dr5.H(str, null, (float) d1.x, (float) d1.y, true);
                H.compress(Bitmap.CompressFormat.JPEG, 87, new FileOutputStream(file));
                vf2 vf2Var = new vf2(new p2d(file, file, ""), H, false, (byte) 0);
                vf2Var.X1 = this.b;
                vf2Var.a.a = this.c;
                vf2Var.r1 = this.d;
                vf2Var.H1 = false;
                vf2Var.G1 = false;
                vf2Var.p1 = 0.2f;
                vf2Var.h1(this.e);
                vf2Var.K1 = new uf2(x22Var, this.f, (byte) 0);
                zg0 zg0Var = new zg0();
                zg0Var.a = true;
                zg0Var.e = true;
                this.h.showAsSheet(vf2Var, zg0Var);
                x22Var.dismiss();
            }
        } catch (Throwable th) {
            ve4.g(th, true);
        }
    }

    @Override // r22
    public final boolean x() {
        return false;
    }

    @Override // r22
    public final boolean z0() {
        System.currentTimeMillis();
        return true;
    }

    @Override // r22
    public final void R() {
    }

    @Override // r22
    public final void b0() {
    }

    @Override // r22
    public final void p0(TLRPC.User user) {
    }

    @Override // r22
    public final void f0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }
}
