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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x1b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ x1b(n3b n3bVar, TL_stars.StarGift starGift, ArrayList arrayList, Runnable runnable) {
        this.a = (byte) 2;
        this.b = n3bVar;
        this.e = starGift;
        this.d = arrayList;
        this.c = runnable;
    }

    private final void a() {
        int i;
        u7c u7cVar = (u7c) this.b;
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.d;
        de deVar = (de) this.e;
        y7c y7cVar = u7cVar.a;
        if (tLObject != null) {
            TLRPC.Updates updates = (TLRPC.Updates) tLObject;
            for (int i2 = 0; i2 < updates.updates.size(); i2++) {
                if (updates.updates.get(i2) instanceof TL_update.TL_updateMessageID) {
                    TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) updates.updates.get(i2);
                    TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
                    tL_messageActionTopicCreate.title = str;
                    TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                    tL_messageService.action = tL_messageActionTopicCreate;
                    tL_messageService.peer_id = y7cVar.getMessagesController().y1(y7cVar.a);
                    tL_messageService.dialog_id = y7cVar.a;
                    tL_messageService.id = tL_updateMessageID.id;
                    tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                    ArrayList arrayList = new ArrayList();
                    i = ((e) y7cVar).currentAccount;
                    arrayList.add(new xa7(i, tL_messageService, false, false));
                    TLRPC.Chat M0 = y7cVar.getMessagesController().M0(Long.valueOf(-y7cVar.a));
                    TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                    tL_forumTopic.id = tL_updateMessageID.id;
                    long j = y7cVar.b;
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
                    tL_forumTopic.from_id = y7cVar.getMessagesController().y1(y7cVar.getUserConfig().n);
                    tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                    tL_forumTopic.icon_color = y7cVar.F;
                    gw1 gw1Var = y7cVar.E;
                    if (gw1Var != null) {
                        gw1Var.db();
                        gw1Var.hb();
                        gw1Var.Nb(arrayList, M0, tL_messageService.id, 1, 1, tL_forumTopic);
                        gw1Var.c = true;
                        gw1Var.M6();
                        gw1Var.xd(true);
                        gw1Var.p1.n(true);
                        gw1Var.Dd();
                        gw1Var.g2.setCurrentTopic(gw1Var.c());
                        gw1Var.Ad(true);
                        gw1Var.Oc(true);
                        gw1Var.A7(true);
                        gw1Var.G4(true, true);
                        gw1Var.Wa();
                        y7cVar.getMessagesController().j4.q(y7cVar.a, tL_forumTopic, true);
                        y7cVar.finishFragment();
                    } else {
                        Bundle bundle = new Bundle();
                        bundle.putLong("chat_id", -y7cVar.a);
                        bundle.putInt("message_id", 1);
                        bundle.putInt("unread_count", 0);
                        bundle.putBoolean("historyPreloaded", false);
                        gw1 gw1Var2 = new gw1(bundle);
                        gw1Var2.Nb(arrayList, M0, tL_messageService.id, 1, 1, tL_forumTopic);
                        gw1Var2.c = true;
                        y7cVar.getMessagesController().j4.q(y7cVar.a, tL_forumTopic, true);
                        y7cVar.presentFragment(gw1Var2);
                    }
                }
            }
        }
        deVar.dismiss();
    }

    private final void b() {
        mhc mhcVar = (mhc) this.b;
        TLObject tLObject = (TLObject) this.c;
        String str = (String) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            mhcVar.e0(new zrb((Object) mhcVar, (Object) str, (byte) 25));
            return;
        }
        if (tL_error == null || tL_error.text.startsWith("CODE_INVALID")) {
            mhcVar.z0();
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            mhcVar.H0(fi6.M0(2131743489, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            mhcVar.H0(fi6.M0(2131743489, null), fi6.a0("FloodWaitTime", null, 2131750640, intValue < 60 ? fi6.G(intValue, "Seconds", new Object[0]) : fi6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    private final void c() {
        sic sicVar = (sic) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        HashSet hashSet = (HashSet) this.c;
        ArrayList arrayList2 = (ArrayList) this.e;
        int i = sicVar.a;
        ij7.s1(i).k4(arrayList, true);
        ArrayList arrayList3 = sicVar.b;
        boolean isEmpty = arrayList3.isEmpty();
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            ric ricVar = (ric) arrayList3.get(i2);
            if (ricVar == null || ricVar.a() <= 0 || hashSet.contains(Long.valueOf(ricVar.b))) {
                arrayList3.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList3.addAll(arrayList2);
        boolean isEmpty2 = arrayList3.isEmpty();
        sicVar.c = true;
        sicVar.d = false;
        if (isEmpty != isEmpty2) {
            ov7.f(i).k(ov7.g3, new Object[0]);
        }
        sicVar.e();
        if (sicVar.e) {
            sicVar.e = false;
            sicVar.d();
        }
    }

    private final void d() {
        String e;
        BufferedWriter bufferedWriter;
        it2 it2Var = (it2) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        dm7 dm7Var = (dm7) it2Var.a;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) it2Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            dm7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            dm7Var.h(str, map, false);
        }
        if (list.isEmpty()) {
            return;
        }
        File b = dm7Var.a.b(str, "rollouts-state");
        if (list.isEmpty()) {
            dm7.g(b, "Rollout state is empty for session: " + str);
            return;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                e = dm7.e(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), dm7.b));
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            bufferedWriter.write(e);
            bufferedWriter.flush();
            up2.b(bufferedWriter, "Failed to close rollouts state file.");
        } catch (Exception e3) {
            e = e3;
            bufferedWriter2 = bufferedWriter;
            Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
            dm7.f(b);
            up2.b(bufferedWriter2, "Failed to close rollouts state file.");
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            up2.b(bufferedWriter2, "Failed to close rollouts state file.");
            throw th;
        }
    }

    private final void e() {
        e Q;
        jlc jlcVar = (jlc) this.b;
        String str = (String) this.c;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
        TLObject tLObject = (TLObject) this.e;
        int i = jlcVar.a;
        ArrayList arrayList = (ArrayList) jlcVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error == null) {
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                ij7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
                ij7.s1(i).d4(tL_contacts_resolvedPeer.chats, false);
                wl7.a0(i).p1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                long C1 = xa7.C1(tL_contacts_resolvedPeer.peer);
                jlcVar.b.put(str, new ilc(C1));
                while (i2 < arrayList.size()) {
                    ((qmc) arrayList.get(i2)).a(Long.valueOf(C1));
                    i2++;
                }
                return;
            }
            String str2 = tL_error.text;
            if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                while (i2 < arrayList.size()) {
                    ((qmc) arrayList.get(i2)).a(Long.MAX_VALUE);
                    i2++;
                }
                return;
            }
            while (i2 < arrayList.size()) {
                ((qmc) arrayList.get(i2)).a(null);
                i2++;
            }
            String str3 = tL_error.text;
            if (str3 == null || !str3.contains("FLOOD_WAIT") || (Q = LaunchActivity.Q()) == null) {
                return;
            }
            c4c.x(null, 2131750641, m41.b0(Q), null);
        }
    }

    private final void f() {
        VoIPPreNotificationService.lambda$acknowledge$2((TLObject) this.b, (TLRPC.TL_error) this.c, (Context) this.d, (Runnable) this.e);
    }

    private final void g() {
        ((VoIPService) this.b).lambda$startGroupCheckShortpoll$66((TLRPC.TL_error) this.c, (TLObject) this.d, (TL_phone.checkGroupCall) this.e);
    }

    private final void h() {
        ((VoIPService) this.b).lambda$startConferenceGroupCall$34((TLObject) this.c, (k5) this.d, (TLRPC.TL_error) this.e);
    }

    private final void i() {
        ((VoIPService) this.b).lambda$startOutgoingCall$9((TLRPC.TL_error) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0783 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:294:0x0788 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v33 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        TLRPC.StickerSet stickerSet;
        char c;
        e S;
        boolean z;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement sQLitePreparedStatement2;
        byte b;
        int i2;
        int i3;
        float f;
        long j;
        float f2;
        iu6 iu6Var;
        long j2;
        long j3;
        long j4;
        long j5;
        ArrayList arrayList;
        boolean z2;
        TLRPC.WallPaperSettings wallPaperSettings;
        switch (this.a) {
            case 0:
                p4b p4bVar = (p4b) this.b;
                xa7 xa7Var = (xa7) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.e;
                p4bVar.j3 = true;
                p4bVar.h2(xa7Var, null);
                p4bVar.w2(0, true, null);
                on4 on4Var = p4bVar.R1;
                if (on4Var != null) {
                    on4Var.c(true);
                }
                a7b.v(p4bVar.a, false).L();
                r6b D = a7b.v(p4bVar.a, false).D(wkc.h(p4bVar.a).e(), false);
                if (D != null) {
                    D.m(arrayList2, starGift);
                    return;
                }
                return;
            case 1:
                p4b p4bVar2 = (p4b) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.e;
                if (tL_error != null || !(tLObject instanceof TLRPC.Updates)) {
                    p4bVar2.j().g0(tL_error, false);
                    return;
                }
                p4bVar2.l2 = true;
                p4bVar2.q3 = null;
                byte b2 = 13;
                p4bVar2.X0(inputSavedStarGift, (TLRPC.Updates) tLObject, new x0b(p4bVar2, b2));
                Utilities.d.b(new hra(p4bVar2, tLObject, b2));
                return;
            case 2:
                n3b n3bVar = (n3b) this.b;
                TL_stars.StarGift starGift2 = (TL_stars.StarGift) this.e;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable = (Runnable) this.c;
                jo joVar = n3bVar.I;
                n3bVar.j0 = false;
                if (starGift2 != null) {
                    bm.f3(runnable);
                    return;
                }
                db9 db9Var = n3bVar.n0;
                if (db9Var != null) {
                    db9Var.d();
                    bm.g3(new dxa((byte) 3), 750L);
                }
                n3bVar.R.animate().alpha(0.0f).start();
                n3bVar.T.animate().alpha(1.0f).start();
                n3bVar.H.animate().alpha(1.0f).start();
                n3bVar.S.animate().alpha(0.0f).start();
                n3bVar.Q.animate().alpha(1.0f).start();
                n3bVar.N.setText(bm.V2(fi6.G(arrayList3.size(), "GiftCraftFailedText", new Object[0])));
                joVar.setText(fi6.M0(2131749732, null));
                joVar.setTranslationY(bm.M(6.0f));
                n3bVar.J.setAlpha(0.0f);
                if (n3bVar.P != null) {
                    int i4 = 0;
                    while (true) {
                        h35[] h35VarArr = n3bVar.P;
                        if (i4 < h35VarArr.length) {
                            bm.E2(h35VarArr[i4]);
                            i4++;
                        } else {
                            n3bVar.P = null;
                        }
                    }
                }
                n3bVar.P = new h35[arrayList3.size()];
                int i5 = 0;
                while (i5 < arrayList3.size()) {
                    TL_stars.StarGift starGift3 = (TL_stars.StarGift) arrayList3.get(i5);
                    h35 h35Var = new h35(n3bVar.a0, n3bVar.a, n3bVar.getContext());
                    h35Var.h(starGift3, false, false, false, false, true);
                    h35Var.y.setVisibility(8);
                    h35Var.setRibbonColor(-3065286);
                    mf0 mf0Var = h35Var.E;
                    FrameLayout.LayoutParams e = x2f.e(42, 42, 17);
                    h35Var.F = e;
                    mf0Var.setLayoutParams(e);
                    int i6 = i5 + 1;
                    boolean z3 = i6 >= arrayList3.size();
                    LinearLayout linearLayout = n3bVar.O;
                    n3bVar.P[i5] = h35Var;
                    linearLayout.addView(h35Var, x2f.q(74, 74, 0.0f, 51, 0, 0, z3 ? 0 : 6, 0));
                    i5 = i6;
                }
                return;
            case 3:
                abb abbVar = (abb) this.b;
                am1 am1Var = (am1) this.c;
                String str = (String) this.d;
                obb obbVar = (obb) this.e;
                pbb pbbVar = abbVar.x;
                if (am1Var != null) {
                    pbbVar.V.o(str, am1Var);
                    if (!obbVar.b && (i = obbVar.a) >= 0) {
                        View m = pbbVar.U.m(i);
                        if (m instanceof abb) {
                            abbVar.r.e = am1Var;
                            abb abbVar2 = (abb) m;
                            abbVar2.b.u0.d(false, false);
                            abbVar2.g(false);
                        }
                    }
                }
                pbbVar.d0();
                return;
            case 4:
                bbb bbbVar = (bbb) this.b;
                am1 am1Var2 = (am1) this.c;
                String str2 = (String) this.d;
                imc imcVar = (imc) this.e;
                bbbVar.k = false;
                bbbVar.d = am1Var2;
                bbbVar.g = str2;
                zab zabVar = (zab) imcVar.run();
                if (zabVar != null) {
                    zabVar.e(bbbVar, true);
                    return;
                }
                return;
            case 5:
                fdb fdbVar = (fdb) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ddb ddbVar = (ddb) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                if (!(tLObject2 instanceof TLRPC.TL_messageMediaDocument)) {
                    fdbVar.i();
                    fdbVar.n(tL_error2);
                    return;
                } else {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject2;
                    ddbVar.e = my6.c0(tL_messageMediaDocument.document, ddbVar.c);
                    ddbVar.f = tL_messageMediaDocument;
                    fdbVar.b();
                    return;
                }
            case 6:
                fdb fdbVar2 = (fdb) this.b;
                ArrayList arrayList4 = (ArrayList) this.d;
                ri8 ri8Var = (ri8) this.c;
                cdb cdbVar = (cdb) this.e;
                fdbVar2.H = true;
                fdbVar2.I = (cdb[]) arrayList4.toArray(new cdb[0]);
                ri8Var.a(cdbVar);
                return;
            case 7:
                sj8 sj8Var = (sj8) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) this.e;
                sj8Var.V1 = 0;
                if (tL_error3 != null || !(tLObject3 instanceof Vector)) {
                    dk.c0(sj8Var.a, tL_error3, sj8Var.B1, tL_messages_getAttachedStickers, new Object[0]);
                    sj8Var.dismiss();
                    return;
                }
                Vector vector = (Vector) tLObject3;
                if (vector.objects.isEmpty()) {
                    sj8Var.dismiss();
                    return;
                }
                if (vector.objects.size() == 1) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(0);
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    sj8Var.L1 = tL_inputStickerSetID;
                    TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                    tL_inputStickerSetID.id = stickerSet2.id;
                    tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                    sj8Var.G0();
                    return;
                }
                ArrayList arrayList5 = new ArrayList();
                sj8Var.M1 = arrayList5;
                arrayList5.addAll(vector.objects);
                sj8Var.i1.setLayoutParams(x2f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                sj8Var.m1.setVisibility(8);
                sj8Var.z1[0].setVisibility(8);
                sj8Var.j1.f();
                return;
            case 8:
                meb mebVar = (meb) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                my6 my6Var = (my6) this.e;
                mebVar.V1 = 0;
                if (tL_error4 != null) {
                    mebVar.dismiss();
                    e eVar = mebVar.B1;
                    if (eVar != null) {
                        c4c.x(null, 2131754378, m41.b0(eVar), null);
                        return;
                    }
                    return;
                }
                zk8 zk8Var = new zk8(mebVar, (byte) 3);
                zk8Var.addTarget(mebVar.b);
                TransitionManager.beginDelayedTransition(mebVar.c, zk8Var);
                mebVar.n1.setVisibility(0);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject4;
                mebVar.I1 = tL_messages_stickerSet;
                my6Var.M1(tL_messages_stickerSet, false);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = mebVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents.isEmpty()) {
                    mebVar.dismiss();
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = mebVar.I1;
                mebVar.X1 = (tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || stickerSet.masks) ? false : true;
                mebVar.y0();
                my6Var.s1(mebVar.I1);
                mebVar.Q0();
                mebVar.O0();
                mebVar.N0();
                mebVar.j1.f();
                return;
            case 9:
                nfb nfbVar = (nfb) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                qmc qmcVar = (qmc) this.d;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.e;
                nfbVar.i = false;
                if (tLObject5 instanceof TL_stories.TL_storyAlbum) {
                    sfb a = sfb.a((TL_stories.TL_storyAlbum) tLObject5);
                    nfbVar.h.add(a);
                    nfbVar.g(true);
                    qmcVar.a(a);
                    return;
                }
                if (tL_error5 == null || (S = LaunchActivity.S()) == null) {
                    c = 0;
                } else {
                    c = 0;
                    m41.b0(S).g0(tL_error5, false);
                }
                ov7 f3 = ov7.f(nfbVar.a);
                Object[] objArr = new Object[2];
                objArr[c] = Long.valueOf(nfbVar.b);
                objArr[1] = nfbVar;
                f3.k(ov7.m3, objArr);
                return;
            case 10:
                int i7 = 2;
                int i8 = 5;
                int i9 = 3;
                int i10 = 4;
                rfb rfbVar = (rfb) this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                wl7 wl7Var = (wl7) this.c;
                ArrayList arrayList7 = (ArrayList) this.e;
                int i11 = rfbVar.f;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b3 = rfbVar.e;
                sb.append((int) b3);
                sb.append("{");
                long j6 = rfbVar.d;
                sb.append(j6);
                sb.append("} saveCache {");
                sb.append(yfb.k0(arrayList6));
                ms9.r("}", sb);
                try {
                    SQLiteDatabase sQLiteDatabase = wl7Var.b;
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO profile_stories VALUES(?, ?, ?, ?, ?, ?)");
                    try {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("DELETE FROM profile_stories_albums_links WHERE dialog_id = " + j6 + " AND album_id = " + i11).stepThis().dispose();
                        SQLitePreparedStatement executeFast2 = sQLiteDatabase.executeFast("REPLACE INTO profile_stories_albums_links VALUES(?, ?, ?, ?)");
                        int i12 = 0;
                        while (i12 < arrayList6.size()) {
                            try {
                                TL_stories.StoryItem storyItem = ((xa7) arrayList6.get(i12)).l;
                                if (storyItem == null) {
                                    i2 = i10;
                                } else {
                                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(storyItem.getObjectSize());
                                    storyItem.serializeToStream(nativeByteBuffer);
                                    executeFast.requery();
                                    executeFast.bindLong(1, j6);
                                    executeFast.bindInteger(i7, storyItem.id);
                                    executeFast.bindByteBuffer(i9, nativeByteBuffer);
                                    executeFast.bindInteger(i10, b3);
                                    executeFast.bindInteger(i8, rfbVar.m.contains(Integer.valueOf(storyItem.id)) ? 1 : 0);
                                    executeFast.bindInteger(6, arrayList7.indexOf(Integer.valueOf(storyItem.id)) + 1);
                                    executeFast.step();
                                    nativeByteBuffer.reuse();
                                    executeFast2.requery();
                                    executeFast2.bindLong(1, j6);
                                    executeFast2.bindInteger(2, i11);
                                    executeFast2.bindInteger(3, storyItem.id);
                                    i2 = 4;
                                    executeFast2.bindInteger(4, i12);
                                    executeFast2.step();
                                }
                                i12++;
                                i10 = i2;
                                i8 = 5;
                                i9 = 3;
                                i7 = 2;
                            } catch (Throwable th) {
                                th = th;
                                sQLitePreparedStatement2 = executeFast2;
                                b = 1;
                                sQLitePreparedStatement = executeFast;
                                try {
                                    wl7Var.p(th, b);
                                    bm.f3(new ofb(rfbVar, b));
                                    return;
                                } finally {
                                    if (sQLitePreparedStatement != null) {
                                        sQLitePreparedStatement.dispose();
                                    }
                                    if (sQLitePreparedStatement2 != null) {
                                        sQLitePreparedStatement2.dispose();
                                    }
                                }
                            }
                        }
                        if (executeFast != null) {
                            executeFast.dispose();
                        }
                        if (executeFast2 != null) {
                            executeFast2.dispose();
                        }
                        b = 1;
                    } catch (Throwable th2) {
                        th = th2;
                        sQLitePreparedStatement = executeFast;
                        z = true;
                        sQLitePreparedStatement2 = null;
                        b = z;
                        wl7Var.p(th, b);
                        bm.f3(new ofb(rfbVar, b));
                        return;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    z = true;
                    sQLitePreparedStatement = null;
                }
                bm.f3(new ofb(rfbVar, b));
                return;
            case 11:
                whb whbVar = (whb) this.b;
                String str3 = (String) this.c;
                int[][] iArr = (int[][]) this.d;
                qmc qmcVar2 = (qmc) this.e;
                whbVar.getClass();
                qoc qocVar = new qoc();
                qocVar.J = true;
                qocVar.Z = whbVar.c1;
                qocVar.h = whbVar.k0;
                qocVar.i = whbVar.l0;
                qocVar.k = whbVar.i0;
                qocVar.l = whbVar.j0;
                File file = whbVar.P0;
                qocVar.B = file == null ? null : file.getPath();
                File file2 = whbVar.W0;
                qocVar.D = file2 == null ? null : file2.getPath();
                File file3 = whbVar.X0;
                qocVar.E = file3 == null ? null : file3.getPath();
                File file4 = whbVar.Y0;
                qocVar.F = file4 == null ? null : file4.getPath();
                int r = MediaController.r(qocVar.k, qocVar.l, qocVar.m, true);
                float f4 = 8.0f;
                if (!whbVar.K || str3 == null || whbVar.v()) {
                    i3 = 0;
                    File file5 = whbVar.Z0;
                    if (file5 != null) {
                        qocVar.o = file5.getAbsolutePath();
                    } else {
                        qocVar.o = str3;
                    }
                    qocVar.I = true;
                    qocVar.L = whbVar.S;
                    if (whbVar.v()) {
                        int i13 = 0;
                        boolean z4 = false;
                        while (i13 < whbVar.T.size()) {
                            whb whbVar2 = (whb) whbVar.T.get(i13);
                            if (whbVar2.K) {
                                whbVar2.k0 = Math.max(whbVar2.k0, iArr[i13][1]);
                                whbVar2.l0 = Math.max(whbVar2.l0, iArr[i13][2]);
                                f2 = f4;
                                whbVar2.h0 = Math.max(whbVar2.h0, iArr[i13][4]);
                                z4 = true;
                            } else {
                                f2 = f4;
                            }
                            i13++;
                            f4 = f2;
                            z4 = z4;
                        }
                        f = f4;
                        ArrayList a2 = poc.a(whbVar);
                        qocVar.M = a2;
                        if (z4) {
                            int size = a2.size();
                            poc pocVar = null;
                            int i14 = 0;
                            long j7 = 0;
                            while (i14 < size) {
                                Object obj = a2.get(i14);
                                i14++;
                                poc pocVar2 = (poc) obj;
                                if (pocVar2.b) {
                                    long j8 = pocVar2.o;
                                    if (j8 > j7) {
                                        pocVar = pocVar2;
                                        j7 = j8;
                                    }
                                }
                            }
                            if (pocVar != null) {
                                float f5 = pocVar.o;
                                float f6 = pocVar.k;
                                float f7 = pocVar.j;
                                long j9 = (long) ((f6 - f7) * f5);
                                whbVar.h0 = j9;
                                qocVar.v = j9;
                                qocVar.r = j9;
                                j = -(pocVar.f + ((long) (f7 * f5)));
                                pocVar.f = j;
                                ArrayList arrayList8 = qocVar.M;
                                int size2 = arrayList8.size();
                                int i15 = 0;
                                while (i15 < size2) {
                                    Object obj2 = arrayList8.get(i15);
                                    i15++;
                                    poc pocVar3 = (poc) obj2;
                                    if (pocVar3.b && pocVar3 != pocVar) {
                                        pocVar3.f += j;
                                    }
                                }
                                qocVar.a = -1L;
                                qocVar.b = -1L;
                                qocVar.t = true;
                                qocVar.j = -1;
                                qocVar.u = 1.0f;
                                qocVar.m = -1;
                                qocVar.n = 30;
                                qocVar.q = (long) (((whbVar.h0 / 1000.0f) * r) / f);
                                qocVar.A = null;
                            }
                        } else {
                            long j10 = whbVar.S0;
                            whbVar.h0 = j10;
                            qocVar.v = j10;
                            qocVar.r = j10;
                        }
                    } else {
                        f = 8.0f;
                        if (whbVar.o0 != null) {
                            long j11 = (long) ((whbVar.t0 - whbVar.s0) * whbVar.q0);
                            whbVar.h0 = j11;
                            qocVar.v = j11;
                            qocVar.r = j11;
                        } else if (whbVar.y != null) {
                            long j12 = (long) ((whbVar.F - whbVar.E) * whbVar.C);
                            whbVar.h0 = j12;
                            qocVar.v = j12;
                            qocVar.r = j12;
                        } else {
                            long j13 = whbVar.S0;
                            whbVar.h0 = j13;
                            qocVar.v = j13;
                            qocVar.r = j13;
                        }
                    }
                    j = 0;
                    qocVar.a = -1L;
                    qocVar.b = -1L;
                    qocVar.t = true;
                    qocVar.j = -1;
                    qocVar.u = 1.0f;
                    qocVar.m = -1;
                    qocVar.n = 30;
                    qocVar.q = (long) (((whbVar.h0 / 1000.0f) * r) / f);
                    qocVar.A = null;
                } else {
                    qocVar.o = str3;
                    qocVar.I = false;
                    i3 = 0;
                    qocVar.n = Math.min(59, iArr[0][7]);
                    int B = MediaController.B(str3);
                    if (B == -1) {
                        B = iArr[0][3];
                    }
                    qocVar.j = B;
                    if (B >= 1000000 || (arrayList = whbVar.T0) == null || arrayList.isEmpty()) {
                        int i16 = qocVar.j;
                        if (i16 < 500000) {
                            qocVar.m = 2500000;
                            qocVar.j = -1;
                        } else {
                            qocVar.m = Utilities.j(i16, 3000000, 500000);
                        }
                    } else {
                        qocVar.m = 2000000;
                        qocVar.j = -1;
                    }
                    StringBuilder sb2 = new StringBuilder("story bitrate, original = ");
                    sb2.append(qocVar.j);
                    sb2.append(" => ");
                    o40.q(qocVar.m, sb2);
                    int i17 = iArr[0][4];
                    long j14 = i17;
                    whbVar.h0 = j14;
                    qocVar.v = j14 * 1000;
                    float f8 = j14;
                    long j15 = ((long) (whbVar.Z * f8)) * 1000;
                    qocVar.a = j15;
                    long j16 = ((long) (whbVar.a0 * f8)) * 1000;
                    qocVar.b = j16;
                    qocVar.r = j16 - j15;
                    qocVar.u = whbVar.P;
                    qocVar.t = whbVar.Y;
                    qocVar.q = (long) go4.A(i17 / 1000.0f, r, 8.0f, r2[5]);
                    qocVar.q = Math.max(whbVar.L.length(), qocVar.q);
                    qocVar.A = whbVar.a1;
                    File file6 = whbVar.Q0;
                    qocVar.C = file6 != null ? file6.getPath() : null;
                    j = 0;
                }
                qocVar.R = whbVar.a;
                qocVar.T = whbVar.z0;
                qocVar.S = whbVar.y0;
                qocVar.c = -1L;
                iu6 iu6Var2 = whbVar.m0;
                if (iu6Var2 != null) {
                    iu6Var = iu6Var2.clone();
                    qocVar.H = iu6Var;
                } else {
                    iu6Var = new iu6();
                    qocVar.H = iu6Var;
                }
                iu6Var.B = new Matrix();
                qocVar.H.B.set(whbVar.n0);
                qocVar.G = whbVar.T0;
                qocVar.P = Integer.valueOf(whbVar.A0);
                qocVar.Q = Integer.valueOf(whbVar.B0);
                qocVar.U = true;
                qocVar.K = whbVar.d1;
                qocVar.a0.clear();
                if (whbVar.v() && !whbVar.Y) {
                    ArrayList arrayList9 = qocVar.M;
                    int size3 = arrayList9.size();
                    int i18 = i3;
                    while (i18 < size3) {
                        Object obj3 = arrayList9.get(i18);
                        i18++;
                        poc pocVar4 = (poc) obj3;
                        if (pocVar4.b && pocVar4.e > 0.0f && !pocVar4.c) {
                            MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo = new MediaCodecVideoConvertor.MixedSoundInfo(pocVar4.d);
                            mixedSoundInfo.volume = pocVar4.e;
                            float f9 = pocVar4.j;
                            float f10 = pocVar4.o;
                            mixedSoundInfo.audioOffset = ((long) (f9 * f10)) * 1000;
                            mixedSoundInfo.startTime = pocVar4.f * 1000;
                            mixedSoundInfo.duration = ((long) ((pocVar4.k - f9) * f10)) * 1000;
                            qocVar.a0.add(mixedSoundInfo);
                        }
                    }
                }
                File file7 = whbVar.o0;
                if (file7 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo2 = new MediaCodecVideoConvertor.MixedSoundInfo(file7.getAbsolutePath());
                    mixedSoundInfo2.volume = whbVar.u0;
                    float f11 = whbVar.s0;
                    float f12 = whbVar.q0;
                    long j17 = ((long) (f11 * f12)) * 1000;
                    mixedSoundInfo2.audioOffset = j17;
                    if (whbVar.K) {
                        long j18 = ((long) (whbVar.r0 - (whbVar.Z * whbVar.h0))) * 1000;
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
                    mixedSoundInfo2.duration = ((long) ((whbVar.t0 - f11) * f12)) * 1000;
                    qocVar.a0.add(mixedSoundInfo2);
                }
                String str4 = whbVar.y;
                if (str4 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo3 = new MediaCodecVideoConvertor.MixedSoundInfo(str4);
                    mixedSoundInfo3.volume = whbVar.G;
                    float f13 = whbVar.E;
                    float f14 = whbVar.C;
                    long j20 = ((long) (f13 * f14)) * 1000;
                    mixedSoundInfo3.audioOffset = j20;
                    if (whbVar.K) {
                        long j21 = ((long) (whbVar.D - (whbVar.Z * whbVar.h0))) * 1000;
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
                    mixedSoundInfo3.duration = ((long) ((whbVar.F - f13) * f14)) * 1000;
                    qocVar.a0.add(mixedSoundInfo3);
                }
                qmcVar2.a(qocVar);
                return;
            case 12:
                lub lubVar = (lub) this.b;
                de deVar = (de) this.c;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.e;
                try {
                    deVar.dismiss();
                } catch (Exception e2) {
                    zf4.g(e2, true);
                }
                if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                    ij7.s1(lubVar.d).K3(0);
                    return;
                }
                if (tL_error6 == null || tL_error6.code != -1000) {
                    String M0 = fi6.M0(2131751064, null);
                    if (tL_error6 != null) {
                        StringBuilder m2 = o40.m(M0, "\n");
                        m2.append(tL_error6.text);
                        M0 = m2.toString();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lubVar.getContext());
                    String M02 = fi6.M0(R.string.AppName, null);
                    de deVar2 = alertDialog$Builder.a;
                    deVar2.S = M02;
                    deVar2.U = M0;
                    o40.v(null, 2131747473, alertDialog$Builder, null);
                    return;
                }
                return;
            case 13:
                TLObject tLObject7 = (TLObject) this.b;
                txb txbVar = (txb) this.c;
                uxb uxbVar = (uxb) this.d;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.e;
                vxb.A--;
                if (tLObject7 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme2 = (TLRPC.TL_theme) tLObject7;
                    TLRPC.ThemeSettings themeSettings = tL_theme2.settings.size() > 0 ? tL_theme2.settings.get(0) : null;
                    if (txbVar == null || themeSettings == null) {
                        TLRPC.Document document = tL_theme2.document;
                        if (document != null && document.id != tL_theme.document.id) {
                            if (txbVar != null) {
                                txbVar.r = tL_theme2;
                            } else {
                                uxbVar.G = tL_theme2;
                                uxbVar.H = false;
                                uxbVar.h0 = null;
                                uxbVar.i0 = null;
                                ov7.f(uxbVar.F).a(uxbVar, ov7.a2);
                                ov7.f(uxbVar.F).a(uxbVar, ov7.b2);
                                uf4 H = uf4.H(uxbVar.F);
                                TLRPC.TL_theme tL_theme3 = uxbVar.G;
                                H.Z(tL_theme3.document, tL_theme3, 1, 1);
                            }
                        }
                    } else {
                        if (uxb.a(txbVar, themeSettings)) {
                            z2 = false;
                        } else {
                            uxb.g(txbVar, themeSettings);
                            uxb uxbVar2 = vxb.I;
                            if (uxbVar2 == uxbVar && uxbVar2.Z == txbVar.a) {
                                vxb.r1(false, false);
                                vxb.G(a.b, false);
                                uxb uxbVar3 = vxb.I;
                                vxb.J1(uxbVar3, vxb.J == uxbVar3, -1, null);
                            }
                            z2 = true;
                        }
                        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                        txbVar.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                        r14 = z2;
                    }
                    if (vxb.A != 0) {
                        vxb.B = (int) (System.currentTimeMillis() / 1000);
                        vxb.w1(r14, false);
                        return;
                    }
                    return;
                }
                r14 = false;
                if (vxb.A != 0) {
                }
                break;
            case 14:
                ((u71) this.b).a(vxb.R0((File) this.c, (String) this.d, (String[]) this.e));
                return;
            case 15:
                a();
                return;
            case 16:
                qdc qdcVar = (qdc) this.b;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
                adc adcVar = qdcVar.u1;
                pdc pdcVar = qdcVar.D1;
                qdcVar.h1 = null;
                if (tL_error7 != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error7.text)) {
                    qdcVar.P0();
                    return;
                }
                if (tLObject8 instanceof TLRPC.TL_messages_translateResult) {
                    TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject8;
                    if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                        qdcVar.K1 = false;
                        TLRPC.TL_textWithEntities H0 = qdc.H0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(H0.text);
                        xa7.b(valueOf, H0.entities, false, true, false, false, 0);
                        qdcVar.v1.setText(qdcVar.I0(valueOf));
                        pdcVar.D(adcVar);
                        return;
                    }
                }
                if (qdcVar.K1) {
                    qdcVar.dismiss();
                    ov7.e().k(ov7.U4, 1, fi6.M0(2131743504, null));
                    return;
                }
                c4c.x(null, 2131743504, new m41((FrameLayout) qdcVar.b, qdcVar.H0), null);
                ldc ldcVar = qdcVar.s1.e;
                String str5 = qdcVar.r1;
                qdcVar.q1 = str5;
                ldcVar.setText(qdc.F0(str5, null, null, false));
                pdcVar.D(adcVar);
                return;
            case 17:
                afc afcVar = (afc) this.b;
                xa7 xa7Var2 = (xa7) this.c;
                e31 e31Var = (e31) this.d;
                kr2 kr2Var = (kr2) this.e;
                xa7Var2.k.originalLanguage = "und";
                afcVar.getMessagesStorage().b2(e31Var.a, xa7Var2.k);
                afcVar.M.remove(e31Var);
                kr2Var.a("und");
                return;
            case 18:
                afc afcVar2 = (afc) this.b;
                TL_stories.StoryItem storyItem2 = (TL_stories.StoryItem) this.c;
                String str6 = (String) this.d;
                yec yecVar = (yec) this.e;
                storyItem2.detectedLng = str6;
                afcVar2.getMessagesController().O1().k.h(storyItem2.dialogId, storyItem2);
                afcVar2.K.remove(yecVar);
                return;
            case 19:
                ((TwoStepVerificationActivity) this.b).p0((byte[]) this.c, (TLObject) this.d, (byte[]) this.e);
                return;
            case 20:
                b();
                return;
            case 21:
                c();
                return;
            case 22:
                d();
                return;
            case 23:
                e();
                return;
            case 24:
                ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (q06) this.e);
                return;
            case 25:
                f();
                return;
            case 26:
                g();
                return;
            case 27:
                h();
                return;
            case 28:
                i();
                return;
            default:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$47((TLObject) this.c, (TL_phone.PhoneCall) this.d, (TL_phone.exportGroupCallInvite) this.e);
                return;
        }
    }

    public /* synthetic */ x1b(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ x1b(Object obj, ArrayList arrayList, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = arrayList;
        this.c = obj2;
        this.e = obj3;
    }
}
