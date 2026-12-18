// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xr8 extends js8 {
    public final sy5 a;
    public final /* synthetic */ ps8 b;
    public final /* synthetic */ ug7 c;
    public final /* synthetic */ p07 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ PhotoViewer g;

    public xr8(PhotoViewer photoViewer, ps8 ps8Var, ug7 ug7Var, p07 p07Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = ps8Var;
        this.c = ug7Var;
        this.d = p07Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.E4.o();
    }

    @Override // js8, ps8
    public final void L(int i, byc bycVar, boolean z, int i2, int i3, boolean z2) {
        e0(bycVar, z, i2, false, z2);
    }

    @Override // js8, ps8
    public final qs8 M(ug7 ug7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ps8 ps8Var = this.b;
        if (ps8Var != null) {
            return ps8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override // js8, ps8
    public final ug7 V() {
        return this.c;
    }

    @Override // js8, ps8
    public final void c(byc bycVar) {
        p07 p07Var = this.d;
        if (p07Var.w || p07Var.v || p07Var.u || bycVar != null || !TextUtils.isEmpty(p07Var.a)) {
            e0(bycVar, false, 0, true, false);
        }
    }

    public final void e0(byc bycVar, boolean z, int i, boolean z2, boolean z3) {
        PhotoViewer photoViewer = this.g;
        if (photoViewer.n4 != null) {
            ow1 ow1Var = null;
            ug7 ug7Var = this.c;
            ug7 ug7Var2 = z2 ? ug7Var : null;
            p07 p07Var = this.d;
            if (ug7Var2 != null && !TextUtils.isEmpty(p07Var.a)) {
                ug7Var2.y1 = p07Var.a;
                ug7Var2.z1 = p07Var.n;
            }
            if (z2 || ug7Var == null) {
                zw1 zw1Var = photoViewer.n4;
                ug7Var = zw1Var.I5;
                ow1Var = zw1Var.G5;
            }
            ow1 ow1Var2 = ow1Var;
            ug7 ug7Var3 = ug7Var;
            if (!p07Var.b) {
                ug7 ug7Var4 = ug7Var2;
                if (p07Var.h != null) {
                    k5 accountInstance = photoViewer.n4.getAccountInstance();
                    String str = p07Var.h;
                    String str2 = p07Var.c;
                    long a = photoViewer.n4.a();
                    zw1 zw1Var2 = photoViewer.n4;
                    noa.Y(accountInstance, str, str2, null, a, ug7Var3, zw1Var2.p4, ow1Var2, p07Var.n, p07Var.r, null, p07Var.x, ug7Var4, bycVar, z, i, z3, p07Var.a, zw1Var2.d7(), 0L, 0L, photoViewer.n4.p7(), photoViewer.n4.B5);
                    return;
                }
                if (p07Var.I != null) {
                    k5 accountInstance2 = photoViewer.n4.getAccountInstance();
                    String str3 = p07Var.I;
                    String str4 = p07Var.c;
                    long a2 = photoViewer.n4.a();
                    zw1 zw1Var3 = photoViewer.n4;
                    noa.Y(accountInstance2, str3, str4, null, a2, ug7Var3, zw1Var3.p4, ow1Var2, p07Var.n, p07Var.r, null, p07Var.x, ug7Var4, bycVar, z, i, z3, p07Var.a, zw1Var3.d7(), 0L, 0L, photoViewer.n4.p7(), photoViewer.n4.B5);
                    return;
                }
                return;
            }
            zw1 zw1Var4 = photoViewer.n4;
            if (bycVar != null) {
                k5 accountInstance3 = zw1Var4.getAccountInstance();
                String str5 = p07Var.I;
                long a3 = photoViewer.n4.a();
                zw1 zw1Var5 = photoViewer.n4;
                ug7 ug7Var5 = zw1Var5.p4;
                ArrayList arrayList = p07Var.n;
                ug7 ug7Var6 = ug7Var2;
                int i2 = p07Var.x;
                boolean z4 = p07Var.M;
                noa.a0(i2, i, a3, 0L, 0L, photoViewer.n4.p7(), accountInstance3, ow1Var2, ug7Var3, ug7Var5, ug7Var6, photoViewer.n4.B5, zw1Var5.d7(), bycVar, p07Var.a, str5, null, arrayList, null, null, z, z3, z4);
                return;
            }
            ug7 ug7Var7 = ug7Var2;
            k5 accountInstance4 = zw1Var4.getAccountInstance();
            String str6 = p07Var.I;
            long a4 = photoViewer.n4.a();
            zw1 zw1Var6 = photoViewer.n4;
            ug7 ug7Var8 = zw1Var6.p4;
            ArrayList arrayList2 = p07Var.n;
            int i3 = p07Var.x;
            boolean z5 = p07Var.M;
            noa.a0(i3, i, a4, 0L, 0L, photoViewer.n4.p7(), accountInstance4, ow1Var2, ug7Var3, ug7Var8, ug7Var7, photoViewer.n4.B5, zw1Var6.d7(), null, p07Var.a, str6, null, arrayList2, null, null, z, z3, z5);
        }
    }

    @Override // js8, ps8
    public final boolean h() {
        return false;
    }

    @Override // js8, ps8
    public final sy5 k(int i) {
        return this.a;
    }

    @Override // js8, ps8
    public final boolean o() {
        return this.b != null && this.e;
    }

    @Override // js8, ps8
    public final boolean q() {
        return this.b != null && this.f;
    }
}
