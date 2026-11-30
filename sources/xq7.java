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
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.messenger.ImportingService;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ xq7(lu8 lu8Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = lu8Var;
        this.e = str;
        this.c = arrayList;
        this.d = arrayList2;
        this.f = arrayList3;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(4:8|9|(1:18)(5:11|12|(1:14)|15|16)|17)|5|6) */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b0, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b1, code lost:
    
        r3 = r11;
        r6 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00b3, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c0 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        long j;
        long j2;
        int i;
        rg7 rg7Var = (rg7) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        ArrayList arrayList3 = (ArrayList) this.e;
        qia qiaVar = (qia) this.f;
        int i2 = 0;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = rg7Var.b.queryFinalized("SELECT data, hash, time FROM star_gifts2 ORDER BY pos ASC", new Object[0]);
                int i3 = 0;
                long j3 = 0;
                while (sQLiteCursor.next()) {
                    try {
                        NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                        if (byteBufferValue != null) {
                            TL_stars.StarGift TLdeserialize = TL_stars.StarGift.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                            if (TLdeserialize != null) {
                                arrayList.add(TLdeserialize);
                            }
                            byteBufferValue.reuse();
                            i3 = (int) sQLiteCursor.longValue(1);
                            j3 = sQLiteCursor.longValue(2);
                        }
                    } catch (Exception e) {
                        e = e;
                        boolean z = true;
                        i2 = i3;
                        j = j3;
                        yc4.g(e, z);
                        j2 = j;
                        i = i2;
                        gl.d3(new ge(qiaVar, arrayList, i, j2, arrayList3, arrayList2));
                    }
                }
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj = arrayList.get(i4);
                    i4++;
                    TLRPC.Peer peer = ((TL_stars.StarGift) obj).released_by;
                    if (peer != null) {
                        long n = fg3.n(peer);
                        if (n > 0) {
                            arrayList4.add(Long.valueOf(n));
                        } else if (n < 0) {
                            arrayList5.add(Long.valueOf(-n));
                        }
                    }
                }
                if (!arrayList5.isEmpty()) {
                    rg7Var.R(TextUtils.join(",", arrayList5), arrayList2);
                }
                if (!arrayList4.isEmpty()) {
                    rg7Var.m0(arrayList4, arrayList3, false);
                }
                sQLiteCursor.dispose();
                i = i3;
                j2 = j3;
            } catch (Exception e2) {
                e = e2;
                j = 0;
            }
            gl.d3(new ge(qiaVar, arrayList, i, j2, arrayList3, arrayList2));
        } finally {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:305:0x08cd  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        boolean z;
        ArrayList arrayList;
        int i3;
        long j;
        m88 m88Var;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        bfb bfbVar;
        int i4;
        ef8 ef8Var;
        String str;
        kqb kqbVar;
        byte b = 7;
        byte b2 = 8;
        byte b3 = 2;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = null;
        p pVar = null;
        p pVar2 = null;
        p pVar3 = null;
        byte b4 = 1;
        switch (this.a) {
            case 0:
                ((dr7) this.b).C((ArrayList) this.c, (ej6) this.e, (ArrayList) this.d, (Collection) this.f);
                break;
            case 1:
                k28 k28Var = (k28) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                vi7 vi7Var = (vi7) this.d;
                rn4 rn4Var = (rn4) this.e;
                TL_account.verifyEmail verifyemail = (TL_account.verifyEmail) this.f;
                z28 z28Var = k28Var.a;
                if (tL_error == null) {
                    z28Var.C1.c(z28Var.F, (String) z28Var.t1.get("email"), null, null, null, null, null, null, null, null, vi7Var, rn4Var);
                    break;
                } else {
                    i = ((e) z28Var).currentAccount;
                    ij.c0(i, tL_error, z28Var, verifyemail, new Object[0]);
                    rn4Var.Z(null, null);
                    break;
                }
            case 2:
                v28 v28Var = (v28) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                Bundle bundle = (Bundle) this.d;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = (TLRPC.TL_auth_resendCode) this.f;
                v28Var.K = false;
                z28 z28Var2 = v28Var.R;
                if (tL_error2 == null) {
                    z28Var2.d1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    i2 = ((e) z28Var2).currentAccount;
                    hd c0 = ij.c0(i2, tL_error2, z28Var2, tL_auth_resendCode, new Object[0]);
                    if (c0 != null && tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                        c0.n0 = new r28(v28Var, b4);
                    }
                }
                z28Var2.z1();
                break;
            case 3:
                ((p) this.b).l0((TLRPC.TL_error) this.c, (TLObject) this.d, (String) this.e, (TL_account.getPassword) this.f);
                break;
            case 4:
                m88 m88Var2 = (m88) this.b;
                pbb pbbVar = (pbb) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.e;
                mcb mcbVar = (mcb) this.f;
                s78 s78Var = m88Var2.M0;
                g63 g63Var = m88Var2.l0;
                if (pbbVar != null) {
                    pbbVar.run();
                }
                if (tL_error3 == null || "STORY_NOT_MODIFIED".equals(tL_error3.text)) {
                    storyItem.parsedPrivacy = mcbVar;
                    ArrayList arrayList2 = mcbVar.b;
                    int i5 = mcbVar.a;
                    ArrayList arrayList3 = mcbVar.c;
                    ArrayList<TLRPC.PrivacyRule> arrayList4 = new ArrayList<>();
                    int i6 = 0;
                    while (i6 < arrayList2.size()) {
                        TLRPC.InputPrivacyRule inputPrivacyRule = (TLRPC.InputPrivacyRule) arrayList2.get(i6);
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
                                int i7 = 0;
                                while (i7 < tL_inputPrivacyValueDisallowUsers.users.size()) {
                                    i7 = a2f.c(i7, 1, tL_inputPrivacyValueDisallowUsers.users.get(i7).user_id, tL_privacyValueDisallowUsers.users);
                                    arrayList3 = arrayList3;
                                }
                                arrayList = arrayList3;
                                arrayList4.add(tL_privacyValueDisallowUsers);
                            } else {
                                arrayList = arrayList3;
                                if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowUsers) {
                                    TLRPC.TL_inputPrivacyValueAllowUsers tL_inputPrivacyValueAllowUsers = (TLRPC.TL_inputPrivacyValueAllowUsers) inputPrivacyRule;
                                    TLRPC.TL_privacyValueAllowUsers tL_privacyValueAllowUsers = new TLRPC.TL_privacyValueAllowUsers();
                                    int i8 = 0;
                                    while (i8 < tL_inputPrivacyValueAllowUsers.users.size()) {
                                        i8 = a2f.c(i8, 1, tL_inputPrivacyValueAllowUsers.users.get(i8).user_id, tL_privacyValueAllowUsers.users);
                                        i6 = i6;
                                    }
                                    i3 = i6;
                                    arrayList4.add(tL_privacyValueAllowUsers);
                                    i6 = i3 + 1;
                                    arrayList3 = arrayList;
                                }
                            }
                            i3 = i6;
                            i6 = i3 + 1;
                            arrayList3 = arrayList;
                        }
                        arrayList = arrayList3;
                        i3 = i6;
                        i6 = i3 + 1;
                        arrayList3 = arrayList;
                    }
                    ArrayList arrayList5 = arrayList3;
                    storyItem.privacy = arrayList4;
                    storyItem.close_friends = i5 == 1;
                    storyItem.contacts = i5 == 2;
                    storyItem.selected_contacts = i5 == 3;
                    ce7.s1(m88Var2.m2).O1().s0(storyItem.dialogId, storyItem, true);
                    m88Var2.L3 = true;
                    if (i5 == 4) {
                        new e31(s78Var, g63Var).Q(R.raw.contact_check, 36, sc6.N0("StorySharedToEveryone")).j();
                    } else if (i5 == 1) {
                        new e31(s78Var, g63Var).Q(R.raw.contact_check, 36, sc6.N0("StorySharedToCloseFriends")).j();
                    } else if (i5 == 2) {
                        if (arrayList5.isEmpty()) {
                            new e31(s78Var, g63Var).Q(R.raw.contact_check, 36, sc6.N0("StorySharedToAllContacts")).j();
                        } else {
                            new e31(s78Var, g63Var).Q(R.raw.contact_check, 36, sc6.G(arrayList5.size(), "StorySharedToAllContactsExcluded", new Object[0])).j();
                        }
                    } else if (i5 == 3) {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(arrayList5);
                        Iterator it = mcbVar.d.values().iterator();
                        while (it.hasNext()) {
                            hashSet.addAll((ArrayList) it.next());
                        }
                        z = false;
                        new e31(s78Var, g63Var).Q(R.raw.contact_check, 36, sc6.G(hashSet.size(), "StorySharedToContacts", new Object[0])).j();
                    }
                    z = false;
                } else {
                    ks2.v(null, 2131743526, new e31(s78Var, g63Var), R.raw.error, 36);
                    z = false;
                }
                m88Var2.c1(z);
                break;
            case 5:
                xg3 xg3Var = (xg3) this.b;
                yg3 yg3Var = (yg3) this.c;
                Long l = (Long) this.d;
                jeb jebVar = (jeb) this.e;
                Runnable runnable = (Runnable) this.f;
                if (xg3Var == null) {
                    xg3Var = yg3Var.e(l.longValue());
                }
                jebVar.Y(eeb.c(xg3Var));
                runnable.run();
                break;
            case 6:
                h88 h88Var = (h88) this.b;
                Activity activity = (Activity) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                cfb cfbVar = (cfb) this.e;
                k88 k88Var = (k88) this.f;
                jeb D = jeb.D(activity, h88Var.x.m2);
                c30 c30Var = h88Var.x.w2;
                long j2 = (c30Var == null || (bfbVar = (bfb) c30Var.c) == null) ? 0L : bfbVar.currentPosition;
                rab n = rab.n(h88Var.x.y1.f(), h88Var.x.y1.a);
                m88 m88Var3 = h88Var.x;
                n.e = m88Var3.l1;
                TL_stories.StoryItem storyItem3 = m88Var3.y1.a;
                if (storyItem3 != null && (messageMedia = storyItem3.media) != null && (document = messageMedia.document) != null) {
                    int i9 = 0;
                    while (true) {
                        if (i9 < document.attributes.size()) {
                            if (document.attributes.get(i9) instanceof TLRPC.TL_documentAttributeVideo) {
                                tL_documentAttributeVideo = (TLRPC.TL_documentAttributeVideo) document.attributes.get(i9);
                            } else {
                                i9++;
                            }
                        }
                    }
                    if (tL_documentAttributeVideo != null) {
                        j = (long) (tL_documentAttributeVideo.video_start_ts * 1000.0d);
                        n.e0 = j;
                        rab g = n.g();
                        g.b0 = true;
                        m88Var = h88Var.x;
                        TL_stories.StoryItem storyItem4 = m88Var.y1.a;
                        g.c0 = storyItem4.media.document;
                        g.d0 = new uu7(h88Var, storyItem4, storyItem2, b3);
                        if (m88Var.A0()) {
                            m88 m88Var4 = h88Var.x;
                            g.J0 = m88Var4.l1;
                            g.L0 = ce7.n5(m88Var4.y1.a.media);
                            l8b l8bVar = cfbVar.O0;
                            if (l8bVar instanceof f8b) {
                                g.K0 = ((f8b) l8bVar).E;
                            }
                        }
                        D.S(eeb.d(cfbVar), g, j2);
                        D.R = new x78(h88Var, b4);
                        D.S = new y78(h88Var, k88Var, null == true ? 1 : 0);
                        break;
                    }
                }
                j = 0;
                n.e0 = j;
                rab g2 = n.g();
                g2.b0 = true;
                m88Var = h88Var.x;
                TL_stories.StoryItem storyItem42 = m88Var.y1.a;
                g2.c0 = storyItem42.media.document;
                g2.d0 = new uu7(h88Var, storyItem42, storyItem2, b3);
                if (m88Var.A0()) {
                }
                D.S(eeb.d(cfbVar), g2, j2);
                D.R = new x78(h88Var, b4);
                D.S = new y78(h88Var, k88Var, null == true ? 1 : 0);
                break;
            case 7:
                v vVar = (v) this.b;
                ClippingImageView[] clippingImageViewArr = (ClippingImageView[]) this.d;
                ArrayList arrayList6 = (ArrayList) this.c;
                Integer num = (Integer) this.e;
                ef8 ef8Var2 = (ef8) this.f;
                PhotoViewer photoViewer = vVar.r;
                photoViewer.o4 = null;
                af8 af8Var = photoViewer.f0;
                if (af8Var != null && photoViewer.h0 != null) {
                    af8Var.setLayerType(0, null);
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
                    ff8 ff8Var = photoViewer.p4;
                    if (ff8Var != null) {
                        ff8Var.a.v0(true, true);
                    }
                    ff8 ff8Var2 = photoViewer.q4;
                    if (ff8Var2 != null && !ff8Var2.s) {
                        ff8Var2.a.v0(false, true);
                    }
                    if (arrayList6 != null && (i4 = photoViewer.d2) != 3 && i4 != 1 && ((ef8Var = photoViewer.d) == null || !ef8Var.P())) {
                        photoViewer.W0();
                    }
                    bic bicVar = photoViewer.G2;
                    if (bicVar != null && bicVar.c0() && photoViewer.s1 && !photoViewer.f7.isEmpty()) {
                        photoViewer.B1(photoViewer.G2.S());
                        photoViewer.q1(true);
                    }
                    if (photoViewer.s4) {
                        photoViewer.G0(num.intValue());
                    }
                    if (ef8Var2 != null) {
                        ef8Var2.e();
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
                    privacyControlActivity.K0();
                    break;
                } else {
                    zArr[1] = true;
                    if (globalPrivacySettings != null) {
                        TLRPC.GlobalPrivacySettings globalPrivacySettings2 = setglobalprivacysettings.settings;
                        globalPrivacySettings.new_noncontact_peers_require_premium = globalPrivacySettings2.new_noncontact_peers_require_premium;
                        int i10 = globalPrivacySettings2.flags;
                        globalPrivacySettings.flags = i10;
                        globalPrivacySettings.disallowed_stargifts = globalPrivacySettings2.disallowed_stargifts;
                        long j3 = globalPrivacySettings2.noncontact_peers_paid_stars;
                        if (j3 > 0) {
                            globalPrivacySettings.flags = i10 | 32;
                            globalPrivacySettings.noncontact_peers_paid_stars = j3;
                        } else {
                            globalPrivacySettings.flags = i10 & (-33);
                            globalPrivacySettings.noncontact_peers_paid_stars = 0L;
                        }
                    }
                    if (zArr[0]) {
                        privacyControlActivity.A0();
                    }
                    privacyControlActivity.getNotificationCenter().k(48, new Object[0]);
                    break;
                }
            case 9:
                rp8 rp8Var = (rp8) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.f;
                PrivacyControlActivity privacyControlActivity2 = rp8Var.d;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    w21 Q = e31.b0(privacyControlActivity2).Q(R.raw.contact_check, 36, sc6.M0(2131746577, null));
                    Q.j = 5000;
                    Q.j();
                    break;
                } else {
                    if (userFull != null) {
                        int i11 = userFull.flags2;
                        if (tL_birthday == null) {
                            userFull.flags2 = i11 & (-33);
                        } else {
                            userFull.flags2 = i11 | 32;
                        }
                        userFull.birthday = tL_birthday;
                        privacyControlActivity2.getMessagesStorage().l2(userFull, false);
                    }
                    if (tL_error5 != null && (str = tL_error5.text) != null && str.startsWith("FLOOD_WAIT_")) {
                        if (privacyControlActivity2.getParentActivity() != null) {
                            Activity parentActivity = privacyControlActivity2.getParentActivity();
                            kqbVar = ((e) privacyControlActivity2).resourceProvider;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, kqbVar, parentActivity);
                            alertDialog$Builder.a.S = sc6.M0(2131746573, null);
                            alertDialog$Builder.a.U = sc6.M0(2131746574, null);
                            alertDialog$Builder.j(sc6.M0(2131747550, null), null);
                            privacyControlActivity2.showDialog(alertDialog$Builder.a);
                            break;
                        }
                    } else {
                        ks2.v(null, 2131743526, e31.b0(privacyControlActivity2), R.raw.error, 36);
                        break;
                    }
                }
                break;
            case 10:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                ir8 ir8Var = (ir8) this.f;
                RectF rectF = ProfileActivity.Z6;
                if (!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                    ir8Var.a(1);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    alertDialog$Builder2.a.S = sc6.M0(R.string.AppName, null);
                    alertDialog$Builder2.a.U = sc6.a0(null, null, 2131754343, uv2.m(0, user.first_name, user.last_name));
                    alertDialog$Builder2.j(sc6.M0(2131747550, null), new t08(ir8Var, (byte) 19));
                    alertDialog$Builder2.g(sc6.M0(2131752562, null), null);
                    profileActivity.showDialog(alertDialog$Builder2.a);
                    break;
                }
                break;
            case 11:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                at8 at8Var = (at8) this.e;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.f;
                RectF rectF2 = ProfileActivity.Z6;
                if (tLObject3 instanceof TL_fragment.TL_collectibleInfo) {
                    TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) tLObject3;
                    if (profileActivity2.e1 != 0) {
                        profileActivity2.getMessagesController().X1(Long.valueOf(profileActivity2.e1));
                    } else {
                        profileActivity2.getMessagesController().M0(Long.valueOf(profileActivity2.f1));
                    }
                    String str2 = "@" + tL_username.username;
                    String format = sc6.D0().n0().format(new Date(tL_collectibleInfo.purchase_date * 1000));
                    String e = di0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
                    String e2 = di0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
                    w21 w = new e31(at8Var.w1, profileActivity2.A0).w(R.drawable.filled_username, gl.Y3(gl.T2(sc6.a0(null, null, 2131750472, str2, format, e, TextUtils.isEmpty(e2) ? "" : me4.y("(", e2, ")"))), new wp8(profileActivity2, tL_collectibleInfo, b)));
                    vw5 vw5Var = new vw5(profileActivity2, tL_collectibleInfo, (byte) 27);
                    a21 a21Var = w.e;
                    if (a21Var != null) {
                        a21Var.setOnClickListener(vw5Var);
                    }
                    w.k(false);
                    break;
                } else {
                    e31.e0(tL_error6);
                    break;
                }
            case 12:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                String str3 = (String) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.f;
                RectF rectF3 = ProfileActivity.Z6;
                if (tLObject4 instanceof TL_fragment.TL_collectibleInfo) {
                    yr4.a(profileActivity3.getParentActivity(), 1, str3, user2, (TL_fragment.TL_collectibleInfo) tLObject4, profileActivity3.A0);
                    break;
                } else {
                    e31.e0(tL_error7);
                    break;
                }
            case 13:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                TLRPC.UserFull userFull2 = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.f;
                RectF rectF4 = ProfileActivity.Z6;
                profileActivity4.C2(tLObject5, userFull2, tL_birthday2, tL_error8);
                break;
            case 14:
                lu8 lu8Var = (lu8) this.b;
                String str4 = (String) this.e;
                ArrayList arrayList7 = (ArrayList) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = (ArrayList) this.f;
                e eVar = lu8Var.e;
                if (str4.equals(lu8Var.E)) {
                    if (!lu8Var.x && (eVar instanceof ProfileActivity)) {
                        try {
                            ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                            ((ProfileActivity) eVar).P.d.setText(sc6.M0(2131745196, null));
                        } catch (Exception e3) {
                            yc4.g(e3, true);
                        }
                    }
                    lu8Var.x = true;
                    lu8Var.r = arrayList7;
                    lu8Var.s = arrayList8;
                    lu8Var.n = arrayList9;
                    lu8Var.f();
                    if (eVar instanceof ProfileActivity) {
                        try {
                            ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                            break;
                        } catch (Exception e4) {
                            yc4.g(e4, true);
                            return;
                        }
                    }
                }
                break;
            case 15:
                j39 j39Var = (j39) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                i39 i39Var = (i39) this.e;
                y57 y57Var = (y57) this.f;
                int i12 = j39Var.a;
                ce7.s1(i12).j4(arrayList10, true);
                ce7.s1(i12).c4(arrayList11, true);
                i39Var.e = y57Var;
                if (y57Var != null) {
                    y57Var.l(i39Var.a, i39Var.b);
                }
                j39Var.l();
                ep7.f(i12).k(ep7.F1, new Object[0]);
                break;
            case 16:
                j39 j39Var2 = (j39) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                ArrayList<Integer> arrayList12 = (ArrayList) this.c;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.f;
                if (tLObject6 instanceof TLRPC.TL_messages_messages) {
                    ArrayList<TLRPC.Message> arrayList13 = ((TLRPC.TL_messages_messages) tLObject6).messages;
                    arrayList12.clear();
                    int size = arrayList13.size();
                    int i13 = 0;
                    while (i13 < size) {
                        TLRPC.Message message = arrayList13.get(i13);
                        i13++;
                        arrayList12.add(Integer.valueOf(message.id));
                    }
                    tL_messages_sendQuickReplyMessages.id = arrayList12;
                    for (int i14 = 0; i14 < arrayList12.size(); i14++) {
                        tL_messages_sendQuickReplyMessages.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(j39Var2.a).sendRequest(tL_messages_sendQuickReplyMessages, null);
                    break;
                } else {
                    yc4.d("received " + tLObject6 + " " + tL_error9 + " on getQuickReplyMessages when trying to send quick reply");
                    break;
                }
            case 17:
                j39 j39Var3 = (j39) this.b;
                ArrayList arrayList14 = (ArrayList) this.c;
                ArrayList arrayList15 = (ArrayList) this.d;
                ArrayList arrayList16 = (ArrayList) this.e;
                Runnable runnable2 = (Runnable) this.f;
                j39Var3.e = false;
                int i15 = j39Var3.a;
                ce7.s1(i15).j4(arrayList14, true);
                ce7.s1(i15).c4(arrayList15, true);
                ArrayList arrayList17 = j39Var3.b;
                arrayList17.clear();
                arrayList17.addAll(arrayList16);
                if (runnable2 != null) {
                    runnable2.run();
                } else {
                    j39Var3.i(null, false);
                }
                ep7.f(i15).k(ep7.F1, new Object[0]);
                break;
            case 18:
                ((y3a) this.b).o((View) this.c, Long.valueOf(((gm) this.d).documentId), (TLRPC.Document) this.e, ((h3a) this.f).w, null);
                break;
            case 19:
                m4a m4aVar = (m4a) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.e;
                TLRPC.User user3 = (TLRPC.User) this.f;
                if (tL_error10 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject7;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.d0(password);
                    m4aVar.Z0(user3, twoStepVerificationActivity.c0(), twoStepVerificationActivity);
                    break;
                }
                break;
            case 20:
                w5a w5aVar = (w5a) this.b;
                TLRPC.User user4 = (TLRPC.User) this.c;
                String str5 = (String) this.d;
                m59 m59Var = (m59) this.e;
                TL_stories.StoryView storyView = (TL_stories.StoryView) this.f;
                ArrayList arrayList18 = new ArrayList();
                arrayList18.add(user4);
                k6a k6aVar = w5aVar.b;
                uv2.r(k6aVar.w).i(arrayList18, false);
                new e31(k6aVar, k6aVar.s).Q(R.raw.ic_ban, 36, sc6.a0(null, null, 2131751423, str5)).j();
                m59Var.a(true, k6aVar.b(storyView) ? 1.0f : 0.5f);
                break;
            case 21:
                l7a l7aVar = (l7a) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = (TLRPC.TL_inputStorePaymentGiftPremium) this.d;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.e;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.f;
                int i16 = l7aVar.T1;
                e eVar2 = l7aVar.r1;
                if (tLObject8 instanceof TLRPC.TL_boolTrue) {
                    di0 h = di0.h();
                    Activity parentActivity2 = eVar2.getParentActivity();
                    k5 a = k5.a(i16);
                    uy6 uy6Var = new uy6(b, (boolean) (null == true ? 1 : 0));
                    uy6Var.O(l7aVar.Z1.h);
                    h.k(parentActivity2, a, tL_inputStorePaymentGiftPremium, Collections.singletonList(uy6Var.g()));
                    break;
                } else if (tL_error11 != null) {
                    ij.c0(i16, tL_error11, eVar2, tL_payments_canPurchaseStore, new Object[0]);
                    break;
                }
                break;
            case 22:
                eaa eaaVar = (eaa) this.b;
                z9a z9aVar = (z9a) this.c;
                HashMap hashMap = (HashMap) this.d;
                String str6 = (String) this.e;
                t6b t6bVar = (t6b) this.f;
                if (((w9a) z9aVar.d.get(0)).f != null) {
                    z9aVar.b();
                } else {
                    eaaVar.F.putAll(hashMap);
                    eaaVar.G.put(str6, z9aVar);
                    eaa eaaVar2 = z9aVar.o;
                    eaaVar2.getNotificationCenter().k(ep7.w1, z9aVar.e);
                    z9aVar.l = SystemClock.elapsedRealtime();
                    ArrayList arrayList19 = z9aVar.d;
                    int size2 = arrayList19.size();
                    for (int i17 = 0; i17 < size2; i17++) {
                        eaaVar2.getFileLoader().i0(false, 67108864, ((w9a) arrayList19.get(i17)).a, true);
                    }
                    eaaVar.getNotificationCenter().k(ep7.v1, str6);
                    t6bVar.a(str6);
                }
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    break;
                } catch (Throwable th) {
                    yc4.g(th, true);
                    return;
                }
            case 23:
                eaa eaaVar3 = (eaa) this.b;
                p9a p9aVar = (p9a) this.c;
                File file = (File) this.d;
                TLRPC.Document document2 = (TLRPC.Document) this.e;
                y57 y57Var2 = (y57) this.f;
                p9aVar.l = null;
                p9aVar.m.k.attachPath = file.toString();
                if (!document2.thumbs.isEmpty()) {
                    TLRPC.PhotoSize photoSize = document2.thumbs.get(0);
                    if (!(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                        p9aVar.g = photoSize;
                        p9aVar.h = document2;
                    }
                }
                ArrayList arrayList20 = new ArrayList();
                arrayList20.add(y57Var2.k);
                eaaVar3.getMessagesStorage().k1(arrayList20, false, true, false, 0, false, y57Var2.r1 ? 1 : 0, 0L);
                p9aVar.p = true;
                eaaVar3.L(p9aVar, -1);
                eaaVar3.getNotificationCenter().k(49, p9aVar.m.k);
                break;
            case 24:
                eaa eaaVar4 = (eaa) this.b;
                File file2 = (File) this.c;
                gl.d3(new r8a(eaaVar4, eaaVar4.z(file2.toString(), null, false), (y57) this.d, file2, (p9a) this.e, (String) this.f, (byte) 0));
                break;
            case 25:
                wza wzaVar = (wza) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.c;
                ze2 ze2Var = (ze2) this.d;
                TLObject tLObject9 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error12 != null) {
                    ze2Var.a(Boolean.FALSE, tL_error12.text);
                    break;
                } else {
                    if (tLObject9 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject9;
                        paymentForm.invoice.recurring = true;
                        ce7.s1(wzaVar.a).j4(paymentForm.users, false);
                        pVar3 = new p(paymentForm, tL_inputInvoiceStars, null);
                    } else if (tLObject9 instanceof TLRPC.PaymentReceipt) {
                        pVar3 = new p((TLRPC.PaymentReceipt) tLObject9);
                    }
                    if (pVar3 != null) {
                        pVar3.a1 = new qia(ze2Var, (byte) 10);
                        e Q2 = LaunchActivity.Q();
                        if (Q2 != null) {
                            if (gl.t1(Q2)) {
                                bg0 bg0Var = new bg0();
                                bg0Var.a = true;
                                Q2.showAsSheet(pVar3, bg0Var);
                                break;
                            } else {
                                Q2.presentFragment(pVar3);
                                break;
                            }
                        }
                    } else {
                        ze2Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                        break;
                    }
                }
                break;
            case 26:
                wza wzaVar2 = (wza) this.b;
                TLRPC.TL_error tL_error13 = (TLRPC.TL_error) this.c;
                fw4 fw4Var = (fw4) this.d;
                TLObject tLObject10 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars2 = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error13 != null) {
                    fw4Var.a(Boolean.FALSE, tL_error13.text);
                    break;
                } else {
                    if (tLObject10 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject10;
                        paymentForm2.invoice.recurring = true;
                        ce7.s1(wzaVar2.a).j4(paymentForm2.users, false);
                        pVar2 = new p(paymentForm2, tL_inputInvoiceStars2, null);
                    } else if (tLObject10 instanceof TLRPC.PaymentReceipt) {
                        pVar2 = new p((TLRPC.PaymentReceipt) tLObject10);
                    }
                    if (pVar2 != null) {
                        pVar2.a1 = new qia(fw4Var, (byte) 9);
                        e Q3 = LaunchActivity.Q();
                        if (Q3 != null) {
                            if (gl.t1(Q3)) {
                                bg0 bg0Var2 = new bg0();
                                bg0Var2.a = true;
                                Q3.showAsSheet(pVar2, bg0Var2);
                                break;
                            } else {
                                Q3.presentFragment(pVar2);
                                break;
                            }
                        }
                    } else {
                        fw4Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                        break;
                    }
                }
                break;
            case 27:
                wza wzaVar3 = (wza) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                String str7 = (String) this.d;
                TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) this.e;
                zec zecVar = (zec) this.f;
                zArr2[0] = true;
                wzaVar3.Z(str7, chatInvite, new g35(zecVar, (byte) 1));
                break;
            case 28:
                a();
                break;
            default:
                wza wzaVar4 = (wza) this.b;
                TLRPC.TL_error tL_error14 = (TLRPC.TL_error) this.c;
                zec zecVar2 = (zec) this.d;
                TLObject tLObject11 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars3 = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error14 != null) {
                    zecVar2.a(Boolean.FALSE, tL_error14.text);
                    break;
                } else {
                    if (tLObject11 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm3 = (TLRPC.PaymentForm) tLObject11;
                        paymentForm3.invoice.recurring = true;
                        ce7.s1(wzaVar4.a).j4(paymentForm3.users, false);
                        pVar = new p(paymentForm3, tL_inputInvoiceStars3, null);
                    } else if (tLObject11 instanceof TLRPC.PaymentReceipt) {
                        pVar = new p((TLRPC.PaymentReceipt) tLObject11);
                    }
                    if (pVar != null) {
                        pVar.a1 = new qia(zecVar2, b2);
                        e Q4 = LaunchActivity.Q();
                        if (Q4 != null) {
                            if (gl.t1(Q4)) {
                                bg0 bg0Var3 = new bg0();
                                bg0Var3.a = true;
                                Q4.showAsSheet(pVar, bg0Var3);
                                break;
                            } else {
                                Q4.presentFragment(pVar);
                                break;
                            }
                        }
                    } else {
                        zecVar2.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ xq7(dr7 dr7Var, ArrayList arrayList, ej6 ej6Var, ArrayList arrayList2, Collection collection) {
        this.a = (byte) 0;
        this.b = dr7Var;
        this.c = arrayList;
        this.e = ej6Var;
        this.d = arrayList2;
        this.f = collection;
    }

    public /* synthetic */ xq7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ xq7(Object obj, Object obj2, ArrayList arrayList, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = arrayList;
        this.e = obj3;
        this.f = obj4;
    }
}
