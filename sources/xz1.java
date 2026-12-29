// default package

import java.io.File;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xz1 extends zm8 {
    public boolean a;
    public final /* synthetic */ bw6 b;
    public final /* synthetic */ File c;
    public final /* synthetic */ yz1 d;

    public xz1(yz1 yz1Var, bw6 bw6Var, File file) {
        this.d = yz1Var;
        this.b = bw6Var;
        this.c = file;
    }

    @Override // zm8, fn8
    public final void F() {
        if (this.a) {
            return;
        }
        try {
            this.c.delete();
        } catch (Throwable unused) {
        }
    }

    @Override // zm8, fn8
    public final void L(int i, ydf ydfVar, boolean z, int i2, int i3, boolean z2) {
        dc7 threadMessage;
        String str;
        yv1 yv1Var;
        ChatActivityEnterView chatActivityEnterView = this.d.j2;
        pv1 pv1Var = chatActivityEnterView.N3;
        if (pv1Var != null && (yv1Var = chatActivityEnterView.H3) != null && pv1Var.f) {
            yv1Var.Lc();
            return;
        }
        ArrayList arrayList = new ArrayList();
        nha nhaVar = new nha();
        bw6 bw6Var = this.b;
        if (bw6Var.b || (str = bw6Var.h) == null) {
            String str2 = bw6Var.I;
            if (str2 != null) {
                nhaVar.c = str2;
            }
        } else {
            nhaVar.c = str;
        }
        nhaVar.e = bw6Var.c;
        nhaVar.p = bw6Var.d();
        nhaVar.o = bw6Var.b;
        nhaVar.q = bw6Var.i();
        nhaVar.z = bw6Var.m;
        nhaVar.A = bw6Var.P;
        CharSequence charSequence = bw6Var.a;
        nhaVar.d = charSequence != null ? charSequence.toString() : null;
        nhaVar.i = bw6Var.n;
        nhaVar.j = bw6Var.r;
        nhaVar.h = bw6Var.x;
        nhaVar.k = ydfVar;
        nhaVar.r = true;
        arrayList.add(nhaVar);
        bw6Var.e();
        this.a = true;
        boolean h = oha.h(nhaVar.d);
        j5 j5Var = chatActivityEnterView.V;
        ne7 ne7Var = null;
        long j = chatActivityEnterView.I3;
        dc7 dc7Var = chatActivityEnterView.L3;
        threadMessage = chatActivityEnterView.getThreadMessage();
        pv1 pv1Var2 = chatActivityEnterView.N3;
        dc7 dc7Var2 = chatActivityEnterView.R2;
        yv1 yv1Var2 = chatActivityEnterView.H3;
        zea h7 = yv1Var2 != null ? yv1Var2.h7() : null;
        long sendMonoForumPeerId = chatActivityEnterView.getSendMonoForumPeerId();
        yv1 yv1Var3 = chatActivityEnterView.H3;
        if (yv1Var3 != null) {
            ne7Var = yv1Var3.D5;
        }
        oha.W(j5Var, arrayList, j, dc7Var, threadMessage, null, pv1Var2, false, false, dc7Var2, null, z, i2, i3, h, null, h7, 0L, false, 0L, sendMonoForumPeerId, ne7Var, null, false);
        zz1 zz1Var = chatActivityEnterView.R3;
        if (zz1Var != null) {
            zz1Var.o(null, true, i2, i3, 0L);
        }
    }

    @Override // zm8, fn8
    public final boolean h() {
        return false;
    }
}
