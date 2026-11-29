// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vz1 extends if8 {
    public boolean a;
    public final /* synthetic */ lq6 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ wz1 d;

    public vz1(wz1 wz1Var, lq6 lq6Var, File file) {
        this.d = wz1Var;
        this.b = lq6Var;
        this.c = file;
    }

    @Override // if8, of8
    public final void F() {
        if (this.a) {
            return;
        }
        try {
            this.c.delete();
        } catch (Throwable unused) {
        }
    }

    @Override // if8, of8
    public final void L(int i, qhc qhcVar, boolean z, int i2, int i3, boolean z2) {
        s67 threadMessage;
        String str;
        zv1 zv1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.g2;
        ov1 ov1Var = chatActivityEnterView.K3;
        if (ov1Var != null && (zv1Var = chatActivityEnterView.E3) != null && ov1Var.f) {
            zv1Var.vc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        iaa iaaVar = new iaa();
        lq6 lq6Var = this.b;
        if (lq6Var.b || (str = lq6Var.h) == null) {
            String str2 = lq6Var.I;
            if (str2 != null) {
                iaaVar.c = str2;
            }
        } else {
            iaaVar.c = str;
        }
        iaaVar.e = lq6Var.c;
        iaaVar.p = lq6Var.d();
        iaaVar.o = lq6Var.b;
        iaaVar.q = lq6Var.i();
        iaaVar.z = lq6Var.m;
        iaaVar.A = lq6Var.P;
        CharSequence charSequence = lq6Var.a;
        iaaVar.d = charSequence != null ? charSequence.toString() : null;
        iaaVar.i = lq6Var.n;
        iaaVar.j = lq6Var.r;
        iaaVar.h = lq6Var.x;
        iaaVar.k = qhcVar;
        iaaVar.r = true;
        arrayList.add(iaaVar);
        lq6Var.e();
        this.a = true;
        boolean h = jaa.h(iaaVar.d);
        k5 k5Var = chatActivityEnterView.S;
        e97 e97Var = null;
        long j = chatActivityEnterView.F3;
        s67 s67Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        ov1 ov1Var2 = chatActivityEnterView.K3;
        s67 s67Var2 = chatActivityEnterView.O2;
        zv1 zv1Var2 = chatActivityEnterView.E3;
        u7a X6 = zv1Var2 != null ? zv1Var2.X6() : null;
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        zv1 zv1Var3 = chatActivityEnterView.E3;
        if (zv1Var3 != null) {
            e97Var = zv1Var3.y5;
        }
        jaa.W(k5Var, arrayList, j, s67Var, threadMessage, null, ov1Var2, false, false, s67Var2, null, z, i2, i3, h, null, X6, 0L, false, 0L, sendMonoForumPeerId, e97Var, null, false);
        xz1 xz1Var = chatActivityEnterView.O3;
        if (xz1Var != null) {
            xz1Var.w(null, true, i2, i3, 0L);
        }
    }

    @Override // if8, of8
    public final boolean h() {
        return false;
    }
}
