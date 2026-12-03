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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class zt7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ zt7(px8 px8Var, String str, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        this.a = (byte) 14;
        this.b = px8Var;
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
        pj7 pj7Var = (pj7) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        ArrayList arrayList3 = (ArrayList) this.e;
        xoa xoaVar = (xoa) this.f;
        int i2 = 0;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = pj7Var.b.queryFinalized("SELECT data, hash, time FROM star_gifts2 ORDER BY pos ASC", new Object[0]);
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
                        ve4.g(e, z);
                        j2 = j;
                        i = i2;
                        ol.d3(new oe(xoaVar, arrayList, i, j2, arrayList3, arrayList2));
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
                        long n = uh3.n(peer);
                        if (n > 0) {
                            arrayList4.add(Long.valueOf(n));
                        } else if (n < 0) {
                            arrayList5.add(Long.valueOf(-n));
                        }
                    }
                }
                if (!arrayList5.isEmpty()) {
                    pj7Var.R(TextUtils.join(",", arrayList5), arrayList2);
                }
                if (!arrayList4.isEmpty()) {
                    pj7Var.m0(arrayList4, arrayList3, false);
                }
                sQLiteCursor.dispose();
                i = i3;
                j2 = j3;
            } catch (Exception e2) {
                e = e2;
                j = 0;
            }
            ol.d3(new oe(xoaVar, arrayList, i, j2, arrayList3, arrayList2));
        } finally {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2;
        boolean z;
        int i3;
        TLRPC.MessageMedia messageMedia;
        TLRPC.Document document;
        gib gibVar;
        int i4;
        hi8 hi8Var;
        String str;
        stb stbVar;
        byte b = 9;
        byte b2 = 8;
        byte b3 = 7;
        TLRPC.TL_documentAttributeVideo tL_documentAttributeVideo = null;
        p pVar = null;
        p pVar2 = null;
        p pVar3 = null;
        byte b4 = 1;
        switch (this.a) {
            case 0:
                ((fu7) this.b).C((ArrayList) this.c, (am6) this.e, (ArrayList) this.d, (Collection) this.f);
                break;
            case 1:
                l58 l58Var = (l58) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                of7 of7Var = (of7) this.d;
                tp4 tp4Var = (tp4) this.e;
                TL_account.verifyEmail verifyemail = (TL_account.verifyEmail) this.f;
                b68 b68Var = l58Var.a;
                if (tL_error == null) {
                    b68Var.C1.c(b68Var.F, (String) b68Var.t1.get("email"), null, null, null, null, null, null, null, null, of7Var, tp4Var);
                    break;
                } else {
                    i = ((e) b68Var).currentAccount;
                    qj.c0(i, tL_error, b68Var, verifyemail, new Object[0]);
                    tp4Var.b0(null, null);
                    break;
                }
            case 2:
                x58 x58Var = (x58) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                Bundle bundle = (Bundle) this.d;
                TLObject tLObject = (TLObject) this.e;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = (TLRPC.TL_auth_resendCode) this.f;
                x58Var.K = false;
                b68 b68Var2 = x58Var.R;
                if (tL_error2 == null) {
                    b68Var2.e1(bundle, (TLRPC.TL_auth_sentCode) tLObject, true);
                } else {
                    i2 = ((e) b68Var2).currentAccount;
                    pd c0 = qj.c0(i2, tL_error2, b68Var2, tL_auth_resendCode, new Object[0]);
                    if (c0 != null && tL_error2.text.contains("PHONE_CODE_EXPIRED")) {
                        c0.n0 = new s58(x58Var, b4);
                    }
                }
                b68Var2.A1();
                break;
            case 3:
                ((p) this.b).n0((TLRPC.TL_error) this.c, (TLObject) this.d, (String) this.e, (TL_account.getPassword) this.f);
                break;
            case 4:
                ob8 ob8Var = (ob8) this.b;
                ieb iebVar = (ieb) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.e;
                qfb qfbVar = (qfb) this.f;
                ta8 ta8Var = ob8Var.W0;
                w73 w73Var = ob8Var.v0;
                if (iebVar != null) {
                    iebVar.run();
                }
                if (tL_error3 == null || "STORY_NOT_MODIFIED".equals(tL_error3.text)) {
                    storyItem.parsedPrivacy = qfbVar;
                    ArrayList arrayList = qfbVar.b;
                    int i5 = qfbVar.a;
                    ArrayList arrayList2 = qfbVar.c;
                    ArrayList<TLRPC.PrivacyRule> arrayList3 = new ArrayList<>();
                    int i6 = 0;
                    while (i6 < arrayList.size()) {
                        TLRPC.InputPrivacyRule inputPrivacyRule = (TLRPC.InputPrivacyRule) arrayList.get(i6);
                        if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowAll) {
                            arrayList3.add(new TLRPC.TL_privacyValueAllowAll());
                        } else if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowCloseFriends) {
                            arrayList3.add(new TLRPC.TL_privacyValueAllowCloseFriends());
                        } else if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowContacts) {
                            arrayList3.add(new TLRPC.TL_privacyValueAllowContacts());
                        } else {
                            if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueDisallowUsers) {
                                TLRPC.TL_inputPrivacyValueDisallowUsers tL_inputPrivacyValueDisallowUsers = (TLRPC.TL_inputPrivacyValueDisallowUsers) inputPrivacyRule;
                                TLRPC.TL_privacyValueDisallowUsers tL_privacyValueDisallowUsers = new TLRPC.TL_privacyValueDisallowUsers();
                                int i7 = 0;
                                while (i7 < tL_inputPrivacyValueDisallowUsers.users.size()) {
                                    i7 = u5f.c(i7, 1, tL_inputPrivacyValueDisallowUsers.users.get(i7).user_id, tL_privacyValueDisallowUsers.users);
                                    i6 = i6;
                                }
                                i3 = i6;
                                arrayList3.add(tL_privacyValueDisallowUsers);
                            } else {
                                i3 = i6;
                                if (inputPrivacyRule instanceof TLRPC.TL_inputPrivacyValueAllowUsers) {
                                    TLRPC.TL_privacyValueAllowUsers tL_privacyValueAllowUsers = new TLRPC.TL_privacyValueAllowUsers();
                                    int i8 = 0;
                                    for (TLRPC.TL_inputPrivacyValueAllowUsers tL_inputPrivacyValueAllowUsers = (TLRPC.TL_inputPrivacyValueAllowUsers) inputPrivacyRule; i8 < tL_inputPrivacyValueAllowUsers.users.size(); tL_inputPrivacyValueAllowUsers = tL_inputPrivacyValueAllowUsers) {
                                        i8 = u5f.c(i8, 1, tL_inputPrivacyValueAllowUsers.users.get(i8).user_id, tL_privacyValueAllowUsers.users);
                                    }
                                    arrayList3.add(tL_privacyValueAllowUsers);
                                }
                            }
                            i6 = i3 + 1;
                        }
                        i3 = i6;
                        i6 = i3 + 1;
                    }
                    storyItem.privacy = arrayList3;
                    storyItem.close_friends = i5 == 1;
                    storyItem.contacts = i5 == 2;
                    storyItem.selected_contacts = i5 == 3;
                    zg7.s1(ob8Var.w2).O1().s0(storyItem.dialogId, storyItem, true);
                    ob8Var.V3 = true;
                    if (i5 == 4) {
                        new b41(ta8Var, w73Var).Q(R.raw.contact_check, 36, pf6.N0("StorySharedToEveryone")).j();
                    } else if (i5 == 1) {
                        new b41(ta8Var, w73Var).Q(R.raw.contact_check, 36, pf6.N0("StorySharedToCloseFriends")).j();
                    } else if (i5 == 2) {
                        if (arrayList2.isEmpty()) {
                            new b41(ta8Var, w73Var).Q(R.raw.contact_check, 36, pf6.N0("StorySharedToAllContacts")).j();
                        } else {
                            new b41(ta8Var, w73Var).Q(R.raw.contact_check, 36, pf6.G(arrayList2.size(), "StorySharedToAllContactsExcluded", new Object[0])).j();
                        }
                    } else if (i5 == 3) {
                        HashSet hashSet = new HashSet();
                        hashSet.addAll(arrayList2);
                        Iterator it = qfbVar.d.values().iterator();
                        while (it.hasNext()) {
                            hashSet.addAll((ArrayList) it.next());
                        }
                        z = false;
                        new b41(ta8Var, w73Var).Q(R.raw.contact_check, 36, pf6.G(hashSet.size(), "StorySharedToContacts", new Object[0])).j();
                    }
                    z = false;
                } else {
                    wt2.v(null, 2131743520, new b41(ta8Var, w73Var), R.raw.error, 36);
                    z = false;
                }
                ob8Var.e1(z);
                break;
            case 5:
                mi3 mi3Var = (mi3) this.b;
                gk3 gk3Var = (gk3) this.c;
                Long l = (Long) this.d;
                ohb ohbVar = (ohb) this.e;
                Runnable runnable = (Runnable) this.f;
                if (mi3Var == null) {
                    mi3Var = gk3Var.e(l.longValue());
                }
                ohbVar.Y(jhb.c(mi3Var));
                runnable.run();
                break;
            case 6:
                long j = 0;
                ib8 ib8Var = (ib8) this.b;
                Activity activity = (Activity) this.c;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.d;
                hib hibVar = (hib) this.e;
                mb8 mb8Var = (mb8) this.f;
                ohb D = ohb.D(activity, ib8Var.x.w2);
                z30 z30Var = ib8Var.x.G2;
                long j2 = (z30Var == null || (gibVar = (gib) z30Var.c) == null) ? 0L : gibVar.currentPosition;
                wdb n = wdb.n(ib8Var.x.I1.f(), ib8Var.x.I1.a);
                ob8 ob8Var2 = ib8Var.x;
                n.e = ob8Var2.v1;
                TL_stories.StoryItem storyItem3 = ob8Var2.I1.a;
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
                    }
                }
                n.e0 = j;
                wdb g = n.g();
                g.b0 = true;
                ob8 ob8Var3 = ib8Var.x;
                TL_stories.StoryItem storyItem4 = ob8Var3.I1.a;
                g.c0 = storyItem4.media.document;
                g.d0 = new cr7((Object) ib8Var, (Object) storyItem4, (Object) storyItem2, (byte) 3);
                if (ob8Var3.C0()) {
                    ob8 ob8Var4 = ib8Var.x;
                    g.J0 = ob8Var4.v1;
                    g.L0 = zg7.m5(ob8Var4.I1.a.media);
                    qbb qbbVar = hibVar.O0;
                    if (qbbVar instanceof kbb) {
                        g.K0 = ((kbb) qbbVar).E;
                    }
                }
                D.S(jhb.d(hibVar), g, j2);
                D.R = new ya8(ib8Var, b4);
                D.S = new za8(ib8Var, mb8Var, null == true ? 1 : 0);
                break;
            case 7:
                v vVar = (v) this.b;
                ClippingImageView[] clippingImageViewArr = (ClippingImageView[]) this.c;
                List list = (List) this.d;
                Integer num = (Integer) this.e;
                hi8 hi8Var2 = (hi8) this.f;
                PhotoViewer photoViewer = vVar.r;
                photoViewer.o4 = null;
                di8 di8Var = photoViewer.f0;
                if (di8Var != null && photoViewer.h0 != null) {
                    di8Var.setLayerType(0, null);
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
                    ii8 ii8Var = photoViewer.p4;
                    if (ii8Var != null) {
                        ii8Var.a.v0(true, true);
                    }
                    ii8 ii8Var2 = photoViewer.q4;
                    if (ii8Var2 != null && !ii8Var2.s) {
                        ii8Var2.a.v0(false, true);
                    }
                    if (list != null && (i4 = photoViewer.d2) != 3 && i4 != 1 && ((hi8Var = photoViewer.d) == null || !hi8Var.P())) {
                        photoViewer.W0();
                    }
                    mlc mlcVar = photoViewer.G2;
                    if (mlcVar != null && mlcVar.c0() && photoViewer.s1 && !photoViewer.g7.isEmpty()) {
                        photoViewer.B1(photoViewer.G2.S());
                        photoViewer.q1(true);
                    }
                    if (photoViewer.s4) {
                        photoViewer.G0(num.intValue());
                    }
                    if (hi8Var2 != null) {
                        hi8Var2.e();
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
                        privacyControlActivity.B0();
                    }
                    privacyControlActivity.getNotificationCenter().k(48, new Object[0]);
                    break;
                }
            case 9:
                us8 us8Var = (us8) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.f;
                PrivacyControlActivity privacyControlActivity2 = us8Var.d;
                if (tLObject2 instanceof TLRPC.TL_boolTrue) {
                    t31 Q = b41.b0(privacyControlActivity2).Q(R.raw.contact_check, 36, pf6.M0(2131746572, null));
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
                            stbVar = ((e) privacyControlActivity2).resourceProvider;
                            AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, stbVar, parentActivity);
                            alertDialog$Builder.a.S = pf6.M0(2131746568, null);
                            alertDialog$Builder.a.U = pf6.M0(2131746569, null);
                            alertDialog$Builder.j(pf6.M0(2131747545, null), null);
                            privacyControlActivity2.showDialog(alertDialog$Builder.a);
                            break;
                        }
                    } else {
                        wt2.v(null, 2131743520, b41.b0(privacyControlActivity2), R.raw.error, 36);
                        break;
                    }
                }
                break;
            case 10:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) this.c;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                mu8 mu8Var = (mu8) this.f;
                RectF rectF = ProfileActivity.Z6;
                if (!(channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) && !(chatParticipant instanceof TLRPC.TL_chatParticipantAdmin)) {
                    mu8Var.a(1);
                    break;
                } else {
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(0, profileActivity.A0, profileActivity.getParentActivity());
                    alertDialog$Builder2.a.S = pf6.M0(R.string.AppName, null);
                    alertDialog$Builder2.a.U = pf6.a0(null, null, 2131754343, ix2.m(0, user.first_name, user.last_name));
                    alertDialog$Builder2.j(pf6.M0(2131747545, null), new i48(mu8Var, (byte) 18));
                    alertDialog$Builder2.g(pf6.M0(2131752562, null), null);
                    profileActivity.showDialog(alertDialog$Builder2.a);
                    break;
                }
                break;
            case 11:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
                dw8 dw8Var = (dw8) this.e;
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
                    String format = pf6.D0().n0().format(new Date(tL_collectibleInfo.purchase_date * 1000));
                    String e = aj0.h().e(tL_collectibleInfo.crypto_amount, tL_collectibleInfo.crypto_currency);
                    String e2 = aj0.h().e(tL_collectibleInfo.amount, tL_collectibleInfo.currency);
                    t31 w = new b41(dw8Var.s1, profileActivity2.A0).w(R.drawable.filled_username, ol.Y3(ol.T2(pf6.a0(null, null, 2131750472, str2, format, e, TextUtils.isEmpty(e2) ? "" : jg4.y("(", e2, ")"))), new ns8(profileActivity2, tL_collectibleInfo, b)));
                    rz5 rz5Var = new rz5(profileActivity2, tL_collectibleInfo, (byte) 27);
                    x21 x21Var = w.e;
                    if (x21Var != null) {
                        x21Var.setOnClickListener(rz5Var);
                    }
                    w.k(false);
                    break;
                } else {
                    b41.e0(tL_error6);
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
                    tt4.a(profileActivity3.getParentActivity(), 1, str3, user2, (TL_fragment.TL_collectibleInfo) tLObject4, profileActivity3.A0);
                    break;
                } else {
                    b41.e0(tL_error7);
                    break;
                }
            case 13:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                TLRPC.UserFull userFull2 = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday2 = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.f;
                RectF rectF4 = ProfileActivity.Z6;
                profileActivity4.D2(tLObject5, userFull2, tL_birthday2, tL_error8);
                break;
            case 14:
                px8 px8Var = (px8) this.b;
                String str4 = (String) this.e;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                ArrayList arrayList6 = (ArrayList) this.f;
                e eVar = px8Var.e;
                if (str4.equals(px8Var.E)) {
                    if (!px8Var.x && (eVar instanceof ProfileActivity)) {
                        try {
                            ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                            ((ProfileActivity) eVar).P.d.setText(pf6.M0(2131745191, null));
                        } catch (Exception e3) {
                            ve4.g(e3, true);
                        }
                    }
                    px8Var.x = true;
                    px8Var.r = arrayList4;
                    px8Var.s = arrayList5;
                    px8Var.n = arrayList6;
                    px8Var.f();
                    if (eVar instanceof ProfileActivity) {
                        try {
                            ((ProfileActivity) eVar).P.b.getImageReceiver().w0(false);
                            break;
                        } catch (Exception e4) {
                            ve4.g(e4, true);
                            return;
                        }
                    }
                }
                break;
            case 15:
                l69 l69Var = (l69) this.b;
                ArrayList arrayList7 = (ArrayList) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                k69 k69Var = (k69) this.e;
                t87 t87Var = (t87) this.f;
                int i12 = l69Var.a;
                zg7.s1(i12).i4(arrayList7, true);
                zg7.s1(i12).b4(arrayList8, true);
                k69Var.e = t87Var;
                if (t87Var != null) {
                    t87Var.l(k69Var.a, k69Var.b);
                }
                l69Var.l();
                es7.f(i12).k(es7.F1, new Object[0]);
                break;
            case 16:
                l69 l69Var2 = (l69) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                ArrayList<Integer> arrayList9 = (ArrayList) this.c;
                TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages = (TLRPC.TL_messages_sendQuickReplyMessages) this.e;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.f;
                if (tLObject6 instanceof TLRPC.TL_messages_messages) {
                    ArrayList<TLRPC.Message> arrayList10 = ((TLRPC.TL_messages_messages) tLObject6).messages;
                    arrayList9.clear();
                    int size = arrayList10.size();
                    int i13 = 0;
                    while (i13 < size) {
                        TLRPC.Message message = arrayList10.get(i13);
                        i13++;
                        arrayList9.add(Integer.valueOf(message.id));
                    }
                    tL_messages_sendQuickReplyMessages.id = arrayList9;
                    for (int i14 = 0; i14 < arrayList9.size(); i14++) {
                        tL_messages_sendQuickReplyMessages.random_id.add(Long.valueOf(Utilities.b.nextLong()));
                    }
                    ConnectionsManager.getInstance(l69Var2.a).sendRequest(tL_messages_sendQuickReplyMessages, null);
                    break;
                } else {
                    ve4.d("received " + tLObject6 + " " + tL_error9 + " on getQuickReplyMessages when trying to send quick reply");
                    break;
                }
            case 17:
                l69 l69Var3 = (l69) this.b;
                ArrayList arrayList11 = (ArrayList) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                ArrayList arrayList13 = (ArrayList) this.e;
                Runnable runnable2 = (Runnable) this.f;
                l69Var3.e = false;
                int i15 = l69Var3.a;
                zg7.s1(i15).i4(arrayList11, true);
                zg7.s1(i15).b4(arrayList12, true);
                ArrayList arrayList14 = l69Var3.b;
                arrayList14.clear();
                arrayList14.addAll(arrayList13);
                if (runnable2 != null) {
                    runnable2.run();
                } else {
                    l69Var3.i(null, false);
                }
                es7.f(i15).k(es7.F1, new Object[0]);
                break;
            case 18:
                ((y6a) this.b).o((View) this.c, Long.valueOf(((om) this.d).documentId), (TLRPC.Document) this.e, ((h6a) this.f).w, null);
                break;
            case 19:
                n7a n7aVar = (n7a) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                TwoStepVerificationActivity twoStepVerificationActivity = (TwoStepVerificationActivity) this.e;
                TLRPC.User user3 = (TLRPC.User) this.f;
                if (tL_error10 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject7;
                    twoStepVerificationActivity.J = password;
                    TwoStepVerificationActivity.f0(password);
                    n7aVar.T0(user3, twoStepVerificationActivity.e0(), twoStepVerificationActivity);
                    break;
                }
                break;
            case 20:
                w8a w8aVar = (w8a) this.b;
                TLRPC.User user4 = (TLRPC.User) this.c;
                String str5 = (String) this.d;
                n89 n89Var = (n89) this.e;
                TL_stories.StoryView storyView = (TL_stories.StoryView) this.f;
                ArrayList arrayList15 = new ArrayList();
                arrayList15.add(user4);
                k9a k9aVar = w8aVar.b;
                ix2.r(k9aVar.w).i(arrayList15, false);
                new b41(k9aVar, k9aVar.s).Q(R.raw.ic_ban, 36, pf6.a0(null, null, 2131751423, str5)).j();
                n89Var.a(true, k9aVar.b(storyView) ? 1.0f : 0.5f);
                break;
            case 21:
                laa laaVar = (laa) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                TLRPC.TL_inputStorePaymentGiftPremium tL_inputStorePaymentGiftPremium = (TLRPC.TL_inputStorePaymentGiftPremium) this.d;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.e;
                TLRPC.TL_payments_canPurchaseStore tL_payments_canPurchaseStore = (TLRPC.TL_payments_canPurchaseStore) this.f;
                int i16 = laaVar.P1;
                e eVar2 = laaVar.n1;
                if (tLObject8 instanceof TLRPC.TL_boolTrue) {
                    aj0 h = aj0.h();
                    Activity parentActivity2 = eVar2.getParentActivity();
                    k5 a = k5.a(i16);
                    n17 n17Var = new n17((byte) 7, false);
                    n17Var.V(laaVar.V1.h);
                    h.k(parentActivity2, a, tL_inputStorePaymentGiftPremium, Collections.singletonList(n17Var.t()));
                    break;
                } else if (tL_error11 != null) {
                    qj.c0(i16, tL_error11, eVar2, tL_payments_canPurchaseStore, new Object[0]);
                    break;
                }
                break;
            case 22:
                dda ddaVar = (dda) this.b;
                yca ycaVar = (yca) this.c;
                HashMap hashMap = (HashMap) this.d;
                String str6 = (String) this.e;
                y9b y9bVar = (y9b) this.f;
                if (((wca) ycaVar.d.get(0)).f != null) {
                    ycaVar.b();
                } else {
                    ddaVar.F.putAll(hashMap);
                    ddaVar.G.put(str6, ycaVar);
                    dda ddaVar2 = ycaVar.o;
                    ddaVar2.getNotificationCenter().k(es7.w1, ycaVar.e);
                    ycaVar.l = SystemClock.elapsedRealtime();
                    ArrayList arrayList16 = ycaVar.d;
                    int size2 = arrayList16.size();
                    for (int i17 = 0; i17 < size2; i17++) {
                        ddaVar2.getFileLoader().j0(false, 67108864, ((wca) arrayList16.get(i17)).a, true);
                    }
                    ddaVar.getNotificationCenter().k(es7.v1, str6);
                    y9bVar.a(str6);
                }
                try {
                    a.b.startService(new Intent(a.b, (Class<?>) ImportingService.class));
                    break;
                } catch (Throwable th) {
                    ve4.g(th, true);
                    return;
                }
            case 23:
                dda ddaVar3 = (dda) this.b;
                pca pcaVar = (pca) this.c;
                File file = (File) this.d;
                TLRPC.Document document2 = (TLRPC.Document) this.e;
                t87 t87Var2 = (t87) this.f;
                pcaVar.l = null;
                pcaVar.m.k.attachPath = file.toString();
                if (!document2.thumbs.isEmpty()) {
                    TLRPC.PhotoSize photoSize = document2.thumbs.get(0);
                    if (!(photoSize instanceof TLRPC.TL_photoStrippedSize)) {
                        pcaVar.g = photoSize;
                        pcaVar.h = document2;
                    }
                }
                ArrayList arrayList17 = new ArrayList();
                arrayList17.add(t87Var2.k);
                ddaVar3.getMessagesStorage().k1(arrayList17, false, true, false, 0, false, t87Var2.r1 ? 1 : 0, 0L);
                pcaVar.p = true;
                ddaVar3.L(pcaVar, -1);
                ddaVar3.getNotificationCenter().k(49, pcaVar.m.k);
                break;
            case 24:
                dda ddaVar4 = (dda) this.b;
                File file2 = (File) this.c;
                ol.d3(new d7a((Object) ddaVar4, (Object) ddaVar4.z(file2.toString(), null, false), this.d, (Object) file2, this.e, this.f, (byte) 2));
                break;
            case 25:
                c3b c3bVar = (c3b) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.c;
                gg2 gg2Var = (gg2) this.d;
                TLObject tLObject9 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error12 != null) {
                    gg2Var.a(Boolean.FALSE, tL_error12.text);
                    break;
                } else {
                    if (tLObject9 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject9;
                        paymentForm.invoice.recurring = true;
                        zg7.s1(c3bVar.a).i4(paymentForm.users, false);
                        pVar3 = new p(paymentForm, tL_inputInvoiceStars, null);
                    } else if (tLObject9 instanceof TLRPC.PaymentReceipt) {
                        pVar3 = new p((TLRPC.PaymentReceipt) tLObject9);
                    }
                    if (pVar3 != null) {
                        pVar3.a1 = new xoa(gg2Var, b);
                        e Q2 = LaunchActivity.Q();
                        if (Q2 != null) {
                            if (ol.t1(Q2)) {
                                yg0 yg0Var = new yg0();
                                yg0Var.a = true;
                                Q2.showAsSheet(pVar3, yg0Var);
                                break;
                            } else {
                                Q2.presentFragment(pVar3);
                                break;
                            }
                        }
                    } else {
                        gg2Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                        break;
                    }
                }
                break;
            case 26:
                c3b c3bVar2 = (c3b) this.b;
                TLRPC.TL_error tL_error13 = (TLRPC.TL_error) this.c;
                ry4 ry4Var = (ry4) this.d;
                TLObject tLObject10 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars2 = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error13 != null) {
                    ry4Var.a(Boolean.FALSE, tL_error13.text);
                    break;
                } else {
                    if (tLObject10 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject10;
                        paymentForm2.invoice.recurring = true;
                        zg7.s1(c3bVar2.a).i4(paymentForm2.users, false);
                        pVar2 = new p(paymentForm2, tL_inputInvoiceStars2, null);
                    } else if (tLObject10 instanceof TLRPC.PaymentReceipt) {
                        pVar2 = new p((TLRPC.PaymentReceipt) tLObject10);
                    }
                    if (pVar2 != null) {
                        pVar2.a1 = new xoa(ry4Var, b2);
                        e Q3 = LaunchActivity.Q();
                        if (Q3 != null) {
                            if (ol.t1(Q3)) {
                                yg0 yg0Var2 = new yg0();
                                yg0Var2.a = true;
                                Q3.showAsSheet(pVar2, yg0Var2);
                                break;
                            } else {
                                Q3.presentFragment(pVar2);
                                break;
                            }
                        }
                    } else {
                        ry4Var.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                        break;
                    }
                }
                break;
            case 27:
                c3b c3bVar3 = (c3b) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                String str7 = (String) this.d;
                TLRPC.ChatInvite chatInvite = (TLRPC.ChatInvite) this.e;
                jic jicVar = (jic) this.f;
                zArr2[0] = true;
                c3bVar3.Z(str7, chatInvite, new t55(jicVar, (byte) 1));
                break;
            case 28:
                a();
                break;
            default:
                c3b c3bVar4 = (c3b) this.b;
                TLRPC.TL_error tL_error14 = (TLRPC.TL_error) this.c;
                jic jicVar2 = (jic) this.d;
                TLObject tLObject11 = (TLObject) this.e;
                TLRPC.TL_inputInvoiceStars tL_inputInvoiceStars3 = (TLRPC.TL_inputInvoiceStars) this.f;
                if (tL_error14 != null) {
                    jicVar2.a(Boolean.FALSE, tL_error14.text);
                    break;
                } else {
                    if (tLObject11 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm3 = (TLRPC.PaymentForm) tLObject11;
                        paymentForm3.invoice.recurring = true;
                        zg7.s1(c3bVar4.a).i4(paymentForm3.users, false);
                        pVar = new p(paymentForm3, tL_inputInvoiceStars3, null);
                    } else if (tLObject11 instanceof TLRPC.PaymentReceipt) {
                        pVar = new p((TLRPC.PaymentReceipt) tLObject11);
                    }
                    if (pVar != null) {
                        pVar.a1 = new xoa(jicVar2, b3);
                        e Q4 = LaunchActivity.Q();
                        if (Q4 != null) {
                            if (ol.t1(Q4)) {
                                yg0 yg0Var3 = new yg0();
                                yg0Var3.a = true;
                                Q4.showAsSheet(pVar, yg0Var3);
                                break;
                            } else {
                                Q4.presentFragment(pVar);
                                break;
                            }
                        }
                    } else {
                        jicVar2.a(Boolean.FALSE, "UNKNOWN_RESPONSE");
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ zt7(fu7 fu7Var, ArrayList arrayList, am6 am6Var, ArrayList arrayList2, Collection collection) {
        this.a = (byte) 0;
        this.b = fu7Var;
        this.c = arrayList;
        this.e = am6Var;
        this.d = arrayList2;
        this.f = collection;
    }

    public /* synthetic */ zt7(l69 l69Var, TLObject tLObject, ArrayList arrayList, TLRPC.TL_messages_sendQuickReplyMessages tL_messages_sendQuickReplyMessages, TLRPC.TL_error tL_error) {
        this.a = (byte) 16;
        this.b = l69Var;
        this.d = tLObject;
        this.c = arrayList;
        this.e = tL_messages_sendQuickReplyMessages;
        this.f = tL_error;
    }

    public /* synthetic */ zt7(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }
}
