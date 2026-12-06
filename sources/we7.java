// default package

import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import j$.util.concurrent.ConcurrentHashMap;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class we7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ we7(gw1 gw1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = gw1Var;
        this.d = arrayList;
        this.b = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b2, code lost:
    
        if (r1 == null) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        v51 v51Var = (v51) this.c;
        gk7 gk7Var = (gk7) this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = gk7Var.b.queryFinalized("SELECT data FROM business_links ORDER BY order_value ASC", new Object[0]);
                while (sQLiteCursor.next()) {
                    NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                    arrayList.add(TL_account.TL_businessChatLink.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false));
                }
                sQLiteCursor.dispose();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    TL_account.TL_businessChatLink tL_businessChatLink = (TL_account.TL_businessChatLink) arrayList.get(i);
                    if (!tL_businessChatLink.entities.isEmpty()) {
                        for (int i2 = 0; i2 < tL_businessChatLink.entities.size(); i2++) {
                            TLRPC.MessageEntity messageEntity = tL_businessChatLink.entities.get(i2);
                            if (messageEntity instanceof TLRPC.TL_messageEntityMentionName) {
                                arrayList4.add(Long.valueOf(((TLRPC.TL_messageEntityMentionName) messageEntity).user_id));
                            } else if (messageEntity instanceof TLRPC.TL_inputMessageEntityMentionName) {
                                arrayList4.add(Long.valueOf(((TLRPC.TL_inputMessageEntityMentionName) messageEntity).user_id.user_id));
                            }
                        }
                    }
                }
                if (!arrayList4.isEmpty()) {
                    gk7Var.m0(arrayList4, arrayList2, false);
                }
                if (!arrayList5.isEmpty()) {
                    gk7Var.R(TextUtils.join(",", arrayList5), arrayList3);
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
            sQLiteCursor.dispose();
            ul.e3(new pf7((Object) v51Var, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, this.b, (byte) 4));
        } finally {
        }
    }

    private final void b() {
        int i;
        qv1 qv1Var = (qv1) this.c;
        TLObject tLObject = (TLObject) this.d;
        gw1 gw1Var = qv1Var.a;
        gw1Var.yc.b();
        boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
        boolean z2 = this.b;
        if (!z) {
            h41.b0(gw1Var).Q(R.raw.error, 36, fg6.M0(z2 ? 2131754428 : 2131754378, null)).k(true);
            return;
        }
        i = ((e) gw1Var).currentAccount;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
        yw6.d0(i).M1(tL_messages_stickerSet, false);
        if (gw1Var.getParentActivity() == null || gw1Var.getParentActivity() == null) {
            return;
        }
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
        tL_inputStickerSetID.id = stickerSet.id;
        if (!z2) {
            icb icbVar = new icb(gw1Var.getParentActivity(), gw1Var, tL_inputStickerSetID, null, gw1Var.a0, gw1Var.Da);
            boolean X7 = gw1Var.X7();
            icbVar.g0 = X7;
            icbVar.h = X7;
            gw1Var.showDialog(icbVar);
            return;
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(tL_inputStickerSetID);
        t04 t04Var = new t04(gw1Var, gw1Var.getParentActivity(), gw1Var.Da, arrayList);
        boolean X72 = gw1Var.X7();
        t04Var.g0 = X72;
        t04Var.h = X72;
        gw1Var.showDialog(t04Var);
    }

    private final void c() {
        dc2 dc2Var = (dc2) this.c;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        hc2 hc2Var = dc2Var.y.d;
        hc2Var.P = false;
        if (this.b || !chat.join_request) {
            return;
        }
        chat.join_request = false;
        hc2Var.Q = true;
        hc2Var.getMessagesController().r5(chat.id, 0L, false, false, false, new bc2(dc2Var, (byte) 1), new cc2(dc2Var, chat, (byte) 3));
    }

    private final void d() {
        ((ep2) this.c).T0((mkc) this.d, this.b, false);
    }

    private final void e() {
        boolean z;
        ol3 ol3Var = (ol3) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        xl3 xl3Var = ol3Var.b;
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            z = this.b;
            if (i >= size) {
                break;
            }
            TLRPC.Dialog dialog = (TLRPC.Dialog) arrayList.get(i);
            if (dialog != null) {
                xl3Var.getNotificationsController().T(dialog.id, z ? 3 : 4, 0L);
                i2++;
            }
            i++;
        }
        g31 g31Var = new g31(xl3Var.getParentActivity(), null);
        g31Var.b.setText(z ? fg6.G(i2, "NotificationsMutedHintChats", new Object[0]) : fg6.G(i2, "NotificationsUnmutedHintChats", new Object[0]));
        if (z) {
            g31Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            g31Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        z31.g(xl3Var, g31Var, 1500).j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        if (r6 == null) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void f() {
        SQLiteDatabase sQLiteDatabase;
        gk7 gk7Var = (gk7) this.c;
        mkc mkcVar = (mkc) this.d;
        ArrayList arrayList = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteDatabase = gk7Var.b;
            } catch (Exception e) {
                if4.g(e, true);
            }
            if (sQLiteDatabase == null) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            StringBuilder sb = new StringBuilder("SELECT id, data, type FROM story_drafts WHERE type = ");
            sb.append(this.b ? "2" : "0 OR type = 1");
            sb.append(" ORDER BY date DESC");
            sQLiteCursor = sQLiteDatabase.queryFinalized(sb.toString(), new Object[0]);
            while (sQLiteCursor.next()) {
                long longValue = sQLiteCursor.longValue(0);
                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(1);
                if (byteBufferValue != null) {
                    try {
                        gt3 gt3Var = new gt3(byteBufferValue);
                        gt3Var.a = longValue;
                        arrayList.add(gt3Var);
                    } catch (Exception e2) {
                        if4.g(e2, true);
                        arrayList2.add(Long.valueOf(longValue));
                    }
                    byteBufferValue.reuse();
                }
            }
            sQLiteCursor.dispose();
            if (arrayList2.size() > 0) {
                for (int i = 0; i < arrayList2.size(); i++) {
                    sQLiteDatabase.executeFast("DELETE FROM story_drafts WHERE id = " + arrayList2.get(i)).stepThis().dispose();
                }
            }
            sQLiteCursor.dispose();
            ul.e3(new et3(mkcVar, arrayList, (byte) 0));
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void g() {
        df4 df4Var = (df4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        ug4 ug4Var = !z ? (ug4) df4Var.h.get(str) : (ug4) df4Var.n.get(str);
        df4Var.y.remove(str);
        if (ug4Var != null) {
            df4Var.n.remove(str);
            df4Var.e.remove(ug4Var);
            df4Var.f.remove(ug4Var);
            if (ug4Var.m != 3) {
                ug4Var.m = (byte) 2;
                Utilities.d.b(new qg4(ug4Var, (byte) 1));
                String str2 = ug4Var.l;
                if (str2 == null) {
                    Set set = w70.a;
                } else {
                    w70.a.remove(str2);
                }
                ug4Var.o.a();
                ug4Var.b();
            }
        }
    }

    private final void h() {
        ((rh4) this.c).c0((qq4) this.d, !this.b);
    }

    private final void i() {
        ((tq4) this.c).U0((qq4) this.d, !this.b);
    }

    private final void j() {
        gx4 gx4Var = (gx4) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = gx4Var.c;
        if (tLObject instanceof TLRPC.messages_BotResults) {
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            gx4Var.h = messages_botresults.next_offset;
            if (this.b) {
                arrayList.clear();
            }
            for (int i = 0; i < messages_botresults.results.size(); i++) {
                TLRPC.BotInlineResult botInlineResult = messages_botresults.results.get(i);
                TLRPC.Document document = botInlineResult.document;
                if (document != null) {
                    arrayList.add(document);
                } else {
                    TLRPC.Photo photo = botInlineResult.photo;
                    if (photo != null) {
                        arrayList.add(photo);
                    } else if (botInlineResult.content != null) {
                        arrayList.add(botInlineResult);
                    }
                }
            }
            gx4Var.d = false;
            gx4Var.F(false);
            gx4Var.f();
        }
    }

    private final void k() {
        x75 x75Var = (x75) this.c;
        m12 m12Var = (m12) this.d;
        boolean z = this.b;
        if (x75Var.b) {
            return;
        }
        try {
            if (m12Var.b != ((s75) m12Var.c).l()) {
                x75Var.c("STORAGE_CANCELED");
                return;
            }
            swe.b = x75Var;
            LaunchActivity launchActivity = LaunchActivity.H1;
            if (launchActivity == null || launchActivity.isFinishing() || launchActivity.isDestroyed() || launchActivity.t().P()) {
                x75Var.c("AUTH_UNAVAILABLE");
                return;
            }
            x75Var.e = launchActivity;
            try {
                if (z) {
                    x75Var.a();
                } else if (Build.VERSION.SDK_INT >= 30) {
                    x75Var.d();
                } else {
                    x75Var.b();
                }
            } catch (Exception e) {
                if4.g(e, true);
                x75Var.a();
            }
        } catch (Exception e2) {
            if4.g(e2, true);
            x75Var.c("AUTH_UNAVAILABLE");
        }
    }

    private final void l() {
        te5 te5Var = (te5) this.c;
        te5 te5Var2 = (te5) this.d;
        if (this.b) {
            te5Var.y.removeView(te5Var2);
        }
        te5Var2.setVisibility(8);
        te5Var.A0 = null;
    }

    private final void m() {
        rr5 rr5Var = (rr5) this.c;
        ImageReceiver imageReceiver = (ImageReceiver) this.d;
        int i = 0;
        while (true) {
            int i2 = 3;
            if (i >= 3) {
                return;
            }
            if (i > 0 && !this.b) {
                return;
            }
            if (i == 0) {
                i2 = 1;
            } else if (i == 1) {
                i2 = 0;
            }
            int A = imageReceiver.A(i2);
            if (A != 0) {
                if (i == 0) {
                    HashMap hashMap = rr5Var.l;
                    SparseArray sparseArray = rr5Var.m;
                    String str = (String) sparseArray.get(A);
                    if (str != null) {
                        pr5 pr5Var = (pr5) hashMap.get(str);
                        if (pr5Var != null) {
                            ArrayList arrayList = pr5Var.c;
                            int indexOf = arrayList.indexOf(imageReceiver);
                            if (indexOf >= 0) {
                                arrayList.remove(indexOf);
                                pr5Var.d.remove(indexOf);
                            }
                            if (arrayList.isEmpty()) {
                                hashMap.remove(str);
                            }
                        }
                        sparseArray.remove(A);
                    }
                }
                fr5 fr5Var = (fr5) rr5Var.k.get(A);
                if (fr5Var != null) {
                    fr5Var.b(imageReceiver);
                }
            }
            i++;
        }
    }

    private final void n() {
        LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) this.c;
        wd wdVar = (wd) this.d;
        languageSelectActivity.getClass();
        wdVar.dismiss();
        if (this.b) {
            return;
        }
        ul.f3(new v36(languageSelectActivity, (byte) 2), 10L);
    }

    private final void o() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        e eVar = (e) this.d;
        String str = LaunchActivity.C1;
        launchActivity.u0(eVar, this.b, false);
    }

    private final void p() {
        int i;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        pi0 pi0Var = (pi0) this.d;
        String str = LaunchActivity.C1;
        ((ApplicationLoaderImpl) a.a).getClass();
        si0 e = si0.e();
        String str2 = e.a;
        pi0 pi0Var2 = (str2 == null || (i = e.b) == 0) ? null : new pi0(str2, i, e.c);
        if (pi0Var2 != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (si0.e().j) {
                return;
            }
            if (this.b || pi0Var == null || (fma.Q(pi0Var2.b, pi0Var.b) && pi0Var2.a > pi0Var.a)) {
                ((ApplicationLoaderImpl) a.a).getClass();
                try {
                    new fic(launchActivity, pi0Var2).show();
                } catch (Exception e2) {
                    if4.g(e2, true);
                }
            }
        }
    }

    private final void q() {
        vq6 vq6Var = (vq6) this.c;
        vq6Var.getMessagesController().O1().r0(vq6Var.e, (ArrayList) this.d, this.b, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:0x02df, code lost:
    
        if (r5 != null) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x02f1, code lost:
    
        r0 = new qm6();
        r15 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x02fb, code lost:
    
        if (r15 >= r1.m()) goto L373;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x02fd, code lost:
    
        r2 = r1.j(r15);
        r4 = (java.util.ArrayList) r1.n(r15);
        r5 = r4.size();
        r8 = r7;
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x030d, code lost:
    
        if (r6 >= r5) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x030f, code lost:
    
        r10 = r4.get(r6);
        r6 = r6 + 1;
        r10 = (org.telegram.tgnet.tl.TL_ephemeral.EphemeralMessage) r10;
        r11 = r10.anchor_msg_id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x0319, code lost:
    
        if (r11 == 0) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x031b, code lost:
    
        r12 = r13.o0;
        r14 = r10.id;
        r12 = (qm6) r12.a;
        r7 = (android.util.SparseIntArray) r12.f(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x032b, code lost:
    
        if (r7 == null) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x032d, code lost:
    
        r17 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0334, code lost:
    
        if (r7.get(r11, -1) != r14) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0336, code lost:
    
        r7.delete(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x033d, code lost:
    
        if (r7.size() != 0) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x033f, code lost:
    
        r12.l(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0345, code lost:
    
        r1 = r10.anchor_msg_id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0347, code lost:
    
        if (r1 == 0) goto L376;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0349, code lost:
    
        r1 = r13.c0(r2, r1);
        r8 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x034e, code lost:
    
        if (r1 == null) goto L377;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0350, code lost:
    
        if (r8 != 0) goto L162;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0352, code lost:
    
        r8 = xg4.s(r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0357, code lost:
    
        r8.add(new k97(r13.currentAccount, r1, true, true));
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0362, code lost:
    
        r1 = r17;
        r8 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0343, code lost:
    
        r17 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0365, code lost:
    
        r15 = r15 + 1;
        r7 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:184:0x036d, code lost:
    
        if (r0.i() != false) goto L402;
     */
    /* JADX WARN: Code restructure failed: missing block: B:185:0x036f, code lost:
    
        ul.e3(new yh7(r13, r0, 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x0378, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:187:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x02ee, code lost:
    
        r5.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x02ec, code lost:
    
        if (r5 != null) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:317:0x05a0, code lost:
    
        if (se2.r0(r7) != false) goto L276;
     */
    /* JADX WARN: Code restructure failed: missing block: B:327:0x05b9, code lost:
    
        if (se2.r0(r7) != false) goto L276;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:250:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:255:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:259:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x04e4  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x04eb  */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        ArrayList arrayList;
        TLRPC.Message message;
        int i2;
        TLRPC.Peer peer;
        ArrayList arrayList2;
        LongSparseIntArray longSparseIntArray;
        int i3;
        ArrayList arrayList3;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement sQLitePreparedStatement2;
        boolean z;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        SQLitePreparedStatement executeFast;
        SQLitePreparedStatement sQLitePreparedStatement3;
        int i4;
        int writeFrame;
        byte b = this.a;
        long j = 0;
        byte b2 = 6;
        byte b3 = 4;
        SQLitePreparedStatement sQLitePreparedStatement4 = null;
        boolean z2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                qh7 qh7Var = (qh7) obj2;
                TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) obj;
                ConcurrentHashMap concurrentHashMap = qh7Var.S;
                ConcurrentHashMap concurrentHashMap2 = qh7Var.R;
                boolean z3 = this.b;
                if (!z3) {
                    qh7Var.o(tL_messages_dialogs.dialogs);
                }
                qm6 qm6Var = new qm6();
                qm6 qm6Var2 = new qm6();
                qm6 qm6Var3 = new qm6(tL_messages_dialogs.users.size());
                qm6 qm6Var4 = new qm6(tL_messages_dialogs.chats.size());
                LongSparseIntArray longSparseIntArray2 = new LongSparseIntArray();
                for (int i5 = 0; i5 < tL_messages_dialogs.users.size(); i5++) {
                    TLRPC.User user = tL_messages_dialogs.users.get(i5);
                    qm6Var3.k(user.id, user);
                }
                for (int i6 = 0; i6 < tL_messages_dialogs.chats.size(); i6++) {
                    TLRPC.Chat chat = tL_messages_dialogs.chats.get(i6);
                    qm6Var4.k(chat.id, chat);
                }
                ArrayList arrayList4 = new ArrayList();
                int i7 = 0;
                while (i7 < tL_messages_dialogs.messages.size()) {
                    TLRPC.Message message2 = tL_messages_dialogs.messages.get(i7);
                    boolean z4 = z3;
                    LongSparseIntArray longSparseIntArray3 = longSparseIntArray2;
                    long j2 = qh7Var.u2;
                    if ((j2 == 0 || j2 != message2.dialog_id) && (peer = message2.peer_id) != null) {
                        arrayList2 = arrayList4;
                        long j3 = peer.channel_id;
                        if (j3 != 0) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) qm6Var4.f(j3);
                            if (chat2 != null) {
                                break;
                            }
                        } else {
                            long j4 = peer.chat_id;
                            if (j4 != 0) {
                                TLRPC.Chat chat3 = (TLRPC.Chat) qm6Var4.f(j4);
                                if (chat3 != null) {
                                    if (chat3.migrated_to == null) {
                                        break;
                                    }
                                    longSparseIntArray = longSparseIntArray3;
                                    i3 = i7;
                                    arrayList3 = arrayList2;
                                }
                            }
                        }
                        i7 = i3 + 1;
                        longSparseIntArray2 = longSparseIntArray;
                        arrayList4 = arrayList3;
                        z3 = z4;
                    } else {
                        arrayList2 = arrayList4;
                    }
                    i3 = i7;
                    arrayList3 = arrayList2;
                    longSparseIntArray = longSparseIntArray3;
                    k97 k97Var = new k97(qh7Var.currentAccount, message2, qm6Var3, qm6Var4, false, false);
                    arrayList3.add(k97Var);
                    long B0 = k97.B0(k97Var.k);
                    ArrayList arrayList5 = (ArrayList) qm6Var2.f(B0);
                    if (arrayList5 == null) {
                        arrayList5 = new ArrayList(1);
                    }
                    arrayList5.add(k97Var);
                    qm6Var2.k(B0, arrayList5);
                    i7 = i3 + 1;
                    longSparseIntArray2 = longSparseIntArray;
                    arrayList4 = arrayList3;
                    z3 = z4;
                }
                boolean z5 = z3;
                LongSparseIntArray longSparseIntArray4 = longSparseIntArray2;
                qh7Var.getFileLoader().m(arrayList4);
                while (i < tL_messages_dialogs.dialogs.size()) {
                    TLRPC.Dialog dialog = tL_messages_dialogs.dialogs.get(i);
                    ai3.w(dialog);
                    long j5 = qh7Var.u2;
                    if (j5 == 0 || j5 != dialog.id) {
                        if (ai3.x(dialog)) {
                            TLRPC.Chat chat4 = (TLRPC.Chat) qm6Var4.f(-dialog.id);
                            i = (chat4 != null && se2.r0(chat4)) ? i + 1 : 0;
                        } else if (ai3.y(dialog.id)) {
                            TLRPC.Chat chat5 = (TLRPC.Chat) qm6Var4.f(-dialog.id);
                            if (chat5 != null) {
                                if (chat5.migrated_to == null) {
                                    if (se2.r0(chat5)) {
                                    }
                                }
                            }
                        }
                    }
                    if (dialog.last_message_date == 0 && (arrayList = (ArrayList) qm6Var2.f(dialog.id)) != null) {
                        int i8 = Integer.MIN_VALUE;
                        for (int i9 = 0; i9 < arrayList.size(); i9++) {
                            k97 k97Var2 = (k97) arrayList.get(i9);
                            if (k97Var2 != null && (message = k97Var2.k) != null && (i2 = message.date) > i8) {
                                i8 = i2;
                            }
                        }
                        if (i8 > Integer.MIN_VALUE) {
                            dialog.last_message_date = i8;
                        }
                    }
                    qm6Var.k(dialog.id, dialog);
                    longSparseIntArray4.put(dialog.id, dialog.unread_count);
                    Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(dialog.id));
                    if (num == null) {
                        num = 0;
                    }
                    int i10 = dialog.read_inbox_max_id;
                    int i11 = dialog.top_message;
                    if (i10 > i11) {
                        dialog.read_inbox_max_id = i11;
                    }
                    int intValue = num.intValue();
                    int i12 = dialog.top_message;
                    if (intValue > i12) {
                        num = Integer.valueOf(i12);
                    }
                    concurrentHashMap2.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(num.intValue(), dialog.read_inbox_max_id)));
                    Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(dialog.id));
                    if (num2 == null) {
                        num2 = 0;
                    }
                    concurrentHashMap.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(num2.intValue(), dialog.read_outbox_max_id)));
                }
                ul.e3(new cea((Object) qh7Var, (Object) tL_messages_dialogs, (Object) qm6Var, (Object) qm6Var2, z5, (Object) longSparseIntArray4, (byte) 11));
                return;
            case 1:
                gk7 gk7Var = (gk7) obj2;
                HashMap hashMap = (HashMap) obj;
                try {
                    if (j21.a) {
                        if4.b(gk7Var.currentAccount + " save contacts to db " + hashMap.size());
                    }
                    gk7Var.b.executeFast("DELETE FROM user_contacts_v7 WHERE 1").stepThis().dispose();
                    gk7Var.b.executeFast("DELETE FROM user_phones_v7 WHERE 1").stepThis().dispose();
                    gk7Var.b.beginTransaction();
                    executeFast = gk7Var.b.executeFast("REPLACE INTO user_contacts_v7 VALUES(?, ?, ?, ?, ?)");
                } catch (Exception e) {
                    e = e;
                    sQLitePreparedStatement = null;
                } catch (Throwable th) {
                    th = th;
                    sQLitePreparedStatement = null;
                }
                try {
                    SQLitePreparedStatement executeFast2 = gk7Var.b.executeFast("REPLACE INTO user_phones_v7 VALUES(?, ?, ?, ?)");
                    try {
                        Iterator it = hashMap.entrySet().iterator();
                        while (it.hasNext()) {
                            kx2 kx2Var = (kx2) ((Map.Entry) it.next()).getValue();
                            ArrayList arrayList6 = kx2Var.e;
                            ArrayList arrayList7 = kx2Var.g;
                            if (!arrayList6.isEmpty() && !arrayList7.isEmpty()) {
                                executeFast.requery();
                                executeFast.bindString(1, kx2Var.b);
                                executeFast.bindInteger(2, kx2Var.a);
                                executeFast.bindString(3, kx2Var.i);
                                executeFast.bindString(4, kx2Var.j);
                                executeFast.bindInteger(5, kx2Var.l);
                                executeFast.step();
                                for (int i13 = 0; i13 < arrayList6.size(); i13++) {
                                    executeFast2.requery();
                                    executeFast2.bindString(1, kx2Var.b);
                                    executeFast2.bindString(2, (String) arrayList6.get(i13));
                                    executeFast2.bindString(3, (String) arrayList7.get(i13));
                                    executeFast2.bindInteger(4, ((Integer) kx2Var.h.get(i13)).intValue());
                                    executeFast2.step();
                                }
                            }
                        }
                        executeFast.dispose();
                        try {
                            executeFast2.dispose();
                            gk7Var.b.commitTransaction();
                            if (z2) {
                                gk7Var.b.executeFast("DROP TABLE IF EXISTS user_contacts_v6;").stepThis().dispose();
                                gk7Var.b.executeFast("DROP TABLE IF EXISTS user_phones_v6;").stepThis().dispose();
                                gk7Var.a.b(new fj7(gk7Var, false, false ? 1 : 0));
                            }
                            sQLiteDatabase2 = gk7Var.b;
                            if (sQLiteDatabase2 == null) {
                                return;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            sQLitePreparedStatement2 = executeFast2;
                            sQLitePreparedStatement = null;
                            z = true;
                            try {
                                gk7Var.p(e, z);
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                }
                                sQLiteDatabase2 = gk7Var.b;
                                if (sQLiteDatabase2 == null) {
                                    return;
                                }
                                sQLiteDatabase2.commitTransaction();
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                }
                                sQLiteDatabase = gk7Var.b;
                                if (sQLiteDatabase != null) {
                                    sQLiteDatabase.commitTransaction();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            sQLitePreparedStatement2 = executeFast2;
                            sQLitePreparedStatement = null;
                            if (sQLitePreparedStatement != null) {
                            }
                            if (sQLitePreparedStatement2 != null) {
                            }
                            sQLiteDatabase = gk7Var.b;
                            if (sQLiteDatabase != null) {
                            }
                            throw th;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        sQLitePreparedStatement = executeFast;
                        sQLitePreparedStatement2 = executeFast2;
                    } catch (Throwable th4) {
                        th = th4;
                        sQLitePreparedStatement = executeFast;
                        sQLitePreparedStatement2 = executeFast2;
                    }
                } catch (Exception e4) {
                    e = e4;
                    sQLitePreparedStatement = executeFast;
                    z = true;
                    sQLitePreparedStatement2 = null;
                    gk7Var.p(e, z);
                    if (sQLitePreparedStatement != null) {
                    }
                    if (sQLitePreparedStatement2 != null) {
                    }
                    sQLiteDatabase2 = gk7Var.b;
                    if (sQLiteDatabase2 == null) {
                    }
                    sQLiteDatabase2.commitTransaction();
                    return;
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement = executeFast;
                    sQLitePreparedStatement2 = null;
                    if (sQLitePreparedStatement != null) {
                    }
                    if (sQLitePreparedStatement2 != null) {
                    }
                    sQLiteDatabase = gk7Var.b;
                    if (sQLiteDatabase != null) {
                    }
                    throw th;
                }
                sQLiteDatabase2.commitTransaction();
                return;
            case 2:
                gk7 gk7Var2 = (gk7) obj2;
                qm6 qm6Var5 = (qm6) obj;
                qm6 qm6Var6 = new qm6();
                try {
                    if (z2) {
                        try {
                            gk7Var2.b.beginTransaction();
                        } catch (Exception e5) {
                            e = e5;
                            sQLitePreparedStatement3 = null;
                            gk7Var2.p(e, true);
                            break;
                        } catch (Throwable th6) {
                            th = th6;
                            if (sQLitePreparedStatement4 != null) {
                                sQLitePreparedStatement4.dispose();
                            }
                            throw th;
                        }
                    }
                    sQLitePreparedStatement3 = gk7Var2.b.executeFast("DELETE FROM ephemeral_messages WHERE dialog_id = ? AND id = ?;");
                    int i14 = 0;
                    while (i14 < qm6Var5.m()) {
                        try {
                            boolean z6 = z2;
                            long j6 = qm6Var5.j(i14);
                            ArrayList arrayList8 = (ArrayList) qm6Var5.n(i14);
                            if (arrayList8 != null) {
                                qm6Var6.k(j6, gk7Var2.Y(arrayList8, j6));
                                for (int i15 = 0; i15 < arrayList8.size(); i15++) {
                                    sQLitePreparedStatement3.requery();
                                    sQLitePreparedStatement3.bindLong(1, j6);
                                    sQLitePreparedStatement3.bindInteger(2, ((Integer) arrayList8.get(i15)).intValue());
                                    sQLitePreparedStatement3.step();
                                }
                            }
                            i14++;
                            z2 = z6 ? 1 : 0;
                        } catch (Exception e6) {
                            e = e6;
                            gk7Var2.p(e, true);
                        }
                    }
                    boolean z7 = z2;
                    int i16 = 0;
                    while (i16 < qm6Var5.m()) {
                        long j7 = qm6Var5.j(i16);
                        ArrayList arrayList9 = (ArrayList) qm6Var5.n(i16);
                        yw6 mediaDataController = gk7Var2.getMediaDataController();
                        fk7 a = fk7.a(j7, j);
                        mediaDataController.getClass();
                        ul.e3(new ql6(mediaDataController, sQLitePreparedStatement4, a, (byte) 6));
                        String join = TextUtils.join(",", arrayList9);
                        SQLiteDatabase sQLiteDatabase3 = gk7Var2.b;
                        Locale locale = Locale.US;
                        sQLiteDatabase3.executeFast("DELETE FROM bot_keyboard WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        gk7Var2.b.executeFast("DELETE FROM bot_keyboard_topics WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        i16++;
                        j = j;
                    }
                    if (z7) {
                        gk7Var2.b.commitTransaction();
                        break;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    sQLitePreparedStatement4 = 4;
                }
                break;
            case 3:
                hb hbVar = (hb) obj2;
                String str = (String) obj;
                ya yaVar = hbVar.x;
                ArrayList arrayList10 = hbVar.y;
                arrayList10.clear();
                d3a.a().getClass();
                ArrayList arrayList11 = new ArrayList();
                try {
                    JSONArray jSONArray = new JSONArray(str).getJSONArray(1);
                    for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                        arrayList11.add(jSONArray.getString(i17));
                    }
                } catch (Exception e7) {
                    if4.g(e7, false);
                    try {
                        JSONArray jSONArray2 = new JSONObject(str).getJSONObject("gossip").getJSONArray("results");
                        for (int i18 = 0; i18 < jSONArray2.length(); i18++) {
                            arrayList11.add(jSONArray2.getJSONObject(i18).getString("key"));
                        }
                    } catch (Exception e8) {
                        if4.g(e8, false);
                        try {
                            JSONArray jSONArray3 = new JSONArray(str);
                            for (int i19 = 0; i19 < jSONArray3.length(); i19++) {
                                String string = jSONArray3.getJSONObject(i19).getString("phrase");
                                if (!TextUtils.isEmpty(string)) {
                                    arrayList11.add(string);
                                }
                            }
                        } catch (Exception e9) {
                            if4.g(e9, false);
                        }
                    }
                }
                arrayList10.addAll(arrayList11);
                yaVar.h3.O(true);
                if (z2 != (!arrayList10.isEmpty())) {
                    yaVar.g3.g1(0, 0);
                    return;
                }
                return;
            case 4:
                wd wdVar = (wd) obj2;
                View view = (View) obj;
                if (view instanceof pub) {
                    pub pubVar = (pub) view;
                    if (pubVar.a) {
                        pubVar.a = false;
                        pubVar.invalidate();
                    }
                }
                if (z2) {
                    wdVar.dismiss();
                    return;
                }
                return;
            case 5:
                int i20 = AnimatedPhoneNumberEditText.c2;
                ((AnimatedPhoneNumberEditText) obj2).C((String) obj, z2);
                return;
            case 6:
                a();
                return;
            case 7:
                ((CameraController) obj2).lambda$initCamera$4(z2, (Runnable) obj);
                return;
            case 8:
                ((gw1) obj2).fb(z2 ? 1 : 0, (ArrayList) obj, false, false);
                return;
            case 9:
                ((gw1) obj2).bd((k97) obj, z2);
                return;
            case 10:
                b();
                return;
            case 11:
                ((b32) obj2).e0((EditTextBoldCursor) obj, z2, 10);
                return;
            case 12:
                ((fkc) obj2).a((Bitmap) obj, Boolean.valueOf(z2));
                return;
            case 13:
                lb2 lb2Var = (lb2) obj2;
                nb2 nb2Var = lb2Var.a;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, nb2Var.o2, nb2Var.getContext());
                String M0 = fg6.M0(2131743269, null);
                wd wdVar2 = alertDialog$Builder.a;
                wdVar2.S = M0;
                wdVar2.U = fg6.M0(2131743270, null);
                alertDialog$Builder.j(fg6.M0(2131747506, null), new ph(lb2Var, (TLRPC.TL_username) obj, z2, b2));
                alertDialog$Builder.o();
                return;
            case 14:
                c();
                return;
            case 15:
                d();
                return;
            case 16:
                e();
                return;
            case 17:
                f();
                return;
            case 18:
                g();
                return;
            case 19:
                h();
                return;
            case 20:
                i();
                return;
            case 21:
                j();
                return;
            case 22:
                k();
                return;
            case 23:
                l();
                return;
            case 24:
                m();
                return;
            case 25:
                n();
                return;
            case 26:
                o();
                return;
            case 27:
                p();
                return;
            case 28:
                q();
                return;
            default:
                lw3 lw3Var = (lw3) obj2;
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                MediaController mediaController = (MediaController) lw3Var.b;
                while (byteBuffer.hasRemaining()) {
                    int remaining = byteBuffer.remaining();
                    ByteBuffer byteBuffer2 = mediaController.z1;
                    if (remaining > byteBuffer2.remaining()) {
                        i4 = byteBuffer.limit();
                        byteBuffer.limit(byteBuffer.position() + byteBuffer2.remaining());
                    } else {
                        i4 = -1;
                    }
                    byteBuffer2.put(byteBuffer);
                    if (byteBuffer2.position() == byteBuffer2.limit() || z2) {
                        writeFrame = mediaController.writeFrame(byteBuffer2, !z2 ? byteBuffer2.limit() : byteBuffer.position());
                        if (writeFrame != 0) {
                            byteBuffer2.rewind();
                            mediaController.l1 += (byteBuffer2.limit() / 2) / (mediaController.B1 / 1000);
                            mediaController.m1++;
                        } else {
                            if4.d("writing frame failed");
                        }
                    }
                    if (i4 != -1) {
                        byteBuffer.limit(i4);
                    }
                }
                mediaController.N1.b(new qq6(lw3Var, byteBuffer, b3));
                return;
        }
    }

    public /* synthetic */ we7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ we7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
