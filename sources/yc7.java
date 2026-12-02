// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_payments;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ yc7(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v125, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r11v33, types: [org.telegram.ui.ActionBar.e] */
    /* JADX WARN: Type inference failed for: r9v29, types: [android.widget.TextView] */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        TLRPC.User user;
        fg7 fg7Var;
        int i;
        int i2;
        cw0 cw0Var;
        TLRPC.TL_webPage tL_webPage;
        byte b = this.a;
        TLRPC.User user2 = null;
        boolean z2 = false;
        Object obj = this.e;
        Object obj2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.b;
        switch (b) {
            case 0:
                fg7 fg7Var2 = (fg7) obj4;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) obj3;
                fl6 fl6Var = (fl6) obj2;
                fl6 fl6Var2 = (fl6) obj;
                if (!updates_difference.new_messages.isEmpty() || !updates_difference.new_encrypted_messages.isEmpty()) {
                    fl6 fl6Var3 = new fl6();
                    for (int i3 = 0; i3 < updates_difference.new_encrypted_messages.size(); i3++) {
                        ArrayList g = fg7Var2.getSecretChatHelper().g(updates_difference.new_encrypted_messages.get(i3));
                        if (g != null && !g.isEmpty()) {
                            updates_difference.new_messages.addAll(g);
                        }
                    }
                    hq5.S(updates_difference.new_messages);
                    ArrayList arrayList = new ArrayList();
                    long e = fg7Var2.getUserConfig().e();
                    int i4 = 0;
                    while (i4 < updates_difference.new_messages.size()) {
                        TLRPC.Message message = updates_difference.new_messages.get(i4);
                        if (!(message instanceof TLRPC.TL_messageEmpty)) {
                            z77.B0(message);
                            if (bh3.B(message.dialog_id)) {
                                z = z2;
                            } else {
                                TLRPC.MessageAction messageAction = message.action;
                                if ((messageAction instanceof TLRPC.TL_messageActionChatDeleteUser) && (user = (TLRPC.User) fl6Var.f(messageAction.user_id)) != null && user.bot) {
                                    message.reply_markup = new TLRPC.TL_replyKeyboardHide();
                                    message.flags |= 64;
                                }
                                TLRPC.MessageAction messageAction2 = message.action;
                                if ((messageAction2 instanceof TLRPC.TL_messageActionChatMigrateTo) || (messageAction2 instanceof TLRPC.TL_messageActionChannelCreate)) {
                                    z = z2;
                                    message.unread = z;
                                    message.media_unread = z;
                                } else {
                                    ConcurrentHashMap concurrentHashMap = message.out ? fg7Var2.Q : fg7Var2.P;
                                    Integer num = (Integer) concurrentHashMap.get(Long.valueOf(message.dialog_id));
                                    if (num == null) {
                                        num = Integer.valueOf(fg7Var2.getMessagesStorage().U(message.dialog_id, message.out));
                                        concurrentHashMap.put(Long.valueOf(message.dialog_id), num);
                                    }
                                    message.unread = num.intValue() < message.id;
                                    z = false;
                                }
                            }
                            long j = message.dialog_id;
                            if (j == e) {
                                message.unread = z;
                                message.media_unread = z;
                                message.out = true;
                            }
                            boolean contains = fg7Var2.l0.contains(Long.valueOf(j));
                            z77 z77Var = new z77(fg7Var2.currentAccount, message, fl6Var, fl6Var2, contains, contains);
                            TLRPC.Message message2 = z77Var.k;
                            if ((!message2.out || message2.from_scheduled) && z77Var.E4()) {
                                arrayList.add(z77Var);
                            }
                            ArrayList arrayList2 = (ArrayList) fl6Var3.f(message.dialog_id);
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                                fl6Var3.k(message.dialog_id, arrayList2);
                            }
                            arrayList2.add(z77Var);
                        }
                        i4++;
                        z2 = false;
                    }
                    fg7Var2.getMessagesStorage().a.c(new r17(fg7Var2, arrayList, updates_difference, fl6Var3));
                    fg7Var2.getSecretChatHelper().m();
                }
                if (updates_difference.other_updates.isEmpty()) {
                    fg7Var = fg7Var2;
                } else {
                    fg7Var = fg7Var2;
                    fg7Var.X3(updates_difference.other_updates, updates_difference.users, updates_difference.chats, true, 0);
                }
                if (updates_difference instanceof TLRPC.TL_updates_difference) {
                    fg7Var.Y1 = false;
                    fg7Var.getMessagesStorage().M1(updates_difference.state.seq);
                    fg7Var.getMessagesStorage().J1(updates_difference.state.date);
                    fg7Var.getMessagesStorage().K1(updates_difference.state.pts);
                    fg7Var.getMessagesStorage().L1(updates_difference.state.qts);
                    zd4.b("received difference: isUpdating = false");
                    fg7Var.getConnectionsManager().setIsUpdating(false);
                    for (int i5 = 0; i5 < 3; i5++) {
                        fg7Var.Z3(i5, 1);
                    }
                } else if (updates_difference instanceof TLRPC.TL_updates_differenceSlice) {
                    fg7Var.getMessagesStorage().J1(updates_difference.intermediate_state.date);
                    fg7Var.getMessagesStorage().K1(updates_difference.intermediate_state.pts);
                    fg7Var.getMessagesStorage().L1(updates_difference.intermediate_state.qts);
                } else if (updates_difference instanceof TLRPC.TL_updates_differenceEmpty) {
                    fg7Var.Y1 = false;
                    fg7Var.getMessagesStorage().M1(updates_difference.seq);
                    fg7Var.getMessagesStorage().J1(updates_difference.date);
                    fg7Var.getConnectionsManager().setIsUpdating(false);
                    zd4.b("received differenceEmpty: isUpdating = false");
                    for (int i6 = 0; i6 < 3; i6++) {
                        fg7Var.Z3(i6, 1);
                    }
                }
                vi7 messagesStorage = fg7Var.getMessagesStorage();
                vi7 messagesStorage2 = fg7Var.getMessagesStorage();
                messagesStorage2.I();
                int i7 = messagesStorage2.w;
                vi7 messagesStorage3 = fg7Var.getMessagesStorage();
                messagesStorage3.I();
                int i8 = messagesStorage3.r;
                vi7 messagesStorage4 = fg7Var.getMessagesStorage();
                messagesStorage4.I();
                int i9 = messagesStorage4.n;
                vi7 messagesStorage5 = fg7Var.getMessagesStorage();
                messagesStorage5.I();
                messagesStorage.B1(i7, i8, i9, messagesStorage5.s);
                if (r11.a) {
                    StringBuilder sb = new StringBuilder("received difference with date = ");
                    vi7 messagesStorage6 = fg7Var.getMessagesStorage();
                    messagesStorage6.I();
                    sb.append(messagesStorage6.n);
                    sb.append(" pts = ");
                    vi7 messagesStorage7 = fg7Var.getMessagesStorage();
                    messagesStorage7.I();
                    sb.append(messagesStorage7.r);
                    sb.append(" seq = ");
                    vi7 messagesStorage8 = fg7Var.getMessagesStorage();
                    messagesStorage8.I();
                    sb.append(messagesStorage8.w);
                    sb.append(" messages = ");
                    sb.append(updates_difference.new_messages.size());
                    sb.append(" users = ");
                    sb.append(updates_difference.users.size());
                    sb.append(" chats = ");
                    sb.append(updates_difference.chats.size());
                    sb.append(" other updates = ");
                    sb.append(updates_difference.other_updates.size());
                    zd4.b(sb.toString());
                    break;
                }
                break;
            case 1:
                fg7 fg7Var3 = (fg7) obj4;
                ij.c0(fg7Var3.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLRPC.TL_messages_createChat) obj, new Object[0]);
                fg7Var3.getNotificationCenter().k(30, new Object[0]);
                break;
            case 2:
                fg7 fg7Var4 = (fg7) obj4;
                ij.c0(fg7Var4.currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLRPC.TL_channels_createChannel) obj, new Object[0]);
                fg7Var4.getNotificationCenter().k(30, new Object[0]);
                break;
            case 3:
                ij.c0(((fg7) obj4).currentAccount, (TLRPC.TL_error) obj3, (e) obj2, (TLRPC.TL_messages_editChatAdmin) obj, Boolean.FALSE);
                break;
            case 4:
                kba kbaVar = (kba) obj;
                if (hq0.b(((oca) obj4).currentAccount).a((TLRPC.TL_messages_forwardMessages) obj3, (ArrayList) obj2, kbaVar)) {
                    kbaVar.run();
                    break;
                }
                break;
            case 5:
                String str = "https://t.me/addstyle/" + ((TL_aicompose.TL_aiComposeTone) obj3).slug;
                new w((b1) obj4, (Context) obj2, str, str, (atb) obj).show();
                break;
            case 6:
                int[] iArr = (int[]) obj4;
                int[] iArr2 = (int[]) obj3;
                String[] strArr = (String[]) obj2;
                ?? r9 = (TextView) obj;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) ue6.M0(2131748249, null));
                spannableStringBuilder.append((CharSequence) " ");
                int length = spannableStringBuilder.length();
                int i10 = 0;
                while (true) {
                    if (i10 < iArr.length) {
                        if (iArr2[0] == iArr[i10]) {
                            spannableStringBuilder.append((CharSequence) strArr[i10]);
                            spannableStringBuilder.setSpan(new edc(gl.o()), length, spannableStringBuilder.length(), 33);
                        } else {
                            i10++;
                        }
                    }
                }
                spannableStringBuilder.append((CharSequence) " v");
                if (dgc.h(dgc.t0).p()) {
                    zn2 zn2Var = new zn2(R.drawable.arrows_select, 0);
                    zn2Var.H = 0.7f;
                    float M = gl.M(-1.33f);
                    float M2 = gl.M(0.0f);
                    zn2Var.r = M;
                    zn2Var.s = M2;
                    zn2Var.x = 0.75f;
                    spannableStringBuilder.setSpan(zn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                } else {
                    zn2 zn2Var2 = new zn2(R.drawable.mini_switch_lock, 0);
                    zn2Var2.H = 0.7f;
                    float M3 = gl.M(-1.33f);
                    float M4 = gl.M(0.0f);
                    zn2Var2.r = M3;
                    zn2Var2.s = M4;
                    zn2Var2.x = 0.75f;
                    spannableStringBuilder.setSpan(zn2Var2, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                }
                r9.setText(spannableStringBuilder);
                break;
            case 7:
                hj hjVar = (hj) obj4;
                ra raVar = (ra) obj3;
                hd[] hdVarArr = (hd[]) obj2;
                View view = (View) obj;
                String trim = hjVar.getText().toString().trim();
                Uri parse = Uri.parse(trim);
                if (parse == null || parse.getHost() == null) {
                    parse = Uri.parse("https://" + trim);
                }
                if (parse != null && parse.getHost() != null) {
                    String lowerCase = parse.getHost().toLowerCase();
                    if (lowerCase.startsWith("www.")) {
                        lowerCase = lowerCase.substring(4);
                    }
                    raVar.a(lowerCase);
                    hd hdVar = hdVarArr[0];
                    if (hdVar != null) {
                        hdVar.dismiss();
                    }
                    if (view != null) {
                        view.requestFocus();
                        break;
                    }
                } else {
                    gl.A3(hjVar);
                    break;
                }
                break;
            case 8:
                boolean[] zArr = (boolean[]) obj4;
                k51[] k51VarArr = (k51[]) obj3;
                c29 c29Var = (c29) obj2;
                LaunchActivity launchActivity = (LaunchActivity) obj;
                if (!zArr[0]) {
                    gv6 gv6Var = new gv6((Object) zArr, (Object) k51VarArr, (Object) c29Var, (byte) 8);
                    SharedPreferences e1 = fg7.e1();
                    if (e1.getBoolean("proxycheckstatusip", false)) {
                        gv6Var.run();
                        break;
                    } else {
                        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(launchActivity);
                        String M0 = ue6.M0(2131746322, null);
                        hd hdVar2 = alertDialog$Builder.a;
                        hdVar2.S = M0;
                        hdVar2.U = ue6.M0(2131746321, null);
                        alertDialog$Builder.j(ue6.M0(2131746459, null), new o(e1, gv6Var, (byte) 11));
                        zo8.y(null, 2131752562, alertDialog$Builder, null);
                        break;
                    }
                }
                break;
            case 9:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj4;
                vhc vhcVar = (vhc) obj3;
                TLObject tLObject = (TLObject) obj2;
                vhc vhcVar2 = (vhc) obj;
                if (tL_error != null) {
                    vhcVar.a(tL_error);
                    break;
                } else if (tLObject instanceof TLRPC.payments_GiveawayInfo) {
                    vhcVar2.a((TLRPC.payments_GiveawayInfo) tLObject);
                    break;
                }
                break;
            case 10:
                wo0 wo0Var = (wo0) obj4;
                CountDownLatch countDownLatch = (CountDownLatch) obj3;
                TLObject tLObject2 = (TLObject) obj2;
                mo0 mo0Var = (mo0) obj;
                ArrayList arrayList3 = wo0Var.Y;
                if (countDownLatch != null) {
                    countDownLatch.countDown();
                }
                if (tLObject2 != null) {
                    wo0Var.m0 = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList = (TL_stories.TL_premium_boostsList) tLObject2;
                    fg7.s1(wo0Var.T).j4(tL_premium_boostsList.users, false);
                    wo0Var.l0 = tL_premium_boostsList.next_offset;
                    arrayList3.addAll(tL_premium_boostsList.boosts);
                    int size = arrayList3.size();
                    int i11 = 0;
                    int i12 = 0;
                    while (i12 < size) {
                        Object obj5 = arrayList3.get(i12);
                        i12++;
                        int i13 = ((TL_stories.Boost) obj5).multiplier;
                        if (i13 <= 0) {
                            i13 = 1;
                        }
                        i11 += i13;
                    }
                    wo0Var.c0 = Math.max(0, tL_premium_boostsList.count - i11);
                    wo0Var.b0 = !TextUtils.isEmpty(tL_premium_boostsList.next_offset) && wo0Var.c0 > 0;
                    wo0Var.o0 = tL_premium_boostsList.count;
                    if (mo0Var != null) {
                        mo0Var.run();
                        break;
                    }
                }
                break;
            case 11:
                wo0 wo0Var2 = (wo0) obj4;
                CountDownLatch countDownLatch2 = (CountDownLatch) obj3;
                TLObject tLObject3 = (TLObject) obj2;
                mo0 mo0Var2 = (mo0) obj;
                ArrayList arrayList4 = wo0Var2.X;
                if (countDownLatch2 != null) {
                    countDownLatch2.countDown();
                }
                if (tLObject3 != null) {
                    wo0Var2.n0 = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList2 = (TL_stories.TL_premium_boostsList) tLObject3;
                    fg7.s1(wo0Var2.T).j4(tL_premium_boostsList2.users, false);
                    wo0Var2.k0 = tL_premium_boostsList2.next_offset;
                    arrayList4.addAll(tL_premium_boostsList2.boosts);
                    int size2 = arrayList4.size();
                    int i14 = 0;
                    int i15 = 0;
                    while (i15 < size2) {
                        Object obj6 = arrayList4.get(i15);
                        i15++;
                        int i16 = ((TL_stories.Boost) obj6).multiplier;
                        if (i16 <= 0) {
                            i16 = 1;
                        }
                        i14 += i16;
                    }
                    wo0Var2.a0 = Math.max(0, tL_premium_boostsList2.count - i14);
                    wo0Var2.Z = !TextUtils.isEmpty(tL_premium_boostsList2.next_offset) && wo0Var2.a0 > 0;
                    wo0Var2.p0 = tL_premium_boostsList2.count;
                    if (mo0Var2 != null) {
                        mo0Var2.run();
                        break;
                    }
                }
                break;
            case 12:
                TLObject tLObject4 = (TLObject) obj4;
                ArrayList arrayList5 = (ArrayList) obj3;
                String str2 = (String) obj2;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj;
                e S = LaunchActivity.S();
                p31 b0 = S != null ? p31.b0(S) : p31.Y();
                if (tLObject4 instanceof TLRPC.TL_boolTrue) {
                    b0.V(arrayList5, arrayList5.size() == 1 ? gl.T2(ue6.a0(null, null, 2131753044, rgc.r((TLRPC.User) arrayList5.get(0)), str2)) : gl.T2(ue6.G(arrayList5.size(), "BotInviteDoneMany", str2)), null, null).j();
                    break;
                } else {
                    if (tL_error2 != null) {
                        if ("BOT_INVITE_ALREADY_STARTED".equals(tL_error2.text)) {
                            b0.t(arrayList5.size() == 1 ? gl.T2(ue6.a0(null, null, 2131753040, rgc.r((TLRPC.User) arrayList5.get(0)), str2)) : gl.T2(ue6.a0(null, null, 2131753039, str2)), null).j();
                            break;
                        } else {
                            String str3 = tL_error2.text;
                            if (str3 != null && !str3.startsWith("BOT_INVITE_")) {
                                b0.Z(tL_error2).j();
                                break;
                            }
                        }
                    }
                    b0.t(gl.T2(ue6.a0(null, null, 2131753038, str2)), null).j();
                    break;
                }
            case 13:
                lt0 lt0Var = (lt0) obj4;
                TLObject tLObject5 = (TLObject) obj3;
                String str4 = (String) obj2;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj;
                gs0 gs0Var = lt0Var.n;
                mt0 mt0Var = lt0Var.r;
                if (!mt0Var.P) {
                    lt0Var.e = false;
                    if (tLObject5 instanceof TL_stars.StarsStatus) {
                        TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject5;
                        i = ((e) mt0Var).currentAccount;
                        fg7.s1(i).j4(starsStatus.users, false);
                        i2 = ((e) mt0Var).currentAccount;
                        fg7.s1(i2).c4(starsStatus.chats, false);
                        boolean z3 = ((starsStatus.flags & 1) == 0 || starsStatus.next_offset == null) ? false : true;
                        if (z3 && TextUtils.equals(str4, starsStatus.next_offset)) {
                            lt0Var.h = true;
                        } else {
                            lt0Var.b.addAll(starsStatus.history);
                            lt0Var.d = starsStatus.next_offset;
                            lt0Var.f = !z3;
                        }
                    } else {
                        lt0Var.h = true;
                        if (tL_error3 != null) {
                            p31.e0(tL_error3);
                        }
                    }
                    lt0Var.c.g3.O(false);
                    lt0Var.removeCallbacks(gs0Var);
                    lt0Var.post(gs0Var);
                    break;
                }
                break;
            case 14:
                yx0 yx0Var = (yx0) obj2;
                cu0 cu0Var = (cu0) obj;
                ((o51) obj4).setLoading(false);
                if (((TLObject) obj3) instanceof TLRPC.TL_boolTrue) {
                    yx0Var.dismiss();
                    cu0Var.a(Boolean.FALSE);
                    break;
                }
                break;
            case 15:
                yv0 yv0Var = (yv0) obj4;
                aw0 aw0Var = (aw0) obj3;
                String str5 = (String) obj2;
                JSONObject jSONObject = (JSONObject) obj;
                if (!yv0Var.c || ((cw0Var = yv0Var.R) != null && cw0Var.m(aw0Var))) {
                    yv0Var.c("window.Telegram.WebView.receiveEvent('" + str5 + "', " + jSONObject + ");");
                    break;
                } else {
                    zd4.b("notifyEvent " + str5 + " dropped after document change");
                    break;
                }
                break;
            case 16:
                d51 d51Var = (d51) obj4;
                TLObject tLObject6 = (TLObject) obj3;
                TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) obj2;
                uw1 uw1Var = (uw1) obj;
                ArrayList arrayList6 = d51Var.b;
                if (tLObject6 instanceof TL_account.TL_businessChatLink) {
                    TL_account.TL_businessChatLink tL_businessChatLink2 = (TL_account.TL_businessChatLink) tLObject6;
                    int indexOf = arrayList6.indexOf(tL_businessChatLink);
                    if (indexOf != -1) {
                        arrayList6.set(indexOf, tL_businessChatLink2);
                        or7.f(d51Var.a).k(or7.J1, new Object[0]);
                        if (uw1Var != null) {
                            uw1Var.run();
                        }
                        d51Var.f();
                        break;
                    }
                }
                break;
            case 17:
                d71 d71Var = (d71) obj4;
                ((rt) obj3).f(((float[]) obj2)[0]);
                if (((boolean[]) obj)[0]) {
                    d71Var.d.A0(true);
                    break;
                }
                break;
            case 18:
                d71 d71Var2 = (d71) obj4;
                long[] jArr = (long[]) obj2;
                c71 c71Var = (c71) obj;
                if (!((boolean[]) obj3)[0]) {
                    jArr[0] = System.currentTimeMillis();
                    d71Var2.d.showDialog(c71Var);
                    break;
                }
                break;
            case 19:
                ((x81) obj4).w0((TLRPC.TL_error) obj3, (TLObject) obj2, (Calendar) obj);
                break;
            case 20:
                CameraController.lambda$openRound$9((CameraSession) obj4, (Runnable) obj3, (SurfaceTexture) obj2, (Runnable) obj);
                break;
            case 21:
                CameraController.lambda$close$5((Runnable) obj4, (CameraSession) obj3, (CountDownLatch) obj2, (Runnable) obj);
                break;
            case 22:
                ((jf1) obj4).j0((hd) obj3, (TLRPC.TL_error) obj2, (TL_account.updateUsername) obj);
                break;
            case 23:
                ((bh1) obj4).H0((Context) obj3, (TLRPC.User) obj2, (TL_payments.connectedBotStarRef) obj);
                break;
            case 24:
                TL_payments.connectedBotStarRef connectedbotstarref = (TL_payments.connectedBotStarRef) obj4;
                gl.g(connectedbotstarref.url);
                new p31(((yx0) obj3).E, (atb) obj2).I(R.raw.copy, ue6.M0(2131754318, null), gl.T2(ue6.a0(null, null, 2131754319, bc.J0(connectedbotstarref.commission_permille), rgc.r((TLRPC.User) obj)))).j();
                break;
            case 25:
                hh1 hh1Var = (hh1) obj4;
                CountDownLatch countDownLatch3 = (CountDownLatch) obj3;
                TLObject tLObject7 = (TLObject) obj2;
                eh1 eh1Var = (eh1) obj;
                ArrayList arrayList7 = hh1Var.h;
                if (countDownLatch3 != null) {
                    countDownLatch3.countDown();
                }
                if (tLObject7 != null) {
                    hh1Var.N = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList3 = (TL_stories.TL_premium_boostsList) tLObject7;
                    fg7.s1(hh1Var.b).j4(tL_premium_boostsList3.users, false);
                    hh1Var.K = tL_premium_boostsList3.next_offset;
                    arrayList7.addAll(tL_premium_boostsList3.boosts);
                    int size3 = arrayList7.size();
                    int i17 = 0;
                    int i18 = 0;
                    while (i18 < size3) {
                        Object obj7 = arrayList7.get(i18);
                        i18++;
                        int i19 = ((TL_stories.Boost) obj7).multiplier;
                        if (i19 <= 0) {
                            i19 = 1;
                        }
                        i17 += i19;
                    }
                    hh1Var.s = Math.max(0, tL_premium_boostsList3.count - i17);
                    hh1Var.r = !TextUtils.isEmpty(tL_premium_boostsList3.next_offset) && hh1Var.s > 0;
                    hh1Var.P = tL_premium_boostsList3.count;
                    if (eh1Var != null) {
                        eh1Var.run();
                        break;
                    }
                }
                break;
            case 26:
                hh1 hh1Var2 = (hh1) obj4;
                CountDownLatch countDownLatch4 = (CountDownLatch) obj3;
                TLObject tLObject8 = (TLObject) obj2;
                eh1 eh1Var2 = (eh1) obj;
                ArrayList arrayList8 = hh1Var2.n;
                if (countDownLatch4 != null) {
                    countDownLatch4.countDown();
                }
                if (tLObject8 != null) {
                    hh1Var2.M = (byte) 20;
                    TL_stories.TL_premium_boostsList tL_premium_boostsList4 = (TL_stories.TL_premium_boostsList) tLObject8;
                    fg7.s1(hh1Var2.b).j4(tL_premium_boostsList4.users, false);
                    hh1Var2.L = tL_premium_boostsList4.next_offset;
                    arrayList8.addAll(tL_premium_boostsList4.boosts);
                    int size4 = arrayList8.size();
                    int i20 = 0;
                    int i21 = 0;
                    while (i21 < size4) {
                        Object obj8 = arrayList8.get(i21);
                        i21++;
                        int i22 = ((TL_stories.Boost) obj8).multiplier;
                        if (i22 <= 0) {
                            i22 = 1;
                        }
                        i20 += i22;
                    }
                    hh1Var2.x = Math.max(0, tL_premium_boostsList4.count - i20);
                    hh1Var2.w = !TextUtils.isEmpty(tL_premium_boostsList4.next_offset) && hh1Var2.x > 0;
                    hh1Var2.O = tL_premium_boostsList4.count;
                    if (eh1Var2 != null) {
                        eh1Var2.run();
                        break;
                    }
                }
                break;
            case 27:
                ov1 ov1Var = (ov1) obj4;
                ?? r11 = (e) obj3;
                z77 z77Var2 = (z77) obj2;
                wn5 wn5Var = (wn5) obj;
                if (r11 instanceof kr7) {
                    ov1Var.getNotificationCenter().n((kr7) r11, 4);
                }
                ov1Var.getNotificationCenter().k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putLong("chat_id", z77Var2.k.action.channel_id);
                ((ActionBarLayout) wn5Var).b(wn5Var.getFragmentStack().size() - 1, new ov1(bundle));
                r11.finishFragment();
                break;
            case 28:
                ov1 ov1Var2 = (ov1) obj4;
                TLObject tLObject9 = (TLObject) obj2;
                tu0 tu0Var = (tu0) obj;
                ((qq1) obj3).c(false);
                if (tLObject9 instanceof TLRPC.TL_contacts_resolvedPeer) {
                    TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject9;
                    ov1Var2.getMessagesController().j4(tL_contacts_resolvedPeer.users, false);
                    ov1Var2.getMessagesController().c4(tL_contacts_resolvedPeer.chats, false);
                    long n = bh3.n(tL_contacts_resolvedPeer.peer);
                    if (n >= 0) {
                        user2 = ov1Var2.getMessagesController().X1(Long.valueOf(n));
                    }
                }
                tu0Var.a(user2);
                break;
            default:
                ov1 ov1Var3 = (ov1) obj4;
                z77 z77Var3 = (z77) obj3;
                hd hdVar3 = (hd) obj2;
                boolean[] zArr2 = (boolean[]) obj;
                try {
                    tL_webPage = ho6.d(z77Var3);
                } catch (Throwable th) {
                    zd4.g(th, true);
                    tL_webPage = null;
                    user2 = th;
                }
                gl.d3(new uba(ov1Var3, hdVar3, zArr2, user2 == null && tL_webPage != null, z77Var3, tL_webPage));
                break;
        }
    }
}
