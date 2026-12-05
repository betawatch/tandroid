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
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zo8 implements yjc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zo8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        d1a d1aVar = (d1a) this.b;
        d1aVar.c = (Bitmap) obj;
        Paint paint = new Paint(1);
        d1aVar.e = paint;
        Bitmap bitmap = d1aVar.c;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        d1aVar.d = bitmapShader;
        paint.setShader(bitmapShader);
        d1aVar.f = new Matrix();
        g35 g35Var = d1aVar.h;
        g35Var.a((Bitmap) obj2);
        sl0.d(g35Var, d1aVar.s);
        ViewGroup viewGroup = d1aVar.E;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    private final void c(Object obj, Object obj2) {
        ((ArrayList) obj).add(rfc.k(((ai5) this.b).P1));
    }

    private final void d(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        u8a u8aVar = (u8a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        t8a t8aVar = u8aVar.X1;
        t8a t8aVar2 = u8aVar.W1;
        TLRPC.User user = u8aVar.P1;
        t8a t8aVar3 = u8aVar.V1;
        if (t8aVar3 != null) {
            ArrayList arrayList2 = t8aVar3.d;
            if (t8aVar2 != null) {
                ArrayList arrayList3 = t8aVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(nic.h(u8aVar.a).e()));
                arrayList.add(rfc.F(3, pl.M(64.0f)));
                int i = 29;
                if (t8aVar != null && !TextUtils.isEmpty(t8aVar.c.q)) {
                    ArrayList arrayList4 = t8aVar.d;
                    int size = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList4.get(i2);
                        i2++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(uh3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(uh3.d(tLObject)));
                            rfc x = rfc.x(tLObject);
                            x.M(uh3.d(tLObject) == uh3.d(u8aVar.R1));
                            arrayList.add(x);
                        }
                    }
                    if (t8aVar.f) {
                        arrayList.add(rfc.p(29));
                        arrayList.add(rfc.p(29));
                        arrayList.add(rfc.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(rfc.k(u8aVar.U1));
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
                        if (uh3.d((TLObject) obj4) == uh3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(uh3.d(user)))) {
                                arrayList.add(rfc.s(ag6.M0(ne2.V(u8aVar.O1) ? 2131752483 : 2131749245, null)));
                                hashSet.add(Long.valueOf(uh3.d(user)));
                                rfc x2 = rfc.x(user);
                                x2.M(uh3.d(user) == uh3.d(u8aVar.R1));
                                arrayList.add(x2);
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
                    if (!hashSet.contains(Long.valueOf(uh3.d(tLObject2)))) {
                        if (z) {
                            arrayList.add(rfc.s(ag6.M0(ne2.V(u8aVar.O1) ? 2131752483 : 2131749245, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(uh3.d(tLObject2)));
                        rfc x3 = rfc.x(tLObject2);
                        x3.M(uh3.d(tLObject2) == uh3.d(u8aVar.R1));
                        arrayList.add(x3);
                    }
                    i = i5;
                }
                int i6 = i;
                if (t8aVar3.f) {
                    arrayList.add(rfc.p(i6));
                    arrayList.add(rfc.p(i6));
                    arrayList.add(rfc.p(i6));
                }
                if (user == null || hashSet.contains(Long.valueOf(uh3.d(user)))) {
                    z2 = true;
                } else {
                    arrayList.add(rfc.s(ag6.M0(ne2.V(u8aVar.O1) ? 2131752246 : 2131749174, null)));
                    hashSet.add(Long.valueOf(uh3.d(user)));
                    rfc x4 = rfc.x(user);
                    x4.M(uh3.d(user) == uh3.d(u8aVar.R1));
                    arrayList.add(x4);
                    z2 = false;
                }
                int size4 = arrayList3.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj6 = arrayList3.get(i7);
                    i7++;
                    TLObject tLObject3 = (TLObject) obj6;
                    if (!hashSet.contains(Long.valueOf(uh3.d(tLObject3)))) {
                        if (z2) {
                            arrayList.add(rfc.s(ag6.M0(ne2.V(u8aVar.O1) ? 2131752246 : 2131749174, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(uh3.d(tLObject3)));
                        rfc x5 = rfc.x(tLObject3);
                        x5.M(uh3.d(tLObject3) == uh3.d(u8aVar.R1));
                        arrayList.add(x5);
                    }
                }
                if (arrayList3.isEmpty() || !t8aVar2.f) {
                    return;
                }
                arrayList.add(rfc.p(i6));
                arrayList.add(rfc.p(i6));
                arrayList.add(rfc.p(i6));
            }
        }
    }

    private final void e(Object obj, Object obj2) {
        t8a t8aVar = (t8a) this.b;
        ArrayList arrayList = t8aVar.e;
        TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = t8aVar.a;
        ArrayList arrayList2 = t8aVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (t8aVar.r) {
                arrayList2.clear();
                t8aVar.r = false;
            }
            t8aVar.h = true;
            t8aVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        kh7.s1(i).k4(channels_channelparticipants.users, false);
        kh7.s1(i).d4(channels_channelparticipants.chats, false);
        if (t8aVar.r) {
            arrayList2.clear();
            t8aVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = channels_channelparticipants.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject b2 = kh7.s1(i).b2(uh3.n(channelParticipant.peer));
            if (b2 != null) {
                arrayList2.add(b2);
            }
        }
        if (channels_channelparticipants.participants.size() < 30) {
            t8aVar.h = true;
        }
        t8aVar.f = false;
        int size3 = arrayList.size();
        while (i2 < size3) {
            Object obj4 = arrayList.get(i2);
            i2++;
            ((Runnable) obj4).run();
        }
    }

    private final void f(Object obj, Object obj2) {
        z8a z8aVar = (z8a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        f4b f4bVar = z8aVar.P1;
        if (f4bVar == null) {
            return;
        }
        ArrayList arrayList2 = f4bVar.l;
        arrayList.add(rfc.E(pl.M(16.0f)));
        if (f4bVar.i && arrayList2.isEmpty()) {
            rfc q = rfc.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            rfc q2 = rfc.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            rfc q3 = rfc.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            rfc q4 = rfc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            rfc q5 = rfc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            rfc q6 = rfc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            rfc q7 = rfc.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            rfc q8 = rfc.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            rfc q9 = rfc.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(z8aVar.O1))) {
                    int i4 = j15.b;
                    rfc L = rfc.L(j15.class);
                    L.v = 1;
                    L.A = 0;
                    L.H = savedStarGift;
                    L.r = true;
                    L.f = true;
                    L.s = false;
                    HashSet hashSet = z8aVar.Q1;
                    int i5 = savedStarGift.msg_id;
                    L.M(hashSet.contains(Long.valueOf(i5 == 0 ? savedStarGift.saved_id : i5)));
                    L.v = 1;
                    arrayList.add(L);
                    i2--;
                    if (i2 == 0) {
                        i2 = 3;
                    }
                }
            }
            if (f4bVar.i || !f4bVar.j) {
                while (true) {
                    if (i >= (i2 <= 0 ? 3 : i2)) {
                        break;
                    }
                    i++;
                    rfc q10 = rfc.q(i, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(rfc.E(pl.M(68.0f)));
    }

    private final void g(Object obj, Object obj2) {
        TL_stories.StoryItem storyItem;
        c9a c9aVar = (c9a) this.b;
        ArrayList arrayList = (ArrayList) obj;
        int i = c9aVar.S1;
        fdb fdbVar = c9aVar.Q1;
        if (fdbVar == null) {
            return;
        }
        arrayList.add(rfc.E(pl.M(16.0f)));
        ArrayList arrayList2 = fdbVar.i;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = i;
        int i4 = 0;
        while (i4 < size) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            e97 e97Var = (e97) obj3;
            int i5 = bfb.c;
            rfc L = rfc.L(bfb.class);
            L.v = 1;
            L.A = 0;
            L.H = e97Var;
            L.C = (e97Var == null || (storyItem = e97Var.l) == null) ? -1L : storyItem.id;
            L.f = true;
            L.w = i;
            L.M(c9aVar.R1.containsKey(Integer.valueOf(e97Var.f1())));
            L.v = 1;
            arrayList.add(L);
            i3--;
            if (i3 == 0) {
                i3 = i;
            }
        }
        if (fdbVar.k() || !fdbVar.r) {
            while (true) {
                if (i2 >= (i3 <= 0 ? i : i3)) {
                    break;
                }
                i2++;
                rfc q = rfc.q(i2, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(rfc.E(pl.M(68.0f)));
    }

    private final void h(Object obj, Object obj2) {
        kea keaVar = (kea) this.b;
        TLRPC.Updates updates = (TLRPC.Updates) obj;
        if (updates != null) {
            keaVar.getMessagesController().Z3(updates, false);
        }
    }

    private final void i(Object obj, Object obj2) {
        ((nia) this.b).b0((ArrayList) obj);
    }

    private final void j(Object obj, Object obj2) {
        xxa xxaVar = (xxa) this.b;
        ArrayList arrayList = (ArrayList) obj;
        LinearLayout linearLayout = xxaVar.P1;
        if (linearLayout != null) {
            arrayList.add(rfc.k(linearLayout));
        }
        LinearLayout linearLayout2 = xxaVar.Q1;
        if (linearLayout2 != null) {
            arrayList.add(rfc.k(linearLayout2));
        }
    }

    private final void k(Object obj, Object obj2) {
        mya myaVar = (mya) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = myaVar.U1;
        boolean z = myaVar.l2;
        ef0 ef0Var = myaVar.X1;
        ArrayList arrayList3 = myaVar.S1;
        ArrayList arrayList4 = myaVar.R1;
        ef0 ef0Var2 = myaVar.W1;
        ef0 ef0Var3 = myaVar.V1;
        ArrayList arrayList5 = myaVar.T1;
        if (arrayList5 == null || arrayList4 == null || arrayList3 == null) {
            return;
        }
        arrayList.add(rfc.E(pl.M(315.0f)));
        int i = 0;
        ef0Var3.a = 0;
        ef0Var3.b();
        ef0Var2.a = 0;
        ef0Var2.b();
        ef0Var.a = 0;
        ef0Var.b();
        int i2 = myaVar.a2.s;
        if (i2 == 0) {
            arrayList.add(rfc.g(pl.U2(ag6.H(',', z ? "GiftPreviewCountModelsCrafting" : "GiftPreviewCountModels", arrayList5.size()))));
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList5.get(i3);
                i3++;
                arrayList.add(jya.i(i2, new iya((TL_stars.starGiftAttributeBackdrop) ef0Var3.b(), (TL_stars.starGiftAttributePattern) ef0Var2.b(), (TL_stars.starGiftAttributeModel) obj3)));
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(rfc.g(pl.U2(ag6.H(',', z ? "GiftPreviewCountModelsCrafting2" : "GiftPreviewCountModels", arrayList5.size()))));
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                arrayList.add(jya.i(i2, new iya((TL_stars.starGiftAttributeBackdrop) ef0Var3.b(), (TL_stars.starGiftAttributePattern) ef0Var2.b(), (TL_stars.starGiftAttributeModel) obj4)));
            }
            return;
        }
        if (i2 == 1) {
            arrayList.add(rfc.g(pl.U2(ag6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
            int size3 = arrayList4.size();
            while (i < size3) {
                Object obj5 = arrayList4.get(i);
                i++;
                arrayList.add(jya.i(i2, new iya((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) ef0Var2.b(), (TL_stars.starGiftAttributeModel) ef0Var.b())));
            }
            return;
        }
        if (i2 == 2) {
            arrayList.add(rfc.g(pl.U2(ag6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj6 = arrayList3.get(i);
                i++;
                arrayList.add(jya.i(i2, new iya((TL_stars.starGiftAttributeBackdrop) ef0Var3.b(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) ef0Var.b())));
            }
        }
    }

    private final void l(Object obj, Object obj2) {
        ((t6b) this.b).F0((ArrayList) obj, (ahc) obj2);
    }

    private final void m(Object obj, Object obj2) {
        d6b d6bVar = (d6b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(rfc.k(d6bVar.O1));
        arrayList.add(rfc.v(ag6.M0(2131743808, null)));
        ArrayList r = o4b.v(d6bVar.a, false).r();
        if (r == null || r.isEmpty()) {
            arrayList.add(rfc.p(31));
            arrayList.add(rfc.p(31));
            arrayList.add(rfc.p(31));
        } else {
            int i = 0;
            int i2 = 1;
            for (int i3 = 0; i3 < r.size(); i3++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i3);
                if (d6bVar.T1 || !tL_starsGiftOption.extended) {
                    int i4 = i2 + 1;
                    int i5 = e6b.b;
                    rfc L = rfc.L(e6b.class);
                    L.d = i3;
                    L.A = i2;
                    long j = tL_starsGiftOption.stars;
                    L.C = j;
                    L.m = ag6.H(' ', "StarsCount", (int) j);
                    L.n = tL_starsGiftOption.loadingStorePrice ? null : bj0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    L.H = tL_starsGiftOption;
                    arrayList.add(L);
                    i2 = i4;
                } else {
                    i++;
                }
            }
            boolean z = d6bVar.T1;
            if (!z && i > 0) {
                String M0 = ag6.M0(z ? 2131747519 : 2131747510, null);
                boolean z2 = !d6bVar.T1;
                int i6 = a6b.b;
                rfc L2 = rfc.L(a6b.class);
                L2.d = -1;
                L2.m = M0;
                L2.f = z2;
                L2.r = true;
                arrayList.add(L2);
            }
        }
        arrayList.add(rfc.k(d6bVar.P1));
    }

    private final void n(Object obj, Object obj2) {
        h6b h6bVar = (h6b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        long j = h6bVar.O1;
        bs0 bs0Var = h6bVar.P1;
        arrayList.add(rfc.m(bs0Var));
        boolean z = h6bVar.U1;
        if (z) {
            cq1.p(2131743808, null, arrayList);
        }
        ArrayList w = o4b.v(h6bVar.a, false).w();
        if (z) {
            if (w == null || w.isEmpty()) {
                arrayList.add(rfc.p(31));
                arrayList.add(rfc.p(31));
                arrayList.add(rfc.p(31));
            } else {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !h6bVar.W1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(e6b.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(rfc.k(bs0Var));
                    arrayList.add(rfc.v(ag6.M0(2131743808, null)));
                    int i5 = 0;
                    for (int i6 = 0; i6 < w.size(); i6++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i6);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(e6b.i(i6, i3, tL_starsTopupOption2));
                            i5++;
                            i3++;
                        }
                    }
                    if (i5 == 0) {
                        int i7 = 0;
                        while (i7 < w.size()) {
                            arrayList.add(e6b.i(i7, i3, (TL_stars.TL_starsTopupOption) w.get(i7)));
                            i7++;
                            i3++;
                        }
                        boolean z3 = h6bVar.W1;
                        if (!z3 && i2 > 0) {
                            String M0 = ag6.M0(z3 ? 2131747519 : 2131747510, null);
                            boolean z4 = !h6bVar.W1;
                            int i8 = a6b.b;
                            rfc L = rfc.L(a6b.class);
                            L.d = -1;
                            L.m = M0;
                            L.f = z4;
                            L.r = true;
                            arrayList.add(L);
                        }
                    } else {
                        h6bVar.W1 = true;
                    }
                } else if (i > 0) {
                    boolean z5 = h6bVar.W1;
                    if (!z5 && i2 > 0) {
                        String M02 = ag6.M0(z5 ? 2131747519 : 2131747510, null);
                        boolean z6 = !h6bVar.W1;
                        int i9 = a6b.b;
                        rfc L2 = rfc.L(a6b.class);
                        L2.d = -1;
                        L2.m = M02;
                        L2.f = z6;
                        L2.r = true;
                        arrayList.add(L2);
                    }
                } else {
                    int i10 = 0;
                    while (i10 < w.size()) {
                        arrayList.add(e6b.i(i10, i3, (TL_stars.TL_starsTopupOption) w.get(i10)));
                        i10++;
                        i3++;
                    }
                }
            }
        }
        arrayList.add(rfc.k(h6bVar.Q1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0217  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0288  */
    @Override // yjc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        int i;
        Object[] objArr;
        int i2;
        rn9 rn9Var;
        byte b = this.a;
        byte b2 = 7;
        int i3 = -1;
        char c = 1;
        char c2 = 1;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                o8b o8bVar = ((ap8) obj3).P1;
                if (o8bVar != null) {
                    arrayList.add(rfc.E(pl.M(12.0f)));
                    arrayList.add(rfc.h(0, 0, o8bVar));
                    break;
                }
                break;
            case 1:
                ((y0) obj3).a((TL_stats.TL_statsPollStats) obj);
                break;
            case 2:
                xp8 xp8Var = (xp8) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                String M0 = ag6.M0(2131754261, null);
                rfc rfcVar = new rfc(2);
                rfcVar.m = M0;
                rfcVar.k = R.raw.bubble;
                arrayList2.add(rfcVar);
                rfc i4 = rfc.i(1, ag6.M0(2131754262, null));
                i4.M(xp8Var.n);
                arrayList2.add(i4);
                arrayList2.add(rfc.C(2, null));
                if (xp8Var.n) {
                    cq1.p(2131746551, null, arrayList2);
                    int[] a = gua.a(new int[]{0, 10, 50, 100, rt7.d3, rt7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) xp8Var.getMessagesController().n4.S1.f());
                    ab8 ab8Var = new ab8((byte) 8);
                    fua fuaVar = new fua();
                    fuaVar.c = a;
                    fuaVar.d = (byte) 20;
                    fuaVar.e = ab8Var;
                    xp8Var.b.d((int) Utilities.k(xp8Var.r, 10000L, 0L), fuaVar, new wm7(xp8Var, (byte) 16));
                    arrayList2.add(rfc.j(3, xp8Var.b));
                    arrayList2.add(rfc.C(4, xp8Var.r > 0 ? xp8Var.a0() : null));
                    TLRPC.Chat M02 = xp8Var.getMessagesController().M0(Long.valueOf(xp8Var.a));
                    if (M02 != null && !TextUtils.isEmpty(ne2.K(M02, false))) {
                        xp8Var.c.setLink(xp8Var.getMessagesController().P2 + "/" + ne2.K(M02, false) + "?direct");
                        arrayList2.add(rfc.v(ag6.M0(2131752351, null)));
                        arrayList2.add(rfc.j(5, xp8Var.c));
                        break;
                    }
                }
                break;
            case 3:
                bq8 bq8Var = (bq8) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                ArrayList arrayList4 = bq8Var.e;
                ArrayList arrayList5 = bq8Var.n;
                if (bq8Var.d == null) {
                    arrayList3.add(rfc.q(-1, 7));
                    arrayList3.add(rfc.q(-2, 7));
                    arrayList3.add(rfc.q(-3, 7));
                    bq8Var.R = false;
                    break;
                } else {
                    boolean isEmpty = TextUtils.isEmpty(bq8Var.x);
                    if (isEmpty) {
                        if (!arrayList4.isEmpty()) {
                            arrayList3.add(rfc.s(ag6.M0(2131745394, null)));
                        }
                        int size = arrayList4.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj4 = arrayList4.get(i5);
                            i5++;
                            rfc rfcVar2 = new rfc(33);
                            rfcVar2.H = (e97) obj4;
                            arrayList3.add(rfcVar2);
                        }
                    } else {
                        if (!arrayList5.isEmpty()) {
                            arrayList3.add(rfc.s(ag6.M0(2131745395, null)));
                        }
                        int size2 = arrayList5.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj5 = arrayList5.get(i6);
                            i6++;
                            rfc rfcVar3 = new rfc(33);
                            rfcVar3.H = (e97) obj5;
                            arrayList3.add(rfcVar3);
                        }
                    }
                    if (bq8Var.w || ((bq8Var.N && !bq8Var.O) || (!isEmpty && !arrayList5.isEmpty() && !bq8Var.s))) {
                        arrayList3.add(rfc.q(bq8Var.M * 3, 7));
                        arrayList3.add(rfc.q((bq8Var.M * 3) + 1, 7));
                        arrayList3.add(rfc.q((bq8Var.M * 3) + 2, 7));
                    }
                    bq8Var.R = arrayList3.isEmpty();
                    break;
                }
            case 4:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj3;
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                if (passkeys != null) {
                    privacySettingsActivity.e = passkeys.passkeys;
                    privacySettingsActivity.F0(true);
                    break;
                }
                break;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                RectF rectF = ProfileActivity.a7;
                g35 g35Var = profileActivity.R6;
                g35Var.a((Bitmap) obj2);
                sl0.d(g35Var, profileActivity.fragmentView);
                profileActivity.S6.d();
                break;
            case 6:
                s09 s09Var = (s09) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                hvb hvbVar = s09Var.c;
                ana anaVar = s09Var.a;
                f4b f4bVar = s09Var.e;
                if (f4bVar != null) {
                    if ((!f4bVar.e || f4bVar.g != 783) && f4bVar.l.size() <= 0) {
                        f4b f4bVar2 = s09Var.e;
                        if (f4bVar2.j && !f4bVar2.i) {
                        }
                    }
                    f4b f4bVar3 = s09Var.e;
                    int max = Math.max(1, (f4bVar3 == null || (i = f4bVar3.n) == 0) ? 3 : Math.min(3, i));
                    f4b f4bVar4 = s09Var.e;
                    if (f4bVar4 != null) {
                        ArrayList arrayList7 = f4bVar4.l;
                        int size3 = arrayList7.size();
                        int i7 = 3;
                        int i8 = 0;
                        while (i8 < size3) {
                            Object obj6 = arrayList7.get(i8);
                            i8++;
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj6;
                            boolean z = s09Var.d;
                            int i9 = j15.b;
                            rfc L = rfc.L(j15.class);
                            L.v = 1;
                            L.A = 0;
                            L.H = savedStarGift;
                            L.r = true;
                            L.f = false;
                            L.s = z;
                            L.h = s09Var.h && (s09Var.e != anaVar.d || savedStarGift.pinned_to_top);
                            arrayList6.add(L);
                            i7--;
                            if (i7 == 0) {
                                i7 = 3;
                            }
                        }
                        f4b f4bVar5 = s09Var.e;
                        if (f4bVar5.i || !f4bVar5.j) {
                            int i10 = 0;
                            while (true) {
                                if (i10 < (i7 <= 0 ? 3 : i7)) {
                                    i10++;
                                    rfc q = rfc.q(i10, 34);
                                    q.v = 1;
                                    arrayList6.add(q);
                                }
                            }
                        }
                    }
                    if (anaVar.d == s09Var.e) {
                        arrayList6.add(rfc.E(pl.M(20.0f)));
                        if (anaVar.c == nic.h(s09Var.b).e()) {
                            int i11 = lvb.z6;
                            int v0 = lvb.v0(i11, hvbVar);
                            String M03 = ag6.M0(2131746345, null);
                            int M = pl.M(24.0f);
                            int i12 = t09.b;
                            rfc L2 = rfc.L(t09.class);
                            L2.m = M03;
                            L2.A = 17;
                            L2.C = v0;
                            L2.B = 14.0f;
                            L2.i = M;
                            L2.k = 0;
                            L2.r = false;
                            L2.H = hvbVar;
                            L2.I = Integer.valueOf(i11);
                            arrayList6.add(L2);
                        }
                        arrayList6.add(rfc.E(pl.M(82.0f)));
                    } else if (!arrayList6.isEmpty()) {
                        arrayList6.add(rfc.E(pl.M(82.0f)));
                    }
                    if (!arrayList6.isEmpty()) {
                        arrayList6.add(0, rfc.E(pl.M(s09Var.J ? 42.0f : 12.0f)));
                    }
                    if (s09Var.f.getSpanCount() != max) {
                        pl.e3(new d09(s09Var, max, c == true ? 1 : 0));
                    }
                    anaVar.r();
                    anaVar.post(new xz8(anaVar, (byte) 3));
                    break;
                }
                break;
            case 7:
                j29 j29Var = (j29) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                if (!j29Var.T && !j29Var.S) {
                    j29Var.H = bitmap;
                    j29Var.n.invalidate();
                    j29Var.d();
                    j29Var.F.a(bitmap2);
                    j29Var.h.post(new f29(j29Var, c2 == true ? 1 : 0));
                    break;
                } else {
                    bitmap.recycle();
                    bitmap2.recycle();
                    break;
                }
                break;
            case 8:
                j59 j59Var = (j59) obj3;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                ArrayList arrayList8 = j59Var.e;
                j59Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    j59Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        j59Var.b.serializeToStream(serializedData);
                        kh7.s1(j59Var.a).a4.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        ef4.g(e, true);
                    }
                }
                j59Var.d = shareThemeBackdrops != null;
                ArrayList arrayList9 = new ArrayList(arrayList8);
                arrayList8.clear();
                int size4 = arrayList9.size();
                int i13 = 0;
                while (i13 < size4) {
                    Object obj7 = arrayList9.get(i13);
                    i13++;
                    ((Runnable) obj7).run();
                }
                break;
            case 9:
                ci9 ci9Var = (ci9) obj3;
                ArrayList arrayList10 = (ArrayList) obj;
                fhc fhcVar = ci9Var.f;
                di9 di9Var = ci9Var.w;
                ArrayList arrayList11 = di9Var.n1;
                hp0 hp0Var = ci9Var.h;
                if (hp0Var.getMeasuredHeight() <= 0) {
                    hp0Var.measure(View.MeasureSpec.makeMeasureSpec(pl.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(120.0f), TLObject.FLAG_31));
                }
                rfc E = rfc.E(hp0Var.getMeasuredHeight());
                E.d = -1;
                E.t = true;
                arrayList10.add(E);
                int measuredHeight = (int) ((hp0Var.getMeasuredHeight() / pl.p) + 0.0f);
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = ci9Var.b;
                if (tL_channels_sponsoredMessageReportResultChooseOption != null || ci9Var.c != null || ci9Var.d != null) {
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null || ci9Var.c != null) {
                        Context context = ci9Var.getContext();
                        int i14 = lvb.L6;
                        int i15 = di9.r1;
                        pj5 pj5Var = new pj5(context, i14, 21, 0, 0, false, false, di9Var.H0);
                        TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption2 = ci9Var.b;
                        if (tL_channels_sponsoredMessageReportResultChooseOption2 != null) {
                            pj5Var.setText(tL_channels_sponsoredMessageReportResultChooseOption2.title);
                        } else {
                            TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = ci9Var.c;
                            if (tL_reportResultChooseOption != null) {
                                pj5Var.setText(tL_reportResultChooseOption.title);
                            }
                        }
                        jwb.h(lvb.h5, di9Var.H0, pj5Var);
                        rfc k = rfc.k(pj5Var);
                        k.d = -2;
                        arrayList10.add(k);
                        measuredHeight += 40;
                    }
                    if (ci9Var.b != null) {
                        for (int i16 = 0; i16 < ci9Var.b.options.size(); i16++) {
                            rfc rfcVar4 = new rfc(30);
                            rfcVar4.m = ci9Var.b.options.get(i16).text;
                            rfcVar4.k = R.drawable.msg_arrowright;
                            rfcVar4.d = i16;
                            arrayList10.add(rfcVar4);
                            measuredHeight += 50;
                        }
                    } else if (ci9Var.c != null) {
                        for (int i17 = 0; i17 < ci9Var.c.options.size(); i17++) {
                            rfc rfcVar5 = new rfc(30);
                            rfcVar5.m = ci9Var.c.options.get(i17).text;
                            rfcVar5.k = R.drawable.msg_arrowright;
                            rfcVar5.d = i17;
                            arrayList10.add(rfcVar5);
                            measuredHeight += 50;
                        }
                    } else if (ci9Var.d != null) {
                        if (ci9Var.n == null) {
                            Context context2 = ci9Var.getContext();
                            int i18 = di9.r1;
                            bi9 bi9Var = new bi9(ci9Var, context2, di9Var.H0);
                            ci9Var.n = bi9Var;
                            bi9Var.setShowLimitWhenNear(100);
                        }
                        ci9Var.n.d.setHint(ag6.M0(ci9Var.d.optional ? 2131745908 : 2131745914, null));
                        rfc k2 = rfc.k(ci9Var.n);
                        k2.d = -3;
                        arrayList10.add(k2);
                        long j = di9Var.p1;
                        if (arrayList11 != null && !arrayList11.isEmpty()) {
                            arrayList10.add(rfc.D(ag6.M0(arrayList11.size() > 1 ? 2131745910 : 2131745913, null)));
                        } else if (uh3.D(j)) {
                            arrayList10.add(rfc.D(ag6.M0(2131745909, null)));
                        } else if (ne2.V(kh7.s1(di9Var.a).M0(Long.valueOf(-j)))) {
                            arrayList10.add(rfc.D(ag6.M0(2131745912, null)));
                        } else {
                            arrayList10.add(rfc.D(ag6.M0(2131745911, null)));
                        }
                        if (ci9Var.r == null) {
                            b61 b61Var = new b61(di9Var.H0, ci9Var.getContext(), true);
                            ci9Var.s = b61Var;
                            b61Var.i(ag6.M0(2131745907, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(ci9Var.getContext());
                            ci9Var.r = frameLayout;
                            jwb.h(lvb.h5, di9Var.H0, frameLayout);
                            ci9Var.r.addView(ci9Var.s, j0f.d(-1, 48.0f, rt7.D1, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(ci9Var.getContext());
                            jwb.h(lvb.d7, di9Var.H0, view);
                            ci9Var.r.addView(view, j0f.a(-1.0f, 1.0f / pl.p, 48));
                        }
                        ci9Var.s.setEnabled(ci9Var.d.optional || !TextUtils.isEmpty(ci9Var.n.getText()));
                        ci9Var.s.setOnClickListener(new au8(ci9Var, b2));
                        rfc k3 = rfc.k(ci9Var.r);
                        k3.d = -4;
                        arrayList10.add(k3);
                        measuredHeight += rt7.w1;
                    }
                    ((rfc) a10.g(1, arrayList10)).j = true;
                    if (di9Var.k1 && ci9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(ci9Var.getContext());
                        Drawable mutate = ci9Var.getContext().getResources().getDrawable(R.drawable.greydivider).mutate();
                        jwb.x(frameLayout2, mutate, lvb.b7, di9Var.H0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        jwb.x(frameLayout2, colorDrawable, lvb.a7, di9Var.H0, PorterDuff.Mode.SRC_IN);
                        qo2 qo2Var = new qo2(colorDrawable, mutate, 0, 0);
                        qo2Var.x = true;
                        frameLayout2.setBackground(qo2Var);
                        ya6 ya6Var = new ya6(ci9Var.getContext(), null);
                        ya6Var.setTextSize(1, 14.0f);
                        ya6Var.setText(pl.J2(ag6.M0(2131745905, null), di9Var.H0, null));
                        jwb.X(ya6Var, lvb.A6, di9Var.H0);
                        ya6Var.setGravity(17);
                        frameLayout2.addView(ya6Var, j0f.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        rfc k4 = rfc.k(frameLayout2);
                        k4.d = -3;
                        arrayList10.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (fhcVar != null) {
                    int i19 = di9.r1;
                    if (di9Var.b.getMeasuredHeight() - pl.m < pl.M(measuredHeight)) {
                        fhcVar.f3.j1(false);
                        break;
                    } else {
                        Collections.reverse(arrayList10);
                        fhcVar.f3.j1(true);
                        break;
                    }
                }
                break;
            case 10:
                ek9 ek9Var = (ek9) obj3;
                ArrayList arrayList12 = (ArrayList) obj;
                vj9 vj9Var = ek9Var.e;
                ArrayList arrayList13 = vj9Var.e;
                int size5 = arrayList13.size();
                int i20 = 0;
                while (i20 < size5) {
                    Object obj8 = arrayList13.get(i20);
                    i20++;
                    arrayList12.add(j15.i(0, (TL_stars.TL_starGiftUnique) obj8, false, false, false, true, false));
                }
                if (vj9Var.z || !vj9Var.A) {
                    rfc q2 = rfc.q(-1, 34);
                    q2.v = 1;
                    arrayList12.add(q2);
                    rfc q3 = rfc.q(-2, 34);
                    q3.v = 1;
                    arrayList12.add(q3);
                    rfc q4 = rfc.q(-3, 34);
                    q4.v = 1;
                    arrayList12.add(q4);
                    if (vj9Var.e.isEmpty()) {
                        rfc q5 = rfc.q(-4, 34);
                        q5.v = 1;
                        arrayList12.add(q5);
                        rfc q6 = rfc.q(-5, 34);
                        q6.v = 1;
                        arrayList12.add(q6);
                        rfc q7 = rfc.q(-6, 34);
                        q7.v = 1;
                        arrayList12.add(q7);
                        rfc q8 = rfc.q(-7, 34);
                        q8.v = 1;
                        arrayList12.add(q8);
                        rfc q9 = rfc.q(-8, 34);
                        q9.v = 1;
                        arrayList12.add(q9);
                        rfc q10 = rfc.q(-9, 34);
                        q10.v = 1;
                        arrayList12.add(q10);
                        rfc q11 = rfc.q(-10, 34);
                        q11.v = 1;
                        arrayList12.add(q11);
                        rfc q12 = rfc.q(-11, 34);
                        q12.v = 1;
                        arrayList12.add(q12);
                        rfc q13 = rfc.q(-12, 34);
                        q13.v = 1;
                        arrayList12.add(q13);
                        rfc q14 = rfc.q(-13, 34);
                        q14.v = 1;
                        arrayList12.add(q14);
                        rfc q15 = rfc.q(-14, 34);
                        q15.v = 1;
                        arrayList12.add(q15);
                        rfc q16 = rfc.q(-15, 34);
                        q16.v = 1;
                        arrayList12.add(q16);
                    }
                }
                ek9Var.t0(arrayList12.isEmpty() && !vj9Var.z);
                break;
            case 11:
                dk9 dk9Var = (dk9) obj3;
                ArrayList arrayList14 = (ArrayList) obj;
                ck9 ck9Var = dk9Var.P1;
                if (ck9Var != null) {
                    f4b f4bVar6 = ck9Var.b;
                    vj9 vj9Var2 = ck9Var.c;
                    if (f4bVar6 != null && vj9Var2 != null) {
                        int currentTime = ConnectionsManager.getInstance(dk9Var.a).getCurrentTime();
                        arrayList14.add(rfc.u(-1, ag6.M0(2131749708, null)));
                        ArrayList arrayList15 = f4bVar6.l;
                        int size6 = arrayList15.size();
                        boolean z2 = true;
                        int i21 = 0;
                        int i22 = 0;
                        while (i21 < size6) {
                            Object obj9 = arrayList15.get(i21);
                            i21++;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj9;
                            boolean z3 = z2;
                            if (dk9Var.X1.contains(Long.valueOf(savedStarGift2.gift.id)) || pz7.o(savedStarGift2.gift)) {
                                z2 = z3;
                            } else {
                                boolean z4 = savedStarGift2.can_craft_at <= currentTime;
                                rfc i23 = j15.i(0, savedStarGift2.gift, false, true, false, false, true);
                                i23.g = z4;
                                arrayList14.add(i23);
                                i22++;
                                z2 = false;
                            }
                        }
                        boolean z5 = z2;
                        if (f4bVar6.i || !f4bVar6.j) {
                            int i24 = i22 % 3;
                            int i25 = 6 - i24;
                            for (int i26 = 0; i26 < i25; i26++) {
                                rfc q17 = rfc.q((i26 - i24) + 1, 35);
                                q17.v = 1;
                                arrayList14.add(q17);
                            }
                        } else if (z5) {
                            arrayList14.add(rfc.g(ag6.M0(2131749707, null)));
                        }
                        if (vj9Var2.f > 0 || dk9Var.a2) {
                            dk9Var.a2 = true;
                            String M04 = ag6.M0(2131749710, null);
                            rfc rfcVar6 = new rfc(42);
                            rfcVar6.d = -2;
                            rfcVar6.p = M04;
                            arrayList14.add(rfcVar6);
                            HorizontalScrollView horizontalScrollView = dk9Var.Q1;
                            if (horizontalScrollView != null) {
                                arrayList14.add(rfc.j(-3, horizontalScrollView));
                            }
                            ArrayList arrayList16 = vj9Var2.e;
                            int size7 = arrayList16.size();
                            int i27 = 0;
                            while (i27 < size7) {
                                Object obj10 = arrayList16.get(i27);
                                i27++;
                                arrayList14.add(j15.i(0, (TL_stars.TL_starGiftUnique) obj10, false, true, false, true, true));
                            }
                            if (vj9Var2.z || !vj9Var2.A) {
                                rfc q18 = rfc.q(10, 35);
                                q18.v = 1;
                                arrayList14.add(q18);
                                rfc q19 = rfc.q(11, 35);
                                q19.v = 1;
                                arrayList14.add(q19);
                                rfc q20 = rfc.q(12, 35);
                                q20.v = 1;
                                arrayList14.add(q20);
                                rfc q21 = rfc.q(13, 35);
                                q21.v = 1;
                                arrayList14.add(q21);
                                rfc q22 = rfc.q(14, 35);
                                q22.v = 1;
                                arrayList14.add(q22);
                                rfc q23 = rfc.q(15, 35);
                                q23.v = 1;
                                arrayList14.add(q23);
                                break;
                            }
                        }
                    }
                }
                break;
            case 12:
                ((ArrayList) obj).add(rfc.k(((ai5) obj3).P1));
                break;
            case 13:
                ml9 ml9Var = (ml9) obj3;
                ArrayList arrayList17 = (ArrayList) obj;
                arrayList17.add(rfc.j(1, ml9Var.R1));
                arrayList17.add(rfc.j(3, ml9Var.U1));
                if (ml9Var.Z1 != null) {
                    arrayList17.add(rfc.j(2, ml9Var.S1));
                    break;
                }
                break;
            case 14:
                dp9.Q3((dp9[]) obj3, (ArrayList) obj, (ahc) obj2);
                break;
            case 15:
                dp9 dp9Var = (dp9) obj3;
                ((Integer) obj).getClass();
                ArrayList arrayList18 = (ArrayList) obj2;
                ArrayList arrayList19 = dp9Var.t3;
                ArrayList arrayList20 = new ArrayList(arrayList18.size());
                int size8 = arrayList18.size();
                int i28 = 0;
                while (i28 < size8) {
                    Object obj11 = arrayList18.get(i28);
                    i28++;
                    Object obj12 = ((rfc) obj11).H;
                    if (obj12 instanceof kl0) {
                        arrayList20.add((kl0) obj12);
                    }
                }
                if (arrayList20.size() >= 2) {
                    ArrayList arrayList21 = new ArrayList();
                    int size9 = arrayList20.size();
                    int i29 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    int i30 = 0;
                    int i31 = 0;
                    while (i31 < size9) {
                        Object obj13 = arrayList20.get(i31);
                        i31++;
                        kl0 kl0Var = (kl0) obj13;
                        int indexOf = arrayList19.indexOf(kl0Var);
                        if (indexOf < 0) {
                            break;
                        } else {
                            int i32 = indexOf + 1;
                            if (dp9.z3(kl0Var) && !((TL_iv.pageBlockDetails) kl0Var.b).open) {
                                int S3 = dp9Var.S3(indexOf);
                                i32 = S3 >= arrayList19.size() ? arrayList19.size() : S3 + 1;
                            }
                            arrayList21.add(new ArrayList(arrayList19.subList(indexOf, i32)));
                            i29 = Math.min(i29, indexOf);
                            i3 = Math.max(i3, i32);
                            i30 += i32 - indexOf;
                        }
                    }
                    if (i30 == i3 - i29) {
                        ArrayList arrayList22 = new ArrayList(i30);
                        int size10 = arrayList21.size();
                        int i33 = 0;
                        while (i33 < size10) {
                            Object obj14 = arrayList21.get(i33);
                            i33++;
                            arrayList22.addAll((ArrayList) obj14);
                        }
                        for (int i34 = 0; i34 < arrayList22.size(); i34++) {
                            if (arrayList19.get(i29 + i34) != arrayList22.get(i34)) {
                                rn9 rn9Var2 = dp9Var.R3;
                                if (rn9Var2 != null) {
                                    rn9Var2.d();
                                }
                                for (int i35 = 0; i35 < arrayList22.size(); i35++) {
                                    arrayList19.set(i29 + i35, (kl0) arrayList22.get(i35));
                                }
                                kl0 kl0Var2 = dp9Var.a4;
                                ArrayList arrayList23 = dp9.A4;
                                if (kl0Var2 != null) {
                                    ArrayList arrayList24 = kl0Var2.k;
                                    int indexOf2 = arrayList19.indexOf(kl0Var2);
                                    if (indexOf2 >= 0) {
                                        ArrayList arrayList25 = indexOf2 > 0 ? ((kl0) arrayList19.get(indexOf2 - 1)).k : arrayList23;
                                        int i36 = indexOf2 + 1;
                                        if (i36 < arrayList19.size()) {
                                            arrayList23 = ((kl0) arrayList19.get(i36)).k;
                                        }
                                        if (arrayList25.size() < arrayList23.size()) {
                                            arrayList25 = arrayList23;
                                        }
                                        if (!arrayList24.equals(arrayList25)) {
                                            arrayList24.clear();
                                            arrayList24.addAll(arrayList25);
                                            objArr = true;
                                            boolean z22 = dp9Var.z2();
                                            i2 = 0;
                                            while (i2 < arrayList19.size()) {
                                                kl0 kl0Var3 = (kl0) arrayList19.get(i2);
                                                if (!kl0Var3.i && !dp9.z3(kl0Var3)) {
                                                    kl0 kl0Var4 = i2 > 0 ? (kl0) arrayList19.get(i2 - 1) : null;
                                                    int max2 = kl0Var4 != null ? Math.max(0, kl0Var4.c) : 0;
                                                    if (dp9.G3(kl0Var3.b)) {
                                                        kl0Var3.c = max2;
                                                        if (max2 > 0) {
                                                            kl0Var3.d = kl0Var4.d > 0 ? 1 : 0;
                                                            kl0Var3.e = false;
                                                            kl0Var3.f = false;
                                                        }
                                                    } else {
                                                        int i37 = kl0Var3.c;
                                                        max2++;
                                                        if (i37 > max2) {
                                                            kl0Var3.c = max2;
                                                        } else {
                                                            max2 = i37;
                                                        }
                                                    }
                                                    if (max2 <= 0) {
                                                        kl0Var3.c = 0;
                                                        kl0Var3.d = 0;
                                                        kl0Var3.e = false;
                                                        kl0Var3.f = false;
                                                    }
                                                }
                                                i2++;
                                            }
                                            dp9Var.z4();
                                            dp9Var.b2();
                                            if (!objArr == true || z22) {
                                                dp9Var.g3.O(true);
                                                dp9Var.F4();
                                            } else {
                                                dp9Var.F4();
                                            }
                                            rn9Var = dp9Var.R3;
                                            if (rn9Var == null) {
                                                rn9Var.h();
                                                break;
                                            }
                                        }
                                    }
                                }
                                objArr = false;
                                boolean z222 = dp9Var.z2();
                                i2 = 0;
                                while (i2 < arrayList19.size()) {
                                }
                                dp9Var.z4();
                                dp9Var.b2();
                                if (objArr == true) {
                                }
                                dp9Var.g3.O(true);
                                dp9Var.F4();
                                rn9Var = dp9Var.R3;
                                if (rn9Var == null) {
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 16:
                b(obj, obj2);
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
                g(obj, obj2);
                break;
            case 22:
                h(obj, obj2);
                break;
            case 23:
                i(obj, obj2);
                break;
            case 24:
                j(obj, obj2);
                break;
            case 25:
                k(obj, obj2);
                break;
            case 26:
                l(obj, obj2);
                break;
            case 27:
                m(obj, obj2);
                break;
            case 28:
                n(obj, obj2);
                break;
            default:
                i6b i6bVar = (i6b) obj3;
                ArrayList arrayList26 = (ArrayList) obj;
                cq1.p(2131743808, null, arrayList26);
                ArrayList w = o4b.v(i6bVar.a, false).w();
                if (w == null || w.isEmpty()) {
                    arrayList26.add(rfc.p(31));
                    arrayList26.add(rfc.p(31));
                    arrayList26.add(rfc.p(31));
                    arrayList26.add(rfc.p(31));
                    arrayList26.add(rfc.p(31));
                } else {
                    int i38 = 1;
                    int i39 = 0;
                    for (int i40 = 0; i40 < w.size(); i40++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i40);
                        if (!tL_starsTopupOption.extended || i6bVar.Q1) {
                            arrayList26.add(e6b.i(i40, i38, tL_starsTopupOption));
                            i38++;
                        } else {
                            i39++;
                        }
                    }
                    boolean z6 = i6bVar.Q1;
                    if (!z6 && i39 > 0) {
                        String M05 = ag6.M0(z6 ? 2131747519 : 2131747510, null);
                        boolean z7 = !i6bVar.Q1;
                        int i41 = a6b.b;
                        rfc L3 = rfc.L(a6b.class);
                        L3.d = -1;
                        L3.m = M05;
                        L3.f = z7;
                        L3.r = true;
                        arrayList26.add(L3);
                    }
                }
                arrayList26.add(rfc.k(i6bVar.O1));
                break;
        }
    }
}
