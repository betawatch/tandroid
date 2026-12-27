// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wsd extends on9 {
    public final Context c;
    public final ArrayList d;
    public final boolean e;
    public final /* synthetic */ atd f;

    public wsd(atd atdVar, Context context) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        usd usdVar;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        this.f = atdVar;
        byte b = atdVar.b;
        boolean z = b == 0 && Utilities.b.nextInt(100) <= 1;
        this.e = z;
        this.c = context;
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int i27 = currentTimeMillis - 3600;
        if (b == 2) {
            if (atdVar.O1 >= 0) {
                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                if (atdVar.G1 instanceof r1f) {
                    tL_message.message = oo6.M0(2131753701, null);
                } else {
                    tL_message.message = oo6.M0(2131753693, null);
                }
                tL_message.date = currentTimeMillis - 3540;
                tL_message.dialog_id = 1L;
                tL_message.flags = q28.h4;
                tL_message.id = 1;
                tL_message.media = new TLRPC.TL_messageMediaEmpty();
                tL_message.out = true;
                TLRPC.TL_peerUser tL_peerUser = new TLRPC.TL_peerUser();
                tL_message.from_id = tL_peerUser;
                i24 = ((e) atdVar).currentAccount;
                tL_peerUser.user_id = aee.h(i24).e();
                TLRPC.TL_peerUser tL_peerUser2 = new TLRPC.TL_peerUser();
                tL_message.peer_id = tL_peerUser2;
                i25 = ((e) atdVar).currentAccount;
                tL_peerUser2.user_id = aee.h(i25).e();
                i26 = ((e) atdVar).currentAccount;
                tsd tsdVar = new tsd(i26, tL_message, true, false);
                tsdVar.T = 1L;
                tsdVar.S1 = false;
                arrayList.add(tsdVar);
            }
            TLRPC.TL_message tL_message2 = new TLRPC.TL_message();
            TLRPC.Chat O0 = atdVar.O1 < 0 ? atdVar.getMessagesController().O0(Long.valueOf(-atdVar.O1)) : null;
            if (O0 != null) {
                tL_message2.message = oo6.M0(2131752392, null);
                TLRPC.TL_message tL_message3 = new TLRPC.TL_message();
                tL_message3.message = oo6.M0(2131752390, null);
                i23 = ((e) atdVar).currentAccount;
                usd usdVar2 = new usd(i23, tL_message3, true, false);
                TLRPC.TL_peerChannel tL_peerChannel = new TLRPC.TL_peerChannel();
                tL_message2.from_id = tL_peerChannel;
                tL_peerChannel.channel_id = O0.id;
                TLRPC.TL_peerChannel tL_peerChannel2 = new TLRPC.TL_peerChannel();
                tL_message2.peer_id = tL_peerChannel2;
                tL_peerChannel2.channel_id = O0.id;
                usdVar = usdVar2;
            } else {
                if (atdVar.O1 != 0) {
                    tL_message2.message = oo6.M0(2131753700, null);
                } else if (atdVar.G1 instanceof r1f) {
                    tL_message2.message = oo6.M0(2131753702, null);
                } else {
                    tL_message2.message = oo6.M0(2131753694, null);
                }
                tL_message2.from_id = new TLRPC.TL_peerUser();
                TLRPC.TL_peerUser tL_peerUser3 = new TLRPC.TL_peerUser();
                tL_message2.peer_id = tL_peerUser3;
                i18 = ((e) atdVar).currentAccount;
                tL_peerUser3.user_id = aee.h(i18).e();
                usdVar = null;
            }
            int i28 = currentTimeMillis - 3540;
            tL_message2.date = i28;
            tL_message2.dialog_id = 1L;
            tL_message2.flags = q28.n4;
            tL_message2.id = 1;
            tL_message2.media = new TLRPC.TL_messageMediaEmpty();
            tL_message2.out = false;
            i19 = ((e) atdVar).currentAccount;
            vsd vsdVar = new vsd(i19, tL_message2, usdVar, true, false);
            if (usdVar != null) {
                vsdVar.D0 = oo6.M0(2131752391, null);
            }
            vsdVar.T = 1L;
            vsdVar.S1 = false;
            arrayList.add(vsdVar);
            if (atdVar.O1 == 0 || atdVar.v0 != null) {
                return;
            }
            TLRPC.User b2 = atdVar.getMessagesController().b2(Long.valueOf(atdVar.O1));
            TLRPC.TL_message tL_message4 = new TLRPC.TL_message();
            tL_message4.message = "";
            i20 = ((e) atdVar).currentAccount;
            hh7 hh7Var = new hh7(i20, tL_message4, true, false);
            hh7Var.T = 1L;
            hh7Var.U = wd2.f;
            arrayList.add(hh7Var);
            TLRPC.TL_message tL_message5 = new TLRPC.TL_message();
            if (b2 != null) {
                tL_message5.message = oo6.a0(null, null, 2131752167, nee.k(b2, true));
            } else {
                tL_message5.message = oo6.M0(2131752393, null);
            }
            tL_message5.date = i28;
            tL_message5.dialog_id = 1L;
            tL_message5.flags = q28.n4;
            tL_message5.from_id = new TLRPC.TL_peerUser();
            tL_message5.id = 1;
            tL_message5.media = new TLRPC.TL_messageMediaEmpty();
            tL_message5.out = false;
            TLRPC.TL_peerUser tL_peerUser4 = new TLRPC.TL_peerUser();
            tL_message5.peer_id = tL_peerUser4;
            i21 = ((e) atdVar).currentAccount;
            tL_peerUser4.user_id = aee.h(i21).e();
            i22 = ((e) atdVar).currentAccount;
            hh7 hh7Var2 = new hh7(i22, tL_message5, true, false);
            hh7Var2.T = 1L;
            hh7Var2.S1 = false;
            hh7Var2.U = wd2.b;
            arrayList.add(hh7Var2);
            return;
        }
        boolean z2 = z;
        if (b == 1) {
            TLRPC.TL_message tL_message6 = new TLRPC.TL_message();
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument = new TLRPC.TL_messageMediaDocument();
            tL_message6.media = tL_messageMediaDocument;
            tL_messageMediaDocument.document = new TLRPC.TL_document();
            TLRPC.Document document = tL_message6.media.document;
            document.mime_type = "audio/mp3";
            document.file_reference = new byte[0];
            document.id = -2147483648L;
            document.size = 2621440L;
            document.dc_id = TLObject.FLAG_31;
            TLRPC.TL_documentAttributeFilename tL_documentAttributeFilename = new TLRPC.TL_documentAttributeFilename();
            tL_documentAttributeFilename.file_name = oo6.M0(2131747887, null).concat(".mp3");
            tL_message6.media.document.attributes.add(tL_documentAttributeFilename);
            int i29 = currentTimeMillis - 3540;
            tL_message6.date = i29;
            tL_message6.dialog_id = 1L;
            tL_message6.flags = q28.h4;
            TLRPC.TL_peerUser tL_peerUser5 = new TLRPC.TL_peerUser();
            tL_message6.from_id = tL_peerUser5;
            tL_peerUser5.user_id = aee.h(aee.w0).e();
            tL_message6.id = 1;
            tL_message6.out = true;
            TLRPC.TL_peerUser tL_peerUser6 = new TLRPC.TL_peerUser();
            tL_message6.peer_id = tL_peerUser6;
            tL_peerUser6.user_id = 0L;
            hh7 hh7Var3 = new hh7(aee.w0, tL_message6, true, false);
            boolean z3 = z31.a;
            TLRPC.TL_message tL_message7 = new TLRPC.TL_message();
            String M0 = oo6.M0(2131747890, null);
            StringBuilder sb = new StringBuilder(M0);
            int indexOf = M0.indexOf(42);
            int lastIndexOf = M0.lastIndexOf(42);
            if (indexOf != -1 && lastIndexOf != -1) {
                sb.replace(lastIndexOf, lastIndexOf + 1, "");
                sb.replace(indexOf, indexOf + 1, "");
                TLRPC.TL_messageEntityTextUrl tL_messageEntityTextUrl = new TLRPC.TL_messageEntityTextUrl();
                tL_messageEntityTextUrl.offset = indexOf;
                tL_messageEntityTextUrl.length = (lastIndexOf - indexOf) - 1;
                tL_messageEntityTextUrl.url = "https://telegram.org";
                tL_message7.entities.add(tL_messageEntityTextUrl);
            }
            tL_message7.message = sb.toString();
            tL_message7.date = currentTimeMillis - 2640;
            tL_message7.dialog_id = 1L;
            tL_message7.flags = q28.h4;
            TLRPC.TL_peerUser tL_peerUser7 = new TLRPC.TL_peerUser();
            tL_message7.from_id = tL_peerUser7;
            tL_peerUser7.user_id = aee.h(aee.w0).e();
            tL_message7.id = 1;
            tL_message7.media = new TLRPC.TL_messageMediaEmpty();
            tL_message7.out = true;
            TLRPC.TL_peerUser tL_peerUser8 = new TLRPC.TL_peerUser();
            tL_message7.peer_id = tL_peerUser8;
            tL_peerUser8.user_id = 0L;
            hh7 hh7Var4 = new hh7(aee.w0, tL_message7, true, false);
            hh7Var4.S1 = false;
            hh7Var4.T = 1L;
            arrayList.add(hh7Var4);
            TLRPC.TL_message tL_message8 = new TLRPC.TL_message();
            tL_message8.message = oo6.M0(2131747891, null);
            tL_message8.date = i29;
            tL_message8.dialog_id = 1L;
            tL_message8.flags = q28.n4;
            tL_message8.from_id = new TLRPC.TL_peerUser();
            tL_message8.id = 1;
            TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
            tL_message8.reply_to = tL_messageReplyHeader;
            tL_messageReplyHeader.flags |= 16;
            tL_messageReplyHeader.reply_to_msg_id = 5;
            tL_message8.media = new TLRPC.TL_messageMediaEmpty();
            tL_message8.out = false;
            TLRPC.TL_peerUser tL_peerUser9 = new TLRPC.TL_peerUser();
            tL_message8.peer_id = tL_peerUser9;
            tL_peerUser9.user_id = aee.h(aee.w0).e();
            hh7 hh7Var5 = new hh7(aee.w0, tL_message8, true, false);
            hh7Var5.D0 = oo6.M0(2131747889, null);
            hh7Var4.D0 = "Test User";
            hh7Var5.T = 1L;
            hh7Var5.S1 = false;
            hh7Var5.C = hh7Var3;
            hh7Var4.C = hh7Var5;
            arrayList.add(hh7Var5);
            arrayList.add(hh7Var3);
            TLRPC.TL_message tL_message9 = new TLRPC.TL_message();
            tL_message9.date = currentTimeMillis - 3480;
            tL_message9.dialog_id = 1L;
            tL_message9.flags = q28.h4;
            tL_message9.out = false;
            tL_message9.from_id = new TLRPC.TL_peerUser();
            tL_message9.id = 1;
            TLRPC.TL_messageMediaDocument tL_messageMediaDocument2 = new TLRPC.TL_messageMediaDocument();
            tL_message9.media = tL_messageMediaDocument2;
            tL_messageMediaDocument2.flags |= 3;
            tL_messageMediaDocument2.document = new TLRPC.TL_document();
            TLRPC.Document document2 = tL_message9.media.document;
            document2.mime_type = "audio/ogg";
            document2.file_reference = new byte[0];
            TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
            tL_documentAttributeAudio.flags = 1028;
            tL_documentAttributeAudio.duration = 3.0d;
            tL_documentAttributeAudio.voice = true;
            tL_documentAttributeAudio.waveform = new byte[]{0, 4, 17, -50, -93, 86, -103, -45, -12, -26, 63, -25, -3, 109, -114, -54, -4, -1, -1, -1, -1, -29, -1, -1, -25, -1, -1, -97, -43, 57, -57, -108, 1, -91, -4, -47, 21, 99, 10, 97, 43, 45, 115, -112, -77, 51, -63, 66, 40, 34, -122, -116, 48, -124, 16, 66, -120, 16, 68, 16, 33, 4, 1};
            tL_message9.media.document.attributes.add(tL_documentAttributeAudio);
            tL_message9.out = true;
            TLRPC.TL_peerUser tL_peerUser10 = new TLRPC.TL_peerUser();
            tL_message9.peer_id = tL_peerUser10;
            tL_peerUser10.user_id = 0L;
            i17 = ((e) atdVar).currentAccount;
            hh7 hh7Var6 = new hh7(i17, tL_message9, true, false);
            hh7Var6.i0 = 1;
            hh7Var6.b0 = 0.3f;
            hh7Var6.E0 = true;
            arrayList.add(hh7Var6);
            return;
        }
        if (z2) {
            TLRPC.TL_user tL_user = new TLRPC.TL_user();
            tL_user.id = 2147483647L;
            tL_user.first_name = "Me";
            TLRPC.TL_user tL_user2 = new TLRPC.TL_user();
            tL_user2.id = 2147483646L;
            tL_user2.first_name = "Serj";
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(tL_user);
            arrayList2.add(tL_user2);
            i13 = ((e) atdVar).currentAccount;
            wp7.w1(i13).q4(arrayList2, true);
            TLRPC.TL_message tL_message10 = new TLRPC.TL_message();
            tL_message10.message = "Guess why Half-Life 3 was never released.";
            int i30 = currentTimeMillis - 2640;
            tL_message10.date = i30;
            tL_message10.dialog_id = -1L;
            tL_message10.flags = q28.h4;
            tL_message10.id = 2147483646;
            tL_message10.media = new TLRPC.TL_messageMediaEmpty();
            tL_message10.out = false;
            TLRPC.TL_peerChat tL_peerChat = new TLRPC.TL_peerChat();
            tL_message10.peer_id = tL_peerChat;
            tL_peerChat.chat_id = 1L;
            TLRPC.TL_peerUser tL_peerUser11 = new TLRPC.TL_peerUser();
            tL_message10.from_id = tL_peerUser11;
            tL_peerUser11.user_id = tL_user2.id;
            i14 = ((e) atdVar).currentAccount;
            arrayList.add(new hh7(i14, tL_message10, true, false));
            TLRPC.TL_message tL_message11 = new TLRPC.TL_message();
            tL_message11.message = "No.\nAnd every unnecessary ping of the dev delays the release for 10 days.\nEvery request for ETA delays the release for 2 weeks.";
            tL_message11.date = i30;
            tL_message11.dialog_id = -1L;
            tL_message11.flags = q28.h4;
            tL_message11.id = 1;
            tL_message11.media = new TLRPC.TL_messageMediaEmpty();
            tL_message11.out = false;
            TLRPC.TL_peerChat tL_peerChat2 = new TLRPC.TL_peerChat();
            tL_message11.peer_id = tL_peerChat2;
            tL_peerChat2.chat_id = 1L;
            TLRPC.TL_peerUser tL_peerUser12 = new TLRPC.TL_peerUser();
            tL_message11.from_id = tL_peerUser12;
            tL_peerUser12.user_id = tL_user2.id;
            i15 = ((e) atdVar).currentAccount;
            arrayList.add(new hh7(i15, tL_message11, true, false));
            TLRPC.TL_message tL_message12 = new TLRPC.TL_message();
            tL_message12.message = "Is source code for Android coming anytime soon?";
            tL_message12.date = currentTimeMillis - 3000;
            tL_message12.dialog_id = -1L;
            tL_message12.flags = q28.h4;
            tL_message12.id = 1;
            tL_message12.media = new TLRPC.TL_messageMediaEmpty();
            tL_message12.out = false;
            TLRPC.TL_peerChat tL_peerChat3 = new TLRPC.TL_peerChat();
            tL_message12.peer_id = tL_peerChat3;
            tL_peerChat3.chat_id = 1L;
            TLRPC.TL_peerUser tL_peerUser13 = new TLRPC.TL_peerUser();
            tL_message12.from_id = tL_peerUser13;
            tL_peerUser13.user_id = tL_user.id;
            i16 = ((e) atdVar).currentAccount;
            arrayList.add(new hh7(i16, tL_message12, true, false));
            return;
        }
        TLRPC.TL_message tL_message13 = new TLRPC.TL_message();
        tL_message13.message = oo6.M0(2131743604, null);
        int i31 = currentTimeMillis - 3540;
        tL_message13.date = i31;
        tL_message13.dialog_id = 1L;
        tL_message13.flags = q28.h4;
        TLRPC.TL_peerUser tL_peerUser14 = new TLRPC.TL_peerUser();
        tL_message13.from_id = tL_peerUser14;
        i = ((e) atdVar).currentAccount;
        tL_peerUser14.user_id = aee.h(i).e();
        tL_message13.id = 1;
        tL_message13.media = new TLRPC.TL_messageMediaEmpty();
        tL_message13.out = true;
        TLRPC.TL_peerUser tL_peerUser15 = new TLRPC.TL_peerUser();
        tL_message13.peer_id = tL_peerUser15;
        tL_peerUser15.user_id = 0L;
        i2 = ((e) atdVar).currentAccount;
        hh7 hh7Var7 = new hh7(i2, tL_message13, true, false);
        TLRPC.TL_message tL_message14 = new TLRPC.TL_message();
        tL_message14.message = oo6.M0(2131743603, null);
        tL_message14.date = currentTimeMillis - 2640;
        tL_message14.dialog_id = 1L;
        tL_message14.flags = q28.h4;
        TLRPC.TL_peerUser tL_peerUser16 = new TLRPC.TL_peerUser();
        tL_message14.from_id = tL_peerUser16;
        i3 = ((e) atdVar).currentAccount;
        tL_peerUser16.user_id = aee.h(i3).e();
        tL_message14.id = 1;
        tL_message14.media = new TLRPC.TL_messageMediaEmpty();
        tL_message14.out = true;
        TLRPC.TL_peerUser tL_peerUser17 = new TLRPC.TL_peerUser();
        tL_message14.peer_id = tL_peerUser17;
        tL_peerUser17.user_id = 0L;
        i4 = ((e) atdVar).currentAccount;
        arrayList.add(new hh7(i4, tL_message14, true, false));
        TLRPC.TL_message tL_message15 = new TLRPC.TL_message();
        tL_message15.date = currentTimeMillis - 3470;
        tL_message15.dialog_id = 1L;
        tL_message15.flags = q28.h4;
        tL_message15.from_id = new TLRPC.TL_peerUser();
        tL_message15.id = 5;
        TLRPC.TL_messageMediaDocument tL_messageMediaDocument3 = new TLRPC.TL_messageMediaDocument();
        tL_message15.media = tL_messageMediaDocument3;
        tL_messageMediaDocument3.flags |= 3;
        tL_messageMediaDocument3.document = new TLRPC.TL_document();
        TLRPC.Document document3 = tL_message15.media.document;
        document3.mime_type = "audio/mp4";
        document3.file_reference = new byte[0];
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio2 = new TLRPC.TL_documentAttributeAudio();
        tL_documentAttributeAudio2.duration = 243.0d;
        tL_documentAttributeAudio2.performer = oo6.M0(2131743599, null);
        tL_documentAttributeAudio2.title = oo6.M0(2131743598, null);
        tL_message15.media.document.attributes.add(tL_documentAttributeAudio2);
        tL_message15.out = false;
        TLRPC.TL_peerUser tL_peerUser18 = new TLRPC.TL_peerUser();
        tL_message15.peer_id = tL_peerUser18;
        i5 = ((e) atdVar).currentAccount;
        tL_peerUser18.user_id = aee.h(i5).e();
        i6 = ((e) atdVar).currentAccount;
        arrayList.add(new hh7(i6, tL_message15, true, false));
        TLRPC.TL_message tL_message16 = new TLRPC.TL_message();
        tL_message16.message = oo6.M0(2131743602, null);
        tL_message16.date = i31;
        tL_message16.dialog_id = 1L;
        tL_message16.flags = q28.n4;
        tL_message16.from_id = new TLRPC.TL_peerUser();
        tL_message16.id = 1;
        TLRPC.TL_messageReplyHeader tL_messageReplyHeader2 = new TLRPC.TL_messageReplyHeader();
        tL_message16.reply_to = tL_messageReplyHeader2;
        tL_messageReplyHeader2.flags |= 16;
        tL_messageReplyHeader2.reply_to_msg_id = 5;
        tL_message16.media = new TLRPC.TL_messageMediaEmpty();
        tL_message16.out = false;
        TLRPC.TL_peerUser tL_peerUser19 = new TLRPC.TL_peerUser();
        tL_message16.peer_id = tL_peerUser19;
        i7 = ((e) atdVar).currentAccount;
        tL_peerUser19.user_id = aee.h(i7).e();
        i8 = ((e) atdVar).currentAccount;
        hh7 hh7Var8 = new hh7(i8, tL_message16, true, false);
        hh7Var8.D0 = oo6.M0(2131743601, null);
        hh7Var8.C = hh7Var7;
        arrayList.add(hh7Var8);
        TLRPC.TL_message tL_message17 = new TLRPC.TL_message();
        tL_message17.date = currentTimeMillis - 3480;
        tL_message17.dialog_id = 1L;
        tL_message17.flags = q28.h4;
        TLRPC.TL_peerUser tL_peerUser20 = new TLRPC.TL_peerUser();
        tL_message17.from_id = tL_peerUser20;
        i9 = ((e) atdVar).currentAccount;
        tL_peerUser20.user_id = aee.h(i9).e();
        tL_message17.id = 1;
        TLRPC.TL_messageMediaDocument tL_messageMediaDocument4 = new TLRPC.TL_messageMediaDocument();
        tL_message17.media = tL_messageMediaDocument4;
        tL_messageMediaDocument4.flags |= 3;
        tL_messageMediaDocument4.document = new TLRPC.TL_document();
        TLRPC.Document document4 = tL_message17.media.document;
        document4.mime_type = "audio/ogg";
        document4.file_reference = new byte[0];
        TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio3 = new TLRPC.TL_documentAttributeAudio();
        tL_documentAttributeAudio3.flags = 1028;
        tL_documentAttributeAudio3.duration = 3.0d;
        tL_documentAttributeAudio3.voice = true;
        tL_documentAttributeAudio3.waveform = new byte[]{0, 4, 17, -50, -93, 86, -103, -45, -12, -26, 63, -25, -3, 109, -114, -54, -4, -1, -1, -1, -1, -29, -1, -1, -25, -1, -1, -97, -43, 57, -57, -108, 1, -91, -4, -47, 21, 99, 10, 97, 43, 45, 115, -112, -77, 51, -63, 66, 40, 34, -122, -116, 48, -124, 16, 66, -120, 16, 68, 16, 33, 4, 1};
        tL_message17.media.document.attributes.add(tL_documentAttributeAudio3);
        tL_message17.out = true;
        TLRPC.TL_peerUser tL_peerUser21 = new TLRPC.TL_peerUser();
        tL_message17.peer_id = tL_peerUser21;
        tL_peerUser21.user_id = 0L;
        i10 = ((e) atdVar).currentAccount;
        hh7 hh7Var9 = new hh7(i10, tL_message17, true, false);
        hh7Var9.i0 = 1;
        hh7Var9.b0 = 0.3f;
        hh7Var9.E0 = true;
        arrayList.add(hh7Var9);
        arrayList.add(hh7Var7);
        TLRPC.TL_message tL_message18 = new TLRPC.TL_message();
        tL_message18.date = currentTimeMillis - 3590;
        tL_message18.dialog_id = 1L;
        tL_message18.flags = q28.f4;
        tL_message18.from_id = new TLRPC.TL_peerUser();
        tL_message18.id = 1;
        TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = new TLRPC.TL_messageMediaPhoto();
        tL_message18.media = tL_messageMediaPhoto;
        tL_messageMediaPhoto.flags |= 3;
        tL_messageMediaPhoto.photo = new TLRPC.TL_photo();
        TLRPC.Photo photo = tL_message18.media.photo;
        photo.file_reference = new byte[0];
        photo.has_stickers = false;
        photo.id = 1L;
        photo.access_hash = 0L;
        photo.date = i27;
        TLRPC.TL_photoSize tL_photoSize = new TLRPC.TL_photoSize();
        tL_photoSize.size = 0;
        tL_photoSize.w = 500;
        tL_photoSize.h = q28.Y4;
        tL_photoSize.type = "s";
        tL_photoSize.location = new TLRPC.TL_fileLocationUnavailable();
        tL_message18.media.photo.sizes.add(tL_photoSize);
        tL_message18.message = oo6.M0(2131743600, null);
        tL_message18.out = false;
        TLRPC.TL_peerUser tL_peerUser22 = new TLRPC.TL_peerUser();
        tL_message18.peer_id = tL_peerUser22;
        i11 = ((e) atdVar).currentAccount;
        tL_peerUser22.user_id = aee.h(i11).e();
        i12 = ((e) atdVar).currentAccount;
        hh7 hh7Var10 = new hh7(i12, tL_message18, true, false);
        hh7Var10.E0 = true;
        arrayList.add(hh7Var10);
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return false;
    }

    public final boolean E() {
        atd atdVar = this.f;
        byte b = atdVar.b;
        if (atdVar.E0 == null || b != 1 || atdVar.n != 3 || atdVar.w.g == 0) {
            if (atdVar.D0 == null) {
                return false;
            }
            if (b != 2 && (b != 1 || atdVar.n != 2)) {
                return false;
            }
        }
        return true;
    }

    @Override // un9
    public final int b() {
        int size = this.d.size();
        return E() ? size + 1 : size;
    }

    @Override // un9
    public final int d(int i) {
        if (E()) {
            if (i == 0) {
                if (this.f.n == 3) {
                    wd2 wd2Var = wd2.a;
                    return 11;
                }
                wd2 wd2Var2 = wd2.a;
                return 10;
            }
            i--;
        }
        if (i >= 0) {
            ArrayList arrayList = this.d;
            if (i < arrayList.size()) {
                return wd2.c((hh7) arrayList.get(i)).ordinal();
            }
        }
        wd2 wd2Var3 = wd2.a;
        return 11;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        boolean z;
        boolean z2;
        wd2 wd2Var = wd2.P[qo9Var.f];
        if (wd2Var == wd2.w || wd2Var == wd2.x) {
            return;
        }
        if (E()) {
            i--;
        }
        ArrayList arrayList = this.d;
        hh7 hh7Var = (hh7) arrayList.get(i);
        View view = qo9Var.a;
        boolean z3 = view instanceof vf2;
        atd atdVar = this.f;
        if (!z3) {
            if (view instanceof yn1) {
                yn1 yn1Var = (yn1) view;
                yn1Var.setMessageObject(hh7Var);
                yn1Var.setAlpha(1.0f);
                atdVar.f1();
                return;
            }
            return;
        }
        vf2 vf2Var = (vf2) view;
        vf2Var.l6 = false;
        int i2 = i - 1;
        int d = d(i2);
        int i3 = i + 1;
        int d2 = d(i3);
        if (!(hh7Var.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && d == qo9Var.f) {
            hh7 hh7Var2 = (hh7) arrayList.get(i2);
            if (hh7Var2.a4() == hh7Var.a4() && Math.abs(hh7Var2.k.date - hh7Var.k.date) <= 300) {
                z = true;
                if (d2 == qo9Var.f || i3 >= arrayList.size()) {
                    z2 = false;
                } else {
                    hh7 hh7Var3 = (hh7) arrayList.get(i3);
                    z2 = !(hh7Var3.k.reply_markup instanceof TLRPC.TL_replyInlineMarkup) && hh7Var3.a4() == hh7Var.a4() && Math.abs(hh7Var3.k.date - hh7Var.k.date) <= 300;
                }
                vf2Var.l6 = !this.e || atdVar.O1 < 0;
                vf2Var.setFullyDraw(true);
                vf2Var.M3(hh7Var, null, z, z2, false);
            }
        }
        z = false;
        if (d2 == qo9Var.f) {
        }
        z2 = false;
        vf2Var.l6 = !this.e || atdVar.O1 < 0;
        vf2Var.setFullyDraw(true);
        vf2Var.M3(hh7Var, null, z, z2, false);
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        l69 l69Var;
        View view;
        int i2;
        wd2 wd2Var = wd2.P[i];
        wd2 wd2Var2 = wd2.a;
        atd atdVar = this.f;
        if (wd2Var == wd2Var2) {
            i2 = ((e) atdVar).currentAccount;
            vf2 vf2Var = new vf2(this.c, i2, false, null, new ze(this, (byte) 4));
            vf2Var.setDelegate(new m9h((byte) 28));
            view = vf2Var;
        } else {
            boolean b = wd2Var.b();
            Context context = this.c;
            if (b) {
                yn1 x = yn1.x(context, wd2Var, false, atdVar.a);
                x.setDelegate(new nch((byte) 28));
                view = x;
            } else {
                if (wd2Var == wd2.w) {
                    if (atdVar.D0.getParent() != null) {
                        ((ViewGroup) atdVar.D0.getParent()).removeView(atdVar.D0);
                    }
                    l69Var = new l69(context, (byte) 15);
                    l69Var.addView(atdVar.D0, hyg.e(-1, 76, 17));
                } else if (wd2Var == wd2.f) {
                    view = new fa2(atdVar.getParentActivity(), (byte) 28);
                } else {
                    if (atdVar.E0.getParent() != null) {
                        ((ViewGroup) atdVar.E0.getParent()).removeView(atdVar.E0);
                    }
                    l69Var = new l69(context, (byte) 16);
                    l69Var.addView(atdVar.E0, hyg.e(-1, 76, 17));
                }
                view = l69Var;
            }
        }
        return cz6.h(view, view, -1, -2);
    }
}
