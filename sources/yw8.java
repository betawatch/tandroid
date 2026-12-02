// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public class yw8 extends tb9 {
    public String E;
    public TLRPC.WebPage F;
    public boolean G;
    public xw8[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public yr8 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public yw8(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = H(eVar);
        J();
    }

    public static boolean F(int i, int i2) {
        if (!fg7.s1(i).M3() || dgc.h(i).p()) {
            return i2 == -1 || fg7.s1(i).E0.get(i2, -1) != -1;
        }
        return false;
    }

    public static xw8[] H(final e eVar) {
        xw8 xw8Var;
        xw8 xw8Var2;
        xw8 xw8Var3;
        xw8 xw8Var4;
        xw8 xw8Var5;
        xw8 xw8Var6;
        xw8 xw8Var7;
        xw8 xw8Var8;
        xw8 xw8Var9;
        xw8 xw8Var10;
        xw8 xw8Var11;
        xw8 xw8Var12;
        xw8 xw8Var13;
        xw8 xw8Var14;
        xw8 xw8Var15;
        xw8 xw8Var16;
        xw8 xw8Var17;
        xw8 xw8Var18;
        xw8 xw8Var19;
        xw8 xw8Var20;
        final int currentAccount = eVar.getCurrentAccount();
        xw8 xw8Var21 = new xw8(500, ue6.L0(2131751221), 0, new yr8(eVar, eVar.getResourceProvider(), (byte) 18));
        final byte b = 28;
        xw8 xw8Var22 = new xw8(501, ue6.L0(2131752510), 0, new Runnable() { // from class: tw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                int i = 0;
                e eVar2 = eVar;
                switch (b2) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        break;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ob6) arrayList.get(i)).f) {
                                ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        xw8Var22.h = "tg://settings/edit/change-number";
        final byte b2 = 10;
        xw8 xw8Var23 = new xw8(502, ue6.L0(2131754461), 0, new Runnable() { // from class: vw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                int i = 0;
                e eVar2 = eVar;
                switch (b3) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (dgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var23.h = "tg://settings/edit/add-account";
        final byte b3 = 21;
        xw8 xw8Var24 = new xw8(1, ue6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: vw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (dgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var24.h = "tg://settings/notifications";
        xw8 xw8Var25 = new xw8(2, ue6.L0(2131747592), ue6.L0(2131747636), R.drawable.msg_notifications, new ww8(eVar, (byte) 3));
        xw8Var25.h = "tg://settings/notifications/private-chats";
        xw8 xw8Var26 = new xw8(3, ue6.L0(2131747621), ue6.L0(2131747636), R.drawable.msg_notifications, new ww8(eVar, (byte) 15));
        xw8Var26.h = "tg://settings/notifications/groups";
        xw8 xw8Var27 = new xw8(4, ue6.L0(2131747635), ue6.L0(2131747636), R.drawable.msg_notifications, new nw1(eVar, (byte) 11));
        xw8Var27.h = "tg://settings/notifications/channels";
        xw8 xw8Var28 = new xw8(5, ue6.L0(2131742918), "callsSectionRow", ue6.L0(2131747636), R.drawable.msg_notifications, new nw1(eVar, (byte) 23));
        final byte b4 = 5;
        xw8 xw8Var29 = new xw8(6, ue6.L0(2131753718), "badgeNumberSection", ue6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                e eVar2 = eVar;
                switch (b5) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        break;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new f99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        break;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        break;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b5 = 17;
        xw8 xw8Var30 = new xw8(7, ue6.L0(2131748965), "inappSectionRow", ue6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b5;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        break;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new f99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        break;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        break;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        break;
                }
            }
        });
        xw8 xw8Var31 = new xw8(8, ue6.L0(2131751747), "contactJoinedRow", ue6.L0(2131747636), R.drawable.msg_notifications, new nw1(eVar, (byte) 27));
        xw8Var31.h = "tg://settings/notifications/new-contacts";
        final byte b6 = 28;
        xw8 xw8Var32 = new xw8(9, ue6.L0(2131746942), "pinnedMessageRow", ue6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b6;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        break;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new f99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        break;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        break;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        break;
                }
            }
        });
        xw8Var32.h = "tg://settings/notifications/pinned-messages";
        xw8 xw8Var33 = new xw8(10, ue6.L0(2131745826), "resetNotificationsRow", ue6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: tw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b2;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        break;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ob6) arrayList.get(i)).f) {
                                ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        xw8Var33.h = "tg://settings/notifications/reset";
        xw8 xw8Var34 = new xw8(11, ue6.L0(2131747590), "notificationsServiceRow", ue6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: tw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b3;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        break;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ob6) arrayList.get(i)).f) {
                                ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        final byte b7 = 22;
        xw8 xw8Var35 = new xw8(12, ue6.L0(2131747589), "notificationsServiceConnectionRow", ue6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: tw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b7;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        break;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ob6) arrayList.get(i)).f) {
                                ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        final byte b8 = 23;
        xw8 xw8Var36 = new xw8(13, ue6.L0(2131745989), "repeatRow", ue6.L0(2131747636), R.drawable.msg_notifications, new Runnable() { // from class: tw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b8;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        break;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ob6) arrayList.get(i)).f) {
                                ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        final byte b9 = 24;
        xw8 xw8Var37 = new xw8(100, ue6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: tw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b9;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        break;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ob6) arrayList.get(i)).f) {
                                ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        xw8Var37.h = "tg://settings/privacy";
        final byte b10 = 25;
        xw8 xw8Var38 = new xw8(or7.t1, ue6.L0(2131743580), ue6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: tw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b10;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        break;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ob6) arrayList.get(i)).f) {
                                ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        xw8Var38.h = "tg://settings/privacy/2sv";
        final byte b11 = 0;
        xw8 xw8Var39 = new xw8(or7.H1, ue6.L0(2131753835), ue6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: uw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b12 = b11;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b12) {
                    case 0:
                        if (dgc.h(i).q0 >= 0) {
                            eVar2.presentFragment(new g70());
                            break;
                        }
                        break;
                    default:
                        if (!dgc.h(i).p()) {
                            p31 b0 = p31.b0(eVar2);
                            b0.getClass();
                            o21 o21Var = new o21(b0.X(), null);
                            byte b13 = 0;
                            o21Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = ue6.M0(2131746471, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new m31(b0, b13), indexOf, lastIndexOf - 1, 33);
                            }
                            o21Var.b.setText(spannableStringBuilder);
                            o21Var.b.setSingleLine(false);
                            o21Var.b.setMaxLines(2);
                            b0.b(o21Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        xw8Var39.h = "tg://settings/privacy/auto-delete";
        final byte b12 = 26;
        xw8 xw8Var40 = new xw8(or7.s1, ue6.L0(2131747371), ue6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: tw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b22 = b12;
                int i = 0;
                e eVar2 = eVar;
                switch (b22) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        break;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ob6) arrayList.get(i)).f) {
                                ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        xw8Var40.h = "tg://settings/privacy/passcode";
        xw8 xw8Var41 = null;
        if (wja.i1) {
            xw8Var = xw8Var38;
            final byte b13 = 29;
            xw8Var2 = new xw8(or7.I1, ue6.L0(2131751159), "emailLoginRow", ue6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: tw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b22 = b13;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b22) {
                        case 0:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.b0(28700);
                            ub6Var.a0(8200);
                            break;
                        case 1:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.b0(28700);
                            ub6Var2.a0(4112);
                            break;
                        case 2:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.a0(360928);
                            break;
                        case 3:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.b0(360928);
                            ub6Var4.a0(32);
                            break;
                        case 4:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.b0(360928);
                            ub6Var5.a0(64);
                            break;
                        case 5:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.b0(360928);
                            ub6Var6.a0(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            ub6 ub6Var7 = new ub6();
                            eVar2.presentFragment(ub6Var7);
                            ub6Var7.b0(360928);
                            ub6Var7.a0(256);
                            break;
                        case 8:
                            ub6 ub6Var8 = new ub6();
                            eVar2.presentFragment(ub6Var8);
                            ub6Var8.b0(360928);
                            ub6Var8.a0(32768);
                            break;
                        case 9:
                            ub6 ub6Var9 = new ub6();
                            eVar2.presentFragment(ub6Var9);
                            ub6Var9.a0(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            ub6 ub6Var10 = new ub6();
                            eVar2.presentFragment(ub6Var10);
                            ub6Var10.a0(1024);
                            break;
                        case 12:
                            ub6 ub6Var11 = new ub6();
                            eVar2.presentFragment(ub6Var11);
                            ub6Var11.a0(2048);
                            break;
                        case 13:
                            ub6 ub6Var12 = new ub6();
                            eVar2.presentFragment(ub6Var12);
                            while (true) {
                                ArrayList arrayList = ub6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        case 14:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 15:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 16:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 17:
                            op8 op8Var = new op8(eVar2, 0, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            break;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            break;
                        case 19:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                            break;
                        case 20:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 23:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 24:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 25:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            break;
                        case 26:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            break;
                        case 27:
                            op8 op8Var2 = new op8(eVar2, 11, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            break;
                        case 28:
                            eVar2.presentFragment(new u8(3));
                            break;
                        default:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                    }
                }
            });
            xw8Var2.h = "tg://settings/privacy/login-email";
        } else {
            xw8Var = xw8Var38;
            xw8Var2 = null;
        }
        final byte b14 = 0;
        xw8 xw8Var42 = new xw8(101, ue6.L0(2131753666), ue6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: vw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b14;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (dgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var42.h = "tg://settings/privacy/blocked";
        final byte b15 = 1;
        xw8 xw8Var43 = new xw8(or7.u1, ue6.L0(2131745266), R.drawable.msg2_secret, new Runnable() { // from class: vw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b15;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (dgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var43.h = "tg://settings/devices";
        final byte b16 = 2;
        xw8 xw8Var44 = new xw8(or7.p1, ue6.L0(2131746506), ue6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: vw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b16;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (dgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var44.h = "tg://settings/privacy/phone-number/";
        final byte b17 = 3;
        xw8 xw8Var45 = new xw8(or7.m1, ue6.L0(2131746531), ue6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: vw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b17;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (dgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var45.h = "tg://settings/privacy/last-seen";
        final byte b18 = 4;
        xw8 xw8Var46 = new xw8(or7.n1, ue6.L0(2131746493), ue6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: vw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b18;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (dgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var46.h = "tg://settings/privacy/profile-photos";
        final byte b19 = 5;
        xw8 xw8Var47 = new xw8(or7.o1, ue6.L0(2131746553), ue6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: vw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b19;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (dgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var47.h = "tg://settings/privacy/forwards";
        final byte b20 = 6;
        xw8 xw8Var48 = new xw8(or7.F1, ue6.L0(2131746516), ue6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: vw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b20;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (dgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var48.h = "tg://settings/privacy/calls/p2p";
        final byte b21 = 7;
        xw8 xw8Var49 = new xw8(or7.q1, ue6.L0(2131752569), ue6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: vw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b21;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (dgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var49.h = "tg://settings/privacy/calls";
        final byte b22 = 9;
        xw8 xw8Var50 = new xw8(or7.r1, ue6.L0(2131746533), ue6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: vw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b22;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (dgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var50.h = "tg://settings/privacy/invites";
        final byte b23 = 1;
        xw8 xw8Var51 = new xw8(or7.G1, ue6.L0(2131746474), ue6.L0(2131746487), R.drawable.msg_secret, new Runnable() { // from class: uw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b23;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b122) {
                    case 0:
                        if (dgc.h(i).q0 >= 0) {
                            eVar2.presentFragment(new g70());
                            break;
                        }
                        break;
                    default:
                        if (!dgc.h(i).p()) {
                            p31 b0 = p31.b0(eVar2);
                            b0.getClass();
                            o21 o21Var = new o21(b0.X(), null);
                            byte b132 = 0;
                            o21Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = ue6.M0(2131746471, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new m31(b0, b132), indexOf, lastIndexOf - 1, 33);
                            }
                            o21Var.b.setText(spannableStringBuilder);
                            o21Var.b.setSingleLine(false);
                            o21Var.b.setMaxLines(2);
                            b0.b(o21Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        xw8Var51.h = "tg://settings/privacy/voice";
        if (fg7.s1(currentAccount).l4.U0.f()) {
            xw8Var3 = xw8Var51;
            final byte b24 = 11;
            xw8Var4 = new xw8(121, ue6.L0(2131754156), "newChatsRow", ue6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: vw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b32 = b24;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b32) {
                        case 0:
                            os8 os8Var = new os8();
                            os8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(os8Var);
                            return;
                        case 1:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 2:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            return;
                        case 3:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            return;
                        case 4:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            return;
                        case 5:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            return;
                        case 6:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            return;
                        case 7:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            return;
                        case 8:
                            op8 op8Var = new op8(eVar2, 1, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new PrivacyControlActivity(1, true));
                            return;
                        case 10:
                            break;
                        case 11:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 12:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 13:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new SessionsActivity(1));
                            return;
                        case 15:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 18:
                            op8 op8Var2 = new op8(eVar2, 2, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            return;
                        case 19:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 23:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 24:
                            SessionsActivity sessionsActivity = new SessionsActivity(0);
                            sessionsActivity.W = true;
                            eVar2.presentFragment(sessionsActivity);
                            return;
                        case 25:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 27:
                            eVar2.presentFragment(new l71());
                            return;
                        case 28:
                            eVar2.presentFragment(new l71());
                            return;
                        default:
                            op8 op8Var3 = new op8(eVar2, 8, false);
                            op8Var3.A0();
                            eVar2.showDialog(op8Var3);
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (dgc.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new xk6(i));
                    }
                }
            });
            xw8Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            xw8Var3 = xw8Var51;
            xw8Var4 = null;
        }
        final byte b25 = 12;
        xw8 xw8Var52 = new xw8(or7.w1, ue6.L0(2131751553), "deleteAccountRow", ue6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: vw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b25;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (dgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var52.h = "tg://settings/privacy/self-destruct";
        final byte b26 = 13;
        xw8 xw8Var53 = new xw8(or7.x1, ue6.L0(2131746513), "paymentsClearRow", ue6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: vw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b26;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (dgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var53.h = "tg://settings/privacy/data-settings/clear-payment-info";
        final byte b27 = 14;
        xw8 xw8Var54 = new xw8(or7.y1, ue6.L0(2131742456), ue6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: vw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b27;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (dgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var54.h = "tg://settings/privacy/active-websites";
        final byte b28 = 15;
        xw8 xw8Var55 = new xw8(or7.z1, ue6.L0(2131743936), "contactsDeleteRow", ue6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: vw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b28;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (dgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var55.h = "tg://settings/privacy/data-settings/delete-synced";
        final byte b29 = 16;
        xw8 xw8Var56 = new xw8(or7.A1, ue6.L0(2131743938), "contactsSyncRow", ue6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: vw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b29;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (dgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var56.h = "tg://settings/privacy/data-settings/sync-contacts";
        final byte b30 = 17;
        xw8 xw8Var57 = new xw8(or7.B1, ue6.L0(2131744052), "contactsSuggestRow", ue6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: vw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b30;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (dgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var57.h = "tg://settings/privacy/data-settings/suggest-contacts";
        final byte b31 = 19;
        xw8 xw8Var58 = new xw8(or7.C1, ue6.L0(2131748432), "secretMapRow", ue6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: vw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b31;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (dgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var58.h = "tg://settings/privacy/data-settings/map-provider";
        final byte b32 = 20;
        xw8 xw8Var59 = new xw8(or7.D1, ue6.L0(2131745399), "secretWebpageRow", ue6.L0(2131746487), R.drawable.msg2_secret, new Runnable() { // from class: vw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b32;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (dgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var59.h = "tg://settings/privacy/data-settings/link-previews";
        final byte b33 = 22;
        xw8 xw8Var60 = new xw8(or7.E1, ue6.L0(2131751412), R.drawable.msg2_devices, new Runnable() { // from class: vw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b33;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (dgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var60.h = "tg://settings/devices";
        final byte b34 = 23;
        xw8 xw8Var61 = new xw8(121, ue6.L0(2131743848), "terminateAllSessionsRow", ue6.L0(2131751412), R.drawable.msg2_devices, new Runnable() { // from class: vw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b34;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (dgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var61.h = "tg://settings/devices/terminate-sessions";
        final byte b35 = 24;
        xw8 xw8Var62 = new xw8(or7.F1, ue6.L0(2131748660), ue6.L0(2131751412), R.drawable.msg2_devices, new Runnable() { // from class: vw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b35;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (dgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var62.h = "tg://settings/devices/link-desktop";
        final byte b36 = 25;
        xw8 xw8Var63 = new xw8(or7.d3, ue6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: vw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b36;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (dgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var63.h = "tg://settings/privacy/data-settings";
        final byte b37 = 26;
        xw8 xw8Var64 = new xw8(or7.e3, ue6.L0(2131751633), "usageSectionRow", ue6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: vw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b37;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (dgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        final byte b38 = 27;
        xw8 xw8Var65 = new xw8(or7.f3, ue6.L0(2131744460), ue6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: vw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b38;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (dgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8Var65.h = "tg://settings/data/storage";
        final byte b39 = 28;
        xw8 xw8Var66 = new xw8(203, ue6.L0(2131748806), "keepMediaRow", ue6.L0(2131751634), ue6.L0(2131744460), R.drawable.msg2_data, new Runnable() { // from class: vw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b39;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        os8 os8Var = new os8();
                        os8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(os8Var);
                        return;
                    case 1:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 2:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        return;
                    case 5:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        return;
                    case 8:
                        op8 op8Var = new op8(eVar2, 1, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        return;
                    case 9:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 10:
                        break;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 16:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 2, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        return;
                    case 19:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 23:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 24:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 27:
                        eVar2.presentFragment(new l71());
                        return;
                    case 28:
                        eVar2.presentFragment(new l71());
                        return;
                    default:
                        op8 op8Var3 = new op8(eVar2, 8, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (dgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new xk6(i));
                }
            }
        });
        xw8 xw8Var67 = new xw8(or7.h3, ue6.L0(2131752032), "cacheRow", ue6.L0(2131751634), ue6.L0(2131744460), R.drawable.msg2_data, new ww8(eVar, (byte) 0));
        xw8 xw8Var68 = new xw8(or7.i3, ue6.L0(2131748517), "databaseRow", ue6.L0(2131751634), ue6.L0(2131744460), R.drawable.msg2_data, new ww8(eVar, (byte) 1));
        xw8 xw8Var69 = new xw8(or7.j3, ue6.L0(2131748041), ue6.L0(2131751634), R.drawable.msg2_data, new ww8(eVar, (byte) 2));
        xw8Var69.h = "tg://settings/data/usage";
        xw8 xw8Var70 = new xw8(or7.k3, ue6.L0(2131753752), "mediaDownloadSectionRow", ue6.L0(2131751634), R.drawable.msg2_data, new ww8(eVar, (byte) 4));
        xw8 xw8Var71 = new xw8(or7.l3, ue6.L0(2131742429), ue6.L0(2131751634), R.drawable.msg2_data, new ww8(eVar, (byte) 5));
        xw8 xw8Var72 = new xw8(or7.m3, ue6.L0(2131742431), ue6.L0(2131751634), R.drawable.msg2_data, new ww8(eVar, (byte) 6));
        xw8 xw8Var73 = new xw8(210, ue6.L0(2131742430), ue6.L0(2131751634), R.drawable.msg2_data, new ww8(eVar, (byte) 7));
        xw8 xw8Var74 = new xw8(or7.n3, ue6.L0(2131745825), "resetDownloadRow", ue6.L0(2131751634), R.drawable.msg2_data, new ww8(eVar, (byte) 8));
        xw8Var74.h = "tg://settings/data/auto-download/reset";
        xw8 xw8Var75 = new xw8(or7.r3, ue6.L0(2131744078), "streamSectionRow", ue6.L0(2131751634), R.drawable.msg2_data, new ww8(eVar, (byte) 9));
        xw8 xw8Var76 = new xw8(or7.s3, ue6.L0(2131751101), "enableStreamRow", ue6.L0(2131751634), R.drawable.msg2_data, new ww8(eVar, (byte) 11));
        xw8 xw8Var77 = new xw8(or7.t3, ue6.L0(2131752569), "callsSectionRow", ue6.L0(2131751634), R.drawable.msg2_data, new ww8(eVar, (byte) 12));
        xw8 xw8Var78 = new xw8(or7.u3, ue6.L0(2131742868), "useLessDataForCallsRow", ue6.L0(2131751634), R.drawable.msg2_data, new ww8(eVar, (byte) 13));
        xw8Var78.h = "tg://settings/data/use-less-data";
        xw8 xw8Var79 = new xw8(or7.v3, ue6.L0(2131742897), "quickRepliesRow", ue6.L0(2131751634), R.drawable.msg2_data, new ww8(eVar, (byte) 14));
        xw8 xw8Var80 = new xw8(or7.w3, ue6.L0(2131746315), ue6.L0(2131751634), R.drawable.msg2_data, new ww8(eVar, (byte) 16));
        xw8Var80.h = "tg://settings/data/proxy";
        xw8 xw8Var81 = new xw8(or7.v1, ue6.L0(2131746557), "clearDraftsRow", ue6.L0(2131751634), R.drawable.msg2_data, new ww8(eVar, (byte) 17));
        xw8Var81.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        xw8 xw8Var82 = new xw8(or7.y3, ue6.L0(2131745644), "saveToGallerySectionRow", ue6.L0(2131751634), R.drawable.msg2_data, new ww8(eVar, (byte) 18));
        xw8 xw8Var83 = new xw8(or7.z3, ue6.L0(2131745634), "saveToGalleryPeerRow", ue6.L0(2131751634), ue6.L0(2131745644), R.drawable.msg2_data, new ww8(eVar, (byte) 19));
        xw8Var83.h = "tg://settings/data/save-to-photos/chats";
        xw8 xw8Var84 = new xw8(or7.A3, ue6.L0(2131745641), "saveToGalleryGroupsRow", ue6.L0(2131751634), ue6.L0(2131745644), R.drawable.msg2_data, new ww8(eVar, (byte) 20));
        xw8Var84.h = "tg://settings/data/save-to-photos/groups";
        xw8 xw8Var85 = new xw8(or7.B3, ue6.L0(2131745643), "saveToGalleryChannelsRow", ue6.L0(2131751634), ue6.L0(2131745644), R.drawable.msg2_data, new nw1(eVar, (byte) 6));
        xw8Var85.h = "tg://settings/data/save-to-photos/channels";
        xw8 xw8Var86 = new xw8(or7.W4, ue6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 7));
        xw8Var86.h = "tg://settings/appearance/themes";
        xw8 xw8Var87 = new xw8(or7.X4, ue6.L0(2131743831), "textSizeHeaderRow", ue6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 8));
        xw8Var87.h = "tg://settings/appearance/text-size";
        xw8 xw8Var88 = new xw8(or7.Y4, ue6.L0(2131752523), ue6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 9));
        xw8Var88.h = "tg://settings/appearance/wallpapers";
        xw8 xw8Var89 = new xw8(or7.Z4, ue6.L0(2131745253), null, ue6.L0(2131752167), ue6.L0(2131752201), R.drawable.msg2_discussion, new nw1(eVar, (byte) 10));
        xw8 xw8Var90 = new xw8(or7.a5, ue6.L0(2131745822), "resetRow", ue6.L0(2131752167), ue6.L0(2131752201), R.drawable.msg2_discussion, new nw1(eVar, (byte) 12));
        xw8 xw8Var91 = new xw8(or7.c5, ue6.L0(2131751968), "themeHeaderRow", ue6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 13));
        xw8 xw8Var92 = new xw8(or7.p5, ue6.L0(2131752851), null, ue6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 14));
        xw8 xw8Var93 = new xw8(or7.q5, ue6.L0(2131751669), "createNewThemeRow", ue6.L0(2131752167), ue6.L0(2131752851), R.drawable.msg2_discussion, new nw1(eVar, (byte) 15));
        xw8Var93.h = "tg://settings/appearance/themes/create";
        xw8 xw8Var94 = new xw8(or7.r5, ue6.L0(2131752813), "bubbleRadiusHeaderRow", ue6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 17));
        xw8Var94.h = "tg://settings/appearance/message-corners";
        xw8 xw8Var95 = new xw8(or7.s5, ue6.L0(2131752182), "chatListHeaderRow", ue6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 18));
        xw8 xw8Var96 = new xw8(or7.t5, ue6.L0(2131752179), "swipeGestureHeaderRow", ue6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 19));
        xw8 xw8Var97 = new xw8(or7.u5, ue6.L0(2131754225), "appIconHeaderRow", ue6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 20));
        xw8Var97.h = "tg://settings/appearance/app-icon";
        xw8 xw8Var98 = new xw8(or7.b5, ue6.L0(2131753769), ue6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 21));
        xw8 xw8Var99 = new xw8(or7.y5, ue6.L0(2131747967), "nextMediaTapRow", ue6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 22));
        xw8Var99.h = "tg://settings/appearance/tap-for-next-media";
        xw8 xw8Var100 = new xw8(or7.x5, ue6.L0(2131746141), "raiseToListenRow", ue6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 24));
        xw8Var100.h = "tg://settings/data/raise-to-listen";
        xw8 xw8Var101 = new xw8(or7.g5, ue6.L0(2131746139), "raiseToSpeakRow", ue6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 25));
        xw8Var101.h = "tg://settings/data/raise-to-speak";
        xw8 xw8Var102 = new xw8(or7.w5, ue6.L0(2131747146), "pauseOnMediaRow", ue6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 26));
        xw8Var102.h = "tg://settings/data/pause-music";
        xw8 xw8Var103 = new xw8(or7.v5, ue6.L0(2131748182), "bluetoothScoRow", ue6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 28));
        xw8 xw8Var104 = new xw8(or7.e5, ue6.L0(2131751395), "directShareRow", ue6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 29));
        final byte b40 = 0;
        xw8 xw8Var105 = new xw8(or7.h5, ue6.L0(2131745347), "sendByEnterRow", ue6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b40;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        break;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new f99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        break;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        break;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b41 = 1;
        xw8 xw8Var106 = new xw8(or7.o5, ue6.L0(2131751324), "distanceRow", ue6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b41;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        break;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new f99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        break;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        break;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b42 = 2;
        xw8 xw8Var107 = new xw8(600, ue6.L0(2131744501), R.drawable.msg2_sticker, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b42;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        break;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new f99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        break;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        break;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        break;
                }
            }
        });
        xw8Var107.h = "tg://settings/appearance/stickers-and-emoji";
        final byte b43 = 3;
        xw8 xw8Var108 = new xw8(601, ue6.L0(2131744042), "suggestRow", ue6.L0(2131744501), R.drawable.msg2_sticker, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b43;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        break;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new f99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        break;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        break;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b44 = 4;
        xw8 xw8Var109 = new xw8(602, ue6.L0(2131750790), "featuredStickersHeaderRow", ue6.L0(2131744501), R.drawable.msg2_sticker, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b44;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        break;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new f99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        break;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        break;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b45 = 6;
        xw8 xw8Var110 = new xw8(603, ue6.L0(2131748422), null, ue6.L0(2131744501), R.drawable.msg2_sticker, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b45;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        break;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new f99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        break;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        break;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b46 = 7;
        xw8 xw8Var111 = new xw8(604, ue6.L0(2131754113), null, ue6.L0(2131744501), R.drawable.msg2_sticker, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b46;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        break;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new f99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        break;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        break;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        break;
                }
            }
        });
        xw8Var111.h = "tg://settings/appearance/stickers-and-emoji/archived";
        final byte b47 = 9;
        xw8 xw8Var112 = new xw8(605, ue6.L0(2131754118), null, ue6.L0(2131744501), R.drawable.msg2_sticker, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b47;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        break;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new f99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        break;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        break;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b48 = 10;
        xw8 xw8Var113 = new xw8(606, ue6.L0(2131748777), "largeEmojiRow", ue6.L0(2131744501), R.drawable.msg2_sticker, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b48;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        break;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new f99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        break;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        break;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        break;
                }
            }
        });
        xw8Var113.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        final byte b49 = 11;
        xw8 xw8Var114 = new xw8(607, ue6.L0(2131748465), null, ue6.L0(2131746782), ue6.L0(2131748593), R.drawable.msg2_battery, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b49;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        break;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new f99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        break;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        break;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b50 = 12;
        xw8 xw8Var115 = new xw8(608, ue6.L0(2131751153), null, ue6.L0(2131744501), R.drawable.input_smile, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b50;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        break;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new f99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        break;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        break;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        break;
                }
            }
        });
        xw8Var115.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        final byte b51 = 13;
        xw8 xw8Var116 = new xw8(609, ue6.L0(2131744056), "suggestAnimatedEmojiRow", ue6.L0(2131744501), ue6.L0(2131751153), R.drawable.input_smile, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b51;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        break;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new f99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        break;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        break;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        break;
                }
            }
        });
        xw8Var116.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        final byte b52 = 14;
        xw8 xw8Var117 = new xw8(610, ue6.L0(2131750792), "featuredStickersHeaderRow", ue6.L0(2131744501), ue6.L0(2131751153), R.drawable.input_smile, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b52;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        break;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new f99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        break;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        break;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b53 = 15;
        xw8 xw8Var118 = new xw8(611, ue6.L0(2131751307), null, ue6.L0(2131744501), R.drawable.msg2_sticker, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b53;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        break;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new f99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        break;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        break;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        break;
                }
            }
        });
        xw8Var118.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        final byte b54 = 16;
        xw8 xw8Var119 = new xw8(700, ue6.L0(2131750648), null, R.drawable.msg2_folder, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b54;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        break;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new f99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        break;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        break;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        break;
                }
            }
        });
        xw8Var119.h = "tg://settings/folders";
        final byte b55 = 25;
        xw8 xw8Var120 = new xw8(701, ue6.L0(2131751673), "createFilterRow", ue6.L0(2131750648), R.drawable.msg2_folder, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b55;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        break;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new f99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        break;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        break;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        break;
                }
            }
        });
        xw8Var120.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            xw8Var5 = xw8Var120;
            xw8Var6 = xw8Var111;
            xw8Var7 = xw8Var113;
            final byte b56 = 6;
            xw8Var8 = xw8Var115;
            xw8Var9 = new xw8(800, ue6.L0(2131743871), R.drawable.msg_settings_premium, new Runnable() { // from class: tw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b222 = b56;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b222) {
                        case 0:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.b0(28700);
                            ub6Var.a0(8200);
                            break;
                        case 1:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.b0(28700);
                            ub6Var2.a0(4112);
                            break;
                        case 2:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.a0(360928);
                            break;
                        case 3:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.b0(360928);
                            ub6Var4.a0(32);
                            break;
                        case 4:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.b0(360928);
                            ub6Var5.a0(64);
                            break;
                        case 5:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.b0(360928);
                            ub6Var6.a0(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            ub6 ub6Var7 = new ub6();
                            eVar2.presentFragment(ub6Var7);
                            ub6Var7.b0(360928);
                            ub6Var7.a0(256);
                            break;
                        case 8:
                            ub6 ub6Var8 = new ub6();
                            eVar2.presentFragment(ub6Var8);
                            ub6Var8.b0(360928);
                            ub6Var8.a0(32768);
                            break;
                        case 9:
                            ub6 ub6Var9 = new ub6();
                            eVar2.presentFragment(ub6Var9);
                            ub6Var9.a0(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            ub6 ub6Var10 = new ub6();
                            eVar2.presentFragment(ub6Var10);
                            ub6Var10.a0(1024);
                            break;
                        case 12:
                            ub6 ub6Var11 = new ub6();
                            eVar2.presentFragment(ub6Var11);
                            ub6Var11.a0(2048);
                            break;
                        case 13:
                            ub6 ub6Var12 = new ub6();
                            eVar2.presentFragment(ub6Var12);
                            while (true) {
                                ArrayList arrayList = ub6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        case 14:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 15:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 16:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 17:
                            op8 op8Var = new op8(eVar2, 0, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            break;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            break;
                        case 19:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                            break;
                        case 20:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 23:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 24:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 25:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            break;
                        case 26:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            break;
                        case 27:
                            op8 op8Var2 = new op8(eVar2, 11, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            break;
                        case 28:
                            eVar2.presentFragment(new u8(3));
                            break;
                        default:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                    }
                }
            });
        } else {
            xw8Var5 = xw8Var120;
            xw8Var6 = xw8Var111;
            xw8Var7 = xw8Var113;
            xw8Var8 = xw8Var115;
            xw8Var9 = null;
        }
        if (F(currentAccount, 0)) {
            final byte b57 = 17;
            xw8Var10 = new xw8(801, ue6.L0(2131746714), ue6.L0(2131743871), R.drawable.msg_settings_premium, new Runnable() { // from class: tw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b222 = b57;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b222) {
                        case 0:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.b0(28700);
                            ub6Var.a0(8200);
                            break;
                        case 1:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.b0(28700);
                            ub6Var2.a0(4112);
                            break;
                        case 2:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.a0(360928);
                            break;
                        case 3:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.b0(360928);
                            ub6Var4.a0(32);
                            break;
                        case 4:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.b0(360928);
                            ub6Var5.a0(64);
                            break;
                        case 5:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.b0(360928);
                            ub6Var6.a0(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            ub6 ub6Var7 = new ub6();
                            eVar2.presentFragment(ub6Var7);
                            ub6Var7.b0(360928);
                            ub6Var7.a0(256);
                            break;
                        case 8:
                            ub6 ub6Var8 = new ub6();
                            eVar2.presentFragment(ub6Var8);
                            ub6Var8.b0(360928);
                            ub6Var8.a0(32768);
                            break;
                        case 9:
                            ub6 ub6Var9 = new ub6();
                            eVar2.presentFragment(ub6Var9);
                            ub6Var9.a0(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            ub6 ub6Var10 = new ub6();
                            eVar2.presentFragment(ub6Var10);
                            ub6Var10.a0(1024);
                            break;
                        case 12:
                            ub6 ub6Var11 = new ub6();
                            eVar2.presentFragment(ub6Var11);
                            ub6Var11.a0(2048);
                            break;
                        case 13:
                            ub6 ub6Var12 = new ub6();
                            eVar2.presentFragment(ub6Var12);
                            while (true) {
                                ArrayList arrayList = ub6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        case 14:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 15:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 16:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 17:
                            op8 op8Var = new op8(eVar2, 0, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            break;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            break;
                        case 19:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                            break;
                        case 20:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 23:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 24:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 25:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            break;
                        case 26:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            break;
                        case 27:
                            op8 op8Var2 = new op8(eVar2, 11, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            break;
                        case 28:
                            eVar2.presentFragment(new u8(3));
                            break;
                        default:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                    }
                }
            });
        } else {
            xw8Var10 = null;
        }
        if (F(currentAccount, 11)) {
            final byte b58 = 27;
            xw8Var11 = new xw8(802, ue6.L0(2131746723), ue6.L0(2131743871), R.drawable.msg_settings_premium, new Runnable() { // from class: tw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b222 = b58;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b222) {
                        case 0:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.b0(28700);
                            ub6Var.a0(8200);
                            break;
                        case 1:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.b0(28700);
                            ub6Var2.a0(4112);
                            break;
                        case 2:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.a0(360928);
                            break;
                        case 3:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.b0(360928);
                            ub6Var4.a0(32);
                            break;
                        case 4:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.b0(360928);
                            ub6Var5.a0(64);
                            break;
                        case 5:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.b0(360928);
                            ub6Var6.a0(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            ub6 ub6Var7 = new ub6();
                            eVar2.presentFragment(ub6Var7);
                            ub6Var7.b0(360928);
                            ub6Var7.a0(256);
                            break;
                        case 8:
                            ub6 ub6Var8 = new ub6();
                            eVar2.presentFragment(ub6Var8);
                            ub6Var8.b0(360928);
                            ub6Var8.a0(32768);
                            break;
                        case 9:
                            ub6 ub6Var9 = new ub6();
                            eVar2.presentFragment(ub6Var9);
                            ub6Var9.a0(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            ub6 ub6Var10 = new ub6();
                            eVar2.presentFragment(ub6Var10);
                            ub6Var10.a0(1024);
                            break;
                        case 12:
                            ub6 ub6Var11 = new ub6();
                            eVar2.presentFragment(ub6Var11);
                            ub6Var11.a0(2048);
                            break;
                        case 13:
                            ub6 ub6Var12 = new ub6();
                            eVar2.presentFragment(ub6Var12);
                            while (true) {
                                ArrayList arrayList = ub6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        case 14:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 15:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 16:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 17:
                            op8 op8Var = new op8(eVar2, 0, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            break;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            break;
                        case 19:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                            break;
                        case 20:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 23:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 24:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 25:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            break;
                        case 26:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            break;
                        case 27:
                            op8 op8Var2 = new op8(eVar2, 11, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            break;
                        case 28:
                            eVar2.presentFragment(new u8(3));
                            break;
                        default:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                    }
                }
            });
        } else {
            xw8Var11 = null;
        }
        if (F(currentAccount, 1)) {
            final byte b59 = 8;
            xw8Var12 = new xw8(803, ue6.L0(2131746680), ue6.L0(2131743871), R.drawable.msg_settings_premium, new Runnable() { // from class: vw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b322 = b59;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b322) {
                        case 0:
                            os8 os8Var = new os8();
                            os8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(os8Var);
                            return;
                        case 1:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 2:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            return;
                        case 3:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            return;
                        case 4:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            return;
                        case 5:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            return;
                        case 6:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            return;
                        case 7:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            return;
                        case 8:
                            op8 op8Var = new op8(eVar2, 1, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new PrivacyControlActivity(1, true));
                            return;
                        case 10:
                            break;
                        case 11:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 12:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 13:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new SessionsActivity(1));
                            return;
                        case 15:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 18:
                            op8 op8Var2 = new op8(eVar2, 2, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            return;
                        case 19:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 23:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 24:
                            SessionsActivity sessionsActivity = new SessionsActivity(0);
                            sessionsActivity.W = true;
                            eVar2.presentFragment(sessionsActivity);
                            return;
                        case 25:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 27:
                            eVar2.presentFragment(new l71());
                            return;
                        case 28:
                            eVar2.presentFragment(new l71());
                            return;
                        default:
                            op8 op8Var3 = new op8(eVar2, 8, false);
                            op8Var3.A0();
                            eVar2.showDialog(op8Var3);
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (dgc.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new xk6(i));
                    }
                }
            });
        } else {
            xw8Var12 = null;
        }
        if (F(currentAccount, 2)) {
            final byte b60 = 18;
            xw8Var13 = new xw8(804, ue6.L0(2131746728), ue6.L0(2131743871), R.drawable.msg_settings_premium, new Runnable() { // from class: vw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b322 = b60;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b322) {
                        case 0:
                            os8 os8Var = new os8();
                            os8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(os8Var);
                            return;
                        case 1:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 2:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            return;
                        case 3:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            return;
                        case 4:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            return;
                        case 5:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            return;
                        case 6:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            return;
                        case 7:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            return;
                        case 8:
                            op8 op8Var = new op8(eVar2, 1, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new PrivacyControlActivity(1, true));
                            return;
                        case 10:
                            break;
                        case 11:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 12:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 13:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new SessionsActivity(1));
                            return;
                        case 15:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 18:
                            op8 op8Var2 = new op8(eVar2, 2, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            return;
                        case 19:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 23:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 24:
                            SessionsActivity sessionsActivity = new SessionsActivity(0);
                            sessionsActivity.W = true;
                            eVar2.presentFragment(sessionsActivity);
                            return;
                        case 25:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 27:
                            eVar2.presentFragment(new l71());
                            return;
                        case 28:
                            eVar2.presentFragment(new l71());
                            return;
                        default:
                            op8 op8Var3 = new op8(eVar2, 8, false);
                            op8Var3.A0();
                            eVar2.showDialog(op8Var3);
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (dgc.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new xk6(i));
                    }
                }
            });
        } else {
            xw8Var13 = null;
        }
        if (F(currentAccount, 8)) {
            final byte b61 = 29;
            xw8Var14 = new xw8(805, ue6.L0(2131746678), ue6.L0(2131743871), R.drawable.msg_settings_premium, new Runnable() { // from class: vw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b322 = b61;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b322) {
                        case 0:
                            os8 os8Var = new os8();
                            os8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(os8Var);
                            return;
                        case 1:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 2:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            return;
                        case 3:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            return;
                        case 4:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            return;
                        case 5:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            return;
                        case 6:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            return;
                        case 7:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            return;
                        case 8:
                            op8 op8Var = new op8(eVar2, 1, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            return;
                        case 9:
                            eVar2.presentFragment(new PrivacyControlActivity(1, true));
                            return;
                        case 10:
                            break;
                        case 11:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 12:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 13:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 14:
                            eVar2.presentFragment(new SessionsActivity(1));
                            return;
                        case 15:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 16:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 18:
                            op8 op8Var2 = new op8(eVar2, 2, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            return;
                        case 19:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 22:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 23:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 24:
                            SessionsActivity sessionsActivity = new SessionsActivity(0);
                            sessionsActivity.W = true;
                            eVar2.presentFragment(sessionsActivity);
                            return;
                        case 25:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 27:
                            eVar2.presentFragment(new l71());
                            return;
                        case 28:
                            eVar2.presentFragment(new l71());
                            return;
                        default:
                            op8 op8Var3 = new op8(eVar2, 8, false);
                            op8Var3.A0();
                            eVar2.showDialog(op8Var3);
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (dgc.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new xk6(i));
                    }
                }
            });
        } else {
            xw8Var14 = null;
        }
        xw8 xw8Var121 = F(currentAccount, 3) ? new xw8(806, ue6.L0(2131746708), ue6.L0(2131743871), R.drawable.msg_settings_premium, new ww8(eVar, (byte) 10)) : null;
        xw8 xw8Var122 = F(currentAccount, 4) ? new xw8(807, ue6.L0(2131746699), ue6.L0(2131743871), R.drawable.msg_settings_premium, new ww8(eVar, (byte) 21)) : null;
        xw8 xw8Var123 = F(currentAccount, 5) ? new xw8(808, ue6.L0(2131746692), ue6.L0(2131743871), R.drawable.msg_settings_premium, new nw1(eVar, (byte) 16)) : null;
        if (F(currentAccount, 9)) {
            final byte b62 = 8;
            xw8Var15 = new xw8(809, ue6.L0(2131746741), ue6.L0(2131743871), R.drawable.msg_settings_premium, new Runnable() { // from class: sw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b62;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                        case 1:
                            nm9.n(0, eVar2);
                            break;
                        case 2:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 3:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 4:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            eVar2.presentFragment(new gs(0));
                            break;
                        case 8:
                            op8 op8Var = new op8(eVar2, 9, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new gs(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.b0(3);
                            ub6Var.a0(2);
                            break;
                        case 12:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 13:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 14:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 15:
                            eVar2.presentFragment(new f99());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            op8 op8Var2 = new op8(eVar2, 6, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            break;
                        case 19:
                            op8 op8Var3 = new op8(eVar2, 7, false);
                            op8Var3.A0();
                            eVar2.showDialog(op8Var3);
                            break;
                        case 20:
                            op8 op8Var4 = new op8(eVar2, 10, false);
                            op8Var4.A0();
                            eVar2.showDialog(op8Var4);
                            break;
                        case 21:
                            op8 op8Var5 = new op8(eVar2, 12, false);
                            op8Var5.A0();
                            eVar2.showDialog(op8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new ub6());
                            break;
                        case 23:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.a0(3);
                            break;
                        case 24:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.b0(3);
                            ub6Var3.a0(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.b0(3);
                            ub6Var4.a0(2);
                            break;
                        case 27:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.a0(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.b0(28700);
                            ub6Var6.a0(16388);
                            break;
                    }
                }
            });
        } else {
            xw8Var15 = null;
        }
        if (F(currentAccount, 6)) {
            final byte b63 = 18;
            xw8Var16 = new xw8(810, ue6.L0(2131746703), ue6.L0(2131743871), R.drawable.msg_settings_premium, new Runnable() { // from class: sw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b63;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                        case 1:
                            nm9.n(0, eVar2);
                            break;
                        case 2:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 3:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 4:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            eVar2.presentFragment(new gs(0));
                            break;
                        case 8:
                            op8 op8Var = new op8(eVar2, 9, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new gs(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.b0(3);
                            ub6Var.a0(2);
                            break;
                        case 12:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 13:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 14:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 15:
                            eVar2.presentFragment(new f99());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            op8 op8Var2 = new op8(eVar2, 6, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            break;
                        case 19:
                            op8 op8Var3 = new op8(eVar2, 7, false);
                            op8Var3.A0();
                            eVar2.showDialog(op8Var3);
                            break;
                        case 20:
                            op8 op8Var4 = new op8(eVar2, 10, false);
                            op8Var4.A0();
                            eVar2.showDialog(op8Var4);
                            break;
                        case 21:
                            op8 op8Var5 = new op8(eVar2, 12, false);
                            op8Var5.A0();
                            eVar2.showDialog(op8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new ub6());
                            break;
                        case 23:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.a0(3);
                            break;
                        case 24:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.b0(3);
                            ub6Var3.a0(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.b0(3);
                            ub6Var4.a0(2);
                            break;
                        case 27:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.a0(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.b0(28700);
                            ub6Var6.a0(16388);
                            break;
                    }
                }
            });
        } else {
            xw8Var16 = null;
        }
        if (F(currentAccount, 7)) {
            final byte b64 = 19;
            xw8Var17 = new xw8(811, ue6.L0(2131746738), ue6.L0(2131743871), R.drawable.msg_settings_premium, new Runnable() { // from class: sw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b64;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                        case 1:
                            nm9.n(0, eVar2);
                            break;
                        case 2:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 3:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 4:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            eVar2.presentFragment(new gs(0));
                            break;
                        case 8:
                            op8 op8Var = new op8(eVar2, 9, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new gs(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.b0(3);
                            ub6Var.a0(2);
                            break;
                        case 12:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 13:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 14:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 15:
                            eVar2.presentFragment(new f99());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            op8 op8Var2 = new op8(eVar2, 6, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            break;
                        case 19:
                            op8 op8Var3 = new op8(eVar2, 7, false);
                            op8Var3.A0();
                            eVar2.showDialog(op8Var3);
                            break;
                        case 20:
                            op8 op8Var4 = new op8(eVar2, 10, false);
                            op8Var4.A0();
                            eVar2.showDialog(op8Var4);
                            break;
                        case 21:
                            op8 op8Var5 = new op8(eVar2, 12, false);
                            op8Var5.A0();
                            eVar2.showDialog(op8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new ub6());
                            break;
                        case 23:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.a0(3);
                            break;
                        case 24:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.b0(3);
                            ub6Var3.a0(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.b0(3);
                            ub6Var4.a0(2);
                            break;
                        case 27:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.a0(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.b0(28700);
                            ub6Var6.a0(16388);
                            break;
                    }
                }
            });
        } else {
            xw8Var17 = null;
        }
        if (F(currentAccount, 10)) {
            final byte b65 = 20;
            xw8Var18 = new xw8(812, ue6.L0(2131746736), ue6.L0(2131743871), R.drawable.msg_settings_premium, new Runnable() { // from class: sw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b65;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                        case 1:
                            nm9.n(0, eVar2);
                            break;
                        case 2:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 3:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 4:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            eVar2.presentFragment(new gs(0));
                            break;
                        case 8:
                            op8 op8Var = new op8(eVar2, 9, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new gs(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.b0(3);
                            ub6Var.a0(2);
                            break;
                        case 12:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 13:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 14:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 15:
                            eVar2.presentFragment(new f99());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            op8 op8Var2 = new op8(eVar2, 6, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            break;
                        case 19:
                            op8 op8Var3 = new op8(eVar2, 7, false);
                            op8Var3.A0();
                            eVar2.showDialog(op8Var3);
                            break;
                        case 20:
                            op8 op8Var4 = new op8(eVar2, 10, false);
                            op8Var4.A0();
                            eVar2.showDialog(op8Var4);
                            break;
                        case 21:
                            op8 op8Var5 = new op8(eVar2, 12, false);
                            op8Var5.A0();
                            eVar2.showDialog(op8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new ub6());
                            break;
                        case 23:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.a0(3);
                            break;
                        case 24:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.b0(3);
                            ub6Var3.a0(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.b0(3);
                            ub6Var4.a0(2);
                            break;
                        case 27:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.a0(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.b0(28700);
                            ub6Var6.a0(16388);
                            break;
                    }
                }
            });
        } else {
            xw8Var18 = null;
        }
        if (F(currentAccount, 12)) {
            final byte b66 = 21;
            xw8Var19 = new xw8(813, ue6.L0(2131746720), ue6.L0(2131743871), R.drawable.msg_settings_premium, new Runnable() { // from class: sw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b66;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                        case 1:
                            nm9.n(0, eVar2);
                            break;
                        case 2:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 3:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 4:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 5:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 6:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 7:
                            eVar2.presentFragment(new gs(0));
                            break;
                        case 8:
                            op8 op8Var = new op8(eVar2, 9, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            break;
                        case 9:
                            eVar2.presentFragment(new gs(1));
                            break;
                        case 10:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 11:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.b0(3);
                            ub6Var.a0(2);
                            break;
                        case 12:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 13:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 14:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                        case 15:
                            eVar2.presentFragment(new f99());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            op8 op8Var2 = new op8(eVar2, 6, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            break;
                        case 19:
                            op8 op8Var3 = new op8(eVar2, 7, false);
                            op8Var3.A0();
                            eVar2.showDialog(op8Var3);
                            break;
                        case 20:
                            op8 op8Var4 = new op8(eVar2, 10, false);
                            op8Var4.A0();
                            eVar2.showDialog(op8Var4);
                            break;
                        case 21:
                            op8 op8Var5 = new op8(eVar2, 12, false);
                            op8Var5.A0();
                            eVar2.showDialog(op8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new ub6());
                            break;
                        case 23:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.a0(3);
                            break;
                        case 24:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.b0(3);
                            ub6Var3.a0(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.b0(3);
                            ub6Var4.a0(2);
                            break;
                        case 27:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.a0(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.b0(28700);
                            ub6Var6.a0(16388);
                            break;
                    }
                }
            });
        } else {
            xw8Var19 = null;
        }
        final byte b67 = 22;
        xw8 xw8Var124 = new xw8(900, ue6.L0(2131746782), null, R.drawable.msg2_battery, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b67;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        break;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new f99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        break;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        break;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        break;
                }
            }
        });
        xw8Var124.h = "tg://settings/power-saving";
        final byte b68 = 23;
        xw8 xw8Var125 = new xw8(901, ue6.L0(2131748593), ue6.L0(2131746782), R.drawable.msg2_battery, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b68;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        break;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new f99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        break;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        break;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        break;
                }
            }
        });
        xw8Var125.h = "tg://settings/power-saving/stickers";
        final byte b69 = 24;
        xw8 xw8Var126 = new xw8(902, ue6.L0(2131748605), null, ue6.L0(2131746782), ue6.L0(2131748593), R.drawable.msg2_battery, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b69;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        break;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new f99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        break;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        break;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b70 = 26;
        xw8 xw8Var127 = new xw8(903, ue6.L0(2131748607), null, ue6.L0(2131746782), ue6.L0(2131748593), R.drawable.msg2_battery, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b70;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        break;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new f99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        break;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        break;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b71 = 27;
        xw8 xw8Var128 = new xw8(904, ue6.L0(2131748598), ue6.L0(2131746782), R.drawable.msg2_battery, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b71;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        break;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new f99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        break;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        break;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        break;
                }
            }
        });
        xw8Var128.h = "tg://settings/power-saving/emoji";
        final byte b72 = 29;
        xw8 xw8Var129 = new xw8(905, ue6.L0(2131748605), null, ue6.L0(2131746782), ue6.L0(2131748598), R.drawable.msg2_battery, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b72;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                    case 1:
                        nm9.n(0, eVar2);
                        break;
                    case 2:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 3:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 4:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 5:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 6:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 7:
                        eVar2.presentFragment(new gs(0));
                        break;
                    case 8:
                        op8 op8Var = new op8(eVar2, 9, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 9:
                        eVar2.presentFragment(new gs(1));
                        break;
                    case 10:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 11:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(3);
                        ub6Var.a0(2);
                        break;
                    case 12:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 14:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                    case 15:
                        eVar2.presentFragment(new f99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        op8 op8Var2 = new op8(eVar2, 6, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 19:
                        op8 op8Var3 = new op8(eVar2, 7, false);
                        op8Var3.A0();
                        eVar2.showDialog(op8Var3);
                        break;
                    case 20:
                        op8 op8Var4 = new op8(eVar2, 10, false);
                        op8Var4.A0();
                        eVar2.showDialog(op8Var4);
                        break;
                    case 21:
                        op8 op8Var5 = new op8(eVar2, 12, false);
                        op8Var5.A0();
                        eVar2.showDialog(op8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.b0(3);
                        ub6Var3.a0(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(3);
                        ub6Var4.a0(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(28700);
                        ub6Var6.a0(16388);
                        break;
                }
            }
        });
        final byte b73 = 0;
        xw8 xw8Var130 = new xw8(906, ue6.L0(2131748604), null, ue6.L0(2131746782), ue6.L0(2131748598), R.drawable.msg2_battery, new Runnable() { // from class: tw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b73;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        break;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ob6) arrayList.get(i)).f) {
                                ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        final byte b74 = 1;
        xw8 xw8Var131 = new xw8(907, ue6.L0(2131748607), null, ue6.L0(2131746782), ue6.L0(2131748598), R.drawable.msg2_battery, new Runnable() { // from class: tw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b74;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        break;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ob6) arrayList.get(i)).f) {
                                ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        final byte b75 = 2;
        xw8 xw8Var132 = new xw8(908, ue6.L0(2131748599), ue6.L0(2131746782), R.drawable.msg2_battery, new Runnable() { // from class: tw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b75;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        break;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ob6) arrayList.get(i)).f) {
                                ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        xw8Var132.h = "tg://settings/power-saving/effects";
        final byte b76 = 3;
        xw8 xw8Var133 = new xw8(909, ue6.L0(2131748602), null, ue6.L0(2131746782), ue6.L0(2131748599), R.drawable.msg2_battery, new Runnable() { // from class: tw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b76;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        break;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ob6) arrayList.get(i)).f) {
                                ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        xw8Var133.h = "tg://settings/power-saving/background";
        final byte b77 = 4;
        xw8 xw8Var134 = new xw8(910, ue6.L0(2131748590), null, ue6.L0(2131746782), ue6.L0(2131748599), R.drawable.msg2_battery, new Runnable() { // from class: tw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b77;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        break;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ob6) arrayList.get(i)).f) {
                                ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        final byte b78 = 5;
        xw8 xw8Var135 = new xw8(911, ue6.L0(2131748594), null, ue6.L0(2131746782), ue6.L0(2131748599), R.drawable.msg2_battery, new Runnable() { // from class: tw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b78;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        break;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ob6) arrayList.get(i)).f) {
                                ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        if (wja.o() >= 1) {
            final byte b79 = 7;
            xw8Var20 = new xw8(or7.w5, ue6.L0(2131748601), null, ue6.L0(2131746782), ue6.L0(2131748599), R.drawable.msg2_battery, new Runnable() { // from class: tw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b222 = b79;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b222) {
                        case 0:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.b0(28700);
                            ub6Var.a0(8200);
                            break;
                        case 1:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.b0(28700);
                            ub6Var2.a0(4112);
                            break;
                        case 2:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.a0(360928);
                            break;
                        case 3:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.b0(360928);
                            ub6Var4.a0(32);
                            break;
                        case 4:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.b0(360928);
                            ub6Var5.a0(64);
                            break;
                        case 5:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.b0(360928);
                            ub6Var6.a0(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            ub6 ub6Var7 = new ub6();
                            eVar2.presentFragment(ub6Var7);
                            ub6Var7.b0(360928);
                            ub6Var7.a0(256);
                            break;
                        case 8:
                            ub6 ub6Var8 = new ub6();
                            eVar2.presentFragment(ub6Var8);
                            ub6Var8.b0(360928);
                            ub6Var8.a0(32768);
                            break;
                        case 9:
                            ub6 ub6Var9 = new ub6();
                            eVar2.presentFragment(ub6Var9);
                            ub6Var9.a0(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            ub6 ub6Var10 = new ub6();
                            eVar2.presentFragment(ub6Var10);
                            ub6Var10.a0(1024);
                            break;
                        case 12:
                            ub6 ub6Var11 = new ub6();
                            eVar2.presentFragment(ub6Var11);
                            ub6Var11.a0(2048);
                            break;
                        case 13:
                            ub6 ub6Var12 = new ub6();
                            eVar2.presentFragment(ub6Var12);
                            while (true) {
                                ArrayList arrayList = ub6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        case 14:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 15:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 16:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 17:
                            op8 op8Var = new op8(eVar2, 0, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            break;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            break;
                        case 19:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                            break;
                        case 20:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 23:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 24:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 25:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            break;
                        case 26:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            break;
                        case 27:
                            op8 op8Var2 = new op8(eVar2, 11, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            break;
                        case 28:
                            eVar2.presentFragment(new u8(3));
                            break;
                        default:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                    }
                }
            });
        } else {
            xw8Var20 = null;
        }
        final byte b80 = 8;
        xw8 xw8Var136 = new xw8(912, ue6.L0(2131748595), null, ue6.L0(2131746782), ue6.L0(2131748599), R.drawable.msg2_battery, new Runnable() { // from class: tw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b80;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        break;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ob6) arrayList.get(i)).f) {
                                ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        final byte b81 = 9;
        xw8 xw8Var137 = new xw8(913, ue6.L0(2131748600), ue6.L0(2131746782), R.drawable.msg2_battery, new Runnable() { // from class: tw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b81;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        break;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ob6) arrayList.get(i)).f) {
                                ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        xw8Var137.h = "tg://settings/power-saving/call-animations";
        final byte b82 = 11;
        xw8 xw8Var138 = new xw8(or7.q3, ue6.L0(2131748603), ue6.L0(2131746782), R.drawable.msg2_battery, new Runnable() { // from class: tw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b82;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        break;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ob6) arrayList.get(i)).f) {
                                ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        xw8Var138.h = "tg://settings/power-saving/videos";
        final byte b83 = 12;
        xw8 xw8Var139 = new xw8(or7.p3, ue6.L0(2131748606), ue6.L0(2131746782), R.drawable.msg2_battery, new Runnable() { // from class: tw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b83;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        break;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ob6) arrayList.get(i)).f) {
                                ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        xw8Var139.h = "tg://settings/power-saving/gifs";
        final byte b84 = 13;
        xw8 xw8Var140 = new xw8(914, ue6.L0(2131748589), ue6.L0(2131746782), R.drawable.msg2_battery, new Runnable() { // from class: tw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b84;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        break;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ob6) arrayList.get(i)).f) {
                                ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        xw8Var140.h = "tg://settings/power-saving/transitions";
        final byte b85 = 14;
        xw8 xw8Var141 = new xw8(400, ue6.L0(2131748800), R.drawable.msg2_language, new Runnable() { // from class: tw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b85;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        break;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ob6) arrayList.get(i)).f) {
                                ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        xw8Var141.h = "tg://settings/language";
        final byte b86 = 15;
        xw8 xw8Var142 = new xw8(405, ue6.L0(2131745042), ue6.L0(2131748800), R.drawable.msg2_language, new Runnable() { // from class: tw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b86;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        break;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ob6) arrayList.get(i)).f) {
                                ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        xw8Var142.h = "tg://settings/language/show-button";
        if (fg7.s1(currentAccount).j4.r()) {
            final byte b87 = 16;
            xw8 xw8Var143 = new xw8(406, ue6.L0(2131751315), ue6.L0(2131748800), R.drawable.msg2_language, new Runnable() { // from class: tw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b222 = b87;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b222) {
                        case 0:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.b0(28700);
                            ub6Var.a0(8200);
                            break;
                        case 1:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.b0(28700);
                            ub6Var2.a0(4112);
                            break;
                        case 2:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.a0(360928);
                            break;
                        case 3:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.b0(360928);
                            ub6Var4.a0(32);
                            break;
                        case 4:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.b0(360928);
                            ub6Var5.a0(64);
                            break;
                        case 5:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.b0(360928);
                            ub6Var6.a0(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            ub6 ub6Var7 = new ub6();
                            eVar2.presentFragment(ub6Var7);
                            ub6Var7.b0(360928);
                            ub6Var7.a0(256);
                            break;
                        case 8:
                            ub6 ub6Var8 = new ub6();
                            eVar2.presentFragment(ub6Var8);
                            ub6Var8.b0(360928);
                            ub6Var8.a0(32768);
                            break;
                        case 9:
                            ub6 ub6Var9 = new ub6();
                            eVar2.presentFragment(ub6Var9);
                            ub6Var9.a0(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            ub6 ub6Var10 = new ub6();
                            eVar2.presentFragment(ub6Var10);
                            ub6Var10.a0(1024);
                            break;
                        case 12:
                            ub6 ub6Var11 = new ub6();
                            eVar2.presentFragment(ub6Var11);
                            ub6Var11.a0(2048);
                            break;
                        case 13:
                            ub6 ub6Var12 = new ub6();
                            eVar2.presentFragment(ub6Var12);
                            while (true) {
                                ArrayList arrayList = ub6Var12.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((ob6) arrayList.get(i)).f) {
                                    ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        case 14:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 15:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 16:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 17:
                            op8 op8Var = new op8(eVar2, 0, false);
                            op8Var.A0();
                            eVar2.showDialog(op8Var);
                            break;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            break;
                        case 19:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                            break;
                        case 20:
                            y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                            break;
                        case 21:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 22:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 23:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 24:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 25:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            break;
                        case 26:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            break;
                        case 27:
                            op8 op8Var2 = new op8(eVar2, 11, false);
                            op8Var2.A0();
                            eVar2.showDialog(op8Var2);
                            break;
                        case 28:
                            eVar2.presentFragment(new u8(3));
                            break;
                        default:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                    }
                }
            });
            xw8Var143.h = "tg://settings/language/do-not-translate";
            xw8Var41 = xw8Var143;
        }
        final byte b88 = 18;
        xw8 xw8Var144 = new xw8(402, ue6.L0(2131753971), ue6.L0(2131745194), R.drawable.msg2_help, new Runnable() { // from class: tw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b88;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        break;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ob6) arrayList.get(i)).f) {
                                ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        xw8Var144.h = "tg://settings/ask-question";
        final byte b89 = 19;
        xw8 xw8Var145 = new xw8(403, ue6.L0(2131743882), ue6.L0(2131745194), R.drawable.msg2_help, new Runnable() { // from class: tw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b89;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        break;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ob6) arrayList.get(i)).f) {
                                ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        xw8Var145.h = "tg://settings/faq";
        final byte b90 = 20;
        xw8 xw8Var146 = new xw8(404, ue6.L0(2131746499), ue6.L0(2131745194), R.drawable.msg2_help, new Runnable() { // from class: tw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b222 = b90;
                int i = 0;
                e eVar2 = eVar;
                switch (b222) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.b0(28700);
                        ub6Var.a0(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.b0(28700);
                        ub6Var2.a0(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.b0(360928);
                        ub6Var4.a0(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.b0(360928);
                        ub6Var5.a0(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.b0(360928);
                        ub6Var6.a0(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.b0(360928);
                        ub6Var7.a0(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.b0(360928);
                        ub6Var8.a0(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.a0(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.a0(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.a0(2048);
                        break;
                    case 13:
                        ub6 ub6Var12 = new ub6();
                        eVar2.presentFragment(ub6Var12);
                        while (true) {
                            ArrayList arrayList = ub6Var12.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((ob6) arrayList.get(i)).f) {
                                ub6Var12.b.j1(new vg(ub6Var12, i, (byte) 11), 700, true);
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 14:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 17:
                        op8 op8Var = new op8(eVar2, 0, false);
                        op8Var.A0();
                        eVar2.showDialog(op8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131743880, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ue6.M0(2131746497, null));
                        break;
                    case 21:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 22:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 23:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 25:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 26:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 27:
                        op8 op8Var2 = new op8(eVar2, 11, false);
                        op8Var2.A0();
                        eVar2.showDialog(op8Var2);
                        break;
                    case 28:
                        eVar2.presentFragment(new u8(3));
                        break;
                    default:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                }
            }
        });
        xw8Var146.h = "tg://settings/privacy-policy";
        return new xw8[]{xw8Var21, xw8Var22, xw8Var23, xw8Var24, xw8Var25, xw8Var26, xw8Var27, xw8Var28, xw8Var29, xw8Var30, xw8Var31, xw8Var32, xw8Var33, xw8Var34, xw8Var35, xw8Var36, xw8Var37, xw8Var, xw8Var39, xw8Var40, xw8Var2, xw8Var42, xw8Var43, xw8Var44, xw8Var45, xw8Var46, xw8Var47, xw8Var48, xw8Var49, xw8Var50, xw8Var3, xw8Var4, xw8Var52, xw8Var53, xw8Var54, xw8Var55, xw8Var56, xw8Var57, xw8Var58, xw8Var59, xw8Var60, xw8Var61, xw8Var62, xw8Var63, xw8Var64, xw8Var65, xw8Var66, xw8Var67, xw8Var68, xw8Var69, xw8Var70, xw8Var71, xw8Var72, xw8Var73, xw8Var74, xw8Var75, xw8Var76, xw8Var77, xw8Var78, xw8Var79, xw8Var80, xw8Var81, xw8Var82, xw8Var83, xw8Var84, xw8Var85, xw8Var86, xw8Var87, xw8Var88, xw8Var89, xw8Var90, xw8Var91, xw8Var92, xw8Var93, xw8Var94, xw8Var95, xw8Var96, xw8Var97, xw8Var98, xw8Var99, xw8Var100, xw8Var101, xw8Var102, xw8Var103, xw8Var104, xw8Var105, xw8Var106, xw8Var107, xw8Var108, xw8Var109, xw8Var110, xw8Var6, xw8Var112, xw8Var7, xw8Var114, xw8Var8, xw8Var116, xw8Var117, xw8Var118, xw8Var119, xw8Var5, xw8Var9, xw8Var10, xw8Var11, xw8Var12, xw8Var13, xw8Var14, xw8Var121, xw8Var122, xw8Var123, xw8Var15, xw8Var16, xw8Var17, xw8Var18, xw8Var19, xw8Var124, xw8Var125, xw8Var126, xw8Var127, xw8Var128, xw8Var129, xw8Var130, xw8Var131, xw8Var132, xw8Var133, xw8Var134, xw8Var135, xw8Var20, xw8Var136, xw8Var137, xw8Var138, xw8Var139, xw8Var140, xw8Var141, xw8Var142, xw8Var41, xw8Var144, xw8Var145, xw8Var146};
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        return zc9Var.f == 0;
    }

    public final void E(Object obj) {
        ArrayList arrayList = this.w;
        int indexOf = arrayList.indexOf(obj);
        if (indexOf >= 0) {
            arrayList.remove(indexOf);
        }
        arrayList.add(0, obj);
        if (!this.x) {
            f();
        }
        if (arrayList.size() > 20) {
            nf4.w(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof xw8) {
                ((xw8) obj2).g = i;
            } else if (obj2 instanceof sf7) {
                ((sf7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        fg7.e1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void G() {
        int i = this.f;
        TLRPC.WebPage webPage = fg7.s1(i).j2;
        this.F = webPage;
        if (webPage != null) {
            this.d.addAll(fg7.s1(i).i2);
        }
        if (this.F != null || this.G) {
            return;
        }
        this.G = true;
        TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
        tL_messages_getWebPage.url = ue6.M0(2131743880, null);
        tL_messages_getWebPage.hash = 0;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWebPage, new l45(this, (byte) 22));
    }

    public final void I(String str) {
        this.E = str;
        if (this.y != null) {
            Utilities.g.a(this.y);
            this.y = null;
        }
        if (!TextUtils.isEmpty(str)) {
            zp3 zp3Var = Utilities.g;
            yr8 yr8Var = new yr8(this, str, (byte) 20);
            this.y = yr8Var;
            zp3Var.d(yr8Var, 300L);
            return;
        }
        this.x = false;
        this.r.clear();
        this.s.clear();
        this.n.clear();
        e eVar = this.e;
        if (eVar instanceof ProfileActivity) {
            try {
                ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                ((ProfileActivity) this.e).P.d.setText(ue6.M0(2131745192, null));
            } catch (Exception e) {
                zd4.g(e, true);
            }
        }
        f();
    }

    public final void J() {
        String[] strArr;
        xw8 xw8Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            xw8[] xw8VarArr = this.c;
            if (i >= xw8VarArr.length) {
                break;
            }
            xw8 xw8Var2 = xw8VarArr[i];
            if (xw8Var2 != null) {
                hashMap.put(Integer.valueOf(xw8Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = fg7.e1().getStringSet("settingsSearchRecent2", null);
        ArrayList arrayList = this.w;
        if (stringSet != null) {
            Iterator<String> it = stringSet.iterator();
            while (it.hasNext()) {
                try {
                    SerializedData serializedData = new SerializedData(Utilities.v(it.next()));
                    int readInt32 = serializedData.readInt32(false);
                    int readInt322 = serializedData.readInt32(false);
                    if (readInt322 == 0) {
                        String readString = serializedData.readString(false);
                        int readInt323 = serializedData.readInt32(false);
                        if (readInt323 > 0) {
                            strArr = new String[readInt323];
                            for (int i2 = 0; i2 < readInt323; i2++) {
                                strArr[i2] = serializedData.readString(false);
                            }
                        } else {
                            strArr = null;
                        }
                        sf7 sf7Var = new sf7(readString, strArr, serializedData.readString(false));
                        sf7Var.d = readInt32;
                        arrayList.add(sf7Var);
                    } else if (readInt322 == 1 && (xw8Var = (xw8) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null) {
                        xw8Var.g = readInt32;
                        arrayList.add(xw8Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new zp7(this, (byte) 10));
    }

    @Override // cc9
    public final int b() {
        int size;
        int size2;
        int i = 0;
        if (this.x) {
            size = this.r.size();
            if (!this.s.isEmpty()) {
                size2 = this.s.size();
                i = size2 + 1;
            }
        } else {
            ArrayList arrayList = this.w;
            size = arrayList.isEmpty() ? 0 : arrayList.size() + 1;
            ArrayList arrayList2 = this.d;
            if (!arrayList2.isEmpty()) {
                size2 = arrayList2.size();
                i = size2 + 1;
            }
        }
        return size + i;
    }

    @Override // cc9
    public final int d(int i) {
        if (!this.x) {
            ArrayList arrayList = this.w;
            if (i == 0) {
                if (!arrayList.isEmpty()) {
                    return 2;
                }
            } else if (arrayList.isEmpty() || i != arrayList.size() + 1) {
                return 0;
            }
        } else if (i < this.r.size() || i != this.r.size()) {
            return 0;
        }
        return 1;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ((m85) view).setText(ue6.M0(2131745197, null));
                return;
            } else {
                if (i2 == 2) {
                    ((li5) view).setText(ue6.M0(2131745184, null));
                    return;
                }
                return;
            }
        }
        cha chaVar = (cha) view;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i >= size) {
                int k = et2.k(1, i, arrayList);
                chaVar.a((CharSequence) this.n.get(this.r.size() + k), ((sf7) this.s.get(k)).b, true, k < this.r.size() - 1);
                return;
            } else {
                xw8 xw8Var = (xw8) arrayList.get(i);
                xw8 xw8Var2 = i > 0 ? (xw8) this.r.get(i - 1) : null;
                chaVar.b((CharSequence) this.n.get(i), xw8Var.d, (xw8Var2 == null || xw8Var2.e != xw8Var.e) ? xw8Var.e : 0, i < this.r.size() - 1);
                return;
            }
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i >= arrayList2.size()) {
            int k2 = et2.k(1, i, arrayList2);
            sf7 sf7Var = (sf7) this.d.get(k2);
            chaVar.a(sf7Var.a, sf7Var.b, true, k2 < arrayList2.size() - 1);
            return;
        }
        Object obj = arrayList2.get(i);
        if (obj instanceof xw8) {
            xw8 xw8Var3 = (xw8) obj;
            chaVar.a(xw8Var3.a, xw8Var3.d, false, i < arrayList2.size() - 1);
        } else if (obj instanceof sf7) {
            sf7 sf7Var2 = (sf7) obj;
            chaVar.a(sf7Var2.a, sf7Var2.b, true, i < arrayList2.size() - 1);
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        Context context = this.h;
        View li5Var = i != 0 ? i != 1 ? new li5(context, 16) : new m85(context, null) : new cha(context);
        li5Var.setLayoutParams(new lc9(-1, -2));
        return new eb9(li5Var);
    }
}
