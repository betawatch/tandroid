// default package

import android.app.Activity;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.io.Serializable;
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
import org.telegram.tlgen.TLMethod_auth_recoverPassword;
import org.telegram.tlgen.TLMethod_channels_getParticipants;
import org.telegram.tlgen.TLMethod_messages_importChatInvite;
import org.telegram.tlgen.TLMethod_users_getRequirementsToContact;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ xi5(hj6 hj6Var, TLObject tLObject, HashSet hashSet, TLRPC.TL_error tL_error) {
        this.a = (byte) 12;
        this.b = hj6Var;
        this.d = tLObject;
        this.c = hashSet;
        this.e = tL_error;
    }

    private final void a() {
        String str = (String) this.e;
        ArrayList arrayList = (ArrayList) this.b;
        ArrayList arrayList2 = (ArrayList) this.c;
        hia hiaVar = (hia) this.d;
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
        hiaVar.a(arrayList3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:297:0x08c3, code lost:
    
        if (uwc.z(r13) != false) goto L253;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r12v10, types: [int] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r5v21, types: [byte[], java.io.Serializable] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        int b;
        mv6 mv6Var;
        ArrayList arrayList;
        boolean z2;
        mv6 mv6Var2;
        String a0;
        int i;
        int i2;
        int i3;
        byte b2 = 8;
        byte b3 = 10;
        byte b4 = 2;
        byte b5 = 1;
        ?? r12 = 0;
        switch (this.a) {
            case 0:
                yl5 yl5Var = (yl5) this.b;
                HashSet hashSet = (HashSet) this.c;
                fh2 fh2Var = (fh2) this.d;
                String str = (String) this.e;
                yl5Var.getClass();
                TLMethod_users_getRequirementsToContact tLMethod_users_getRequirementsToContact = new TLMethod_users_getRequirementsToContact();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    long longValue = l.longValue();
                    if (fh2Var != null) {
                        fh2Var.u(longValue);
                    }
                    arrayList2.add(pq7.v1(yl5Var.a).a2(l));
                    ArrayList<TLRPC.InputUser> arrayList5 = tLMethod_users_getRequirementsToContact.id;
                    pq7 v1 = pq7.v1(yl5Var.a);
                    arrayList5.add(v1.t1(v1.a2(l)));
                }
                p75 p75Var = new p75((Object) yl5Var, (Object) arrayList2, (Object) arrayList3, (Object) arrayList4, (Object) str, (byte) 7);
                if (hwc.h(yl5Var.a).p()) {
                    p75Var.run();
                    break;
                } else {
                    ConnectionsManager.getInstance(yl5Var.a).sendRequest(tLMethod_users_getRequirementsToContact, new zi5(arrayList2, arrayList3, p75Var, (byte) 0));
                    break;
                }
            case 1:
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                p75 p75Var2 = (p75) this.e;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    for (int i4 = 0; i4 < Math.min(arrayList6.size(), vector.objects.size()); i4++) {
                        if (vector.objects.get(i4) instanceof TL_account.requirementToContactPremium) {
                            arrayList7.add(Long.valueOf(((TLRPC.User) arrayList6.get(i4)).id));
                        }
                    }
                }
                p75Var2.run();
                break;
            case 2:
                jl5 jl5Var = (jl5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str2 = (String) this.e;
                yl5 yl5Var2 = jl5Var.f;
                k5 k5Var = yl5Var2.m1;
                vj5 vj5Var = yl5Var2.k1;
                xz5 xz5Var = jl5Var.d;
                if (xz5Var != null) {
                    vj5Var.O0 = xz5Var;
                    vj5Var.u1 = null;
                    vj5Var.v1 = null;
                    jl5Var.d = null;
                }
                if (tL_error == null) {
                    pq7 v12 = pq7.v1(k5Var.a);
                    int i5 = k5Var.a;
                    int i6 = k5Var.a;
                    TLRPC.User a2 = v12.a2(Long.valueOf(hwc.h(i5).e()));
                    if (a2 == null) {
                        a2 = hwc.h(i6).f();
                        if (a2 != null) {
                            pq7.v1(i6).n4(a2, false, false);
                        }
                    } else {
                        hwc.h(i6).v(a2);
                    }
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject2;
                    ArrayList<TLRPC.PhotoSize> arrayList8 = tL_photos_photo.photo.sizes;
                    TLRPC.PhotoSize y = ok4.y(arrayList8, j38.f2, false, null, false);
                    TLRPC.PhotoSize y2 = ok4.y(arrayList8, 800, false, null, false);
                    TLRPC.VideoSize videoSize = tL_photos_photo.photo.video_sizes.isEmpty() ? null : tL_photos_photo.photo.video_sizes.get(0);
                    TLRPC.TL_userProfilePhoto tL_userProfilePhoto = new TLRPC.TL_userProfilePhoto();
                    a2.photo = tL_userProfilePhoto;
                    tL_userProfilePhoto.photo_id = tL_photos_photo.photo.id;
                    if (y != null) {
                        tL_userProfilePhoto.photo_small = y.location;
                    }
                    if (y2 != null) {
                        tL_userProfilePhoto.photo_big = y2.location;
                    }
                    if (y == null || jl5Var.c == null) {
                        z = true;
                    } else {
                        ok4.I(yl5Var2.a);
                        File M = ok4.M(y, null, true, true);
                        ok4.I(yl5Var2.a);
                        ok4.M(jl5Var.c, null, true, true).renameTo(M);
                        StringBuilder sb = new StringBuilder();
                        sb.append(jl5Var.c.volume_id);
                        sb.append("_");
                        String i7 = xyb.i(sb, jl5Var.c.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(y.location.volume_id);
                        sb2.append("_");
                        z = true;
                        wz5.z().P(i7, xyb.i(sb2, y.location.local_id, "@50_50"), xz5.l(yl5Var2.a, 1, a2));
                    }
                    if (y2 != null && jl5Var.b != null) {
                        ok4.I(yl5Var2.a);
                        File M2 = ok4.M(y2, null, z, z);
                        ok4.I(yl5Var2.a);
                        ok4.M(jl5Var.b, null, z, z).renameTo(M2);
                    }
                    if (videoSize != null && str2 != null) {
                        ok4.I(yl5Var2.a);
                        new File(str2).renameTo(ok4.M(videoSize, "mp4", z, z));
                    }
                    pq7.v1(i6).V0(a2.id).f();
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(a2);
                    et7.a0(i6).q1(arrayList9, null, false, true);
                    TLRPC.User a22 = pq7.v1(i6).a2(Long.valueOf(jl5Var.e));
                    xz5 l2 = xz5.l(i6, 0, a22);
                    xz5 l3 = xz5.l(i6, 1, a22);
                    if (xz5.e(jl5Var.b) == null) {
                        l3 = xz5.e(jl5Var.c);
                    }
                    vj5Var.setCreateThumbFromParent(false);
                    vj5Var.H(null, l2, l3, true);
                    jl5Var.c = null;
                    jl5Var.b = null;
                    cn.Z3(yl5Var2.I1);
                    jl5Var.a(1.0f);
                }
                j38 f = j38.f(k5Var.a);
                int i8 = pq7.A5;
                f.k(2, Integer.valueOf(pq7.A5));
                j38.f(k5Var.a).k(49, new Object[0]);
                hwc.h(k5Var.a).u(true);
                break;
            case 3:
                ((jp5) this.b).k0((ArrayList) this.c, (ArrayList) this.d, (CountDownLatch) this.e);
                break;
            case 4:
                xp5 xp5Var = (xp5) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                String str3 = (String) this.e;
                xp5Var.d = arrayList10;
                xp5Var.e = arrayList11;
                xp5Var.f();
                yp5 yp5Var = xp5Var.r;
                yp5Var.b.d.setVisibility(8);
                yp5Var.b.e.setText(xo6.a0(null, null, 2131752040, str3));
                yp5Var.b.e(false, true);
                break;
            case 5:
                dq5 dq5Var = (dq5) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLMethod_channels_getParticipants tLMethod_channels_getParticipants = (TLMethod_channels_getParticipants) this.e;
                omb ombVar = dq5Var.s1;
                mv6 mv6Var3 = dq5Var.T1;
                mv6 mv6Var4 = dq5Var.U1;
                ArrayList arrayList12 = dq5Var.Q1;
                if (tL_error2 == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject3;
                    pq7.v1(dq5Var.a).o4(tL_channels_channelParticipants.users, false);
                    pq7.v1(dq5Var.a).h4(tL_channels_channelParticipants.chats, false);
                    long e = hwc.h(dq5Var.a).e();
                    int i9 = 0;
                    while (true) {
                        if (i9 < tL_channels_channelParticipants.participants.size()) {
                            if (fi7.F1(tL_channels_channelParticipants.participants.get(i9).peer) == e) {
                                tL_channels_channelParticipants.participants.remove(i9);
                            } else {
                                i9++;
                            }
                        }
                    }
                    dq5Var.N1--;
                    if (tLMethod_channels_getParticipants.filter instanceof TLRPC.TL_channelParticipantsContacts) {
                        arrayList = dq5Var.R1;
                        mv6Var = mv6Var4;
                    } else {
                        mv6Var = mv6Var3;
                        arrayList = arrayList12;
                    }
                    arrayList.clear();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    int size = tL_channels_channelParticipants.participants.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i10);
                        mv6Var.k(fi7.F1(channelParticipant.peer), channelParticipant);
                    }
                    int size2 = arrayList12.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        long F1 = fi7.F1(((TLRPC.ChannelParticipant) arrayList12.get(i11)).peer);
                        boolean z3 = mv6Var4.f(F1) != null || ((mv6Var2 = dq5Var.X1) != null && mv6Var2.h(F1) >= 0);
                        TLRPC.User a23 = pq7.v1(dq5Var.a).a2(Long.valueOf(F1));
                        if (a23 == null || !a23.bot) {
                            z2 = z3;
                            break;
                        }
                        z2 = true;
                        if (z2) {
                            arrayList12.remove(i11);
                            mv6Var3.l(F1);
                            i11--;
                            size2--;
                        }
                        i11++;
                    }
                    try {
                        if (dq5Var.P1.participants_count <= 200) {
                            Collections.sort(arrayList, new wj2(dq5Var, ConnectionsManager.getInstance(dq5Var.a).getCurrentTime(), b5));
                        }
                    } catch (Exception e2) {
                        tk4.g(e2, true);
                    }
                }
                if (dq5Var.N1 <= 0) {
                    dq5Var.V1 = false;
                    dq5Var.W1 = true;
                    if (dq5Var.j2 == 1) {
                        b = 1;
                    } else {
                        to9 to9Var = dq5Var.o1;
                        b = to9Var != null ? to9Var.b() - 1 : 0;
                    }
                    dq5Var.F0(b);
                    if (arrayList12.isEmpty()) {
                        dq5Var.a2 = true;
                        dq5Var.I0();
                    }
                }
                dq5Var.K0();
                to9 to9Var2 = dq5Var.o1;
                if (to9Var2 != null) {
                    to9Var2.f();
                    if (ombVar != null && dq5Var.o1.b() == 0 && dq5Var.W1) {
                        ombVar.e(false, true);
                        break;
                    }
                }
                break;
            case 6:
                ((wz5) this.b).P((String) this.e, (String) this.c, (xz5) this.d);
                break;
            case 7:
                l96 l96Var = (l96) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                TLMethod_messages_importChatInvite tLMethod_messages_importChatInvite = (TLMethod_messages_importChatInvite) this.e;
                e eVar = l96Var.m1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        "USER_ALREADY_PARTICIPANT".equals(tL_error3.text);
                        el.c0(l96Var.a, tL_error3, eVar, tLMethod_messages_importChatInvite, new Object[0]);
                        break;
                    } else if (updates != null && !updates.chats.isEmpty()) {
                        TLRPC.Chat chat = updates.chats.get(0);
                        chat.left = false;
                        chat.kicked = false;
                        pq7.v1(l96Var.a).o4(updates.users, false);
                        pq7.v1(l96Var.a).h4(updates.chats, false);
                        long j = chat.id;
                        boolean z4 = !hh2.V(chat);
                        Bundle i12 = yz6.i(j, "chat_id");
                        pq7 v13 = pq7.v1(l96Var.a);
                        e eVar2 = l96Var.m1;
                        if (v13.C(i12, eVar2, null, null)) {
                            eVar2.presentFragment(new k96(l96Var, i12, z4, j), eVar2 instanceof yx1);
                            break;
                        }
                    }
                }
                break;
            case 8:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                pc6 pc6Var = (pc6) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                String str4 = LaunchActivity.J1;
                try {
                    pc6Var.run();
                } catch (Exception e3) {
                    tk4.g(e3, true);
                }
                if (tLObject4 instanceof TLRPC.TL_langPackLanguage) {
                    TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) tLObject4;
                    Pattern pattern = el.a;
                    tL_langPackLanguage.lang_code = tL_langPackLanguage.lang_code.replace('-', '_').toLowerCase();
                    tL_langPackLanguage.plural_code = tL_langPackLanguage.plural_code.replace('-', '_').toLowerCase();
                    String str5 = tL_langPackLanguage.base_lang_code;
                    if (str5 != null) {
                        tL_langPackLanguage.base_lang_code = str5.replace('-', '_').toLowerCase();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                    if (xo6.D0().B.c.equals(tL_langPackLanguage.lang_code)) {
                        alertDialog$Builder.a.V = xo6.M0(2131748693, null);
                        a0 = xo6.a0("LanguageSame", null, 2131748684, tL_langPackLanguage.name);
                        alertDialog$Builder.g(xo6.M0(2131747393, null), null);
                        alertDialog$Builder.h(xo6.M0(2131745542, null), new mf(launchActivity, b5));
                    } else if (tL_langPackLanguage.strings_count == 0) {
                        alertDialog$Builder.a.V = xo6.M0(2131748681, null);
                        a0 = xo6.a0("LanguageUnknownCustomAlert", null, 2131748682, tL_langPackLanguage.name);
                        alertDialog$Builder.g(xo6.M0(2131747393, null), null);
                    } else {
                        alertDialog$Builder.a.V = xo6.M0(2131748683, null);
                        boolean z5 = tL_langPackLanguage.official;
                        String str6 = tL_langPackLanguage.name;
                        int i13 = tL_langPackLanguage.translated_count;
                        int i14 = tL_langPackLanguage.strings_count;
                        a0 = z5 ? xo6.a0("LanguageAlert", null, 2131748692, str6, Integer.valueOf((int) Math.ceil((i13 / i14) * 100.0f))) : xo6.a0("LanguageCustomAlert", null, 2131748689, str6, Integer.valueOf((int) Math.ceil((i13 / i14) * 100.0f)));
                        alertDialog$Builder.j(xo6.M0(2131752495, null), new n(tL_langPackLanguage, launchActivity, b4));
                        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cn.W2(a0));
                    int indexOf = TextUtils.indexOf((CharSequence) spannableStringBuilder, '[');
                    if (indexOf != -1) {
                        int i15 = indexOf + 1;
                        i = TextUtils.indexOf((CharSequence) spannableStringBuilder, ']', i15);
                        if (i != -1) {
                            spannableStringBuilder.delete(i, i + 1);
                            spannableStringBuilder.delete(indexOf, i15);
                        }
                    } else {
                        i = -1;
                    }
                    if (indexOf != -1 && i != -1) {
                        spannableStringBuilder.setSpan(new tj(tL_langPackLanguage.translations_url, alertDialog$Builder), indexOf, i - 1, 33);
                    }
                    TextView textView = new TextView(launchActivity);
                    textView.setText(spannableStringBuilder);
                    textView.setTextSize(1, 16.0f);
                    n9c.G(textView, l8c.e5, null);
                    n9c.C(textView, l8c.f5, null);
                    textView.setPadding(cn.M(23.0f), 0, cn.M(23.0f), 0);
                    textView.setMovementMethod(new ym((byte) 0));
                    n9c.X(textView, l8c.d5, null);
                    alertDialog$Builder.n(textView);
                    launchActivity.G0(alertDialog$Builder);
                    break;
                } else if (tL_error4 != null) {
                    if ("LANG_CODE_NOT_SUPPORTED".equals(tL_error4.text)) {
                        launchActivity.G0(el.K(launchActivity, null, xo6.M0(2131748680, null)));
                        break;
                    } else {
                        launchActivity.G0(el.K(launchActivity, null, xo6.M0(2131751028, null) + "\n" + tL_error4.text));
                        break;
                    }
                }
                break;
            case 9:
                ef efVar = (ef) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                x8 x8Var = (x8) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                String str7 = LaunchActivity.J1;
                try {
                    efVar.dismiss();
                } catch (Exception unused) {
                }
                if (!(tLObject5 instanceof TLRPC.TL_authorization)) {
                    cn.g3(new pc6(x8Var, tL_error5, b4));
                    break;
                }
                break;
            case 10:
                pi6 pi6Var = (pi6) this.b;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                pi6Var.H = false;
                pi6Var.P = tL_chatInviteExported.link;
                if (tL_error6 == null) {
                    TLRPC.TL_messages_chatInviteImporters tL_messages_chatInviteImporters = (TLRPC.TL_messages_chatInviteImporters) tLObject6;
                    ArrayList<TLRPC.User> arrayList13 = tL_chatInviteExported.importers;
                    if (arrayList13 == null) {
                        arrayList13 = new ArrayList<>(3);
                        tL_chatInviteExported.importers = arrayList13;
                    }
                    arrayList13.clear();
                    while (r12 < tL_messages_chatInviteImporters.users.size()) {
                        tL_chatInviteExported.importers.addAll(tL_messages_chatInviteImporters.users);
                        r12++;
                    }
                    pi6Var.e(tL_chatInviteExported.usage, tL_chatInviteExported.importers, true);
                    break;
                }
                break;
            case 11:
                kj6 kj6Var = (kj6) this.b;
                e eVar3 = (e) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.d;
                s53.e(eVar3.getContext(), kj6Var.b, userArr[0], (TLRPC.TL_requestPeerTypeCreateBot) this.e, true, new je5((Object) kj6Var, (Object) userArr, (byte) 11), eVar3.getResourceProvider(), kj6.d());
                break;
            case 12:
                ((hj6) this.b).H0((TLObject) this.d, (HashSet) this.c, (TLRPC.TL_error) this.e);
                break;
            case 13:
                sq6 sq6Var = (sq6) this.b;
                ArrayList arrayList14 = (ArrayList) this.c;
                ArrayList arrayList15 = (ArrayList) this.d;
                ArrayList arrayList16 = (ArrayList) this.e;
                sq6Var.getMessagesController().o4(arrayList14, true);
                sq6Var.getMessagesController().h4(arrayList15, true);
                Utilities.d.b(new oq6(sq6Var, arrayList16, r12));
                break;
            case 14:
                ab8 ab8Var = (ab8) this.b;
                View view = (View) this.c;
                EditText editText = (EditText) this.d;
                h10 h10Var = (h10) this.e;
                ab8Var.a(0.0f);
                view.setTag(R.id.timeout_callback, null);
                if (editText != null) {
                    editText.post(new pc6(editText, h10Var, (byte) 25));
                    break;
                }
                break;
            case 15:
                us6 us6Var = (us6) this.b;
                String str8 = (String) this.e;
                String str9 = (String) this.c;
                TLMethod_auth_recoverPassword tLMethod_auth_recoverPassword = (TLMethod_auth_recoverPassword) this.d;
                byte[] k1 = str8 != null ? cn.k1(str8) : null;
                ts6 ts6Var = new ts6(us6Var, str8, str9, r12);
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = us6Var.s.new_algo;
                if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                    if (str8 != null) {
                        tLMethod_auth_recoverPassword.new_settings.new_password_hash = eaa.b(k1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                        if (tLMethod_auth_recoverPassword.new_settings.new_password_hash == null) {
                            TLRPC.TL_error tL_error7 = new TLRPC.TL_error();
                            tL_error7.text = "ALGO_INVALID";
                            ts6Var.run(null, tL_error7);
                        }
                    }
                    i2 = ((e) us6Var.K).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(tLMethod_auth_recoverPassword, ts6Var, 10);
                    break;
                } else {
                    TLRPC.TL_error tL_error8 = new TLRPC.TL_error();
                    tL_error8.text = "PASSWORD_HASH_INVALID";
                    ts6Var.run(null, tL_error8);
                    break;
                }
            case 16:
                it6 it6Var = (it6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                String str10 = (String) this.e;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.d;
                ev6 ev6Var = it6Var.H;
                ev6Var.O1(false, true);
                it6Var.n = false;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    Bundle bundle = new Bundle();
                    bundle.putString("emailCode", str10);
                    bundle.putString("password", it6Var.h);
                    ev6Var.a2(9, true, bundle, false);
                    break;
                } else if (tL_error9 != null && !tL_error9.text.startsWith("CODE_INVALID")) {
                    if (tL_error9.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.z(tL_error9.text).intValue();
                        ev6Var.P1(xo6.M0(2131745629, null), xo6.a0("FloodWaitTime", null, 2131750604, intValue < 60 ? xo6.G(intValue, "Seconds", new Object[0]) : xo6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    } else {
                        ev6Var.P1(xo6.M0(2131745629, null), tL_error9.text);
                        break;
                    }
                } else {
                    it6Var.n(true);
                    break;
                }
                break;
            case 17:
                iu6 iu6Var = (iu6) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                ev6 ev6Var2 = iu6Var.y0;
                iu6Var.j0 = false;
                if (tL_error10 == null) {
                    iu6Var.u0 = bundle2;
                    if (tLObject8 instanceof TLRPC.TL_auth_sentCode) {
                        TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject8;
                        iu6Var.v0 = tL_auth_sentCode;
                        TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                        if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                            iu6Var.m0 = 17;
                        } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                            iu6Var.m0 = 16;
                        }
                        ev6Var2.F1(bundle2, tL_auth_sentCode, true);
                    } else if (tLObject8 instanceof TLRPC.TL_auth_sentCodePaymentRequired) {
                        TLRPC.TL_auth_sentCodePaymentRequired tL_auth_sentCodePaymentRequired = (TLRPC.TL_auth_sentCodePaymentRequired) tLObject8;
                        bundle2.putString("product", tL_auth_sentCodePaymentRequired.store_product);
                        bundle2.putString("phoneHash", tL_auth_sentCodePaymentRequired.phone_code_hash);
                        bundle2.putString("support_email_address", tL_auth_sentCodePaymentRequired.support_email_address);
                        bundle2.putString("support_email_subject", tL_auth_sentCodePaymentRequired.support_email_subject);
                        bundle2.putString("currency", tL_auth_sentCodePaymentRequired.currency);
                        bundle2.putInt("premium_days", tL_auth_sentCodePaymentRequired.premium_days);
                        bundle2.putLong("amount", tL_auth_sentCodePaymentRequired.amount);
                        ev6Var2.a2(18, true, bundle2, true);
                    }
                } else {
                    String str11 = tL_error10.text;
                    if (str11 != null) {
                        if (str11.contains("PHONE_NUMBER_INVALID")) {
                            ev6Var2.P1(xo6.M0(2131745629, null), xo6.M0(2131748818, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EMPTY") || tL_error10.text.contains("PHONE_CODE_INVALID")) {
                            ev6Var2.P1(xo6.M0(2131745629, null), xo6.M0(2131748822, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EXPIRED")) {
                            iu6Var.c(true);
                            ev6Var2.a2(0, true, null, true);
                            ev6Var2.P1(xo6.M0(2131745629, null), xo6.M0(2131751944, null));
                        } else if (tL_error10.text.startsWith("FLOOD_WAIT")) {
                            ev6Var2.P1(xo6.M0(2131745629, null), xo6.M0(2131750605, null));
                        } else if (tL_error10.code != -1000) {
                            ev6Var2.P1(xo6.M0(2131745629, null), xo6.M0(2131751028, null) + "\n" + tL_error10.text);
                        }
                    }
                }
                iu6Var.y(false);
                break;
            case 18:
                ((nu6) this.b).n((String) this.e, (String) this.c, (String) this.d);
                break;
            case 19:
                nu6 nu6Var = (nu6) this.b;
                b69 b69Var = (b69) this.c;
                lq3 lq3Var = (lq3) this.d;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.e;
                ev6 ev6Var3 = nu6Var.w;
                ev6Var3.e = true;
                yk0.h().c(b69Var.c, new gy(lq3Var, b3));
                yk0.h().h = new mu6(lq3Var, r12);
                yk0 h = yk0.h();
                Activity parentActivity = ev6Var3.getParentActivity();
                i3 = ((e) ev6Var3).currentAccount;
                k5 a = k5.a(i3);
                bm2 bm2Var = new bm2(b2, (boolean) r12);
                bm2Var.c0(b69Var);
                h.k(parentActivity, a, tL_inputStorePaymentAuthCode, Collections.singletonList(bm2Var.C()));
                break;
            case 20:
                dv6 dv6Var = (dv6) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                String str12 = (String) this.e;
                dv6Var.Q = false;
                ev6 ev6Var4 = dv6Var.m0;
                ev6Var4.b2(false, true);
                if (tL_error11 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject9;
                    if (TwoStepVerificationActivity.i0(password, true)) {
                        Bundle bundle3 = new Bundle();
                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                        password.serializeToStream(serializedData);
                        bundle3.putString("password", Utilities.f(serializedData.toByteArray()));
                        bundle3.putString("phoneFormated", str12);
                        ev6Var4.a2(6, true, bundle3, false);
                        break;
                    } else {
                        el.u0(ev6Var4.getParentActivity(), xo6.M0(2131743266, "UpdateAppAlert"), true);
                        break;
                    }
                } else {
                    ev6Var4.P1(xo6.M0(2131745629, null), tL_error11.text);
                    break;
                }
            case 21:
                f07 f07Var = (f07) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                boolean[] zArr2 = (boolean[]) this.e;
                zArr[0] = true;
                cn.r(f07Var.U);
                for (int i16 = 0; i16 < arrayList17.size(); i16++) {
                    ((TL_stories.StoryItem) arrayList17.get(i16)).pinned = zArr2[i16];
                }
                f07Var.getMessagesController().R1().q0(f07Var.e, arrayList17, false);
                break;
            case 22:
                try {
                    cn.g3(new xi5(this.b, (String) this.c, (Serializable) MediaController.getWaveform((String) this.e), this.d, (byte) 23));
                    break;
                } catch (Exception e4) {
                    tk4.g(e4, true);
                    return;
                }
            case 23:
                MediaController mediaController = (MediaController) this.b;
                String str13 = (String) this.e;
                byte[] bArr = (byte[]) this.c;
                fi7 fi7Var = (fi7) this.d;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                fi7 fi7Var2 = (fi7) mediaController.g0.remove(str13);
                if (fi7Var2 != null) {
                    int i17 = fi7Var2.K1;
                    if (bArr != null && fi7Var2.I0() != null) {
                        int i18 = 0;
                        while (true) {
                            if (i18 < fi7Var2.I0().attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = fi7Var2.I0().attributes.get(i18);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                    documentAttribute.waveform = bArr;
                                    documentAttribute.flags |= 4;
                                } else {
                                    i18++;
                                }
                            }
                        }
                        TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                        tL_messages_messages.messages.add(fi7Var2.k);
                        et7.a0(i17).l1(-1, 0, fi7Var.r1 ? 1 : 0, fi7.E0(fi7Var2.k), 0L, tL_messages_messages, false);
                        j38.f(i17).k(52, Long.valueOf(fi7.E0(fi7Var2.k)), yz6.r(fi7Var2));
                        break;
                    }
                }
                break;
            case 24:
                boolean[] zArr3 = (boolean[]) this.b;
                ef efVar2 = (ef) this.c;
                Uri uri = (Uri) this.d;
                io1 io1Var = (io1) this.e;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                zArr3[0] = true;
                try {
                    if (efVar2.isShowing()) {
                        efVar2.dismiss();
                    }
                } catch (Exception e5) {
                    tk4.g(e5, true);
                }
                if (uri != null) {
                    io1Var.a(uri);
                    break;
                }
                break;
            case 25:
                x57 x57Var = (x57) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                ArrayList arrayList18 = x57Var.K1;
                if (tL_error12 == null && (tLObject10 instanceof TLRPC.TL_messages_reactions)) {
                    TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject10;
                    arrayList18.clear();
                    arrayList18.addAll(tL_messages_reactions.reactions);
                    x57.X1(sharedPreferences, tL_messages_reactions.hash, tL_messages_reactions.reactions);
                    x57Var.getNotificationCenter().k(j38.n3, 0L);
                }
                x57Var.N1 = false;
                break;
            case 26:
                ((x57) this.b).e1(5, true, false, false, new se((boolean[]) this.c, (ArrayList[]) this.d, (n47) this.e, (byte) 27));
                break;
            case 27:
                x57 x57Var2 = (x57) this.b;
                String[] strArr = (String[]) this.c;
                u57 u57Var = (u57) this.d;
                ArrayList arrayList19 = (ArrayList) this.e;
                for (String str14 : strArr) {
                    if (x57Var2.F1.get(str14) != null) {
                        break;
                    }
                }
                u57Var.c(null, arrayList19);
                break;
            case 28:
                a();
                break;
            default:
                ib7 ib7Var = (ib7) this.b;
                ev9 ev9Var = (ev9) this.c;
                try {
                    ev9Var.m(ib7Var.b((ha7) this.d, (xs6) this.e));
                    break;
                } catch (RuntimeException e6) {
                    ev9Var.l(e6);
                }
        }
    }

    public /* synthetic */ xi5(it6 it6Var, TLObject tLObject, String str, TLRPC.TL_error tL_error) {
        this.a = (byte) 16;
        this.b = it6Var;
        this.c = tLObject;
        this.e = str;
        this.d = tL_error;
    }

    public /* synthetic */ xi5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ xi5(Object obj, String str, Serializable serializable, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.e = str;
        this.c = serializable;
        this.d = obj2;
    }

    public /* synthetic */ xi5(String str, ArrayList arrayList, ArrayList arrayList2, hia hiaVar) {
        this.a = (byte) 28;
        this.e = str;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = hiaVar;
    }
}
