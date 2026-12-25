// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yic extends oa {
    public final /* synthetic */ gjc d;

    public yic(gjc gjcVar) {
        this.d = gjcVar;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        return i == 0 || i == 3;
    }

    @Override // zn9
    public final int b() {
        return this.d.b.size() + 1;
    }

    @Override // zn9
    public final int d(int i) {
        if (i == b() - 1) {
            return 2;
        }
        return ((zic) this.d.b.get(i)).a;
    }

    @Override // zn9
    public final void f() {
        this.d.c = b();
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010b  */
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
        djc djcVar;
        int i2;
        boolean z;
        int i3;
        gjc gjcVar = this.d;
        ArrayList arrayList = gjcVar.b;
        long j = gjcVar.a;
        int i4 = vo9Var.f;
        View view = vo9Var.a;
        if (i4 != 0) {
            boolean z2 = true;
            if (i4 == 3) {
                djc djcVar2 = (djc) view;
                djcVar2.setCurrentDialogId(-j);
                if (i == arrayList.size() - 1 && !gjcVar.R.Z0()) {
                    z2 = false;
                }
                djcVar2.d5 = z2;
                djcVar2.e5 = i;
                return;
            }
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((zic) gjcVar.b.get(i)).c;
        int i5 = i + 1;
        TLRPC.TL_forumTopic tL_forumTopic2 = i5 < gjcVar.b.size() ? ((zic) gjcVar.b.get(i5)).c : null;
        djc djcVar3 = (djc) view;
        TLRPC.Message message = tL_forumTopic.topMessage;
        TLRPC.TL_forumTopic tL_forumTopic3 = djcVar3.Q;
        int i6 = tL_forumTopic3 == null ? 0 : tL_forumTopic3.id;
        int i7 = tL_forumTopic.id;
        boolean z3 = i6 == i7 && djcVar3.e5 == i && gjcVar.K;
        if (message != null) {
            i3 = ((e) gjcVar).currentAccount;
            qh7 qh7Var = new qh7(i3, message, false, false);
            if (!gjcVar.getMessagesController().F2(-j)) {
                TLRPC.TL_forumTopic tL_forumTopic4 = tL_forumTopic2;
                djcVar = djcVar3;
                i2 = i7;
                boolean z4 = z3;
                djcVar.d0(tL_forumTopic, -j, qh7Var, gjcVar.isInPreviewMode(), z4);
                z = z4;
                djcVar.d5 = i != arrayList.size() - 1 || gjcVar.R.Z0();
                boolean z5 = tL_forumTopic.pinned;
                djcVar.w2 = z5 && (tL_forumTopic4 == null || !tL_forumTopic4.pinned);
                djcVar.setPinForced(z5 && !tL_forumTopic.hidden);
                djcVar.e5 = i;
                if (!gjcVar.getMessagesController().F2(-j)) {
                    djcVar.setTopicIcon(tL_forumTopic);
                }
                djcVar.a0(gjcVar.e0.contains(Integer.valueOf(i2)), z);
                djcVar.setDialogSelected(gjcVar.U0 != ((long) i2));
                djcVar.X(gjcVar.f0, true);
            }
            djcVar3.t0 = true;
            djcVar3.x = true;
            djcVar3.Q = tL_forumTopic;
            djcVar3.L = (byte) 72;
            djcVar3.a0 = 42.0f;
            djcVar3.M = (byte) 72;
            djcVar3.N = (byte) 78;
            long n = im3.n(tL_forumTopic.from_id);
            int i8 = message.date;
            i2 = i7;
            djcVar3.b0(n, qh7Var, i8, false, false);
            djcVar3.v0 = true;
            djcVar3.v2 = i5 < b();
            djcVar = djcVar3;
        } else {
            djcVar = djcVar3;
            i2 = i7;
        }
        z = z3;
        if (!gjcVar.getMessagesController().F2(-j)) {
        }
        djcVar.a0(gjcVar.e0.contains(Integer.valueOf(i2)), z);
        djcVar.setDialogSelected(gjcVar.U0 != ((long) i2));
        djcVar.X(gjcVar.f0, true);
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        gjc gjcVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                xic xicVar = new xic(this, gjcVar.getParentActivity());
                gjcVar.I0 = xicVar;
                return new en9(xicVar);
            }
            nt4 nt4Var = new nt4(viewGroup.getContext(), null);
            nt4Var.setViewType(24);
            nt4Var.setIsSingleCell(true);
            nt4Var.x = true;
            return new en9(nt4Var);
        }
        djc djcVar = new djc(gjcVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) gjcVar).currentAccount;
            boolean x = lvc.x(cq7.w1(i2).b2(Long.valueOf(-gjcVar.a)));
            djcVar.setForumIcon(nx4.d(kx4.k[0], ""));
            djcVar.setTitleOverride(uo6.M0(!x ? 2131753021 : 2131753023, null));
            djcVar.setCustomMessage(uo6.M0(!x ? 2131753022 : 2131753024, null));
        }
        z = ((e) gjcVar).inPreviewMode;
        djcVar.n0 = z;
        djcVar.setArchivedPullAnimation(gjcVar.x);
        return new en9(djcVar);
    }
}
