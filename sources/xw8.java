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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class xw8 extends sb9 {
    public String E;
    public TLRPC.WebPage F;
    public boolean G;
    public ww8[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public is8 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public xw8(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = H(eVar);
        J();
    }

    public static boolean F(int i, int i2) {
        if (!fg7.s1(i).M3() || bgc.h(i).p()) {
            return i2 == -1 || fg7.s1(i).E0.get(i2, -1) != -1;
        }
        return false;
    }

    public static ww8[] H(final e eVar) {
        ww8 ww8Var;
        ww8 ww8Var2;
        ww8 ww8Var3;
        ww8 ww8Var4;
        ww8 ww8Var5;
        ww8 ww8Var6;
        ww8 ww8Var7;
        ww8 ww8Var8;
        ww8 ww8Var9;
        ww8 ww8Var10;
        ww8 ww8Var11;
        ww8 ww8Var12;
        ww8 ww8Var13;
        ww8 ww8Var14;
        ww8 ww8Var15;
        ww8 ww8Var16;
        ww8 ww8Var17;
        ww8 ww8Var18;
        ww8 ww8Var19;
        ww8 ww8Var20;
        final int currentAccount = eVar.getCurrentAccount();
        final byte b = 17;
        ww8 ww8Var21 = new ww8(500, ve6.L0(2131751221), 0, new is8(eVar, eVar.getResourceProvider(), b));
        final byte b2 = 28;
        ww8 ww8Var22 = new ww8(501, ve6.L0(2131752510), 0, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b3 = b2;
                int i = 0;
                e eVar2 = eVar;
                switch (b3) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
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
                        np8 np8Var = new np8(eVar2, 0, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        np8 np8Var2 = new np8(eVar2, 11, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
        ww8Var22.h = "tg://settings/edit/change-number";
        final byte b3 = 10;
        ww8 ww8Var23 = new ww8(502, ve6.L0(2131754461), 0, new Runnable() { // from class: uw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b4 = b3;
                int i = 0;
                e eVar2 = eVar;
                switch (b4) {
                    case 0:
                        ns8 ns8Var = new ns8();
                        ns8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ns8Var);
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
                        np8 np8Var = new np8(eVar2, 1, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        np8 np8Var2 = new np8(eVar2, 2, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
                        np8 np8Var3 = new np8(eVar2, 8, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (bgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new yk6(i));
                }
            }
        });
        ww8Var23.h = "tg://settings/edit/add-account";
        final byte b4 = 21;
        ww8 ww8Var24 = new ww8(1, ve6.L0(2131747641), R.drawable.msg_notifications, new Runnable() { // from class: uw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b4;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ns8 ns8Var = new ns8();
                        ns8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ns8Var);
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
                        np8 np8Var = new np8(eVar2, 1, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        np8 np8Var2 = new np8(eVar2, 2, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
                        np8 np8Var3 = new np8(eVar2, 8, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (bgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new yk6(i));
                }
            }
        });
        ww8Var24.h = "tg://settings/notifications";
        ww8 ww8Var25 = new ww8(2, ve6.L0(2131747597), ve6.L0(2131747641), R.drawable.msg_notifications, new vw8(eVar, (byte) 3));
        ww8Var25.h = "tg://settings/notifications/private-chats";
        ww8 ww8Var26 = new ww8(3, ve6.L0(2131747626), ve6.L0(2131747641), R.drawable.msg_notifications, new vw8(eVar, (byte) 15));
        ww8Var26.h = "tg://settings/notifications/groups";
        ww8 ww8Var27 = new ww8(4, ve6.L0(2131747640), ve6.L0(2131747641), R.drawable.msg_notifications, new nw1(eVar, (byte) 11));
        ww8Var27.h = "tg://settings/notifications/channels";
        ww8 ww8Var28 = new ww8(5, ve6.L0(2131742923), "callsSectionRow", ve6.L0(2131747641), R.drawable.msg_notifications, new nw1(eVar, (byte) 23));
        final byte b5 = 5;
        ww8 ww8Var29 = new ww8(6, ve6.L0(2131753718), "badgeNumberSection", ve6.L0(2131747641), R.drawable.msg_notifications, new Runnable() { // from class: rw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b6 = b5;
                e eVar2 = eVar;
                switch (b6) {
                    case 0:
                    case 1:
                        mm9.n(0, eVar2);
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
                        np8 np8Var = new np8(eVar2, 9, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new d99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        np8 np8Var2 = new np8(eVar2, 6, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
                        break;
                    case 19:
                        np8 np8Var3 = new np8(eVar2, 7, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        break;
                    case 20:
                        np8 np8Var4 = new np8(eVar2, 10, false);
                        np8Var4.A0();
                        eVar2.showDialog(np8Var4);
                        break;
                    case 21:
                        np8 np8Var5 = new np8(eVar2, 12, false);
                        np8Var5.A0();
                        eVar2.showDialog(np8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        break;
                }
            }
        });
        ww8 ww8Var30 = new ww8(7, ve6.L0(2131748965), "inappSectionRow", ve6.L0(2131747641), R.drawable.msg_notifications, new Runnable() { // from class: rw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b6 = b;
                e eVar2 = eVar;
                switch (b6) {
                    case 0:
                    case 1:
                        mm9.n(0, eVar2);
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
                        np8 np8Var = new np8(eVar2, 9, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new d99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        np8 np8Var2 = new np8(eVar2, 6, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
                        break;
                    case 19:
                        np8 np8Var3 = new np8(eVar2, 7, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        break;
                    case 20:
                        np8 np8Var4 = new np8(eVar2, 10, false);
                        np8Var4.A0();
                        eVar2.showDialog(np8Var4);
                        break;
                    case 21:
                        np8 np8Var5 = new np8(eVar2, 12, false);
                        np8Var5.A0();
                        eVar2.showDialog(np8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        break;
                }
            }
        });
        ww8 ww8Var31 = new ww8(8, ve6.L0(2131751747), "contactJoinedRow", ve6.L0(2131747641), R.drawable.msg_notifications, new nw1(eVar, (byte) 27));
        ww8Var31.h = "tg://settings/notifications/new-contacts";
        final byte b6 = 28;
        ww8 ww8Var32 = new ww8(9, ve6.L0(2131746947), "pinnedMessageRow", ve6.L0(2131747641), R.drawable.msg_notifications, new Runnable() { // from class: rw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b6;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        mm9.n(0, eVar2);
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
                        np8 np8Var = new np8(eVar2, 9, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new d99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        np8 np8Var2 = new np8(eVar2, 6, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
                        break;
                    case 19:
                        np8 np8Var3 = new np8(eVar2, 7, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        break;
                    case 20:
                        np8 np8Var4 = new np8(eVar2, 10, false);
                        np8Var4.A0();
                        eVar2.showDialog(np8Var4);
                        break;
                    case 21:
                        np8 np8Var5 = new np8(eVar2, 12, false);
                        np8Var5.A0();
                        eVar2.showDialog(np8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        break;
                }
            }
        });
        ww8Var32.h = "tg://settings/notifications/pinned-messages";
        ww8 ww8Var33 = new ww8(10, ve6.L0(2131745831), "resetNotificationsRow", ve6.L0(2131747641), R.drawable.msg_notifications, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b3;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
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
                        np8 np8Var = new np8(eVar2, 0, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        np8 np8Var2 = new np8(eVar2, 11, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
        ww8Var33.h = "tg://settings/notifications/reset";
        ww8 ww8Var34 = new ww8(11, ve6.L0(2131747595), "notificationsServiceRow", ve6.L0(2131747641), R.drawable.msg_notifications, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b4;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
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
                        np8 np8Var = new np8(eVar2, 0, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        np8 np8Var2 = new np8(eVar2, 11, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
        ww8 ww8Var35 = new ww8(12, ve6.L0(2131747594), "notificationsServiceConnectionRow", ve6.L0(2131747641), R.drawable.msg_notifications, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b7;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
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
                        np8 np8Var = new np8(eVar2, 0, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        np8 np8Var2 = new np8(eVar2, 11, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
        ww8 ww8Var36 = new ww8(13, ve6.L0(2131745994), "repeatRow", ve6.L0(2131747641), R.drawable.msg_notifications, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b8;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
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
                        np8 np8Var = new np8(eVar2, 0, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        np8 np8Var2 = new np8(eVar2, 11, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
        ww8 ww8Var37 = new ww8(100, ve6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b9;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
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
                        np8 np8Var = new np8(eVar2, 0, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        np8 np8Var2 = new np8(eVar2, 11, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
        ww8Var37.h = "tg://settings/privacy";
        final byte b10 = 25;
        ww8 ww8Var38 = new ww8(nr7.t1, ve6.L0(2131743585), ve6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b10;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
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
                        np8 np8Var = new np8(eVar2, 0, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        np8 np8Var2 = new np8(eVar2, 11, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
        ww8Var38.h = "tg://settings/privacy/2sv";
        final byte b11 = 0;
        ww8 ww8Var39 = new ww8(nr7.H1, ve6.L0(2131753835), ve6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: tw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b12 = b11;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b12) {
                    case 0:
                        if (bgc.h(i).q0 >= 0) {
                            eVar2.presentFragment(new g70());
                            break;
                        }
                        break;
                    default:
                        if (!bgc.h(i).p()) {
                            p31 b0 = p31.b0(eVar2);
                            b0.getClass();
                            o21 o21Var = new o21(b0.X(), null);
                            byte b13 = 0;
                            o21Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = ve6.M0(2131746476, null);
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
        ww8Var39.h = "tg://settings/privacy/auto-delete";
        final byte b12 = 26;
        ww8 ww8Var40 = new ww8(nr7.s1, ve6.L0(2131747376), ve6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b32 = b12;
                int i = 0;
                e eVar2 = eVar;
                switch (b32) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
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
                        np8 np8Var = new np8(eVar2, 0, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        np8 np8Var2 = new np8(eVar2, 11, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
        ww8Var40.h = "tg://settings/privacy/passcode";
        ww8 ww8Var41 = null;
        if (vja.i1) {
            ww8Var = ww8Var38;
            final byte b13 = 29;
            ww8Var2 = new ww8(nr7.I1, ve6.L0(2131751159), "emailLoginRow", ve6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: sw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b32 = b13;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b32) {
                        case 0:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.a0(28700);
                            ub6Var.Z(8200);
                            break;
                        case 1:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.a0(28700);
                            ub6Var2.Z(4112);
                            break;
                        case 2:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.Z(360928);
                            break;
                        case 3:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.a0(360928);
                            ub6Var4.Z(32);
                            break;
                        case 4:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.a0(360928);
                            ub6Var5.Z(64);
                            break;
                        case 5:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.a0(360928);
                            ub6Var6.Z(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            ub6 ub6Var7 = new ub6();
                            eVar2.presentFragment(ub6Var7);
                            ub6Var7.a0(360928);
                            ub6Var7.Z(256);
                            break;
                        case 8:
                            ub6 ub6Var8 = new ub6();
                            eVar2.presentFragment(ub6Var8);
                            ub6Var8.a0(360928);
                            ub6Var8.Z(32768);
                            break;
                        case 9:
                            ub6 ub6Var9 = new ub6();
                            eVar2.presentFragment(ub6Var9);
                            ub6Var9.Z(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            ub6 ub6Var10 = new ub6();
                            eVar2.presentFragment(ub6Var10);
                            ub6Var10.Z(1024);
                            break;
                        case 12:
                            ub6 ub6Var11 = new ub6();
                            eVar2.presentFragment(ub6Var11);
                            ub6Var11.Z(2048);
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
                            np8 np8Var = new np8(eVar2, 0, false);
                            np8Var.A0();
                            eVar2.showDialog(np8Var);
                            break;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            break;
                        case 19:
                            y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                            break;
                        case 20:
                            y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.m0());
                            break;
                        case 27:
                            np8 np8Var2 = new np8(eVar2, 11, false);
                            np8Var2.A0();
                            eVar2.showDialog(np8Var2);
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
            ww8Var2.h = "tg://settings/privacy/login-email";
        } else {
            ww8Var = ww8Var38;
            ww8Var2 = null;
        }
        final byte b14 = 0;
        ww8 ww8Var42 = new ww8(101, ve6.L0(2131753666), ve6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: uw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b14;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ns8 ns8Var = new ns8();
                        ns8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ns8Var);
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
                        np8 np8Var = new np8(eVar2, 1, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        np8 np8Var2 = new np8(eVar2, 2, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
                        np8 np8Var3 = new np8(eVar2, 8, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (bgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new yk6(i));
                }
            }
        });
        ww8Var42.h = "tg://settings/privacy/blocked";
        final byte b15 = 1;
        ww8 ww8Var43 = new ww8(nr7.u1, ve6.L0(2131745271), R.drawable.msg2_secret, new Runnable() { // from class: uw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b15;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ns8 ns8Var = new ns8();
                        ns8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ns8Var);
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
                        np8 np8Var = new np8(eVar2, 1, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        np8 np8Var2 = new np8(eVar2, 2, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
                        np8 np8Var3 = new np8(eVar2, 8, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (bgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new yk6(i));
                }
            }
        });
        ww8Var43.h = "tg://settings/devices";
        final byte b16 = 2;
        ww8 ww8Var44 = new ww8(nr7.p1, ve6.L0(2131746511), ve6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: uw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b16;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ns8 ns8Var = new ns8();
                        ns8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ns8Var);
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
                        np8 np8Var = new np8(eVar2, 1, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        np8 np8Var2 = new np8(eVar2, 2, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
                        np8 np8Var3 = new np8(eVar2, 8, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (bgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new yk6(i));
                }
            }
        });
        ww8Var44.h = "tg://settings/privacy/phone-number/";
        final byte b17 = 3;
        ww8 ww8Var45 = new ww8(nr7.m1, ve6.L0(2131746536), ve6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: uw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b17;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ns8 ns8Var = new ns8();
                        ns8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ns8Var);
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
                        np8 np8Var = new np8(eVar2, 1, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        np8 np8Var2 = new np8(eVar2, 2, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
                        np8 np8Var3 = new np8(eVar2, 8, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (bgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new yk6(i));
                }
            }
        });
        ww8Var45.h = "tg://settings/privacy/last-seen";
        final byte b18 = 4;
        ww8 ww8Var46 = new ww8(nr7.n1, ve6.L0(2131746498), ve6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: uw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b18;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ns8 ns8Var = new ns8();
                        ns8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ns8Var);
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
                        np8 np8Var = new np8(eVar2, 1, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        np8 np8Var2 = new np8(eVar2, 2, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
                        np8 np8Var3 = new np8(eVar2, 8, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (bgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new yk6(i));
                }
            }
        });
        ww8Var46.h = "tg://settings/privacy/profile-photos";
        final byte b19 = 5;
        ww8 ww8Var47 = new ww8(nr7.o1, ve6.L0(2131746558), ve6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: uw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b19;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ns8 ns8Var = new ns8();
                        ns8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ns8Var);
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
                        np8 np8Var = new np8(eVar2, 1, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        np8 np8Var2 = new np8(eVar2, 2, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
                        np8 np8Var3 = new np8(eVar2, 8, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (bgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new yk6(i));
                }
            }
        });
        ww8Var47.h = "tg://settings/privacy/forwards";
        final byte b20 = 6;
        ww8 ww8Var48 = new ww8(nr7.F1, ve6.L0(2131746521), ve6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: uw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b20;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ns8 ns8Var = new ns8();
                        ns8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ns8Var);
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
                        np8 np8Var = new np8(eVar2, 1, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        np8 np8Var2 = new np8(eVar2, 2, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
                        np8 np8Var3 = new np8(eVar2, 8, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (bgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new yk6(i));
                }
            }
        });
        ww8Var48.h = "tg://settings/privacy/calls/p2p";
        final byte b21 = 7;
        ww8 ww8Var49 = new ww8(nr7.q1, ve6.L0(2131752569), ve6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: uw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b21;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ns8 ns8Var = new ns8();
                        ns8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ns8Var);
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
                        np8 np8Var = new np8(eVar2, 1, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        np8 np8Var2 = new np8(eVar2, 2, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
                        np8 np8Var3 = new np8(eVar2, 8, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (bgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new yk6(i));
                }
            }
        });
        ww8Var49.h = "tg://settings/privacy/calls";
        final byte b22 = 9;
        ww8 ww8Var50 = new ww8(nr7.r1, ve6.L0(2131746538), ve6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: uw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b22;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ns8 ns8Var = new ns8();
                        ns8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ns8Var);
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
                        np8 np8Var = new np8(eVar2, 1, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        np8 np8Var2 = new np8(eVar2, 2, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
                        np8 np8Var3 = new np8(eVar2, 8, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (bgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new yk6(i));
                }
            }
        });
        ww8Var50.h = "tg://settings/privacy/invites";
        final byte b23 = 1;
        ww8 ww8Var51 = new ww8(nr7.G1, ve6.L0(2131746479), ve6.L0(2131746492), R.drawable.msg_secret, new Runnable() { // from class: tw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b122 = b23;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b122) {
                    case 0:
                        if (bgc.h(i).q0 >= 0) {
                            eVar2.presentFragment(new g70());
                            break;
                        }
                        break;
                    default:
                        if (!bgc.h(i).p()) {
                            p31 b0 = p31.b0(eVar2);
                            b0.getClass();
                            o21 o21Var = new o21(b0.X(), null);
                            byte b132 = 0;
                            o21Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = ve6.M0(2131746476, null);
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
        ww8Var51.h = "tg://settings/privacy/voice";
        if (fg7.s1(currentAccount).l4.U0.f()) {
            ww8Var3 = ww8Var51;
            final byte b24 = 11;
            ww8Var4 = new ww8(121, ve6.L0(2131754156), "newChatsRow", ve6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: uw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b42 = b24;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b42) {
                        case 0:
                            ns8 ns8Var = new ns8();
                            ns8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(ns8Var);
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
                            np8 np8Var = new np8(eVar2, 1, false);
                            np8Var.A0();
                            eVar2.showDialog(np8Var);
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
                            np8 np8Var2 = new np8(eVar2, 2, false);
                            np8Var2.A0();
                            eVar2.showDialog(np8Var2);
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
                            np8 np8Var3 = new np8(eVar2, 8, false);
                            np8Var3.A0();
                            eVar2.showDialog(np8Var3);
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (bgc.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new yk6(i));
                    }
                }
            });
            ww8Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            ww8Var3 = ww8Var51;
            ww8Var4 = null;
        }
        final byte b25 = 12;
        ww8 ww8Var52 = new ww8(nr7.w1, ve6.L0(2131751553), "deleteAccountRow", ve6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: uw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b25;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ns8 ns8Var = new ns8();
                        ns8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ns8Var);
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
                        np8 np8Var = new np8(eVar2, 1, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        np8 np8Var2 = new np8(eVar2, 2, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
                        np8 np8Var3 = new np8(eVar2, 8, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (bgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new yk6(i));
                }
            }
        });
        ww8Var52.h = "tg://settings/privacy/self-destruct";
        final byte b26 = 13;
        ww8 ww8Var53 = new ww8(nr7.x1, ve6.L0(2131746518), "paymentsClearRow", ve6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: uw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b26;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ns8 ns8Var = new ns8();
                        ns8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ns8Var);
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
                        np8 np8Var = new np8(eVar2, 1, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        np8 np8Var2 = new np8(eVar2, 2, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
                        np8 np8Var3 = new np8(eVar2, 8, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (bgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new yk6(i));
                }
            }
        });
        ww8Var53.h = "tg://settings/privacy/data-settings/clear-payment-info";
        final byte b27 = 14;
        ww8 ww8Var54 = new ww8(nr7.y1, ve6.L0(2131742461), ve6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: uw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b27;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ns8 ns8Var = new ns8();
                        ns8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ns8Var);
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
                        np8 np8Var = new np8(eVar2, 1, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        np8 np8Var2 = new np8(eVar2, 2, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
                        np8 np8Var3 = new np8(eVar2, 8, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (bgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new yk6(i));
                }
            }
        });
        ww8Var54.h = "tg://settings/privacy/active-websites";
        final byte b28 = 15;
        ww8 ww8Var55 = new ww8(nr7.z1, ve6.L0(2131743941), "contactsDeleteRow", ve6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: uw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b28;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ns8 ns8Var = new ns8();
                        ns8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ns8Var);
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
                        np8 np8Var = new np8(eVar2, 1, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        np8 np8Var2 = new np8(eVar2, 2, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
                        np8 np8Var3 = new np8(eVar2, 8, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (bgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new yk6(i));
                }
            }
        });
        ww8Var55.h = "tg://settings/privacy/data-settings/delete-synced";
        final byte b29 = 16;
        ww8 ww8Var56 = new ww8(nr7.A1, ve6.L0(2131743943), "contactsSyncRow", ve6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: uw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b29;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ns8 ns8Var = new ns8();
                        ns8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ns8Var);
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
                        np8 np8Var = new np8(eVar2, 1, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        np8 np8Var2 = new np8(eVar2, 2, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
                        np8 np8Var3 = new np8(eVar2, 8, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (bgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new yk6(i));
                }
            }
        });
        ww8Var56.h = "tg://settings/privacy/data-settings/sync-contacts";
        final byte b30 = 17;
        ww8 ww8Var57 = new ww8(nr7.B1, ve6.L0(2131744057), "contactsSuggestRow", ve6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: uw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b30;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ns8 ns8Var = new ns8();
                        ns8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ns8Var);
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
                        np8 np8Var = new np8(eVar2, 1, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        np8 np8Var2 = new np8(eVar2, 2, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
                        np8 np8Var3 = new np8(eVar2, 8, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (bgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new yk6(i));
                }
            }
        });
        ww8Var57.h = "tg://settings/privacy/data-settings/suggest-contacts";
        final byte b31 = 19;
        ww8 ww8Var58 = new ww8(nr7.C1, ve6.L0(2131748435), "secretMapRow", ve6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: uw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b31;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ns8 ns8Var = new ns8();
                        ns8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ns8Var);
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
                        np8 np8Var = new np8(eVar2, 1, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        np8 np8Var2 = new np8(eVar2, 2, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
                        np8 np8Var3 = new np8(eVar2, 8, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (bgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new yk6(i));
                }
            }
        });
        ww8Var58.h = "tg://settings/privacy/data-settings/map-provider";
        final byte b32 = 20;
        ww8 ww8Var59 = new ww8(nr7.D1, ve6.L0(2131745404), "secretWebpageRow", ve6.L0(2131746492), R.drawable.msg2_secret, new Runnable() { // from class: uw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b32;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ns8 ns8Var = new ns8();
                        ns8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ns8Var);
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
                        np8 np8Var = new np8(eVar2, 1, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        np8 np8Var2 = new np8(eVar2, 2, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
                        np8 np8Var3 = new np8(eVar2, 8, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (bgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new yk6(i));
                }
            }
        });
        ww8Var59.h = "tg://settings/privacy/data-settings/link-previews";
        final byte b33 = 22;
        ww8 ww8Var60 = new ww8(nr7.E1, ve6.L0(2131751412), R.drawable.msg2_devices, new Runnable() { // from class: uw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b33;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ns8 ns8Var = new ns8();
                        ns8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ns8Var);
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
                        np8 np8Var = new np8(eVar2, 1, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        np8 np8Var2 = new np8(eVar2, 2, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
                        np8 np8Var3 = new np8(eVar2, 8, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (bgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new yk6(i));
                }
            }
        });
        ww8Var60.h = "tg://settings/devices";
        final byte b34 = 23;
        ww8 ww8Var61 = new ww8(121, ve6.L0(2131743853), "terminateAllSessionsRow", ve6.L0(2131751412), R.drawable.msg2_devices, new Runnable() { // from class: uw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b34;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ns8 ns8Var = new ns8();
                        ns8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ns8Var);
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
                        np8 np8Var = new np8(eVar2, 1, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        np8 np8Var2 = new np8(eVar2, 2, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
                        np8 np8Var3 = new np8(eVar2, 8, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (bgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new yk6(i));
                }
            }
        });
        ww8Var61.h = "tg://settings/devices/terminate-sessions";
        final byte b35 = 24;
        ww8 ww8Var62 = new ww8(nr7.F1, ve6.L0(2131748663), ve6.L0(2131751412), R.drawable.msg2_devices, new Runnable() { // from class: uw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b35;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ns8 ns8Var = new ns8();
                        ns8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ns8Var);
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
                        np8 np8Var = new np8(eVar2, 1, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        np8 np8Var2 = new np8(eVar2, 2, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
                        np8 np8Var3 = new np8(eVar2, 8, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (bgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new yk6(i));
                }
            }
        });
        ww8Var62.h = "tg://settings/devices/link-desktop";
        final byte b36 = 25;
        ww8 ww8Var63 = new ww8(nr7.d3, ve6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: uw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b36;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ns8 ns8Var = new ns8();
                        ns8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ns8Var);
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
                        np8 np8Var = new np8(eVar2, 1, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        np8 np8Var2 = new np8(eVar2, 2, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
                        np8 np8Var3 = new np8(eVar2, 8, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (bgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new yk6(i));
                }
            }
        });
        ww8Var63.h = "tg://settings/privacy/data-settings";
        final byte b37 = 26;
        ww8 ww8Var64 = new ww8(nr7.e3, ve6.L0(2131751633), "usageSectionRow", ve6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: uw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b37;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ns8 ns8Var = new ns8();
                        ns8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ns8Var);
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
                        np8 np8Var = new np8(eVar2, 1, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        np8 np8Var2 = new np8(eVar2, 2, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
                        np8 np8Var3 = new np8(eVar2, 8, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (bgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new yk6(i));
                }
            }
        });
        final byte b38 = 27;
        ww8 ww8Var65 = new ww8(nr7.f3, ve6.L0(2131744465), ve6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: uw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b38;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ns8 ns8Var = new ns8();
                        ns8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ns8Var);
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
                        np8 np8Var = new np8(eVar2, 1, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        np8 np8Var2 = new np8(eVar2, 2, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
                        np8 np8Var3 = new np8(eVar2, 8, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (bgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new yk6(i));
                }
            }
        });
        ww8Var65.h = "tg://settings/data/storage";
        final byte b39 = 28;
        ww8 ww8Var66 = new ww8(203, ve6.L0(2131748806), "keepMediaRow", ve6.L0(2131751634), ve6.L0(2131744465), R.drawable.msg2_data, new Runnable() { // from class: uw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b42 = b39;
                int i = 0;
                e eVar2 = eVar;
                switch (b42) {
                    case 0:
                        ns8 ns8Var = new ns8();
                        ns8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(ns8Var);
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
                        np8 np8Var = new np8(eVar2, 1, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        np8 np8Var2 = new np8(eVar2, 2, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
                        np8 np8Var3 = new np8(eVar2, 8, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (bgc.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new yk6(i));
                }
            }
        });
        ww8 ww8Var67 = new ww8(nr7.h3, ve6.L0(2131752032), "cacheRow", ve6.L0(2131751634), ve6.L0(2131744465), R.drawable.msg2_data, new vw8(eVar, (byte) 0));
        ww8 ww8Var68 = new ww8(nr7.i3, ve6.L0(2131748520), "databaseRow", ve6.L0(2131751634), ve6.L0(2131744465), R.drawable.msg2_data, new vw8(eVar, (byte) 1));
        ww8 ww8Var69 = new ww8(nr7.j3, ve6.L0(2131748044), ve6.L0(2131751634), R.drawable.msg2_data, new vw8(eVar, (byte) 2));
        ww8Var69.h = "tg://settings/data/usage";
        ww8 ww8Var70 = new ww8(nr7.k3, ve6.L0(2131753752), "mediaDownloadSectionRow", ve6.L0(2131751634), R.drawable.msg2_data, new vw8(eVar, (byte) 4));
        ww8 ww8Var71 = new ww8(nr7.l3, ve6.L0(2131742434), ve6.L0(2131751634), R.drawable.msg2_data, new vw8(eVar, (byte) 5));
        ww8 ww8Var72 = new ww8(nr7.m3, ve6.L0(2131742436), ve6.L0(2131751634), R.drawable.msg2_data, new vw8(eVar, (byte) 6));
        ww8 ww8Var73 = new ww8(210, ve6.L0(2131742435), ve6.L0(2131751634), R.drawable.msg2_data, new vw8(eVar, (byte) 7));
        ww8 ww8Var74 = new ww8(nr7.n3, ve6.L0(2131745830), "resetDownloadRow", ve6.L0(2131751634), R.drawable.msg2_data, new vw8(eVar, (byte) 8));
        ww8Var74.h = "tg://settings/data/auto-download/reset";
        ww8 ww8Var75 = new ww8(nr7.r3, ve6.L0(2131744083), "streamSectionRow", ve6.L0(2131751634), R.drawable.msg2_data, new vw8(eVar, (byte) 9));
        ww8 ww8Var76 = new ww8(nr7.s3, ve6.L0(2131751101), "enableStreamRow", ve6.L0(2131751634), R.drawable.msg2_data, new vw8(eVar, (byte) 11));
        ww8 ww8Var77 = new ww8(nr7.t3, ve6.L0(2131752569), "callsSectionRow", ve6.L0(2131751634), R.drawable.msg2_data, new vw8(eVar, (byte) 12));
        ww8 ww8Var78 = new ww8(nr7.u3, ve6.L0(2131742873), "useLessDataForCallsRow", ve6.L0(2131751634), R.drawable.msg2_data, new vw8(eVar, (byte) 13));
        ww8Var78.h = "tg://settings/data/use-less-data";
        ww8 ww8Var79 = new ww8(nr7.v3, ve6.L0(2131742902), "quickRepliesRow", ve6.L0(2131751634), R.drawable.msg2_data, new vw8(eVar, (byte) 14));
        ww8 ww8Var80 = new ww8(nr7.w3, ve6.L0(2131746320), ve6.L0(2131751634), R.drawable.msg2_data, new vw8(eVar, (byte) 16));
        ww8Var80.h = "tg://settings/data/proxy";
        ww8 ww8Var81 = new ww8(nr7.v1, ve6.L0(2131746562), "clearDraftsRow", ve6.L0(2131751634), R.drawable.msg2_data, new vw8(eVar, (byte) 17));
        ww8Var81.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        ww8 ww8Var82 = new ww8(nr7.y3, ve6.L0(2131745649), "saveToGallerySectionRow", ve6.L0(2131751634), R.drawable.msg2_data, new vw8(eVar, (byte) 18));
        ww8 ww8Var83 = new ww8(nr7.z3, ve6.L0(2131745639), "saveToGalleryPeerRow", ve6.L0(2131751634), ve6.L0(2131745649), R.drawable.msg2_data, new vw8(eVar, (byte) 19));
        ww8Var83.h = "tg://settings/data/save-to-photos/chats";
        ww8 ww8Var84 = new ww8(nr7.A3, ve6.L0(2131745646), "saveToGalleryGroupsRow", ve6.L0(2131751634), ve6.L0(2131745649), R.drawable.msg2_data, new vw8(eVar, (byte) 20));
        ww8Var84.h = "tg://settings/data/save-to-photos/groups";
        ww8 ww8Var85 = new ww8(nr7.B3, ve6.L0(2131745648), "saveToGalleryChannelsRow", ve6.L0(2131751634), ve6.L0(2131745649), R.drawable.msg2_data, new nw1(eVar, (byte) 6));
        ww8Var85.h = "tg://settings/data/save-to-photos/channels";
        ww8 ww8Var86 = new ww8(nr7.W4, ve6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 7));
        ww8Var86.h = "tg://settings/appearance/themes";
        ww8 ww8Var87 = new ww8(nr7.X4, ve6.L0(2131743836), "textSizeHeaderRow", ve6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 8));
        ww8Var87.h = "tg://settings/appearance/text-size";
        ww8 ww8Var88 = new ww8(nr7.Y4, ve6.L0(2131752523), ve6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 9));
        ww8Var88.h = "tg://settings/appearance/wallpapers";
        ww8 ww8Var89 = new ww8(nr7.Z4, ve6.L0(2131745258), null, ve6.L0(2131752167), ve6.L0(2131752201), R.drawable.msg2_discussion, new nw1(eVar, (byte) 10));
        ww8 ww8Var90 = new ww8(nr7.a5, ve6.L0(2131745827), "resetRow", ve6.L0(2131752167), ve6.L0(2131752201), R.drawable.msg2_discussion, new nw1(eVar, (byte) 12));
        ww8 ww8Var91 = new ww8(nr7.c5, ve6.L0(2131751968), "themeHeaderRow", ve6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 13));
        ww8 ww8Var92 = new ww8(nr7.p5, ve6.L0(2131752851), null, ve6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 14));
        ww8 ww8Var93 = new ww8(nr7.q5, ve6.L0(2131751669), "createNewThemeRow", ve6.L0(2131752167), ve6.L0(2131752851), R.drawable.msg2_discussion, new nw1(eVar, (byte) 15));
        ww8Var93.h = "tg://settings/appearance/themes/create";
        ww8 ww8Var94 = new ww8(nr7.r5, ve6.L0(2131752813), "bubbleRadiusHeaderRow", ve6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 17));
        ww8Var94.h = "tg://settings/appearance/message-corners";
        ww8 ww8Var95 = new ww8(nr7.s5, ve6.L0(2131752182), "chatListHeaderRow", ve6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 18));
        ww8 ww8Var96 = new ww8(nr7.t5, ve6.L0(2131752179), "swipeGestureHeaderRow", ve6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 19));
        ww8 ww8Var97 = new ww8(nr7.u5, ve6.L0(2131754225), "appIconHeaderRow", ve6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 20));
        ww8Var97.h = "tg://settings/appearance/app-icon";
        ww8 ww8Var98 = new ww8(nr7.b5, ve6.L0(2131753769), ve6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 21));
        ww8 ww8Var99 = new ww8(nr7.y5, ve6.L0(2131747972), "nextMediaTapRow", ve6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 22));
        ww8Var99.h = "tg://settings/appearance/tap-for-next-media";
        ww8 ww8Var100 = new ww8(nr7.x5, ve6.L0(2131746146), "raiseToListenRow", ve6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 24));
        ww8Var100.h = "tg://settings/data/raise-to-listen";
        ww8 ww8Var101 = new ww8(nr7.g5, ve6.L0(2131746144), "raiseToSpeakRow", ve6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 25));
        ww8Var101.h = "tg://settings/data/raise-to-speak";
        ww8 ww8Var102 = new ww8(nr7.w5, ve6.L0(2131747151), "pauseOnMediaRow", ve6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 26));
        ww8Var102.h = "tg://settings/data/pause-music";
        ww8 ww8Var103 = new ww8(nr7.v5, ve6.L0(2131748185), "bluetoothScoRow", ve6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 28));
        ww8 ww8Var104 = new ww8(nr7.e5, ve6.L0(2131751395), "directShareRow", ve6.L0(2131752167), R.drawable.msg2_discussion, new nw1(eVar, (byte) 29));
        final byte b40 = 0;
        ww8 ww8Var105 = new ww8(nr7.h5, ve6.L0(2131745352), "sendByEnterRow", ve6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: rw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b40;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        mm9.n(0, eVar2);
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
                        np8 np8Var = new np8(eVar2, 9, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new d99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        np8 np8Var2 = new np8(eVar2, 6, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
                        break;
                    case 19:
                        np8 np8Var3 = new np8(eVar2, 7, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        break;
                    case 20:
                        np8 np8Var4 = new np8(eVar2, 10, false);
                        np8Var4.A0();
                        eVar2.showDialog(np8Var4);
                        break;
                    case 21:
                        np8 np8Var5 = new np8(eVar2, 12, false);
                        np8Var5.A0();
                        eVar2.showDialog(np8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        break;
                }
            }
        });
        final byte b41 = 1;
        ww8 ww8Var106 = new ww8(nr7.o5, ve6.L0(2131751324), "distanceRow", ve6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: rw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b41;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        mm9.n(0, eVar2);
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
                        np8 np8Var = new np8(eVar2, 9, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new d99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        np8 np8Var2 = new np8(eVar2, 6, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
                        break;
                    case 19:
                        np8 np8Var3 = new np8(eVar2, 7, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        break;
                    case 20:
                        np8 np8Var4 = new np8(eVar2, 10, false);
                        np8Var4.A0();
                        eVar2.showDialog(np8Var4);
                        break;
                    case 21:
                        np8 np8Var5 = new np8(eVar2, 12, false);
                        np8Var5.A0();
                        eVar2.showDialog(np8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        break;
                }
            }
        });
        final byte b42 = 2;
        ww8 ww8Var107 = new ww8(600, ve6.L0(2131744506), R.drawable.msg2_sticker, new Runnable() { // from class: rw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b42;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        mm9.n(0, eVar2);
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
                        np8 np8Var = new np8(eVar2, 9, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new d99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        np8 np8Var2 = new np8(eVar2, 6, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
                        break;
                    case 19:
                        np8 np8Var3 = new np8(eVar2, 7, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        break;
                    case 20:
                        np8 np8Var4 = new np8(eVar2, 10, false);
                        np8Var4.A0();
                        eVar2.showDialog(np8Var4);
                        break;
                    case 21:
                        np8 np8Var5 = new np8(eVar2, 12, false);
                        np8Var5.A0();
                        eVar2.showDialog(np8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        break;
                }
            }
        });
        ww8Var107.h = "tg://settings/appearance/stickers-and-emoji";
        final byte b43 = 3;
        ww8 ww8Var108 = new ww8(601, ve6.L0(2131744047), "suggestRow", ve6.L0(2131744506), R.drawable.msg2_sticker, new Runnable() { // from class: rw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b43;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        mm9.n(0, eVar2);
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
                        np8 np8Var = new np8(eVar2, 9, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new d99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        np8 np8Var2 = new np8(eVar2, 6, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
                        break;
                    case 19:
                        np8 np8Var3 = new np8(eVar2, 7, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        break;
                    case 20:
                        np8 np8Var4 = new np8(eVar2, 10, false);
                        np8Var4.A0();
                        eVar2.showDialog(np8Var4);
                        break;
                    case 21:
                        np8 np8Var5 = new np8(eVar2, 12, false);
                        np8Var5.A0();
                        eVar2.showDialog(np8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        break;
                }
            }
        });
        final byte b44 = 4;
        ww8 ww8Var109 = new ww8(602, ve6.L0(2131750790), "featuredStickersHeaderRow", ve6.L0(2131744506), R.drawable.msg2_sticker, new Runnable() { // from class: rw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b44;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        mm9.n(0, eVar2);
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
                        np8 np8Var = new np8(eVar2, 9, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new d99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        np8 np8Var2 = new np8(eVar2, 6, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
                        break;
                    case 19:
                        np8 np8Var3 = new np8(eVar2, 7, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        break;
                    case 20:
                        np8 np8Var4 = new np8(eVar2, 10, false);
                        np8Var4.A0();
                        eVar2.showDialog(np8Var4);
                        break;
                    case 21:
                        np8 np8Var5 = new np8(eVar2, 12, false);
                        np8Var5.A0();
                        eVar2.showDialog(np8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        break;
                }
            }
        });
        final byte b45 = 6;
        ww8 ww8Var110 = new ww8(603, ve6.L0(2131748425), null, ve6.L0(2131744506), R.drawable.msg2_sticker, new Runnable() { // from class: rw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b45;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        mm9.n(0, eVar2);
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
                        np8 np8Var = new np8(eVar2, 9, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new d99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        np8 np8Var2 = new np8(eVar2, 6, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
                        break;
                    case 19:
                        np8 np8Var3 = new np8(eVar2, 7, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        break;
                    case 20:
                        np8 np8Var4 = new np8(eVar2, 10, false);
                        np8Var4.A0();
                        eVar2.showDialog(np8Var4);
                        break;
                    case 21:
                        np8 np8Var5 = new np8(eVar2, 12, false);
                        np8Var5.A0();
                        eVar2.showDialog(np8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        break;
                }
            }
        });
        final byte b46 = 7;
        ww8 ww8Var111 = new ww8(604, ve6.L0(2131754113), null, ve6.L0(2131744506), R.drawable.msg2_sticker, new Runnable() { // from class: rw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b46;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        mm9.n(0, eVar2);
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
                        np8 np8Var = new np8(eVar2, 9, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new d99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        np8 np8Var2 = new np8(eVar2, 6, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
                        break;
                    case 19:
                        np8 np8Var3 = new np8(eVar2, 7, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        break;
                    case 20:
                        np8 np8Var4 = new np8(eVar2, 10, false);
                        np8Var4.A0();
                        eVar2.showDialog(np8Var4);
                        break;
                    case 21:
                        np8 np8Var5 = new np8(eVar2, 12, false);
                        np8Var5.A0();
                        eVar2.showDialog(np8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        break;
                }
            }
        });
        ww8Var111.h = "tg://settings/appearance/stickers-and-emoji/archived";
        final byte b47 = 9;
        ww8 ww8Var112 = new ww8(605, ve6.L0(2131754118), null, ve6.L0(2131744506), R.drawable.msg2_sticker, new Runnable() { // from class: rw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b47;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        mm9.n(0, eVar2);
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
                        np8 np8Var = new np8(eVar2, 9, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new d99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        np8 np8Var2 = new np8(eVar2, 6, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
                        break;
                    case 19:
                        np8 np8Var3 = new np8(eVar2, 7, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        break;
                    case 20:
                        np8 np8Var4 = new np8(eVar2, 10, false);
                        np8Var4.A0();
                        eVar2.showDialog(np8Var4);
                        break;
                    case 21:
                        np8 np8Var5 = new np8(eVar2, 12, false);
                        np8Var5.A0();
                        eVar2.showDialog(np8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        break;
                }
            }
        });
        final byte b48 = 10;
        ww8 ww8Var113 = new ww8(606, ve6.L0(2131748780), "largeEmojiRow", ve6.L0(2131744506), R.drawable.msg2_sticker, new Runnable() { // from class: rw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b48;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        mm9.n(0, eVar2);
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
                        np8 np8Var = new np8(eVar2, 9, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new d99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        np8 np8Var2 = new np8(eVar2, 6, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
                        break;
                    case 19:
                        np8 np8Var3 = new np8(eVar2, 7, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        break;
                    case 20:
                        np8 np8Var4 = new np8(eVar2, 10, false);
                        np8Var4.A0();
                        eVar2.showDialog(np8Var4);
                        break;
                    case 21:
                        np8 np8Var5 = new np8(eVar2, 12, false);
                        np8Var5.A0();
                        eVar2.showDialog(np8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        break;
                }
            }
        });
        ww8Var113.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        final byte b49 = 11;
        ww8 ww8Var114 = new ww8(607, ve6.L0(2131748468), null, ve6.L0(2131746787), ve6.L0(2131748596), R.drawable.msg2_battery, new Runnable() { // from class: rw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b49;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        mm9.n(0, eVar2);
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
                        np8 np8Var = new np8(eVar2, 9, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new d99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        np8 np8Var2 = new np8(eVar2, 6, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
                        break;
                    case 19:
                        np8 np8Var3 = new np8(eVar2, 7, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        break;
                    case 20:
                        np8 np8Var4 = new np8(eVar2, 10, false);
                        np8Var4.A0();
                        eVar2.showDialog(np8Var4);
                        break;
                    case 21:
                        np8 np8Var5 = new np8(eVar2, 12, false);
                        np8Var5.A0();
                        eVar2.showDialog(np8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        break;
                }
            }
        });
        final byte b50 = 12;
        ww8 ww8Var115 = new ww8(608, ve6.L0(2131751153), null, ve6.L0(2131744506), R.drawable.input_smile, new Runnable() { // from class: rw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b50;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        mm9.n(0, eVar2);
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
                        np8 np8Var = new np8(eVar2, 9, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new d99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        np8 np8Var2 = new np8(eVar2, 6, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
                        break;
                    case 19:
                        np8 np8Var3 = new np8(eVar2, 7, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        break;
                    case 20:
                        np8 np8Var4 = new np8(eVar2, 10, false);
                        np8Var4.A0();
                        eVar2.showDialog(np8Var4);
                        break;
                    case 21:
                        np8 np8Var5 = new np8(eVar2, 12, false);
                        np8Var5.A0();
                        eVar2.showDialog(np8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        break;
                }
            }
        });
        ww8Var115.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        final byte b51 = 13;
        ww8 ww8Var116 = new ww8(609, ve6.L0(2131744061), "suggestAnimatedEmojiRow", ve6.L0(2131744506), ve6.L0(2131751153), R.drawable.input_smile, new Runnable() { // from class: rw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b51;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        mm9.n(0, eVar2);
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
                        np8 np8Var = new np8(eVar2, 9, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new d99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        np8 np8Var2 = new np8(eVar2, 6, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
                        break;
                    case 19:
                        np8 np8Var3 = new np8(eVar2, 7, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        break;
                    case 20:
                        np8 np8Var4 = new np8(eVar2, 10, false);
                        np8Var4.A0();
                        eVar2.showDialog(np8Var4);
                        break;
                    case 21:
                        np8 np8Var5 = new np8(eVar2, 12, false);
                        np8Var5.A0();
                        eVar2.showDialog(np8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        break;
                }
            }
        });
        ww8Var116.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        final byte b52 = 14;
        ww8 ww8Var117 = new ww8(610, ve6.L0(2131750792), "featuredStickersHeaderRow", ve6.L0(2131744506), ve6.L0(2131751153), R.drawable.input_smile, new Runnable() { // from class: rw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b52;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        mm9.n(0, eVar2);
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
                        np8 np8Var = new np8(eVar2, 9, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new d99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        np8 np8Var2 = new np8(eVar2, 6, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
                        break;
                    case 19:
                        np8 np8Var3 = new np8(eVar2, 7, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        break;
                    case 20:
                        np8 np8Var4 = new np8(eVar2, 10, false);
                        np8Var4.A0();
                        eVar2.showDialog(np8Var4);
                        break;
                    case 21:
                        np8 np8Var5 = new np8(eVar2, 12, false);
                        np8Var5.A0();
                        eVar2.showDialog(np8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        break;
                }
            }
        });
        final byte b53 = 15;
        ww8 ww8Var118 = new ww8(611, ve6.L0(2131751307), null, ve6.L0(2131744506), R.drawable.msg2_sticker, new Runnable() { // from class: rw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b53;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        mm9.n(0, eVar2);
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
                        np8 np8Var = new np8(eVar2, 9, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new d99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        np8 np8Var2 = new np8(eVar2, 6, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
                        break;
                    case 19:
                        np8 np8Var3 = new np8(eVar2, 7, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        break;
                    case 20:
                        np8 np8Var4 = new np8(eVar2, 10, false);
                        np8Var4.A0();
                        eVar2.showDialog(np8Var4);
                        break;
                    case 21:
                        np8 np8Var5 = new np8(eVar2, 12, false);
                        np8Var5.A0();
                        eVar2.showDialog(np8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        break;
                }
            }
        });
        ww8Var118.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        final byte b54 = 16;
        ww8 ww8Var119 = new ww8(700, ve6.L0(2131750648), null, R.drawable.msg2_folder, new Runnable() { // from class: rw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b54;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        mm9.n(0, eVar2);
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
                        np8 np8Var = new np8(eVar2, 9, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new d99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        np8 np8Var2 = new np8(eVar2, 6, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
                        break;
                    case 19:
                        np8 np8Var3 = new np8(eVar2, 7, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        break;
                    case 20:
                        np8 np8Var4 = new np8(eVar2, 10, false);
                        np8Var4.A0();
                        eVar2.showDialog(np8Var4);
                        break;
                    case 21:
                        np8 np8Var5 = new np8(eVar2, 12, false);
                        np8Var5.A0();
                        eVar2.showDialog(np8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        break;
                }
            }
        });
        ww8Var119.h = "tg://settings/folders";
        final byte b55 = 25;
        ww8 ww8Var120 = new ww8(701, ve6.L0(2131751673), "createFilterRow", ve6.L0(2131750648), R.drawable.msg2_folder, new Runnable() { // from class: rw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b55;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                    case 1:
                        mm9.n(0, eVar2);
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
                        np8 np8Var = new np8(eVar2, 9, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new d99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        np8 np8Var2 = new np8(eVar2, 6, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
                        break;
                    case 19:
                        np8 np8Var3 = new np8(eVar2, 7, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        break;
                    case 20:
                        np8 np8Var4 = new np8(eVar2, 10, false);
                        np8Var4.A0();
                        eVar2.showDialog(np8Var4);
                        break;
                    case 21:
                        np8 np8Var5 = new np8(eVar2, 12, false);
                        np8Var5.A0();
                        eVar2.showDialog(np8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        break;
                }
            }
        });
        ww8Var120.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            ww8Var5 = ww8Var120;
            ww8Var6 = ww8Var111;
            ww8Var7 = ww8Var113;
            final byte b56 = 6;
            ww8Var8 = ww8Var115;
            ww8Var9 = new ww8(800, ve6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: sw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b322 = b56;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b322) {
                        case 0:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.a0(28700);
                            ub6Var.Z(8200);
                            break;
                        case 1:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.a0(28700);
                            ub6Var2.Z(4112);
                            break;
                        case 2:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.Z(360928);
                            break;
                        case 3:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.a0(360928);
                            ub6Var4.Z(32);
                            break;
                        case 4:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.a0(360928);
                            ub6Var5.Z(64);
                            break;
                        case 5:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.a0(360928);
                            ub6Var6.Z(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            ub6 ub6Var7 = new ub6();
                            eVar2.presentFragment(ub6Var7);
                            ub6Var7.a0(360928);
                            ub6Var7.Z(256);
                            break;
                        case 8:
                            ub6 ub6Var8 = new ub6();
                            eVar2.presentFragment(ub6Var8);
                            ub6Var8.a0(360928);
                            ub6Var8.Z(32768);
                            break;
                        case 9:
                            ub6 ub6Var9 = new ub6();
                            eVar2.presentFragment(ub6Var9);
                            ub6Var9.Z(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            ub6 ub6Var10 = new ub6();
                            eVar2.presentFragment(ub6Var10);
                            ub6Var10.Z(1024);
                            break;
                        case 12:
                            ub6 ub6Var11 = new ub6();
                            eVar2.presentFragment(ub6Var11);
                            ub6Var11.Z(2048);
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
                            np8 np8Var = new np8(eVar2, 0, false);
                            np8Var.A0();
                            eVar2.showDialog(np8Var);
                            break;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            break;
                        case 19:
                            y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                            break;
                        case 20:
                            y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.m0());
                            break;
                        case 27:
                            np8 np8Var2 = new np8(eVar2, 11, false);
                            np8Var2.A0();
                            eVar2.showDialog(np8Var2);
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
            ww8Var5 = ww8Var120;
            ww8Var6 = ww8Var111;
            ww8Var7 = ww8Var113;
            ww8Var8 = ww8Var115;
            ww8Var9 = null;
        }
        if (F(currentAccount, 0)) {
            final byte b57 = 17;
            ww8Var10 = new ww8(801, ve6.L0(2131746719), ve6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: sw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b322 = b57;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b322) {
                        case 0:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.a0(28700);
                            ub6Var.Z(8200);
                            break;
                        case 1:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.a0(28700);
                            ub6Var2.Z(4112);
                            break;
                        case 2:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.Z(360928);
                            break;
                        case 3:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.a0(360928);
                            ub6Var4.Z(32);
                            break;
                        case 4:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.a0(360928);
                            ub6Var5.Z(64);
                            break;
                        case 5:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.a0(360928);
                            ub6Var6.Z(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            ub6 ub6Var7 = new ub6();
                            eVar2.presentFragment(ub6Var7);
                            ub6Var7.a0(360928);
                            ub6Var7.Z(256);
                            break;
                        case 8:
                            ub6 ub6Var8 = new ub6();
                            eVar2.presentFragment(ub6Var8);
                            ub6Var8.a0(360928);
                            ub6Var8.Z(32768);
                            break;
                        case 9:
                            ub6 ub6Var9 = new ub6();
                            eVar2.presentFragment(ub6Var9);
                            ub6Var9.Z(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            ub6 ub6Var10 = new ub6();
                            eVar2.presentFragment(ub6Var10);
                            ub6Var10.Z(1024);
                            break;
                        case 12:
                            ub6 ub6Var11 = new ub6();
                            eVar2.presentFragment(ub6Var11);
                            ub6Var11.Z(2048);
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
                            np8 np8Var = new np8(eVar2, 0, false);
                            np8Var.A0();
                            eVar2.showDialog(np8Var);
                            break;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            break;
                        case 19:
                            y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                            break;
                        case 20:
                            y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.m0());
                            break;
                        case 27:
                            np8 np8Var2 = new np8(eVar2, 11, false);
                            np8Var2.A0();
                            eVar2.showDialog(np8Var2);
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
            ww8Var10 = null;
        }
        if (F(currentAccount, 11)) {
            final byte b58 = 27;
            ww8Var11 = new ww8(802, ve6.L0(2131746728), ve6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: sw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b322 = b58;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b322) {
                        case 0:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.a0(28700);
                            ub6Var.Z(8200);
                            break;
                        case 1:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.a0(28700);
                            ub6Var2.Z(4112);
                            break;
                        case 2:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.Z(360928);
                            break;
                        case 3:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.a0(360928);
                            ub6Var4.Z(32);
                            break;
                        case 4:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.a0(360928);
                            ub6Var5.Z(64);
                            break;
                        case 5:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.a0(360928);
                            ub6Var6.Z(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            ub6 ub6Var7 = new ub6();
                            eVar2.presentFragment(ub6Var7);
                            ub6Var7.a0(360928);
                            ub6Var7.Z(256);
                            break;
                        case 8:
                            ub6 ub6Var8 = new ub6();
                            eVar2.presentFragment(ub6Var8);
                            ub6Var8.a0(360928);
                            ub6Var8.Z(32768);
                            break;
                        case 9:
                            ub6 ub6Var9 = new ub6();
                            eVar2.presentFragment(ub6Var9);
                            ub6Var9.Z(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            ub6 ub6Var10 = new ub6();
                            eVar2.presentFragment(ub6Var10);
                            ub6Var10.Z(1024);
                            break;
                        case 12:
                            ub6 ub6Var11 = new ub6();
                            eVar2.presentFragment(ub6Var11);
                            ub6Var11.Z(2048);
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
                            np8 np8Var = new np8(eVar2, 0, false);
                            np8Var.A0();
                            eVar2.showDialog(np8Var);
                            break;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            break;
                        case 19:
                            y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                            break;
                        case 20:
                            y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.m0());
                            break;
                        case 27:
                            np8 np8Var2 = new np8(eVar2, 11, false);
                            np8Var2.A0();
                            eVar2.showDialog(np8Var2);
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
            ww8Var11 = null;
        }
        if (F(currentAccount, 1)) {
            final byte b59 = 8;
            ww8Var12 = new ww8(803, ve6.L0(2131746685), ve6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: uw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b422 = b59;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b422) {
                        case 0:
                            ns8 ns8Var = new ns8();
                            ns8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(ns8Var);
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
                            np8 np8Var = new np8(eVar2, 1, false);
                            np8Var.A0();
                            eVar2.showDialog(np8Var);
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
                            np8 np8Var2 = new np8(eVar2, 2, false);
                            np8Var2.A0();
                            eVar2.showDialog(np8Var2);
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
                            np8 np8Var3 = new np8(eVar2, 8, false);
                            np8Var3.A0();
                            eVar2.showDialog(np8Var3);
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (bgc.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new yk6(i));
                    }
                }
            });
        } else {
            ww8Var12 = null;
        }
        if (F(currentAccount, 2)) {
            final byte b60 = 18;
            ww8Var13 = new ww8(804, ve6.L0(2131746733), ve6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: uw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b422 = b60;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b422) {
                        case 0:
                            ns8 ns8Var = new ns8();
                            ns8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(ns8Var);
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
                            np8 np8Var = new np8(eVar2, 1, false);
                            np8Var.A0();
                            eVar2.showDialog(np8Var);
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
                            np8 np8Var2 = new np8(eVar2, 2, false);
                            np8Var2.A0();
                            eVar2.showDialog(np8Var2);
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
                            np8 np8Var3 = new np8(eVar2, 8, false);
                            np8Var3.A0();
                            eVar2.showDialog(np8Var3);
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (bgc.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new yk6(i));
                    }
                }
            });
        } else {
            ww8Var13 = null;
        }
        if (F(currentAccount, 8)) {
            final byte b61 = 29;
            ww8Var14 = new ww8(805, ve6.L0(2131746683), ve6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: uw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b422 = b61;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b422) {
                        case 0:
                            ns8 ns8Var = new ns8();
                            ns8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(ns8Var);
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
                            np8 np8Var = new np8(eVar2, 1, false);
                            np8Var.A0();
                            eVar2.showDialog(np8Var);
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
                            np8 np8Var2 = new np8(eVar2, 2, false);
                            np8Var2.A0();
                            eVar2.showDialog(np8Var2);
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
                            np8 np8Var3 = new np8(eVar2, 8, false);
                            np8Var3.A0();
                            eVar2.showDialog(np8Var3);
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (bgc.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new yk6(i));
                    }
                }
            });
        } else {
            ww8Var14 = null;
        }
        ww8 ww8Var121 = F(currentAccount, 3) ? new ww8(806, ve6.L0(2131746713), ve6.L0(2131743876), R.drawable.msg_settings_premium, new vw8(eVar, (byte) 10)) : null;
        ww8 ww8Var122 = F(currentAccount, 4) ? new ww8(807, ve6.L0(2131746704), ve6.L0(2131743876), R.drawable.msg_settings_premium, new vw8(eVar, (byte) 21)) : null;
        ww8 ww8Var123 = F(currentAccount, 5) ? new ww8(808, ve6.L0(2131746697), ve6.L0(2131743876), R.drawable.msg_settings_premium, new nw1(eVar, (byte) 16)) : null;
        if (F(currentAccount, 9)) {
            final byte b62 = 8;
            ww8Var15 = new ww8(809, ve6.L0(2131746746), ve6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: rw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b622 = b62;
                    e eVar2 = eVar;
                    switch (b622) {
                        case 0:
                        case 1:
                            mm9.n(0, eVar2);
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
                            np8 np8Var = new np8(eVar2, 9, false);
                            np8Var.A0();
                            eVar2.showDialog(np8Var);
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
                            ub6Var.a0(3);
                            ub6Var.Z(2);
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
                            eVar2.presentFragment(new d99());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            np8 np8Var2 = new np8(eVar2, 6, false);
                            np8Var2.A0();
                            eVar2.showDialog(np8Var2);
                            break;
                        case 19:
                            np8 np8Var3 = new np8(eVar2, 7, false);
                            np8Var3.A0();
                            eVar2.showDialog(np8Var3);
                            break;
                        case 20:
                            np8 np8Var4 = new np8(eVar2, 10, false);
                            np8Var4.A0();
                            eVar2.showDialog(np8Var4);
                            break;
                        case 21:
                            np8 np8Var5 = new np8(eVar2, 12, false);
                            np8Var5.A0();
                            eVar2.showDialog(np8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new ub6());
                            break;
                        case 23:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.Z(3);
                            break;
                        case 24:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.a0(3);
                            ub6Var3.Z(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.a0(3);
                            ub6Var4.Z(2);
                            break;
                        case 27:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.Z(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.a0(28700);
                            ub6Var6.Z(16388);
                            break;
                    }
                }
            });
        } else {
            ww8Var15 = null;
        }
        if (F(currentAccount, 6)) {
            final byte b63 = 18;
            ww8Var16 = new ww8(810, ve6.L0(2131746708), ve6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: rw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b622 = b63;
                    e eVar2 = eVar;
                    switch (b622) {
                        case 0:
                        case 1:
                            mm9.n(0, eVar2);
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
                            np8 np8Var = new np8(eVar2, 9, false);
                            np8Var.A0();
                            eVar2.showDialog(np8Var);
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
                            ub6Var.a0(3);
                            ub6Var.Z(2);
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
                            eVar2.presentFragment(new d99());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            np8 np8Var2 = new np8(eVar2, 6, false);
                            np8Var2.A0();
                            eVar2.showDialog(np8Var2);
                            break;
                        case 19:
                            np8 np8Var3 = new np8(eVar2, 7, false);
                            np8Var3.A0();
                            eVar2.showDialog(np8Var3);
                            break;
                        case 20:
                            np8 np8Var4 = new np8(eVar2, 10, false);
                            np8Var4.A0();
                            eVar2.showDialog(np8Var4);
                            break;
                        case 21:
                            np8 np8Var5 = new np8(eVar2, 12, false);
                            np8Var5.A0();
                            eVar2.showDialog(np8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new ub6());
                            break;
                        case 23:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.Z(3);
                            break;
                        case 24:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.a0(3);
                            ub6Var3.Z(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.a0(3);
                            ub6Var4.Z(2);
                            break;
                        case 27:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.Z(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.a0(28700);
                            ub6Var6.Z(16388);
                            break;
                    }
                }
            });
        } else {
            ww8Var16 = null;
        }
        if (F(currentAccount, 7)) {
            final byte b64 = 19;
            ww8Var17 = new ww8(811, ve6.L0(2131746743), ve6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: rw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b622 = b64;
                    e eVar2 = eVar;
                    switch (b622) {
                        case 0:
                        case 1:
                            mm9.n(0, eVar2);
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
                            np8 np8Var = new np8(eVar2, 9, false);
                            np8Var.A0();
                            eVar2.showDialog(np8Var);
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
                            ub6Var.a0(3);
                            ub6Var.Z(2);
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
                            eVar2.presentFragment(new d99());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            np8 np8Var2 = new np8(eVar2, 6, false);
                            np8Var2.A0();
                            eVar2.showDialog(np8Var2);
                            break;
                        case 19:
                            np8 np8Var3 = new np8(eVar2, 7, false);
                            np8Var3.A0();
                            eVar2.showDialog(np8Var3);
                            break;
                        case 20:
                            np8 np8Var4 = new np8(eVar2, 10, false);
                            np8Var4.A0();
                            eVar2.showDialog(np8Var4);
                            break;
                        case 21:
                            np8 np8Var5 = new np8(eVar2, 12, false);
                            np8Var5.A0();
                            eVar2.showDialog(np8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new ub6());
                            break;
                        case 23:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.Z(3);
                            break;
                        case 24:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.a0(3);
                            ub6Var3.Z(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.a0(3);
                            ub6Var4.Z(2);
                            break;
                        case 27:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.Z(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.a0(28700);
                            ub6Var6.Z(16388);
                            break;
                    }
                }
            });
        } else {
            ww8Var17 = null;
        }
        if (F(currentAccount, 10)) {
            final byte b65 = 20;
            ww8Var18 = new ww8(812, ve6.L0(2131746741), ve6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: rw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b622 = b65;
                    e eVar2 = eVar;
                    switch (b622) {
                        case 0:
                        case 1:
                            mm9.n(0, eVar2);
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
                            np8 np8Var = new np8(eVar2, 9, false);
                            np8Var.A0();
                            eVar2.showDialog(np8Var);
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
                            ub6Var.a0(3);
                            ub6Var.Z(2);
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
                            eVar2.presentFragment(new d99());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            np8 np8Var2 = new np8(eVar2, 6, false);
                            np8Var2.A0();
                            eVar2.showDialog(np8Var2);
                            break;
                        case 19:
                            np8 np8Var3 = new np8(eVar2, 7, false);
                            np8Var3.A0();
                            eVar2.showDialog(np8Var3);
                            break;
                        case 20:
                            np8 np8Var4 = new np8(eVar2, 10, false);
                            np8Var4.A0();
                            eVar2.showDialog(np8Var4);
                            break;
                        case 21:
                            np8 np8Var5 = new np8(eVar2, 12, false);
                            np8Var5.A0();
                            eVar2.showDialog(np8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new ub6());
                            break;
                        case 23:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.Z(3);
                            break;
                        case 24:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.a0(3);
                            ub6Var3.Z(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.a0(3);
                            ub6Var4.Z(2);
                            break;
                        case 27:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.Z(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.a0(28700);
                            ub6Var6.Z(16388);
                            break;
                    }
                }
            });
        } else {
            ww8Var18 = null;
        }
        if (F(currentAccount, 12)) {
            final byte b66 = 21;
            ww8Var19 = new ww8(813, ve6.L0(2131746725), ve6.L0(2131743876), R.drawable.msg_settings_premium, new Runnable() { // from class: rw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b622 = b66;
                    e eVar2 = eVar;
                    switch (b622) {
                        case 0:
                        case 1:
                            mm9.n(0, eVar2);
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
                            np8 np8Var = new np8(eVar2, 9, false);
                            np8Var.A0();
                            eVar2.showDialog(np8Var);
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
                            ub6Var.a0(3);
                            ub6Var.Z(2);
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
                            eVar2.presentFragment(new d99());
                            break;
                        case 16:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 18:
                            np8 np8Var2 = new np8(eVar2, 6, false);
                            np8Var2.A0();
                            eVar2.showDialog(np8Var2);
                            break;
                        case 19:
                            np8 np8Var3 = new np8(eVar2, 7, false);
                            np8Var3.A0();
                            eVar2.showDialog(np8Var3);
                            break;
                        case 20:
                            np8 np8Var4 = new np8(eVar2, 10, false);
                            np8Var4.A0();
                            eVar2.showDialog(np8Var4);
                            break;
                        case 21:
                            np8 np8Var5 = new np8(eVar2, 12, false);
                            np8Var5.A0();
                            eVar2.showDialog(np8Var5);
                            break;
                        case 22:
                            eVar2.presentFragment(new ub6());
                            break;
                        case 23:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.Z(3);
                            break;
                        case 24:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.a0(3);
                            ub6Var3.Z(1);
                            break;
                        case 25:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 26:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.a0(3);
                            ub6Var4.Z(2);
                            break;
                        case 27:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.Z(28700);
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.a0(28700);
                            ub6Var6.Z(16388);
                            break;
                    }
                }
            });
        } else {
            ww8Var19 = null;
        }
        final byte b67 = 22;
        ww8 ww8Var124 = new ww8(900, ve6.L0(2131746787), null, R.drawable.msg2_battery, new Runnable() { // from class: rw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b622 = b67;
                e eVar2 = eVar;
                switch (b622) {
                    case 0:
                    case 1:
                        mm9.n(0, eVar2);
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
                        np8 np8Var = new np8(eVar2, 9, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new d99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        np8 np8Var2 = new np8(eVar2, 6, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
                        break;
                    case 19:
                        np8 np8Var3 = new np8(eVar2, 7, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        break;
                    case 20:
                        np8 np8Var4 = new np8(eVar2, 10, false);
                        np8Var4.A0();
                        eVar2.showDialog(np8Var4);
                        break;
                    case 21:
                        np8 np8Var5 = new np8(eVar2, 12, false);
                        np8Var5.A0();
                        eVar2.showDialog(np8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        break;
                }
            }
        });
        ww8Var124.h = "tg://settings/power-saving";
        final byte b68 = 23;
        ww8 ww8Var125 = new ww8(901, ve6.L0(2131748596), ve6.L0(2131746787), R.drawable.msg2_battery, new Runnable() { // from class: rw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b622 = b68;
                e eVar2 = eVar;
                switch (b622) {
                    case 0:
                    case 1:
                        mm9.n(0, eVar2);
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
                        np8 np8Var = new np8(eVar2, 9, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new d99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        np8 np8Var2 = new np8(eVar2, 6, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
                        break;
                    case 19:
                        np8 np8Var3 = new np8(eVar2, 7, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        break;
                    case 20:
                        np8 np8Var4 = new np8(eVar2, 10, false);
                        np8Var4.A0();
                        eVar2.showDialog(np8Var4);
                        break;
                    case 21:
                        np8 np8Var5 = new np8(eVar2, 12, false);
                        np8Var5.A0();
                        eVar2.showDialog(np8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        break;
                }
            }
        });
        ww8Var125.h = "tg://settings/power-saving/stickers";
        final byte b69 = 24;
        ww8 ww8Var126 = new ww8(902, ve6.L0(2131748608), null, ve6.L0(2131746787), ve6.L0(2131748596), R.drawable.msg2_battery, new Runnable() { // from class: rw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b622 = b69;
                e eVar2 = eVar;
                switch (b622) {
                    case 0:
                    case 1:
                        mm9.n(0, eVar2);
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
                        np8 np8Var = new np8(eVar2, 9, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new d99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        np8 np8Var2 = new np8(eVar2, 6, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
                        break;
                    case 19:
                        np8 np8Var3 = new np8(eVar2, 7, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        break;
                    case 20:
                        np8 np8Var4 = new np8(eVar2, 10, false);
                        np8Var4.A0();
                        eVar2.showDialog(np8Var4);
                        break;
                    case 21:
                        np8 np8Var5 = new np8(eVar2, 12, false);
                        np8Var5.A0();
                        eVar2.showDialog(np8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        break;
                }
            }
        });
        final byte b70 = 26;
        ww8 ww8Var127 = new ww8(903, ve6.L0(2131748610), null, ve6.L0(2131746787), ve6.L0(2131748596), R.drawable.msg2_battery, new Runnable() { // from class: rw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b622 = b70;
                e eVar2 = eVar;
                switch (b622) {
                    case 0:
                    case 1:
                        mm9.n(0, eVar2);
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
                        np8 np8Var = new np8(eVar2, 9, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new d99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        np8 np8Var2 = new np8(eVar2, 6, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
                        break;
                    case 19:
                        np8 np8Var3 = new np8(eVar2, 7, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        break;
                    case 20:
                        np8 np8Var4 = new np8(eVar2, 10, false);
                        np8Var4.A0();
                        eVar2.showDialog(np8Var4);
                        break;
                    case 21:
                        np8 np8Var5 = new np8(eVar2, 12, false);
                        np8Var5.A0();
                        eVar2.showDialog(np8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        break;
                }
            }
        });
        final byte b71 = 27;
        ww8 ww8Var128 = new ww8(904, ve6.L0(2131748601), ve6.L0(2131746787), R.drawable.msg2_battery, new Runnable() { // from class: rw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b622 = b71;
                e eVar2 = eVar;
                switch (b622) {
                    case 0:
                    case 1:
                        mm9.n(0, eVar2);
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
                        np8 np8Var = new np8(eVar2, 9, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new d99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        np8 np8Var2 = new np8(eVar2, 6, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
                        break;
                    case 19:
                        np8 np8Var3 = new np8(eVar2, 7, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        break;
                    case 20:
                        np8 np8Var4 = new np8(eVar2, 10, false);
                        np8Var4.A0();
                        eVar2.showDialog(np8Var4);
                        break;
                    case 21:
                        np8 np8Var5 = new np8(eVar2, 12, false);
                        np8Var5.A0();
                        eVar2.showDialog(np8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        break;
                }
            }
        });
        ww8Var128.h = "tg://settings/power-saving/emoji";
        final byte b72 = 29;
        ww8 ww8Var129 = new ww8(905, ve6.L0(2131748608), null, ve6.L0(2131746787), ve6.L0(2131748601), R.drawable.msg2_battery, new Runnable() { // from class: rw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b622 = b72;
                e eVar2 = eVar;
                switch (b622) {
                    case 0:
                    case 1:
                        mm9.n(0, eVar2);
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
                        np8 np8Var = new np8(eVar2, 9, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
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
                        ub6Var.a0(3);
                        ub6Var.Z(2);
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
                        eVar2.presentFragment(new d99());
                        break;
                    case 16:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 18:
                        np8 np8Var2 = new np8(eVar2, 6, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
                        break;
                    case 19:
                        np8 np8Var3 = new np8(eVar2, 7, false);
                        np8Var3.A0();
                        eVar2.showDialog(np8Var3);
                        break;
                    case 20:
                        np8 np8Var4 = new np8(eVar2, 10, false);
                        np8Var4.A0();
                        eVar2.showDialog(np8Var4);
                        break;
                    case 21:
                        np8 np8Var5 = new np8(eVar2, 12, false);
                        np8Var5.A0();
                        eVar2.showDialog(np8Var5);
                        break;
                    case 22:
                        eVar2.presentFragment(new ub6());
                        break;
                    case 23:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.Z(3);
                        break;
                    case 24:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.a0(3);
                        ub6Var3.Z(1);
                        break;
                    case 25:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 26:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(3);
                        ub6Var4.Z(2);
                        break;
                    case 27:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.Z(28700);
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(28700);
                        ub6Var6.Z(16388);
                        break;
                }
            }
        });
        final byte b73 = 0;
        ww8 ww8Var130 = new ww8(906, ve6.L0(2131748607), null, ve6.L0(2131746787), ve6.L0(2131748601), R.drawable.msg2_battery, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b73;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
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
                        np8 np8Var = new np8(eVar2, 0, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        np8 np8Var2 = new np8(eVar2, 11, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
        ww8 ww8Var131 = new ww8(907, ve6.L0(2131748610), null, ve6.L0(2131746787), ve6.L0(2131748601), R.drawable.msg2_battery, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b74;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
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
                        np8 np8Var = new np8(eVar2, 0, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        np8 np8Var2 = new np8(eVar2, 11, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
        ww8 ww8Var132 = new ww8(908, ve6.L0(2131748602), ve6.L0(2131746787), R.drawable.msg2_battery, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b75;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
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
                        np8 np8Var = new np8(eVar2, 0, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        np8 np8Var2 = new np8(eVar2, 11, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
        ww8Var132.h = "tg://settings/power-saving/effects";
        final byte b76 = 3;
        ww8 ww8Var133 = new ww8(909, ve6.L0(2131748605), null, ve6.L0(2131746787), ve6.L0(2131748602), R.drawable.msg2_battery, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b76;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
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
                        np8 np8Var = new np8(eVar2, 0, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        np8 np8Var2 = new np8(eVar2, 11, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
        ww8Var133.h = "tg://settings/power-saving/background";
        final byte b77 = 4;
        ww8 ww8Var134 = new ww8(910, ve6.L0(2131748593), null, ve6.L0(2131746787), ve6.L0(2131748602), R.drawable.msg2_battery, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b77;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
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
                        np8 np8Var = new np8(eVar2, 0, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        np8 np8Var2 = new np8(eVar2, 11, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
        ww8 ww8Var135 = new ww8(911, ve6.L0(2131748597), null, ve6.L0(2131746787), ve6.L0(2131748602), R.drawable.msg2_battery, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b78;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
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
                        np8 np8Var = new np8(eVar2, 0, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        np8 np8Var2 = new np8(eVar2, 11, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
        if (vja.o() >= 1) {
            final byte b79 = 7;
            ww8Var20 = new ww8(nr7.w5, ve6.L0(2131748604), null, ve6.L0(2131746787), ve6.L0(2131748602), R.drawable.msg2_battery, new Runnable() { // from class: sw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b322 = b79;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b322) {
                        case 0:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.a0(28700);
                            ub6Var.Z(8200);
                            break;
                        case 1:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.a0(28700);
                            ub6Var2.Z(4112);
                            break;
                        case 2:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.Z(360928);
                            break;
                        case 3:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.a0(360928);
                            ub6Var4.Z(32);
                            break;
                        case 4:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.a0(360928);
                            ub6Var5.Z(64);
                            break;
                        case 5:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.a0(360928);
                            ub6Var6.Z(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            ub6 ub6Var7 = new ub6();
                            eVar2.presentFragment(ub6Var7);
                            ub6Var7.a0(360928);
                            ub6Var7.Z(256);
                            break;
                        case 8:
                            ub6 ub6Var8 = new ub6();
                            eVar2.presentFragment(ub6Var8);
                            ub6Var8.a0(360928);
                            ub6Var8.Z(32768);
                            break;
                        case 9:
                            ub6 ub6Var9 = new ub6();
                            eVar2.presentFragment(ub6Var9);
                            ub6Var9.Z(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            ub6 ub6Var10 = new ub6();
                            eVar2.presentFragment(ub6Var10);
                            ub6Var10.Z(1024);
                            break;
                        case 12:
                            ub6 ub6Var11 = new ub6();
                            eVar2.presentFragment(ub6Var11);
                            ub6Var11.Z(2048);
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
                            np8 np8Var = new np8(eVar2, 0, false);
                            np8Var.A0();
                            eVar2.showDialog(np8Var);
                            break;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            break;
                        case 19:
                            y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                            break;
                        case 20:
                            y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.m0());
                            break;
                        case 27:
                            np8 np8Var2 = new np8(eVar2, 11, false);
                            np8Var2.A0();
                            eVar2.showDialog(np8Var2);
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
            ww8Var20 = null;
        }
        final byte b80 = 8;
        ww8 ww8Var136 = new ww8(912, ve6.L0(2131748598), null, ve6.L0(2131746787), ve6.L0(2131748602), R.drawable.msg2_battery, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b80;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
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
                        np8 np8Var = new np8(eVar2, 0, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        np8 np8Var2 = new np8(eVar2, 11, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
        ww8 ww8Var137 = new ww8(913, ve6.L0(2131748603), ve6.L0(2131746787), R.drawable.msg2_battery, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b81;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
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
                        np8 np8Var = new np8(eVar2, 0, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        np8 np8Var2 = new np8(eVar2, 11, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
        ww8Var137.h = "tg://settings/power-saving/call-animations";
        final byte b82 = 11;
        ww8 ww8Var138 = new ww8(nr7.q3, ve6.L0(2131748606), ve6.L0(2131746787), R.drawable.msg2_battery, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b82;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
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
                        np8 np8Var = new np8(eVar2, 0, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        np8 np8Var2 = new np8(eVar2, 11, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
        ww8Var138.h = "tg://settings/power-saving/videos";
        final byte b83 = 12;
        ww8 ww8Var139 = new ww8(nr7.p3, ve6.L0(2131748609), ve6.L0(2131746787), R.drawable.msg2_battery, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b83;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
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
                        np8 np8Var = new np8(eVar2, 0, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        np8 np8Var2 = new np8(eVar2, 11, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
        ww8Var139.h = "tg://settings/power-saving/gifs";
        final byte b84 = 13;
        ww8 ww8Var140 = new ww8(914, ve6.L0(2131748592), ve6.L0(2131746787), R.drawable.msg2_battery, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b84;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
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
                        np8 np8Var = new np8(eVar2, 0, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        np8 np8Var2 = new np8(eVar2, 11, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
        ww8Var140.h = "tg://settings/power-saving/transitions";
        final byte b85 = 14;
        ww8 ww8Var141 = new ww8(400, ve6.L0(2131748800), R.drawable.msg2_language, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b85;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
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
                        np8 np8Var = new np8(eVar2, 0, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        np8 np8Var2 = new np8(eVar2, 11, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
        ww8Var141.h = "tg://settings/language";
        final byte b86 = 15;
        ww8 ww8Var142 = new ww8(405, ve6.L0(2131745047), ve6.L0(2131748800), R.drawable.msg2_language, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b86;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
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
                        np8 np8Var = new np8(eVar2, 0, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        np8 np8Var2 = new np8(eVar2, 11, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
        ww8Var142.h = "tg://settings/language/show-button";
        if (fg7.s1(currentAccount).j4.r()) {
            final byte b87 = 16;
            ww8 ww8Var143 = new ww8(406, ve6.L0(2131751315), ve6.L0(2131748800), R.drawable.msg2_language, new Runnable() { // from class: sw8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b322 = b87;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b322) {
                        case 0:
                            ub6 ub6Var = new ub6();
                            eVar2.presentFragment(ub6Var);
                            ub6Var.a0(28700);
                            ub6Var.Z(8200);
                            break;
                        case 1:
                            ub6 ub6Var2 = new ub6();
                            eVar2.presentFragment(ub6Var2);
                            ub6Var2.a0(28700);
                            ub6Var2.Z(4112);
                            break;
                        case 2:
                            ub6 ub6Var3 = new ub6();
                            eVar2.presentFragment(ub6Var3);
                            ub6Var3.Z(360928);
                            break;
                        case 3:
                            ub6 ub6Var4 = new ub6();
                            eVar2.presentFragment(ub6Var4);
                            ub6Var4.a0(360928);
                            ub6Var4.Z(32);
                            break;
                        case 4:
                            ub6 ub6Var5 = new ub6();
                            eVar2.presentFragment(ub6Var5);
                            ub6Var5.a0(360928);
                            ub6Var5.Z(64);
                            break;
                        case 5:
                            ub6 ub6Var6 = new ub6();
                            eVar2.presentFragment(ub6Var6);
                            ub6Var6.a0(360928);
                            ub6Var6.Z(128);
                            break;
                        case 6:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 7:
                            ub6 ub6Var7 = new ub6();
                            eVar2.presentFragment(ub6Var7);
                            ub6Var7.a0(360928);
                            ub6Var7.Z(256);
                            break;
                        case 8:
                            ub6 ub6Var8 = new ub6();
                            eVar2.presentFragment(ub6Var8);
                            ub6Var8.a0(360928);
                            ub6Var8.Z(32768);
                            break;
                        case 9:
                            ub6 ub6Var9 = new ub6();
                            eVar2.presentFragment(ub6Var9);
                            ub6Var9.Z(512);
                            break;
                        case 10:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 11:
                            ub6 ub6Var10 = new ub6();
                            eVar2.presentFragment(ub6Var10);
                            ub6Var10.Z(1024);
                            break;
                        case 12:
                            ub6 ub6Var11 = new ub6();
                            eVar2.presentFragment(ub6Var11);
                            ub6Var11.Z(2048);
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
                            np8 np8Var = new np8(eVar2, 0, false);
                            np8Var.A0();
                            eVar2.showDialog(np8Var);
                            break;
                        case 18:
                            eVar2.showDialog(ij.R(eVar2, null));
                            break;
                        case 19:
                            y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                            break;
                        case 20:
                            y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                            eVar2.presentFragment(PasscodeActivity.m0());
                            break;
                        case 27:
                            np8 np8Var2 = new np8(eVar2, 11, false);
                            np8Var2.A0();
                            eVar2.showDialog(np8Var2);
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
            ww8Var143.h = "tg://settings/language/do-not-translate";
            ww8Var41 = ww8Var143;
        }
        final byte b88 = 18;
        ww8 ww8Var144 = new ww8(402, ve6.L0(2131753971), ve6.L0(2131745199), R.drawable.msg2_help, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b88;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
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
                        np8 np8Var = new np8(eVar2, 0, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        np8 np8Var2 = new np8(eVar2, 11, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
        ww8Var144.h = "tg://settings/ask-question";
        final byte b89 = 19;
        ww8 ww8Var145 = new ww8(403, ve6.L0(2131743887), ve6.L0(2131745199), R.drawable.msg2_help, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b89;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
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
                        np8 np8Var = new np8(eVar2, 0, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        np8 np8Var2 = new np8(eVar2, 11, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
        ww8Var145.h = "tg://settings/faq";
        final byte b90 = 20;
        ww8 ww8Var146 = new ww8(404, ve6.L0(2131746504), ve6.L0(2131745199), R.drawable.msg2_help, new Runnable() { // from class: sw8
            @Override // java.lang.Runnable
            public final void run() {
                byte b322 = b90;
                int i = 0;
                e eVar2 = eVar;
                switch (b322) {
                    case 0:
                        ub6 ub6Var = new ub6();
                        eVar2.presentFragment(ub6Var);
                        ub6Var.a0(28700);
                        ub6Var.Z(8200);
                        break;
                    case 1:
                        ub6 ub6Var2 = new ub6();
                        eVar2.presentFragment(ub6Var2);
                        ub6Var2.a0(28700);
                        ub6Var2.Z(4112);
                        break;
                    case 2:
                        ub6 ub6Var3 = new ub6();
                        eVar2.presentFragment(ub6Var3);
                        ub6Var3.Z(360928);
                        break;
                    case 3:
                        ub6 ub6Var4 = new ub6();
                        eVar2.presentFragment(ub6Var4);
                        ub6Var4.a0(360928);
                        ub6Var4.Z(32);
                        break;
                    case 4:
                        ub6 ub6Var5 = new ub6();
                        eVar2.presentFragment(ub6Var5);
                        ub6Var5.a0(360928);
                        ub6Var5.Z(64);
                        break;
                    case 5:
                        ub6 ub6Var6 = new ub6();
                        eVar2.presentFragment(ub6Var6);
                        ub6Var6.a0(360928);
                        ub6Var6.Z(128);
                        break;
                    case 6:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 7:
                        ub6 ub6Var7 = new ub6();
                        eVar2.presentFragment(ub6Var7);
                        ub6Var7.a0(360928);
                        ub6Var7.Z(256);
                        break;
                    case 8:
                        ub6 ub6Var8 = new ub6();
                        eVar2.presentFragment(ub6Var8);
                        ub6Var8.a0(360928);
                        ub6Var8.Z(32768);
                        break;
                    case 9:
                        ub6 ub6Var9 = new ub6();
                        eVar2.presentFragment(ub6Var9);
                        ub6Var9.Z(512);
                        break;
                    case 10:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 11:
                        ub6 ub6Var10 = new ub6();
                        eVar2.presentFragment(ub6Var10);
                        ub6Var10.Z(1024);
                        break;
                    case 12:
                        ub6 ub6Var11 = new ub6();
                        eVar2.presentFragment(ub6Var11);
                        ub6Var11.Z(2048);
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
                        np8 np8Var = new np8(eVar2, 0, false);
                        np8Var.A0();
                        eVar2.showDialog(np8Var);
                        break;
                    case 18:
                        eVar2.showDialog(ij.R(eVar2, null));
                        break;
                    case 19:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131743885, null));
                        break;
                    case 20:
                        y01.u(eVar2.getParentActivity(), ve6.M0(2131746502, null));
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
                        eVar2.presentFragment(PasscodeActivity.m0());
                        break;
                    case 27:
                        np8 np8Var2 = new np8(eVar2, 11, false);
                        np8Var2.A0();
                        eVar2.showDialog(np8Var2);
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
        ww8Var146.h = "tg://settings/privacy-policy";
        return new ww8[]{ww8Var21, ww8Var22, ww8Var23, ww8Var24, ww8Var25, ww8Var26, ww8Var27, ww8Var28, ww8Var29, ww8Var30, ww8Var31, ww8Var32, ww8Var33, ww8Var34, ww8Var35, ww8Var36, ww8Var37, ww8Var, ww8Var39, ww8Var40, ww8Var2, ww8Var42, ww8Var43, ww8Var44, ww8Var45, ww8Var46, ww8Var47, ww8Var48, ww8Var49, ww8Var50, ww8Var3, ww8Var4, ww8Var52, ww8Var53, ww8Var54, ww8Var55, ww8Var56, ww8Var57, ww8Var58, ww8Var59, ww8Var60, ww8Var61, ww8Var62, ww8Var63, ww8Var64, ww8Var65, ww8Var66, ww8Var67, ww8Var68, ww8Var69, ww8Var70, ww8Var71, ww8Var72, ww8Var73, ww8Var74, ww8Var75, ww8Var76, ww8Var77, ww8Var78, ww8Var79, ww8Var80, ww8Var81, ww8Var82, ww8Var83, ww8Var84, ww8Var85, ww8Var86, ww8Var87, ww8Var88, ww8Var89, ww8Var90, ww8Var91, ww8Var92, ww8Var93, ww8Var94, ww8Var95, ww8Var96, ww8Var97, ww8Var98, ww8Var99, ww8Var100, ww8Var101, ww8Var102, ww8Var103, ww8Var104, ww8Var105, ww8Var106, ww8Var107, ww8Var108, ww8Var109, ww8Var110, ww8Var6, ww8Var112, ww8Var7, ww8Var114, ww8Var8, ww8Var116, ww8Var117, ww8Var118, ww8Var119, ww8Var5, ww8Var9, ww8Var10, ww8Var11, ww8Var12, ww8Var13, ww8Var14, ww8Var121, ww8Var122, ww8Var123, ww8Var15, ww8Var16, ww8Var17, ww8Var18, ww8Var19, ww8Var124, ww8Var125, ww8Var126, ww8Var127, ww8Var128, ww8Var129, ww8Var130, ww8Var131, ww8Var132, ww8Var133, ww8Var134, ww8Var135, ww8Var20, ww8Var136, ww8Var137, ww8Var138, ww8Var139, ww8Var140, ww8Var141, ww8Var142, ww8Var41, ww8Var144, ww8Var145, ww8Var146};
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        return yc9Var.f == 0;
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
            of4.w(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof ww8) {
                ((ww8) obj2).g = i;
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
        tL_messages_getWebPage.url = ve6.M0(2131743885, null);
        tL_messages_getWebPage.hash = 0;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWebPage, new m45(this, (byte) 22));
    }

    public final void I(String str) {
        this.E = str;
        if (this.y != null) {
            Utilities.g.a(this.y);
            this.y = null;
        }
        if (!TextUtils.isEmpty(str)) {
            aq3 aq3Var = Utilities.g;
            is8 is8Var = new is8(this, str, (byte) 19);
            this.y = is8Var;
            aq3Var.d(is8Var, 300L);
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
                ((ProfileActivity) this.e).P.d.setText(ve6.M0(2131745197, null));
            } catch (Exception e) {
                ae4.g(e, true);
            }
        }
        f();
    }

    public final void J() {
        String[] strArr;
        ww8 ww8Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            ww8[] ww8VarArr = this.c;
            if (i >= ww8VarArr.length) {
                break;
            }
            ww8 ww8Var2 = ww8VarArr[i];
            if (ww8Var2 != null) {
                hashMap.put(Integer.valueOf(ww8Var2.f), this.c[i]);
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
                    } else if (readInt322 == 1 && (ww8Var = (ww8) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null) {
                        ww8Var.g = readInt32;
                        arrayList.add(ww8Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new yp7(this, (byte) 10));
    }

    @Override // bc9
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

    @Override // bc9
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

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ((n85) view).setText(ve6.M0(2131745202, null));
                return;
            } else {
                if (i2 == 2) {
                    ((mi5) view).setText(ve6.M0(2131745189, null));
                    return;
                }
                return;
            }
        }
        bha bhaVar = (bha) view;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i >= size) {
                int k = et2.k(1, i, arrayList);
                bhaVar.a((CharSequence) this.n.get(this.r.size() + k), ((sf7) this.s.get(k)).b, true, k < this.r.size() - 1);
                return;
            } else {
                ww8 ww8Var = (ww8) arrayList.get(i);
                ww8 ww8Var2 = i > 0 ? (ww8) this.r.get(i - 1) : null;
                bhaVar.b((CharSequence) this.n.get(i), ww8Var.d, (ww8Var2 == null || ww8Var2.e != ww8Var.e) ? ww8Var.e : 0, i < this.r.size() - 1);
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
            bhaVar.a(sf7Var.a, sf7Var.b, true, k2 < arrayList2.size() - 1);
            return;
        }
        Object obj = arrayList2.get(i);
        if (obj instanceof ww8) {
            ww8 ww8Var3 = (ww8) obj;
            bhaVar.a(ww8Var3.a, ww8Var3.d, false, i < arrayList2.size() - 1);
        } else if (obj instanceof sf7) {
            sf7 sf7Var2 = (sf7) obj;
            bhaVar.a(sf7Var2.a, sf7Var2.b, true, i < arrayList2.size() - 1);
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        Context context = this.h;
        View mi5Var = i != 0 ? i != 1 ? new mi5(context, 16) : new n85(context, null) : new bha(context);
        mi5Var.setLayoutParams(new kc9(-1, -2));
        return new db9(mi5Var);
    }
}
