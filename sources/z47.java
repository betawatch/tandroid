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
import org.telegram.tlgen.TLMethod_account_saveMusic;
import org.telegram.tlgen.TLMethod_channels_inviteToChannel;
import org.telegram.tlgen.TLMethod_messages_forwardMessages;
import org.telegram.tlgen.TLMethod_payments_assignPlayMarketTransaction;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.AnimatedFileNative;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.web.BotWebViewContainer$BotWebViewProxy;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class z47 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ z47(TLObject tLObject, cq7 cq7Var, dka dkaVar) {
        this.a = (byte) 21;
        this.d = tLObject;
        this.c = cq7Var;
        this.b = dkaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0305 A[Catch: Exception -> 0x035b, TryCatch #4 {Exception -> 0x035b, blocks: (B:113:0x0248, B:115:0x026b, B:117:0x0271, B:119:0x02a7, B:121:0x02ab, B:123:0x02af, B:125:0x02b5, B:127:0x02b9, B:128:0x02f8, B:130:0x0305, B:131:0x0310, B:133:0x0321, B:135:0x0325, B:137:0x0329, B:139:0x032d, B:141:0x0331, B:142:0x0333, B:144:0x0337, B:146:0x033b, B:149:0x0346, B:155:0x0357, B:161:0x02be, B:163:0x02c6, B:168:0x02d2, B:169:0x02d5, B:171:0x02e1, B:173:0x02e7, B:174:0x02f0, B:175:0x0275, B:177:0x027f, B:179:0x0285, B:181:0x028d, B:186:0x0299, B:187:0x029c, B:183:0x0294, B:151:0x034d, B:165:0x02cd), top: B:112:0x0248, inners: #5, #7, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0321 A[Catch: Exception -> 0x035b, TryCatch #4 {Exception -> 0x035b, blocks: (B:113:0x0248, B:115:0x026b, B:117:0x0271, B:119:0x02a7, B:121:0x02ab, B:123:0x02af, B:125:0x02b5, B:127:0x02b9, B:128:0x02f8, B:130:0x0305, B:131:0x0310, B:133:0x0321, B:135:0x0325, B:137:0x0329, B:139:0x032d, B:141:0x0331, B:142:0x0333, B:144:0x0337, B:146:0x033b, B:149:0x0346, B:155:0x0357, B:161:0x02be, B:163:0x02c6, B:168:0x02d2, B:169:0x02d5, B:171:0x02e1, B:173:0x02e7, B:174:0x02f0, B:175:0x0275, B:177:0x027f, B:179:0x0285, B:181:0x028d, B:186:0x0299, B:187:0x029c, B:183:0x0294, B:151:0x034d, B:165:0x02cd), top: B:112:0x0248, inners: #5, #7, #9 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0325 A[Catch: Exception -> 0x035b, TryCatch #4 {Exception -> 0x035b, blocks: (B:113:0x0248, B:115:0x026b, B:117:0x0271, B:119:0x02a7, B:121:0x02ab, B:123:0x02af, B:125:0x02b5, B:127:0x02b9, B:128:0x02f8, B:130:0x0305, B:131:0x0310, B:133:0x0321, B:135:0x0325, B:137:0x0329, B:139:0x032d, B:141:0x0331, B:142:0x0333, B:144:0x0337, B:146:0x033b, B:149:0x0346, B:155:0x0357, B:161:0x02be, B:163:0x02c6, B:168:0x02d2, B:169:0x02d5, B:171:0x02e1, B:173:0x02e7, B:174:0x02f0, B:175:0x0275, B:177:0x027f, B:179:0x0285, B:181:0x028d, B:186:0x0299, B:187:0x029c, B:183:0x0294, B:151:0x034d, B:165:0x02cd), top: B:112:0x0248, inners: #5, #7, #9 }] */
    /* JADX WARN: Type inference failed for: r1v11, types: [li0, qs7] */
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
        w57 w57Var;
        y57 y57Var;
        int i2;
        TLRPC.User b2;
        byte b = 2;
        r4 = null;
        hk0 hk0Var = null;
        boolean z = true;
        ?? r6 = 0;
        switch (this.a) {
            case 0:
                i57 i57Var = (i57) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList = i57Var.F0;
                if (tL_error == null) {
                    i57Var.G0 = false;
                    arrayList.clear();
                    arrayList.addAll(((TLRPC.TL_messages_stickers) tLObject).stickers);
                    v28.f(i57Var.currentAccount).k(v28.u5, new Object[0]);
                    return;
                }
                return;
            case 1:
                el.c0(((cq7) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (TLMethod_channels_inviteToChannel) this.d, Boolean.TRUE);
                return;
            case 2:
                el.f(((cq7) this.c).currentAccount, (TLRPC.Chat) this.b, (TLRPC.TL_messages_invitedUsers) this.d);
                return;
            case 3:
                ?? r1 = (qs7) this.c;
                ?? r2 = (ArrayList) this.b;
                qk7 qk7Var = (qk7) this.d;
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
                                long n = im3.n(ephemeralMessage.peer_id);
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
                                        int g2 = (int) qh7.g2(r1.currentAccount, c0, r1.Z(n));
                                        ephemeralMessage.top_msg_id = g2;
                                        if (g2 != 0) {
                                            ephemeralMessage.reply_to.forum_topic = true;
                                            ephemeralMessage.flags |= 2;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                r1.k1(r2, true);
                qk7Var.run();
                return;
            case 4:
                el.c0(((epa) this.c).currentAccount, (TLRPC.TL_error) this.b, null, (TLMethod_messages_forwardMessages) this.d, new Object[0]);
                return;
            case 5:
                yoc yocVar = (yoc) this.c;
                ArrayList arrayList2 = (ArrayList) this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                int i5 = 0;
                boolean z3 = false;
                while (i5 < Math.min(arrayList2.size(), arrayList3.size())) {
                    qh7 qh7Var = (qh7) arrayList3.get(i5);
                    TLRPC.Message message2 = (TLRPC.Message) arrayList2.get(i5);
                    if (qh7Var != null && (message = qh7Var.k) != null && message2 != null) {
                        message.translatedText = message2.translatedText;
                        message.translatedPoll = message2.translatedPoll;
                        message.translatedToLanguage = message2.translatedToLanguage;
                        if (qh7Var.u6(false)) {
                            z3 = true;
                        }
                    }
                    i5++;
                    z3 = z3;
                }
                if (z3) {
                    v28.f(yocVar.currentAccount).k(2, 0);
                    return;
                }
                return;
            case 6:
                a1 a1Var = (a1) this.c;
                el.I((Context) this.b, a1Var.f2, new m3a(a1Var, b), (z6c) this.d);
                return;
            case 7:
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.c;
                e eVar = (e) this.b;
                e eVar2 = (e) this.d;
                Drawable drawable = ActionBarLayout.z1;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = actionBarLayout.N;
                if (actionBarPopupWindow$ActionBarPopupWindowLayout != null && (viewGroup = (ViewGroup) actionBarPopupWindow$ActionBarPopupWindowLayout.getParent()) != null) {
                    viewGroup.removeView(actionBarLayout.N);
                }
                if (actionBarLayout.h || actionBarLayout.e0) {
                    actionBarLayout.w.setScaleX(1.0f);
                    actionBarLayout.w.setScaleY(1.0f);
                    actionBarLayout.h = false;
                    actionBarLayout.N = null;
                    actionBarLayout.e0 = false;
                } else {
                    actionBarLayout.w.setTranslationX(0.0f);
                }
                actionBarLayout.l(eVar);
                eVar.setRemovingFromStack(false);
                eVar.onTransitionAnimationEnd(false, true);
                eVar2.onTransitionAnimationEnd(true, true);
                eVar2.onBecomeFullyVisible();
                return;
            case 8:
                boolean[] zArr = (boolean[]) this.c;
                z71[] z71VarArr = (z71[]) this.b;
                ce9 ce9Var = (ce9) this.d;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                z71VarArr[0].setText(uo6.M0(2131746170, null).concat("..."));
                z71VarArr[0].b.e(false);
                try {
                    ConnectionsManager.getInstance(yuc.w0).checkProxy(ce9Var, new n(zArr, z71VarArr, (byte) 12));
                    return;
                } catch (NumberFormatException unused) {
                    zArr[0] = false;
                    z71VarArr[0].setText(uo6.M0(2131743362, null));
                    f8c.X(z71VarArr[0], d7c.j7, null);
                    return;
                }
            case 9:
                iu iuVar = (iu) this.c;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                if (tL_error2 == null) {
                    iuVar.j0((TLRPC.TL_messages_archivedStickers) tLObject2);
                    return;
                }
                return;
            case 10:
                a50 a50Var = (a50) this.c;
                ef efVar = (ef) this.b;
                TLObject tLObject3 = (TLObject) this.d;
                efVar.dismiss();
                if (tLObject3 instanceof TLRPC.TL_messageMediaDocument) {
                    TLMethod_account_saveMusic tLMethod_account_saveMusic = new TLMethod_account_saveMusic();
                    TLRPC.TL_inputDocument tL_inputDocument = new TLRPC.TL_inputDocument();
                    tLMethod_account_saveMusic.id = tL_inputDocument;
                    TLRPC.Document document = ((TLRPC.TL_messageMediaDocument) tLObject3).document;
                    tL_inputDocument.id = document.id;
                    tL_inputDocument.access_hash = document.access_hash;
                    tL_inputDocument.file_reference = document.file_reference;
                    xp7 xp7Var = a50Var.o2;
                    if (xp7Var != null) {
                        xp7Var.c.add(0, xp7Var.d(document));
                        xp7Var.e();
                    }
                    a50Var.p2.clear();
                    a50Var.p2.addAll(a50Var.o2.c);
                    a50Var.s1.f();
                    ConnectionsManager.getInstance(a50Var.a).sendRequest(tLMethod_account_saveMusic, null);
                    return;
                }
                return;
            case 11:
                a60 a60Var = (a60) this.c;
                x50 x50Var = (x50) this.b;
                byte[] bArr = (byte[]) this.d;
                File file = x50Var.b;
                if (a60Var.G == 4) {
                    a60Var.B = bArr;
                    try {
                        a60Var.r();
                        if (a60Var.e) {
                            id4 id4Var = new id4(a60Var.a);
                            int i6 = a1d.s0;
                            id4Var.b();
                            yd4 a = id4Var.a();
                            a60Var.A = a;
                            a.y(a60Var.F);
                            yd4 yd4Var = a60Var.A;
                            Uri fromFile = Uri.fromFile(file);
                            r57 r57Var = new r57();
                            u57 u57Var = new u57();
                            List list = Collections.EMPTY_LIST;
                            zv4 zv4Var = x06.b;
                            zp9 zp9Var = zp9.e;
                            w57 w57Var2 = new w57();
                            z57 z57Var = z57.d;
                            if (u57Var.b != null && u57Var.a == null) {
                                z = false;
                            }
                            tjf.q(z);
                            if (fromFile != null) {
                                w57Var = w57Var2;
                                y57Var = new y57(fromFile, null, u57Var.a != null ? new v57(u57Var) : null, null, list, null, zp9Var, -9223372036854775807L);
                            } else {
                                w57Var = w57Var2;
                                y57Var = null;
                            }
                            yd4Var.q0(new d67("", new t57(r57Var), y57Var, new x57(w57Var), l67.M, z57Var));
                            a60Var.A.d();
                        }
                        a60Var.u(5);
                        zl2 zl2Var = a60Var.f;
                        long k = a60Var.k();
                        byte[] bArr2 = a60Var.B;
                        zl2Var.Z(k, bArr2 != null ? (byte[]) bArr2.clone() : null);
                        return;
                    } catch (Throwable th) {
                        a60Var.h(th instanceof Exception ? th : new RuntimeException(th));
                        return;
                    }
                }
                return;
            case 12:
                la7 la7Var = (la7) this.c;
                gx4 gx4Var = (gx4) this.b;
                df3 df3Var = (df3) this.d;
                h60 h60Var = (h60) la7Var.c;
                String str = swc.a;
                lf3 lf3Var = ((sd4) h60Var).a.s;
                pl U = lf3Var.U();
                lf3Var.V(U, 1009, new hf3(U, gx4Var, df3Var, (byte) 27));
                return;
            case 13:
                AudioTrack audioTrack = (AudioTrack) this.c;
                Handler handler = (Handler) this.b;
                il6 il6Var = (il6) this.d;
                byte b3 = 8;
                try {
                    audioTrack.flush();
                    audioTrack.release();
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new h00(il6Var, b3));
                    }
                    synchronized (e70.s) {
                        int i7 = e70.u - 1;
                        e70.u = i7;
                        if (i7 == 0) {
                            ScheduledExecutorService scheduledExecutorService = e70.t;
                            scheduledExecutorService.getClass();
                            scheduledExecutorService.shutdown();
                            e70.t = null;
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    if (handler.getLooper().getThread().isAlive()) {
                        handler.post(new h00(il6Var, b3));
                    }
                    synchronized (e70.s) {
                        int i8 = e70.u - 1;
                        e70.u = i8;
                        if (i8 == 0) {
                            ScheduledExecutorService scheduledExecutorService2 = e70.t;
                            scheduledExecutorService2.getClass();
                            scheduledExecutorService2.shutdown();
                            e70.t = null;
                        }
                        throw th2;
                    }
                }
            case 14:
                xf0 xf0Var = (xf0) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                TLObject tLObject4 = (TLObject) this.d;
                if (tL_error3 != null) {
                    xf0Var.a.b(false);
                    b61.e0(tL_error3);
                    return;
                } else if (!(tLObject4 instanceof TLRPC.TL_boolFalse)) {
                    xf0Var.finishFragment();
                    return;
                } else {
                    xf0Var.a.b(false);
                    bxb.v(null, 2131743328, b61.b0(xf0Var), null);
                    return;
                }
            case 15:
                kk0 kk0Var = (kk0) this.c;
                String str2 = (String) this.b;
                Runnable runnable = (Runnable) this.d;
                kk0Var.h = false;
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    String string = jSONObject.getString("version");
                    int i9 = jSONObject.getInt("version_code");
                    String string2 = jSONObject.getString("file_url");
                    String optString = jSONObject.optString("changelog", null);
                    int i10 = kk0Var.b;
                    String str3 = kk0Var.a;
                    if ((str3 == null || (xwa.S(string, str3) && i9 > kk0Var.b)) && xwa.S(string, kk0.c()) && i9 > kk0.d()) {
                        if (!TextUtils.isEmpty(kk0Var.d)) {
                            try {
                                new File(kk0Var.d).delete();
                            } catch (Exception e) {
                                rk4.g(e, true);
                            }
                        }
                        kk0Var.d = null;
                        kk0Var.a = string;
                        kk0Var.b = i9;
                        kk0Var.f = string2;
                        kk0Var.c = optString;
                        kk0Var.e = System.currentTimeMillis();
                        kk0Var.f();
                        if (kk0Var.b != i10) {
                            v28.e().k(v28.Z4, new Object[0]);
                        }
                        cn.r(kk0Var.i);
                        ik0 ik0Var = kk0Var.i;
                        boolean z4 = e41.a;
                        cn.h3(ik0Var, 1200000L);
                        if (runnable == null) {
                            runnable.run();
                            return;
                        }
                        if (kk0Var.b == i10 || a.x) {
                            return;
                        }
                        Context context = LaunchActivity.N1;
                        if (context == null) {
                            context = a.b;
                        }
                        String str4 = kk0Var.a;
                        if (str4 != null && (i2 = kk0Var.b) != 0) {
                            hk0Var = new hk0(str4, i2, kk0Var.c);
                        }
                        if (context == null || hk0Var == null) {
                            return;
                        }
                        ((ApplicationLoaderImpl) a.a).getClass();
                        try {
                            new kuc(context, hk0Var).show();
                            return;
                        } catch (Exception e2) {
                            rk4.g(e2, true);
                            return;
                        }
                    }
                    String str5 = kk0Var.a;
                    if (str5 == null || kk0Var.b == 0 || !xwa.S(str5, string) || kk0Var.b != i9) {
                        if (!TextUtils.isEmpty(kk0Var.d)) {
                            try {
                                new File(kk0Var.d).delete();
                            } catch (Exception e3) {
                                rk4.g(e3, true);
                            }
                        }
                        kk0Var.d = null;
                        if (!xwa.S(kk0.c(), string) || kk0.d() >= i9) {
                            kk0Var.a = null;
                            kk0Var.b = 0;
                            kk0Var.f = null;
                            kk0Var.c = null;
                        } else {
                            kk0Var.a = string;
                            kk0Var.b = i9;
                            kk0Var.f = string2;
                            kk0Var.c = optString;
                        }
                    } else {
                        kk0Var.f = string2;
                        kk0Var.c = optString;
                    }
                    kk0Var.e = System.currentTimeMillis();
                    kk0Var.f();
                    if (kk0Var.b != i10) {
                    }
                    cn.r(kk0Var.i);
                    ik0 ik0Var2 = kk0Var.i;
                    boolean z42 = e41.a;
                    cn.h3(ik0Var2, 1200000L);
                    if (runnable == null) {
                    }
                } catch (Exception e4) {
                    rk4.e("Failed to check for beta update at null received: " + str2, e4);
                    return;
                }
                break;
            case 16:
                ArrayList arrayList4 = (ArrayList) this.c;
                AtomicInteger atomicInteger = (AtomicInteger) this.b;
                ol7 ol7Var = (ol7) this.d;
                arrayList4.add(null);
                if (atomicInteger.get() == arrayList4.size()) {
                    ol7Var.run();
                    return;
                }
                return;
            case 17:
                k5 k5Var = (k5) this.c;
                TLMethod_payments_assignPlayMarketTransaction tLMethod_payments_assignPlayMarketTransaction = (TLMethod_payments_assignPlayMarketTransaction) this.b;
                TL_update.TL_updateSentPhoneCode tL_updateSentPhoneCode = (TL_update.TL_updateSentPhoneCode) this.d;
                bv6 bv6Var = (bv6) LaunchActivity.N();
                if (bv6Var == null) {
                    bv6Var = new bv6(k5Var.a);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        T.presentFragment(bv6Var);
                    }
                }
                bv6Var.W1(((TLRPC.TL_inputStorePaymentAuthCode) tLMethod_payments_assignPlayMarketTransaction.purpose).phone_number, tL_updateSentPhoneCode.sent_code);
                return;
            case 18:
                km0 km0Var = (km0) this.c;
                jm0 jm0Var = (jm0) this.b;
                ArrayList<TLRPC.User> arrayList5 = (ArrayList) this.d;
                TL_account.contactBirthdays contactbirthdays = new TL_account.contactBirthdays();
                contactbirthdays.contacts = jm0Var.a;
                contactbirthdays.users = arrayList5;
                km0Var.c = im0.b(contactbirthdays);
                return;
            case 19:
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                cxc cxcVar = (cxc) this.c;
                cxc cxcVar2 = (cxc) this.d;
                if (tL_error4 != null) {
                    cxcVar.a(tL_error4);
                    return;
                } else {
                    cxcVar2.a(null);
                    return;
                }
            case 20:
                ((dka) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 21:
                TLObject tLObject5 = (TLObject) this.d;
                cq7 cq7Var = (cq7) this.c;
                dka dkaVar = (dka) this.b;
                if (tLObject5 instanceof TLRPC.TL_channels_channelParticipants) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject5;
                    cq7Var.p4(tL_channels_channelParticipants.users, false);
                    cq7Var.i4(tL_channels_channelParticipants.chats, false);
                    long e5 = yuc.h(yuc.w0).e();
                    ArrayList arrayList6 = new ArrayList();
                    for (int i11 = 0; i11 < tL_channels_channelParticipants.participants.size(); i11++) {
                        TLRPC.Peer peer = tL_channels_channelParticipants.participants.get(i11).peer;
                        if (peer != null && qh7.F1(peer) != e5 && (b2 = cq7Var.b2(Long.valueOf(peer.user_id))) != null && !lvc.z(b2) && !b2.bot) {
                            arrayList6.add(cq7Var.q1(peer));
                        }
                    }
                    dkaVar.a(arrayList6);
                    return;
                }
                return;
            case 22:
                ((fj2) this.c).a(new Pair((HashMap) this.b, (ArrayList) this.d));
                return;
            case 23:
                ArrayList arrayList7 = (ArrayList) this.c;
                HashMap hashMap = (HashMap) this.b;
                cxc cxcVar3 = (cxc) this.d;
                ArrayList arrayList8 = new ArrayList();
                for (int i12 = 0; i12 < arrayList7.size(); i12++) {
                    TLRPC.User user = (TLRPC.User) arrayList7.get(i12);
                    Boolean bool = (Boolean) hashMap.get(Long.valueOf(user.id));
                    boolean z5 = bool == null || !bool.booleanValue();
                    rr0 rr0Var = new rr0();
                    rr0Var.a = user;
                    rr0Var.b = z5;
                    arrayList8.add(rr0Var);
                }
                cxcVar3.a(arrayList8);
                return;
            case 24:
                mu0 mu0Var = (mu0) this.c;
                AnimatorSet animatorSet = (AnimatorSet) this.b;
                fr frVar = (fr) this.d;
                if (mu0Var.y == animatorSet) {
                    mu0Var.w = true;
                    org.telegram.ui.ActionBar.a aVar = (org.telegram.ui.ActionBar.a) frVar.e;
                    if (aVar != null) {
                        aVar.setAlpha(0.0f);
                    }
                    mu0Var.d.setLayerType(2, null);
                    mu0Var.v0(mu0Var.x);
                    mu0Var.c.postOnAnimation(new iu0(mu0Var, animatorSet, r6));
                    return;
                }
                return;
            case 25:
                vv0 vv0Var = (vv0) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                Context context2 = (Context) this.b;
                if (tLObject6 instanceof TLRPC.TL_payments_starsRevenueAdsAccountUrl) {
                    k31.u(context2, ((TLRPC.TL_payments_starsRevenueAdsAccountUrl) tLObject6).url);
                }
                cn.h3(new iv0(vv0Var, (byte) 6), 1000L);
                return;
            case 26:
                boolean[] zArr2 = (boolean[]) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                lw0 lw0Var = (lw0) this.b;
                zArr2[0] = false;
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    lw0Var.a(Boolean.TRUE);
                    return;
                }
                return;
            case 27:
                File file2 = (File) this.c;
                int[] iArr = (int[]) this.b;
                xn7 xn7Var = (xn7) this.d;
                AnimatedFileNative.d(file2.getAbsolutePath(), iArr, 0L);
                cn.g3(xn7Var);
                return;
            case 28:
                ly0 ly0Var = (ly0) this.c;
                my2 my2Var = (my2) this.b;
                String[] strArr = (String[]) this.d;
                ly0Var.getClass();
                int length = strArr.length;
                int i13 = 0;
                while (true) {
                    if (i13 < length) {
                        if (ly0Var.getContext().checkSelfPermission(strArr[i13]) != 0) {
                            z = false;
                        } else {
                            i13++;
                        }
                    }
                }
                my2Var.accept(Boolean.valueOf(z));
                return;
            default:
                BotWebViewContainer$BotWebViewProxy botWebViewContainer$BotWebViewProxy = (BotWebViewContainer$BotWebViewProxy) this.c;
                String str6 = (String) this.b;
                String str7 = (String) this.d;
                try {
                    ly0 ly0Var2 = botWebViewContainer$BotWebViewProxy.a;
                    if (ly0Var2 != null) {
                        boolean z6 = ly0.U0;
                        ly0Var2.C(botWebViewContainer$BotWebViewProxy, ly0Var2.d(), str6, str7);
                        return;
                    }
                    return;
                } catch (Exception e6) {
                    rk4.g(e6, true);
                    return;
                }
        }
    }

    public /* synthetic */ z47(Object obj, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.d = tLObject;
        this.b = obj2;
    }

    public /* synthetic */ z47(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
        this.d = obj3;
    }

    public /* synthetic */ z47(TLRPC.TL_error tL_error, cxc cxcVar, cxc cxcVar2) {
        this.a = (byte) 19;
        this.b = tL_error;
        this.c = cxcVar;
        this.d = cxcVar2;
    }
}
