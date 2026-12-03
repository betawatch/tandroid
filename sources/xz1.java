// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class xz1 extends bi8 {
    public boolean a;
    public final /* synthetic */ ls6 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ yz1 d;

    public xz1(yz1 yz1Var, ls6 ls6Var, File file) {
        this.d = yz1Var;
        this.b = ls6Var;
        this.c = file;
    }

    @Override // bi8, hi8
    public final void F() {
        if (this.a) {
            return;
        }
        try {
            this.c.delete();
        } catch (Throwable unused) {
        }
    }

    @Override // bi8, hi8
    public final void L(int i, pkc pkcVar, boolean z, int i2, int i3, boolean z2) {
        t87 threadMessage;
        String str;
        bw1 bw1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.g2;
        qv1 qv1Var = chatActivityEnterView.K3;
        if (qv1Var != null && (bw1Var = chatActivityEnterView.E3) != null && qv1Var.f) {
            bw1Var.uc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        cda cdaVar = new cda();
        ls6 ls6Var = this.b;
        if (ls6Var.b || (str = ls6Var.h) == null) {
            String str2 = ls6Var.I;
            if (str2 != null) {
                cdaVar.c = str2;
            }
        } else {
            cdaVar.c = str;
        }
        cdaVar.e = ls6Var.c;
        cdaVar.p = ls6Var.d();
        cdaVar.o = ls6Var.b;
        cdaVar.q = ls6Var.i();
        cdaVar.z = ls6Var.m;
        cdaVar.A = ls6Var.P;
        CharSequence charSequence = ls6Var.a;
        cdaVar.d = charSequence != null ? charSequence.toString() : null;
        cdaVar.i = ls6Var.n;
        cdaVar.j = ls6Var.r;
        cdaVar.h = ls6Var.x;
        cdaVar.k = pkcVar;
        cdaVar.r = true;
        arrayList.add(cdaVar);
        ls6Var.e();
        this.a = true;
        boolean h = dda.h(cdaVar.d);
        k5 k5Var = chatActivityEnterView.S;
        eb7 eb7Var = null;
        long j = chatActivityEnterView.F3;
        t87 t87Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        qv1 qv1Var2 = chatActivityEnterView.K3;
        t87 t87Var2 = chatActivityEnterView.O2;
        bw1 bw1Var2 = chatActivityEnterView.E3;
        naa X6 = bw1Var2 != null ? bw1Var2.X6() : null;
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        bw1 bw1Var3 = chatActivityEnterView.E3;
        if (bw1Var3 != null) {
            eb7Var = bw1Var3.y5;
        }
        dda.W(k5Var, arrayList, j, t87Var, threadMessage, null, qv1Var2, false, false, t87Var2, null, z, i2, i3, h, null, X6, 0L, false, 0L, sendMonoForumPeerId, eb7Var, null, false);
        zz1 zz1Var = chatActivityEnterView.O3;
        if (zz1Var != null) {
            zz1Var.w(null, true, i2, i3, 0L);
        }
    }

    @Override // bi8, hi8
    public final boolean h() {
        return false;
    }
}
