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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x0b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ x0b(ctb ctbVar, de deVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 11;
        this.b = ctbVar;
        this.e = deVar;
        this.d = tLObject;
        this.c = tL_error;
    }

    private final void a() {
        dcc dccVar = (dcc) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        nbc nbcVar = dccVar.u1;
        ccc cccVar = dccVar.D1;
        dccVar.h1 = null;
        if (tL_error != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error.text)) {
            dccVar.P0();
            return;
        }
        if (tLObject instanceof TLRPC.TL_messages_translateResult) {
            TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject;
            if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                dccVar.K1 = false;
                TLRPC.TL_textWithEntities H0 = dcc.H0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(H0.text);
                pa7.b(valueOf, H0.entities, false, true, false, false, 0);
                dccVar.v1.setText(dccVar.I0(valueOf));
                cccVar.D(nbcVar);
                return;
            }
        }
        if (dccVar.K1) {
            dccVar.dismiss();
            dv7.e().k(dv7.U4, 1, kh6.M0(2131743534, null));
            return;
        }
        kwb.x(null, 2131743534, new m41((FrameLayout) dccVar.b, dccVar.H0), null);
        ybc ybcVar = dccVar.s1.e;
        String str = dccVar.r1;
        dccVar.q1 = str;
        ybcVar.setText(dcc.F0(str, null, null, false));
        cccVar.D(nbcVar);
    }

    private final void b() {
        ndc ndcVar = (ndc) this.b;
        pa7 pa7Var = (pa7) this.c;
        e31 e31Var = (e31) this.d;
        zq2 zq2Var = (zq2) this.e;
        pa7Var.k.originalLanguage = "und";
        ndcVar.getMessagesStorage().a2(e31Var.a, pa7Var.k);
        ndcVar.M.remove(e31Var);
        zq2Var.a("und");
    }

    private final void c() {
        ndc ndcVar = (ndc) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        String str = (String) this.d;
        ldc ldcVar = (ldc) this.e;
        storyItem.detectedLng = str;
        ndcVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
        ndcVar.K.remove(ldcVar);
    }

    private final void d() {
        ((TwoStepVerificationActivity) this.b).o0((byte[]) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    private final void e() {
        fgc fgcVar = (fgc) this.b;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            fgcVar.l0(new rqb((Object) fgcVar, (Object) str, (byte) 25));
            return;
        }
        if (tL_error == null || tL_error.text.startsWith("CODE_INVALID")) {
            fgcVar.D0();
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            fgcVar.L0(kh6.M0(2131743519, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            fgcVar.L0(kh6.M0(2131743519, null), kh6.a0("FloodWaitTime", null, 2131750639, intValue < 60 ? kh6.G(intValue, "Seconds", new Object[0]) : kh6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    private final void f() {
        lhc lhcVar = (lhc) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        int i = lhcVar.a;
        xi7.s1(i).k4(arrayList, true);
        ArrayList arrayList3 = lhcVar.b;
        boolean isEmpty = arrayList3.isEmpty();
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            khc khcVar = (khc) arrayList3.get(i2);
            if (khcVar == null || khcVar.a() <= 0 || hashSet.contains(Long.valueOf(khcVar.b))) {
                arrayList3.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList3.addAll(arrayList2);
        boolean isEmpty2 = arrayList3.isEmpty();
        lhcVar.c = true;
        lhcVar.d = false;
        if (isEmpty != isEmpty2) {
            dv7.f(i).k(dv7.g3, new Object[0]);
        }
        lhcVar.e();
        if (lhcVar.e) {
            lhcVar.e = false;
            lhcVar.d();
        }
    }

    private final void g() {
        String e;
        BufferedWriter bufferedWriter;
        xs2 xs2Var = (xs2) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        tl7 tl7Var = (tl7) xs2Var.a;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) xs2Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            tl7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            tl7Var.h(str, map, false);
        }
        if (list.isEmpty()) {
            return;
        }
        File b = tl7Var.a.b(str, "rollouts-state");
        if (list.isEmpty()) {
            tl7.g(b, "Rollout state is empty for session: " + str);
            return;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                e = tl7.e(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), tl7.b));
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            bufferedWriter.write(e);
            bufferedWriter.flush();
            ip2.b(bufferedWriter, "Failed to close rollouts state file.");
        } catch (Exception e3) {
            e = e3;
            bufferedWriter2 = bufferedWriter;
            Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
            tl7.f(b);
            ip2.b(bufferedWriter2, "Failed to close rollouts state file.");
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            ip2.b(bufferedWriter2, "Failed to close rollouts state file.");
            throw th;
        }
    }

    private final void h() {
        e Q;
        akc akcVar = (akc) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        int i = akcVar.a;
        ArrayList arrayList = (ArrayList) akcVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error == null) {
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                xi7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
                xi7.s1(i).d4(tL_contacts_resolvedPeer.chats, false);
                ml7.a0(i).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                long C1 = pa7.C1(tL_contacts_resolvedPeer.peer);
                akcVar.b.put(str, new zjc(C1));
                while (i2 < arrayList.size()) {
                    ((glc) arrayList.get(i2)).a(Long.valueOf(C1));
                    i2++;
                }
                return;
            }
            String str2 = tL_error.text;
            if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                while (i2 < arrayList.size()) {
                    ((glc) arrayList.get(i2)).a(Long.MAX_VALUE);
                    i2++;
                }
                return;
            }
            while (i2 < arrayList.size()) {
                ((glc) arrayList.get(i2)).a(null);
                i2++;
            }
            String str3 = tL_error.text;
            if (str3 == null || !str3.contains("FLOOD_WAIT") || (Q = LaunchActivity.Q()) == null) {
                return;
            }
            kwb.x(null, 2131750640, m41.b0(Q), null);
        }
    }

    private final void i() {
        ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (wz5) this.e);
    }

    private final void j() {
        VoIPPreNotificationService.lambda$acknowledge$2((TLObject) this.d, (TLRPC.TL_error) this.c, (Context) this.b, (Runnable) this.e);
    }

    private final void k() {
        ((VoIPService) this.b).lambda$startGroupCheckShortpoll$66((TLRPC.TL_error) this.c, (TLObject) this.d, (TL_phone.checkGroupCall) this.e);
    }

    private final void l() {
        ((VoIPService) this.b).lambda$startConferenceGroupCall$34((TLObject) this.d, (k5) this.e, (TLRPC.TL_error) this.c);
    }

    private final void m() {
        ((VoIPService) this.b).lambda$startOutgoingCall$9((TLRPC.TL_error) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r3v48, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v51 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        TLRPC.StickerSet stickerSet;
        char c;
        e S;
        SQLitePreparedStatement sQLitePreparedStatement;
        byte b;
        float f;
        long j;
        int i2;
        float f2;
        zt6 zt6Var;
        long j2;
        long j3;
        long j4;
        long j5;
        ArrayList arrayList;
        boolean z;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i3;
        byte b2 = 3;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        int i4 = 1;
        r13 = true;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                h3b h3bVar = (h3b) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.e;
                if (tL_error != null || !(tLObject instanceof TLRPC.Updates)) {
                    h3bVar.j().g0(tL_error, false);
                    return;
                }
                h3bVar.i2 = true;
                h3bVar.n3 = null;
                byte b3 = 12;
                h3bVar.X0(inputSavedStarGift, (TLRPC.Updates) tLObject, new tza(h3bVar, b3));
                Utilities.d.b(new fqa(h3bVar, tLObject, b3));
                return;
            case 1:
                g2b g2bVar = (g2b) this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                Runnable runnable = (Runnable) this.e;
                io ioVar = g2bVar.I;
                g2bVar.i0 = false;
                if (starGift != null) {
                    bm.f3(runnable);
                    return;
                }
                la9 la9Var = g2bVar.m0;
                if (la9Var != null) {
                    la9Var.d();
                    bm.g3(new mta((byte) 4), 750L);
                }
                g2bVar.R.animate().alpha(0.0f).start();
                g2bVar.T.animate().alpha(1.0f).start();
                g2bVar.H.animate().alpha(1.0f).start();
                g2bVar.S.animate().alpha(0.0f).start();
                g2bVar.Q.animate().alpha(1.0f).start();
                g2bVar.N.setText(bm.V2(kh6.G(arrayList2.size(), "GiftCraftFailedText", new Object[0])));
                ioVar.setText(kh6.M0(2131749735, null));
                ioVar.setTranslationY(bm.M(6.0f));
                g2bVar.J.setAlpha(0.0f);
                if (g2bVar.P != null) {
                    int i5 = 0;
                    while (true) {
                        u25[] u25VarArr = g2bVar.P;
                        if (i5 < u25VarArr.length) {
                            bm.E2(u25VarArr[i5]);
                            i5++;
                        } else {
                            g2bVar.P = null;
                        }
                    }
                }
                g2bVar.P = new u25[arrayList2.size()];
                int i6 = 0;
                while (i6 < arrayList2.size()) {
                    TL_stars.StarGift starGift2 = (TL_stars.StarGift) arrayList2.get(i6);
                    u25 u25Var = new u25(g2bVar.a0, g2bVar.a, g2bVar.getContext());
                    u25Var.h(starGift2, false, false, false, false, true);
                    u25Var.y.setVisibility(8);
                    u25Var.setRibbonColor(-3065286);
                    lf0 lf0Var = u25Var.E;
                    FrameLayout.LayoutParams e = k1f.e(42, 42, 17);
                    u25Var.F = e;
                    lf0Var.setLayoutParams(e);
                    int i7 = i6 + 1;
                    boolean z3 = i7 >= arrayList2.size();
                    LinearLayout linearLayout = g2bVar.O;
                    g2bVar.P[i6] = u25Var;
                    linearLayout.addView(u25Var, k1f.q(74, 74, 0.0f, 51, 0, 0, z3 ? 0 : 6, 0));
                    i6 = i7;
                }
                return;
            case 2:
                s9b s9bVar = (s9b) this.b;
                am1 am1Var = (am1) this.c;
                String str = (String) this.d;
                gab gabVar = (gab) this.e;
                hab habVar = s9bVar.x;
                if (am1Var != null) {
                    habVar.V.o(str, am1Var);
                    if (!gabVar.b && (i = gabVar.a) >= 0) {
                        View m = habVar.U.m(i);
                        if (m instanceof s9b) {
                            s9bVar.r.e = am1Var;
                            s9b s9bVar2 = (s9b) m;
                            s9bVar2.b.u0.d(false, false);
                            s9bVar2.g(false);
                        }
                    }
                }
                habVar.c0();
                return;
            case 3:
                t9b t9bVar = (t9b) this.b;
                am1 am1Var2 = (am1) this.c;
                String str2 = (String) this.d;
                ykc ykcVar = (ykc) this.e;
                t9bVar.k = false;
                t9bVar.d = am1Var2;
                t9bVar.g = str2;
                r9b r9bVar = (r9b) ykcVar.run();
                if (r9bVar != null) {
                    r9bVar.e(t9bVar, true);
                    return;
                }
                return;
            case 4:
                wbb wbbVar = (wbb) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                ubb ubbVar = (ubb) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (!(tLObject2 instanceof TLRPC.TL_messageMediaDocument)) {
                    wbbVar.i();
                    wbbVar.n(tL_error2);
                    return;
                } else {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject2;
                    ubbVar.e = dy6.c0(tL_messageMediaDocument.document, ubbVar.c);
                    ubbVar.f = tL_messageMediaDocument;
                    wbbVar.b();
                    return;
                }
            case 5:
                wbb wbbVar2 = (wbb) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                zh8 zh8Var = (zh8) this.d;
                tbb tbbVar = (tbb) this.e;
                wbbVar2.H = true;
                wbbVar2.I = (tbb[]) arrayList3.toArray(new tbb[0]);
                zh8Var.a(tbbVar);
                return;
            case 6:
                aj8 aj8Var = (aj8) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) this.e;
                aj8Var.V1 = 0;
                if (tL_error3 != null || !(tLObject3 instanceof Vector)) {
                    dk.c0(aj8Var.a, tL_error3, aj8Var.B1, tL_messages_getAttachedStickers, new Object[0]);
                    aj8Var.dismiss();
                    return;
                }
                Vector vector = (Vector) tLObject3;
                if (vector.objects.isEmpty()) {
                    aj8Var.dismiss();
                    return;
                }
                if (vector.objects.size() == 1) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(0);
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    aj8Var.L1 = tL_inputStickerSetID;
                    TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                    tL_inputStickerSetID.id = stickerSet2.id;
                    tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                    aj8Var.G0();
                    return;
                }
                ArrayList arrayList4 = new ArrayList();
                aj8Var.M1 = arrayList4;
                arrayList4.addAll(vector.objects);
                aj8Var.i1.setLayoutParams(k1f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                aj8Var.m1.setVisibility(8);
                aj8Var.z1[0].setVisibility(8);
                aj8Var.j1.f();
                return;
            case 7:
                fdb fdbVar = (fdb) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                dy6 dy6Var = (dy6) this.e;
                fdbVar.V1 = 0;
                if (tL_error4 != null) {
                    fdbVar.dismiss();
                    e eVar = fdbVar.B1;
                    if (eVar != null) {
                        kwb.x(null, 2131754378, m41.b0(eVar), null);
                        return;
                    }
                    return;
                }
                ik8 ik8Var = new ik8(fdbVar, b2);
                ik8Var.addTarget(fdbVar.b);
                TransitionManager.beginDelayedTransition(fdbVar.c, ik8Var);
                fdbVar.n1.setVisibility(0);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject4;
                fdbVar.I1 = tL_messages_stickerSet;
                dy6Var.M1(tL_messages_stickerSet, false);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = fdbVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents.isEmpty()) {
                    fdbVar.dismiss();
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = fdbVar.I1;
                fdbVar.X1 = (tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || stickerSet.masks) ? false : true;
                fdbVar.y0();
                dy6Var.s1(fdbVar.I1);
                fdbVar.Q0();
                fdbVar.O0();
                fdbVar.N0();
                fdbVar.j1.f();
                return;
            case 8:
                geb gebVar = (geb) this.b;
                TLObject tLObject5 = (TLObject) this.d;
                glc glcVar = (glc) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                gebVar.i = false;
                if (tLObject5 instanceof TL_stories.TL_storyAlbum) {
                    leb a = leb.a((TL_stories.TL_storyAlbum) tLObject5);
                    gebVar.h.add(a);
                    gebVar.g(true);
                    glcVar.a(a);
                    return;
                }
                if (tL_error5 == null || (S = LaunchActivity.S()) == null) {
                    c = 0;
                } else {
                    c = 0;
                    m41.b0(S).g0(tL_error5, false);
                }
                dv7 f3 = dv7.f(gebVar.a);
                Object[] objArr = new Object[2];
                objArr[c] = Long.valueOf(gebVar.b);
                objArr[1] = gebVar;
                f3.k(dv7.m3, objArr);
                return;
            case 9:
                int i8 = 5;
                int i9 = 4;
                int i10 = 2;
                keb kebVar = (keb) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ml7 ml7Var = (ml7) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                int i11 = kebVar.f;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b4 = kebVar.e;
                sb.append((int) b4);
                sb.append("{");
                long j6 = kebVar.d;
                sb.append(j6);
                sb.append("} saveCache {");
                sb.append(reb.k0(arrayList5));
                op9.s("}", sb);
                try {
                    SQLiteDatabase sQLiteDatabase = ml7Var.b;
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO profile_stories VALUES(?, ?, ?, ?, ?, ?)");
                    try {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("DELETE FROM profile_stories_albums_links WHERE dialog_id = " + j6 + " AND album_id = " + i11).stepThis().dispose();
                        sQLitePreparedStatement3 = sQLiteDatabase.executeFast("REPLACE INTO profile_stories_albums_links VALUES(?, ?, ?, ?)");
                        int i12 = 0;
                        while (i12 < arrayList5.size()) {
                            TL_stories.StoryItem storyItem = ((pa7) arrayList5.get(i12)).l;
                            if (storyItem != null) {
                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(storyItem.getObjectSize());
                                storyItem.serializeToStream(nativeByteBuffer);
                                executeFast.requery();
                                executeFast.bindLong(i4, j6);
                                executeFast.bindInteger(i10, storyItem.id);
                                executeFast.bindByteBuffer(3, nativeByteBuffer);
                                executeFast.bindInteger(i9, b4);
                                executeFast.bindInteger(i8, kebVar.m.contains(Integer.valueOf(storyItem.id)) ? 1 : 0);
                                executeFast.bindInteger(6, arrayList6.indexOf(Integer.valueOf(storyItem.id)) + 1);
                                executeFast.step();
                                nativeByteBuffer.reuse();
                                sQLitePreparedStatement3.requery();
                                sQLitePreparedStatement3.bindLong(i4, j6);
                                sQLitePreparedStatement3.bindInteger(2, i11);
                                sQLitePreparedStatement3.bindInteger(3, storyItem.id);
                                sQLitePreparedStatement3.bindInteger(4, i12);
                                sQLitePreparedStatement3.step();
                            }
                            i12++;
                            i4 = 1;
                            i8 = 5;
                            i9 = 4;
                            i10 = 2;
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
                            ml7Var.p(th, b);
                            bm.f3(new heb(kebVar, b));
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
                bm.f3(new heb(kebVar, b));
                return;
            case 10:
                pgb pgbVar = (pgb) this.b;
                String str3 = (String) this.c;
                int[][] iArr = (int[][]) this.d;
                glc glcVar2 = (glc) this.e;
                pgbVar.getClass();
                gnc gncVar = new gnc();
                gncVar.J = true;
                gncVar.Z = pgbVar.c1;
                gncVar.h = pgbVar.k0;
                gncVar.i = pgbVar.l0;
                gncVar.k = pgbVar.i0;
                gncVar.l = pgbVar.j0;
                File file = pgbVar.P0;
                gncVar.B = file == null ? null : file.getPath();
                File file2 = pgbVar.W0;
                gncVar.D = file2 == null ? null : file2.getPath();
                File file3 = pgbVar.X0;
                gncVar.E = file3 == null ? null : file3.getPath();
                File file4 = pgbVar.Y0;
                gncVar.F = file4 == null ? null : file4.getPath();
                int s = MediaController.s(gncVar.k, gncVar.l, gncVar.m, true);
                float f4 = 8.0f;
                if (!pgbVar.K || str3 == null || pgbVar.v()) {
                    File file5 = pgbVar.Z0;
                    if (file5 != null) {
                        gncVar.o = file5.getAbsolutePath();
                    } else {
                        gncVar.o = str3;
                    }
                    gncVar.I = true;
                    gncVar.L = pgbVar.S;
                    if (pgbVar.v()) {
                        int i13 = 0;
                        boolean z4 = false;
                        while (i13 < pgbVar.T.size()) {
                            pgb pgbVar2 = (pgb) pgbVar.T.get(i13);
                            if (pgbVar2.K) {
                                pgbVar2.k0 = Math.max(pgbVar2.k0, iArr[i13][1]);
                                pgbVar2.l0 = Math.max(pgbVar2.l0, iArr[i13][2]);
                                f2 = f4;
                                pgbVar2.h0 = Math.max(pgbVar2.h0, iArr[i13][4]);
                                z4 = true;
                            } else {
                                f2 = f4;
                            }
                            i13++;
                            f4 = f2;
                            z4 = z4;
                        }
                        f = f4;
                        ArrayList a2 = fnc.a(pgbVar);
                        gncVar.M = a2;
                        if (z4) {
                            int size = a2.size();
                            fnc fncVar = null;
                            int i14 = 0;
                            long j7 = 0;
                            while (i14 < size) {
                                Object obj = a2.get(i14);
                                int i15 = i14 + 1;
                                fnc fncVar2 = (fnc) obj;
                                if (fncVar2.b) {
                                    long j8 = fncVar2.o;
                                    if (j8 > j7) {
                                        j7 = j8;
                                        fncVar = fncVar2;
                                    }
                                }
                                i14 = i15;
                            }
                            if (fncVar != null) {
                                float f5 = fncVar.o;
                                float f6 = fncVar.k;
                                float f7 = fncVar.j;
                                long j9 = (long) ((f6 - f7) * f5);
                                pgbVar.h0 = j9;
                                gncVar.v = j9;
                                gncVar.r = j9;
                                j = -(fncVar.f + ((long) (f7 * f5)));
                                fncVar.f = j;
                                ArrayList arrayList7 = gncVar.M;
                                int size2 = arrayList7.size();
                                int i16 = 0;
                                while (i16 < size2) {
                                    Object obj2 = arrayList7.get(i16);
                                    int i17 = i16 + 1;
                                    fnc fncVar3 = (fnc) obj2;
                                    if (!fncVar3.b || fncVar3 == fncVar) {
                                        i2 = i17;
                                    } else {
                                        i2 = i17;
                                        fncVar3.f += j;
                                    }
                                    i16 = i2;
                                }
                                gncVar.a = -1L;
                                gncVar.b = -1L;
                                gncVar.t = true;
                                gncVar.j = -1;
                                gncVar.u = 1.0f;
                                gncVar.m = -1;
                                gncVar.n = 30;
                                gncVar.q = (long) (((pgbVar.h0 / 1000.0f) * s) / f);
                                gncVar.A = null;
                            }
                        } else {
                            long j10 = pgbVar.S0;
                            pgbVar.h0 = j10;
                            gncVar.v = j10;
                            gncVar.r = j10;
                        }
                    } else {
                        f = 8.0f;
                        if (pgbVar.o0 != null) {
                            long j11 = (long) ((pgbVar.t0 - pgbVar.s0) * pgbVar.q0);
                            pgbVar.h0 = j11;
                            gncVar.v = j11;
                            gncVar.r = j11;
                        } else if (pgbVar.y != null) {
                            long j12 = (long) ((pgbVar.F - pgbVar.E) * pgbVar.C);
                            pgbVar.h0 = j12;
                            gncVar.v = j12;
                            gncVar.r = j12;
                        } else {
                            long j13 = pgbVar.S0;
                            pgbVar.h0 = j13;
                            gncVar.v = j13;
                            gncVar.r = j13;
                        }
                    }
                    j = 0;
                    gncVar.a = -1L;
                    gncVar.b = -1L;
                    gncVar.t = true;
                    gncVar.j = -1;
                    gncVar.u = 1.0f;
                    gncVar.m = -1;
                    gncVar.n = 30;
                    gncVar.q = (long) (((pgbVar.h0 / 1000.0f) * s) / f);
                    gncVar.A = null;
                } else {
                    gncVar.o = str3;
                    gncVar.I = false;
                    gncVar.n = Math.min(59, iArr[0][7]);
                    int C = MediaController.C(str3);
                    if (C == -1) {
                        C = iArr[0][3];
                    }
                    gncVar.j = C;
                    if (C >= 1000000 || (arrayList = pgbVar.T0) == null || arrayList.isEmpty()) {
                        int i18 = gncVar.j;
                        if (i18 < 500000) {
                            gncVar.m = 2500000;
                            gncVar.j = -1;
                        } else {
                            gncVar.m = Utilities.j(i18, 3000000, 500000);
                        }
                    } else {
                        gncVar.m = 2000000;
                        gncVar.j = -1;
                    }
                    StringBuilder sb2 = new StringBuilder("story bitrate, original = ");
                    sb2.append(gncVar.j);
                    sb2.append(" => ");
                    k10.q(gncVar.m, sb2);
                    int i19 = iArr[0][4];
                    long j14 = i19;
                    pgbVar.h0 = j14;
                    gncVar.v = j14 * 1000;
                    float f8 = j14;
                    long j15 = ((long) (pgbVar.Z * f8)) * 1000;
                    gncVar.a = j15;
                    long j16 = ((long) (pgbVar.a0 * f8)) * 1000;
                    gncVar.b = j16;
                    gncVar.r = j16 - j15;
                    gncVar.u = pgbVar.P;
                    gncVar.t = pgbVar.Y;
                    gncVar.q = (long) j07.d(i19 / 1000.0f, s, 8.0f, r2[5]);
                    gncVar.q = Math.max(pgbVar.L.length(), gncVar.q);
                    gncVar.A = pgbVar.a1;
                    File file6 = pgbVar.Q0;
                    gncVar.C = file6 != null ? file6.getPath() : null;
                    j = 0;
                }
                gncVar.R = pgbVar.a;
                gncVar.T = pgbVar.z0;
                gncVar.S = pgbVar.y0;
                gncVar.c = -1L;
                zt6 zt6Var2 = pgbVar.m0;
                if (zt6Var2 != null) {
                    zt6Var = zt6Var2.clone();
                    gncVar.H = zt6Var;
                } else {
                    zt6Var = new zt6();
                    gncVar.H = zt6Var;
                }
                zt6Var.B = new Matrix();
                gncVar.H.B.set(pgbVar.n0);
                gncVar.G = pgbVar.T0;
                gncVar.P = Integer.valueOf(pgbVar.A0);
                gncVar.Q = Integer.valueOf(pgbVar.B0);
                gncVar.U = true;
                gncVar.K = pgbVar.d1;
                gncVar.a0.clear();
                if (pgbVar.v() && !pgbVar.Y) {
                    ArrayList arrayList8 = gncVar.M;
                    int size3 = arrayList8.size();
                    int i20 = 0;
                    while (i20 < size3) {
                        Object obj3 = arrayList8.get(i20);
                        i20++;
                        fnc fncVar4 = (fnc) obj3;
                        if (fncVar4.b && fncVar4.e > 0.0f && !fncVar4.c) {
                            MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo = new MediaCodecVideoConvertor.MixedSoundInfo(fncVar4.d);
                            mixedSoundInfo.volume = fncVar4.e;
                            float f9 = fncVar4.j;
                            float f10 = fncVar4.o;
                            mixedSoundInfo.audioOffset = ((long) (f9 * f10)) * 1000;
                            mixedSoundInfo.startTime = fncVar4.f * 1000;
                            mixedSoundInfo.duration = ((long) ((fncVar4.k - f9) * f10)) * 1000;
                            gncVar.a0.add(mixedSoundInfo);
                        }
                    }
                }
                File file7 = pgbVar.o0;
                if (file7 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo2 = new MediaCodecVideoConvertor.MixedSoundInfo(file7.getAbsolutePath());
                    mixedSoundInfo2.volume = pgbVar.u0;
                    float f11 = pgbVar.s0;
                    float f12 = pgbVar.q0;
                    long j17 = ((long) (f11 * f12)) * 1000;
                    mixedSoundInfo2.audioOffset = j17;
                    if (pgbVar.K) {
                        long j18 = ((long) (pgbVar.r0 - (pgbVar.Z * pgbVar.h0))) * 1000;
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
                    mixedSoundInfo2.duration = ((long) ((pgbVar.t0 - f11) * f12)) * 1000;
                    gncVar.a0.add(mixedSoundInfo2);
                }
                String str4 = pgbVar.y;
                if (str4 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo3 = new MediaCodecVideoConvertor.MixedSoundInfo(str4);
                    mixedSoundInfo3.volume = pgbVar.G;
                    float f13 = pgbVar.E;
                    float f14 = pgbVar.C;
                    long j20 = ((long) (f13 * f14)) * 1000;
                    mixedSoundInfo3.audioOffset = j20;
                    if (pgbVar.K) {
                        long j21 = ((long) (pgbVar.D - (pgbVar.Z * pgbVar.h0))) * 1000;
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
                    mixedSoundInfo3.duration = ((long) ((pgbVar.F - f13) * f14)) * 1000;
                    gncVar.a0.add(mixedSoundInfo3);
                }
                glcVar2.a(gncVar);
                return;
            case 11:
                ctb ctbVar = (ctb) this.b;
                de deVar = (de) this.e;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.c;
                try {
                    deVar.dismiss();
                } catch (Exception e2) {
                    mf4.g(e2, true);
                }
                if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                    xi7.s1(ctbVar.d).K3(0);
                    return;
                }
                if (tL_error6 == null || tL_error6.code != -1000) {
                    String M0 = kh6.M0(2131751063, null);
                    if (tL_error6 != null) {
                        StringBuilder l = k10.l(M0, "\n");
                        l.append(tL_error6.text);
                        M0 = l.toString();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(ctbVar.getContext());
                    String M02 = kh6.M0(R.string.AppName, null);
                    de deVar2 = alertDialog$Builder.a;
                    deVar2.S = M02;
                    deVar2.U = M0;
                    k10.u(null, 2131747497, alertDialog$Builder, null);
                    return;
                }
                return;
            case 12:
                TLObject tLObject7 = (TLObject) this.d;
                lwb lwbVar = (lwb) this.b;
                mwb mwbVar = (mwb) this.c;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.e;
                nwb.A--;
                if (tLObject7 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme2 = (TLRPC.TL_theme) tLObject7;
                    TLRPC.ThemeSettings themeSettings = tL_theme2.settings.size() > 0 ? tL_theme2.settings.get(0) : null;
                    if (lwbVar == null || themeSettings == null) {
                        TLRPC.Document document = tL_theme2.document;
                        if (document != null && document.id != tL_theme.document.id) {
                            if (lwbVar != null) {
                                lwbVar.r = tL_theme2;
                            } else {
                                mwbVar.G = tL_theme2;
                                mwbVar.H = false;
                                mwbVar.h0 = null;
                                mwbVar.i0 = null;
                                dv7.f(mwbVar.F).a(mwbVar, dv7.a2);
                                dv7.f(mwbVar.F).a(mwbVar, dv7.b2);
                                hf4 H = hf4.H(mwbVar.F);
                                TLRPC.TL_theme tL_theme3 = mwbVar.G;
                                H.Z(tL_theme3.document, tL_theme3, 1, 1);
                            }
                        }
                    } else {
                        if (mwb.a(lwbVar, themeSettings)) {
                            z = false;
                        } else {
                            mwb.g(lwbVar, themeSettings);
                            mwb mwbVar2 = nwb.I;
                            if (mwbVar2 == mwbVar && mwbVar2.Z == lwbVar.a) {
                                nwb.t1(false, false);
                                nwb.J(a.b, false);
                                mwb mwbVar3 = nwb.I;
                                nwb.K1(mwbVar3, nwb.J == mwbVar3, -1, null);
                            }
                            z = true;
                        }
                        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                        lwbVar.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                        z2 = z;
                    }
                    if (nwb.A != 0) {
                        nwb.B = (int) (System.currentTimeMillis() / 1000);
                        nwb.y1(z2, false);
                        return;
                    }
                    return;
                }
                z2 = false;
                if (nwb.A != 0) {
                }
                break;
            case 13:
                ((r71) this.b).a(nwb.S0((File) this.c, (String) this.d, (String[]) this.e));
                return;
            case 14:
                h6c h6cVar = (h6c) this.b;
                TLObject tLObject8 = (TLObject) this.d;
                String str5 = (String) this.c;
                de deVar3 = (de) this.e;
                l6c l6cVar = h6cVar.a;
                if (tLObject8 != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject8;
                    for (int i21 = 0; i21 < updates.updates.size(); i21++) {
                        if (updates.updates.get(i21) instanceof TL_update.TL_updateMessageID) {
                            TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) updates.updates.get(i21);
                            TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
                            tL_messageActionTopicCreate.title = str5;
                            TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                            tL_messageService.action = tL_messageActionTopicCreate;
                            tL_messageService.peer_id = l6cVar.getMessagesController().y1(l6cVar.a);
                            tL_messageService.dialog_id = l6cVar.a;
                            tL_messageService.id = tL_updateMessageID.id;
                            tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                            ArrayList arrayList9 = new ArrayList();
                            i3 = ((e) l6cVar).currentAccount;
                            arrayList9.add(new pa7(i3, tL_messageService, false, false));
                            TLRPC.Chat M03 = l6cVar.getMessagesController().M0(Long.valueOf(-l6cVar.a));
                            TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                            tL_forumTopic.id = tL_updateMessageID.id;
                            long j23 = l6cVar.b;
                            if (j23 != 0) {
                                tL_forumTopic.icon_emoji_id = j23;
                                tL_forumTopic.flags |= 1;
                            }
                            tL_forumTopic.my = true;
                            tL_forumTopic.flags |= 2;
                            tL_forumTopic.topicStartMessage = tL_messageService;
                            tL_forumTopic.title = str5;
                            tL_forumTopic.top_message = tL_messageService.id;
                            tL_forumTopic.topMessage = tL_messageService;
                            tL_forumTopic.from_id = l6cVar.getMessagesController().y1(l6cVar.getUserConfig().n);
                            tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                            tL_forumTopic.icon_color = l6cVar.F;
                            kw1 kw1Var = l6cVar.E;
                            if (kw1Var != null) {
                                kw1Var.gb();
                                kw1Var.kb();
                                kw1Var.Pb(arrayList9, M03, tL_messageService.id, 1, 1, tL_forumTopic);
                                kw1Var.c = true;
                                kw1Var.N6();
                                kw1Var.yd(true);
                                kw1Var.p1.n(true);
                                kw1Var.Ed();
                                kw1Var.g2.setCurrentTopic(kw1Var.c());
                                kw1Var.Bd(true);
                                kw1Var.Qc(true);
                                kw1Var.D7(true);
                                kw1Var.H4(true, true);
                                kw1Var.Za();
                                l6cVar.getMessagesController().j4.q(l6cVar.a, tL_forumTopic, true);
                                l6cVar.finishFragment();
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", -l6cVar.a);
                                bundle.putInt("message_id", 1);
                                bundle.putInt("unread_count", 0);
                                bundle.putBoolean("historyPreloaded", false);
                                kw1 kw1Var2 = new kw1(bundle);
                                kw1Var2.Pb(arrayList9, M03, tL_messageService.id, 1, 1, tL_forumTopic);
                                kw1Var2.c = true;
                                l6cVar.getMessagesController().j4.q(l6cVar.a, tL_forumTopic, true);
                                l6cVar.presentFragment(kw1Var2);
                            }
                        }
                    }
                }
                deVar3.dismiss();
                return;
            case 15:
                x9c x9cVar = (x9c) this.b;
                wz5 wz5Var = (wz5) this.c;
                xi7 xi7Var = (xi7) this.d;
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) this.e;
                wz5Var.v();
                xi7Var.j4.t(-x9cVar.f, tL_forumTopic2.id, !tL_forumTopic2.pinned, x9cVar.s);
                return;
            case 16:
                a();
                return;
            case 17:
                b();
                return;
            case 18:
                c();
                return;
            case 19:
                d();
                return;
            case 20:
                e();
                return;
            case 21:
                f();
                return;
            case 22:
                g();
                return;
            case 23:
                h();
                return;
            case 24:
                i();
                return;
            case 25:
                j();
                return;
            case 26:
                k();
                return;
            case 27:
                l();
                return;
            case 28:
                m();
                return;
            default:
                ((VoIPService) this.b).lambda$startConferenceGroupCall$47((TLObject) this.d, (TL_phone.PhoneCall) this.c, (TL_phone.exportGroupCallInvite) this.e);
                return;
        }
    }

    public /* synthetic */ x0b(akc akcVar, String str, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 23;
        this.b = akcVar;
        this.e = str;
        this.c = tL_error;
        this.d = tLObject;
    }

    public /* synthetic */ x0b(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 25;
        this.d = tLObject;
        this.c = tL_error;
        this.b = context;
        this.e = runnable;
    }

    public /* synthetic */ x0b(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ x0b(Object obj, TLObject tLObject, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.c = obj2;
        this.e = obj3;
    }

    public /* synthetic */ x0b(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.e = obj2;
        this.c = tL_error;
    }

    public /* synthetic */ x0b(TLObject tLObject, lwb lwbVar, mwb mwbVar, TLRPC.TL_theme tL_theme) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = lwbVar;
        this.c = mwbVar;
        this.e = tL_theme;
    }
}
