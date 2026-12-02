// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.Components.c0;
import org.telegram.ui.Components.d0;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z39 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ z39(int i, Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = i;
        this.c = obj;
        this.d = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x096c  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x09bb  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x09fe  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0a09  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x0a2f  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x0a46  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x0a3b  */
    /* JADX WARN: Removed duplicated region for block: B:407:0x0a00  */
    /* JADX WARN: Type inference failed for: r1v78, types: [int] */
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
        byte b2 = 7;
        UndoView undoView = null;
        r15 = null;
        String str = null;
        UndoView undoView2 = null;
        SQLiteCursor sQLiteCursor2 = null;
        SQLiteCursor sQLiteCursor3 = null;
        int i7 = 0;
        switch (this.a) {
            case 0:
                d49.p((e) this.c, this.b + 1, (a49) this.d);
                return;
            case 1:
                t79 t79Var = (t79) this.c;
                int i8 = this.b;
                TLRPC.TL_messages_messageReactionsList tL_messages_messageReactionsList = (TLRPC.TL_messages_messageReactionsList) this.d;
                int i9 = t79Var.f;
                TextView textView = t79Var.b;
                z77 z77Var = t79Var.s;
                ImageView imageView = t79Var.d;
                ne0 ne0Var = t79Var.e;
                ArrayList arrayList = t79Var.r;
                ArrayList arrayList2 = t79Var.n;
                if (arrayList2.isEmpty() || arrayList2.size() < i8) {
                    G = ue6.G(i8, "ReactionsCount", new Object[0]);
                } else {
                    G = String.format(ue6.J0(i8, "Reacted"), i8 == arrayList2.size() ? String.valueOf(i8) : i8 + "/" + arrayList2.size());
                }
                if (t79Var.getMeasuredWidth() > 0) {
                    t79Var.w = t79Var.getMeasuredWidth();
                }
                textView.setText(G);
                TLRPC.TL_messageReactions tL_messageReactions = z77Var.k.reactions;
                if (tL_messageReactions != null && tL_messageReactions.results.size() == 1 && !tL_messages_messageReactionsList.reactions.isEmpty()) {
                    ArrayList arrayList3 = nv6.d0(i9).h;
                    int size4 = arrayList3.size();
                    int i10 = 0;
                    while (i10 < size4) {
                        Object obj = arrayList3.get(i10);
                        i10++;
                        TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) obj;
                        if (tL_availableReaction.reaction.equals(tL_messages_messageReactionsList.reactions.get(0).reaction)) {
                            ne0Var.o(iq5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", "webp", null, tL_availableReaction);
                            ne0Var.setVisibility(0);
                            ne0Var.setAlpha(0.0f);
                            ne0Var.animate().alpha(1.0f).start();
                            imageView.setVisibility(8);
                            ArrayList<TLRPC.User> arrayList4 = tL_messages_messageReactionsList.users;
                            size = arrayList4.size();
                            i = 0;
                            while (i < size) {
                                TLRPC.User user = arrayList4.get(i);
                                i++;
                                TLRPC.User user2 = user;
                                TLRPC.Peer peer = z77Var.k.from_id;
                                if (peer == null || user2.id == peer.user_id) {
                                    i6 = i9;
                                } else {
                                    int i11 = i7;
                                    while (true) {
                                        if (i11 < arrayList.size()) {
                                            i6 = i9;
                                            if (((s79) arrayList.get(i11)).b != user2.id) {
                                                i11++;
                                                i9 = i6;
                                            }
                                        } else {
                                            i6 = i9;
                                            arrayList.add(new s79(0, user2));
                                        }
                                    }
                                }
                                i9 = i6;
                                i7 = 0;
                            }
                            int i12 = i9;
                            ArrayList<TLRPC.Chat> arrayList5 = tL_messages_messageReactionsList.chats;
                            size2 = arrayList5.size();
                            i2 = 0;
                            while (i2 < size2) {
                                TLRPC.Chat chat = arrayList5.get(i2);
                                i2++;
                                TLRPC.Chat chat2 = chat;
                                TLRPC.Peer peer2 = z77Var.k.from_id;
                                if (peer2 != null && chat2.id != peer2.user_id) {
                                    while (true) {
                                        if (i5 < arrayList.size()) {
                                            i5 = ((s79) arrayList.get(i5)).b != (-chat2.id) ? i5 + 1 : 0;
                                        } else {
                                            arrayList.add(new s79(0, chat2));
                                        }
                                    }
                                }
                            }
                            rm4 rm4Var = t79Var.a;
                            tc0 tc0Var = t79Var.c;
                            t79Var.setEnabled(arrayList.size() <= 0);
                            i3 = 0;
                            while (i3 < 3) {
                                if (i3 < arrayList.size()) {
                                    i4 = i12;
                                    tc0Var.b(i3, i4, ((s79) arrayList.get(i3)).a);
                                } else {
                                    i4 = i12;
                                    tc0Var.b(i3, i4, null);
                                }
                                i3++;
                                i12 = i4;
                            }
                            size3 = arrayList.size();
                            if (size3 != 1) {
                                M = gl.M(24.0f);
                            } else {
                                if (size3 != 2) {
                                    f = 0.0f;
                                    if (ue6.a0) {
                                        f = gl.M(12.0f);
                                    }
                                    tc0Var.setTranslationX(f);
                                    tc0Var.a(false);
                                    textView.animate().alpha(1.0f).setDuration(220L).start();
                                    tc0Var.animate().alpha(1.0f).setDuration(220L).start();
                                    rm4Var.animate().alpha(0.0f).setDuration(220L).setListener(new eh4(rm4Var)).start();
                                    return;
                                }
                                M = gl.M(12.0f);
                            }
                            f = M;
                            if (ue6.a0) {
                            }
                            tc0Var.setTranslationX(f);
                            tc0Var.a(false);
                            textView.animate().alpha(1.0f).setDuration(220L).start();
                            tc0Var.animate().alpha(1.0f).setDuration(220L).start();
                            rm4Var.animate().alpha(0.0f).setDuration(220L).setListener(new eh4(rm4Var)).start();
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
                int i122 = i9;
                ArrayList<TLRPC.Chat> arrayList52 = tL_messages_messageReactionsList.chats;
                size2 = arrayList52.size();
                i2 = 0;
                while (i2 < size2) {
                }
                rm4 rm4Var2 = t79Var.a;
                tc0 tc0Var2 = t79Var.c;
                t79Var.setEnabled(arrayList.size() <= 0);
                i3 = 0;
                while (i3 < 3) {
                }
                size3 = arrayList.size();
                if (size3 != 1) {
                }
                f = M;
                if (ue6.a0) {
                }
                tc0Var2.setTranslationX(f);
                tc0Var2.a(false);
                textView.animate().alpha(1.0f).setDuration(220L).start();
                tc0Var2.animate().alpha(1.0f).setDuration(220L).start();
                rm4Var2.animate().alpha(0.0f).setDuration(220L).setListener(new eh4(rm4Var2)).start();
                return;
            case 2:
                e eVar = (e) this.c;
                int i13 = this.b;
                ko9 ko9Var = (ko9) this.d;
                p31.b0(eVar).c(ue6.M0(2131754481, null)).j();
                fg7.s1(i13).n0(false);
                gl.d3(ko9Var);
                return;
            case 3:
                Runnable runnable = (Runnable) this.c;
                p31 p31Var = (p31) this.d;
                int i14 = this.b;
                runnable.run();
                p31Var.c(ue6.M0(2131754481, null)).j();
                fg7.s1(i14).n0(false);
                return;
            case 4:
                rq9 rq9Var = (rq9) this.c;
                TL_iv.pageTableCell pagetablecell = (TL_iv.pageTableCell) this.d;
                int i15 = this.b;
                uq9 m = rq9Var.getGrid().m(pagetablecell);
                if (m != null) {
                    xk9 xk9Var = m.a;
                    xk9Var.O();
                    xk9Var.setSelection(Math.max(0, Math.min(i15, xk9Var.length())));
                    return;
                }
                return;
            case 5:
                r2a r2aVar = (r2a) this.c;
                TLRPC.Message message = (TLRPC.Message) this.d;
                int i16 = this.b;
                message.send_state = 0;
                or7 notificationCenter = r2aVar.getNotificationCenter();
                Integer valueOf = Integer.valueOf(message.id);
                Integer valueOf2 = Integer.valueOf(message.id);
                Long valueOf3 = Long.valueOf(message.dialog_id);
                Integer valueOf4 = Integer.valueOf(i16);
                Boolean bool = Boolean.FALSE;
                notificationCenter.k(21, valueOf, valueOf2, message, valueOf3, 0L, valueOf4, bool);
                r2aVar.getNotificationCenter().k(22, Integer.valueOf(message.id), Integer.valueOf(message.id), message, Long.valueOf(message.dialog_id), 0L, Integer.valueOf(i16), bool);
                r2aVar.getSendMessagesHelper().c0(message.id);
                r2aVar.getSendMessagesHelper().h0(message.id, false);
                return;
            case 6:
                gja gjaVar = (gja) this.c;
                int i17 = this.b;
                ArrayList arrayList6 = (ArrayList) this.d;
                eja ejaVar = gjaVar.e;
                jja jjaVar = gjaVar.L;
                if (i17 == gjaVar.r) {
                    gjaVar.b();
                    gjaVar.J = false;
                    gjaVar.w = i17;
                    if (gjaVar.s != i17) {
                        ejaVar.b();
                    }
                    jia jiaVar = jjaVar.w1;
                    gja gjaVar2 = jjaVar.D1;
                    if (jiaVar.getAdapter() != gjaVar2) {
                        jjaVar.C0();
                        gjaVar2.f();
                    }
                    for (int i18 = 0; i18 < arrayList6.size(); i18++) {
                        TLObject tLObject = ((yia) arrayList6.get(i18)).b;
                        if (tLObject instanceof TLRPC.User) {
                            fg7.s1(jjaVar.a).i4((TLRPC.User) tLObject, true, false);
                        } else if (tLObject instanceof TLRPC.Chat) {
                            fg7.s1(jjaVar.a).a4((TLRPC.Chat) tLObject, true);
                        }
                    }
                    Object[] objArr = !gjaVar.d.isEmpty() && arrayList6.isEmpty();
                    if (gjaVar.d.isEmpty()) {
                        arrayList6.isEmpty();
                    }
                    if (objArr != false) {
                        jjaVar.C0();
                    }
                    gjaVar.d = arrayList6;
                    ejaVar.f(arrayList6, null);
                    int i19 = gjaVar.K;
                    if (gjaVar.b() != 0 || ejaVar.e() || gjaVar.J) {
                        jjaVar.o2.b(i19);
                    } else {
                        jjaVar.H1.e(false, true);
                    }
                    gjaVar.f();
                    jjaVar.y0(true);
                    return;
                }
                return;
            case 7:
                foa foaVar = (foa) this.c;
                foaVar.L(this.b, (ub9) this.d, false);
                foaVar.N1 = null;
                return;
            case 8:
                ((foa) this.c).A0(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 9:
                e eVar2 = (e) this.c;
                fl6 fl6Var = (fl6) this.d;
                int i20 = this.b;
                if (eVar2 instanceof ov1) {
                    ov1 ov1Var = (ov1) eVar2;
                    ov1Var.i6();
                    undoView = ov1Var.N3;
                } else if (eVar2 instanceof ProfileActivity) {
                    undoView = ((ProfileActivity) eVar2).M;
                }
                if (undoView != null) {
                    if (fl6Var.m() == 1) {
                        undoView.m(((TLRPC.Dialog) fl6Var.n(0)).id, Integer.valueOf(i20), 53);
                        return;
                    } else {
                        undoView.k(0L, 53, Integer.valueOf(i20), Integer.valueOf(fl6Var.m()), null, null);
                        return;
                    }
                }
                return;
            case 10:
                rna rnaVar = (rna) this.c;
                int i21 = this.b;
                TLRPC.TL_messages_search tL_messages_search = (TLRPC.TL_messages_search) this.d;
                if (i21 == rnaVar.F) {
                    rnaVar.E = ConnectionsManager.getInstance(rnaVar.d).sendRequest(tL_messages_search, new w22(rnaVar, i21, b));
                    return;
                }
                return;
            case 11:
                rna rnaVar2 = (rna) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i22 = this.b;
                ArrayList arrayList7 = rnaVar2.h;
                int i23 = rnaVar2.d;
                if ((tLObject2 instanceof TLRPC.messages_Messages) && i22 == rnaVar2.F) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject2;
                    fg7.s1(i23).j4(messages_messages.users, false);
                    fg7.s1(i23).c4(messages_messages.chats, false);
                    vi7.a0(i23).n1(messages_messages.users, messages_messages.chats, true, true);
                    for (int i24 = 0; i24 < messages_messages.messages.size(); i24++) {
                        z77 z77Var2 = new z77(i23, messages_messages.messages.get(i24), false, true);
                        if (z77Var2.z2()) {
                            z77Var2.S2 = true;
                        }
                        z77Var2.J5(rnaVar2.x, true);
                        arrayList7.add(z77Var2);
                    }
                    rnaVar2.w = messages_messages.count;
                    if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                        rnaVar2.s = arrayList7.size() >= messages_messages.count;
                    } else if (messages_messages instanceof TLRPC.TL_messages_messages) {
                        rnaVar2.s = true;
                    }
                    rnaVar2.G(false);
                    rnaVar2.r = false;
                    rnaVar2.E = -1;
                    return;
                }
                return;
            case 12:
                lsa lsaVar = (lsa) this.c;
                int i25 = this.b;
                yc2 yc2Var = (yc2) this.d;
                lsaVar.Z0 = false;
                if (!lsaVar.W0 && lsaVar.X0) {
                    lsaVar.x(true);
                    return;
                }
                lsaVar.n0 = lsaVar.g1[0];
                lsaVar.g();
                sr3.q(i25).v(yc2Var);
                lsaVar.D();
                lsaVar.s();
                return;
            case 13:
                wya wyaVar = (wya) this.c;
                int i26 = this.b;
                TL_stars.StarGift starGift = (TL_stars.StarGift) this.d;
                int[] iArr = wyaVar.W;
                sya syaVar = wyaVar.f;
                qya qyaVar = wyaVar.h;
                if (starGift != null) {
                    uya uyaVar = new uya(wyaVar.getContext());
                    uyaVar.a(starGift, false);
                    uyaVar.setRotation(180.0f);
                    qyaVar.f(i26, uyaVar);
                    uyaVar.setScaleX(0.5f);
                    uyaVar.setScaleY(0.5f);
                    uyaVar.setAlpha(0.0f);
                    ViewPropertyAnimator duration = uyaVar.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(520L);
                    q53 q53Var = q53.h;
                    ViewPropertyAnimator interpolator = duration.setInterpolator(q53Var);
                    interpolator.setUpdateListener(new nia(wyaVar, b2));
                    interpolator.start();
                    qyaVar.a[i26].setVisibility(8);
                    syaVar.setVisibility(0);
                    syaVar.setAlpha(0.0f);
                    syaVar.animate().alpha(0.5f).setDuration(820L).setInterpolator(q53Var).start();
                    return;
                }
                FrameLayout frameLayout = new FrameLayout(wyaVar.getContext());
                w69 w69Var = new w69(wyaVar.getContext());
                w69Var.f(R.raw.gift_broken, 32, 32, null);
                frameLayout.addView(w69Var, vxe.e(32, 32, 17));
                w69Var.setScaleX(0.5f);
                w69Var.setScaleY(0.5f);
                w69Var.setAlpha(0.0f);
                w69Var.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).start();
                wyaVar.m0 = w69Var;
                frameLayout.setBackground(new kza(gl.M(12.0f), etb.p1(0.075f, -1)));
                qyaVar.a[i26].setVisibility(8);
                frameLayout.setRotation(180.0f);
                qyaVar.f(i26, frameLayout);
                wyaVar.G.a(iArr[2], iArr[3]);
                vya vyaVar = wyaVar.b;
                int[] iArr2 = wyaVar.V;
                vyaVar.a(iArr2[2], iArr2[3]);
                syaVar.a(iArr[3], iArr[2]);
                return;
            case 14:
                ((nwa) this.d).a(ue6.a0(null, null, 2131749996, bc.J0(this.b)), (nza) this.c, Boolean.FALSE);
                return;
            case 15:
                j2b j2bVar = (j2b) this.c;
                int i27 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                boolean[] zArr = j2bVar.r;
                ArrayList[] arrayListArr = j2bVar.q;
                int i28 = j2bVar.a;
                j2bVar.t[i27] = false;
                if (tLObject3 instanceof TL_stars.StarsStatus) {
                    TL_stars.StarsStatus starsStatus = (TL_stars.StarsStatus) tLObject3;
                    fg7.s1(i28).j4(starsStatus.users, false);
                    fg7.s1(i28).c4(starsStatus.chats, false);
                    arrayListArr[i27].addAll(starsStatus.history);
                    zArr[i27] = !arrayListArr[i27].isEmpty() || zArr[i27];
                    boolean[] zArr2 = j2bVar.u;
                    r3 = (starsStatus.flags & 1) == 0;
                    zArr2[i27] = r3;
                    j2bVar.s[i27] = r3 ? null : starsStatus.next_offset;
                    j2bVar.j0(starsStatus.balance);
                    or7.f(i28).k(or7.A3, new Object[0]);
                    return;
                }
                return;
            case 16:
                y01.u((Context) this.c, "https://" + fg7.s1(this.b).N2 + "/nft/" + ((String) this.d));
                return;
            case 17:
                ?? r1 = this.b;
                Integer num = (Integer) this.c;
                f fVar = (f) this.d;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = vi7.a0(r1).b;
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
                                    fVar.a(Long.valueOf(r2.hash), (TLRPC.TL_messages_emojiGroups) messages_emojigroups);
                                } else {
                                    fVar.a(0L, null);
                                }
                                sQLiteCursor2 = sQLiteCursor;
                            } catch (Exception e) {
                                e = e;
                                zd4.g(e, true);
                                fVar.a(0L, null);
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
            case 18:
                int i29 = this.b;
                TLRPC.TL_messages_emojiGroups tL_messages_emojiGroups = (TLRPC.TL_messages_emojiGroups) this.c;
                Integer num2 = (Integer) this.d;
                try {
                    SQLiteDatabase sQLiteDatabase2 = vi7.a0(i29).b;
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
                    zd4.g(e3, true);
                    return;
                }
            case 19:
                i9b i9bVar = (i9b) this.c;
                fl6 fl6Var2 = (fl6) this.d;
                int i30 = this.b;
                e eVar3 = i9bVar.Q2.B1;
                if (eVar3 instanceof ov1) {
                    ov1 ov1Var2 = (ov1) eVar3;
                    ov1Var2.i6();
                    undoView2 = ov1Var2.N3;
                } else if (eVar3 instanceof ProfileActivity) {
                    undoView2 = ((ProfileActivity) eVar3).M;
                }
                if (undoView2 != null) {
                    if (fl6Var2.m() == 1) {
                        undoView2.m(((TLRPC.Dialog) fl6Var2.n(0)).id, Integer.valueOf(i30), 53);
                        return;
                    } else {
                        undoView2.k(0L, 53, Integer.valueOf(i30), Integer.valueOf(fl6Var2.m()), null, null);
                        return;
                    }
                }
                return;
            case 20:
                TLObject tLObject4 = (TLObject) this.c;
                int i31 = this.b;
                cq2 cq2Var = (cq2) this.d;
                if (tLObject4 instanceof TL_stories.TL_albums) {
                    ArrayList<TL_stories.TL_storyAlbum> arrayList8 = ((TL_stories.TL_albums) tLObject4).albums;
                    int size5 = arrayList8.size();
                    while (i7 < size5) {
                        TL_stories.TL_storyAlbum tL_storyAlbum = arrayList8.get(i7);
                        i7++;
                        TL_stories.TL_storyAlbum tL_storyAlbum2 = tL_storyAlbum;
                        if (tL_storyAlbum2.album_id == i31) {
                            cq2Var.a(tL_storyAlbum2);
                            return;
                        }
                    }
                }
                cq2Var.a(null);
                return;
            case 21:
                gl.d3(new jd4(this.b, ((vi7) this.c).k0(new ArrayList((HashSet) this.d))));
                return;
            case 22:
                fhb fhbVar = (fhb) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i32 = this.b;
                ohb ohbVar = fhbVar.d;
                ehb ehbVar = ohbVar.o0;
                int i33 = ohbVar.h;
                ehbVar.B0 = arrayList9;
                ehbVar.z0 = i33;
                ehbVar.setAdapter(null);
                ehbVar.setAdapter(ehbVar.A0);
                ehbVar.setCurrentItem(i32);
                ehbVar.D0 = true;
                return;
            case 23:
                dkb dkbVar = (dkb) this.c;
                String str2 = (String) this.d;
                int i34 = this.b;
                ArrayList arrayList10 = new ArrayList(1);
                jv6 jv6Var = new jv6();
                jv6Var.a = str2;
                jv6Var.b = null;
                arrayList10.add(jv6Var);
                nv6.d0(dkbVar.a).Q(arrayList10, 15, false, false, new dka((Object) dkbVar, i34, (Object) str2, (Object) arrayList10, (byte) 8));
                return;
            case 24:
                ipb ipbVar = (ipb) this.c;
                vi7 vi7Var = (vi7) this.d;
                int i35 = this.b;
                ArrayList arrayList11 = new ArrayList();
                fl6 fl6Var3 = new fl6();
                fl6 fl6Var4 = new fl6();
                try {
                    ArrayList arrayList12 = new ArrayList();
                    ArrayList arrayList13 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase3 = vi7Var.b;
                    Locale locale = Locale.US;
                    SQLiteCursor queryFinalized = sQLiteDatabase3.queryFinalized("SELECT DISTINCT uid FROM media_v4 WHERE uid != 0 AND mid > 0 AND type = 4", new Object[0]);
                    while (queryFinalized.next()) {
                        long longValue = queryFinalized.longValue(0);
                        if (!bh3.B(longValue)) {
                            arrayList11.add(Long.valueOf(longValue));
                            if (bh3.D(longValue)) {
                                arrayList12.add(Long.valueOf(longValue));
                            } else {
                                arrayList13.add(Long.valueOf(-longValue));
                            }
                        }
                    }
                    queryFinalized.dispose();
                    if (!arrayList12.isEmpty()) {
                        ArrayList arrayList14 = new ArrayList();
                        vi7Var.m0(arrayList12, arrayList14, false);
                        int size6 = arrayList14.size();
                        int i36 = 0;
                        while (i36 < size6) {
                            Object obj2 = arrayList14.get(i36);
                            i36++;
                            TLRPC.User user3 = (TLRPC.User) obj2;
                            fl6Var3.k(user3.id, user3);
                        }
                    }
                    if (!arrayList13.isEmpty()) {
                        ArrayList arrayList15 = new ArrayList();
                        vi7Var.R(TextUtils.join(",", arrayList13), arrayList15);
                        int size7 = arrayList15.size();
                        while (i7 < size7) {
                            Object obj3 = arrayList15.get(i7);
                            i7++;
                            TLRPC.Chat chat3 = (TLRPC.Chat) obj3;
                            fl6Var4.k(chat3.id, chat3);
                        }
                    }
                } catch (Exception e4) {
                    zd4.g(e4, true);
                }
                gl.d3(new fpb(ipbVar, i35, arrayList11, fl6Var3, fl6Var4, (byte) 0));
                return;
            case 25:
                d0 d0Var = (d0) this.c;
                String str3 = (String) this.d;
                int i37 = this.b;
                c0 c0Var = d0Var.r.n1;
                try {
                    String lowerCase = str3.trim().toLowerCase();
                    if (lowerCase.length() == 0) {
                        d0Var.d = -1;
                        gl.d3(new dka((Object) d0Var, d0Var.d, (Object) new ArrayList(), (Object) new ArrayList(), (byte) 10));
                        return;
                    }
                    String S0 = ue6.D0().S0(lowerCase, true, false);
                    if (!lowerCase.equals(S0) && S0.length() != 0) {
                        str = S0;
                    }
                    int i38 = (str != null ? 1 : 0) + 1;
                    String[] strArr = new String[i38];
                    strArr[0] = lowerCase;
                    if (str != null) {
                        strArr[1] = str;
                    }
                    ArrayList arrayList16 = new ArrayList();
                    ArrayList arrayList17 = new ArrayList();
                    int size8 = c0Var.d.size();
                    for (int i39 = 0; i39 < size8; i39++) {
                        ArrayList arrayList18 = (ArrayList) c0Var.d.get(i39);
                        String c = a6f.c(((eub) arrayList18.get(0)).e);
                        String lowerCase2 = c.toLowerCase();
                        int i40 = 0;
                        while (true) {
                            if (i40 < i38) {
                                String str4 = strArr[i40];
                                if (lowerCase2.contains(str4)) {
                                    arrayList16.add(arrayList18);
                                    arrayList17.add(d0.E(c, str4));
                                } else {
                                    i40++;
                                }
                            }
                        }
                    }
                    gl.d3(new dka((Object) d0Var, i37, (Object) arrayList16, (Object) arrayList17, (byte) 10));
                    return;
                } catch (Exception e5) {
                    zd4.g(e5, true);
                    return;
                }
            case 26:
                gl.d3(new dka(this.c, this.d, this.b, (Object) klb.c(gl.p, R.raw.default_pattern, gl.M(120.0f), gl.M(140.0f), -16777216, 1), (byte) 11));
                return;
            case 27:
                ((ixb) this.c).b((short[]) this.d, this.b);
                return;
            case 28:
                qyb qybVar = (qyb) this.c;
                ul1 ul1Var = (ul1) this.d;
                int i41 = this.b;
                ov1 ov1Var3 = ul1Var.b;
                int i42 = ov1.Ed;
                ov1Var3.Ta(i41);
                if (i41 != 1 && i41 != 13) {
                    r3 = false;
                }
                qybVar.b(r3);
                return;
            default:
                z77 z77Var3 = (z77) this.c;
                sc2 sc2Var = (sc2) this.d;
                int i43 = this.b;
                HashMap hashMap = z7c.Q;
                if (hashMap != null) {
                    hashMap.remove(Integer.valueOf(z7c.v(z77Var3)));
                }
                if (sc2Var != null) {
                    sc2Var.Y(3);
                }
                or7.f(i43).k(or7.A1, z77Var3);
                or7.f(i43).k(or7.E1, new Object[0]);
                return;
        }
    }

    public /* synthetic */ z39(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ z39(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}
