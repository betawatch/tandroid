// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class z1e extends oa {
    public final /* synthetic */ h2e d;

    public z1e(h2e h2eVar) {
        this.d = h2eVar;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        int i = qo9Var.f;
        return i == 0 || i == 3;
    }

    @Override // un9
    public final int b() {
        return this.d.b.size() + 1;
    }

    @Override // un9
    public final int d(int i) {
        if (i == b() - 1) {
            return 2;
        }
        return ((a2e) this.d.b.get(i)).a;
    }

    @Override // un9
    public final void f() {
        this.d.c = b();
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010b  */
    @Override // un9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(qo9 qo9Var, int i) {
        e2e e2eVar;
        int i2;
        boolean z;
        int i3;
        h2e h2eVar = this.d;
        ArrayList arrayList = h2eVar.b;
        long j = h2eVar.a;
        int i4 = qo9Var.f;
        View view = qo9Var.a;
        if (i4 != 0) {
            boolean z2 = true;
            if (i4 == 3) {
                e2e e2eVar2 = (e2e) view;
                e2eVar2.setCurrentDialogId(-j);
                if (i == arrayList.size() - 1 && !h2eVar.R.Z0()) {
                    z2 = false;
                }
                e2eVar2.e5 = z2;
                e2eVar2.f5 = i;
                return;
            }
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((a2e) h2eVar.b.get(i)).c;
        int i5 = i + 1;
        TLRPC.TL_forumTopic tL_forumTopic2 = i5 < h2eVar.b.size() ? ((a2e) h2eVar.b.get(i5)).c : null;
        e2e e2eVar3 = (e2e) view;
        TLRPC.Message message = tL_forumTopic.topMessage;
        TLRPC.TL_forumTopic tL_forumTopic3 = e2eVar3.Q;
        int i6 = tL_forumTopic3 == null ? 0 : tL_forumTopic3.id;
        int i7 = tL_forumTopic.id;
        boolean z3 = i6 == i7 && e2eVar3.f5 == i && h2eVar.K;
        if (message != null) {
            i3 = ((e) h2eVar).currentAccount;
            hh7 hh7Var = new hh7(i3, message, false, false);
            if (!h2eVar.getMessagesController().F2(-j)) {
                TLRPC.TL_forumTopic tL_forumTopic4 = tL_forumTopic2;
                e2eVar = e2eVar3;
                i2 = i7;
                boolean z4 = z3;
                e2eVar.d0(tL_forumTopic, -j, hh7Var, h2eVar.isInPreviewMode(), z4);
                z = z4;
                e2eVar.e5 = i != arrayList.size() - 1 || h2eVar.R.Z0();
                boolean z5 = tL_forumTopic.pinned;
                e2eVar.x2 = z5 && (tL_forumTopic4 == null || !tL_forumTopic4.pinned);
                e2eVar.setPinForced(z5 && !tL_forumTopic.hidden);
                e2eVar.f5 = i;
                if (!h2eVar.getMessagesController().F2(-j)) {
                    e2eVar.setTopicIcon(tL_forumTopic);
                }
                e2eVar.a0(h2eVar.e0.contains(Integer.valueOf(i2)), z);
                e2eVar.setDialogSelected(h2eVar.U0 != ((long) i2));
                e2eVar.Y(h2eVar.f0, true);
            }
            e2eVar3.t0 = true;
            e2eVar3.x = true;
            e2eVar3.Q = tL_forumTopic;
            e2eVar3.L = (byte) 72;
            e2eVar3.a0 = 42.0f;
            e2eVar3.M = (byte) 72;
            e2eVar3.N = (byte) 78;
            long n = cm3.n(tL_forumTopic.from_id);
            int i8 = message.date;
            i2 = i7;
            e2eVar3.b0(n, hh7Var, i8, false, false);
            e2eVar3.v0 = true;
            e2eVar3.w2 = i5 < b();
            e2eVar = e2eVar3;
        } else {
            e2eVar = e2eVar3;
            i2 = i7;
        }
        z = z3;
        if (!h2eVar.getMessagesController().F2(-j)) {
        }
        e2eVar.a0(h2eVar.e0.contains(Integer.valueOf(i2)), z);
        e2eVar.setDialogSelected(h2eVar.U0 != ((long) i2));
        e2eVar.Y(h2eVar.f0, true);
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        h2e h2eVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                y1e y1eVar = new y1e(this, h2eVar.getParentActivity());
                h2eVar.I0 = y1eVar;
                return new zm9(y1eVar);
            }
            ht4 ht4Var = new ht4(viewGroup.getContext(), null);
            ht4Var.setViewType(24);
            ht4Var.setIsSingleCell(true);
            ht4Var.x = true;
            return new zm9(ht4Var);
        }
        e2e e2eVar = new e2e(h2eVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) h2eVar).currentAccount;
            boolean x = nee.x(wp7.w1(i2).b2(Long.valueOf(-h2eVar.a)));
            e2eVar.setForumIcon(ix4.d(fx4.k[0], ""));
            e2eVar.setTitleOverride(oo6.M0(!x ? 2131753021 : 2131753023, null));
            e2eVar.setCustomMessage(oo6.M0(!x ? 2131753022 : 2131753024, null));
        }
        z = ((e) h2eVar).inPreviewMode;
        e2eVar.n0 = z;
        e2eVar.setArchivedPullAnimation(h2eVar.x);
        return new zm9(e2eVar);
    }
}
