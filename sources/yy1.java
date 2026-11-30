// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class yy1 extends ye8 {
    public boolean a;
    public final /* synthetic */ rp6 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ zy1 d;

    public yy1(zy1 zy1Var, rp6 rp6Var, File file) {
        this.d = zy1Var;
        this.b = rp6Var;
        this.c = file;
    }

    @Override // ye8, ef8
    public final void F() {
        if (this.a) {
            return;
        }
        try {
            this.c.delete();
        } catch (Throwable unused) {
        }
    }

    @Override // ye8, ef8
    public final void L(int i, fhc fhcVar, boolean z, int i2, int i3, boolean z2) {
        y57 threadMessage;
        String str;
        cv1 cv1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.g2;
        ru1 ru1Var = chatActivityEnterView.K3;
        if (ru1Var != null && (cv1Var = chatActivityEnterView.E3) != null && ru1Var.f) {
            cv1Var.tc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        daa daaVar = new daa();
        rp6 rp6Var = this.b;
        if (rp6Var.b || (str = rp6Var.h) == null) {
            String str2 = rp6Var.I;
            if (str2 != null) {
                daaVar.c = str2;
            }
        } else {
            daaVar.c = str;
        }
        daaVar.e = rp6Var.c;
        daaVar.p = rp6Var.d();
        daaVar.o = rp6Var.b;
        daaVar.q = rp6Var.j();
        daaVar.z = rp6Var.m;
        daaVar.A = rp6Var.P;
        CharSequence charSequence = rp6Var.a;
        daaVar.d = charSequence != null ? charSequence.toString() : null;
        daaVar.i = rp6Var.n;
        daaVar.j = rp6Var.r;
        daaVar.h = rp6Var.x;
        daaVar.k = fhcVar;
        daaVar.r = true;
        arrayList.add(daaVar);
        rp6Var.e();
        this.a = true;
        boolean h = eaa.h(daaVar.d);
        k5 k5Var = chatActivityEnterView.S;
        i87 i87Var = null;
        long j = chatActivityEnterView.F3;
        y57 y57Var = chatActivityEnterView.I3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        ru1 ru1Var2 = chatActivityEnterView.K3;
        y57 y57Var2 = chatActivityEnterView.O2;
        cv1 cv1Var2 = chatActivityEnterView.E3;
        n7a W6 = cv1Var2 != null ? cv1Var2.W6() : null;
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        cv1 cv1Var3 = chatActivityEnterView.E3;
        if (cv1Var3 != null) {
            i87Var = cv1Var3.y5;
        }
        eaa.W(k5Var, arrayList, j, y57Var, threadMessage, null, ru1Var2, false, false, y57Var2, null, z, i2, i3, h, null, W6, 0L, false, 0L, sendMonoForumPeerId, i87Var, null, false);
        az1 az1Var = chatActivityEnterView.O3;
        if (az1Var != null) {
            az1Var.x(null, true, i2, i3, 0L);
        }
    }

    @Override // ye8, ef8
    public final boolean h() {
        return false;
    }
}
