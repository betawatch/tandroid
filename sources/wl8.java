// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wl8 implements ggc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wl8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b(Object obj, Object obj2) {
        boolean z;
        int i;
        rk9 rk9Var;
        em9 em9Var = (em9) this.b;
        ((Integer) obj).getClass();
        ArrayList arrayList = (ArrayList) obj2;
        ArrayList arrayList2 = em9Var.t3;
        ArrayList arrayList3 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj3 = arrayList.get(i2);
            i2++;
            Object obj4 = ((acc) obj3).H;
            if (obj4 instanceof mk0) {
                arrayList3.add((mk0) obj4);
            }
        }
        if (arrayList3.size() >= 2) {
            ArrayList arrayList4 = new ArrayList();
            int size2 = arrayList3.size();
            int i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i4 = -1;
            int i5 = 0;
            int i6 = 0;
            while (i6 < size2) {
                Object obj5 = arrayList3.get(i6);
                i6++;
                mk0 mk0Var = (mk0) obj5;
                int indexOf = arrayList2.indexOf(mk0Var);
                if (indexOf < 0) {
                    return;
                }
                int i7 = indexOf + 1;
                if (em9.w3(mk0Var) && !((TL_iv.pageBlockDetails) mk0Var.b).open) {
                    int P3 = em9Var.P3(indexOf);
                    i7 = P3 >= arrayList2.size() ? arrayList2.size() : P3 + 1;
                }
                arrayList4.add(new ArrayList(arrayList2.subList(indexOf, i7)));
                i3 = Math.min(i3, indexOf);
                i4 = Math.max(i4, i7);
                i5 += i7 - indexOf;
            }
            if (i5 == i4 - i3) {
                ArrayList arrayList5 = new ArrayList(i5);
                int size3 = arrayList4.size();
                int i8 = 0;
                while (i8 < size3) {
                    Object obj6 = arrayList4.get(i8);
                    i8++;
                    arrayList5.addAll((ArrayList) obj6);
                }
                for (int i9 = 0; i9 < arrayList5.size(); i9++) {
                    if (arrayList2.get(i3 + i9) != arrayList5.get(i9)) {
                        rk9 rk9Var2 = em9Var.R3;
                        if (rk9Var2 != null) {
                            rk9Var2.d();
                        }
                        for (int i10 = 0; i10 < arrayList5.size(); i10++) {
                            arrayList2.set(i3 + i10, (mk0) arrayList5.get(i10));
                        }
                        mk0 mk0Var2 = em9Var.a4;
                        ArrayList arrayList6 = em9.A4;
                        if (mk0Var2 != null) {
                            ArrayList arrayList7 = mk0Var2.k;
                            int indexOf2 = arrayList2.indexOf(mk0Var2);
                            if (indexOf2 >= 0) {
                                ArrayList arrayList8 = indexOf2 > 0 ? ((mk0) arrayList2.get(indexOf2 - 1)).k : arrayList6;
                                int i11 = indexOf2 + 1;
                                if (i11 < arrayList2.size()) {
                                    arrayList6 = ((mk0) arrayList2.get(i11)).k;
                                }
                                if (arrayList8.size() < arrayList6.size()) {
                                    arrayList8 = arrayList6;
                                }
                                if (!arrayList7.equals(arrayList8)) {
                                    arrayList7.clear();
                                    arrayList7.addAll(arrayList8);
                                    z = true;
                                    boolean w2 = em9Var.w2();
                                    i = 0;
                                    while (i < arrayList2.size()) {
                                        mk0 mk0Var3 = (mk0) arrayList2.get(i);
                                        if (!mk0Var3.i && !em9.w3(mk0Var3)) {
                                            mk0 mk0Var4 = i > 0 ? (mk0) arrayList2.get(i - 1) : null;
                                            int max = mk0Var4 != null ? Math.max(0, mk0Var4.c) : 0;
                                            if (em9.D3(mk0Var3.b)) {
                                                mk0Var3.c = max;
                                                if (max > 0) {
                                                    mk0Var3.d = mk0Var4.d > 0 ? 1 : 0;
                                                    mk0Var3.e = false;
                                                    mk0Var3.f = false;
                                                }
                                            } else {
                                                int i12 = mk0Var3.c;
                                                max++;
                                                if (i12 > max) {
                                                    mk0Var3.c = max;
                                                } else {
                                                    max = i12;
                                                }
                                            }
                                            if (max <= 0) {
                                                mk0Var3.c = 0;
                                                mk0Var3.d = 0;
                                                mk0Var3.e = false;
                                                mk0Var3.f = false;
                                            }
                                        }
                                        i++;
                                    }
                                    em9Var.w4();
                                    em9Var.Y1();
                                    if (!z || w2) {
                                        em9Var.g3.O(true);
                                        em9Var.C4();
                                    } else {
                                        em9Var.C4();
                                    }
                                    rk9Var = em9Var.R3;
                                    if (rk9Var == null) {
                                        rk9Var.h();
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                        z = false;
                        boolean w22 = em9Var.w2();
                        i = 0;
                        while (i < arrayList2.size()) {
                        }
                        em9Var.w4();
                        em9Var.Y1();
                        if (z) {
                        }
                        em9Var.g3.O(true);
                        em9Var.C4();
                        rk9Var = em9Var.R3;
                        if (rk9Var == null) {
                        }
                    }
                }
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        u5a u5aVar = (u5a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        t5a t5aVar = u5aVar.b2;
        t5a t5aVar2 = u5aVar.a2;
        TLRPC.User user = u5aVar.T1;
        t5a t5aVar3 = u5aVar.Z1;
        if (t5aVar3 != null) {
            ArrayList arrayList2 = t5aVar3.d;
            if (t5aVar2 != null) {
                ArrayList arrayList3 = t5aVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(wec.h(u5aVar.a).e()));
                arrayList.add(acc.E(3, hl.M(64.0f)));
                int i = 29;
                if (t5aVar != null && !TextUtils.isEmpty(t5aVar.c.q)) {
                    ArrayList arrayList4 = t5aVar.d;
                    int size = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList4.get(i2);
                        i2++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(ig3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(ig3.d(tLObject)));
                            acc w = acc.w(tLObject);
                            w.L(ig3.d(tLObject) == ig3.d(u5aVar.V1));
                            arrayList.add(w);
                        }
                    }
                    if (t5aVar.f) {
                        arrayList.add(acc.p(29));
                        arrayList.add(acc.p(29));
                        arrayList.add(acc.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(acc.k(u5aVar.Y1));
                        return;
                    }
                    return;
                }
                if (user != null) {
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            break;
                        }
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        if (ig3.d((TLObject) obj4) == ig3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(ig3.d(user)))) {
                                arrayList.add(acc.r(xd6.M0(gd2.V(u5aVar.S1) ? 2131752483 : 2131749245, null)));
                                hashSet.add(Long.valueOf(ig3.d(user)));
                                acc w2 = acc.w(user);
                                w2.L(ig3.d(user) == ig3.d(u5aVar.V1));
                                arrayList.add(w2);
                                z = false;
                            }
                        }
                    }
                }
                z = true;
                int size3 = arrayList2.size();
                int i4 = 0;
                while (i4 < size3) {
                    Object obj5 = arrayList2.get(i4);
                    i4++;
                    TLObject tLObject2 = (TLObject) obj5;
                    int i5 = i;
                    if (!hashSet.contains(Long.valueOf(ig3.d(tLObject2)))) {
                        if (z) {
                            arrayList.add(acc.r(xd6.M0(gd2.V(u5aVar.S1) ? 2131752483 : 2131749245, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(ig3.d(tLObject2)));
                        acc w3 = acc.w(tLObject2);
                        w3.L(ig3.d(tLObject2) == ig3.d(u5aVar.V1));
                        arrayList.add(w3);
                    }
                    i = i5;
                }
                int i6 = i;
                if (t5aVar3.f) {
                    arrayList.add(acc.p(i6));
                    arrayList.add(acc.p(i6));
                    arrayList.add(acc.p(i6));
                }
                if (user == null || hashSet.contains(Long.valueOf(ig3.d(user)))) {
                    z2 = true;
                } else {
                    arrayList.add(acc.r(xd6.M0(gd2.V(u5aVar.S1) ? 2131752246 : 2131749174, null)));
                    hashSet.add(Long.valueOf(ig3.d(user)));
                    acc w4 = acc.w(user);
                    w4.L(ig3.d(user) == ig3.d(u5aVar.V1));
                    arrayList.add(w4);
                    z2 = false;
                }
                int size4 = arrayList3.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj6 = arrayList3.get(i7);
                    i7++;
                    TLObject tLObject3 = (TLObject) obj6;
                    if (!hashSet.contains(Long.valueOf(ig3.d(tLObject3)))) {
                        if (z2) {
                            arrayList.add(acc.r(xd6.M0(gd2.V(u5aVar.S1) ? 2131752246 : 2131749174, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(ig3.d(tLObject3)));
                        acc w5 = acc.w(tLObject3);
                        w5.L(ig3.d(tLObject3) == ig3.d(u5aVar.V1));
                        arrayList.add(w5);
                    }
                }
                if (arrayList3.isEmpty() || !t5aVar2.f) {
                    return;
                }
                arrayList.add(acc.p(i6));
                arrayList.add(acc.p(i6));
                arrayList.add(acc.p(i6));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        t5a t5aVar = (t5a) this.b;
        ArrayList arrayList = t5aVar.e;
        TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = t5aVar.a;
        ArrayList arrayList2 = t5aVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (t5aVar.r) {
                arrayList2.clear();
                t5aVar.r = false;
            }
            t5aVar.h = true;
            t5aVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        ef7.s1(i).j4(channels_channelparticipants.users, false);
        ef7.s1(i).c4(channels_channelparticipants.chats, false);
        if (t5aVar.r) {
            arrayList2.clear();
            t5aVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = channels_channelparticipants.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject b2 = ef7.s1(i).b2(ig3.n(channelParticipant.peer));
            if (b2 != null) {
                arrayList2.add(b2);
            }
        }
        if (channels_channelparticipants.participants.size() < 30) {
            t5aVar.h = true;
        }
        t5aVar.f = false;
        int size3 = arrayList.size();
        while (i2 < size3) {
            Object obj4 = arrayList.get(i2);
            i2++;
            ((Runnable) obj4).run();
        }
    }

    private final void e(Object obj, Object obj2) {
        z5a z5aVar = (z5a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        v0b v0bVar = z5aVar.T1;
        if (v0bVar == null) {
            return;
        }
        ArrayList arrayList2 = v0bVar.l;
        arrayList.add(acc.D(hl.M(16.0f)));
        if (v0bVar.i && arrayList2.isEmpty()) {
            acc q = acc.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            acc q2 = acc.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            acc q3 = acc.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            acc q4 = acc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            acc q5 = acc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            acc q6 = acc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            acc q7 = acc.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            acc q8 = acc.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            acc q9 = acc.q(9, 34);
            q9.v = 1;
            arrayList.add(q9);
        } else {
            int size = arrayList2.size();
            int i = 0;
            int i2 = 3;
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj3;
                if (!savedStarGift.collection_id.contains(Integer.valueOf(z5aVar.S1))) {
                    int i4 = jz4.b;
                    acc K = acc.K(jz4.class);
                    K.v = 1;
                    K.A = 0;
                    K.H = savedStarGift;
                    K.r = true;
                    K.f = true;
                    K.s = false;
                    HashSet hashSet = z5aVar.U1;
                    int i5 = savedStarGift.msg_id;
                    K.L(hashSet.contains(Long.valueOf(i5 == 0 ? savedStarGift.saved_id : i5)));
                    K.v = 1;
                    arrayList.add(K);
                    i2--;
                    if (i2 == 0) {
                        i2 = 3;
                    }
                }
            }
            if (v0bVar.i || !v0bVar.j) {
                while (true) {
                    if (i >= (i2 <= 0 ? 3 : i2)) {
                        break;
                    }
                    i++;
                    acc q10 = acc.q(i, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(acc.D(hl.M(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        TL_stories.StoryItem storyItem;
        c6a c6aVar = (c6a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        int i = c6aVar.W1;
        s9b s9bVar = c6aVar.U1;
        if (s9bVar == null) {
            return;
        }
        arrayList.add(acc.D(hl.M(16.0f)));
        ArrayList arrayList2 = s9bVar.i;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = i;
        int i4 = 0;
        while (i4 < size) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            a77 a77Var = (a77) obj3;
            int i5 = obb.c;
            acc K = acc.K(obb.class);
            K.v = 1;
            K.A = 0;
            K.H = a77Var;
            K.C = (a77Var == null || (storyItem = a77Var.l) == null) ? -1L : storyItem.id;
            K.f = true;
            K.w = i;
            K.L(c6aVar.V1.containsKey(Integer.valueOf(a77Var.e1())));
            K.v = 1;
            arrayList.add(K);
            i3--;
            if (i3 == 0) {
                i3 = i;
            }
        }
        if (s9bVar.k() || !s9bVar.r) {
            while (true) {
                if (i2 >= (i3 <= 0 ? i : i3)) {
                    break;
                }
                i2++;
                acc q = acc.q(i2, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(acc.D(hl.M(68.0f)));
    }

    private final void g(Object obj, Object obj2) {
        ava avaVar = (ava) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = avaVar.Y1;
        boolean z = avaVar.p2;
        ge0 ge0Var = avaVar.b2;
        ArrayList arrayList3 = avaVar.W1;
        ArrayList arrayList4 = avaVar.V1;
        ge0 ge0Var2 = avaVar.a2;
        ge0 ge0Var3 = avaVar.Z1;
        ArrayList arrayList5 = avaVar.X1;
        if (arrayList5 == null || arrayList4 == null || arrayList3 == null) {
            return;
        }
        arrayList.add(acc.D(hl.M(315.0f)));
        int i = 0;
        ge0Var3.a = 0;
        ge0Var3.b();
        ge0Var2.a = 0;
        ge0Var2.b();
        ge0Var.a = 0;
        ge0Var.b();
        int i2 = avaVar.e2.s;
        if (i2 == 0) {
            arrayList.add(acc.g(hl.T2(xd6.H(',', z ? "GiftPreviewCountModelsCrafting" : "GiftPreviewCountModels", arrayList5.size()))));
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList5.get(i3);
                i3++;
                arrayList.add(xua.i(i2, new wua((TL_stars.starGiftAttributeBackdrop) ge0Var3.b(), (TL_stars.starGiftAttributePattern) ge0Var2.b(), (TL_stars.starGiftAttributeModel) obj3)));
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(acc.g(hl.T2(xd6.H(',', z ? "GiftPreviewCountModelsCrafting2" : "GiftPreviewCountModels", arrayList5.size()))));
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                arrayList.add(xua.i(i2, new wua((TL_stars.starGiftAttributeBackdrop) ge0Var3.b(), (TL_stars.starGiftAttributePattern) ge0Var2.b(), (TL_stars.starGiftAttributeModel) obj4)));
            }
            return;
        }
        if (i2 == 1) {
            arrayList.add(acc.g(hl.T2(xd6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
            int size3 = arrayList4.size();
            while (i < size3) {
                Object obj5 = arrayList4.get(i);
                i++;
                arrayList.add(xua.i(i2, new wua((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) ge0Var2.b(), (TL_stars.starGiftAttributeModel) ge0Var.b())));
            }
            return;
        }
        if (i2 == 2) {
            arrayList.add(acc.g(hl.T2(xd6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj6 = arrayList3.get(i);
                i++;
                arrayList.add(xua.i(i2, new wua((TL_stars.starGiftAttributeBackdrop) ge0Var3.b(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) ge0Var.b())));
            }
        }
    }

    private final void h(Object obj, Object obj2) {
        t2b t2bVar = (t2b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(acc.k(t2bVar.S1));
        arrayList.add(acc.u(xd6.M0(2131743859, null)));
        ArrayList r = e1b.v(t2bVar.a, false).r();
        if (r == null || r.isEmpty()) {
            arrayList.add(acc.p(31));
            arrayList.add(acc.p(31));
            arrayList.add(acc.p(31));
        } else {
            int i = 0;
            int i2 = 1;
            for (int i3 = 0; i3 < r.size(); i3++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i3);
                if (t2bVar.X1 || !tL_starsGiftOption.extended) {
                    int i4 = i2 + 1;
                    int i5 = u2b.b;
                    acc K = acc.K(u2b.class);
                    K.d = i3;
                    K.A = i2;
                    long j = tL_starsGiftOption.stars;
                    K.C = j;
                    K.m = xd6.H(' ', "StarsCount", (int) j);
                    K.n = tL_starsGiftOption.loadingStorePrice ? null : di0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    K.H = tL_starsGiftOption;
                    arrayList.add(K);
                    i2 = i4;
                } else {
                    i++;
                }
            }
            boolean z = t2bVar.X1;
            if (!z && i > 0) {
                String M0 = xd6.M0(z ? 2131747564 : 2131747555, null);
                boolean z2 = !t2bVar.X1;
                int i6 = q2b.b;
                acc K2 = acc.K(q2b.class);
                K2.d = -1;
                K2.m = M0;
                K2.f = z2;
                K2.r = true;
                arrayList.add(K2);
            }
        }
        arrayList.add(acc.k(t2bVar.T1));
    }

    private final void i(Object obj, Object obj2) {
        x2b x2bVar = (x2b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        long j = x2bVar.S1;
        dr0 dr0Var = x2bVar.T1;
        arrayList.add(acc.m(dr0Var));
        boolean z = x2bVar.Y1;
        if (z) {
            dp1.o(2131743859, null, arrayList);
        }
        ArrayList w = e1b.v(x2bVar.a, false).w();
        if (z) {
            if (w == null || w.isEmpty()) {
                arrayList.add(acc.p(31));
                arrayList.add(acc.p(31));
                arrayList.add(acc.p(31));
            } else {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !x2bVar.a2 && z2) {
                            i2++;
                        } else {
                            arrayList.add(u2b.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(acc.k(dr0Var));
                    arrayList.add(acc.u(xd6.M0(2131743859, null)));
                    int i5 = 0;
                    for (int i6 = 0; i6 < w.size(); i6++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i6);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(u2b.i(i6, i3, tL_starsTopupOption2));
                            i5++;
                            i3++;
                        }
                    }
                    if (i5 == 0) {
                        int i7 = 0;
                        while (i7 < w.size()) {
                            arrayList.add(u2b.i(i7, i3, (TL_stars.TL_starsTopupOption) w.get(i7)));
                            i7++;
                            i3++;
                        }
                        boolean z3 = x2bVar.a2;
                        if (!z3 && i2 > 0) {
                            String M0 = xd6.M0(z3 ? 2131747564 : 2131747555, null);
                            boolean z4 = !x2bVar.a2;
                            int i8 = q2b.b;
                            acc K = acc.K(q2b.class);
                            K.d = -1;
                            K.m = M0;
                            K.f = z4;
                            K.r = true;
                            arrayList.add(K);
                        }
                    } else {
                        x2bVar.a2 = true;
                    }
                } else if (i > 0) {
                    boolean z5 = x2bVar.a2;
                    if (!z5 && i2 > 0) {
                        String M02 = xd6.M0(z5 ? 2131747564 : 2131747555, null);
                        boolean z6 = !x2bVar.a2;
                        int i9 = q2b.b;
                        acc K2 = acc.K(q2b.class);
                        K2.d = -1;
                        K2.m = M02;
                        K2.f = z6;
                        K2.r = true;
                        arrayList.add(K2);
                    }
                } else {
                    int i10 = 0;
                    while (i10 < w.size()) {
                        arrayList.add(u2b.i(i10, i3, (TL_stars.TL_starsTopupOption) w.get(i10)));
                        i10++;
                        i3++;
                    }
                }
            }
        }
        arrayList.add(acc.k(x2bVar.U1));
    }

    private final void j(Object obj, Object obj2) {
        y2b y2bVar = (y2b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        dp1.o(2131743859, null, arrayList);
        ArrayList w = e1b.v(y2bVar.a, false).w();
        if (w == null || w.isEmpty()) {
            arrayList.add(acc.p(31));
            arrayList.add(acc.p(31));
            arrayList.add(acc.p(31));
            arrayList.add(acc.p(31));
            arrayList.add(acc.p(31));
        } else {
            int i = 0;
            int i2 = 1;
            for (int i3 = 0; i3 < w.size(); i3++) {
                TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i3);
                if (!tL_starsTopupOption.extended || y2bVar.U1) {
                    arrayList.add(u2b.i(i3, i2, tL_starsTopupOption));
                    i2++;
                } else {
                    i++;
                }
            }
            boolean z = y2bVar.U1;
            if (!z && i > 0) {
                String M0 = xd6.M0(z ? 2131747564 : 2131747555, null);
                boolean z2 = !y2bVar.U1;
                int i4 = q2b.b;
                acc K = acc.K(q2b.class);
                K.d = -1;
                K.m = M0;
                K.f = z2;
                K.r = true;
                arrayList.add(K);
            }
        }
        arrayList.add(acc.k(y2bVar.S1));
    }

    @Override // ggc
    public final void a(Object obj, Object obj2) {
        int i;
        ArrayList arrayList;
        HashSet hashSet;
        int i2;
        String str;
        byte b = this.a;
        char c = 3;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ((y0) obj3).a((TL_stats.TL_statsPollStats) obj);
                break;
            case 1:
                tm8 tm8Var = (tm8) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                String M0 = xd6.M0(2131754261, null);
                acc accVar = new acc(2);
                accVar.m = M0;
                accVar.k = R.raw.bubble;
                arrayList2.add(accVar);
                acc i3 = acc.i(1, xd6.M0(2131754262, null));
                i3.L(tm8Var.n);
                arrayList2.add(i3);
                arrayList2.add(acc.B(2, null));
                if (tm8Var.n) {
                    dp1.o(2131746596, null, arrayList2);
                    int[] a = wqa.a(new int[]{0, 10, 50, 100, lq7.d3, lq7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) tm8Var.getMessagesController().l4.Q1.f());
                    vd8 vd8Var = new vd8((byte) 4);
                    vqa vqaVar = new vqa();
                    vqaVar.c = a;
                    vqaVar.d = (byte) 20;
                    vqaVar.e = vd8Var;
                    tm8Var.b.d((int) Utilities.k(tm8Var.r, 10000L, 0L), vqaVar, new uk7(tm8Var, (byte) 17));
                    arrayList2.add(acc.j(3, tm8Var.b));
                    arrayList2.add(acc.B(4, tm8Var.r > 0 ? tm8Var.Z() : null));
                    TLRPC.Chat M02 = tm8Var.getMessagesController().M0(Long.valueOf(tm8Var.a));
                    if (M02 != null && !TextUtils.isEmpty(gd2.K(M02, false))) {
                        tm8Var.c.setLink(tm8Var.getMessagesController().N2 + "/" + gd2.K(M02, false) + "?direct");
                        arrayList2.add(acc.u(xd6.M0(2131752351, null)));
                        arrayList2.add(acc.j(5, tm8Var.c));
                        break;
                    }
                }
                break;
            case 2:
                xm8 xm8Var = (xm8) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                ArrayList arrayList4 = xm8Var.e;
                ArrayList arrayList5 = xm8Var.n;
                if (xm8Var.d == null) {
                    arrayList3.add(acc.q(-1, 7));
                    arrayList3.add(acc.q(-2, 7));
                    arrayList3.add(acc.q(-3, 7));
                    xm8Var.R = false;
                    break;
                } else {
                    boolean isEmpty = TextUtils.isEmpty(xm8Var.x);
                    if (isEmpty) {
                        if (!arrayList4.isEmpty()) {
                            arrayList3.add(acc.r(xd6.M0(2131745442, null)));
                        }
                        int size = arrayList4.size();
                        int i4 = 0;
                        while (i4 < size) {
                            Object obj4 = arrayList4.get(i4);
                            i4++;
                            acc accVar2 = new acc(33);
                            accVar2.H = (a77) obj4;
                            arrayList3.add(accVar2);
                        }
                    } else {
                        if (!arrayList5.isEmpty()) {
                            arrayList3.add(acc.r(xd6.M0(2131745443, null)));
                        }
                        int size2 = arrayList5.size();
                        int i5 = 0;
                        while (i5 < size2) {
                            Object obj5 = arrayList5.get(i5);
                            i5++;
                            acc accVar3 = new acc(33);
                            accVar3.H = (a77) obj5;
                            arrayList3.add(accVar3);
                        }
                    }
                    if (xm8Var.w || ((xm8Var.N && !xm8Var.O) || (!isEmpty && !arrayList5.isEmpty() && !xm8Var.s))) {
                        arrayList3.add(acc.q(xm8Var.M * 3, 7));
                        arrayList3.add(acc.q((xm8Var.M * 3) + 1, 7));
                        arrayList3.add(acc.q((xm8Var.M * 3) + 2, 7));
                    }
                    xm8Var.R = arrayList3.isEmpty();
                    break;
                }
            case 3:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj3;
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                if (passkeys != null) {
                    privacySettingsActivity.e = passkeys.passkeys;
                    privacySettingsActivity.E0(true);
                    break;
                }
                break;
            case 4:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                RectF rectF = ProfileActivity.Z6;
                f15 f15Var = profileActivity.Q6;
                f15Var.a((Bitmap) obj2);
                uk0.c(f15Var, profileActivity.fragmentView);
                profileActivity.R6.d();
                break;
            case 5:
                px8 px8Var = (px8) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                trb trbVar = px8Var.c;
                wja wjaVar = px8Var.a;
                v0b v0bVar = px8Var.e;
                if (v0bVar != null) {
                    if ((!v0bVar.e || v0bVar.g != 783) && v0bVar.l.size() <= 0) {
                        v0b v0bVar2 = px8Var.e;
                        if (v0bVar2.j && !v0bVar2.i) {
                        }
                    }
                    v0b v0bVar3 = px8Var.e;
                    int max = Math.max(1, (v0bVar3 == null || (i = v0bVar3.n) == 0) ? 3 : Math.min(3, i));
                    v0b v0bVar4 = px8Var.e;
                    if (v0bVar4 != null) {
                        ArrayList arrayList7 = v0bVar4.l;
                        int size3 = arrayList7.size();
                        int i6 = 0;
                        while (true) {
                            int i7 = 3;
                            while (i6 < size3) {
                                Object obj6 = arrayList7.get(i6);
                                i6++;
                                TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj6;
                                boolean z = px8Var.d;
                                int i8 = jz4.b;
                                acc K = acc.K(jz4.class);
                                K.v = 1;
                                K.A = 0;
                                K.H = savedStarGift;
                                K.r = true;
                                K.f = false;
                                K.s = z;
                                K.h = px8Var.h && (px8Var.e != wjaVar.d || savedStarGift.pinned_to_top);
                                arrayList6.add(K);
                                i7--;
                                if (i7 == 0) {
                                    break;
                                }
                            }
                            v0b v0bVar5 = px8Var.e;
                            if (v0bVar5.i || !v0bVar5.j) {
                                int i9 = 0;
                                while (true) {
                                    if (i9 < (i7 <= 0 ? 3 : i7)) {
                                        i9++;
                                        acc q = acc.q(i9, 34);
                                        q.v = 1;
                                        arrayList6.add(q);
                                    }
                                }
                            }
                        }
                    }
                    if (wjaVar.d == px8Var.e) {
                        arrayList6.add(acc.D(hl.M(20.0f)));
                        if (wjaVar.c == wec.h(px8Var.b).e()) {
                            int i10 = xrb.z6;
                            int v0 = xrb.v0(i10, trbVar);
                            String M03 = xd6.M0(2131746390, null);
                            int M = hl.M(24.0f);
                            int i11 = qx8.b;
                            acc K2 = acc.K(qx8.class);
                            K2.m = M03;
                            K2.A = 17;
                            K2.C = v0;
                            K2.B = 14.0f;
                            K2.i = M;
                            K2.k = 0;
                            K2.r = false;
                            K2.H = trbVar;
                            K2.I = Integer.valueOf(i10);
                            arrayList6.add(K2);
                        }
                        arrayList6.add(acc.D(hl.M(82.0f)));
                    } else if (!arrayList6.isEmpty()) {
                        arrayList6.add(acc.D(hl.M(82.0f)));
                    }
                    if (!arrayList6.isEmpty()) {
                        arrayList6.add(0, acc.D(hl.M(px8Var.I ? 42.0f : 12.0f)));
                    }
                    if (px8Var.f.getSpanCount() != max) {
                        hl.d3(new ax8(px8Var, max, (byte) 1));
                    }
                    wjaVar.p();
                    wjaVar.post(new uw8(wjaVar, (byte) 3));
                    break;
                }
                break;
            case 6:
                hz8 hz8Var = (hz8) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                if (!hz8Var.T && !hz8Var.S) {
                    hz8Var.H = bitmap;
                    hz8Var.n.invalidate();
                    hz8Var.d();
                    hz8Var.F.a(bitmap2);
                    hz8Var.h.post(new dz8(hz8Var, (byte) 1));
                    break;
                } else {
                    bitmap.recycle();
                    bitmap2.recycle();
                    break;
                }
                break;
            case 7:
                e29 e29Var = (e29) obj3;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                ArrayList arrayList8 = e29Var.e;
                e29Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    e29Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        e29Var.b.serializeToStream(serializedData);
                        ef7.s1(e29Var.a).Y3.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        ed4.g(e, true);
                    }
                }
                e29Var.d = shareThemeBackdrops != null;
                ArrayList arrayList9 = new ArrayList(arrayList8);
                arrayList8.clear();
                int size4 = arrayList9.size();
                int i12 = 0;
                while (i12 < size4) {
                    Object obj7 = arrayList9.get(i12);
                    i12++;
                    ((Runnable) obj7).run();
                }
                break;
            case 8:
                df9 df9Var = (df9) obj3;
                ArrayList arrayList10 = (ArrayList) obj;
                odc odcVar = df9Var.f;
                ef9 ef9Var = df9Var.w;
                ArrayList arrayList11 = ef9Var.r1;
                jo0 jo0Var = df9Var.h;
                if (jo0Var.getMeasuredHeight() <= 0) {
                    jo0Var.measure(View.MeasureSpec.makeMeasureSpec(hl.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(120.0f), TLObject.FLAG_31));
                }
                acc D = acc.D(jo0Var.getMeasuredHeight());
                D.d = -1;
                D.t = true;
                arrayList10.add(D);
                int measuredHeight = (int) ((jo0Var.getMeasuredHeight() / hl.p) + 0.0f);
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = df9Var.b;
                if (tL_channels_sponsoredMessageReportResultChooseOption != null || df9Var.c != null || df9Var.d != null) {
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null || df9Var.c != null) {
                        Context context = df9Var.getContext();
                        int i13 = xrb.L6;
                        int i14 = ef9.v1;
                        oh5 oh5Var = new oh5(context, i13, 21, 0, 0, false, false, ef9Var.J0);
                        TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption2 = df9Var.b;
                        if (tL_channels_sponsoredMessageReportResultChooseOption2 != null) {
                            oh5Var.setText(tL_channels_sponsoredMessageReportResultChooseOption2.title);
                        } else {
                            TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = df9Var.c;
                            if (tL_reportResultChooseOption != null) {
                                oh5Var.setText(tL_reportResultChooseOption.title);
                            }
                        }
                        vsb.h(xrb.h5, ef9Var.J0, oh5Var);
                        acc k = acc.k(oh5Var);
                        k.d = -2;
                        arrayList10.add(k);
                        measuredHeight += 40;
                    }
                    if (df9Var.b != null) {
                        for (int i15 = 0; i15 < df9Var.b.options.size(); i15++) {
                            acc accVar4 = new acc(30);
                            accVar4.m = df9Var.b.options.get(i15).text;
                            accVar4.k = R.drawable.msg_arrowright;
                            accVar4.d = i15;
                            arrayList10.add(accVar4);
                            measuredHeight += 50;
                        }
                    } else if (df9Var.c != null) {
                        for (int i16 = 0; i16 < df9Var.c.options.size(); i16++) {
                            acc accVar5 = new acc(30);
                            accVar5.m = df9Var.c.options.get(i16).text;
                            accVar5.k = R.drawable.msg_arrowright;
                            accVar5.d = i16;
                            arrayList10.add(accVar5);
                            measuredHeight += 50;
                        }
                    } else if (df9Var.d != null) {
                        if (df9Var.n == null) {
                            Context context2 = df9Var.getContext();
                            int i17 = ef9.v1;
                            cf9 cf9Var = new cf9(df9Var, context2, ef9Var.J0);
                            df9Var.n = cf9Var;
                            cf9Var.setShowLimitWhenNear(100);
                        }
                        df9Var.n.d.setHint(xd6.M0(df9Var.d.optional ? 2131745955 : 2131745961, null));
                        acc k2 = acc.k(df9Var.n);
                        k2.d = -3;
                        arrayList10.add(k2);
                        long j = ef9Var.t1;
                        if (arrayList11 != null && !arrayList11.isEmpty()) {
                            arrayList10.add(acc.C(xd6.M0(arrayList11.size() > 1 ? 2131745957 : 2131745960, null)));
                        } else if (ig3.D(j)) {
                            arrayList10.add(acc.C(xd6.M0(2131745956, null)));
                        } else if (gd2.V(ef7.s1(ef9Var.a).M0(Long.valueOf(-j)))) {
                            arrayList10.add(acc.C(xd6.M0(2131745959, null)));
                        } else {
                            arrayList10.add(acc.C(xd6.M0(2131745958, null)));
                        }
                        if (df9Var.r == null) {
                            d51 d51Var = new d51(ef9Var.J0, df9Var.getContext(), true);
                            df9Var.s = d51Var;
                            d51Var.i(xd6.M0(2131745954, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(df9Var.getContext());
                            df9Var.r = frameLayout;
                            vsb.h(xrb.h5, ef9Var.J0, frameLayout);
                            df9Var.r.addView(df9Var.s, rwe.d(-1, 48.0f, lq7.D1, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(df9Var.getContext());
                            vsb.h(xrb.d7, ef9Var.J0, view);
                            df9Var.r.addView(view, rwe.a(-1.0f, 1.0f / hl.p, 48));
                        }
                        df9Var.s.setEnabled(df9Var.d.optional || !TextUtils.isEmpty(df9Var.n.getText()));
                        df9Var.s.setOnClickListener(new cr8(df9Var, (byte) 6));
                        acc k3 = acc.k(df9Var.r);
                        k3.d = -4;
                        arrayList10.add(k3);
                        measuredHeight += lq7.w1;
                    }
                    ((acc) b00.g(1, arrayList10)).j = true;
                    if (ef9Var.o1 && df9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(df9Var.getContext());
                        Drawable mutate = df9Var.getContext().getResources().getDrawable(R.drawable.greydivider).mutate();
                        vsb.x(frameLayout2, mutate, xrb.b7, ef9Var.J0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        vsb.x(frameLayout2, colorDrawable, xrb.a7, ef9Var.J0, PorterDuff.Mode.SRC_IN);
                        jn2 jn2Var = new jn2(colorDrawable, mutate, 0, 0);
                        jn2Var.x = true;
                        frameLayout2.setBackground(jn2Var);
                        v86 v86Var = new v86(df9Var.getContext(), null);
                        v86Var.setTextSize(1, 14.0f);
                        v86Var.setText(hl.I2(xd6.M0(2131745952, null), ef9Var.J0, null));
                        vsb.X(v86Var, xrb.A6, ef9Var.J0);
                        v86Var.setGravity(17);
                        frameLayout2.addView(v86Var, rwe.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        acc k4 = acc.k(frameLayout2);
                        k4.d = -3;
                        arrayList10.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (odcVar != null) {
                    int i18 = ef9.v1;
                    if (ef9Var.b.getMeasuredHeight() - hl.m < hl.M(measuredHeight)) {
                        odcVar.f3.j1(false);
                        break;
                    } else {
                        Collections.reverse(arrayList10);
                        odcVar.f3.j1(true);
                        break;
                    }
                }
                break;
            case 9:
                eh9 eh9Var = (eh9) obj3;
                ArrayList arrayList12 = (ArrayList) obj;
                vg9 vg9Var = eh9Var.e;
                ArrayList arrayList13 = vg9Var.e;
                int size5 = arrayList13.size();
                int i19 = 0;
                while (i19 < size5) {
                    Object obj8 = arrayList13.get(i19);
                    i19++;
                    arrayList12.add(jz4.i(0, (TL_stars.TL_starGiftUnique) obj8, false, false, false, true, false));
                }
                if (vg9Var.z || !vg9Var.A) {
                    acc q2 = acc.q(-1, 34);
                    q2.v = 1;
                    arrayList12.add(q2);
                    acc q3 = acc.q(-2, 34);
                    q3.v = 1;
                    arrayList12.add(q3);
                    acc q4 = acc.q(-3, 34);
                    q4.v = 1;
                    arrayList12.add(q4);
                    if (vg9Var.e.isEmpty()) {
                        acc q5 = acc.q(-4, 34);
                        q5.v = 1;
                        arrayList12.add(q5);
                        acc q6 = acc.q(-5, 34);
                        q6.v = 1;
                        arrayList12.add(q6);
                        acc q7 = acc.q(-6, 34);
                        q7.v = 1;
                        arrayList12.add(q7);
                        acc q8 = acc.q(-7, 34);
                        q8.v = 1;
                        arrayList12.add(q8);
                        acc q9 = acc.q(-8, 34);
                        q9.v = 1;
                        arrayList12.add(q9);
                        acc q10 = acc.q(-9, 34);
                        q10.v = 1;
                        arrayList12.add(q10);
                        acc q11 = acc.q(-10, 34);
                        q11.v = 1;
                        arrayList12.add(q11);
                        acc q12 = acc.q(-11, 34);
                        q12.v = 1;
                        arrayList12.add(q12);
                        acc q13 = acc.q(-12, 34);
                        q13.v = 1;
                        arrayList12.add(q13);
                        acc q14 = acc.q(-13, 34);
                        q14.v = 1;
                        arrayList12.add(q14);
                        acc q15 = acc.q(-14, 34);
                        q15.v = 1;
                        arrayList12.add(q15);
                        acc q16 = acc.q(-15, 34);
                        q16.v = 1;
                        arrayList12.add(q16);
                    }
                }
                eh9Var.s0(arrayList12.isEmpty() && !vg9Var.z);
                break;
            case 10:
                dh9 dh9Var = (dh9) obj3;
                ArrayList arrayList14 = (ArrayList) obj;
                ch9 ch9Var = dh9Var.T1;
                if (ch9Var != null) {
                    v0b v0bVar6 = ch9Var.b;
                    vg9 vg9Var2 = ch9Var.c;
                    if (v0bVar6 != null && vg9Var2 != null) {
                        int currentTime = ConnectionsManager.getInstance(dh9Var.a).getCurrentTime();
                        arrayList14.add(acc.t(-1, xd6.M0(2131749708, null)));
                        ArrayList arrayList15 = v0bVar6.l;
                        int size6 = arrayList15.size();
                        boolean z2 = true;
                        int i20 = 0;
                        int i21 = 0;
                        while (i21 < size6) {
                            Object obj9 = arrayList15.get(i21);
                            i21++;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj9;
                            char c2 = c;
                            if (dh9Var.b2.contains(Long.valueOf(savedStarGift2.gift.id)) || lw7.n(savedStarGift2.gift)) {
                                c = c2;
                            } else {
                                boolean z3 = savedStarGift2.can_craft_at <= currentTime;
                                acc i22 = jz4.i(0, savedStarGift2.gift, false, true, false, false, true);
                                i22.g = z3;
                                arrayList14.add(i22);
                                i20++;
                                c = c2;
                                z2 = false;
                            }
                        }
                        if (v0bVar6.i || !v0bVar6.j) {
                            int i23 = i20 % 3;
                            int i24 = 6 - i23;
                            for (int i25 = 0; i25 < i24; i25++) {
                                acc q17 = acc.q((i25 - i23) + 1, 35);
                                q17.v = 1;
                                arrayList14.add(q17);
                            }
                        } else if (z2) {
                            arrayList14.add(acc.g(xd6.M0(2131749707, null)));
                        }
                        if (vg9Var2.f > 0 || dh9Var.e2) {
                            dh9Var.e2 = true;
                            String M04 = xd6.M0(2131749710, null);
                            acc accVar6 = new acc(42);
                            accVar6.d = -2;
                            accVar6.p = M04;
                            arrayList14.add(accVar6);
                            HorizontalScrollView horizontalScrollView = dh9Var.U1;
                            if (horizontalScrollView != null) {
                                arrayList14.add(acc.j(-3, horizontalScrollView));
                            }
                            ArrayList arrayList16 = vg9Var2.e;
                            int size7 = arrayList16.size();
                            int i26 = 0;
                            while (i26 < size7) {
                                Object obj10 = arrayList16.get(i26);
                                i26++;
                                arrayList14.add(jz4.i(0, (TL_stars.TL_starGiftUnique) obj10, false, true, false, true, true));
                            }
                            if (vg9Var2.z || !vg9Var2.A) {
                                acc q18 = acc.q(10, 35);
                                q18.v = 1;
                                arrayList14.add(q18);
                                acc q19 = acc.q(11, 35);
                                q19.v = 1;
                                arrayList14.add(q19);
                                acc q20 = acc.q(12, 35);
                                q20.v = 1;
                                arrayList14.add(q20);
                                acc q21 = acc.q(13, 35);
                                q21.v = 1;
                                arrayList14.add(q21);
                                acc q22 = acc.q(14, 35);
                                q22.v = 1;
                                arrayList14.add(q22);
                                acc q23 = acc.q(15, 35);
                                q23.v = 1;
                                arrayList14.add(q23);
                                break;
                            }
                        }
                    }
                }
                break;
            case 11:
                ((ArrayList) obj).add(acc.k(((zf5) obj3).T1));
                break;
            case 12:
                mi9 mi9Var = (mi9) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                arrayList17.add(acc.j(1, mi9Var.V1));
                arrayList17.add(acc.j(3, mi9Var.Y1));
                if (mi9Var.d2 != null) {
                    arrayList17.add(acc.j(2, mi9Var.W1));
                    break;
                }
                break;
            case 13:
                em9.N3((em9[]) obj3, (ArrayList) obj, (jdc) obj2);
                break;
            case 14:
                b(obj, obj2);
                break;
            case 15:
                dy9 dy9Var = (dy9) obj3;
                dy9Var.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                dy9Var.e = paint;
                Bitmap bitmap3 = dy9Var.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                dy9Var.d = bitmapShader;
                paint.setShader(bitmapShader);
                dy9Var.f = new Matrix();
                f15 f15Var2 = dy9Var.h;
                f15Var2.a((Bitmap) obj2);
                uk0.c(f15Var2, dy9Var.s);
                ViewGroup viewGroup = dy9Var.E;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    break;
                }
                break;
            case 16:
                ((ArrayList) obj).add(acc.k(((zf5) obj3).T1));
                break;
            case 17:
                c(obj, obj2);
                break;
            case 18:
                d(obj, obj2);
                break;
            case 19:
                e(obj, obj2);
                break;
            case 20:
                f(obj, obj2);
                break;
            case 21:
                kba kbaVar = (kba) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    kbaVar.getMessagesController().Y3(updates, false);
                    break;
                }
                break;
            case 22:
                ((mfa) obj3).a0((ArrayList) obj);
                break;
            case 23:
                mua muaVar = (mua) obj3;
                ArrayList arrayList18 = (ArrayList) obj;
                LinearLayout linearLayout = muaVar.T1;
                if (linearLayout != null) {
                    arrayList18.add(acc.k(linearLayout));
                }
                LinearLayout linearLayout2 = muaVar.U1;
                if (linearLayout2 != null) {
                    arrayList18.add(acc.k(linearLayout2));
                    break;
                }
                break;
            case 24:
                g(obj, obj2);
                break;
            case 25:
                ((h3b) obj3).E0((ArrayList) obj, (jdc) obj2);
                break;
            case 26:
                h(obj, obj2);
                break;
            case 27:
                i(obj, obj2);
                break;
            case 28:
                j(obj, obj2);
                break;
            default:
                e3b e3bVar = (e3b) obj3;
                ArrayList arrayList19 = (ArrayList) obj;
                boolean z4 = e3bVar.e;
                int i27 = e3bVar.d;
                long j2 = e3bVar.f;
                int i28 = e3bVar.c;
                if (j2 != 0) {
                    kt0 g = kt0.g(i28);
                    ArrayList arrayList20 = g.k(j2).a[i27];
                    int size8 = arrayList20.size();
                    int i29 = 0;
                    while (i29 < size8) {
                        Object obj11 = arrayList20.get(i29);
                        i29++;
                        int i30 = b3b.b;
                        acc K3 = acc.K(b3b.class);
                        K3.H = (TL_stars.StarsTransaction) obj11;
                        K3.r = true;
                        arrayList19.add(K3);
                    }
                    if (!g.k(j2).e[i27]) {
                        arrayList19.add(acc.q(arrayList19.size(), 7));
                        arrayList19.add(acc.q(arrayList19.size(), 7));
                        arrayList19.add(acc.q(arrayList19.size(), 7));
                        break;
                    }
                } else {
                    e1b v = e1b.v(i28, z4);
                    ArrayList[] arrayListArr = v.q;
                    if (z4 && r35.c(i28)) {
                        if (e3bVar.n == null) {
                            e3bVar.n = new i6c();
                        }
                        e3bVar.r = c.D(i28).y();
                        ArrayList arrayList21 = arrayListArr[i27];
                        i6c i6cVar = e3bVar.n;
                        q35 q35Var = r35.b[i28];
                        String y = c.D(i28).y();
                        HashSet hashSet2 = i6cVar.a;
                        HashSet hashSet3 = i6cVar.a;
                        HashMap hashMap = i6cVar.b;
                        hashSet2.clear();
                        hashMap.clear();
                        if (y != null && !y.isEmpty()) {
                            hashSet3.add(y);
                        }
                        hashMap.clear();
                        i6cVar.b(4, new ArrayList(hashSet3));
                        if (q35Var != null && q35Var.g == null && System.currentTimeMillis() - q35Var.e <= 600000 && i27 != 1) {
                            TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                            wallettransaction.id = "earnings:" + q35Var.b;
                            wallettransaction.pending = true;
                            wallettransaction.amount = q35Var.c;
                            wallettransaction.date = q35Var.d;
                            wallettransaction.peer = new f6c(y);
                            arrayList19.add(h6c.i(wallettransaction, i6cVar));
                        }
                        HashSet e2 = r35.e(i28);
                        int size9 = arrayList21.size();
                        int i31 = 0;
                        while (i31 < size9) {
                            Object obj12 = arrayList21.get(i31);
                            i31++;
                            TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) obj12;
                            String str2 = starsTransaction.id;
                            if (str2 == null || ((!e2.contains(str2) && (q35Var == null || !starsTransaction.id.equals(q35Var.g))) || starsTransaction.amount == null)) {
                                arrayList = arrayList21;
                                hashSet = e2;
                                i2 = size9;
                                int i32 = b3b.b;
                                acc K4 = acc.K(b3b.class);
                                K4.H = starsTransaction;
                                K4.r = false;
                                arrayList19.add(K4);
                            } else {
                                TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                                StringBuilder sb = new StringBuilder("earnings:");
                                if (q35Var != null) {
                                    arrayList = arrayList21;
                                    if (starsTransaction.id.equals(q35Var.g)) {
                                        str = q35Var.b;
                                        sb.append(str);
                                        wallettransaction2.id = sb.toString();
                                        wallettransaction2.pending = (starsTransaction.pending || starsTransaction.failed) ? false : true;
                                        wallettransaction2.failed = starsTransaction.failed;
                                        hashSet = e2;
                                        i2 = size9;
                                        wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                                        wallettransaction2.date = starsTransaction.date;
                                        wallettransaction2.peer = new f6c(y);
                                        arrayList19.add(h6c.i(wallettransaction2, i6cVar));
                                    }
                                } else {
                                    arrayList = arrayList21;
                                }
                                str = starsTransaction.id;
                                sb.append(str);
                                wallettransaction2.id = sb.toString();
                                wallettransaction2.pending = (starsTransaction.pending || starsTransaction.failed) ? false : true;
                                wallettransaction2.failed = starsTransaction.failed;
                                hashSet = e2;
                                i2 = size9;
                                wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                                wallettransaction2.date = starsTransaction.date;
                                wallettransaction2.peer = new f6c(y);
                                arrayList19.add(h6c.i(wallettransaction2, i6cVar));
                            }
                            arrayList21 = arrayList;
                            e2 = hashSet;
                            size9 = i2;
                        }
                    } else {
                        ArrayList arrayList22 = arrayListArr[i27];
                        int size10 = arrayList22.size();
                        int i33 = 0;
                        while (i33 < size10) {
                            Object obj13 = arrayList22.get(i33);
                            i33++;
                            int i34 = b3b.b;
                            acc K5 = acc.K(b3b.class);
                            K5.H = (TL_stars.StarsTransaction) obj13;
                            K5.r = false;
                            arrayList19.add(K5);
                        }
                    }
                    if (!v.u[i27]) {
                        arrayList19.add(acc.q(arrayList19.size(), 7));
                        arrayList19.add(acc.q(arrayList19.size(), 7));
                        arrayList19.add(acc.q(arrayList19.size(), 7));
                        break;
                    }
                }
                break;
        }
    }
}
