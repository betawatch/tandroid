// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ze8 extends kf8 {
    public final xo5 a;
    public final /* synthetic */ qf8 b;
    public final /* synthetic */ n57 c;
    public final /* synthetic */ vp6 d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ PhotoViewer g;

    public ze8(PhotoViewer photoViewer, qf8 qf8Var, n57 n57Var, vp6 vp6Var, boolean z, boolean z2) {
        this.g = photoViewer;
        this.b = qf8Var;
        this.c = n57Var;
        this.d = vp6Var;
        this.e = z;
        this.f = z2;
        this.a = photoViewer.E4.o();
    }

    @Override // kf8, qf8
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        e0(bmfVar, z, i2, false, z2);
    }

    @Override // kf8, qf8
    public final rf8 M(n57 n57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        qf8 qf8Var = this.b;
        if (qf8Var != null) {
            return qf8Var.M(this.c, null, 0, z, false);
        }
        return null;
    }

    @Override // kf8, qf8
    public final n57 V() {
        return this.c;
    }

    @Override // kf8, qf8
    public final void c(bmf bmfVar) {
        vp6 vp6Var = this.d;
        if (vp6Var.w || vp6Var.v || vp6Var.u || bmfVar != null || !TextUtils.isEmpty(vp6Var.a)) {
            e0(bmfVar, false, 0, true, false);
        }
    }

    public final void e0(bmf bmfVar, boolean z, int i, boolean z2, boolean z3) {
        PhotoViewer photoViewer = this.g;
        if (photoViewer.n4 != null) {
            bu1 bu1Var = null;
            n57 n57Var = this.c;
            n57 n57Var2 = z2 ? n57Var : null;
            vp6 vp6Var = this.d;
            if (n57Var2 != null && !TextUtils.isEmpty(vp6Var.a)) {
                n57Var2.y1 = vp6Var.a;
                n57Var2.z1 = vp6Var.n;
            }
            if (z2 || n57Var == null) {
                ku1 ku1Var = photoViewer.n4;
                n57Var = ku1Var.K5;
                bu1Var = ku1Var.I5;
            }
            bu1 bu1Var2 = bu1Var;
            n57 n57Var3 = n57Var;
            if (!vp6Var.b) {
                n57 n57Var4 = n57Var2;
                if (vp6Var.h != null) {
                    l5 accountInstance = photoViewer.n4.getAccountInstance();
                    String str = vp6Var.h;
                    String str2 = vp6Var.c;
                    long a = photoViewer.n4.a();
                    ku1 ku1Var2 = photoViewer.n4;
                    u6a.Y(accountInstance, str, str2, null, a, n57Var3, ku1Var2.q4, bu1Var2, vp6Var.n, vp6Var.r, null, vp6Var.x, n57Var4, bmfVar, z, i, z3, vp6Var.a, ku1Var2.h7(), 0L, 0L, photoViewer.n4.t7(), photoViewer.n4.D5);
                    return;
                }
                if (vp6Var.I != null) {
                    l5 accountInstance2 = photoViewer.n4.getAccountInstance();
                    String str3 = vp6Var.I;
                    String str4 = vp6Var.c;
                    long a2 = photoViewer.n4.a();
                    ku1 ku1Var3 = photoViewer.n4;
                    u6a.Y(accountInstance2, str3, str4, null, a2, n57Var3, ku1Var3.q4, bu1Var2, vp6Var.n, vp6Var.r, null, vp6Var.x, n57Var4, bmfVar, z, i, z3, vp6Var.a, ku1Var3.h7(), 0L, 0L, photoViewer.n4.t7(), photoViewer.n4.D5);
                    return;
                }
                return;
            }
            ku1 ku1Var4 = photoViewer.n4;
            if (bmfVar != null) {
                l5 accountInstance3 = ku1Var4.getAccountInstance();
                String str5 = vp6Var.I;
                long a3 = photoViewer.n4.a();
                ku1 ku1Var5 = photoViewer.n4;
                n57 n57Var5 = ku1Var5.q4;
                ArrayList arrayList = vp6Var.n;
                n57 n57Var6 = n57Var2;
                int i2 = vp6Var.x;
                boolean z4 = vp6Var.M;
                u6a.a0(i2, i, a3, 0L, 0L, photoViewer.n4.t7(), accountInstance3, bu1Var2, n57Var3, n57Var5, n57Var6, photoViewer.n4.D5, ku1Var5.h7(), null, bmfVar, vp6Var.a, str5, null, arrayList, null, z, z3, z4);
                return;
            }
            n57 n57Var7 = n57Var2;
            l5 accountInstance4 = ku1Var4.getAccountInstance();
            String str6 = vp6Var.I;
            long a4 = photoViewer.n4.a();
            ku1 ku1Var6 = photoViewer.n4;
            n57 n57Var8 = ku1Var6.q4;
            ArrayList arrayList2 = vp6Var.n;
            int i3 = vp6Var.x;
            boolean z5 = vp6Var.M;
            u6a.a0(i3, i, a4, 0L, 0L, photoViewer.n4.t7(), accountInstance4, bu1Var2, n57Var3, n57Var8, n57Var7, photoViewer.n4.D5, ku1Var6.h7(), null, null, vp6Var.a, str6, null, arrayList2, null, z, z3, z5);
        }
    }

    @Override // kf8, qf8
    public final boolean h() {
        return false;
    }

    @Override // kf8, qf8
    public final xo5 k(int i) {
        return this.a;
    }

    @Override // kf8, qf8
    public final boolean o() {
        return this.b != null && this.e;
    }

    @Override // kf8, qf8
    public final boolean q() {
        return this.b != null && this.f;
    }
}
