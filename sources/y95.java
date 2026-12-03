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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y95 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ y95(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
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
        h5a h5aVar = (h5a) this.e;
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
        h5aVar.a(arrayList3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:285:0x089b, code lost:
    
        if (lhc.z(r11) != false) goto L243;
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
        zl6 zl6Var;
        ArrayList arrayList;
        boolean z;
        zl6 zl6Var2;
        String a0;
        int i;
        int i2;
        int i3;
        byte b2 = 7;
        byte b3 = 10;
        byte b4 = 2;
        boolean z2 = true;
        z2 = true;
        ?? r14 = 0;
        switch (this.a) {
            case 0:
                dd5 dd5Var = (dd5) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.d;
                TL_update.TL_updateGroupCall tL_updateGroupCall = (TL_update.TL_updateGroupCall) this.e;
                k5 k5Var = dd5Var.j1;
                le2 le2Var = new le2();
                dd5Var.P2 = le2Var;
                le2Var.b = new TLRPC.TL_groupCall();
                le2 le2Var2 = dd5Var.P2;
                TLRPC.GroupCall groupCall = le2Var2.b;
                groupCall.participants_count = 0;
                groupCall.version = 1;
                groupCall.can_start_video = true;
                groupCall.can_change_join_muted = true;
                le2Var2.c = chat != null ? chat.id : 0L;
                groupCall.schedule_date = dd5Var.Y3;
                groupCall.flags |= 128;
                le2Var2.C = k5Var;
                le2Var2.y(inputPeer);
                le2 le2Var3 = dd5Var.P2;
                TLRPC.GroupCall groupCall2 = le2Var3.b;
                TLRPC.GroupCall groupCall3 = tL_updateGroupCall.call;
                groupCall2.access_hash = groupCall3.access_hash;
                groupCall2.id = groupCall3.id;
                le2Var3.f();
                jd5 jd5Var = dd5Var.d4;
                le2 le2Var4 = dd5Var.P2;
                jd5Var.c = le2Var4;
                dd5Var.P3.setGroupCall(le2Var4);
                mf5 mf5Var = dd5Var.c4;
                le2 le2Var5 = dd5Var.P2;
                mf5Var.c = le2Var5;
                dd5Var.R1.H0(k5Var.a, le2Var5.h(false));
                yg7 s1 = yg7.s1(k5Var.a);
                le2 le2Var6 = dd5Var.P2;
                s1.g4(le2Var6.c, le2Var6);
                break;
            case 1:
                dd5 dd5Var2 = (dd5) this.b;
                HashSet hashSet = (HashSet) this.c;
                le2 le2Var7 = (le2) this.d;
                String str = (String) this.e;
                dd5Var2.getClass();
                TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    long longValue = l.longValue();
                    if (le2Var7 != null) {
                        le2Var7.u(longValue);
                    }
                    arrayList2.add(yg7.s1(dd5Var2.a).X1(l));
                    ArrayList<TLRPC.InputUser> arrayList5 = getrequirementstocontact.id;
                    yg7 s12 = yg7.s1(dd5Var2.a);
                    arrayList5.add(s12.q1(s12.X1(l)));
                }
                b05 b05Var = new b05((Object) dd5Var2, (Object) arrayList2, (Object) arrayList3, (Object) arrayList4, (Object) str, (byte) 6);
                if (xgc.h(dd5Var2.a).p()) {
                    b05Var.run();
                    break;
                } else {
                    ConnectionsManager.getInstance(dd5Var2.a).sendRequest(getrequirementstocontact, new ea5(arrayList2, arrayList3, b05Var, (byte) 0));
                    break;
                }
            case 2:
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                b05 b05Var2 = (b05) this.e;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    for (int i4 = 0; i4 < Math.min(arrayList6.size(), vector.objects.size()); i4++) {
                        if (vector.objects.get(i4) instanceof TL_account.requirementToContactPremium) {
                            arrayList7.add(Long.valueOf(((TLRPC.User) arrayList6.get(i4)).id));
                        }
                    }
                }
                b05Var2.run();
                break;
            case 3:
                nc5 nc5Var = (nc5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str2 = (String) this.e;
                dd5 dd5Var3 = nc5Var.f;
                k5 k5Var2 = dd5Var3.j1;
                ab5 ab5Var = dd5Var3.h1;
                cr5 cr5Var = nc5Var.d;
                if (cr5Var != null) {
                    ab5Var.L0 = cr5Var;
                    ab5Var.r1 = null;
                    ab5Var.s1 = null;
                    nc5Var.d = null;
                }
                if (tL_error == null) {
                    yg7 s13 = yg7.s1(k5Var2.a);
                    int i5 = k5Var2.a;
                    int i6 = k5Var2.a;
                    TLRPC.User X1 = s13.X1(Long.valueOf(xgc.h(i5).e()));
                    if (X1 == null) {
                        X1 = xgc.h(i6).f();
                        if (X1 != null) {
                            yg7.s1(i6).h4(X1, false, false);
                        }
                    } else {
                        xgc.h(i6).v(X1);
                    }
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject2;
                    ArrayList<TLRPC.PhotoSize> arrayList8 = tL_photos_photo.photo.sizes;
                    TLRPC.PhotoSize x = pe4.x(arrayList8, ds7.f2, false, null, false);
                    TLRPC.PhotoSize x2 = pe4.x(arrayList8, 800, false, null, false);
                    TLRPC.VideoSize videoSize = tL_photos_photo.photo.video_sizes.isEmpty() ? null : tL_photos_photo.photo.video_sizes.get(0);
                    TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                    X1.photo = tL_userProfilePhoto;
                    tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
                    if (x != null) {
                        tL_userProfilePhoto.photo_small = x.location;
                    }
                    if (x2 != null) {
                        tL_userProfilePhoto.photo_big = x2.location;
                    }
                    if (x != null && nc5Var.c != null) {
                        pe4.H(dd5Var3.a);
                        File L = pe4.L(x, null, true, true);
                        pe4.H(dd5Var3.a);
                        pe4.L(nc5Var.c, null, true, true).renameTo(L);
                        StringBuilder sb = new StringBuilder();
                        sb.append(nc5Var.c.volume_id);
                        sb.append("_");
                        String l2 = cn9.l(sb, nc5Var.c.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(x.location.volume_id);
                        sb2.append("_");
                        z2 = true;
                        br5.z().P(l2, cn9.l(sb2, x.location.local_id, "@50_50"), cr5.l(dd5Var3.a, 1, X1));
                    }
                    if (x2 != null && nc5Var.b != null) {
                        pe4.H(dd5Var3.a);
                        File L2 = pe4.L(x2, null, z2, z2);
                        pe4.H(dd5Var3.a);
                        pe4.L(nc5Var.b, null, z2, z2).renameTo(L2);
                    }
                    if (videoSize != null && str2 != null) {
                        pe4.H(dd5Var3.a);
                        new File(str2).renameTo(pe4.L(videoSize, "mp4", z2, z2));
                    }
                    yg7.s1(i6).U0(X1.id).f();
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(X1);
                    oj7.a0(i6).n1(arrayList9, null, false, true);
                    TLRPC.User X12 = yg7.s1(i6).X1(Long.valueOf(nc5Var.e));
                    cr5 l3 = cr5.l(i6, 0, X12);
                    cr5 l4 = cr5.l(i6, 1, X12);
                    if (cr5.e(nc5Var.b) == null) {
                        l4 = cr5.e(nc5Var.c);
                    }
                    ab5Var.setCreateThumbFromParent(false);
                    ab5Var.H(null, l3, l4, true);
                    nc5Var.c = null;
                    nc5Var.b = null;
                    ol.W3(dd5Var3.F1);
                    nc5Var.a(1.0f);
                }
                ds7 f = ds7.f(k5Var2.a);
                int i7 = yg7.s5;
                f.k(2, Integer.valueOf(yg7.s5));
                ds7.f(k5Var2.a).k(47, new Object[0]);
                xgc.h(k5Var2.a).u(true);
                break;
            case 4:
                ((rg5) this.b).d0((ArrayList) this.c, (ArrayList) this.d, (CountDownLatch) this.e);
                break;
            case 5:
                fh5 fh5Var = (fh5) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                String str3 = (String) this.e;
                fh5Var.d = arrayList10;
                fh5Var.e = arrayList11;
                fh5Var.f();
                gh5 gh5Var = fh5Var.r;
                gh5Var.b.d.setVisibility(8);
                gh5Var.b.e.setText(of6.a0(null, null, 2131752074, str3));
                gh5Var.b.e(false, true);
                break;
            case 6:
                lh5 lh5Var = (lh5) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_channels_getParticipants tL_channels_getParticipants = (TLRPC.TL_channels_getParticipants) this.e;
                s8b s8bVar = lh5Var.p1;
                zl6 zl6Var3 = lh5Var.Q1;
                zl6 zl6Var4 = lh5Var.R1;
                ArrayList arrayList12 = lh5Var.N1;
                if (tL_error2 == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject3;
                    yg7.s1(lh5Var.a).i4(tL_channels_channelParticipants.users, false);
                    yg7.s1(lh5Var.a).b4(tL_channels_channelParticipants.chats, false);
                    long e = xgc.h(lh5Var.a).e();
                    int i8 = 0;
                    while (true) {
                        if (i8 < tL_channels_channelParticipants.participants.size()) {
                            if (s87.B1(tL_channels_channelParticipants.participants.get(i8).peer) == e) {
                                tL_channels_channelParticipants.participants.remove(i8);
                            } else {
                                i8++;
                            }
                        }
                    }
                    lh5Var.K1--;
                    if (tL_channels_getParticipants.filter instanceof TLRPC.TL_channelParticipantsContacts) {
                        arrayList = lh5Var.O1;
                        zl6Var = zl6Var4;
                    } else {
                        zl6Var = zl6Var3;
                        arrayList = arrayList12;
                    }
                    arrayList.clear();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    int size = tL_channels_channelParticipants.participants.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i9);
                        zl6Var.k(s87.B1(channelParticipant.peer), channelParticipant);
                    }
                    int size2 = arrayList12.size();
                    int i10 = 0;
                    while (i10 < size2) {
                        long B1 = s87.B1(((TLRPC.ChannelParticipant) arrayList12.get(i10)).peer);
                        boolean z3 = zl6Var4.f(B1) != null || ((zl6Var2 = lh5Var.U1) != null && zl6Var2.h(B1) >= 0);
                        TLRPC.User X13 = yg7.s1(lh5Var.a).X1(Long.valueOf(B1));
                        if (X13 == null || !X13.bot) {
                            z = z3;
                            break;
                        }
                        z = true;
                        if (z) {
                            arrayList12.remove(i10);
                            zl6Var3.l(B1);
                            i10--;
                            size2--;
                        }
                        i10++;
                    }
                    try {
                        if (lh5Var.M1.participants_count <= 200) {
                            Collections.sort(arrayList, new xg2(lh5Var, ConnectionsManager.getInstance(lh5Var.a).getCurrentTime(), true ? (byte) 1 : (byte) 0));
                        }
                    } catch (Exception e2) {
                        ue4.g(e2, true);
                    }
                }
                if (lh5Var.K1 <= 0) {
                    lh5Var.S1 = false;
                    lh5Var.T1 = true;
                    if (lh5Var.g2 == 1) {
                        b = 1;
                    } else {
                        kc9 kc9Var = lh5Var.l1;
                        b = kc9Var != null ? kc9Var.b() - 1 : 0;
                    }
                    lh5Var.E0(b);
                    if (arrayList12.isEmpty()) {
                        lh5Var.X1 = true;
                        lh5Var.H0();
                    }
                }
                lh5Var.J0();
                kc9 kc9Var2 = lh5Var.l1;
                if (kc9Var2 != null) {
                    kc9Var2.f();
                    if (s8bVar != null && lh5Var.l1.b() == 0 && lh5Var.T1) {
                        s8bVar.e(false, true);
                        break;
                    }
                }
                break;
            case 7:
                ((br5) this.b).P((String) this.c, (String) this.d, (cr5) this.e);
                break;
            case 8:
                f06 f06Var = (f06) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = f06Var.j1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        "USER_ALREADY_PARTICIPANT".equals(tL_error3.text);
                        qj.c0(f06Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                        break;
                    } else if (updates != null && !updates.chats.isEmpty()) {
                        TLRPC.Chat chat2 = updates.chats.get(0);
                        chat2.left = false;
                        chat2.kicked = false;
                        yg7.s1(f06Var.a).i4(updates.users, false);
                        yg7.s1(f06Var.a).b4(updates.chats, false);
                        long j = chat2.id;
                        boolean z4 = !ne2.V(chat2);
                        Bundle k = my6.k(j, "chat_id");
                        yg7 s14 = yg7.s1(f06Var.a);
                        e eVar2 = f06Var.j1;
                        if (s14.C(k, eVar2, null, null)) {
                            eVar2.presentFragment(new e06(f06Var, k, z4, j), eVar2 instanceof bw1);
                            break;
                        }
                    }
                }
                break;
            case 9:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                nk5 nk5Var = (nk5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                String str4 = LaunchActivity.C1;
                try {
                    nk5Var.run();
                } catch (Exception e3) {
                    ue4.g(e3, true);
                }
                if (tLObject4 instanceof TLRPC.TL_langPackLanguage) {
                    TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) tLObject4;
                    Pattern pattern = qj.a;
                    tL_langPackLanguage.lang_code = tL_langPackLanguage.lang_code.replace('-', '_').toLowerCase();
                    tL_langPackLanguage.plural_code = tL_langPackLanguage.plural_code.replace('-', '_').toLowerCase();
                    String str5 = tL_langPackLanguage.base_lang_code;
                    if (str5 != null) {
                        tL_langPackLanguage.base_lang_code = str5.replace('-', '_').toLowerCase();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                    if (of6.D0().B.c.equals(tL_langPackLanguage.lang_code)) {
                        alertDialog$Builder.a.S = of6.M0(2131748800, null);
                        a0 = of6.a0("LanguageSame", null, 2131748791, tL_langPackLanguage.name);
                        alertDialog$Builder.g(of6.M0(2131747545, null), null);
                        alertDialog$Builder.h(of6.M0(2131745698, null), new wd(launchActivity, true ? (byte) 1 : (byte) 0));
                    } else if (tL_langPackLanguage.strings_count == 0) {
                        alertDialog$Builder.a.S = of6.M0(2131748788, null);
                        a0 = of6.a0("LanguageUnknownCustomAlert", null, 2131748789, tL_langPackLanguage.name);
                        alertDialog$Builder.g(of6.M0(2131747545, null), null);
                    } else {
                        alertDialog$Builder.a.S = of6.M0(2131748790, null);
                        boolean z5 = tL_langPackLanguage.official;
                        String str6 = tL_langPackLanguage.name;
                        int i11 = tL_langPackLanguage.translated_count;
                        int i12 = tL_langPackLanguage.strings_count;
                        a0 = z5 ? of6.a0("LanguageAlert", null, 2131748799, str6, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f))) : of6.a0("LanguageCustomAlert", null, 2131748796, str6, Integer.valueOf((int) Math.ceil((i11 / i12) * 100.0f)));
                        alertDialog$Builder.j(of6.M0(2131752525, null), new o(tL_langPackLanguage, launchActivity, b4));
                        alertDialog$Builder.g(of6.M0(2131752562, null), null);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ol.T2(a0));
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
                        spannableStringBuilder.setSpan(new fi(tL_langPackLanguage.translations_url, alertDialog$Builder), indexOf, i - 1, 33);
                    }
                    TextView textView = new TextView(launchActivity);
                    textView.setText(spannableStringBuilder);
                    textView.setTextSize(1, 16.0f);
                    uub.G(textView, wtb.k5, null);
                    uub.C(textView, wtb.l5, null);
                    textView.setPadding(ol.M(23.0f), 0, ol.M(23.0f), 0);
                    textView.setMovementMethod(new kl((byte) 0));
                    uub.X(textView, wtb.j5, null);
                    alertDialog$Builder.n(textView);
                    launchActivity.F0(alertDialog$Builder);
                    break;
                } else if (tL_error4 != null) {
                    if ("LANG_CODE_NOT_SUPPORTED".equals(tL_error4.text)) {
                        launchActivity.F0(qj.K(launchActivity, null, of6.M0(2131748787, null)));
                        break;
                    } else {
                        launchActivity.F0(qj.K(launchActivity, null, of6.M0(2131751062, null) + "\n" + tL_error4.text));
                        break;
                    }
                }
                break;
            case 10:
                pd pdVar = (pd) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                u8 u8Var = (u8) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                String str7 = LaunchActivity.C1;
                try {
                    pdVar.dismiss();
                } catch (Exception unused) {
                }
                if (!(tLObject5 instanceof TLRPC.TL_authorization)) {
                    ol.d3(new nk5(u8Var, tL_error5, (byte) 19));
                    break;
                }
                break;
            case 11:
                f96 f96Var = (f96) this.b;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                f96Var.E = false;
                f96Var.M = tL_chatInviteExported.link;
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
                    f96Var.d(tL_chatInviteExported.usage, tL_chatInviteExported.importers, true);
                    break;
                }
                break;
            case 12:
                ba6 ba6Var = (ba6) this.b;
                e eVar3 = (e) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.d;
                p23.e(eVar3.getContext(), ba6Var.b, userArr[0], (TLRPC.TL_requestPeerTypeCreateBot) this.e, true, new t65(ba6Var, userArr, b2), eVar3.getResourceProvider(), ba6.d());
                break;
            case 13:
                ((y96) this.b).z0((TLObject) this.c, (HashSet) this.d, (TLRPC.TL_error) this.e);
                break;
            case 14:
                ih6 ih6Var = (ih6) this.b;
                ArrayList arrayList14 = (ArrayList) this.c;
                ArrayList arrayList15 = (ArrayList) this.d;
                ArrayList arrayList16 = (ArrayList) this.e;
                ih6Var.getMessagesController().i4(arrayList14, true);
                ih6Var.getMessagesController().b4(arrayList15, true);
                Utilities.d.c(new eh6(ih6Var, arrayList16, r14));
                break;
            case 15:
                hz7 hz7Var = (hz7) this.b;
                View view = (View) this.c;
                EditText editText = (EditText) this.d;
                pz pzVar = (pz) this.e;
                hz7Var.a(0.0f);
                view.setTag(R.id.timeout_callback, null);
                if (editText != null) {
                    editText.post(new w96(editText, pzVar, (byte) 11));
                    break;
                }
                break;
            case 16:
                jj6 jj6Var = (jj6) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = (TLRPC.TL_auth_recoverPassword) this.e;
                byte[] h1 = str8 != null ? ol.h1(str8) : null;
                ij6 ij6Var = new ij6(jj6Var, str8, str9, r14);
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = jj6Var.s.new_algo;
                if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                    if (str8 != null) {
                        tL_auth_recoverPassword.new_settings.new_password_hash = nx9.b(h1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                        if (tL_auth_recoverPassword.new_settings.new_password_hash == null) {
                            TLRPC.TL_error tL_error7 = new TLRPC.TL_error();
                            tL_error7.text = "ALGO_INVALID";
                            ij6Var.run(null, tL_error7);
                        }
                    }
                    i2 = ((e) jj6Var.H).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_recoverPassword, ij6Var, 10);
                    break;
                } else {
                    TLRPC.TL_error tL_error8 = new TLRPC.TL_error();
                    tL_error8.text = "PASSWORD_HASH_INVALID";
                    ij6Var.run(null, tL_error8);
                    break;
                }
            case 17:
                wj6 wj6Var = (wj6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                String str10 = (String) this.d;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.e;
                rl6 rl6Var = wj6Var.E;
                rl6Var.y1(false, true);
                wj6Var.n = false;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    Bundle bundle = new Bundle();
                    bundle.putString("emailCode", str10);
                    bundle.putString("password", wj6Var.h);
                    rl6Var.J1(9, true, bundle, false);
                    break;
                } else if (tL_error9 != null && !tL_error9.text.startsWith("CODE_INVALID")) {
                    if (tL_error9.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.z(tL_error9.text).intValue();
                        rl6Var.z1(of6.M0(2131745785, null), of6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? of6.G(intValue, "Seconds", new Object[0]) : of6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    } else {
                        rl6Var.z1(of6.M0(2131745785, null), tL_error9.text);
                        break;
                    }
                } else {
                    wj6Var.n(true);
                    break;
                }
            case 18:
                uk6 uk6Var = (uk6) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                rl6 rl6Var2 = uk6Var.v0;
                uk6Var.g0 = false;
                if (tL_error10 == null) {
                    uk6Var.r0 = bundle2;
                    if (tLObject8 instanceof TLRPC.TL_auth_sentCode) {
                        TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject8;
                        uk6Var.s0 = tL_auth_sentCode;
                        TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                        if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                            uk6Var.j0 = 17;
                        } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                            uk6Var.j0 = 16;
                        }
                        rl6Var2.q1(bundle2, tL_auth_sentCode, true);
                    } else if (tLObject8 instanceof TLRPC.TL_auth_sentCodePaymentRequired) {
                        TLRPC.TL_auth_sentCodePaymentRequired tL_auth_sentCodePaymentRequired = (TLRPC.TL_auth_sentCodePaymentRequired) tLObject8;
                        bundle2.putString("product", tL_auth_sentCodePaymentRequired.store_product);
                        bundle2.putString("phoneHash", tL_auth_sentCodePaymentRequired.phone_code_hash);
                        bundle2.putString("support_email_address", tL_auth_sentCodePaymentRequired.support_email_address);
                        bundle2.putString("support_email_subject", tL_auth_sentCodePaymentRequired.support_email_subject);
                        bundle2.putString("currency", tL_auth_sentCodePaymentRequired.currency);
                        bundle2.putInt("premium_days", tL_auth_sentCodePaymentRequired.premium_days);
                        bundle2.putLong("amount", tL_auth_sentCodePaymentRequired.amount);
                        rl6Var2.J1(18, true, bundle2, true);
                    }
                } else {
                    String str11 = tL_error10.text;
                    if (str11 != null) {
                        if (str11.contains("PHONE_NUMBER_INVALID")) {
                            rl6Var2.z1(of6.M0(2131745785, null), of6.M0(2131748925, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EMPTY") || tL_error10.text.contains("PHONE_CODE_INVALID")) {
                            rl6Var2.z1(of6.M0(2131745785, null), of6.M0(2131748929, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EXPIRED")) {
                            uk6Var.c(true);
                            rl6Var2.J1(0, true, null, true);
                            rl6Var2.z1(of6.M0(2131745785, null), of6.M0(2131751978, null));
                        } else if (tL_error10.text.startsWith("FLOOD_WAIT")) {
                            rl6Var2.z1(of6.M0(2131745785, null), of6.M0(2131750639, null));
                        } else if (tL_error10.code != -1000) {
                            rl6Var2.z1(of6.M0(2131745785, null), of6.M0(2131751062, null) + "\n" + tL_error10.text);
                        }
                    }
                }
                uk6Var.y(false);
                break;
            case 19:
                ((zk6) this.b).n((String) this.c, (String) this.d, (String) this.e);
                break;
            case 20:
                zk6 zk6Var = (zk6) this.b;
                fu8 fu8Var = (fu8) this.c;
                wl3 wl3Var = (wl3) this.d;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.e;
                rl6 rl6Var3 = zk6Var.w;
                rl6Var3.e = true;
                aj0.h().c(fu8Var.c, new sw(wl3Var, b3));
                aj0.h().h = new yk6(wl3Var, r14);
                aj0 h = aj0.h();
                Activity parentActivity = rl6Var3.getParentActivity();
                i3 = ((e) rl6Var3).currentAccount;
                k5 a = k5.a(i3);
                m17 m17Var = new m17(b2, (boolean) r14);
                m17Var.V(fu8Var);
                h.k(parentActivity, a, tL_inputStorePaymentAuthCode, Collections.singletonList(m17Var.t()));
                break;
            case 21:
                ql6 ql6Var = (ql6) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                String str12 = (String) this.e;
                ql6Var.N = false;
                rl6 rl6Var4 = ql6Var.h0;
                rl6Var4.K1(false, true);
                if (tL_error11 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject9;
                    if (TwoStepVerificationActivity.b0(password, true)) {
                        Bundle bundle3 = new Bundle();
                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                        password.serializeToStream(serializedData);
                        bundle3.putString("password", Utilities.f(serializedData.toByteArray()));
                        bundle3.putString("phoneFormated", str12);
                        rl6Var4.J1(6, true, bundle3, false);
                        break;
                    } else {
                        qj.u0(rl6Var4.getParentActivity(), of6.M0(2131743461, "UpdateAppAlert"), true);
                        break;
                    }
                } else {
                    rl6Var4.z1(of6.M0(2131745785, null), tL_error11.text);
                    break;
                }
            case 22:
                cq6 cq6Var = (cq6) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                boolean[] zArr2 = (boolean[]) this.e;
                zArr[0] = true;
                ol.r(cq6Var.R);
                for (int i14 = 0; i14 < arrayList17.size(); i14++) {
                    ((TL_stories.StoryItem) arrayList17.get(i14)).pinned = zArr2[i14];
                }
                cq6Var.getMessagesController().O1().q0(cq6Var.e, arrayList17, false);
                break;
            case 23:
                try {
                    ol.d3(new y95((MediaController) this.b, (String) this.d, MediaController.getWaveform((String) this.c), (s87) this.e, (byte) 24));
                    break;
                } catch (Exception e4) {
                    ue4.g(e4, true);
                    return;
                }
            case 24:
                MediaController mediaController = (MediaController) this.b;
                String str13 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                s87 s87Var = (s87) this.e;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                s87 s87Var2 = (s87) mediaController.d0.remove(str13);
                if (s87Var2 != null) {
                    int i15 = s87Var2.K1;
                    if (bArr != null && s87Var2.F0() != null) {
                        int i16 = 0;
                        while (true) {
                            if (i16 < s87Var2.F0().attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = s87Var2.F0().attributes.get(i16);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                    documentAttribute.waveform = bArr;
                                    documentAttribute.flags |= 4;
                                } else {
                                    i16++;
                                }
                            }
                        }
                        TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                        tL_messages_messages.messages.add(s87Var2.k);
                        oj7.a0(i15).i1(-1, 0, s87Var.r1 ? 1 : 0, s87.B0(s87Var2.k), 0L, tL_messages_messages, false);
                        ds7.f(i15).k(50, Long.valueOf(s87.B0(s87Var2.k)), ig4.t(s87Var2));
                        break;
                    }
                }
                break;
            case 25:
                gw6 gw6Var = (gw6) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                ArrayList arrayList18 = gw6Var.H1;
                if (tL_error12 == null && (tLObject10 instanceof TLRPC.TL_messages_reactions)) {
                    TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject10;
                    arrayList18.clear();
                    arrayList18.addAll(tL_messages_reactions.reactions);
                    gw6.W1(sharedPreferences, tL_messages_reactions.hash, tL_messages_reactions.reactions);
                    gw6Var.getNotificationCenter().k(ds7.i3, 0L);
                }
                gw6Var.K1 = false;
                break;
            case 26:
                ((gw6) this.b).d1(5, true, false, false, new st((boolean[]) this.c, (ArrayList[]) this.d, (av6) this.e, (byte) 27));
                break;
            case 27:
                gw6 gw6Var2 = (gw6) this.b;
                String[] strArr = (String[]) this.c;
                dw6 dw6Var = (dw6) this.d;
                ArrayList arrayList19 = (ArrayList) this.e;
                for (String str14 : strArr) {
                    if (gw6Var2.C1.get(str14) != null) {
                        break;
                    }
                }
                dw6Var.b(null, arrayList19);
                break;
            case 28:
                a();
                break;
            default:
                u17 u17Var = (u17) this.b;
                cj9 cj9Var = (cj9) this.c;
                try {
                    cj9Var.m(u17Var.b((t07) this.d, (zp6) this.e));
                    break;
                } catch (RuntimeException e5) {
                    cj9Var.l(e5);
                }
        }
    }
}
