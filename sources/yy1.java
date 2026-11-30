// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class yy1 extends gg8 {
    public boolean a;
    public final /* synthetic */ uq6 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ zy1 d;

    public yy1(zy1 zy1Var, uq6 uq6Var, File file) {
        this.d = zy1Var;
        this.b = uq6Var;
        this.c = file;
    }

    @Override // gg8, mg8
    public final void F() {
        if (this.a) {
            return;
        }
        try {
            this.c.delete();
        } catch (Throwable unused) {
        }
    }

    @Override // gg8, mg8
    public final void L(int i, nic nicVar, boolean z, int i2, int i3, boolean z2) {
        a77 threadMessage;
        String str;
        cv1 cv1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.g2;
        ru1 ru1Var = chatActivityEnterView.K3;
        if (ru1Var != null && (cv1Var = chatActivityEnterView.E3) != null && ru1Var.f) {
            cv1Var.tc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        jba jbaVar = new jba();
        uq6 uq6Var = this.b;
        if (uq6Var.b || (str = uq6Var.h) == null) {
            String str2 = uq6Var.I;
            if (str2 != null) {
                jbaVar.c = str2;
            }
        } else {
            jbaVar.c = str;
        }
        jbaVar.e = uq6Var.c;
        jbaVar.p = uq6Var.d();
        jbaVar.o = uq6Var.b;
        jbaVar.q = uq6Var.i();
        jbaVar.z = uq6Var.m;
        jbaVar.A = uq6Var.P;
        CharSequence charSequence = uq6Var.a;
        jbaVar.d = charSequence != null ? charSequence.toString() : null;
        jbaVar.i = uq6Var.n;
        jbaVar.j = uq6Var.r;
        jbaVar.h = uq6Var.x;
        jbaVar.k = nicVar;
        jbaVar.r = true;
        arrayList.add(jbaVar);
        uq6Var.e();
        this.a = true;
        boolean h = kba.h(jbaVar.d);
        k5 k5Var = chatActivityEnterView.S;
        k97 k97Var = null;
        long j = chatActivityEnterView.F3;
        a77 a77Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        ru1 ru1Var2 = chatActivityEnterView.K3;
        a77 a77Var2 = chatActivityEnterView.O2;
        cv1 cv1Var2 = chatActivityEnterView.E3;
        u8a W6 = cv1Var2 != null ? cv1Var2.W6() : null;
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        cv1 cv1Var3 = chatActivityEnterView.E3;
        if (cv1Var3 != null) {
            k97Var = cv1Var3.y5;
        }
        kba.W(k5Var, arrayList, j, a77Var, threadMessage, null, ru1Var2, false, false, a77Var2, null, z, i2, i3, h, null, W6, 0L, false, 0L, sendMonoForumPeerId, k97Var, null, false);
        az1 az1Var = chatActivityEnterView.O3;
        if (az1Var != null) {
            az1Var.x(null, true, i2, i3, 0L);
        }
    }

    @Override // gg8, mg8
    public final boolean h() {
        return false;
    }
}
