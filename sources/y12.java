// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class y12 extends wt8 {
    public boolean a;
    public final /* synthetic */ a27 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ z12 d;

    public y12(z12 z12Var, a27 a27Var, File file) {
        this.d = z12Var;
        this.b = a27Var;
        this.c = file;
    }

    @Override // wt8, cu8
    public final void F() {
        if (this.a) {
            return;
        }
        try {
            this.c.delete();
        } catch (Throwable unused) {
        }
    }

    @Override // wt8, cu8
    public final void L(int i, n0d n0dVar, boolean z, int i2, int i3, boolean z2) {
        fi7 threadMessage;
        String str;
        yx1 yx1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.j2;
        nx1 nx1Var = chatActivityEnterView.N3;
        if (nx1Var != null && (yx1Var = chatActivityEnterView.H3) != null && nx1Var.f) {
            yx1Var.Fc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        dqa dqaVar = new dqa();
        a27 a27Var = this.b;
        if (a27Var.b || (str = a27Var.h) == null) {
            String str2 = a27Var.I;
            if (str2 != null) {
                dqaVar.c = str2;
            }
        } else {
            dqaVar.c = str;
        }
        dqaVar.e = a27Var.c;
        dqaVar.p = a27Var.d();
        dqaVar.o = a27Var.b;
        dqaVar.q = a27Var.i();
        dqaVar.z = a27Var.m;
        dqaVar.A = a27Var.P;
        CharSequence charSequence = a27Var.a;
        dqaVar.d = charSequence != null ? charSequence.toString() : null;
        dqaVar.i = a27Var.n;
        dqaVar.j = a27Var.r;
        dqaVar.h = a27Var.x;
        dqaVar.k = n0dVar;
        dqaVar.r = true;
        arrayList.add(dqaVar);
        a27Var.e();
        this.a = true;
        boolean h = eqa.h(dqaVar.d);
        k5 k5Var = chatActivityEnterView.V;
        uk7 uk7Var = null;
        long j = chatActivityEnterView.I3;
        fi7 fi7Var = chatActivityEnterView.L3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        nx1 nx1Var2 = chatActivityEnterView.N3;
        fi7 fi7Var2 = chatActivityEnterView.R2;
        yx1 yx1Var2 = chatActivityEnterView.H3;
        pna e7 = yx1Var2 != null ? yx1Var2.e7() : null;
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        yx1 yx1Var3 = chatActivityEnterView.H3;
        if (yx1Var3 != null) {
            uk7Var = yx1Var3.C5;
        }
        eqa.W(k5Var, arrayList, j, fi7Var, threadMessage, null, nx1Var2, false, false, fi7Var2, null, z, i2, i3, h, null, e7, 0L, false, 0L, sendMonoForumPeerId, uk7Var, null, false);
        a22 a22Var = chatActivityEnterView.R3;
        if (a22Var != null) {
            a22Var.p(null, true, i2, i3, 0L);
        }
    }

    @Override // wt8, cu8
    public final boolean h() {
        return false;
    }
}
