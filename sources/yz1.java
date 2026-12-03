// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class yz1 extends bi8 {
    public boolean a;
    public final /* synthetic */ ms6 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ zz1 d;

    public yz1(zz1 zz1Var, ms6 ms6Var, File file) {
        this.d = zz1Var;
        this.b = ms6Var;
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
        u87 threadMessage;
        String str;
        cw1 cw1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.g2;
        rv1 rv1Var = chatActivityEnterView.K3;
        if (rv1Var != null && (cw1Var = chatActivityEnterView.E3) != null && rv1Var.f) {
            cw1Var.tc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        cda cdaVar = new cda();
        ms6 ms6Var = this.b;
        if (ms6Var.b || (str = ms6Var.h) == null) {
            String str2 = ms6Var.I;
            if (str2 != null) {
                cdaVar.c = str2;
            }
        } else {
            cdaVar.c = str;
        }
        cdaVar.e = ms6Var.c;
        cdaVar.p = ms6Var.d();
        cdaVar.o = ms6Var.b;
        cdaVar.q = ms6Var.i();
        cdaVar.z = ms6Var.m;
        cdaVar.A = ms6Var.P;
        CharSequence charSequence = ms6Var.a;
        cdaVar.d = charSequence != null ? charSequence.toString() : null;
        cdaVar.i = ms6Var.n;
        cdaVar.j = ms6Var.r;
        cdaVar.h = ms6Var.x;
        cdaVar.k = pkcVar;
        cdaVar.r = true;
        arrayList.add(cdaVar);
        ms6Var.e();
        this.a = true;
        boolean h = dda.h(cdaVar.d);
        k5 k5Var = chatActivityEnterView.S;
        fb7 fb7Var = null;
        long j = chatActivityEnterView.F3;
        u87 u87Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        rv1 rv1Var2 = chatActivityEnterView.K3;
        u87 u87Var2 = chatActivityEnterView.O2;
        cw1 cw1Var2 = chatActivityEnterView.E3;
        naa X6 = cw1Var2 != null ? cw1Var2.X6() : null;
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        cw1 cw1Var3 = chatActivityEnterView.E3;
        if (cw1Var3 != null) {
            fb7Var = cw1Var3.y5;
        }
        dda.W(k5Var, arrayList, j, u87Var, threadMessage, null, rv1Var2, false, false, u87Var2, null, z, i2, i3, h, null, X6, 0L, false, 0L, sendMonoForumPeerId, fb7Var, null, false);
        a02 a02Var = chatActivityEnterView.O3;
        if (a02Var != null) {
            a02Var.w(null, true, i2, i3, 0L);
        }
    }

    @Override // bi8, hi8
    public final boolean h() {
        return false;
    }
}
