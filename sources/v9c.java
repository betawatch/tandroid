// default package

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class v9c extends oa {
    public final /* synthetic */ dac d;

    public v9c(dac dacVar) {
        this.d = dacVar;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
        return i == 0 || i == 3;
    }

    @Override // lg9
    public final int b() {
        return this.d.b.size() + 1;
    }

    @Override // lg9
    public final int d(int i) {
        if (i == b() - 1) {
            return 2;
        }
        return ((w9c) this.d.b.get(i)).a;
    }

    @Override // lg9
    public final void f() {
        this.d.c = b();
        super.f();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x010b  */
    @Override // lg9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(hh9 hh9Var, int i) {
        aac aacVar;
        int i2;
        boolean z;
        int i3;
        dac dacVar = this.d;
        ArrayList arrayList = dacVar.b;
        long j = dacVar.a;
        int i4 = hh9Var.f;
        View view = hh9Var.a;
        if (i4 != 0) {
            boolean z2 = true;
            if (i4 == 3) {
                aac aacVar2 = (aac) view;
                aacVar2.setCurrentDialogId(-j);
                if (i == arrayList.size() - 1 && !dacVar.O.Y0()) {
                    z2 = false;
                }
                aacVar2.a5 = z2;
                aacVar2.b5 = i;
                return;
            }
            return;
        }
        TLRPC.TL_forumTopic tL_forumTopic = ((w9c) dacVar.b.get(i)).c;
        int i5 = i + 1;
        TLRPC.TL_forumTopic tL_forumTopic2 = i5 < dacVar.b.size() ? ((w9c) dacVar.b.get(i5)).c : null;
        aac aacVar3 = (aac) view;
        TLRPC.Message message = tL_forumTopic.topMessage;
        TLRPC.TL_forumTopic tL_forumTopic3 = aacVar3.N;
        int i6 = tL_forumTopic3 == null ? 0 : tL_forumTopic3.id;
        int i7 = tL_forumTopic.id;
        boolean z3 = i6 == i7 && aacVar3.b5 == i && dacVar.H;
        if (message != null) {
            i3 = ((e) dacVar).currentAccount;
            db7 db7Var = new db7(i3, message, false, false);
            if (!dacVar.getMessagesController().B2(-j)) {
                TLRPC.TL_forumTopic tL_forumTopic4 = tL_forumTopic2;
                aacVar = aacVar3;
                i2 = i7;
                boolean z4 = z3;
                aacVar.f0(tL_forumTopic, -j, db7Var, dacVar.isInPreviewMode(), z4);
                z = z4;
                aacVar.a5 = i != arrayList.size() - 1 || dacVar.O.Y0();
                boolean z5 = tL_forumTopic.pinned;
                aacVar.t2 = z5 && (tL_forumTopic4 == null || !tL_forumTopic4.pinned);
                aacVar.setPinForced(z5 && !tL_forumTopic.hidden);
                aacVar.b5 = i;
                if (!dacVar.getMessagesController().B2(-j)) {
                    aacVar.setTopicIcon(tL_forumTopic);
                }
                aacVar.c0(dacVar.b0.contains(Integer.valueOf(i2)), z);
                aacVar.setDialogSelected(dacVar.R0 != ((long) i2));
                aacVar.a0(dacVar.c0, true);
            }
            aacVar3.q0 = true;
            aacVar3.x = true;
            aacVar3.N = tL_forumTopic;
            aacVar3.I = (byte) 72;
            aacVar3.U = 42.0f;
            aacVar3.J = (byte) 72;
            aacVar3.K = (byte) 78;
            long n = si3.n(tL_forumTopic.from_id);
            int i8 = message.date;
            i2 = i7;
            aacVar3.d0(n, db7Var, i8, false, false);
            aacVar3.s0 = true;
            aacVar3.s2 = i5 < b();
            aacVar = aacVar3;
        } else {
            aacVar = aacVar3;
            i2 = i7;
        }
        z = z3;
        if (!dacVar.getMessagesController().B2(-j)) {
        }
        aacVar.c0(dacVar.b0.contains(Integer.valueOf(i2)), z);
        aacVar.setDialogSelected(dacVar.R0 != ((long) i2));
        aacVar.a0(dacVar.c0, true);
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        boolean z;
        int i2;
        dac dacVar = this.d;
        if (i != 0 && i != 3) {
            if (i == 2) {
                u9c u9cVar = new u9c(this, dacVar.getParentActivity());
                dacVar.F0 = u9cVar;
                return new qf9(u9cVar);
            }
            ro4 ro4Var = new ro4(viewGroup.getContext(), null);
            ro4Var.setViewType(24);
            ro4Var.setIsSingleCell(true);
            ro4Var.x = true;
            return new qf9(ro4Var);
        }
        aac aacVar = new aac(dacVar, viewGroup.getContext(), false);
        if (i == 3) {
            i2 = ((e) dacVar).currentAccount;
            boolean x = wlc.x(oj7.s1(i2).X1(Long.valueOf(-dacVar.a)));
            aacVar.setForumIcon(ps4.d(ms4.k[0], ""));
            aacVar.setTitleOverride(ki6.M0(!x ? 2131753053 : 2131753055, null));
            aacVar.setCustomMessage(ki6.M0(!x ? 2131753054 : 2131753056, null));
        }
        z = ((e) dacVar).inPreviewMode;
        aacVar.k0 = z;
        aacVar.setArchivedPullAnimation(dacVar.x);
        return new qf9(aacVar);
    }
}
