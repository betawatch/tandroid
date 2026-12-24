// default package

import android.content.Context;
import android.graphics.Matrix;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.transition.TransitionManager;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicMarkableReference;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.video.MediaCodecVideoConvertor;
import org.telegram.messenger.video.VideoAds;
import org.telegram.messenger.voip.VoIPPreNotificationService;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_messages_getAttachedStickers;
import org.telegram.tlgen.TLMethod_phone_exportGroupCallInvite;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x3b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ x3b(loc locVar, String str, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 24;
        this.b = locVar;
        this.d = str;
        this.e = tL_error;
        this.c = tLObject;
    }

    private final void a() {
        int i;
        uac uacVar = (uac) this.b;
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.d;
        de deVar = (de) this.e;
        yac yacVar = uacVar.a;
        if (tLObject != null) {
            TLRPC.Updates updates = (TLRPC.Updates) tLObject;
            for (int i2 = 0; i2 < updates.updates.size(); i2++) {
                if (updates.updates.get(i2) instanceof TL_update.TL_updateMessageID) {
                    TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) updates.updates.get(i2);
                    TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
                    tL_messageActionTopicCreate.title = str;
                    TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                    tL_messageService.action = tL_messageActionTopicCreate;
                    tL_messageService.peer_id = yacVar.getMessagesController().A1(yacVar.a);
                    tL_messageService.dialog_id = yacVar.a;
                    tL_messageService.id = tL_updateMessageID.id;
                    tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    i = ((e) yacVar).currentAccount;
                    arrayList.add(new fc7(i, tL_messageService, false, false));
                    TLRPC.Chat M0 = yacVar.getMessagesController().M0(Long.valueOf(-yacVar.a));
                    TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                    tL_forumTopic.id = tL_updateMessageID.id;
                    long j = yacVar.b;
                    if (j != 0) {
                        tL_forumTopic.icon_emoji_id = j;
                        tL_forumTopic.flags |= 1;
                    }
                    tL_forumTopic.my = true;
                    tL_forumTopic.flags |= 2;
                    tL_forumTopic.topicStartMessage = tL_messageService;
                    tL_forumTopic.title = str;
                    tL_forumTopic.top_message = tL_messageService.id;
                    tL_forumTopic.topMessage = tL_messageService;
                    tL_forumTopic.from_id = yacVar.getMessagesController().A1(yacVar.getUserConfig().n);
                    tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                    tL_forumTopic.icon_color = yacVar.F;
                    zv1 zv1Var = yacVar.E;
                    if (zv1Var != null) {
                        zv1Var.fb();
                        zv1Var.jb();
                        zv1Var.Qb(arrayList, M0, tL_messageService.id, 1, 1, tL_forumTopic);
                        zv1Var.c = true;
                        zv1Var.M6();
                        zv1Var.Bd(true);
                        zv1Var.q1.n(true);
                        zv1Var.Hd();
                        zv1Var.h2.setCurrentTopic(zv1Var.c());
                        zv1Var.Ed(true);
                        zv1Var.Sc(true);
                        zv1Var.B7(true);
                        zv1Var.G4(true, true);
                        zv1Var.Ya();
                        yacVar.getMessagesController().j4.r(yacVar.a, tL_forumTopic, true);
                        yacVar.finishFragment();
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -yacVar.a);
                        bundle.putInt("message_id", 1);
                        bundle.putInt("unread_count", 0);
                        bundle.putBoolean("historyPreloaded", false);
                        zv1 zv1Var2 = new zv1(bundle);
                        zv1Var2.Qb(arrayList, M0, tL_messageService.id, 1, 1, tL_forumTopic);
                        zv1Var2.c = true;
                        yacVar.getMessagesController().j4.r(yacVar.a, tL_forumTopic, true);
                        yacVar.presentFragment(zv1Var2);
                    }
                }
            }
        }
        deVar.dismiss();
    }

    private final void b() {
        bic bicVar = (bic) this.b;
        fc7 fc7Var = (fc7) this.c;
        b31 b31Var = (b31) this.d;
        ir2 ir2Var = (ir2) this.e;
        fc7Var.k.originalLanguage = "und";
        bicVar.getMessagesStorage().c2(b31Var.a, fc7Var.k);
        bicVar.M.remove(b31Var);
        ir2Var.a("und");
    }

    private final void c() {
        bic bicVar = (bic) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        String str = (String) this.d;
        zhc zhcVar = (zhc) this.e;
        storyItem.detectedLng = str;
        bicVar.getMessagesController().Q1().k.h(storyItem.dialogId, storyItem);
        bicVar.K.remove(zhcVar);
    }

    private final void d() {
        lkc lkcVar = (lkc) this.b;
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            lkcVar.d0(new pfc(lkcVar, str, (byte) 7));
            return;
        }
        if (tL_error == null || tL_error.text.startsWith("CODE_INVALID")) {
            lkcVar.z0();
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            lkcVar.H0(wi6.M0(2131743408, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            lkcVar.H0(wi6.M0(2131743408, null), wi6.a0("FloodWaitTime", null, 2131750637, intValue < 60 ? wi6.G(intValue, "Seconds", new Object[0]) : wi6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    private final void e() {
        rlc rlcVar = (rlc) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        int i = rlcVar.a;
        pk7.u1(i).m4(arrayList, true);
        ArrayList arrayList3 = rlcVar.b;
        boolean isEmpty = arrayList3.isEmpty();
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            qlc qlcVar = (qlc) arrayList3.get(i2);
            if (qlcVar == null || qlcVar.a() <= 0 || hashSet.contains(Long.valueOf(qlcVar.b))) {
                arrayList3.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList3.addAll(arrayList2);
        boolean isEmpty2 = arrayList3.isEmpty();
        rlcVar.c = true;
        rlcVar.d = false;
        if (isEmpty != isEmpty2) {
            xw7.f(i).k(xw7.g3, new Object[0]);
        }
        rlcVar.e();
        if (rlcVar.e) {
            rlcVar.e = false;
            rlcVar.d();
        }
    }

    private final void f() {
        String e;
        BufferedWriter bufferedWriter;
        eh4 eh4Var = (eh4) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        ln7 ln7Var = (ln7) eh4Var.b;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) eh4Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            ln7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            ln7Var.h(str, map, false);
        }
        if (list.isEmpty()) {
            return;
        }
        File b = ln7Var.a.b(str, "rollouts-state");
        if (list.isEmpty()) {
            ln7.g(b, "Rollout state is empty for session: " + str);
            return;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                e = ln7.e(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), ln7.b));
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            bufferedWriter.write(e);
            bufferedWriter.flush();
            sp2.b(bufferedWriter, "Failed to close rollouts state file.");
        } catch (Exception e3) {
            e = e3;
            bufferedWriter2 = bufferedWriter;
            Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
            ln7.f(b);
            sp2.b(bufferedWriter2, "Failed to close rollouts state file.");
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            sp2.b(bufferedWriter2, "Failed to close rollouts state file.");
            throw th;
        }
    }

    private final void g() {
        e R;
        loc locVar = (loc) this.b;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        TLObject tLObject = (TLObject) this.c;
        int i = locVar.a;
        ArrayList arrayList = (ArrayList) locVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error == null) {
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                pk7.u1(i).m4(tL_contacts_resolvedPeer.users, false);
                pk7.u1(i).f4(tL_contacts_resolvedPeer.chats, false);
                en7.a0(i).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                long F1 = fc7.F1(tL_contacts_resolvedPeer.peer);
                locVar.b.put(str, new koc(F1));
                while (i2 < arrayList.size()) {
                    ((cqc) arrayList.get(i2)).a(Long.valueOf(F1));
                    i2++;
                }
                return;
            }
            String str2 = tL_error.text;
            if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                while (i2 < arrayList.size()) {
                    ((cqc) arrayList.get(i2)).a(Long.MAX_VALUE);
                    i2++;
                }
                return;
            }
            while (i2 < arrayList.size()) {
                ((cqc) arrayList.get(i2)).a(null);
                i2++;
            }
            String str3 = tL_error.text;
            if (str3 == null || !str3.contains("FLOOD_WAIT") || (R = LaunchActivity.R()) == null) {
                return;
            }
            m0c.x(null, 2131750638, j41.b0(R), null);
        }
    }

    private final void h() {
        ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (g16) this.e);
    }

    private final void i() {
        VoIPPreNotificationService.lambda$acknowledge$2((TLObject) this.c, (TLRPC.TL_error) this.e, (Context) this.b, (Runnable) this.d);
    }

    private final void j() {
        ((VoIPService) this.b).lambda$startConferenceGroupCall$34((TLObject) this.c, (k5) this.d, (TLRPC.TL_error) this.e);
    }

    private final void k() {
        ((VoIPService) this.b).lambda$startOutgoingCall$9((TLRPC.TL_error) this.e, (TLObject) this.c, (byte[]) this.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v9, types: [boolean] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        TLRPC.StickerSet stickerSet;
        char c;
        e T;
        SQLitePreparedStatement sQLitePreparedStatement;
        byte b;
        int i2;
        int i3;
        int i4;
        float f;
        long j;
        float f2;
        ov6 ov6Var;
        long j2;
        long j3;
        long j4;
        long j5;
        ArrayList arrayList;
        boolean z;
        TLRPC.WallPaperSettings wallPaperSettings;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        int i5 = 1;
        r15 = true;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                o6b o6bVar = (o6b) this.b;
                TLObject tLObject = (TLObject) this.c;
                dra draVar = (dra) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if (!(tLObject instanceof TLRPC.TL_messages_chatFull)) {
                    b41 Z = o6bVar.j().Z(tL_error);
                    Z.u = true;
                    Z.j();
                    return;
                }
                TLRPC.TL_messages_chatFull tL_messages_chatFull = (TLRPC.TL_messages_chatFull) tLObject;
                pk7.u1(o6bVar.a).m4(tL_messages_chatFull.users, false);
                pk7.u1(o6bVar.a).f4(tL_messages_chatFull.chats, false);
                pk7.u1(o6bVar.a).e4(tL_messages_chatFull.full_chat);
                if (tL_messages_chatFull.full_chat.stargifts_available) {
                    draVar.run();
                    return;
                }
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, o6bVar.H0, o6bVar.getContext());
                alertDialog$Builder.a.S = wi6.M0(2131750174, null);
                alertDialog$Builder.a.U = wi6.M0(2131750175, null);
                o40.v(null, 2131747424, alertDialog$Builder, null);
                return;
            case 1:
                o6b o6bVar2 = (o6b) this.b;
                fc7 fc7Var = (fc7) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
                o6bVar2.m3 = true;
                o6bVar2.l2(fc7Var, null);
                o6bVar2.D2(0, true, null);
                on4 on4Var = o6bVar2.R1;
                if (on4Var != null) {
                    on4Var.c(true);
                }
                a9b.v(o6bVar2.a, false).L();
                r8b D = a9b.v(o6bVar2.a, false).D(znc.h(o6bVar2.a).e(), false);
                if (D != null) {
                    D.m(arrayList2, starGift);
                    return;
                }
                return;
            case 2:
                o6b o6bVar3 = (o6b) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                TLObject tLObject2 = (TLObject) this.c;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.d;
                if (tL_error2 != null || !(tLObject2 instanceof TLRPC.Updates)) {
                    o6bVar3.j().g0(tL_error2, false);
                    return;
                }
                o6bVar3.l2 = true;
                o6bVar3.t3 = null;
                o6bVar3.Z0(inputSavedStarGift, (TLRPC.Updates) tLObject2, new y2b(o6bVar3, (byte) 12));
                Utilities.d.b(new qma((Object) o6bVar3, (Object) tLObject2, (byte) 22));
                return;
            case 3:
                n5b n5bVar = (n5b) this.b;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable = (Runnable) this.e;
                jo joVar = n5bVar.I;
                n5bVar.j0 = false;
                if (starGift2 != null) {
                    bm.g3(runnable);
                    return;
                }
                fd9 fd9Var = n5bVar.n0;
                if (fd9Var != null) {
                    fd9Var.d();
                    bm.h3(new g4b((byte) 2), 750L);
                }
                n5bVar.R.animate().alpha(0.0f).start();
                n5bVar.T.animate().alpha(1.0f).start();
                n5bVar.H.animate().alpha(1.0f).start();
                n5bVar.S.animate().alpha(0.0f).start();
                n5bVar.Q.animate().alpha(1.0f).start();
                n5bVar.N.setText(bm.W2(wi6.G(arrayList3.size(), "GiftCraftFailedText", new Object[0])));
                joVar.setText(wi6.M0(2131749695, null));
                joVar.setTranslationY(bm.M(6.0f));
                n5bVar.J.setAlpha(0.0f);
                if (n5bVar.P != null) {
                    int i6 = 0;
                    while (true) {
                        u35[] u35VarArr = n5bVar.P;
                        if (i6 < u35VarArr.length) {
                            bm.F2(u35VarArr[i6]);
                            i6++;
                        } else {
                            n5bVar.P = null;
                        }
                    }
                }
                n5bVar.P = new u35[arrayList3.size()];
                int i7 = 0;
                while (i7 < arrayList3.size()) {
                    TL_stars.StarGift starGift3 = (TL_stars.StarGift) arrayList3.get(i7);
                    u35 u35Var = new u35(n5bVar.a0, n5bVar.a, n5bVar.getContext());
                    u35Var.h(starGift3, false, false, false, false, true);
                    u35Var.y.setVisibility(8);
                    u35Var.setRibbonColor(-3065286);
                    mf0 mf0Var = u35Var.E;
                    FrameLayout.LayoutParams e = o6f.e(42, 42, 17);
                    u35Var.F = e;
                    mf0Var.setLayoutParams(e);
                    int i8 = i7 + 1;
                    boolean z3 = i8 >= arrayList3.size();
                    LinearLayout linearLayout = n5bVar.O;
                    n5bVar.P[i7] = u35Var;
                    linearLayout.addView(u35Var, o6f.q(74, 74, 0.0f, 51, 0, 0, z3 ? 0 : 6, 0));
                    i7 = i8;
                }
                return;
            case 4:
                adb adbVar = (adb) this.b;
                xl1 xl1Var = (xl1) this.c;
                String str = (String) this.d;
                odb odbVar = (odb) this.e;
                pdb pdbVar = adbVar.x;
                if (xl1Var != null) {
                    pdbVar.V.o(str, xl1Var);
                    if (!odbVar.b && (i = odbVar.a) >= 0) {
                        View m = pdbVar.U.m(i);
                        if (m instanceof adb) {
                            adbVar.r.e = xl1Var;
                            adb adbVar2 = (adb) m;
                            adbVar2.b.u0.d(false, false);
                            adbVar2.g(false);
                        }
                    }
                }
                pdbVar.c0();
                return;
            case 5:
                bdb bdbVar = (bdb) this.b;
                xl1 xl1Var2 = (xl1) this.c;
                String str2 = (String) this.d;
                upc upcVar = (upc) this.e;
                bdbVar.k = false;
                bdbVar.d = xl1Var2;
                bdbVar.g = str2;
                zcb zcbVar = (zcb) upcVar.run();
                if (zcbVar != null) {
                    zcbVar.e(bdbVar, true);
                    return;
                }
                return;
            case 6:
                gfb gfbVar = (gfb) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                efb efbVar = (efb) this.d;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.e;
                if (!(tLObject3 instanceof TLRPC.TL_messageMediaDocument)) {
                    gfbVar.i();
                    gfbVar.n(tL_error3);
                    return;
                } else {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject3;
                    efbVar.e = uz6.d0(tL_messageMediaDocument.document, efbVar.c);
                    efbVar.f = tL_messageMediaDocument;
                    gfbVar.b();
                    return;
                }
            case 7:
                gfb gfbVar2 = (gfb) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                mk8 mk8Var = (mk8) this.d;
                dfb dfbVar = (dfb) this.e;
                gfbVar2.H = true;
                gfbVar2.I = (dfb[]) arrayList4.toArray(new dfb[0]);
                mk8Var.a(dfbVar);
                return;
            case 8:
                ngb ngbVar = (ngb) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.e;
                TLObject tLObject4 = (TLObject) this.c;
                uz6 uz6Var = (uz6) this.d;
                ngbVar.V1 = 0;
                if (tL_error4 != null) {
                    ngbVar.dismiss();
                    e eVar = ngbVar.B1;
                    if (eVar != null) {
                        m0c.x(null, 2131754378, j41.b0(eVar), null);
                        return;
                    }
                    return;
                }
                wm8 wm8Var = new wm8(ngbVar, (byte) 3);
                wm8Var.addTarget(ngbVar.b);
                TransitionManager.beginDelayedTransition(ngbVar.c, wm8Var);
                ngbVar.n1.setVisibility(0);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject4;
                ngbVar.I1 = tL_messages_stickerSet;
                uz6Var.N1(tL_messages_stickerSet, false);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = ngbVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents.isEmpty()) {
                    ngbVar.dismiss();
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = ngbVar.I1;
                ngbVar.X1 = (tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || stickerSet.masks) ? false : true;
                ngbVar.z0();
                uz6Var.t1(ngbVar.I1);
                ngbVar.R0();
                ngbVar.P0();
                ngbVar.O0();
                ngbVar.j1.f();
                return;
            case 9:
                ol8 ol8Var = (ol8) this.b;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                TLObject tLObject5 = (TLObject) this.c;
                TLMethod_messages_getAttachedStickers tLMethod_messages_getAttachedStickers = (TLMethod_messages_getAttachedStickers) this.d;
                ol8Var.V1 = 0;
                if (tL_error5 != null || !(tLObject5 instanceof Vector)) {
                    dk.c0(ol8Var.a, tL_error5, ol8Var.B1, tLMethod_messages_getAttachedStickers, new Object[0]);
                    ol8Var.dismiss();
                    return;
                }
                Vector vector = (Vector) tLObject5;
                if (vector.objects.isEmpty()) {
                    ol8Var.dismiss();
                    return;
                }
                if (vector.objects.size() == 1) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(0);
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    ol8Var.L1 = tL_inputStickerSetID;
                    TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                    tL_inputStickerSetID.id = stickerSet2.id;
                    tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                    ol8Var.H0();
                    return;
                }
                ArrayList arrayList5 = new ArrayList();
                ol8Var.M1 = arrayList5;
                arrayList5.addAll(vector.objects);
                ol8Var.i1.setLayoutParams(o6f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                ol8Var.m1.setVisibility(8);
                ol8Var.z1[0].setVisibility(8);
                ol8Var.j1.f();
                return;
            case 10:
                nhb nhbVar = (nhb) this.b;
                TLObject tLObject6 = (TLObject) this.c;
                cqc cqcVar = (cqc) this.d;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.e;
                nhbVar.i = false;
                if (tLObject6 instanceof TL_stories.TL_storyAlbum) {
                    shb a = shb.a((TL_stories.TL_storyAlbum) tLObject6);
                    nhbVar.h.add(a);
                    nhbVar.g(true);
                    cqcVar.a(a);
                    return;
                }
                if (tL_error6 == null || (T = LaunchActivity.T()) == null) {
                    c = 0;
                } else {
                    c = 0;
                    j41.b0(T).g0(tL_error6, false);
                }
                xw7 f3 = xw7.f(nhbVar.a);
                Object[] objArr = new Object[2];
                objArr[c] = Long.valueOf(nhbVar.b);
                objArr[1] = nhbVar;
                f3.k(xw7.p3, objArr);
                return;
            case 11:
                int i9 = 2;
                int i10 = 5;
                int i11 = 3;
                int i12 = 4;
                rhb rhbVar = (rhb) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                en7 en7Var = (en7) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                int i13 = rhbVar.f;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b2 = rhbVar.e;
                sb.append((int) b2);
                sb.append("{");
                long j6 = rhbVar.d;
                sb.append(j6);
                sb.append("} saveCache {");
                sb.append(yhb.k0(arrayList6));
                nu9.s("}", sb);
                try {
                    SQLiteDatabase sQLiteDatabase = en7Var.b;
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO profile_stories VALUES(?, ?, ?, ?, ?, ?)");
                    try {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("DELETE FROM profile_stories_albums_links WHERE dialog_id = " + j6 + " AND album_id = " + i13).stepThis().dispose();
                        sQLitePreparedStatement3 = sQLiteDatabase.executeFast("REPLACE INTO profile_stories_albums_links VALUES(?, ?, ?, ?)");
                        int i14 = 0;
                        while (i14 < arrayList6.size()) {
                            TL_stories.StoryItem storyItem = ((fc7) arrayList6.get(i14)).l;
                            if (storyItem == null) {
                                i2 = i10;
                                i3 = i12;
                            } else {
                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(storyItem.getObjectSize());
                                storyItem.serializeToStream(nativeByteBuffer);
                                executeFast.requery();
                                executeFast.bindLong(i5, j6);
                                int i15 = i5;
                                executeFast.bindInteger(i9, storyItem.id);
                                executeFast.bindByteBuffer(i11, nativeByteBuffer);
                                executeFast.bindInteger(i12, b2);
                                i2 = i10;
                                executeFast.bindInteger(i2, rhbVar.m.contains(Integer.valueOf(storyItem.id)) ? 1 : 0);
                                executeFast.bindInteger(6, arrayList7.indexOf(Integer.valueOf(storyItem.id)) + 1);
                                executeFast.step();
                                nativeByteBuffer.reuse();
                                sQLitePreparedStatement3.requery();
                                sQLitePreparedStatement3.bindLong(i15, j6);
                                sQLitePreparedStatement3.bindInteger(2, i13);
                                sQLitePreparedStatement3.bindInteger(3, storyItem.id);
                                i3 = 4;
                                sQLitePreparedStatement3.bindInteger(4, i14);
                                sQLitePreparedStatement3.step();
                            }
                            i14++;
                            i12 = i3;
                            i10 = i2;
                            i5 = 1;
                            i11 = 3;
                            i9 = 2;
                        }
                        if (executeFast != null) {
                            executeFast.dispose();
                        }
                        if (sQLitePreparedStatement3 != null) {
                            sQLitePreparedStatement3.dispose();
                        }
                        b = 1;
                    } catch (Throwable th) {
                        th = th;
                        sQLitePreparedStatement = sQLitePreparedStatement3;
                        b = 1;
                        sQLitePreparedStatement2 = executeFast;
                        try {
                            en7Var.p(th, b);
                            bm.g3(new ohb(rhbVar, b));
                            return;
                        } finally {
                            if (sQLitePreparedStatement2 != null) {
                                sQLitePreparedStatement2.dispose();
                            }
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    sQLitePreparedStatement = null;
                    b = 1;
                }
                bm.g3(new ohb(rhbVar, b));
                return;
            case 12:
                hkb hkbVar = (hkb) this.b;
                String str3 = (String) this.c;
                int[][] iArr = (int[][]) this.d;
                cqc cqcVar2 = (cqc) this.e;
                hkbVar.getClass();
                fsc fscVar = new fsc();
                fscVar.J = true;
                fscVar.Z = hkbVar.c1;
                fscVar.h = hkbVar.k0;
                fscVar.i = hkbVar.l0;
                fscVar.k = hkbVar.i0;
                fscVar.l = hkbVar.j0;
                File file = hkbVar.P0;
                fscVar.B = file == null ? null : file.getPath();
                File file2 = hkbVar.W0;
                fscVar.D = file2 == null ? null : file2.getPath();
                File file3 = hkbVar.X0;
                fscVar.E = file3 == null ? null : file3.getPath();
                File file4 = hkbVar.Y0;
                fscVar.F = file4 == null ? null : file4.getPath();
                int r = MediaController.r(fscVar.k, fscVar.l, fscVar.m, true);
                float f4 = 8.0f;
                if (!hkbVar.K || str3 == null || hkbVar.v()) {
                    i4 = 0;
                    File file5 = hkbVar.Z0;
                    if (file5 != null) {
                        fscVar.o = file5.getAbsolutePath();
                    } else {
                        fscVar.o = str3;
                    }
                    fscVar.I = true;
                    fscVar.L = hkbVar.S;
                    if (hkbVar.v()) {
                        int i16 = 0;
                        boolean z4 = false;
                        while (i16 < hkbVar.T.size()) {
                            hkb hkbVar2 = (hkb) hkbVar.T.get(i16);
                            if (hkbVar2.K) {
                                hkbVar2.k0 = Math.max(hkbVar2.k0, iArr[i16][1]);
                                hkbVar2.l0 = Math.max(hkbVar2.l0, iArr[i16][2]);
                                f2 = f4;
                                hkbVar2.h0 = Math.max(hkbVar2.h0, iArr[i16][4]);
                                z4 = true;
                            } else {
                                f2 = f4;
                            }
                            i16++;
                            f4 = f2;
                            z4 = z4;
                        }
                        f = f4;
                        ArrayList a2 = esc.a(hkbVar);
                        fscVar.M = a2;
                        if (z4) {
                            int size = a2.size();
                            esc escVar = null;
                            int i17 = 0;
                            long j7 = 0;
                            while (i17 < size) {
                                Object obj = a2.get(i17);
                                i17++;
                                esc escVar2 = (esc) obj;
                                if (escVar2.b) {
                                    long j8 = escVar2.o;
                                    if (j8 > j7) {
                                        escVar = escVar2;
                                        j7 = j8;
                                    }
                                }
                            }
                            if (escVar != null) {
                                float f5 = escVar.o;
                                float f6 = escVar.k;
                                float f7 = escVar.j;
                                long j9 = (long) ((f6 - f7) * f5);
                                hkbVar.h0 = j9;
                                fscVar.v = j9;
                                fscVar.r = j9;
                                j = -(escVar.f + ((long) (f7 * f5)));
                                escVar.f = j;
                                ArrayList arrayList8 = fscVar.M;
                                int size2 = arrayList8.size();
                                int i18 = 0;
                                while (i18 < size2) {
                                    Object obj2 = arrayList8.get(i18);
                                    i18++;
                                    esc escVar3 = (esc) obj2;
                                    if (escVar3.b && escVar3 != escVar) {
                                        escVar3.f += j;
                                    }
                                }
                                fscVar.a = -1L;
                                fscVar.b = -1L;
                                fscVar.t = true;
                                fscVar.j = -1;
                                fscVar.u = 1.0f;
                                fscVar.m = -1;
                                fscVar.n = 30;
                                fscVar.q = (long) (((hkbVar.h0 / 1000.0f) * r) / f);
                                fscVar.A = null;
                            }
                        } else {
                            long j10 = hkbVar.S0;
                            hkbVar.h0 = j10;
                            fscVar.v = j10;
                            fscVar.r = j10;
                        }
                    } else {
                        f = 8.0f;
                        if (hkbVar.o0 != null) {
                            long j11 = (long) ((hkbVar.t0 - hkbVar.s0) * hkbVar.q0);
                            hkbVar.h0 = j11;
                            fscVar.v = j11;
                            fscVar.r = j11;
                        } else if (hkbVar.y != null) {
                            long j12 = (long) ((hkbVar.F - hkbVar.E) * hkbVar.C);
                            hkbVar.h0 = j12;
                            fscVar.v = j12;
                            fscVar.r = j12;
                        } else {
                            long j13 = hkbVar.S0;
                            hkbVar.h0 = j13;
                            fscVar.v = j13;
                            fscVar.r = j13;
                        }
                    }
                    j = 0;
                    fscVar.a = -1L;
                    fscVar.b = -1L;
                    fscVar.t = true;
                    fscVar.j = -1;
                    fscVar.u = 1.0f;
                    fscVar.m = -1;
                    fscVar.n = 30;
                    fscVar.q = (long) (((hkbVar.h0 / 1000.0f) * r) / f);
                    fscVar.A = null;
                } else {
                    fscVar.o = str3;
                    fscVar.I = false;
                    i4 = 0;
                    fscVar.n = Math.min(59, iArr[0][7]);
                    int B = MediaController.B(str3);
                    if (B == -1) {
                        B = iArr[0][3];
                    }
                    fscVar.j = B;
                    if (B >= 1000000 || (arrayList = hkbVar.T0) == null || arrayList.isEmpty()) {
                        int i19 = fscVar.j;
                        if (i19 < 500000) {
                            fscVar.m = 2500000;
                            fscVar.j = -1;
                        } else {
                            fscVar.m = Utilities.j(i19, 3000000, 500000);
                        }
                    } else {
                        fscVar.m = 2000000;
                        fscVar.j = -1;
                    }
                    StringBuilder sb2 = new StringBuilder("story bitrate, original = ");
                    sb2.append(fscVar.j);
                    sb2.append(" => ");
                    o40.q(fscVar.m, sb2);
                    int i20 = iArr[0][4];
                    long j14 = i20;
                    hkbVar.h0 = j14;
                    fscVar.v = j14 * 1000;
                    float f8 = j14;
                    long j15 = ((long) (hkbVar.Z * f8)) * 1000;
                    fscVar.a = j15;
                    long j16 = ((long) (hkbVar.a0 * f8)) * 1000;
                    fscVar.b = j16;
                    fscVar.r = j16 - j15;
                    fscVar.u = hkbVar.P;
                    fscVar.t = hkbVar.Y;
                    fscVar.q = (long) ho4.A(i20 / 1000.0f, r, 8.0f, r2[5]);
                    fscVar.q = Math.max(hkbVar.L.length(), fscVar.q);
                    fscVar.A = hkbVar.a1;
                    File file6 = hkbVar.Q0;
                    fscVar.C = file6 != null ? file6.getPath() : null;
                    j = 0;
                }
                fscVar.R = hkbVar.a;
                fscVar.T = hkbVar.z0;
                fscVar.S = hkbVar.y0;
                fscVar.c = -1L;
                ov6 ov6Var2 = hkbVar.m0;
                if (ov6Var2 != null) {
                    ov6Var = ov6Var2.clone();
                    fscVar.H = ov6Var;
                } else {
                    ov6Var = new ov6();
                    fscVar.H = ov6Var;
                }
                ov6Var.B = new Matrix();
                fscVar.H.B.set(hkbVar.n0);
                fscVar.G = hkbVar.T0;
                fscVar.P = Integer.valueOf(hkbVar.A0);
                fscVar.Q = Integer.valueOf(hkbVar.B0);
                fscVar.U = true;
                fscVar.K = hkbVar.d1;
                fscVar.a0.clear();
                if (hkbVar.v() && !hkbVar.Y) {
                    ArrayList arrayList9 = fscVar.M;
                    int size3 = arrayList9.size();
                    int i21 = i4;
                    while (i21 < size3) {
                        Object obj3 = arrayList9.get(i21);
                        i21++;
                        esc escVar4 = (esc) obj3;
                        if (escVar4.b && escVar4.e > 0.0f && !escVar4.c) {
                            MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo = new MediaCodecVideoConvertor.MixedSoundInfo(escVar4.d);
                            mixedSoundInfo.volume = escVar4.e;
                            float f9 = escVar4.j;
                            float f10 = escVar4.o;
                            mixedSoundInfo.audioOffset = ((long) (f9 * f10)) * 1000;
                            mixedSoundInfo.startTime = escVar4.f * 1000;
                            mixedSoundInfo.duration = ((long) ((escVar4.k - f9) * f10)) * 1000;
                            fscVar.a0.add(mixedSoundInfo);
                        }
                    }
                }
                File file7 = hkbVar.o0;
                if (file7 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo2 = new MediaCodecVideoConvertor.MixedSoundInfo(file7.getAbsolutePath());
                    mixedSoundInfo2.volume = hkbVar.u0;
                    float f11 = hkbVar.s0;
                    float f12 = hkbVar.q0;
                    long j17 = ((long) (f11 * f12)) * 1000;
                    mixedSoundInfo2.audioOffset = j17;
                    if (hkbVar.K) {
                        long j18 = ((long) (hkbVar.r0 - (hkbVar.Z * hkbVar.h0))) * 1000;
                        mixedSoundInfo2.startTime = j18;
                        j5 = j18;
                        j4 = 0;
                    } else {
                        j4 = 0;
                        mixedSoundInfo2.startTime = 0L;
                        j5 = 0;
                    }
                    long j19 = j5 + j;
                    mixedSoundInfo2.startTime = j19;
                    if (j19 < j4) {
                        mixedSoundInfo2.audioOffset = j17 - j19;
                        mixedSoundInfo2.startTime = j4;
                    }
                    mixedSoundInfo2.duration = ((long) ((hkbVar.t0 - f11) * f12)) * 1000;
                    fscVar.a0.add(mixedSoundInfo2);
                }
                String str4 = hkbVar.y;
                if (str4 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo3 = new MediaCodecVideoConvertor.MixedSoundInfo(str4);
                    mixedSoundInfo3.volume = hkbVar.G;
                    float f13 = hkbVar.E;
                    float f14 = hkbVar.C;
                    long j20 = ((long) (f13 * f14)) * 1000;
                    mixedSoundInfo3.audioOffset = j20;
                    if (hkbVar.K) {
                        long j21 = ((long) (hkbVar.D - (hkbVar.Z * hkbVar.h0))) * 1000;
                        mixedSoundInfo3.startTime = j21;
                        j3 = j21;
                        j2 = 0;
                    } else {
                        j2 = 0;
                        mixedSoundInfo3.startTime = 0L;
                        j3 = 0;
                    }
                    long j22 = j3 + j;
                    mixedSoundInfo3.startTime = j22;
                    if (j22 < j2) {
                        mixedSoundInfo3.audioOffset = j20 - j22;
                        mixedSoundInfo3.startTime = j2;
                    }
                    mixedSoundInfo3.duration = ((long) ((hkbVar.F - f13) * f14)) * 1000;
                    fscVar.a0.add(mixedSoundInfo3);
                }
                cqcVar2.a(fscVar);
                return;
            case 13:
                cxb cxbVar = (cxb) this.b;
                de deVar = (de) this.d;
                TLObject tLObject7 = (TLObject) this.c;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.e;
                try {
                    deVar.dismiss();
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
                if (tLObject7 instanceof TLRPC.TL_boolTrue) {
                    pk7.u1(cxbVar.e).M3(0);
                    return;
                }
                if (tL_error7 == null || tL_error7.code != -1000) {
                    String M0 = wi6.M0(2131751061, null);
                    if (tL_error7 != null) {
                        StringBuilder m2 = o40.m(M0, "\n");
                        m2.append(tL_error7.text);
                        M0 = m2.toString();
                    }
                    AlertDialog$Builder alertDialog$Builder2 = new AlertDialog$Builder(cxbVar.getContext());
                    String M02 = wi6.M0(R.string.AppName, null);
                    de deVar2 = alertDialog$Builder2.a;
                    deVar2.S = M02;
                    deVar2.U = M0;
                    o40.v(null, 2131747424, alertDialog$Builder2, null);
                    return;
                }
                return;
            case 14:
                TLObject tLObject8 = (TLObject) this.c;
                n0c n0cVar = (n0c) this.b;
                o0c o0cVar = (o0c) this.d;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.e;
                p0c.A--;
                if (tLObject8 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme2 = (TLRPC.TL_theme) tLObject8;
                    TLRPC.ThemeSettings themeSettings = tL_theme2.settings.size() > 0 ? tL_theme2.settings.get(0) : null;
                    if (n0cVar == null || themeSettings == null) {
                        TLRPC.Document document = tL_theme2.document;
                        if (document != null && document.id != tL_theme.document.id) {
                            if (n0cVar != null) {
                                n0cVar.r = tL_theme2;
                            } else {
                                o0cVar.G = tL_theme2;
                                o0cVar.H = false;
                                o0cVar.h0 = null;
                                o0cVar.i0 = null;
                                xw7.f(o0cVar.F).a(o0cVar, xw7.a2);
                                xw7.f(o0cVar.F).a(o0cVar, xw7.b2);
                                uf4 I = uf4.I(o0cVar.F);
                                TLRPC.TL_theme tL_theme3 = o0cVar.G;
                                I.a0(tL_theme3.document, tL_theme3, 1, 1);
                            }
                        }
                    } else {
                        if (o0c.a(n0cVar, themeSettings)) {
                            z = false;
                        } else {
                            o0c.g(n0cVar, themeSettings);
                            o0c o0cVar2 = p0c.I;
                            if (o0cVar2 == o0cVar && o0cVar2.Z == n0cVar.a) {
                                p0c.r1(false, false);
                                p0c.H(a.b, false);
                                o0c o0cVar3 = p0c.I;
                                p0c.J1(o0cVar3, p0c.J == o0cVar3, -1, null);
                            }
                            z = true;
                        }
                        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                        n0cVar.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                        z2 = z;
                    }
                    if (p0c.A != 0) {
                        p0c.B = (int) (System.currentTimeMillis() / 1000);
                        p0c.w1(z2, false);
                        return;
                    }
                    return;
                }
                z2 = false;
                if (p0c.A != 0) {
                }
                break;
            case 15:
                ((r71) this.b).a(p0c.S0((File) this.c, (String) this.d, (String[]) this.e));
                return;
            case 16:
                a();
                return;
            case 17:
                qgc qgcVar = (qgc) this.b;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.e;
                TLObject tLObject9 = (TLObject) this.c;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.d;
                agc agcVar = qgcVar.u1;
                pgc pgcVar = qgcVar.D1;
                qgcVar.h1 = null;
                if (tL_error8 != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error8.text)) {
                    qgcVar.Q0();
                    return;
                }
                if (tLObject9 instanceof TLRPC.TL_messages_translateResult) {
                    TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject9;
                    if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                        qgcVar.K1 = false;
                        TLRPC.TL_textWithEntities I0 = qgc.I0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(I0.text);
                        fc7.b(valueOf, I0.entities, false, true, false, false, 0);
                        qgcVar.v1.setText(qgcVar.J0(valueOf));
                        pgcVar.D(agcVar);
                        return;
                    }
                }
                if (qgcVar.K1) {
                    qgcVar.dismiss();
                    xw7.e().k(xw7.X4, 1, wi6.M0(2131743423, null));
                    return;
                }
                m0c.x(null, 2131743423, new j41((FrameLayout) qgcVar.b, qgcVar.H0), null);
                lgc lgcVar = qgcVar.s1.e;
                String str5 = qgcVar.r1;
                qgcVar.q1 = str5;
                lgcVar.setText(qgc.G0(str5, null, null));
                pgcVar.D(agcVar);
                return;
            case 18:
                b();
                return;
            case 19:
                c();
                return;
            case 20:
                ((TwoStepVerificationActivity) this.b).p0((byte[]) this.d, (TLObject) this.c, (byte[]) this.e);
                return;
            case 21:
                d();
                return;
            case 22:
                e();
                return;
            case 23:
                f();
                return;
            case 24:
                g();
                return;
            case 25:
                h();
                return;
            case 26:
                i();
                return;
            case 27:
                j();
                return;
            case 28:
                k();
                return;
            default:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$47((TLObject) this.c, (TL_phone.PhoneCall) this.d, (TLMethod_phone_exportGroupCallInvite) this.e);
                return;
        }
    }

    public /* synthetic */ x3b(tw7 tw7Var, TLRPC.TL_error tL_error, TLObject tLObject, Object obj, byte b) {
        this.a = b;
        this.b = tw7Var;
        this.e = tL_error;
        this.c = tLObject;
        this.d = obj;
    }

    public /* synthetic */ x3b(byte b, Object obj, Object obj2, Object obj3, TLObject tLObject) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
        this.e = obj3;
    }

    public /* synthetic */ x3b(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 26;
        this.c = tLObject;
        this.e = tL_error;
        this.b = context;
        this.d = runnable;
    }

    public /* synthetic */ x3b(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ x3b(TLObject tLObject, n0c n0cVar, o0c o0cVar, TLRPC.TL_theme tL_theme) {
        this.a = (byte) 14;
        this.c = tLObject;
        this.b = n0cVar;
        this.d = o0cVar;
        this.e = tL_theme;
    }
}
