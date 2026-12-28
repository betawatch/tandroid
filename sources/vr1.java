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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vr1 extends c6 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ yv1 b;

    public vr1(yv1 yv1Var, Context context) {
        this.b = yv1Var;
        this.a = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c6
    public final void b(int i) {
        int i2;
        qzc qzcVar;
        vub vubVar;
        qzc b2;
        int i3;
        wie wieVar;
        int i4;
        int i5;
        long j;
        int i6;
        int i7;
        long j2;
        int i8;
        int i9;
        qzc qzcVar2;
        a aVar;
        nve nveVar;
        yv1 yv1Var = this.b;
        SparseArray[] sparseArrayArr = yv1Var.v6;
        SparseArray[] sparseArrayArr2 = yv1Var.u6;
        SparseArray[] sparseArrayArr3 = yv1Var.t6;
        if (i != -2 && i != 75 && i != -1 && (nveVar = yv1Var.r0) != null && nveVar.y > 0.0f) {
            nveVar.d();
        }
        final byte b = 0;
        if (i == -1) {
            if (yv1Var.Nd.f) {
                yv1Var.Ua();
                return;
            }
            aVar = ((e) yv1Var).actionBar;
            if (aVar.D()) {
                yv1Var.S5(false);
                return;
            }
            if (yv1Var.k4 == 5 && (yv1Var.R6.isEmpty() || yv1Var.w4 == 0)) {
                yv1Var.Ic();
                return;
            }
            if (yv1Var.k4 == 6 && yv1Var.e0.C()) {
                yv1Var.mc(new Runnable(this) { // from class: tr1
                    public final /* synthetic */ vr1 b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b;
                        vr1 vr1Var = this.b;
                        switch (b3) {
                            case 0:
                                vr1Var.b.finishFragment();
                                break;
                            default:
                                yv1 yv1Var2 = vr1Var.b;
                                Intent intent = new Intent(yv1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                                intent.setAction("android.intent.action.SEND");
                                intent.setType("text/plain");
                                intent.putExtra("android.intent.extra.TEXT", yv1Var2.i4.link);
                                yv1Var2.startActivityForResult(intent, 500);
                                break;
                        }
                    }
                });
                return;
            } else {
                if (yv1Var.q5(true, true)) {
                    return;
                }
                yv1Var.finishFragment();
                return;
            }
        }
        byte b3 = 13;
        if (i == 59) {
            if (yv1Var.getUserConfig().e() == yv1Var.q6) {
                yv1Var.getMessagesController().i5(true);
                yv1Var.t1.e(false, true);
                return;
            }
            tte tteVar = yv1Var.getMessagesController().m4;
            long j3 = -yv1Var.q6;
            tteVar.getClass();
            asd asdVar = new asd();
            asdVar.channel = tteVar.getMessagesController().j1(j3);
            asdVar.enabled = false;
            tteVar.getConnectionsManager().sendRequest(asdVar, new kpa(tteVar, b3));
            uue.U0(yv1Var);
            return;
        }
        byte b4 = 10;
        xa7 xa7Var = null;
        if (i == 10) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            long j4 = 0;
            for (int i10 = 1; i10 >= 0; i10--) {
                ArrayList arrayList = new ArrayList();
                for (int i11 = 0; i11 < sparseArrayArr2[i10].size(); i11++) {
                    arrayList.add(Integer.valueOf(sparseArrayArr2[i10].keyAt(i11)));
                }
                if (yv1Var.h == null) {
                    Collections.sort(arrayList);
                } else {
                    Collections.sort(arrayList, Collections.reverseOrder());
                }
                for (int i12 = 0; i12 < arrayList.size(); i12++) {
                    xa7 xa7Var2 = (xa7) sparseArrayArr2[i10].get(((Integer) arrayList.get(i12)).intValue());
                    if (spannableStringBuilder.length() != 0) {
                        spannableStringBuilder.append((CharSequence) "\n\n");
                    }
                    spannableStringBuilder.append((CharSequence) yv1.i7(j4, xa7Var2, arrayList.size() != 1 && ((qzcVar2 = yv1Var.f) == null || !qzcVar2.self)));
                    j4 = xa7Var2.d1();
                }
            }
            if (spannableStringBuilder.length() != 0) {
                nm.g(spannableStringBuilder);
                yv1Var.o6();
                yv1Var.R3.j(58, 0L, null);
            }
            yv1Var.S5(false);
            return;
        }
        if (i == 12) {
            if (yv1Var.getParentActivity() != null) {
                yv1Var.a6(null, null, false);
                return;
            }
            return;
        }
        if (i == 11) {
            yv1Var.Ba(true);
            return;
        }
        if (i == 69) {
            yv1Var.fc();
            return;
        }
        if (i == 70) {
            tub tubVar = yv1Var.e;
            if (tubVar != null) {
                yv1Var.presentFragment(yv1.ra(-tubVar.linked_monoforum_id));
                return;
            }
            return;
        }
        if (i == 72) {
            long j5 = yv1Var.q6;
            if (pe2.p0(yv1Var.e)) {
                i9 = ((e) yv1Var).currentAccount;
                if (pe2.A(i9, yv1Var.e, 24)) {
                    j5 = yv1Var.w4;
                    j2 = yv1Var.q6;
                    long j6 = j5;
                    i8 = ((e) yv1Var).currentAccount;
                    o5b.v(i8, false).h0(j6, j2, false, false);
                    return;
                }
            }
            j2 = 0;
            long j62 = j5;
            i8 = ((e) yv1Var).currentAccount;
            o5b.v(i8, false).h0(j62, j2, false, false);
            return;
        }
        if (i == 71) {
            long j7 = yv1Var.q6;
            if (pe2.p0(yv1Var.e)) {
                i7 = ((e) yv1Var).currentAccount;
                if (pe2.A(i7, yv1Var.e, 24)) {
                    j7 = yv1Var.w4;
                    j = yv1Var.q6;
                    long j8 = j7;
                    i6 = ((e) yv1Var).currentAccount;
                    o5b.v(i6, false).z(j8, j, new po1(this, j8, j, (byte) 1));
                    return;
                }
            }
            j = 0;
            long j82 = j7;
            i6 = ((e) yv1Var).currentAccount;
            o5b.v(i6, false).z(j82, j, new po1(this, j82, j, (byte) 1));
            return;
        }
        if (i == 28) {
            if (yv1Var.fc == null) {
                yv1Var.Mc();
                return;
            } else {
                yv1Var.S7();
                return;
            }
        }
        if (i == 25) {
            ArrayList arrayList2 = new ArrayList();
            for (int i13 = 1; i13 >= 0; i13--) {
                for (int i14 = 0; i14 < sparseArrayArr3[i13].size(); i14++) {
                    arrayList2.add((xa7) sparseArrayArr3[i13].valueAt(i14));
                }
                sparseArrayArr3[i13].clear();
                sparseArrayArr2[i13].clear();
                sparseArrayArr[i13].clear();
            }
            boolean z = yv1Var.C6 > 0;
            yv1Var.K7();
            yv1Var.zd(0, true);
            yv1Var.Zd(false);
            MediaController.d0(yv1Var.getParentActivity(), yv1Var.getAccountInstance(), arrayList2, new ur1(this, z, b));
            return;
        }
        if (i == 13) {
            if (yv1Var.getParentActivity() != null) {
                yv1Var.showDialog(qk.S(yv1Var.getParentActivity(), yv1Var.h, yv1Var.Na).a);
                return;
            }
            return;
        }
        if (i == 15 || i == 16 || i == 26) {
            if (yv1Var.getParentActivity() != null) {
                if (i == 15 && pe2.p0(yv1Var.e)) {
                    if (yv1Var.w4 == 0 || (b2 = yv1Var.getMessagesController().b2(Long.valueOf(yv1Var.w4))) == null) {
                        return;
                    }
                    qk.q(yv1Var, -1, b2, yv1Var.e, true, new y11(this, b2, (byte) 17), yv1Var.getResourceProvider());
                    return;
                }
                vub vubVar2 = yv1Var.y8;
                boolean z2 = vubVar2 != null && vubVar2.can_delete_channel;
                if (i != 26) {
                    if (i == 15) {
                        i2 = (yv1Var.h != null || (((qzcVar = yv1Var.f) == null || n6f.D(qzcVar) || n6f.z(yv1Var.f)) && ((vubVar = yv1Var.y8) == null || !vubVar.can_delete_channel))) ? 15 : 15;
                    }
                    qk.r(yv1Var, i == i2, yv1Var.e, yv1Var.f, yv1Var.h == null ? (byte) 0 : (byte) 1, true, false, z2, new oi(this, i, z2));
                    return;
                }
                boolean z3 = z2;
                qk.q(yv1Var, -1, yv1Var.f, yv1Var.e, z3, new e51(this, z3, (byte) 2), yv1Var.getResourceProvider());
                return;
            }
            return;
        }
        if (i == 17) {
            if (yv1Var.f == null || yv1Var.getParentActivity() == null) {
                return;
            }
            TextView textView = yv1Var.e2;
            if (textView != null && textView.getTag() != null) {
                yv1Var.gc(((Integer) yv1Var.e2.getTag()).intValue(), null);
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", yv1Var.f.id);
            bundle.putBoolean("addContact", true);
            yv1Var.presentFragment(new bw2(bundle));
            return;
        }
        if (i == 18) {
            yv1Var.Xc(false);
            return;
        }
        if (i == 24) {
            try {
                sy6 mediaDataController = yv1Var.getMediaDataController();
                long j9 = yv1Var.f.id;
                Pattern pattern = sy6.X1;
                mediaDataController.A0(j9, 0, null);
                return;
            } catch (Exception e) {
                tg4.g(e, true);
                return;
            }
        }
        if (i == 29) {
            if (!pe2.N(yv1Var.e)) {
                yv1Var.getNotificationCenter().k(yv7.t3, Long.valueOf(yv1Var.q6));
                return;
            }
            hq0 hq0Var = new hq0(yv1Var.q6);
            ahd ahdVar = yv1Var.W1;
            hq0Var.X = ahdVar;
            if (ahdVar != null) {
                hq0Var.getMessagesController().I0().b(hq0Var.V, hq0Var.X, new aq0(hq0Var, (byte) 0));
            }
            yv1Var.presentFragment(hq0Var);
            return;
        }
        if (i == 21) {
            int i15 = uj9.u1;
            int currentAccount = yv1Var.getCurrentAccount();
            Activity parentActivity = yv1Var.getParentActivity();
            long a = yv1Var.a();
            if (parentActivity != null) {
                uj9.z0(currentAccount, parentActivity, a, false, false, new ArrayList(), null, null, new byte[0], null, null);
                return;
            }
            return;
        }
        if (i == 22) {
            for (int i16 = 0; i16 < 2; i16++) {
                for (int i17 = 0; i17 < sparseArrayArr[i16].size(); i17++) {
                    xa7 xa7Var3 = (xa7) sparseArrayArr[i16].valueAt(i17);
                    yv1Var.getMediaDataController().d(2, xa7Var3, xa7Var3.I0(), (int) (System.currentTimeMillis() / 1000), !yv1Var.w6);
                }
            }
            yv1Var.S5(false);
            return;
        }
        if (i == 23) {
            for (int i18 = 1; i18 >= 0; i18--) {
                if (xa7Var == null && sparseArrayArr3[i18].size() == 1) {
                    ArrayList arrayList3 = new ArrayList();
                    for (int i19 = 0; i19 < sparseArrayArr3[i18].size(); i19++) {
                        arrayList3.add(Integer.valueOf(sparseArrayArr3[i18].keyAt(i19)));
                    }
                    xa7Var = (xa7) yv1Var.L6[i18].get(((Integer) arrayList3.get(0)).intValue());
                }
                sparseArrayArr3[i18].clear();
                sparseArrayArr2[i18].clear();
                sparseArrayArr[i18].clear();
            }
            if (xa7Var == null || !xa7Var.P4()) {
                yv1Var.Sc(xa7Var, false);
            } else {
                yv1Var.A5 = xa7Var;
                yv1Var.eb(yv7.t1);
            }
            yv1Var.K7();
            yv1Var.zd(0, true);
            yv1Var.Zd(false);
            return;
        }
        if (i == 64) {
            i4 = ((e) yv1Var).currentAccount;
            p99 c = q99.f(i4).c(yv1Var.n7());
            Activity parentActivity2 = yv1Var.getParentActivity();
            i5 = ((e) yv1Var).currentAccount;
            m99.p0(parentActivity2, i5, yv1Var.j4, c, yv1Var.getResourceProvider(), new x0(this, c, (byte) 26));
            return;
        }
        if (i == 14) {
            a8 a8Var = new a8(0, yv1Var.getResourceProvider(), this.a, true, true);
            a8Var.k(ki6.M0(2131753906, null), R.drawable.input_attach, null);
            a8Var.setOnClickListener(new o81(this, b4));
            r7 r7Var = yv1Var.n0;
            q6 q6Var = yv1Var.k0;
            q6Var.a();
            r7Var.U(a8Var, q6Var.m);
            return;
        }
        if (i == 30) {
            yv1Var.getSendMessagesHelper().q0(tfa.c("/help", yv1Var.q6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 31) {
            yv1Var.getSendMessagesHelper().q0(tfa.c("/settings", yv1Var.q6, null, null, null, false, null, null, null, true, 0, 0, null, false));
            return;
        }
        if (i == 40) {
            yv1Var.Ma(yv1Var.t8() ? "" : null);
            return;
        }
        if (i == 62) {
            yv1Var.getMessagesController().o4.L(yv1Var.a(), false, true);
            if (yv1Var.getMessagesController().o4.M(yv1Var.a(), true)) {
                return;
            }
            yv1Var.Sd(true);
            return;
        }
        if (i == 32 || i == 33) {
            if (yv1Var.f == null || yv1Var.getParentActivity() == null) {
                return;
            }
            qzc qzcVar3 = yv1Var.f;
            boolean z4 = i == 33;
            rzc rzcVar = yv1Var.z8;
            yhf.m(qzcVar3, z4, rzcVar != null && rzcVar.video_calls_available, yv1Var.getParentActivity(), yv1Var.getMessagesController().c2(yv1Var.f.id), yv1Var.getAccountInstance());
            return;
        }
        if (i == 27) {
            yv1Var.oc();
            return;
        }
        if (i == 60) {
            if (yv1Var.v4 != null) {
                tte tteVar2 = yv1Var.getMessagesController().m4;
                long j10 = yv1Var.e.id;
                TLRPC.TL_forumTopic tL_forumTopic = yv1Var.v4;
                int i20 = tL_forumTopic.id;
                tL_forumTopic.closed = true;
                tteVar2.A(i20, j10, true);
                yv1Var.Td();
                yv1Var.fd(false);
                yv1Var.Sd(true);
                return;
            }
            return;
        }
        if (i == 61) {
            uue.U0(yv1Var);
            return;
        }
        if (i == 65) {
            nm.g(yv1Var.i4.link);
            u41.b0(LaunchActivity.R()).k(false).j();
            return;
        }
        if (i == 66) {
            Runnable runnable = new Runnable(this) { // from class: tr1
                public final /* synthetic */ vr1 b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b32 = r2;
                    vr1 vr1Var = this.b;
                    switch (b32) {
                        case 0:
                            vr1Var.b.finishFragment();
                            break;
                        default:
                            yv1 yv1Var2 = vr1Var.b;
                            Intent intent = new Intent(yv1Var2.getParentActivity(), (Class<?>) LaunchActivity.class);
                            intent.setAction("android.intent.action.SEND");
                            intent.setType("text/plain");
                            intent.putExtra("android.intent.extra.TEXT", yv1Var2.i4.link);
                            yv1Var2.startActivityForResult(intent, 500);
                            break;
                    }
                }
            };
            if (yv1Var.e0.C()) {
                yv1Var.mc(runnable);
                return;
            } else {
                runnable.run();
                return;
            }
        }
        if (i == 67) {
            Activity parentActivity3 = yv1Var.getParentActivity();
            i3 = ((e) yv1Var).currentAccount;
            wrb wrbVar = yv1Var.i4;
            wieVar = ((e) yv1Var).resourceProvider;
            e61.p0(parentActivity3, i3, wrbVar, wieVar);
            return;
        }
        if (i == 68) {
            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yv1Var.getResourceProvider(), yv1Var.getParentActivity());
            String M0 = ki6.M0(2131752650, null);
            ze zeVar = alertDialog$Builder.a;
            zeVar.V = M0;
            zeVar.X = ki6.M0(2131752651, null);
            alertDialog$Builder.j(ki6.M0(2131745885, null), new ld1(this, (byte) 9));
            alertDialog$Builder.g(ki6.M0(2131752532, null), null);
            yv1Var.showDialog(zeVar);
            TextView textView2 = (TextView) zeVar.d(-1);
            if (textView2 != null) {
                cke.X(textView2, aje.k7, yv1Var.getResourceProvider());
                return;
            }
            return;
        }
        if (i == 75) {
            if (!yv1Var.v8() || yv1Var.K6() == null) {
                return;
            }
            nm.x1(yv1Var.q1);
            yv1Var.r0.requestLayout();
            nve nveVar2 = yv1Var.r0;
            nveVar2.n();
            nveVar2.a(1.0f, 0.0f);
            return;
        }
        if (i == 73) {
            zse n0 = zse.n0(-yv1Var.q6, 0L);
            n0.H = yv1Var;
            yv1Var.presentFragment(n0);
        } else if (i == 888) {
            yv1Var.dumpCanvas();
        } else if (i == 889) {
            HashSet hashSet = l.g1;
            u41.b0(yv1Var).t("No rich message copied", null).j();
        }
    }
}
