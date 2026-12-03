// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class xz1 extends ai8 {
    public boolean a;
    public final /* synthetic */ ks6 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ yz1 d;

    public xz1(yz1 yz1Var, ks6 ks6Var, File file) {
        this.d = yz1Var;
        this.b = ks6Var;
        this.c = file;
    }

    @Override // ai8, gi8
    public final void F() {
        if (this.a) {
            return;
        }
        try {
            this.c.delete();
        } catch (Throwable unused) {
        }
    }

    @Override // ai8, gi8
    public final void L(int i, okc okcVar, boolean z, int i2, int i3, boolean z2) {
        s87 threadMessage;
        String str;
        bw1 bw1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.g2;
        qv1 qv1Var = chatActivityEnterView.K3;
        if (qv1Var != null && (bw1Var = chatActivityEnterView.E3) != null && qv1Var.f) {
            bw1Var.uc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        bda bdaVar = new bda();
        ks6 ks6Var = this.b;
        if (ks6Var.b || (str = ks6Var.h) == null) {
            String str2 = ks6Var.I;
            if (str2 != null) {
                bdaVar.c = str2;
            }
        } else {
            bdaVar.c = str;
        }
        bdaVar.e = ks6Var.c;
        bdaVar.p = ks6Var.d();
        bdaVar.o = ks6Var.b;
        bdaVar.q = ks6Var.i();
        bdaVar.z = ks6Var.m;
        bdaVar.A = ks6Var.P;
        CharSequence charSequence = ks6Var.a;
        bdaVar.d = charSequence != null ? charSequence.toString() : null;
        bdaVar.i = ks6Var.n;
        bdaVar.j = ks6Var.r;
        bdaVar.h = ks6Var.x;
        bdaVar.k = okcVar;
        bdaVar.r = true;
        arrayList.add(bdaVar);
        ks6Var.e();
        this.a = true;
        boolean h = cda.h(bdaVar.d);
        k5 k5Var = chatActivityEnterView.S;
        db7 db7Var = null;
        long j = chatActivityEnterView.F3;
        s87 s87Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        qv1 qv1Var2 = chatActivityEnterView.K3;
        s87 s87Var2 = chatActivityEnterView.O2;
        bw1 bw1Var2 = chatActivityEnterView.E3;
        maa X6 = bw1Var2 != null ? bw1Var2.X6() : null;
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        bw1 bw1Var3 = chatActivityEnterView.E3;
        if (bw1Var3 != null) {
            db7Var = bw1Var3.y5;
        }
        cda.W(k5Var, arrayList, j, s87Var, threadMessage, null, qv1Var2, false, false, s87Var2, null, z, i2, i3, h, null, X6, 0L, false, 0L, sendMonoForumPeerId, db7Var, null, false);
        zz1 zz1Var = chatActivityEnterView.O3;
        if (zz1Var != null) {
            zz1Var.w(null, true, i2, i3, 0L);
        }
    }

    @Override // ai8, gi8
    public final boolean h() {
        return false;
    }
}
