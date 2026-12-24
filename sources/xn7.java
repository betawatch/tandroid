// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import org.json.JSONArray;
import org.json.JSONObject;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.ImageReceiver;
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
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ xn7(yx1 yx1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = yx1Var;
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
        r71 r71Var = (r71) this.c;
        et7 et7Var = (et7) this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = et7Var.b.queryFinalized("SELECT data FROM business_links ORDER BY order_value ASC", new Object[0]);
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
                    et7Var.m0(arrayList4, arrayList2, false);
                }
                if (!arrayList5.isEmpty()) {
                    et7Var.R(TextUtils.join(",", arrayList5), arrayList3);
                }
            } catch (Exception e) {
                tk4.g(e, true);
            }
            sQLiteCursor.dispose();
            cn.g3(new oo7((Object) r71Var, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, this.b, (byte) 4));
        } finally {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x007a, code lost:
    
        if (ju3.b() != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        boolean z = this.b;
        b73 b73Var = (b73) this.c;
        Context context = (Context) this.d;
        boolean z2 = false;
        byte b = 1;
        if (z) {
            ft3[] ft3VarArr = DictationAsr.a;
            ft3 ft3Var = (ft3) b73Var.b;
            long currentTimeMillis = System.currentTimeMillis();
            SharedPreferences f1 = pq7.f1();
            StringBuilder sb = new StringBuilder("tinyasr_checked_");
            sb.append(ft3Var.a);
            boolean z3 = currentTimeMillis - f1.getLong(sb.toString(), 0L) > 86400000;
            if (DictationAsr.N(ft3Var)) {
                if (!ft3Var.l) {
                    ft3Var.l = true;
                    DictationAsr.e.execute(new at3(ft3Var, b));
                }
                if (!z3) {
                    if (DictationAsr.X() && !new File(DictationAsr.D(), "tinypar.tpar").exists() && ju3.b()) {
                        DictationAsr.H(false);
                    }
                }
                DictationAsr.F(ft3Var, false);
            }
        }
        ExecutorService executorService = DictationLid.a;
        if (DictationAsr.R()) {
            ft3[] k0 = DictationAsr.k0();
            int length = k0.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                ft3 ft3Var2 = k0[i];
                if (DictationAsr.N(ft3Var2) && DictationAsr.V(ft3Var2)) {
                    z2 = true;
                    break;
                }
                i++;
            }
            DictationLid.a(context, z2, true);
        }
    }

    private final void c() {
        vd2 vd2Var = (vd2) this.c;
        TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
        xd2 xd2Var = vd2Var.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, xd2Var.r2, xd2Var.getContext());
        String M0 = xo6.M0(2131743118, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = xo6.M0(2131743119, null);
        alertDialog$Builder.j(xo6.M0(2131747393, null), new wi((Object) vd2Var, (Object) tL_username, this.b, (byte) 6));
        alertDialog$Builder.o();
    }

    private final void d() {
        pe2 pe2Var = (pe2) this.c;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        te2 te2Var = pe2Var.y.d;
        te2Var.S = false;
        if (this.b || !chat.join_request) {
            return;
        }
        chat.join_request = false;
        te2Var.T = true;
        te2Var.getMessagesController().v5(chat.id, 0L, false, false, false, new oe2(pe2Var, (byte) 1), new ke2(pe2Var, chat, (byte) 4));
    }

    private final void e() {
        boolean z;
        xp3 xp3Var = (xp3) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        gq3 gq3Var = xp3Var.b;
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
                gq3Var.getNotificationsController().T(dialog.id, z ? 3 : 4, 0L);
                i2++;
            }
            i++;
        }
        d51 d51Var = new d51(gq3Var.getParentActivity(), null);
        d51Var.b.setText(z ? xo6.G(i2, "NotificationsMutedHintChats", new Object[0]) : xo6.G(i2, "NotificationsUnmutedHintChats", new Object[0]));
        if (z) {
            d51Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            d51Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        w51.g(gq3Var, d51Var, 1500).j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        if (r6 == null) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void f() {
        SQLiteDatabase sQLiteDatabase;
        et7 et7Var = (et7) this.c;
        kyc kycVar = (kyc) this.d;
        ArrayList arrayList = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteDatabase = et7Var.b;
            } catch (Exception e) {
                tk4.g(e, true);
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
                        wx3 wx3Var = new wx3(byteBufferValue);
                        wx3Var.a = longValue;
                        arrayList.add(wx3Var);
                    } catch (Exception e2) {
                        tk4.g(e2, true);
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
            cn.g3(new ux3(kycVar, arrayList, (byte) 0));
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void g() {
        ok4 ok4Var = (ok4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        hm4 hm4Var = !z ? (hm4) ok4Var.h.get(str) : (hm4) ok4Var.n.get(str);
        ok4Var.y.remove(str);
        if (hm4Var != null) {
            ok4Var.n.remove(str);
            ok4Var.e.remove(hm4Var);
            ok4Var.f.remove(hm4Var);
            if (hm4Var.m != 3) {
                hm4Var.m = (byte) 2;
                Utilities.d.b(new dm4(hm4Var, (byte) 1));
                String str2 = hm4Var.l;
                if (str2 == null) {
                    Set set = n90.a;
                } else {
                    n90.a.remove(str2);
                }
                hm4Var.o.a();
                hm4Var.b();
            }
        }
    }

    private final void h() {
        ((nw4) this.c).V0((kw4) this.d, !this.b);
    }

    private final void i() {
        h35 h35Var = (h35) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = h35Var.c;
        if (tLObject instanceof TLRPC.messages_BotResults) {
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            h35Var.h = messages_botresults.next_offset;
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
            h35Var.d = false;
            h35Var.F(false);
            h35Var.f();
        }
    }

    private final void j() {
        uf5 uf5Var = (uf5) this.c;
        l32 l32Var = (l32) this.d;
        boolean z = this.b;
        if (uf5Var.b) {
            return;
        }
        try {
            if (l32Var.b != ((pf5) l32Var.c).l()) {
                uf5Var.c("STORAGE_CANCELED");
                return;
            }
            scf.b = uf5Var;
            LaunchActivity launchActivity = LaunchActivity.O1;
            if (launchActivity == null || launchActivity.isFinishing() || launchActivity.isDestroyed() || launchActivity.s().P()) {
                uf5Var.c("AUTH_UNAVAILABLE");
                return;
            }
            uf5Var.e = launchActivity;
            try {
                if (z) {
                    uf5Var.a();
                } else if (Build.VERSION.SDK_INT >= 30) {
                    uf5Var.d();
                } else {
                    uf5Var.b();
                }
            } catch (Exception e) {
                tk4.g(e, true);
                uf5Var.a();
            }
        } catch (Exception e2) {
            tk4.g(e2, true);
            uf5Var.c("AUTH_UNAVAILABLE");
        }
    }

    private final void k() {
        ym5 ym5Var = (ym5) this.c;
        ym5 ym5Var2 = (ym5) this.d;
        if (this.b) {
            ym5Var.y.removeView(ym5Var2);
        }
        ym5Var2.setVisibility(8);
        ym5Var.D0 = null;
    }

    private final void l() {
        wz5 wz5Var = (wz5) this.c;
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
            int z = imageReceiver.z(i2);
            if (z != 0) {
                if (i == 0) {
                    HashMap hashMap = wz5Var.l;
                    SparseArray sparseArray = wz5Var.m;
                    String str = (String) sparseArray.get(z);
                    if (str != null) {
                        uz5 uz5Var = (uz5) hashMap.get(str);
                        if (uz5Var != null) {
                            ArrayList arrayList = uz5Var.c;
                            int indexOf = arrayList.indexOf(imageReceiver);
                            if (indexOf >= 0) {
                                arrayList.remove(indexOf);
                                uz5Var.d.remove(indexOf);
                            }
                            if (arrayList.isEmpty()) {
                                hashMap.remove(str);
                            }
                        }
                        sparseArray.remove(z);
                    }
                }
                kz5 kz5Var = (kz5) wz5Var.k.get(z);
                if (kz5Var != null) {
                    kz5Var.b(imageReceiver);
                }
            }
            i++;
        }
    }

    private final void m() {
        LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) this.c;
        ef efVar = (ef) this.d;
        languageSelectActivity.getClass();
        efVar.dismiss();
        if (this.b) {
            return;
        }
        cn.h3(new mc6(languageSelectActivity, (byte) 2), 10L);
    }

    private final void n() {
        int i;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        hk0 hk0Var = (hk0) this.d;
        String str = LaunchActivity.J1;
        ((ApplicationLoaderImpl) a.a).getClass();
        kk0 e = kk0.e();
        String str2 = e.a;
        hk0 hk0Var2 = (str2 == null || (i = e.b) == 0) ? null : new hk0(str2, i, e.c);
        if (hk0Var2 != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (kk0.e().j) {
                return;
            }
            if (this.b || hk0Var == null || (yxa.S(hk0Var2.b, hk0Var.b) && hk0Var2.a > hk0Var.a)) {
                ((ApplicationLoaderImpl) a.a).getClass();
                try {
                    new tvc(launchActivity, hk0Var2).show();
                } catch (Exception e2) {
                    tk4.g(e2, true);
                }
            }
        }
    }

    private final void o() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        e eVar = (e) this.d;
        String str = LaunchActivity.J1;
        launchActivity.v0(eVar, this.b, false);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(4:128|129|(3:131|(2:134|132)|135)(1:137)|136)|125|126) */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x02f4, code lost:
    
        if (r11 == null) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x02f6, code lost:
    
        r11.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x02f9, code lost:
    
        r0 = new mv6();
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0303, code lost:
    
        if (r2 >= r1.m()) goto L373;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0305, code lost:
    
        r4 = r1.j(r2);
        r7 = (java.util.ArrayList) r1.n(r2);
        r8 = r7.size();
        r11 = r3;
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0315, code lost:
    
        if (r9 >= r8) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0317, code lost:
    
        r12 = r7.get(r9);
        r9 = r9 + 1;
        r12 = (org.telegram.tgnet.tl.TL_ephemeral.EphemeralMessage) r12;
        r13 = r12.anchor_msg_id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x0321, code lost:
    
        if (r13 == 0) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0323, code lost:
    
        r14 = r10.r0;
        r15 = r12.id;
        r14 = (mv6) r14.a;
        r3 = (android.util.SparseIntArray) r14.f(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0333, code lost:
    
        if (r3 == null) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x033a, code lost:
    
        if (r3.get(r13, -1) != r15) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x033c, code lost:
    
        r3.delete(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0343, code lost:
    
        if (r3.size() != 0) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0345, code lost:
    
        r14.l(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0348, code lost:
    
        r3 = r12.anchor_msg_id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x034a, code lost:
    
        if (r3 == 0) goto L378;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x034c, code lost:
    
        r3 = r10.c0(r4, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0351, code lost:
    
        if (r3 == null) goto L379;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0353, code lost:
    
        if (r11 != 0) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0355, code lost:
    
        r11 = yz6.q(r0, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x035a, code lost:
    
        r11.add(new fi7(r10.currentAccount, r3, true, true));
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0366, code lost:
    
        r2 = r2 + 1;
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x036e, code lost:
    
        if (r0.i() != false) goto L410;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0370, code lost:
    
        cn.g3(new xq7(r10, r0, 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0379, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x02e2, code lost:
    
        if (r11 != null) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x02e8, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x02e9, code lost:
    
        r3 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:322:0x0595, code lost:
    
        if (hh2.r0(r12) != false) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:332:0x05ae, code lost:
    
        if (hh2.r0(r12) != false) goto L277;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:201:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04c0  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:261:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:265:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x04df  */
    /* JADX WARN: Type inference failed for: r11v50 */
    /* JADX WARN: Type inference failed for: r11v51 */
    /* JADX WARN: Type inference failed for: r11v52 */
    /* JADX WARN: Type inference failed for: r11v53, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v54 */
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
        int i3;
        TLRPC.Message message2;
        mv6 mv6Var;
        Integer num;
        mv6 mv6Var2;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement sQLitePreparedStatement2;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        SQLitePreparedStatement sQLitePreparedStatement3;
        SQLitePreparedStatement sQLitePreparedStatement4;
        int i4;
        byte b = this.a;
        long j = 0;
        SQLitePreparedStatement sQLitePreparedStatement5 = null;
        boolean z = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                pq7 pq7Var = (pq7) obj2;
                TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) obj;
                ConcurrentHashMap concurrentHashMap = pq7Var.V;
                ConcurrentHashMap concurrentHashMap2 = pq7Var.U;
                Integer num2 = 0;
                boolean z2 = this.b;
                if (!z2) {
                    pq7Var.o(tL_messages_dialogs.dialogs);
                }
                mv6 mv6Var3 = new mv6();
                mv6 mv6Var4 = new mv6();
                mv6 mv6Var5 = new mv6(tL_messages_dialogs.users.size());
                mv6 mv6Var6 = new mv6(tL_messages_dialogs.chats.size());
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                for (int i5 = 0; i5 < tL_messages_dialogs.users.size(); i5++) {
                    TLRPC.User user = tL_messages_dialogs.users.get(i5);
                    mv6Var5.k(user.id, user);
                }
                for (int i6 = 0; i6 < tL_messages_dialogs.chats.size(); i6++) {
                    TLRPC.Chat chat = tL_messages_dialogs.chats.get(i6);
                    mv6Var6.k(chat.id, chat);
                }
                ArrayList arrayList2 = new ArrayList();
                int i7 = 0;
                mv6 mv6Var7 = mv6Var5;
                mv6 mv6Var8 = mv6Var6;
                while (i7 < tL_messages_dialogs.messages.size()) {
                    TLRPC.Message message3 = tL_messages_dialogs.messages.get(i7);
                    long j2 = pq7Var.x2;
                    if ((j2 == 0 || j2 != message3.dialog_id) && (peer = message3.peer_id) != null) {
                        i3 = i7;
                        message2 = message3;
                        long j3 = peer.channel_id;
                        if (j3 != 0) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) mv6Var8.f(j3);
                            if (chat2 != null) {
                                break;
                            }
                        } else {
                            long j4 = peer.chat_id;
                            if (j4 != 0) {
                                TLRPC.Chat chat3 = (TLRPC.Chat) mv6Var8.f(j4);
                                if (chat3 != null) {
                                    if (chat3.migrated_to == null) {
                                        break;
                                    }
                                    mv6Var = mv6Var7;
                                    num = num2;
                                    mv6Var2 = mv6Var8;
                                }
                            }
                        }
                        i7 = i3 + 1;
                        mv6Var8 = mv6Var2;
                        num2 = num;
                        mv6Var7 = mv6Var;
                    } else {
                        i3 = i7;
                        message2 = message3;
                    }
                    mv6Var = mv6Var7;
                    mv6 mv6Var9 = mv6Var8;
                    fi7 fi7Var = new fi7(pq7Var.currentAccount, message2, mv6Var, mv6Var9, false, false);
                    mv6Var2 = mv6Var9;
                    arrayList2.add(fi7Var);
                    long E0 = fi7.E0(fi7Var.k);
                    ArrayList arrayList3 = (ArrayList) mv6Var4.f(E0);
                    if (arrayList3 == null) {
                        num = num2;
                        arrayList3 = new ArrayList(1);
                    } else {
                        num = num2;
                    }
                    arrayList3.add(fi7Var);
                    mv6Var4.k(E0, arrayList3);
                    i7 = i3 + 1;
                    mv6Var8 = mv6Var2;
                    num2 = num;
                    mv6Var7 = mv6Var;
                }
                Integer num3 = num2;
                mv6 mv6Var10 = mv6Var8;
                pq7Var.getFileLoader().m(arrayList2);
                for (0; i < tL_messages_dialogs.dialogs.size(); i + 1) {
                    TLRPC.Dialog dialog = tL_messages_dialogs.dialogs.get(i);
                    km3.w(dialog);
                    long j5 = pq7Var.x2;
                    if (j5 == 0 || j5 != dialog.id) {
                        if (km3.x(dialog)) {
                            TLRPC.Chat chat4 = (TLRPC.Chat) mv6Var10.f(-dialog.id);
                            i = (chat4 != null && hh2.r0(chat4)) ? i + 1 : 0;
                        } else if (km3.y(dialog.id)) {
                            TLRPC.Chat chat5 = (TLRPC.Chat) mv6Var10.f(-dialog.id);
                            if (chat5 != null) {
                                if (chat5.migrated_to == null) {
                                    if (hh2.r0(chat5)) {
                                    }
                                }
                            }
                        }
                    }
                    if (dialog.last_message_date == 0 && (arrayList = (ArrayList) mv6Var4.f(dialog.id)) != null) {
                        int i8 = Integer.MIN_VALUE;
                        for (int i9 = 0; i9 < arrayList.size(); i9++) {
                            fi7 fi7Var2 = (fi7) arrayList.get(i9);
                            if (fi7Var2 != null && (message = fi7Var2.k) != null && (i2 = message.date) > i8) {
                                i8 = i2;
                            }
                        }
                        if (i8 > Integer.MIN_VALUE) {
                            dialog.last_message_date = i8;
                        }
                    }
                    mv6Var3.k(dialog.id, dialog);
                    longSparseIntArray.put(dialog.id, dialog.unread_count);
                    Integer num4 = (Integer) concurrentHashMap2.get(Long.valueOf(dialog.id));
                    if (num4 == null) {
                        num4 = num3;
                    }
                    int i10 = dialog.read_inbox_max_id;
                    int i11 = dialog.top_message;
                    if (i10 > i11) {
                        dialog.read_inbox_max_id = i11;
                    }
                    int intValue = num4.intValue();
                    int i12 = dialog.top_message;
                    if (intValue > i12) {
                        num4 = Integer.valueOf(i12);
                    }
                    concurrentHashMap2.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(num4.intValue(), dialog.read_inbox_max_id)));
                    Integer num5 = (Integer) concurrentHashMap.get(Long.valueOf(dialog.id));
                    if (num5 == null) {
                        num5 = num3;
                    }
                    concurrentHashMap.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(num5.intValue(), dialog.read_outbox_max_id)));
                }
                cn.g3(new zoa((byte) 11, (Object) pq7Var, (Object) tL_messages_dialogs, (Object) mv6Var3, (Object) mv6Var4, (Object) longSparseIntArray, z2));
                return;
            case 1:
                et7 et7Var = (et7) obj2;
                HashMap hashMap = (HashMap) obj;
                try {
                    if (g41.a) {
                        tk4.b(et7Var.currentAccount + " save contacts to db " + hashMap.size());
                    }
                    et7Var.b.executeFast("DELETE FROM user_contacts_v7 WHERE 1").stepThis().dispose();
                    et7Var.b.executeFast("DELETE FROM user_phones_v7 WHERE 1").stepThis().dispose();
                    et7Var.b.beginTransaction();
                    SQLitePreparedStatement executeFast = et7Var.b.executeFast("REPLACE INTO user_contacts_v7 VALUES(?, ?, ?, ?, ?)");
                    try {
                        sQLitePreparedStatement = et7Var.b.executeFast("REPLACE INTO user_phones_v7 VALUES(?, ?, ?, ?)");
                        try {
                            Iterator it = hashMap.entrySet().iterator();
                            while (it.hasNext()) {
                                g03 g03Var = (g03) ((Map.Entry) it.next()).getValue();
                                ArrayList arrayList4 = g03Var.e;
                                ArrayList arrayList5 = g03Var.g;
                                if (!arrayList4.isEmpty() && !arrayList5.isEmpty()) {
                                    executeFast.requery();
                                    executeFast.bindString(1, g03Var.b);
                                    executeFast.bindInteger(2, g03Var.a);
                                    executeFast.bindString(3, g03Var.i);
                                    executeFast.bindString(4, g03Var.j);
                                    executeFast.bindInteger(5, g03Var.l);
                                    executeFast.step();
                                    for (int i13 = 0; i13 < arrayList4.size(); i13++) {
                                        sQLitePreparedStatement.requery();
                                        sQLitePreparedStatement.bindString(1, g03Var.b);
                                        sQLitePreparedStatement.bindString(2, (String) arrayList4.get(i13));
                                        sQLitePreparedStatement.bindString(3, (String) arrayList5.get(i13));
                                        sQLitePreparedStatement.bindInteger(4, ((Integer) g03Var.h.get(i13)).intValue());
                                        sQLitePreparedStatement.step();
                                    }
                                }
                            }
                            executeFast.dispose();
                        } catch (Exception e) {
                            e = e;
                            sQLitePreparedStatement2 = executeFast;
                            try {
                                et7Var.p(e, true);
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                sQLiteDatabase2 = et7Var.b;
                                if (sQLiteDatabase2 == null) {
                                    return;
                                }
                                sQLiteDatabase2.commitTransaction();
                                return;
                            } catch (Throwable th) {
                                th = th;
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                sQLiteDatabase = et7Var.b;
                                if (sQLiteDatabase != null) {
                                    sQLiteDatabase.commitTransaction();
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            sQLitePreparedStatement2 = executeFast;
                            if (sQLitePreparedStatement2 != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            sQLiteDatabase = et7Var.b;
                            if (sQLiteDatabase != null) {
                            }
                            throw th;
                        }
                        try {
                            sQLitePreparedStatement.dispose();
                            et7Var.b.commitTransaction();
                            if (z) {
                                et7Var.b.executeFast("DROP TABLE IF EXISTS user_contacts_v6;").stepThis().dispose();
                                et7Var.b.executeFast("DROP TABLE IF EXISTS user_phones_v6;").stepThis().dispose();
                                et7Var.a.b(new fs7(et7Var, false, false ? 1 : 0));
                            }
                            sQLiteDatabase2 = et7Var.b;
                            if (sQLiteDatabase2 == null) {
                                return;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            sQLitePreparedStatement2 = null;
                            et7Var.p(e, true);
                            if (sQLitePreparedStatement2 != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            sQLiteDatabase2 = et7Var.b;
                            if (sQLiteDatabase2 == null) {
                            }
                            sQLiteDatabase2.commitTransaction();
                            return;
                        } catch (Throwable th3) {
                            th = th3;
                            sQLitePreparedStatement2 = null;
                            if (sQLitePreparedStatement2 != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            sQLiteDatabase = et7Var.b;
                            if (sQLiteDatabase != null) {
                            }
                            throw th;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        sQLitePreparedStatement2 = executeFast;
                        sQLitePreparedStatement = null;
                    } catch (Throwable th4) {
                        th = th4;
                        sQLitePreparedStatement2 = executeFast;
                        sQLitePreparedStatement = null;
                    }
                } catch (Exception e4) {
                    e = e4;
                    sQLitePreparedStatement = null;
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement = null;
                }
                sQLiteDatabase2.commitTransaction();
                return;
            case 2:
                et7 et7Var2 = (et7) obj2;
                mv6 mv6Var11 = (mv6) obj;
                mv6 mv6Var12 = new mv6();
                if (z) {
                    try {
                        et7Var2.b.beginTransaction();
                    } catch (Exception e5) {
                        e = e5;
                        sQLitePreparedStatement3 = null;
                        sQLitePreparedStatement4 = null;
                        et7Var2.p(e, true);
                        break;
                    } catch (Throwable th6) {
                        th = th6;
                        if (sQLitePreparedStatement5 != null) {
                        }
                        throw th;
                    }
                }
                sQLitePreparedStatement4 = et7Var2.b.executeFast("DELETE FROM ephemeral_messages WHERE dialog_id = ? AND id = ?;");
                int i14 = 0;
                while (i14 < mv6Var11.m()) {
                    try {
                        try {
                            long j6 = mv6Var11.j(i14);
                            ArrayList arrayList6 = (ArrayList) mv6Var11.n(i14);
                            if (arrayList6 != null) {
                                mv6Var12.k(j6, et7Var2.Y(arrayList6, j6));
                                for (int i15 = 0; i15 < arrayList6.size(); i15++) {
                                    sQLitePreparedStatement4.requery();
                                    sQLitePreparedStatement4.bindLong(1, j6);
                                    sQLitePreparedStatement4.bindInteger(2, ((Integer) arrayList6.get(i15)).intValue());
                                    sQLitePreparedStatement4.step();
                                }
                            }
                            i14++;
                            sQLitePreparedStatement5 = null;
                        } catch (Exception e6) {
                            e = e6;
                            sQLitePreparedStatement3 = null;
                            et7Var2.p(e, true);
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        sQLitePreparedStatement5 = sQLitePreparedStatement4;
                        if (sQLitePreparedStatement5 != null) {
                            sQLitePreparedStatement5.dispose();
                        }
                        throw th;
                    }
                }
                int i16 = 0;
                while (i16 < mv6Var11.m()) {
                    long j7 = mv6Var11.j(i16);
                    ArrayList arrayList7 = (ArrayList) mv6Var11.n(i16);
                    x57 mediaDataController = et7Var2.getMediaDataController();
                    dt7 a = dt7.a(j7, j);
                    mediaDataController.getClass();
                    long j8 = j;
                    sQLitePreparedStatement3 = null;
                    try {
                        cn.g3(new yt6((Object) mediaDataController, (Object) sQLitePreparedStatement3, (Object) a, (byte) 11));
                        String join = TextUtils.join(",", arrayList7);
                        SQLiteDatabase sQLiteDatabase3 = et7Var2.b;
                        Locale locale = Locale.US;
                        sQLiteDatabase3.executeFast("DELETE FROM bot_keyboard WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        et7Var2.b.executeFast("DELETE FROM bot_keyboard_topics WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        i16++;
                        j = j8;
                    } catch (Exception e7) {
                        e = e7;
                        et7Var2.p(e, true);
                    }
                }
                sQLitePreparedStatement3 = null;
                if (z) {
                    et7Var2.b.commitTransaction();
                    break;
                }
                break;
            case 3:
                ib ibVar = (ib) obj2;
                String str = (String) obj;
                za zaVar = ibVar.x;
                ArrayList arrayList8 = ibVar.y;
                arrayList8.clear();
                hea.a().getClass();
                ArrayList arrayList9 = new ArrayList();
                try {
                    JSONArray jSONArray = new JSONArray(str).getJSONArray(1);
                    for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                        arrayList9.add(jSONArray.getString(i17));
                    }
                } catch (Exception e8) {
                    tk4.g(e8, false);
                    try {
                        JSONArray jSONArray2 = new JSONObject(str).getJSONObject("gossip").getJSONArray("results");
                        for (int i18 = 0; i18 < jSONArray2.length(); i18++) {
                            arrayList9.add(jSONArray2.getJSONObject(i18).getString("key"));
                        }
                    } catch (Exception e9) {
                        tk4.g(e9, false);
                        try {
                            JSONArray jSONArray3 = new JSONArray(str);
                            for (int i19 = 0; i19 < jSONArray3.length(); i19++) {
                                String string = jSONArray3.getJSONObject(i19).getString("phrase");
                                if (!TextUtils.isEmpty(string)) {
                                    arrayList9.add(string);
                                }
                            }
                        } catch (Exception e10) {
                            tk4.g(e10, false);
                        }
                    }
                }
                arrayList8.addAll(arrayList9);
                zaVar.j3.O(true);
                if (z != (!arrayList8.isEmpty())) {
                    zaVar.i3.g1(0, 0);
                    return;
                }
                return;
            case 4:
                ef efVar = (ef) obj2;
                View view = (View) obj;
                if (view instanceof i7c) {
                    i7c i7cVar = (i7c) view;
                    if (i7cVar.a) {
                        i7cVar.a = false;
                        i7cVar.invalidate();
                    }
                }
                if (z) {
                    efVar.dismiss();
                    return;
                }
                return;
            case 5:
                int i20 = AnimatedPhoneNumberEditText.f2;
                ((AnimatedPhoneNumberEditText) obj2).C((String) obj, z);
                return;
            case 6:
                a();
                return;
            case 7:
                ((CameraController) obj2).lambda$initCamera$4(z, (Runnable) obj);
                return;
            case 8:
                ((yx1) obj2).mb(z ? 1 : 0, (ArrayList) obj, false, false);
                return;
            case 9:
                ((yx1) obj2).nd((fi7) obj, z);
                return;
            case 10:
                TLObject tLObject = (TLObject) obj;
                yx1 yx1Var = ((ix1) obj2).a;
                yx1Var.Jc.b();
                if (!(tLObject instanceof TLRPC.TL_messages_stickerSet)) {
                    d61.b0(yx1Var).Q(R.raw.error, 36, xo6.M0(z ? 2131754428 : 2131754378, null)).k(true);
                    return;
                }
                i4 = ((e) yx1Var).currentAccount;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
                x57.e0(i4).N1(tL_messages_stickerSet, false);
                if (yx1Var.getParentActivity() == null || yx1Var.getParentActivity() == null) {
                    return;
                }
                TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                tL_inputStickerSetID.access_hash = stickerSet.access_hash;
                tL_inputStickerSetID.id = stickerSet.id;
                if (!z) {
                    iob iobVar = new iob(yx1Var.getParentActivity(), yx1Var, tL_inputStickerSetID, null, yx1Var.e0, yx1Var.Ma);
                    boolean c8 = yx1Var.c8();
                    iobVar.j0 = c8;
                    iobVar.h = c8;
                    yx1Var.showDialog(iobVar);
                    return;
                }
                ArrayList arrayList10 = new ArrayList(1);
                arrayList10.add(tL_inputStickerSetID);
                o54 o54Var = new o54(yx1Var, yx1Var.getParentActivity(), yx1Var.Ma, arrayList10);
                boolean c82 = yx1Var.c8();
                o54Var.j0 = c82;
                o54Var.h = c82;
                yx1Var.showDialog(o54Var);
                return;
            case 11:
                b();
                return;
            case 12:
                ((a52) obj2).d0((EditTextBoldCursor) obj, z, 10);
                return;
            case 13:
                ((dyc) obj2).a((Bitmap) obj, Boolean.valueOf(z));
                return;
            case 14:
                c();
                return;
            case 15:
                d();
                return;
            case 16:
                ((cs2) obj2).U0((kyc) obj, z, false);
                return;
            case 17:
                e();
                return;
            case 18:
                f();
                return;
            case 19:
                g();
                return;
            case 20:
                ((dn4) obj2).j0((kw4) obj, !z);
                return;
            case 21:
                h();
                return;
            case 22:
                i();
                return;
            case 23:
                j();
                return;
            case 24:
                k();
                return;
            case 25:
                l();
                return;
            case 26:
                m();
                return;
            case 27:
                n();
                return;
            case 28:
                o();
                return;
            default:
                f07 f07Var = (f07) obj2;
                f07Var.getMessagesController().R1().r0(f07Var.e, (ArrayList) obj, this.b, null);
                return;
        }
    }

    public /* synthetic */ xn7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ xn7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public /* synthetic */ xn7(boolean z, b73 b73Var, Context context) {
        this.a = (byte) 11;
        this.b = z;
        this.c = b73Var;
        this.d = context;
    }
}
