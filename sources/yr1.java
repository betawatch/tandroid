// default package

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.util.SparseArray;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.regex.Pattern;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.o;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yr1 extends d6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ hw1 b;

    public yr1(hw1 hw1Var, Context context) {
        this.b = hw1Var;
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d6
    public final void b(int i) {
        TLRPC.User user;
        TLRPC.ChatFull chatFull;
        TLRPC.User X1;
        int i2;
        ewb ewbVar;
        int i3;
        int i4;
        long j;
        int i5;
        int i6;
        long j2;
        int i7;
        int i8;
        TLRPC.User user2;
        a aVar;
        s8c s8cVar;
        hw1 hw1Var = this.b;
        SparseArray[] sparseArrayArr = hw1Var.q6;
        SparseArray[] sparseArrayArr2 = hw1Var.p6;
        SparseArray[] sparseArrayArr3 = hw1Var.o6;
        if (i != -2 && i != 75 && i != -1 && (s8cVar = hw1Var.n0) != null && s8cVar.y > 0.0f) {
            s8cVar.d();
        }
        final byte b = 0;
        if (i == -1) {
            if (hw1Var.Fd.f) {
                hw1Var.Ka();
                return;
            }
            aVar = ((e) hw1Var).actionBar;
            if (aVar.C()) {
                hw1Var.M5(false);
                return;
            }
            if (hw1Var.g4 == 5 && (hw1Var.M6.isEmpty() || hw1Var.s4 == 0)) {
                hw1Var.vc();
                return;
            }
            if (hw1Var.g4 == 6 && hw1Var.a0.B()) {
                hw1Var.Zb(new Runnable(this) { // from class: vr1
                    public final /* synthetic */ yr1 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b2 = b;
                        yr1 yr1Var = this.b;
                        switch (b2) {
                            case 0:
                                yr1Var.b.finishFragment();
                                break;
                            default:
                                hw1 hw1Var2 = yr1Var.b;
                                Intent intent = new Intent(hw1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", hw1Var2.e4.link);
                                hw1Var2.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                });
                return;
            } else {
                if (hw1Var.k5(true, true)) {
                    return;
                }
                hw1Var.finishFragment();
                return;
            }
        }
        byte b2 = 16;
        if (i == 59) {
            if (hw1Var.getUserConfig().e() == hw1Var.l6) {
                hw1Var.getMessagesController().c5(true);
                hw1Var.p1.e(false, true);
                return;
            }
            z6c z6cVar = hw1Var.getMessagesController().j4;
            long j3 = -hw1Var.l6;
            z6cVar.getClass();
            TLRPC.TL_channels_toggleViewForumAsMessages tL_channels_toggleViewForumAsMessages = new TLRPC.TL_channels_toggleViewForumAsMessages();
            tL_channels_toggleViewForumAsMessages.channel_id = z6cVar.getMessagesController().h1(j3);
            tL_channels_toggleViewForumAsMessages.enabled = false;
            z6cVar.getConnectionsManager().sendRequest(tL_channels_toggleViewForumAsMessages, new lu9(z6cVar, b2));
            z7c.N0(hw1Var);
            return;
        }
        ca7 ca7Var = null;
        if (i == 10) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            long j4 = 0;
            for (int i9 = 1; i9 >= 0; i9--) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < sparseArrayArr2[i9].size(); i10++) {
                    arrayList.add(Integer.valueOf(sparseArrayArr2[i9].keyAt(i10)));
                }
                if (hw1Var.h == null) {
                    Collections.sort(arrayList);
                } else {
                    Collections.sort(arrayList, Collections.reverseOrder());
                }
                for (int i11 = 0; i11 < arrayList.size(); i11++) {
                    ca7 ca7Var2 = (ca7) sparseArrayArr2[i9].get(((Integer) arrayList.get(i11)).intValue());
                    if (spannableStringBuilder.length() != 0) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                    }
                    spannableStringBuilder.append((CharSequence) hw1.Z6(j4, ca7Var2, arrayList.size() != 1 && ((user2 = hw1Var.f) == null || !user2.self)));
                    j4 = ca7Var2.a1();
                }
            }
            if (spannableStringBuilder.length() != 0) {
                am.g(spannableStringBuilder);
                hw1Var.j6();
                hw1Var.N3.j(58, 0L, null);
            }
            hw1Var.M5(false);
            return;
        }
        if (i == 12) {
            if (hw1Var.getParentActivity() != null) {
                hw1Var.U5(null, null, false);
                return;
            }
            return;
        }
        if (i == 11) {
            hw1Var.ra(true);
            return;
        }
        if (i == 69) {
            hw1Var.Tb();
            return;
        }
        if (i == 70) {
            TLRPC.Chat chat = hw1Var.e;
            if (chat != null) {
                hw1Var.presentFragment(hw1.ha(-chat.linked_monoforum_id));
                return;
            }
            return;
        }
        if (i == 72) {
            long j5 = hw1Var.l6;
            if (ve2.p0(hw1Var.e)) {
                i8 = ((e) hw1Var).currentAccount;
                if (ve2.A(i8, hw1Var.e, 24)) {
                    j5 = hw1Var.s4;
                    j2 = hw1Var.l6;
                    long j6 = j5;
                    i7 = ((e) hw1Var).currentAccount;
                    o5b.v(i7, false).h0(j6, j2, false, false);
                    return;
                }
            }
            j2 = 0;
            long j62 = j5;
            i7 = ((e) hw1Var).currentAccount;
            o5b.v(i7, false).h0(j62, j2, false, false);
            return;
        }
        if (i == 71) {
            long j7 = hw1Var.l6;
            if (ve2.p0(hw1Var.e)) {
                i6 = ((e) hw1Var).currentAccount;
                if (ve2.A(i6, hw1Var.e, 24)) {
                    j7 = hw1Var.s4;
                    j = hw1Var.l6;
                    long j8 = j7;
                    i5 = ((e) hw1Var).currentAccount;
                    o5b.v(i5, false).z(j8, j, new oo1(this, j8, j, (byte) 1));
                    return;
                }
            }
            j = 0;
            long j82 = j7;
            i5 = ((e) hw1Var).currentAccount;
            o5b.v(i5, false).z(j82, j, new oo1(this, j82, j, (byte) 1));
            return;
        }
        if (i == 28) {
            if (hw1Var.Zb == null) {
                hw1Var.zc();
                return;
            } else {
                hw1Var.K7();
                return;
            }
        }
        byte b3 = 25;
        if (i == 25) {
            ArrayList arrayList2 = new ArrayList();
            for (int i12 = 1; i12 >= 0; i12--) {
                for (int i13 = 0; i13 < sparseArrayArr3[i12].size(); i13++) {
                    arrayList2.add((ca7) sparseArrayArr3[i12].valueAt(i13));
                }
                sparseArrayArr3[i12].clear();
                sparseArrayArr2[i12].clear();
                sparseArrayArr[i12].clear();
            }
            boolean z = hw1Var.x6 > 0;
            hw1Var.C7();
            hw1Var.jd(0, true);
            hw1Var.Jd(false);
            MediaController.e0(hw1Var.getParentActivity(), hw1Var.getAccountInstance(), arrayList2, new wr1(b, this, z));
            return;
        }
        if (i == 13) {
            if (hw1Var.getParentActivity() != null) {
                hw1Var.showDialog(ck.S(hw1Var.getParentActivity(), hw1Var.h, hw1Var.Ha).a);
                return;
            }
            return;
        }
        if (i == 15 || i == 16 || i == 26) {
            if (hw1Var.getParentActivity() != null) {
                if (i == 15 && ve2.p0(hw1Var.e)) {
                    if (hw1Var.s4 == 0 || (X1 = hw1Var.getMessagesController().X1(Long.valueOf(hw1Var.s4))) == null) {
                        return;
                    }
                    ck.q(hw1Var, -1, X1, hw1Var.e, true, new q11(this, X1, (byte) 17), hw1Var.getResourceProvider());
                    return;
                }
                TLRPC.ChatFull chatFull2 = hw1Var.s8;
                boolean z2 = chatFull2 != null && chatFull2.can_delete_channel;
                if (i != 26 && (i != 15 || hw1Var.h != null || (((user = hw1Var.f) == null || rjc.D(user) || rjc.z(hw1Var.f)) && ((chatFull = hw1Var.s8) == null || !chatFull.can_delete_channel)))) {
                    ck.r(hw1Var, i == 15, hw1Var.e, hw1Var.f, hw1Var.h == null ? (byte) 0 : (byte) 1, true, false, z2, new ph(this, i, z2));
                    return;
                } else {
                    boolean z3 = z2;
                    ck.q(hw1Var, -1, hw1Var.f, hw1Var.e, z3, new xr1(this, z3), hw1Var.getResourceProvider());
                    return;
                }
            }
            return;
        }
        if (i == 17) {
            if (hw1Var.f == null || hw1Var.getParentActivity() == null) {
                return;
            }
            TextView textView = hw1Var.a2;
            if (textView != null && textView.getTag() != null) {
                hw1Var.Ub(((Integer) hw1Var.a2.getTag()).intValue(), null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", hw1Var.f.id);
            bundle.putBoolean("addContact", true);
            hw1Var.presentFragment(new gw2(bundle));
            return;
        }
        if (i == 18) {
            hw1Var.Jc(false);
            return;
        }
        if (i == 24) {
            try {
                rx6 mediaDataController = hw1Var.getMediaDataController();
                long j9 = hw1Var.f.id;
                Pattern pattern = rx6.U1;
                mediaDataController.z0(j9, 0, null);
                return;
            } catch (Exception e) {
                lf4.g(e, true);
                return;
            }
        }
        if (i == 29) {
            if (!ve2.N(hw1Var.e)) {
                hw1Var.getNotificationCenter().k(ru7.q3, Long.valueOf(hw1Var.l6));
                return;
            }
            up0 up0Var = new up0(hw1Var.l6);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = hw1Var.S1;
            up0Var.U = tL_premium_boostsStatus;
            if (tL_premium_boostsStatus != null) {
                up0Var.getMessagesController().G0().b(up0Var.S, up0Var.U, new lp0(up0Var, (byte) 0));
            }
            hw1Var.presentFragment(up0Var);
            return;
        }
        if (i == 21) {
            int i14 = kj9.r1;
            int currentAccount = hw1Var.getCurrentAccount();
            Activity parentActivity = hw1Var.getParentActivity();
            long a = hw1Var.a();
            if (parentActivity != null) {
                kj9.y0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                return;
            }
            return;
        }
        if (i == 22) {
            for (int i15 = 0; i15 < 2; i15++) {
                for (int i16 = 0; i16 < sparseArrayArr[i15].size(); i16++) {
                    ca7 ca7Var3 = (ca7) sparseArrayArr[i15].valueAt(i16);
                    hw1Var.getMediaDataController().d(2, ca7Var3, ca7Var3.F0(), (int) (System.currentTimeMillis() / 1000), !hw1Var.r6);
                }
            }
            hw1Var.M5(false);
            return;
        }
        if (i == 23) {
            for (int i17 = 1; i17 >= 0; i17--) {
                if (ca7Var == null && sparseArrayArr3[i17].size() == 1) {
                    ArrayList arrayList3 = new ArrayList();
                    for (int i18 = 0; i18 < sparseArrayArr3[i17].size(); i18++) {
                        arrayList3.add(Integer.valueOf(sparseArrayArr3[i17].keyAt(i18)));
                    }
                    ca7Var = (ca7) hw1Var.G6[i17].get(((Integer) arrayList3.get(0)).intValue());
                }
                sparseArrayArr3[i17].clear();
                sparseArrayArr2[i17].clear();
                sparseArrayArr[i17].clear();
            }
            if (ca7Var == null || !ca7Var.D4()) {
                hw1Var.Ec(ca7Var, false);
            } else {
                hw1Var.v5 = ca7Var;
                hw1Var.Ua(ru7.t1);
            }
            hw1Var.C7();
            hw1Var.jd(0, true);
            hw1Var.Jd(false);
            return;
        }
        if (i == 64) {
            i3 = ((e) hw1Var).currentAccount;
            y89 c = z89.f(i3).c(hw1Var.e7());
            Activity parentActivity2 = hw1Var.getParentActivity();
            i4 = ((e) hw1Var).currentAccount;
            v89.i0(parentActivity2, i4, hw1Var.f4, c, hw1Var.getResourceProvider(), new y0(this, c, b3));
            return;
        }
        if (i == 14) {
            c8 c8Var = new c8(0, hw1Var.getResourceProvider(), this.a, true, true);
            c8Var.k(jh6.M0(2131753938, null), R.drawable.input_attach, null);
            c8Var.setOnClickListener(new u81(this, (byte) 9));
            t7 t7Var = hw1Var.j0;
            r6 r6Var = hw1Var.g0;
            r6Var.a();
            t7Var.U(c8Var, r6Var.m);
            return;
        }
        if (i == 30) {
            hw1Var.getSendMessagesHelper().q0(gfa.b("/help", hw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 31) {
            hw1Var.getSendMessagesHelper().q0(gfa.b("/settings", hw1Var.l6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 40) {
            hw1Var.Ca(hw1Var.j8() ? "" : null);
            return;
        }
        if (i == 62) {
            hw1Var.getMessagesController().l4.K(hw1Var.a(), false, true);
            if (hw1Var.getMessagesController().l4.L(hw1Var.a(), true)) {
                return;
            }
            hw1Var.Cd(true);
            return;
        }
        if (i == 32 || i == 33) {
            if (hw1Var.f == null || hw1Var.getParentActivity() == null) {
                return;
            }
            TLRPC.User user3 = hw1Var.f;
            boolean z4 = i == 33;
            TLRPC.UserFull userFull = hw1Var.t8;
            gtc.m(user3, z4, userFull != null && userFull.video_calls_available, hw1Var.getParentActivity(), hw1Var.getMessagesController().Y1(hw1Var.f.id), hw1Var.getAccountInstance());
            return;
        }
        if (i == 27) {
            hw1Var.bc();
            return;
        }
        if (i == 60) {
            if (hw1Var.r4 != null) {
                z6c z6cVar2 = hw1Var.getMessagesController().j4;
                long j10 = hw1Var.e.id;
                TLRPC.TL_forumTopic tL_forumTopic = hw1Var.r4;
                int i19 = tL_forumTopic.id;
                tL_forumTopic.closed = true;
                z6cVar2.z(i19, j10, true);
                hw1Var.Dd();
                hw1Var.Rc(false);
                hw1Var.Cd(true);
                return;
            }
            return;
        }
        if (i == 61) {
            z7c.N0(hw1Var);
            return;
        }
        if (i == 65) {
            am.g(hw1Var.e4.link);
            m41.b0(LaunchActivity.Q()).k(false).j();
            return;
        }
        if (i == 66) {
            Runnable runnable = new Runnable(this) { // from class: vr1
                public final /* synthetic */ yr1 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = r2;
                    yr1 yr1Var = this.b;
                    switch (b22) {
                        case 0:
                            yr1Var.b.finishFragment();
                            break;
                        default:
                            hw1 hw1Var2 = yr1Var.b;
                            Intent intent = new Intent(hw1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                            intent.setAction("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", hw1Var2.e4.link);
                            hw1Var2.startActivityForResult(intent, 500);
                            break;
                    }
                }
            };
            if (hw1Var.a0.B()) {
                hw1Var.Zb(runnable);
                return;
            } else {
                runnable.run();
                return;
            }
        }
        if (i == 67) {
            Activity parentActivity3 = hw1Var.getParentActivity();
            i2 = ((e) hw1Var).currentAccount;
            TL_account.TL_businessChatLink tL_businessChatLink = hw1Var.e4;
            ewbVar = ((e) hw1Var).resourceProvider;
            w51.h0(parentActivity3, i2, tL_businessChatLink, ewbVar);
            return;
        }
        if (i == 68) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, hw1Var.getResourceProvider(), hw1Var.getParentActivity());
            String M0 = jh6.M0(2131752682, null);
            ce ceVar = alertDialog$Builder.a;
            ceVar.S = M0;
            ceVar.U = jh6.M0(2131752683, null);
            alertDialog$Builder.j(jh6.M0(2131745979, null), new bf1(this, (byte) 8));
            alertDialog$Builder.g(jh6.M0(2131752564, null), null);
            hw1Var.showDialog(ceVar);
            TextView textView2 = (TextView) ceVar.d(-1);
            if (textView2 != null) {
                hxb.X(textView2, jwb.q7, hw1Var.getResourceProvider());
                return;
            }
            return;
        }
        if (i == 75) {
            if (!hw1Var.l8() || hw1Var.D6() == null) {
                return;
            }
            am.w1(hw1Var.m1);
            hw1Var.n0.requestLayout();
            s8c s8cVar2 = hw1Var.n0;
            s8cVar2.n();
            s8cVar2.a(1.0f, 0.0f);
            return;
        }
        if (i == 73) {
            f6c g0 = f6c.g0(-hw1Var.l6, 0L);
            g0.E = hw1Var;
            hw1Var.presentFragment(g0);
        } else if (i == 888) {
            hw1Var.dumpCanvas();
        } else if (i == 889) {
            HashSet hashSet = o.d1;
            m41.b0(hw1Var).t("No rich message copied", null).j();
        }
    }
}
