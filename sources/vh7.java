// default package

import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import j$.util.concurrent.ConcurrentHashMap;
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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vh7(zv1 zv1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = zv1Var;
        this.d = arrayList;
        this.b = i;
    }

    private final void a() {
        de deVar = (de) this.c;
        View view = (View) this.d;
        if (view instanceof mzb) {
            mzb mzbVar = (mzb) view;
            if (mzbVar.a) {
                mzbVar.a = false;
                mzbVar.invalidate();
            }
        }
        if (this.b) {
            deVar.dismiss();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b2, code lost:
    
        if (r1 == null) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        x51 x51Var = (x51) this.c;
        en7 en7Var = (en7) this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = en7Var.b.queryFinalized("SELECT data FROM business_links ORDER BY order_value ASC", new Object[0]);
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
                    en7Var.m0(arrayList4, arrayList2, false);
                }
                if (!arrayList5.isEmpty()) {
                    en7Var.R(TextUtils.join(",", arrayList5), arrayList3);
                }
            } catch (Exception e) {
                zf4.g(e, true);
            }
            sQLiteCursor.dispose();
            bm.g3(new oi7((Object) x51Var, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, this.b, (byte) 4));
        } finally {
        }
    }

    private final void c() {
        ((CameraController) this.c).lambda$initCamera$4(this.b, (Runnable) this.d);
    }

    private final void d() {
        ((zv1) this.c).eb(this.b ? 1 : 0, (ArrayList) this.d, false, false);
    }

    private final void e() {
        ((zv1) this.c).ed((fc7) this.d, this.b);
    }

    private final void f() {
        int i;
        jv1 jv1Var = (jv1) this.c;
        TLObject tLObject = (TLObject) this.d;
        zv1 zv1Var = jv1Var.a;
        zv1Var.Ec.b();
        boolean z = tLObject instanceof TLRPC.TL_messages_stickerSet;
        boolean z2 = this.b;
        if (!z) {
            j41.b0(zv1Var).Q(R.raw.error, 36, wi6.M0(z2 ? 2131754428 : 2131754378, null)).k(true);
            return;
        }
        i = ((e) zv1Var).currentAccount;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
        uz6.e0(i).N1(tL_messages_stickerSet, false);
        if (zv1Var.getParentActivity() == null || zv1Var.getParentActivity() == null) {
            return;
        }
        TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
        TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
        tL_inputStickerSetID.access_hash = stickerSet.access_hash;
        tL_inputStickerSetID.id = stickerSet.id;
        if (!z2) {
            ngb ngbVar = new ngb(zv1Var.getParentActivity(), zv1Var, tL_inputStickerSetID, null, zv1Var.b0, zv1Var.Ia);
            boolean V7 = zv1Var.V7();
            ngbVar.g0 = V7;
            ngbVar.h = V7;
            zv1Var.showDialog(ngbVar);
            return;
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(tL_inputStickerSetID);
        l14 l14Var = new l14(zv1Var, zv1Var.getParentActivity(), zv1Var.Ia, arrayList);
        boolean V72 = zv1Var.V7();
        l14Var.g0 = V72;
        l14Var.h = V72;
        zv1Var.showDialog(l14Var);
    }

    private final void g() {
        ((u22) this.c).d0((EditTextBoldCursor) this.d, this.b, 10);
    }

    private final void h() {
        ((vpc) this.c).a((Bitmap) this.d, Boolean.valueOf(this.b));
    }

    private final void i() {
        qb2 qb2Var = (qb2) this.c;
        TLRPC.TL_username tL_username = (TLRPC.TL_username) this.d;
        sb2 sb2Var = qb2Var.a;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, sb2Var.o2, sb2Var.getContext());
        String M0 = wi6.M0(2131743149, null);
        de deVar = alertDialog$Builder.a;
        deVar.S = M0;
        deVar.U = wi6.M0(2131743150, null);
        alertDialog$Builder.j(wi6.M0(2131747424, null), new vh((Object) qb2Var, (Object) tL_username, this.b, (byte) 6));
        alertDialog$Builder.o();
    }

    private final void j() {
        kc2 kc2Var = (kc2) this.c;
        TLRPC.Chat chat = (TLRPC.Chat) this.d;
        oc2 oc2Var = kc2Var.y.d;
        oc2Var.P = false;
        if (this.b || !chat.join_request) {
            return;
        }
        chat.join_request = false;
        oc2Var.Q = true;
        oc2Var.getMessagesController().t5(chat.id, 0L, false, false, false, new ic2(kc2Var, (byte) 1), new jc2(kc2Var, chat, (byte) 2));
    }

    private final void k() {
        ((tp2) this.c).U0((cqc) this.d, this.b, false);
    }

    private final void l() {
        boolean z;
        em3 em3Var = (em3) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        om3 om3Var = em3Var.b;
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
                om3Var.getNotificationsController().T(dialog.id, z ? 3 : 4, 0L);
                i2++;
            }
            i++;
        }
        i31 i31Var = new i31(om3Var.getParentActivity(), null);
        i31Var.b.setText(z ? wi6.G(i2, "NotificationsMutedHintChats", new Object[0]) : wi6.G(i2, "NotificationsUnmutedHintChats", new Object[0]));
        if (z) {
            i31Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            i31Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        b41.g(om3Var, i31Var, 1500).j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        if (r6 == null) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void m() {
        SQLiteDatabase sQLiteDatabase;
        en7 en7Var = (en7) this.c;
        cqc cqcVar = (cqc) this.d;
        ArrayList arrayList = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteDatabase = en7Var.b;
            } catch (Exception e) {
                zf4.g(e, true);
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
                        cu3 cu3Var = new cu3(byteBufferValue);
                        cu3Var.a = longValue;
                        arrayList.add(cu3Var);
                    } catch (Exception e2) {
                        zf4.g(e2, true);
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
            bm.g3(new au3(cqcVar, arrayList, (byte) 0));
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void n() {
        uf4 uf4Var = (uf4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        lh4 lh4Var = !z ? (lh4) uf4Var.h.get(str) : (lh4) uf4Var.n.get(str);
        uf4Var.y.remove(str);
        if (lh4Var != null) {
            uf4Var.n.remove(str);
            uf4Var.e.remove(lh4Var);
            uf4Var.f.remove(lh4Var);
            if (lh4Var.m != 3) {
                lh4Var.m = (byte) 2;
                Utilities.d.b(new hh4(lh4Var, (byte) 1));
                String str2 = lh4Var.l;
                if (str2 == null) {
                    Set set = c80.a;
                } else {
                    c80.a.remove(str2);
                }
                lh4Var.o.a();
                lh4Var.b();
            }
        }
    }

    private final void o() {
        ((hi4) this.c).c0((jr4) this.d, !this.b);
    }

    private final void p() {
        ((mr4) this.c).V0((jr4) this.d, !this.b);
    }

    private final void q() {
        gy4 gy4Var = (gy4) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = gy4Var.c;
        if (tLObject instanceof TLRPC.messages_BotResults) {
            TLRPC.messages_BotResults messages_botresults = (TLRPC.messages_BotResults) tLObject;
            gy4Var.h = messages_botresults.next_offset;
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
            gy4Var.d = false;
            gy4Var.F(false);
            gy4Var.f();
        }
    }

    private final void r() {
        da5 da5Var = (da5) this.c;
        f12 f12Var = (f12) this.d;
        boolean z = this.b;
        if (da5Var.b) {
            return;
        }
        try {
            if (f12Var.b != ((y95) f12Var.c).l()) {
                da5Var.c("STORAGE_CANCELED");
                return;
            }
            s2f.b = da5Var;
            LaunchActivity launchActivity = LaunchActivity.L1;
            if (launchActivity == null || launchActivity.isFinishing() || launchActivity.isDestroyed() || launchActivity.u().P()) {
                da5Var.c("AUTH_UNAVAILABLE");
                return;
            }
            da5Var.e = launchActivity;
            try {
                if (z) {
                    da5Var.a();
                } else if (Build.VERSION.SDK_INT >= 30) {
                    da5Var.d();
                } else {
                    da5Var.b();
                }
            } catch (Exception e) {
                zf4.g(e, true);
                da5Var.a();
            }
        } catch (Exception e2) {
            zf4.g(e2, true);
            da5Var.c("AUTH_UNAVAILABLE");
        }
    }

    private final void s() {
        jh5 jh5Var = (jh5) this.c;
        jh5 jh5Var2 = (jh5) this.d;
        if (this.b) {
            jh5Var.y.removeView(jh5Var2);
        }
        jh5Var2.setVisibility(8);
        jh5Var.A0 = null;
    }

    private final void t() {
        fu5 fu5Var = (fu5) this.c;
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
                    HashMap hashMap = fu5Var.l;
                    SparseArray sparseArray = fu5Var.m;
                    String str = (String) sparseArray.get(z);
                    if (str != null) {
                        du5 du5Var = (du5) hashMap.get(str);
                        if (du5Var != null) {
                            ArrayList arrayList = du5Var.c;
                            int indexOf = arrayList.indexOf(imageReceiver);
                            if (indexOf >= 0) {
                                arrayList.remove(indexOf);
                                du5Var.d.remove(indexOf);
                            }
                            if (arrayList.isEmpty()) {
                                hashMap.remove(str);
                            }
                        }
                        sparseArray.remove(z);
                    }
                }
                tt5 tt5Var = (tt5) fu5Var.k.get(z);
                if (tt5Var != null) {
                    tt5Var.b(imageReceiver);
                }
            }
            i++;
        }
    }

    private final void u() {
        LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) this.c;
        de deVar = (de) this.d;
        languageSelectActivity.getClass();
        deVar.dismiss();
        if (this.b) {
            return;
        }
        bm.h3(new l66(languageSelectActivity, (byte) 2), 10L);
    }

    private final void v() {
        int i;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        vi0 vi0Var = (vi0) this.d;
        String str = LaunchActivity.G1;
        ((ApplicationLoaderImpl) a.a).getClass();
        yi0 e = yi0.e();
        String str2 = e.a;
        vi0 vi0Var2 = (str2 == null || (i = e.b) == 0) ? null : new vi0(str2, i, e.c);
        if (vi0Var2 != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (yi0.e().j) {
                return;
            }
            if (this.b || vi0Var == null || (hqa.S(vi0Var2.b, vi0Var.b) && vi0Var2.a > vi0Var.a)) {
                ((ApplicationLoaderImpl) a.a).getClass();
                try {
                    new lnc(launchActivity, vi0Var2).show();
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
            }
        }
    }

    private final void w() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        e eVar = (e) this.d;
        String str = LaunchActivity.G1;
        launchActivity.v0(eVar, this.b, false);
    }

    private final void x() {
        bu6 bu6Var = (bu6) this.c;
        bu6Var.getMessagesController().Q1().r0(bu6Var.e, (ArrayList) this.d, this.b, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:146:0x029b, code lost:
    
        if (r11 != null) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x029d, code lost:
    
        r11.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x02a0, code lost:
    
        r0 = new kp6();
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x02aa, code lost:
    
        if (r2 >= r1.m()) goto L378;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x02ac, code lost:
    
        r5 = r1.j(r2);
        r3 = (java.util.ArrayList) r1.n(r2);
        r8 = r3.size();
        r11 = r4;
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x02bc, code lost:
    
        if (r9 >= r8) goto L380;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x02be, code lost:
    
        r12 = r3.get(r9);
        r9 = r9 + 1;
        r12 = (org.telegram.tgnet.tl.TL_ephemeral.EphemeralMessage) r12;
        r13 = r12.anchor_msg_id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x02c8, code lost:
    
        if (r13 == 0) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x02ca, code lost:
    
        r14 = r10.o0;
        r15 = r12.id;
        r14 = (kp6) r14.a;
        r4 = (android.util.SparseIntArray) r14.f(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x02da, code lost:
    
        if (r4 == null) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x02e1, code lost:
    
        if (r4.get(r13, -1) != r15) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x02e3, code lost:
    
        r4.delete(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x02ea, code lost:
    
        if (r4.size() != 0) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x02ec, code lost:
    
        r14.l(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x02ef, code lost:
    
        r4 = r12.anchor_msg_id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x02f1, code lost:
    
        if (r4 == 0) goto L383;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02f3, code lost:
    
        r4 = r10.c0(r5, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x02f8, code lost:
    
        if (r4 == null) goto L384;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x02fa, code lost:
    
        if (r11 != null) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x02fc, code lost:
    
        r11 = ho4.s(r0, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0301, code lost:
    
        r11.add(new fc7(r10.currentAccount, r4, true, true));
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x030d, code lost:
    
        r2 = r2 + 1;
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0315, code lost:
    
        if (r0.i() != false) goto L411;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x0317, code lost:
    
        bm.g3(new xk7(r10, r0, 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0320, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x028a, code lost:
    
        if (r11 != null) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:306:0x0524, code lost:
    
        if (r13 != r10.dialog_id) goto L264;
     */
    /* JADX WARN: Code restructure failed: missing block: B:320:0x0541, code lost:
    
        if (bf2.r0(r7) != false) goto L281;
     */
    /* JADX WARN: Code restructure failed: missing block: B:330:0x055a, code lost:
    
        if (bf2.r0(r7) != false) goto L281;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x027c: MOVE (r5 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]) (LINE:637), block:B:208:0x027c */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:260:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0486  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        ArrayList arrayList;
        TLRPC.Message message;
        int i2;
        boolean z;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i3;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement sQLitePreparedStatement2;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        SQLitePreparedStatement sQLitePreparedStatement3;
        SQLitePreparedStatement sQLitePreparedStatement4;
        ArrayList arrayList4;
        SQLitePreparedStatement sQLitePreparedStatement5;
        SQLiteCursor queryFinalized;
        TLRPC.Message message2;
        NativeByteBuffer byteBufferValue;
        byte b = this.a;
        long j = 0;
        boolean z2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                pk7 pk7Var = (pk7) obj2;
                TLRPC.TL_messages_dialogs tL_messages_dialogs = (TLRPC.TL_messages_dialogs) obj;
                ConcurrentHashMap concurrentHashMap = pk7Var.S;
                ConcurrentHashMap concurrentHashMap2 = pk7Var.R;
                boolean z3 = this.b;
                if (!z3) {
                    pk7Var.o(tL_messages_dialogs.dialogs);
                }
                kp6 kp6Var = new kp6();
                kp6 kp6Var2 = new kp6();
                kp6 kp6Var3 = new kp6(tL_messages_dialogs.users.size());
                kp6 kp6Var4 = new kp6(tL_messages_dialogs.chats.size());
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                for (int i4 = 0; i4 < tL_messages_dialogs.users.size(); i4++) {
                    TLRPC.User user = tL_messages_dialogs.users.get(i4);
                    kp6Var3.k(user.id, user);
                }
                for (int i5 = 0; i5 < tL_messages_dialogs.chats.size(); i5++) {
                    TLRPC.Chat chat = tL_messages_dialogs.chats.get(i5);
                    kp6Var4.k(chat.id, chat);
                }
                ArrayList arrayList5 = new ArrayList();
                int i6 = 0;
                while (i6 < tL_messages_dialogs.messages.size()) {
                    TLRPC.Message message3 = tL_messages_dialogs.messages.get(i6);
                    long j2 = pk7Var.u2;
                    if (j2 != 0) {
                        z = z3;
                        arrayList2 = arrayList5;
                        break;
                    } else {
                        z = z3;
                        arrayList2 = arrayList5;
                    }
                    TLRPC.Peer peer = message3.peer_id;
                    if (peer != null) {
                        long j3 = peer.channel_id;
                        if (j3 != 0) {
                            TLRPC.Chat chat2 = (TLRPC.Chat) kp6Var4.f(j3);
                            if (chat2 != null) {
                                break;
                            }
                        } else {
                            long j4 = peer.chat_id;
                            if (j4 != 0) {
                                TLRPC.Chat chat3 = (TLRPC.Chat) kp6Var4.f(j4);
                                if (chat3 != null) {
                                    if (chat3.migrated_to == null) {
                                        break;
                                    }
                                    arrayList3 = arrayList2;
                                    i3 = i6;
                                }
                            }
                        }
                        i6 = i3 + 1;
                        arrayList5 = arrayList3;
                        z3 = z;
                    }
                    i3 = i6;
                    arrayList3 = arrayList2;
                    fc7 fc7Var = new fc7(pk7Var.currentAccount, message3, kp6Var3, kp6Var4, false, false);
                    arrayList3.add(fc7Var);
                    long E0 = fc7.E0(fc7Var.k);
                    ArrayList arrayList6 = (ArrayList) kp6Var2.f(E0);
                    if (arrayList6 == null) {
                        arrayList6 = new ArrayList(1);
                    }
                    arrayList6.add(fc7Var);
                    kp6Var2.k(E0, arrayList6);
                    i6 = i3 + 1;
                    arrayList5 = arrayList3;
                    z3 = z;
                }
                boolean z4 = z3;
                pk7Var.getFileLoader().m(arrayList5);
                for (0; i < tL_messages_dialogs.dialogs.size(); i + 1) {
                    TLRPC.Dialog dialog = tL_messages_dialogs.dialogs.get(i);
                    qi3.w(dialog);
                    long j5 = pk7Var.u2;
                    if (j5 == 0 || j5 != dialog.id) {
                        if (qi3.x(dialog)) {
                            TLRPC.Chat chat4 = (TLRPC.Chat) kp6Var4.f(-dialog.id);
                            i = (chat4 != null && bf2.r0(chat4)) ? i + 1 : 0;
                        } else if (qi3.y(dialog.id)) {
                            TLRPC.Chat chat5 = (TLRPC.Chat) kp6Var4.f(-dialog.id);
                            if (chat5 != null) {
                                if (chat5.migrated_to == null) {
                                    if (bf2.r0(chat5)) {
                                    }
                                }
                            }
                        }
                    }
                    if (dialog.last_message_date == 0 && (arrayList = (ArrayList) kp6Var2.f(dialog.id)) != null) {
                        int i7 = Integer.MIN_VALUE;
                        for (int i8 = 0; i8 < arrayList.size(); i8++) {
                            fc7 fc7Var2 = (fc7) arrayList.get(i8);
                            if (fc7Var2 != null && (message = fc7Var2.k) != null && (i2 = message.date) > i7) {
                                i7 = i2;
                            }
                        }
                        if (i7 > Integer.MIN_VALUE) {
                            dialog.last_message_date = i7;
                        }
                    }
                    kp6Var.k(dialog.id, dialog);
                    longSparseIntArray.put(dialog.id, dialog.unread_count);
                    Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(dialog.id));
                    if (num == null) {
                        num = 0;
                    }
                    int i9 = dialog.read_inbox_max_id;
                    int i10 = dialog.top_message;
                    if (i9 > i10) {
                        dialog.read_inbox_max_id = i10;
                    }
                    int intValue = num.intValue();
                    int i11 = dialog.top_message;
                    if (intValue > i11) {
                        num = Integer.valueOf(i11);
                    }
                    concurrentHashMap2.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(num.intValue(), dialog.read_inbox_max_id)));
                    Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(dialog.id));
                    if (num2 == null) {
                        num2 = 0;
                    }
                    concurrentHashMap.put(Long.valueOf(dialog.id), Integer.valueOf(Math.max(num2.intValue(), dialog.read_outbox_max_id)));
                }
                bm.g3(new kha((Object) pk7Var, (Object) tL_messages_dialogs, (Object) kp6Var, (Object) kp6Var2, z4, (Object) longSparseIntArray, (byte) 11));
                return;
            case 1:
                en7 en7Var = (en7) obj2;
                HashMap hashMap = (HashMap) obj;
                try {
                    if (l21.a) {
                        zf4.b(en7Var.currentAccount + " save contacts to db " + hashMap.size());
                    }
                    en7Var.b.executeFast("DELETE FROM user_contacts_v7 WHERE 1").stepThis().dispose();
                    en7Var.b.executeFast("DELETE FROM user_phones_v7 WHERE 1").stepThis().dispose();
                    en7Var.b.beginTransaction();
                    SQLitePreparedStatement executeFast = en7Var.b.executeFast("REPLACE INTO user_contacts_v7 VALUES(?, ?, ?, ?, ?)");
                    try {
                        sQLitePreparedStatement = en7Var.b.executeFast("REPLACE INTO user_phones_v7 VALUES(?, ?, ?, ?)");
                        try {
                            Iterator it = hashMap.entrySet().iterator();
                            while (it.hasNext()) {
                                vx2 vx2Var = (vx2) ((Map.Entry) it.next()).getValue();
                                ArrayList arrayList7 = vx2Var.e;
                                ArrayList arrayList8 = vx2Var.g;
                                if (!arrayList7.isEmpty() && !arrayList8.isEmpty()) {
                                    executeFast.requery();
                                    executeFast.bindString(1, vx2Var.b);
                                    executeFast.bindInteger(2, vx2Var.a);
                                    executeFast.bindString(3, vx2Var.i);
                                    executeFast.bindString(4, vx2Var.j);
                                    executeFast.bindInteger(5, vx2Var.l);
                                    executeFast.step();
                                    for (int i12 = 0; i12 < arrayList7.size(); i12++) {
                                        sQLitePreparedStatement.requery();
                                        sQLitePreparedStatement.bindString(1, vx2Var.b);
                                        sQLitePreparedStatement.bindString(2, (String) arrayList7.get(i12));
                                        sQLitePreparedStatement.bindString(3, (String) arrayList8.get(i12));
                                        sQLitePreparedStatement.bindInteger(4, ((Integer) vx2Var.h.get(i12)).intValue());
                                        sQLitePreparedStatement.step();
                                    }
                                }
                            }
                            executeFast.dispose();
                            try {
                                sQLitePreparedStatement.dispose();
                                en7Var.b.commitTransaction();
                                if (z2) {
                                    en7Var.b.executeFast("DROP TABLE IF EXISTS user_contacts_v6;").stepThis().dispose();
                                    en7Var.b.executeFast("DROP TABLE IF EXISTS user_phones_v6;").stepThis().dispose();
                                    en7Var.a.b(new em7(en7Var, false, null == true ? 1 : 0));
                                }
                                sQLiteDatabase2 = en7Var.b;
                                if (sQLiteDatabase2 == null) {
                                    return;
                                }
                            } catch (Exception e) {
                                e = e;
                                sQLitePreparedStatement2 = null;
                                try {
                                    en7Var.p(e, true);
                                    if (sQLitePreparedStatement2 != null) {
                                        sQLitePreparedStatement2.dispose();
                                    }
                                    if (sQLitePreparedStatement != null) {
                                        sQLitePreparedStatement.dispose();
                                    }
                                    sQLiteDatabase2 = en7Var.b;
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
                                    sQLiteDatabase = en7Var.b;
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.commitTransaction();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                sQLitePreparedStatement2 = null;
                                if (sQLitePreparedStatement2 != null) {
                                }
                                if (sQLitePreparedStatement != null) {
                                }
                                sQLiteDatabase = en7Var.b;
                                if (sQLiteDatabase != null) {
                                }
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            sQLitePreparedStatement2 = executeFast;
                            en7Var.p(e, true);
                            if (sQLitePreparedStatement2 != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            sQLiteDatabase2 = en7Var.b;
                            if (sQLiteDatabase2 == null) {
                            }
                            sQLiteDatabase2.commitTransaction();
                            return;
                        } catch (Throwable th3) {
                            th = th3;
                            sQLitePreparedStatement2 = executeFast;
                            if (sQLitePreparedStatement2 != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            sQLiteDatabase = en7Var.b;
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
                en7 en7Var2 = (en7) obj2;
                kp6 kp6Var5 = (kp6) obj;
                kp6 kp6Var6 = new kp6();
                try {
                    if (z2) {
                        try {
                            en7Var2.b.beginTransaction();
                        } catch (Exception e5) {
                            e = e5;
                            arrayList4 = null;
                            sQLitePreparedStatement5 = null;
                            en7Var2.p(e, true);
                            break;
                        } catch (Throwable th6) {
                            th = th6;
                            sQLitePreparedStatement4 = null;
                            if (sQLitePreparedStatement4 != null) {
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th7) {
                    th = th7;
                    sQLitePreparedStatement4 = sQLitePreparedStatement3;
                }
                try {
                    sQLitePreparedStatement5 = en7Var2.b.executeFast("DELETE FROM ephemeral_messages WHERE dialog_id = ? AND id = ?;");
                    for (int i13 = 0; i13 < kp6Var5.m(); i13++) {
                        try {
                            long j6 = kp6Var5.j(i13);
                            ArrayList arrayList9 = (ArrayList) kp6Var5.n(i13);
                            if (arrayList9 != null) {
                                kp6Var6.k(j6, en7Var2.Y(arrayList9, j6));
                                for (int i14 = 0; i14 < arrayList9.size(); i14++) {
                                    sQLitePreparedStatement5.requery();
                                    sQLitePreparedStatement5.bindLong(1, j6);
                                    sQLitePreparedStatement5.bindInteger(2, ((Integer) arrayList9.get(i14)).intValue());
                                    sQLitePreparedStatement5.step();
                                }
                            }
                        } catch (Exception e6) {
                            e = e6;
                            arrayList4 = null;
                        }
                    }
                    int i15 = 0;
                    while (i15 < kp6Var5.m()) {
                        long j7 = kp6Var5.j(i15);
                        ArrayList arrayList10 = (ArrayList) kp6Var5.n(i15);
                        uz6 mediaDataController = en7Var2.getMediaDataController();
                        dn7 a = dn7.a(j7, j);
                        mediaDataController.getClass();
                        long j8 = j;
                        arrayList4 = null;
                        try {
                            bm.g3(new vn6(mediaDataController, arrayList4, a, (byte) 10));
                            String join = TextUtils.join(",", arrayList10);
                            SQLiteDatabase sQLiteDatabase3 = en7Var2.b;
                            Locale locale = Locale.US;
                            sQLiteDatabase3.executeFast("DELETE FROM bot_keyboard WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                            en7Var2.b.executeFast("DELETE FROM bot_keyboard_topics WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                            i15++;
                            j = j8;
                        } catch (Exception e7) {
                            e = e7;
                            en7Var2.p(e, true);
                        }
                    }
                    arrayList4 = null;
                    if (z2) {
                        en7Var2.b.commitTransaction();
                        break;
                    }
                } catch (Exception e8) {
                    e = e8;
                    arrayList4 = null;
                    sQLitePreparedStatement5 = null;
                } catch (Throwable th8) {
                    th = th8;
                    sQLitePreparedStatement4 = null;
                    if (sQLitePreparedStatement4 != null) {
                        sQLitePreparedStatement4.dispose();
                    }
                    throw th;
                }
                break;
            case 3:
                ib ibVar = (ib) obj2;
                String str = (String) obj;
                za zaVar = ibVar.x;
                ArrayList arrayList11 = ibVar.y;
                arrayList11.clear();
                x6a.a().getClass();
                ArrayList arrayList12 = new ArrayList();
                try {
                    JSONArray jSONArray = new JSONArray(str).getJSONArray(1);
                    for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                        arrayList12.add(jSONArray.getString(i16));
                    }
                } catch (Exception e9) {
                    zf4.g(e9, false);
                    try {
                        JSONArray jSONArray2 = new JSONObject(str).getJSONObject("gossip").getJSONArray("results");
                        for (int i17 = 0; i17 < jSONArray2.length(); i17++) {
                            arrayList12.add(jSONArray2.getJSONObject(i17).getString("key"));
                        }
                    } catch (Exception e10) {
                        zf4.g(e10, false);
                        try {
                            JSONArray jSONArray3 = new JSONArray(str);
                            for (int i18 = 0; i18 < jSONArray3.length(); i18++) {
                                String string = jSONArray3.getJSONObject(i18).getString("phrase");
                                if (!TextUtils.isEmpty(string)) {
                                    arrayList12.add(string);
                                }
                            }
                        } catch (Exception e11) {
                            zf4.g(e11, false);
                        }
                    }
                }
                arrayList11.addAll(arrayList12);
                zaVar.g3.O(true);
                if (z2 != (!arrayList11.isEmpty())) {
                    zaVar.f3.g1(0, 0);
                    return;
                }
                return;
            case 4:
                a();
                return;
            case 5:
                int i19 = AnimatedPhoneNumberEditText.c2;
                ((AnimatedPhoneNumberEditText) obj2).C((String) obj, z2);
                return;
            case 6:
                b();
                return;
            case 7:
                c();
                return;
            case 8:
                d();
                return;
            case 9:
                e();
                return;
            case 10:
                f();
                return;
            case 11:
                g();
                return;
            case 12:
                h();
                return;
            case 13:
                i();
                return;
            case 14:
                j();
                return;
            case 15:
                k();
                return;
            case 16:
                l();
                return;
            case 17:
                m();
                return;
            case 18:
                n();
                return;
            case 19:
                o();
                return;
            case 20:
                p();
                return;
            case 21:
                q();
                return;
            case 22:
                r();
                return;
            case 23:
                s();
                return;
            case 24:
                t();
                return;
            case 25:
                u();
                return;
            case 26:
                v();
                return;
            case 27:
                w();
                return;
            case 28:
                x();
                return;
            default:
                uz6 uz6Var = (uz6) obj2;
                dn7 dn7Var = (dn7) obj;
                try {
                    if (dn7Var.b != 0) {
                        SQLiteDatabase sQLiteDatabase4 = uz6Var.getMessagesStorage().b;
                        Locale locale2 = Locale.US;
                        queryFinalized = sQLiteDatabase4.queryFinalized("SELECT info FROM bot_keyboard_topics WHERE uid = " + dn7Var.a + " AND tid = " + dn7Var.b, new Object[0]);
                    } else {
                        SQLiteDatabase sQLiteDatabase5 = uz6Var.getMessagesStorage().b;
                        Locale locale3 = Locale.US;
                        queryFinalized = sQLiteDatabase5.queryFinalized("SELECT info FROM bot_keyboard WHERE uid = " + dn7Var.a, new Object[0]);
                    }
                    if (!queryFinalized.next() || queryFinalized.isNull(0) || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        message2 = null;
                    } else {
                        message2 = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                    }
                    queryFinalized.dispose();
                    if (message2 != null || z2) {
                        bm.g3(new fx6(uz6Var, message2, dn7Var));
                        return;
                    }
                    return;
                } catch (Exception e12) {
                    zf4.g(e12, true);
                    return;
                }
        }
    }

    public /* synthetic */ vh7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ vh7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }
}
