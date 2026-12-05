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
import org.telegram.ui.DataAutoDownloadActivity;
import org.telegram.ui.DataSettingsActivity;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.FiltersSetupActivity;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.NotificationsSettingsActivity;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.PremiumPreviewFragment;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.SessionsActivity;
import org.telegram.ui.StickersActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class xy8 extends sd9 {
    public String E;
    public TLRPC.WebPage F;
    public boolean G;
    public wy8[] c;
    public final e e;
    public final int f;
    public final Context h;
    public boolean x;
    public qy8 y;
    public final ArrayList d = new ArrayList();
    public ArrayList n = new ArrayList();
    public ArrayList r = new ArrayList();
    public ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();

    public xy8(e eVar, Context context) {
        this.e = eVar;
        this.f = eVar.getCurrentAccount();
        this.h = context;
        this.c = I(eVar);
        K();
    }

    public static boolean F(int i, int i2) {
        if (!kh7.s1(i).N3() || nic.h(i).p()) {
            return i2 == -1 || kh7.s1(i).G0.get(i2, -1) != -1;
        }
        return false;
    }

    public static boolean G(int i, int i2) {
        if (i2 < 1000 || i2 > 1009) {
            return true;
        }
        if (DictationAsr.H(i)) {
            return i2 != 1006 || DictationAsr.m();
        }
        return false;
    }

    public static wy8[] I(final e eVar) {
        wy8 wy8Var;
        wy8 wy8Var2;
        wy8 wy8Var3;
        wy8 wy8Var4;
        wy8 wy8Var5;
        wy8 wy8Var6;
        wy8 wy8Var7;
        wy8 wy8Var8;
        wy8 wy8Var9;
        wy8 wy8Var10;
        wy8 wy8Var11;
        wy8 wy8Var12;
        final byte b;
        wy8 wy8Var13;
        wy8 wy8Var14;
        wy8 wy8Var15;
        wy8 wy8Var16;
        wy8 wy8Var17;
        wy8 wy8Var18;
        final byte b2;
        wy8 wy8Var19;
        wy8 wy8Var20;
        wy8 wy8Var21;
        final int currentAccount = eVar.getCurrentAccount();
        final byte b3 = 28;
        wy8 wy8Var22 = new wy8(500, ag6.L0(2131751221), 0, new ro8(eVar, eVar.getResourceProvider(), b3));
        final byte b4 = 19;
        wy8 wy8Var23 = new wy8(501, ag6.L0(2131752510), 0, new Runnable() { // from class: sy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b5 = b4;
                int i = 0;
                e eVar2 = eVar;
                switch (b5) {
                    case 0:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.b0(360928);
                        zc6Var.a0(32768);
                        break;
                    case 1:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.a0(1024);
                        break;
                    case 4:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(2048);
                        break;
                    case 5:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        while (true) {
                            ArrayList arrayList = zc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((tc6) arrayList.get(i)).f) {
                                zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(3);
                        zc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        mu8 mu8Var = new mu8();
                        mu8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(mu8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        wy8Var23.h = "tg://settings/edit/change-number";
        final byte b5 = 1;
        wy8 wy8Var24 = new wy8(502, ag6.L0(2131754461), 0, new Runnable() { // from class: uy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b6 = b5;
                int i = 0;
                e eVar2 = eVar;
                switch (b6) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new za3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (nic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new dm6(i));
                }
            }
        });
        wy8Var24.h = "tg://settings/edit/add-account";
        final byte b6 = 12;
        wy8 wy8Var25 = new wy8(1, ag6.L0(2131747596), R.drawable.msg_notifications, new Runnable() { // from class: uy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b6;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new za3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (nic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new dm6(i));
                }
            }
        });
        wy8Var25.h = "tg://settings/notifications";
        final byte b7 = 24;
        wy8 wy8Var26 = new wy8(2, ag6.L0(2131747552), ag6.L0(2131747596), R.drawable.msg_notifications, new Runnable() { // from class: uy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b7;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new za3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (nic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new dm6(i));
                }
            }
        });
        wy8Var26.h = "tg://settings/notifications/private-chats";
        wy8 wy8Var27 = new wy8(3, ag6.L0(2131747581), ag6.L0(2131747596), R.drawable.msg_notifications, new ax1(eVar, (byte) 10));
        wy8Var27.h = "tg://settings/notifications/groups";
        wy8 wy8Var28 = new wy8(4, ag6.L0(2131747595), ag6.L0(2131747596), R.drawable.msg_notifications, new ax1(eVar, (byte) 22));
        wy8Var28.h = "tg://settings/notifications/channels";
        final byte b8 = 4;
        wy8 wy8Var29 = new wy8(5, ag6.L0(2131742872), "callsSectionRow", ag6.L0(2131747596), R.drawable.msg_notifications, new Runnable() { // from class: py8
            @Override // java.lang.Runnable
            public final void run() {
                byte b9 = b8;
                e eVar2 = eVar;
                switch (b9) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        io9.n(0, eVar2);
                        break;
                    case 2:
                        io9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        bwa bwaVar = new bwa();
                        bwaVar.s = (byte) 6;
                        bwaVar.g0();
                        eVar2.presentFragment(bwaVar);
                        break;
                    case 18:
                        bwa bwaVar2 = new bwa();
                        bwaVar2.s = (byte) 2;
                        bwaVar2.g0();
                        eVar2.presentFragment(bwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        bwa bwaVar3 = new bwa();
                        bwaVar3.s = (byte) 1;
                        bwaVar3.g0();
                        eVar2.presentFragment(bwaVar3);
                        break;
                    case 21:
                        bwa bwaVar4 = new bwa();
                        bwaVar4.s = (byte) 4;
                        bwaVar4.g0();
                        eVar2.presentFragment(bwaVar4);
                        break;
                    case 22:
                        bwa bwaVar5 = new bwa();
                        bwaVar5.s = (byte) 3;
                        bwaVar5.g0();
                        eVar2.presentFragment(bwaVar5);
                        break;
                    case 23:
                        bwa bwaVar6 = new bwa();
                        bwaVar6.s = (byte) 10;
                        bwaVar6.g0();
                        eVar2.presentFragment(bwaVar6);
                        break;
                    case 24:
                        bwa bwaVar7 = new bwa();
                        bwaVar7.s = (byte) 11;
                        bwaVar7.g0();
                        eVar2.presentFragment(bwaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        mr8 mr8Var = new mr8(eVar2, 0, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                }
            }
        });
        final byte b9 = 16;
        wy8 wy8Var30 = new wy8(6, ag6.L0(2131753718), "badgeNumberSection", ag6.L0(2131747596), R.drawable.msg_notifications, new Runnable() { // from class: py8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b9;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        io9.n(0, eVar2);
                        break;
                    case 2:
                        io9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        bwa bwaVar = new bwa();
                        bwaVar.s = (byte) 6;
                        bwaVar.g0();
                        eVar2.presentFragment(bwaVar);
                        break;
                    case 18:
                        bwa bwaVar2 = new bwa();
                        bwaVar2.s = (byte) 2;
                        bwaVar2.g0();
                        eVar2.presentFragment(bwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        bwa bwaVar3 = new bwa();
                        bwaVar3.s = (byte) 1;
                        bwaVar3.g0();
                        eVar2.presentFragment(bwaVar3);
                        break;
                    case 21:
                        bwa bwaVar4 = new bwa();
                        bwaVar4.s = (byte) 4;
                        bwaVar4.g0();
                        eVar2.presentFragment(bwaVar4);
                        break;
                    case 22:
                        bwa bwaVar5 = new bwa();
                        bwaVar5.s = (byte) 3;
                        bwaVar5.g0();
                        eVar2.presentFragment(bwaVar5);
                        break;
                    case 23:
                        bwa bwaVar6 = new bwa();
                        bwaVar6.s = (byte) 10;
                        bwaVar6.g0();
                        eVar2.presentFragment(bwaVar6);
                        break;
                    case 24:
                        bwa bwaVar7 = new bwa();
                        bwaVar7.s = (byte) 11;
                        bwaVar7.g0();
                        eVar2.presentFragment(bwaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        mr8 mr8Var = new mr8(eVar2, 0, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                }
            }
        });
        wy8 wy8Var31 = new wy8(7, ag6.L0(2131748965), "inappSectionRow", ag6.L0(2131747596), R.drawable.msg_notifications, new Runnable() { // from class: py8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b3;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        io9.n(0, eVar2);
                        break;
                    case 2:
                        io9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        bwa bwaVar = new bwa();
                        bwaVar.s = (byte) 6;
                        bwaVar.g0();
                        eVar2.presentFragment(bwaVar);
                        break;
                    case 18:
                        bwa bwaVar2 = new bwa();
                        bwaVar2.s = (byte) 2;
                        bwaVar2.g0();
                        eVar2.presentFragment(bwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        bwa bwaVar3 = new bwa();
                        bwaVar3.s = (byte) 1;
                        bwaVar3.g0();
                        eVar2.presentFragment(bwaVar3);
                        break;
                    case 21:
                        bwa bwaVar4 = new bwa();
                        bwaVar4.s = (byte) 4;
                        bwaVar4.g0();
                        eVar2.presentFragment(bwaVar4);
                        break;
                    case 22:
                        bwa bwaVar5 = new bwa();
                        bwaVar5.s = (byte) 3;
                        bwaVar5.g0();
                        eVar2.presentFragment(bwaVar5);
                        break;
                    case 23:
                        bwa bwaVar6 = new bwa();
                        bwaVar6.s = (byte) 10;
                        bwaVar6.g0();
                        eVar2.presentFragment(bwaVar6);
                        break;
                    case 24:
                        bwa bwaVar7 = new bwa();
                        bwaVar7.s = (byte) 11;
                        bwaVar7.g0();
                        eVar2.presentFragment(bwaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        mr8 mr8Var = new mr8(eVar2, 0, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                }
            }
        });
        wy8 wy8Var32 = new wy8(8, ag6.L0(2131751747), "contactJoinedRow", ag6.L0(2131747596), R.drawable.msg_notifications, new ax1(eVar, (byte) 27));
        wy8Var32.h = "tg://settings/notifications/new-contacts";
        final byte b10 = 8;
        wy8 wy8Var33 = new wy8(9, ag6.L0(2131746902), "pinnedMessageRow", ag6.L0(2131747596), R.drawable.msg_notifications, new Runnable() { // from class: ry8
            @Override // java.lang.Runnable
            public final void run() {
                byte b11 = b10;
                e eVar2 = eVar;
                switch (b11) {
                    case 0:
                        mr8 mr8Var = new mr8(eVar2, 11, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                    case 1:
                        mr8 mr8Var2 = new mr8(eVar2, 1, false);
                        mr8Var2.A0();
                        eVar2.showDialog(mr8Var2);
                        break;
                    case 2:
                        mr8 mr8Var3 = new mr8(eVar2, 2, false);
                        mr8Var3.A0();
                        eVar2.showDialog(mr8Var3);
                        break;
                    case 3:
                        mr8 mr8Var4 = new mr8(eVar2, 8, false);
                        mr8Var4.A0();
                        eVar2.showDialog(mr8Var4);
                        break;
                    case 4:
                        mr8 mr8Var5 = new mr8(eVar2, 3, false);
                        mr8Var5.A0();
                        eVar2.showDialog(mr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        mr8 mr8Var6 = new mr8(eVar2, 4, false);
                        mr8Var6.A0();
                        eVar2.showDialog(mr8Var6);
                        break;
                    case 7:
                        mr8 mr8Var7 = new mr8(eVar2, 5, false);
                        mr8Var7.A0();
                        eVar2.showDialog(mr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        mr8 mr8Var8 = new mr8(eVar2, 9, false);
                        mr8Var8.A0();
                        eVar2.showDialog(mr8Var8);
                        break;
                    case 10:
                        mr8 mr8Var9 = new mr8(eVar2, 6, false);
                        mr8Var9.A0();
                        eVar2.showDialog(mr8Var9);
                        break;
                    case 11:
                        mr8 mr8Var10 = new mr8(eVar2, 7, false);
                        mr8Var10.A0();
                        eVar2.showDialog(mr8Var10);
                        break;
                    case 12:
                        mr8 mr8Var11 = new mr8(eVar2, 10, false);
                        mr8Var11.A0();
                        eVar2.showDialog(mr8Var11);
                        break;
                    case 13:
                        mr8 mr8Var12 = new mr8(eVar2, 12, false);
                        mr8Var12.A0();
                        eVar2.showDialog(mr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new zc6());
                        break;
                    case 15:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.b0(3);
                        zc6Var2.a0(1);
                        break;
                    case 18:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.b0(3);
                        zc6Var3.a0(2);
                        break;
                    case 19:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        zc6Var5.b0(28700);
                        zc6Var5.a0(16388);
                        break;
                    case 22:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(28700);
                        zc6Var6.a0(8200);
                        break;
                    case 23:
                        zc6 zc6Var7 = new zc6();
                        eVar2.presentFragment(zc6Var7);
                        zc6Var7.b0(28700);
                        zc6Var7.a0(4112);
                        break;
                    case 24:
                        zc6 zc6Var8 = new zc6();
                        eVar2.presentFragment(zc6Var8);
                        zc6Var8.a0(360928);
                        break;
                    case 25:
                        zc6 zc6Var9 = new zc6();
                        eVar2.presentFragment(zc6Var9);
                        zc6Var9.b0(360928);
                        zc6Var9.a0(32);
                        break;
                    case 26:
                        zc6 zc6Var10 = new zc6();
                        eVar2.presentFragment(zc6Var10);
                        zc6Var10.b0(360928);
                        zc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        zc6 zc6Var11 = new zc6();
                        eVar2.presentFragment(zc6Var11);
                        zc6Var11.b0(360928);
                        zc6Var11.a0(128);
                        break;
                    default:
                        zc6 zc6Var12 = new zc6();
                        eVar2.presentFragment(zc6Var12);
                        zc6Var12.b0(360928);
                        zc6Var12.a0(256);
                        break;
                }
            }
        });
        wy8Var33.h = "tg://settings/notifications/pinned-messages";
        final byte b11 = 20;
        wy8 wy8Var34 = new wy8(10, ag6.L0(2131745783), "resetNotificationsRow", ag6.L0(2131747596), R.drawable.msg_notifications, new Runnable() { // from class: ry8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b11;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        mr8 mr8Var = new mr8(eVar2, 11, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                    case 1:
                        mr8 mr8Var2 = new mr8(eVar2, 1, false);
                        mr8Var2.A0();
                        eVar2.showDialog(mr8Var2);
                        break;
                    case 2:
                        mr8 mr8Var3 = new mr8(eVar2, 2, false);
                        mr8Var3.A0();
                        eVar2.showDialog(mr8Var3);
                        break;
                    case 3:
                        mr8 mr8Var4 = new mr8(eVar2, 8, false);
                        mr8Var4.A0();
                        eVar2.showDialog(mr8Var4);
                        break;
                    case 4:
                        mr8 mr8Var5 = new mr8(eVar2, 3, false);
                        mr8Var5.A0();
                        eVar2.showDialog(mr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        mr8 mr8Var6 = new mr8(eVar2, 4, false);
                        mr8Var6.A0();
                        eVar2.showDialog(mr8Var6);
                        break;
                    case 7:
                        mr8 mr8Var7 = new mr8(eVar2, 5, false);
                        mr8Var7.A0();
                        eVar2.showDialog(mr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        mr8 mr8Var8 = new mr8(eVar2, 9, false);
                        mr8Var8.A0();
                        eVar2.showDialog(mr8Var8);
                        break;
                    case 10:
                        mr8 mr8Var9 = new mr8(eVar2, 6, false);
                        mr8Var9.A0();
                        eVar2.showDialog(mr8Var9);
                        break;
                    case 11:
                        mr8 mr8Var10 = new mr8(eVar2, 7, false);
                        mr8Var10.A0();
                        eVar2.showDialog(mr8Var10);
                        break;
                    case 12:
                        mr8 mr8Var11 = new mr8(eVar2, 10, false);
                        mr8Var11.A0();
                        eVar2.showDialog(mr8Var11);
                        break;
                    case 13:
                        mr8 mr8Var12 = new mr8(eVar2, 12, false);
                        mr8Var12.A0();
                        eVar2.showDialog(mr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new zc6());
                        break;
                    case 15:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.b0(3);
                        zc6Var2.a0(1);
                        break;
                    case 18:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.b0(3);
                        zc6Var3.a0(2);
                        break;
                    case 19:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        zc6Var5.b0(28700);
                        zc6Var5.a0(16388);
                        break;
                    case 22:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(28700);
                        zc6Var6.a0(8200);
                        break;
                    case 23:
                        zc6 zc6Var7 = new zc6();
                        eVar2.presentFragment(zc6Var7);
                        zc6Var7.b0(28700);
                        zc6Var7.a0(4112);
                        break;
                    case 24:
                        zc6 zc6Var8 = new zc6();
                        eVar2.presentFragment(zc6Var8);
                        zc6Var8.a0(360928);
                        break;
                    case 25:
                        zc6 zc6Var9 = new zc6();
                        eVar2.presentFragment(zc6Var9);
                        zc6Var9.b0(360928);
                        zc6Var9.a0(32);
                        break;
                    case 26:
                        zc6 zc6Var10 = new zc6();
                        eVar2.presentFragment(zc6Var10);
                        zc6Var10.b0(360928);
                        zc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        zc6 zc6Var11 = new zc6();
                        eVar2.presentFragment(zc6Var11);
                        zc6Var11.b0(360928);
                        zc6Var11.a0(128);
                        break;
                    default:
                        zc6 zc6Var12 = new zc6();
                        eVar2.presentFragment(zc6Var12);
                        zc6Var12.b0(360928);
                        zc6Var12.a0(256);
                        break;
                }
            }
        });
        wy8Var34.h = "tg://settings/notifications/reset";
        final byte b12 = 2;
        wy8 wy8Var35 = new wy8(11, ag6.L0(2131747550), "notificationsServiceRow", ag6.L0(2131747596), R.drawable.msg_notifications, new Runnable() { // from class: sy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b12;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.b0(360928);
                        zc6Var.a0(32768);
                        break;
                    case 1:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.a0(1024);
                        break;
                    case 4:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(2048);
                        break;
                    case 5:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        while (true) {
                            ArrayList arrayList = zc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((tc6) arrayList.get(i)).f) {
                                zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(3);
                        zc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        mu8 mu8Var = new mu8();
                        mu8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(mu8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        final byte b13 = 13;
        wy8 wy8Var36 = new wy8(12, ag6.L0(2131747549), "notificationsServiceConnectionRow", ag6.L0(2131747596), R.drawable.msg_notifications, new Runnable() { // from class: sy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b13;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.b0(360928);
                        zc6Var.a0(32768);
                        break;
                    case 1:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.a0(1024);
                        break;
                    case 4:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(2048);
                        break;
                    case 5:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        while (true) {
                            ArrayList arrayList = zc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((tc6) arrayList.get(i)).f) {
                                zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(3);
                        zc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        mu8 mu8Var = new mu8();
                        mu8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(mu8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        final byte b14 = 14;
        wy8 wy8Var37 = new wy8(13, ag6.L0(2131745947), "repeatRow", ag6.L0(2131747596), R.drawable.msg_notifications, new Runnable() { // from class: sy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b14;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.b0(360928);
                        zc6Var.a0(32768);
                        break;
                    case 1:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.a0(1024);
                        break;
                    case 4:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(2048);
                        break;
                    case 5:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        while (true) {
                            ArrayList arrayList = zc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((tc6) arrayList.get(i)).f) {
                                zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(3);
                        zc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        mu8 mu8Var = new mu8();
                        mu8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(mu8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        final byte b15 = 15;
        wy8 wy8Var38 = new wy8(100, ag6.L0(2131746447), R.drawable.msg_secret, new Runnable() { // from class: sy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b15;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.b0(360928);
                        zc6Var.a0(32768);
                        break;
                    case 1:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.a0(1024);
                        break;
                    case 4:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(2048);
                        break;
                    case 5:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        while (true) {
                            ArrayList arrayList = zc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((tc6) arrayList.get(i)).f) {
                                zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(3);
                        zc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        mu8 mu8Var = new mu8();
                        mu8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(mu8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        wy8Var38.h = "tg://settings/privacy";
        final byte b16 = 16;
        wy8 wy8Var39 = new wy8(rt7.t1, ag6.L0(2131743534), ag6.L0(2131746447), R.drawable.msg2_secret, new Runnable() { // from class: sy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b16;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.b0(360928);
                        zc6Var.a0(32768);
                        break;
                    case 1:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.a0(1024);
                        break;
                    case 4:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(2048);
                        break;
                    case 5:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        while (true) {
                            ArrayList arrayList = zc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((tc6) arrayList.get(i)).f) {
                                zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(3);
                        zc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        mu8 mu8Var = new mu8();
                        mu8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(mu8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        wy8Var39.h = "tg://settings/privacy/2sv";
        final byte b17 = 0;
        wy8 wy8Var40 = new wy8(rt7.H1, ag6.L0(2131753835), ag6.L0(2131746447), R.drawable.msg2_secret, new Runnable() { // from class: ty8
            @Override // java.lang.Runnable
            public final void run() {
                byte b18 = b17;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b18) {
                    case 0:
                        if (nic.h(i).q0 >= 0) {
                            eVar2.presentFragment(new u70());
                            break;
                        }
                        break;
                    default:
                        if (!nic.h(i).p()) {
                            c41 b0 = c41.b0(eVar2);
                            b0.getClass();
                            b31 b31Var = new b31(b0.X(), null);
                            byte b19 = 0;
                            b31Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = ag6.M0(2131746431, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new z31(b0, b19), indexOf, lastIndexOf - 1, 33);
                            }
                            b31Var.b.setText(spannableStringBuilder);
                            b31Var.b.setSingleLine(false);
                            b31Var.b.setMaxLines(2);
                            b0.b(b31Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        wy8Var40.h = "tg://settings/privacy/auto-delete";
        final byte b18 = 17;
        wy8 wy8Var41 = new wy8(rt7.s1, ag6.L0(2131747331), ag6.L0(2131746447), R.drawable.msg2_secret, new Runnable() { // from class: sy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b18;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.b0(360928);
                        zc6Var.a0(32768);
                        break;
                    case 1:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.a0(1024);
                        break;
                    case 4:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(2048);
                        break;
                    case 5:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        while (true) {
                            ArrayList arrayList = zc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((tc6) arrayList.get(i)).f) {
                                zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(3);
                        zc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        mu8 mu8Var = new mu8();
                        mu8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(mu8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        wy8Var41.h = "tg://settings/privacy/passcode";
        wy8 wy8Var42 = null;
        if (tla.h1) {
            wy8Var = wy8Var39;
            final byte b19 = 20;
            wy8Var2 = new wy8(rt7.I1, ag6.L0(2131751159), "emailLoginRow", ag6.L0(2131746447), R.drawable.msg2_secret, new Runnable() { // from class: sy8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b52 = b19;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b52) {
                        case 0:
                            zc6 zc6Var = new zc6();
                            eVar2.presentFragment(zc6Var);
                            zc6Var.b0(360928);
                            zc6Var.a0(32768);
                            break;
                        case 1:
                            zc6 zc6Var2 = new zc6();
                            eVar2.presentFragment(zc6Var2);
                            zc6Var2.a0(512);
                            break;
                        case 2:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 3:
                            zc6 zc6Var3 = new zc6();
                            eVar2.presentFragment(zc6Var3);
                            zc6Var3.a0(1024);
                            break;
                        case 4:
                            zc6 zc6Var4 = new zc6();
                            eVar2.presentFragment(zc6Var4);
                            zc6Var4.a0(2048);
                            break;
                        case 5:
                            zc6 zc6Var5 = new zc6();
                            eVar2.presentFragment(zc6Var5);
                            while (true) {
                                ArrayList arrayList = zc6Var5.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((tc6) arrayList.get(i)).f) {
                                    zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        case 6:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 7:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 8:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 9:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 10:
                            eVar2.showDialog(rj.R(eVar2, null));
                            break;
                        case 11:
                            l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                            break;
                        case 12:
                            l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                            break;
                        case 13:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 14:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 15:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 16:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            break;
                        case 18:
                            zc6 zc6Var6 = new zc6();
                            eVar2.presentFragment(zc6Var6);
                            zc6Var6.b0(3);
                            zc6Var6.a0(2);
                            break;
                        case 19:
                            eVar2.presentFragment(new v8(3));
                            break;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 21:
                            mu8 mu8Var = new mu8();
                            mu8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(mu8Var);
                            break;
                        case 22:
                            eVar2.presentFragment(new SessionsActivity(0));
                            break;
                        case 23:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            break;
                        case 24:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            break;
                        case 25:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            break;
                        case 26:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            break;
                        case 27:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            break;
                        case 28:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            break;
                        default:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                    }
                }
            });
            wy8Var2.h = "tg://settings/privacy/login-email";
        } else {
            wy8Var = wy8Var39;
            wy8Var2 = null;
        }
        final byte b20 = 21;
        wy8 wy8Var43 = new wy8(101, ag6.L0(2131753666), ag6.L0(2131746447), R.drawable.msg_secret, new Runnable() { // from class: sy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b20;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.b0(360928);
                        zc6Var.a0(32768);
                        break;
                    case 1:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.a0(1024);
                        break;
                    case 4:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(2048);
                        break;
                    case 5:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        while (true) {
                            ArrayList arrayList = zc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((tc6) arrayList.get(i)).f) {
                                zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(3);
                        zc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        mu8 mu8Var = new mu8();
                        mu8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(mu8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        wy8Var43.h = "tg://settings/privacy/blocked";
        final byte b21 = 22;
        wy8 wy8Var44 = new wy8(rt7.u1, ag6.L0(2131745223), R.drawable.msg2_secret, new Runnable() { // from class: sy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b21;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.b0(360928);
                        zc6Var.a0(32768);
                        break;
                    case 1:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.a0(1024);
                        break;
                    case 4:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(2048);
                        break;
                    case 5:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        while (true) {
                            ArrayList arrayList = zc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((tc6) arrayList.get(i)).f) {
                                zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(3);
                        zc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        mu8 mu8Var = new mu8();
                        mu8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(mu8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        wy8Var44.h = "tg://settings/devices";
        final byte b22 = 23;
        wy8 wy8Var45 = new wy8(rt7.p1, ag6.L0(2131746466), ag6.L0(2131746447), R.drawable.msg_secret, new Runnable() { // from class: sy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b22;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.b0(360928);
                        zc6Var.a0(32768);
                        break;
                    case 1:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.a0(1024);
                        break;
                    case 4:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(2048);
                        break;
                    case 5:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        while (true) {
                            ArrayList arrayList = zc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((tc6) arrayList.get(i)).f) {
                                zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(3);
                        zc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        mu8 mu8Var = new mu8();
                        mu8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(mu8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        wy8Var45.h = "tg://settings/privacy/phone-number/";
        final byte b23 = 24;
        wy8 wy8Var46 = new wy8(rt7.m1, ag6.L0(2131746491), ag6.L0(2131746447), R.drawable.msg_secret, new Runnable() { // from class: sy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b23;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.b0(360928);
                        zc6Var.a0(32768);
                        break;
                    case 1:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.a0(1024);
                        break;
                    case 4:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(2048);
                        break;
                    case 5:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        while (true) {
                            ArrayList arrayList = zc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((tc6) arrayList.get(i)).f) {
                                zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(3);
                        zc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        mu8 mu8Var = new mu8();
                        mu8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(mu8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        wy8Var46.h = "tg://settings/privacy/last-seen";
        final byte b24 = 25;
        wy8 wy8Var47 = new wy8(rt7.n1, ag6.L0(2131746453), ag6.L0(2131746447), R.drawable.msg_secret, new Runnable() { // from class: sy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b24;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.b0(360928);
                        zc6Var.a0(32768);
                        break;
                    case 1:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.a0(1024);
                        break;
                    case 4:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(2048);
                        break;
                    case 5:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        while (true) {
                            ArrayList arrayList = zc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((tc6) arrayList.get(i)).f) {
                                zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(3);
                        zc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        mu8 mu8Var = new mu8();
                        mu8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(mu8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        wy8Var47.h = "tg://settings/privacy/profile-photos";
        final byte b25 = 26;
        wy8 wy8Var48 = new wy8(rt7.o1, ag6.L0(2131746513), ag6.L0(2131746447), R.drawable.msg_secret, new Runnable() { // from class: sy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b25;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.b0(360928);
                        zc6Var.a0(32768);
                        break;
                    case 1:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.a0(1024);
                        break;
                    case 4:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(2048);
                        break;
                    case 5:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        while (true) {
                            ArrayList arrayList = zc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((tc6) arrayList.get(i)).f) {
                                zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(3);
                        zc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        mu8 mu8Var = new mu8();
                        mu8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(mu8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        wy8Var48.h = "tg://settings/privacy/forwards";
        final byte b26 = 27;
        wy8 wy8Var49 = new wy8(rt7.G1, ag6.L0(2131746476), ag6.L0(2131746447), R.drawable.msg_secret, new Runnable() { // from class: sy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b26;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.b0(360928);
                        zc6Var.a0(32768);
                        break;
                    case 1:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.a0(1024);
                        break;
                    case 4:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(2048);
                        break;
                    case 5:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        while (true) {
                            ArrayList arrayList = zc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((tc6) arrayList.get(i)).f) {
                                zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(3);
                        zc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        mu8 mu8Var = new mu8();
                        mu8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(mu8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        wy8Var49.h = "tg://settings/privacy/calls/p2p";
        final byte b27 = 28;
        wy8 wy8Var50 = new wy8(rt7.q1, ag6.L0(2131752569), ag6.L0(2131746447), R.drawable.msg_secret, new Runnable() { // from class: sy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b52 = b27;
                int i = 0;
                e eVar2 = eVar;
                switch (b52) {
                    case 0:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.b0(360928);
                        zc6Var.a0(32768);
                        break;
                    case 1:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.a0(1024);
                        break;
                    case 4:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(2048);
                        break;
                    case 5:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        while (true) {
                            ArrayList arrayList = zc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((tc6) arrayList.get(i)).f) {
                                zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(3);
                        zc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        mu8 mu8Var = new mu8();
                        mu8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(mu8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        wy8Var50.h = "tg://settings/privacy/calls";
        final byte b28 = 0;
        wy8 wy8Var51 = new wy8(rt7.r1, ag6.L0(2131746493), ag6.L0(2131746447), R.drawable.msg_secret, new Runnable() { // from class: uy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b28;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new za3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (nic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new dm6(i));
                }
            }
        });
        wy8Var51.h = "tg://settings/privacy/invites";
        final byte b29 = 1;
        wy8 wy8Var52 = new wy8(123, ag6.L0(2131746434), ag6.L0(2131746447), R.drawable.msg_secret, new Runnable() { // from class: ty8
            @Override // java.lang.Runnable
            public final void run() {
                byte b182 = b29;
                e eVar2 = eVar;
                int i = currentAccount;
                switch (b182) {
                    case 0:
                        if (nic.h(i).q0 >= 0) {
                            eVar2.presentFragment(new u70());
                            break;
                        }
                        break;
                    default:
                        if (!nic.h(i).p()) {
                            c41 b0 = c41.b0(eVar2);
                            b0.getClass();
                            b31 b31Var = new b31(b0.X(), null);
                            byte b192 = 0;
                            b31Var.h(R.raw.voip_muted, new String[0]);
                            String M0 = ag6.M0(2131746431, null);
                            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
                            int indexOf = M0.indexOf(42);
                            int lastIndexOf = M0.lastIndexOf(42);
                            if (indexOf >= 0) {
                                spannableStringBuilder.replace(indexOf, lastIndexOf + 1, (CharSequence) M0.substring(indexOf + 1, lastIndexOf));
                                spannableStringBuilder.setSpan(new z31(b0, b192), indexOf, lastIndexOf - 1, 33);
                            }
                            b31Var.b.setText(spannableStringBuilder);
                            b31Var.b.setSingleLine(false);
                            b31Var.b.setMaxLines(2);
                            b0.b(b31Var, 2750).j();
                            break;
                        } else {
                            eVar2.presentFragment(new PrivacyControlActivity(8, true));
                            break;
                        }
                }
            }
        });
        wy8Var52.h = "tg://settings/privacy/voice";
        if (kh7.s1(currentAccount).n4.W0.f()) {
            wy8Var3 = wy8Var52;
            final byte b30 = 2;
            wy8Var4 = new wy8(rt7.F1, ag6.L0(2131754156), "newChatsRow", ag6.L0(2131746447), R.drawable.msg2_secret, new Runnable() { // from class: uy8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b62 = b30;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b62) {
                        case 0:
                            eVar2.presentFragment(new PrivacyControlActivity(1, true));
                            return;
                        case 1:
                            break;
                        case 2:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 3:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 4:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 5:
                            eVar2.presentFragment(new SessionsActivity(1));
                            return;
                        case 6:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 7:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 8:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 9:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 10:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 11:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            return;
                        case 12:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            return;
                        case 13:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 14:
                            eVar2.presentFragment(new SessionsActivity(0));
                            return;
                        case 15:
                            SessionsActivity sessionsActivity = new SessionsActivity(0);
                            sessionsActivity.W = true;
                            eVar2.presentFragment(sessionsActivity);
                            return;
                        case 16:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 17:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 18:
                            eVar2.presentFragment(new y71());
                            return;
                        case 19:
                            eVar2.presentFragment(new y71());
                            return;
                        case 20:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            return;
                        case 21:
                            eVar2.presentFragment(new y71());
                            return;
                        case 22:
                            eVar2.presentFragment(new y71());
                            return;
                        case 23:
                            eVar2.presentFragment(new za3());
                            return;
                        case 24:
                            eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                            return;
                        case 25:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                        case 26:
                            eVar2.presentFragment(new DataAutoDownloadActivity(0));
                            return;
                        case 27:
                            eVar2.presentFragment(new DataAutoDownloadActivity(1));
                            return;
                        case 28:
                            eVar2.presentFragment(new DataAutoDownloadActivity(2));
                            return;
                        default:
                            eVar2.presentFragment(new DataSettingsActivity());
                            return;
                    }
                    while (true) {
                        if (i >= 4) {
                            i = -1;
                        } else if (nic.h(i).o()) {
                            i++;
                        }
                    }
                    if (i >= 0) {
                        eVar2.presentFragment(new dm6(i));
                    }
                }
            });
            wy8Var4.h = "tg://settings/privacy/archive-and-mute";
        } else {
            wy8Var3 = wy8Var52;
            wy8Var4 = null;
        }
        final byte b31 = 3;
        wy8 wy8Var53 = new wy8(rt7.w1, ag6.L0(2131751553), "deleteAccountRow", ag6.L0(2131746447), R.drawable.msg2_secret, new Runnable() { // from class: uy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b31;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new za3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (nic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new dm6(i));
                }
            }
        });
        wy8Var53.h = "tg://settings/privacy/self-destruct";
        final byte b32 = 4;
        wy8 wy8Var54 = new wy8(rt7.x1, ag6.L0(2131746473), "paymentsClearRow", ag6.L0(2131746447), R.drawable.msg2_secret, new Runnable() { // from class: uy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b32;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new za3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (nic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new dm6(i));
                }
            }
        });
        wy8Var54.h = "tg://settings/privacy/data-settings/clear-payment-info";
        final byte b33 = 5;
        wy8 wy8Var55 = new wy8(rt7.y1, ag6.L0(2131742410), ag6.L0(2131746447), R.drawable.msg2_secret, new Runnable() { // from class: uy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b33;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new za3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (nic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new dm6(i));
                }
            }
        });
        wy8Var55.h = "tg://settings/privacy/active-websites";
        final byte b34 = 6;
        wy8 wy8Var56 = new wy8(rt7.z1, ag6.L0(2131743890), "contactsDeleteRow", ag6.L0(2131746447), R.drawable.msg2_secret, new Runnable() { // from class: uy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b34;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new za3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (nic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new dm6(i));
                }
            }
        });
        wy8Var56.h = "tg://settings/privacy/data-settings/delete-synced";
        final byte b35 = 7;
        wy8 wy8Var57 = new wy8(rt7.A1, ag6.L0(2131743892), "contactsSyncRow", ag6.L0(2131746447), R.drawable.msg2_secret, new Runnable() { // from class: uy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b35;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new za3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (nic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new dm6(i));
                }
            }
        });
        wy8Var57.h = "tg://settings/privacy/data-settings/sync-contacts";
        final byte b36 = 8;
        wy8 wy8Var58 = new wy8(rt7.B1, ag6.L0(2131744006), "contactsSuggestRow", ag6.L0(2131746447), R.drawable.msg2_secret, new Runnable() { // from class: uy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b36;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new za3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (nic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new dm6(i));
                }
            }
        });
        wy8Var58.h = "tg://settings/privacy/data-settings/suggest-contacts";
        final byte b37 = 10;
        wy8 wy8Var59 = new wy8(rt7.C1, ag6.L0(2131748432), "secretMapRow", ag6.L0(2131746447), R.drawable.msg2_secret, new Runnable() { // from class: uy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b37;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new za3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (nic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new dm6(i));
                }
            }
        });
        wy8Var59.h = "tg://settings/privacy/data-settings/map-provider";
        final byte b38 = 11;
        wy8 wy8Var60 = new wy8(rt7.D1, ag6.L0(2131745356), "secretWebpageRow", ag6.L0(2131746447), R.drawable.msg2_secret, new Runnable() { // from class: uy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b38;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new za3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (nic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new dm6(i));
                }
            }
        });
        wy8Var60.h = "tg://settings/privacy/data-settings/link-previews";
        final byte b39 = 13;
        wy8 wy8Var61 = new wy8(rt7.E1, ag6.L0(2131751412), R.drawable.msg2_devices, new Runnable() { // from class: uy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b39;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new za3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (nic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new dm6(i));
                }
            }
        });
        wy8Var61.h = "tg://settings/devices";
        final byte b40 = 14;
        wy8 wy8Var62 = new wy8(rt7.F1, ag6.L0(2131743802), "terminateAllSessionsRow", ag6.L0(2131751412), R.drawable.msg2_devices, new Runnable() { // from class: uy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b40;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new za3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (nic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new dm6(i));
                }
            }
        });
        wy8Var62.h = "tg://settings/devices/terminate-sessions";
        final byte b41 = 15;
        wy8 wy8Var63 = new wy8(rt7.G1, ag6.L0(2131748660), ag6.L0(2131751412), R.drawable.msg2_devices, new Runnable() { // from class: uy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b41;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new za3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (nic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new dm6(i));
                }
            }
        });
        wy8Var63.h = "tg://settings/devices/link-desktop";
        final byte b42 = 16;
        wy8 wy8Var64 = new wy8(rt7.d3, ag6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: uy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b42;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new za3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (nic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new dm6(i));
                }
            }
        });
        wy8Var64.h = "tg://settings/privacy/data-settings";
        final byte b43 = 17;
        wy8 wy8Var65 = new wy8(rt7.e3, ag6.L0(2131751633), "usageSectionRow", ag6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: uy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b43;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new za3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (nic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new dm6(i));
                }
            }
        });
        final byte b44 = 18;
        wy8 wy8Var66 = new wy8(rt7.f3, ag6.L0(2131744414), ag6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: uy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b44;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new za3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (nic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new dm6(i));
                }
            }
        });
        wy8Var66.h = "tg://settings/data/storage";
        final byte b45 = 19;
        wy8 wy8Var67 = new wy8(203, ag6.L0(2131748806), "keepMediaRow", ag6.L0(2131751634), ag6.L0(2131744414), R.drawable.msg2_data, new Runnable() { // from class: uy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b45;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new za3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (nic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new dm6(i));
                }
            }
        });
        final byte b46 = 21;
        wy8 wy8Var68 = new wy8(rt7.h3, ag6.L0(2131752032), "cacheRow", ag6.L0(2131751634), ag6.L0(2131744414), R.drawable.msg2_data, new Runnable() { // from class: uy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b46;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new za3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (nic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new dm6(i));
                }
            }
        });
        final byte b47 = 22;
        wy8 wy8Var69 = new wy8(rt7.i3, ag6.L0(2131748517), "databaseRow", ag6.L0(2131751634), ag6.L0(2131744414), R.drawable.msg2_data, new Runnable() { // from class: uy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b47;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new za3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (nic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new dm6(i));
                }
            }
        });
        final byte b48 = 23;
        wy8 wy8Var70 = new wy8(rt7.j3, ag6.L0(2131748041), ag6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: uy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b48;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new za3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (nic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new dm6(i));
                }
            }
        });
        wy8Var70.h = "tg://settings/data/usage";
        final byte b49 = 25;
        wy8 wy8Var71 = new wy8(rt7.k3, ag6.L0(2131753752), "mediaDownloadSectionRow", ag6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: uy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b49;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new za3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (nic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new dm6(i));
                }
            }
        });
        final byte b50 = 26;
        wy8 wy8Var72 = new wy8(rt7.l3, ag6.L0(2131742383), ag6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: uy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b50;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new za3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (nic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new dm6(i));
                }
            }
        });
        final byte b51 = 27;
        wy8 wy8Var73 = new wy8(rt7.m3, ag6.L0(2131742385), ag6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: uy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b51;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new za3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (nic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new dm6(i));
                }
            }
        });
        final byte b52 = 28;
        wy8 wy8Var74 = new wy8(rt7.n3, ag6.L0(2131742384), ag6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: uy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b52;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new za3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (nic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new dm6(i));
                }
            }
        });
        final byte b53 = 29;
        wy8 wy8Var75 = new wy8(rt7.o3, ag6.L0(2131745782), "resetDownloadRow", ag6.L0(2131751634), R.drawable.msg2_data, new Runnable() { // from class: uy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b62 = b53;
                int i = 0;
                e eVar2 = eVar;
                switch (b62) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new za3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (nic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new dm6(i));
                }
            }
        });
        wy8Var75.h = "tg://settings/data/auto-download/reset";
        wy8 wy8Var76 = new wy8(rt7.r3, ag6.L0(2131744032), "streamSectionRow", ag6.L0(2131751634), R.drawable.msg2_data, new vy8(eVar, (byte) 0));
        wy8 wy8Var77 = new wy8(rt7.s3, ag6.L0(2131751101), "enableStreamRow", ag6.L0(2131751634), R.drawable.msg2_data, new ax1(eVar, (byte) 6));
        wy8 wy8Var78 = new wy8(rt7.t3, ag6.L0(2131752569), "callsSectionRow", ag6.L0(2131751634), R.drawable.msg2_data, new ax1(eVar, (byte) 7));
        wy8 wy8Var79 = new wy8(rt7.u3, ag6.L0(2131742822), "useLessDataForCallsRow", ag6.L0(2131751634), R.drawable.msg2_data, new ax1(eVar, (byte) 8));
        wy8Var79.h = "tg://settings/data/use-less-data";
        wy8 wy8Var80 = new wy8(rt7.v3, ag6.L0(2131742851), "quickRepliesRow", ag6.L0(2131751634), R.drawable.msg2_data, new ax1(eVar, (byte) 9));
        wy8 wy8Var81 = new wy8(rt7.w3, ag6.L0(2131746275), ag6.L0(2131751634), R.drawable.msg2_data, new ax1(eVar, (byte) 11));
        wy8Var81.h = "tg://settings/data/proxy";
        wy8 wy8Var82 = new wy8(rt7.v1, ag6.L0(2131746517), "clearDraftsRow", ag6.L0(2131751634), R.drawable.msg2_data, new ax1(eVar, (byte) 12));
        wy8Var82.h = "tg://settings/privacy/data-settings/delete-cloud-drafts";
        wy8 wy8Var83 = new wy8(rt7.y3, ag6.L0(2131745601), "saveToGallerySectionRow", ag6.L0(2131751634), R.drawable.msg2_data, new ax1(eVar, (byte) 13));
        wy8 wy8Var84 = new wy8(rt7.z3, ag6.L0(2131745591), "saveToGalleryPeerRow", ag6.L0(2131751634), ag6.L0(2131745601), R.drawable.msg2_data, new ax1(eVar, (byte) 14));
        wy8Var84.h = "tg://settings/data/save-to-photos/chats";
        wy8 wy8Var85 = new wy8(rt7.A3, ag6.L0(2131745598), "saveToGalleryGroupsRow", ag6.L0(2131751634), ag6.L0(2131745601), R.drawable.msg2_data, new ax1(eVar, (byte) 15));
        wy8Var85.h = "tg://settings/data/save-to-photos/groups";
        wy8 wy8Var86 = new wy8(rt7.B3, ag6.L0(2131745600), "saveToGalleryChannelsRow", ag6.L0(2131751634), ag6.L0(2131745601), R.drawable.msg2_data, new ax1(eVar, (byte) 17));
        wy8Var86.h = "tg://settings/data/save-to-photos/channels";
        wy8 wy8Var87 = new wy8(rt7.W4, ag6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 18));
        wy8Var87.h = "tg://settings/appearance/themes";
        wy8 wy8Var88 = new wy8(rt7.X4, ag6.L0(2131743785), "textSizeHeaderRow", ag6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 19));
        wy8Var88.h = "tg://settings/appearance/text-size";
        wy8 wy8Var89 = new wy8(rt7.Y4, ag6.L0(2131752523), ag6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 20));
        wy8Var89.h = "tg://settings/appearance/wallpapers";
        wy8 wy8Var90 = new wy8(rt7.Z4, ag6.L0(2131745210), null, ag6.L0(2131752167), ag6.L0(2131752201), R.drawable.msg2_discussion, new ax1(eVar, (byte) 21));
        wy8 wy8Var91 = new wy8(rt7.a5, ag6.L0(2131745779), "resetRow", ag6.L0(2131752167), ag6.L0(2131752201), R.drawable.msg2_discussion, new ax1(eVar, (byte) 23));
        wy8 wy8Var92 = new wy8(rt7.c5, ag6.L0(2131751968), "themeHeaderRow", ag6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 24));
        wy8 wy8Var93 = new wy8(rt7.p5, ag6.L0(2131752851), null, ag6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 25));
        wy8 wy8Var94 = new wy8(rt7.q5, ag6.L0(2131751669), "createNewThemeRow", ag6.L0(2131752167), ag6.L0(2131752851), R.drawable.msg2_discussion, new ax1(eVar, (byte) 26));
        wy8Var94.h = "tg://settings/appearance/themes/create";
        wy8 wy8Var95 = new wy8(rt7.r5, ag6.L0(2131752813), "bubbleRadiusHeaderRow", ag6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 28));
        wy8Var95.h = "tg://settings/appearance/message-corners";
        wy8 wy8Var96 = new wy8(rt7.s5, ag6.L0(2131752182), "chatListHeaderRow", ag6.L0(2131752167), R.drawable.msg2_discussion, new ax1(eVar, (byte) 29));
        final byte b54 = 0;
        wy8 wy8Var97 = new wy8(rt7.t5, ag6.L0(2131752179), "swipeGestureHeaderRow", ag6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: py8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b54;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        io9.n(0, eVar2);
                        break;
                    case 2:
                        io9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        bwa bwaVar = new bwa();
                        bwaVar.s = (byte) 6;
                        bwaVar.g0();
                        eVar2.presentFragment(bwaVar);
                        break;
                    case 18:
                        bwa bwaVar2 = new bwa();
                        bwaVar2.s = (byte) 2;
                        bwaVar2.g0();
                        eVar2.presentFragment(bwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        bwa bwaVar3 = new bwa();
                        bwaVar3.s = (byte) 1;
                        bwaVar3.g0();
                        eVar2.presentFragment(bwaVar3);
                        break;
                    case 21:
                        bwa bwaVar4 = new bwa();
                        bwaVar4.s = (byte) 4;
                        bwaVar4.g0();
                        eVar2.presentFragment(bwaVar4);
                        break;
                    case 22:
                        bwa bwaVar5 = new bwa();
                        bwaVar5.s = (byte) 3;
                        bwaVar5.g0();
                        eVar2.presentFragment(bwaVar5);
                        break;
                    case 23:
                        bwa bwaVar6 = new bwa();
                        bwaVar6.s = (byte) 10;
                        bwaVar6.g0();
                        eVar2.presentFragment(bwaVar6);
                        break;
                    case 24:
                        bwa bwaVar7 = new bwa();
                        bwaVar7.s = (byte) 11;
                        bwaVar7.g0();
                        eVar2.presentFragment(bwaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        mr8 mr8Var = new mr8(eVar2, 0, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                }
            }
        });
        final byte b55 = 1;
        wy8 wy8Var98 = new wy8(rt7.u5, ag6.L0(2131754225), "appIconHeaderRow", ag6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: py8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b55;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        io9.n(0, eVar2);
                        break;
                    case 2:
                        io9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        bwa bwaVar = new bwa();
                        bwaVar.s = (byte) 6;
                        bwaVar.g0();
                        eVar2.presentFragment(bwaVar);
                        break;
                    case 18:
                        bwa bwaVar2 = new bwa();
                        bwaVar2.s = (byte) 2;
                        bwaVar2.g0();
                        eVar2.presentFragment(bwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        bwa bwaVar3 = new bwa();
                        bwaVar3.s = (byte) 1;
                        bwaVar3.g0();
                        eVar2.presentFragment(bwaVar3);
                        break;
                    case 21:
                        bwa bwaVar4 = new bwa();
                        bwaVar4.s = (byte) 4;
                        bwaVar4.g0();
                        eVar2.presentFragment(bwaVar4);
                        break;
                    case 22:
                        bwa bwaVar5 = new bwa();
                        bwaVar5.s = (byte) 3;
                        bwaVar5.g0();
                        eVar2.presentFragment(bwaVar5);
                        break;
                    case 23:
                        bwa bwaVar6 = new bwa();
                        bwaVar6.s = (byte) 10;
                        bwaVar6.g0();
                        eVar2.presentFragment(bwaVar6);
                        break;
                    case 24:
                        bwa bwaVar7 = new bwa();
                        bwaVar7.s = (byte) 11;
                        bwaVar7.g0();
                        eVar2.presentFragment(bwaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        mr8 mr8Var = new mr8(eVar2, 0, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                }
            }
        });
        wy8Var98.h = "tg://settings/appearance/app-icon";
        final byte b56 = 2;
        wy8 wy8Var99 = new wy8(rt7.b5, ag6.L0(2131753769), ag6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: py8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b56;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        io9.n(0, eVar2);
                        break;
                    case 2:
                        io9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        bwa bwaVar = new bwa();
                        bwaVar.s = (byte) 6;
                        bwaVar.g0();
                        eVar2.presentFragment(bwaVar);
                        break;
                    case 18:
                        bwa bwaVar2 = new bwa();
                        bwaVar2.s = (byte) 2;
                        bwaVar2.g0();
                        eVar2.presentFragment(bwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        bwa bwaVar3 = new bwa();
                        bwaVar3.s = (byte) 1;
                        bwaVar3.g0();
                        eVar2.presentFragment(bwaVar3);
                        break;
                    case 21:
                        bwa bwaVar4 = new bwa();
                        bwaVar4.s = (byte) 4;
                        bwaVar4.g0();
                        eVar2.presentFragment(bwaVar4);
                        break;
                    case 22:
                        bwa bwaVar5 = new bwa();
                        bwaVar5.s = (byte) 3;
                        bwaVar5.g0();
                        eVar2.presentFragment(bwaVar5);
                        break;
                    case 23:
                        bwa bwaVar6 = new bwa();
                        bwaVar6.s = (byte) 10;
                        bwaVar6.g0();
                        eVar2.presentFragment(bwaVar6);
                        break;
                    case 24:
                        bwa bwaVar7 = new bwa();
                        bwaVar7.s = (byte) 11;
                        bwaVar7.g0();
                        eVar2.presentFragment(bwaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        mr8 mr8Var = new mr8(eVar2, 0, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                }
            }
        });
        final byte b57 = 3;
        wy8 wy8Var100 = new wy8(rt7.y5, ag6.L0(2131747927), "nextMediaTapRow", ag6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: py8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b57;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        io9.n(0, eVar2);
                        break;
                    case 2:
                        io9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        bwa bwaVar = new bwa();
                        bwaVar.s = (byte) 6;
                        bwaVar.g0();
                        eVar2.presentFragment(bwaVar);
                        break;
                    case 18:
                        bwa bwaVar2 = new bwa();
                        bwaVar2.s = (byte) 2;
                        bwaVar2.g0();
                        eVar2.presentFragment(bwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        bwa bwaVar3 = new bwa();
                        bwaVar3.s = (byte) 1;
                        bwaVar3.g0();
                        eVar2.presentFragment(bwaVar3);
                        break;
                    case 21:
                        bwa bwaVar4 = new bwa();
                        bwaVar4.s = (byte) 4;
                        bwaVar4.g0();
                        eVar2.presentFragment(bwaVar4);
                        break;
                    case 22:
                        bwa bwaVar5 = new bwa();
                        bwaVar5.s = (byte) 3;
                        bwaVar5.g0();
                        eVar2.presentFragment(bwaVar5);
                        break;
                    case 23:
                        bwa bwaVar6 = new bwa();
                        bwaVar6.s = (byte) 10;
                        bwaVar6.g0();
                        eVar2.presentFragment(bwaVar6);
                        break;
                    case 24:
                        bwa bwaVar7 = new bwa();
                        bwaVar7.s = (byte) 11;
                        bwaVar7.g0();
                        eVar2.presentFragment(bwaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        mr8 mr8Var = new mr8(eVar2, 0, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                }
            }
        });
        wy8Var100.h = "tg://settings/appearance/tap-for-next-media";
        final byte b58 = 5;
        wy8 wy8Var101 = new wy8(rt7.x5, ag6.L0(2131746101), "raiseToListenRow", ag6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: py8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b58;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        io9.n(0, eVar2);
                        break;
                    case 2:
                        io9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        bwa bwaVar = new bwa();
                        bwaVar.s = (byte) 6;
                        bwaVar.g0();
                        eVar2.presentFragment(bwaVar);
                        break;
                    case 18:
                        bwa bwaVar2 = new bwa();
                        bwaVar2.s = (byte) 2;
                        bwaVar2.g0();
                        eVar2.presentFragment(bwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        bwa bwaVar3 = new bwa();
                        bwaVar3.s = (byte) 1;
                        bwaVar3.g0();
                        eVar2.presentFragment(bwaVar3);
                        break;
                    case 21:
                        bwa bwaVar4 = new bwa();
                        bwaVar4.s = (byte) 4;
                        bwaVar4.g0();
                        eVar2.presentFragment(bwaVar4);
                        break;
                    case 22:
                        bwa bwaVar5 = new bwa();
                        bwaVar5.s = (byte) 3;
                        bwaVar5.g0();
                        eVar2.presentFragment(bwaVar5);
                        break;
                    case 23:
                        bwa bwaVar6 = new bwa();
                        bwaVar6.s = (byte) 10;
                        bwaVar6.g0();
                        eVar2.presentFragment(bwaVar6);
                        break;
                    case 24:
                        bwa bwaVar7 = new bwa();
                        bwaVar7.s = (byte) 11;
                        bwaVar7.g0();
                        eVar2.presentFragment(bwaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        mr8 mr8Var = new mr8(eVar2, 0, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                }
            }
        });
        wy8Var101.h = "tg://settings/data/raise-to-listen";
        final byte b59 = 6;
        wy8 wy8Var102 = new wy8(rt7.g5, ag6.L0(2131746099), "raiseToSpeakRow", ag6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: py8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b59;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        io9.n(0, eVar2);
                        break;
                    case 2:
                        io9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        bwa bwaVar = new bwa();
                        bwaVar.s = (byte) 6;
                        bwaVar.g0();
                        eVar2.presentFragment(bwaVar);
                        break;
                    case 18:
                        bwa bwaVar2 = new bwa();
                        bwaVar2.s = (byte) 2;
                        bwaVar2.g0();
                        eVar2.presentFragment(bwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        bwa bwaVar3 = new bwa();
                        bwaVar3.s = (byte) 1;
                        bwaVar3.g0();
                        eVar2.presentFragment(bwaVar3);
                        break;
                    case 21:
                        bwa bwaVar4 = new bwa();
                        bwaVar4.s = (byte) 4;
                        bwaVar4.g0();
                        eVar2.presentFragment(bwaVar4);
                        break;
                    case 22:
                        bwa bwaVar5 = new bwa();
                        bwaVar5.s = (byte) 3;
                        bwaVar5.g0();
                        eVar2.presentFragment(bwaVar5);
                        break;
                    case 23:
                        bwa bwaVar6 = new bwa();
                        bwaVar6.s = (byte) 10;
                        bwaVar6.g0();
                        eVar2.presentFragment(bwaVar6);
                        break;
                    case 24:
                        bwa bwaVar7 = new bwa();
                        bwaVar7.s = (byte) 11;
                        bwaVar7.g0();
                        eVar2.presentFragment(bwaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        mr8 mr8Var = new mr8(eVar2, 0, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                }
            }
        });
        wy8Var102.h = "tg://settings/data/raise-to-speak";
        final byte b60 = 7;
        wy8 wy8Var103 = new wy8(rt7.w5, ag6.L0(2131747106), "pauseOnMediaRow", ag6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: py8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b60;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        io9.n(0, eVar2);
                        break;
                    case 2:
                        io9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        bwa bwaVar = new bwa();
                        bwaVar.s = (byte) 6;
                        bwaVar.g0();
                        eVar2.presentFragment(bwaVar);
                        break;
                    case 18:
                        bwa bwaVar2 = new bwa();
                        bwaVar2.s = (byte) 2;
                        bwaVar2.g0();
                        eVar2.presentFragment(bwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        bwa bwaVar3 = new bwa();
                        bwaVar3.s = (byte) 1;
                        bwaVar3.g0();
                        eVar2.presentFragment(bwaVar3);
                        break;
                    case 21:
                        bwa bwaVar4 = new bwa();
                        bwaVar4.s = (byte) 4;
                        bwaVar4.g0();
                        eVar2.presentFragment(bwaVar4);
                        break;
                    case 22:
                        bwa bwaVar5 = new bwa();
                        bwaVar5.s = (byte) 3;
                        bwaVar5.g0();
                        eVar2.presentFragment(bwaVar5);
                        break;
                    case 23:
                        bwa bwaVar6 = new bwa();
                        bwaVar6.s = (byte) 10;
                        bwaVar6.g0();
                        eVar2.presentFragment(bwaVar6);
                        break;
                    case 24:
                        bwa bwaVar7 = new bwa();
                        bwaVar7.s = (byte) 11;
                        bwaVar7.g0();
                        eVar2.presentFragment(bwaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        mr8 mr8Var = new mr8(eVar2, 0, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                }
            }
        });
        wy8Var103.h = "tg://settings/data/pause-music";
        final byte b61 = 9;
        wy8 wy8Var104 = new wy8(rt7.v5, ag6.L0(2131748182), "bluetoothScoRow", ag6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: py8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b61;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        io9.n(0, eVar2);
                        break;
                    case 2:
                        io9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        bwa bwaVar = new bwa();
                        bwaVar.s = (byte) 6;
                        bwaVar.g0();
                        eVar2.presentFragment(bwaVar);
                        break;
                    case 18:
                        bwa bwaVar2 = new bwa();
                        bwaVar2.s = (byte) 2;
                        bwaVar2.g0();
                        eVar2.presentFragment(bwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        bwa bwaVar3 = new bwa();
                        bwaVar3.s = (byte) 1;
                        bwaVar3.g0();
                        eVar2.presentFragment(bwaVar3);
                        break;
                    case 21:
                        bwa bwaVar4 = new bwa();
                        bwaVar4.s = (byte) 4;
                        bwaVar4.g0();
                        eVar2.presentFragment(bwaVar4);
                        break;
                    case 22:
                        bwa bwaVar5 = new bwa();
                        bwaVar5.s = (byte) 3;
                        bwaVar5.g0();
                        eVar2.presentFragment(bwaVar5);
                        break;
                    case 23:
                        bwa bwaVar6 = new bwa();
                        bwaVar6.s = (byte) 10;
                        bwaVar6.g0();
                        eVar2.presentFragment(bwaVar6);
                        break;
                    case 24:
                        bwa bwaVar7 = new bwa();
                        bwaVar7.s = (byte) 11;
                        bwaVar7.g0();
                        eVar2.presentFragment(bwaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        mr8 mr8Var = new mr8(eVar2, 0, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                }
            }
        });
        final byte b62 = 10;
        wy8 wy8Var105 = new wy8(rt7.e5, ag6.L0(2131751395), "directShareRow", ag6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: py8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b62;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        io9.n(0, eVar2);
                        break;
                    case 2:
                        io9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        bwa bwaVar = new bwa();
                        bwaVar.s = (byte) 6;
                        bwaVar.g0();
                        eVar2.presentFragment(bwaVar);
                        break;
                    case 18:
                        bwa bwaVar2 = new bwa();
                        bwaVar2.s = (byte) 2;
                        bwaVar2.g0();
                        eVar2.presentFragment(bwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        bwa bwaVar3 = new bwa();
                        bwaVar3.s = (byte) 1;
                        bwaVar3.g0();
                        eVar2.presentFragment(bwaVar3);
                        break;
                    case 21:
                        bwa bwaVar4 = new bwa();
                        bwaVar4.s = (byte) 4;
                        bwaVar4.g0();
                        eVar2.presentFragment(bwaVar4);
                        break;
                    case 22:
                        bwa bwaVar5 = new bwa();
                        bwaVar5.s = (byte) 3;
                        bwaVar5.g0();
                        eVar2.presentFragment(bwaVar5);
                        break;
                    case 23:
                        bwa bwaVar6 = new bwa();
                        bwaVar6.s = (byte) 10;
                        bwaVar6.g0();
                        eVar2.presentFragment(bwaVar6);
                        break;
                    case 24:
                        bwa bwaVar7 = new bwa();
                        bwaVar7.s = (byte) 11;
                        bwaVar7.g0();
                        eVar2.presentFragment(bwaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        mr8 mr8Var = new mr8(eVar2, 0, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                }
            }
        });
        final byte b63 = 11;
        wy8 wy8Var106 = new wy8(rt7.h5, ag6.L0(2131745304), "sendByEnterRow", ag6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: py8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b63;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        io9.n(0, eVar2);
                        break;
                    case 2:
                        io9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        bwa bwaVar = new bwa();
                        bwaVar.s = (byte) 6;
                        bwaVar.g0();
                        eVar2.presentFragment(bwaVar);
                        break;
                    case 18:
                        bwa bwaVar2 = new bwa();
                        bwaVar2.s = (byte) 2;
                        bwaVar2.g0();
                        eVar2.presentFragment(bwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        bwa bwaVar3 = new bwa();
                        bwaVar3.s = (byte) 1;
                        bwaVar3.g0();
                        eVar2.presentFragment(bwaVar3);
                        break;
                    case 21:
                        bwa bwaVar4 = new bwa();
                        bwaVar4.s = (byte) 4;
                        bwaVar4.g0();
                        eVar2.presentFragment(bwaVar4);
                        break;
                    case 22:
                        bwa bwaVar5 = new bwa();
                        bwaVar5.s = (byte) 3;
                        bwaVar5.g0();
                        eVar2.presentFragment(bwaVar5);
                        break;
                    case 23:
                        bwa bwaVar6 = new bwa();
                        bwaVar6.s = (byte) 10;
                        bwaVar6.g0();
                        eVar2.presentFragment(bwaVar6);
                        break;
                    case 24:
                        bwa bwaVar7 = new bwa();
                        bwaVar7.s = (byte) 11;
                        bwaVar7.g0();
                        eVar2.presentFragment(bwaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        mr8 mr8Var = new mr8(eVar2, 0, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                }
            }
        });
        final byte b64 = 12;
        wy8 wy8Var107 = new wy8(rt7.o5, ag6.L0(2131751324), "distanceRow", ag6.L0(2131752167), R.drawable.msg2_discussion, new Runnable() { // from class: py8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b64;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        io9.n(0, eVar2);
                        break;
                    case 2:
                        io9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        bwa bwaVar = new bwa();
                        bwaVar.s = (byte) 6;
                        bwaVar.g0();
                        eVar2.presentFragment(bwaVar);
                        break;
                    case 18:
                        bwa bwaVar2 = new bwa();
                        bwaVar2.s = (byte) 2;
                        bwaVar2.g0();
                        eVar2.presentFragment(bwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        bwa bwaVar3 = new bwa();
                        bwaVar3.s = (byte) 1;
                        bwaVar3.g0();
                        eVar2.presentFragment(bwaVar3);
                        break;
                    case 21:
                        bwa bwaVar4 = new bwa();
                        bwaVar4.s = (byte) 4;
                        bwaVar4.g0();
                        eVar2.presentFragment(bwaVar4);
                        break;
                    case 22:
                        bwa bwaVar5 = new bwa();
                        bwaVar5.s = (byte) 3;
                        bwaVar5.g0();
                        eVar2.presentFragment(bwaVar5);
                        break;
                    case 23:
                        bwa bwaVar6 = new bwa();
                        bwaVar6.s = (byte) 10;
                        bwaVar6.g0();
                        eVar2.presentFragment(bwaVar6);
                        break;
                    case 24:
                        bwa bwaVar7 = new bwa();
                        bwaVar7.s = (byte) 11;
                        bwaVar7.g0();
                        eVar2.presentFragment(bwaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        mr8 mr8Var = new mr8(eVar2, 0, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                }
            }
        });
        final byte b65 = 13;
        wy8 wy8Var108 = new wy8(1000, ag6.L0(2131744902), ag6.L0(2131752167), R.drawable.msg2_speech, new Runnable() { // from class: py8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b65;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        io9.n(0, eVar2);
                        break;
                    case 2:
                        io9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        bwa bwaVar = new bwa();
                        bwaVar.s = (byte) 6;
                        bwaVar.g0();
                        eVar2.presentFragment(bwaVar);
                        break;
                    case 18:
                        bwa bwaVar2 = new bwa();
                        bwaVar2.s = (byte) 2;
                        bwaVar2.g0();
                        eVar2.presentFragment(bwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        bwa bwaVar3 = new bwa();
                        bwaVar3.s = (byte) 1;
                        bwaVar3.g0();
                        eVar2.presentFragment(bwaVar3);
                        break;
                    case 21:
                        bwa bwaVar4 = new bwa();
                        bwaVar4.s = (byte) 4;
                        bwaVar4.g0();
                        eVar2.presentFragment(bwaVar4);
                        break;
                    case 22:
                        bwa bwaVar5 = new bwa();
                        bwaVar5.s = (byte) 3;
                        bwaVar5.g0();
                        eVar2.presentFragment(bwaVar5);
                        break;
                    case 23:
                        bwa bwaVar6 = new bwa();
                        bwaVar6.s = (byte) 10;
                        bwaVar6.g0();
                        eVar2.presentFragment(bwaVar6);
                        break;
                    case 24:
                        bwa bwaVar7 = new bwa();
                        bwaVar7.s = (byte) 11;
                        bwaVar7.g0();
                        eVar2.presentFragment(bwaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        mr8 mr8Var = new mr8(eVar2, 0, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                }
            }
        });
        final byte b66 = 14;
        wy8 wy8Var109 = new wy8(1001, ag6.L0(2131744899), null, ag6.L0(2131752167), ag6.L0(2131744902), R.drawable.msg2_speech, new Runnable() { // from class: py8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b66;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        io9.n(0, eVar2);
                        break;
                    case 2:
                        io9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        bwa bwaVar = new bwa();
                        bwaVar.s = (byte) 6;
                        bwaVar.g0();
                        eVar2.presentFragment(bwaVar);
                        break;
                    case 18:
                        bwa bwaVar2 = new bwa();
                        bwaVar2.s = (byte) 2;
                        bwaVar2.g0();
                        eVar2.presentFragment(bwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        bwa bwaVar3 = new bwa();
                        bwaVar3.s = (byte) 1;
                        bwaVar3.g0();
                        eVar2.presentFragment(bwaVar3);
                        break;
                    case 21:
                        bwa bwaVar4 = new bwa();
                        bwaVar4.s = (byte) 4;
                        bwaVar4.g0();
                        eVar2.presentFragment(bwaVar4);
                        break;
                    case 22:
                        bwa bwaVar5 = new bwa();
                        bwaVar5.s = (byte) 3;
                        bwaVar5.g0();
                        eVar2.presentFragment(bwaVar5);
                        break;
                    case 23:
                        bwa bwaVar6 = new bwa();
                        bwaVar6.s = (byte) 10;
                        bwaVar6.g0();
                        eVar2.presentFragment(bwaVar6);
                        break;
                    case 24:
                        bwa bwaVar7 = new bwa();
                        bwaVar7.s = (byte) 11;
                        bwaVar7.g0();
                        eVar2.presentFragment(bwaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        mr8 mr8Var = new mr8(eVar2, 0, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                }
            }
        });
        final byte b67 = 15;
        wy8 wy8Var110 = new wy8(1002, ag6.L0(2131744933), null, ag6.L0(2131752167), ag6.L0(2131744902), R.drawable.msg2_speech, new Runnable() { // from class: py8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b67;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        io9.n(0, eVar2);
                        break;
                    case 2:
                        io9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        bwa bwaVar = new bwa();
                        bwaVar.s = (byte) 6;
                        bwaVar.g0();
                        eVar2.presentFragment(bwaVar);
                        break;
                    case 18:
                        bwa bwaVar2 = new bwa();
                        bwaVar2.s = (byte) 2;
                        bwaVar2.g0();
                        eVar2.presentFragment(bwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        bwa bwaVar3 = new bwa();
                        bwaVar3.s = (byte) 1;
                        bwaVar3.g0();
                        eVar2.presentFragment(bwaVar3);
                        break;
                    case 21:
                        bwa bwaVar4 = new bwa();
                        bwaVar4.s = (byte) 4;
                        bwaVar4.g0();
                        eVar2.presentFragment(bwaVar4);
                        break;
                    case 22:
                        bwa bwaVar5 = new bwa();
                        bwaVar5.s = (byte) 3;
                        bwaVar5.g0();
                        eVar2.presentFragment(bwaVar5);
                        break;
                    case 23:
                        bwa bwaVar6 = new bwa();
                        bwaVar6.s = (byte) 10;
                        bwaVar6.g0();
                        eVar2.presentFragment(bwaVar6);
                        break;
                    case 24:
                        bwa bwaVar7 = new bwa();
                        bwaVar7.s = (byte) 11;
                        bwaVar7.g0();
                        eVar2.presentFragment(bwaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        mr8 mr8Var = new mr8(eVar2, 0, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                }
            }
        });
        final byte b68 = 17;
        wy8 wy8Var111 = new wy8(1003, ag6.L0(2131744907), null, ag6.L0(2131752167), ag6.L0(2131744902), R.drawable.msg2_speech, new Runnable() { // from class: py8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b68;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        io9.n(0, eVar2);
                        break;
                    case 2:
                        io9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        bwa bwaVar = new bwa();
                        bwaVar.s = (byte) 6;
                        bwaVar.g0();
                        eVar2.presentFragment(bwaVar);
                        break;
                    case 18:
                        bwa bwaVar2 = new bwa();
                        bwaVar2.s = (byte) 2;
                        bwaVar2.g0();
                        eVar2.presentFragment(bwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        bwa bwaVar3 = new bwa();
                        bwaVar3.s = (byte) 1;
                        bwaVar3.g0();
                        eVar2.presentFragment(bwaVar3);
                        break;
                    case 21:
                        bwa bwaVar4 = new bwa();
                        bwaVar4.s = (byte) 4;
                        bwaVar4.g0();
                        eVar2.presentFragment(bwaVar4);
                        break;
                    case 22:
                        bwa bwaVar5 = new bwa();
                        bwaVar5.s = (byte) 3;
                        bwaVar5.g0();
                        eVar2.presentFragment(bwaVar5);
                        break;
                    case 23:
                        bwa bwaVar6 = new bwa();
                        bwaVar6.s = (byte) 10;
                        bwaVar6.g0();
                        eVar2.presentFragment(bwaVar6);
                        break;
                    case 24:
                        bwa bwaVar7 = new bwa();
                        bwaVar7.s = (byte) 11;
                        bwaVar7.g0();
                        eVar2.presentFragment(bwaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        mr8 mr8Var = new mr8(eVar2, 0, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                }
            }
        });
        final byte b69 = 18;
        wy8 wy8Var112 = new wy8(1004, ag6.L0(2131744915), null, ag6.L0(2131752167), ag6.L0(2131744902), R.drawable.msg2_speech, new Runnable() { // from class: py8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b69;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        io9.n(0, eVar2);
                        break;
                    case 2:
                        io9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        bwa bwaVar = new bwa();
                        bwaVar.s = (byte) 6;
                        bwaVar.g0();
                        eVar2.presentFragment(bwaVar);
                        break;
                    case 18:
                        bwa bwaVar2 = new bwa();
                        bwaVar2.s = (byte) 2;
                        bwaVar2.g0();
                        eVar2.presentFragment(bwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        bwa bwaVar3 = new bwa();
                        bwaVar3.s = (byte) 1;
                        bwaVar3.g0();
                        eVar2.presentFragment(bwaVar3);
                        break;
                    case 21:
                        bwa bwaVar4 = new bwa();
                        bwaVar4.s = (byte) 4;
                        bwaVar4.g0();
                        eVar2.presentFragment(bwaVar4);
                        break;
                    case 22:
                        bwa bwaVar5 = new bwa();
                        bwaVar5.s = (byte) 3;
                        bwaVar5.g0();
                        eVar2.presentFragment(bwaVar5);
                        break;
                    case 23:
                        bwa bwaVar6 = new bwa();
                        bwaVar6.s = (byte) 10;
                        bwaVar6.g0();
                        eVar2.presentFragment(bwaVar6);
                        break;
                    case 24:
                        bwa bwaVar7 = new bwa();
                        bwaVar7.s = (byte) 11;
                        bwaVar7.g0();
                        eVar2.presentFragment(bwaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        mr8 mr8Var = new mr8(eVar2, 0, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                }
            }
        });
        final byte b70 = 20;
        wy8 wy8Var113 = new wy8(1005, ag6.L0(2131744934), null, ag6.L0(2131752167), ag6.L0(2131744902), R.drawable.msg2_speech, new Runnable() { // from class: py8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b70;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        io9.n(0, eVar2);
                        break;
                    case 2:
                        io9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        bwa bwaVar = new bwa();
                        bwaVar.s = (byte) 6;
                        bwaVar.g0();
                        eVar2.presentFragment(bwaVar);
                        break;
                    case 18:
                        bwa bwaVar2 = new bwa();
                        bwaVar2.s = (byte) 2;
                        bwaVar2.g0();
                        eVar2.presentFragment(bwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        bwa bwaVar3 = new bwa();
                        bwaVar3.s = (byte) 1;
                        bwaVar3.g0();
                        eVar2.presentFragment(bwaVar3);
                        break;
                    case 21:
                        bwa bwaVar4 = new bwa();
                        bwaVar4.s = (byte) 4;
                        bwaVar4.g0();
                        eVar2.presentFragment(bwaVar4);
                        break;
                    case 22:
                        bwa bwaVar5 = new bwa();
                        bwaVar5.s = (byte) 3;
                        bwaVar5.g0();
                        eVar2.presentFragment(bwaVar5);
                        break;
                    case 23:
                        bwa bwaVar6 = new bwa();
                        bwaVar6.s = (byte) 10;
                        bwaVar6.g0();
                        eVar2.presentFragment(bwaVar6);
                        break;
                    case 24:
                        bwa bwaVar7 = new bwa();
                        bwaVar7.s = (byte) 11;
                        bwaVar7.g0();
                        eVar2.presentFragment(bwaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        mr8 mr8Var = new mr8(eVar2, 0, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                }
            }
        });
        final byte b71 = 21;
        wy8 wy8Var114 = new wy8(1006, ag6.L0(2131744932), null, ag6.L0(2131752167), ag6.L0(2131744902), R.drawable.msg2_speech, new Runnable() { // from class: py8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b71;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        io9.n(0, eVar2);
                        break;
                    case 2:
                        io9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        bwa bwaVar = new bwa();
                        bwaVar.s = (byte) 6;
                        bwaVar.g0();
                        eVar2.presentFragment(bwaVar);
                        break;
                    case 18:
                        bwa bwaVar2 = new bwa();
                        bwaVar2.s = (byte) 2;
                        bwaVar2.g0();
                        eVar2.presentFragment(bwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        bwa bwaVar3 = new bwa();
                        bwaVar3.s = (byte) 1;
                        bwaVar3.g0();
                        eVar2.presentFragment(bwaVar3);
                        break;
                    case 21:
                        bwa bwaVar4 = new bwa();
                        bwaVar4.s = (byte) 4;
                        bwaVar4.g0();
                        eVar2.presentFragment(bwaVar4);
                        break;
                    case 22:
                        bwa bwaVar5 = new bwa();
                        bwaVar5.s = (byte) 3;
                        bwaVar5.g0();
                        eVar2.presentFragment(bwaVar5);
                        break;
                    case 23:
                        bwa bwaVar6 = new bwa();
                        bwaVar6.s = (byte) 10;
                        bwaVar6.g0();
                        eVar2.presentFragment(bwaVar6);
                        break;
                    case 24:
                        bwa bwaVar7 = new bwa();
                        bwaVar7.s = (byte) 11;
                        bwaVar7.g0();
                        eVar2.presentFragment(bwaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        mr8 mr8Var = new mr8(eVar2, 0, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                }
            }
        });
        final byte b72 = 22;
        wy8 wy8Var115 = new wy8(1007, ag6.L0(2131744876), null, ag6.L0(2131752167), ag6.L0(2131744902), R.drawable.msg2_speech, new Runnable() { // from class: py8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b72;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        io9.n(0, eVar2);
                        break;
                    case 2:
                        io9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        bwa bwaVar = new bwa();
                        bwaVar.s = (byte) 6;
                        bwaVar.g0();
                        eVar2.presentFragment(bwaVar);
                        break;
                    case 18:
                        bwa bwaVar2 = new bwa();
                        bwaVar2.s = (byte) 2;
                        bwaVar2.g0();
                        eVar2.presentFragment(bwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        bwa bwaVar3 = new bwa();
                        bwaVar3.s = (byte) 1;
                        bwaVar3.g0();
                        eVar2.presentFragment(bwaVar3);
                        break;
                    case 21:
                        bwa bwaVar4 = new bwa();
                        bwaVar4.s = (byte) 4;
                        bwaVar4.g0();
                        eVar2.presentFragment(bwaVar4);
                        break;
                    case 22:
                        bwa bwaVar5 = new bwa();
                        bwaVar5.s = (byte) 3;
                        bwaVar5.g0();
                        eVar2.presentFragment(bwaVar5);
                        break;
                    case 23:
                        bwa bwaVar6 = new bwa();
                        bwaVar6.s = (byte) 10;
                        bwaVar6.g0();
                        eVar2.presentFragment(bwaVar6);
                        break;
                    case 24:
                        bwa bwaVar7 = new bwa();
                        bwaVar7.s = (byte) 11;
                        bwaVar7.g0();
                        eVar2.presentFragment(bwaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        mr8 mr8Var = new mr8(eVar2, 0, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                }
            }
        });
        final byte b73 = 23;
        wy8 wy8Var116 = new wy8(1008, ag6.L0(2131744874), null, ag6.L0(2131752167), ag6.L0(2131744902), R.drawable.msg2_speech, new Runnable() { // from class: py8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b73;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        io9.n(0, eVar2);
                        break;
                    case 2:
                        io9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        bwa bwaVar = new bwa();
                        bwaVar.s = (byte) 6;
                        bwaVar.g0();
                        eVar2.presentFragment(bwaVar);
                        break;
                    case 18:
                        bwa bwaVar2 = new bwa();
                        bwaVar2.s = (byte) 2;
                        bwaVar2.g0();
                        eVar2.presentFragment(bwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        bwa bwaVar3 = new bwa();
                        bwaVar3.s = (byte) 1;
                        bwaVar3.g0();
                        eVar2.presentFragment(bwaVar3);
                        break;
                    case 21:
                        bwa bwaVar4 = new bwa();
                        bwaVar4.s = (byte) 4;
                        bwaVar4.g0();
                        eVar2.presentFragment(bwaVar4);
                        break;
                    case 22:
                        bwa bwaVar5 = new bwa();
                        bwaVar5.s = (byte) 3;
                        bwaVar5.g0();
                        eVar2.presentFragment(bwaVar5);
                        break;
                    case 23:
                        bwa bwaVar6 = new bwa();
                        bwaVar6.s = (byte) 10;
                        bwaVar6.g0();
                        eVar2.presentFragment(bwaVar6);
                        break;
                    case 24:
                        bwa bwaVar7 = new bwa();
                        bwaVar7.s = (byte) 11;
                        bwaVar7.g0();
                        eVar2.presentFragment(bwaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        mr8 mr8Var = new mr8(eVar2, 0, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                }
            }
        });
        final byte b74 = 24;
        wy8 wy8Var117 = new wy8(1009, ag6.L0(2131744878), null, ag6.L0(2131752167), ag6.L0(2131744902), R.drawable.msg2_speech, new Runnable() { // from class: py8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b74;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        io9.n(0, eVar2);
                        break;
                    case 2:
                        io9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        bwa bwaVar = new bwa();
                        bwaVar.s = (byte) 6;
                        bwaVar.g0();
                        eVar2.presentFragment(bwaVar);
                        break;
                    case 18:
                        bwa bwaVar2 = new bwa();
                        bwaVar2.s = (byte) 2;
                        bwaVar2.g0();
                        eVar2.presentFragment(bwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        bwa bwaVar3 = new bwa();
                        bwaVar3.s = (byte) 1;
                        bwaVar3.g0();
                        eVar2.presentFragment(bwaVar3);
                        break;
                    case 21:
                        bwa bwaVar4 = new bwa();
                        bwaVar4.s = (byte) 4;
                        bwaVar4.g0();
                        eVar2.presentFragment(bwaVar4);
                        break;
                    case 22:
                        bwa bwaVar5 = new bwa();
                        bwaVar5.s = (byte) 3;
                        bwaVar5.g0();
                        eVar2.presentFragment(bwaVar5);
                        break;
                    case 23:
                        bwa bwaVar6 = new bwa();
                        bwaVar6.s = (byte) 10;
                        bwaVar6.g0();
                        eVar2.presentFragment(bwaVar6);
                        break;
                    case 24:
                        bwa bwaVar7 = new bwa();
                        bwaVar7.s = (byte) 11;
                        bwaVar7.g0();
                        eVar2.presentFragment(bwaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        mr8 mr8Var = new mr8(eVar2, 0, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                }
            }
        });
        final byte b75 = 25;
        wy8 wy8Var118 = new wy8(600, ag6.L0(2131744455), R.drawable.msg2_sticker, new Runnable() { // from class: py8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b75;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        io9.n(0, eVar2);
                        break;
                    case 2:
                        io9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        bwa bwaVar = new bwa();
                        bwaVar.s = (byte) 6;
                        bwaVar.g0();
                        eVar2.presentFragment(bwaVar);
                        break;
                    case 18:
                        bwa bwaVar2 = new bwa();
                        bwaVar2.s = (byte) 2;
                        bwaVar2.g0();
                        eVar2.presentFragment(bwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        bwa bwaVar3 = new bwa();
                        bwaVar3.s = (byte) 1;
                        bwaVar3.g0();
                        eVar2.presentFragment(bwaVar3);
                        break;
                    case 21:
                        bwa bwaVar4 = new bwa();
                        bwaVar4.s = (byte) 4;
                        bwaVar4.g0();
                        eVar2.presentFragment(bwaVar4);
                        break;
                    case 22:
                        bwa bwaVar5 = new bwa();
                        bwaVar5.s = (byte) 3;
                        bwaVar5.g0();
                        eVar2.presentFragment(bwaVar5);
                        break;
                    case 23:
                        bwa bwaVar6 = new bwa();
                        bwaVar6.s = (byte) 10;
                        bwaVar6.g0();
                        eVar2.presentFragment(bwaVar6);
                        break;
                    case 24:
                        bwa bwaVar7 = new bwa();
                        bwaVar7.s = (byte) 11;
                        bwaVar7.g0();
                        eVar2.presentFragment(bwaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        mr8 mr8Var = new mr8(eVar2, 0, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                }
            }
        });
        wy8Var118.h = "tg://settings/appearance/stickers-and-emoji";
        final byte b76 = 26;
        wy8 wy8Var119 = new wy8(601, ag6.L0(2131743996), "suggestRow", ag6.L0(2131744455), R.drawable.msg2_sticker, new Runnable() { // from class: py8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b76;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        io9.n(0, eVar2);
                        break;
                    case 2:
                        io9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        bwa bwaVar = new bwa();
                        bwaVar.s = (byte) 6;
                        bwaVar.g0();
                        eVar2.presentFragment(bwaVar);
                        break;
                    case 18:
                        bwa bwaVar2 = new bwa();
                        bwaVar2.s = (byte) 2;
                        bwaVar2.g0();
                        eVar2.presentFragment(bwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        bwa bwaVar3 = new bwa();
                        bwaVar3.s = (byte) 1;
                        bwaVar3.g0();
                        eVar2.presentFragment(bwaVar3);
                        break;
                    case 21:
                        bwa bwaVar4 = new bwa();
                        bwaVar4.s = (byte) 4;
                        bwaVar4.g0();
                        eVar2.presentFragment(bwaVar4);
                        break;
                    case 22:
                        bwa bwaVar5 = new bwa();
                        bwaVar5.s = (byte) 3;
                        bwaVar5.g0();
                        eVar2.presentFragment(bwaVar5);
                        break;
                    case 23:
                        bwa bwaVar6 = new bwa();
                        bwaVar6.s = (byte) 10;
                        bwaVar6.g0();
                        eVar2.presentFragment(bwaVar6);
                        break;
                    case 24:
                        bwa bwaVar7 = new bwa();
                        bwaVar7.s = (byte) 11;
                        bwaVar7.g0();
                        eVar2.presentFragment(bwaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        mr8 mr8Var = new mr8(eVar2, 0, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                }
            }
        });
        final byte b77 = 27;
        wy8 wy8Var120 = new wy8(602, ag6.L0(2131750790), "featuredStickersHeaderRow", ag6.L0(2131744455), R.drawable.msg2_sticker, new Runnable() { // from class: py8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b77;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        io9.n(0, eVar2);
                        break;
                    case 2:
                        io9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        bwa bwaVar = new bwa();
                        bwaVar.s = (byte) 6;
                        bwaVar.g0();
                        eVar2.presentFragment(bwaVar);
                        break;
                    case 18:
                        bwa bwaVar2 = new bwa();
                        bwaVar2.s = (byte) 2;
                        bwaVar2.g0();
                        eVar2.presentFragment(bwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        bwa bwaVar3 = new bwa();
                        bwaVar3.s = (byte) 1;
                        bwaVar3.g0();
                        eVar2.presentFragment(bwaVar3);
                        break;
                    case 21:
                        bwa bwaVar4 = new bwa();
                        bwaVar4.s = (byte) 4;
                        bwaVar4.g0();
                        eVar2.presentFragment(bwaVar4);
                        break;
                    case 22:
                        bwa bwaVar5 = new bwa();
                        bwaVar5.s = (byte) 3;
                        bwaVar5.g0();
                        eVar2.presentFragment(bwaVar5);
                        break;
                    case 23:
                        bwa bwaVar6 = new bwa();
                        bwaVar6.s = (byte) 10;
                        bwaVar6.g0();
                        eVar2.presentFragment(bwaVar6);
                        break;
                    case 24:
                        bwa bwaVar7 = new bwa();
                        bwaVar7.s = (byte) 11;
                        bwaVar7.g0();
                        eVar2.presentFragment(bwaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        mr8 mr8Var = new mr8(eVar2, 0, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                }
            }
        });
        final byte b78 = 5;
        wy8 wy8Var121 = new wy8(603, ag6.L0(2131748422), null, ag6.L0(2131744455), R.drawable.msg2_sticker, new Runnable() { // from class: ry8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b78;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        mr8 mr8Var = new mr8(eVar2, 11, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                    case 1:
                        mr8 mr8Var2 = new mr8(eVar2, 1, false);
                        mr8Var2.A0();
                        eVar2.showDialog(mr8Var2);
                        break;
                    case 2:
                        mr8 mr8Var3 = new mr8(eVar2, 2, false);
                        mr8Var3.A0();
                        eVar2.showDialog(mr8Var3);
                        break;
                    case 3:
                        mr8 mr8Var4 = new mr8(eVar2, 8, false);
                        mr8Var4.A0();
                        eVar2.showDialog(mr8Var4);
                        break;
                    case 4:
                        mr8 mr8Var5 = new mr8(eVar2, 3, false);
                        mr8Var5.A0();
                        eVar2.showDialog(mr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        mr8 mr8Var6 = new mr8(eVar2, 4, false);
                        mr8Var6.A0();
                        eVar2.showDialog(mr8Var6);
                        break;
                    case 7:
                        mr8 mr8Var7 = new mr8(eVar2, 5, false);
                        mr8Var7.A0();
                        eVar2.showDialog(mr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        mr8 mr8Var8 = new mr8(eVar2, 9, false);
                        mr8Var8.A0();
                        eVar2.showDialog(mr8Var8);
                        break;
                    case 10:
                        mr8 mr8Var9 = new mr8(eVar2, 6, false);
                        mr8Var9.A0();
                        eVar2.showDialog(mr8Var9);
                        break;
                    case 11:
                        mr8 mr8Var10 = new mr8(eVar2, 7, false);
                        mr8Var10.A0();
                        eVar2.showDialog(mr8Var10);
                        break;
                    case 12:
                        mr8 mr8Var11 = new mr8(eVar2, 10, false);
                        mr8Var11.A0();
                        eVar2.showDialog(mr8Var11);
                        break;
                    case 13:
                        mr8 mr8Var12 = new mr8(eVar2, 12, false);
                        mr8Var12.A0();
                        eVar2.showDialog(mr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new zc6());
                        break;
                    case 15:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.b0(3);
                        zc6Var2.a0(1);
                        break;
                    case 18:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.b0(3);
                        zc6Var3.a0(2);
                        break;
                    case 19:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        zc6Var5.b0(28700);
                        zc6Var5.a0(16388);
                        break;
                    case 22:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(28700);
                        zc6Var6.a0(8200);
                        break;
                    case 23:
                        zc6 zc6Var7 = new zc6();
                        eVar2.presentFragment(zc6Var7);
                        zc6Var7.b0(28700);
                        zc6Var7.a0(4112);
                        break;
                    case 24:
                        zc6 zc6Var8 = new zc6();
                        eVar2.presentFragment(zc6Var8);
                        zc6Var8.a0(360928);
                        break;
                    case 25:
                        zc6 zc6Var9 = new zc6();
                        eVar2.presentFragment(zc6Var9);
                        zc6Var9.b0(360928);
                        zc6Var9.a0(32);
                        break;
                    case 26:
                        zc6 zc6Var10 = new zc6();
                        eVar2.presentFragment(zc6Var10);
                        zc6Var10.b0(360928);
                        zc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        zc6 zc6Var11 = new zc6();
                        eVar2.presentFragment(zc6Var11);
                        zc6Var11.b0(360928);
                        zc6Var11.a0(128);
                        break;
                    default:
                        zc6 zc6Var12 = new zc6();
                        eVar2.presentFragment(zc6Var12);
                        zc6Var12.b0(360928);
                        zc6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b79 = 16;
        wy8 wy8Var122 = new wy8(604, ag6.L0(2131754113), null, ag6.L0(2131744455), R.drawable.msg2_sticker, new Runnable() { // from class: ry8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b79;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        mr8 mr8Var = new mr8(eVar2, 11, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                    case 1:
                        mr8 mr8Var2 = new mr8(eVar2, 1, false);
                        mr8Var2.A0();
                        eVar2.showDialog(mr8Var2);
                        break;
                    case 2:
                        mr8 mr8Var3 = new mr8(eVar2, 2, false);
                        mr8Var3.A0();
                        eVar2.showDialog(mr8Var3);
                        break;
                    case 3:
                        mr8 mr8Var4 = new mr8(eVar2, 8, false);
                        mr8Var4.A0();
                        eVar2.showDialog(mr8Var4);
                        break;
                    case 4:
                        mr8 mr8Var5 = new mr8(eVar2, 3, false);
                        mr8Var5.A0();
                        eVar2.showDialog(mr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        mr8 mr8Var6 = new mr8(eVar2, 4, false);
                        mr8Var6.A0();
                        eVar2.showDialog(mr8Var6);
                        break;
                    case 7:
                        mr8 mr8Var7 = new mr8(eVar2, 5, false);
                        mr8Var7.A0();
                        eVar2.showDialog(mr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        mr8 mr8Var8 = new mr8(eVar2, 9, false);
                        mr8Var8.A0();
                        eVar2.showDialog(mr8Var8);
                        break;
                    case 10:
                        mr8 mr8Var9 = new mr8(eVar2, 6, false);
                        mr8Var9.A0();
                        eVar2.showDialog(mr8Var9);
                        break;
                    case 11:
                        mr8 mr8Var10 = new mr8(eVar2, 7, false);
                        mr8Var10.A0();
                        eVar2.showDialog(mr8Var10);
                        break;
                    case 12:
                        mr8 mr8Var11 = new mr8(eVar2, 10, false);
                        mr8Var11.A0();
                        eVar2.showDialog(mr8Var11);
                        break;
                    case 13:
                        mr8 mr8Var12 = new mr8(eVar2, 12, false);
                        mr8Var12.A0();
                        eVar2.showDialog(mr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new zc6());
                        break;
                    case 15:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.b0(3);
                        zc6Var2.a0(1);
                        break;
                    case 18:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.b0(3);
                        zc6Var3.a0(2);
                        break;
                    case 19:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        zc6Var5.b0(28700);
                        zc6Var5.a0(16388);
                        break;
                    case 22:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(28700);
                        zc6Var6.a0(8200);
                        break;
                    case 23:
                        zc6 zc6Var7 = new zc6();
                        eVar2.presentFragment(zc6Var7);
                        zc6Var7.b0(28700);
                        zc6Var7.a0(4112);
                        break;
                    case 24:
                        zc6 zc6Var8 = new zc6();
                        eVar2.presentFragment(zc6Var8);
                        zc6Var8.a0(360928);
                        break;
                    case 25:
                        zc6 zc6Var9 = new zc6();
                        eVar2.presentFragment(zc6Var9);
                        zc6Var9.b0(360928);
                        zc6Var9.a0(32);
                        break;
                    case 26:
                        zc6 zc6Var10 = new zc6();
                        eVar2.presentFragment(zc6Var10);
                        zc6Var10.b0(360928);
                        zc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        zc6 zc6Var11 = new zc6();
                        eVar2.presentFragment(zc6Var11);
                        zc6Var11.b0(360928);
                        zc6Var11.a0(128);
                        break;
                    default:
                        zc6 zc6Var12 = new zc6();
                        eVar2.presentFragment(zc6Var12);
                        zc6Var12.b0(360928);
                        zc6Var12.a0(256);
                        break;
                }
            }
        });
        wy8Var122.h = "tg://settings/appearance/stickers-and-emoji/archived";
        final byte b80 = 27;
        wy8 wy8Var123 = new wy8(605, ag6.L0(2131754118), null, ag6.L0(2131744455), R.drawable.msg2_sticker, new Runnable() { // from class: ry8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b80;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        mr8 mr8Var = new mr8(eVar2, 11, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                    case 1:
                        mr8 mr8Var2 = new mr8(eVar2, 1, false);
                        mr8Var2.A0();
                        eVar2.showDialog(mr8Var2);
                        break;
                    case 2:
                        mr8 mr8Var3 = new mr8(eVar2, 2, false);
                        mr8Var3.A0();
                        eVar2.showDialog(mr8Var3);
                        break;
                    case 3:
                        mr8 mr8Var4 = new mr8(eVar2, 8, false);
                        mr8Var4.A0();
                        eVar2.showDialog(mr8Var4);
                        break;
                    case 4:
                        mr8 mr8Var5 = new mr8(eVar2, 3, false);
                        mr8Var5.A0();
                        eVar2.showDialog(mr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        mr8 mr8Var6 = new mr8(eVar2, 4, false);
                        mr8Var6.A0();
                        eVar2.showDialog(mr8Var6);
                        break;
                    case 7:
                        mr8 mr8Var7 = new mr8(eVar2, 5, false);
                        mr8Var7.A0();
                        eVar2.showDialog(mr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        mr8 mr8Var8 = new mr8(eVar2, 9, false);
                        mr8Var8.A0();
                        eVar2.showDialog(mr8Var8);
                        break;
                    case 10:
                        mr8 mr8Var9 = new mr8(eVar2, 6, false);
                        mr8Var9.A0();
                        eVar2.showDialog(mr8Var9);
                        break;
                    case 11:
                        mr8 mr8Var10 = new mr8(eVar2, 7, false);
                        mr8Var10.A0();
                        eVar2.showDialog(mr8Var10);
                        break;
                    case 12:
                        mr8 mr8Var11 = new mr8(eVar2, 10, false);
                        mr8Var11.A0();
                        eVar2.showDialog(mr8Var11);
                        break;
                    case 13:
                        mr8 mr8Var12 = new mr8(eVar2, 12, false);
                        mr8Var12.A0();
                        eVar2.showDialog(mr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new zc6());
                        break;
                    case 15:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.b0(3);
                        zc6Var2.a0(1);
                        break;
                    case 18:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.b0(3);
                        zc6Var3.a0(2);
                        break;
                    case 19:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        zc6Var5.b0(28700);
                        zc6Var5.a0(16388);
                        break;
                    case 22:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(28700);
                        zc6Var6.a0(8200);
                        break;
                    case 23:
                        zc6 zc6Var7 = new zc6();
                        eVar2.presentFragment(zc6Var7);
                        zc6Var7.b0(28700);
                        zc6Var7.a0(4112);
                        break;
                    case 24:
                        zc6 zc6Var8 = new zc6();
                        eVar2.presentFragment(zc6Var8);
                        zc6Var8.a0(360928);
                        break;
                    case 25:
                        zc6 zc6Var9 = new zc6();
                        eVar2.presentFragment(zc6Var9);
                        zc6Var9.b0(360928);
                        zc6Var9.a0(32);
                        break;
                    case 26:
                        zc6 zc6Var10 = new zc6();
                        eVar2.presentFragment(zc6Var10);
                        zc6Var10.b0(360928);
                        zc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        zc6 zc6Var11 = new zc6();
                        eVar2.presentFragment(zc6Var11);
                        zc6Var11.b0(360928);
                        zc6Var11.a0(128);
                        break;
                    default:
                        zc6 zc6Var12 = new zc6();
                        eVar2.presentFragment(zc6Var12);
                        zc6Var12.b0(360928);
                        zc6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b81 = 8;
        wy8 wy8Var124 = new wy8(606, ag6.L0(2131748777), "largeEmojiRow", ag6.L0(2131744455), R.drawable.msg2_sticker, new Runnable() { // from class: sy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b81;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.b0(360928);
                        zc6Var.a0(32768);
                        break;
                    case 1:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.a0(1024);
                        break;
                    case 4:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(2048);
                        break;
                    case 5:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        while (true) {
                            ArrayList arrayList = zc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((tc6) arrayList.get(i)).f) {
                                zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(3);
                        zc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        mu8 mu8Var = new mu8();
                        mu8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(mu8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        wy8Var124.h = "tg://settings/appearance/stickers-and-emoji/emoji/large";
        final byte b82 = 18;
        wy8 wy8Var125 = new wy8(607, ag6.L0(2131748465), null, ag6.L0(2131746742), ag6.L0(2131748593), R.drawable.msg2_battery, new Runnable() { // from class: sy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b82;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.b0(360928);
                        zc6Var.a0(32768);
                        break;
                    case 1:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.a0(1024);
                        break;
                    case 4:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(2048);
                        break;
                    case 5:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        while (true) {
                            ArrayList arrayList = zc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((tc6) arrayList.get(i)).f) {
                                zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(3);
                        zc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        mu8 mu8Var = new mu8();
                        mu8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(mu8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        final byte b83 = 29;
        wy8 wy8Var126 = new wy8(608, ag6.L0(2131751153), null, ag6.L0(2131744455), R.drawable.input_smile, new Runnable() { // from class: sy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b83;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.b0(360928);
                        zc6Var.a0(32768);
                        break;
                    case 1:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.a0(1024);
                        break;
                    case 4:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(2048);
                        break;
                    case 5:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        while (true) {
                            ArrayList arrayList = zc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((tc6) arrayList.get(i)).f) {
                                zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(3);
                        zc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        mu8 mu8Var = new mu8();
                        mu8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(mu8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        wy8Var126.h = "tg://settings/appearance/stickers-and-emoji/emoji";
        final byte b84 = 9;
        wy8 wy8Var127 = new wy8(609, ag6.L0(2131744010), "suggestAnimatedEmojiRow", ag6.L0(2131744455), ag6.L0(2131751153), R.drawable.input_smile, new Runnable() { // from class: uy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b622 = b84;
                int i = 0;
                e eVar2 = eVar;
                switch (b622) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new za3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (nic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new dm6(i));
                }
            }
        });
        wy8Var127.h = "tg://settings/appearance/stickers-and-emoji/emoji/suggest";
        final byte b85 = 20;
        wy8 wy8Var128 = new wy8(610, ag6.L0(2131750792), "featuredStickersHeaderRow", ag6.L0(2131744455), ag6.L0(2131751153), R.drawable.input_smile, new Runnable() { // from class: uy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b622 = b85;
                int i = 0;
                e eVar2 = eVar;
                switch (b622) {
                    case 0:
                        eVar2.presentFragment(new PrivacyControlActivity(1, true));
                        return;
                    case 1:
                        break;
                    case 2:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 3:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 4:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 5:
                        eVar2.presentFragment(new SessionsActivity(1));
                        return;
                    case 6:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 7:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 8:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 9:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 10:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 11:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        return;
                    case 12:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        return;
                    case 13:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 14:
                        eVar2.presentFragment(new SessionsActivity(0));
                        return;
                    case 15:
                        SessionsActivity sessionsActivity = new SessionsActivity(0);
                        sessionsActivity.W = true;
                        eVar2.presentFragment(sessionsActivity);
                        return;
                    case 16:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 17:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 18:
                        eVar2.presentFragment(new y71());
                        return;
                    case 19:
                        eVar2.presentFragment(new y71());
                        return;
                    case 20:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        return;
                    case 21:
                        eVar2.presentFragment(new y71());
                        return;
                    case 22:
                        eVar2.presentFragment(new y71());
                        return;
                    case 23:
                        eVar2.presentFragment(new za3());
                        return;
                    case 24:
                        eVar2.presentFragment(new NotificationsCustomSettingsActivity(1, new ArrayList(), null, true));
                        return;
                    case 25:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                    case 26:
                        eVar2.presentFragment(new DataAutoDownloadActivity(0));
                        return;
                    case 27:
                        eVar2.presentFragment(new DataAutoDownloadActivity(1));
                        return;
                    case 28:
                        eVar2.presentFragment(new DataAutoDownloadActivity(2));
                        return;
                    default:
                        eVar2.presentFragment(new DataSettingsActivity());
                        return;
                }
                while (true) {
                    if (i >= 4) {
                        i = -1;
                    } else if (nic.h(i).o()) {
                        i++;
                    }
                }
                if (i >= 0) {
                    eVar2.presentFragment(new dm6(i));
                }
            }
        });
        wy8 wy8Var129 = new wy8(611, ag6.L0(2131751307), null, ag6.L0(2131744455), R.drawable.msg2_sticker, new vy8(eVar, (byte) 1));
        wy8Var129.h = "tg://settings/appearance/stickers-and-emoji/emoji/quick-reaction";
        wy8 wy8Var130 = new wy8(700, ag6.L0(2131750648), null, R.drawable.msg2_folder, new ax1(eVar, (byte) 16));
        wy8Var130.h = "tg://settings/folders";
        final byte b86 = 8;
        wy8 wy8Var131 = new wy8(701, ag6.L0(2131751673), "createFilterRow", ag6.L0(2131750648), R.drawable.msg2_folder, new Runnable() { // from class: py8
            @Override // java.lang.Runnable
            public final void run() {
                byte b92 = b86;
                e eVar2 = eVar;
                switch (b92) {
                    case 0:
                    case 1:
                    case 3:
                    case 5:
                    case 6:
                    case 7:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                        io9.n(0, eVar2);
                        break;
                    case 2:
                        io9.n(1, eVar2);
                        break;
                    case 4:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new FiltersSetupActivity());
                        break;
                    case 13:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 14:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 15:
                        eVar2.presentFragment(new bwa());
                        break;
                    case 16:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 17:
                        bwa bwaVar = new bwa();
                        bwaVar.s = (byte) 6;
                        bwaVar.g0();
                        eVar2.presentFragment(bwaVar);
                        break;
                    case 18:
                        bwa bwaVar2 = new bwa();
                        bwaVar2.s = (byte) 2;
                        bwaVar2.g0();
                        eVar2.presentFragment(bwaVar2);
                        break;
                    case 19:
                        eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                        break;
                    case 20:
                        bwa bwaVar3 = new bwa();
                        bwaVar3.s = (byte) 1;
                        bwaVar3.g0();
                        eVar2.presentFragment(bwaVar3);
                        break;
                    case 21:
                        bwa bwaVar4 = new bwa();
                        bwaVar4.s = (byte) 4;
                        bwaVar4.g0();
                        eVar2.presentFragment(bwaVar4);
                        break;
                    case 22:
                        bwa bwaVar5 = new bwa();
                        bwaVar5.s = (byte) 3;
                        bwaVar5.g0();
                        eVar2.presentFragment(bwaVar5);
                        break;
                    case 23:
                        bwa bwaVar6 = new bwa();
                        bwaVar6.s = (byte) 10;
                        bwaVar6.g0();
                        eVar2.presentFragment(bwaVar6);
                        break;
                    case 24:
                        bwa bwaVar7 = new bwa();
                        bwaVar7.s = (byte) 11;
                        bwaVar7.g0();
                        eVar2.presentFragment(bwaVar7);
                        break;
                    case 25:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 26:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 27:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 28:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    default:
                        mr8 mr8Var = new mr8(eVar2, 0, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                }
            }
        });
        wy8Var131.h = "tg://settings/folders/create";
        if (F(currentAccount, -1)) {
            wy8Var5 = wy8Var131;
            wy8Var6 = wy8Var122;
            wy8Var7 = wy8Var124;
            final byte b87 = 19;
            wy8Var8 = wy8Var126;
            wy8Var9 = new wy8(800, ag6.L0(2131743825), R.drawable.msg_settings_premium, new Runnable() { // from class: py8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b92 = b87;
                    e eVar2 = eVar;
                    switch (b92) {
                        case 0:
                        case 1:
                        case 3:
                        case 5:
                        case 6:
                        case 7:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                            io9.n(0, eVar2);
                            break;
                        case 2:
                            io9.n(1, eVar2);
                            break;
                        case 4:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 8:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 13:
                            eVar2.presentFragment(new bwa());
                            break;
                        case 14:
                            eVar2.presentFragment(new bwa());
                            break;
                        case 15:
                            eVar2.presentFragment(new bwa());
                            break;
                        case 16:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 17:
                            bwa bwaVar = new bwa();
                            bwaVar.s = (byte) 6;
                            bwaVar.g0();
                            eVar2.presentFragment(bwaVar);
                            break;
                        case 18:
                            bwa bwaVar2 = new bwa();
                            bwaVar2.s = (byte) 2;
                            bwaVar2.g0();
                            eVar2.presentFragment(bwaVar2);
                            break;
                        case 19:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 20:
                            bwa bwaVar3 = new bwa();
                            bwaVar3.s = (byte) 1;
                            bwaVar3.g0();
                            eVar2.presentFragment(bwaVar3);
                            break;
                        case 21:
                            bwa bwaVar4 = new bwa();
                            bwaVar4.s = (byte) 4;
                            bwaVar4.g0();
                            eVar2.presentFragment(bwaVar4);
                            break;
                        case 22:
                            bwa bwaVar5 = new bwa();
                            bwaVar5.s = (byte) 3;
                            bwaVar5.g0();
                            eVar2.presentFragment(bwaVar5);
                            break;
                        case 23:
                            bwa bwaVar6 = new bwa();
                            bwaVar6.s = (byte) 10;
                            bwaVar6.g0();
                            eVar2.presentFragment(bwaVar6);
                            break;
                        case 24:
                            bwa bwaVar7 = new bwa();
                            bwaVar7.s = (byte) 11;
                            bwaVar7.g0();
                            eVar2.presentFragment(bwaVar7);
                            break;
                        case 25:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 26:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 27:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            mr8 mr8Var = new mr8(eVar2, 0, false);
                            mr8Var.A0();
                            eVar2.showDialog(mr8Var);
                            break;
                    }
                }
            });
        } else {
            wy8Var5 = wy8Var131;
            wy8Var6 = wy8Var122;
            wy8Var7 = wy8Var124;
            wy8Var8 = wy8Var126;
            wy8Var9 = null;
        }
        if (F(currentAccount, 0)) {
            final byte b88 = 29;
            wy8Var10 = new wy8(801, ag6.L0(2131746674), ag6.L0(2131743825), R.drawable.msg_settings_premium, new Runnable() { // from class: py8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b92 = b88;
                    e eVar2 = eVar;
                    switch (b92) {
                        case 0:
                        case 1:
                        case 3:
                        case 5:
                        case 6:
                        case 7:
                        case 9:
                        case 10:
                        case 11:
                        case 12:
                            io9.n(0, eVar2);
                            break;
                        case 2:
                            io9.n(1, eVar2);
                            break;
                        case 4:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 8:
                            eVar2.presentFragment(new FiltersSetupActivity());
                            break;
                        case 13:
                            eVar2.presentFragment(new bwa());
                            break;
                        case 14:
                            eVar2.presentFragment(new bwa());
                            break;
                        case 15:
                            eVar2.presentFragment(new bwa());
                            break;
                        case 16:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 17:
                            bwa bwaVar = new bwa();
                            bwaVar.s = (byte) 6;
                            bwaVar.g0();
                            eVar2.presentFragment(bwaVar);
                            break;
                        case 18:
                            bwa bwaVar2 = new bwa();
                            bwaVar2.s = (byte) 2;
                            bwaVar2.g0();
                            eVar2.presentFragment(bwaVar2);
                            break;
                        case 19:
                            eVar2.presentFragment(new PremiumPreviewFragment(0, "settings"));
                            break;
                        case 20:
                            bwa bwaVar3 = new bwa();
                            bwaVar3.s = (byte) 1;
                            bwaVar3.g0();
                            eVar2.presentFragment(bwaVar3);
                            break;
                        case 21:
                            bwa bwaVar4 = new bwa();
                            bwaVar4.s = (byte) 4;
                            bwaVar4.g0();
                            eVar2.presentFragment(bwaVar4);
                            break;
                        case 22:
                            bwa bwaVar5 = new bwa();
                            bwaVar5.s = (byte) 3;
                            bwaVar5.g0();
                            eVar2.presentFragment(bwaVar5);
                            break;
                        case 23:
                            bwa bwaVar6 = new bwa();
                            bwaVar6.s = (byte) 10;
                            bwaVar6.g0();
                            eVar2.presentFragment(bwaVar6);
                            break;
                        case 24:
                            bwa bwaVar7 = new bwa();
                            bwaVar7.s = (byte) 11;
                            bwaVar7.g0();
                            eVar2.presentFragment(bwaVar7);
                            break;
                        case 25:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 26:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 27:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 28:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        default:
                            mr8 mr8Var = new mr8(eVar2, 0, false);
                            mr8Var.A0();
                            eVar2.showDialog(mr8Var);
                            break;
                    }
                }
            });
        } else {
            wy8Var10 = null;
        }
        if (F(currentAccount, 11)) {
            final byte b89 = 0;
            wy8Var11 = new wy8(802, ag6.L0(2131746683), ag6.L0(2131743825), R.drawable.msg_settings_premium, new Runnable() { // from class: ry8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b89;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            mr8 mr8Var = new mr8(eVar2, 11, false);
                            mr8Var.A0();
                            eVar2.showDialog(mr8Var);
                            break;
                        case 1:
                            mr8 mr8Var2 = new mr8(eVar2, 1, false);
                            mr8Var2.A0();
                            eVar2.showDialog(mr8Var2);
                            break;
                        case 2:
                            mr8 mr8Var3 = new mr8(eVar2, 2, false);
                            mr8Var3.A0();
                            eVar2.showDialog(mr8Var3);
                            break;
                        case 3:
                            mr8 mr8Var4 = new mr8(eVar2, 8, false);
                            mr8Var4.A0();
                            eVar2.showDialog(mr8Var4);
                            break;
                        case 4:
                            mr8 mr8Var5 = new mr8(eVar2, 3, false);
                            mr8Var5.A0();
                            eVar2.showDialog(mr8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            mr8 mr8Var6 = new mr8(eVar2, 4, false);
                            mr8Var6.A0();
                            eVar2.showDialog(mr8Var6);
                            break;
                        case 7:
                            mr8 mr8Var7 = new mr8(eVar2, 5, false);
                            mr8Var7.A0();
                            eVar2.showDialog(mr8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            mr8 mr8Var8 = new mr8(eVar2, 9, false);
                            mr8Var8.A0();
                            eVar2.showDialog(mr8Var8);
                            break;
                        case 10:
                            mr8 mr8Var9 = new mr8(eVar2, 6, false);
                            mr8Var9.A0();
                            eVar2.showDialog(mr8Var9);
                            break;
                        case 11:
                            mr8 mr8Var10 = new mr8(eVar2, 7, false);
                            mr8Var10.A0();
                            eVar2.showDialog(mr8Var10);
                            break;
                        case 12:
                            mr8 mr8Var11 = new mr8(eVar2, 10, false);
                            mr8Var11.A0();
                            eVar2.showDialog(mr8Var11);
                            break;
                        case 13:
                            mr8 mr8Var12 = new mr8(eVar2, 12, false);
                            mr8Var12.A0();
                            eVar2.showDialog(mr8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new zc6());
                            break;
                        case 15:
                            zc6 zc6Var = new zc6();
                            eVar2.presentFragment(zc6Var);
                            zc6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            break;
                        case 17:
                            zc6 zc6Var2 = new zc6();
                            eVar2.presentFragment(zc6Var2);
                            zc6Var2.b0(3);
                            zc6Var2.a0(1);
                            break;
                        case 18:
                            zc6 zc6Var3 = new zc6();
                            eVar2.presentFragment(zc6Var3);
                            zc6Var3.b0(3);
                            zc6Var3.a0(2);
                            break;
                        case 19:
                            zc6 zc6Var4 = new zc6();
                            eVar2.presentFragment(zc6Var4);
                            zc6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            zc6 zc6Var5 = new zc6();
                            eVar2.presentFragment(zc6Var5);
                            zc6Var5.b0(28700);
                            zc6Var5.a0(16388);
                            break;
                        case 22:
                            zc6 zc6Var6 = new zc6();
                            eVar2.presentFragment(zc6Var6);
                            zc6Var6.b0(28700);
                            zc6Var6.a0(8200);
                            break;
                        case 23:
                            zc6 zc6Var7 = new zc6();
                            eVar2.presentFragment(zc6Var7);
                            zc6Var7.b0(28700);
                            zc6Var7.a0(4112);
                            break;
                        case 24:
                            zc6 zc6Var8 = new zc6();
                            eVar2.presentFragment(zc6Var8);
                            zc6Var8.a0(360928);
                            break;
                        case 25:
                            zc6 zc6Var9 = new zc6();
                            eVar2.presentFragment(zc6Var9);
                            zc6Var9.b0(360928);
                            zc6Var9.a0(32);
                            break;
                        case 26:
                            zc6 zc6Var10 = new zc6();
                            eVar2.presentFragment(zc6Var10);
                            zc6Var10.b0(360928);
                            zc6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            break;
                        case 28:
                            zc6 zc6Var11 = new zc6();
                            eVar2.presentFragment(zc6Var11);
                            zc6Var11.b0(360928);
                            zc6Var11.a0(128);
                            break;
                        default:
                            zc6 zc6Var12 = new zc6();
                            eVar2.presentFragment(zc6Var12);
                            zc6Var12.b0(360928);
                            zc6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            wy8Var11 = null;
        }
        final byte b90 = 1;
        wy8 wy8Var132 = F(currentAccount, 1) ? new wy8(803, ag6.L0(2131746640), ag6.L0(2131743825), R.drawable.msg_settings_premium, new Runnable() { // from class: ry8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b90;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        mr8 mr8Var = new mr8(eVar2, 11, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                    case 1:
                        mr8 mr8Var2 = new mr8(eVar2, 1, false);
                        mr8Var2.A0();
                        eVar2.showDialog(mr8Var2);
                        break;
                    case 2:
                        mr8 mr8Var3 = new mr8(eVar2, 2, false);
                        mr8Var3.A0();
                        eVar2.showDialog(mr8Var3);
                        break;
                    case 3:
                        mr8 mr8Var4 = new mr8(eVar2, 8, false);
                        mr8Var4.A0();
                        eVar2.showDialog(mr8Var4);
                        break;
                    case 4:
                        mr8 mr8Var5 = new mr8(eVar2, 3, false);
                        mr8Var5.A0();
                        eVar2.showDialog(mr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        mr8 mr8Var6 = new mr8(eVar2, 4, false);
                        mr8Var6.A0();
                        eVar2.showDialog(mr8Var6);
                        break;
                    case 7:
                        mr8 mr8Var7 = new mr8(eVar2, 5, false);
                        mr8Var7.A0();
                        eVar2.showDialog(mr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        mr8 mr8Var8 = new mr8(eVar2, 9, false);
                        mr8Var8.A0();
                        eVar2.showDialog(mr8Var8);
                        break;
                    case 10:
                        mr8 mr8Var9 = new mr8(eVar2, 6, false);
                        mr8Var9.A0();
                        eVar2.showDialog(mr8Var9);
                        break;
                    case 11:
                        mr8 mr8Var10 = new mr8(eVar2, 7, false);
                        mr8Var10.A0();
                        eVar2.showDialog(mr8Var10);
                        break;
                    case 12:
                        mr8 mr8Var11 = new mr8(eVar2, 10, false);
                        mr8Var11.A0();
                        eVar2.showDialog(mr8Var11);
                        break;
                    case 13:
                        mr8 mr8Var12 = new mr8(eVar2, 12, false);
                        mr8Var12.A0();
                        eVar2.showDialog(mr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new zc6());
                        break;
                    case 15:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.b0(3);
                        zc6Var2.a0(1);
                        break;
                    case 18:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.b0(3);
                        zc6Var3.a0(2);
                        break;
                    case 19:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        zc6Var5.b0(28700);
                        zc6Var5.a0(16388);
                        break;
                    case 22:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(28700);
                        zc6Var6.a0(8200);
                        break;
                    case 23:
                        zc6 zc6Var7 = new zc6();
                        eVar2.presentFragment(zc6Var7);
                        zc6Var7.b0(28700);
                        zc6Var7.a0(4112);
                        break;
                    case 24:
                        zc6 zc6Var8 = new zc6();
                        eVar2.presentFragment(zc6Var8);
                        zc6Var8.a0(360928);
                        break;
                    case 25:
                        zc6 zc6Var9 = new zc6();
                        eVar2.presentFragment(zc6Var9);
                        zc6Var9.b0(360928);
                        zc6Var9.a0(32);
                        break;
                    case 26:
                        zc6 zc6Var10 = new zc6();
                        eVar2.presentFragment(zc6Var10);
                        zc6Var10.b0(360928);
                        zc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        zc6 zc6Var11 = new zc6();
                        eVar2.presentFragment(zc6Var11);
                        zc6Var11.b0(360928);
                        zc6Var11.a0(128);
                        break;
                    default:
                        zc6 zc6Var12 = new zc6();
                        eVar2.presentFragment(zc6Var12);
                        zc6Var12.b0(360928);
                        zc6Var12.a0(256);
                        break;
                }
            }
        }) : null;
        final byte b91 = 2;
        wy8 wy8Var133 = F(currentAccount, 2) ? new wy8(804, ag6.L0(2131746688), ag6.L0(2131743825), R.drawable.msg_settings_premium, new Runnable() { // from class: ry8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b91;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        mr8 mr8Var = new mr8(eVar2, 11, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                    case 1:
                        mr8 mr8Var2 = new mr8(eVar2, 1, false);
                        mr8Var2.A0();
                        eVar2.showDialog(mr8Var2);
                        break;
                    case 2:
                        mr8 mr8Var3 = new mr8(eVar2, 2, false);
                        mr8Var3.A0();
                        eVar2.showDialog(mr8Var3);
                        break;
                    case 3:
                        mr8 mr8Var4 = new mr8(eVar2, 8, false);
                        mr8Var4.A0();
                        eVar2.showDialog(mr8Var4);
                        break;
                    case 4:
                        mr8 mr8Var5 = new mr8(eVar2, 3, false);
                        mr8Var5.A0();
                        eVar2.showDialog(mr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        mr8 mr8Var6 = new mr8(eVar2, 4, false);
                        mr8Var6.A0();
                        eVar2.showDialog(mr8Var6);
                        break;
                    case 7:
                        mr8 mr8Var7 = new mr8(eVar2, 5, false);
                        mr8Var7.A0();
                        eVar2.showDialog(mr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        mr8 mr8Var8 = new mr8(eVar2, 9, false);
                        mr8Var8.A0();
                        eVar2.showDialog(mr8Var8);
                        break;
                    case 10:
                        mr8 mr8Var9 = new mr8(eVar2, 6, false);
                        mr8Var9.A0();
                        eVar2.showDialog(mr8Var9);
                        break;
                    case 11:
                        mr8 mr8Var10 = new mr8(eVar2, 7, false);
                        mr8Var10.A0();
                        eVar2.showDialog(mr8Var10);
                        break;
                    case 12:
                        mr8 mr8Var11 = new mr8(eVar2, 10, false);
                        mr8Var11.A0();
                        eVar2.showDialog(mr8Var11);
                        break;
                    case 13:
                        mr8 mr8Var12 = new mr8(eVar2, 12, false);
                        mr8Var12.A0();
                        eVar2.showDialog(mr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new zc6());
                        break;
                    case 15:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.b0(3);
                        zc6Var2.a0(1);
                        break;
                    case 18:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.b0(3);
                        zc6Var3.a0(2);
                        break;
                    case 19:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        zc6Var5.b0(28700);
                        zc6Var5.a0(16388);
                        break;
                    case 22:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(28700);
                        zc6Var6.a0(8200);
                        break;
                    case 23:
                        zc6 zc6Var7 = new zc6();
                        eVar2.presentFragment(zc6Var7);
                        zc6Var7.b0(28700);
                        zc6Var7.a0(4112);
                        break;
                    case 24:
                        zc6 zc6Var8 = new zc6();
                        eVar2.presentFragment(zc6Var8);
                        zc6Var8.a0(360928);
                        break;
                    case 25:
                        zc6 zc6Var9 = new zc6();
                        eVar2.presentFragment(zc6Var9);
                        zc6Var9.b0(360928);
                        zc6Var9.a0(32);
                        break;
                    case 26:
                        zc6 zc6Var10 = new zc6();
                        eVar2.presentFragment(zc6Var10);
                        zc6Var10.b0(360928);
                        zc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        zc6 zc6Var11 = new zc6();
                        eVar2.presentFragment(zc6Var11);
                        zc6Var11.b0(360928);
                        zc6Var11.a0(128);
                        break;
                    default:
                        zc6 zc6Var12 = new zc6();
                        eVar2.presentFragment(zc6Var12);
                        zc6Var12.b0(360928);
                        zc6Var12.a0(256);
                        break;
                }
            }
        }) : null;
        if (F(currentAccount, 8)) {
            final byte b92 = 3;
            wy8Var12 = new wy8(805, ag6.L0(2131746638), ag6.L0(2131743825), R.drawable.msg_settings_premium, new Runnable() { // from class: ry8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b92;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            mr8 mr8Var = new mr8(eVar2, 11, false);
                            mr8Var.A0();
                            eVar2.showDialog(mr8Var);
                            break;
                        case 1:
                            mr8 mr8Var2 = new mr8(eVar2, 1, false);
                            mr8Var2.A0();
                            eVar2.showDialog(mr8Var2);
                            break;
                        case 2:
                            mr8 mr8Var3 = new mr8(eVar2, 2, false);
                            mr8Var3.A0();
                            eVar2.showDialog(mr8Var3);
                            break;
                        case 3:
                            mr8 mr8Var4 = new mr8(eVar2, 8, false);
                            mr8Var4.A0();
                            eVar2.showDialog(mr8Var4);
                            break;
                        case 4:
                            mr8 mr8Var5 = new mr8(eVar2, 3, false);
                            mr8Var5.A0();
                            eVar2.showDialog(mr8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            mr8 mr8Var6 = new mr8(eVar2, 4, false);
                            mr8Var6.A0();
                            eVar2.showDialog(mr8Var6);
                            break;
                        case 7:
                            mr8 mr8Var7 = new mr8(eVar2, 5, false);
                            mr8Var7.A0();
                            eVar2.showDialog(mr8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            mr8 mr8Var8 = new mr8(eVar2, 9, false);
                            mr8Var8.A0();
                            eVar2.showDialog(mr8Var8);
                            break;
                        case 10:
                            mr8 mr8Var9 = new mr8(eVar2, 6, false);
                            mr8Var9.A0();
                            eVar2.showDialog(mr8Var9);
                            break;
                        case 11:
                            mr8 mr8Var10 = new mr8(eVar2, 7, false);
                            mr8Var10.A0();
                            eVar2.showDialog(mr8Var10);
                            break;
                        case 12:
                            mr8 mr8Var11 = new mr8(eVar2, 10, false);
                            mr8Var11.A0();
                            eVar2.showDialog(mr8Var11);
                            break;
                        case 13:
                            mr8 mr8Var12 = new mr8(eVar2, 12, false);
                            mr8Var12.A0();
                            eVar2.showDialog(mr8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new zc6());
                            break;
                        case 15:
                            zc6 zc6Var = new zc6();
                            eVar2.presentFragment(zc6Var);
                            zc6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            break;
                        case 17:
                            zc6 zc6Var2 = new zc6();
                            eVar2.presentFragment(zc6Var2);
                            zc6Var2.b0(3);
                            zc6Var2.a0(1);
                            break;
                        case 18:
                            zc6 zc6Var3 = new zc6();
                            eVar2.presentFragment(zc6Var3);
                            zc6Var3.b0(3);
                            zc6Var3.a0(2);
                            break;
                        case 19:
                            zc6 zc6Var4 = new zc6();
                            eVar2.presentFragment(zc6Var4);
                            zc6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            zc6 zc6Var5 = new zc6();
                            eVar2.presentFragment(zc6Var5);
                            zc6Var5.b0(28700);
                            zc6Var5.a0(16388);
                            break;
                        case 22:
                            zc6 zc6Var6 = new zc6();
                            eVar2.presentFragment(zc6Var6);
                            zc6Var6.b0(28700);
                            zc6Var6.a0(8200);
                            break;
                        case 23:
                            zc6 zc6Var7 = new zc6();
                            eVar2.presentFragment(zc6Var7);
                            zc6Var7.b0(28700);
                            zc6Var7.a0(4112);
                            break;
                        case 24:
                            zc6 zc6Var8 = new zc6();
                            eVar2.presentFragment(zc6Var8);
                            zc6Var8.a0(360928);
                            break;
                        case 25:
                            zc6 zc6Var9 = new zc6();
                            eVar2.presentFragment(zc6Var9);
                            zc6Var9.b0(360928);
                            zc6Var9.a0(32);
                            break;
                        case 26:
                            zc6 zc6Var10 = new zc6();
                            eVar2.presentFragment(zc6Var10);
                            zc6Var10.b0(360928);
                            zc6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            break;
                        case 28:
                            zc6 zc6Var11 = new zc6();
                            eVar2.presentFragment(zc6Var11);
                            zc6Var11.b0(360928);
                            zc6Var11.a0(128);
                            break;
                        default:
                            zc6 zc6Var12 = new zc6();
                            eVar2.presentFragment(zc6Var12);
                            zc6Var12.b0(360928);
                            zc6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            wy8Var12 = null;
        }
        if (F(currentAccount, 3)) {
            b = 4;
            wy8Var13 = new wy8(806, ag6.L0(2131746668), ag6.L0(2131743825), R.drawable.msg_settings_premium, new Runnable() { // from class: ry8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            mr8 mr8Var = new mr8(eVar2, 11, false);
                            mr8Var.A0();
                            eVar2.showDialog(mr8Var);
                            break;
                        case 1:
                            mr8 mr8Var2 = new mr8(eVar2, 1, false);
                            mr8Var2.A0();
                            eVar2.showDialog(mr8Var2);
                            break;
                        case 2:
                            mr8 mr8Var3 = new mr8(eVar2, 2, false);
                            mr8Var3.A0();
                            eVar2.showDialog(mr8Var3);
                            break;
                        case 3:
                            mr8 mr8Var4 = new mr8(eVar2, 8, false);
                            mr8Var4.A0();
                            eVar2.showDialog(mr8Var4);
                            break;
                        case 4:
                            mr8 mr8Var5 = new mr8(eVar2, 3, false);
                            mr8Var5.A0();
                            eVar2.showDialog(mr8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            mr8 mr8Var6 = new mr8(eVar2, 4, false);
                            mr8Var6.A0();
                            eVar2.showDialog(mr8Var6);
                            break;
                        case 7:
                            mr8 mr8Var7 = new mr8(eVar2, 5, false);
                            mr8Var7.A0();
                            eVar2.showDialog(mr8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            mr8 mr8Var8 = new mr8(eVar2, 9, false);
                            mr8Var8.A0();
                            eVar2.showDialog(mr8Var8);
                            break;
                        case 10:
                            mr8 mr8Var9 = new mr8(eVar2, 6, false);
                            mr8Var9.A0();
                            eVar2.showDialog(mr8Var9);
                            break;
                        case 11:
                            mr8 mr8Var10 = new mr8(eVar2, 7, false);
                            mr8Var10.A0();
                            eVar2.showDialog(mr8Var10);
                            break;
                        case 12:
                            mr8 mr8Var11 = new mr8(eVar2, 10, false);
                            mr8Var11.A0();
                            eVar2.showDialog(mr8Var11);
                            break;
                        case 13:
                            mr8 mr8Var12 = new mr8(eVar2, 12, false);
                            mr8Var12.A0();
                            eVar2.showDialog(mr8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new zc6());
                            break;
                        case 15:
                            zc6 zc6Var = new zc6();
                            eVar2.presentFragment(zc6Var);
                            zc6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            break;
                        case 17:
                            zc6 zc6Var2 = new zc6();
                            eVar2.presentFragment(zc6Var2);
                            zc6Var2.b0(3);
                            zc6Var2.a0(1);
                            break;
                        case 18:
                            zc6 zc6Var3 = new zc6();
                            eVar2.presentFragment(zc6Var3);
                            zc6Var3.b0(3);
                            zc6Var3.a0(2);
                            break;
                        case 19:
                            zc6 zc6Var4 = new zc6();
                            eVar2.presentFragment(zc6Var4);
                            zc6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            zc6 zc6Var5 = new zc6();
                            eVar2.presentFragment(zc6Var5);
                            zc6Var5.b0(28700);
                            zc6Var5.a0(16388);
                            break;
                        case 22:
                            zc6 zc6Var6 = new zc6();
                            eVar2.presentFragment(zc6Var6);
                            zc6Var6.b0(28700);
                            zc6Var6.a0(8200);
                            break;
                        case 23:
                            zc6 zc6Var7 = new zc6();
                            eVar2.presentFragment(zc6Var7);
                            zc6Var7.b0(28700);
                            zc6Var7.a0(4112);
                            break;
                        case 24:
                            zc6 zc6Var8 = new zc6();
                            eVar2.presentFragment(zc6Var8);
                            zc6Var8.a0(360928);
                            break;
                        case 25:
                            zc6 zc6Var9 = new zc6();
                            eVar2.presentFragment(zc6Var9);
                            zc6Var9.b0(360928);
                            zc6Var9.a0(32);
                            break;
                        case 26:
                            zc6 zc6Var10 = new zc6();
                            eVar2.presentFragment(zc6Var10);
                            zc6Var10.b0(360928);
                            zc6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            break;
                        case 28:
                            zc6 zc6Var11 = new zc6();
                            eVar2.presentFragment(zc6Var11);
                            zc6Var11.b0(360928);
                            zc6Var11.a0(128);
                            break;
                        default:
                            zc6 zc6Var12 = new zc6();
                            eVar2.presentFragment(zc6Var12);
                            zc6Var12.b0(360928);
                            zc6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            b = 4;
            wy8Var13 = null;
        }
        if (F(currentAccount, b)) {
            final byte b93 = 6;
            wy8Var14 = new wy8(807, ag6.L0(2131746659), ag6.L0(2131743825), R.drawable.msg_settings_premium, new Runnable() { // from class: ry8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b93;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            mr8 mr8Var = new mr8(eVar2, 11, false);
                            mr8Var.A0();
                            eVar2.showDialog(mr8Var);
                            break;
                        case 1:
                            mr8 mr8Var2 = new mr8(eVar2, 1, false);
                            mr8Var2.A0();
                            eVar2.showDialog(mr8Var2);
                            break;
                        case 2:
                            mr8 mr8Var3 = new mr8(eVar2, 2, false);
                            mr8Var3.A0();
                            eVar2.showDialog(mr8Var3);
                            break;
                        case 3:
                            mr8 mr8Var4 = new mr8(eVar2, 8, false);
                            mr8Var4.A0();
                            eVar2.showDialog(mr8Var4);
                            break;
                        case 4:
                            mr8 mr8Var5 = new mr8(eVar2, 3, false);
                            mr8Var5.A0();
                            eVar2.showDialog(mr8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            mr8 mr8Var6 = new mr8(eVar2, 4, false);
                            mr8Var6.A0();
                            eVar2.showDialog(mr8Var6);
                            break;
                        case 7:
                            mr8 mr8Var7 = new mr8(eVar2, 5, false);
                            mr8Var7.A0();
                            eVar2.showDialog(mr8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            mr8 mr8Var8 = new mr8(eVar2, 9, false);
                            mr8Var8.A0();
                            eVar2.showDialog(mr8Var8);
                            break;
                        case 10:
                            mr8 mr8Var9 = new mr8(eVar2, 6, false);
                            mr8Var9.A0();
                            eVar2.showDialog(mr8Var9);
                            break;
                        case 11:
                            mr8 mr8Var10 = new mr8(eVar2, 7, false);
                            mr8Var10.A0();
                            eVar2.showDialog(mr8Var10);
                            break;
                        case 12:
                            mr8 mr8Var11 = new mr8(eVar2, 10, false);
                            mr8Var11.A0();
                            eVar2.showDialog(mr8Var11);
                            break;
                        case 13:
                            mr8 mr8Var12 = new mr8(eVar2, 12, false);
                            mr8Var12.A0();
                            eVar2.showDialog(mr8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new zc6());
                            break;
                        case 15:
                            zc6 zc6Var = new zc6();
                            eVar2.presentFragment(zc6Var);
                            zc6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            break;
                        case 17:
                            zc6 zc6Var2 = new zc6();
                            eVar2.presentFragment(zc6Var2);
                            zc6Var2.b0(3);
                            zc6Var2.a0(1);
                            break;
                        case 18:
                            zc6 zc6Var3 = new zc6();
                            eVar2.presentFragment(zc6Var3);
                            zc6Var3.b0(3);
                            zc6Var3.a0(2);
                            break;
                        case 19:
                            zc6 zc6Var4 = new zc6();
                            eVar2.presentFragment(zc6Var4);
                            zc6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            zc6 zc6Var5 = new zc6();
                            eVar2.presentFragment(zc6Var5);
                            zc6Var5.b0(28700);
                            zc6Var5.a0(16388);
                            break;
                        case 22:
                            zc6 zc6Var6 = new zc6();
                            eVar2.presentFragment(zc6Var6);
                            zc6Var6.b0(28700);
                            zc6Var6.a0(8200);
                            break;
                        case 23:
                            zc6 zc6Var7 = new zc6();
                            eVar2.presentFragment(zc6Var7);
                            zc6Var7.b0(28700);
                            zc6Var7.a0(4112);
                            break;
                        case 24:
                            zc6 zc6Var8 = new zc6();
                            eVar2.presentFragment(zc6Var8);
                            zc6Var8.a0(360928);
                            break;
                        case 25:
                            zc6 zc6Var9 = new zc6();
                            eVar2.presentFragment(zc6Var9);
                            zc6Var9.b0(360928);
                            zc6Var9.a0(32);
                            break;
                        case 26:
                            zc6 zc6Var10 = new zc6();
                            eVar2.presentFragment(zc6Var10);
                            zc6Var10.b0(360928);
                            zc6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            break;
                        case 28:
                            zc6 zc6Var11 = new zc6();
                            eVar2.presentFragment(zc6Var11);
                            zc6Var11.b0(360928);
                            zc6Var11.a0(128);
                            break;
                        default:
                            zc6 zc6Var12 = new zc6();
                            eVar2.presentFragment(zc6Var12);
                            zc6Var12.b0(360928);
                            zc6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            wy8Var14 = null;
        }
        if (F(currentAccount, 5)) {
            final byte b94 = 7;
            wy8Var15 = new wy8(808, ag6.L0(2131746652), ag6.L0(2131743825), R.drawable.msg_settings_premium, new Runnable() { // from class: ry8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b94;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            mr8 mr8Var = new mr8(eVar2, 11, false);
                            mr8Var.A0();
                            eVar2.showDialog(mr8Var);
                            break;
                        case 1:
                            mr8 mr8Var2 = new mr8(eVar2, 1, false);
                            mr8Var2.A0();
                            eVar2.showDialog(mr8Var2);
                            break;
                        case 2:
                            mr8 mr8Var3 = new mr8(eVar2, 2, false);
                            mr8Var3.A0();
                            eVar2.showDialog(mr8Var3);
                            break;
                        case 3:
                            mr8 mr8Var4 = new mr8(eVar2, 8, false);
                            mr8Var4.A0();
                            eVar2.showDialog(mr8Var4);
                            break;
                        case 4:
                            mr8 mr8Var5 = new mr8(eVar2, 3, false);
                            mr8Var5.A0();
                            eVar2.showDialog(mr8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            mr8 mr8Var6 = new mr8(eVar2, 4, false);
                            mr8Var6.A0();
                            eVar2.showDialog(mr8Var6);
                            break;
                        case 7:
                            mr8 mr8Var7 = new mr8(eVar2, 5, false);
                            mr8Var7.A0();
                            eVar2.showDialog(mr8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            mr8 mr8Var8 = new mr8(eVar2, 9, false);
                            mr8Var8.A0();
                            eVar2.showDialog(mr8Var8);
                            break;
                        case 10:
                            mr8 mr8Var9 = new mr8(eVar2, 6, false);
                            mr8Var9.A0();
                            eVar2.showDialog(mr8Var9);
                            break;
                        case 11:
                            mr8 mr8Var10 = new mr8(eVar2, 7, false);
                            mr8Var10.A0();
                            eVar2.showDialog(mr8Var10);
                            break;
                        case 12:
                            mr8 mr8Var11 = new mr8(eVar2, 10, false);
                            mr8Var11.A0();
                            eVar2.showDialog(mr8Var11);
                            break;
                        case 13:
                            mr8 mr8Var12 = new mr8(eVar2, 12, false);
                            mr8Var12.A0();
                            eVar2.showDialog(mr8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new zc6());
                            break;
                        case 15:
                            zc6 zc6Var = new zc6();
                            eVar2.presentFragment(zc6Var);
                            zc6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            break;
                        case 17:
                            zc6 zc6Var2 = new zc6();
                            eVar2.presentFragment(zc6Var2);
                            zc6Var2.b0(3);
                            zc6Var2.a0(1);
                            break;
                        case 18:
                            zc6 zc6Var3 = new zc6();
                            eVar2.presentFragment(zc6Var3);
                            zc6Var3.b0(3);
                            zc6Var3.a0(2);
                            break;
                        case 19:
                            zc6 zc6Var4 = new zc6();
                            eVar2.presentFragment(zc6Var4);
                            zc6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            zc6 zc6Var5 = new zc6();
                            eVar2.presentFragment(zc6Var5);
                            zc6Var5.b0(28700);
                            zc6Var5.a0(16388);
                            break;
                        case 22:
                            zc6 zc6Var6 = new zc6();
                            eVar2.presentFragment(zc6Var6);
                            zc6Var6.b0(28700);
                            zc6Var6.a0(8200);
                            break;
                        case 23:
                            zc6 zc6Var7 = new zc6();
                            eVar2.presentFragment(zc6Var7);
                            zc6Var7.b0(28700);
                            zc6Var7.a0(4112);
                            break;
                        case 24:
                            zc6 zc6Var8 = new zc6();
                            eVar2.presentFragment(zc6Var8);
                            zc6Var8.a0(360928);
                            break;
                        case 25:
                            zc6 zc6Var9 = new zc6();
                            eVar2.presentFragment(zc6Var9);
                            zc6Var9.b0(360928);
                            zc6Var9.a0(32);
                            break;
                        case 26:
                            zc6 zc6Var10 = new zc6();
                            eVar2.presentFragment(zc6Var10);
                            zc6Var10.b0(360928);
                            zc6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            break;
                        case 28:
                            zc6 zc6Var11 = new zc6();
                            eVar2.presentFragment(zc6Var11);
                            zc6Var11.b0(360928);
                            zc6Var11.a0(128);
                            break;
                        default:
                            zc6 zc6Var12 = new zc6();
                            eVar2.presentFragment(zc6Var12);
                            zc6Var12.b0(360928);
                            zc6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            wy8Var15 = null;
        }
        if (F(currentAccount, 9)) {
            final byte b95 = 9;
            wy8Var16 = new wy8(809, ag6.L0(2131746701), ag6.L0(2131743825), R.drawable.msg_settings_premium, new Runnable() { // from class: ry8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b95;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            mr8 mr8Var = new mr8(eVar2, 11, false);
                            mr8Var.A0();
                            eVar2.showDialog(mr8Var);
                            break;
                        case 1:
                            mr8 mr8Var2 = new mr8(eVar2, 1, false);
                            mr8Var2.A0();
                            eVar2.showDialog(mr8Var2);
                            break;
                        case 2:
                            mr8 mr8Var3 = new mr8(eVar2, 2, false);
                            mr8Var3.A0();
                            eVar2.showDialog(mr8Var3);
                            break;
                        case 3:
                            mr8 mr8Var4 = new mr8(eVar2, 8, false);
                            mr8Var4.A0();
                            eVar2.showDialog(mr8Var4);
                            break;
                        case 4:
                            mr8 mr8Var5 = new mr8(eVar2, 3, false);
                            mr8Var5.A0();
                            eVar2.showDialog(mr8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            mr8 mr8Var6 = new mr8(eVar2, 4, false);
                            mr8Var6.A0();
                            eVar2.showDialog(mr8Var6);
                            break;
                        case 7:
                            mr8 mr8Var7 = new mr8(eVar2, 5, false);
                            mr8Var7.A0();
                            eVar2.showDialog(mr8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            mr8 mr8Var8 = new mr8(eVar2, 9, false);
                            mr8Var8.A0();
                            eVar2.showDialog(mr8Var8);
                            break;
                        case 10:
                            mr8 mr8Var9 = new mr8(eVar2, 6, false);
                            mr8Var9.A0();
                            eVar2.showDialog(mr8Var9);
                            break;
                        case 11:
                            mr8 mr8Var10 = new mr8(eVar2, 7, false);
                            mr8Var10.A0();
                            eVar2.showDialog(mr8Var10);
                            break;
                        case 12:
                            mr8 mr8Var11 = new mr8(eVar2, 10, false);
                            mr8Var11.A0();
                            eVar2.showDialog(mr8Var11);
                            break;
                        case 13:
                            mr8 mr8Var12 = new mr8(eVar2, 12, false);
                            mr8Var12.A0();
                            eVar2.showDialog(mr8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new zc6());
                            break;
                        case 15:
                            zc6 zc6Var = new zc6();
                            eVar2.presentFragment(zc6Var);
                            zc6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            break;
                        case 17:
                            zc6 zc6Var2 = new zc6();
                            eVar2.presentFragment(zc6Var2);
                            zc6Var2.b0(3);
                            zc6Var2.a0(1);
                            break;
                        case 18:
                            zc6 zc6Var3 = new zc6();
                            eVar2.presentFragment(zc6Var3);
                            zc6Var3.b0(3);
                            zc6Var3.a0(2);
                            break;
                        case 19:
                            zc6 zc6Var4 = new zc6();
                            eVar2.presentFragment(zc6Var4);
                            zc6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            zc6 zc6Var5 = new zc6();
                            eVar2.presentFragment(zc6Var5);
                            zc6Var5.b0(28700);
                            zc6Var5.a0(16388);
                            break;
                        case 22:
                            zc6 zc6Var6 = new zc6();
                            eVar2.presentFragment(zc6Var6);
                            zc6Var6.b0(28700);
                            zc6Var6.a0(8200);
                            break;
                        case 23:
                            zc6 zc6Var7 = new zc6();
                            eVar2.presentFragment(zc6Var7);
                            zc6Var7.b0(28700);
                            zc6Var7.a0(4112);
                            break;
                        case 24:
                            zc6 zc6Var8 = new zc6();
                            eVar2.presentFragment(zc6Var8);
                            zc6Var8.a0(360928);
                            break;
                        case 25:
                            zc6 zc6Var9 = new zc6();
                            eVar2.presentFragment(zc6Var9);
                            zc6Var9.b0(360928);
                            zc6Var9.a0(32);
                            break;
                        case 26:
                            zc6 zc6Var10 = new zc6();
                            eVar2.presentFragment(zc6Var10);
                            zc6Var10.b0(360928);
                            zc6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            break;
                        case 28:
                            zc6 zc6Var11 = new zc6();
                            eVar2.presentFragment(zc6Var11);
                            zc6Var11.b0(360928);
                            zc6Var11.a0(128);
                            break;
                        default:
                            zc6 zc6Var12 = new zc6();
                            eVar2.presentFragment(zc6Var12);
                            zc6Var12.b0(360928);
                            zc6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            wy8Var16 = null;
        }
        if (F(currentAccount, 6)) {
            final byte b96 = 10;
            wy8Var17 = new wy8(810, ag6.L0(2131746663), ag6.L0(2131743825), R.drawable.msg_settings_premium, new Runnable() { // from class: ry8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b96;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            mr8 mr8Var = new mr8(eVar2, 11, false);
                            mr8Var.A0();
                            eVar2.showDialog(mr8Var);
                            break;
                        case 1:
                            mr8 mr8Var2 = new mr8(eVar2, 1, false);
                            mr8Var2.A0();
                            eVar2.showDialog(mr8Var2);
                            break;
                        case 2:
                            mr8 mr8Var3 = new mr8(eVar2, 2, false);
                            mr8Var3.A0();
                            eVar2.showDialog(mr8Var3);
                            break;
                        case 3:
                            mr8 mr8Var4 = new mr8(eVar2, 8, false);
                            mr8Var4.A0();
                            eVar2.showDialog(mr8Var4);
                            break;
                        case 4:
                            mr8 mr8Var5 = new mr8(eVar2, 3, false);
                            mr8Var5.A0();
                            eVar2.showDialog(mr8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            mr8 mr8Var6 = new mr8(eVar2, 4, false);
                            mr8Var6.A0();
                            eVar2.showDialog(mr8Var6);
                            break;
                        case 7:
                            mr8 mr8Var7 = new mr8(eVar2, 5, false);
                            mr8Var7.A0();
                            eVar2.showDialog(mr8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            mr8 mr8Var8 = new mr8(eVar2, 9, false);
                            mr8Var8.A0();
                            eVar2.showDialog(mr8Var8);
                            break;
                        case 10:
                            mr8 mr8Var9 = new mr8(eVar2, 6, false);
                            mr8Var9.A0();
                            eVar2.showDialog(mr8Var9);
                            break;
                        case 11:
                            mr8 mr8Var10 = new mr8(eVar2, 7, false);
                            mr8Var10.A0();
                            eVar2.showDialog(mr8Var10);
                            break;
                        case 12:
                            mr8 mr8Var11 = new mr8(eVar2, 10, false);
                            mr8Var11.A0();
                            eVar2.showDialog(mr8Var11);
                            break;
                        case 13:
                            mr8 mr8Var12 = new mr8(eVar2, 12, false);
                            mr8Var12.A0();
                            eVar2.showDialog(mr8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new zc6());
                            break;
                        case 15:
                            zc6 zc6Var = new zc6();
                            eVar2.presentFragment(zc6Var);
                            zc6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            break;
                        case 17:
                            zc6 zc6Var2 = new zc6();
                            eVar2.presentFragment(zc6Var2);
                            zc6Var2.b0(3);
                            zc6Var2.a0(1);
                            break;
                        case 18:
                            zc6 zc6Var3 = new zc6();
                            eVar2.presentFragment(zc6Var3);
                            zc6Var3.b0(3);
                            zc6Var3.a0(2);
                            break;
                        case 19:
                            zc6 zc6Var4 = new zc6();
                            eVar2.presentFragment(zc6Var4);
                            zc6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            zc6 zc6Var5 = new zc6();
                            eVar2.presentFragment(zc6Var5);
                            zc6Var5.b0(28700);
                            zc6Var5.a0(16388);
                            break;
                        case 22:
                            zc6 zc6Var6 = new zc6();
                            eVar2.presentFragment(zc6Var6);
                            zc6Var6.b0(28700);
                            zc6Var6.a0(8200);
                            break;
                        case 23:
                            zc6 zc6Var7 = new zc6();
                            eVar2.presentFragment(zc6Var7);
                            zc6Var7.b0(28700);
                            zc6Var7.a0(4112);
                            break;
                        case 24:
                            zc6 zc6Var8 = new zc6();
                            eVar2.presentFragment(zc6Var8);
                            zc6Var8.a0(360928);
                            break;
                        case 25:
                            zc6 zc6Var9 = new zc6();
                            eVar2.presentFragment(zc6Var9);
                            zc6Var9.b0(360928);
                            zc6Var9.a0(32);
                            break;
                        case 26:
                            zc6 zc6Var10 = new zc6();
                            eVar2.presentFragment(zc6Var10);
                            zc6Var10.b0(360928);
                            zc6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            break;
                        case 28:
                            zc6 zc6Var11 = new zc6();
                            eVar2.presentFragment(zc6Var11);
                            zc6Var11.b0(360928);
                            zc6Var11.a0(128);
                            break;
                        default:
                            zc6 zc6Var12 = new zc6();
                            eVar2.presentFragment(zc6Var12);
                            zc6Var12.b0(360928);
                            zc6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            wy8Var17 = null;
        }
        if (F(currentAccount, 7)) {
            final byte b97 = 11;
            wy8Var18 = new wy8(811, ag6.L0(2131746698), ag6.L0(2131743825), R.drawable.msg_settings_premium, new Runnable() { // from class: ry8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b97;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            mr8 mr8Var = new mr8(eVar2, 11, false);
                            mr8Var.A0();
                            eVar2.showDialog(mr8Var);
                            break;
                        case 1:
                            mr8 mr8Var2 = new mr8(eVar2, 1, false);
                            mr8Var2.A0();
                            eVar2.showDialog(mr8Var2);
                            break;
                        case 2:
                            mr8 mr8Var3 = new mr8(eVar2, 2, false);
                            mr8Var3.A0();
                            eVar2.showDialog(mr8Var3);
                            break;
                        case 3:
                            mr8 mr8Var4 = new mr8(eVar2, 8, false);
                            mr8Var4.A0();
                            eVar2.showDialog(mr8Var4);
                            break;
                        case 4:
                            mr8 mr8Var5 = new mr8(eVar2, 3, false);
                            mr8Var5.A0();
                            eVar2.showDialog(mr8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            mr8 mr8Var6 = new mr8(eVar2, 4, false);
                            mr8Var6.A0();
                            eVar2.showDialog(mr8Var6);
                            break;
                        case 7:
                            mr8 mr8Var7 = new mr8(eVar2, 5, false);
                            mr8Var7.A0();
                            eVar2.showDialog(mr8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            mr8 mr8Var8 = new mr8(eVar2, 9, false);
                            mr8Var8.A0();
                            eVar2.showDialog(mr8Var8);
                            break;
                        case 10:
                            mr8 mr8Var9 = new mr8(eVar2, 6, false);
                            mr8Var9.A0();
                            eVar2.showDialog(mr8Var9);
                            break;
                        case 11:
                            mr8 mr8Var10 = new mr8(eVar2, 7, false);
                            mr8Var10.A0();
                            eVar2.showDialog(mr8Var10);
                            break;
                        case 12:
                            mr8 mr8Var11 = new mr8(eVar2, 10, false);
                            mr8Var11.A0();
                            eVar2.showDialog(mr8Var11);
                            break;
                        case 13:
                            mr8 mr8Var12 = new mr8(eVar2, 12, false);
                            mr8Var12.A0();
                            eVar2.showDialog(mr8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new zc6());
                            break;
                        case 15:
                            zc6 zc6Var = new zc6();
                            eVar2.presentFragment(zc6Var);
                            zc6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            break;
                        case 17:
                            zc6 zc6Var2 = new zc6();
                            eVar2.presentFragment(zc6Var2);
                            zc6Var2.b0(3);
                            zc6Var2.a0(1);
                            break;
                        case 18:
                            zc6 zc6Var3 = new zc6();
                            eVar2.presentFragment(zc6Var3);
                            zc6Var3.b0(3);
                            zc6Var3.a0(2);
                            break;
                        case 19:
                            zc6 zc6Var4 = new zc6();
                            eVar2.presentFragment(zc6Var4);
                            zc6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            zc6 zc6Var5 = new zc6();
                            eVar2.presentFragment(zc6Var5);
                            zc6Var5.b0(28700);
                            zc6Var5.a0(16388);
                            break;
                        case 22:
                            zc6 zc6Var6 = new zc6();
                            eVar2.presentFragment(zc6Var6);
                            zc6Var6.b0(28700);
                            zc6Var6.a0(8200);
                            break;
                        case 23:
                            zc6 zc6Var7 = new zc6();
                            eVar2.presentFragment(zc6Var7);
                            zc6Var7.b0(28700);
                            zc6Var7.a0(4112);
                            break;
                        case 24:
                            zc6 zc6Var8 = new zc6();
                            eVar2.presentFragment(zc6Var8);
                            zc6Var8.a0(360928);
                            break;
                        case 25:
                            zc6 zc6Var9 = new zc6();
                            eVar2.presentFragment(zc6Var9);
                            zc6Var9.b0(360928);
                            zc6Var9.a0(32);
                            break;
                        case 26:
                            zc6 zc6Var10 = new zc6();
                            eVar2.presentFragment(zc6Var10);
                            zc6Var10.b0(360928);
                            zc6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            break;
                        case 28:
                            zc6 zc6Var11 = new zc6();
                            eVar2.presentFragment(zc6Var11);
                            zc6Var11.b0(360928);
                            zc6Var11.a0(128);
                            break;
                        default:
                            zc6 zc6Var12 = new zc6();
                            eVar2.presentFragment(zc6Var12);
                            zc6Var12.b0(360928);
                            zc6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            wy8Var18 = null;
        }
        if (F(currentAccount, 10)) {
            b2 = 12;
            wy8Var19 = new wy8(812, ag6.L0(2131746696), ag6.L0(2131743825), R.drawable.msg_settings_premium, new Runnable() { // from class: ry8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b2;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            mr8 mr8Var = new mr8(eVar2, 11, false);
                            mr8Var.A0();
                            eVar2.showDialog(mr8Var);
                            break;
                        case 1:
                            mr8 mr8Var2 = new mr8(eVar2, 1, false);
                            mr8Var2.A0();
                            eVar2.showDialog(mr8Var2);
                            break;
                        case 2:
                            mr8 mr8Var3 = new mr8(eVar2, 2, false);
                            mr8Var3.A0();
                            eVar2.showDialog(mr8Var3);
                            break;
                        case 3:
                            mr8 mr8Var4 = new mr8(eVar2, 8, false);
                            mr8Var4.A0();
                            eVar2.showDialog(mr8Var4);
                            break;
                        case 4:
                            mr8 mr8Var5 = new mr8(eVar2, 3, false);
                            mr8Var5.A0();
                            eVar2.showDialog(mr8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            mr8 mr8Var6 = new mr8(eVar2, 4, false);
                            mr8Var6.A0();
                            eVar2.showDialog(mr8Var6);
                            break;
                        case 7:
                            mr8 mr8Var7 = new mr8(eVar2, 5, false);
                            mr8Var7.A0();
                            eVar2.showDialog(mr8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            mr8 mr8Var8 = new mr8(eVar2, 9, false);
                            mr8Var8.A0();
                            eVar2.showDialog(mr8Var8);
                            break;
                        case 10:
                            mr8 mr8Var9 = new mr8(eVar2, 6, false);
                            mr8Var9.A0();
                            eVar2.showDialog(mr8Var9);
                            break;
                        case 11:
                            mr8 mr8Var10 = new mr8(eVar2, 7, false);
                            mr8Var10.A0();
                            eVar2.showDialog(mr8Var10);
                            break;
                        case 12:
                            mr8 mr8Var11 = new mr8(eVar2, 10, false);
                            mr8Var11.A0();
                            eVar2.showDialog(mr8Var11);
                            break;
                        case 13:
                            mr8 mr8Var12 = new mr8(eVar2, 12, false);
                            mr8Var12.A0();
                            eVar2.showDialog(mr8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new zc6());
                            break;
                        case 15:
                            zc6 zc6Var = new zc6();
                            eVar2.presentFragment(zc6Var);
                            zc6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            break;
                        case 17:
                            zc6 zc6Var2 = new zc6();
                            eVar2.presentFragment(zc6Var2);
                            zc6Var2.b0(3);
                            zc6Var2.a0(1);
                            break;
                        case 18:
                            zc6 zc6Var3 = new zc6();
                            eVar2.presentFragment(zc6Var3);
                            zc6Var3.b0(3);
                            zc6Var3.a0(2);
                            break;
                        case 19:
                            zc6 zc6Var4 = new zc6();
                            eVar2.presentFragment(zc6Var4);
                            zc6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            zc6 zc6Var5 = new zc6();
                            eVar2.presentFragment(zc6Var5);
                            zc6Var5.b0(28700);
                            zc6Var5.a0(16388);
                            break;
                        case 22:
                            zc6 zc6Var6 = new zc6();
                            eVar2.presentFragment(zc6Var6);
                            zc6Var6.b0(28700);
                            zc6Var6.a0(8200);
                            break;
                        case 23:
                            zc6 zc6Var7 = new zc6();
                            eVar2.presentFragment(zc6Var7);
                            zc6Var7.b0(28700);
                            zc6Var7.a0(4112);
                            break;
                        case 24:
                            zc6 zc6Var8 = new zc6();
                            eVar2.presentFragment(zc6Var8);
                            zc6Var8.a0(360928);
                            break;
                        case 25:
                            zc6 zc6Var9 = new zc6();
                            eVar2.presentFragment(zc6Var9);
                            zc6Var9.b0(360928);
                            zc6Var9.a0(32);
                            break;
                        case 26:
                            zc6 zc6Var10 = new zc6();
                            eVar2.presentFragment(zc6Var10);
                            zc6Var10.b0(360928);
                            zc6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            break;
                        case 28:
                            zc6 zc6Var11 = new zc6();
                            eVar2.presentFragment(zc6Var11);
                            zc6Var11.b0(360928);
                            zc6Var11.a0(128);
                            break;
                        default:
                            zc6 zc6Var12 = new zc6();
                            eVar2.presentFragment(zc6Var12);
                            zc6Var12.b0(360928);
                            zc6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            b2 = 12;
            wy8Var19 = null;
        }
        if (F(currentAccount, b2)) {
            final byte b98 = 13;
            wy8Var20 = new wy8(813, ag6.L0(2131746680), ag6.L0(2131743825), R.drawable.msg_settings_premium, new Runnable() { // from class: ry8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b98;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            mr8 mr8Var = new mr8(eVar2, 11, false);
                            mr8Var.A0();
                            eVar2.showDialog(mr8Var);
                            break;
                        case 1:
                            mr8 mr8Var2 = new mr8(eVar2, 1, false);
                            mr8Var2.A0();
                            eVar2.showDialog(mr8Var2);
                            break;
                        case 2:
                            mr8 mr8Var3 = new mr8(eVar2, 2, false);
                            mr8Var3.A0();
                            eVar2.showDialog(mr8Var3);
                            break;
                        case 3:
                            mr8 mr8Var4 = new mr8(eVar2, 8, false);
                            mr8Var4.A0();
                            eVar2.showDialog(mr8Var4);
                            break;
                        case 4:
                            mr8 mr8Var5 = new mr8(eVar2, 3, false);
                            mr8Var5.A0();
                            eVar2.showDialog(mr8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            mr8 mr8Var6 = new mr8(eVar2, 4, false);
                            mr8Var6.A0();
                            eVar2.showDialog(mr8Var6);
                            break;
                        case 7:
                            mr8 mr8Var7 = new mr8(eVar2, 5, false);
                            mr8Var7.A0();
                            eVar2.showDialog(mr8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            mr8 mr8Var8 = new mr8(eVar2, 9, false);
                            mr8Var8.A0();
                            eVar2.showDialog(mr8Var8);
                            break;
                        case 10:
                            mr8 mr8Var9 = new mr8(eVar2, 6, false);
                            mr8Var9.A0();
                            eVar2.showDialog(mr8Var9);
                            break;
                        case 11:
                            mr8 mr8Var10 = new mr8(eVar2, 7, false);
                            mr8Var10.A0();
                            eVar2.showDialog(mr8Var10);
                            break;
                        case 12:
                            mr8 mr8Var11 = new mr8(eVar2, 10, false);
                            mr8Var11.A0();
                            eVar2.showDialog(mr8Var11);
                            break;
                        case 13:
                            mr8 mr8Var12 = new mr8(eVar2, 12, false);
                            mr8Var12.A0();
                            eVar2.showDialog(mr8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new zc6());
                            break;
                        case 15:
                            zc6 zc6Var = new zc6();
                            eVar2.presentFragment(zc6Var);
                            zc6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            break;
                        case 17:
                            zc6 zc6Var2 = new zc6();
                            eVar2.presentFragment(zc6Var2);
                            zc6Var2.b0(3);
                            zc6Var2.a0(1);
                            break;
                        case 18:
                            zc6 zc6Var3 = new zc6();
                            eVar2.presentFragment(zc6Var3);
                            zc6Var3.b0(3);
                            zc6Var3.a0(2);
                            break;
                        case 19:
                            zc6 zc6Var4 = new zc6();
                            eVar2.presentFragment(zc6Var4);
                            zc6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            zc6 zc6Var5 = new zc6();
                            eVar2.presentFragment(zc6Var5);
                            zc6Var5.b0(28700);
                            zc6Var5.a0(16388);
                            break;
                        case 22:
                            zc6 zc6Var6 = new zc6();
                            eVar2.presentFragment(zc6Var6);
                            zc6Var6.b0(28700);
                            zc6Var6.a0(8200);
                            break;
                        case 23:
                            zc6 zc6Var7 = new zc6();
                            eVar2.presentFragment(zc6Var7);
                            zc6Var7.b0(28700);
                            zc6Var7.a0(4112);
                            break;
                        case 24:
                            zc6 zc6Var8 = new zc6();
                            eVar2.presentFragment(zc6Var8);
                            zc6Var8.a0(360928);
                            break;
                        case 25:
                            zc6 zc6Var9 = new zc6();
                            eVar2.presentFragment(zc6Var9);
                            zc6Var9.b0(360928);
                            zc6Var9.a0(32);
                            break;
                        case 26:
                            zc6 zc6Var10 = new zc6();
                            eVar2.presentFragment(zc6Var10);
                            zc6Var10.b0(360928);
                            zc6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            break;
                        case 28:
                            zc6 zc6Var11 = new zc6();
                            eVar2.presentFragment(zc6Var11);
                            zc6Var11.b0(360928);
                            zc6Var11.a0(128);
                            break;
                        default:
                            zc6 zc6Var12 = new zc6();
                            eVar2.presentFragment(zc6Var12);
                            zc6Var12.b0(360928);
                            zc6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            wy8Var20 = null;
        }
        final byte b99 = 14;
        wy8 wy8Var134 = new wy8(900, ag6.L0(2131746742), null, R.drawable.msg2_battery, new Runnable() { // from class: ry8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b99;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        mr8 mr8Var = new mr8(eVar2, 11, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                    case 1:
                        mr8 mr8Var2 = new mr8(eVar2, 1, false);
                        mr8Var2.A0();
                        eVar2.showDialog(mr8Var2);
                        break;
                    case 2:
                        mr8 mr8Var3 = new mr8(eVar2, 2, false);
                        mr8Var3.A0();
                        eVar2.showDialog(mr8Var3);
                        break;
                    case 3:
                        mr8 mr8Var4 = new mr8(eVar2, 8, false);
                        mr8Var4.A0();
                        eVar2.showDialog(mr8Var4);
                        break;
                    case 4:
                        mr8 mr8Var5 = new mr8(eVar2, 3, false);
                        mr8Var5.A0();
                        eVar2.showDialog(mr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        mr8 mr8Var6 = new mr8(eVar2, 4, false);
                        mr8Var6.A0();
                        eVar2.showDialog(mr8Var6);
                        break;
                    case 7:
                        mr8 mr8Var7 = new mr8(eVar2, 5, false);
                        mr8Var7.A0();
                        eVar2.showDialog(mr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        mr8 mr8Var8 = new mr8(eVar2, 9, false);
                        mr8Var8.A0();
                        eVar2.showDialog(mr8Var8);
                        break;
                    case 10:
                        mr8 mr8Var9 = new mr8(eVar2, 6, false);
                        mr8Var9.A0();
                        eVar2.showDialog(mr8Var9);
                        break;
                    case 11:
                        mr8 mr8Var10 = new mr8(eVar2, 7, false);
                        mr8Var10.A0();
                        eVar2.showDialog(mr8Var10);
                        break;
                    case 12:
                        mr8 mr8Var11 = new mr8(eVar2, 10, false);
                        mr8Var11.A0();
                        eVar2.showDialog(mr8Var11);
                        break;
                    case 13:
                        mr8 mr8Var12 = new mr8(eVar2, 12, false);
                        mr8Var12.A0();
                        eVar2.showDialog(mr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new zc6());
                        break;
                    case 15:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.b0(3);
                        zc6Var2.a0(1);
                        break;
                    case 18:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.b0(3);
                        zc6Var3.a0(2);
                        break;
                    case 19:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        zc6Var5.b0(28700);
                        zc6Var5.a0(16388);
                        break;
                    case 22:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(28700);
                        zc6Var6.a0(8200);
                        break;
                    case 23:
                        zc6 zc6Var7 = new zc6();
                        eVar2.presentFragment(zc6Var7);
                        zc6Var7.b0(28700);
                        zc6Var7.a0(4112);
                        break;
                    case 24:
                        zc6 zc6Var8 = new zc6();
                        eVar2.presentFragment(zc6Var8);
                        zc6Var8.a0(360928);
                        break;
                    case 25:
                        zc6 zc6Var9 = new zc6();
                        eVar2.presentFragment(zc6Var9);
                        zc6Var9.b0(360928);
                        zc6Var9.a0(32);
                        break;
                    case 26:
                        zc6 zc6Var10 = new zc6();
                        eVar2.presentFragment(zc6Var10);
                        zc6Var10.b0(360928);
                        zc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        zc6 zc6Var11 = new zc6();
                        eVar2.presentFragment(zc6Var11);
                        zc6Var11.b0(360928);
                        zc6Var11.a0(128);
                        break;
                    default:
                        zc6 zc6Var12 = new zc6();
                        eVar2.presentFragment(zc6Var12);
                        zc6Var12.b0(360928);
                        zc6Var12.a0(256);
                        break;
                }
            }
        });
        wy8Var134.h = "tg://settings/power-saving";
        final byte b100 = 15;
        wy8 wy8Var135 = new wy8(901, ag6.L0(2131748593), ag6.L0(2131746742), R.drawable.msg2_battery, new Runnable() { // from class: ry8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b100;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        mr8 mr8Var = new mr8(eVar2, 11, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                    case 1:
                        mr8 mr8Var2 = new mr8(eVar2, 1, false);
                        mr8Var2.A0();
                        eVar2.showDialog(mr8Var2);
                        break;
                    case 2:
                        mr8 mr8Var3 = new mr8(eVar2, 2, false);
                        mr8Var3.A0();
                        eVar2.showDialog(mr8Var3);
                        break;
                    case 3:
                        mr8 mr8Var4 = new mr8(eVar2, 8, false);
                        mr8Var4.A0();
                        eVar2.showDialog(mr8Var4);
                        break;
                    case 4:
                        mr8 mr8Var5 = new mr8(eVar2, 3, false);
                        mr8Var5.A0();
                        eVar2.showDialog(mr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        mr8 mr8Var6 = new mr8(eVar2, 4, false);
                        mr8Var6.A0();
                        eVar2.showDialog(mr8Var6);
                        break;
                    case 7:
                        mr8 mr8Var7 = new mr8(eVar2, 5, false);
                        mr8Var7.A0();
                        eVar2.showDialog(mr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        mr8 mr8Var8 = new mr8(eVar2, 9, false);
                        mr8Var8.A0();
                        eVar2.showDialog(mr8Var8);
                        break;
                    case 10:
                        mr8 mr8Var9 = new mr8(eVar2, 6, false);
                        mr8Var9.A0();
                        eVar2.showDialog(mr8Var9);
                        break;
                    case 11:
                        mr8 mr8Var10 = new mr8(eVar2, 7, false);
                        mr8Var10.A0();
                        eVar2.showDialog(mr8Var10);
                        break;
                    case 12:
                        mr8 mr8Var11 = new mr8(eVar2, 10, false);
                        mr8Var11.A0();
                        eVar2.showDialog(mr8Var11);
                        break;
                    case 13:
                        mr8 mr8Var12 = new mr8(eVar2, 12, false);
                        mr8Var12.A0();
                        eVar2.showDialog(mr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new zc6());
                        break;
                    case 15:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.b0(3);
                        zc6Var2.a0(1);
                        break;
                    case 18:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.b0(3);
                        zc6Var3.a0(2);
                        break;
                    case 19:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        zc6Var5.b0(28700);
                        zc6Var5.a0(16388);
                        break;
                    case 22:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(28700);
                        zc6Var6.a0(8200);
                        break;
                    case 23:
                        zc6 zc6Var7 = new zc6();
                        eVar2.presentFragment(zc6Var7);
                        zc6Var7.b0(28700);
                        zc6Var7.a0(4112);
                        break;
                    case 24:
                        zc6 zc6Var8 = new zc6();
                        eVar2.presentFragment(zc6Var8);
                        zc6Var8.a0(360928);
                        break;
                    case 25:
                        zc6 zc6Var9 = new zc6();
                        eVar2.presentFragment(zc6Var9);
                        zc6Var9.b0(360928);
                        zc6Var9.a0(32);
                        break;
                    case 26:
                        zc6 zc6Var10 = new zc6();
                        eVar2.presentFragment(zc6Var10);
                        zc6Var10.b0(360928);
                        zc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        zc6 zc6Var11 = new zc6();
                        eVar2.presentFragment(zc6Var11);
                        zc6Var11.b0(360928);
                        zc6Var11.a0(128);
                        break;
                    default:
                        zc6 zc6Var12 = new zc6();
                        eVar2.presentFragment(zc6Var12);
                        zc6Var12.b0(360928);
                        zc6Var12.a0(256);
                        break;
                }
            }
        });
        wy8Var135.h = "tg://settings/power-saving/stickers";
        final byte b101 = 17;
        wy8 wy8Var136 = new wy8(902, ag6.L0(2131748605), null, ag6.L0(2131746742), ag6.L0(2131748593), R.drawable.msg2_battery, new Runnable() { // from class: ry8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b101;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        mr8 mr8Var = new mr8(eVar2, 11, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                    case 1:
                        mr8 mr8Var2 = new mr8(eVar2, 1, false);
                        mr8Var2.A0();
                        eVar2.showDialog(mr8Var2);
                        break;
                    case 2:
                        mr8 mr8Var3 = new mr8(eVar2, 2, false);
                        mr8Var3.A0();
                        eVar2.showDialog(mr8Var3);
                        break;
                    case 3:
                        mr8 mr8Var4 = new mr8(eVar2, 8, false);
                        mr8Var4.A0();
                        eVar2.showDialog(mr8Var4);
                        break;
                    case 4:
                        mr8 mr8Var5 = new mr8(eVar2, 3, false);
                        mr8Var5.A0();
                        eVar2.showDialog(mr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        mr8 mr8Var6 = new mr8(eVar2, 4, false);
                        mr8Var6.A0();
                        eVar2.showDialog(mr8Var6);
                        break;
                    case 7:
                        mr8 mr8Var7 = new mr8(eVar2, 5, false);
                        mr8Var7.A0();
                        eVar2.showDialog(mr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        mr8 mr8Var8 = new mr8(eVar2, 9, false);
                        mr8Var8.A0();
                        eVar2.showDialog(mr8Var8);
                        break;
                    case 10:
                        mr8 mr8Var9 = new mr8(eVar2, 6, false);
                        mr8Var9.A0();
                        eVar2.showDialog(mr8Var9);
                        break;
                    case 11:
                        mr8 mr8Var10 = new mr8(eVar2, 7, false);
                        mr8Var10.A0();
                        eVar2.showDialog(mr8Var10);
                        break;
                    case 12:
                        mr8 mr8Var11 = new mr8(eVar2, 10, false);
                        mr8Var11.A0();
                        eVar2.showDialog(mr8Var11);
                        break;
                    case 13:
                        mr8 mr8Var12 = new mr8(eVar2, 12, false);
                        mr8Var12.A0();
                        eVar2.showDialog(mr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new zc6());
                        break;
                    case 15:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.b0(3);
                        zc6Var2.a0(1);
                        break;
                    case 18:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.b0(3);
                        zc6Var3.a0(2);
                        break;
                    case 19:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        zc6Var5.b0(28700);
                        zc6Var5.a0(16388);
                        break;
                    case 22:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(28700);
                        zc6Var6.a0(8200);
                        break;
                    case 23:
                        zc6 zc6Var7 = new zc6();
                        eVar2.presentFragment(zc6Var7);
                        zc6Var7.b0(28700);
                        zc6Var7.a0(4112);
                        break;
                    case 24:
                        zc6 zc6Var8 = new zc6();
                        eVar2.presentFragment(zc6Var8);
                        zc6Var8.a0(360928);
                        break;
                    case 25:
                        zc6 zc6Var9 = new zc6();
                        eVar2.presentFragment(zc6Var9);
                        zc6Var9.b0(360928);
                        zc6Var9.a0(32);
                        break;
                    case 26:
                        zc6 zc6Var10 = new zc6();
                        eVar2.presentFragment(zc6Var10);
                        zc6Var10.b0(360928);
                        zc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        zc6 zc6Var11 = new zc6();
                        eVar2.presentFragment(zc6Var11);
                        zc6Var11.b0(360928);
                        zc6Var11.a0(128);
                        break;
                    default:
                        zc6 zc6Var12 = new zc6();
                        eVar2.presentFragment(zc6Var12);
                        zc6Var12.b0(360928);
                        zc6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b102 = 18;
        wy8 wy8Var137 = new wy8(903, ag6.L0(2131748607), null, ag6.L0(2131746742), ag6.L0(2131748593), R.drawable.msg2_battery, new Runnable() { // from class: ry8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b102;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        mr8 mr8Var = new mr8(eVar2, 11, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                    case 1:
                        mr8 mr8Var2 = new mr8(eVar2, 1, false);
                        mr8Var2.A0();
                        eVar2.showDialog(mr8Var2);
                        break;
                    case 2:
                        mr8 mr8Var3 = new mr8(eVar2, 2, false);
                        mr8Var3.A0();
                        eVar2.showDialog(mr8Var3);
                        break;
                    case 3:
                        mr8 mr8Var4 = new mr8(eVar2, 8, false);
                        mr8Var4.A0();
                        eVar2.showDialog(mr8Var4);
                        break;
                    case 4:
                        mr8 mr8Var5 = new mr8(eVar2, 3, false);
                        mr8Var5.A0();
                        eVar2.showDialog(mr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        mr8 mr8Var6 = new mr8(eVar2, 4, false);
                        mr8Var6.A0();
                        eVar2.showDialog(mr8Var6);
                        break;
                    case 7:
                        mr8 mr8Var7 = new mr8(eVar2, 5, false);
                        mr8Var7.A0();
                        eVar2.showDialog(mr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        mr8 mr8Var8 = new mr8(eVar2, 9, false);
                        mr8Var8.A0();
                        eVar2.showDialog(mr8Var8);
                        break;
                    case 10:
                        mr8 mr8Var9 = new mr8(eVar2, 6, false);
                        mr8Var9.A0();
                        eVar2.showDialog(mr8Var9);
                        break;
                    case 11:
                        mr8 mr8Var10 = new mr8(eVar2, 7, false);
                        mr8Var10.A0();
                        eVar2.showDialog(mr8Var10);
                        break;
                    case 12:
                        mr8 mr8Var11 = new mr8(eVar2, 10, false);
                        mr8Var11.A0();
                        eVar2.showDialog(mr8Var11);
                        break;
                    case 13:
                        mr8 mr8Var12 = new mr8(eVar2, 12, false);
                        mr8Var12.A0();
                        eVar2.showDialog(mr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new zc6());
                        break;
                    case 15:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.b0(3);
                        zc6Var2.a0(1);
                        break;
                    case 18:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.b0(3);
                        zc6Var3.a0(2);
                        break;
                    case 19:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        zc6Var5.b0(28700);
                        zc6Var5.a0(16388);
                        break;
                    case 22:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(28700);
                        zc6Var6.a0(8200);
                        break;
                    case 23:
                        zc6 zc6Var7 = new zc6();
                        eVar2.presentFragment(zc6Var7);
                        zc6Var7.b0(28700);
                        zc6Var7.a0(4112);
                        break;
                    case 24:
                        zc6 zc6Var8 = new zc6();
                        eVar2.presentFragment(zc6Var8);
                        zc6Var8.a0(360928);
                        break;
                    case 25:
                        zc6 zc6Var9 = new zc6();
                        eVar2.presentFragment(zc6Var9);
                        zc6Var9.b0(360928);
                        zc6Var9.a0(32);
                        break;
                    case 26:
                        zc6 zc6Var10 = new zc6();
                        eVar2.presentFragment(zc6Var10);
                        zc6Var10.b0(360928);
                        zc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        zc6 zc6Var11 = new zc6();
                        eVar2.presentFragment(zc6Var11);
                        zc6Var11.b0(360928);
                        zc6Var11.a0(128);
                        break;
                    default:
                        zc6 zc6Var12 = new zc6();
                        eVar2.presentFragment(zc6Var12);
                        zc6Var12.b0(360928);
                        zc6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b103 = 19;
        wy8 wy8Var138 = new wy8(904, ag6.L0(2131748598), ag6.L0(2131746742), R.drawable.msg2_battery, new Runnable() { // from class: ry8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b103;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        mr8 mr8Var = new mr8(eVar2, 11, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                    case 1:
                        mr8 mr8Var2 = new mr8(eVar2, 1, false);
                        mr8Var2.A0();
                        eVar2.showDialog(mr8Var2);
                        break;
                    case 2:
                        mr8 mr8Var3 = new mr8(eVar2, 2, false);
                        mr8Var3.A0();
                        eVar2.showDialog(mr8Var3);
                        break;
                    case 3:
                        mr8 mr8Var4 = new mr8(eVar2, 8, false);
                        mr8Var4.A0();
                        eVar2.showDialog(mr8Var4);
                        break;
                    case 4:
                        mr8 mr8Var5 = new mr8(eVar2, 3, false);
                        mr8Var5.A0();
                        eVar2.showDialog(mr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        mr8 mr8Var6 = new mr8(eVar2, 4, false);
                        mr8Var6.A0();
                        eVar2.showDialog(mr8Var6);
                        break;
                    case 7:
                        mr8 mr8Var7 = new mr8(eVar2, 5, false);
                        mr8Var7.A0();
                        eVar2.showDialog(mr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        mr8 mr8Var8 = new mr8(eVar2, 9, false);
                        mr8Var8.A0();
                        eVar2.showDialog(mr8Var8);
                        break;
                    case 10:
                        mr8 mr8Var9 = new mr8(eVar2, 6, false);
                        mr8Var9.A0();
                        eVar2.showDialog(mr8Var9);
                        break;
                    case 11:
                        mr8 mr8Var10 = new mr8(eVar2, 7, false);
                        mr8Var10.A0();
                        eVar2.showDialog(mr8Var10);
                        break;
                    case 12:
                        mr8 mr8Var11 = new mr8(eVar2, 10, false);
                        mr8Var11.A0();
                        eVar2.showDialog(mr8Var11);
                        break;
                    case 13:
                        mr8 mr8Var12 = new mr8(eVar2, 12, false);
                        mr8Var12.A0();
                        eVar2.showDialog(mr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new zc6());
                        break;
                    case 15:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.b0(3);
                        zc6Var2.a0(1);
                        break;
                    case 18:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.b0(3);
                        zc6Var3.a0(2);
                        break;
                    case 19:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        zc6Var5.b0(28700);
                        zc6Var5.a0(16388);
                        break;
                    case 22:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(28700);
                        zc6Var6.a0(8200);
                        break;
                    case 23:
                        zc6 zc6Var7 = new zc6();
                        eVar2.presentFragment(zc6Var7);
                        zc6Var7.b0(28700);
                        zc6Var7.a0(4112);
                        break;
                    case 24:
                        zc6 zc6Var8 = new zc6();
                        eVar2.presentFragment(zc6Var8);
                        zc6Var8.a0(360928);
                        break;
                    case 25:
                        zc6 zc6Var9 = new zc6();
                        eVar2.presentFragment(zc6Var9);
                        zc6Var9.b0(360928);
                        zc6Var9.a0(32);
                        break;
                    case 26:
                        zc6 zc6Var10 = new zc6();
                        eVar2.presentFragment(zc6Var10);
                        zc6Var10.b0(360928);
                        zc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        zc6 zc6Var11 = new zc6();
                        eVar2.presentFragment(zc6Var11);
                        zc6Var11.b0(360928);
                        zc6Var11.a0(128);
                        break;
                    default:
                        zc6 zc6Var12 = new zc6();
                        eVar2.presentFragment(zc6Var12);
                        zc6Var12.b0(360928);
                        zc6Var12.a0(256);
                        break;
                }
            }
        });
        wy8Var138.h = "tg://settings/power-saving/emoji";
        final byte b104 = 21;
        wy8 wy8Var139 = new wy8(905, ag6.L0(2131748605), null, ag6.L0(2131746742), ag6.L0(2131748598), R.drawable.msg2_battery, new Runnable() { // from class: ry8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b104;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        mr8 mr8Var = new mr8(eVar2, 11, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                    case 1:
                        mr8 mr8Var2 = new mr8(eVar2, 1, false);
                        mr8Var2.A0();
                        eVar2.showDialog(mr8Var2);
                        break;
                    case 2:
                        mr8 mr8Var3 = new mr8(eVar2, 2, false);
                        mr8Var3.A0();
                        eVar2.showDialog(mr8Var3);
                        break;
                    case 3:
                        mr8 mr8Var4 = new mr8(eVar2, 8, false);
                        mr8Var4.A0();
                        eVar2.showDialog(mr8Var4);
                        break;
                    case 4:
                        mr8 mr8Var5 = new mr8(eVar2, 3, false);
                        mr8Var5.A0();
                        eVar2.showDialog(mr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        mr8 mr8Var6 = new mr8(eVar2, 4, false);
                        mr8Var6.A0();
                        eVar2.showDialog(mr8Var6);
                        break;
                    case 7:
                        mr8 mr8Var7 = new mr8(eVar2, 5, false);
                        mr8Var7.A0();
                        eVar2.showDialog(mr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        mr8 mr8Var8 = new mr8(eVar2, 9, false);
                        mr8Var8.A0();
                        eVar2.showDialog(mr8Var8);
                        break;
                    case 10:
                        mr8 mr8Var9 = new mr8(eVar2, 6, false);
                        mr8Var9.A0();
                        eVar2.showDialog(mr8Var9);
                        break;
                    case 11:
                        mr8 mr8Var10 = new mr8(eVar2, 7, false);
                        mr8Var10.A0();
                        eVar2.showDialog(mr8Var10);
                        break;
                    case 12:
                        mr8 mr8Var11 = new mr8(eVar2, 10, false);
                        mr8Var11.A0();
                        eVar2.showDialog(mr8Var11);
                        break;
                    case 13:
                        mr8 mr8Var12 = new mr8(eVar2, 12, false);
                        mr8Var12.A0();
                        eVar2.showDialog(mr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new zc6());
                        break;
                    case 15:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.b0(3);
                        zc6Var2.a0(1);
                        break;
                    case 18:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.b0(3);
                        zc6Var3.a0(2);
                        break;
                    case 19:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        zc6Var5.b0(28700);
                        zc6Var5.a0(16388);
                        break;
                    case 22:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(28700);
                        zc6Var6.a0(8200);
                        break;
                    case 23:
                        zc6 zc6Var7 = new zc6();
                        eVar2.presentFragment(zc6Var7);
                        zc6Var7.b0(28700);
                        zc6Var7.a0(4112);
                        break;
                    case 24:
                        zc6 zc6Var8 = new zc6();
                        eVar2.presentFragment(zc6Var8);
                        zc6Var8.a0(360928);
                        break;
                    case 25:
                        zc6 zc6Var9 = new zc6();
                        eVar2.presentFragment(zc6Var9);
                        zc6Var9.b0(360928);
                        zc6Var9.a0(32);
                        break;
                    case 26:
                        zc6 zc6Var10 = new zc6();
                        eVar2.presentFragment(zc6Var10);
                        zc6Var10.b0(360928);
                        zc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        zc6 zc6Var11 = new zc6();
                        eVar2.presentFragment(zc6Var11);
                        zc6Var11.b0(360928);
                        zc6Var11.a0(128);
                        break;
                    default:
                        zc6 zc6Var12 = new zc6();
                        eVar2.presentFragment(zc6Var12);
                        zc6Var12.b0(360928);
                        zc6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b105 = 22;
        wy8 wy8Var140 = new wy8(906, ag6.L0(2131748604), null, ag6.L0(2131746742), ag6.L0(2131748598), R.drawable.msg2_battery, new Runnable() { // from class: ry8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b105;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        mr8 mr8Var = new mr8(eVar2, 11, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                    case 1:
                        mr8 mr8Var2 = new mr8(eVar2, 1, false);
                        mr8Var2.A0();
                        eVar2.showDialog(mr8Var2);
                        break;
                    case 2:
                        mr8 mr8Var3 = new mr8(eVar2, 2, false);
                        mr8Var3.A0();
                        eVar2.showDialog(mr8Var3);
                        break;
                    case 3:
                        mr8 mr8Var4 = new mr8(eVar2, 8, false);
                        mr8Var4.A0();
                        eVar2.showDialog(mr8Var4);
                        break;
                    case 4:
                        mr8 mr8Var5 = new mr8(eVar2, 3, false);
                        mr8Var5.A0();
                        eVar2.showDialog(mr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        mr8 mr8Var6 = new mr8(eVar2, 4, false);
                        mr8Var6.A0();
                        eVar2.showDialog(mr8Var6);
                        break;
                    case 7:
                        mr8 mr8Var7 = new mr8(eVar2, 5, false);
                        mr8Var7.A0();
                        eVar2.showDialog(mr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        mr8 mr8Var8 = new mr8(eVar2, 9, false);
                        mr8Var8.A0();
                        eVar2.showDialog(mr8Var8);
                        break;
                    case 10:
                        mr8 mr8Var9 = new mr8(eVar2, 6, false);
                        mr8Var9.A0();
                        eVar2.showDialog(mr8Var9);
                        break;
                    case 11:
                        mr8 mr8Var10 = new mr8(eVar2, 7, false);
                        mr8Var10.A0();
                        eVar2.showDialog(mr8Var10);
                        break;
                    case 12:
                        mr8 mr8Var11 = new mr8(eVar2, 10, false);
                        mr8Var11.A0();
                        eVar2.showDialog(mr8Var11);
                        break;
                    case 13:
                        mr8 mr8Var12 = new mr8(eVar2, 12, false);
                        mr8Var12.A0();
                        eVar2.showDialog(mr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new zc6());
                        break;
                    case 15:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.b0(3);
                        zc6Var2.a0(1);
                        break;
                    case 18:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.b0(3);
                        zc6Var3.a0(2);
                        break;
                    case 19:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        zc6Var5.b0(28700);
                        zc6Var5.a0(16388);
                        break;
                    case 22:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(28700);
                        zc6Var6.a0(8200);
                        break;
                    case 23:
                        zc6 zc6Var7 = new zc6();
                        eVar2.presentFragment(zc6Var7);
                        zc6Var7.b0(28700);
                        zc6Var7.a0(4112);
                        break;
                    case 24:
                        zc6 zc6Var8 = new zc6();
                        eVar2.presentFragment(zc6Var8);
                        zc6Var8.a0(360928);
                        break;
                    case 25:
                        zc6 zc6Var9 = new zc6();
                        eVar2.presentFragment(zc6Var9);
                        zc6Var9.b0(360928);
                        zc6Var9.a0(32);
                        break;
                    case 26:
                        zc6 zc6Var10 = new zc6();
                        eVar2.presentFragment(zc6Var10);
                        zc6Var10.b0(360928);
                        zc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        zc6 zc6Var11 = new zc6();
                        eVar2.presentFragment(zc6Var11);
                        zc6Var11.b0(360928);
                        zc6Var11.a0(128);
                        break;
                    default:
                        zc6 zc6Var12 = new zc6();
                        eVar2.presentFragment(zc6Var12);
                        zc6Var12.b0(360928);
                        zc6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b106 = 23;
        wy8 wy8Var141 = new wy8(907, ag6.L0(2131748607), null, ag6.L0(2131746742), ag6.L0(2131748598), R.drawable.msg2_battery, new Runnable() { // from class: ry8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b106;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        mr8 mr8Var = new mr8(eVar2, 11, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                    case 1:
                        mr8 mr8Var2 = new mr8(eVar2, 1, false);
                        mr8Var2.A0();
                        eVar2.showDialog(mr8Var2);
                        break;
                    case 2:
                        mr8 mr8Var3 = new mr8(eVar2, 2, false);
                        mr8Var3.A0();
                        eVar2.showDialog(mr8Var3);
                        break;
                    case 3:
                        mr8 mr8Var4 = new mr8(eVar2, 8, false);
                        mr8Var4.A0();
                        eVar2.showDialog(mr8Var4);
                        break;
                    case 4:
                        mr8 mr8Var5 = new mr8(eVar2, 3, false);
                        mr8Var5.A0();
                        eVar2.showDialog(mr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        mr8 mr8Var6 = new mr8(eVar2, 4, false);
                        mr8Var6.A0();
                        eVar2.showDialog(mr8Var6);
                        break;
                    case 7:
                        mr8 mr8Var7 = new mr8(eVar2, 5, false);
                        mr8Var7.A0();
                        eVar2.showDialog(mr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        mr8 mr8Var8 = new mr8(eVar2, 9, false);
                        mr8Var8.A0();
                        eVar2.showDialog(mr8Var8);
                        break;
                    case 10:
                        mr8 mr8Var9 = new mr8(eVar2, 6, false);
                        mr8Var9.A0();
                        eVar2.showDialog(mr8Var9);
                        break;
                    case 11:
                        mr8 mr8Var10 = new mr8(eVar2, 7, false);
                        mr8Var10.A0();
                        eVar2.showDialog(mr8Var10);
                        break;
                    case 12:
                        mr8 mr8Var11 = new mr8(eVar2, 10, false);
                        mr8Var11.A0();
                        eVar2.showDialog(mr8Var11);
                        break;
                    case 13:
                        mr8 mr8Var12 = new mr8(eVar2, 12, false);
                        mr8Var12.A0();
                        eVar2.showDialog(mr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new zc6());
                        break;
                    case 15:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.b0(3);
                        zc6Var2.a0(1);
                        break;
                    case 18:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.b0(3);
                        zc6Var3.a0(2);
                        break;
                    case 19:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        zc6Var5.b0(28700);
                        zc6Var5.a0(16388);
                        break;
                    case 22:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(28700);
                        zc6Var6.a0(8200);
                        break;
                    case 23:
                        zc6 zc6Var7 = new zc6();
                        eVar2.presentFragment(zc6Var7);
                        zc6Var7.b0(28700);
                        zc6Var7.a0(4112);
                        break;
                    case 24:
                        zc6 zc6Var8 = new zc6();
                        eVar2.presentFragment(zc6Var8);
                        zc6Var8.a0(360928);
                        break;
                    case 25:
                        zc6 zc6Var9 = new zc6();
                        eVar2.presentFragment(zc6Var9);
                        zc6Var9.b0(360928);
                        zc6Var9.a0(32);
                        break;
                    case 26:
                        zc6 zc6Var10 = new zc6();
                        eVar2.presentFragment(zc6Var10);
                        zc6Var10.b0(360928);
                        zc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        zc6 zc6Var11 = new zc6();
                        eVar2.presentFragment(zc6Var11);
                        zc6Var11.b0(360928);
                        zc6Var11.a0(128);
                        break;
                    default:
                        zc6 zc6Var12 = new zc6();
                        eVar2.presentFragment(zc6Var12);
                        zc6Var12.b0(360928);
                        zc6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b107 = 24;
        wy8 wy8Var142 = new wy8(908, ag6.L0(2131748599), ag6.L0(2131746742), R.drawable.msg2_battery, new Runnable() { // from class: ry8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b107;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        mr8 mr8Var = new mr8(eVar2, 11, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                    case 1:
                        mr8 mr8Var2 = new mr8(eVar2, 1, false);
                        mr8Var2.A0();
                        eVar2.showDialog(mr8Var2);
                        break;
                    case 2:
                        mr8 mr8Var3 = new mr8(eVar2, 2, false);
                        mr8Var3.A0();
                        eVar2.showDialog(mr8Var3);
                        break;
                    case 3:
                        mr8 mr8Var4 = new mr8(eVar2, 8, false);
                        mr8Var4.A0();
                        eVar2.showDialog(mr8Var4);
                        break;
                    case 4:
                        mr8 mr8Var5 = new mr8(eVar2, 3, false);
                        mr8Var5.A0();
                        eVar2.showDialog(mr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        mr8 mr8Var6 = new mr8(eVar2, 4, false);
                        mr8Var6.A0();
                        eVar2.showDialog(mr8Var6);
                        break;
                    case 7:
                        mr8 mr8Var7 = new mr8(eVar2, 5, false);
                        mr8Var7.A0();
                        eVar2.showDialog(mr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        mr8 mr8Var8 = new mr8(eVar2, 9, false);
                        mr8Var8.A0();
                        eVar2.showDialog(mr8Var8);
                        break;
                    case 10:
                        mr8 mr8Var9 = new mr8(eVar2, 6, false);
                        mr8Var9.A0();
                        eVar2.showDialog(mr8Var9);
                        break;
                    case 11:
                        mr8 mr8Var10 = new mr8(eVar2, 7, false);
                        mr8Var10.A0();
                        eVar2.showDialog(mr8Var10);
                        break;
                    case 12:
                        mr8 mr8Var11 = new mr8(eVar2, 10, false);
                        mr8Var11.A0();
                        eVar2.showDialog(mr8Var11);
                        break;
                    case 13:
                        mr8 mr8Var12 = new mr8(eVar2, 12, false);
                        mr8Var12.A0();
                        eVar2.showDialog(mr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new zc6());
                        break;
                    case 15:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.b0(3);
                        zc6Var2.a0(1);
                        break;
                    case 18:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.b0(3);
                        zc6Var3.a0(2);
                        break;
                    case 19:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        zc6Var5.b0(28700);
                        zc6Var5.a0(16388);
                        break;
                    case 22:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(28700);
                        zc6Var6.a0(8200);
                        break;
                    case 23:
                        zc6 zc6Var7 = new zc6();
                        eVar2.presentFragment(zc6Var7);
                        zc6Var7.b0(28700);
                        zc6Var7.a0(4112);
                        break;
                    case 24:
                        zc6 zc6Var8 = new zc6();
                        eVar2.presentFragment(zc6Var8);
                        zc6Var8.a0(360928);
                        break;
                    case 25:
                        zc6 zc6Var9 = new zc6();
                        eVar2.presentFragment(zc6Var9);
                        zc6Var9.b0(360928);
                        zc6Var9.a0(32);
                        break;
                    case 26:
                        zc6 zc6Var10 = new zc6();
                        eVar2.presentFragment(zc6Var10);
                        zc6Var10.b0(360928);
                        zc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        zc6 zc6Var11 = new zc6();
                        eVar2.presentFragment(zc6Var11);
                        zc6Var11.b0(360928);
                        zc6Var11.a0(128);
                        break;
                    default:
                        zc6 zc6Var12 = new zc6();
                        eVar2.presentFragment(zc6Var12);
                        zc6Var12.b0(360928);
                        zc6Var12.a0(256);
                        break;
                }
            }
        });
        wy8Var142.h = "tg://settings/power-saving/effects";
        final byte b108 = 25;
        wy8 wy8Var143 = new wy8(909, ag6.L0(2131748602), null, ag6.L0(2131746742), ag6.L0(2131748599), R.drawable.msg2_battery, new Runnable() { // from class: ry8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b108;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        mr8 mr8Var = new mr8(eVar2, 11, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                    case 1:
                        mr8 mr8Var2 = new mr8(eVar2, 1, false);
                        mr8Var2.A0();
                        eVar2.showDialog(mr8Var2);
                        break;
                    case 2:
                        mr8 mr8Var3 = new mr8(eVar2, 2, false);
                        mr8Var3.A0();
                        eVar2.showDialog(mr8Var3);
                        break;
                    case 3:
                        mr8 mr8Var4 = new mr8(eVar2, 8, false);
                        mr8Var4.A0();
                        eVar2.showDialog(mr8Var4);
                        break;
                    case 4:
                        mr8 mr8Var5 = new mr8(eVar2, 3, false);
                        mr8Var5.A0();
                        eVar2.showDialog(mr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        mr8 mr8Var6 = new mr8(eVar2, 4, false);
                        mr8Var6.A0();
                        eVar2.showDialog(mr8Var6);
                        break;
                    case 7:
                        mr8 mr8Var7 = new mr8(eVar2, 5, false);
                        mr8Var7.A0();
                        eVar2.showDialog(mr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        mr8 mr8Var8 = new mr8(eVar2, 9, false);
                        mr8Var8.A0();
                        eVar2.showDialog(mr8Var8);
                        break;
                    case 10:
                        mr8 mr8Var9 = new mr8(eVar2, 6, false);
                        mr8Var9.A0();
                        eVar2.showDialog(mr8Var9);
                        break;
                    case 11:
                        mr8 mr8Var10 = new mr8(eVar2, 7, false);
                        mr8Var10.A0();
                        eVar2.showDialog(mr8Var10);
                        break;
                    case 12:
                        mr8 mr8Var11 = new mr8(eVar2, 10, false);
                        mr8Var11.A0();
                        eVar2.showDialog(mr8Var11);
                        break;
                    case 13:
                        mr8 mr8Var12 = new mr8(eVar2, 12, false);
                        mr8Var12.A0();
                        eVar2.showDialog(mr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new zc6());
                        break;
                    case 15:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.b0(3);
                        zc6Var2.a0(1);
                        break;
                    case 18:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.b0(3);
                        zc6Var3.a0(2);
                        break;
                    case 19:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        zc6Var5.b0(28700);
                        zc6Var5.a0(16388);
                        break;
                    case 22:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(28700);
                        zc6Var6.a0(8200);
                        break;
                    case 23:
                        zc6 zc6Var7 = new zc6();
                        eVar2.presentFragment(zc6Var7);
                        zc6Var7.b0(28700);
                        zc6Var7.a0(4112);
                        break;
                    case 24:
                        zc6 zc6Var8 = new zc6();
                        eVar2.presentFragment(zc6Var8);
                        zc6Var8.a0(360928);
                        break;
                    case 25:
                        zc6 zc6Var9 = new zc6();
                        eVar2.presentFragment(zc6Var9);
                        zc6Var9.b0(360928);
                        zc6Var9.a0(32);
                        break;
                    case 26:
                        zc6 zc6Var10 = new zc6();
                        eVar2.presentFragment(zc6Var10);
                        zc6Var10.b0(360928);
                        zc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        zc6 zc6Var11 = new zc6();
                        eVar2.presentFragment(zc6Var11);
                        zc6Var11.b0(360928);
                        zc6Var11.a0(128);
                        break;
                    default:
                        zc6 zc6Var12 = new zc6();
                        eVar2.presentFragment(zc6Var12);
                        zc6Var12.b0(360928);
                        zc6Var12.a0(256);
                        break;
                }
            }
        });
        wy8Var143.h = "tg://settings/power-saving/background";
        final byte b109 = 26;
        wy8 wy8Var144 = new wy8(910, ag6.L0(2131748590), null, ag6.L0(2131746742), ag6.L0(2131748599), R.drawable.msg2_battery, new Runnable() { // from class: ry8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b109;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        mr8 mr8Var = new mr8(eVar2, 11, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                    case 1:
                        mr8 mr8Var2 = new mr8(eVar2, 1, false);
                        mr8Var2.A0();
                        eVar2.showDialog(mr8Var2);
                        break;
                    case 2:
                        mr8 mr8Var3 = new mr8(eVar2, 2, false);
                        mr8Var3.A0();
                        eVar2.showDialog(mr8Var3);
                        break;
                    case 3:
                        mr8 mr8Var4 = new mr8(eVar2, 8, false);
                        mr8Var4.A0();
                        eVar2.showDialog(mr8Var4);
                        break;
                    case 4:
                        mr8 mr8Var5 = new mr8(eVar2, 3, false);
                        mr8Var5.A0();
                        eVar2.showDialog(mr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        mr8 mr8Var6 = new mr8(eVar2, 4, false);
                        mr8Var6.A0();
                        eVar2.showDialog(mr8Var6);
                        break;
                    case 7:
                        mr8 mr8Var7 = new mr8(eVar2, 5, false);
                        mr8Var7.A0();
                        eVar2.showDialog(mr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        mr8 mr8Var8 = new mr8(eVar2, 9, false);
                        mr8Var8.A0();
                        eVar2.showDialog(mr8Var8);
                        break;
                    case 10:
                        mr8 mr8Var9 = new mr8(eVar2, 6, false);
                        mr8Var9.A0();
                        eVar2.showDialog(mr8Var9);
                        break;
                    case 11:
                        mr8 mr8Var10 = new mr8(eVar2, 7, false);
                        mr8Var10.A0();
                        eVar2.showDialog(mr8Var10);
                        break;
                    case 12:
                        mr8 mr8Var11 = new mr8(eVar2, 10, false);
                        mr8Var11.A0();
                        eVar2.showDialog(mr8Var11);
                        break;
                    case 13:
                        mr8 mr8Var12 = new mr8(eVar2, 12, false);
                        mr8Var12.A0();
                        eVar2.showDialog(mr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new zc6());
                        break;
                    case 15:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.b0(3);
                        zc6Var2.a0(1);
                        break;
                    case 18:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.b0(3);
                        zc6Var3.a0(2);
                        break;
                    case 19:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        zc6Var5.b0(28700);
                        zc6Var5.a0(16388);
                        break;
                    case 22:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(28700);
                        zc6Var6.a0(8200);
                        break;
                    case 23:
                        zc6 zc6Var7 = new zc6();
                        eVar2.presentFragment(zc6Var7);
                        zc6Var7.b0(28700);
                        zc6Var7.a0(4112);
                        break;
                    case 24:
                        zc6 zc6Var8 = new zc6();
                        eVar2.presentFragment(zc6Var8);
                        zc6Var8.a0(360928);
                        break;
                    case 25:
                        zc6 zc6Var9 = new zc6();
                        eVar2.presentFragment(zc6Var9);
                        zc6Var9.b0(360928);
                        zc6Var9.a0(32);
                        break;
                    case 26:
                        zc6 zc6Var10 = new zc6();
                        eVar2.presentFragment(zc6Var10);
                        zc6Var10.b0(360928);
                        zc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        zc6 zc6Var11 = new zc6();
                        eVar2.presentFragment(zc6Var11);
                        zc6Var11.b0(360928);
                        zc6Var11.a0(128);
                        break;
                    default:
                        zc6 zc6Var12 = new zc6();
                        eVar2.presentFragment(zc6Var12);
                        zc6Var12.b0(360928);
                        zc6Var12.a0(256);
                        break;
                }
            }
        });
        final byte b110 = 28;
        wy8 wy8Var145 = new wy8(911, ag6.L0(2131748594), null, ag6.L0(2131746742), ag6.L0(2131748599), R.drawable.msg2_battery, new Runnable() { // from class: ry8
            @Override // java.lang.Runnable
            public final void run() {
                byte b112 = b110;
                e eVar2 = eVar;
                switch (b112) {
                    case 0:
                        mr8 mr8Var = new mr8(eVar2, 11, false);
                        mr8Var.A0();
                        eVar2.showDialog(mr8Var);
                        break;
                    case 1:
                        mr8 mr8Var2 = new mr8(eVar2, 1, false);
                        mr8Var2.A0();
                        eVar2.showDialog(mr8Var2);
                        break;
                    case 2:
                        mr8 mr8Var3 = new mr8(eVar2, 2, false);
                        mr8Var3.A0();
                        eVar2.showDialog(mr8Var3);
                        break;
                    case 3:
                        mr8 mr8Var4 = new mr8(eVar2, 8, false);
                        mr8Var4.A0();
                        eVar2.showDialog(mr8Var4);
                        break;
                    case 4:
                        mr8 mr8Var5 = new mr8(eVar2, 3, false);
                        mr8Var5.A0();
                        eVar2.showDialog(mr8Var5);
                        break;
                    case 5:
                        eVar2.presentFragment(new StickersActivity(1, null));
                        break;
                    case 6:
                        mr8 mr8Var6 = new mr8(eVar2, 4, false);
                        mr8Var6.A0();
                        eVar2.showDialog(mr8Var6);
                        break;
                    case 7:
                        mr8 mr8Var7 = new mr8(eVar2, 5, false);
                        mr8Var7.A0();
                        eVar2.showDialog(mr8Var7);
                        break;
                    case 8:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 9:
                        mr8 mr8Var8 = new mr8(eVar2, 9, false);
                        mr8Var8.A0();
                        eVar2.showDialog(mr8Var8);
                        break;
                    case 10:
                        mr8 mr8Var9 = new mr8(eVar2, 6, false);
                        mr8Var9.A0();
                        eVar2.showDialog(mr8Var9);
                        break;
                    case 11:
                        mr8 mr8Var10 = new mr8(eVar2, 7, false);
                        mr8Var10.A0();
                        eVar2.showDialog(mr8Var10);
                        break;
                    case 12:
                        mr8 mr8Var11 = new mr8(eVar2, 10, false);
                        mr8Var11.A0();
                        eVar2.showDialog(mr8Var11);
                        break;
                    case 13:
                        mr8 mr8Var12 = new mr8(eVar2, 12, false);
                        mr8Var12.A0();
                        eVar2.showDialog(mr8Var12);
                        break;
                    case 14:
                        eVar2.presentFragment(new zc6());
                        break;
                    case 15:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.a0(3);
                        break;
                    case 16:
                        eVar2.presentFragment(new us(0));
                        break;
                    case 17:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.b0(3);
                        zc6Var2.a0(1);
                        break;
                    case 18:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.b0(3);
                        zc6Var3.a0(2);
                        break;
                    case 19:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(28700);
                        break;
                    case 20:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 21:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        zc6Var5.b0(28700);
                        zc6Var5.a0(16388);
                        break;
                    case 22:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(28700);
                        zc6Var6.a0(8200);
                        break;
                    case 23:
                        zc6 zc6Var7 = new zc6();
                        eVar2.presentFragment(zc6Var7);
                        zc6Var7.b0(28700);
                        zc6Var7.a0(4112);
                        break;
                    case 24:
                        zc6 zc6Var8 = new zc6();
                        eVar2.presentFragment(zc6Var8);
                        zc6Var8.a0(360928);
                        break;
                    case 25:
                        zc6 zc6Var9 = new zc6();
                        eVar2.presentFragment(zc6Var9);
                        zc6Var9.b0(360928);
                        zc6Var9.a0(32);
                        break;
                    case 26:
                        zc6 zc6Var10 = new zc6();
                        eVar2.presentFragment(zc6Var10);
                        zc6Var10.b0(360928);
                        zc6Var10.a0(64);
                        break;
                    case 27:
                        eVar2.presentFragment(new us(1));
                        break;
                    case 28:
                        zc6 zc6Var11 = new zc6();
                        eVar2.presentFragment(zc6Var11);
                        zc6Var11.b0(360928);
                        zc6Var11.a0(128);
                        break;
                    default:
                        zc6 zc6Var12 = new zc6();
                        eVar2.presentFragment(zc6Var12);
                        zc6Var12.b0(360928);
                        zc6Var12.a0(256);
                        break;
                }
            }
        });
        if (tla.o() >= 1) {
            final byte b111 = 29;
            wy8Var21 = new wy8(rt7.w5, ag6.L0(2131748601), null, ag6.L0(2131746742), ag6.L0(2131748599), R.drawable.msg2_battery, new Runnable() { // from class: ry8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b112 = b111;
                    e eVar2 = eVar;
                    switch (b112) {
                        case 0:
                            mr8 mr8Var = new mr8(eVar2, 11, false);
                            mr8Var.A0();
                            eVar2.showDialog(mr8Var);
                            break;
                        case 1:
                            mr8 mr8Var2 = new mr8(eVar2, 1, false);
                            mr8Var2.A0();
                            eVar2.showDialog(mr8Var2);
                            break;
                        case 2:
                            mr8 mr8Var3 = new mr8(eVar2, 2, false);
                            mr8Var3.A0();
                            eVar2.showDialog(mr8Var3);
                            break;
                        case 3:
                            mr8 mr8Var4 = new mr8(eVar2, 8, false);
                            mr8Var4.A0();
                            eVar2.showDialog(mr8Var4);
                            break;
                        case 4:
                            mr8 mr8Var5 = new mr8(eVar2, 3, false);
                            mr8Var5.A0();
                            eVar2.showDialog(mr8Var5);
                            break;
                        case 5:
                            eVar2.presentFragment(new StickersActivity(1, null));
                            break;
                        case 6:
                            mr8 mr8Var6 = new mr8(eVar2, 4, false);
                            mr8Var6.A0();
                            eVar2.showDialog(mr8Var6);
                            break;
                        case 7:
                            mr8 mr8Var7 = new mr8(eVar2, 5, false);
                            mr8Var7.A0();
                            eVar2.showDialog(mr8Var7);
                            break;
                        case 8:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 9:
                            mr8 mr8Var8 = new mr8(eVar2, 9, false);
                            mr8Var8.A0();
                            eVar2.showDialog(mr8Var8);
                            break;
                        case 10:
                            mr8 mr8Var9 = new mr8(eVar2, 6, false);
                            mr8Var9.A0();
                            eVar2.showDialog(mr8Var9);
                            break;
                        case 11:
                            mr8 mr8Var10 = new mr8(eVar2, 7, false);
                            mr8Var10.A0();
                            eVar2.showDialog(mr8Var10);
                            break;
                        case 12:
                            mr8 mr8Var11 = new mr8(eVar2, 10, false);
                            mr8Var11.A0();
                            eVar2.showDialog(mr8Var11);
                            break;
                        case 13:
                            mr8 mr8Var12 = new mr8(eVar2, 12, false);
                            mr8Var12.A0();
                            eVar2.showDialog(mr8Var12);
                            break;
                        case 14:
                            eVar2.presentFragment(new zc6());
                            break;
                        case 15:
                            zc6 zc6Var = new zc6();
                            eVar2.presentFragment(zc6Var);
                            zc6Var.a0(3);
                            break;
                        case 16:
                            eVar2.presentFragment(new us(0));
                            break;
                        case 17:
                            zc6 zc6Var2 = new zc6();
                            eVar2.presentFragment(zc6Var2);
                            zc6Var2.b0(3);
                            zc6Var2.a0(1);
                            break;
                        case 18:
                            zc6 zc6Var3 = new zc6();
                            eVar2.presentFragment(zc6Var3);
                            zc6Var3.b0(3);
                            zc6Var3.a0(2);
                            break;
                        case 19:
                            zc6 zc6Var4 = new zc6();
                            eVar2.presentFragment(zc6Var4);
                            zc6Var4.a0(28700);
                            break;
                        case 20:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 21:
                            zc6 zc6Var5 = new zc6();
                            eVar2.presentFragment(zc6Var5);
                            zc6Var5.b0(28700);
                            zc6Var5.a0(16388);
                            break;
                        case 22:
                            zc6 zc6Var6 = new zc6();
                            eVar2.presentFragment(zc6Var6);
                            zc6Var6.b0(28700);
                            zc6Var6.a0(8200);
                            break;
                        case 23:
                            zc6 zc6Var7 = new zc6();
                            eVar2.presentFragment(zc6Var7);
                            zc6Var7.b0(28700);
                            zc6Var7.a0(4112);
                            break;
                        case 24:
                            zc6 zc6Var8 = new zc6();
                            eVar2.presentFragment(zc6Var8);
                            zc6Var8.a0(360928);
                            break;
                        case 25:
                            zc6 zc6Var9 = new zc6();
                            eVar2.presentFragment(zc6Var9);
                            zc6Var9.b0(360928);
                            zc6Var9.a0(32);
                            break;
                        case 26:
                            zc6 zc6Var10 = new zc6();
                            eVar2.presentFragment(zc6Var10);
                            zc6Var10.b0(360928);
                            zc6Var10.a0(64);
                            break;
                        case 27:
                            eVar2.presentFragment(new us(1));
                            break;
                        case 28:
                            zc6 zc6Var11 = new zc6();
                            eVar2.presentFragment(zc6Var11);
                            zc6Var11.b0(360928);
                            zc6Var11.a0(128);
                            break;
                        default:
                            zc6 zc6Var12 = new zc6();
                            eVar2.presentFragment(zc6Var12);
                            zc6Var12.b0(360928);
                            zc6Var12.a0(256);
                            break;
                    }
                }
            });
        } else {
            wy8Var21 = null;
        }
        final byte b112 = 0;
        wy8 wy8Var146 = new wy8(912, ag6.L0(2131748595), null, ag6.L0(2131746742), ag6.L0(2131748599), R.drawable.msg2_battery, new Runnable() { // from class: sy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b112;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.b0(360928);
                        zc6Var.a0(32768);
                        break;
                    case 1:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.a0(1024);
                        break;
                    case 4:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(2048);
                        break;
                    case 5:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        while (true) {
                            ArrayList arrayList = zc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((tc6) arrayList.get(i)).f) {
                                zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(3);
                        zc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        mu8 mu8Var = new mu8();
                        mu8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(mu8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        final byte b113 = 1;
        wy8 wy8Var147 = new wy8(913, ag6.L0(2131748600), ag6.L0(2131746742), R.drawable.msg2_battery, new Runnable() { // from class: sy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b113;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.b0(360928);
                        zc6Var.a0(32768);
                        break;
                    case 1:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.a0(1024);
                        break;
                    case 4:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(2048);
                        break;
                    case 5:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        while (true) {
                            ArrayList arrayList = zc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((tc6) arrayList.get(i)).f) {
                                zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(3);
                        zc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        mu8 mu8Var = new mu8();
                        mu8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(mu8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        wy8Var147.h = "tg://settings/power-saving/call-animations";
        final byte b114 = 3;
        wy8 wy8Var148 = new wy8(rt7.q3, ag6.L0(2131748603), ag6.L0(2131746742), R.drawable.msg2_battery, new Runnable() { // from class: sy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b114;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.b0(360928);
                        zc6Var.a0(32768);
                        break;
                    case 1:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.a0(1024);
                        break;
                    case 4:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(2048);
                        break;
                    case 5:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        while (true) {
                            ArrayList arrayList = zc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((tc6) arrayList.get(i)).f) {
                                zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(3);
                        zc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        mu8 mu8Var = new mu8();
                        mu8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(mu8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        wy8Var148.h = "tg://settings/power-saving/videos";
        final byte b115 = 4;
        wy8 wy8Var149 = new wy8(rt7.p3, ag6.L0(2131748606), ag6.L0(2131746742), R.drawable.msg2_battery, new Runnable() { // from class: sy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b115;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.b0(360928);
                        zc6Var.a0(32768);
                        break;
                    case 1:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.a0(1024);
                        break;
                    case 4:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(2048);
                        break;
                    case 5:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        while (true) {
                            ArrayList arrayList = zc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((tc6) arrayList.get(i)).f) {
                                zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(3);
                        zc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        mu8 mu8Var = new mu8();
                        mu8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(mu8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        wy8Var149.h = "tg://settings/power-saving/gifs";
        final byte b116 = 5;
        wy8 wy8Var150 = new wy8(914, ag6.L0(2131748589), ag6.L0(2131746742), R.drawable.msg2_battery, new Runnable() { // from class: sy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b116;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.b0(360928);
                        zc6Var.a0(32768);
                        break;
                    case 1:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.a0(1024);
                        break;
                    case 4:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(2048);
                        break;
                    case 5:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        while (true) {
                            ArrayList arrayList = zc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((tc6) arrayList.get(i)).f) {
                                zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(3);
                        zc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        mu8 mu8Var = new mu8();
                        mu8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(mu8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        wy8Var150.h = "tg://settings/power-saving/transitions";
        final byte b117 = 6;
        wy8 wy8Var151 = new wy8(400, ag6.L0(2131748800), R.drawable.msg2_language, new Runnable() { // from class: sy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b117;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.b0(360928);
                        zc6Var.a0(32768);
                        break;
                    case 1:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.a0(1024);
                        break;
                    case 4:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(2048);
                        break;
                    case 5:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        while (true) {
                            ArrayList arrayList = zc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((tc6) arrayList.get(i)).f) {
                                zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(3);
                        zc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        mu8 mu8Var = new mu8();
                        mu8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(mu8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        wy8Var151.h = "tg://settings/language";
        final byte b118 = 7;
        wy8 wy8Var152 = new wy8(405, ag6.L0(2131744999), ag6.L0(2131748800), R.drawable.msg2_language, new Runnable() { // from class: sy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b118;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.b0(360928);
                        zc6Var.a0(32768);
                        break;
                    case 1:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.a0(1024);
                        break;
                    case 4:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(2048);
                        break;
                    case 5:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        while (true) {
                            ArrayList arrayList = zc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((tc6) arrayList.get(i)).f) {
                                zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(3);
                        zc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        mu8 mu8Var = new mu8();
                        mu8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(mu8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        wy8Var152.h = "tg://settings/language/show-button";
        if (kh7.s1(currentAccount).l4.s()) {
            final byte b119 = 9;
            wy8 wy8Var153 = new wy8(406, ag6.L0(2131751315), ag6.L0(2131748800), R.drawable.msg2_language, new Runnable() { // from class: sy8
                @Override // java.lang.Runnable
                public final void run() {
                    byte b522 = b119;
                    int i = 0;
                    e eVar2 = eVar;
                    switch (b522) {
                        case 0:
                            zc6 zc6Var = new zc6();
                            eVar2.presentFragment(zc6Var);
                            zc6Var.b0(360928);
                            zc6Var.a0(32768);
                            break;
                        case 1:
                            zc6 zc6Var2 = new zc6();
                            eVar2.presentFragment(zc6Var2);
                            zc6Var2.a0(512);
                            break;
                        case 2:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 3:
                            zc6 zc6Var3 = new zc6();
                            eVar2.presentFragment(zc6Var3);
                            zc6Var3.a0(1024);
                            break;
                        case 4:
                            zc6 zc6Var4 = new zc6();
                            eVar2.presentFragment(zc6Var4);
                            zc6Var4.a0(2048);
                            break;
                        case 5:
                            zc6 zc6Var5 = new zc6();
                            eVar2.presentFragment(zc6Var5);
                            while (true) {
                                ArrayList arrayList = zc6Var5.s;
                                if (i >= arrayList.size()) {
                                    break;
                                } else if (((tc6) arrayList.get(i)).f) {
                                    zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        case 6:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 7:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 8:
                            eVar2.presentFragment(new StickersActivity(0, null));
                            break;
                        case 9:
                            eVar2.presentFragment(new LanguageSelectActivity());
                            break;
                        case 10:
                            eVar2.showDialog(rj.R(eVar2, null));
                            break;
                        case 11:
                            l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                            break;
                        case 12:
                            l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                            break;
                        case 13:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 14:
                            eVar2.presentFragment(new NotificationsSettingsActivity());
                            break;
                        case 15:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 16:
                            eVar2.presentFragment(new TwoStepVerificationActivity());
                            break;
                        case 17:
                            eVar2.presentFragment(PasscodeActivity.n0());
                            break;
                        case 18:
                            zc6 zc6Var6 = new zc6();
                            eVar2.presentFragment(zc6Var6);
                            zc6Var6.b0(3);
                            zc6Var6.a0(2);
                            break;
                        case 19:
                            eVar2.presentFragment(new v8(3));
                            break;
                        case 20:
                            eVar2.presentFragment(new PrivacySettingsActivity());
                            break;
                        case 21:
                            mu8 mu8Var = new mu8();
                            mu8Var.getMessagesController().F0(true);
                            eVar2.presentFragment(mu8Var);
                            break;
                        case 22:
                            eVar2.presentFragment(new SessionsActivity(0));
                            break;
                        case 23:
                            eVar2.presentFragment(new PrivacyControlActivity(6, true));
                            break;
                        case 24:
                            eVar2.presentFragment(new PrivacyControlActivity(0, true));
                            break;
                        case 25:
                            eVar2.presentFragment(new PrivacyControlActivity(4, true));
                            break;
                        case 26:
                            eVar2.presentFragment(new PrivacyControlActivity(5, true));
                            break;
                        case 27:
                            eVar2.presentFragment(new PrivacyControlActivity(3, true));
                            break;
                        case 28:
                            eVar2.presentFragment(new PrivacyControlActivity(2, true));
                            break;
                        default:
                            eVar2.presentFragment(new StickersActivity(5, null));
                            break;
                    }
                }
            });
            wy8Var153.h = "tg://settings/language/do-not-translate";
            wy8Var42 = wy8Var153;
        }
        final byte b120 = 10;
        wy8 wy8Var154 = new wy8(402, ag6.L0(2131753971), ag6.L0(2131745151), R.drawable.msg2_help, new Runnable() { // from class: sy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b120;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.b0(360928);
                        zc6Var.a0(32768);
                        break;
                    case 1:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.a0(1024);
                        break;
                    case 4:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(2048);
                        break;
                    case 5:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        while (true) {
                            ArrayList arrayList = zc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((tc6) arrayList.get(i)).f) {
                                zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(3);
                        zc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        mu8 mu8Var = new mu8();
                        mu8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(mu8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        wy8Var154.h = "tg://settings/ask-question";
        final byte b121 = 11;
        wy8 wy8Var155 = new wy8(403, ag6.L0(2131743836), ag6.L0(2131745151), R.drawable.msg2_help, new Runnable() { // from class: sy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b121;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.b0(360928);
                        zc6Var.a0(32768);
                        break;
                    case 1:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.a0(1024);
                        break;
                    case 4:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(2048);
                        break;
                    case 5:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        while (true) {
                            ArrayList arrayList = zc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((tc6) arrayList.get(i)).f) {
                                zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(3);
                        zc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        mu8 mu8Var = new mu8();
                        mu8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(mu8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        wy8Var155.h = "tg://settings/faq";
        final byte b122 = 12;
        wy8 wy8Var156 = new wy8(404, ag6.L0(2131746459), ag6.L0(2131745151), R.drawable.msg2_help, new Runnable() { // from class: sy8
            @Override // java.lang.Runnable
            public final void run() {
                byte b522 = b122;
                int i = 0;
                e eVar2 = eVar;
                switch (b522) {
                    case 0:
                        zc6 zc6Var = new zc6();
                        eVar2.presentFragment(zc6Var);
                        zc6Var.b0(360928);
                        zc6Var.a0(32768);
                        break;
                    case 1:
                        zc6 zc6Var2 = new zc6();
                        eVar2.presentFragment(zc6Var2);
                        zc6Var2.a0(512);
                        break;
                    case 2:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 3:
                        zc6 zc6Var3 = new zc6();
                        eVar2.presentFragment(zc6Var3);
                        zc6Var3.a0(1024);
                        break;
                    case 4:
                        zc6 zc6Var4 = new zc6();
                        eVar2.presentFragment(zc6Var4);
                        zc6Var4.a0(2048);
                        break;
                    case 5:
                        zc6 zc6Var5 = new zc6();
                        eVar2.presentFragment(zc6Var5);
                        while (true) {
                            ArrayList arrayList = zc6Var5.s;
                            if (i >= arrayList.size()) {
                                break;
                            } else if (((tc6) arrayList.get(i)).f) {
                                zc6Var5.b.i1(new eh(zc6Var5, i, (byte) 11));
                                break;
                            } else {
                                i++;
                            }
                        }
                    case 6:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 7:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 8:
                        eVar2.presentFragment(new StickersActivity(0, null));
                        break;
                    case 9:
                        eVar2.presentFragment(new LanguageSelectActivity());
                        break;
                    case 10:
                        eVar2.showDialog(rj.R(eVar2, null));
                        break;
                    case 11:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131743834, null));
                        break;
                    case 12:
                        l11.u(eVar2.getParentActivity(), ag6.M0(2131746457, null));
                        break;
                    case 13:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 14:
                        eVar2.presentFragment(new NotificationsSettingsActivity());
                        break;
                    case 15:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 16:
                        eVar2.presentFragment(new TwoStepVerificationActivity());
                        break;
                    case 17:
                        eVar2.presentFragment(PasscodeActivity.n0());
                        break;
                    case 18:
                        zc6 zc6Var6 = new zc6();
                        eVar2.presentFragment(zc6Var6);
                        zc6Var6.b0(3);
                        zc6Var6.a0(2);
                        break;
                    case 19:
                        eVar2.presentFragment(new v8(3));
                        break;
                    case 20:
                        eVar2.presentFragment(new PrivacySettingsActivity());
                        break;
                    case 21:
                        mu8 mu8Var = new mu8();
                        mu8Var.getMessagesController().F0(true);
                        eVar2.presentFragment(mu8Var);
                        break;
                    case 22:
                        eVar2.presentFragment(new SessionsActivity(0));
                        break;
                    case 23:
                        eVar2.presentFragment(new PrivacyControlActivity(6, true));
                        break;
                    case 24:
                        eVar2.presentFragment(new PrivacyControlActivity(0, true));
                        break;
                    case 25:
                        eVar2.presentFragment(new PrivacyControlActivity(4, true));
                        break;
                    case 26:
                        eVar2.presentFragment(new PrivacyControlActivity(5, true));
                        break;
                    case 27:
                        eVar2.presentFragment(new PrivacyControlActivity(3, true));
                        break;
                    case 28:
                        eVar2.presentFragment(new PrivacyControlActivity(2, true));
                        break;
                    default:
                        eVar2.presentFragment(new StickersActivity(5, null));
                        break;
                }
            }
        });
        wy8Var156.h = "tg://settings/privacy-policy";
        return new wy8[]{wy8Var22, wy8Var23, wy8Var24, wy8Var25, wy8Var26, wy8Var27, wy8Var28, wy8Var29, wy8Var30, wy8Var31, wy8Var32, wy8Var33, wy8Var34, wy8Var35, wy8Var36, wy8Var37, wy8Var38, wy8Var, wy8Var40, wy8Var41, wy8Var2, wy8Var43, wy8Var44, wy8Var45, wy8Var46, wy8Var47, wy8Var48, wy8Var49, wy8Var50, wy8Var51, wy8Var3, wy8Var4, wy8Var53, wy8Var54, wy8Var55, wy8Var56, wy8Var57, wy8Var58, wy8Var59, wy8Var60, wy8Var61, wy8Var62, wy8Var63, wy8Var64, wy8Var65, wy8Var66, wy8Var67, wy8Var68, wy8Var69, wy8Var70, wy8Var71, wy8Var72, wy8Var73, wy8Var74, wy8Var75, wy8Var76, wy8Var77, wy8Var78, wy8Var79, wy8Var80, wy8Var81, wy8Var82, wy8Var83, wy8Var84, wy8Var85, wy8Var86, wy8Var87, wy8Var88, wy8Var89, wy8Var90, wy8Var91, wy8Var92, wy8Var93, wy8Var94, wy8Var95, wy8Var96, wy8Var97, wy8Var98, wy8Var99, wy8Var100, wy8Var101, wy8Var102, wy8Var103, wy8Var104, wy8Var105, wy8Var106, wy8Var107, wy8Var108, wy8Var109, wy8Var110, wy8Var111, wy8Var112, wy8Var113, wy8Var114, wy8Var115, wy8Var116, wy8Var117, wy8Var118, wy8Var119, wy8Var120, wy8Var121, wy8Var6, wy8Var123, wy8Var7, wy8Var125, wy8Var8, wy8Var127, wy8Var128, wy8Var129, wy8Var130, wy8Var5, wy8Var9, wy8Var10, wy8Var11, wy8Var132, wy8Var133, wy8Var12, wy8Var13, wy8Var14, wy8Var15, wy8Var16, wy8Var17, wy8Var18, wy8Var19, wy8Var20, wy8Var134, wy8Var135, wy8Var136, wy8Var137, wy8Var138, wy8Var139, wy8Var140, wy8Var141, wy8Var142, wy8Var143, wy8Var144, wy8Var145, wy8Var21, wy8Var146, wy8Var147, wy8Var148, wy8Var149, wy8Var150, wy8Var151, wy8Var152, wy8Var42, wy8Var154, wy8Var155, wy8Var156};
    }

    @Override // sd9
    public final boolean D(ue9 ue9Var) {
        return ue9Var.f == 0;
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
            tg4.w(1, arrayList);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj2 = arrayList.get(i);
            if (obj2 instanceof wy8) {
                ((wy8) obj2).g = i;
            } else if (obj2 instanceof xg7) {
                ((xg7) obj2).d = i;
            }
            linkedHashSet.add(obj2.toString());
        }
        kh7.e1().edit().putStringSet("settingsSearchRecent2", linkedHashSet).commit();
    }

    public final void H() {
        int i = this.f;
        TLRPC.WebPage webPage = kh7.s1(i).l2;
        this.F = webPage;
        if (webPage != null) {
            this.d.addAll(kh7.s1(i).k2);
        }
        if (this.F != null || this.G) {
            return;
        }
        this.G = true;
        TLRPC.TL_messages_getWebPage tL_messages_getWebPage = new TLRPC.TL_messages_getWebPage();
        tL_messages_getWebPage.url = ag6.M0(2131743834, null);
        tL_messages_getWebPage.hash = 0;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_getWebPage, new p55(this, (byte) 24));
    }

    public final void J(String str) {
        this.E = str;
        if (this.y != null) {
            Utilities.g.a(this.y);
            this.y = null;
        }
        byte b = 0;
        if (!TextUtils.isEmpty(str)) {
            vq3 vq3Var = Utilities.g;
            qy8 qy8Var = new qy8(this, str, b);
            this.y = qy8Var;
            vq3Var.c(qy8Var, 300L);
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
                ((ProfileActivity) this.e).P.d.setText(ag6.M0(2131745149, null));
            } catch (Exception e) {
                ef4.g(e, true);
            }
        }
        f();
    }

    public final void K() {
        String[] strArr;
        wy8 wy8Var;
        HashMap hashMap = new HashMap();
        int i = 0;
        while (true) {
            wy8[] wy8VarArr = this.c;
            if (i >= wy8VarArr.length) {
                break;
            }
            wy8 wy8Var2 = wy8VarArr[i];
            if (wy8Var2 != null) {
                hashMap.put(Integer.valueOf(wy8Var2.f), this.c[i]);
            }
            i++;
        }
        Set<String> stringSet = kh7.e1().getStringSet("settingsSearchRecent2", null);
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
                        xg7 xg7Var = new xg7(readString, strArr, serializedData.readString(false));
                        xg7Var.d = readInt32;
                        arrayList.add(xg7Var);
                    } else if (readInt322 == 1 && (wy8Var = (wy8) hashMap.get(Integer.valueOf(serializedData.readInt32(false)))) != null && G(this.f, wy8Var.f)) {
                        wy8Var.g = readInt32;
                        arrayList.add(wy8Var);
                    }
                } catch (Exception unused) {
                }
            }
        }
        Collections.sort(arrayList, new cr7(this, (byte) 10));
    }

    @Override // yd9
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

    @Override // yd9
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

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        int i2 = ue9Var.f;
        View view = ue9Var.a;
        if (i2 != 0) {
            if (i2 == 1) {
                ((q95) view).setText(ag6.M0(2131745154, null));
                return;
            } else {
                if (i2 == 2) {
                    ((pj5) view).setText(ag6.M0(2131745141, null));
                    return;
                }
                return;
            }
        }
        yia yiaVar = (yia) view;
        if (this.x) {
            int size = this.r.size();
            ArrayList arrayList = this.r;
            if (i >= size) {
                int k = zt2.k(1, i, arrayList);
                yiaVar.a((CharSequence) this.n.get(this.r.size() + k), ((xg7) this.s.get(k)).b, true, k < this.r.size() - 1);
                return;
            } else {
                wy8 wy8Var = (wy8) arrayList.get(i);
                wy8 wy8Var2 = i > 0 ? (wy8) this.r.get(i - 1) : null;
                yiaVar.b((CharSequence) this.n.get(i), wy8Var.d, (wy8Var2 == null || wy8Var2.e != wy8Var.e) ? wy8Var.e : 0, i < this.r.size() - 1);
                return;
            }
        }
        ArrayList arrayList2 = this.w;
        if (!arrayList2.isEmpty()) {
            i--;
        }
        if (i >= arrayList2.size()) {
            int k2 = zt2.k(1, i, arrayList2);
            xg7 xg7Var = (xg7) this.d.get(k2);
            yiaVar.a(xg7Var.a, xg7Var.b, true, k2 < arrayList2.size() - 1);
            return;
        }
        Object obj = arrayList2.get(i);
        if (obj instanceof wy8) {
            wy8 wy8Var3 = (wy8) obj;
            yiaVar.a(wy8Var3.a, wy8Var3.d, false, i < arrayList2.size() - 1);
        } else if (obj instanceof xg7) {
            xg7 xg7Var2 = (xg7) obj;
            yiaVar.a(xg7Var2.a, xg7Var2.b, true, i < arrayList2.size() - 1);
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        Context context = this.h;
        View pj5Var = i != 0 ? i != 1 ? new pj5(context, 16) : new q95(context, null) : new yia(context);
        pj5Var.setLayoutParams(new ge9(-1, -2));
        return new dd9(pj5Var);
    }
}
