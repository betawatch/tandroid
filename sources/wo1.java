// default package

import android.content.SharedPreferences;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wo1(String str, String[] strArr, qkc qkcVar) {
        this.a = (byte) 14;
        this.d = str;
        this.b = strArr;
        this.c = qkcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03c3 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23, types: [int] */
    /* JADX WARN: Type inference failed for: r12v26 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        int i;
        az1 az1Var;
        Editable text;
        boolean z2;
        ArrayList arrayList;
        String str;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i2;
        vn6 vn6Var;
        vn6 vn6Var2;
        int i3;
        ArrayList arrayList4;
        vn6 vn6Var3;
        int size;
        int i4;
        TLRPC.Chat chat;
        vn6 vn6Var4;
        String str2 = "";
        byte b = 12;
        String str3 = " ";
        byte b2 = 26;
        byte b3 = 25;
        int i5 = 2;
        String str4 = null;
        int i6 = 1;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                hw1 hw1Var = (hw1) this.b;
                uz5 uz5Var = (uz5) this.c;
                String str5 = (String) this.d;
                uz5Var.v();
                fr7 fr7Var = new fr7(hw1Var, hw1Var.getParentActivity());
                fr7Var.C0(str5, false);
                fr7Var.show();
                break;
            case 1:
                ((hw1) this.b).n9((TLObject) this.c, (TLRPC.User) this.d);
                break;
            case 2:
                ((hw1) this.b).v9((TLRPC.TL_error) this.c, (TLRPC.TL_messages_editMessage) this.d);
                break;
            case 3:
                hw1 hw1Var2 = (hw1) this.b;
                zk7 zk7Var = (zk7) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                hw1Var2.f = zk7Var.i0(hw1Var2.h.user_id);
                countDownLatch.countDown();
                break;
            case 4:
                ku1 ku1Var = (ku1) this.b;
                TLObject tLObject = (TLObject) this.c;
                ca7 ca7Var = (ca7) this.d;
                lu1 lu1Var = ku1Var.c;
                if (tLObject instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                    qu1 qu1Var = lu1Var.a;
                    hw1 hw1Var3 = qu1Var.R;
                    qu1Var.R.getMessagesController().k4(tL_photos_photo.users, false);
                    TLRPC.User X1 = hw1Var3.getMessagesController().X1(Long.valueOf(hw1Var3.getUserConfig().n));
                    if ((tL_photos_photo.photo instanceof TLRPC.TL_photo) && X1 != null) {
                        fh8.a(ca7Var.k.action.photo, X1, false);
                        hw1Var3.getUserConfig().v(X1);
                        hw1Var3.getUserConfig().u(true);
                        z = false;
                        m41.b0(hw1Var3).V(Collections.singletonList(X1), am.V2(jh6.M0(2131754204, null)), am.Q2(jh6.M0(2131754205, null), -1, 0, new jp1(ku1Var, (byte) 8), null), null).j();
                        ca7Var.q = z;
                        break;
                    }
                }
                z = false;
                ca7Var.q = z;
            case 5:
                rv1 rv1Var = (rv1) this.b;
                td2 td2Var = (td2) this.c;
                TLRPC.Document document = (TLRPC.Document) this.d;
                hw1 hw1Var4 = rv1Var.a;
                if (hw1Var4.getParentActivity() != null && document != null) {
                    if ((Build.VERSION.SDK_INT <= 28 || o21.b) && hw1Var4.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        hw1Var4.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        break;
                    } else {
                        ca7 messageObject = td2Var == null ? null : td2Var.getMessageObject();
                        if (messageObject != null && messageObject.k != null) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = messageObject.P3();
                            tL_message.id = messageObject.f1();
                            tL_message.realId = messageObject.M1();
                            tL_message.dialog_id = ca7.B0(messageObject.k);
                            TLRPC.Message message = messageObject.k;
                            tL_message.peer_id = message.peer_id;
                            tL_message.from_id = message.from_id;
                            tL_message.date = message.date;
                            tL_message.message = "";
                            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                            tL_message.media = tL_messageMediaDocument;
                            tL_messageMediaDocument.flags |= 3;
                            tL_messageMediaDocument.document = document;
                            int i7 = tL_message.flags;
                            tL_message.flags = i7 | 512;
                            if (tL_message.from_id != null) {
                                tL_message.flags = i7 | 768;
                            }
                            ArrayList arrayList5 = new ArrayList();
                            i = ((e) hw1Var4).currentAccount;
                            arrayList5.add(new ca7(i, tL_message, false, true));
                            MediaController.e0(hw1Var4.getParentActivity(), hw1Var4.getAccountInstance(), arrayList5, new ev1(rv1Var, document, (byte) 0));
                            break;
                        }
                    }
                }
                break;
            case 6:
                ((rv1) this.b).j((td2) this.c, (TLRPC.User) this.d);
                break;
            case 7:
                ((rv1) this.b).i((td2) this.c, (TLRPC.Chat) this.d, 0, false);
                break;
            case 8:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                String str6 = (String) this.d;
                Runnable runnable = (Runnable) this.c;
                int i8 = ChatActivityEnterView.W7;
                if (!chatActivityEnterView.N2 && (az1Var = chatActivityEnterView.F0) != null && (text = az1Var.getText()) != null) {
                    int length = text.length();
                    if (length > 0 && !Character.isWhitespace(text.charAt(length - 1))) {
                        str2 = " ";
                    }
                    String concat = str2.concat(str6);
                    chatActivityEnterView.s1 = true;
                    chatActivityEnterView.R6 = false;
                    text.insert(length, concat);
                    chatActivityEnterView.F0.setSelection(text.length());
                    if (runnable != null) {
                        runnable.run();
                        break;
                    } else {
                        chatActivityEnterView.n1();
                        am.g3(new uw1(chatActivityEnterView, b3), 420L);
                        break;
                    }
                }
                break;
            case 9:
                ry1 ry1Var = (ry1) this.b;
                bua buaVar = (bua) this.c;
                rfa rfaVar = (rfa) this.d;
                buaVar.getViewTreeObserver().removeOnDrawListener(ry1Var);
                rfaVar.a.setHideAvatar(true);
                break;
            case 10:
                uvc uvcVar = (uvc) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                lz1 lz1Var = (lz1) this.d;
                RectF rectF = new RectF();
                rectF.set(uvcVar.O1);
                if (!rectF.isEmpty()) {
                    uvcVar.getLocationInWindow(new int[2]);
                    frameLayout.getLocationInWindow(new int[2]);
                    int round = Math.round((rectF.left + r4[0]) - r5[0]);
                    int round2 = Math.round((rectF.top + r4[1]) - r5[1]);
                    int round3 = Math.round(rectF.width());
                    int round4 = Math.round(rectF.height());
                    if (lz1Var.getLeft() != round || lz1Var.getTop() != round2 || lz1Var.getWidth() != round3 || lz1Var.getHeight() != round4) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) lz1Var.getLayoutParams();
                        layoutParams.leftMargin = round;
                        layoutParams.topMargin = round2;
                        layoutParams.width = round3;
                        layoutParams.height = round4;
                        lz1Var.layout(round, round2, round3 + round, round4 + round2);
                        break;
                    }
                }
                break;
            case 11:
                d02 d02Var = (d02) this.b;
                Uri uri = (Uri) this.c;
                File file = (File) this.d;
                try {
                    InputStream openInputStream = d02Var.getContext().getContentResolver().openInputStream(uri);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = openInputStream.read(bArr);
                        if (read <= 0) {
                            openInputStream.close();
                            fileOutputStream.close();
                            vt6 vt6Var = new vt6(-1, file.getAbsolutePath(), 0, false, 0, 0);
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(vt6Var);
                            am.f3(new wo1(d02Var, arrayList6, file, b));
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, read);
                            fileOutputStream.flush();
                        }
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                    return;
                }
            case 12:
                ((d02) this.b).L((File) this.d, (ArrayList) this.c);
                break;
            case 13:
                b32 b32Var = (b32) this.b;
                po poVar = (po) this.c;
                b32 b32Var2 = (b32) this.d;
                b32Var.y = null;
                b32Var.R3 = null;
                poVar.e();
                b32Var.E = (byte) 0;
                if (b32Var2 != null) {
                    b32Var2.a();
                }
                ru7.e().k(ru7.m1, 512);
                break;
            case 14:
                String str7 = (String) this.d;
                String[] strArr = (String[]) this.b;
                qkc qkcVar = (qkc) this.c;
                if (TextUtils.equals(str7, strArr[0])) {
                    f56 a = f56.a(str7, am.M(26.0f), false);
                    if (a == null) {
                        a = f56.a(jh6.M0(2131753992, null), am.M(26.0f), false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    am.f3(new pf7(qkcVar, a != null ? a.a : null, z2, b));
                    break;
                }
                break;
            case 15:
                cb2 cb2Var = (cb2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    cb2Var.y0.invitesCount = ((TLRPC.TL_messages_exportedChatInvites) tLObject2).count;
                    cb2Var.getMessagesStorage().y1(cb2Var.y0.invitesCount, cb2Var.w0);
                    cb2Var.v0(false, false);
                    break;
                }
                break;
            case 16:
                jc2 jc2Var = (jc2) this.b;
                String str8 = (String) this.d;
                ArrayList arrayList7 = (ArrayList) this.c;
                jc2Var.getClass();
                String lowerCase = str8.trim().toLowerCase();
                byte b4 = 17;
                if (lowerCase.length() == 0) {
                    am.f3(new wo1(jc2Var, new ArrayList(), new ArrayList(), b4));
                    break;
                } else {
                    String S0 = jh6.D0().S0(lowerCase, true, false);
                    if (lowerCase.equals(S0) || S0.length() == 0) {
                        S0 = null;
                    }
                    int i9 = (S0 != null ? 1 : 0) + 1;
                    String[] strArr2 = new String[i9];
                    strArr2[0] = lowerCase;
                    if (S0 != null) {
                        strArr2[1] = S0;
                    }
                    ArrayList arrayList8 = new ArrayList();
                    ArrayList arrayList9 = new ArrayList();
                    int i10 = 0;
                    while (i10 < arrayList7.size()) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) arrayList7.get(i10);
                        String lowerCase2 = chat2.title.toLowerCase();
                        String S02 = jh6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = str4;
                        }
                        String str9 = str4;
                        char c = 0;
                        int i11 = 0;
                        while (true) {
                            if (i11 < i9) {
                                String str10 = strArr2[i11];
                                if (lowerCase2.startsWith(str10) || gp9.t(str3, str10, lowerCase2) || (S02 != null && (S02.startsWith(str10) || gp9.t(str3, str10, S02)))) {
                                    arrayList = arrayList7;
                                    str = str3;
                                    c = 1;
                                } else {
                                    String str11 = chat2.username;
                                    if (str11 == null || !str11.startsWith(str10)) {
                                        ArrayList<TLRPC.TL_username> arrayList10 = chat2.usernames;
                                        if (arrayList10 == null || arrayList10.isEmpty()) {
                                            arrayList = arrayList7;
                                        } else {
                                            arrayList = arrayList7;
                                            int i12 = 0;
                                            while (i12 < chat2.usernames.size()) {
                                                TLRPC.TL_username tL_username = chat2.usernames.get(i12);
                                                str = str3;
                                                if (tL_username.active && tL_username.username.startsWith(str10)) {
                                                    str9 = tL_username.username;
                                                } else {
                                                    i12++;
                                                    str3 = str;
                                                }
                                            }
                                        }
                                        str = str3;
                                    } else {
                                        str9 = chat2.username;
                                        arrayList = arrayList7;
                                        str = str3;
                                    }
                                    c = 2;
                                }
                                if (c != 0) {
                                    if (c == 1) {
                                        arrayList9.add(am.s0(chat2.title, null, str10));
                                    } else {
                                        arrayList9.add(am.s0(j10.i("@", str9), null, "@" + str10));
                                    }
                                    arrayList8.add(chat2);
                                } else {
                                    i11++;
                                    arrayList7 = arrayList;
                                    str3 = str;
                                }
                            } else {
                                arrayList = arrayList7;
                                str = str3;
                            }
                        }
                        i10++;
                        arrayList7 = arrayList;
                        str3 = str;
                        str4 = null;
                    }
                    am.f3(new wo1((Object) jc2Var, (Object) arrayList8, (Object) arrayList9, (byte) 17));
                    break;
                }
                break;
            case 17:
                ((jc2) this.b).E((ArrayList) this.c, (ArrayList) this.d);
                break;
            case 18:
                xc2 xc2Var = (xc2) this.b;
                ArrayList arrayList11 = (ArrayList) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                for (int i13 = 0; i13 < arrayList11.size(); i13++) {
                    ((View) arrayList11.get(i13)).setVisibility(0);
                }
                boolean z4 = false;
                for (int i14 = 0; i14 < arrayList12.size(); i14++) {
                    if (xc2Var.A.remove(arrayList12.get(i14))) {
                        xc2Var.d((zf9) arrayList12.get(i14));
                        z4 = true;
                    }
                }
                if (z4) {
                    xc2Var.G();
                }
                xc2Var.K.removeAll(arrayList11);
                break;
            case 19:
                xc2 xc2Var2 = (xc2) this.b;
                View view = (View) this.c;
                zf9 zf9Var = (zf9) this.d;
                view.setVisibility(0);
                if (xc2Var2.A.remove(zf9Var)) {
                    xc2Var2.d(zf9Var);
                    xc2Var2.G();
                }
                xc2Var2.K.remove(view);
                break;
            case 20:
                kg2 kg2Var = (kg2) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                iwb iwbVar = (iwb) this.d;
                HashMap hashMap = kg2Var.s;
                if (tLObject3 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject3;
                    String s = gf4.s(null, wallPaper.document);
                    if (!hashMap.containsKey(s)) {
                        hashMap.put(s, iwbVar);
                        gf4.H(iwbVar.F).Z(wallPaper.document, wallPaper, 1, 1);
                        break;
                    }
                } else {
                    iwbVar.f = true;
                    break;
                }
                break;
            case 21:
                zh2 zh2Var = (zh2) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                vn6 vn6Var5 = zh2Var.L;
                vn6 vn6Var6 = zh2Var.M;
                int i15 = zh2Var.e1;
                vn6 vn6Var7 = zh2Var.K;
                int i16 = zh2Var.O;
                ArrayList arrayList15 = zh2Var.F;
                int i17 = 0;
                int i18 = 0;
                while (i18 < arrayList13.size()) {
                    TLRPC.TL_channels_getParticipants tL_channels_getParticipants = (TLRPC.TL_channels_getParticipants) arrayList13.get(i18);
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) arrayList14.get(i18);
                    if (tL_channels_getParticipants == null || tL_channels_channelParticipants == null) {
                        arrayList2 = arrayList13;
                        arrayList3 = arrayList14;
                        i2 = i18;
                        vn6Var = vn6Var7;
                    } else {
                        if (i16 == i6) {
                            i3 = i6;
                            vn6Var2 = vn6Var7;
                            zh2Var.getMessagesController().T3(zh2Var.N, tL_channels_channelParticipants);
                        } else {
                            vn6Var2 = vn6Var7;
                            i3 = i6;
                        }
                        zh2Var.getMessagesController().k4(tL_channels_channelParticipants.users, z3);
                        zh2Var.getMessagesController().d4(tL_channels_channelParticipants.chats, z3);
                        long e = zh2Var.getUserConfig().e();
                        if (i15 != 0) {
                            ?? r12 = z3;
                            while (true) {
                                if (r12 < tL_channels_channelParticipants.participants.size()) {
                                    if (ca7.C1(tL_channels_channelParticipants.participants.get(r12).peer) == e) {
                                        tL_channels_channelParticipants.participants.remove((int) r12);
                                    } else {
                                        r12++;
                                    }
                                }
                            }
                        }
                        if (i16 == 2) {
                            zh2Var.k1--;
                            TLRPC.ChannelParticipantsFilter channelParticipantsFilter = tL_channels_getParticipants.filter;
                            if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsContacts) {
                                arrayList4 = zh2Var.H;
                                vn6Var3 = vn6Var6;
                            } else if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsBots) {
                                arrayList4 = zh2Var.G;
                                vn6Var3 = vn6Var5;
                            }
                            arrayList4.clear();
                            arrayList4.addAll(tL_channels_channelParticipants.participants);
                            size = tL_channels_channelParticipants.participants.size();
                            arrayList2 = arrayList13;
                            i4 = 0;
                            while (true) {
                                arrayList3 = arrayList14;
                                if (i4 >= size) {
                                    TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i4);
                                    int i19 = i18;
                                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants2 = tL_channels_channelParticipants;
                                    if (channelParticipant.user_id == e) {
                                        arrayList4.remove(channelParticipant);
                                    } else {
                                        vn6Var3.k(ca7.C1(channelParticipant.peer), channelParticipant);
                                    }
                                    i4++;
                                    arrayList14 = arrayList3;
                                    i18 = i19;
                                    tL_channels_channelParticipants = tL_channels_channelParticipants2;
                                } else {
                                    i2 = i18;
                                    int size2 = arrayList4.size() + i17;
                                    if (i16 == 2) {
                                        int size3 = arrayList15.size();
                                        int i20 = 0;
                                        while (i20 < size3) {
                                            TLObject tLObject4 = (TLObject) arrayList15.get(i20);
                                            if (tLObject4 instanceof TLRPC.ChannelParticipant) {
                                                long C1 = ca7.C1(((TLRPC.ChannelParticipant) tLObject4).peer);
                                                if (vn6Var6.f(C1) == null && vn6Var5.f(C1) == null && !(i15 == i3 && C1 > 0 && rjc.z(zh2Var.getMessagesController().X1(Long.valueOf(C1))))) {
                                                    vn6Var4 = vn6Var2;
                                                } else {
                                                    arrayList15.remove(i20);
                                                    vn6Var4 = vn6Var2;
                                                    vn6Var4.l(C1);
                                                    i20--;
                                                    size3--;
                                                }
                                            } else {
                                                arrayList15.remove(i20);
                                                i20--;
                                                size3--;
                                                vn6Var4 = vn6Var2;
                                            }
                                            i20++;
                                            vn6Var2 = vn6Var4;
                                            i3 = 1;
                                        }
                                    }
                                    vn6Var = vn6Var2;
                                    if ((i16 == 0 || i16 == 3 || i16 == 2) && (chat = zh2Var.n) != null && chat.megagroup) {
                                        TLRPC.ChatFull chatFull = zh2Var.r;
                                        if ((chatFull instanceof TLRPC.TL_channelFull) && chatFull.participants_count <= 200) {
                                            Collections.sort(arrayList4, new fh2(zh2Var, zh2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
                                            i17 = size2;
                                        }
                                    }
                                    if (i16 == 1) {
                                        try {
                                            Collections.sort(arrayList15, new va((byte) 26));
                                        } catch (Exception e2) {
                                            lf4.g(e2, true);
                                        }
                                    }
                                    i17 = size2;
                                }
                            }
                        } else {
                            vn6Var2.b();
                        }
                        arrayList4 = arrayList15;
                        vn6Var3 = vn6Var2;
                        arrayList4.clear();
                        arrayList4.addAll(tL_channels_channelParticipants.participants);
                        size = tL_channels_channelParticipants.participants.size();
                        arrayList2 = arrayList13;
                        i4 = 0;
                        while (true) {
                            arrayList3 = arrayList14;
                            if (i4 >= size) {
                            }
                            i4++;
                            arrayList14 = arrayList3;
                            i18 = i19;
                            tL_channels_channelParticipants = tL_channels_channelParticipants2;
                        }
                    }
                    i18 = i2 + 1;
                    arrayList14 = arrayList3;
                    vn6Var7 = vn6Var;
                    arrayList13 = arrayList2;
                    i5 = 2;
                    i6 = 1;
                    z3 = false;
                }
                if (i16 != i5 || zh2Var.k1 <= 0) {
                    vh2 vh2Var = zh2Var.a;
                    zh2Var.D0(vh2Var != null ? vh2Var.d.d1 : 0);
                    zh2Var.Q = false;
                    zh2Var.R = true;
                    xta xtaVar = zh2Var.f;
                    if (xtaVar != null) {
                        xtaVar.setVisibility((i16 != 0 || i17 > 5) ? 0 : 8);
                    }
                }
                zh2Var.G0();
                vh2 vh2Var2 = zh2Var.a;
                if (vh2Var2 != null) {
                    bv bvVar = zh2Var.c;
                    bvVar.X1 = zh2Var.B1;
                    bvVar.Y1 = false;
                    vh2Var2.f();
                    gbb gbbVar = zh2Var.b;
                    if (gbbVar != null && zh2Var.a.d.d1 == 0 && zh2Var.R) {
                        gbbVar.e(false, true);
                    }
                }
                zh2Var.resumeDelayedFragmentAnimation();
                break;
            case 22:
                bi2 bi2Var = (bi2) this.b;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) this.c;
                TL_account.TL_businessBotRecipients tL_businessBotRecipients = (TL_account.TL_businessBotRecipients) this.d;
                h51.a(bi2Var.a).b();
                bi2Var.dismiss();
                tL_connectedBot.recipients = tL_businessBotRecipients;
                e S = LaunchActivity.S();
                if (S != null) {
                    m41.b0(S).Q(R.raw.contact_check, 36, jh6.a0(null, null, 2131752759, rjc.r(bi2Var.P1))).j();
                    break;
                }
                break;
            case 23:
                SpannableString spannableString = (SpannableString) this.b;
                it4 it4Var = (it4) this.c;
                tg2 tg2Var = (tg2) this.d;
                lm2.a(spannableString, 0, spannableString.length(), (a86) it4Var.b);
                tg2Var.run();
                break;
            case 24:
                SpannableString spannableString2 = (SpannableString) this.b;
                it4 it4Var2 = (it4) this.c;
                yq2 yq2Var = (yq2) this.d;
                lm2.a(spannableString2, 0, spannableString2.length(), (a86) it4Var2.b);
                yq2Var.a(spannableString2);
                break;
            case 25:
                nkc.X(((e37) this.c).l, new bc2((x27) this.b, (yu2) this.d, b2));
                break;
            case 26:
                ((qkc) this.b).a((TLRPC.Updates) this.c, (TLRPC.TL_error) this.d);
                break;
            case 27:
                px2 px2Var = (px2) this.b;
                ArrayList arrayList16 = (ArrayList) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                for (int i21 = 0; i21 < arrayList16.size(); i21++) {
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList16.get(i21);
                    if (px2Var.g0.get(Long.valueOf(tL_contact.user_id)) == null) {
                        px2Var.f0.add(tL_contact);
                        px2Var.g0.put(Long.valueOf(tL_contact.user_id), tL_contact);
                    }
                }
                for (int i22 = 0; i22 < arrayList17.size(); i22++) {
                    Long l = (Long) arrayList17.get(i22);
                    TLRPC.TL_contact tL_contact2 = (TLRPC.TL_contact) px2Var.g0.get(l);
                    if (tL_contact2 != null) {
                        px2Var.f0.remove(tL_contact2);
                        px2Var.g0.remove(l);
                    }
                }
                if (!arrayList16.isEmpty()) {
                    px2Var.N();
                    Utilities.h.b(new ex2(px2Var, new ArrayList(px2Var.f0), false ? 1 : 0));
                }
                px2Var.F(px2.q(px2Var.Z), false, false, false, false, true, false);
                px2Var.d(!arrayList16.isEmpty());
                px2Var.getNotificationCenter().k(25, new Object[0]);
                break;
            case 28:
                px2 px2Var2 = (px2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                int i23 = 0;
                boolean z5 = false;
                while (i23 < updates.users.size()) {
                    TLRPC.User user2 = updates.users.get(i23);
                    boolean z6 = z5;
                    if (user2.contact) {
                        mx2 mx2Var = (mx2) px2Var2.a0.get(user2.phone);
                        z6 = z5;
                        if (mx2Var != null) {
                            String a2 = mx2.a(mx2Var.i, mx2Var.j);
                            String a3 = mx2.a(user.first_name, user.last_name);
                            z6 = z5;
                            if (mx2Var.m == null) {
                                mx2Var.m = user;
                                if (!a2.equals(a3)) {
                                    ArrayList arrayList18 = (ArrayList) px2Var2.c0.get(a3);
                                    if (arrayList18 == null) {
                                        arrayList18 = new ArrayList();
                                        px2Var2.c0.put(a3, arrayList18);
                                        px2Var2.d0.add(a3);
                                    }
                                    arrayList18.add(mx2Var);
                                    ArrayList arrayList19 = (ArrayList) px2Var2.c0.get(a2);
                                    if (arrayList19 != null) {
                                        int size4 = arrayList19.size();
                                        int i24 = 0;
                                        while (true) {
                                            if (i24 < size4) {
                                                Object obj = arrayList19.get(i24);
                                                i24++;
                                                if (obj instanceof mx2) {
                                                    mx2 mx2Var2 = (mx2) obj;
                                                    if (mx2Var2.a == mx2Var.a) {
                                                        if (arrayList19.remove(mx2Var2) && arrayList19.isEmpty()) {
                                                            px2Var2.c0.remove(a2);
                                                            px2Var2.d0.remove(a2);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                z6 = true;
                            }
                        }
                    }
                    if (user2.contact && px2Var2.g0.get(Long.valueOf(user2.id)) == null) {
                        TLRPC.TL_contact tL_contact3 = new TLRPC.TL_contact();
                        tL_contact3.user_id = user2.id;
                        px2Var2.f0.add(tL_contact3);
                        px2Var2.g0.put(Long.valueOf(tL_contact3.user_id), tL_contact3);
                    }
                    i23++;
                    z5 = z6;
                }
                px2Var2.d(true);
                if (z5) {
                    px2Var2.E(px2Var2.c0, px2Var2.d0, px2Var2.e0, false);
                }
                px2Var2.getNotificationCenter().k(25, new Object[0]);
                break;
            default:
                px2 px2Var3 = (px2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                Vector vector = (Vector) this.d;
                editor.remove("needGetStatuses").commit();
                if (!vector.objects.isEmpty()) {
                    ArrayList arrayList20 = new ArrayList();
                    ArrayList arrayList21 = vector.objects;
                    int size5 = arrayList21.size();
                    int i25 = 0;
                    while (i25 < size5) {
                        Object obj2 = arrayList21.get(i25);
                        i25++;
                        TLRPC.TL_user tL_user = new TLRPC.TL_user();
                        TLRPC.TL_contactStatus tL_contactStatus = (TLRPC.TL_contactStatus) obj2;
                        if (tL_contactStatus != null) {
                            TLRPC.UserStatus userStatus = tL_contactStatus.status;
                            if (userStatus instanceof TLRPC.TL_userStatusRecently) {
                                userStatus.expires = userStatus.by_me ? -1000 : -100;
                            } else if (userStatus instanceof TLRPC.TL_userStatusLastWeek) {
                                userStatus.expires = userStatus.by_me ? -1001 : -101;
                            } else if (userStatus instanceof TLRPC.TL_userStatusLastMonth) {
                                userStatus.expires = userStatus.by_me ? -1002 : -102;
                            }
                            TLRPC.User X12 = px2Var3.getMessagesController().X1(Long.valueOf(tL_contactStatus.user_id));
                            if (X12 != null) {
                                X12.status = tL_contactStatus.status;
                            }
                            tL_user.status = tL_contactStatus.status;
                            arrayList20.add(tL_user);
                        }
                    }
                    px2Var3.getMessagesStorage().n2(arrayList20, true);
                }
                ru7 notificationCenter = px2Var3.getNotificationCenter();
                int i26 = li7.w5;
                notificationCenter.k(2, 4);
                break;
        }
    }

    public /* synthetic */ wo1(Object obj, String str, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.d = str;
        this.c = obj2;
    }

    public /* synthetic */ wo1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}
