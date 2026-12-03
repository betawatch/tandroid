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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zxa(lqb lqbVar, pd pdVar, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 11;
        this.b = lqbVar;
        this.e = pdVar;
        this.d = tLObject;
        this.c = tL_error;
    }

    private final void a() {
        o9c o9cVar = (o9c) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        TLRPC.TL_textWithEntities tL_textWithEntities = (TLRPC.TL_textWithEntities) this.e;
        y8c y8cVar = o9cVar.u1;
        n9c n9cVar = o9cVar.D1;
        o9cVar.h1 = null;
        if (tL_error != null && "TRANSLATIONS_DISABLED_ALT".equalsIgnoreCase(tL_error.text)) {
            o9cVar.O0();
            return;
        }
        if (tLObject instanceof TLRPC.TL_messages_translateResult) {
            TLRPC.TL_messages_translateResult tL_messages_translateResult = (TLRPC.TL_messages_translateResult) tLObject;
            if (!tL_messages_translateResult.result.isEmpty() && tL_messages_translateResult.result.get(0) != null && tL_messages_translateResult.result.get(0).text != null) {
                o9cVar.K1 = false;
                TLRPC.TL_textWithEntities G0 = o9c.G0(tL_textWithEntities, tL_messages_translateResult.result.get(0));
                SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(G0.text);
                s87.b(valueOf, G0.entities, false, true, false, false, 0);
                o9cVar.v1.setText(o9cVar.H0(valueOf));
                n9cVar.D(y8cVar);
                return;
            }
        }
        if (o9cVar.K1) {
            o9cVar.dismiss();
            ds7.e().k(ds7.S4, 1, of6.M0(2131743587, null));
            return;
        }
        ttb.x(null, 2131743587, new b41((FrameLayout) o9cVar.b, o9cVar.H0), null);
        j9c j9cVar = o9cVar.s1.e;
        String str = o9cVar.r1;
        o9cVar.q1 = str;
        j9cVar.setText(o9c.E0(str, null, null));
        n9cVar.D(y8cVar);
    }

    private final void b() {
        yac yacVar = (yac) this.b;
        s87 s87Var = (s87) this.c;
        t21 t21Var = (t21) this.d;
        pq2 pq2Var = (pq2) this.e;
        s87Var.k.originalLanguage = "und";
        yacVar.getMessagesStorage().Z1(t21Var.a, s87Var.k);
        yacVar.L.remove(t21Var);
        pq2Var.a("und");
    }

    private final void c() {
        yac yacVar = (yac) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        String str = (String) this.d;
        wac wacVar = (wac) this.e;
        storyItem.detectedLng = str;
        yacVar.getMessagesController().O1().k.h(storyItem.dialogId, storyItem);
        yacVar.J.remove(wacVar);
    }

    private final void d() {
        ((TwoStepVerificationActivity) this.b).o0((byte[]) this.c, (TLObject) this.d, (byte[]) this.e);
    }

    private final void e() {
        odc odcVar = (odc) this.b;
        TLObject tLObject = (TLObject) this.d;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        if (tLObject instanceof TLRPC.TL_boolTrue) {
            odcVar.l0(new bac(odcVar, str, (byte) 4));
            return;
        }
        if (tL_error == null || tL_error.text.startsWith("CODE_INVALID")) {
            odcVar.D0();
        } else if (!tL_error.text.startsWith("FLOOD_WAIT")) {
            odcVar.L0(of6.M0(2131743572, null), tL_error.text);
        } else {
            int intValue = Utilities.z(tL_error.text).intValue();
            odcVar.L0(of6.M0(2131743572, null), of6.a0("FloodWaitTime", null, 2131750638, intValue < 60 ? of6.G(intValue, "Seconds", new Object[0]) : of6.G(intValue / 60, "Minutes", new Object[0])));
        }
    }

    private final void f() {
        uec uecVar = (uec) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        HashSet hashSet = (HashSet) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        int i = uecVar.a;
        yg7.s1(i).i4(arrayList, true);
        ArrayList arrayList3 = uecVar.b;
        boolean isEmpty = arrayList3.isEmpty();
        int i2 = 0;
        while (i2 < arrayList3.size()) {
            tec tecVar = (tec) arrayList3.get(i2);
            if (tecVar == null || tecVar.a() <= 0 || hashSet.contains(Long.valueOf(tecVar.b))) {
                arrayList3.remove(i2);
                i2--;
            }
            i2++;
        }
        arrayList3.addAll(arrayList2);
        boolean isEmpty2 = arrayList3.isEmpty();
        uecVar.c = true;
        uecVar.d = false;
        if (isEmpty != isEmpty2) {
            ds7.f(i).k(ds7.e3, new Object[0]);
        }
        uecVar.e();
        if (uecVar.e) {
            uecVar.e = false;
            uecVar.d();
        }
    }

    private final void g() {
        String e;
        BufferedWriter bufferedWriter;
        ns2 ns2Var = (ns2) this.b;
        String str = (String) this.c;
        Map map = (Map) this.d;
        List list = (List) this.e;
        vj7 vj7Var = (vj7) ns2Var.a;
        AtomicMarkableReference atomicMarkableReference = (AtomicMarkableReference) ns2Var.h;
        if (((String) atomicMarkableReference.getReference()) != null) {
            vj7Var.i(str, (String) atomicMarkableReference.getReference());
        }
        if (!map.isEmpty()) {
            vj7Var.h(str, map, false);
        }
        if (list.isEmpty()) {
            return;
        }
        File b = vj7Var.a.b(str, "rollouts-state");
        if (list.isEmpty()) {
            vj7.g(b, "Rollout state is empty for session: " + str);
            return;
        }
        BufferedWriter bufferedWriter2 = null;
        try {
            try {
                e = vj7.e(list);
                bufferedWriter = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(b), vj7.b));
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            bufferedWriter.write(e);
            bufferedWriter.flush();
            yo2.b(bufferedWriter, "Failed to close rollouts state file.");
        } catch (Exception e3) {
            e = e3;
            bufferedWriter2 = bufferedWriter;
            Log.w("FirebaseCrashlytics", "Error serializing rollouts state.", e);
            vj7.f(b);
            yo2.b(bufferedWriter2, "Failed to close rollouts state file.");
        } catch (Throwable th2) {
            th = th2;
            bufferedWriter2 = bufferedWriter;
            yo2.b(bufferedWriter2, "Failed to close rollouts state file.");
            throw th;
        }
    }

    private final void h() {
        e Q;
        khc khcVar = (khc) this.b;
        String str = (String) this.e;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
        TLObject tLObject = (TLObject) this.d;
        int i = khcVar.a;
        ArrayList arrayList = (ArrayList) khcVar.c.remove(str);
        if (arrayList != null) {
            int i2 = 0;
            if (tL_error == null) {
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) tLObject;
                yg7.s1(i).i4(tL_contacts_resolvedPeer.users, false);
                yg7.s1(i).b4(tL_contacts_resolvedPeer.chats, false);
                oj7.a0(i).n1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, false, true);
                long B1 = s87.B1(tL_contacts_resolvedPeer.peer);
                khcVar.b.put(str, new jhc(B1));
                while (i2 < arrayList.size()) {
                    ((pic) arrayList.get(i2)).a(Long.valueOf(B1));
                    i2++;
                }
                return;
            }
            String str2 = tL_error.text;
            if (str2 != null && "STARREF_EXPIRED".equals(str2)) {
                while (i2 < arrayList.size()) {
                    ((pic) arrayList.get(i2)).a(Long.MAX_VALUE);
                    i2++;
                }
                return;
            }
            while (i2 < arrayList.size()) {
                ((pic) arrayList.get(i2)).a(null);
                i2++;
            }
            String str3 = tL_error.text;
            if (str3 == null || !str3.contains("FLOOD_WAIT") || (Q = LaunchActivity.Q()) == null) {
                return;
            }
            ttb.x(null, 2131750639, b41.b0(Q), null);
        }
    }

    private final void i() {
        ((VideoAds) this.b).lambda$show$14((Context) this.c, (TLRPC.TL_sponsoredMessage) this.d, (by5) this.e);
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
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v9, types: [boolean] */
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
        cs6 cs6Var;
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
                p0b p0bVar = (p0b) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                TLObject tLObject = (TLObject) this.d;
                TL_stars.InputSavedStarGift inputSavedStarGift = (TL_stars.InputSavedStarGift) this.e;
                if (tL_error != null || !(tLObject instanceof TLRPC.Updates)) {
                    p0bVar.j().g0(tL_error, false);
                    return;
                }
                p0bVar.i2 = true;
                p0bVar.m3 = null;
                p0bVar.X0(inputSavedStarGift, (TLRPC.Updates) tLObject, new axa(p0bVar, (byte) 13));
                Utilities.d.c(new jca((Object) p0bVar, (Object) tLObject, (byte) 21));
                return;
            case 1:
                oza ozaVar = (oza) this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                Runnable runnable = (Runnable) this.e;
                un unVar = ozaVar.I;
                ozaVar.i0 = false;
                if (starGift != null) {
                    ol.d3(runnable);
                    return;
                }
                n79 n79Var = ozaVar.m0;
                if (n79Var != null) {
                    n79Var.d();
                    ol.e3(new gya((byte) 1), 750L);
                }
                ozaVar.R.animate().alpha(0.0f).start();
                ozaVar.T.animate().alpha(1.0f).start();
                ozaVar.H.animate().alpha(1.0f).start();
                ozaVar.S.animate().alpha(0.0f).start();
                ozaVar.Q.animate().alpha(1.0f).start();
                ozaVar.N.setText(ol.T2(of6.G(arrayList3.size(), "GiftCraftFailedText", new Object[0])));
                unVar.setText(of6.M0(2131749733, null));
                unVar.setTranslationY(ol.M(6.0f));
                ozaVar.J.setAlpha(0.0f);
                if (ozaVar.P != null) {
                    int i4 = 0;
                    while (true) {
                        a15[] a15VarArr = ozaVar.P;
                        if (i4 < a15VarArr.length) {
                            ol.C2(a15VarArr[i4]);
                            i4++;
                        } else {
                            ozaVar.P = null;
                        }
                    }
                }
                ozaVar.P = new a15[arrayList3.size()];
                int i5 = 0;
                while (i5 < arrayList3.size()) {
                    TL_stars.StarGift starGift2 = (TL_stars.StarGift) arrayList3.get(i5);
                    a15 a15Var = new a15(ozaVar.a0, ozaVar.a, ozaVar.getContext());
                    a15Var.h(starGift2, false, false, false, false, true);
                    a15Var.y.setVisibility(8);
                    a15Var.setRibbonColor(-3065286);
                    af0 af0Var = a15Var.E;
                    FrameLayout.LayoutParams e = sye.e(42, 42, 17);
                    a15Var.F = e;
                    af0Var.setLayoutParams(e);
                    int i6 = i5 + 1;
                    boolean z2 = i6 >= arrayList3.size();
                    LinearLayout linearLayout = ozaVar.O;
                    ozaVar.P[i5] = a15Var;
                    linearLayout.addView(a15Var, sye.q(74, 74, 0.0f, 51, 0, 0, z2 ? 0 : 6, 0));
                    i5 = i6;
                }
                return;
            case 2:
                z6b z6bVar = (z6b) this.b;
                pl1 pl1Var = (pl1) this.c;
                String str = (String) this.d;
                n7b n7bVar = (n7b) this.e;
                o7b o7bVar = z6bVar.x;
                if (pl1Var != null) {
                    o7bVar.V.o(str, pl1Var);
                    if (!n7bVar.b && (i = n7bVar.a) >= 0) {
                        View m = o7bVar.U.m(i);
                        if (m instanceof z6b) {
                            z6bVar.r.e = pl1Var;
                            z6b z6bVar2 = (z6b) m;
                            z6bVar2.b.u0.d(false, false);
                            z6bVar2.g(false);
                        }
                    }
                }
                o7bVar.c0();
                return;
            case 3:
                a7b a7bVar = (a7b) this.b;
                pl1 pl1Var2 = (pl1) this.c;
                String str2 = (String) this.d;
                hic hicVar = (hic) this.e;
                a7bVar.k = false;
                a7bVar.d = pl1Var2;
                a7bVar.g = str2;
                y6b y6bVar = (y6b) hicVar.run();
                if (y6bVar != null) {
                    y6bVar.e(a7bVar, true);
                    return;
                }
                return;
            case 4:
                e9b e9bVar = (e9b) this.b;
                TLObject tLObject2 = (TLObject) this.d;
                c9b c9bVar = (c9b) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (!(tLObject2 instanceof TLRPC.TL_messageMediaDocument)) {
                    e9bVar.i();
                    e9bVar.n(tL_error2);
                    return;
                } else {
                    TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) tLObject2;
                    c9bVar.e = gw6.c0(tL_messageMediaDocument.document, c9bVar.c);
                    c9bVar.f = tL_messageMediaDocument;
                    e9bVar.b();
                    return;
                }
            case 5:
                e9b e9bVar2 = (e9b) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ef8 ef8Var = (ef8) this.d;
                b9b b9bVar = (b9b) this.e;
                e9bVar2.H = true;
                e9bVar2.I = (b9b[]) arrayList4.toArray(new b9b[0]);
                ef8Var.a(b9bVar);
                return;
            case 6:
                gg8 gg8Var = (gg8) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_messages_getAttachedStickers tL_messages_getAttachedStickers = (TLRPC.TL_messages_getAttachedStickers) this.e;
                gg8Var.V1 = 0;
                if (tL_error3 != null || !(tLObject3 instanceof Vector)) {
                    qj.c0(gg8Var.a, tL_error3, gg8Var.B1, tL_messages_getAttachedStickers, new Object[0]);
                    gg8Var.dismiss();
                    return;
                }
                Vector vector = (Vector) tLObject3;
                if (vector.objects.isEmpty()) {
                    gg8Var.dismiss();
                    return;
                }
                if (vector.objects.size() == 1) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) vector.objects.get(0);
                    TLRPC.TL_inputStickerSetID tL_inputStickerSetID = new TLRPC.TL_inputStickerSetID();
                    gg8Var.L1 = tL_inputStickerSetID;
                    TLRPC.StickerSet stickerSet2 = stickerSetCovered.set;
                    tL_inputStickerSetID.id = stickerSet2.id;
                    tL_inputStickerSetID.access_hash = stickerSet2.access_hash;
                    gg8Var.G0();
                    return;
                }
                ArrayList arrayList5 = new ArrayList();
                gg8Var.M1 = arrayList5;
                arrayList5.addAll(vector.objects);
                gg8Var.i1.setLayoutParams(sye.d(-1, -1.0f, 51, 0.0f, 0.0f, 0.0f, 48.0f));
                gg8Var.m1.setVisibility(8);
                gg8Var.z1[0].setVisibility(8);
                gg8Var.j1.f();
                return;
            case 7:
                mab mabVar = (mab) this.b;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                gw6 gw6Var = (gw6) this.e;
                mabVar.V1 = 0;
                if (tL_error4 != null) {
                    mabVar.dismiss();
                    e eVar = mabVar.B1;
                    if (eVar != null) {
                        ttb.x(null, 2131754378, b41.b0(eVar), null);
                        return;
                    }
                    return;
                }
                nh8 nh8Var = new nh8(mabVar, b2);
                nh8Var.addTarget(mabVar.b);
                TransitionManager.beginDelayedTransition(mabVar.c, nh8Var);
                mabVar.n1.setVisibility(0);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject4;
                mabVar.I1 = tL_messages_stickerSet;
                gw6Var.M1(tL_messages_stickerSet, false);
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = mabVar.I1;
                if (tL_messages_stickerSet2 != null && tL_messages_stickerSet2.documents.isEmpty()) {
                    mabVar.dismiss();
                    return;
                }
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = mabVar.I1;
                mabVar.X1 = (tL_messages_stickerSet3 == null || (stickerSet = tL_messages_stickerSet3.set) == null || stickerSet.masks) ? false : true;
                mabVar.y0();
                gw6Var.s1(mabVar.I1);
                mabVar.Q0();
                mabVar.O0();
                mabVar.N0();
                mabVar.j1.f();
                return;
            case 8:
                lbb lbbVar = (lbb) this.b;
                TLObject tLObject5 = (TLObject) this.d;
                pic picVar = (pic) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.c;
                lbbVar.i = false;
                if (tLObject5 instanceof TL_stories.TL_storyAlbum) {
                    qbb a = qbb.a((TL_stories.TL_storyAlbum) tLObject5);
                    lbbVar.h.add(a);
                    lbbVar.f(true);
                    picVar.a(a);
                    return;
                }
                if (tL_error5 == null || (S = LaunchActivity.S()) == null) {
                    c = 0;
                } else {
                    c = 0;
                    b41.b0(S).g0(tL_error5, false);
                }
                ds7 f2 = ds7.f(lbbVar.a);
                Object[] objArr = new Object[2];
                objArr[c] = Long.valueOf(lbbVar.b);
                objArr[1] = lbbVar;
                f2.k(ds7.k3, objArr);
                return;
            case 9:
                int i7 = 2;
                int i8 = 5;
                int i9 = 4;
                pbb pbbVar = (pbb) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                oj7 oj7Var = (oj7) this.d;
                ArrayList arrayList7 = (ArrayList) this.e;
                int i10 = pbbVar.f;
                StringBuilder sb = new StringBuilder("StoriesList ");
                byte b3 = pbbVar.e;
                sb.append((int) b3);
                sb.append("{");
                long j6 = pbbVar.d;
                sb.append(j6);
                sb.append("} saveCache {");
                sb.append(wbb.k0(arrayList6));
                cn9.s("}", sb);
                try {
                    SQLiteDatabase sQLiteDatabase = oj7Var.b;
                    SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO profile_stories VALUES(?, ?, ?, ?, ?, ?)");
                    try {
                        Locale locale = Locale.US;
                        sQLiteDatabase.executeFast("DELETE FROM profile_stories_albums_links WHERE dialog_id = " + j6 + " AND album_id = " + i10).stepThis().dispose();
                        sQLitePreparedStatement3 = sQLiteDatabase.executeFast("REPLACE INTO profile_stories_albums_links VALUES(?, ?, ?, ?)");
                        int i11 = 0;
                        while (i11 < arrayList6.size()) {
                            TL_stories.StoryItem storyItem = ((s87) arrayList6.get(i11)).l;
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
                                executeFast.bindInteger(i8, pbbVar.m.contains(Integer.valueOf(storyItem.id)) ? 1 : 0);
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
                            oj7Var.p(th, b);
                            ol.d3(new mbb(pbbVar, b));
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
                ol.d3(new mbb(pbbVar, b));
                return;
            case 10:
                vdb vdbVar = (vdb) this.b;
                String str3 = (String) this.c;
                int[][] iArr = (int[][]) this.d;
                pic picVar2 = (pic) this.e;
                vdbVar.getClass();
                okc okcVar = new okc();
                okcVar.J = true;
                okcVar.Z = vdbVar.c1;
                okcVar.h = vdbVar.k0;
                okcVar.i = vdbVar.l0;
                okcVar.k = vdbVar.i0;
                okcVar.l = vdbVar.j0;
                File file = vdbVar.P0;
                okcVar.B = file == null ? null : file.getPath();
                File file2 = vdbVar.W0;
                okcVar.D = file2 == null ? null : file2.getPath();
                File file3 = vdbVar.X0;
                okcVar.E = file3 == null ? null : file3.getPath();
                File file4 = vdbVar.Y0;
                okcVar.F = file4 == null ? null : file4.getPath();
                int r = MediaController.r(okcVar.k, okcVar.l, okcVar.m, true);
                float f3 = 8.0f;
                if (!vdbVar.K || str3 == null || vdbVar.v()) {
                    File file5 = vdbVar.Z0;
                    if (file5 != null) {
                        okcVar.o = file5.getAbsolutePath();
                    } else {
                        okcVar.o = str3;
                    }
                    okcVar.I = true;
                    okcVar.L = vdbVar.S;
                    if (vdbVar.v()) {
                        int i12 = 0;
                        boolean z3 = false;
                        while (i12 < vdbVar.T.size()) {
                            vdb vdbVar2 = (vdb) vdbVar.T.get(i12);
                            if (vdbVar2.K) {
                                vdbVar2.k0 = Math.max(vdbVar2.k0, iArr[i12][1]);
                                vdbVar2.l0 = Math.max(vdbVar2.l0, iArr[i12][2]);
                                vdbVar2.h0 = Math.max(vdbVar2.h0, iArr[i12][4]);
                                z3 = true;
                            }
                            i12++;
                            z3 = z3;
                        }
                        ArrayList a2 = nkc.a(vdbVar);
                        okcVar.M = a2;
                        if (z3) {
                            int size = a2.size();
                            int i13 = 0;
                            nkc nkcVar = null;
                            long j7 = 0;
                            while (i13 < size) {
                                Object obj = a2.get(i13);
                                i13++;
                                nkc nkcVar2 = (nkc) obj;
                                float f4 = f3;
                                if (nkcVar2.b) {
                                    long j8 = nkcVar2.o;
                                    if (j8 > j7) {
                                        nkcVar = nkcVar2;
                                        j7 = j8;
                                    }
                                }
                                f3 = f4;
                            }
                            f = f3;
                            if (nkcVar != null) {
                                float f5 = nkcVar.o;
                                float f6 = nkcVar.k;
                                float f7 = nkcVar.j;
                                long j9 = (long) ((f6 - f7) * f5);
                                vdbVar.h0 = j9;
                                okcVar.v = j9;
                                okcVar.r = j9;
                                j = -(nkcVar.f + ((long) (f7 * f5)));
                                nkcVar.f = j;
                                ArrayList arrayList8 = okcVar.M;
                                int size2 = arrayList8.size();
                                int i14 = 0;
                                while (i14 < size2) {
                                    Object obj2 = arrayList8.get(i14);
                                    i14++;
                                    nkc nkcVar3 = (nkc) obj2;
                                    if (nkcVar3.b && nkcVar3 != nkcVar) {
                                        nkcVar3.f += j;
                                    }
                                }
                                okcVar.a = -1L;
                                okcVar.b = -1L;
                                okcVar.t = true;
                                okcVar.j = -1;
                                okcVar.u = 1.0f;
                                okcVar.m = -1;
                                okcVar.n = 30;
                                okcVar.q = (long) (((vdbVar.h0 / 1000.0f) * r) / f);
                                okcVar.A = null;
                            }
                        } else {
                            long j10 = vdbVar.S0;
                            vdbVar.h0 = j10;
                            okcVar.v = j10;
                            okcVar.r = j10;
                            f = 8.0f;
                        }
                    } else {
                        f = 8.0f;
                        if (vdbVar.o0 != null) {
                            long j11 = (long) ((vdbVar.t0 - vdbVar.s0) * vdbVar.q0);
                            vdbVar.h0 = j11;
                            okcVar.v = j11;
                            okcVar.r = j11;
                        } else if (vdbVar.y != null) {
                            long j12 = (long) ((vdbVar.F - vdbVar.E) * vdbVar.C);
                            vdbVar.h0 = j12;
                            okcVar.v = j12;
                            okcVar.r = j12;
                        } else {
                            long j13 = vdbVar.S0;
                            vdbVar.h0 = j13;
                            okcVar.v = j13;
                            okcVar.r = j13;
                        }
                    }
                    j = 0;
                    okcVar.a = -1L;
                    okcVar.b = -1L;
                    okcVar.t = true;
                    okcVar.j = -1;
                    okcVar.u = 1.0f;
                    okcVar.m = -1;
                    okcVar.n = 30;
                    okcVar.q = (long) (((vdbVar.h0 / 1000.0f) * r) / f);
                    okcVar.A = null;
                } else {
                    okcVar.o = str3;
                    okcVar.I = false;
                    okcVar.n = Math.min(59, iArr[0][7]);
                    int B = MediaController.B(str3);
                    if (B == -1) {
                        B = iArr[0][3];
                    }
                    okcVar.j = B;
                    if (B >= 1000000 || (arrayList2 = vdbVar.T0) == null || arrayList2.isEmpty()) {
                        int i15 = okcVar.j;
                        if (i15 < 500000) {
                            okcVar.m = 2500000;
                            okcVar.j = -1;
                        } else {
                            okcVar.m = Utilities.j(i15, 3000000, 500000);
                        }
                    } else {
                        okcVar.m = 2000000;
                        okcVar.j = -1;
                    }
                    StringBuilder sb2 = new StringBuilder("story bitrate, original = ");
                    sb2.append(okcVar.j);
                    sb2.append(" => ");
                    z00.q(okcVar.m, sb2);
                    int i16 = iArr[0][4];
                    long j14 = i16;
                    vdbVar.h0 = j14;
                    okcVar.v = j14 * 1000;
                    float f8 = j14;
                    long j15 = ((long) (vdbVar.Z * f8)) * 1000;
                    okcVar.a = j15;
                    long j16 = ((long) (vdbVar.a0 * f8)) * 1000;
                    okcVar.b = j16;
                    okcVar.r = j16 - j15;
                    okcVar.u = vdbVar.P;
                    okcVar.t = vdbVar.Y;
                    okcVar.q = (long) my6.d(i16 / 1000.0f, r, 8.0f, r2[5]);
                    okcVar.q = Math.max(vdbVar.L.length(), okcVar.q);
                    okcVar.A = vdbVar.a1;
                    File file6 = vdbVar.Q0;
                    okcVar.C = file6 != null ? file6.getPath() : null;
                    j = 0;
                }
                okcVar.R = vdbVar.a;
                okcVar.T = vdbVar.z0;
                okcVar.S = vdbVar.y0;
                okcVar.c = -1L;
                cs6 cs6Var2 = vdbVar.m0;
                if (cs6Var2 != null) {
                    cs6Var = cs6Var2.clone();
                    okcVar.H = cs6Var;
                } else {
                    cs6Var = new cs6();
                    okcVar.H = cs6Var;
                }
                cs6Var.B = new Matrix();
                okcVar.H.B.set(vdbVar.n0);
                okcVar.G = vdbVar.T0;
                okcVar.P = Integer.valueOf(vdbVar.A0);
                okcVar.Q = Integer.valueOf(vdbVar.B0);
                okcVar.U = true;
                okcVar.K = vdbVar.d1;
                okcVar.a0.clear();
                if (vdbVar.v() && !vdbVar.Y) {
                    ArrayList arrayList9 = okcVar.M;
                    int size3 = arrayList9.size();
                    int i17 = 0;
                    while (i17 < size3) {
                        Object obj3 = arrayList9.get(i17);
                        i17++;
                        nkc nkcVar4 = (nkc) obj3;
                        if (nkcVar4.b && nkcVar4.e > 0.0f && !nkcVar4.c) {
                            MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo = new MediaCodecVideoConvertor.MixedSoundInfo(nkcVar4.d);
                            mixedSoundInfo.volume = nkcVar4.e;
                            float f9 = nkcVar4.j;
                            float f10 = nkcVar4.o;
                            mixedSoundInfo.audioOffset = ((long) (f9 * f10)) * 1000;
                            mixedSoundInfo.startTime = nkcVar4.f * 1000;
                            mixedSoundInfo.duration = ((long) ((nkcVar4.k - f9) * f10)) * 1000;
                            okcVar.a0.add(mixedSoundInfo);
                        }
                    }
                }
                File file7 = vdbVar.o0;
                if (file7 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo2 = new MediaCodecVideoConvertor.MixedSoundInfo(file7.getAbsolutePath());
                    mixedSoundInfo2.volume = vdbVar.u0;
                    float f11 = vdbVar.s0;
                    float f12 = vdbVar.q0;
                    long j17 = ((long) (f11 * f12)) * 1000;
                    mixedSoundInfo2.audioOffset = j17;
                    if (vdbVar.K) {
                        long j18 = ((long) (vdbVar.r0 - (vdbVar.Z * vdbVar.h0))) * 1000;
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
                    mixedSoundInfo2.duration = ((long) ((vdbVar.t0 - f11) * f12)) * 1000;
                    okcVar.a0.add(mixedSoundInfo2);
                }
                String str4 = vdbVar.y;
                if (str4 != null) {
                    MediaCodecVideoConvertor.MixedSoundInfo mixedSoundInfo3 = new MediaCodecVideoConvertor.MixedSoundInfo(str4);
                    mixedSoundInfo3.volume = vdbVar.G;
                    float f13 = vdbVar.E;
                    float f14 = vdbVar.C;
                    long j20 = ((long) (f13 * f14)) * 1000;
                    mixedSoundInfo3.audioOffset = j20;
                    if (vdbVar.K) {
                        long j21 = ((long) (vdbVar.D - (vdbVar.Z * vdbVar.h0))) * 1000;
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
                    mixedSoundInfo3.duration = ((long) ((vdbVar.F - f13) * f14)) * 1000;
                    okcVar.a0.add(mixedSoundInfo3);
                }
                picVar2.a(okcVar);
                return;
            case 11:
                lqb lqbVar = (lqb) this.b;
                pd pdVar = (pd) this.e;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.c;
                try {
                    pdVar.dismiss();
                } catch (Exception e2) {
                    ue4.g(e2, true);
                }
                if (tLObject6 instanceof TLRPC.TL_boolTrue) {
                    yg7.s1(lqbVar.d).I3(0);
                    return;
                }
                if (tL_error6 == null || tL_error6.code != -1000) {
                    String M0 = of6.M0(2131751062, null);
                    if (tL_error6 != null) {
                        StringBuilder l = z00.l(M0, "\n");
                        l.append(tL_error6.text);
                        M0 = l.toString();
                    }
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lqbVar.getContext());
                    String M02 = of6.M0(R.string.AppName, null);
                    pd pdVar2 = alertDialog$Builder.a;
                    pdVar2.S = M02;
                    pdVar2.U = M0;
                    z00.u(null, 2131747545, alertDialog$Builder, null);
                    return;
                }
                return;
            case 12:
                TLObject tLObject7 = (TLObject) this.d;
                utb utbVar = (utb) this.b;
                vtb vtbVar = (vtb) this.c;
                TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) this.e;
                wtb.A--;
                if (tLObject7 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme2 = (TLRPC.TL_theme) tLObject7;
                    TLRPC.ThemeSettings themeSettings = tL_theme2.settings.size() > 0 ? tL_theme2.settings.get(0) : null;
                    if (utbVar == null || themeSettings == null) {
                        TLRPC.Document document = tL_theme2.document;
                        if (document != null && document.id != tL_theme.document.id) {
                            if (utbVar != null) {
                                utbVar.r = tL_theme2;
                            } else {
                                vtbVar.G = tL_theme2;
                                vtbVar.H = false;
                                vtbVar.h0 = null;
                                vtbVar.i0 = null;
                                ds7.f(vtbVar.F).a(vtbVar, ds7.Y1);
                                ds7.f(vtbVar.F).a(vtbVar, ds7.Z1);
                                pe4 H = pe4.H(vtbVar.F);
                                TLRPC.TL_theme tL_theme3 = vtbVar.G;
                                H.Z(tL_theme3.document, tL_theme3, 1, 1);
                            }
                        }
                    } else {
                        if (vtb.a(utbVar, themeSettings)) {
                            z = false;
                        } else {
                            vtb.g(utbVar, themeSettings);
                            vtb vtbVar2 = wtb.I;
                            if (vtbVar2 == vtbVar && vtbVar2.Z == utbVar.a) {
                                wtb.r1(false, false);
                                wtb.J(a.b, false);
                                vtb vtbVar3 = wtb.I;
                                wtb.I1(vtbVar3, wtb.J == vtbVar3, -1, null);
                            }
                            z = true;
                        }
                        TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                        utbVar.q = (wallPaper == null || (wallPaperSettings = wallPaper.settings) == null || !wallPaperSettings.motion) ? false : true;
                        r13 = z;
                    }
                    if (wtb.A != 0) {
                        wtb.B = (int) (System.currentTimeMillis() / 1000);
                        wtb.w1(r13, false);
                        return;
                    }
                    return;
                }
                r13 = false;
                if (wtb.A != 0) {
                }
                break;
            case 13:
                ((g71) this.b).a(wtb.R0((File) this.c, (String) this.d, (String[]) this.e));
                return;
            case 14:
                r3c r3cVar = (r3c) this.b;
                TLObject tLObject8 = (TLObject) this.d;
                String str5 = (String) this.c;
                pd pdVar3 = (pd) this.e;
                v3c v3cVar = r3cVar.a;
                if (tLObject8 != null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject8;
                    for (int i18 = 0; i18 < updates.updates.size(); i18++) {
                        if (updates.updates.get(i18) instanceof TL_update.TL_updateMessageID) {
                            TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) updates.updates.get(i18);
                            TLRPC.TL_messageActionTopicCreate tL_messageActionTopicCreate = new TLRPC.TL_messageActionTopicCreate();
                            tL_messageActionTopicCreate.title = str5;
                            TLRPC.TL_messageService tL_messageService = new TLRPC.TL_messageService();
                            tL_messageService.action = tL_messageActionTopicCreate;
                            tL_messageService.peer_id = v3cVar.getMessagesController().y1(v3cVar.a);
                            tL_messageService.dialog_id = v3cVar.a;
                            tL_messageService.id = tL_updateMessageID.id;
                            tL_messageService.date = (int) (System.currentTimeMillis() / 1000);
                            ArrayList arrayList10 = new ArrayList();
                            i3 = ((e) v3cVar).currentAccount;
                            arrayList10.add(new s87(i3, tL_messageService, false, false));
                            TLRPC.Chat M03 = v3cVar.getMessagesController().M0(Long.valueOf(-v3cVar.a));
                            TLRPC.TL_forumTopic tL_forumTopic = new TLRPC.TL_forumTopic();
                            tL_forumTopic.id = tL_updateMessageID.id;
                            long j23 = v3cVar.b;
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
                            tL_forumTopic.from_id = v3cVar.getMessagesController().y1(v3cVar.getUserConfig().n);
                            tL_forumTopic.notify_settings = new TLRPC.TL_peerNotifySettings();
                            tL_forumTopic.icon_color = v3cVar.F;
                            bw1 bw1Var = v3cVar.E;
                            if (bw1Var != null) {
                                bw1Var.gb();
                                bw1Var.kb();
                                bw1Var.Ob(arrayList10, M03, tL_messageService.id, 1, 1, tL_forumTopic);
                                bw1Var.c = true;
                                bw1Var.N6();
                                bw1Var.wd(true);
                                bw1Var.p1.n(true);
                                bw1Var.Cd();
                                bw1Var.g2.setCurrentTopic(bw1Var.c());
                                bw1Var.zd(true);
                                bw1Var.Pc(true);
                                bw1Var.D7(true);
                                bw1Var.H4(true, true);
                                bw1Var.Za();
                                v3cVar.getMessagesController().h4.q(v3cVar.a, tL_forumTopic, true);
                                v3cVar.finishFragment();
                            } else {
                                Bundle bundle = new Bundle();
                                bundle.putLong("chat_id", -v3cVar.a);
                                bundle.putInt("message_id", 1);
                                bundle.putInt("unread_count", 0);
                                bundle.putBoolean("historyPreloaded", false);
                                bw1 bw1Var2 = new bw1(bundle);
                                bw1Var2.Ob(arrayList10, M03, tL_messageService.id, 1, 1, tL_forumTopic);
                                bw1Var2.c = true;
                                v3cVar.getMessagesController().h4.q(v3cVar.a, tL_forumTopic, true);
                                v3cVar.presentFragment(bw1Var2);
                            }
                        }
                    }
                }
                pdVar3.dismiss();
                return;
            case 15:
                i7c i7cVar = (i7c) this.b;
                by5 by5Var = (by5) this.c;
                yg7 yg7Var = (yg7) this.d;
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) this.e;
                by5Var.v();
                yg7Var.h4.t(-i7cVar.f, tL_forumTopic2.id, !tL_forumTopic2.pinned, i7cVar.s);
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

    public /* synthetic */ zxa(khc khcVar, String str, TLRPC.TL_error tL_error, TLObject tLObject) {
        this.a = (byte) 23;
        this.b = khcVar;
        this.e = str;
        this.c = tL_error;
        this.d = tLObject;
    }

    public /* synthetic */ zxa(Context context, Runnable runnable, TLObject tLObject, TLRPC.TL_error tL_error) {
        this.a = (byte) 25;
        this.d = tLObject;
        this.c = tL_error;
        this.b = context;
        this.e = runnable;
    }

    public /* synthetic */ zxa(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public /* synthetic */ zxa(Object obj, TLObject tLObject, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.c = obj2;
        this.e = obj3;
    }

    public /* synthetic */ zxa(Object obj, TLObject tLObject, Object obj2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = tLObject;
        this.e = obj2;
        this.c = tL_error;
    }

    public /* synthetic */ zxa(TLObject tLObject, utb utbVar, vtb vtbVar, TLRPC.TL_theme tL_theme) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = utbVar;
        this.c = vtbVar;
        this.e = tL_theme;
    }
}
