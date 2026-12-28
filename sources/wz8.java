// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Components.d0;
import org.telegram.ui.Components.e0;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wz8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wz8(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    private final void a() {
        hkb hkbVar = (hkb) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        qkb qkbVar = hkbVar.d;
        gkb gkbVar = qkbVar.r0;
        int i = qkbVar.h;
        gkbVar.E0 = arrayList;
        gkbVar.C0 = i;
        gkbVar.setAdapter(null);
        gkbVar.setAdapter(gkbVar.D0);
        gkbVar.setCurrentItem(this.b);
        gkbVar.G0 = true;
    }

    private final void b() {
        enb enbVar = (enb) this.c;
        String str = (String) this.d;
        ArrayList arrayList = new ArrayList(1);
        oy6 oy6Var = new oy6();
        oy6Var.a = str;
        oy6Var.b = null;
        arrayList.add(oy6Var);
        sy6.e0(enbVar.a).R(arrayList, 15, false, false, new yma((Object) enbVar, this.b, str, (Object) arrayList, (byte) 11));
    }

    private final void c() {
        dfe dfeVar = (dfe) this.c;
        xl7 xl7Var = (xl7) this.d;
        ArrayList arrayList = new ArrayList();
        xo6 xo6Var = new xo6();
        xo6 xo6Var2 = new xo6();
        try {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            SQLiteDatabase sQLiteDatabase = xl7Var.b;
            Locale locale = Locale.US;
            int i = 0;
            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT DISTINCT uid FROM media_v4 WHERE uid != 0 AND mid > 0 AND type = 4", new Object[0]);
            while (queryFinalized.next()) {
                long longValue = queryFinalized.longValue(0);
                if (!fj3.B(longValue)) {
                    arrayList.add(Long.valueOf(longValue));
                    if (fj3.D(longValue)) {
                        arrayList2.add(Long.valueOf(longValue));
                    } else {
                        arrayList3.add(Long.valueOf(-longValue));
                    }
                }
            }
            queryFinalized.dispose();
            if (!arrayList2.isEmpty()) {
                ArrayList arrayList4 = new ArrayList();
                xl7Var.n0(arrayList2, arrayList4, false);
                int size = arrayList4.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList4.get(i2);
                    i2++;
                    qzc qzcVar = (qzc) obj;
                    xo6Var.k(qzcVar.id, qzcVar);
                }
            }
            if (!arrayList3.isEmpty()) {
                ArrayList arrayList5 = new ArrayList();
                xl7Var.S(TextUtils.join(",", arrayList3), arrayList5);
                int size2 = arrayList5.size();
                while (i < size2) {
                    Object obj2 = arrayList5.get(i);
                    i++;
                    tub tubVar = (tub) obj2;
                    xo6Var2.k(tubVar.id, tubVar);
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
        nm.h3(new dbb(dfeVar, this.b, arrayList, xo6Var, xo6Var2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:283:0x0721, code lost:
    
        if (r1 == null) goto L250;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x0733  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x0873  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x08b7  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x08fa  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0905  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0925  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x093c  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0931  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x08fc  */
    /* JADX WARN: Type inference failed for: r1v91, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String G;
        int size;
        int i;
        int size2;
        int i2;
        int i3;
        int size3;
        int M;
        float f;
        int i4;
        SQLiteCursor sQLiteCursor;
        NativeByteBuffer byteBufferValue;
        SQLiteCursor sQLiteCursor2;
        nbd nbdVar;
        NativeByteBuffer byteBufferValue2;
        byte b = 7;
        byte b2 = 4;
        SQLiteCursor sQLiteCursor3 = null;
        r15 = null;
        String str = null;
        UndoView undoView = null;
        SQLiteCursor sQLiteCursor4 = null;
        SQLiteCursor sQLiteCursor5 = null;
        UndoView undoView2 = null;
        r15 = null;
        r15 = null;
        r15 = null;
        r15 = null;
        r15 = null;
        jo4 jo4Var = null;
        int i5 = 0;
        switch (this.a) {
            case 0:
                i09 i09Var = (i09) this.c;
                kg9 kg9Var = (kg9) this.d;
                int i6 = this.b;
                if (kg9Var.b() == i6 && i09Var.e.Y2 == i6 && kg9Var.f == 2) {
                    i09Var.t(kg9Var, i6);
                    return;
                }
                return;
            case 1:
                loa loaVar = (loa) this.c;
                int i7 = this.b;
                iqc iqcVar = (iqc) this.d;
                e5b e5bVar = loaVar.e;
                if (i7 != -1) {
                    int i8 = iqcVar.collection_id;
                    int i9 = e5bVar.a;
                    int f2 = e5bVar.f(i8);
                    if (f2 != -1) {
                        iqc iqcVar2 = (iqc) e5bVar.e.remove(f2);
                        e5bVar.h.remove(Integer.valueOf(iqcVar2.collection_id));
                        f5e f5eVar = new f5e();
                        f5eVar.peer = gj7.w1(i9).n1(e5bVar.b);
                        f5eVar.collection_id = iqcVar2.collection_id;
                        ConnectionsManager.getInstance(i9).sendRequest(f5eVar, null);
                    }
                    loaVar.f(true);
                    sff sffVar = loaVar.n;
                    if (i7 < e5bVar.d().size()) {
                        i7++;
                    }
                    sffVar.f(-1, i7);
                    loaVar.r();
                    return;
                }
                return;
            case 2:
                y79.p((e) this.c, this.b + 1, (w79) this.d);
                return;
            case 3:
                qb9 qb9Var = (qb9) this.c;
                int i10 = this.b;
                mcd mcdVar = (mcd) this.d;
                int i11 = qb9Var.f;
                TextView textView = qb9Var.b;
                xa7 xa7Var = qb9Var.s;
                ImageView imageView = qb9Var.d;
                cg0 cg0Var = qb9Var.e;
                ArrayList arrayList = qb9Var.r;
                ArrayList arrayList2 = qb9Var.n;
                if (arrayList2.isEmpty() || arrayList2.size() < i10) {
                    G = ki6.G(i10, "ReactionsCount", new Object[0]);
                } else {
                    G = String.format(ki6.J0(i10, "Reacted"), i10 == arrayList2.size() ? String.valueOf(i10) : i10 + "/" + arrayList2.size());
                }
                if (qb9Var.getMeasuredWidth() > 0) {
                    qb9Var.w = qb9Var.getMeasuredWidth();
                }
                textView.setText(G);
                qfc qfcVar = xa7Var.k.reactions;
                if (qfcVar != null && qfcVar.results.size() == 1 && !mcdVar.reactions.isEmpty()) {
                    ArrayList arrayList3 = sy6.e0(i11).h;
                    int size4 = arrayList3.size();
                    int i12 = 0;
                    while (i12 < size4) {
                        Object obj = arrayList3.get(i12);
                        i12++;
                        dqb dqbVar = (dqb) obj;
                        if (dqbVar.reaction.equals(mcdVar.reactions.get(0).reaction)) {
                            cg0Var.o(yt5.b(dqbVar.center_icon), "40_40_lastreactframe", "webp", null, dqbVar);
                            cg0Var.setVisibility(0);
                            cg0Var.setAlpha(0.0f);
                            cg0Var.animate().alpha(1.0f).start();
                            imageView.setVisibility(8);
                            ArrayList<qzc> arrayList4 = mcdVar.users;
                            size = arrayList4.size();
                            i = 0;
                            while (i < size) {
                                qzc qzcVar = arrayList4.get(i);
                                i++;
                                qzc qzcVar2 = qzcVar;
                                cic cicVar = xa7Var.k.from_id;
                                if (cicVar != null && qzcVar2.id != cicVar.user_id) {
                                    int i13 = i5;
                                    while (true) {
                                        if (i13 < arrayList.size()) {
                                            int i14 = i13;
                                            if (((pb9) arrayList.get(i13)).b != qzcVar2.id) {
                                                i13 = i14 + 1;
                                            }
                                        } else {
                                            arrayList.add(new pb9(0, qzcVar2));
                                        }
                                    }
                                }
                                i5 = 0;
                            }
                            ArrayList<tub> arrayList5 = mcdVar.chats;
                            size2 = arrayList5.size();
                            i2 = 0;
                            while (i2 < size2) {
                                tub tubVar = arrayList5.get(i2);
                                i2++;
                                tub tubVar2 = tubVar;
                                cic cicVar2 = xa7Var.k.from_id;
                                if (cicVar2 != null && tubVar2.id != cicVar2.user_id) {
                                    while (true) {
                                        if (i4 < arrayList.size()) {
                                            i4 = ((pb9) arrayList.get(i4)).b != (-tubVar2.id) ? i4 + 1 : 0;
                                        } else {
                                            arrayList.add(new pb9(0, tubVar2));
                                        }
                                    }
                                }
                            }
                            kp4 kp4Var = qb9Var.a;
                            ie0 ie0Var = qb9Var.c;
                            qb9Var.setEnabled(arrayList.size() <= 0);
                            for (i3 = 0; i3 < 3; i3++) {
                                if (i3 < arrayList.size()) {
                                    ie0Var.b(i3, i11, ((pb9) arrayList.get(i3)).a);
                                } else {
                                    ie0Var.b(i3, i11, null);
                                }
                            }
                            size3 = arrayList.size();
                            if (size3 != 1) {
                                M = nm.M(24.0f);
                            } else {
                                if (size3 != 2) {
                                    f = 0.0f;
                                    if (ki6.a0) {
                                        f = nm.M(12.0f);
                                    }
                                    ie0Var.setTranslationX(f);
                                    ie0Var.a(false);
                                    textView.animate().alpha(1.0f).setDuration(220L).start();
                                    ie0Var.animate().alpha(1.0f).setDuration(220L).start();
                                    kp4Var.animate().alpha(0.0f).setDuration(220L).setListener(new vl4(kp4Var)).start();
                                    return;
                                }
                                M = nm.M(12.0f);
                            }
                            f = M;
                            if (ki6.a0) {
                            }
                            ie0Var.setTranslationX(f);
                            ie0Var.a(false);
                            textView.animate().alpha(1.0f).setDuration(220L).start();
                            ie0Var.animate().alpha(1.0f).setDuration(220L).start();
                            kp4Var.animate().alpha(0.0f).setDuration(220L).setListener(new vl4(kp4Var)).start();
                            return;
                        }
                    }
                }
                imageView.setVisibility(0);
                imageView.setAlpha(0.0f);
                imageView.animate().alpha(1.0f).start();
                ArrayList<qzc> arrayList42 = mcdVar.users;
                size = arrayList42.size();
                i = 0;
                while (i < size) {
                }
                ArrayList<tub> arrayList52 = mcdVar.chats;
                size2 = arrayList52.size();
                i2 = 0;
                while (i2 < size2) {
                }
                kp4 kp4Var2 = qb9Var.a;
                ie0 ie0Var2 = qb9Var.c;
                qb9Var.setEnabled(arrayList.size() <= 0);
                while (i3 < 3) {
                }
                size3 = arrayList.size();
                if (size3 != 1) {
                }
                f = M;
                if (ki6.a0) {
                }
                ie0Var2.setTranslationX(f);
                ie0Var2.a(false);
                textView.animate().alpha(1.0f).setDuration(220L).start();
                ie0Var2.animate().alpha(1.0f).setDuration(220L).start();
                kp4Var2.animate().alpha(0.0f).setDuration(220L).setListener(new vl4(kp4Var2)).start();
                return;
            case 4:
                e eVar = (e) this.c;
                int i15 = this.b;
                or9 or9Var = (or9) this.d;
                u41.b0(eVar).c(ki6.M0(2131754481, null)).j();
                gj7.w1(i15).o0(false);
                nm.h3(or9Var);
                return;
            case 5:
                Runnable runnable = (Runnable) this.c;
                u41 u41Var = (u41) this.d;
                int i16 = this.b;
                runnable.run();
                u41Var.c(ki6.M0(2131754481, null)).j();
                gj7.w1(i16).o0(false);
                return;
            case 6:
                xl7 xl7Var = (xl7) this.c;
                int i17 = this.b;
                fa4 fa4Var = (fa4) this.d;
                try {
                    sQLiteCursor = xl7Var.b.queryFinalized("SELECT data, hash FROM star_gift_attributes WHERE id = 0", new Object[0]);
                    try {
                        try {
                            if (sQLiteCursor.next() && (byteBufferValue = sQLiteCursor.byteBufferValue(0)) != null) {
                                ArrayList deserialize = Vector.deserialize((InputSerializedData) byteBufferValue, (Vector.TLDeserializer) new vce((byte) 13), false);
                                byteBufferValue.reuse();
                                jo4 jo4Var2 = new jo4();
                                jo4Var2.a = sQLiteCursor.longValue(1);
                                ((ArrayList) jo4Var2.c).addAll(o5b.j(deserialize, tpc.class));
                                ((ArrayList) jo4Var2.d).addAll(o5b.j(deserialize, rpc.class));
                                ((ArrayList) jo4Var2.b).addAll(o5b.j(deserialize, xpc.class));
                                if (jo4Var2.a != 0) {
                                    if (!deserialize.isEmpty()) {
                                        jo4Var = jo4Var2;
                                    }
                                }
                            }
                        } catch (Exception e) {
                            e = e;
                            tg4.g(e, true);
                            break;
                        }
                    } catch (Throwable th) {
                        th = th;
                        sQLiteCursor3 = sQLiteCursor;
                        if (sQLiteCursor3 != null) {
                            sQLiteCursor3.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    sQLiteCursor = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (sQLiteCursor3 != null) {
                    }
                    throw th;
                }
                sQLiteCursor.dispose();
                nm.h3(new wz8(i17, jo4Var, fa4Var, b));
                return;
            case 7:
                int i18 = this.b;
                jo4 jo4Var3 = (jo4) this.c;
                fa4 fa4Var2 = (fa4) this.d;
                boolean[] zArr = dl9.G;
                if (!zArr[i18]) {
                    zArr[i18] = true;
                    dl9.F[i18] = jo4Var3;
                }
                fa4Var2.run();
                return;
            case 8:
                ut9 ut9Var = (ut9) this.c;
                qhc qhcVar = (qhc) this.d;
                int i19 = this.b;
                xt9 m = ut9Var.getGrid().m(qhcVar);
                if (m != null) {
                    do9 do9Var = m.a;
                    do9Var.P();
                    do9Var.setSelection(Math.max(0, Math.min(i19, do9Var.length())));
                    return;
                }
                return;
            case 9:
                y5a y5aVar = (y5a) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                int i20 = this.b;
                message.send_state = 0;
                yv7 notificationCenter = y5aVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(message.id);
                Integer valueOf2 = Integer.valueOf(message.id);
                Long valueOf3 = Long.valueOf(message.dialog_id);
                Integer valueOf4 = Integer.valueOf(i20);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message, valueOf3, 0L, valueOf4, bool);
                y5aVar.getNotificationCenter().k(22, Integer.valueOf(message.id), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i20), bool);
                y5aVar.getSendMessagesHelper().c0(message.id);
                y5aVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 10:
                oma omaVar = (oma) this.c;
                int i21 = this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                mma mmaVar = omaVar.e;
                rma rmaVar = omaVar.O;
                if (i21 == omaVar.r) {
                    omaVar.b();
                    omaVar.M = false;
                    omaVar.w = i21;
                    if (omaVar.s != i21) {
                        mmaVar.b();
                    }
                    sla slaVar = rmaVar.z1;
                    oma omaVar2 = rmaVar.G1;
                    if (slaVar.getAdapter() != omaVar2) {
                        rmaVar.D0();
                        omaVar2.f();
                    }
                    for (int i22 = 0; i22 < arrayList6.size(); i22++) {
                        TLObject tLObject = ((gma) arrayList6.get(i22)).b;
                        if (tLObject instanceof qzc) {
                            gj7.w1(rmaVar.a).p4((qzc) tLObject, true, false);
                        } else if (tLObject instanceof tub) {
                            gj7.w1(rmaVar.a).h4((tub) tLObject, true);
                        }
                    }
                    Object[] objArr = !omaVar.d.isEmpty() && arrayList6.isEmpty();
                    if (omaVar.d.isEmpty()) {
                        arrayList6.isEmpty();
                    }
                    if (objArr != false) {
                        rmaVar.D0();
                    }
                    omaVar.d = arrayList6;
                    mmaVar.f(arrayList6, null);
                    int i23 = omaVar.N;
                    if (omaVar.b() != 0 || mmaVar.e() || omaVar.M) {
                        rmaVar.r2.b(i23);
                    } else {
                        rmaVar.K1.e(false, true);
                    }
                    omaVar.f();
                    rmaVar.z0(true);
                    return;
                }
                return;
            case 11:
                uqa uqaVar = (uqa) this.c;
                uqaVar.N(this.b, (kf9) this.d, false);
                uqaVar.z1 = null;
                return;
            case 12:
                ((uqa) this.c).H0(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 13:
                e eVar2 = (e) this.c;
                xo6 xo6Var = (xo6) this.d;
                int i24 = this.b;
                if (eVar2 instanceof yv1) {
                    yv1 yv1Var = (yv1) eVar2;
                    yv1Var.o6();
                    undoView2 = yv1Var.R3;
                } else if (eVar2 instanceof ProfileActivity) {
                    undoView2 = ((ProfileActivity) eVar2).P;
                }
                if (undoView2 != null) {
                    if (xo6Var.m() == 1) {
                        undoView2.m(((yxb) xo6Var.n(0)).id, Integer.valueOf(i24), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(xo6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 14:
                hqa hqaVar = (hqa) this.c;
                int i25 = this.b;
                n2e n2eVar = (n2e) this.d;
                if (i25 == hqaVar.I) {
                    hqaVar.H = ConnectionsManager.getInstance(hqaVar.d).sendRequest(n2eVar, new i32(hqaVar, i25, b2));
                    return;
                }
                return;
            case 15:
                hqa hqaVar2 = (hqa) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i26 = this.b;
                ArrayList arrayList7 = hqaVar2.h;
                int i27 = hqaVar2.d;
                if ((tLObject2 instanceof pcd) && i26 == hqaVar2.I) {
                    pcd pcdVar = (pcd) tLObject2;
                    gj7.w1(i27).q4(pcdVar.users, false);
                    gj7.w1(i27).j4(pcdVar.chats, false);
                    xl7.b0(i27).r1(pcdVar.users, pcdVar.chats, true, true);
                    for (int i28 = 0; i28 < pcdVar.messages.size(); i28++) {
                        xa7 xa7Var2 = new xa7(i27, pcdVar.messages.get(i28), false, true);
                        if (xa7Var2.K2()) {
                            xa7Var2.V2 = true;
                        }
                        xa7Var2.Z5(hqaVar2.x, true);
                        arrayList7.add(xa7Var2);
                    }
                    hqaVar2.w = pcdVar.count;
                    if (pcdVar instanceof tcd) {
                        hqaVar2.s = arrayList7.size() >= pcdVar.count;
                    } else if (pcdVar instanceof rcd) {
                        hqaVar2.s = true;
                    }
                    hqaVar2.G(false);
                    hqaVar2.r = false;
                    hqaVar2.H = -1;
                    return;
                }
                return;
            case 16:
                nva nvaVar = (nva) this.c;
                int i29 = this.b;
                od2 od2Var = (od2) this.d;
                nvaVar.a1 = false;
                if (!nvaVar.X0 && nvaVar.Y0) {
                    nvaVar.y(true);
                    return;
                }
                nvaVar.o0 = nvaVar.h1[0];
                nvaVar.g();
                au3.q(i29).v(od2Var);
                nvaVar.E();
                nvaVar.t();
                return;
            case 17:
                b2b b2bVar = (b2b) this.c;
                int i30 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                int[] iArr = b2bVar.c0;
                x1b x1bVar = b2bVar.f;
                v1b v1bVar = b2bVar.h;
                byte b3 = 17;
                if (starGift != null) {
                    z1b z1bVar = new z1b(b2bVar.getContext());
                    z1bVar.a(starGift, false);
                    z1bVar.setRotation(180.0f);
                    v1bVar.f(i30, z1bVar);
                    z1bVar.setScaleX(0.5f);
                    z1bVar.setScaleY(0.5f);
                    z1bVar.setAlpha(0.0f);
                    ViewPropertyAnimator duration = z1bVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(520L);
                    h63 h63Var = h63.h;
                    ViewPropertyAnimator interpolator = duration.setInterpolator(h63Var);
                    interpolator.setUpdateListener(new k6a(b2bVar, b3));
                    interpolator.start();
                    v1bVar.a[i30].setVisibility(8);
                    x1bVar.setVisibility(0);
                    x1bVar.setAlpha(0.0f);
                    x1bVar.animate().alpha(0.5f).setDuration(820L).setInterpolator(h63Var).start();
                    return;
                }
                FrameLayout frameLayout = new FrameLayout(b2bVar.getContext());
                sa9 sa9Var = new sa9(b2bVar.getContext());
                sa9Var.f(R.raw.gift_broken, 32, 32, null);
                frameLayout.addView(sa9Var, nqh.e(32, 32, 17));
                sa9Var.setScaleX(0.5f);
                sa9Var.setScaleY(0.5f);
                sa9Var.setAlpha(0.0f);
                sa9Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                b2bVar.q0 = sa9Var;
                frameLayout.setBackground(new p2b(nm.M(12.0f), aje.q1(0.075f, -1)));
                v1bVar.a[i30].setVisibility(8);
                frameLayout.setRotation(180.0f);
                v1bVar.f(i30, frameLayout);
                b2bVar.J.a(iArr[2], iArr[3]);
                a2b a2bVar = b2bVar.b;
                int[] iArr2 = b2bVar.b0;
                a2bVar.a(iArr2[2], iArr2[3]);
                x1bVar.a(iArr[3], iArr[2]);
                return;
            case 18:
                ((tza) this.d).a(ki6.a0(null, null, 2131749923, dc.R0(this.b)), (s2b) this.c, Boolean.FALSE);
                return;
            case 19:
                o5b o5bVar = (o5b) this.c;
                int i31 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                boolean[] zArr2 = o5bVar.r;
                ArrayList[] arrayListArr = o5bVar.q;
                int i32 = o5bVar.a;
                o5bVar.t[i31] = false;
                if (tLObject3 instanceof ggd) {
                    ggd ggdVar = (ggd) tLObject3;
                    gj7.w1(i32).q4(ggdVar.users, false);
                    gj7.w1(i32).j4(ggdVar.chats, false);
                    arrayListArr[i31].addAll(ggdVar.history);
                    zArr2[i31] = !arrayListArr[i31].isEmpty() || zArr2[i31];
                    boolean[] zArr3 = o5bVar.u;
                    boolean z = (ggdVar.flags & 1) == 0;
                    zArr3[i31] = z;
                    o5bVar.s[i31] = z ? null : ggdVar.next_offset;
                    o5bVar.j0(ggdVar.balance);
                    yv7.f(i32).k(yv7.F3, new Object[0]);
                    return;
                }
                return;
            case 20:
                e21.u((Context) this.c, "https://" + gj7.w1(this.b).S2 + "/nft/" + ((String) this.d));
                return;
            case 21:
                ?? r1 = this.b;
                Integer num = (Integer) this.c;
                e eVar3 = (e) this.d;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = xl7.b0(r1).b;
                        if (sQLiteDatabase != null) {
                            sQLiteCursor2 = sQLiteDatabase.queryFinalized("SELECT data FROM emoji_groups WHERE type = ?", num);
                            try {
                                if (!sQLiteCursor2.next() || (byteBufferValue2 = sQLiteCursor2.byteBufferValue(0)) == null) {
                                    nbdVar = null;
                                } else {
                                    nbdVar = nbd.a(byteBufferValue2, byteBufferValue2.readInt32(false), true);
                                    byteBufferValue2.reuse();
                                }
                                if (nbdVar instanceof obd) {
                                    eVar3.a(Long.valueOf(r2.hash), (obd) nbdVar);
                                } else {
                                    eVar3.a(0L, null);
                                }
                                sQLiteCursor4 = sQLiteCursor2;
                            } catch (Exception e3) {
                                e = e3;
                                tg4.g(e, true);
                                eVar3.a(0L, null);
                                if (sQLiteCursor2 != null) {
                                    sQLiteCursor2.dispose();
                                    return;
                                }
                                return;
                            }
                        }
                        if (sQLiteCursor4 != null) {
                            sQLiteCursor4.dispose();
                            return;
                        }
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        sQLiteCursor5 = r1;
                        if (sQLiteCursor5 != null) {
                            sQLiteCursor5.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e4) {
                    e = e4;
                    sQLiteCursor2 = null;
                } catch (Throwable th4) {
                    th = th4;
                    if (sQLiteCursor5 != null) {
                    }
                    throw th;
                }
                break;
            case 22:
                int i33 = this.b;
                obd obdVar = (obd) this.c;
                Integer num2 = (Integer) this.d;
                try {
                    SQLiteDatabase sQLiteDatabase2 = xl7.b0(i33).b;
                    if (sQLiteDatabase2 != null) {
                        if (obdVar == null) {
                            sQLiteDatabase2.executeFast("DELETE FROM emoji_groups WHERE type = " + num2).stepThis().dispose();
                        } else {
                            SQLitePreparedStatement executeFast = sQLiteDatabase2.executeFast("REPLACE INTO emoji_groups VALUES(?, ?)");
                            executeFast.requery();
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(obdVar.getObjectSize());
                            obdVar.serializeToStream(nativeByteBuffer);
                            executeFast.bindInteger(1, num2.intValue());
                            executeFast.bindByteBuffer(2, nativeByteBuffer);
                            executeFast.step();
                            nativeByteBuffer.reuse();
                            executeFast.dispose();
                        }
                    }
                    return;
                } catch (Exception e5) {
                    tg4.g(e5, true);
                    return;
                }
            case 23:
                hcb hcbVar = (hcb) this.c;
                xo6 xo6Var2 = (xo6) this.d;
                int i34 = this.b;
                e eVar4 = hcbVar.T2.E1;
                if (eVar4 instanceof yv1) {
                    yv1 yv1Var2 = (yv1) eVar4;
                    yv1Var2.o6();
                    undoView = yv1Var2.R3;
                } else if (eVar4 instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar4).P;
                }
                if (undoView != null) {
                    if (xo6Var2.m() == 1) {
                        undoView.m(((yxb) xo6Var2.n(0)).id, Integer.valueOf(i34), 53);
                        return;
                    } else {
                        undoView.k(0L, 53, Integer.valueOf(i34), Integer.valueOf(xo6Var2.m()), null, null);
                        return;
                    }
                }
                return;
            case 24:
                TLObject tLObject4 = (TLObject) this.c;
                int i35 = this.b;
                vq2 vq2Var = (vq2) this.d;
                if (tLObject4 instanceof mhd) {
                    ArrayList<xrc> arrayList8 = ((mhd) tLObject4).albums;
                    int size5 = arrayList8.size();
                    while (i5 < size5) {
                        xrc xrcVar = arrayList8.get(i5);
                        i5++;
                        xrc xrcVar2 = xrcVar;
                        if (xrcVar2.album_id == i35) {
                            vq2Var.a(xrcVar2);
                            return;
                        }
                    }
                }
                vq2Var.a(null);
                return;
            case 25:
                nm.h3(new eg4(this.b, ((xl7) this.c).l0(new ArrayList((HashSet) this.d))));
                return;
            case 26:
                a();
                return;
            case 27:
                b();
                return;
            case 28:
                c();
                return;
            default:
                e0 e0Var = (e0) this.c;
                String str2 = (String) this.d;
                int i36 = this.b;
                d0 d0Var = e0Var.r.q1;
                try {
                    String lowerCase = str2.trim().toLowerCase();
                    if (lowerCase.length() == 0) {
                        e0Var.d = -1;
                        nm.h3(new yma((Object) e0Var, e0Var.d, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 13));
                        return;
                    }
                    String S0 = ki6.D0().S0(lowerCase, true, false);
                    if (!lowerCase.equals(S0) && S0.length() != 0) {
                        str = S0;
                    }
                    int i37 = (str != null ? 1 : 0) + 1;
                    String[] strArr = new String[i37];
                    strArr[0] = lowerCase;
                    if (str != null) {
                        strArr[1] = str;
                    }
                    ArrayList arrayList9 = new ArrayList();
                    ArrayList arrayList10 = new ArrayList();
                    int size6 = d0Var.d.size();
                    for (int i38 = 0; i38 < size6; i38++) {
                        ArrayList arrayList11 = (ArrayList) d0Var.d.get(i38);
                        String c = g0i.c(((eke) arrayList11.get(0)).e);
                        String lowerCase2 = c.toLowerCase();
                        int i39 = 0;
                        while (true) {
                            if (i39 < i37) {
                                String str3 = strArr[i39];
                                if (lowerCase2.contains(str3)) {
                                    arrayList9.add(arrayList11);
                                    arrayList10.add(e0.E(c, str3));
                                } else {
                                    i39++;
                                }
                            }
                        }
                    }
                    nm.h3(new yma((Object) e0Var, i36, (Object) arrayList9, (Object) arrayList10, (byte) 13));
                    return;
                } catch (Exception e6) {
                    tg4.g(e6, true);
                    return;
                }
        }
    }

    public /* synthetic */ wz8(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ wz8(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
