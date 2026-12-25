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
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_messages_search;
import org.telegram.tlgen.TLMethod_payments_deleteStarGiftCollection;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Components.d0;
import org.telegram.ui.Components.e0;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class v79 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ v79(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    private final void a() {
        jac jacVar = (jac) this.c;
        zi2 zi2Var = (zi2) this.d;
        int M = cn.M(120.0f);
        int M2 = cn.M(140.0f);
        cn.g3(new qwa((Object) jacVar, (Object) zi2Var, this.b, (Object) kzb.c(cn.p, R.raw.default_pattern, M, M2, -16777216, 1), (byte) 14));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x08e3  */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0933  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0976  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x0981  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x09a1  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x09b8  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x09ad  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x0978  */
    /* JADX WARN: Type inference failed for: r1v82, types: [int] */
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
        int i5;
        int i6;
        SQLiteCursor sQLiteCursor;
        TLRPC.messages_EmojiGroups messages_emojigroups;
        NativeByteBuffer byteBufferValue;
        byte b = 4;
        UndoView undoView = null;
        r14 = null;
        String str = null;
        UndoView undoView2 = null;
        SQLiteCursor sQLiteCursor2 = null;
        SQLiteCursor sQLiteCursor3 = null;
        int i7 = 0;
        switch (this.a) {
            case 0:
                h89 h89Var = (h89) this.c;
                vo9 vo9Var = (vo9) this.d;
                int i8 = this.b;
                if (vo9Var.b() == i8 && h89Var.e.Y2 == i8 && vo9Var.f == 2) {
                    h89Var.t(vo9Var, i8);
                    return;
                }
                return;
            case 1:
                dya dyaVar = (dya) this.c;
                int i9 = this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.d;
                pfb pfbVar = dyaVar.e;
                if (i9 != -1) {
                    int i10 = tL_starGiftCollection.collection_id;
                    int i11 = pfbVar.a;
                    int f2 = pfbVar.f(i10);
                    if (f2 != -1) {
                        TL_stars.TL_starGiftCollection tL_starGiftCollection2 = (TL_stars.TL_starGiftCollection) pfbVar.e.remove(f2);
                        pfbVar.h.remove(Integer.valueOf(tL_starGiftCollection2.collection_id));
                        TLMethod_payments_deleteStarGiftCollection tLMethod_payments_deleteStarGiftCollection = new TLMethod_payments_deleteStarGiftCollection();
                        tLMethod_payments_deleteStarGiftCollection.peer = cq7.w1(i11).n1(pfbVar.b);
                        tLMethod_payments_deleteStarGiftCollection.collection_id = tL_starGiftCollection2.collection_id;
                        ConnectionsManager.getInstance(i11).sendRequest(tLMethod_payments_deleteStarGiftCollection, null);
                    }
                    dyaVar.f(true);
                    n4d n4dVar = dyaVar.n;
                    if (i9 < pfbVar.d().size()) {
                        i9++;
                    }
                    n4dVar.f(-1, i9);
                    dyaVar.r();
                    return;
                }
                return;
            case 2:
                dg9.p((e) this.c, this.b + 1, (bg9) this.d);
                return;
            case 3:
                wj9 wj9Var = (wj9) this.c;
                int i12 = this.b;
                TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) this.d;
                int i13 = wj9Var.f;
                TextView textView = wj9Var.b;
                qh7 qh7Var = wj9Var.s;
                ImageView imageView = wj9Var.d;
                yg0 yg0Var = wj9Var.e;
                ArrayList arrayList = wj9Var.r;
                ArrayList arrayList2 = wj9Var.n;
                if (arrayList2.isEmpty() || arrayList2.size() < i12) {
                    G = uo6.G(i12, "ReactionsCount", new Object[0]);
                } else {
                    G = String.format(uo6.J0(i12, "Reacted"), i12 == arrayList2.size() ? String.valueOf(i12) : i12 + "/" + arrayList2.size());
                }
                if (wj9Var.getMeasuredWidth() > 0) {
                    wj9Var.w = wj9Var.getMeasuredWidth();
                }
                textView.setText(G);
                TLRPC.TL_messageReactions tL_messageReactions = qh7Var.k.reactions;
                if (tL_messageReactions != null && tL_messageReactions.results.size() == 1 && !tL_messages_messageReactionsList.reactions.isEmpty()) {
                    ArrayList arrayList3 = i57.e0(i13).h;
                    int size4 = arrayList3.size();
                    int i14 = 0;
                    while (i14 < size4) {
                        Object obj = arrayList3.get(i14);
                        i14++;
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction.reaction.equals(tL_messages_messageReactionsList.reactions.get(0).reaction)) {
                            yg0Var.o(tz5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", null, tL_availableReaction);
                            yg0Var.setVisibility(0);
                            yg0Var.setAlpha(0.0f);
                            yg0Var.animate().alpha(1.0f).start();
                            imageView.setVisibility(8);
                            ArrayList<TLRPC.User> arrayList4 = tL_messages_messageReactionsList.users;
                            size = arrayList4.size();
                            i = 0;
                            while (i < size) {
                                TLRPC.User user = arrayList4.get(i);
                                int i15 = i + 1;
                                TLRPC.User user2 = user;
                                TLRPC.Peer peer = qh7Var.k.from_id;
                                if (peer != null) {
                                    i6 = i15;
                                    if (user2.id != peer.user_id) {
                                        int i16 = i7;
                                        while (true) {
                                            if (i16 < arrayList.size()) {
                                                i5 = size;
                                                if (((vj9) arrayList.get(i16)).b != user2.id) {
                                                    i16++;
                                                    size = i5;
                                                }
                                            } else {
                                                i5 = size;
                                                arrayList.add(new vj9(0, user2));
                                            }
                                        }
                                    } else {
                                        i5 = size;
                                    }
                                } else {
                                    i5 = size;
                                    i6 = i15;
                                }
                                i = i6;
                                size = i5;
                                i7 = 0;
                            }
                            ArrayList<TLRPC.Chat> arrayList5 = tL_messages_messageReactionsList.chats;
                            size2 = arrayList5.size();
                            i2 = 0;
                            while (i2 < size2) {
                                TLRPC.Chat chat = arrayList5.get(i2);
                                i2++;
                                TLRPC.Chat chat2 = chat;
                                TLRPC.Peer peer2 = qh7Var.k.from_id;
                                if (peer2 != null && chat2.id != peer2.user_id) {
                                    while (true) {
                                        if (i4 < arrayList.size()) {
                                            i4 = ((vj9) arrayList.get(i4)).b != (-chat2.id) ? i4 + 1 : 0;
                                        } else {
                                            arrayList.add(new vj9(0, chat2));
                                        }
                                    }
                                }
                            }
                            nt4 nt4Var = wj9Var.a;
                            df0 df0Var = wj9Var.c;
                            wj9Var.setEnabled(arrayList.size() <= 0);
                            for (i3 = 0; i3 < 3; i3++) {
                                if (i3 < arrayList.size()) {
                                    df0Var.b(i3, i13, ((vj9) arrayList.get(i3)).a);
                                } else {
                                    df0Var.b(i3, i13, null);
                                }
                            }
                            size3 = arrayList.size();
                            if (size3 != 1) {
                                M = cn.M(24.0f);
                            } else {
                                if (size3 != 2) {
                                    f = 0.0f;
                                    if (uo6.a0) {
                                        f = cn.M(12.0f);
                                    }
                                    df0Var.setTranslationX(f);
                                    df0Var.a(false);
                                    textView.animate().alpha(1.0f).setDuration(220L).start();
                                    df0Var.animate().alpha(1.0f).setDuration(220L).start();
                                    nt4Var.animate().alpha(0.0f).setDuration(220L).setListener(new wp4(nt4Var)).start();
                                    return;
                                }
                                M = cn.M(12.0f);
                            }
                            f = M;
                            if (uo6.a0) {
                            }
                            df0Var.setTranslationX(f);
                            df0Var.a(false);
                            textView.animate().alpha(1.0f).setDuration(220L).start();
                            df0Var.animate().alpha(1.0f).setDuration(220L).start();
                            nt4Var.animate().alpha(0.0f).setDuration(220L).setListener(new wp4(nt4Var)).start();
                            return;
                        }
                    }
                }
                imageView.setVisibility(0);
                imageView.setAlpha(0.0f);
                imageView.animate().alpha(1.0f).start();
                ArrayList<TLRPC.User> arrayList42 = tL_messages_messageReactionsList.users;
                size = arrayList42.size();
                i = 0;
                while (i < size) {
                }
                ArrayList<TLRPC.Chat> arrayList52 = tL_messages_messageReactionsList.chats;
                size2 = arrayList52.size();
                i2 = 0;
                while (i2 < size2) {
                }
                nt4 nt4Var2 = wj9Var.a;
                df0 df0Var2 = wj9Var.c;
                wj9Var.setEnabled(arrayList.size() <= 0);
                while (i3 < 3) {
                }
                size3 = arrayList.size();
                if (size3 != 1) {
                }
                f = M;
                if (uo6.a0) {
                }
                df0Var2.setTranslationX(f);
                df0Var2.a(false);
                textView.animate().alpha(1.0f).setDuration(220L).start();
                df0Var2.animate().alpha(1.0f).setDuration(220L).start();
                nt4Var2.animate().alpha(0.0f).setDuration(220L).setListener(new wp4(nt4Var2)).start();
                return;
            case 4:
                e eVar = (e) this.c;
                int i17 = this.b;
                qy9 qy9Var = (qy9) this.d;
                b61.b0(eVar).c(uo6.M0(2131754481, null)).j();
                cq7.w1(i17).o0(false);
                cn.g3(qy9Var);
                return;
            case 5:
                Runnable runnable = (Runnable) this.c;
                b61 b61Var = (b61) this.d;
                int i18 = this.b;
                runnable.run();
                b61Var.c(uo6.M0(2131754481, null)).j();
                cq7.w1(i18).o0(false);
                return;
            case 6:
                i2a i2aVar = (i2a) this.c;
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.d;
                int i19 = this.b;
                l2a m = i2aVar.getGrid().m(pagetablecell);
                if (m != null) {
                    pw9 pw9Var = m.a;
                    pw9Var.P();
                    pw9Var.setSelection(Math.max(0, Math.min(i19, pw9Var.length())));
                    return;
                }
                return;
            case 7:
                bfa bfaVar = (bfa) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                int i20 = this.b;
                message.send_state = 0;
                v28 notificationCenter = bfaVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(message.id);
                Integer valueOf2 = Integer.valueOf(message.id);
                Long valueOf3 = Long.valueOf(message.dialog_id);
                Integer valueOf4 = Integer.valueOf(i20);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message, valueOf3, 0L, valueOf4, bool);
                bfaVar.getNotificationCenter().k(22, Integer.valueOf(message.id), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i20), bool);
                bfaVar.getSendMessagesHelper().c0(message.id);
                bfaVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 8:
                gwa gwaVar = (gwa) this.c;
                int i21 = this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                ewa ewaVar = gwaVar.e;
                jwa jwaVar = gwaVar.O;
                if (i21 == gwaVar.r) {
                    gwaVar.b();
                    gwaVar.M = false;
                    gwaVar.w = i21;
                    if (gwaVar.s != i21) {
                        ewaVar.b();
                    }
                    kva kvaVar = jwaVar.z1;
                    gwa gwaVar2 = jwaVar.G1;
                    if (kvaVar.getAdapter() != gwaVar2) {
                        jwaVar.D0();
                        gwaVar2.f();
                    }
                    for (int i22 = 0; i22 < arrayList6.size(); i22++) {
                        TLObject tLObject = ((yva) arrayList6.get(i22)).b;
                        if (tLObject instanceof TLRPC.User) {
                            cq7.w1(jwaVar.a).o4((TLRPC.User) tLObject, true, false);
                        } else if (tLObject instanceof TLRPC.Chat) {
                            cq7.w1(jwaVar.a).g4((TLRPC.Chat) tLObject, true);
                        }
                    }
                    Object[] objArr = !gwaVar.d.isEmpty() && arrayList6.isEmpty();
                    if (gwaVar.d.isEmpty()) {
                        arrayList6.isEmpty();
                    }
                    if (objArr != false) {
                        jwaVar.D0();
                    }
                    gwaVar.d = arrayList6;
                    ewaVar.f(arrayList6, null);
                    int i23 = gwaVar.N;
                    if (gwaVar.b() != 0 || ewaVar.e() || gwaVar.M) {
                        jwaVar.r2.b(i23);
                    } else {
                        jwaVar.K1.e(false, true);
                    }
                    gwaVar.f();
                    jwaVar.z0(true);
                    return;
                }
                return;
            case 9:
                a1b a1bVar = (a1b) this.c;
                a1bVar.N(this.b, (un9) this.d, false);
                a1bVar.z1 = null;
                return;
            case 10:
                ((a1b) this.c).G0(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 11:
                e eVar2 = (e) this.c;
                jv6 jv6Var = (jv6) this.d;
                int i24 = this.b;
                if (eVar2 instanceof wx1) {
                    wx1 wx1Var = (wx1) eVar2;
                    wx1Var.o6();
                    undoView = wx1Var.R3;
                } else if (eVar2 instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar2).P;
                }
                if (undoView != null) {
                    if (jv6Var.m() == 1) {
                        undoView.m(((TLRPC.Dialog) jv6Var.n(0)).id, Integer.valueOf(i24), 53);
                        return;
                    } else {
                        undoView.k(0L, 53, Integer.valueOf(i24), Integer.valueOf(jv6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 12:
                m0b m0bVar = (m0b) this.c;
                int i25 = this.b;
                TLMethod_messages_search tLMethod_messages_search = (TLMethod_messages_search) this.d;
                if (i25 == m0bVar.I) {
                    m0bVar.H = ConnectionsManager.getInstance(m0bVar.d).sendRequest(tLMethod_messages_search, new l52(m0bVar, i25, b));
                    return;
                }
                return;
            case 13:
                m0b m0bVar2 = (m0b) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i26 = this.b;
                ArrayList arrayList7 = m0bVar2.h;
                int i27 = m0bVar2.d;
                if ((tLObject2 instanceof TLRPC.messages_Messages) && i26 == m0bVar2.I) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                    cq7.w1(i27).p4(messages_messages.users, false);
                    cq7.w1(i27).i4(messages_messages.chats, false);
                    qs7.a0(i27).q1(messages_messages.users, messages_messages.chats, true, true);
                    for (int i28 = 0; i28 < messages_messages.messages.size(); i28++) {
                        qh7 qh7Var2 = new qh7(i27, messages_messages.messages.get(i28), false, true);
                        if (qh7Var2.J2()) {
                            qh7Var2.V2 = true;
                        }
                        qh7Var2.Y5(m0bVar2.x, true);
                        arrayList7.add(qh7Var2);
                    }
                    m0bVar2.w = messages_messages.count;
                    if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                        m0bVar2.s = arrayList7.size() >= messages_messages.count;
                    } else if (messages_messages instanceof TLRPC.TL_messages_messages) {
                        m0bVar2.s = true;
                    }
                    m0bVar2.G(false);
                    m0bVar2.r = false;
                    m0bVar2.H = -1;
                    return;
                }
                return;
            case 14:
                x5b x5bVar = (x5b) this.c;
                int i29 = this.b;
                dg2 dg2Var = (dg2) this.d;
                x5bVar.a1 = false;
                if (!x5bVar.X0 && x5bVar.Y0) {
                    x5bVar.y(true);
                    return;
                }
                x5bVar.o0 = x5bVar.h1[0];
                x5bVar.g();
                gx3.q(i29).v(dg2Var);
                x5bVar.E();
                x5bVar.t();
                return;
            case 15:
                mcb mcbVar = (mcb) this.c;
                int i30 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                int[] iArr = mcbVar.c0;
                icb icbVar = mcbVar.f;
                gcb gcbVar = mcbVar.h;
                byte b2 = 17;
                if (starGift != null) {
                    kcb kcbVar = new kcb(mcbVar.getContext());
                    kcbVar.a(starGift, false);
                    kcbVar.setRotation(180.0f);
                    gcbVar.f(i30, kcbVar);
                    kcbVar.setScaleX(0.5f);
                    kcbVar.setScaleY(0.5f);
                    kcbVar.setAlpha(0.0f);
                    ViewPropertyAnimator duration = kcbVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(520L);
                    k93 k93Var = k93.h;
                    ViewPropertyAnimator interpolator = duration.setInterpolator(k93Var);
                    interpolator.setUpdateListener(new nfa(mcbVar, b2));
                    interpolator.start();
                    gcbVar.a[i30].setVisibility(8);
                    icbVar.setVisibility(0);
                    icbVar.setAlpha(0.0f);
                    icbVar.animate().alpha(0.5f).setDuration(820L).setInterpolator(k93Var).start();
                    return;
                }
                FrameLayout frameLayout = new FrameLayout(mcbVar.getContext());
                yi9 yi9Var = new yi9(mcbVar.getContext());
                yi9Var.f(R.raw.gift_broken, 32, 32, null);
                frameLayout.addView(yi9Var, eff.e(32, 32, 17));
                yi9Var.setScaleX(0.5f);
                yi9Var.setScaleY(0.5f);
                yi9Var.setAlpha(0.0f);
                yi9Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                mcbVar.q0 = yi9Var;
                frameLayout.setBackground(new adb(cn.M(12.0f), d7c.q1(0.075f, -1)));
                gcbVar.a[i30].setVisibility(8);
                frameLayout.setRotation(180.0f);
                gcbVar.f(i30, frameLayout);
                mcbVar.J.a(iArr[2], iArr[3]);
                lcb lcbVar = mcbVar.b;
                int[] iArr2 = mcbVar.b0;
                lcbVar.a(iArr2[2], iArr2[3]);
                icbVar.a(iArr[3], iArr[2]);
                return;
            case 16:
                ((aab) this.d).a(uo6.a0(null, null, 2131749923, fc.R0(this.b)), (ddb) this.c, Boolean.FALSE);
                return;
            case 17:
                zfb zfbVar = (zfb) this.c;
                int i31 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                boolean[] zArr = zfbVar.r;
                ArrayList[] arrayListArr = zfbVar.q;
                int i32 = zfbVar.a;
                zfbVar.t[i31] = false;
                if (tLObject3 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject3;
                    cq7.w1(i32).p4(starsStatus.users, false);
                    cq7.w1(i32).i4(starsStatus.chats, false);
                    arrayListArr[i31].addAll(starsStatus.history);
                    zArr[i31] = !arrayListArr[i31].isEmpty() || zArr[i31];
                    boolean[] zArr2 = zfbVar.u;
                    boolean z = (starsStatus.flags & 1) == 0;
                    zArr2[i31] = z;
                    zfbVar.s[i31] = z ? null : starsStatus.next_offset;
                    zfbVar.j0(starsStatus.balance);
                    v28.f(i32).k(v28.F3, new Object[0]);
                    return;
                }
                return;
            case 18:
                k31.u((Context) this.c, "https://" + cq7.w1(this.b).S2 + "/nft/" + ((String) this.d));
                return;
            case 19:
                ?? r1 = this.b;
                Integer num = (Integer) this.c;
                e eVar3 = (e) this.d;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = qs7.a0(r1).b;
                        if (sQLiteDatabase != null) {
                            sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT data FROM emoji_groups WHERE type = ?", num);
                            try {
                                if (!sQLiteCursor.next() || (byteBufferValue = sQLiteCursor.byteBufferValue(0)) == null) {
                                    messages_emojigroups = null;
                                } else {
                                    messages_emojigroups = TLRPC.messages_EmojiGroups.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), true);
                                    byteBufferValue.reuse();
                                }
                                if (messages_emojigroups instanceof TLRPC.TL_messages_emojiGroups) {
                                    eVar3.a(Long.valueOf(r2.hash), (TLRPC.TL_messages_emojiGroups) messages_emojigroups);
                                } else {
                                    eVar3.a(0L, null);
                                }
                                sQLiteCursor2 = sQLiteCursor;
                            } catch (Exception e) {
                                e = e;
                                rk4.g(e, true);
                                eVar3.a(0L, null);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                    return;
                                }
                                return;
                            }
                        }
                        if (sQLiteCursor2 != null) {
                            sQLiteCursor2.dispose();
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        sQLiteCursor3 = r1;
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
                break;
            case 20:
                int i33 = this.b;
                TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups = (TLRPC.TL_messages_emojiGroups) this.c;
                Integer num2 = (Integer) this.d;
                try {
                    SQLiteDatabase sQLiteDatabase2 = qs7.a0(i33).b;
                    if (sQLiteDatabase2 != null) {
                        if (tL_messages_emojiGroups == null) {
                            sQLiteDatabase2.executeFast("DELETE FROM emoji_groups WHERE type = " + num2).stepThis().dispose();
                        } else {
                            SQLitePreparedStatement executeFast = sQLiteDatabase2.executeFast("REPLACE INTO emoji_groups VALUES(?, ?)");
                            executeFast.requery();
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_messages_emojiGroups.getObjectSize());
                            tL_messages_emojiGroups.serializeToStream(nativeByteBuffer);
                            executeFast.bindInteger(1, num2.intValue());
                            executeFast.bindByteBuffer(2, nativeByteBuffer);
                            executeFast.step();
                            nativeByteBuffer.reuse();
                            executeFast.dispose();
                        }
                    }
                    return;
                } catch (Exception e3) {
                    rk4.g(e3, true);
                    return;
                }
            case 21:
                xmb xmbVar = (xmb) this.c;
                jv6 jv6Var2 = (jv6) this.d;
                int i34 = this.b;
                e eVar4 = xmbVar.T2.E1;
                if (eVar4 instanceof wx1) {
                    wx1 wx1Var2 = (wx1) eVar4;
                    wx1Var2.o6();
                    undoView2 = wx1Var2.R3;
                } else if (eVar4 instanceof ProfileActivity) {
                    undoView2 = ((ProfileActivity) eVar4).P;
                }
                if (undoView2 != null) {
                    if (jv6Var2.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) jv6Var2.n(0)).id, Integer.valueOf(i34), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i34), Integer.valueOf(jv6Var2.m()), null, null);
                        return;
                    }
                }
                return;
            case 22:
                TLObject tLObject4 = (TLObject) this.c;
                int i35 = this.b;
                qt2 qt2Var = (qt2) this.d;
                if (tLObject4 instanceof TL_stories.TL_albums) {
                    ArrayList<TL_stories.TL_storyAlbum> arrayList8 = ((TL_stories.TL_albums) tLObject4).albums;
                    int size5 = arrayList8.size();
                    while (i7 < size5) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList8.get(i7);
                        i7++;
                        TL_stories.TL_storyAlbum tL_storyAlbum2 = tL_storyAlbum;
                        if (tL_storyAlbum2.album_id == i35) {
                            qt2Var.a(tL_storyAlbum2);
                            return;
                        }
                    }
                }
                qt2Var.a(null);
                return;
            case 23:
                cn.g3(new bk4(this.b, ((qs7) this.c).k0(new ArrayList((HashSet) this.d))));
                return;
            case 24:
                evb evbVar = (evb) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i36 = this.b;
                nvb nvbVar = evbVar.d;
                dvb dvbVar = nvbVar.r0;
                int i37 = nvbVar.h;
                dvbVar.E0 = arrayList9;
                dvbVar.C0 = i37;
                dvbVar.setAdapter(null);
                dvbVar.setAdapter(dvbVar.D0);
                dvbVar.setCurrentItem(i36);
                dvbVar.G0 = true;
                return;
            case 25:
                cyb cybVar = (cyb) this.c;
                String str2 = (String) this.d;
                int i38 = this.b;
                ArrayList arrayList10 = new ArrayList(1);
                e57 e57Var = new e57();
                e57Var.a = str2;
                e57Var.b = null;
                arrayList10.add(e57Var);
                i57.e0(cybVar.a).R(arrayList10, 15, false, false, new qwa((Object) cybVar, i38, str2, (Object) arrayList10, (byte) 11));
                return;
            case 26:
                f3c f3cVar = (f3c) this.c;
                qs7 qs7Var = (qs7) this.d;
                int i39 = this.b;
                ArrayList arrayList11 = new ArrayList();
                jv6 jv6Var3 = new jv6();
                jv6 jv6Var4 = new jv6();
                try {
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase3 = qs7Var.b;
                    Locale locale = Locale.US;
                    SQLiteCursor queryFinalized = sQLiteDatabase3.queryFinalized("SELECT DISTINCT uid FROM media_v4 WHERE uid != 0 AND mid > 0 AND type = 4", new Object[0]);
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (!im3.B(longValue)) {
                            arrayList11.add(Long.valueOf(longValue));
                            if (im3.D(longValue)) {
                                arrayList12.add(Long.valueOf(longValue));
                            } else {
                                arrayList13.add(Long.valueOf(-longValue));
                            }
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList12.isEmpty()) {
                        ArrayList arrayList14 = new ArrayList();
                        qs7Var.m0(arrayList12, arrayList14, false);
                        int size6 = arrayList14.size();
                        int i40 = 0;
                        while (i40 < size6) {
                            Object obj2 = arrayList14.get(i40);
                            i40++;
                            TLRPC.User user3 = (TLRPC.User) obj2;
                            jv6Var3.k(user3.id, user3);
                        }
                    }
                    if (!arrayList13.isEmpty()) {
                        ArrayList arrayList15 = new ArrayList();
                        qs7Var.R(TextUtils.join(",", arrayList13), arrayList15);
                        int size7 = arrayList15.size();
                        while (i7 < size7) {
                            Object obj3 = arrayList15.get(i7);
                            i7++;
                            TLRPC.Chat chat3 = (TLRPC.Chat) obj3;
                            jv6Var4.k(chat3.id, chat3);
                        }
                    }
                } catch (Exception e4) {
                    rk4.g(e4, true);
                }
                cn.g3(new tlb(f3cVar, i39, arrayList11, jv6Var3, jv6Var4));
                return;
            case 27:
                e0 e0Var = (e0) this.c;
                String str3 = (String) this.d;
                int i41 = this.b;
                d0 d0Var = e0Var.r.q1;
                try {
                    String lowerCase = str3.trim().toLowerCase();
                    if (lowerCase.length() == 0) {
                        e0Var.d = -1;
                        cn.g3(new qwa((Object) e0Var, e0Var.d, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 13));
                        return;
                    }
                    String S0 = uo6.D0().S0(lowerCase, true, false);
                    if (!lowerCase.equals(S0) && S0.length() != 0) {
                        str = S0;
                    }
                    int i42 = (str != null ? 1 : 0) + 1;
                    String[] strArr = new String[i42];
                    strArr[0] = lowerCase;
                    if (str != null) {
                        strArr[1] = str;
                    }
                    ArrayList arrayList16 = new ArrayList();
                    ArrayList arrayList17 = new ArrayList();
                    int size8 = d0Var.d.size();
                    for (int i43 = 0; i43 < size8; i43++) {
                        ArrayList arrayList18 = (ArrayList) d0Var.d.get(i43);
                        String c = nof.c(((h8c) arrayList18.get(0)).e);
                        String lowerCase2 = c.toLowerCase();
                        int i44 = 0;
                        while (true) {
                            if (i44 < i42) {
                                String str4 = strArr[i44];
                                if (lowerCase2.contains(str4)) {
                                    arrayList16.add(arrayList18);
                                    arrayList17.add(e0.E(c, str4));
                                } else {
                                    i44++;
                                }
                            }
                        }
                    }
                    cn.g3(new qwa((Object) e0Var, i41, (Object) arrayList16, (Object) arrayList17, (byte) 13));
                    return;
                } catch (Exception e5) {
                    rk4.g(e5, true);
                    return;
                }
            case 28:
                a();
                return;
            default:
                ((rbc) this.c).b((short[]) this.d, this.b);
                return;
        }
    }

    public /* synthetic */ v79(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ v79(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
