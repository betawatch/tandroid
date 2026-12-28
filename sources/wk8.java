// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wk8 extends hl8 {
    public final au5 a;
    public final /* synthetic */ nl8 b;
    public final /* synthetic */ xa7 c;
    public final /* synthetic */ uu6 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ PhotoViewer g;

    public wk8(PhotoViewer photoViewer, nl8 nl8Var, xa7 xa7Var, uu6 uu6Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = nl8Var;
        this.c = xa7Var;
        this.d = uu6Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.E4.o();
    }

    @Override // hl8, nl8
    public final void L(int i, daf dafVar, boolean z, int i2, int i3, boolean z2) {
        e0(dafVar, z, i2, false, z2);
    }

    @Override // hl8, nl8
    public final ol8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        nl8 nl8Var = this.b;
        if (nl8Var != null) {
            return nl8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override // hl8, nl8
    public final xa7 V() {
        return this.c;
    }

    @Override // hl8, nl8
    public final void c(daf dafVar) {
        uu6 uu6Var = this.d;
        if (uu6Var.w || uu6Var.v || uu6Var.u || dafVar != null || !TextUtils.isEmpty(uu6Var.a)) {
            e0(dafVar, false, 0, true, false);
        }
    }

    public final void e0(daf dafVar, boolean z, int i, boolean z2, boolean z3) {
        PhotoViewer photoViewer = this.g;
        if (photoViewer.n4 != null) {
            pv1 pv1Var = null;
            xa7 xa7Var = this.c;
            xa7 xa7Var2 = z2 ? xa7Var : null;
            uu6 uu6Var = this.d;
            if (xa7Var2 != null && !TextUtils.isEmpty(uu6Var.a)) {
                xa7Var2.y1 = uu6Var.a;
                xa7Var2.z1 = uu6Var.n;
            }
            if (z2 || xa7Var == null) {
                yv1 yv1Var = photoViewer.n4;
                xa7Var = yv1Var.K5;
                pv1Var = yv1Var.I5;
            }
            pv1 pv1Var2 = pv1Var;
            xa7 xa7Var3 = xa7Var;
            if (!uu6Var.b) {
                xa7 xa7Var4 = xa7Var2;
                if (uu6Var.h != null) {
                    j5 accountInstance = photoViewer.n4.getAccountInstance();
                    String str = uu6Var.h;
                    String str2 = uu6Var.c;
                    long a = photoViewer.n4.a();
                    yv1 yv1Var2 = photoViewer.n4;
                    vfa.Y(accountInstance, str, str2, null, a, xa7Var3, yv1Var2.q4, pv1Var2, uu6Var.n, uu6Var.r, null, uu6Var.x, xa7Var4, dafVar, z, i, z3, uu6Var.a, yv1Var2.h7(), 0L, 0L, photoViewer.n4.t7(), photoViewer.n4.D5);
                    return;
                }
                if (uu6Var.I != null) {
                    j5 accountInstance2 = photoViewer.n4.getAccountInstance();
                    String str3 = uu6Var.I;
                    String str4 = uu6Var.c;
                    long a2 = photoViewer.n4.a();
                    yv1 yv1Var3 = photoViewer.n4;
                    vfa.Y(accountInstance2, str3, str4, null, a2, xa7Var3, yv1Var3.q4, pv1Var2, uu6Var.n, uu6Var.r, null, uu6Var.x, xa7Var4, dafVar, z, i, z3, uu6Var.a, yv1Var3.h7(), 0L, 0L, photoViewer.n4.t7(), photoViewer.n4.D5);
                    return;
                }
                return;
            }
            yv1 yv1Var4 = photoViewer.n4;
            if (dafVar != null) {
                j5 accountInstance3 = yv1Var4.getAccountInstance();
                String str5 = uu6Var.I;
                long a3 = photoViewer.n4.a();
                yv1 yv1Var5 = photoViewer.n4;
                xa7 xa7Var5 = yv1Var5.q4;
                ArrayList arrayList = uu6Var.n;
                xa7 xa7Var6 = xa7Var2;
                int i2 = uu6Var.x;
                boolean z4 = uu6Var.M;
                vfa.a0(i2, i, a3, 0L, 0L, photoViewer.n4.t7(), accountInstance3, pv1Var2, xa7Var3, xa7Var5, xa7Var6, photoViewer.n4.D5, yv1Var5.h7(), dafVar, uu6Var.a, str5, null, arrayList, null, null, z, z3, z4);
                return;
            }
            xa7 xa7Var7 = xa7Var2;
            j5 accountInstance4 = yv1Var4.getAccountInstance();
            String str6 = uu6Var.I;
            long a4 = photoViewer.n4.a();
            yv1 yv1Var6 = photoViewer.n4;
            xa7 xa7Var8 = yv1Var6.q4;
            ArrayList arrayList2 = uu6Var.n;
            int i3 = uu6Var.x;
            boolean z5 = uu6Var.M;
            vfa.a0(i3, i, a4, 0L, 0L, photoViewer.n4.t7(), accountInstance4, pv1Var2, xa7Var3, xa7Var8, xa7Var7, photoViewer.n4.D5, yv1Var6.h7(), null, uu6Var.a, str6, null, arrayList2, null, null, z, z3, z5);
        }
    }

    @Override // hl8, nl8
    public final boolean h() {
        return false;
    }

    @Override // hl8, nl8
    public final au5 k(int i) {
        return this.a;
    }

    @Override // hl8, nl8
    public final boolean o() {
        return this.b != null && this.e;
    }

    @Override // hl8, nl8
    public final boolean q() {
        return this.b != null && this.f;
    }
}
