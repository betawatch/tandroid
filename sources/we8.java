// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class we8 extends if8 {
    public final hp5 a;
    public final /* synthetic */ of8 b;
    public final /* synthetic */ s67 c;
    public final /* synthetic */ lq6 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ PhotoViewer g;

    public we8(PhotoViewer photoViewer, of8 of8Var, s67 s67Var, lq6 lq6Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = of8Var;
        this.c = s67Var;
        this.d = lq6Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.B4.p();
    }

    @Override // if8, of8
    public final void L(int i, qhc qhcVar, boolean z, int i2, int i3, boolean z2) {
        e0(qhcVar, z, i2, false, z2);
    }

    @Override // if8, of8
    public final pf8 M(s67 s67Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        of8 of8Var = this.b;
        if (of8Var != null) {
            return of8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override // if8, of8
    public final s67 V() {
        return this.c;
    }

    @Override // if8, of8
    public final void c(qhc qhcVar) {
        lq6 lq6Var = this.d;
        if (lq6Var.w || lq6Var.v || lq6Var.u || qhcVar != null || !TextUtils.isEmpty(lq6Var.a)) {
            e0(qhcVar, false, 0, true, false);
        }
    }

    public final void e0(qhc qhcVar, boolean z, int i, boolean z2, boolean z3) {
        PhotoViewer photoViewer = this.g;
        if (photoViewer.k4 != null) {
            ov1 ov1Var = null;
            s67 s67Var = this.c;
            s67 s67Var2 = z2 ? s67Var : null;
            lq6 lq6Var = this.d;
            if (s67Var2 != null && !TextUtils.isEmpty(lq6Var.a)) {
                s67Var2.y1 = lq6Var.a;
                s67Var2.z1 = lq6Var.n;
            }
            if (z2 || s67Var == null) {
                zv1 zv1Var = photoViewer.k4;
                s67Var = zv1Var.F5;
                ov1Var = zv1Var.D5;
            }
            ov1 ov1Var2 = ov1Var;
            s67 s67Var3 = s67Var;
            if (!lq6Var.b) {
                s67 s67Var4 = s67Var2;
                if (lq6Var.h != null) {
                    k5 accountInstance = photoViewer.k4.getAccountInstance();
                    String str = lq6Var.h;
                    String str2 = lq6Var.c;
                    long a = photoViewer.k4.a();
                    zv1 zv1Var2 = photoViewer.k4;
                    jaa.Y(accountInstance, str, str2, null, a, s67Var3, zv1Var2.m4, ov1Var2, lq6Var.n, lq6Var.r, null, lq6Var.x, s67Var4, qhcVar, z, i, z3, lq6Var.a, zv1Var2.X6(), 0L, 0L, photoViewer.k4.k7(), photoViewer.k4.y5);
                    return;
                }
                if (lq6Var.I != null) {
                    k5 accountInstance2 = photoViewer.k4.getAccountInstance();
                    String str3 = lq6Var.I;
                    String str4 = lq6Var.c;
                    long a2 = photoViewer.k4.a();
                    zv1 zv1Var3 = photoViewer.k4;
                    jaa.Y(accountInstance2, str3, str4, null, a2, s67Var3, zv1Var3.m4, ov1Var2, lq6Var.n, lq6Var.r, null, lq6Var.x, s67Var4, qhcVar, z, i, z3, lq6Var.a, zv1Var3.X6(), 0L, 0L, photoViewer.k4.k7(), photoViewer.k4.y5);
                    return;
                }
                return;
            }
            zv1 zv1Var4 = photoViewer.k4;
            if (qhcVar != null) {
                k5 accountInstance3 = zv1Var4.getAccountInstance();
                String str5 = lq6Var.I;
                long a3 = photoViewer.k4.a();
                zv1 zv1Var5 = photoViewer.k4;
                s67 s67Var5 = zv1Var5.m4;
                ArrayList arrayList = lq6Var.n;
                s67 s67Var6 = s67Var2;
                int i2 = lq6Var.x;
                boolean z4 = lq6Var.M;
                jaa.a0(i2, i, a3, 0L, 0L, photoViewer.k4.k7(), accountInstance3, ov1Var2, s67Var3, s67Var5, s67Var6, photoViewer.k4.y5, zv1Var5.X6(), qhcVar, lq6Var.a, str5, null, arrayList, null, null, z, z3, z4);
                return;
            }
            s67 s67Var7 = s67Var2;
            k5 accountInstance4 = zv1Var4.getAccountInstance();
            String str6 = lq6Var.I;
            long a4 = photoViewer.k4.a();
            zv1 zv1Var6 = photoViewer.k4;
            s67 s67Var8 = zv1Var6.m4;
            ArrayList arrayList2 = lq6Var.n;
            int i3 = lq6Var.x;
            boolean z5 = lq6Var.M;
            jaa.a0(i3, i, a4, 0L, 0L, photoViewer.k4.k7(), accountInstance4, ov1Var2, s67Var3, s67Var8, s67Var7, photoViewer.k4.y5, zv1Var6.X6(), null, lq6Var.a, str6, null, arrayList2, null, null, z, z3, z5);
        }
    }

    @Override // if8, of8
    public final boolean h() {
        return false;
    }

    @Override // if8, of8
    public final hp5 k(int i) {
        return this.a;
    }

    @Override // if8, of8
    public final boolean o() {
        return this.b != null && this.e;
    }

    @Override // if8, of8
    public final boolean q() {
        return this.b != null && this.f;
    }
}
