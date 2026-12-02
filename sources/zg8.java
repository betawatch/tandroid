// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class zg8 extends lh8 {
    public final lq5 a;
    public final /* synthetic */ rh8 b;
    public final /* synthetic */ z77 c;
    public final /* synthetic */ rr6 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ PhotoViewer g;

    public zg8(PhotoViewer photoViewer, rh8 rh8Var, z77 z77Var, rr6 rr6Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = rh8Var;
        this.c = z77Var;
        this.d = rr6Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.B4.p();
    }

    @Override // lh8, rh8
    public final void L(int i, vjc vjcVar, boolean z, int i2, int i3, boolean z2) {
        e0(vjcVar, z, i2, false, z2);
    }

    @Override // lh8, rh8
    public final sh8 M(z77 z77Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        rh8 rh8Var = this.b;
        if (rh8Var != null) {
            return rh8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override // lh8, rh8
    public final z77 V() {
        return this.c;
    }

    @Override // lh8, rh8
    public final void c(vjc vjcVar) {
        rr6 rr6Var = this.d;
        if (rr6Var.w || rr6Var.v || rr6Var.u || vjcVar != null || !TextUtils.isEmpty(rr6Var.a)) {
            e0(vjcVar, false, 0, true, false);
        }
    }

    public final void e0(vjc vjcVar, boolean z, int i, boolean z2, boolean z3) {
        PhotoViewer photoViewer = this.g;
        if (photoViewer.k4 != null) {
            dv1 dv1Var = null;
            z77 z77Var = this.c;
            z77 z77Var2 = z2 ? z77Var : null;
            rr6 rr6Var = this.d;
            if (z77Var2 != null && !TextUtils.isEmpty(rr6Var.a)) {
                z77Var2.y1 = rr6Var.a;
                z77Var2.z1 = rr6Var.n;
            }
            if (z2 || z77Var == null) {
                ov1 ov1Var = photoViewer.k4;
                z77Var = ov1Var.F5;
                dv1Var = ov1Var.D5;
            }
            dv1 dv1Var2 = dv1Var;
            z77 z77Var3 = z77Var;
            if (!rr6Var.b) {
                z77 z77Var4 = z77Var2;
                if (rr6Var.h != null) {
                    k5 accountInstance = photoViewer.k4.getAccountInstance();
                    String str = rr6Var.h;
                    String str2 = rr6Var.c;
                    long a = photoViewer.k4.a();
                    ov1 ov1Var2 = photoViewer.k4;
                    oca.Y(accountInstance, str, str2, null, a, z77Var3, ov1Var2.m4, dv1Var2, rr6Var.n, rr6Var.r, null, rr6Var.x, z77Var4, vjcVar, z, i, z3, rr6Var.a, ov1Var2.X6(), 0L, 0L, photoViewer.k4.j7(), photoViewer.k4.y5);
                    return;
                }
                if (rr6Var.I != null) {
                    k5 accountInstance2 = photoViewer.k4.getAccountInstance();
                    String str3 = rr6Var.I;
                    String str4 = rr6Var.c;
                    long a2 = photoViewer.k4.a();
                    ov1 ov1Var3 = photoViewer.k4;
                    oca.Y(accountInstance2, str3, str4, null, a2, z77Var3, ov1Var3.m4, dv1Var2, rr6Var.n, rr6Var.r, null, rr6Var.x, z77Var4, vjcVar, z, i, z3, rr6Var.a, ov1Var3.X6(), 0L, 0L, photoViewer.k4.j7(), photoViewer.k4.y5);
                    return;
                }
                return;
            }
            ov1 ov1Var4 = photoViewer.k4;
            if (vjcVar != null) {
                k5 accountInstance3 = ov1Var4.getAccountInstance();
                String str5 = rr6Var.I;
                long a3 = photoViewer.k4.a();
                ov1 ov1Var5 = photoViewer.k4;
                z77 z77Var5 = ov1Var5.m4;
                ArrayList arrayList = rr6Var.n;
                z77 z77Var6 = z77Var2;
                int i2 = rr6Var.x;
                boolean z4 = rr6Var.M;
                oca.a0(i2, i, a3, 0L, 0L, photoViewer.k4.j7(), accountInstance3, dv1Var2, z77Var3, z77Var5, z77Var6, photoViewer.k4.y5, ov1Var5.X6(), vjcVar, rr6Var.a, str5, null, arrayList, null, null, z, z3, z4);
                return;
            }
            z77 z77Var7 = z77Var2;
            k5 accountInstance4 = ov1Var4.getAccountInstance();
            String str6 = rr6Var.I;
            long a4 = photoViewer.k4.a();
            ov1 ov1Var6 = photoViewer.k4;
            z77 z77Var8 = ov1Var6.m4;
            ArrayList arrayList2 = rr6Var.n;
            int i3 = rr6Var.x;
            boolean z5 = rr6Var.M;
            oca.a0(i3, i, a4, 0L, 0L, photoViewer.k4.j7(), accountInstance4, dv1Var2, z77Var3, z77Var8, z77Var7, photoViewer.k4.y5, ov1Var6.X6(), null, rr6Var.a, str6, null, arrayList2, null, null, z, z3, z5);
        }
    }

    @Override // lh8, rh8
    public final boolean h() {
        return false;
    }

    @Override // lh8, rh8
    public final lq5 k(int i) {
        return this.a;
    }

    @Override // lh8, rh8
    public final boolean o() {
        return this.b != null && this.e;
    }

    @Override // lh8, rh8
    public final boolean q() {
        return this.b != null && this.f;
    }
}
