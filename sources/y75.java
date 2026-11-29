// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Pattern;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ y75(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        String str = (String) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        q2a q2aVar = (q2a) this.e;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        String lowerCase = str.toLowerCase();
        for (int i = 0; i < arrayList.size(); i++) {
            if (((TLRPC.TL_messages_stickerSet) arrayList.get(i)).keywords != null) {
                ArrayList<TLRPC.TL_stickerKeyword> arrayList5 = ((TLRPC.TL_messages_stickerSet) arrayList.get(i)).keywords;
                for (int i2 = 0; i2 < arrayList5.size(); i2++) {
                    for (int i3 = 0; i3 < arrayList5.get(i2).keyword.size(); i3++) {
                        String str2 = arrayList5.get(i2).keyword.get(i3);
                        if (lowerCase.equals(str2)) {
                            arrayList3.add(Long.valueOf(arrayList5.get(i2).document_id));
                        } else if (lowerCase.contains(str2) || str2.contains(lowerCase)) {
                            arrayList4.add(Long.valueOf(arrayList5.get(i2).document_id));
                        }
                    }
                }
            }
        }
        for (int i4 = 0; i4 < arrayList2.size(); i4++) {
            if ((arrayList2.get(i4) instanceof TLRPC.TL_stickerSetFullCovered) && ((TLRPC.TL_stickerSetFullCovered) arrayList2.get(i4)).keywords != null) {
                ArrayList<TLRPC.TL_stickerKeyword> arrayList6 = ((TLRPC.TL_stickerSetFullCovered) arrayList2.get(i4)).keywords;
                for (int i5 = 0; i5 < arrayList6.size(); i5++) {
                    for (int i6 = 0; i6 < arrayList6.get(i5).keyword.size(); i6++) {
                        String str3 = arrayList6.get(i5).keyword.get(i6);
                        if (lowerCase.equals(str3)) {
                            arrayList3.add(Long.valueOf(arrayList6.get(i5).document_id));
                        } else if (lowerCase.contains(str3) || str3.contains(lowerCase)) {
                            arrayList4.add(Long.valueOf(arrayList6.get(i5).document_id));
                        }
                    }
                }
            }
        }
        arrayList3.addAll(arrayList4);
        q2aVar.a(arrayList3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:285:0x089b, code lost:
    
        if (nec.z(r11) != false) goto L243;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v0, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v5, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int b;
        zj6 zj6Var;
        ArrayList arrayList;
        boolean z;
        zj6 zj6Var2;
        String a0;
        int i;
        int i2;
        int i3;
        byte b2 = 9;
        byte b3 = 10;
        byte b4 = 2;
        boolean z2 = true;
        z2 = true;
        ?? r14 = 0;
        switch (this.a) {
            case 0:
                db5 db5Var = (db5) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.d;
                TL_update.TL_updateGroupCall tL_updateGroupCall = (TL_update.TL_updateGroupCall) this.e;
                k5 k5Var = db5Var.n1;
                be2 be2Var = new be2();
                db5Var.T2 = be2Var;
                be2Var.b = new TLRPC.TL_groupCall();
                be2 be2Var2 = db5Var.T2;
                TLRPC.GroupCall groupCall = be2Var2.b;
                groupCall.participants_count = 0;
                groupCall.version = 1;
                groupCall.can_start_video = true;
                groupCall.can_change_join_muted = true;
                be2Var2.c = chat != null ? chat.id : 0L;
                groupCall.schedule_date = db5Var.c4;
                groupCall.flags |= 128;
                be2Var2.C = k5Var;
                be2Var2.y(inputPeer);
                be2 be2Var3 = db5Var.T2;
                TLRPC.GroupCall groupCall2 = be2Var3.b;
                TLRPC.GroupCall groupCall3 = tL_updateGroupCall.call;
                groupCall2.access_hash = groupCall3.access_hash;
                groupCall2.id = groupCall3.id;
                be2Var3.f();
                jb5 jb5Var = db5Var.h4;
                be2 be2Var4 = db5Var.T2;
                jb5Var.c = be2Var4;
                db5Var.T3.setGroupCall(be2Var4);
                md5 md5Var = db5Var.g4;
                be2 be2Var5 = db5Var.T2;
                md5Var.c = be2Var5;
                db5Var.V1.F0(k5Var.a, be2Var5.h(false));
                ye7 t1 = ye7.t1(k5Var.a);
                be2 be2Var6 = db5Var.T2;
                t1.i4(be2Var6.c, be2Var6);
                break;
            case 1:
                db5 db5Var2 = (db5) this.b;
                HashSet hashSet = (HashSet) this.c;
                be2 be2Var7 = (be2) this.d;
                String str = (String) this.e;
                db5Var2.getClass();
                TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    long longValue = l.longValue();
                    if (be2Var7 != null) {
                        be2Var7.u(longValue);
                    }
                    arrayList2.add(ye7.t1(db5Var2.a).Y1(l));
                    ArrayList<TLRPC.InputUser> arrayList5 = getrequirementstocontact.id;
                    ye7 t12 = ye7.t1(db5Var2.a);
                    arrayList5.add(t12.r1(t12.Y1(l)));
                }
                my4 my4Var = new my4((Object) db5Var2, (Object) arrayList2, (Object) arrayList3, (Object) arrayList4, (Object) str, (byte) 6);
                if (aec.h(db5Var2.a).p()) {
                    my4Var.run();
                    break;
                } else {
                    ConnectionsManager.getInstance(db5Var2.a).sendRequest(getrequirementstocontact, new e85(arrayList2, arrayList3, my4Var, (byte) 0));
                    break;
                }
            case 2:
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                my4 my4Var2 = (my4) this.e;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    for (int i4 = 0; i4 < Math.min(arrayList6.size(), vector.objects.size()); i4++) {
                        if (vector.objects.get(i4) instanceof TL_account.requirementToContactPremium) {
                            arrayList7.add(Long.valueOf(((TLRPC.User) arrayList6.get(i4)).id));
                        }
                    }
                }
                my4Var2.run();
                break;
            case 3:
                oa5 oa5Var = (oa5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str2 = (String) this.e;
                db5 db5Var3 = oa5Var.f;
                k5 k5Var2 = db5Var3.n1;
                a95 a95Var = db5Var3.l1;
                ep5 ep5Var = oa5Var.d;
                if (ep5Var != null) {
                    a95Var.L0 = ep5Var;
                    a95Var.r1 = null;
                    a95Var.s1 = null;
                    oa5Var.d = null;
                }
                if (tL_error == null) {
                    ye7 t13 = ye7.t1(k5Var2.a);
                    int i5 = k5Var2.a;
                    int i6 = k5Var2.a;
                    TLRPC.User Y1 = t13.Y1(Long.valueOf(aec.h(i5).e()));
                    if (Y1 == null) {
                        Y1 = aec.h(i6).f();
                        if (Y1 != null) {
                            ye7.t1(i6).j4(Y1, false, false);
                        }
                    } else {
                        aec.h(i6).v(Y1);
                    }
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject2;
                    ArrayList<TLRPC.PhotoSize> arrayList8 = tL_photos_photo.photo.sizes;
                    TLRPC.PhotoSize w = ad4.w(arrayList8, op7.f2, false, null, false);
                    TLRPC.PhotoSize w2 = ad4.w(arrayList8, 800, false, null, false);
                    TLRPC.VideoSize videoSize = tL_photos_photo.photo.video_sizes.isEmpty() ? null : tL_photos_photo.photo.video_sizes.get(0);
                    TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                    Y1.photo = tL_userProfilePhoto;
                    tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
                    if (w != null) {
                        tL_userProfilePhoto.photo_small = w.location;
                    }
                    if (w2 != null) {
                        tL_userProfilePhoto.photo_big = w2.location;
                    }
                    if (w != null && oa5Var.c != null) {
                        ad4.G(db5Var3.a);
                        File J = ad4.J(w, null, true, true);
                        ad4.G(db5Var3.a);
                        ad4.J(oa5Var.c, null, true, true).renameTo(J);
                        StringBuilder sb = new StringBuilder();
                        sb.append(oa5Var.c.volume_id);
                        sb.append("_");
                        String l2 = mk9.l(sb, oa5Var.c.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(w.location.volume_id);
                        sb2.append("_");
                        z2 = true;
                        dp5.z().O(l2, mk9.l(sb2, w.location.local_id, "@50_50"), ep5.l(db5Var3.a, 1, Y1));
                    }
                    if (w2 != null && oa5Var.b != null) {
                        ad4.G(db5Var3.a);
                        File J2 = ad4.J(w2, null, z2, z2);
                        ad4.G(db5Var3.a);
                        ad4.J(oa5Var.b, null, z2, z2).renameTo(J2);
                    }
                    if (videoSize != null && str2 != null) {
                        ad4.G(db5Var3.a);
                        new File(str2).renameTo(ad4.J(videoSize, "mp4", z2, z2));
                    }
                    ye7.t1(i6).V0(Y1.id).f();
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(Y1);
                    nh7.a0(i6).n1(arrayList9, null, false, true);
                    TLRPC.User Y12 = ye7.t1(i6).Y1(Long.valueOf(oa5Var.e));
                    ep5 l3 = ep5.l(i6, 0, Y12);
                    ep5 l4 = ep5.l(i6, 1, Y12);
                    if (ep5.e(oa5Var.b) == null) {
                        l4 = ep5.e(oa5Var.c);
                    }
                    a95Var.setCreateThumbFromParent(false);
                    a95Var.H(null, l3, l4, true);
                    oa5Var.c = null;
                    oa5Var.b = null;
                    hm.V3(db5Var3.J1);
                    oa5Var.a(1.0f);
                }
                op7 f = op7.f(k5Var2.a);
                int i7 = ye7.t5;
                f.k(2, Integer.valueOf(ye7.t5));
                op7.f(k5Var2.a).k(47, new Object[0]);
                aec.h(k5Var2.a).u(true);
                break;
            case 4:
                ((re5) this.b).d0((ArrayList) this.c, (ArrayList) this.d, (CountDownLatch) this.e);
                break;
            case 5:
                ff5 ff5Var = (ff5) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                String str3 = (String) this.e;
                ff5Var.d = arrayList10;
                ff5Var.e = arrayList11;
                ff5Var.f();
                gf5 gf5Var = ff5Var.r;
                gf5Var.b.d.setVisibility(8);
                gf5Var.b.e.setText(nd6.a0(null, null, 2131752050, str3));
                gf5Var.b.e(false, true);
                break;
            case 6:
                lf5 lf5Var = (lf5) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_channels_getParticipants tL_channels_getParticipants = (TLRPC.TL_channels_getParticipants) this.e;
                v5b v5bVar = lf5Var.t1;
                zj6 zj6Var3 = lf5Var.U1;
                zj6 zj6Var4 = lf5Var.V1;
                ArrayList arrayList12 = lf5Var.R1;
                if (tL_error2 == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject3;
                    ye7.t1(lf5Var.a).k4(tL_channels_channelParticipants.users, false);
                    ye7.t1(lf5Var.a).d4(tL_channels_channelParticipants.chats, false);
                    long e = aec.h(lf5Var.a).e();
                    int i8 = 0;
                    while (true) {
                        if (i8 < tL_channels_channelParticipants.participants.size()) {
                            if (s67.B1(tL_channels_channelParticipants.participants.get(i8).peer) == e) {
                                tL_channels_channelParticipants.participants.remove(i8);
                            } else {
                                i8++;
                            }
                        }
                    }
                    lf5Var.O1--;
                    if (tL_channels_getParticipants.filter instanceof TLRPC.TL_channelParticipantsContacts) {
                        arrayList = lf5Var.S1;
                        zj6Var = zj6Var4;
                    } else {
                        zj6Var = zj6Var3;
                        arrayList = arrayList12;
                    }
                    arrayList.clear();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    int size = tL_channels_channelParticipants.participants.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i9);
                        zj6Var.k(s67.B1(channelParticipant.peer), channelParticipant);
                    }
                    int size2 = arrayList12.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        long B1 = s67.B1(((TLRPC.ChannelParticipant) arrayList12.get(i10)).peer);
                        boolean z3 = zj6Var4.f(B1) != null || ((zj6Var2 = lf5Var.Y1) != null && zj6Var2.h(B1) >= 0);
                        TLRPC.User Y13 = ye7.t1(lf5Var.a).Y1(Long.valueOf(B1));
                        if (Y13 == null || !Y13.bot) {
                            z = z3;
                            break;
                        }
                        z = true;
                        if (z) {
                            arrayList12.remove(i10);
                            zj6Var3.l(B1);
                            i10--;
                            size2--;
                        }
                        i10++;
                    }
                    try {
                        if (lf5Var.Q1.participants_count <= 200) {
                            Collections.sort(arrayList, new ng2(lf5Var, ConnectionsManager.getInstance(lf5Var.a).getCurrentTime(), true ? (byte) 1 : (byte) 0));
                        }
                    } catch (Exception e2) {
                        fd4.g(e2, true);
                    }
                }
                if (lf5Var.O1 <= 0) {
                    lf5Var.W1 = false;
                    lf5Var.X1 = true;
                    if (lf5Var.k2 == 1) {
                        b = 1;
                    } else {
                        t99 t99Var = lf5Var.p1;
                        b = t99Var != null ? t99Var.b() - 1 : 0;
                    }
                    lf5Var.K0(b);
                    if (arrayList12.isEmpty()) {
                        lf5Var.b2 = true;
                        lf5Var.N0();
                    }
                }
                lf5Var.P0();
                t99 t99Var2 = lf5Var.p1;
                if (t99Var2 != null) {
                    t99Var2.f();
                    if (v5bVar != null && lf5Var.p1.b() == 0 && lf5Var.X1) {
                        v5bVar.e(false, true);
                        break;
                    }
                }
                break;
            case 7:
                ((dp5) this.b).O((String) this.c, (String) this.d, (ep5) this.e);
                break;
            case 8:
                fy5 fy5Var = (fy5) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = fy5Var.n1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        "USER_ALREADY_PARTICIPANT".equals(tL_error3.text);
                        jk.c0(fy5Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                        break;
                    } else if (updates != null && !updates.chats.isEmpty()) {
                        TLRPC.Chat chat2 = updates.chats.get(0);
                        chat2.left = false;
                        chat2.kicked = false;
                        ye7.t1(fy5Var.a).k4(updates.users, false);
                        ye7.t1(fy5Var.a).d4(updates.chats, false);
                        long j = chat2.id;
                        boolean z4 = !de2.V(chat2);
                        Bundle k = ow6.k(j, "chat_id");
                        ye7 t14 = ye7.t1(fy5Var.a);
                        e eVar2 = fy5Var.n1;
                        if (t14.C(k, eVar2, null, null)) {
                            eVar2.presentFragment(new ey5(fy5Var, k, z4, j), eVar2 instanceof zv1);
                            break;
                        }
                    }
                }
                break;
            case 9:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                hi5 hi5Var = (hi5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                String str4 = LaunchActivity.C1;
                try {
                    hi5Var.run();
                } catch (Exception e3) {
                    fd4.g(e3, true);
                }
                if (tLObject4 instanceof TLRPC.TL_langPackLanguage) {
                    TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) tLObject4;
                    Pattern pattern = jk.a;
                    tL_langPackLanguage.lang_code = tL_langPackLanguage.lang_code.replace('-', '_').toLowerCase();
                    tL_langPackLanguage.plural_code = tL_langPackLanguage.plural_code.replace('-', '_').toLowerCase();
                    String str5 = tL_langPackLanguage.base_lang_code;
                    if (str5 != null) {
                        tL_langPackLanguage.base_lang_code = str5.replace('-', '_').toLowerCase();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                    if (nd6.D0().B.c.equals(tL_langPackLanguage.lang_code)) {
                        alertDialog$Builder.a.S = nd6.M0(2131748776, null);
                        a0 = nd6.a0("LanguageSame", null, 2131748769, tL_langPackLanguage.name);
                        alertDialog$Builder.g(nd6.M0(2131747526, null), null);
                        alertDialog$Builder.h(nd6.M0(2131745679, null), new pe(launchActivity, true ? (byte) 1 : (byte) 0));
                    } else if (tL_langPackLanguage.strings_count == 0) {
                        alertDialog$Builder.a.S = nd6.M0(2131748766, null);
                        a0 = nd6.a0("LanguageUnknownCustomAlert", null, 2131748767, tL_langPackLanguage.name);
                        alertDialog$Builder.g(nd6.M0(2131747526, null), null);
                    } else {
                        alertDialog$Builder.a.S = nd6.M0(2131748768, null);
                        boolean z5 = tL_langPackLanguage.official;
                        String str6 = tL_langPackLanguage.name;
                        int i11 = tL_langPackLanguage.translated_count;
                        int i12 = tL_langPackLanguage.strings_count;
                        a0 = z5 ? nd6.a0("LanguageAlert", null, 2131748775, str6, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f))) : nd6.a0("LanguageCustomAlert", null, 2131748772, str6, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f)));
                        alertDialog$Builder.j(nd6.M0(2131752501, null), new o(tL_langPackLanguage, launchActivity, b4));
                        alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hm.S2(a0));
                    int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '[');
                    if (indexOf != -1) {
                        int i13 = indexOf + 1;
                        i = TextUtils.indexOf((CharSequence) spannableStringBuilder, ']', i13);
                        if (i != -1) {
                            spannableStringBuilder.delete(i, i + 1);
                            spannableStringBuilder.delete(indexOf, i13);
                        }
                    } else {
                        i = -1;
                    }
                    if (indexOf != -1 && i != -1) {
                        spannableStringBuilder.setSpan(new yi(tL_langPackLanguage.translations_url, alertDialog$Builder), indexOf, i - 1, 33);
                    }
                    TextView textView = new TextView(launchActivity);
                    textView.setText(spannableStringBuilder);
                    textView.setTextSize(1, 16.0f);
                    asb.G(textView, brb.k5, null);
                    asb.C(textView, brb.l5, null);
                    textView.setPadding(hm.L(23.0f), 0, hm.L(23.0f), 0);
                    textView.setMovementMethod(new dm((byte) 0));
                    asb.X(textView, brb.j5, null);
                    alertDialog$Builder.n(textView);
                    launchActivity.F0(alertDialog$Builder);
                    break;
                } else if (tL_error4 != null) {
                    if ("LANG_CODE_NOT_SUPPORTED".equals(tL_error4.text)) {
                        launchActivity.F0(jk.K(launchActivity, null, nd6.M0(2131748765, null)));
                        break;
                    } else {
                        launchActivity.F0(jk.K(launchActivity, null, nd6.M0(2131751038, null) + "\n" + tL_error4.text));
                        break;
                    }
                }
                break;
            case 10:
                ie ieVar = (ie) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                u8 u8Var = (u8) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                String str7 = LaunchActivity.C1;
                try {
                    ieVar.dismiss();
                } catch (Exception unused) {
                }
                if (!(tLObject5 instanceof TLRPC.TL_authorization)) {
                    hm.c3(new hi5(u8Var, tL_error5, (byte) 20));
                    break;
                }
                break;
            case 11:
                g76 g76Var = (g76) this.b;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                g76Var.E = false;
                g76Var.M = tL_chatInviteExported.link;
                if (tL_error6 == null) {
                    TLRPC.TL_messages_chatInviteImporters tL_messages_chatInviteImporters = (TLRPC.TL_messages_chatInviteImporters) tLObject6;
                    ArrayList<TLRPC.User> arrayList13 = tL_chatInviteExported.importers;
                    if (arrayList13 == null) {
                        arrayList13 = new ArrayList<>(3);
                        tL_chatInviteExported.importers = arrayList13;
                    }
                    arrayList13.clear();
                    while (r14 < tL_messages_chatInviteImporters.users.size()) {
                        tL_chatInviteExported.importers.addAll(tL_messages_chatInviteImporters.users);
                        r14++;
                    }
                    g76Var.d(tL_chatInviteExported.usage, tL_chatInviteExported.importers, true);
                    break;
                }
                break;
            case 12:
                c86 c86Var = (c86) this.b;
                e eVar3 = (e) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.d;
                y13.e(eVar3.getContext(), c86Var.b, userArr[0], (TLRPC.TL_requestPeerTypeCreateBot) this.e, true, new i45(c86Var, userArr, (byte) 7), eVar3.getResourceProvider(), c86.d());
                break;
            case 13:
                ((y76) this.b).z0((TLObject) this.c, (HashSet) this.d, (TLRPC.TL_error) this.e);
                break;
            case 14:
                hf6 hf6Var = (hf6) this.b;
                ArrayList arrayList14 = (ArrayList) this.c;
                ArrayList arrayList15 = (ArrayList) this.d;
                ArrayList arrayList16 = (ArrayList) this.e;
                hf6Var.getMessagesController().k4(arrayList14, true);
                hf6Var.getMessagesController().d4(arrayList15, true);
                Utilities.d.c(new df6(hf6Var, arrayList16, r14));
                break;
            case 15:
                qw7 qw7Var = (qw7) this.b;
                View view = (View) this.c;
                EditText editText = (EditText) this.d;
                qz qzVar = (qz) this.e;
                qw7Var.a(0.0f);
                view.setTag(R.id.timeout_callback, null);
                if (editText != null) {
                    editText.post(new x56(editText, qzVar, (byte) 12));
                    break;
                }
                break;
            case 16:
                ih6 ih6Var = (ih6) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = (TLRPC.TL_auth_recoverPassword) this.e;
                byte[] g1 = str8 != null ? hm.g1(str8) : null;
                hh6 hh6Var = new hh6(ih6Var, str8, str9, r14);
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = ih6Var.s.new_algo;
                if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                    if (str8 != null) {
                        tL_auth_recoverPassword.new_settings.new_password_hash = xu9.b(g1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                        if (tL_auth_recoverPassword.new_settings.new_password_hash == null) {
                            TLRPC.TL_error tL_error7 = new TLRPC.TL_error();
                            tL_error7.text = "ALGO_INVALID";
                            hh6Var.run(null, tL_error7);
                        }
                    }
                    i2 = ((e) ih6Var.H).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_recoverPassword, hh6Var, 10);
                    break;
                } else {
                    TLRPC.TL_error tL_error8 = new TLRPC.TL_error();
                    tL_error8.text = "PASSWORD_HASH_INVALID";
                    hh6Var.run(null, tL_error8);
                    break;
                }
            case 17:
                wh6 wh6Var = (wh6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                String str10 = (String) this.d;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.e;
                rj6 rj6Var = wh6Var.E;
                rj6Var.y1(false, true);
                wh6Var.n = false;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    Bundle bundle = new Bundle();
                    bundle.putString("emailCode", str10);
                    bundle.putString("password", wh6Var.h);
                    rj6Var.J1(9, true, bundle, false);
                    break;
                } else if (tL_error9 != null && !tL_error9.text.startsWith("CODE_INVALID")) {
                    if (tL_error9.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.z(tL_error9.text).intValue();
                        rj6Var.z1(nd6.M0(2131745766, null), nd6.a0("FloodWaitTime", null, 2131750614, intValue < 60 ? nd6.G(intValue, "Seconds", new Object[0]) : nd6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    } else {
                        rj6Var.z1(nd6.M0(2131745766, null), tL_error9.text);
                        break;
                    }
                } else {
                    wh6Var.n(true);
                    break;
                }
            case 18:
                vi6 vi6Var = (vi6) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                rj6 rj6Var2 = vi6Var.v0;
                vi6Var.g0 = false;
                if (tL_error10 == null) {
                    vi6Var.r0 = bundle2;
                    if (tLObject8 instanceof TLRPC.TL_auth_sentCode) {
                        TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject8;
                        vi6Var.s0 = tL_auth_sentCode;
                        TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                        if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                            vi6Var.j0 = 17;
                        } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                            vi6Var.j0 = 16;
                        }
                        rj6Var2.q1(bundle2, tL_auth_sentCode, true);
                    } else if (tLObject8 instanceof TLRPC.TL_auth_sentCodePaymentRequired) {
                        TLRPC.TL_auth_sentCodePaymentRequired tL_auth_sentCodePaymentRequired = (TLRPC.TL_auth_sentCodePaymentRequired) tLObject8;
                        bundle2.putString("product", tL_auth_sentCodePaymentRequired.store_product);
                        bundle2.putString("phoneHash", tL_auth_sentCodePaymentRequired.phone_code_hash);
                        bundle2.putString("support_email_address", tL_auth_sentCodePaymentRequired.support_email_address);
                        bundle2.putString("support_email_subject", tL_auth_sentCodePaymentRequired.support_email_subject);
                        bundle2.putString("currency", tL_auth_sentCodePaymentRequired.currency);
                        bundle2.putInt("premium_days", tL_auth_sentCodePaymentRequired.premium_days);
                        bundle2.putLong("amount", tL_auth_sentCodePaymentRequired.amount);
                        rj6Var2.J1(18, true, bundle2, true);
                    }
                } else {
                    String str11 = tL_error10.text;
                    if (str11 != null) {
                        if (str11.contains("PHONE_NUMBER_INVALID")) {
                            rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131748901, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EMPTY") || tL_error10.text.contains("PHONE_CODE_INVALID")) {
                            rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131748905, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EXPIRED")) {
                            vi6Var.c(true);
                            rj6Var2.J1(0, true, null, true);
                            rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131751954, null));
                        } else if (tL_error10.text.startsWith("FLOOD_WAIT")) {
                            rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131750615, null));
                        } else if (tL_error10.code != -1000) {
                            rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131751038, null) + "\n" + tL_error10.text);
                        }
                    }
                }
                vi6Var.y(false);
                break;
            case 19:
                ((bj6) this.b).n((String) this.c, (String) this.d, (String) this.e);
                break;
            case 20:
                bj6 bj6Var = (bj6) this.b;
                kr8 kr8Var = (kr8) this.c;
                gl3 gl3Var = (gl3) this.d;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.e;
                rj6 rj6Var3 = bj6Var.w;
                rj6Var3.e = true;
                dj0.h().c(kr8Var.c, new gx(gl3Var, b3));
                dj0.h().h = new zi6(gl3Var, r14);
                dj0 h = dj0.h();
                Activity parentActivity = rj6Var3.getParentActivity();
                i3 = ((e) rj6Var3).currentAccount;
                k5 a = k5.a(i3);
                si2 si2Var = new si2(b2, (boolean) r14);
                si2Var.T(kr8Var);
                h.k(parentActivity, a, tL_inputStorePaymentAuthCode, Collections.singletonList(si2Var.u()));
                break;
            case 21:
                qj6 qj6Var = (qj6) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                String str12 = (String) this.e;
                qj6Var.N = false;
                rj6 rj6Var4 = qj6Var.h0;
                rj6Var4.K1(false, true);
                if (tL_error11 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject9;
                    if (TwoStepVerificationActivity.b0(password, true)) {
                        Bundle bundle3 = new Bundle();
                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                        password.serializeToStream(serializedData);
                        bundle3.putString("password", Utilities.f(serializedData.toByteArray()));
                        bundle3.putString("phoneFormated", str12);
                        rj6Var4.J1(6, true, bundle3, false);
                        break;
                    } else {
                        jk.u0(rj6Var4.getParentActivity(), nd6.M0(2131743443, "UpdateAppAlert"), true);
                        break;
                    }
                } else {
                    rj6Var4.z1(nd6.M0(2131745766, null), tL_error11.text);
                    break;
                }
            case 22:
                co6 co6Var = (co6) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                boolean[] zArr2 = (boolean[]) this.e;
                zArr[0] = true;
                hm.r(co6Var.R);
                for (int i14 = 0; i14 < arrayList17.size(); i14++) {
                    ((TL_stories.StoryItem) arrayList17.get(i14)).pinned = zArr2[i14];
                }
                co6Var.getMessagesController().P1().q0(co6Var.e, arrayList17, false);
                break;
            case 23:
                try {
                    hm.c3(new y75((MediaController) this.b, (String) this.d, MediaController.getWaveform((String) this.c), (s67) this.e, (byte) 24));
                    break;
                } catch (Exception e4) {
                    fd4.g(e4, true);
                    return;
                }
            case 24:
                MediaController mediaController = (MediaController) this.b;
                String str13 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                s67 s67Var = (s67) this.e;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                s67 s67Var2 = (s67) mediaController.d0.remove(str13);
                if (s67Var2 != null) {
                    int i15 = s67Var2.K1;
                    if (bArr != null && s67Var2.F0() != null) {
                        int i16 = 0;
                        while (true) {
                            if (i16 < s67Var2.F0().attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = s67Var2.F0().attributes.get(i16);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                    documentAttribute.waveform = bArr;
                                    documentAttribute.flags |= 4;
                                } else {
                                    i16++;
                                }
                            }
                        }
                        TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                        tL_messages_messages.messages.add(s67Var2.k);
                        nh7.a0(i15).i1(-1, 0, s67Var.r1 ? 1 : 0, s67.B0(s67Var2.k), 0L, tL_messages_messages, false);
                        op7.f(i15).k(50, Long.valueOf(s67.B0(s67Var2.k)), te4.t(s67Var2));
                        break;
                    }
                }
                break;
            case 25:
                iu6 iu6Var = (iu6) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                ArrayList arrayList18 = iu6Var.H1;
                if (tL_error12 == null && (tLObject10 instanceof TLRPC.TL_messages_reactions)) {
                    TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject10;
                    arrayList18.clear();
                    arrayList18.addAll(tL_messages_reactions.reactions);
                    iu6.W1(sharedPreferences, tL_messages_reactions.hash, tL_messages_reactions.reactions);
                    iu6Var.getNotificationCenter().k(op7.i3, 0L);
                }
                iu6Var.K1 = false;
                break;
            case 26:
                ((iu6) this.b).d1(5, true, false, false, new gu((boolean[]) this.c, (ArrayList[]) this.d, (ct6) this.e, (byte) 26));
                break;
            case 27:
                iu6 iu6Var2 = (iu6) this.b;
                String[] strArr = (String[]) this.c;
                fu6 fu6Var = (fu6) this.d;
                ArrayList arrayList19 = (ArrayList) this.e;
                for (String str14 : strArr) {
                    if (iu6Var2.C1.get(str14) != null) {
                        break;
                    }
                }
                fu6Var.c(null, arrayList19);
                break;
            case 28:
                a();
                break;
            default:
                vz6 vz6Var = (vz6) this.b;
                mg9 mg9Var = (mg9) this.c;
                try {
                    mg9Var.m(vz6Var.b((uy6) this.d, (lh6) this.e));
                    break;
                } catch (RuntimeException e5) {
                    mg9Var.l(e5);
                }
        }
    }
}
