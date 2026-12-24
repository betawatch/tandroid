// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class xm8 extends kn8 {
    public final iu5 a;
    public final /* synthetic */ qn8 b;
    public final /* synthetic */ fc7 c;
    public final /* synthetic */ xv6 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ PhotoViewer g;

    public xm8(PhotoViewer photoViewer, qn8 qn8Var, fc7 fc7Var, xv6 xv6Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = qn8Var;
        this.c = fc7Var;
        this.d = xv6Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.B4.o();
    }

    @Override // kn8, qn8
    public final void L(int i, fsc fscVar, boolean z, int i2, int i3, boolean z2) {
        e0(fscVar, z, i2, false, z2);
    }

    @Override // kn8, qn8
    public final rn8 M(fc7 fc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        qn8 qn8Var = this.b;
        if (qn8Var != null) {
            return qn8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override // kn8, qn8
    public final fc7 V() {
        return this.c;
    }

    @Override // kn8, qn8
    public final void c(fsc fscVar) {
        xv6 xv6Var = this.d;
        if (xv6Var.w || xv6Var.v || xv6Var.u || fscVar != null || !TextUtils.isEmpty(xv6Var.a)) {
            e0(fscVar, false, 0, true, false);
        }
    }

    public final void e0(fsc fscVar, boolean z, int i, boolean z2, boolean z3) {
        PhotoViewer photoViewer = this.g;
        if (photoViewer.k4 != null) {
            ov1 ov1Var = null;
            fc7 fc7Var = this.c;
            fc7 fc7Var2 = z2 ? fc7Var : null;
            xv6 xv6Var = this.d;
            if (fc7Var2 != null && !TextUtils.isEmpty(xv6Var.a)) {
                fc7Var2.y1 = xv6Var.a;
                fc7Var2.z1 = xv6Var.n;
            }
            if (z2 || fc7Var == null) {
                zv1 zv1Var = photoViewer.k4;
                fc7Var = zv1Var.G5;
                ov1Var = zv1Var.E5;
            }
            ov1 ov1Var2 = ov1Var;
            fc7 fc7Var3 = fc7Var;
            if (!xv6Var.b) {
                fc7 fc7Var4 = fc7Var2;
                if (xv6Var.h != null) {
                    k5 accountInstance = photoViewer.k4.getAccountInstance();
                    String str = xv6Var.h;
                    String str2 = xv6Var.c;
                    long a = photoViewer.k4.a();
                    zv1 zv1Var2 = photoViewer.k4;
                    pia.Y(accountInstance, str, str2, null, a, fc7Var3, zv1Var2.n4, ov1Var2, xv6Var.n, xv6Var.r, null, xv6Var.x, fc7Var4, fscVar, z, i, z3, xv6Var.a, zv1Var2.W6(), 0L, 0L, photoViewer.k4.i7(), photoViewer.k4.z5);
                    return;
                }
                if (xv6Var.I != null) {
                    k5 accountInstance2 = photoViewer.k4.getAccountInstance();
                    String str3 = xv6Var.I;
                    String str4 = xv6Var.c;
                    long a2 = photoViewer.k4.a();
                    zv1 zv1Var3 = photoViewer.k4;
                    pia.Y(accountInstance2, str3, str4, null, a2, fc7Var3, zv1Var3.n4, ov1Var2, xv6Var.n, xv6Var.r, null, xv6Var.x, fc7Var4, fscVar, z, i, z3, xv6Var.a, zv1Var3.W6(), 0L, 0L, photoViewer.k4.i7(), photoViewer.k4.z5);
                    return;
                }
                return;
            }
            zv1 zv1Var4 = photoViewer.k4;
            if (fscVar != null) {
                k5 accountInstance3 = zv1Var4.getAccountInstance();
                String str5 = xv6Var.I;
                long a3 = photoViewer.k4.a();
                zv1 zv1Var5 = photoViewer.k4;
                fc7 fc7Var5 = zv1Var5.n4;
                ArrayList arrayList = xv6Var.n;
                fc7 fc7Var6 = fc7Var2;
                int i2 = xv6Var.x;
                boolean z4 = xv6Var.M;
                pia.a0(i2, i, a3, 0L, 0L, photoViewer.k4.i7(), accountInstance3, ov1Var2, fc7Var3, fc7Var5, fc7Var6, photoViewer.k4.z5, zv1Var5.W6(), fscVar, xv6Var.a, str5, null, arrayList, null, null, z, z3, z4);
                return;
            }
            fc7 fc7Var7 = fc7Var2;
            k5 accountInstance4 = zv1Var4.getAccountInstance();
            String str6 = xv6Var.I;
            long a4 = photoViewer.k4.a();
            zv1 zv1Var6 = photoViewer.k4;
            fc7 fc7Var8 = zv1Var6.n4;
            ArrayList arrayList2 = xv6Var.n;
            int i3 = xv6Var.x;
            boolean z5 = xv6Var.M;
            pia.a0(i3, i, a4, 0L, 0L, photoViewer.k4.i7(), accountInstance4, ov1Var2, fc7Var3, fc7Var8, fc7Var7, photoViewer.k4.z5, zv1Var6.W6(), null, xv6Var.a, str6, null, arrayList2, null, null, z, z3, z5);
        }
    }

    @Override // kn8, qn8
    public final boolean h() {
        return false;
    }

    @Override // kn8, qn8
    public final iu5 k(int i) {
        return this.a;
    }

    @Override // kn8, qn8
    public final boolean o() {
        return this.b != null && this.e;
    }

    @Override // kn8, qn8
    public final boolean q() {
        return this.b != null && this.f;
    }
}
