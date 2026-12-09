// default package

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import android.view.ViewGroup;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;
import org.telegram.messenger.ApplicationLoaderImpl;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class wx6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wx6(TLObject tLObject, xi7 xi7Var, paa paaVar) {
        this.a = (byte) 22;
        this.d = tLObject;
        this.c = xi7Var;
        this.b = paaVar;
    }

    private final void a() {
        AudioTrack audioTrack = (AudioTrack) this.c;
        Handler handler = (Handler) this.b;
        xd6 xd6Var = (xd6) this.d;
        byte b = 7;
        try {
            audioTrack.flush();
            audioTrack.release();
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new bz(xd6Var, b));
            }
            synchronized (s50.s) {
                int i = s50.u - 1;
                s50.u = i;
                if (i == 0) {
                    ScheduledExecutorService scheduledExecutorService = s50.t;
                    scheduledExecutorService.getClass();
                    scheduledExecutorService.shutdown();
                    s50.t = null;
                }
            }
        } catch (Throwable th) {
            if (handler.getLooper().getThread().isAlive()) {
                handler.post(new bz(xd6Var, b));
            }
            synchronized (s50.s) {
                int i2 = s50.u - 1;
                s50.u = i2;
                if (i2 == 0) {
                    ScheduledExecutorService scheduledExecutorService2 = s50.t;
                    scheduledExecutorService2.getClass();
                    scheduledExecutorService2.shutdown();
                    s50.t = null;
                }
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02e6 A[Catch: Exception -> 0x033c, TryCatch #1 {Exception -> 0x033c, blocks: (B:102:0x0229, B:104:0x024c, B:106:0x0252, B:108:0x0288, B:110:0x028c, B:112:0x0290, B:114:0x0296, B:116:0x029a, B:117:0x02d9, B:119:0x02e6, B:120:0x02f1, B:122:0x0302, B:124:0x0306, B:126:0x030a, B:128:0x030e, B:130:0x0312, B:131:0x0314, B:133:0x0318, B:135:0x031c, B:138:0x0327, B:144:0x0338, B:150:0x029f, B:152:0x02a7, B:157:0x02b3, B:158:0x02b6, B:160:0x02c2, B:162:0x02c8, B:163:0x02d1, B:164:0x0256, B:166:0x0260, B:168:0x0266, B:170:0x026e, B:175:0x027a, B:176:0x027d, B:172:0x0275, B:140:0x032e, B:154:0x02ae), top: B:101:0x0229, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0302 A[Catch: Exception -> 0x033c, TryCatch #1 {Exception -> 0x033c, blocks: (B:102:0x0229, B:104:0x024c, B:106:0x0252, B:108:0x0288, B:110:0x028c, B:112:0x0290, B:114:0x0296, B:116:0x029a, B:117:0x02d9, B:119:0x02e6, B:120:0x02f1, B:122:0x0302, B:124:0x0306, B:126:0x030a, B:128:0x030e, B:130:0x0312, B:131:0x0314, B:133:0x0318, B:135:0x031c, B:138:0x0327, B:144:0x0338, B:150:0x029f, B:152:0x02a7, B:157:0x02b3, B:158:0x02b6, B:160:0x02c2, B:162:0x02c8, B:163:0x02d1, B:164:0x0256, B:166:0x0260, B:168:0x0266, B:170:0x026e, B:175:0x027a, B:176:0x027d, B:172:0x0275, B:140:0x032e, B:154:0x02ae), top: B:101:0x0229, inners: #3, #5, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0306 A[Catch: Exception -> 0x033c, TryCatch #1 {Exception -> 0x033c, blocks: (B:102:0x0229, B:104:0x024c, B:106:0x0252, B:108:0x0288, B:110:0x028c, B:112:0x0290, B:114:0x0296, B:116:0x029a, B:117:0x02d9, B:119:0x02e6, B:120:0x02f1, B:122:0x0302, B:124:0x0306, B:126:0x030a, B:128:0x030e, B:130:0x0312, B:131:0x0314, B:133:0x0318, B:135:0x031c, B:138:0x0327, B:144:0x0338, B:150:0x029f, B:152:0x02a7, B:157:0x02b3, B:158:0x02b6, B:160:0x02c2, B:162:0x02c8, B:163:0x02d1, B:164:0x0256, B:166:0x0260, B:168:0x0266, B:170:0x026e, B:175:0x027a, B:176:0x027d, B:172:0x0275, B:140:0x032e, B:154:0x02ae), top: B:101:0x0229, inners: #3, #5, #6 }] */
    /* JADX WARN: Type inference failed for: r1v11, types: [ml7, zg0] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r6v1, types: [int] */
    /* JADX WARN: Type inference failed for: r6v2, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        TLRPC.Message message;
        ViewGroup viewGroup;
        ry6 ry6Var;
        ty6 ty6Var;
        int i2;
        TLRPC.User X1;
        byte b = 2;
        r4 = null;
        ui0 ui0Var = null;
        boolean z = true;
        ?? r6 = 0;
        switch (this.a) {
            case 0:
                dy6 dy6Var = (dy6) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList = dy6Var.C0;
                if (tL_error == null) {
                    dy6Var.D0 = false;
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_messages_stickers) tLObject).stickers);
                    dv7.f(dy6Var.currentAccount).k(dv7.q5, new Object[0]);
                    return;
                }
                return;
            case 1:
                dk.c0(((xi7) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (TLRPC.TL_channels_inviteToChannel) this.d, Boolean.TRUE);
                return;
            case 2:
                dk.f(((xi7) this.c).currentAccount, (TLRPC.Chat) this.b, (TLRPC.TL_messages_invitedUsers) this.d);
                return;
            case 3:
                ?? r1 = (ml7) this.c;
                ?? r2 = (ArrayList) this.b;
                nd7 nd7Var = (nd7) this.d;
                int size = r2.size();
                while (r6 < size) {
                    Object obj = r2.get(r6);
                    r6++;
                    TL_ephemeral.EphemeralMessage ephemeralMessage = (TL_ephemeral.EphemeralMessage) obj;
                    if (ephemeralMessage.top_msg_id == 0) {
                        TLRPC.MessageReplyHeader messageReplyHeader = ephemeralMessage.reply_to;
                        if (messageReplyHeader instanceof TLRPC.TL_messageReplyHeader) {
                            int i3 = messageReplyHeader.reply_to_top_id;
                            if (i3 != 0) {
                                messageReplyHeader.forum_topic = true;
                                ephemeralMessage.top_msg_id = i3;
                                ephemeralMessage.flags |= 2;
                            } else if (messageReplyHeader.reply_to_msg_id != 0) {
                                long n = gi3.n(ephemeralMessage.peer_id);
                                TLRPC.MessageReplyHeader messageReplyHeader2 = ephemeralMessage.reply_to;
                                boolean z2 = messageReplyHeader2.reply_to_ephemeral;
                                int i4 = messageReplyHeader2.reply_to_msg_id;
                                if (z2) {
                                    TL_ephemeral.EphemeralMessage W = r1.W(i4, n);
                                    if (W != null && (i = W.top_msg_id) != 0) {
                                        ephemeralMessage.reply_to.forum_topic = true;
                                        ephemeralMessage.top_msg_id = i;
                                        ephemeralMessage.flags |= 2;
                                    }
                                } else {
                                    TLRPC.Message c0 = r1.c0(n, i4);
                                    if (c0 != null) {
                                        int a2 = (int) pa7.a2(r1.currentAccount, c0, r1.Z(n));
                                        ephemeralMessage.top_msg_id = a2;
                                        if (a2 != 0) {
                                            ephemeralMessage.reply_to.forum_topic = true;
                                            ephemeralMessage.flags |= 2;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                r1.i1(r2, true);
                nd7Var.run();
                return;
            case 4:
                dk.c0(((qfa) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (TLRPC.TL_messages_forwardMessages) this.d, new Object[0]);
                return;
            case 5:
                ndc ndcVar = (ndc) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                int i5 = 0;
                boolean z3 = false;
                while (i5 < Math.min(arrayList2.size(), arrayList3.size())) {
                    pa7 pa7Var = (pa7) arrayList3.get(i5);
                    TLRPC.Message message2 = (TLRPC.Message) arrayList2.get(i5);
                    if (pa7Var != null && (message = pa7Var.k) != null && message2 != null) {
                        message.translatedText = message2.translatedText;
                        message.translatedPoll = message2.translatedPoll;
                        message.translatedToLanguage = message2.translatedToLanguage;
                        if (pa7Var.h6(false)) {
                            z3 = true;
                        }
                    }
                    i5++;
                    z3 = z3;
                }
                if (z3) {
                    dv7.f(ndcVar.currentAccount).k(2, 0);
                    return;
                }
                return;
            case 6:
                b1 b1Var = (b1) this.c;
                dk.I((Context) this.b, b1Var.c2, new xu9(b1Var, b), (iwb) this.d);
                return;
            case 7:
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.c;
                e eVar = (e) this.b;
                e eVar2 = (e) this.d;
                Drawable drawable = ActionBarLayout.w1;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarLayout.K;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && (viewGroup = (ViewGroup) actionBarPopupWindow$ActionBarPopupWindowLayout.getParent()) != null) {
                    viewGroup.removeView(actionBarLayout.K);
                }
                if (actionBarLayout.h || actionBarLayout.b0) {
                    actionBarLayout.w.setScaleX(1.0f);
                    actionBarLayout.w.setScaleY(1.0f);
                    actionBarLayout.h = false;
                    actionBarLayout.K = null;
                    actionBarLayout.b0 = false;
                } else {
                    actionBarLayout.w.setTranslationX(0.0f);
                }
                actionBarLayout.k(eVar);
                eVar.setRemovingFromStack(false);
                eVar.onTransitionAnimationEnd(false, true);
                eVar2.onTransitionAnimationEnd(true, true);
                eVar2.onBecomeFullyVisible();
                return;
            case 8:
                boolean[] zArr = (boolean[]) this.c;
                h61[] h61VarArr = (h61[]) this.b;
                u59 u59Var = (u59) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                h61VarArr[0].setText(kh6.M0(2131746272, null).concat("..."));
                h61VarArr[0].b.e(false);
                try {
                    ConnectionsManager.getInstance(njc.t0).checkProxy(u59Var, new o(zArr, h61VarArr, (byte) 12));
                    return;
                } catch (NumberFormatException unused) {
                    zArr[0] = false;
                    h61VarArr[0].setText(kh6.M0(2131743501, null));
                    lxb.X(h61VarArr[0], nwb.p7, null);
                    return;
                }
            case 9:
                ft ftVar = (ft) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error2 == null) {
                    ftVar.c0((TLRPC.TL_messages_archivedStickers) tLObject2);
                    return;
                }
                return;
            case 10:
                q30 q30Var = (q30) this.c;
                de deVar = (de) this.b;
                TLObject tLObject3 = (TLObject) this.d;
                deVar.dismiss();
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLRPC.TL_account_saveMusic tL_account_saveMusic = new TLRPC.TL_account_saveMusic();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tL_account_saveMusic.id = tL_inputDocument;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject3).document;
                    tL_inputDocument.id = document.id;
                    tL_inputDocument.access_hash = document.access_hash;
                    tL_inputDocument.file_reference = document.file_reference;
                    si7 si7Var = q30Var.l2;
                    if (si7Var != null) {
                        si7Var.c.add(0, si7Var.d(document));
                        si7Var.e();
                    }
                    q30Var.m2.clear();
                    q30Var.m2.addAll(q30Var.l2.c);
                    q30Var.p1.f();
                    ConnectionsManager.getInstance(q30Var.a).sendRequest(tL_account_saveMusic, null);
                    return;
                }
                return;
            case 11:
                p40 p40Var = (p40) this.c;
                n40 n40Var = (n40) this.b;
                byte[] bArr = (byte[]) this.d;
                File file = n40Var.b;
                if (p40Var.G == 4) {
                    p40Var.B = bArr;
                    try {
                        p40Var.p();
                        if (p40Var.e) {
                            o84 o84Var = new o84(p40Var.a);
                            int i6 = doc.m0;
                            p5f.p(!o84Var.A);
                            o84Var.C = false;
                            b94 a = o84Var.a();
                            p40Var.A = a;
                            a.y(p40Var.F);
                            b94 b94Var = p40Var.A;
                            Uri fromFile = Uri.fromFile(file);
                            my6 my6Var = new my6();
                            py6 py6Var = new py6();
                            List list = Collections.EMPTY_LIST;
                            au5 au5Var = cu5.b;
                            mh9 mh9Var = mh9.e;
                            ry6 ry6Var2 = new ry6();
                            uy6 uy6Var = uy6.d;
                            if (py6Var.b != null && py6Var.a == null) {
                                z = false;
                            }
                            p5f.p(z);
                            if (fromFile != null) {
                                ry6Var = ry6Var2;
                                ty6Var = new ty6(fromFile, null, py6Var.a != null ? new qy6(py6Var) : null, null, list, null, mh9Var, -9223372036854775807L);
                            } else {
                                ry6Var = ry6Var2;
                                ty6Var = null;
                            }
                            b94Var.q0(new yy6("", new oy6(my6Var), ty6Var, new sy6(ry6Var), gz6.M, uy6Var));
                            p40Var.A.a();
                        }
                        p40Var.s(5);
                        i37 i37Var = p40Var.f;
                        long j = p40Var.j();
                        byte[] bArr2 = p40Var.B;
                        i37Var.L(j, bArr2 != null ? (byte[]) bArr2.clone() : null);
                        return;
                    } catch (Throwable th) {
                        p40Var.g(th instanceof Exception ? th : new RuntimeException(th));
                        return;
                    }
                }
                return;
            case 12:
                p40 p40Var2 = (p40) this.c;
                n40 n40Var2 = (n40) this.b;
                File file2 = (File) this.d;
                jj2 jj2Var = p40Var2.g;
                long j2 = n40Var2.a;
                synchronized (((c40) jj2Var.c).c) {
                    ((c40) jj2Var.c).d.put(Long.valueOf(j2), file2);
                }
                ((c40) jj2Var.c).a.post(new b40(jj2Var, j2, (nt6) jj2Var.b, file2, (byte) 1));
                return;
            case 13:
                jj2 jj2Var2 = (jj2) this.c;
                ur4 ur4Var = (ur4) this.b;
                fc3 fc3Var = (fc3) this.d;
                w40 w40Var = (w40) jj2Var2.c;
                String str = wkc.a;
                nc3 nc3Var = ((w84) w40Var).a.s;
                ok U = nc3Var.U();
                nc3Var.V(U, 1009, new jc3(U, ur4Var, fc3Var, (byte) 23));
                return;
            case 14:
                a();
                return;
            case 15:
                le0 le0Var = (le0) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                if (tL_error3 != null) {
                    le0Var.a.b(false);
                    m41.e0(tL_error3);
                    return;
                } else if (!(tLObject4 instanceof TLRPC.TL_boolFalse)) {
                    le0Var.finishFragment();
                    return;
                } else {
                    le0Var.a.b(false);
                    kwb.x(null, 2131743467, m41.b0(le0Var), null);
                    return;
                }
            case 16:
                xi0 xi0Var = (xi0) this.c;
                String str2 = (String) this.b;
                Runnable runnable = (Runnable) this.d;
                xi0Var.h = false;
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    String string = jSONObject.getString("version");
                    int i7 = jSONObject.getInt("version_code");
                    String string2 = jSONObject.getString("file_url");
                    String optString = jSONObject.optString("changelog", null);
                    int i8 = xi0Var.b;
                    String str3 = xi0Var.a;
                    if ((str3 == null || (bna.Q(string, str3) && i7 > xi0Var.b)) && bna.Q(string, xi0.c()) && i7 > xi0.d()) {
                        if (!TextUtils.isEmpty(xi0Var.d)) {
                            try {
                                new File(xi0Var.d).delete();
                            } catch (Exception e) {
                                mf4.g(e, true);
                            }
                        }
                        xi0Var.d = null;
                        xi0Var.a = string;
                        xi0Var.b = i7;
                        xi0Var.f = string2;
                        xi0Var.c = optString;
                        xi0Var.e = System.currentTimeMillis();
                        xi0Var.f();
                        if (xi0Var.b != i8) {
                            dv7.e().k(dv7.V4, new Object[0]);
                        }
                        bm.r(xi0Var.i);
                        vi0 vi0Var = xi0Var.i;
                        boolean z4 = o21.a;
                        bm.g3(vi0Var, 1200000L);
                        if (runnable == null) {
                            runnable.run();
                            return;
                        }
                        if (xi0Var.b == i8 || a.x) {
                            return;
                        }
                        Context context = LaunchActivity.H1;
                        if (context == null) {
                            context = a.b;
                        }
                        String str4 = xi0Var.a;
                        if (str4 != null && (i2 = xi0Var.b) != 0) {
                            ui0Var = new ui0(str4, i2, xi0Var.c);
                        }
                        if (context == null || ui0Var == null) {
                            return;
                        }
                        ((ApplicationLoaderImpl) a.a).getClass();
                        try {
                            new zic(context, ui0Var).show();
                            return;
                        } catch (Exception e2) {
                            mf4.g(e2, true);
                            return;
                        }
                    }
                    String str5 = xi0Var.a;
                    if (str5 == null || xi0Var.b == 0 || !bna.Q(str5, string) || xi0Var.b != i7) {
                        if (!TextUtils.isEmpty(xi0Var.d)) {
                            try {
                                new File(xi0Var.d).delete();
                            } catch (Exception e3) {
                                mf4.g(e3, true);
                            }
                        }
                        xi0Var.d = null;
                        if (!bna.Q(xi0.c(), string) || xi0.d() >= i7) {
                            xi0Var.a = null;
                            xi0Var.b = 0;
                            xi0Var.f = null;
                            xi0Var.c = null;
                        } else {
                            xi0Var.a = string;
                            xi0Var.b = i7;
                            xi0Var.f = string2;
                            xi0Var.c = optString;
                        }
                    } else {
                        xi0Var.f = string2;
                        xi0Var.c = optString;
                    }
                    xi0Var.e = System.currentTimeMillis();
                    xi0Var.f();
                    if (xi0Var.b != i8) {
                    }
                    bm.r(xi0Var.i);
                    vi0 vi0Var2 = xi0Var.i;
                    boolean z42 = o21.a;
                    bm.g3(vi0Var2, 1200000L);
                    if (runnable == null) {
                    }
                } catch (Exception e4) {
                    mf4.e("Failed to check for beta update at https://telegram.org/dl/android/apk-public-beta.json received: " + str2, e4);
                    return;
                }
                break;
            case 17:
                ArrayList arrayList4 = (ArrayList) this.c;
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                lf7 lf7Var = (lf7) this.d;
                arrayList4.add(null);
                if (atomicInteger.get() == arrayList4.size()) {
                    lf7Var.run();
                    return;
                }
                return;
            case 18:
                k5 k5Var = (k5) this.c;
                TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction = (TLRPC.TL_payments_assignPlayMarketTransaction) this.b;
                TL_update.TL_updateSentPhoneCode tL_updateSentPhoneCode = (TL_update.TL_updateSentPhoneCode) this.d;
                nn6 nn6Var = (nn6) LaunchActivity.M();
                if (nn6Var == null) {
                    nn6Var = new nn6(k5Var.a);
                    e S = LaunchActivity.S();
                    if (S != null) {
                        S.presentFragment(nn6Var);
                    }
                }
                nn6Var.G1(((TLRPC.TL_inputStorePaymentAuthCode) tL_payments_assignPlayMarketTransaction.purpose).phone_number, tL_updateSentPhoneCode.sent_code);
                return;
            case 19:
                yk0 yk0Var = (yk0) this.c;
                xk0 xk0Var = (xk0) this.b;
                ArrayList<TLRPC.User> arrayList5 = (ArrayList) this.d;
                TL_account.contactBirthdays contactbirthdays = new TL_account.contactBirthdays();
                contactbirthdays.contacts = xk0Var.a;
                contactbirthdays.users = arrayList5;
                yk0Var.c = wk0.b(contactbirthdays);
                return;
            case 20:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                glc glcVar = (glc) this.c;
                glc glcVar2 = (glc) this.d;
                if (tL_error4 != null) {
                    glcVar.a(tL_error4);
                    return;
                } else {
                    glcVar2.a(null);
                    return;
                }
            case 21:
                ((paa) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 22:
                TLObject tLObject5 = (TLObject) this.d;
                xi7 xi7Var = (xi7) this.c;
                paa paaVar = (paa) this.b;
                if (tLObject5 instanceof TLRPC.TL_channels_channelParticipants) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject5;
                    xi7Var.k4(tL_channels_channelParticipants.users, false);
                    xi7Var.d4(tL_channels_channelParticipants.chats, false);
                    long e5 = njc.h(njc.t0).e();
                    ArrayList arrayList6 = new ArrayList();
                    for (int i9 = 0; i9 < tL_channels_channelParticipants.participants.size(); i9++) {
                        TLRPC.Peer peer = tL_channels_channelParticipants.participants.get(i9).peer;
                        if (peer != null && pa7.C1(peer) != e5 && (X1 = xi7Var.X1(Long.valueOf(peer.user_id))) != null && !bkc.z(X1) && !X1.bot) {
                            arrayList6.add(xi7Var.m1(peer));
                        }
                    }
                    paaVar.a(arrayList6);
                    return;
                }
                return;
            case 23:
                ((sg2) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 24:
                ArrayList arrayList7 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.b;
                glc glcVar3 = (glc) this.d;
                ArrayList arrayList8 = new ArrayList();
                for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                    TLRPC.User user = (TLRPC.User) arrayList7.get(i10);
                    Boolean bool = (Boolean) hashMap.get(Long.valueOf(user.id));
                    boolean z5 = bool == null || !bool.booleanValue();
                    bq0 bq0Var = new bq0();
                    bq0Var.a = user;
                    bq0Var.b = z5;
                    arrayList8.add(bq0Var);
                }
                glcVar3.a(arrayList8);
                return;
            case 25:
                zs0 zs0Var = (zs0) this.c;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                dq dqVar = (dq) this.d;
                if (zs0Var.y == animatorSet) {
                    zs0Var.w = true;
                    org.telegram.ui.ActionBar.a aVar = (org.telegram.ui.ActionBar.a) dqVar.e;
                    if (aVar != null) {
                        aVar.setAlpha(0.0f);
                    }
                    zs0Var.d.setLayerType(2, null);
                    zs0Var.n0(zs0Var.x);
                    zs0Var.c.postOnAnimation(new vs0(zs0Var, animatorSet, r6));
                    return;
                }
                return;
            case 26:
                ju0 ju0Var = (ju0) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                Context context2 = (Context) this.b;
                if (tLObject6 instanceof TLRPC.TL_payments_starsRevenueAdsAccountUrl) {
                    v11.u(context2, ((TLRPC.TL_payments_starsRevenueAdsAccountUrl) tLObject6).url);
                }
                bm.g3(new vt0(ju0Var, (byte) 6), 1000L);
                return;
            case 27:
                boolean[] zArr2 = (boolean[]) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                zu0 zu0Var = (zu0) this.b;
                zArr2[0] = false;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    zu0Var.a(Boolean.TRUE);
                    return;
                }
                return;
            case 28:
                File file3 = (File) this.c;
                int[] iArr = (int[]) this.b;
                rg7 rg7Var = (rg7) this.d;
                AnimatedFileNative.d(file3.getAbsolutePath(), iArr, 0L);
                bm.f3(rg7Var);
                return;
            default:
                zw0 zw0Var = (zw0) this.c;
                vv2 vv2Var = (vv2) this.b;
                String[] strArr = (String[]) this.d;
                zw0Var.getClass();
                int length = strArr.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length) {
                        if (zw0Var.getContext().checkSelfPermission(strArr[i11]) != 0) {
                            z = false;
                        } else {
                            i11++;
                        }
                    }
                }
                vv2Var.accept(Boolean.valueOf(z));
                return;
        }
    }

    public /* synthetic */ wx6(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ wx6(byte b, Object obj, Object obj2, TLObject tLObject) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public /* synthetic */ wx6(TLRPC.TL_error tL_error, glc glcVar, glc glcVar2) {
        this.a = (byte) 20;
        this.b = tL_error;
        this.c = glcVar;
        this.d = glcVar2;
    }
}
