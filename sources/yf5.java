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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yf5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ yf5(lg5 lg5Var, f71 f71Var, int[] iArr, f71 f71Var2) {
        this.a = (byte) 0;
        this.b = lg5Var;
        this.c = f71Var;
        this.e = iArr;
        this.d = f71Var2;
    }

    private final void a() {
        l47 l47Var = (l47) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        SharedPreferences sharedPreferences = (SharedPreferences) this.e;
        ArrayList arrayList = l47Var.K1;
        if (tL_error == null && (tLObject instanceof TLRPC.TL_messages_reactions)) {
            TLRPC.TL_messages_reactions tL_messages_reactions = (TLRPC.TL_messages_reactions) tLObject;
            arrayList.clear();
            arrayList.addAll(tL_messages_reactions.reactions);
            l47.W1(sharedPreferences, tL_messages_reactions.hash, tL_messages_reactions.reactions);
            l47Var.getNotificationCenter().k(v18.k3, 0L);
        }
        l47Var.N1 = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:282:0x0867, code lost:
    
        if (muc.z(r13) != false) goto L240;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        boolean z2;
        boolean z3;
        int b;
        cu6 cu6Var;
        ArrayList arrayList;
        boolean z4;
        cu6 cu6Var2;
        String a0;
        int i;
        int i2;
        int i3;
        byte b2 = 9;
        byte b3 = 10;
        byte b4 = 2;
        byte b5 = 1;
        byte b6 = 0;
        switch (this.a) {
            case 0:
                lg5 lg5Var = (lg5) this.b;
                f71 f71Var = (f71) this.c;
                int[] iArr = (int[]) this.e;
                f71 f71Var2 = (f71) this.d;
                boolean a = lg5Var.a();
                f71Var.setText(on6.M0(iArr[0] == 2 ? 2131742423 : 2131742684, null));
                if (!a && !lg5Var.d) {
                    int i4 = iArr[0];
                    z = true;
                    if (i4 == 1 || i4 == 2) {
                        z2 = true;
                        f71Var.setEnabled(z2);
                        f71Var2.setEnabled((!a || lg5Var.d) ? false : z);
                        break;
                    }
                } else {
                    z = true;
                }
                z2 = false;
                f71Var.setEnabled(z2);
                f71Var2.setEnabled((!a || lg5Var.d) ? false : z);
                break;
            case 1:
                rk5 rk5Var = (rk5) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                TLRPC.InputPeer inputPeer = (TLRPC.InputPeer) this.d;
                TL_update.TL_updateGroupCall tL_updateGroupCall = (TL_update.TL_updateGroupCall) this.e;
                k5 k5Var = rk5Var.m1;
                bg2 bg2Var = new bg2();
                rk5Var.S2 = bg2Var;
                bg2Var.b = new TLRPC.TL_groupCall();
                bg2 bg2Var2 = rk5Var.S2;
                TLRPC.GroupCall groupCall = bg2Var2.b;
                groupCall.participants_count = 0;
                groupCall.version = 1;
                groupCall.can_start_video = true;
                groupCall.can_change_join_muted = true;
                bg2Var2.c = chat == null ? 0L : chat.id;
                groupCall.schedule_date = rk5Var.b4;
                groupCall.flags |= 128;
                bg2Var2.C = k5Var;
                bg2Var2.y(inputPeer);
                bg2 bg2Var3 = rk5Var.S2;
                TLRPC.GroupCall groupCall2 = bg2Var3.b;
                TLRPC.GroupCall groupCall3 = tL_updateGroupCall.call;
                groupCall2.access_hash = groupCall3.access_hash;
                groupCall2.id = groupCall3.id;
                bg2Var3.f();
                xk5 xk5Var = rk5Var.g4;
                bg2 bg2Var4 = rk5Var.S2;
                xk5Var.c = bg2Var4;
                rk5Var.S3.setGroupCall(bg2Var4);
                ym5 ym5Var = rk5Var.f4;
                bg2 bg2Var5 = rk5Var.S2;
                ym5Var.c = bg2Var5;
                rk5Var.U1.J0(k5Var.a, bg2Var5.h(false));
                ep7 s1 = ep7.s1(k5Var.a);
                bg2 bg2Var6 = rk5Var.S2;
                s1.i4(bg2Var6.c, bg2Var6);
                break;
            case 2:
                rk5 rk5Var2 = (rk5) this.b;
                HashSet hashSet = (HashSet) this.c;
                bg2 bg2Var7 = (bg2) this.d;
                String str = (String) this.e;
                rk5Var2.getClass();
                TL_account.getRequirementsToContact getrequirementstocontact = new TL_account.getRequirementsToContact();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Long l = (Long) it.next();
                    long longValue = l.longValue();
                    if (bg2Var7 != null) {
                        bg2Var7.u(longValue);
                    }
                    arrayList2.add(ep7.s1(rk5Var2.a).X1(l));
                    ArrayList<TLRPC.InputUser> arrayList5 = getrequirementstocontact.id;
                    ep7 s12 = ep7.s1(rk5Var2.a);
                    arrayList5.add(s12.q1(s12.X1(l)));
                }
                q65 q65Var = new q65((Object) rk5Var2, (Object) arrayList2, (Object) arrayList3, (Object) arrayList4, (Object) str, (byte) 6);
                if (ztc.h(rk5Var2.a).p()) {
                    q65Var.run();
                    break;
                } else {
                    ConnectionsManager.getInstance(rk5Var2.a).sendRequest(getrequirementstocontact, new sh5(arrayList2, arrayList3, q65Var, (byte) 0));
                    break;
                }
            case 3:
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                q65 q65Var2 = (q65) this.e;
                if (tLObject instanceof Vector) {
                    Vector vector = (Vector) tLObject;
                    for (int i5 = 0; i5 < Math.min(arrayList6.size(), vector.objects.size()); i5++) {
                        if (vector.objects.get(i5) instanceof TL_account.requirementToContactPremium) {
                            arrayList7.add(Long.valueOf(((TLRPC.User) arrayList6.get(i5)).id));
                        }
                    }
                }
                q65Var2.run();
                break;
            case 4:
                bk5 bk5Var = (bk5) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                String str2 = (String) this.e;
                rk5 rk5Var3 = bk5Var.f;
                k5 k5Var2 = rk5Var3.m1;
                oi5 oi5Var = rk5Var3.k1;
                qy5 qy5Var = bk5Var.d;
                if (qy5Var != null) {
                    oi5Var.O0 = qy5Var;
                    oi5Var.u1 = null;
                    oi5Var.v1 = null;
                    bk5Var.d = null;
                }
                if (tL_error == null) {
                    ep7 s13 = ep7.s1(k5Var2.a);
                    int i6 = k5Var2.a;
                    int i7 = k5Var2.a;
                    TLRPC.User X1 = s13.X1(Long.valueOf(ztc.h(i6).e()));
                    if (X1 == null) {
                        X1 = ztc.h(i7).f();
                        if (X1 != null) {
                            ep7.s1(i7).j4(X1, false, false);
                        }
                    } else {
                        ztc.h(i7).v(X1);
                    }
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject2;
                    ArrayList<TLRPC.PhotoSize> arrayList8 = tL_photos_photo.photo.sizes;
                    TLRPC.PhotoSize x = kj4.x(arrayList8, v18.f2, false, null, false);
                    TLRPC.PhotoSize x2 = kj4.x(arrayList8, 800, false, null, false);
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
                    if (x == null || bk5Var.c == null) {
                        z3 = true;
                    } else {
                        kj4.H(rk5Var3.a);
                        File L = kj4.L(x, null, true, true);
                        kj4.H(rk5Var3.a);
                        kj4.L(bk5Var.c, null, true, true).renameTo(L);
                        StringBuilder sb = new StringBuilder();
                        sb.append(bk5Var.c.volume_id);
                        sb.append("_");
                        String h = cyb.h(sb, bk5Var.c.local_id, "@50_50");
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(x.location.volume_id);
                        sb2.append("_");
                        z3 = true;
                        py5.z().P(h, cyb.h(sb2, x.location.local_id, "@50_50"), qy5.l(rk5Var3.a, 1, X1));
                    }
                    if (x2 != null && bk5Var.b != null) {
                        kj4.H(rk5Var3.a);
                        File L2 = kj4.L(x2, null, z3, z3);
                        kj4.H(rk5Var3.a);
                        kj4.L(bk5Var.b, null, z3, z3).renameTo(L2);
                    }
                    if (videoSize != null && str2 != null) {
                        kj4.H(rk5Var3.a);
                        new File(str2).renameTo(kj4.L(videoSize, "mp4", z3, z3));
                    }
                    ep7.s1(i7).U0(X1.id).f();
                    ArrayList arrayList9 = new ArrayList();
                    arrayList9.add(X1);
                    sr7.a0(i7).q1(arrayList9, null, false, true);
                    TLRPC.User X12 = ep7.s1(i7).X1(Long.valueOf(bk5Var.e));
                    qy5 l2 = qy5.l(i7, 0, X12);
                    qy5 l3 = qy5.l(i7, 1, X12);
                    if (qy5.e(bk5Var.b) == null) {
                        l3 = qy5.e(bk5Var.c);
                    }
                    oi5Var.setCreateThumbFromParent(false);
                    oi5Var.H(null, l2, l3, true);
                    bk5Var.c = null;
                    bk5Var.b = null;
                    cm.Y3(rk5Var3.I1);
                    bk5Var.a(1.0f);
                }
                v18 f = v18.f(k5Var2.a);
                int i8 = ep7.z5;
                f.k(2, Integer.valueOf(ep7.z5));
                v18.f(k5Var2.a).k(49, new Object[0]);
                ztc.h(k5Var2.a).u(true);
                break;
            case 5:
                ((co5) this.b).k0((ArrayList) this.c, (ArrayList) this.d, (CountDownLatch) this.e);
                break;
            case 6:
                qo5 qo5Var = (qo5) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                String str3 = (String) this.e;
                qo5Var.d = arrayList10;
                qo5Var.e = arrayList11;
                qo5Var.f();
                ro5 ro5Var = qo5Var.r;
                ro5Var.b.d.setVisibility(8);
                ro5Var.b.e.setText(on6.a0(null, null, 2131752076, str3));
                ro5Var.b.e(false, true);
                break;
            case 7:
                wo5 wo5Var = (wo5) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_channels_getParticipants tL_channels_getParticipants = (TLRPC.TL_channels_getParticipants) this.e;
                rkb rkbVar = wo5Var.s1;
                cu6 cu6Var3 = wo5Var.T1;
                cu6 cu6Var4 = wo5Var.U1;
                ArrayList arrayList12 = wo5Var.Q1;
                if (tL_error2 == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject3;
                    ep7.s1(wo5Var.a).k4(tL_channels_channelParticipants.users, false);
                    ep7.s1(wo5Var.a).d4(tL_channels_channelParticipants.chats, false);
                    long e = ztc.h(wo5Var.a).e();
                    int i9 = 0;
                    while (true) {
                        if (i9 < tL_channels_channelParticipants.participants.size()) {
                            if (ug7.C1(tL_channels_channelParticipants.participants.get(i9).peer) == e) {
                                tL_channels_channelParticipants.participants.remove(i9);
                            } else {
                                i9++;
                            }
                        }
                    }
                    wo5Var.N1--;
                    if (tL_channels_getParticipants.filter instanceof TLRPC.TL_channelParticipantsContacts) {
                        arrayList = wo5Var.R1;
                        cu6Var = cu6Var4;
                    } else {
                        cu6Var = cu6Var3;
                        arrayList = arrayList12;
                    }
                    arrayList.clear();
                    arrayList.addAll(tL_channels_channelParticipants.participants);
                    int size = tL_channels_channelParticipants.participants.size();
                    for (int i10 = 0; i10 < size; i10++) {
                        TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i10);
                        cu6Var.k(ug7.C1(channelParticipant.peer), channelParticipant);
                    }
                    int size2 = arrayList12.size();
                    int i11 = 0;
                    while (i11 < size2) {
                        long C1 = ug7.C1(((TLRPC.ChannelParticipant) arrayList12.get(i11)).peer);
                        boolean z5 = cu6Var4.f(C1) != null || ((cu6Var2 = wo5Var.X1) != null && cu6Var2.h(C1) >= 0);
                        TLRPC.User X13 = ep7.s1(wo5Var.a).X1(Long.valueOf(C1));
                        if (X13 == null || !X13.bot) {
                            z4 = z5;
                            break;
                        }
                        z4 = true;
                        if (z4) {
                            arrayList12.remove(i11);
                            cu6Var3.l(C1);
                            i11--;
                            size2--;
                        }
                        i11++;
                    }
                    try {
                        if (wo5Var.P1.participants_count <= 200) {
                            Collections.sort(arrayList, new si2(wo5Var, ConnectionsManager.getInstance(wo5Var.a).getCurrentTime(), b5));
                        }
                    } catch (Exception e2) {
                        pj4.g(e2, true);
                    }
                }
                if (wo5Var.N1 <= 0) {
                    wo5Var.V1 = false;
                    wo5Var.W1 = true;
                    if (wo5Var.j2 == 1) {
                        b = 1;
                    } else {
                        an9 an9Var = wo5Var.o1;
                        b = an9Var != null ? an9Var.b() - 1 : 0;
                    }
                    wo5Var.E0(b);
                    if (arrayList12.isEmpty()) {
                        wo5Var.a2 = true;
                        wo5Var.H0();
                    }
                }
                wo5Var.J0();
                an9 an9Var2 = wo5Var.o1;
                if (an9Var2 != null) {
                    an9Var2.f();
                    if (rkbVar != null && wo5Var.o1.b() == 0 && wo5Var.W1) {
                        rkbVar.e(false, true);
                        break;
                    }
                }
                break;
            case 8:
                ((py5) this.b).P((String) this.c, (String) this.d, (qy5) this.e);
                break;
            case 9:
                d86 d86Var = (d86) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = d86Var.m1;
                if (eVar != null && eVar.getParentActivity() != null) {
                    if (tL_error3 != null) {
                        "USER_ALREADY_PARTICIPANT".equals(tL_error3.text);
                        ek.c0(d86Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                        break;
                    } else if (updates != null && !updates.chats.isEmpty()) {
                        TLRPC.Chat chat2 = updates.chats.get(0);
                        chat2.left = false;
                        chat2.kicked = false;
                        ep7.s1(d86Var.a).k4(updates.users, false);
                        ep7.s1(d86Var.a).d4(updates.chats, false);
                        long j = chat2.id;
                        boolean z6 = !dg2.V(chat2);
                        Bundle i12 = ny6.i(j, "chat_id");
                        ep7 s14 = ep7.s1(d86Var.a);
                        e eVar2 = d86Var.m1;
                        if (s14.C(i12, eVar2, null, null)) {
                            eVar2.presentFragment(new c86(d86Var, i12, z6, j), eVar2 instanceof zw1);
                            break;
                        }
                    }
                }
                break;
            case 10:
                ee eeVar = (ee) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                x8 x8Var = (x8) this.d;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                String str4 = LaunchActivity.G1;
                try {
                    eeVar.dismiss();
                } catch (Exception unused) {
                }
                if (!(tLObject4 instanceof TLRPC.TL_authorization)) {
                    cm.f3(new xb6(x8Var, tL_error4, b5));
                    break;
                }
                break;
            case 11:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                xb6 xb6Var = (xb6) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                String str5 = LaunchActivity.G1;
                try {
                    xb6Var.run();
                } catch (Exception e3) {
                    pj4.g(e3, true);
                }
                if (tLObject5 instanceof TLRPC.TL_langPackLanguage) {
                    TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) tLObject5;
                    Pattern pattern = ek.a;
                    tL_langPackLanguage.lang_code = tL_langPackLanguage.lang_code.replace('-', '_').toLowerCase();
                    tL_langPackLanguage.plural_code = tL_langPackLanguage.plural_code.replace('-', '_').toLowerCase();
                    String str6 = tL_langPackLanguage.base_lang_code;
                    if (str6 != null) {
                        tL_langPackLanguage.base_lang_code = str6.replace('-', '_').toLowerCase();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                    if (on6.D0().B.c.equals(tL_langPackLanguage.lang_code)) {
                        alertDialog$Builder.a.V = on6.M0(2131748739, null);
                        a0 = on6.a0("LanguageSame", null, 2131748730, tL_langPackLanguage.name);
                        alertDialog$Builder.g(on6.M0(2131747437, null), null);
                        alertDialog$Builder.h(on6.M0(2131745587, null), new le(launchActivity, b5));
                    } else if (tL_langPackLanguage.strings_count == 0) {
                        alertDialog$Builder.a.V = on6.M0(2131748727, null);
                        a0 = on6.a0("LanguageUnknownCustomAlert", null, 2131748728, tL_langPackLanguage.name);
                        alertDialog$Builder.g(on6.M0(2131747437, null), null);
                    } else {
                        alertDialog$Builder.a.V = on6.M0(2131748729, null);
                        boolean z7 = tL_langPackLanguage.official;
                        String str7 = tL_langPackLanguage.name;
                        int i13 = tL_langPackLanguage.translated_count;
                        int i14 = tL_langPackLanguage.strings_count;
                        a0 = z7 ? on6.a0("LanguageAlert", null, 2131748738, str7, Integer.valueOf((int) Math.ceil((i13 / i14) * 100.0f))) : on6.a0("LanguageCustomAlert", null, 2131748735, str7, Integer.valueOf((int) Math.ceil((i13 / i14) * 100.0f)));
                        alertDialog$Builder.j(on6.M0(2131752527, null), new n(tL_langPackLanguage, launchActivity, b4));
                        alertDialog$Builder.g(on6.M0(2131752564, null), null);
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(cm.V2(a0));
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
                        spannableStringBuilder.setSpan(new ti(tL_langPackLanguage.translations_url, alertDialog$Builder), indexOf, i - 1, 33);
                    }
                    TextView textView = new TextView(launchActivity);
                    textView.setText(spannableStringBuilder);
                    textView.setTextSize(1, 16.0f);
                    m7c.G(textView, j6c.e5, null);
                    m7c.C(textView, j6c.f5, null);
                    textView.setPadding(cm.M(23.0f), 0, cm.M(23.0f), 0);
                    textView.setMovementMethod(new yl((byte) 0));
                    m7c.X(textView, j6c.d5, null);
                    alertDialog$Builder.n(textView);
                    launchActivity.F0(alertDialog$Builder);
                    break;
                } else if (tL_error5 != null) {
                    if ("LANG_CODE_NOT_SUPPORTED".equals(tL_error5.text)) {
                        launchActivity.F0(ek.K(launchActivity, null, on6.M0(2131748726, null)));
                        break;
                    } else {
                        launchActivity.F0(ek.K(launchActivity, null, on6.M0(2131751064, null) + "\n" + tL_error5.text));
                        break;
                    }
                }
                break;
            case 12:
                gh6 gh6Var = (gh6) this.b;
                TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) this.c;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.d;
                TLObject tLObject6 = (TLObject) this.e;
                gh6Var.H = false;
                gh6Var.P = tL_chatInviteExported.link;
                if (tL_error6 == null) {
                    TLRPC.TL_messages_chatInviteImporters tL_messages_chatInviteImporters = (TLRPC.TL_messages_chatInviteImporters) tLObject6;
                    ArrayList<TLRPC.User> arrayList13 = tL_chatInviteExported.importers;
                    if (arrayList13 == null) {
                        arrayList13 = new ArrayList<>(3);
                        tL_chatInviteExported.importers = arrayList13;
                    }
                    arrayList13.clear();
                    while (b6 < tL_messages_chatInviteImporters.users.size()) {
                        tL_chatInviteExported.importers.addAll(tL_messages_chatInviteImporters.users);
                        b6++;
                    }
                    gh6Var.e(tL_chatInviteExported.usage, tL_chatInviteExported.importers, true);
                    break;
                }
                break;
            case 13:
                bi6 bi6Var = (bi6) this.b;
                e eVar3 = (e) this.c;
                TLRPC.User[] userArr = (TLRPC.User[]) this.d;
                q43.e(eVar3.getContext(), bi6Var.b, userArr[0], (TLRPC.TL_requestPeerTypeCreateBot) this.e, true, new cd5(bi6Var, userArr, b2), eVar3.getResourceProvider(), bi6.d());
                break;
            case 14:
                ((yh6) this.b).H0((TLObject) this.c, (HashSet) this.d, (TLRPC.TL_error) this.e);
                break;
            case 15:
                jp6 jp6Var = (jp6) this.b;
                ArrayList arrayList14 = (ArrayList) this.c;
                ArrayList arrayList15 = (ArrayList) this.d;
                ArrayList arrayList16 = (ArrayList) this.e;
                jp6Var.getMessagesController().k4(arrayList14, true);
                jp6Var.getMessagesController().d4(arrayList15, true);
                Utilities.d.b(new fp6(jp6Var, arrayList16, b6));
                break;
            case 16:
                l98 l98Var = (l98) this.b;
                View view = (View) this.c;
                EditText editText = (EditText) this.d;
                h00 h00Var = (h00) this.e;
                l98Var.a(0.0f);
                view.setTag(R.id.timeout_callback, null);
                if (editText != null) {
                    editText.post(new xb6(editText, h00Var, (byte) 23));
                    break;
                }
                break;
            case 17:
                kr6 kr6Var = (kr6) this.b;
                String str8 = (String) this.c;
                String str9 = (String) this.d;
                TLRPC.TL_auth_recoverPassword tL_auth_recoverPassword = (TLRPC.TL_auth_recoverPassword) this.e;
                byte[] j1 = str8 != null ? cm.j1(str8) : null;
                jr6 jr6Var = new jr6(kr6Var, str8, str9, b6);
                TLRPC.PasswordKdfAlgo passwordKdfAlgo = kr6Var.s.new_algo;
                if (passwordKdfAlgo instanceof TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) {
                    if (str8 != null) {
                        tL_auth_recoverPassword.new_settings.new_password_hash = q8a.b(j1, (TLRPC.TL_passwordKdfAlgoSHA256SHA256PBKDF2HMACSHA512iter100000SHA256ModPow) passwordKdfAlgo);
                        if (tL_auth_recoverPassword.new_settings.new_password_hash == null) {
                            TLRPC.TL_error tL_error7 = new TLRPC.TL_error();
                            tL_error7.text = "ALGO_INVALID";
                            jr6Var.run(null, tL_error7);
                        }
                    }
                    i2 = ((e) kr6Var.K).currentAccount;
                    ConnectionsManager.getInstance(i2).sendRequest(tL_auth_recoverPassword, jr6Var, 10);
                    break;
                } else {
                    TLRPC.TL_error tL_error8 = new TLRPC.TL_error();
                    tL_error8.text = "PASSWORD_HASH_INVALID";
                    jr6Var.run(null, tL_error8);
                    break;
                }
            case 18:
                yr6 yr6Var = (yr6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                String str10 = (String) this.d;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.e;
                ut6 ut6Var = yr6Var.H;
                ut6Var.G1(false, true);
                yr6Var.n = false;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    Bundle bundle = new Bundle();
                    bundle.putString("emailCode", str10);
                    bundle.putString("password", yr6Var.h);
                    ut6Var.S1(9, true, bundle, false);
                    break;
                } else if (tL_error9 != null && !tL_error9.text.startsWith("CODE_INVALID")) {
                    if (tL_error9.text.startsWith("FLOOD_WAIT")) {
                        int intValue = Utilities.z(tL_error9.text).intValue();
                        ut6Var.H1(on6.M0(2131745674, null), on6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? on6.G(intValue, "Seconds", new Object[0]) : on6.G(intValue / 60, "Minutes", new Object[0])));
                        break;
                    } else {
                        ut6Var.H1(on6.M0(2131745674, null), tL_error9.text);
                        break;
                    }
                } else {
                    yr6Var.n(true);
                    break;
                }
                break;
            case 19:
                ys6 ys6Var = (ys6) this.b;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLObject tLObject8 = (TLObject) this.e;
                ut6 ut6Var2 = ys6Var.y0;
                ys6Var.j0 = false;
                if (tL_error10 == null) {
                    ys6Var.u0 = bundle2;
                    if (tLObject8 instanceof TLRPC.TL_auth_sentCode) {
                        TLRPC.TL_auth_sentCode tL_auth_sentCode = (TLRPC.TL_auth_sentCode) tLObject8;
                        ys6Var.v0 = tL_auth_sentCode;
                        TLRPC.auth_SentCodeType auth_sentcodetype = tL_auth_sentCode.type;
                        if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsPhrase) {
                            ys6Var.m0 = 17;
                        } else if (auth_sentcodetype instanceof TLRPC.TL_auth_sentCodeTypeSmsWord) {
                            ys6Var.m0 = 16;
                        }
                        ut6Var2.y1(bundle2, tL_auth_sentCode, true);
                    } else if (tLObject8 instanceof TLRPC.TL_auth_sentCodePaymentRequired) {
                        TLRPC.TL_auth_sentCodePaymentRequired tL_auth_sentCodePaymentRequired = (TLRPC.TL_auth_sentCodePaymentRequired) tLObject8;
                        bundle2.putString("product", tL_auth_sentCodePaymentRequired.store_product);
                        bundle2.putString("phoneHash", tL_auth_sentCodePaymentRequired.phone_code_hash);
                        bundle2.putString("support_email_address", tL_auth_sentCodePaymentRequired.support_email_address);
                        bundle2.putString("support_email_subject", tL_auth_sentCodePaymentRequired.support_email_subject);
                        bundle2.putString("currency", tL_auth_sentCodePaymentRequired.currency);
                        bundle2.putInt("premium_days", tL_auth_sentCodePaymentRequired.premium_days);
                        bundle2.putLong("amount", tL_auth_sentCodePaymentRequired.amount);
                        ut6Var2.S1(18, true, bundle2, true);
                    }
                } else {
                    String str11 = tL_error10.text;
                    if (str11 != null) {
                        if (str11.contains("PHONE_NUMBER_INVALID")) {
                            ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131748864, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EMPTY") || tL_error10.text.contains("PHONE_CODE_INVALID")) {
                            ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131748868, null));
                        } else if (tL_error10.text.contains("PHONE_CODE_EXPIRED")) {
                            ys6Var.c(true);
                            ut6Var2.S1(0, true, null, true);
                            ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131751980, null));
                        } else if (tL_error10.text.startsWith("FLOOD_WAIT")) {
                            ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131750641, null));
                        } else if (tL_error10.code != -1000) {
                            ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131751064, null) + "\n" + tL_error10.text);
                        }
                    }
                }
                ys6Var.x(false);
                break;
            case 20:
                ((dt6) this.b).n((String) this.c, (String) this.d, (String) this.e);
                break;
            case 21:
                dt6 dt6Var = (dt6) this.b;
                n49 n49Var = (n49) this.c;
                gp3 gp3Var = (gp3) this.d;
                TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.e;
                ut6 ut6Var3 = dt6Var.w;
                ut6Var3.e = true;
                yj0.h().c(n49Var.c, new fx(gp3Var, b3));
                yj0.h().h = new ct6(gp3Var, b6);
                yj0 h2 = yj0.h();
                Activity parentActivity = ut6Var3.getParentActivity();
                i3 = ((e) ut6Var3).currentAccount;
                k5 a2 = k5.a(i3);
                o97 o97Var = new o97();
                o97Var.W(n49Var);
                h2.k(parentActivity, a2, tL_inputStorePaymentAuthCode, Collections.singletonList(o97Var.o()));
                break;
            case 22:
                tt6 tt6Var = (tt6) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                String str12 = (String) this.e;
                tt6Var.Q = false;
                ut6 ut6Var4 = tt6Var.k0;
                ut6Var4.T1(false, true);
                if (tL_error11 == null) {
                    TL_account.Password password = (TL_account.Password) tLObject9;
                    if (TwoStepVerificationActivity.i0(password, true)) {
                        Bundle bundle3 = new Bundle();
                        SerializedData serializedData = new SerializedData(password.getObjectSize());
                        password.serializeToStream(serializedData);
                        bundle3.putString("password", Utilities.f(serializedData.toByteArray()));
                        bundle3.putString("phoneFormated", str12);
                        ut6Var4.S1(6, true, bundle3, false);
                        break;
                    } else {
                        ek.u0(ut6Var4.getParentActivity(), on6.M0(2131743342, "UpdateAppAlert"), true);
                        break;
                    }
                } else {
                    ut6Var4.H1(on6.M0(2131745674, null), tL_error11.text);
                    break;
                }
            case 23:
                uy6 uy6Var = (uy6) this.b;
                boolean[] zArr = (boolean[]) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                boolean[] zArr2 = (boolean[]) this.e;
                zArr[0] = true;
                cm.r(uy6Var.U);
                for (int i16 = 0; i16 < arrayList17.size(); i16++) {
                    ((TL_stories.StoryItem) arrayList17.get(i16)).pinned = zArr2[i16];
                }
                uy6Var.getMessagesController().O1().q0(uy6Var.e, arrayList17, false);
                break;
            case 24:
                try {
                    cm.f3(new yf5((MediaController) this.b, (String) this.d, MediaController.getWaveform((String) this.c), (ug7) this.e, (byte) 25));
                    break;
                } catch (Exception e4) {
                    pj4.g(e4, true);
                    return;
                }
            case 25:
                MediaController mediaController = (MediaController) this.b;
                String str13 = (String) this.c;
                byte[] bArr = (byte[]) this.d;
                ug7 ug7Var = (ug7) this.e;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                ug7 ug7Var2 = (ug7) mediaController.g0.remove(str13);
                if (ug7Var2 != null) {
                    int i17 = ug7Var2.K1;
                    if (bArr != null && ug7Var2.F0() != null) {
                        int i18 = 0;
                        while (true) {
                            if (i18 < ug7Var2.F0().attributes.size()) {
                                TLRPC.DocumentAttribute documentAttribute = ug7Var2.F0().attributes.get(i18);
                                if (documentAttribute instanceof TLRPC.TL_documentAttributeAudio) {
                                    documentAttribute.waveform = bArr;
                                    documentAttribute.flags |= 4;
                                } else {
                                    i18++;
                                }
                            }
                        }
                        TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
                        tL_messages_messages.messages.add(ug7Var2.k);
                        sr7.a0(i17).l1(-1, 0, ug7Var.r1 ? 1 : 0, ug7.B0(ug7Var2.k), 0L, tL_messages_messages, false);
                        v18.f(i17).k(52, Long.valueOf(ug7.B0(ug7Var2.k)), ny6.r(ug7Var2));
                        break;
                    }
                }
                break;
            case 26:
                boolean[] zArr3 = (boolean[]) this.b;
                ee eeVar2 = (ee) this.c;
                Uri uri = (Uri) this.d;
                kn1 kn1Var = (kn1) this.e;
                ConcurrentHashMap concurrentHashMap2 = MediaController.N1;
                zArr3[0] = true;
                try {
                    if (eeVar2.isShowing()) {
                        eeVar2.dismiss();
                    }
                } catch (Exception e5) {
                    pj4.g(e5, true);
                }
                if (uri != null) {
                    kn1Var.a(uri);
                    break;
                }
                break;
            case 27:
                a();
                break;
            case 28:
                ((l47) this.b).d1(5, true, false, false, new sd((boolean[]) this.c, (ArrayList[]) this.d, (e37) this.e, (byte) 27));
                break;
            default:
                l47 l47Var = (l47) this.b;
                String[] strArr = (String[]) this.c;
                i47 i47Var = (i47) this.d;
                ArrayList arrayList18 = (ArrayList) this.e;
                for (String str14 : strArr) {
                    if (l47Var.F1.get(str14) != null) {
                        break;
                    }
                }
                i47Var.c(null, arrayList18);
                break;
        }
    }

    public /* synthetic */ yf5(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
