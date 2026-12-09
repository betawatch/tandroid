// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class x7c extends oa {
    public final /* synthetic */ f8c d;

    public x7c(f8c f8cVar) {
        this.d = f8cVar;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        int i = ig9Var.f;
        return i == 0 || i == 3;
    }

    @Override // mf9
    public final int b() {
        return this.d.b.size() + 1;
    }

    @Override // mf9
    public final int d(int i) {
        if (i == b() - 1) {
            return 2;
        }
        return ((y7c) this.d.b.get(i)).a;
    }

    @Override // mf9
    public final void f() {
        this.d.c = b();
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010b  */
    @Override // mf9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ig9 ig9Var, int i) {
        c8c c8cVar;
        int i2;
        boolean z;
        int i3;
        f8c f8cVar = this.d;
        ArrayList arrayList = f8cVar.b;
        long j = f8cVar.a;
        int i4 = ig9Var.f;
        View view = ig9Var.a;
        if (i4 != 0) {
            boolean z2 = true;
            if (i4 == 3) {
                c8c c8cVar2 = (c8c) view;
                c8cVar2.setCurrentDialogId(-j);
                if (i == arrayList.size() - 1 && !f8cVar.O.X0()) {
                    z2 = false;
                }
                c8cVar2.a5 = z2;
                c8cVar2.b5 = i;
                return;
            }
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((y7c) f8cVar.b.get(i)).c;
        int i5 = i + 1;
        TLRPC.TL_forumTopic tL_forumTopic2 = i5 < f8cVar.b.size() ? ((y7c) f8cVar.b.get(i5)).c : null;
        c8c c8cVar3 = (c8c) view;
        TLRPC.Message message = tL_forumTopic.topMessage;
        TLRPC.TL_forumTopic tL_forumTopic3 = c8cVar3.N;
        int i6 = tL_forumTopic3 == null ? 0 : tL_forumTopic3.id;
        int i7 = tL_forumTopic.id;
        boolean z3 = i6 == i7 && c8cVar3.b5 == i && f8cVar.H;
        if (message != null) {
            i3 = ((e) f8cVar).currentAccount;
            pa7 pa7Var = new pa7(i3, message, false, false);
            if (!f8cVar.getMessagesController().B2(-j)) {
                TLRPC.TL_forumTopic tL_forumTopic4 = tL_forumTopic2;
                c8cVar = c8cVar3;
                i2 = i7;
                boolean z4 = z3;
                c8cVar.f0(tL_forumTopic, -j, pa7Var, f8cVar.isInPreviewMode(), z4);
                z = z4;
                c8cVar.a5 = i != arrayList.size() - 1 || f8cVar.O.X0();
                boolean z5 = tL_forumTopic.pinned;
                c8cVar.t2 = z5 && (tL_forumTopic4 == null || !tL_forumTopic4.pinned);
                c8cVar.setPinForced(z5 && !tL_forumTopic.hidden);
                c8cVar.b5 = i;
                if (!f8cVar.getMessagesController().B2(-j)) {
                    c8cVar.setTopicIcon(tL_forumTopic);
                }
                c8cVar.c0(f8cVar.b0.contains(Integer.valueOf(i2)), z);
                c8cVar.setDialogSelected(f8cVar.R0 != ((long) i2));
                c8cVar.Z(f8cVar.c0, true);
            }
            c8cVar3.q0 = true;
            c8cVar3.x = true;
            c8cVar3.N = tL_forumTopic;
            c8cVar3.I = (byte) 72;
            c8cVar3.U = 42.0f;
            c8cVar3.J = (byte) 72;
            c8cVar3.K = (byte) 78;
            long n = gi3.n(tL_forumTopic.from_id);
            int i8 = message.date;
            i2 = i7;
            c8cVar3.d0(n, pa7Var, i8, false, false);
            c8cVar3.s0 = true;
            c8cVar3.s2 = i5 < b();
            c8cVar = c8cVar3;
        } else {
            c8cVar = c8cVar3;
            i2 = i7;
        }
        z = z3;
        if (!f8cVar.getMessagesController().B2(-j)) {
        }
        c8cVar.c0(f8cVar.b0.contains(Integer.valueOf(i2)), z);
        c8cVar.setDialogSelected(f8cVar.R0 != ((long) i2));
        c8cVar.Z(f8cVar.c0, true);
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        f8c f8cVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                w7c w7cVar = new w7c(this, f8cVar.getParentActivity());
                f8cVar.F0 = w7cVar;
                return new re9(w7cVar);
            }
            bo4 bo4Var = new bo4(viewGroup.getContext(), null);
            bo4Var.setViewType(24);
            bo4Var.setIsSingleCell(true);
            bo4Var.x = true;
            return new re9(bo4Var);
        }
        c8c c8cVar = new c8c(f8cVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) f8cVar).currentAccount;
            boolean x = bkc.x(xi7.s1(i2).X1(Long.valueOf(-f8cVar.a)));
            c8cVar.setForumIcon(bs4.e(yr4.k[0], ""));
            c8cVar.setTitleOverride(kh6.M0(!x ? 2131753052 : 2131753054, null));
            c8cVar.setCustomMessage(kh6.M0(!x ? 2131753053 : 2131753055, null));
        }
        z = ((e) f8cVar).inPreviewMode;
        c8cVar.k0 = z;
        c8cVar.setArchivedPullAnimation(f8cVar.x);
        return new re9(c8cVar);
    }
}
