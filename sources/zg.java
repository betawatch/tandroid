// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.media.metrics.LogSessionId;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class zg implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zg(yw6 yw6Var, TLRPC.TL_error tL_error, TLObject tLObject, String str, boolean z) {
        this.a = (byte) 28;
        this.c = yw6Var;
        this.d = tLObject;
        this.e = str;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        int i;
        nvb nvbVar;
        hua huaVar;
        boolean z;
        SQLitePreparedStatement executeFast;
        byte b;
        SQLitePreparedStatement sQLitePreparedStatement;
        ArrayList arrayList2;
        byte b2;
        SQLitePreparedStatement sQLitePreparedStatement2;
        byte b3 = 3;
        byte b4 = 2;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        r10 = null;
        String str = null;
        int i2 = 1;
        int i3 = 0;
        switch (this.a) {
            case 0:
                boolean z2 = this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                AlertDialog$Builder alertDialog$Builder = (AlertDialog$Builder) this.d;
                boolean[] zArr = (boolean[]) this.e;
                if (z2 && se2.T(chat)) {
                    View f = alertDialog$Builder.a.f(-1);
                    if (f instanceof TextView) {
                        TextView textView = (TextView) f;
                        if (zArr[0]) {
                            textView.setText(fg6.M0(se2.V(chat) ? 2131752389 : 2131751488, null));
                            return;
                        }
                        if (chat.monoforum) {
                            textView.setText(fg6.M0(2131748739, null));
                            return;
                        } else if (chat.megagroup) {
                            textView.setText(fg6.M0(2131748735, null));
                            return;
                        } else {
                            textView.setText(fg6.M0(2131748748, null));
                            return;
                        }
                    }
                    return;
                }
                return;
            case 1:
                h41 h41Var = (h41) this.d;
                boolean z3 = this.b;
                TLRPC.Chat chat2 = (TLRPC.Chat) this.c;
                nvb nvbVar2 = (nvb) this.e;
                z31 I = h41Var.I(R.raw.star_premium_2, z3 ? fg6.M0(2131753467, "BoostingGiveawayCreated") : fg6.M0(2131753578, "BoostingAwardsCreated"), ul.P2(z3 ? fg6.M0(se2.V(chat2) ? 2131753541 : 2131753540, null) : fg6.M0(se2.V(chat2) ? 2131753543 : 2131753542, null), svb.vj, 0, new vn0(chat2), nvbVar2));
                I.j = 5000;
                I.j();
                return;
            case 2:
                f81 f81Var = (f81) this.c;
                Pair pair = (Pair) this.d;
                Object obj = this.e;
                boolean z4 = this.b;
                HashMap hashMap = f81Var.c;
                if (hashMap == null || (arrayList = (ArrayList) hashMap.get(pair)) == null) {
                    return;
                }
                int size = arrayList.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayList.get(i4);
                    i4++;
                    ((mkc) obj2).a(obj);
                }
                if (z4) {
                    arrayList.clear();
                    f81Var.c.remove(pair);
                    return;
                }
                return;
            case 3:
                ((CameraController) this.c).lambda$initCamera$3(this.b, (Exception) this.d, (Runnable) this.e);
                return;
            case 4:
                gw1 gw1Var = (gw1) this.c;
                qvb qvbVar = (qvb) this.d;
                rvb rvbVar = (rvb) this.e;
                boolean z5 = this.b;
                qvb i5 = rvbVar.i(false);
                int i6 = qvbVar.a;
                UndoView undoView = gw1Var.N3;
                svb.K1(rvbVar, false, i6, undoView != null ? undoView.getUndoButton() : null);
                if (z5) {
                    svb.j0(rvbVar, i5, true);
                    return;
                }
                return;
            case 5:
                ((gw1) this.c).U8((String) this.d, (k97) this.e, this.b);
                return;
            case 6:
                qv1 qv1Var = (qv1) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                boolean z6 = this.b;
                k97 k97Var = (k97) this.e;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                gw1 gw1Var2 = qv1Var.a;
                ez6.s(null, null, 2131743989, new Object[]{gw1Var2.getMessagesController().A1(ai3.n(message.from_id), false)}, spannableStringBuilder);
                spannableStringBuilder.append((CharSequence) "\n\n");
                ck n = ck.n(message.suggested_post.price);
                int f2 = n.a == dk.b ? gw1Var2.getMessagesController().n4.g.f() : gw1Var2.getMessagesController().n4.d.f();
                if (z6) {
                    n = ck.j((n.b / 1000) * f2, n.a);
                }
                if (message.suggested_post.schedule_date == 0) {
                    if (z6) {
                        ez6.s(null, null, 2131743986, new Object[]{n.g(), ec.J0(f2)}, spannableStringBuilder);
                    } else {
                        ez6.s(null, null, 2131743985, new Object[]{n.g()}, spannableStringBuilder);
                    }
                } else if (z6) {
                    ez6.s(null, null, 2131743987, new Object[]{n.g(), vb7.A0(message.suggested_post.schedule_date), ec.J0(f2)}, spannableStringBuilder);
                } else {
                    ez6.s(null, null, 2131743984, new Object[]{n.g(), vb7.A0(message.suggested_post.schedule_date)}, spannableStringBuilder);
                }
                spannableStringBuilder.append(' ');
                i = ((e) gw1Var2).currentAccount;
                ez6.s(null, null, 2131743988, new Object[]{Long.valueOf(qh7.s1(i).n4.h.g(TimeUnit.HOURS))}, spannableStringBuilder);
                z31[] z31VarArr = new z31[1];
                o1 o1Var = new o1(z31VarArr, (byte) 13);
                wd[] wdVarArr = new wd[1];
                wd s0 = xj.s0(gw1Var2, fg6.M0(2131743969, null), spannableStringBuilder, fg6.M0(message.suggested_post.schedule_date == 0 ? 2131747929 : 2131743968, null), false, new cf7((Object) qv1Var, (Object) message, (Object) wdVarArr, (Object) k97Var, (Object) o1Var, (byte) 19));
                wdVarArr[0] = s0;
                s0.setOnDismissListener(o1Var);
                if (z6 && n.a == dk.a) {
                    r21 a = s21.a(gw1Var2.getParentActivity());
                    nvbVar = ((e) gw1Var2).resourceProvider;
                    z31 G = new h41(a, nvbVar).G(R.raw.info, 10, fg6.M0(2131743983, null));
                    G.j = 60000;
                    G.k(true);
                    z31VarArr[0] = G;
                    return;
                }
                return;
            case 7:
                ew1 ew1Var = (ew1) this.c;
                ew1Var.s((m14) this.d, (TLRPC.WallPaper) this.e, this.b);
                ew1Var.p(ew1Var.h);
                uu1 uu1Var = ew1Var.G.m1;
                if (uu1Var == null || (huaVar = uu1Var.M) == null) {
                    return;
                }
                huaVar.invalidate();
                return;
            case 8:
                g52 g52Var = (g52) this.c;
                String str2 = (String) this.d;
                boolean z7 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                g52Var.getClass();
                String lowerCase = str2.trim().toLowerCase();
                byte b5 = 15;
                if (lowerCase.length() == 0) {
                    ul.e3(new kz1(g52Var, new ArrayList(), b5));
                    return;
                }
                String S0 = fg6.D0().S0(lowerCase, true, false);
                if (!lowerCase.equals(S0) && S0.length() != 0) {
                    str = S0;
                }
                int i7 = (str != null ? 1 : 0) + 1;
                String[] strArr = new String[i7];
                strArr[0] = lowerCase;
                if (str != null) {
                    strArr[1] = str;
                }
                ArrayList arrayList4 = new ArrayList();
                if (!z7) {
                    for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                        a52 a52Var = (a52) arrayList3.get(i8);
                        File file = a52Var.f;
                        if (file != null && !file.isDirectory()) {
                            int i9 = 0;
                            while (true) {
                                if (i9 < i7) {
                                    String str3 = strArr[i9];
                                    String str4 = a52Var.b;
                                    if (str4 != null ? str4.toLowerCase().contains(str3) : false) {
                                        arrayList4.add(a52Var);
                                    } else {
                                        i9++;
                                    }
                                }
                            }
                        }
                    }
                }
                ul.e3(new kz1(g52Var, arrayList4, b5));
                return;
            case 9:
                ob2 ob2Var = (ob2) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                boolean z8 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported = (TLRPC.TL_chatInviteExported) tLObject;
                    ob2Var.m0 = tL_chatInviteExported;
                    TLRPC.ChatFull chatFull = ob2Var.Z;
                    if (chatFull != null) {
                        chatFull.exported_invite = tL_chatInviteExported;
                    }
                    if (z8) {
                        if (ob2Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(ob2Var.getParentActivity());
                        alertDialog$Builder2.a.U = fg6.M0(2131745697, null);
                        alertDialog$Builder2.a.S = fg6.M0(2131745695, null);
                        alertDialog$Builder2.g(fg6.M0(2131747506, null), null);
                        ob2Var.showDialog(alertDialog$Builder2.a);
                    }
                }
                w96 w96Var = ob2Var.H;
                if (w96Var != null) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported2 = ob2Var.m0;
                    w96Var.setLink(tL_chatInviteExported2 != null ? tL_chatInviteExported2.link : null);
                    ob2Var.H.c(ob2Var.m0, ob2Var.a0);
                    return;
                }
                return;
            case 10:
                dc2 dc2Var = (dc2) this.d;
                TLRPC.Chat chat3 = (TLRPC.Chat) this.c;
                boolean z9 = this.b;
                y06 y06Var = (y06) this.e;
                chat3.join_to_send = z9;
                qh7 messagesController = dc2Var.y.d.getMessagesController();
                long j = chat3.id;
                we7 we7Var = new we7((Object) dc2Var, z9, (Object) chat3, (byte) 14);
                cc2 cc2Var = new cc2(dc2Var, y06Var, (byte) 1);
                messagesController.getClass();
                TLRPC.TL_channels_toggleJoinToSend tL_channels_toggleJoinToSend = new TLRPC.TL_channels_toggleJoinToSend();
                tL_channels_toggleJoinToSend.channel = messagesController.h1(j);
                tL_channels_toggleJoinToSend.enabled = z9;
                messagesController.getConnectionsManager().sendRequest(tL_channels_toggleJoinToSend, new ua5(messagesController, we7Var, cc2Var, (byte) 22), 64);
                return;
            case 11:
                dc2 dc2Var2 = (dc2) this.d;
                TLRPC.Chat chat4 = (TLRPC.Chat) this.c;
                boolean z10 = this.b;
                x06 x06Var = (x06) this.e;
                chat4.join_request = z10;
                qh7 messagesController2 = dc2Var2.y.d.getMessagesController();
                long j2 = chat4.id;
                byte b6 = 0;
                messagesController2.r5(j2, 0L, z10, false, false, new bc2(dc2Var2, b6), new cc2(dc2Var2, x06Var, b6));
                return;
            case 12:
                qe2 qe2Var = (qe2) this.c;
                boolean z11 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TL_phone.getGroupParticipants getgroupparticipants = (TL_phone.getGroupParticipants) this.e;
                qe2Var.u = false;
                if (z11) {
                    qe2Var.v = false;
                }
                if (tLObject2 != null) {
                    TL_phone.groupParticipants groupparticipants = (TL_phone.groupParticipants) tLObject2;
                    qh7.s1(qe2Var.C.a).k4(groupparticipants.users, false);
                    qh7.s1(qe2Var.C.a).d4(groupparticipants.chats, false);
                    qe2Var.n(groupparticipants.participants, z11, getgroupparticipants.offset, groupparticipants.next_offset, groupparticipants.version, groupparticipants.count);
                    return;
                }
                return;
            case 13:
                vg2 vg2Var = (vg2) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                ResultCallback resultCallback = (ResultCallback) this.e;
                boolean z12 = this.b;
                vg2Var.b = new ArrayList(arrayList5);
                resultCallback.onComplete(vg2Var.d((z12 ? 1 : 0) | 2));
                return;
            case 14:
                nx2 nx2Var = (nx2) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                boolean z13 = this.b;
                String str5 = (String) this.e;
                int size2 = arrayList6.size();
                boolean z14 = false;
                int i10 = 0;
                while (i10 < size2) {
                    Object obj3 = arrayList6.get(i10);
                    i10++;
                    TLRPC.User user = (TLRPC.User) obj3;
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) nx2Var.g0.get(Long.valueOf(user.id));
                    if (tL_contact != null) {
                        nx2Var.f0.remove(tL_contact);
                        nx2Var.g0.remove(Long.valueOf(user.id));
                        z14 = true;
                    }
                }
                if (z14) {
                    nx2Var.d(false);
                }
                yt7 notificationCenter = nx2Var.getNotificationCenter();
                int i11 = qh7.w5;
                notificationCenter.k(2, 1);
                nx2Var.getNotificationCenter().k(25, new Object[0]);
                if (z13) {
                    yt7.e().k(yt7.U4, 1, fg6.a0("DeletedFromYourContacts", null, 2131751424, str5));
                    return;
                }
                return;
            case 15:
                wn3 wn3Var = (wn3) this.c;
                boolean z15 = this.b;
                w95 w95Var = (w95) this.d;
                tn3 tn3Var = (tn3) this.e;
                if (z15) {
                    return;
                }
                wn3Var.c = tn3Var;
                w95Var.setRightText(wn3Var.H(tn3Var));
                w95Var.setRightTextMargin(6);
                wn3Var.J.clear();
                wn3Var.d = true;
                wn3Var.f();
                wn3Var.P();
                return;
            case 16:
                py3 py3Var = (py3) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                String str6 = (String) this.e;
                boolean z16 = this.b;
                ry3 ry3Var = py3Var.s;
                if (py3Var.r) {
                    if (tLObject3 instanceof TLRPC.messages_BotResults) {
                        TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject3;
                        iz3 iz3Var = ry3Var.r;
                        ArrayList arrayList7 = ry3Var.n;
                        int i12 = iz3.y1;
                        gk7.a0(iz3Var.a).x1(str6, messages_botresults);
                        py3Var.h = messages_botresults.next_offset;
                        if (z16) {
                            arrayList7.clear();
                        }
                        arrayList7.size();
                        arrayList7.addAll(messages_botresults.results);
                        py3Var.f();
                    }
                    ry3Var.d.c(false);
                    py3Var.r = false;
                    return;
                }
                return;
            case 17:
                Context context = (Context) this.c;
                boolean z17 = this.b;
                x84 x84Var = (x84) this.d;
                cn8 cn8Var = (cn8) this.e;
                jy6 c = jy6.c(context);
                if (c == null) {
                    vnd.f("ExoPlayerImpl", "MediaMetricsService unavailable.");
                    return;
                }
                if (z17) {
                    ic3 ic3Var = x84Var.s;
                    ic3Var.getClass();
                    ic3Var.f.a(c);
                }
                LogSessionId e = c.e();
                synchronized (cn8Var) {
                    bn8 bn8Var = cn8Var.b;
                    bn8Var.getClass();
                    bn8Var.a(e);
                }
                return;
            case 18:
                String str7 = (String) this.c;
                boolean z18 = this.b;
                qy0 qy0Var = (qy0) this.d;
                nvb nvbVar3 = (nvb) this.e;
                ul.g(str7);
                hy0 hy0Var = qy0Var.c;
                if (z18) {
                    new h41(hy0Var, nvbVar3).i(fg6.M0(2131746970, null)).j();
                    return;
                } else {
                    new h41(hy0Var, nvbVar3).k(false).j();
                    return;
                }
            case 19:
                qy0 qy0Var2 = (qy0) this.c;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.d;
                boolean z19 = this.b;
                wd wdVar = (wd) this.e;
                if (qy0Var2 != null && !qy0Var2.I) {
                    qy0Var2.r0(true);
                    editTextBoldCursor.requestFocus();
                    if (z19) {
                        ul.e3(new l(editTextBoldCursor, b3));
                        return;
                    }
                    return;
                }
                if (wdVar == null || !wdVar.isShowing()) {
                    return;
                }
                wdVar.n(true);
                editTextBoldCursor.requestFocus();
                if (z19) {
                    ul.e3(new l(editTextBoldCursor, (byte) 4));
                    return;
                }
                return;
            case 20:
                td5 td5Var = (td5) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLRPC.ChatFull chatFull2 = (TLRPC.ChatFull) this.e;
                boolean z20 = this.b;
                if (tLObject4 instanceof TLRPC.TL_chatInviteExported) {
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = (TLRPC.TL_chatInviteExported) tLObject4;
                    if (chatFull2 != null) {
                        chatFull2.exported_invite = tL_chatInviteExported3;
                        return;
                    } else {
                        td5Var.j1(null, tL_chatInviteExported3.link, true, z20);
                        return;
                    }
                }
                return;
            case 21:
                lh5 lh5Var = (lh5) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                boolean z21 = this.b;
                if (tL_error2 == null) {
                    lh5Var.f = (TLRPC.TL_chatInviteExported) tLObject5;
                    if (z21) {
                        if (lh5Var.getParentActivity() == null) {
                            return;
                        }
                        AlertDialog$Builder alertDialog$Builder3 = new AlertDialog$Builder(lh5Var.getParentActivity());
                        alertDialog$Builder3.a.U = fg6.M0(2131745697, null);
                        alertDialog$Builder3.a.S = fg6.M0(2131745695, null);
                        alertDialog$Builder3.g(fg6.M0(2131747506, null), null);
                        lh5Var.showDialog(alertDialog$Builder3.a);
                    }
                }
                lh5Var.e = false;
                lh5Var.a.f();
                return;
            case 22:
                v06 v06Var = (v06) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                boolean z22 = this.b;
                TLRPC.TL_messages_importChatInvite tL_messages_importChatInvite = (TLRPC.TL_messages_importChatInvite) this.e;
                e eVar = v06Var.j1;
                if (eVar == null || eVar.getParentActivity() == null) {
                    return;
                }
                if (tL_error3 != null) {
                    if ("INVITE_REQUEST_SENT".equals(tL_error3.text)) {
                        v06Var.setOnDismissListener(new r06(v06Var, z22, (byte) 1));
                    } else {
                        xj.c0(v06Var.a, tL_error3, eVar, tL_messages_importChatInvite, new Object[0]);
                    }
                }
                v06Var.dismiss();
                return;
            case 23:
                MediaController mediaController = (MediaController) this.c;
                bh7 bh7Var = (bh7) this.d;
                k5 k5Var = (k5) this.e;
                boolean z23 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                TLRPC.TL_document tL_document = new TLRPC.TL_document();
                tL_document.access_hash = bh7Var.b;
                tL_document.id = bh7Var.a;
                tL_document.mime_type = "sound/ogg";
                tL_document.file_reference = bh7Var.c;
                tL_document.dc_id = ConnectionsManager.getInstance(k5Var.a).getCurrentDatacenterId();
                df4.H(k5Var.a);
                byte b7 = 1;
                File L = df4.L(tL_document, null, true, true);
                if (!L.exists()) {
                    ul.e3(new qq6(k5Var, tL_document, b4));
                    return;
                } else {
                    if (z23) {
                        return;
                    }
                    ul.e3(new qq6(mediaController, L, b7));
                    return;
                }
            case 24:
                MediaController mediaController2 = (MediaController) this.c;
                File file2 = (File) this.d;
                boolean z24 = this.b;
                TLRPC.TL_document tL_document2 = (TLRPC.TL_document) this.e;
                ConcurrentHashMap concurrentHashMap2 = MediaController.W1;
                mediaController2.getClass();
                if (file2.exists()) {
                    yw6.d0(mediaController2.i1).E1(mediaController2.n1, mediaController2.o1, tw6.a(mediaController2, file2.getAbsolutePath(), z24));
                } else {
                    boolean z25 = j21.a;
                    if4.g(new RuntimeException("file not found :( recordTimeCount " + mediaController2.l1 + " writedFrames" + mediaController2.m1), true);
                }
                tL_document2.date = ConnectionsManager.getInstance(mediaController2.i1).getCurrentTime();
                tL_document2.size = (int) file2.length();
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                tL_documentAttributeAudio.voice = true;
                byte[] waveform = MediaController.getWaveform(file2.getAbsolutePath());
                tL_documentAttributeAudio.waveform = waveform;
                if (waveform != null) {
                    tL_documentAttributeAudio.flags |= 4;
                }
                tL_documentAttributeAudio.duration = mediaController2.l1 / 1000.0d;
                tL_document2.attributes.clear();
                tL_document2.attributes.add(tL_documentAttributeAudio);
                yt7.f(mediaController2.i1).k(yt7.q2, new Object[0]);
                yt7.f(mediaController2.i1).k(yt7.t2, Integer.valueOf(mediaController2.h1), tL_document2, file2.getAbsolutePath());
                mediaController2.b0(false);
                return;
            case 25:
                yw6 yw6Var = (yw6) this.c;
                ArrayList arrayList8 = (ArrayList) this.d;
                boolean z26 = this.b;
                ArrayList arrayList9 = (ArrayList) this.e;
                yw6Var.getMessagesController().k4(arrayList8, z26);
                yw6Var.getMessagesController().d4(arrayList9, z26);
                return;
            case 26:
                yw6 yw6Var2 = (yw6) this.c;
                boolean z27 = this.b;
                ArrayList arrayList10 = (ArrayList) this.d;
                qm6 qm6Var = (qm6) this.e;
                try {
                    yw6Var2.getMessagesStorage().b.beginTransaction();
                    if (z27) {
                        try {
                            executeFast = yw6Var2.getMessagesStorage().b.executeFast("UPDATE scheduled_messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        } catch (Exception e2) {
                            e = e2;
                            z = true;
                            if4.g(e, z);
                            return;
                        }
                    } else {
                        executeFast = yw6Var2.getMessagesStorage().b.executeFast("UPDATE messages_v2 SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                        sQLitePreparedStatement3 = yw6Var2.getMessagesStorage().b.executeFast("UPDATE messages_topics SET replydata = ?, reply_to_message_id = ? WHERE mid = ? AND uid = ?");
                    }
                    int i13 = 0;
                    while (i13 < arrayList10.size()) {
                        TLRPC.Message message2 = (TLRPC.Message) arrayList10.get(i13);
                        SparseArray sparseArray = (SparseArray) qm6Var.f(k97.B0(message2));
                        if (sparseArray == null || (arrayList2 = (ArrayList) sparseArray.get(message2.id)) == null) {
                            b = b4;
                            sQLitePreparedStatement = sQLitePreparedStatement3;
                        } else {
                            k97.r5(message2);
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message2.getObjectSize());
                            message2.serializeToStream(nativeByteBuffer);
                            int i14 = i3;
                            while (i14 < arrayList2.size()) {
                                k97 k97Var2 = (k97) arrayList2.get(i14);
                                while (i3 < b4) {
                                    SQLitePreparedStatement sQLitePreparedStatement4 = i3 == 0 ? executeFast : sQLitePreparedStatement3;
                                    if (sQLitePreparedStatement4 == null) {
                                        b2 = b4;
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                    } else {
                                        sQLitePreparedStatement4.requery();
                                        sQLitePreparedStatement4.bindByteBuffer(i2, nativeByteBuffer);
                                        sQLitePreparedStatement4.bindInteger(b4, message2.id);
                                        sQLitePreparedStatement4.bindInteger(3, k97Var2.f1());
                                        b2 = b4;
                                        sQLitePreparedStatement2 = sQLitePreparedStatement3;
                                        sQLitePreparedStatement4.bindLong(4, k97.B0(k97Var2.k));
                                        sQLitePreparedStatement4.step();
                                    }
                                    i3++;
                                    sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                    b4 = b2;
                                    i2 = 1;
                                }
                                i14++;
                                i2 = 1;
                                i3 = 0;
                            }
                            b = b4;
                            sQLitePreparedStatement = sQLitePreparedStatement3;
                            nativeByteBuffer.reuse();
                        }
                        i13++;
                        sQLitePreparedStatement3 = sQLitePreparedStatement;
                        b4 = b;
                        i2 = 1;
                        i3 = 0;
                    }
                    SQLitePreparedStatement sQLitePreparedStatement5 = sQLitePreparedStatement3;
                    executeFast.dispose();
                    if (sQLitePreparedStatement5 != null) {
                        sQLitePreparedStatement5.dispose();
                    }
                    yw6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    e = e3;
                    z = true;
                }
                break;
            case 27:
                yw6 yw6Var3 = (yw6) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                SharedPreferences sharedPreferences = (SharedPreferences) this.e;
                boolean z28 = this.b;
                if (tLObject6 instanceof TLRPC.TL_emojiList) {
                    SerializedData serializedData = new SerializedData(tLObject6.getObjectSize());
                    tLObject6.serializeToStream(serializedData);
                    SharedPreferences.Editor edit = sharedPreferences.edit();
                    if (z28) {
                        yw6Var3.M1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("profile", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("profile_last_check", System.currentTimeMillis());
                    } else {
                        yw6Var3.N1 = (TLRPC.TL_emojiList) tLObject6;
                        edit.putString("group", Utilities.f(serializedData.toByteArray()));
                        edit.putLong("group_last_check", System.currentTimeMillis());
                    }
                    edit.apply();
                    return;
                }
                return;
            case 28:
                yw6 yw6Var4 = (yw6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                String str8 = (String) this.e;
                boolean z29 = this.b;
                if (tLObject7 instanceof TLRPC.TL_messages_stickerSet) {
                    yw6Var4.u1(str8, z29, (TLRPC.TL_messages_stickerSet) tLObject7, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                } else {
                    yw6Var4.u1(str8, z29, null, false, (int) (System.currentTimeMillis() / 1000));
                    return;
                }
            default:
                qh7 qh7Var = (qh7) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                boolean z30 = this.b;
                TLRPC.TL_contacts_getBlocked tL_contacts_getBlocked = (TLRPC.TL_contacts_getBlocked) this.e;
                LongSparseIntArray longSparseIntArray = qh7Var.z0;
                if (tLObject8 != null) {
                    TLRPC.contacts_Blocked contacts_blocked = (TLRPC.contacts_Blocked) tLObject8;
                    qh7Var.k4(contacts_blocked.users, false);
                    qh7Var.d4(contacts_blocked.chats, false);
                    qh7Var.getMessagesStorage().o1(contacts_blocked.users, contacts_blocked.chats, true, true);
                    if (z30) {
                        longSparseIntArray.clear();
                    }
                    qh7Var.A0 = Math.max(contacts_blocked.count, contacts_blocked.blocked.size());
                    qh7Var.B0 = contacts_blocked.blocked.size() < tL_contacts_getBlocked.limit;
                    int size3 = contacts_blocked.blocked.size();
                    for (int i15 = 0; i15 < size3; i15++) {
                        longSparseIntArray.put(k97.C1(contacts_blocked.blocked.get(i15).peer_id), 1);
                    }
                    qh7Var.y0 = false;
                    qh7Var.getNotificationCenter().k(46, new Object[0]);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ zg(dc2 dc2Var, TLRPC.Chat chat, boolean z, Runnable runnable, byte b) {
        this.a = b;
        this.d = dc2Var;
        this.c = chat;
        this.b = z;
        this.e = runnable;
    }

    public /* synthetic */ zg(h41 h41Var, boolean z, TLRPC.Chat chat, nvb nvbVar) {
        this.a = (byte) 1;
        this.d = h41Var;
        this.b = z;
        this.c = chat;
        this.e = nvbVar;
    }

    public /* synthetic */ zg(Object obj, Object obj2, Object obj3, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = z;
    }

    public /* synthetic */ zg(Object obj, Object obj2, boolean z, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
        this.e = obj3;
    }

    public /* synthetic */ zg(Object obj, boolean z, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
        this.e = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ zg(String str, int i, qy0 qy0Var, nvb nvbVar) {
        this.a = (byte) 18;
        this.c = str;
        this.b = i;
        this.d = qy0Var;
        this.e = nvbVar;
    }

    public /* synthetic */ zg(boolean z, TLRPC.Chat chat, AlertDialog$Builder alertDialog$Builder, boolean[] zArr) {
        this.a = (byte) 0;
        this.b = z;
        this.c = chat;
        this.d = alertDialog$Builder;
        this.e = zArr;
    }
}
