// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wz1 extends hl8 {
    public boolean a;
    public final /* synthetic */ uu6 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ xz1 d;

    public wz1(xz1 xz1Var, uu6 uu6Var, File file) {
        this.d = xz1Var;
        this.b = uu6Var;
        this.c = file;
    }

    @Override // hl8, nl8
    public final void F() {
        if (this.a) {
            return;
        }
        try {
            this.c.delete();
        } catch (Throwable unused) {
        }
    }

    @Override // hl8, nl8
    public final void L(int i, daf dafVar, boolean z, int i2, int i3, boolean z2) {
        xa7 threadMessage;
        String str;
        yv1 yv1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.j2;
        pv1 pv1Var = chatActivityEnterView.N3;
        if (pv1Var != null && (yv1Var = chatActivityEnterView.H3) != null && pv1Var.f) {
            yv1Var.Jc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        ufa ufaVar = new ufa();
        uu6 uu6Var = this.b;
        if (uu6Var.b || (str = uu6Var.h) == null) {
            String str2 = uu6Var.I;
            if (str2 != null) {
                ufaVar.c = str2;
            }
        } else {
            ufaVar.c = str;
        }
        ufaVar.e = uu6Var.c;
        ufaVar.p = uu6Var.d();
        ufaVar.o = uu6Var.b;
        ufaVar.q = uu6Var.i();
        ufaVar.z = uu6Var.m;
        ufaVar.A = uu6Var.P;
        CharSequence charSequence = uu6Var.a;
        ufaVar.d = charSequence != null ? charSequence.toString() : null;
        ufaVar.i = uu6Var.n;
        ufaVar.j = uu6Var.r;
        ufaVar.h = uu6Var.x;
        ufaVar.k = dafVar;
        ufaVar.r = true;
        arrayList.add(ufaVar);
        uu6Var.e();
        this.a = true;
        boolean h = vfa.h(ufaVar.d);
        j5 j5Var = chatActivityEnterView.V;
        hd7 hd7Var = null;
        long j = chatActivityEnterView.I3;
        xa7 xa7Var = chatActivityEnterView.L3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        pv1 pv1Var2 = chatActivityEnterView.N3;
        xa7 xa7Var2 = chatActivityEnterView.R2;
        yv1 yv1Var2 = chatActivityEnterView.H3;
        fda h7 = yv1Var2 != null ? yv1Var2.h7() : null;
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        yv1 yv1Var3 = chatActivityEnterView.H3;
        if (yv1Var3 != null) {
            hd7Var = yv1Var3.D5;
        }
        vfa.W(j5Var, arrayList, j, xa7Var, threadMessage, null, pv1Var2, false, false, xa7Var2, null, z, i2, i3, h, null, h7, 0L, false, 0L, sendMonoForumPeerId, hd7Var, null, false);
        yz1 yz1Var = chatActivityEnterView.R3;
        if (yz1Var != null) {
            yz1Var.o(null, true, i2, i3, 0L);
        }
    }

    @Override // hl8, nl8
    public final boolean h() {
        return false;
    }
}
