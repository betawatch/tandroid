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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.AnimatedPhoneNumberEditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LanguageSelectActivity;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xa7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ xa7(ku1 ku1Var, ArrayList arrayList, int i) {
        this.a = (byte) 8;
        this.c = ku1Var;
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
        r51 r51Var = (r51) this.c;
        hg7 hg7Var = (hg7) this.d;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = hg7Var.b.queryFinalized("SELECT data FROM business_links ORDER BY order_value ASC", new Object[0]);
                while (sQLiteCursor.next()) {
                    NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                    arrayList.add(cib.a(byteBufferValue, byteBufferValue.readInt32(false), false));
                }
                sQLiteCursor.dispose();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                for (int i = 0; i < arrayList.size(); i++) {
                    cib cibVar = (cib) arrayList.get(i);
                    if (!cibVar.entities.isEmpty()) {
                        for (int i2 = 0; i2 < cibVar.entities.size(); i2++) {
                            wcc wccVar = cibVar.entities.get(i2);
                            if (wccVar instanceof odc) {
                                arrayList4.add(Long.valueOf(((odc) wccVar).user_id));
                            } else if (wccVar instanceof xcc) {
                                arrayList4.add(Long.valueOf(((xcc) wccVar).user_id.user_id));
                            }
                        }
                    }
                }
                if (!arrayList4.isEmpty()) {
                    hg7Var.o0(arrayList4, arrayList2, false);
                }
                if (!arrayList5.isEmpty()) {
                    hg7Var.T(TextUtils.join(",", arrayList5), arrayList3);
                }
            } catch (Exception e) {
                xc4.g(e, true);
            }
            sQLiteCursor.dispose();
            pm.h3(new fb7((Object) r51Var, (Object) arrayList, (Object) arrayList2, (Object) arrayList3, this.b, (byte) 4));
        } finally {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x007a, code lost:
    
        if (eo3.b() != false) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        ym3 j0;
        boolean z = this.b;
        qg2 qg2Var = (qg2) this.c;
        Context context = (Context) this.d;
        boolean z2 = false;
        byte b = 1;
        if (z) {
            ym3[] ym3VarArr = DictationAsr.a;
            ym3 ym3Var = (ym3) qg2Var.b;
            long currentTimeMillis = System.currentTimeMillis();
            SharedPreferences g1 = rd7.g1();
            StringBuilder sb = new StringBuilder("tinyasr_checked_");
            sb.append(ym3Var.a);
            boolean z3 = currentTimeMillis - g1.getLong(sb.toString(), 0L) > 86400000;
            boolean M = DictationAsr.M(ym3Var);
            if (M) {
                if (!ym3Var.l) {
                    ym3Var.l = true;
                    DictationAsr.e.execute(new tm3(ym3Var, b));
                }
                if (!z3) {
                    if (DictationAsr.W() && !new File(DictationAsr.D(), "tinypar.tpar").exists() && eo3.b()) {
                        DictationAsr.H(false);
                    }
                    j0 = DictationAsr.j0((String) qg2Var.c);
                    if (M && j0 != null && j0 != ym3Var && !DictationAsr.M(j0) && eo3.b()) {
                        DictationAsr.F(j0, false);
                    }
                }
            }
            DictationAsr.F(ym3Var, false);
            j0 = DictationAsr.j0((String) qg2Var.c);
            if (M) {
                DictationAsr.F(j0, false);
            }
        }
        ExecutorService executorService = DictationLid.a;
        if (DictationAsr.Q()) {
            ym3[] k0 = DictationAsr.k0();
            int length = k0.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                ym3 ym3Var2 = k0[i];
                if (DictationAsr.M(ym3Var2) && DictationAsr.U(ym3Var2)) {
                    z2 = true;
                    break;
                }
                i++;
            }
            DictationLid.a(context, z2, true);
        }
    }

    private final void c() {
        k92 k92Var = (k92) this.c;
        jlb jlbVar = (jlb) this.d;
        ba2 ba2Var = (ba2) ((st) k92Var.H).e;
        ba2Var.S = false;
        if (this.b || !jlbVar.join_request) {
            return;
        }
        jlbVar.join_request = false;
        ba2Var.T = true;
        ba2Var.getMessagesController().v5(jlbVar.id, 0L, false, false, false, new z92(k92Var, (byte) 1), new x92(k92Var, jlbVar, (byte) 4));
    }

    private final void d() {
        ((wm2) this.c).U0((xjf) this.d, this.b, false);
    }

    private final void e() {
        boolean z;
        nf3 nf3Var = (nf3) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        dk3 dk3Var = (dk3) nf3Var.c;
        int i = 0;
        int i2 = 0;
        while (true) {
            int size = arrayList.size();
            z = this.b;
            if (i >= size) {
                break;
            }
            krb krbVar = (krb) arrayList.get(i);
            if (krbVar != null) {
                dk3Var.getNotificationsController().Y(krbVar.id, z ? 3 : 4, 0L);
                i2++;
            }
            i++;
        }
        e31 e31Var = new e31(dk3Var.getParentActivity(), null);
        e31Var.b.setText(z ? md6.G(i2, "NotificationsMutedHintChats", new Object[0]) : md6.G(i2, "NotificationsUnmutedHintChats", new Object[0]));
        if (z) {
            e31Var.h(R.raw.ic_mute, "Body Main", "Body Top", "Line", "Curve Big", "Curve Small");
        } else {
            e31Var.h(R.raw.ic_unmute, "BODY", "Wibe Big", "Wibe Big 3", "Wibe Small");
        }
        w31.g(dk3Var, e31Var, 1500).j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        if (r6 == null) goto L32;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void f() {
        SQLiteDatabase sQLiteDatabase;
        hg7 hg7Var = (hg7) this.c;
        xjf xjfVar = (xjf) this.d;
        ArrayList arrayList = new ArrayList();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteDatabase = hg7Var.b;
            } catch (Exception e) {
                xc4.g(e, true);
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
                        qr3 qr3Var = new qr3(byteBufferValue);
                        qr3Var.a = longValue;
                        arrayList.add(qr3Var);
                    } catch (Exception e2) {
                        xc4.g(e2, true);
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
            pm.h3(new or3(xjfVar, arrayList, (byte) 0));
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void g() {
        sc4 sc4Var = (sc4) this.c;
        boolean z = this.b;
        String str = (String) this.d;
        le4 le4Var = !z ? (le4) sc4Var.h.get(str) : (le4) sc4Var.n.get(str);
        sc4Var.y.remove(str);
        if (le4Var != null) {
            sc4Var.n.remove(str);
            sc4Var.e.remove(le4Var);
            sc4Var.f.remove(le4Var);
            if (le4Var.m != 3) {
                le4Var.m = (byte) 2;
                Utilities.d.b(new he4(le4Var, (byte) 1));
                String str2 = le4Var.l;
                if (str2 == null) {
                    Set set = p80.a;
                } else {
                    p80.a.remove(str2);
                }
                le4Var.o.i();
                le4Var.b();
            }
        }
    }

    private final void h() {
        ((gf4) this.c).i0((yn4) this.d, !this.b);
    }

    private final void i() {
        ((bo4) this.c).V0((yn4) this.d, !this.b);
    }

    private final void j() {
        su4 su4Var = (su4) this.c;
        TLObject tLObject = (TLObject) this.d;
        ArrayList arrayList = su4Var.c;
        if (tLObject instanceof old) {
            old oldVar = (old) tLObject;
            su4Var.h = oldVar.next_offset;
            if (this.b) {
                arrayList.clear();
            }
            for (int i = 0; i < oldVar.results.size(); i++) {
                ghb ghbVar = oldVar.results.get(i);
                dsb dsbVar = ghbVar.document;
                if (dsbVar != null) {
                    arrayList.add(dsbVar);
                } else {
                    TLRPC.Photo photo = ghbVar.photo;
                    if (photo != null) {
                        arrayList.add(photo);
                    } else if (ghbVar.content != null) {
                        arrayList.add(ghbVar);
                    }
                }
            }
            su4Var.d = false;
            su4Var.F(false);
            su4Var.f();
        }
    }

    private final void k() {
        u65 u65Var = (u65) this.c;
        tz1 tz1Var = (tz1) this.d;
        boolean z = this.b;
        if (u65Var.b) {
            return;
        }
        try {
            if (tz1Var.b != ((p65) tz1Var.c).l()) {
                u65Var.c("STORAGE_CANCELED");
                return;
            }
            ryh.b = u65Var;
            LaunchActivity launchActivity = LaunchActivity.N1;
            if (launchActivity == null || launchActivity.isFinishing() || launchActivity.isDestroyed() || launchActivity.t().P()) {
                u65Var.c("AUTH_UNAVAILABLE");
                return;
            }
            u65Var.e = launchActivity;
            try {
                if (z) {
                    u65Var.a();
                } else if (Build.VERSION.SDK_INT >= 30) {
                    u65Var.d();
                } else {
                    u65Var.b();
                }
            } catch (Exception e) {
                xc4.g(e, true);
                u65Var.a();
            }
        } catch (Exception e2) {
            xc4.g(e2, true);
            u65Var.c("AUTH_UNAVAILABLE");
        }
    }

    private final void l() {
        uc5 uc5Var = (uc5) this.c;
        uc5 uc5Var2 = (uc5) this.d;
        if (this.b) {
            uc5Var.y.removeView(uc5Var2);
        }
        uc5Var2.setVisibility(8);
        uc5Var.D0 = null;
    }

    private final void m() {
        uo5 uo5Var = (uo5) this.c;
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
                    HashMap hashMap = uo5Var.l;
                    SparseArray sparseArray = uo5Var.m;
                    String str = (String) sparseArray.get(z);
                    if (str != null) {
                        so5 so5Var = (so5) hashMap.get(str);
                        if (so5Var != null) {
                            ArrayList arrayList = so5Var.c;
                            int indexOf = arrayList.indexOf(imageReceiver);
                            if (indexOf >= 0) {
                                arrayList.remove(indexOf);
                                so5Var.d.remove(indexOf);
                            }
                            if (arrayList.isEmpty()) {
                                hashMap.remove(str);
                            }
                        }
                        sparseArray.remove(z);
                    }
                }
                io5 io5Var = (io5) uo5Var.k.get(z);
                if (io5Var != null) {
                    io5Var.b(imageReceiver);
                }
            }
            i++;
        }
    }

    private final void n() {
        LanguageSelectActivity languageSelectActivity = (LanguageSelectActivity) this.c;
        bf bfVar = (bf) this.d;
        languageSelectActivity.getClass();
        bfVar.dismiss();
        if (this.b) {
            return;
        }
        pm.i3(new v06(languageSelectActivity, (byte) 2), 10L);
    }

    private final void o() {
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        e eVar = (e) this.d;
        String str = LaunchActivity.I1;
        launchActivity.v0(eVar, this.b, false);
    }

    private final void p() {
        int i;
        LaunchActivity launchActivity = (LaunchActivity) this.c;
        ej0 ej0Var = (ej0) this.d;
        String str = LaunchActivity.I1;
        ((ApplicationLoaderImpl) a.a).getClass();
        hj0 e = hj0.e();
        String str2 = e.a;
        ej0 ej0Var2 = (str2 == null || (i = e.b) == 0) ? null : new ej0(str2, i, e.c);
        if (ej0Var2 != null) {
            ((ApplicationLoaderImpl) a.a).getClass();
            if (hj0.e().j) {
                return;
            }
            if (this.b || ej0Var == null || (yda.S(ej0Var2.b, ej0Var.b) && ej0Var2.a > ej0Var.a)) {
                ((ApplicationLoaderImpl) a.a).getClass();
                try {
                    new jhf(launchActivity, ej0Var2).show();
                } catch (Exception e2) {
                    xc4.g(e2, true);
                }
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(4:128|129|(3:131|(2:134|132)|135)(1:137)|136)|125|126) */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0322, code lost:
    
        if (r12 == null) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0324, code lost:
    
        r12.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0327, code lost:
    
        r0 = new xj6();
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0331, code lost:
    
        if (r2 >= r1.m()) goto L373;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0333, code lost:
    
        r4 = r1.j(r2);
        r6 = (java.util.ArrayList) r1.n(r2);
        r8 = r6.size();
        r10 = r3;
        r9 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0343, code lost:
    
        if (r9 >= r8) goto L374;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0345, code lost:
    
        r12 = r6.get(r9);
        r9 = r9 + 1;
        r12 = (xub) r12;
        r13 = r12.anchor_msg_id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x034f, code lost:
    
        if (r13 == 0) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0351, code lost:
    
        r14 = r11.r0;
        r15 = r12.id;
        r14 = (xj6) r14.b;
        r3 = (android.util.SparseIntArray) r14.f(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x0361, code lost:
    
        if (r3 == null) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0368, code lost:
    
        if (r3.get(r13, -1) != r15) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x036a, code lost:
    
        r3.delete(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0371, code lost:
    
        if (r3.size() != 0) goto L158;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0373, code lost:
    
        r14.l(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0376, code lost:
    
        r3 = r12.anchor_msg_id;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0378, code lost:
    
        if (r3 == 0) goto L378;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x037a, code lost:
    
        r3 = r11.e0(r4, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x037f, code lost:
    
        if (r3 == null) goto L379;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x0381, code lost:
    
        if (r10 != 0) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0383, code lost:
    
        r10 = tm6.t(r0, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0388, code lost:
    
        r10.add(new n57(r11.currentAccount, r3, true, true));
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0394, code lost:
    
        r2 = r2 + 1;
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x039c, code lost:
    
        if (r0.i() != false) goto L410;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x039e, code lost:
    
        pm.h3(new yd7(r11, r0, 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x03a7, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x0310, code lost:
    
        if (r12 != null) goto L143;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x0316, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x0317, code lost:
    
        r3 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:324:0x05cf, code lost:
    
        if (lc2.r0(r12) != false) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:334:0x05e8, code lost:
    
        if (lc2.r0(r12) != false) goto L277;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x04fa  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:262:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:266:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0512  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0519  */
    /* JADX WARN: Type inference failed for: r10v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        ArrayList arrayList;
        a9c a9cVar;
        int i2;
        ylc ylcVar;
        int i3;
        a9c a9cVar2;
        xj6 xj6Var;
        Integer num;
        xj6 xj6Var2;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement sQLitePreparedStatement2;
        boolean z;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        SQLitePreparedStatement executeFast;
        SQLitePreparedStatement sQLitePreparedStatement3;
        SQLitePreparedStatement sQLitePreparedStatement4;
        int i4;
        byte b = this.a;
        long j = 0;
        SQLitePreparedStatement sQLitePreparedStatement5 = null;
        boolean z2 = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                rd7 rd7Var = (rd7) obj2;
                lmd lmdVar = (lmd) obj;
                ConcurrentHashMap concurrentHashMap = rd7Var.V;
                ConcurrentHashMap concurrentHashMap2 = rd7Var.U;
                Integer num2 = 0;
                boolean z3 = this.b;
                if (!z3) {
                    rd7Var.o(lmdVar.dialogs);
                }
                xj6 xj6Var3 = new xj6();
                xj6 xj6Var4 = new xj6();
                xj6 xj6Var5 = new xj6(lmdVar.users.size());
                xj6 xj6Var6 = new xj6(lmdVar.chats.size());
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                for (int i5 = 0; i5 < lmdVar.users.size(); i5++) {
                    w8d w8dVar = lmdVar.users.get(i5);
                    xj6Var5.k(w8dVar.id, w8dVar);
                }
                for (int i6 = 0; i6 < lmdVar.chats.size(); i6++) {
                    jlb jlbVar = lmdVar.chats.get(i6);
                    xj6Var6.k(jlbVar.id, jlbVar);
                }
                ArrayList arrayList2 = new ArrayList();
                int i7 = 0;
                xj6 xj6Var7 = xj6Var5;
                xj6 xj6Var8 = xj6Var6;
                while (i7 < lmdVar.messages.size()) {
                    a9c a9cVar3 = lmdVar.messages.get(i7);
                    long j2 = rd7Var.x2;
                    if ((j2 == 0 || j2 != a9cVar3.dialog_id) && (ylcVar = a9cVar3.peer_id) != null) {
                        i3 = i7;
                        a9cVar2 = a9cVar3;
                        long j3 = ylcVar.channel_id;
                        if (j3 != 0) {
                            jlb jlbVar2 = (jlb) xj6Var8.f(j3);
                            if (jlbVar2 != null) {
                                break;
                            }
                        } else {
                            long j4 = ylcVar.chat_id;
                            if (j4 != 0) {
                                jlb jlbVar3 = (jlb) xj6Var8.f(j4);
                                if (jlbVar3 != null) {
                                    if (jlbVar3.migrated_to == null) {
                                        break;
                                    }
                                    xj6Var = xj6Var7;
                                    num = num2;
                                    xj6Var2 = xj6Var8;
                                }
                            }
                        }
                        i7 = i3 + 1;
                        xj6Var8 = xj6Var2;
                        num2 = num;
                        xj6Var7 = xj6Var;
                    } else {
                        i3 = i7;
                        a9cVar2 = a9cVar3;
                    }
                    xj6Var = xj6Var7;
                    xj6 xj6Var9 = xj6Var8;
                    n57 n57Var = new n57(rd7Var.currentAccount, a9cVar2, xj6Var, xj6Var9, false, false);
                    xj6Var2 = xj6Var9;
                    arrayList2.add(n57Var);
                    long E0 = n57.E0(n57Var.k);
                    ArrayList arrayList3 = (ArrayList) xj6Var4.f(E0);
                    if (arrayList3 == null) {
                        num = num2;
                        arrayList3 = new ArrayList(1);
                    } else {
                        num = num2;
                    }
                    arrayList3.add(n57Var);
                    xj6Var4.k(E0, arrayList3);
                    i7 = i3 + 1;
                    xj6Var8 = xj6Var2;
                    num2 = num;
                    xj6Var7 = xj6Var;
                }
                Integer num3 = num2;
                xj6 xj6Var10 = xj6Var8;
                rd7Var.getFileLoader().m(arrayList2);
                for (0; i < lmdVar.dialogs.size(); i + 1) {
                    krb krbVar = lmdVar.dialogs.get(i);
                    pth.w(krbVar);
                    long j5 = rd7Var.x2;
                    if (j5 == 0 || j5 != krbVar.id) {
                        if (pth.x(krbVar)) {
                            jlb jlbVar4 = (jlb) xj6Var10.f(-krbVar.id);
                            i = (jlbVar4 != null && lc2.r0(jlbVar4)) ? i + 1 : 0;
                        } else if (pth.y(krbVar.id)) {
                            jlb jlbVar5 = (jlb) xj6Var10.f(-krbVar.id);
                            if (jlbVar5 != null) {
                                if (jlbVar5.migrated_to == null) {
                                    if (lc2.r0(jlbVar5)) {
                                    }
                                }
                            }
                        }
                    }
                    if (krbVar.last_message_date == 0 && (arrayList = (ArrayList) xj6Var4.f(krbVar.id)) != null) {
                        int i8 = Integer.MIN_VALUE;
                        for (int i9 = 0; i9 < arrayList.size(); i9++) {
                            n57 n57Var2 = (n57) arrayList.get(i9);
                            if (n57Var2 != null && (a9cVar = n57Var2.k) != null && (i2 = a9cVar.date) > i8) {
                                i8 = i2;
                            }
                        }
                        if (i8 > Integer.MIN_VALUE) {
                            krbVar.last_message_date = i8;
                        }
                    }
                    xj6Var3.k(krbVar.id, krbVar);
                    longSparseIntArray.put(krbVar.id, krbVar.unread_count);
                    Integer num4 = (Integer) concurrentHashMap2.get(Long.valueOf(krbVar.id));
                    if (num4 == null) {
                        num4 = num3;
                    }
                    int i10 = krbVar.read_inbox_max_id;
                    int i11 = krbVar.top_message;
                    if (i10 > i11) {
                        krbVar.read_inbox_max_id = i11;
                    }
                    int intValue = num4.intValue();
                    int i12 = krbVar.top_message;
                    if (intValue > i12) {
                        num4 = Integer.valueOf(i12);
                    }
                    concurrentHashMap2.put(Long.valueOf(krbVar.id), Integer.valueOf(Math.max(num4.intValue(), krbVar.read_inbox_max_id)));
                    Integer num5 = (Integer) concurrentHashMap.get(Long.valueOf(krbVar.id));
                    if (num5 == null) {
                        num5 = num3;
                    }
                    concurrentHashMap.put(Long.valueOf(krbVar.id), Integer.valueOf(Math.max(num5.intValue(), krbVar.read_outbox_max_id)));
                }
                pm.h3(new d6a((byte) 11, (Object) rd7Var, (Object) lmdVar, (Object) xj6Var3, (Object) xj6Var4, (Object) longSparseIntArray, z3));
                return;
            case 1:
                hg7 hg7Var = (hg7) obj2;
                HashMap hashMap = (HashMap) obj;
                try {
                    if (i21.a) {
                        xc4.b(hg7Var.currentAccount + " save contacts to db " + hashMap.size());
                    }
                    hg7Var.b.executeFast("DELETE FROM user_contacts_v7 WHERE 1").stepThis().dispose();
                    hg7Var.b.executeFast("DELETE FROM user_phones_v7 WHERE 1").stepThis().dispose();
                    hg7Var.b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = hg7Var.b.executeFast("REPLACE INTO user_contacts_v7 VALUES(?, ?, ?, ?, ?)");
                    try {
                        executeFast = hg7Var.b.executeFast("REPLACE INTO user_phones_v7 VALUES(?, ?, ?, ?)");
                        try {
                            Iterator it = hashMap.entrySet().iterator();
                            while (it.hasNext()) {
                                tu2 tu2Var = (tu2) ((Map.Entry) it.next()).getValue();
                                ArrayList arrayList4 = tu2Var.e;
                                ArrayList arrayList5 = tu2Var.g;
                                if (!arrayList4.isEmpty() && !arrayList5.isEmpty()) {
                                    executeFast2.requery();
                                    executeFast2.bindString(1, tu2Var.b);
                                    executeFast2.bindInteger(2, tu2Var.a);
                                    executeFast2.bindString(3, tu2Var.i);
                                    executeFast2.bindString(4, tu2Var.j);
                                    executeFast2.bindInteger(5, tu2Var.l);
                                    executeFast2.step();
                                    for (int i13 = 0; i13 < arrayList4.size(); i13++) {
                                        executeFast.requery();
                                        executeFast.bindString(1, tu2Var.b);
                                        executeFast.bindString(2, (String) arrayList4.get(i13));
                                        executeFast.bindString(3, (String) arrayList5.get(i13));
                                        executeFast.bindInteger(4, ((Integer) tu2Var.h.get(i13)).intValue());
                                        executeFast.step();
                                    }
                                }
                            }
                            executeFast2.dispose();
                        } catch (Exception e) {
                            e = e;
                            sQLitePreparedStatement = executeFast2;
                            sQLitePreparedStatement2 = executeFast;
                        } catch (Throwable th) {
                            th = th;
                            sQLitePreparedStatement = executeFast2;
                            sQLitePreparedStatement2 = executeFast;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        sQLitePreparedStatement = executeFast2;
                        z = true;
                        sQLitePreparedStatement2 = null;
                        try {
                            hg7Var.p(e, z);
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            if (sQLitePreparedStatement2 != null) {
                                sQLitePreparedStatement2.dispose();
                            }
                            sQLiteDatabase2 = hg7Var.b;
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
                            sQLiteDatabase = hg7Var.b;
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.commitTransaction();
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        sQLitePreparedStatement = executeFast2;
                        sQLitePreparedStatement2 = null;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLitePreparedStatement2 != null) {
                        }
                        sQLiteDatabase = hg7Var.b;
                        if (sQLiteDatabase != null) {
                        }
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    sQLitePreparedStatement = null;
                } catch (Throwable th4) {
                    th = th4;
                    sQLitePreparedStatement = null;
                }
                try {
                    executeFast.dispose();
                    hg7Var.b.commitTransaction();
                    if (z2) {
                        hg7Var.b.executeFast("DROP TABLE IF EXISTS user_contacts_v6;").stepThis().dispose();
                        hg7Var.b.executeFast("DROP TABLE IF EXISTS user_phones_v6;").stepThis().dispose();
                        hg7Var.a.b(new hf7(hg7Var, false, false ? 1 : 0));
                    }
                    sQLiteDatabase2 = hg7Var.b;
                    if (sQLiteDatabase2 == null) {
                        return;
                    }
                } catch (Exception e4) {
                    e = e4;
                    sQLitePreparedStatement2 = executeFast;
                    sQLitePreparedStatement = null;
                    z = true;
                    hg7Var.p(e, z);
                    if (sQLitePreparedStatement != null) {
                    }
                    if (sQLitePreparedStatement2 != null) {
                    }
                    sQLiteDatabase2 = hg7Var.b;
                    if (sQLiteDatabase2 == null) {
                    }
                    sQLiteDatabase2.commitTransaction();
                    return;
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement2 = executeFast;
                    sQLitePreparedStatement = null;
                    if (sQLitePreparedStatement != null) {
                    }
                    if (sQLitePreparedStatement2 != null) {
                    }
                    sQLiteDatabase = hg7Var.b;
                    if (sQLiteDatabase != null) {
                    }
                    throw th;
                }
                sQLiteDatabase2.commitTransaction();
                return;
            case 2:
                hg7 hg7Var2 = (hg7) obj2;
                xj6 xj6Var11 = (xj6) obj;
                xj6 xj6Var12 = new xj6();
                if (z2) {
                    try {
                        hg7Var2.b.beginTransaction();
                    } catch (Exception e5) {
                        e = e5;
                        sQLitePreparedStatement3 = null;
                        sQLitePreparedStatement4 = null;
                        hg7Var2.p(e, true);
                        break;
                    } catch (Throwable th6) {
                        th = th6;
                        if (sQLitePreparedStatement5 != null) {
                        }
                        throw th;
                    }
                }
                sQLitePreparedStatement4 = hg7Var2.b.executeFast("DELETE FROM ephemeral_messages WHERE dialog_id = ? AND id = ?;");
                int i14 = 0;
                while (i14 < xj6Var11.m()) {
                    try {
                        try {
                            long j6 = xj6Var11.j(i14);
                            ArrayList arrayList6 = (ArrayList) xj6Var11.n(i14);
                            if (arrayList6 != null) {
                                xj6Var12.k(j6, hg7Var2.a0(arrayList6, j6));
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
                            hg7Var2.p(e, true);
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
                while (i16 < xj6Var11.m()) {
                    long j7 = xj6Var11.j(i16);
                    ArrayList arrayList7 = (ArrayList) xj6Var11.n(i16);
                    ut6 mediaDataController = hg7Var2.getMediaDataController();
                    gg7 a = gg7.a(j7, j);
                    mediaDataController.getClass();
                    long j8 = j;
                    sQLitePreparedStatement3 = null;
                    try {
                        pm.h3(new yh6(mediaDataController, sQLitePreparedStatement3, a, (byte) 10));
                        String join = TextUtils.join(",", arrayList7);
                        SQLiteDatabase sQLiteDatabase3 = hg7Var2.b;
                        Locale locale = Locale.US;
                        sQLiteDatabase3.executeFast("DELETE FROM bot_keyboard WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        hg7Var2.b.executeFast("DELETE FROM bot_keyboard_topics WHERE mid IN(" + join + ") AND uid = " + j7).stepThis().dispose();
                        i16++;
                        j = j8;
                    } catch (Exception e7) {
                        e = e7;
                        hg7Var2.p(e, true);
                    }
                }
                sQLitePreparedStatement3 = null;
                if (z2) {
                    hg7Var2.b.commitTransaction();
                    break;
                }
                break;
            case 3:
                ib ibVar = (ib) obj2;
                String str = (String) obj;
                za zaVar = ibVar.x;
                ArrayList arrayList8 = ibVar.y;
                arrayList8.clear();
                sv9.a().getClass();
                ArrayList arrayList9 = new ArrayList();
                try {
                    JSONArray jSONArray = y8i.b(str).getJSONArray(1);
                    for (int i17 = 0; i17 < jSONArray.length(); i17++) {
                        arrayList9.add(jSONArray.getString(i17));
                    }
                } catch (Exception e8) {
                    xc4.g(e8, false);
                    try {
                        JSONArray jSONArray2 = y8i.c(str).getJSONObject("gossip").getJSONArray("results");
                        for (int i18 = 0; i18 < jSONArray2.length(); i18++) {
                            arrayList9.add(jSONArray2.getJSONObject(i18).getString("key"));
                        }
                    } catch (Exception e9) {
                        xc4.g(e9, false);
                        try {
                            JSONArray b2 = y8i.b(str);
                            for (int i19 = 0; i19 < b2.length(); i19++) {
                                String string = b2.getJSONObject(i19).getString("phrase");
                                if (!TextUtils.isEmpty(string)) {
                                    arrayList9.add(string);
                                }
                            }
                        } catch (Exception e10) {
                            xc4.g(e10, false);
                        }
                    }
                }
                arrayList8.addAll(arrayList9);
                zaVar.j3.O(true);
                if (z2 != (!arrayList8.isEmpty())) {
                    zaVar.i3.g1(0, 0);
                    return;
                }
                return;
            case 4:
                bf bfVar = (bf) obj2;
                View view = (View) obj;
                if (view instanceof cue) {
                    cue cueVar = (cue) view;
                    if (cueVar.a) {
                        cueVar.a = false;
                        cueVar.invalidate();
                    }
                }
                if (z2) {
                    bfVar.dismiss();
                    return;
                }
                return;
            case 5:
                int i20 = AnimatedPhoneNumberEditText.f2;
                ((AnimatedPhoneNumberEditText) obj2).C((String) obj, z2);
                return;
            case 6:
                a();
                return;
            case 7:
                ((CameraController) obj2).lambda$initCamera$4(z2, (Runnable) obj);
                return;
            case 8:
                ((ku1) obj2).qb(z2 ? 1 : 0, (ArrayList) obj, false, false);
                return;
            case 9:
                ((ku1) obj2).ud((n57) obj, z2);
                return;
            case 10:
                TLObject tLObject = (TLObject) obj;
                ku1 ku1Var = ((wt1) obj2).a;
                ku1Var.Kc.b();
                if (!(tLObject instanceof jpd)) {
                    d41.b0(ku1Var).Q(R.raw.error, 36, md6.M0(z2 ? 2131754428 : 2131754378, null)).k(true);
                    return;
                }
                i4 = ((e) ku1Var).currentAccount;
                jpd jpdVar = (jpd) tLObject;
                ut6.e0(i4).N1(jpdVar, false);
                if (ku1Var.getParentActivity() == null || ku1Var.getParentActivity() == null) {
                    return;
                }
                k5c k5cVar = new k5c();
                uzc uzcVar = jpdVar.set;
                k5cVar.access_hash = uzcVar.access_hash;
                k5cVar.id = uzcVar.id;
                if (!z2) {
                    i2b i2bVar = new i2b(ku1Var.getParentActivity(), ku1Var, k5cVar, null, ku1Var.e0, ku1Var.Na);
                    boolean g8 = ku1Var.g8();
                    i2bVar.j0 = g8;
                    i2bVar.h = g8;
                    ku1Var.showDialog(i2bVar);
                    return;
                }
                ArrayList arrayList10 = new ArrayList(1);
                arrayList10.add(k5cVar);
                wy3 wy3Var = new wy3(ku1Var, ku1Var.getParentActivity(), ku1Var.Na, arrayList10);
                boolean g82 = ku1Var.g8();
                wy3Var.j0 = g82;
                wy3Var.h = g82;
                ku1Var.showDialog(wy3Var);
                return;
            case 11:
                b();
                return;
            case 12:
                ((f12) obj2).d0((EditTextBoldCursor) obj, z2, 10);
                return;
            case 13:
                ((qjf) obj2).a((Bitmap) obj, Boolean.valueOf(z2));
                return;
            case 14:
                kf1 kf1Var = (kf1) obj2;
                l92 l92Var = (l92) kf1Var.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, l92Var.r2, l92Var.getContext());
                String M0 = md6.M0(2131743023, null);
                bf bfVar2 = alertDialog$Builder.a;
                bfVar2.V = M0;
                bfVar2.X = md6.M0(2131743024, null);
                alertDialog$Builder.j(md6.M0(2131747363, null), new mi((Object) kf1Var, obj, z2, (byte) 6));
                alertDialog$Builder.o();
                return;
            case 15:
                c();
                return;
            case 16:
                d();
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
                h();
                return;
            case 21:
                i();
                return;
            case 22:
                j();
                return;
            case 23:
                k();
                return;
            case 24:
                l();
                return;
            case 25:
                m();
                return;
            case 26:
                n();
                return;
            case 27:
                o();
                return;
            case 28:
                p();
                return;
            default:
                do6 do6Var = (do6) obj2;
                do6Var.getMessagesController().S1().r0(do6Var.e, (ArrayList) obj, this.b, null);
                return;
        }
    }

    public /* synthetic */ xa7(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = z;
    }

    public /* synthetic */ xa7(Object obj, boolean z, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
        this.d = obj2;
    }

    public /* synthetic */ xa7(boolean z, qg2 qg2Var, Context context) {
        this.a = (byte) 11;
        this.b = z;
        this.c = qg2Var;
        this.d = context;
    }
}
