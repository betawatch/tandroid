// default package

import android.app.Activity;
import android.content.Intent;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.ImportingService;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.TwoStepVerificationActivity;
import org.telegram.ui.p;
import org.telegram.ui.v;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ww7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ww7(o09 o09Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = o09Var;
        this.e = str;
        this.c = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        boolean z;
        int size;
        qta qtaVar = (qta) this.b;
        TLObject tLObject = (TLObject) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        HashSet hashSet = (HashSet) this.e;
        zt9 zt9Var = (zt9) this.f;
        ArrayList arrayList = qtaVar.b;
        qtaVar.d = false;
        int i = qtaVar.a;
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        if (!(tLObject instanceof TLRPC.Updates)) {
            if (tL_error != null) {
                qtaVar.f("upload error " + tL_error.text);
                String str = tL_error.text;
                if (str != null && str.startsWith("FLOOD_WAIT_")) {
                    qtaVar.f = Math.max(60, Utilities.z(tL_error.text).intValue()) + currentTime;
                } else if (!"SIM_BIND_DIAGNOSTICS_INVALID".equals(tL_error.text)) {
                    qtaVar.e = currentTime + 60;
                }
            }
            z = false;
            if (z && !qtaVar.g) {
                qtaVar.h = false;
                for (size = arrayList.size() - 1; size >= 0; size--) {
                    if (hashSet.contains(((pta) arrayList.get(size)).b.event_id)) {
                        arrayList.remove(size);
                    } else {
                        String str2 = ((pta) arrayList.get(size)).b.trigger;
                        if (!"foreground".equals(str2) && !"resume".equals(str2) && !"background".equals(str2)) {
                            qtaVar.h = true;
                        }
                    }
                }
                qtaVar.h();
            }
            if (zt9Var == null) {
                zt9Var.run();
                return;
            } else {
                if (z) {
                    qtaVar.j();
                    return;
                }
                return;
            }
        }
        qtaVar.e = 0;
        xi7.s1(i).Z3((TLRPC.Updates) tLObject, false);
        z = true;
        if (z) {
            qtaVar.h = false;
            while (size >= 0) {
            }
            qtaVar.h();
        }
        if (zt9Var == null) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0936  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        boolean z;
        ArrayList arrayList;
        long j;
        ie8 ie8Var;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        ykb ykbVar;
        int i3;
        dl8 dl8Var;
        String str;
        iwb iwbVar;
        TL_stars.starGiftAttributeModel stargiftattributemodel;
        Double d;
        byte b = 4;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = null;
        p pVar = null;
        p pVar2 = null;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                ((cx7) this.b).C((ArrayList) this.c, (wn6) this.e, (ArrayList) this.d, (Collection) this.f);
                break;
            case 1:
                h88 h88Var = (h88) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                o28 o28Var = (o28) this.d;
                kt4 kt4Var = (kt4) this.e;
                TL_account.verifyEmail verifyemail = (TL_account.verifyEmail) this.f;
                w88 w88Var = h88Var.a;
                if (tL_error == null) {
                    w88Var.C1.c(w88Var.F, (String) w88Var.t1.get("email"), null, null, null, null, null, null, null, null, o28Var, kt4Var);
                    break;
                } else {
                    i = ((e) w88Var).currentAccount;
                    dk.c0(i, tL_error, w88Var, verifyemail, new Object[0]);
                    kt4Var.G(null, null);
                    break;
                }
            case 2:
                s88 s88Var = (s88) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                Bundle bundle = (Bundle) this.d;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = (TLRPC.TL_auth_resendCode) this.f;
                s88Var.K = false;
                w88 w88Var2 = s88Var.R;
                if (tL_error2 == null) {
                    w88Var2.e1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    i2 = ((e) w88Var2).currentAccount;
                    de c0 = dk.c0(i2, tL_error2, w88Var2, tL_auth_resendCode, new Object[0]);
                    if (c0 != null && tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                        c0.n0 = new o88(s88Var, b2);
                    }
                }
                w88Var2.A1();
                break;
            case 3:
                ((p) this.b).n0((TLRPC.TL_error) this.c, (TLObject) this.d, (String) this.e, (TL_account.getPassword) this.f);
                break;
            case 4:
                ie8 ie8Var2 = (ie8) this.b;
                xdb xdbVar = (xdb) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.e;
                iib iibVar = (iib) this.f;
                od8 od8Var = ie8Var2.C0;
                g83 g83Var = ie8Var2.b0;
                if (xdbVar != null) {
                    xdbVar.run();
                }
                if (tL_error3 == null || "STORY_NOT_MODIFIED".equals(tL_error3.text)) {
                    storyItem.parsedPrivacy = iibVar;
                    ArrayList arrayList2 = iibVar.b;
                    int i4 = iibVar.a;
                    ArrayList arrayList3 = iibVar.c;
                    ArrayList<TLRPC.PrivacyRule> arrayList4 = new ArrayList<>();
                    int i5 = 0;
                    while (i5 < arrayList2.size()) {
                        TLRPC.InputPrivacyRule inputPrivacyRule = (TLRPC.InputPrivacyRule) arrayList2.get(i5);
                        if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowAll) {
                            arrayList4.add(new TLRPC.TL_privacyValueAllowAll());
                        } else if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowCloseFriends) {
                            arrayList4.add(new TLRPC.TL_privacyValueAllowCloseFriends());
                        } else if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowContacts) {
                            arrayList4.add(new TLRPC.TL_privacyValueAllowContacts());
                        } else {
                            if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueDisallowUsers) {
                                TLRPC.TL_inputPrivacyValueDisallowUsers tL_inputPrivacyValueDisallowUsers = (TLRPC.TL_inputPrivacyValueDisallowUsers) inputPrivacyRule;
                                TLRPC.TL_privacyValueDisallowUsers tL_privacyValueDisallowUsers = new TLRPC.TL_privacyValueDisallowUsers();
                                int i6 = 0;
                                while (i6 < tL_inputPrivacyValueDisallowUsers.users.size()) {
                                    i6 = i8f.c(i6, 1, tL_inputPrivacyValueDisallowUsers.users.get(i6).user_id, tL_privacyValueDisallowUsers.users);
                                    tL_inputPrivacyValueDisallowUsers = tL_inputPrivacyValueDisallowUsers;
                                    arrayList3 = arrayList3;
                                }
                                arrayList = arrayList3;
                                arrayList4.add(tL_privacyValueDisallowUsers);
                            } else {
                                arrayList = arrayList3;
                                if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowUsers) {
                                    TLRPC.TL_inputPrivacyValueAllowUsers tL_inputPrivacyValueAllowUsers = (TLRPC.TL_inputPrivacyValueAllowUsers) inputPrivacyRule;
                                    TLRPC.TL_privacyValueAllowUsers tL_privacyValueAllowUsers = new TLRPC.TL_privacyValueAllowUsers();
                                    for (int i7 = 0; i7 < tL_inputPrivacyValueAllowUsers.users.size(); i7 = i8f.c(i7, 1, tL_inputPrivacyValueAllowUsers.users.get(i7).user_id, tL_privacyValueAllowUsers.users)) {
                                    }
                                    arrayList4.add(tL_privacyValueAllowUsers);
                                }
                            }
                            i5++;
                            arrayList3 = arrayList;
                        }
                        arrayList = arrayList3;
                        i5++;
                        arrayList3 = arrayList;
                    }
                    ArrayList arrayList5 = arrayList3;
                    storyItem.privacy = arrayList4;
                    storyItem.close_friends = i4 == 1;
                    storyItem.contacts = i4 == 2;
                    storyItem.selected_contacts = i4 == 3;
                    xi7.s1(ie8Var2.c2).O1().s0(storyItem.dialogId, storyItem, true);
                    ie8Var2.B3 = true;
                    if (i4 == 4) {
                        new m41(od8Var, g83Var).Q(R.raw.contact_check, 36, kh6.N0("StorySharedToEveryone")).j();
                    } else if (i4 == 1) {
                        new m41(od8Var, g83Var).Q(R.raw.contact_check, 36, kh6.N0("StorySharedToCloseFriends")).j();
                    } else if (i4 == 2) {
                        if (arrayList5.isEmpty()) {
                            new m41(od8Var, g83Var).Q(R.raw.contact_check, 36, kh6.N0("StorySharedToAllContacts")).j();
                        } else {
                            new m41(od8Var, g83Var).Q(R.raw.contact_check, 36, kh6.G(arrayList5.size(), "StorySharedToAllContactsExcluded", new Object[0])).j();
                        }
                    } else if (i4 == 3) {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(arrayList5);
                        Iterator it = iibVar.d.values().iterator();
                        while (it.hasNext()) {
                            hashSet.addAll((ArrayList) it.next());
                        }
                        z = false;
                        new m41(od8Var, g83Var).Q(R.raw.contact_check, 36, kh6.G(hashSet.size(), "StorySharedToContacts", new Object[0])).j();
                    }
                    z = false;
                } else {
                    lu2.u(null, 2131743467, new m41(od8Var, g83Var), R.raw.error, 36);
                    z = false;
                }
                ie8Var2.W0(z);
                break;
            case 5:
                yi3 yi3Var = (yi3) this.b;
                zi3 zi3Var = (zi3) this.c;
                Long l = (Long) this.d;
                gkb gkbVar = (gkb) this.e;
                Runnable runnable = (Runnable) this.f;
                if (yi3Var == null) {
                    yi3Var = zi3Var.e(l.longValue());
                }
                gkbVar.Y(bkb.c(yi3Var));
                runnable.run();
                break;
            case 6:
                de8 de8Var = (de8) this.b;
                Activity activity = (Activity) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                zkb zkbVar = (zkb) this.e;
                ge8 ge8Var = (ge8) this.f;
                gkb D = gkb.D(activity, de8Var.x.c2);
                k40 k40Var = de8Var.x.m2;
                long j2 = (k40Var == null || (ykbVar = (ykb) k40Var.c) == null) ? 0L : ykbVar.currentPosition;
                pgb n = pgb.n(de8Var.x.o1.f(), de8Var.x.o1.a);
                ie8 ie8Var3 = de8Var.x;
                n.e = ie8Var3.b1;
                TL_stories.StoryItem storyItem3 = ie8Var3.o1.a;
                if (storyItem3 != null && (messageMedia = storyItem3.media) != null && (document = messageMedia.document) != null) {
                    int i8 = 0;
                    while (true) {
                        if (i8 < document.attributes.size()) {
                            if (document.attributes.get(i8) instanceof TLRPC.TL_documentAttributeVideo) {
                                tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) document.attributes.get(i8);
                            } else {
                                i8++;
                            }
                        }
                    }
                    if (tL_documentAttributeVideo != null) {
                        j = (long) (tL_documentAttributeVideo.video_start_ts * 1000.0d);
                        n.e0 = j;
                        pgb g = n.g();
                        g.b0 = true;
                        ie8Var = de8Var.x;
                        TL_stories.StoryItem storyItem4 = ie8Var.o1.a;
                        g.c0 = storyItem4.media.document;
                        g.d0 = new cg7(de8Var, storyItem4, storyItem2, b);
                        if (ie8Var.u0()) {
                            ie8 ie8Var4 = de8Var.x;
                            g.J0 = ie8Var4.b1;
                            g.L0 = xi7.o5(ie8Var4.o1.a.media);
                            keb kebVar = zkbVar.O0;
                            if (kebVar instanceof eeb) {
                                g.K0 = ((eeb) kebVar).E;
                            }
                        }
                        D.S(bkb.d(zkbVar), g, j2);
                        D.R = new td8(de8Var, b2);
                        D.S = new ud8(de8Var, ge8Var, null == true ? 1 : 0);
                        break;
                    }
                }
                j = 0;
                n.e0 = j;
                pgb g2 = n.g();
                g2.b0 = true;
                ie8Var = de8Var.x;
                TL_stories.StoryItem storyItem42 = ie8Var.o1.a;
                g2.c0 = storyItem42.media.document;
                g2.d0 = new cg7(de8Var, storyItem42, storyItem2, b);
                if (ie8Var.u0()) {
                }
                D.S(bkb.d(zkbVar), g2, j2);
                D.R = new td8(de8Var, b2);
                D.S = new ud8(de8Var, ge8Var, null == true ? 1 : 0);
                break;
            case 7:
                v vVar = (v) this.b;
                ClippingImageView[] clippingImageViewArr = (ClippingImageView[]) this.c;
                List list = (List) this.d;
                Integer num = (Integer) this.e;
                dl8 dl8Var2 = (dl8) this.f;
                PhotoViewer photoViewer = vVar.r;
                photoViewer.o4 = null;
                zk8 zk8Var = photoViewer.f0;
                if (zk8Var != null && photoViewer.h0 != null) {
                    zk8Var.setLayerType(0, null);
                    photoViewer.m4 = (byte) 0;
                    photoViewer.H0();
                    photoViewer.n4 = 0L;
                    photoViewer.H1 = null;
                    photoViewer.F1.a = false;
                    photoViewer.I1 = null;
                    photoViewer.G1.a = false;
                    photoViewer.M1();
                    photoViewer.I1();
                    photoViewer.f0.invalidate();
                    for (ClippingImageView clippingImageView : clippingImageViewArr) {
                        clippingImageView.setVisibility(8);
                    }
                    el8 el8Var = photoViewer.p4;
                    if (el8Var != null) {
                        el8Var.a.v0(true, true);
                    }
                    el8 el8Var2 = photoViewer.q4;
                    if (el8Var2 != null && !el8Var2.s) {
                        el8Var2.a.v0(false, true);
                    }
                    if (list != null && (i3 = photoViewer.d2) != 3 && i3 != 1 && ((dl8Var = photoViewer.d) == null || !dl8Var.P())) {
                        photoViewer.W0();
                    }
                    doc docVar = photoViewer.G2;
                    if (docVar != null && docVar.c0() && photoViewer.s1 && !photoViewer.g7.isEmpty()) {
                        photoViewer.B1(photoViewer.G2.S());
                        photoViewer.q1(true);
                    }
                    if (photoViewer.s4) {
                        photoViewer.G0(num.intValue());
                    }
                    if (dl8Var2 != null) {
                        dl8Var2.e();
                        break;
                    }
                }
                break;
            case 8:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                boolean[] zArr = (boolean[]) this.d;
                TLRPC.GlobalPrivacySettings globalPrivacySettings = (TLRPC.GlobalPrivacySettings) this.e;
                TL_account.setGlobalPrivacySettings setglobalprivacysettings = (TL_account.setGlobalPrivacySettings) this.f;
                if (tL_error4 != null) {
                    privacyControlActivity.L0();
                    break;
                } else {
                    zArr[1] = true;
                    if (globalPrivacySettings != null) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings2 = setglobalprivacysettings.settings;
                        globalPrivacySettings.new_noncontact_peers_require_premium = globalPrivacySettings2.new_noncontact_peers_require_premium;
                        int i9 = globalPrivacySettings2.flags;
                        globalPrivacySettings.flags = i9;
                        globalPrivacySettings.disallowed_stargifts = globalPrivacySettings2.disallowed_stargifts;
                        long j3 = globalPrivacySettings2.noncontact_peers_paid_stars;
                        if (j3 > 0) {
                            globalPrivacySettings.flags = i9 | 32;
                            globalPrivacySettings.noncontact_peers_paid_stars = j3;
                        } else {
                            globalPrivacySettings.flags = i9 & (-33);
                            globalPrivacySettings.noncontact_peers_paid_stars = 0L;
                        }
                    }
                    if (zArr[0]) {
                        privacyControlActivity.B0();
                    }
                    privacyControlActivity.getNotificationCenter().k(50, new Object[0]);
                    break;
                }
            case 9:
                pv8 pv8Var = (pv8) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.f;
                PrivacyControlActivity privacyControlActivity2 = pv8Var.d;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    e41 Q = m41.b0(privacyControlActivity2).Q(R.raw.contact_check, 36, kh6.M0(2131746524, null));
                    Q.j = 5000;
                    Q.j();
                    break;
                } else {
                    if (userFull != null) {
                        int i10 = userFull.flags2;
                        if (tL_birthday == null) {
                            userFull.flags2 = i10 & (-33);
                        } else {
                            userFull.flags2 = i10 | 32;
                        }
                        userFull.birthday = tL_birthday;
                        privacyControlActivity2.getMessagesStorage().m2(userFull, false);
                    }
                    if (tL_error5 != null && (str = tL_error5.text) != null && str.startsWith("FLOOD_WAIT_")) {
                        if (privacyControlActivity2.getParentActivity() != null) {
                            Activity parentActivity = privacyControlActivity2.getParentActivity();
                            iwbVar = ((e) privacyControlActivity2).resourceProvider;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, iwbVar, parentActivity);
                            alertDialog$Builder.a.S = kh6.M0(2131746520, null);
                            alertDialog$Builder.a.U = kh6.M0(2131746521, null);
                            alertDialog$Builder.j(kh6.M0(2131747497, null), null);
                            privacyControlActivity2.showDialog(alertDialog$Builder.a);
                            break;
                        }
                    } else {
                        lu2.u(null, 2131743467, m41.b0(privacyControlActivity2), R.raw.error, 36);
                        break;
                    }
                }
                break;
            case 10:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                dx8 dx8Var = (dx8) this.f;
                RectF rectF = ProfileActivity.s7;
                if (!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                    dx8Var.a(1);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    alertDialog$Builder2.a.S = kh6.M0(R.string.AppName, null);
                    alertDialog$Builder2.a.U = kh6.a0(null, null, 2131754343, sx2.m(0, user.first_name, user.last_name));
                    alertDialog$Builder2.j(kh6.M0(2131747497, null), new p68(dx8Var, (byte) 19));
                    alertDialog$Builder2.g(kh6.M0(2131752563, null), null);
                    profileActivity.showDialog(alertDialog$Builder2.a);
                    break;
                }
                break;
            case 11:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                String str2 = (String) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.f;
                RectF rectF2 = ProfileActivity.s7;
                if (tLObject3 instanceof TL_fragment.TL_collectibleInfo) {
                    lu4.a(profileActivity2.getParentActivity(), 1, str2, user2, (TL_fragment.TL_collectibleInfo) tLObject3, profileActivity2.A0);
                    break;
                } else {
                    m41.e0(tL_error6);
                    break;
                }
            case 12:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                bz8 bz8Var = (bz8) this.e;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.f;
                RectF rectF3 = ProfileActivity.s7;
                if (tLObject4 instanceof TL_fragment.TL_collectibleInfo) {
                    TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) tLObject4;
                    if (profileActivity3.e1 != 0) {
                        profileActivity3.getMessagesController().X1(Long.valueOf(profileActivity3.e1));
                    } else {
                        profileActivity3.getMessagesController().M0(Long.valueOf(profileActivity3.f1));
                    }
                    String str3 = "@" + tL_username.username;
                    String format = kh6.D0().n0().format(new Date(tL_collectibleInfo.purchase_date * 1000));
                    String e = lj0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
                    String e2 = lj0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
                    e41 w = new m41(bz8Var.s1, profileActivity3.A0).w(R.drawable.filled_username, bm.a4(bm.V2(kh6.a0(null, null, 2131750473, str3, format, e, TextUtils.isEmpty(e2) ? "" : bh4.y("(", e2, ")"))), new kk8(profileActivity3, tL_collectibleInfo, (byte) 22)));
                    px8 px8Var = new px8(profileActivity3, tL_collectibleInfo, null == true ? 1 : 0);
                    i31 i31Var = w.e;
                    if (i31Var != null) {
                        i31Var.setOnClickListener(px8Var);
                    }
                    w.k(false);
                    break;
                } else {
                    m41.e0(tL_error7);
                    break;
                }
            case 13:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                TLRPC.UserFull userFull2 = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.f;
                RectF rectF4 = ProfileActivity.s7;
                profileActivity4.N2(tLObject5, userFull2, tL_birthday2, tL_error8);
                break;
            case 14:
                o09 o09Var = (o09) this.b;
                String str4 = (String) this.e;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.f;
                e eVar = o09Var.e;
                if (str4.equals(o09Var.E)) {
                    if (!o09Var.x && (eVar instanceof ProfileActivity)) {
                        try {
                            ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                            ((ProfileActivity) eVar).P.d.setText(kh6.M0(2131745140, null));
                        } catch (Exception e3) {
                            mf4.g(e3, true);
                        }
                    }
                    o09Var.x = true;
                    o09Var.r = arrayList6;
                    o09Var.s = arrayList7;
                    o09Var.n = arrayList8;
                    o09Var.f();
                    if (eVar instanceof ProfileActivity) {
                        try {
                            ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                            break;
                        } catch (Exception e4) {
                            mf4.g(e4, true);
                            return;
                        }
                    }
                }
                break;
            case 15:
                i99 i99Var = (i99) this.b;
                ArrayList arrayList9 = (ArrayList) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                h99 h99Var = (h99) this.e;
                pa7 pa7Var = (pa7) this.f;
                int i11 = i99Var.a;
                xi7.s1(i11).k4(arrayList9, true);
                xi7.s1(i11).d4(arrayList10, true);
                h99Var.e = pa7Var;
                if (pa7Var != null) {
                    pa7Var.l(h99Var.a, h99Var.b);
                }
                i99Var.l();
                dv7.f(i11).k(dv7.H1, new Object[0]);
                break;
            case 16:
                i99 i99Var2 = (i99) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                ArrayList<Integer> arrayList11 = (ArrayList) this.c;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.f;
                if (tLObject6 instanceof TLRPC.TL_messages_messages) {
                    ArrayList<TLRPC.Message> arrayList12 = ((TLRPC.TL_messages_messages) tLObject6).messages;
                    arrayList11.clear();
                    int size = arrayList12.size();
                    int i12 = 0;
                    while (i12 < size) {
                        TLRPC.Message message = arrayList12.get(i12);
                        i12++;
                        arrayList11.add(Integer.valueOf(message.id));
                    }
                    tL_messages_sendQuickReplyMessages.id = arrayList11;
                    for (int i13 = 0; i13 < arrayList11.size(); i13++) {
                        tL_messages_sendQuickReplyMessages.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(i99Var2.a).sendRequest(tL_messages_sendQuickReplyMessages, null);
                    break;
                } else {
                    mf4.d("received " + tLObject6 + " " + tL_error9 + " on getQuickReplyMessages when trying to send quick reply");
                    break;
                }
            case 17:
                i99 i99Var3 = (i99) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                ArrayList arrayList15 = (ArrayList) this.e;
                Runnable runnable2 = (Runnable) this.f;
                i99Var3.e = false;
                int i14 = i99Var3.a;
                xi7.s1(i14).k4(arrayList13, true);
                xi7.s1(i14).d4(arrayList14, true);
                ArrayList arrayList16 = i99Var3.b;
                arrayList16.clear();
                arrayList16.addAll(arrayList15);
                if (runnable2 != null) {
                    runnable2.run();
                } else {
                    i99Var3.i(null, false);
                }
                dv7.f(i14).k(dv7.H1, new Object[0]);
                break;
            case 18:
                jl9 jl9Var = (jl9) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                int[] iArr = (int[]) this.e;
                g05 g05Var = (g05) this.f;
                jl9Var.getClass();
                if (tLObject7 instanceof TL_stars.resaleStarGifts) {
                    ArrayList arrayList17 = new ArrayList();
                    ArrayList<TL_stars.StarGiftAttribute> arrayList18 = ((TL_stars.resaleStarGifts) tLObject7).attributes;
                    int size2 = arrayList18.size();
                    int i15 = 0;
                    while (i15 < size2) {
                        TL_stars.StarGiftAttribute starGiftAttribute = arrayList18.get(i15);
                        i15++;
                        TL_stars.StarGiftAttribute starGiftAttribute2 = starGiftAttribute;
                        if (starGiftAttribute2 instanceof TL_stars.starGiftAttributeModel) {
                            arrayList17.add((TL_stars.starGiftAttributeModel) starGiftAttribute2);
                        }
                    }
                    TLRPC.Document o0 = jl9.o0(arrayList17);
                    if (o0 != null) {
                        jl9Var.J.put(Long.valueOf(starGift.id), o0);
                    }
                }
                int i16 = iArr[0] - 1;
                iArr[0] = i16;
                if (i16 == 0 && g05Var.isShowing()) {
                    g05Var.D0(jl9Var.b0());
                    break;
                }
                break;
            case 19:
                TLObject tLObject8 = (TLObject) this.b;
                HashMap hashMap = (HashMap) this.c;
                boolean[] zArr2 = (boolean[]) this.d;
                g05 g05Var2 = (g05) this.e;
                wd8 wd8Var = (wd8) this.f;
                if (tLObject8 instanceof TL_stars.resaleStarGifts) {
                    ArrayList<TL_stars.StarGift> arrayList19 = ((TL_stars.resaleStarGifts) tLObject8).gifts;
                    int size3 = arrayList19.size();
                    int i17 = 0;
                    while (i17 < size3) {
                        TL_stars.StarGift starGift2 = arrayList19.get(i17);
                        i17++;
                        TL_stars.StarGift starGift3 = starGift2;
                        if ((starGift3 instanceof TL_stars.TL_starGiftUnique) && (stargiftattributemodel = (TL_stars.starGiftAttributeModel) s5b.i(starGift3.attributes, TL_stars.starGiftAttributeModel.class)) != null && stargiftattributemodel.document != null) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift3;
                            ik resellAmount = tL_starGiftUnique.getResellAmount(jk.b);
                            double c = !resellAmount.l() ? resellAmount.c() : jl9.t0(tL_starGiftUnique.getResellAmount(jk.a).a());
                            if (c >= 0.0d && ((d = (Double) hashMap.get(Long.valueOf(stargiftattributemodel.document.id))) == null || c < d.doubleValue())) {
                                hashMap.put(Long.valueOf(stargiftattributemodel.document.id), Double.valueOf(c));
                            }
                        }
                    }
                }
                zArr2[0] = true;
                if (g05Var2.isShowing()) {
                    wd8Var.run();
                    break;
                }
                break;
            case 20:
                ((m9a) this.b).o((View) this.c, Long.valueOf(((bn) this.d).documentId), (TLRPC.Document) this.e, ((u8a) this.f).w, null);
                break;
            case 21:
                aaa aaaVar = (aaa) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.e;
                TLRPC.User user3 = (TLRPC.User) this.f;
                if (tL_error10 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject9;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    aaaVar.T0(user3, twoStepVerificationActivity.e0(), twoStepVerificationActivity);
                    break;
                }
                break;
            case 22:
                jba jbaVar = (jba) this.b;
                TLRPC.User user4 = (TLRPC.User) this.c;
                String str5 = (String) this.d;
                kb9 kb9Var = (kb9) this.e;
                TL_stories.StoryView storyView = (TL_stories.StoryView) this.f;
                ArrayList arrayList20 = new ArrayList();
                arrayList20.add(user4);
                xba xbaVar = jbaVar.b;
                sx2.r(xbaVar.w).i(arrayList20, false);
                new m41(xbaVar, xbaVar.s).Q(R.raw.ic_ban, 36, kh6.a0(null, null, 2131751424, str5)).j();
                kb9Var.a(true, xbaVar.b(storyView) ? 1.0f : 0.5f);
                break;
            case 23:
                yca ycaVar = (yca) this.b;
                TLObject tLObject10 = (TLObject) this.c;
                TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = (TLRPC.TL_inputStorePaymentGiftPremium) this.d;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.e;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.f;
                int i18 = ycaVar.P1;
                e eVar2 = ycaVar.n1;
                if (tLObject10 instanceof TLRPC.TL_boolTrue) {
                    lj0 h = lj0.h();
                    Activity parentActivity2 = eVar2.getParentActivity();
                    k5 a = k5.a(i18);
                    i37 i37Var = new i37((byte) 7, false);
                    i37Var.T(ycaVar.V1.h);
                    h.k(parentActivity2, a, tL_inputStorePaymentGiftPremium, Collections.singletonList(i37Var.f()));
                    break;
                } else if (tL_error11 != null) {
                    dk.c0(i18, tL_error11, eVar2, tL_payments_canPurchaseStore, new Object[0]);
                    break;
                }
                break;
            case 24:
                qfa qfaVar = (qfa) this.b;
                lfa lfaVar = (lfa) this.c;
                HashMap hashMap2 = (HashMap) this.d;
                String str6 = (String) this.e;
                pcb pcbVar = (pcb) this.f;
                if (((jfa) lfaVar.d.get(0)).f != null) {
                    lfaVar.b();
                } else {
                    qfaVar.F.putAll(hashMap2);
                    qfaVar.G.put(str6, lfaVar);
                    qfa qfaVar2 = lfaVar.o;
                    qfaVar2.getNotificationCenter().k(dv7.y1, lfaVar.e);
                    lfaVar.l = SystemClock.elapsedRealtime();
                    ArrayList arrayList21 = lfaVar.d;
                    int size4 = arrayList21.size();
                    for (int i19 = 0; i19 < size4; i19++) {
                        qfaVar2.getFileLoader().j0(false, 67108864, ((jfa) arrayList21.get(i19)).a, true);
                    }
                    qfaVar.getNotificationCenter().k(dv7.x1, str6);
                    pcbVar.a(str6);
                }
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    break;
                } catch (Throwable th) {
                    mf4.g(th, true);
                    return;
                }
            case 25:
                qfa qfaVar3 = (qfa) this.b;
                cfa cfaVar = (cfa) this.c;
                File file = (File) this.d;
                TLRPC.Document document2 = (TLRPC.Document) this.e;
                pa7 pa7Var2 = (pa7) this.f;
                cfaVar.l = null;
                cfaVar.m.k.attachPath = file.toString();
                if (!document2.thumbs.isEmpty()) {
                    TLRPC.PhotoSize photoSize = document2.thumbs.get(0);
                    if (!(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                        cfaVar.g = photoSize;
                        cfaVar.h = document2;
                    }
                }
                ArrayList arrayList22 = new ArrayList();
                arrayList22.add(pa7Var2.k);
                qfaVar3.getMessagesStorage().l1(arrayList22, false, true, false, 0, false, pa7Var2.r1 ? 1 : 0, 0L);
                cfaVar.p = true;
                qfaVar3.L(cfaVar, -1);
                qfaVar3.getNotificationCenter().k(51, cfaVar.m.k);
                break;
            case 26:
                qfa qfaVar4 = (qfa) this.b;
                File file2 = (File) this.c;
                bm.f3(new q5a((Object) qfaVar4, (Object) qfaVar4.z(file2.toString(), null, false), this.d, (Object) file2, this.e, this.f, (byte) 3));
                break;
            case 27:
                a();
                break;
            case 28:
                s5b s5bVar = (s5b) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.c;
                pg2 pg2Var = (pg2) this.d;
                TLObject tLObject11 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error12 != null) {
                    pg2Var.a(Boolean.FALSE, tL_error12.text);
                    break;
                } else {
                    if (tLObject11 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject11;
                        paymentForm.invoice.recurring = true;
                        xi7.s1(s5bVar.a).k4(paymentForm.users, false);
                        pVar2 = new p(paymentForm, tL_inputInvoiceStars, null);
                    } else if (tLObject11 instanceof TLRPC.PaymentReceipt) {
                        pVar2 = new p((TLRPC.PaymentReceipt) tLObject11);
                    }
                    if (pVar2 != null) {
                        pVar2.a1 = new hoa(pg2Var, (byte) 10);
                        e Q2 = LaunchActivity.Q();
                        if (Q2 != null) {
                            if (bm.v1(Q2)) {
                                jh0 jh0Var = new jh0();
                                jh0Var.a = true;
                                Q2.showAsSheet(pVar2, jh0Var);
                                break;
                            } else {
                                Q2.presentFragment(pVar2);
                                break;
                            }
                        }
                    } else {
                        pg2Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                        break;
                    }
                }
                break;
            default:
                s5b s5bVar2 = (s5b) this.b;
                TLRPC.TL_error tL_error13 = (TLRPC.TL_error) this.c;
                kz4 kz4Var = (kz4) this.d;
                TLObject tLObject12 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars2 = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error13 != null) {
                    kz4Var.a(Boolean.FALSE, tL_error13.text);
                    break;
                } else {
                    if (tLObject12 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject12;
                        paymentForm2.invoice.recurring = true;
                        xi7.s1(s5bVar2.a).k4(paymentForm2.users, false);
                        pVar = new p(paymentForm2, tL_inputInvoiceStars2, null);
                    } else if (tLObject12 instanceof TLRPC.PaymentReceipt) {
                        pVar = new p((TLRPC.PaymentReceipt) tLObject12);
                    }
                    if (pVar != null) {
                        pVar.a1 = new hoa(kz4Var, (byte) 9);
                        e Q3 = LaunchActivity.Q();
                        if (Q3 != null) {
                            if (bm.v1(Q3)) {
                                jh0 jh0Var2 = new jh0();
                                jh0Var2.a = true;
                                Q3.showAsSheet(pVar, jh0Var2);
                                break;
                            } else {
                                Q3.presentFragment(pVar);
                                break;
                            }
                        }
                    } else {
                        kz4Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ww7(cx7 cx7Var, ArrayList arrayList, wn6 wn6Var, ArrayList arrayList2, Collection collection) {
        this.a = (byte) 0;
        this.b = cx7Var;
        this.c = arrayList;
        this.e = wn6Var;
        this.d = arrayList2;
        this.f = collection;
    }

    public /* synthetic */ ww7(i99 i99Var, TLObject tLObject, ArrayList arrayList, TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages, TLRPC.TL_error tL_error) {
        this.a = (byte) 16;
        this.b = i99Var;
        this.d = tLObject;
        this.c = arrayList;
        this.e = tL_messages_sendQuickReplyMessages;
        this.f = tL_error;
    }

    public /* synthetic */ ww7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
