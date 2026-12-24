// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class vz1 extends kn8 {
    public boolean a;
    public final /* synthetic */ xv6 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ wz1 d;

    public vz1(wz1 wz1Var, xv6 xv6Var, File file) {
        this.d = wz1Var;
        this.b = xv6Var;
        this.c = file;
    }

    @Override // kn8, qn8
    public final void F() {
        if (this.a) {
            return;
        }
        try {
            this.c.delete();
        } catch (Throwable unused) {
        }
    }

    @Override // kn8, qn8
    public final void L(int i, fsc fscVar, boolean z, int i2, int i3, boolean z2) {
        fc7 threadMessage;
        String str;
        zv1 zv1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.g2;
        ov1 ov1Var = chatActivityEnterView.K3;
        if (ov1Var != null && (zv1Var = chatActivityEnterView.E3) != null && ov1Var.f) {
            zv1Var.wc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        oia oiaVar = new oia();
        xv6 xv6Var = this.b;
        if (xv6Var.b || (str = xv6Var.h) == null) {
            String str2 = xv6Var.I;
            if (str2 != null) {
                oiaVar.c = str2;
            }
        } else {
            oiaVar.c = str;
        }
        oiaVar.e = xv6Var.c;
        oiaVar.p = xv6Var.d();
        oiaVar.o = xv6Var.b;
        oiaVar.q = xv6Var.i();
        oiaVar.z = xv6Var.m;
        oiaVar.A = xv6Var.P;
        CharSequence charSequence = xv6Var.a;
        oiaVar.d = charSequence != null ? charSequence.toString() : null;
        oiaVar.i = xv6Var.n;
        oiaVar.j = xv6Var.r;
        oiaVar.h = xv6Var.x;
        oiaVar.k = fscVar;
        oiaVar.r = true;
        arrayList.add(oiaVar);
        xv6Var.e();
        this.a = true;
        boolean h = pia.h(oiaVar.d);
        k5 k5Var = chatActivityEnterView.S;
        te7 te7Var = null;
        long j = chatActivityEnterView.F3;
        fc7 fc7Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        ov1 ov1Var2 = chatActivityEnterView.K3;
        fc7 fc7Var2 = chatActivityEnterView.O2;
        zv1 zv1Var2 = chatActivityEnterView.E3;
        zfa W6 = zv1Var2 != null ? zv1Var2.W6() : null;
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        zv1 zv1Var3 = chatActivityEnterView.E3;
        if (zv1Var3 != null) {
            te7Var = zv1Var3.z5;
        }
        pia.W(k5Var, arrayList, j, fc7Var, threadMessage, null, ov1Var2, false, false, fc7Var2, null, z, i2, i3, h, null, W6, 0L, false, 0L, sendMonoForumPeerId, te7Var, null, false);
        xz1 xz1Var = chatActivityEnterView.O3;
        if (xz1Var != null) {
            xz1Var.u(null, true, i2, i3, 0L);
        }
    }

    @Override // kn8, qn8
    public final boolean h() {
        return false;
    }
}
