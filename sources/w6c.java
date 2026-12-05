// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class w6c extends la {
    public final /* synthetic */ f7c d;

    public w6c(f7c f7cVar) {
        this.d = f7cVar;
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        int i = ue9Var.f;
        return i == 0 || i == 3;
    }

    @Override // yd9
    public final int b() {
        return this.d.b.size() + 1;
    }

    @Override // yd9
    public final int d(int i) {
        if (i == b() - 1) {
            return 2;
        }
        return ((x6c) this.d.b.get(i)).a;
    }

    @Override // yd9
    public final void f() {
        this.d.c = b();
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010b  */
    @Override // yd9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ue9 ue9Var, int i) {
        c7c c7cVar;
        int i2;
        boolean z;
        int i3;
        f7c f7cVar = this.d;
        ArrayList arrayList = f7cVar.b;
        long j = f7cVar.a;
        int i4 = ue9Var.f;
        View view = ue9Var.a;
        if (i4 != 0) {
            boolean z2 = true;
            if (i4 == 3) {
                c7c c7cVar2 = (c7c) view;
                c7cVar2.setCurrentDialogId(-j);
                if (i == arrayList.size() - 1 && !f7cVar.O.W0()) {
                    z2 = false;
                }
                c7cVar2.b5 = z2;
                c7cVar2.c5 = i;
                return;
            }
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((x6c) f7cVar.b.get(i)).c;
        int i5 = i + 1;
        TLRPC.TL_forumTopic tL_forumTopic2 = i5 < f7cVar.b.size() ? ((x6c) f7cVar.b.get(i5)).c : null;
        c7c c7cVar3 = (c7c) view;
        TLRPC.Message message = tL_forumTopic.topMessage;
        TLRPC.TL_forumTopic tL_forumTopic3 = c7cVar3.O;
        int i6 = tL_forumTopic3 == null ? 0 : tL_forumTopic3.id;
        int i7 = tL_forumTopic.id;
        boolean z3 = i6 == i7 && c7cVar3.c5 == i && f7cVar.H;
        if (message != null) {
            i3 = ((e) f7cVar).currentAccount;
            e97 e97Var = new e97(i3, message, false, false);
            if (!f7cVar.getMessagesController().B2(-j)) {
                TLRPC.TL_forumTopic tL_forumTopic4 = tL_forumTopic2;
                c7cVar = c7cVar3;
                i2 = i7;
                boolean z4 = z3;
                c7cVar.g0(tL_forumTopic, -j, e97Var, f7cVar.isInPreviewMode(), z4);
                z = z4;
                c7cVar.b5 = i != arrayList.size() - 1 || f7cVar.O.W0();
                boolean z5 = tL_forumTopic.pinned;
                c7cVar.u2 = z5 && (tL_forumTopic4 == null || !tL_forumTopic4.pinned);
                c7cVar.setPinForced(z5 && !tL_forumTopic.hidden);
                c7cVar.c5 = i;
                if (!f7cVar.getMessagesController().B2(-j)) {
                    c7cVar.setTopicIcon(tL_forumTopic);
                }
                c7cVar.d0(f7cVar.b0.contains(Integer.valueOf(i2)), z);
                c7cVar.setDialogSelected(f7cVar.R0 != ((long) i2));
                c7cVar.a0(f7cVar.c0, true);
            }
            c7cVar3.r0 = true;
            c7cVar3.y = true;
            c7cVar3.O = tL_forumTopic;
            c7cVar3.J = (byte) 72;
            c7cVar3.V = 42.0f;
            c7cVar3.K = (byte) 72;
            c7cVar3.L = (byte) 78;
            long n = uh3.n(tL_forumTopic.from_id);
            int i8 = message.date;
            i2 = i7;
            c7cVar3.e0(n, e97Var, i8, false, false);
            c7cVar3.t0 = true;
            c7cVar3.t2 = i5 < b();
            c7cVar = c7cVar3;
        } else {
            c7cVar = c7cVar3;
            i2 = i7;
        }
        z = z3;
        if (!f7cVar.getMessagesController().B2(-j)) {
        }
        c7cVar.d0(f7cVar.b0.contains(Integer.valueOf(i2)), z);
        c7cVar.setDialogSelected(f7cVar.R0 != ((long) i2));
        c7cVar.a0(f7cVar.c0, true);
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        f7c f7cVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                v6c v6cVar = new v6c(this, f7cVar.getParentActivity());
                f7cVar.F0 = v6cVar;
                return new dd9(v6cVar);
            }
            vn4 vn4Var = new vn4(viewGroup.getContext(), null);
            vn4Var.setViewType(24);
            vn4Var.setIsSingleCell(true);
            vn4Var.x = true;
            return new dd9(vn4Var);
        }
        c7c c7cVar = new c7c(f7cVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) f7cVar).currentAccount;
            boolean x = bjc.x(kh7.s1(i2).X1(Long.valueOf(-f7cVar.a)));
            c7cVar.setForumIcon(tr4.e(qr4.k[0], ""));
            c7cVar.setTitleOverride(ag6.M0(!x ? 2131753051 : 2131753053, null));
            c7cVar.setCustomMessage(ag6.M0(!x ? 2131753052 : 2131753054, null));
        }
        z = ((e) f7cVar).inPreviewMode;
        c7cVar.l0 = z;
        c7cVar.setArchivedPullAnimation(f7cVar.x);
        return new dd9(c7cVar);
    }
}
