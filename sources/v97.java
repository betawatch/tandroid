// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.concurrent.CountDownLatch;
import org.json.JSONObject;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.camera.CameraSession;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class v97 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ v97(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        rd7 rd7Var;
        ztd ztdVar;
        boolean z;
        w8d w8dVar;
        int i;
        int i2;
        sw0 sw0Var;
        byte b = this.a;
        xfb xfbVar = xfb.b;
        w8d w8dVar2 = null;
        boolean z2 = false;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                rd7 rd7Var2 = (rd7) obj4;
                ztd ztdVar2 = (ztd) obj3;
                xj6 xj6Var = (xj6) obj2;
                xj6 xj6Var2 = (xj6) obj;
                if (ztdVar2.new_messages.isEmpty() && ztdVar2.new_encrypted_messages.isEmpty()) {
                    rd7Var = rd7Var2;
                    ztdVar = ztdVar2;
                } else {
                    xj6 xj6Var3 = new xj6();
                    for (int i3 = 0; i3 < ztdVar2.new_encrypted_messages.size(); i3++) {
                        ArrayList g = rd7Var2.getSecretChatHelper().g(ztdVar2.new_encrypted_messages.get(i3));
                        if (g != null && !g.isEmpty()) {
                            ztdVar2.new_messages.addAll(g);
                        }
                    }
                    uo5.T(ztdVar2.new_messages);
                    ArrayList arrayList = new ArrayList();
                    long e = rd7Var2.getUserConfig().e();
                    int i4 = 0;
                    while (i4 < ztdVar2.new_messages.size()) {
                        a9c a9cVar = ztdVar2.new_messages.get(i4);
                        if (!(a9cVar instanceof mgc)) {
                            n57.E0(a9cVar);
                            if (pth.B(a9cVar.dialog_id)) {
                                z = z2;
                            } else {
                                b9c b9cVar = a9cVar.action;
                                if ((b9cVar instanceof r9c) && (w8dVar = (w8d) xj6Var.f(b9cVar.user_id)) != null && w8dVar.bot) {
                                    a9cVar.reply_markup = new wqc();
                                    a9cVar.flags |= 64;
                                }
                                b9c b9cVar2 = a9cVar.action;
                                if ((b9cVar2 instanceof z9c) || (b9cVar2 instanceof j9c)) {
                                    z = z2;
                                    a9cVar.unread = z;
                                    a9cVar.media_unread = z;
                                } else {
                                    ConcurrentHashMap concurrentHashMap = a9cVar.out ? rd7Var2.V : rd7Var2.U;
                                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(a9cVar.dialog_id));
                                    if (num == null) {
                                        num = Integer.valueOf(rd7Var2.getMessagesStorage().W(a9cVar.dialog_id, a9cVar.out));
                                        concurrentHashMap.put(Long.valueOf(a9cVar.dialog_id), num);
                                    }
                                    a9cVar.unread = num.intValue() < a9cVar.id;
                                    z = false;
                                }
                            }
                            long j = a9cVar.dialog_id;
                            if (j == e) {
                                a9cVar.unread = z;
                                a9cVar.media_unread = z;
                                a9cVar.out = true;
                            }
                            boolean contains = rd7Var2.q0.contains(Long.valueOf(j));
                            n57 n57Var = new n57(rd7Var2.currentAccount, a9cVar, xj6Var, xj6Var2, contains, contains);
                            a9c a9cVar2 = n57Var.k;
                            if ((!a9cVar2.out || a9cVar2.from_scheduled) && n57Var.T4()) {
                                arrayList.add(n57Var);
                            }
                            ArrayList arrayList2 = (ArrayList) xj6Var3.f(a9cVar.dialog_id);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                xj6Var3.k(a9cVar.dialog_id, arrayList2);
                            }
                            arrayList2.add(n57Var);
                        }
                        i4++;
                        z2 = false;
                    }
                    kp3 kp3Var = rd7Var2.getMessagesStorage().a;
                    az6 az6Var = new az6(rd7Var2, arrayList, ztdVar2, xj6Var3, (byte) 7);
                    rd7Var = rd7Var2;
                    ztdVar = ztdVar2;
                    kp3Var.b(az6Var);
                    rd7Var.getSecretChatHelper().m();
                }
                if (!ztdVar.other_updates.isEmpty()) {
                    rd7Var.c4(ztdVar.other_updates, ztdVar.users, ztdVar.chats, true, 0);
                }
                if (ztdVar instanceof aud) {
                    eud eudVar = ((aud) ztdVar).state;
                    rd7Var.d2 = false;
                    rd7Var.getMessagesStorage().R1(eudVar.seq);
                    rd7Var.getMessagesStorage().O1(eudVar.date);
                    rd7Var.getMessagesStorage().P1(eudVar.pts);
                    rd7Var.getMessagesStorage().Q1(eudVar.qts);
                    xc4.b("received difference: isUpdating = false");
                    rd7Var.getConnectionsManager().setIsUpdating(false);
                    for (int i5 = 0; i5 < 3; i5++) {
                        rd7Var.e4(i5, 1);
                    }
                } else if (ztdVar instanceof cud) {
                    eud eudVar2 = ((cud) ztdVar).intermediate_state;
                    rd7Var.getMessagesStorage().O1(eudVar2.date);
                    rd7Var.getMessagesStorage().P1(eudVar2.pts);
                    rd7Var.getMessagesStorage().Q1(eudVar2.qts);
                } else if (ztdVar instanceof bud) {
                    rd7Var.d2 = false;
                    bud budVar = (bud) ztdVar;
                    rd7Var.getMessagesStorage().R1(budVar.seq);
                    rd7Var.getMessagesStorage().O1(budVar.date);
                    rd7Var.getConnectionsManager().setIsUpdating(false);
                    xc4.b("received differenceEmpty: isUpdating = false");
                    for (int i6 = 0; i6 < 3; i6++) {
                        rd7Var.e4(i6, 1);
                    }
                }
                hg7 messagesStorage = rd7Var.getMessagesStorage();
                hg7 messagesStorage2 = rd7Var.getMessagesStorage();
                messagesStorage2.K();
                int i7 = messagesStorage2.w;
                hg7 messagesStorage3 = rd7Var.getMessagesStorage();
                messagesStorage3.K();
                int i8 = messagesStorage3.r;
                hg7 messagesStorage4 = rd7Var.getMessagesStorage();
                messagesStorage4.K();
                int i9 = messagesStorage4.n;
                hg7 messagesStorage5 = rd7Var.getMessagesStorage();
                messagesStorage5.K();
                messagesStorage.G1(i7, i8, i9, messagesStorage5.s);
                if (i21.a) {
                    StringBuilder sb = new StringBuilder("received difference with date = ");
                    hg7 messagesStorage6 = rd7Var.getMessagesStorage();
                    messagesStorage6.K();
                    sb.append(messagesStorage6.n);
                    sb.append(" pts = ");
                    hg7 messagesStorage7 = rd7Var.getMessagesStorage();
                    messagesStorage7.K();
                    sb.append(messagesStorage7.r);
                    sb.append(" seq = ");
                    hg7 messagesStorage8 = rd7Var.getMessagesStorage();
                    messagesStorage8.K();
                    sb.append(messagesStorage8.w);
                    sb.append(" messages = ");
                    sb.append(ztdVar.new_messages.size());
                    sb.append(" users = ");
                    sb.append(ztdVar.users.size());
                    sb.append(" chats = ");
                    sb.append(ztdVar.chats.size());
                    sb.append(" other updates = ");
                    sb.append(ztdVar.other_updates.size());
                    xc4.b(sb.toString());
                    break;
                }
                break;
            case 1:
                rd7 rd7Var3 = (rd7) obj4;
                sk.c0(rd7Var3.currentAccount, (bvb) obj3, (e) obj2, (a8e) obj, new Object[0]);
                rd7Var3.getNotificationCenter().k(32, new Object[0]);
                break;
            case 2:
                rd7 rd7Var4 = (rd7) obj4;
                sk.c0(rd7Var4.currentAccount, (bvb) obj3, (e) obj2, (f2e) obj, new Object[0]);
                rd7Var4.getNotificationCenter().k(32, new Object[0]);
                break;
            case 3:
                sk.c0(((rd7) obj4).currentAccount, (bvb) obj3, (e) obj2, (v8e) obj, Boolean.FALSE);
                break;
            case 4:
                u5a u5aVar = (u5a) obj;
                if (hr0.b(((u6a) obj4).currentAccount).a((h9e) obj3, (ArrayList) obj2, u5aVar)) {
                    u5aVar.run();
                    break;
                }
                break;
            case 5:
                String str = "https://t.me/addstyle/" + ((cfb) obj3).slug;
                new v((KeyEvent.Callback) obj4, (Context) obj2, str, str, (ave) obj, (byte) 0).show();
                break;
            case 6:
                int[] iArr = (int[]) obj4;
                int[] iArr2 = (int[]) obj3;
                String[] strArr = (String[]) obj2;
                TextView textView = (TextView) obj;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) md6.M0(2131748112, null));
                spannableStringBuilder.append((CharSequence) " ");
                int length = spannableStringBuilder.length();
                int i10 = 0;
                while (true) {
                    if (i10 < iArr.length) {
                        if (iArr2[0] == iArr[i10]) {
                            spannableStringBuilder.append((CharSequence) strArr[i10]);
                            spannableStringBuilder.setSpan(new wef(pm.o()), length, spannableStringBuilder.length(), 33);
                        } else {
                            i10++;
                        }
                    }
                }
                spannableStringBuilder.append((CharSequence) " v");
                if (yhf.h(yhf.w0).p()) {
                    jm2 jm2Var = new jm2(R.drawable.arrows_select, 0);
                    jm2Var.K = 0.7f;
                    float M = pm.M(-1.33f);
                    float M2 = pm.M(0.0f);
                    jm2Var.r = M;
                    jm2Var.s = M2;
                    jm2Var.x = 0.75f;
                    spannableStringBuilder.setSpan(jm2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                } else {
                    jm2 jm2Var2 = new jm2(R.drawable.mini_switch_lock, 0);
                    jm2Var2.K = 0.7f;
                    float M3 = pm.M(-1.33f);
                    float M4 = pm.M(0.0f);
                    jm2Var2.r = M3;
                    jm2Var2.s = M4;
                    jm2Var2.x = 0.75f;
                    spannableStringBuilder.setSpan(jm2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                }
                textView.setText(spannableStringBuilder);
                break;
            case 7:
                rk rkVar = (rk) obj4;
                va vaVar = (va) obj3;
                bf[] bfVarArr = (bf[]) obj2;
                View view = (View) obj;
                String trim = rkVar.getText().toString().trim();
                Uri parse = Uri.parse(trim);
                if (parse == null || parse.getHost() == null) {
                    parse = Uri.parse("https://" + trim);
                }
                if (parse != null && parse.getHost() != null) {
                    String lowerCase = parse.getHost().toLowerCase();
                    if (lowerCase.startsWith("www.")) {
                        lowerCase = lowerCase.substring(4);
                    }
                    vaVar.a(lowerCase);
                    bf bfVar = bfVarArr[0];
                    if (bfVar != null) {
                        bfVar.dismiss();
                    }
                    if (view != null) {
                        view.requestFocus();
                        break;
                    }
                } else {
                    pm.E3(rkVar);
                    break;
                }
                break;
            case 8:
                boolean[] zArr = (boolean[]) obj4;
                a61[] a61VarArr = (a61[]) obj3;
                zy8 zy8Var = (zy8) obj2;
                LaunchActivity launchActivity = (LaunchActivity) obj;
                if (!zArr[0]) {
                    ar6 ar6Var = new ar6((Object) zArr, (Object) a61VarArr, (Object) zy8Var, (byte) 9);
                    SharedPreferences g1 = rd7.g1();
                    if (g1.getBoolean("proxycheckstatusip", false)) {
                        ar6Var.run();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                        String M0 = md6.M0(2131746139, null);
                        bf bfVar2 = alertDialog$Builder.a;
                        bfVar2.V = M0;
                        bfVar2.X = md6.M0(2131746138, null);
                        alertDialog$Builder.j(md6.M0(2131746276, null), new n(g1, ar6Var, (byte) 11));
                        qm8.z(null, 2131752532, alertDialog$Builder, null);
                        break;
                    }
                }
                break;
            case 9:
                bvb bvbVar = (bvb) obj4;
                xjf xjfVar = (xjf) obj3;
                TLObject tLObject = (TLObject) obj2;
                xjf xjfVar2 = (xjf) obj;
                if (bvbVar != null) {
                    xjfVar.a(bvbVar);
                    break;
                } else if (tLObject instanceof jqd) {
                    xjfVar2.a((jqd) tLObject);
                    break;
                }
                break;
            case 10:
                wp0 wp0Var = (wp0) obj4;
                CountDownLatch countDownLatch = (CountDownLatch) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                pp0 pp0Var = (pp0) obj;
                ArrayList arrayList3 = wp0Var.b0;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
                if (tLObject2 != null) {
                    wp0Var.p0 = (byte) 20;
                    tsd tsdVar = (tsd) tLObject2;
                    rd7.w1(wp0Var.W).o4(tsdVar.users, false);
                    wp0Var.o0 = tsdVar.next_offset;
                    arrayList3.addAll(tsdVar.boosts);
                    int size = arrayList3.size();
                    int i11 = 0;
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj5 = arrayList3.get(i12);
                        i12++;
                        int i13 = ((yfb) obj5).multiplier;
                        if (i13 <= 0) {
                            i13 = 1;
                        }
                        i11 += i13;
                    }
                    wp0Var.f0 = Math.max(0, tsdVar.count - i11);
                    wp0Var.e0 = !TextUtils.isEmpty(tsdVar.next_offset) && wp0Var.f0 > 0;
                    wp0Var.r0 = tsdVar.count;
                    if (pp0Var != null) {
                        pp0Var.run();
                        break;
                    }
                }
                break;
            case 11:
                wp0 wp0Var2 = (wp0) obj4;
                CountDownLatch countDownLatch2 = (CountDownLatch) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                pp0 pp0Var2 = (pp0) obj;
                ArrayList arrayList4 = wp0Var2.a0;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
                if (tLObject3 != null) {
                    wp0Var2.q0 = (byte) 20;
                    tsd tsdVar2 = (tsd) tLObject3;
                    rd7.w1(wp0Var2.W).o4(tsdVar2.users, false);
                    wp0Var2.n0 = tsdVar2.next_offset;
                    arrayList4.addAll(tsdVar2.boosts);
                    int size2 = arrayList4.size();
                    int i14 = 0;
                    int i15 = 0;
                    while (i15 < size2) {
                        Object obj6 = arrayList4.get(i15);
                        i15++;
                        int i16 = ((yfb) obj6).multiplier;
                        if (i16 <= 0) {
                            i16 = 1;
                        }
                        i14 += i16;
                    }
                    wp0Var2.d0 = Math.max(0, tsdVar2.count - i14);
                    wp0Var2.c0 = !TextUtils.isEmpty(tsdVar2.next_offset) && wp0Var2.d0 > 0;
                    wp0Var2.s0 = tsdVar2.count;
                    if (pp0Var2 != null) {
                        pp0Var2.run();
                        break;
                    }
                }
                break;
            case 12:
                TLObject tLObject4 = (TLObject) obj4;
                ArrayList arrayList5 = (ArrayList) obj3;
                String str2 = (String) obj2;
                bvb bvbVar2 = (bvb) obj;
                e T = LaunchActivity.T();
                d41 b0 = T != null ? d41.b0(T) : d41.Y();
                if (dja.b(xfbVar, tLObject4)) {
                    b0.V(arrayList5, arrayList5.size() == 1 ? pm.X2(md6.a0(null, null, 2131753014, hif.r((w8d) arrayList5.get(0)), str2)) : pm.X2(md6.G(arrayList5.size(), "BotInviteDoneMany", str2)), null, null).j();
                    break;
                } else {
                    if (bvbVar2 != null) {
                        if ("BOT_INVITE_ALREADY_STARTED".equals(bvbVar2.text)) {
                            b0.t(arrayList5.size() == 1 ? pm.X2(md6.a0(null, null, 2131753010, hif.r((w8d) arrayList5.get(0)), str2)) : pm.X2(md6.a0(null, null, 2131753009, str2)), null).j();
                            break;
                        } else {
                            String str3 = bvbVar2.text;
                            if (str3 != null && !str3.startsWith("BOT_INVITE_")) {
                                b0.Z(bvbVar2).j();
                                break;
                            }
                        }
                    }
                    b0.t(pm.X2(md6.a0(null, null, 2131753008, str2)), null).j();
                    break;
                }
            case 13:
                cu0 cu0Var = (cu0) obj4;
                TLObject tLObject5 = (TLObject) obj3;
                String str4 = (String) obj2;
                bvb bvbVar3 = (bvb) obj;
                zs0 zs0Var = cu0Var.n;
                du0 du0Var = cu0Var.r;
                if (!du0Var.S) {
                    cu0Var.e = false;
                    if (tLObject5 instanceof yrd) {
                        yrd yrdVar = (yrd) tLObject5;
                        i = ((e) du0Var).currentAccount;
                        rd7.w1(i).o4(yrdVar.users, false);
                        i2 = ((e) du0Var).currentAccount;
                        rd7.w1(i2).h4(yrdVar.chats, false);
                        boolean z3 = ((yrdVar.flags & 1) == 0 || yrdVar.next_offset == null) ? false : true;
                        if (z3 && TextUtils.equals(str4, yrdVar.next_offset)) {
                            cu0Var.h = true;
                        } else {
                            cu0Var.b.addAll(yrdVar.history);
                            cu0Var.d = yrdVar.next_offset;
                            cu0Var.f = !z3;
                        }
                    } else {
                        cu0Var.h = true;
                        if (bvbVar3 != null) {
                            d41.c0(bvbVar3);
                        }
                    }
                    cu0Var.c.j3.O(false);
                    cu0Var.removeCallbacks(zs0Var);
                    cu0Var.post(zs0Var);
                    break;
                }
                break;
            case 14:
                ny0 ny0Var = (ny0) obj2;
                tu0 tu0Var = (tu0) obj;
                ((e61) obj4).setLoading(false);
                if (dja.b(xfbVar, (TLObject) obj3)) {
                    ny0Var.dismiss();
                    tu0Var.a(Boolean.FALSE);
                    break;
                }
                break;
            case 15:
                ow0 ow0Var = (ow0) obj4;
                qw0 qw0Var = (qw0) obj3;
                String str5 = (String) obj2;
                JSONObject jSONObject = (JSONObject) obj;
                if (!ow0Var.c || ((sw0Var = ow0Var.U) != null && sw0Var.m(qw0Var))) {
                    ow0Var.c("window.Telegram.WebView.receiveEvent('" + str5 + "', " + jSONObject + ");");
                    break;
                } else {
                    xc4.b("notifyEvent " + str5 + " dropped after document change");
                    break;
                }
                break;
            case 16:
                r51 r51Var = (r51) obj4;
                TLObject tLObject6 = (TLObject) obj3;
                cib cibVar = (cib) obj2;
                tv1 tv1Var = (tv1) obj;
                ArrayList arrayList6 = r51Var.b;
                if (tLObject6 instanceof cib) {
                    cib cibVar2 = (cib) tLObject6;
                    int indexOf = arrayList6.indexOf(cibVar);
                    if (indexOf != -1) {
                        arrayList6.set(indexOf, cibVar2);
                        jq7.f(r51Var.a).k(128, new Object[0]);
                        if (tv1Var != null) {
                            tv1Var.run();
                        }
                        r51Var.f();
                        break;
                    }
                }
                break;
            case 17:
                s71 s71Var = (s71) obj4;
                ((ey9) obj3).f(((float[]) obj2)[0]);
                if (((boolean[]) obj)[0]) {
                    s71Var.d.I0(true);
                    break;
                }
                break;
            case 18:
                s71 s71Var2 = (s71) obj4;
                long[] jArr = (long[]) obj2;
                r71 r71Var = (r71) obj;
                if (!((boolean[]) obj3)[0]) {
                    jArr[0] = System.currentTimeMillis();
                    s71Var2.d.showDialog(r71Var);
                    break;
                }
                break;
            case 19:
                ((k91) obj4).E0((bvb) obj3, (TLObject) obj2, (Calendar) obj);
                break;
            case 20:
                CameraController.lambda$openRound$9((CameraSession) obj4, (Runnable) obj3, (SurfaceTexture) obj2, (Runnable) obj);
                break;
            case 21:
                CameraController.lambda$close$5((Runnable) obj4, (CameraSession) obj3, (CountDownLatch) obj2, (Runnable) obj);
                break;
            case 22:
                ((sf1) obj4).r0((bf) obj3, (bvb) obj2, (pzd) obj);
                break;
            case 23:
                ((gh1) obj4).P0((Context) obj3, (w8d) obj2, (opb) obj);
                break;
            case 24:
                opb opbVar = (opb) obj4;
                pm.g(opbVar.url);
                new d41(((ny0) obj3).H, (ave) obj2).I(R.raw.copy, md6.M0(2131754318, null), pm.X2(md6.a0(null, null, 2131754319, fc.R0(opbVar.commission_permille), hif.r((w8d) obj)))).j();
                break;
            case 25:
                mh1 mh1Var = (mh1) obj4;
                CountDownLatch countDownLatch3 = (CountDownLatch) obj3;
                TLObject tLObject7 = (TLObject) obj2;
                jh1 jh1Var = (jh1) obj;
                ArrayList arrayList7 = mh1Var.h;
                if (countDownLatch3 != null) {
                    countDownLatch3.countDown();
                }
                if (tLObject7 != null) {
                    mh1Var.Q = (byte) 20;
                    tsd tsdVar3 = (tsd) tLObject7;
                    rd7.w1(mh1Var.b).o4(tsdVar3.users, false);
                    mh1Var.N = tsdVar3.next_offset;
                    arrayList7.addAll(tsdVar3.boosts);
                    int size3 = arrayList7.size();
                    int i17 = 0;
                    int i18 = 0;
                    while (i18 < size3) {
                        Object obj7 = arrayList7.get(i18);
                        i18++;
                        int i19 = ((yfb) obj7).multiplier;
                        if (i19 <= 0) {
                            i19 = 1;
                        }
                        i17 += i19;
                    }
                    mh1Var.s = Math.max(0, tsdVar3.count - i17);
                    mh1Var.r = !TextUtils.isEmpty(tsdVar3.next_offset) && mh1Var.s > 0;
                    mh1Var.S = tsdVar3.count;
                    if (jh1Var != null) {
                        jh1Var.run();
                        break;
                    }
                }
                break;
            case 26:
                mh1 mh1Var2 = (mh1) obj4;
                CountDownLatch countDownLatch4 = (CountDownLatch) obj3;
                TLObject tLObject8 = (TLObject) obj2;
                jh1 jh1Var2 = (jh1) obj;
                ArrayList arrayList8 = mh1Var2.n;
                if (countDownLatch4 != null) {
                    countDownLatch4.countDown();
                }
                if (tLObject8 != null) {
                    mh1Var2.P = (byte) 20;
                    tsd tsdVar4 = (tsd) tLObject8;
                    rd7.w1(mh1Var2.b).o4(tsdVar4.users, false);
                    mh1Var2.O = tsdVar4.next_offset;
                    arrayList8.addAll(tsdVar4.boosts);
                    int size4 = arrayList8.size();
                    int i20 = 0;
                    int i21 = 0;
                    while (i21 < size4) {
                        Object obj8 = arrayList8.get(i21);
                        i21++;
                        int i22 = ((yfb) obj8).multiplier;
                        if (i22 <= 0) {
                            i22 = 1;
                        }
                        i20 += i22;
                    }
                    mh1Var2.x = Math.max(0, tsdVar4.count - i20);
                    mh1Var2.w = !TextUtils.isEmpty(tsdVar4.next_offset) && mh1Var2.x > 0;
                    mh1Var2.R = tsdVar4.count;
                    if (jh1Var2 != null) {
                        jh1Var2.run();
                        break;
                    }
                }
                break;
            case 27:
                ku1 ku1Var = (ku1) obj4;
                e eVar = (e) obj3;
                n57 n57Var2 = (n57) obj2;
                hm5 hm5Var = (hm5) obj;
                if (eVar instanceof fq7) {
                    ku1Var.getNotificationCenter().n((fq7) eVar, 4);
                }
                ku1Var.getNotificationCenter().k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", n57Var2.k.action.channel_id);
                ((ActionBarLayout) hm5Var).b(hm5Var.getFragmentStack().size() - 1, new ku1(bundle));
                eVar.finishFragment();
                break;
            case 28:
                ku1 ku1Var2 = (ku1) obj4;
                TLObject tLObject9 = (TLObject) obj2;
                jv0 jv0Var = (jv0) obj;
                ((mq1) obj3).c(false);
                if (tLObject9 instanceof mid) {
                    mid midVar = (mid) tLObject9;
                    ku1Var2.getMessagesController().o4(midVar.users, false);
                    ku1Var2.getMessagesController().h4(midVar.chats, false);
                    long n = pth.n(midVar.peer);
                    if (n >= 0) {
                        w8dVar2 = ku1Var2.getMessagesController().b2(Long.valueOf(n));
                    }
                }
                jv0Var.a(w8dVar2);
                break;
            default:
                ku1 ku1Var3 = (ku1) obj4;
                hg7 hg7Var = (hg7) obj;
                und undVar = (und) ((TLObject) obj3);
                if (((bvb) obj2) != null || undVar.messages.isEmpty()) {
                    if (undVar != null) {
                        ku1Var3.I6 = undVar.count;
                    } else {
                        ku1Var3.I6 = 0;
                    }
                    hg7Var.a.b(new xe7(hg7Var, ku1Var3.b(), ku1Var3.q6, ku1Var3.I6, (byte) 1));
                    int i23 = ku1Var3.I6;
                    if (i23 == 0) {
                        ku1Var3.J6 = true;
                        ku1Var3.Dc(false);
                        break;
                    } else {
                        ku1Var3.C1.c(2, i23, true);
                        ku1Var3.ha();
                        break;
                    }
                } else {
                    int i24 = undVar.messages.get(0).id;
                    n57 n57Var3 = (n57) ku1Var3.L6[0].get(i24);
                    hg7Var.a.b(new ie7(hg7Var, i24, ku1Var3.q6, (byte) 4));
                    if (n57Var3 != null) {
                        a9c a9cVar3 = n57Var3.k;
                        a9cVar3.media_unread = true;
                        a9cVar3.mentioned = true;
                    }
                    ku1Var3.m(i24, 0, false, 0, true, 0);
                    break;
                }
                break;
        }
    }
}
