// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class w12 extends ws8 {
    public boolean a;
    public final /* synthetic */ l17 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ x12 d;

    public w12(x12 x12Var, l17 l17Var, File file) {
        this.d = x12Var;
        this.b = l17Var;
        this.c = file;
    }

    @Override // ws8, ct8
    public final void F() {
        if (this.a) {
            return;
        }
        try {
            this.c.delete();
        } catch (Throwable unused) {
        }
    }

    @Override // ws8, ct8
    public final void L(int i, bzc bzcVar, boolean z, int i2, int i3, boolean z2) {
        qh7 threadMessage;
        String str;
        wx1 wx1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.j2;
        lx1 lx1Var = chatActivityEnterView.N3;
        if (lx1Var != null && (wx1Var = chatActivityEnterView.H3) != null && lx1Var.f) {
            wx1Var.Gc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        dpa dpaVar = new dpa();
        l17 l17Var = this.b;
        if (l17Var.b || (str = l17Var.h) == null) {
            String str2 = l17Var.I;
            if (str2 != null) {
                dpaVar.c = str2;
            }
        } else {
            dpaVar.c = str;
        }
        dpaVar.e = l17Var.c;
        dpaVar.p = l17Var.d();
        dpaVar.o = l17Var.b;
        dpaVar.q = l17Var.i();
        dpaVar.z = l17Var.m;
        dpaVar.A = l17Var.P;
        CharSequence charSequence = l17Var.a;
        dpaVar.d = charSequence != null ? charSequence.toString() : null;
        dpaVar.i = l17Var.n;
        dpaVar.j = l17Var.r;
        dpaVar.h = l17Var.x;
        dpaVar.k = bzcVar;
        dpaVar.r = true;
        arrayList.add(dpaVar);
        l17Var.e();
        this.a = true;
        boolean h = epa.h(dpaVar.d);
        k5 k5Var = chatActivityEnterView.V;
        fk7 fk7Var = null;
        long j = chatActivityEnterView.I3;
        qh7 qh7Var = chatActivityEnterView.L3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        lx1 lx1Var2 = chatActivityEnterView.N3;
        qh7 qh7Var2 = chatActivityEnterView.R2;
        wx1 wx1Var2 = chatActivityEnterView.H3;
        pma e7 = wx1Var2 != null ? wx1Var2.e7() : null;
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        wx1 wx1Var3 = chatActivityEnterView.H3;
        if (wx1Var3 != null) {
            fk7Var = wx1Var3.C5;
        }
        epa.W(k5Var, arrayList, j, qh7Var, threadMessage, null, lx1Var2, false, false, qh7Var2, null, z, i2, i3, h, null, e7, 0L, false, 0L, sendMonoForumPeerId, fk7Var, null, false);
        y12 y12Var = chatActivityEnterView.R3;
        if (y12Var != null) {
            y12Var.p(null, true, i2, i3, 0L);
        }
    }

    @Override // ws8, ct8
    public final boolean h() {
        return false;
    }
}
