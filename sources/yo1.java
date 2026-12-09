// default package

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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yo1(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:144:0x036b, code lost:
    
        if (bkc.z(r1.getMessagesController().X1(java.lang.Long.valueOf(r6))) == false) goto L127;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0318 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v41 */
    /* JADX WARN: Type inference failed for: r9v42, types: [int] */
    /* JADX WARN: Type inference failed for: r9v45 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        int i;
        ez1 ez1Var;
        Editable text;
        boolean z2;
        ArrayList arrayList;
        String str;
        ArrayList arrayList2;
        ArrayList arrayList3;
        wn6 wn6Var;
        wn6 wn6Var2;
        int i2;
        wn6 wn6Var3;
        ArrayList arrayList4;
        int size;
        int i3;
        TLRPC.Chat chat;
        wn6 wn6Var4;
        String str2 = "";
        String str3 = " ";
        byte b = 26;
        byte b2 = 25;
        String str4 = null;
        int i4 = 1;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                kw1 kw1Var = (kw1) this.b;
                j2a j2aVar = (j2a) this.c;
                TLRPC.User user = (TLRPC.User) this.d;
                j2aVar.dismiss();
                kw1Var.presentFragment(ProfileActivity.a3(user.id));
                break;
            case 1:
                kw1 kw1Var2 = (kw1) this.b;
                wz5 wz5Var = (wz5) this.c;
                String str5 = (String) this.d;
                wz5Var.v();
                sr7 sr7Var = new sr7(kw1Var2, kw1Var2.getParentActivity());
                sr7Var.C0(str5, false);
                sr7Var.show();
                break;
            case 2:
                ((kw1) this.b).m9((TLObject) this.c, (TLRPC.User) this.d);
                break;
            case 3:
                ((kw1) this.b).u9((TLRPC.TL_error) this.c, (TLRPC.TL_messages_editMessage) this.d);
                break;
            case 4:
                kw1 kw1Var3 = (kw1) this.b;
                ml7 ml7Var = (ml7) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                kw1Var3.f = ml7Var.i0(kw1Var3.h.user_id);
                countDownLatch.countDown();
                break;
            case 5:
                nu1 nu1Var = (nu1) this.b;
                TLObject tLObject = (TLObject) this.c;
                pa7 pa7Var = (pa7) this.d;
                ou1 ou1Var = nu1Var.c;
                if (tLObject instanceof TLRPC.TL_photos_photo) {
                    TLRPC.TL_photos_photo tL_photos_photo = (TLRPC.TL_photos_photo) tLObject;
                    tu1 tu1Var = ou1Var.a;
                    kw1 kw1Var4 = tu1Var.R;
                    tu1Var.R.getMessagesController().k4(tL_photos_photo.users, false);
                    TLRPC.User X1 = kw1Var4.getMessagesController().X1(Long.valueOf(kw1Var4.getUserConfig().n));
                    if ((tL_photos_photo.photo instanceof TLRPC.TL_photo) && X1 != null) {
                        oh8.a(pa7Var.k.action.photo, X1, false);
                        kw1Var4.getUserConfig().v(X1);
                        kw1Var4.getUserConfig().u(true);
                        z = false;
                        m41.b0(kw1Var4).V(Collections.singletonList(X1), bm.V2(kh6.M0(2131754204, null)), bm.Q2(kh6.M0(2131754205, null), -1, 0, new wj1(nu1Var, (byte) 10), null), null).j();
                        pa7Var.q = z;
                        break;
                    }
                }
                z = false;
                pa7Var.q = z;
            case 6:
                uv1 uv1Var = (uv1) this.b;
                vd2 vd2Var = (vd2) this.c;
                TLRPC.Document document = (TLRPC.Document) this.d;
                kw1 kw1Var5 = uv1Var.a;
                if (kw1Var5.getParentActivity() != null && document != null) {
                    if ((Build.VERSION.SDK_INT <= 28 || o21.b) && kw1Var5.getParentActivity().checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                        kw1Var5.getParentActivity().requestPermissions(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 4);
                        break;
                    } else {
                        pa7 messageObject = vd2Var == null ? null : vd2Var.getMessageObject();
                        if (messageObject != null && messageObject.k != null) {
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = messageObject.P3();
                            tL_message.id = messageObject.f1();
                            tL_message.realId = messageObject.M1();
                            tL_message.dialog_id = pa7.B0(messageObject.k);
                            TLRPC.Message message = messageObject.k;
                            tL_message.peer_id = message.peer_id;
                            tL_message.from_id = message.from_id;
                            tL_message.date = message.date;
                            tL_message.message = "";
                            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
                            tL_message.media = tL_messageMediaDocument;
                            tL_messageMediaDocument.flags |= 3;
                            tL_messageMediaDocument.document = document;
                            int i5 = tL_message.flags;
                            tL_message.flags = i5 | 512;
                            if (tL_message.from_id != null) {
                                tL_message.flags = i5 | 768;
                            }
                            ArrayList arrayList5 = new ArrayList();
                            i = ((e) kw1Var5).currentAccount;
                            arrayList5.add(new pa7(i, tL_message, false, true));
                            MediaController.i0(kw1Var5.getParentActivity(), kw1Var5.getAccountInstance(), arrayList5, new hv1(uv1Var, document, (byte) 0));
                            break;
                        }
                    }
                }
                break;
            case 7:
                ((uv1) this.b).j((vd2) this.c, (TLRPC.User) this.d);
                break;
            case 8:
                ((uv1) this.b).i((vd2) this.c, (TLRPC.Chat) this.d, 0, false);
                break;
            case 9:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) this.b;
                String str6 = (String) this.c;
                Runnable runnable = (Runnable) this.d;
                int i6 = ChatActivityEnterView.W7;
                if (!chatActivityEnterView.N2 && (ez1Var = chatActivityEnterView.F0) != null && (text = ez1Var.getText()) != null) {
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
                        bm.g3(new xw1(chatActivityEnterView, b2), 420L);
                        break;
                    }
                }
                break;
            case 10:
                vy1 vy1Var = (vy1) this.b;
                iua iuaVar = (iua) this.c;
                zfa zfaVar = (zfa) this.d;
                iuaVar.getViewTreeObserver().removeOnDrawListener(vy1Var);
                zfaVar.a.setHideAvatar(true);
                break;
            case 11:
                dwc dwcVar = (dwc) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                pz1 pz1Var = (pz1) this.d;
                RectF rectF = new RectF();
                rectF.set(dwcVar.O1);
                if (!rectF.isEmpty()) {
                    dwcVar.getLocationInWindow(new int[2]);
                    frameLayout.getLocationInWindow(new int[2]);
                    int round = Math.round((rectF.left + r4[0]) - r5[0]);
                    int round2 = Math.round((rectF.top + r4[1]) - r5[1]);
                    int round3 = Math.round(rectF.width());
                    int round4 = Math.round(rectF.height());
                    if (pz1Var.getLeft() != round || pz1Var.getTop() != round2 || pz1Var.getWidth() != round3 || pz1Var.getHeight() != round4) {
                        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) pz1Var.getLayoutParams();
                        layoutParams.leftMargin = round;
                        layoutParams.topMargin = round2;
                        layoutParams.width = round3;
                        layoutParams.height = round4;
                        pz1Var.layout(round, round2, round3 + round, round4 + round2);
                        break;
                    }
                }
                break;
            case 12:
                h02 h02Var = (h02) this.b;
                Uri uri = (Uri) this.c;
                File file = (File) this.d;
                try {
                    InputStream openInputStream = h02Var.getContext().getContentResolver().openInputStream(uri);
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int read = openInputStream.read(bArr);
                        if (read <= 0) {
                            openInputStream.close();
                            fileOutputStream.close();
                            hu6 hu6Var = new hu6(-1, file.getAbsolutePath(), 0, false, 0, 0);
                            ArrayList arrayList6 = new ArrayList();
                            arrayList6.add(hu6Var);
                            bm.f3(new yo1(h02Var, arrayList6, file, (byte) 13));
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
            case 13:
                ((h02) this.b).L((File) this.d, (ArrayList) this.c);
                break;
            case 14:
                f32 f32Var = (f32) this.b;
                po poVar = (po) this.c;
                f32 f32Var2 = (f32) this.d;
                f32Var.y = null;
                f32Var.R3 = null;
                poVar.e();
                f32Var.E = (byte) 0;
                if (f32Var2 != null) {
                    f32Var2.a();
                }
                dv7.e().k(dv7.m1, 512);
                break;
            case 15:
                String str7 = (String) this.b;
                String[] strArr = (String[]) this.c;
                zkc zkcVar = (zkc) this.d;
                if (TextUtils.equals(str7, strArr[0])) {
                    i56 a = i56.a(str7, bm.M(26.0f), false);
                    if (a == null) {
                        a = i56.a(kh6.M0(2131753992, null), bm.M(26.0f), false);
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    bm.f3(new bg7((Object) zkcVar, (Object) (a != null ? a.a : null), z2, (byte) 12));
                    break;
                }
                break;
            case 16:
                eb2 eb2Var = (eb2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error == null) {
                    eb2Var.y0.invitesCount = ((TLRPC.TL_messages_exportedChatInvites) tLObject2).count;
                    eb2Var.getMessagesStorage().y1(eb2Var.y0.invitesCount, eb2Var.w0);
                    eb2Var.u0(false, false);
                    break;
                }
                break;
            case 17:
                lc2 lc2Var = (lc2) this.b;
                String str8 = (String) this.c;
                ArrayList arrayList7 = (ArrayList) this.d;
                lc2Var.getClass();
                String lowerCase = str8.trim().toLowerCase();
                byte b3 = 18;
                if (lowerCase.length() == 0) {
                    bm.f3(new yo1(lc2Var, new ArrayList(), new ArrayList(), b3));
                    break;
                } else {
                    String S0 = kh6.D0().S0(lowerCase, true, false);
                    if (lowerCase.equals(S0) || S0.length() == 0) {
                        S0 = null;
                    }
                    int i7 = (S0 != null ? 1 : 0) + 1;
                    String[] strArr2 = new String[i7];
                    strArr2[0] = lowerCase;
                    if (S0 != null) {
                        strArr2[1] = S0;
                    }
                    ArrayList arrayList8 = new ArrayList();
                    ArrayList arrayList9 = new ArrayList();
                    int i8 = 0;
                    while (i8 < arrayList7.size()) {
                        TLRPC.Chat chat2 = (TLRPC.Chat) arrayList7.get(i8);
                        String lowerCase2 = chat2.title.toLowerCase();
                        String S02 = kh6.D0().S0(lowerCase2, true, false);
                        if (lowerCase2.equals(S02)) {
                            S02 = str4;
                        }
                        String str9 = str4;
                        char c = 0;
                        int i9 = 0;
                        while (true) {
                            if (i9 < i7) {
                                String str10 = strArr2[i9];
                                if (lowerCase2.startsWith(str10) || op9.t(str3, str10, lowerCase2) || (S02 != null && (S02.startsWith(str10) || op9.t(str3, str10, S02)))) {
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
                                            int i10 = 0;
                                            while (i10 < chat2.usernames.size()) {
                                                TLRPC.TL_username tL_username = chat2.usernames.get(i10);
                                                str = str3;
                                                if (tL_username.active && tL_username.username.startsWith(str10)) {
                                                    str9 = tL_username.username;
                                                } else {
                                                    i10++;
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
                                        arrayList9.add(bm.s0(chat2.title, null, str10));
                                    } else {
                                        arrayList9.add(bm.s0(k10.i("@", str9), null, "@" + str10));
                                    }
                                    arrayList8.add(chat2);
                                } else {
                                    i9++;
                                    arrayList7 = arrayList;
                                    str3 = str;
                                }
                            } else {
                                arrayList = arrayList7;
                                str = str3;
                            }
                        }
                        i8++;
                        arrayList7 = arrayList;
                        str3 = str;
                        str4 = null;
                    }
                    bm.f3(new yo1(lc2Var, arrayList8, arrayList9, (byte) 18));
                    break;
                }
                break;
            case 18:
                ((lc2) this.b).E((ArrayList) this.c, (ArrayList) this.d);
                break;
            case 19:
                zc2 zc2Var = (zc2) this.b;
                ArrayList arrayList11 = (ArrayList) this.c;
                ArrayList arrayList12 = (ArrayList) this.d;
                for (int i11 = 0; i11 < arrayList11.size(); i11++) {
                    ((View) arrayList11.get(i11)).setVisibility(0);
                }
                boolean z4 = false;
                for (int i12 = 0; i12 < arrayList12.size(); i12++) {
                    if (zc2Var.A.remove(arrayList12.get(i12))) {
                        zc2Var.d((ig9) arrayList12.get(i12));
                        z4 = true;
                    }
                }
                if (z4) {
                    zc2Var.G();
                }
                zc2Var.K.removeAll(arrayList11);
                break;
            case 20:
                zc2 zc2Var2 = (zc2) this.b;
                View view = (View) this.c;
                ig9 ig9Var = (ig9) this.d;
                view.setVisibility(0);
                if (zc2Var2.A.remove(ig9Var)) {
                    zc2Var2.d(ig9Var);
                    zc2Var2.G();
                }
                zc2Var2.K.remove(view);
                break;
            case 21:
                lg2 lg2Var = (lg2) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                mwb mwbVar = (mwb) this.d;
                HashMap hashMap = lg2Var.s;
                if (tLObject3 instanceof TLRPC.TL_wallPaper) {
                    TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) tLObject3;
                    String s = hf4.s(null, wallPaper.document);
                    if (!hashMap.containsKey(s)) {
                        hashMap.put(s, mwbVar);
                        hf4.H(mwbVar.F).Z(wallPaper.document, wallPaper, 1, 1);
                        break;
                    }
                } else {
                    mwbVar.f = true;
                    break;
                }
                break;
            case 22:
                ai2 ai2Var = (ai2) this.b;
                ArrayList arrayList13 = (ArrayList) this.c;
                ArrayList arrayList14 = (ArrayList) this.d;
                wn6 wn6Var5 = ai2Var.L;
                wn6 wn6Var6 = ai2Var.M;
                int i13 = ai2Var.e1;
                wn6 wn6Var7 = ai2Var.K;
                int i14 = ai2Var.O;
                ArrayList arrayList15 = ai2Var.F;
                int i15 = 0;
                int i16 = 0;
                while (i16 < arrayList13.size()) {
                    TLRPC.TL_channels_getParticipants tL_channels_getParticipants = (TLRPC.TL_channels_getParticipants) arrayList13.get(i16);
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) arrayList14.get(i16);
                    if (tL_channels_getParticipants == null || tL_channels_channelParticipants == null) {
                        arrayList2 = arrayList13;
                        arrayList3 = arrayList14;
                        wn6Var = wn6Var5;
                    } else {
                        if (i14 == i4) {
                            i2 = i4;
                            wn6Var2 = wn6Var5;
                            ai2Var.getMessagesController().T3(ai2Var.N, tL_channels_channelParticipants);
                        } else {
                            wn6Var2 = wn6Var5;
                            i2 = i4;
                        }
                        ai2Var.getMessagesController().k4(tL_channels_channelParticipants.users, z3);
                        ai2Var.getMessagesController().d4(tL_channels_channelParticipants.chats, z3);
                        long e = ai2Var.getUserConfig().e();
                        if (i13 != 0) {
                            ?? r9 = z3;
                            while (true) {
                                if (r9 < tL_channels_channelParticipants.participants.size()) {
                                    if (pa7.C1(tL_channels_channelParticipants.participants.get(r9).peer) == e) {
                                        tL_channels_channelParticipants.participants.remove((int) r9);
                                    } else {
                                        r9++;
                                    }
                                }
                            }
                        }
                        if (i14 == 2) {
                            ai2Var.k1--;
                            TLRPC.ChannelParticipantsFilter channelParticipantsFilter = tL_channels_getParticipants.filter;
                            if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsContacts) {
                                arrayList4 = ai2Var.H;
                                wn6Var3 = wn6Var6;
                            } else if (channelParticipantsFilter instanceof TLRPC.TL_channelParticipantsBots) {
                                arrayList4 = ai2Var.G;
                                wn6Var3 = wn6Var2;
                            }
                            arrayList4.clear();
                            arrayList4.addAll(tL_channels_channelParticipants.participants);
                            size = tL_channels_channelParticipants.participants.size();
                            arrayList2 = arrayList13;
                            i3 = 0;
                            while (true) {
                                arrayList3 = arrayList14;
                                if (i3 >= size) {
                                    TLRPC.ChannelParticipant channelParticipant = tL_channels_channelParticipants.participants.get(i3);
                                    long j = e;
                                    if (channelParticipant.user_id == j) {
                                        arrayList4.remove(channelParticipant);
                                    } else {
                                        wn6Var3.k(pa7.C1(channelParticipant.peer), channelParticipant);
                                    }
                                    i3++;
                                    arrayList14 = arrayList3;
                                    e = j;
                                } else {
                                    int size2 = arrayList4.size() + i15;
                                    if (i14 == 2) {
                                        int size3 = arrayList15.size();
                                        int i17 = 0;
                                        while (i17 < size3) {
                                            TLObject tLObject4 = (TLObject) arrayList15.get(i17);
                                            if (tLObject4 instanceof TLRPC.ChannelParticipant) {
                                                long C1 = pa7.C1(((TLRPC.ChannelParticipant) tLObject4).peer);
                                                if (wn6Var6.f(C1) == null) {
                                                    wn6Var4 = wn6Var2;
                                                    if (wn6Var4.f(C1) == null) {
                                                        if (i13 == i2) {
                                                            if (C1 > 0) {
                                                                break;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    wn6Var4 = wn6Var2;
                                                }
                                                arrayList15.remove(i17);
                                                wn6Var7.l(C1);
                                                i17--;
                                                size3--;
                                            } else {
                                                arrayList15.remove(i17);
                                                i17--;
                                                size3--;
                                                wn6Var4 = wn6Var2;
                                            }
                                            i17++;
                                            wn6Var2 = wn6Var4;
                                            i2 = 1;
                                        }
                                    }
                                    wn6Var = wn6Var2;
                                    if ((i14 == 0 || i14 == 3 || i14 == 2) && (chat = ai2Var.n) != null && chat.megagroup) {
                                        TLRPC.ChatFull chatFull = ai2Var.r;
                                        if ((chatFull instanceof TLRPC.TL_channelFull) && chatFull.participants_count <= 200) {
                                            Collections.sort(arrayList4, new gh2(ai2Var, ai2Var.getConnectionsManager().getCurrentTime(), (byte) 0));
                                            i15 = size2;
                                        }
                                    }
                                    if (i14 == 1) {
                                        try {
                                            Collections.sort(arrayList15, new wa((byte) 26));
                                        } catch (Exception e2) {
                                            mf4.g(e2, true);
                                        }
                                    }
                                    i15 = size2;
                                }
                            }
                        } else {
                            wn6Var7.b();
                        }
                        wn6Var3 = wn6Var7;
                        arrayList4 = arrayList15;
                        arrayList4.clear();
                        arrayList4.addAll(tL_channels_channelParticipants.participants);
                        size = tL_channels_channelParticipants.participants.size();
                        arrayList2 = arrayList13;
                        i3 = 0;
                        while (true) {
                            arrayList3 = arrayList14;
                            if (i3 >= size) {
                            }
                            i3++;
                            arrayList14 = arrayList3;
                            e = j;
                        }
                    }
                    i16++;
                    wn6Var5 = wn6Var;
                    arrayList13 = arrayList2;
                    arrayList14 = arrayList3;
                    i4 = 1;
                    z3 = false;
                }
                if (i14 != 2 || ai2Var.k1 <= 0) {
                    wh2 wh2Var = ai2Var.a;
                    ai2Var.C0(wh2Var != null ? wh2Var.d.d1 : 0);
                    ai2Var.Q = false;
                    ai2Var.R = true;
                    eua euaVar = ai2Var.f;
                    if (euaVar != null) {
                        euaVar.setVisibility((i14 != 0 || i15 > 5) ? 0 : 8);
                    }
                }
                ai2Var.F0();
                wh2 wh2Var2 = ai2Var.a;
                if (wh2Var2 != null) {
                    cv cvVar = ai2Var.c;
                    cvVar.X1 = ai2Var.B1;
                    cvVar.Y1 = false;
                    wh2Var2.f();
                    kbb kbbVar = ai2Var.b;
                    if (kbbVar != null && ai2Var.a.d.d1 == 0 && ai2Var.R) {
                        kbbVar.e(false, true);
                    }
                }
                ai2Var.resumeDelayedFragmentAnimation();
                break;
            case 23:
                ci2 ci2Var = (ci2) this.b;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) this.c;
                TL_account.TL_businessBotRecipients tL_businessBotRecipients = (TL_account.TL_businessBotRecipients) this.d;
                h51.a(ci2Var.a).b();
                ci2Var.dismiss();
                tL_connectedBot.recipients = tL_businessBotRecipients;
                e S = LaunchActivity.S();
                if (S != null) {
                    m41.b0(S).Q(R.raw.contact_check, 36, kh6.a0(null, null, 2131752758, bkc.r(ci2Var.P1))).j();
                    break;
                }
                break;
            case 24:
                SpannableString spannableString = (SpannableString) this.b;
                kt4 kt4Var = (kt4) this.c;
                ug2 ug2Var = (ug2) this.d;
                lm2.a(spannableString, 0, spannableString.length(), (c86) kt4Var.b);
                ug2Var.run();
                break;
            case 25:
                SpannableString spannableString2 = (SpannableString) this.b;
                kt4 kt4Var2 = (kt4) this.c;
                zq2 zq2Var = (zq2) this.d;
                lm2.a(spannableString2, 0, spannableString2.length(), (c86) kt4Var2.b);
                zq2Var.a(spannableString2);
                break;
            case 26:
                wkc.X(((q37) this.c).l, new dc2((j37) this.b, (zu2) this.d, b));
                break;
            case 27:
                ((zkc) this.b).a((TLRPC.Updates) this.c, (TLRPC.TL_error) this.d);
                break;
            case 28:
                sx2 sx2Var = (sx2) this.b;
                ArrayList arrayList16 = (ArrayList) this.c;
                ArrayList arrayList17 = (ArrayList) this.d;
                for (int i18 = 0; i18 < arrayList16.size(); i18++) {
                    TLRPC.TL_contact tL_contact = (TLRPC.TL_contact) arrayList16.get(i18);
                    if (sx2Var.g0.get(Long.valueOf(tL_contact.user_id)) == null) {
                        sx2Var.f0.add(tL_contact);
                        sx2Var.g0.put(Long.valueOf(tL_contact.user_id), tL_contact);
                    }
                }
                for (int i19 = 0; i19 < arrayList17.size(); i19++) {
                    Long l = (Long) arrayList17.get(i19);
                    TLRPC.TL_contact tL_contact2 = (TLRPC.TL_contact) sx2Var.g0.get(l);
                    if (tL_contact2 != null) {
                        sx2Var.f0.remove(tL_contact2);
                        sx2Var.g0.remove(l);
                    }
                }
                if (!arrayList16.isEmpty()) {
                    sx2Var.N();
                    Utilities.h.b(new gx2(sx2Var, new ArrayList(sx2Var.f0), false ? 1 : 0));
                }
                sx2Var.F(sx2.q(sx2Var.Z), false, false, false, false, true, false);
                sx2Var.d(!arrayList16.isEmpty());
                sx2Var.getNotificationCenter().k(25, new Object[0]);
                break;
            default:
                sx2 sx2Var2 = (sx2) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.c;
                TLRPC.User user2 = (TLRPC.User) this.d;
                int i20 = 0;
                boolean z5 = false;
                while (i20 < updates.users.size()) {
                    TLRPC.User user3 = updates.users.get(i20);
                    boolean z6 = z5;
                    if (user3.contact) {
                        px2 px2Var = (px2) sx2Var2.a0.get(user3.phone);
                        z6 = z5;
                        if (px2Var != null) {
                            String a2 = px2.a(px2Var.i, px2Var.j);
                            String a3 = px2.a(user2.first_name, user2.last_name);
                            z6 = z5;
                            if (px2Var.m == null) {
                                px2Var.m = user2;
                                if (!a2.equals(a3)) {
                                    ArrayList arrayList18 = (ArrayList) sx2Var2.c0.get(a3);
                                    if (arrayList18 == null) {
                                        arrayList18 = new ArrayList();
                                        sx2Var2.c0.put(a3, arrayList18);
                                        sx2Var2.d0.add(a3);
                                    }
                                    arrayList18.add(px2Var);
                                    ArrayList arrayList19 = (ArrayList) sx2Var2.c0.get(a2);
                                    if (arrayList19 != null) {
                                        int size4 = arrayList19.size();
                                        int i21 = 0;
                                        while (true) {
                                            if (i21 < size4) {
                                                Object obj = arrayList19.get(i21);
                                                i21++;
                                                if (obj instanceof px2) {
                                                    px2 px2Var2 = (px2) obj;
                                                    if (px2Var2.a == px2Var.a) {
                                                        if (arrayList19.remove(px2Var2) && arrayList19.isEmpty()) {
                                                            sx2Var2.c0.remove(a2);
                                                            sx2Var2.d0.remove(a2);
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
                    if (user3.contact && sx2Var2.g0.get(Long.valueOf(user3.id)) == null) {
                        TLRPC.TL_contact tL_contact3 = new TLRPC.TL_contact();
                        tL_contact3.user_id = user3.id;
                        sx2Var2.f0.add(tL_contact3);
                        sx2Var2.g0.put(Long.valueOf(tL_contact3.user_id), tL_contact3);
                    }
                    i20++;
                    z5 = z6;
                }
                sx2Var2.d(true);
                if (z5) {
                    sx2Var2.E(sx2Var2.c0, sx2Var2.d0, sx2Var2.e0, false);
                }
                sx2Var2.getNotificationCenter().k(25, new Object[0]);
                break;
        }
    }
}
