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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class zza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zza(gsb gsbVar, wd wdVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 11;
        this.b = gsbVar;
        this.e = wdVar;
        this.d = tLObject;
        this.c = tL_error;
    }

    private final void a() {
        jbc jbcVar = (jbc) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        tac tacVar = jbcVar.u1;
        ibc ibcVar = jbcVar.D1;
        jbcVar.h1 = null;
        if (tL_error != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error.text)) {
            jbcVar.P0();
            return;
        }
        if (tLObject instanceof TLRPC.TL_messages_translateResult) {
            TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject;
            if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                jbcVar.K1 = false;
                TLRPC.TL_textWithEntities H0 = jbc.H0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(H0.text);
                k97.b(valueOf, H0.entities, false, true, false, false, 0);
                jbcVar.v1.setText(jbcVar.I0(valueOf));
                ibcVar.D(tacVar);
                return;
            }
        }
        if (jbcVar.K1) {
            jbcVar.dismiss();
            yt7.e().k(yt7.U4, 1, fg6.M0(2131743543, null));
            return;
        }
        pvb.x(null, 2131743543, new h41((FrameLayout) jbcVar.b, jbcVar.H0), null);
        ebc ebcVar = jbcVar.s1.e;
        String str = jbcVar.r1;
        jbcVar.q1 = str;
        ebcVar.setText(jbc.F0(str, null, null, false));
        ibcVar.D(tacVar);
    }

    private final void b() {
        tcc tccVar = (tcc) this.b;
        k97 k97Var = (k97) this.c;
        z21 z21Var = (z21) this.d;
        uq2 uq2Var = (uq2) this.e;
        k97Var.k.originalLanguage = "und";
        tccVar.getMessagesStorage().a2(z21Var.a, k97Var.k);
        tccVar.M.remove(z21Var);
        uq2Var.a("und");
    }

    private final void c() {
        tcc tccVar = (tcc) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        String str = (String) this.d;
        rcc rccVar = (rcc) this.e;
        storyItem.detectedLng = str;
        tccVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
        tccVar.K.remove(rccVar);
    }

    private final void d() {
        ((TwoStepVerificationActivity) this.b).o0((byte[]) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    private final void e() {
        lfc lfcVar = (lfc) this.b;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            lfcVar.l0(new x0c((Object) lfcVar, (Object) str, (byte) 15));
            return;
        }
        if (tL_error == null || tL_error.text.startsWith("CODE_INVALID")) {
            lfcVar.D0();
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            lfcVar.L0(fg6.M0(2131743528, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            lfcVar.L0(fg6.M0(2131743528, null), fg6.a0("FloodWaitTime", null, 2131750639, intValue < 60 ? fg6.G(intValue, "Seconds", new Object[0]) : fg6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    private final void f() {
        rgc rgcVar = (rgc) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        int i = rgcVar.a;
        qh7.s1(i).k4(arrayList, true);
        ArrayList arrayList3 = rgcVar.b;
        boolean isEmpty = arrayList3.isEmpty();
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            qgc qgcVar = (qgc) arrayList3.get(i2);
            if (qgcVar == null || qgcVar.a() <= 0 || hashSet.contains(Long.valueOf(qgcVar.b))) {
                arrayList3.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList3.addAll(arrayList2);
        boolean isEmpty2 = arrayList3.isEmpty();
        rgcVar.c = true;
        rgcVar.d = false;
        if (isEmpty != isEmpty2) {
            yt7.f(i).k(yt7.g3, new Object[0]);
        }
        rgcVar.e();
        if (rgcVar.e) {
            rgcVar.e = false;
            rgcVar.d();
        }
    }

    private final void g() {
        String e;
        BufferedWriter bufferedWriter;
        ss2 ss2Var = (ss2) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        nk7 nk7Var = (nk7) ss2Var.a;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) ss2Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            nk7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            nk7Var.h(str, map, false);
        }
        if (list.isEmpty()) {
            return;
        }
        File b = nk7Var.a.b(str, "rollouts-state");
        if (list.isEmpty()) {
            nk7.g(b, "Rollout state is empty for session: " + str);
            return;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                e = nk7.e(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), nk7.b));
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            bufferedWriter.write(e);
            bufferedWriter.flush();
            dp2.b(bufferedWriter, "Failed to close rollouts state file.");
        } catch (Exception e3) {
            e = e3;
            bufferedWriter2 = bufferedWriter;
            Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
            nk7.f(b);
            dp2.b(bufferedWriter2, "Failed to close rollouts state file.");
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            dp2.b(bufferedWriter2, "Failed to close rollouts state file.");
            throw th;
        }
    }

    private final void h() {
        e Q;
        hjc hjcVar = (hjc) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        int i = hjcVar.a;
        ArrayList arrayList = (ArrayList) hjcVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error == null) {
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                qh7.s1(i).k4(tL_contacts_resolvedPeer.users, false);
                qh7.s1(i).d4(tL_contacts_resolvedPeer.chats, false);
                gk7.a0(i).o1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                long C1 = k97.C1(tL_contacts_resolvedPeer.peer);
                hjcVar.b.put(str, new gjc(C1));
                while (i2 < arrayList.size()) {
                    ((mkc) arrayList.get(i2)).a(Long.valueOf(C1));
                    i2++;
                }
                return;
            }
            String str2 = tL_error.text;
            if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                while (i2 < arrayList.size()) {
                    ((mkc) arrayList.get(i2)).a(Long.MAX_VALUE);
                    i2++;
                }
                return;
            }
            while (i2 < arrayList.size()) {
                ((mkc) arrayList.get(i2)).a(null);
                i2++;
            }
            String str3 = tL_error.text;
            if (str3 == null || !str3.contains("FLOOD_WAIT") || (Q = LaunchActivity.Q()) == null) {
                return;
            }
            pvb.x(null, 2131750640, h41.b0(Q), null);
        }
    }

    private final void i() {
        ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (sy5) this.e);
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
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v9, types: [boolean] */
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
        ArrayList arrayList;
        int i2;
        float f;
        long j;
        us6 us6Var;
        long j2;
        long j3;
        long j4;
        long j5;
        ArrayList arrayList2;
        boolean z;
        TLRPC.WallPaperSettings wallPaperSettings;
        int i3;
        byte b2 = 3;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        switch (this.a) {
            case 0:
                m2b m2bVar = (m2b) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.e;
                if (tL_error != null || !(tLObject instanceof TLRPC.Updates)) {
                    m2bVar.j().g0(tL_error, false);
                    return;
                }
                m2bVar.i2 = true;
                m2bVar.m3 = null;
                m2bVar.X0(inputSavedStarGift, (TLRPC.Updates) tLObject, new yya(m2bVar, (byte) 13));
                Utilities.d.b(new yza((Object) m2bVar, (Object) tLObject, (byte) 2));
                return;
            case 1:
                l1b l1bVar = (l1b) this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable = (Runnable) this.e;
                ao aoVar = l1bVar.I;
                l1bVar.i0 = false;
                if (starGift != null) {
                    ul.e3(runnable);
                    return;
                }
                g99 g99Var = l1bVar.m0;
                if (g99Var != null) {
                    g99Var.d();
                    ul.f3(new eva((byte) 3), 750L);
                }
                l1bVar.R.animate().alpha(0.0f).start();
                l1bVar.T.animate().alpha(1.0f).start();
                l1bVar.H.animate().alpha(1.0f).start();
                l1bVar.S.animate().alpha(0.0f).start();
                l1bVar.Q.animate().alpha(1.0f).start();
                l1bVar.N.setText(ul.U2(fg6.G(arrayList3.size(), "GiftCraftFailedText", new Object[0])));
                aoVar.setText(fg6.M0(2131749734, null));
                aoVar.setTranslationY(ul.M(6.0f));
                l1bVar.J.setAlpha(0.0f);
                if (l1bVar.P != null) {
                    int i4 = 0;
                    while (true) {
                        q15[] q15VarArr = l1bVar.P;
                        if (i4 < q15VarArr.length) {
                            ul.D2(q15VarArr[i4]);
                            i4++;
                        } else {
                            l1bVar.P = null;
                        }
                    }
                }
                l1bVar.P = new q15[arrayList3.size()];
                int i5 = 0;
                while (i5 < arrayList3.size()) {
                    TL_stars.StarGift starGift2 = (TL_stars.StarGift) arrayList3.get(i5);
                    q15 q15Var = new q15(l1bVar.a0, l1bVar.a, l1bVar.getContext());
                    q15Var.h(starGift2, false, false, false, false, true);
                    q15Var.y.setVisibility(8);
                    q15Var.setRibbonColor(-3065286);
                    gf0 gf0Var = q15Var.E;
                    FrameLayout.LayoutParams e = n0f.e(42, 42, 17);
                    q15Var.F = e;
                    gf0Var.setLayoutParams(e);
                    int i6 = i5 + 1;
                    boolean z2 = i6 >= arrayList3.size();
                    LinearLayout linearLayout = l1bVar.O;
                    l1bVar.P[i5] = q15Var;
                    linearLayout.addView(q15Var, n0f.q(74, 74, 0.0f, 51, 0, 0, z2 ? 0 : 6, 0));
                    i5 = i6;
                }
                return;
            case 2:
                w8b w8bVar = (w8b) this.b;
                vl1 vl1Var = (vl1) this.c;
                String str = (String) this.d;
                k9b k9bVar = (k9b) this.e;
                l9b l9bVar = w8bVar.x;
                if (vl1Var != null) {
                    l9bVar.V.o(str, vl1Var);
                    if (!k9bVar.b && (i = k9bVar.a) >= 0) {
                        View m = l9bVar.U.m(i);
                        if (m instanceof w8b) {
                            w8bVar.r.e = vl1Var;
                            w8b w8bVar2 = (w8b) m;
                            w8bVar2.b.u0.d(false, false);
                            w8bVar2.g(false);
                        }
                    }
                }
                l9bVar.c0();
                return;
            case 3:
                x8b x8bVar = (x8b) this.b;
                vl1 vl1Var2 = (vl1) this.c;
                String str2 = (String) this.d;
                ekc ekcVar = (ekc) this.e;
                x8bVar.k = false;
                x8bVar.d = vl1Var2;
                x8bVar.g = str2;
                v8b v8bVar = (v8b) ekcVar.run();
                if (v8bVar != null) {
                    v8bVar.e(x8bVar, true);
                    return;
                }
                return;
            case 4:
                bbb bbbVar = (bbb) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                zab zabVar = (zab) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (!(tLObject2 instanceof TLRPC.TL_messageMediaDocument)) {
                    bbbVar.i();
                    bbbVar.n(tL_error2);
                    return;
                } else {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject2;
                    zabVar.e = yw6.c0(tL_messageMediaDocument.document, zabVar.c);
                    zabVar.f = tL_messageMediaDocument;
                    bbbVar.b();
                    return;
                }
            case 5:
                bbb bbbVar2 = (bbb) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ug8 ug8Var = (ug8) this.d;
                yab yabVar = (yab) this.e;
                bbbVar2.H = true;
                bbbVar2.I = (yab[]) arrayList4.toArray(new yab[0]);
                ug8Var.a(yabVar);
                return;
            case 6:
                vh8 vh8Var = (vh8) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) this.e;
                vh8Var.V1 = 0;
                if (tL_error3 != null || !(tLObject3 instanceof Vector)) {
                    xj.c0(vh8Var.a, tL_error3, vh8Var.B1, tL_messages_getAttachedStickers, new Object[0]);
                    vh8Var.dismiss();
                    return;
                }
                Vector vector = (Vector) tLObject3;
                if (vector.objects.isEmpty()) {
                    vh8Var.dismiss();
                    return;
                }
                if (vector.objects.size() == 1) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(0);
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    vh8Var.L1 = tL_inputStickerSetID;
                    TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                    tL_inputStickerSetID.id = stickerSet2.id;
                    tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                    vh8Var.G0();
                    return;
                }
                ArrayList arrayList5 = new ArrayList();
                vh8Var.M1 = arrayList5;
                arrayList5.addAll(vector.objects);
                vh8Var.i1.setLayoutParams(n0f.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                vh8Var.m1.setVisibility(8);
                vh8Var.z1[0].setVisibility(8);
                vh8Var.j1.f();
                return;
            case 7:
                icb icbVar = (icb) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                yw6 yw6Var = (yw6) this.e;
                icbVar.V1 = 0;
                if (tL_error4 != null) {
                    icbVar.dismiss();
                    e eVar = icbVar.B1;
                    if (eVar != null) {
                        pvb.x(null, 2131754378, h41.b0(eVar), null);
                        return;
                    }
                    return;
                }
                dj8 dj8Var = new dj8(icbVar, b2);
                dj8Var.addTarget(icbVar.b);
                TransitionManager.beginDelayedTransition(icbVar.c, dj8Var);
                icbVar.n1.setVisibility(0);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject4;
                icbVar.I1 = tL_messages_stickerSet;
                yw6Var.M1(tL_messages_stickerSet, false);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = icbVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents.isEmpty()) {
                    icbVar.dismiss();
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = icbVar.I1;
                icbVar.X1 = (tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || stickerSet.masks) ? false : true;
                icbVar.y0();
                yw6Var.s1(icbVar.I1);
                icbVar.Q0();
                icbVar.O0();
                icbVar.N0();
                icbVar.j1.f();
                return;
            case 8:
                kdb kdbVar = (kdb) this.b;
                TLObject tLObject5 = (TLObject) this.d;
                mkc mkcVar = (mkc) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                kdbVar.i = false;
                if (tLObject5 instanceof TL_stories.TL_storyAlbum) {
                    pdb a = pdb.a((TL_stories.TL_storyAlbum) tLObject5);
                    kdbVar.h.add(a);
                    kdbVar.g(true);
                    mkcVar.a(a);
                    return;
                }
                if (tL_error5 == null || (S = LaunchActivity.S()) == null) {
                    c = 0;
                } else {
                    c = 0;
                    h41.b0(S).g0(tL_error5, false);
                }
                yt7 f2 = yt7.f(kdbVar.a);
                Object[] objArr = new Object[2];
                objArr[c] = Long.valueOf(kdbVar.b);
                objArr[1] = kdbVar;
                f2.k(yt7.m3, objArr);
                return;
            case 9:
                int i7 = 2;
                int i8 = 5;
                int i9 = 4;
                odb odbVar = (odb) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                gk7 gk7Var = (gk7) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                int i10 = odbVar.f;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b3 = odbVar.e;
                sb.append((int) b3);
                sb.append("{");
                long j6 = odbVar.d;
                sb.append(j6);
                sb.append("} saveCache {");
                sb.append(vdb.k0(arrayList6));
                to9.s("}", sb);
                try {
                    SQLiteDatabase sQLiteDatabase = gk7Var.b;
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO profile_stories VALUES(?, ?, ?, ?, ?, ?)");
                    try {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("DELETE FROM profile_stories_albums_links WHERE dialog_id = " + j6 + " AND album_id = " + i10).stepThis().dispose();
                        sQLitePreparedStatement3 = sQLiteDatabase.executeFast("REPLACE INTO profile_stories_albums_links VALUES(?, ?, ?, ?)");
                        int i11 = 0;
                        while (i11 < arrayList6.size()) {
                            TL_stories.StoryItem storyItem = ((k97) arrayList6.get(i11)).l;
                            if (storyItem == null) {
                                arrayList = arrayList6;
                                i2 = i9;
                            } else {
                                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(storyItem.getObjectSize());
                                storyItem.serializeToStream(nativeByteBuffer);
                                executeFast.requery();
                                executeFast.bindLong(1, j6);
                                executeFast.bindInteger(i7, storyItem.id);
                                executeFast.bindByteBuffer(3, nativeByteBuffer);
                                executeFast.bindInteger(i9, b3);
                                executeFast.bindInteger(i8, odbVar.m.contains(Integer.valueOf(storyItem.id)) ? 1 : 0);
                                arrayList = arrayList6;
                                executeFast.bindInteger(6, arrayList7.indexOf(Integer.valueOf(storyItem.id)) + 1);
                                executeFast.step();
                                nativeByteBuffer.reuse();
                                sQLitePreparedStatement3.requery();
                                sQLitePreparedStatement3.bindLong(1, j6);
                                i8 = 5;
                                sQLitePreparedStatement3.bindInteger(2, i10);
                                sQLitePreparedStatement3.bindInteger(3, storyItem.id);
                                i2 = 4;
                                sQLitePreparedStatement3.bindInteger(4, i11);
                                sQLitePreparedStatement3.step();
                            }
                            i11++;
                            i9 = i2;
                            arrayList6 = arrayList;
                            i7 = 2;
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
                            gk7Var.p(th, b);
                            ul.e3(new ldb(odbVar, b));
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
                ul.e3(new ldb(odbVar, b));
                return;
            case 10:
                ufb ufbVar = (ufb) this.b;
                String str3 = (String) this.c;
                int[][] iArr = (int[][]) this.d;
                mkc mkcVar2 = (mkc) this.e;
                ufbVar.getClass();
                lmc lmcVar = new lmc();
                lmcVar.J = true;
                lmcVar.Z = ufbVar.c1;
                lmcVar.h = ufbVar.k0;
                lmcVar.i = ufbVar.l0;
                lmcVar.k = ufbVar.i0;
                lmcVar.l = ufbVar.j0;
                File file = ufbVar.P0;
                lmcVar.B = file == null ? null : file.getPath();
                File file2 = ufbVar.W0;
                lmcVar.D = file2 == null ? null : file2.getPath();
                File file3 = ufbVar.X0;
                lmcVar.E = file3 == null ? null : file3.getPath();
                File file4 = ufbVar.Y0;
                lmcVar.F = file4 == null ? null : file4.getPath();
                int s = MediaController.s(lmcVar.k, lmcVar.l, lmcVar.m, true);
                float f3 = 8.0f;
                if (!ufbVar.K || str3 == null || ufbVar.v()) {
                    File file5 = ufbVar.Z0;
                    if (file5 != null) {
                        lmcVar.o = file5.getAbsolutePath();
                    } else {
                        lmcVar.o = str3;
                    }
                    lmcVar.I = true;
                    lmcVar.L = ufbVar.S;
                    if (ufbVar.v()) {
                        int i12 = 0;
                        boolean z3 = false;
                        while (i12 < ufbVar.T.size()) {
                            ufb ufbVar2 = (ufb) ufbVar.T.get(i12);
                            if (ufbVar2.K) {
                                ufbVar2.k0 = Math.max(ufbVar2.k0, iArr[i12][1]);
                                ufbVar2.l0 = Math.max(ufbVar2.l0, iArr[i12][2]);
                                ufbVar2.h0 = Math.max(ufbVar2.h0, iArr[i12][4]);
                                z3 = true;
                            }
                            i12++;
                            z3 = z3;
                        }
                        ArrayList a2 = kmc.a(ufbVar);
                        lmcVar.M = a2;
                        if (z3) {
                            int size = a2.size();
                            kmc kmcVar = null;
                            long j7 = 0;
                            int i13 = 0;
                            while (i13 < size) {
                                Object obj = a2.get(i13);
                                i13++;
                                kmc kmcVar2 = (kmc) obj;
                                float f4 = f3;
                                if (kmcVar2.b) {
                                    long j8 = kmcVar2.o;
                                    if (j8 > j7) {
                                        j7 = j8;
                                        kmcVar = kmcVar2;
                                    }
                                }
                                f3 = f4;
                            }
                            f = f3;
                            if (kmcVar != null) {
                                float f5 = kmcVar.o;
                                float f6 = kmcVar.k;
                                float f7 = kmcVar.j;
                                long j9 = (long) ((f6 - f7) * f5);
                                ufbVar.h0 = j9;
                                lmcVar.v = j9;
                                lmcVar.r = j9;
                                j = -(kmcVar.f + ((long) (f7 * f5)));
                                kmcVar.f = j;
                                ArrayList arrayList8 = lmcVar.M;
                                int size2 = arrayList8.size();
                                int i14 = 0;
                                while (i14 < size2) {
                                    Object obj2 = arrayList8.get(i14);
                                    i14++;
                                    kmc kmcVar3 = (kmc) obj2;
                                    if (kmcVar3.b && kmcVar3 != kmcVar) {
                                        kmcVar3.f += j;
                                    }
                                }
                                lmcVar.a = -1L;
                                lmcVar.b = -1L;
                                lmcVar.t = true;
                                lmcVar.j = -1;
                                lmcVar.u = 1.0f;
                                lmcVar.m = -1;
                                lmcVar.n = 30;
                                lmcVar.q = (long) (((ufbVar.h0 / 1000.0f) * s) / f);
                                lmcVar.A = null;
                            }
                        } else {
                            long j10 = ufbVar.S0;
                            ufbVar.h0 = j10;
                            lmcVar.v = j10;
                            lmcVar.r = j10;
                            f = 8.0f;
                        }
                    } else {
                        f = 8.0f;
                        if (ufbVar.o0 != null) {
                            long j11 = (long) ((ufbVar.t0 - ufbVar.s0) * ufbVar.q0);
                            ufbVar.h0 = j11;
                            lmcVar.v = j11;
                            lmcVar.r = j11;
                        } else if (ufbVar.y != null) {
                            long j12 = (long) ((ufbVar.F - ufbVar.E) * ufbVar.C);
                            ufbVar.h0 = j12;
                            lmcVar.v = j12;
                            lmcVar.r = j12;
                        } else {
                            long j13 = ufbVar.S0;
                            ufbVar.h0 = j13;
                            lmcVar.v = j13;
                            lmcVar.r = j13;
                        }
                    }
                    j = 0;
                    lmcVar.a = -1L;
                    lmcVar.b = -1L;
                    lmcVar.t = true;
                    lmcVar.j = -1;
                    lmcVar.u = 1.0f;
                    lmcVar.m = -1;
                    lmcVar.n = 30;
                    lmcVar.q = (long) (((ufbVar.h0 / 1000.0f) * s) / f);
                    lmcVar.A = null;
                } else {
                    lmcVar.o = str3;
                    lmcVar.I = false;
                    lmcVar.n = Math.min(59, iArr[0][7]);
                    int C = MediaController.C(str3);
                    if (C == -1) {
                        C = iArr[0][3];
                    }
                    lmcVar.j = C;
                    if (C >= 1000000 || (arrayList2 = ufbVar.T0) == null || arrayList2.isEmpty()) {
                        int i15 = lmcVar.j;
                        if (i15 < 500000) {
                            lmcVar.m = 2500000;
                            lmcVar.j = -1;
                        } else {
                            lmcVar.m = Utilities.j(i15, 3000000, 500000);
                        }
                    } else {
                        lmcVar.m = 2000000;
                        lmcVar.j = -1;
                    }
                    StringBuilder sb2 = new StringBuilder("story bitrate, original = ");
                    sb2.append(lmcVar.j);
                    sb2.append(" => ");
                    f10.q(lmcVar.m, sb2);
                    int i16 = iArr[0][4];
                    long j14 = i16;
                    ufbVar.h0 = j14;
                    lmcVar.v = j14 * 1000;
                    float f8 = j14;
                    long j15 = ((long) (ufbVar.Z * f8)) * 1000;
                    lmcVar.a = j15;
                    long j16 = ((long) (ufbVar.a0 * f8)) * 1000;
                    lmcVar.b = j16;
                    lmcVar.r = j16 - j15;
                    lmcVar.u = ufbVar.P;
                    lmcVar.t = ufbVar.Y;
                    lmcVar.q = (long) ez6.d(i16 / 1000.0f, s, 8.0f, r2[5]);
                    lmcVar.q = Math.max(ufbVar.L.length(), lmcVar.q);
                    lmcVar.A = ufbVar.a1;
                    File file6 = ufbVar.Q0;
                    lmcVar.C = file6 != null ? file6.getPath() : null;
                    j = 0;
                }
                lmcVar.R = ufbVar.a;
                lmcVar.T = ufbVar.z0;
                lmcVar.S = ufbVar.y0;
                lmcVar.c = -1L;
                us6 us6Var2 = ufbVar.m0;
                if (us6Var2 != null) {
                    us6Var = us6Var2.clone();
                    lmcVar.H = us6Var;
                } else {
                    us6Var = new us6();
                    lmcVar.H = us6Var;
                }
                us6Var.B = new Matrix();
                lmcVar.H.B.set(ufbVar.n0);
                lmcVar.G = ufbVar.T0;
                lmcVar.P = Integer.valueOf(ufbVar.A0);
                lmcVar.Q = Integer.valueOf(ufbVar.B0);
                lmcVar.U = true;
                lmcVar.K = ufbVar.d1;
                lmcVar.a0.clear();
                if (ufbVar.v() && !ufbVar.Y) {
                    ArrayList arrayList9 = lmcVar.M;
                    int size3 = arrayList9.size();
                    int i17 = 0;
                    while (i17 < size3) {
                        Object obj3 = arrayList9.get(i17);
                        i17++;
                        kmc kmcVar4 = (kmc) obj3;
                        if (kmcVar4.b && kmcVar4.e > 0.0f && !kmcVar4.c) {
                            MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo = new MediaCodecVideoConvertor.MixedSoundInfo(kmcVar4.d);
                            mixedSoundInfo.volume = kmcVar4.e;
                            float f9 = kmcVar4.j;
                            float f10 = kmcVar4.o;
                            mixedSoundInfo.audioOffset = ((long) (f9 * f10)) * 1000;
                            mixedSoundInfo.startTime = kmcVar4.f * 1000;
                            mixedSoundInfo.duration = ((long) ((kmcVar4.k - f9) * f10)) * 1000;
                            lmcVar.a0.add(mixedSoundInfo);
                        }
                    }
                }
                File file7 = ufbVar.o0;
                if (file7 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo2 = new MediaCodecVideoConvertor.MixedSoundInfo(file7.getAbsolutePath());
                    mixedSoundInfo2.volume = ufbVar.u0;
                    float f11 = ufbVar.s0;
                    float f12 = ufbVar.q0;
                    long j17 = ((long) (f11 * f12)) * 1000;
                    mixedSoundInfo2.audioOffset = j17;
                    if (ufbVar.K) {
                        long j18 = ((long) (ufbVar.r0 - (ufbVar.Z * ufbVar.h0))) * 1000;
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
                    mixedSoundInfo2.duration = ((long) ((ufbVar.t0 - f11) * f12)) * 1000;
                    lmcVar.a0.add(mixedSoundInfo2);
                }
                String str4 = ufbVar.y;
                if (str4 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo3 = new MediaCodecVideoConvertor.MixedSoundInfo(str4);
                    mixedSoundInfo3.volume = ufbVar.G;
                    float f13 = ufbVar.E;
                    float f14 = ufbVar.C;
                    long j20 = ((long) (f13 * f14)) * 1000;
                    mixedSoundInfo3.audioOffset = j20;
                    if (ufbVar.K) {
                        long j21 = ((long) (ufbVar.D - (ufbVar.Z * ufbVar.h0))) * 1000;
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
                    mixedSoundInfo3.duration = ((long) ((ufbVar.F - f13) * f14)) * 1000;
                    lmcVar.a0.add(mixedSoundInfo3);
                }
                mkcVar2.a(lmcVar);
                return;
            case 11:
                gsb gsbVar = (gsb) this.b;
                wd wdVar = (wd) this.e;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.c;
                try {
                    wdVar.dismiss();
                } catch (Exception e2) {
                    if4.g(e2, true);
                }
                if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                    qh7.s1(gsbVar.d).K3(0);
                    return;
                }
                if (tL_error6 == null || tL_error6.code != -1000) {
                    String M0 = fg6.M0(2131751063, null);
                    if (tL_error6 != null) {
                        StringBuilder l = f10.l(M0, "\n");
                        l.append(tL_error6.text);
                        M0 = l.toString();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(gsbVar.getContext());
                    String M02 = fg6.M0(R.string.AppName, null);
                    wd wdVar2 = alertDialog$Builder.a;
                    wdVar2.S = M02;
                    wdVar2.U = M0;
                    f10.u(null, 2131747506, alertDialog$Builder, null);
                    return;
                }
                return;
            case 12:
                TLObject tLObject7 = (TLObject) this.d;
                qvb qvbVar = (qvb) this.b;
                rvb rvbVar = (rvb) this.c;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.e;
                svb.A--;
                if (tLObject7 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme2 = (TLRPC.TL_theme) tLObject7;
                    TLRPC.ThemeSettings themeSettings = tL_theme2.settings.size() > 0 ? tL_theme2.settings.get(0) : null;
                    if (qvbVar == null || themeSettings == null) {
                        TLRPC.Document document = tL_theme2.document;
                        if (document != null && document.id != tL_theme.document.id) {
                            if (qvbVar != null) {
                                qvbVar.r = tL_theme2;
                            } else {
                                rvbVar.G = tL_theme2;
                                rvbVar.H = false;
                                rvbVar.h0 = null;
                                rvbVar.i0 = null;
                                yt7.f(rvbVar.F).a(rvbVar, yt7.a2);
                                yt7.f(rvbVar.F).a(rvbVar, yt7.b2);
                                df4 H = df4.H(rvbVar.F);
                                TLRPC.TL_theme tL_theme3 = rvbVar.G;
                                H.Z(tL_theme3.document, tL_theme3, 1, 1);
                            }
                        }
                    } else {
                        if (rvb.a(qvbVar, themeSettings)) {
                            z = false;
                        } else {
                            rvb.g(qvbVar, themeSettings);
                            rvb rvbVar2 = svb.I;
                            if (rvbVar2 == rvbVar && rvbVar2.Z == qvbVar.a) {
                                svb.t1(false, false);
                                svb.J(a.b, false);
                                rvb rvbVar3 = svb.I;
                                svb.K1(rvbVar3, svb.J == rvbVar3, -1, null);
                            }
                            z = true;
                        }
                        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                        qvbVar.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                        r12 = z;
                    }
                    if (svb.A != 0) {
                        svb.B = (int) (System.currentTimeMillis() / 1000);
                        svb.y1(r12, false);
                        return;
                    }
                    return;
                }
                r12 = false;
                if (svb.A != 0) {
                }
                break;
            case 13:
                ((m71) this.b).a(svb.S0((File) this.c, (String) this.d, (String[]) this.e));
                return;
            case 14:
                n5c n5cVar = (n5c) this.b;
                TLObject tLObject8 = (TLObject) this.d;
                String str5 = (String) this.c;
                wd wdVar3 = (wd) this.e;
                r5c r5cVar = n5cVar.a;
                if (tLObject8 != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject8;
                    for (int i18 = 0; i18 < updates.updates.size(); i18++) {
                        if (updates.updates.get(i18) instanceof TL_update.TL_updateMessageID) {
                            TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) updates.updates.get(i18);
                            TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
                            tL_messageActionTopicCreate.title = str5;
                            TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                            tL_messageService.action = tL_messageActionTopicCreate;
                            tL_messageService.peer_id = r5cVar.getMessagesController().y1(r5cVar.a);
                            tL_messageService.dialog_id = r5cVar.a;
                            tL_messageService.id = tL_updateMessageID.id;
                            tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                            ArrayList arrayList10 = new ArrayList();
                            i3 = ((e) r5cVar).currentAccount;
                            arrayList10.add(new k97(i3, tL_messageService, false, false));
                            TLRPC.Chat M03 = r5cVar.getMessagesController().M0(Long.valueOf(-r5cVar.a));
                            TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                            tL_forumTopic.id = tL_updateMessageID.id;
                            long j23 = r5cVar.b;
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
                            tL_forumTopic.from_id = r5cVar.getMessagesController().y1(r5cVar.getUserConfig().n);
                            tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                            tL_forumTopic.icon_color = r5cVar.F;
                            gw1 gw1Var = r5cVar.E;
                            if (gw1Var != null) {
                                gw1Var.gb();
                                gw1Var.kb();
                                gw1Var.Pb(arrayList10, M03, tL_messageService.id, 1, 1, tL_forumTopic);
                                gw1Var.c = true;
                                gw1Var.N6();
                                gw1Var.yd(true);
                                gw1Var.p1.n(true);
                                gw1Var.Ed();
                                gw1Var.g2.setCurrentTopic(gw1Var.c());
                                gw1Var.Bd(true);
                                gw1Var.Qc(true);
                                gw1Var.D7(true);
                                gw1Var.H4(true, true);
                                gw1Var.Za();
                                r5cVar.getMessagesController().j4.q(r5cVar.a, tL_forumTopic, true);
                                r5cVar.finishFragment();
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", -r5cVar.a);
                                bundle.putInt("message_id", 1);
                                bundle.putInt("unread_count", 0);
                                bundle.putBoolean("historyPreloaded", false);
                                gw1 gw1Var2 = new gw1(bundle);
                                gw1Var2.Pb(arrayList10, M03, tL_messageService.id, 1, 1, tL_forumTopic);
                                gw1Var2.c = true;
                                r5cVar.getMessagesController().j4.q(r5cVar.a, tL_forumTopic, true);
                                r5cVar.presentFragment(gw1Var2);
                            }
                        }
                    }
                }
                wdVar3.dismiss();
                return;
            case 15:
                d9c d9cVar = (d9c) this.b;
                sy5 sy5Var = (sy5) this.c;
                qh7 qh7Var = (qh7) this.d;
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) this.e;
                sy5Var.v();
                qh7Var.j4.t(-d9cVar.f, tL_forumTopic2.id, !tL_forumTopic2.pinned, d9cVar.s);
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

    public /* synthetic */ zza(hjc hjcVar, String str, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 23;
        this.b = hjcVar;
        this.e = str;
        this.c = tL_error;
        this.d = tLObject;
    }

    public /* synthetic */ zza(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 25;
        this.d = tLObject;
        this.c = tL_error;
        this.b = context;
        this.e = runnable;
    }

    public /* synthetic */ zza(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ zza(Object obj, TLObject tLObject, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.c = obj2;
        this.e = obj3;
    }

    public /* synthetic */ zza(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.e = obj2;
        this.c = tL_error;
    }

    public /* synthetic */ zza(TLObject tLObject, qvb qvbVar, rvb rvbVar, TLRPC.TL_theme tL_theme) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = qvbVar;
        this.c = rvbVar;
        this.e = tL_theme;
    }
}
