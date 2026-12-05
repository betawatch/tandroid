// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class xz1 extends ij8 {
    public boolean a;
    public final /* synthetic */ ws6 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ yz1 d;

    public xz1(yz1 yz1Var, ws6 ws6Var, File file) {
        this.d = yz1Var;
        this.b = ws6Var;
        this.c = file;
    }

    @Override // ij8, oj8
    public final void F() {
        if (this.a) {
            return;
        }
        try {
            this.c.delete();
        } catch (Throwable unused) {
        }
    }

    @Override // ij8, oj8
    public final void L(int i, emc emcVar, boolean z, int i2, int i3, boolean z2) {
        e97 threadMessage;
        String str;
        bw1 bw1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.g2;
        qv1 qv1Var = chatActivityEnterView.K3;
        if (qv1Var != null && (bw1Var = chatActivityEnterView.E3) != null && qv1Var.f) {
            bw1Var.uc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        jea jeaVar = new jea();
        ws6 ws6Var = this.b;
        if (ws6Var.b || (str = ws6Var.h) == null) {
            String str2 = ws6Var.I;
            if (str2 != null) {
                jeaVar.c = str2;
            }
        } else {
            jeaVar.c = str;
        }
        jeaVar.e = ws6Var.c;
        jeaVar.p = ws6Var.d();
        jeaVar.o = ws6Var.b;
        jeaVar.q = ws6Var.i();
        jeaVar.z = ws6Var.m;
        jeaVar.A = ws6Var.P;
        CharSequence charSequence = ws6Var.a;
        jeaVar.d = charSequence != null ? charSequence.toString() : null;
        jeaVar.i = ws6Var.n;
        jeaVar.j = ws6Var.r;
        jeaVar.h = ws6Var.x;
        jeaVar.k = emcVar;
        jeaVar.r = true;
        arrayList.add(jeaVar);
        ws6Var.e();
        this.a = true;
        boolean h = kea.h(jeaVar.d);
        k5 k5Var = chatActivityEnterView.S;
        qb7 qb7Var = null;
        long j = chatActivityEnterView.F3;
        e97 e97Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        qv1 qv1Var2 = chatActivityEnterView.K3;
        e97 e97Var2 = chatActivityEnterView.O2;
        bw1 bw1Var2 = chatActivityEnterView.E3;
        vba X6 = bw1Var2 != null ? bw1Var2.X6() : null;
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        bw1 bw1Var3 = chatActivityEnterView.E3;
        if (bw1Var3 != null) {
            qb7Var = bw1Var3.y5;
        }
        kea.W(k5Var, arrayList, j, e97Var, threadMessage, null, qv1Var2, false, false, e97Var2, null, z, i2, i3, h, null, X6, 0L, false, 0L, sendMonoForumPeerId, qb7Var, null, false);
        zz1 zz1Var = chatActivityEnterView.O3;
        if (zz1Var != null) {
            zz1Var.w(null, true, i2, i3, 0L);
        }
    }

    @Override // ij8, oj8
    public final boolean h() {
        return false;
    }
}
