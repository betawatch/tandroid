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
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ys8 implements vpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ys8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        g5a g5aVar = (g5a) this.b;
        g5aVar.c = (Bitmap) obj;
        Paint paint = new Paint(1);
        g5aVar.e = paint;
        Bitmap bitmap = g5aVar.c;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        g5aVar.d = bitmapShader;
        paint.setShader(bitmapShader);
        g5aVar.f = new Matrix();
        t55 t55Var = g5aVar.h;
        t55Var.b((Bitmap) obj2);
        dm0.d(t55Var, g5aVar.s);
        ViewGroup viewGroup = g5aVar.E;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    private final void c(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        yca ycaVar = (yca) this.b;
        ArrayList arrayList = (ArrayList) obj;
        xca xcaVar = ycaVar.X1;
        xca xcaVar2 = ycaVar.W1;
        TLRPC.User user = ycaVar.P1;
        xca xcaVar3 = ycaVar.V1;
        if (xcaVar3 != null) {
            ArrayList arrayList2 = xcaVar3.d;
            if (xcaVar2 != null) {
                ArrayList arrayList3 = xcaVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(znc.h(ycaVar.a).e()));
                arrayList.add(ykc.G(3, bm.M(64.0f)));
                int i = 29;
                if (xcaVar != null && !TextUtils.isEmpty(xcaVar.c.q)) {
                    ArrayList arrayList4 = xcaVar.d;
                    int size = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList4.get(i2);
                        i2++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(qi3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(qi3.d(tLObject)));
                            ykc x = ykc.x(tLObject);
                            x.N(qi3.d(tLObject) == qi3.d(ycaVar.R1));
                            arrayList.add(x);
                        }
                    }
                    if (xcaVar.f) {
                        arrayList.add(ykc.p(29));
                        arrayList.add(ykc.p(29));
                        arrayList.add(ykc.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(ykc.k(ycaVar.U1));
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
                        if (qi3.d((TLObject) obj4) == qi3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(qi3.d(user)))) {
                                arrayList.add(ykc.s(wi6.M0(bf2.V(ycaVar.O1) ? 2131752485 : 2131749171, null)));
                                hashSet.add(Long.valueOf(qi3.d(user)));
                                ykc x2 = ykc.x(user);
                                x2.N(qi3.d(user) == qi3.d(ycaVar.R1));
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
                    if (!hashSet.contains(Long.valueOf(qi3.d(tLObject2)))) {
                        if (z) {
                            arrayList.add(ykc.s(wi6.M0(bf2.V(ycaVar.O1) ? 2131752485 : 2131749171, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(qi3.d(tLObject2)));
                        ykc x3 = ykc.x(tLObject2);
                        x3.N(qi3.d(tLObject2) == qi3.d(ycaVar.R1));
                        arrayList.add(x3);
                    }
                    i = i5;
                }
                int i6 = i;
                if (xcaVar3.f) {
                    arrayList.add(ykc.p(i6));
                    arrayList.add(ykc.p(i6));
                    arrayList.add(ykc.p(i6));
                }
                if (user == null || hashSet.contains(Long.valueOf(qi3.d(user)))) {
                    z2 = true;
                } else {
                    arrayList.add(ykc.s(wi6.M0(bf2.V(ycaVar.O1) ? 2131752245 : 2131749100, null)));
                    hashSet.add(Long.valueOf(qi3.d(user)));
                    ykc x4 = ykc.x(user);
                    x4.N(qi3.d(user) == qi3.d(ycaVar.R1));
                    arrayList.add(x4);
                    z2 = false;
                }
                int size4 = arrayList3.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj6 = arrayList3.get(i7);
                    i7++;
                    TLObject tLObject3 = (TLObject) obj6;
                    if (!hashSet.contains(Long.valueOf(qi3.d(tLObject3)))) {
                        if (z2) {
                            arrayList.add(ykc.s(wi6.M0(bf2.V(ycaVar.O1) ? 2131752245 : 2131749100, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(qi3.d(tLObject3)));
                        ykc x5 = ykc.x(tLObject3);
                        x5.N(qi3.d(tLObject3) == qi3.d(ycaVar.R1));
                        arrayList.add(x5);
                    }
                }
                if (arrayList3.isEmpty() || !xcaVar2.f) {
                    return;
                }
                arrayList.add(ykc.p(i6));
                arrayList.add(ykc.p(i6));
                arrayList.add(ykc.p(i6));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        xca xcaVar = (xca) this.b;
        ArrayList arrayList = xcaVar.e;
        TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = xcaVar.a;
        ArrayList arrayList2 = xcaVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (xcaVar.r) {
                arrayList2.clear();
                xcaVar.r = false;
            }
            xcaVar.h = true;
            xcaVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        pk7.u1(i).m4(channels_channelparticipants.users, false);
        pk7.u1(i).f4(channels_channelparticipants.chats, false);
        if (xcaVar.r) {
            arrayList2.clear();
            xcaVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = channels_channelparticipants.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject d2 = pk7.u1(i).d2(qi3.n(channelParticipant.peer));
            if (d2 != null) {
                arrayList2.add(d2);
            }
        }
        if (channels_channelparticipants.participants.size() < 30) {
            xcaVar.h = true;
        }
        xcaVar.f = false;
        int size3 = arrayList.size();
        while (i2 < size3) {
            Object obj4 = arrayList.get(i2);
            i2++;
            ((Runnable) obj4).run();
        }
    }

    private final void e(Object obj, Object obj2) {
        dda ddaVar = (dda) this.b;
        ArrayList arrayList = (ArrayList) obj;
        r8b r8bVar = ddaVar.P1;
        if (r8bVar == null) {
            return;
        }
        ArrayList arrayList2 = r8bVar.l;
        arrayList.add(ykc.F(bm.M(16.0f)));
        if (r8bVar.i && arrayList2.isEmpty()) {
            ykc q = ykc.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            ykc q2 = ykc.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            ykc q3 = ykc.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            ykc q4 = ykc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            ykc q5 = ykc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            ykc q6 = ykc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            ykc q7 = ykc.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            ykc q8 = ykc.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            ykc q9 = ykc.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(ddaVar.O1))) {
                    ykc j = t35.j(savedStarGift, true, false);
                    HashSet hashSet = ddaVar.Q1;
                    int i4 = savedStarGift.msg_id;
                    j.N(hashSet.contains(Long.valueOf(i4 == 0 ? savedStarGift.saved_id : i4)));
                    j.v = 1;
                    arrayList.add(j);
                    i2--;
                    if (i2 == 0) {
                        i2 = 3;
                    }
                }
            }
            if (r8bVar.i || !r8bVar.j) {
                while (true) {
                    if (i >= (i2 <= 0 ? 3 : i2)) {
                        break;
                    }
                    i++;
                    ykc q10 = ykc.q(i, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(ykc.F(bm.M(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        TL_stories.StoryItem storyItem;
        gda gdaVar = (gda) this.b;
        ArrayList arrayList = (ArrayList) obj;
        int i = gdaVar.S1;
        rhb rhbVar = gdaVar.Q1;
        if (rhbVar == null) {
            return;
        }
        arrayList.add(ykc.F(bm.M(16.0f)));
        ArrayList arrayList2 = rhbVar.i;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = i;
        int i4 = 0;
        while (i4 < size) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            fc7 fc7Var = (fc7) obj3;
            int i5 = xjb.c;
            ykc M = ykc.M(xjb.class);
            M.v = 1;
            M.A = 0;
            M.H = fc7Var;
            M.C = (fc7Var == null || (storyItem = fc7Var.l) == null) ? -1L : storyItem.id;
            M.f = true;
            M.w = i;
            M.N(gdaVar.R1.containsKey(Integer.valueOf(fc7Var.i1())));
            M.v = 1;
            arrayList.add(M);
            i3--;
            if (i3 == 0) {
                i3 = i;
            }
        }
        if (rhbVar.k() || !rhbVar.r) {
            while (true) {
                if (i2 >= (i3 <= 0 ? i : i3)) {
                    break;
                }
                i2++;
                ykc q = ykc.q(i2, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(ykc.F(bm.M(68.0f)));
    }

    private final void g(Object obj, Object obj2) {
        ((bna) this.b).b0((ArrayList) obj);
    }

    private final void h(Object obj, Object obj2) {
        g2b g2bVar = (g2b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        LinearLayout linearLayout = g2bVar.P1;
        if (linearLayout != null) {
            arrayList.add(ykc.k(linearLayout));
        }
        LinearLayout linearLayout2 = g2bVar.Q1;
        if (linearLayout2 != null) {
            arrayList.add(ykc.k(linearLayout2));
        }
    }

    private final void i(Object obj, Object obj2) {
        u2b u2bVar = (u2b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = u2bVar.U1;
        boolean z = u2bVar.l2;
        pf0 pf0Var = u2bVar.X1;
        ArrayList arrayList3 = u2bVar.S1;
        ArrayList arrayList4 = u2bVar.R1;
        pf0 pf0Var2 = u2bVar.W1;
        pf0 pf0Var3 = u2bVar.V1;
        ArrayList arrayList5 = u2bVar.T1;
        if (arrayList5 == null || arrayList4 == null || arrayList3 == null) {
            return;
        }
        arrayList.add(ykc.F(bm.M(315.0f)));
        int i = 0;
        pf0Var3.a = 0;
        pf0Var3.b();
        pf0Var2.a = 0;
        pf0Var2.b();
        pf0Var.a = 0;
        pf0Var.b();
        int i2 = u2bVar.a2.s;
        if (i2 == 0) {
            arrayList.add(ykc.g(bm.W2(wi6.H(',', z ? "GiftPreviewCountModelsCrafting" : "GiftPreviewCountModels", arrayList5.size()))));
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList5.get(i3);
                i3++;
                arrayList.add(r2b.i(i2, new q2b((TL_stars.starGiftAttributeBackdrop) pf0Var3.b(), (TL_stars.starGiftAttributePattern) pf0Var2.b(), (TL_stars.starGiftAttributeModel) obj3)));
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(ykc.g(bm.W2(wi6.H(',', z ? "GiftPreviewCountModelsCrafting2" : "GiftPreviewCountModels", arrayList5.size()))));
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                arrayList.add(r2b.i(i2, new q2b((TL_stars.starGiftAttributeBackdrop) pf0Var3.b(), (TL_stars.starGiftAttributePattern) pf0Var2.b(), (TL_stars.starGiftAttributeModel) obj4)));
            }
            return;
        }
        if (i2 == 1) {
            arrayList.add(ykc.g(bm.W2(wi6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
            int size3 = arrayList4.size();
            while (i < size3) {
                Object obj5 = arrayList4.get(i);
                i++;
                arrayList.add(r2b.i(i2, new q2b((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) pf0Var2.b(), (TL_stars.starGiftAttributeModel) pf0Var.b())));
            }
            return;
        }
        if (i2 == 2) {
            arrayList.add(ykc.g(bm.W2(wi6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj6 = arrayList3.get(i);
                i++;
                arrayList.add(r2b.i(i2, new q2b((TL_stars.starGiftAttributeBackdrop) pf0Var3.b(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) pf0Var.b())));
            }
        }
    }

    private final void j(Object obj, Object obj2) {
        ((fbb) this.b).G0((ArrayList) obj, (jmc) obj2);
    }

    private final void k(Object obj, Object obj2) {
        qab qabVar = (qab) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(ykc.k(qabVar.O1));
        arrayList.add(ykc.v(wi6.M0(2131743691, null)));
        ArrayList r = a9b.v(qabVar.a, false).r();
        if (r == null || r.isEmpty()) {
            arrayList.add(ykc.p(31));
            arrayList.add(ykc.p(31));
            arrayList.add(ykc.p(31));
        } else {
            int i = 0;
            int i2 = 1;
            for (int i3 = 0; i3 < r.size(); i3++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i3);
                if (qabVar.T1 || !tL_starsGiftOption.extended) {
                    int i4 = i2 + 1;
                    int i5 = rab.b;
                    ykc M = ykc.M(rab.class);
                    M.d = i3;
                    M.A = i2;
                    long j = tL_starsGiftOption.stars;
                    M.C = j;
                    M.m = wi6.H(' ', "StarsCount", (int) j);
                    M.n = tL_starsGiftOption.loadingStorePrice ? null : mj0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    M.H = tL_starsGiftOption;
                    arrayList.add(M);
                    i2 = i4;
                } else {
                    i++;
                }
            }
            boolean z = qabVar.T1;
            if (!z && i > 0) {
                String M0 = wi6.M0(z ? 2131747438 : 2131747429, null);
                boolean z2 = !qabVar.T1;
                int i6 = nab.b;
                ykc M2 = ykc.M(nab.class);
                M2.d = -1;
                M2.m = M0;
                M2.f = z2;
                M2.r = true;
                arrayList.add(M2);
            }
        }
        arrayList.add(ykc.k(qabVar.P1));
    }

    private final void l(Object obj, Object obj2) {
        uab uabVar = (uab) this.b;
        ArrayList arrayList = (ArrayList) obj;
        long j = uabVar.O1;
        is0 is0Var = uabVar.P1;
        arrayList.add(ykc.m(is0Var));
        boolean z = uabVar.U1;
        if (z) {
            arrayList.add(ykc.v(wi6.M0(2131743691, null)));
        }
        ArrayList w = a9b.v(uabVar.a, false).w();
        if (z) {
            if (w == null || w.isEmpty()) {
                arrayList.add(ykc.p(31));
                arrayList.add(ykc.p(31));
                arrayList.add(ykc.p(31));
            } else {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !uabVar.W1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(rab.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(ykc.k(is0Var));
                    arrayList.add(ykc.v(wi6.M0(2131743691, null)));
                    int i5 = 0;
                    for (int i6 = 0; i6 < w.size(); i6++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i6);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(rab.i(i6, i3, tL_starsTopupOption2));
                            i5++;
                            i3++;
                        }
                    }
                    if (i5 == 0) {
                        int i7 = 0;
                        while (i7 < w.size()) {
                            arrayList.add(rab.i(i7, i3, (TL_stars.TL_starsTopupOption) w.get(i7)));
                            i7++;
                            i3++;
                        }
                        boolean z3 = uabVar.W1;
                        if (!z3 && i2 > 0) {
                            String M0 = wi6.M0(z3 ? 2131747438 : 2131747429, null);
                            boolean z4 = !uabVar.W1;
                            int i8 = nab.b;
                            ykc M = ykc.M(nab.class);
                            M.d = -1;
                            M.m = M0;
                            M.f = z4;
                            M.r = true;
                            arrayList.add(M);
                        }
                    } else {
                        uabVar.W1 = true;
                    }
                } else if (i > 0) {
                    boolean z5 = uabVar.W1;
                    if (!z5 && i2 > 0) {
                        String M02 = wi6.M0(z5 ? 2131747438 : 2131747429, null);
                        boolean z6 = !uabVar.W1;
                        int i9 = nab.b;
                        ykc M2 = ykc.M(nab.class);
                        M2.d = -1;
                        M2.m = M02;
                        M2.f = z6;
                        M2.r = true;
                        arrayList.add(M2);
                    }
                } else {
                    int i10 = 0;
                    while (i10 < w.size()) {
                        arrayList.add(rab.i(i10, i3, (TL_stars.TL_starsTopupOption) w.get(i10)));
                        i10++;
                        i3++;
                    }
                }
            }
        }
        arrayList.add(ykc.k(uabVar.Q1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02b2  */
    @Override // vpc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        float f;
        int i;
        ArrayList arrayList;
        int i2;
        ArrayList arrayList2;
        boolean z;
        int i3;
        wr9 wr9Var;
        int i4 = -1;
        int i5 = 1;
        switch (this.a) {
            case 0:
                ArrayList arrayList3 = (ArrayList) obj;
                bdb bdbVar = ((zs8) this.b).P1;
                if (bdbVar != null) {
                    arrayList3.add(ykc.F(bm.M(12.0f)));
                    arrayList3.add(ykc.h(0, 0, bdbVar));
                    break;
                }
                break;
            case 1:
                ((y0) this.b).a((TL_stats.TL_statsPollStats) obj);
                break;
            case 2:
                vt8 vt8Var = (vt8) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                String M0 = wi6.M0(2131754261, null);
                ykc ykcVar = new ykc(2);
                ykcVar.m = M0;
                ykcVar.k = R.raw.bubble;
                arrayList4.add(ykcVar);
                ykc i6 = ykc.i(1, wi6.M0(2131754262, null));
                i6.N(vt8Var.n);
                arrayList4.add(i6);
                arrayList4.add(ykc.D(2, null));
                if (vt8Var.n) {
                    arrayList4.add(ykc.v(wi6.M0(2131746469, null)));
                    int[] a = tya.a(new int[]{0, 10, 50, 100, xw7.d3, xw7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) vt8Var.getMessagesController().n4.W1.f());
                    ze8 ze8Var = new ze8((byte) 9);
                    sya syaVar = new sya();
                    syaVar.c = a;
                    syaVar.d = (byte) 20;
                    syaVar.e = ze8Var;
                    vt8Var.b.d((int) Utilities.k(vt8Var.r, 10000L, 0L), syaVar, new qc7(vt8Var, (byte) 18));
                    arrayList4.add(ykc.j(3, vt8Var.b));
                    arrayList4.add(ykc.D(4, vt8Var.r > 0 ? vt8Var.a0() : null));
                    TLRPC.Chat M02 = vt8Var.getMessagesController().M0(Long.valueOf(vt8Var.a));
                    if (M02 != null && !TextUtils.isEmpty(bf2.K(M02, false))) {
                        vt8Var.c.setLink(vt8Var.getMessagesController().P2 + "/" + bf2.K(M02, false) + "?direct");
                        arrayList4.add(ykc.v(wi6.M0(2131752350, null)));
                        arrayList4.add(ykc.j(5, vt8Var.c));
                        break;
                    }
                }
                break;
            case 3:
                zt8 zt8Var = (zt8) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                ArrayList arrayList6 = zt8Var.e;
                ArrayList arrayList7 = zt8Var.n;
                if (zt8Var.d == null) {
                    arrayList5.add(ykc.q(-1, 7));
                    arrayList5.add(ykc.q(-2, 7));
                    arrayList5.add(ykc.q(-3, 7));
                    zt8Var.R = false;
                    break;
                } else {
                    boolean isEmpty = TextUtils.isEmpty(zt8Var.x);
                    if (isEmpty) {
                        if (!arrayList6.isEmpty()) {
                            arrayList5.add(ykc.s(wi6.M0(2131745312, null)));
                        }
                        int size = arrayList6.size();
                        int i7 = 0;
                        while (i7 < size) {
                            Object obj3 = arrayList6.get(i7);
                            i7++;
                            ykc ykcVar2 = new ykc(33);
                            ykcVar2.H = (fc7) obj3;
                            arrayList5.add(ykcVar2);
                        }
                    } else {
                        if (!arrayList7.isEmpty()) {
                            arrayList5.add(ykc.s(wi6.M0(2131745313, null)));
                        }
                        int size2 = arrayList7.size();
                        int i8 = 0;
                        while (i8 < size2) {
                            Object obj4 = arrayList7.get(i8);
                            i8++;
                            ykc ykcVar3 = new ykc(33);
                            ykcVar3.H = (fc7) obj4;
                            arrayList5.add(ykcVar3);
                        }
                    }
                    if (zt8Var.w || ((zt8Var.N && !zt8Var.O) || (!isEmpty && !arrayList7.isEmpty() && !zt8Var.s))) {
                        arrayList5.add(ykc.q(zt8Var.M * 3, 7));
                        arrayList5.add(ykc.q((zt8Var.M * 3) + 1, 7));
                        arrayList5.add(ykc.q((zt8Var.M * 3) + 2, 7));
                    }
                    zt8Var.R = arrayList5.isEmpty();
                    break;
                }
            case 4:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                if (passkeys != null) {
                    privacySettingsActivity.e = passkeys.passkeys;
                    privacySettingsActivity.G0(true);
                    break;
                }
                break;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                RectF rectF = ProfileActivity.g7;
                t55 t55Var = profileActivity.X6;
                t55Var.b((Bitmap) obj2);
                dm0.d(t55Var, profileActivity.fragmentView);
                profileActivity.Y6.d();
                break;
            case 6:
                x49 x49Var = (x49) this.b;
                ArrayList arrayList8 = (ArrayList) obj;
                k0c k0cVar = x49Var.c;
                mra mraVar = x49Var.a;
                r8b r8bVar = x49Var.e;
                if (r8bVar != null) {
                    if ((!r8bVar.e || r8bVar.g != 783) && r8bVar.l.size() <= 0) {
                        r8b r8bVar2 = x49Var.e;
                        if (r8bVar2.j && !r8bVar2.i) {
                        }
                    }
                    r8b r8bVar3 = x49Var.e;
                    int max = Math.max(1, (r8bVar3 == null || (i = r8bVar3.n) == 0) ? 3 : Math.min(3, i));
                    r8b r8bVar4 = x49Var.e;
                    if (r8bVar4 != null) {
                        ArrayList arrayList9 = r8bVar4.l;
                        int size3 = arrayList9.size();
                        int i9 = 3;
                        int i10 = 0;
                        while (i10 < size3) {
                            Object obj5 = arrayList9.get(i10);
                            i10++;
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj5;
                            ykc j = t35.j(savedStarGift, false, x49Var.d);
                            j.h = x49Var.h && (x49Var.e != mraVar.d || savedStarGift.pinned_to_top);
                            arrayList8.add(j);
                            i9--;
                            if (i9 == 0) {
                                i9 = 3;
                            }
                        }
                        f = 12.0f;
                        r8b r8bVar5 = x49Var.e;
                        if (r8bVar5.i || !r8bVar5.j) {
                            int i11 = 0;
                            while (true) {
                                if (i11 < (i9 <= 0 ? 3 : i9)) {
                                    i11++;
                                    ykc q = ykc.q(i11, 34);
                                    q.v = 1;
                                    arrayList8.add(q);
                                }
                            }
                        }
                    } else {
                        f = 12.0f;
                    }
                    if (mraVar.d == x49Var.e) {
                        arrayList8.add(ykc.F(bm.M(20.0f)));
                        if (mraVar.c == znc.h(x49Var.b).e()) {
                            int i12 = p0c.t6;
                            int u0 = p0c.u0(i12, k0cVar);
                            String M03 = wi6.M0(2131746263, null);
                            int M = bm.M(24.0f);
                            int i13 = y49.b;
                            ykc M2 = ykc.M(y49.class);
                            M2.m = M03;
                            M2.A = 17;
                            M2.C = u0;
                            M2.B = 14.0f;
                            M2.i = M;
                            M2.k = 0;
                            M2.r = false;
                            M2.H = k0cVar;
                            M2.I = Integer.valueOf(i12);
                            arrayList8.add(M2);
                        }
                        arrayList8.add(ykc.F(bm.M(82.0f)));
                    } else if (!arrayList8.isEmpty()) {
                        arrayList8.add(ykc.F(bm.M(82.0f)));
                    }
                    if (!arrayList8.isEmpty()) {
                        arrayList8.add(0, ykc.F(bm.M(x49Var.J ? 42.0f : f)));
                    }
                    if (x49Var.f.getSpanCount() != max) {
                        bm.g3(new j49(x49Var, max, (byte) 1));
                    }
                    mraVar.s();
                    mraVar.post(new d49(mraVar, (byte) 3));
                    break;
                }
                break;
            case 7:
                u69 u69Var = (u69) this.b;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                if (!u69Var.T && !u69Var.S) {
                    u69Var.H = bitmap;
                    u69Var.n.invalidate();
                    u69Var.d();
                    u69Var.F.b(bitmap2);
                    u69Var.h.post(new q69(u69Var, (byte) 1));
                    break;
                } else {
                    bitmap.recycle();
                    bitmap2.recycle();
                    break;
                }
                break;
            case 8:
                r99 r99Var = (r99) this.b;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                ArrayList arrayList10 = r99Var.e;
                r99Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    r99Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        r99Var.b.serializeToStream(serializedData);
                        pk7.u1(r99Var.a).a4.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        zf4.g(e, true);
                    }
                }
                r99Var.d = shareThemeBackdrops != null;
                ArrayList arrayList11 = new ArrayList(arrayList10);
                arrayList10.clear();
                int size4 = arrayList11.size();
                int i14 = 0;
                while (i14 < size4) {
                    Object obj6 = arrayList11.get(i14);
                    i14++;
                    ((Runnable) obj6).run();
                }
                break;
            case 9:
                lm9 lm9Var = (lm9) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                pmc pmcVar = lm9Var.f;
                mm9 mm9Var = lm9Var.w;
                ArrayList arrayList13 = mm9Var.n1;
                qp0 qp0Var = lm9Var.h;
                if (qp0Var.getMeasuredHeight() <= 0) {
                    qp0Var.measure(View.MeasureSpec.makeMeasureSpec(bm.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(120.0f), TLObject.FLAG_31));
                }
                ykc F = ykc.F(qp0Var.getMeasuredHeight());
                F.d = -1;
                F.t = true;
                arrayList12.add(F);
                int measuredHeight = (int) ((qp0Var.getMeasuredHeight() / bm.p) + 0.0f);
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = lm9Var.b;
                if (tL_channels_sponsoredMessageReportResultChooseOption != null || lm9Var.c != null || lm9Var.d != null) {
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null || lm9Var.c != null) {
                        Context context = lm9Var.getContext();
                        int i15 = p0c.F6;
                        int i16 = mm9.r1;
                        jm5 jm5Var = new jm5(context, i15, 21, 0, 0, false, false, mm9Var.H0);
                        TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption2 = lm9Var.b;
                        if (tL_channels_sponsoredMessageReportResultChooseOption2 != null) {
                            jm5Var.setText(tL_channels_sponsoredMessageReportResultChooseOption2.title);
                        } else {
                            TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = lm9Var.c;
                            if (tL_reportResultChooseOption != null) {
                                jm5Var.setText(tL_reportResultChooseOption.title);
                            }
                        }
                        r1c.h(p0c.b5, mm9Var.H0, jm5Var);
                        ykc k = ykc.k(jm5Var);
                        k.d = -2;
                        arrayList12.add(k);
                        measuredHeight += 40;
                    }
                    if (lm9Var.b != null) {
                        for (int i17 = 0; i17 < lm9Var.b.options.size(); i17++) {
                            ykc ykcVar4 = new ykc(30);
                            ykcVar4.m = lm9Var.b.options.get(i17).text;
                            ykcVar4.k = R.drawable.msg_arrowright;
                            ykcVar4.d = i17;
                            arrayList12.add(ykcVar4);
                            measuredHeight += 50;
                        }
                    } else if (lm9Var.c != null) {
                        for (int i18 = 0; i18 < lm9Var.c.options.size(); i18++) {
                            ykc ykcVar5 = new ykc(30);
                            ykcVar5.m = lm9Var.c.options.get(i18).text;
                            ykcVar5.k = R.drawable.msg_arrowright;
                            ykcVar5.d = i18;
                            arrayList12.add(ykcVar5);
                            measuredHeight += 50;
                        }
                    } else if (lm9Var.d != null) {
                        if (lm9Var.n == null) {
                            Context context2 = lm9Var.getContext();
                            int i19 = mm9.r1;
                            km9 km9Var = new km9(lm9Var, context2, mm9Var.H0);
                            lm9Var.n = km9Var;
                            km9Var.setShowLimitWhenNear(100);
                        }
                        lm9Var.n.d.setHint(wi6.M0(lm9Var.d.optional ? 2131745826 : 2131745832, null));
                        ykc k2 = ykc.k(lm9Var.n);
                        k2.d = -3;
                        arrayList12.add(k2);
                        long j2 = mm9Var.p1;
                        if (arrayList13 != null && !arrayList13.isEmpty()) {
                            arrayList12.add(ykc.E(wi6.M0(arrayList13.size() > 1 ? 2131745828 : 2131745831, null)));
                        } else if (qi3.D(j2)) {
                            arrayList12.add(ykc.E(wi6.M0(2131745827, null)));
                        } else if (bf2.V(pk7.u1(mm9Var.a).M0(Long.valueOf(-j2)))) {
                            arrayList12.add(ykc.E(wi6.M0(2131745830, null)));
                        } else {
                            arrayList12.add(ykc.E(wi6.M0(2131745829, null)));
                        }
                        if (lm9Var.r == null) {
                            l61 l61Var = new l61(mm9Var.H0, lm9Var.getContext(), true);
                            lm9Var.s = l61Var;
                            l61Var.i(wi6.M0(2131745825, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(lm9Var.getContext());
                            lm9Var.r = frameLayout;
                            r1c.h(p0c.b5, mm9Var.H0, frameLayout);
                            lm9Var.r.addView(lm9Var.s, n6f.d(-1, 48.0f, xw7.D1, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(lm9Var.getContext());
                            r1c.h(p0c.X6, mm9Var.H0, view);
                            lm9Var.r.addView(view, n6f.a(-1.0f, 1.0f / bm.p, 48));
                        }
                        lm9Var.s.setEnabled(lm9Var.d.optional || !TextUtils.isEmpty(lm9Var.n.getText()));
                        lm9Var.s.setOnClickListener(new aw8(lm9Var, (byte) 11));
                        ykc k3 = ykc.k(lm9Var.r);
                        k3.d = -4;
                        arrayList12.add(k3);
                        measuredHeight += xw7.w1;
                    }
                    ((ykc) o40.h(1, arrayList12)).j = true;
                    if (mm9Var.k1 && lm9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(lm9Var.getContext());
                        Drawable mutate = lm9Var.getContext().getResources().getDrawable(R.drawable.greydivider).mutate();
                        r1c.x(frameLayout2, mutate, p0c.V6, mm9Var.H0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        r1c.x(frameLayout2, colorDrawable, p0c.U6, mm9Var.H0, PorterDuff.Mode.SRC_IN);
                        jp2 jp2Var = new jp2(colorDrawable, mutate, 0, 0);
                        jp2Var.x = true;
                        frameLayout2.setBackground(jp2Var);
                        ud6 ud6Var = new ud6(lm9Var.getContext(), null);
                        ud6Var.setTextSize(1, 14.0f);
                        ud6Var.setText(bm.L2(wi6.M0(2131745823, null), mm9Var.H0, null));
                        r1c.X(ud6Var, p0c.u6, mm9Var.H0);
                        ud6Var.setGravity(17);
                        frameLayout2.addView(ud6Var, n6f.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        ykc k4 = ykc.k(frameLayout2);
                        k4.d = -3;
                        arrayList12.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (pmcVar != null) {
                    int i20 = mm9.r1;
                    if (mm9Var.b.getMeasuredHeight() - bm.m < bm.M(measuredHeight)) {
                        pmcVar.f3.j1(false);
                        break;
                    } else {
                        Collections.reverse(arrayList12);
                        pmcVar.f3.j1(true);
                        break;
                    }
                }
                break;
            case 10:
                ((ho9) this.b).f0((ArrayList) obj);
                break;
            case 11:
                go9 go9Var = (go9) this.b;
                ArrayList arrayList14 = (ArrayList) obj;
                HashSet hashSet = go9Var.b2;
                fo9 fo9Var = go9Var.P1;
                if (fo9Var != null) {
                    wn9 wn9Var = fo9Var.d;
                    r8b r8bVar6 = fo9Var.c;
                    if (r8bVar6 != null) {
                        ArrayList arrayList15 = r8bVar6.l;
                        if (wn9Var != null) {
                            int currentTime = ConnectionsManager.getInstance(go9Var.a).getCurrentTime();
                            arrayList14.add(ykc.u(-1, wi6.M0(2131749667, null)));
                            ArrayList arrayList16 = new ArrayList();
                            e95 e95Var = fo9Var.e;
                            if (e95Var != null) {
                                ArrayList arrayList17 = e95Var.a;
                                int size5 = arrayList17.size();
                                int i21 = 0;
                                while (i21 < size5) {
                                    Object obj7 = arrayList17.get(i21);
                                    i21++;
                                    TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj7;
                                    c[] cVarArr = c.U;
                                    if (nftitem != null) {
                                        TL_stars.StarGift starGift = nftitem.gift;
                                        i2 = i5;
                                        if ((starGift instanceof TL_stars.TL_starGiftUnique) && !starGift.crafted && TLObject.hasFlag(starGift.flags, 65536)) {
                                            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) nftitem.gift;
                                            arrayList = arrayList17;
                                            ArrayList arrayList18 = arrayList15;
                                            if (tL_starGiftUnique.gift_id != fo9Var.b || l38.p(tL_starGiftUnique) || fo9Var.e.e(nftitem.address)) {
                                                arrayList17 = arrayList;
                                                arrayList15 = arrayList18;
                                                i5 = i2;
                                            } else {
                                                int size6 = arrayList18.size();
                                                int i22 = 0;
                                                while (true) {
                                                    arrayList2 = arrayList18;
                                                    if (i22 < size6) {
                                                        Object obj8 = arrayList2.get(i22);
                                                        i22++;
                                                        TL_stars.StarGift starGift2 = ((TL_stars.SavedStarGift) obj8).gift;
                                                        if (starGift2 == null || !TextUtils.equals(starGift2.slug, tL_starGiftUnique.slug)) {
                                                            arrayList18 = arrayList2;
                                                        }
                                                    } else {
                                                        arrayList16.add(tL_starGiftUnique);
                                                    }
                                                }
                                                arrayList15 = arrayList2;
                                                i5 = i2;
                                                arrayList17 = arrayList;
                                            }
                                        } else {
                                            arrayList = arrayList17;
                                        }
                                    } else {
                                        arrayList = arrayList17;
                                        i2 = i5;
                                    }
                                    arrayList2 = arrayList15;
                                    arrayList15 = arrayList2;
                                    i5 = i2;
                                    arrayList17 = arrayList;
                                }
                            }
                            int i23 = i5;
                            ArrayList arrayList19 = arrayList15;
                            int size7 = arrayList16.size();
                            int i24 = i23;
                            int i25 = 0;
                            int i26 = 0;
                            while (i26 < size7) {
                                Object obj9 = arrayList16.get(i26);
                                i26++;
                                TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) obj9;
                                if (!hashSet.contains(Long.valueOf(tL_starGiftUnique2.id))) {
                                    arrayList14.add(t35.i(0, tL_starGiftUnique2, false, true, false, false, true));
                                    i25++;
                                    i24 = 0;
                                }
                            }
                            int size8 = arrayList19.size();
                            int i27 = 0;
                            while (i27 < size8) {
                                Object obj10 = arrayList19.get(i27);
                                i27++;
                                TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj10;
                                if (!hashSet.contains(Long.valueOf(savedStarGift2.gift.id)) && !l38.p(savedStarGift2.gift)) {
                                    boolean z2 = savedStarGift2.can_craft_at <= currentTime ? i23 : 0;
                                    ykc i28 = t35.i(0, savedStarGift2.gift, false, true, false, false, true);
                                    i28.g = z2;
                                    arrayList14.add(i28);
                                    i25++;
                                    i24 = 0;
                                }
                            }
                            if (r8bVar6.i || !r8bVar6.j) {
                                int i29 = i25 % 3;
                                int i30 = 6 - i29;
                                int i31 = 0;
                                while (i31 < i30) {
                                    ykc q2 = ykc.q((i31 - i29) + 1, 35);
                                    q2.v = i23;
                                    arrayList14.add(q2);
                                    i31++;
                                    i23 = 1;
                                }
                            } else if (i24 != 0) {
                                arrayList14.add(ykc.g(wi6.M0(2131749666, null)));
                            }
                            if (wn9Var.f > 0 || go9Var.e2) {
                                go9Var.e2 = true;
                                String M04 = wi6.M0(2131749669, null);
                                ykc ykcVar6 = new ykc(42);
                                ykcVar6.d = -2;
                                ykcVar6.p = M04;
                                arrayList14.add(ykcVar6);
                                HorizontalScrollView horizontalScrollView = go9Var.Q1;
                                if (horizontalScrollView != null) {
                                    arrayList14.add(ykc.j(-3, horizontalScrollView));
                                }
                                ArrayList arrayList20 = wn9Var.e;
                                int size9 = arrayList20.size();
                                int i32 = 0;
                                while (i32 < size9) {
                                    Object obj11 = arrayList20.get(i32);
                                    i32++;
                                    TL_stars.TL_starGiftUnique tL_starGiftUnique3 = (TL_stars.TL_starGiftUnique) obj11;
                                    if (!tL_starGiftUnique3.my_sale) {
                                        arrayList14.add(t35.i(0, tL_starGiftUnique3, false, true, false, true, true));
                                    }
                                }
                                if (wn9Var.z || !wn9Var.A) {
                                    ykc q3 = ykc.q(10, 35);
                                    q3.v = 1;
                                    arrayList14.add(q3);
                                    ykc q4 = ykc.q(11, 35);
                                    q4.v = 1;
                                    arrayList14.add(q4);
                                    ykc q5 = ykc.q(12, 35);
                                    q5.v = 1;
                                    arrayList14.add(q5);
                                    ykc q6 = ykc.q(13, 35);
                                    q6.v = 1;
                                    arrayList14.add(q6);
                                    ykc q7 = ykc.q(14, 35);
                                    q7.v = 1;
                                    arrayList14.add(q7);
                                    ykc q8 = ykc.q(15, 35);
                                    q8.v = 1;
                                    arrayList14.add(q8);
                                    break;
                                }
                            }
                        }
                    }
                }
                break;
            case 12:
                ((ArrayList) obj).add(ykc.k(((uk5) this.b).P1));
                break;
            case 13:
                pp9 pp9Var = (pp9) this.b;
                ArrayList arrayList21 = (ArrayList) obj;
                arrayList21.add(ykc.j(1, pp9Var.R1));
                arrayList21.add(ykc.j(3, pp9Var.U1));
                if (pp9Var.Z1 != null) {
                    arrayList21.add(ykc.j(2, pp9Var.S1));
                    break;
                }
                break;
            case 14:
                ht9.S3((ht9[]) this.b, (ArrayList) obj, (jmc) obj2);
                break;
            case 15:
                ht9 ht9Var = (ht9) this.b;
                ((Integer) obj).getClass();
                ArrayList arrayList22 = (ArrayList) obj2;
                ArrayList arrayList23 = ht9Var.t3;
                ArrayList arrayList24 = new ArrayList(arrayList22.size());
                int size10 = arrayList22.size();
                int i33 = 0;
                while (i33 < size10) {
                    Object obj12 = arrayList22.get(i33);
                    i33++;
                    Object obj13 = ((ykc) obj12).H;
                    if (obj13 instanceof vl0) {
                        arrayList24.add((vl0) obj13);
                    }
                }
                if (arrayList24.size() >= 2) {
                    ArrayList arrayList25 = new ArrayList();
                    int size11 = arrayList24.size();
                    int i34 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    int i35 = 0;
                    int i36 = 0;
                    while (i36 < size11) {
                        Object obj14 = arrayList24.get(i36);
                        i36++;
                        vl0 vl0Var = (vl0) obj14;
                        int indexOf = arrayList23.indexOf(vl0Var);
                        if (indexOf < 0) {
                            break;
                        } else {
                            int i37 = indexOf + 1;
                            if (ht9.B3(vl0Var) && !((TL_iv.pageBlockDetails) vl0Var.b).open) {
                                int U3 = ht9Var.U3(indexOf);
                                i37 = U3 >= arrayList23.size() ? arrayList23.size() : U3 + 1;
                            }
                            arrayList25.add(new ArrayList(arrayList23.subList(indexOf, i37)));
                            i34 = Math.min(i34, indexOf);
                            i4 = Math.max(i4, i37);
                            i35 += i37 - indexOf;
                        }
                    }
                    if (i35 == i4 - i34) {
                        ArrayList arrayList26 = new ArrayList(i35);
                        int size12 = arrayList25.size();
                        int i38 = 0;
                        while (i38 < size12) {
                            Object obj15 = arrayList25.get(i38);
                            i38++;
                            arrayList26.addAll((ArrayList) obj15);
                        }
                        for (int i39 = 0; i39 < arrayList26.size(); i39++) {
                            if (arrayList23.get(i34 + i39) != arrayList26.get(i39)) {
                                wr9 wr9Var2 = ht9Var.R3;
                                if (wr9Var2 != null) {
                                    wr9Var2.d();
                                }
                                for (int i40 = 0; i40 < arrayList26.size(); i40++) {
                                    arrayList23.set(i34 + i40, (vl0) arrayList26.get(i40));
                                }
                                vl0 vl0Var2 = ht9Var.a4;
                                ArrayList arrayList27 = ht9.A4;
                                if (vl0Var2 != null) {
                                    ArrayList arrayList28 = vl0Var2.k;
                                    int indexOf2 = arrayList23.indexOf(vl0Var2);
                                    if (indexOf2 >= 0) {
                                        ArrayList arrayList29 = indexOf2 > 0 ? ((vl0) arrayList23.get(indexOf2 - 1)).k : arrayList27;
                                        int i41 = indexOf2 + 1;
                                        if (i41 < arrayList23.size()) {
                                            arrayList27 = ((vl0) arrayList23.get(i41)).k;
                                        }
                                        if (arrayList29.size() < arrayList27.size()) {
                                            arrayList29 = arrayList27;
                                        }
                                        if (!arrayList28.equals(arrayList29)) {
                                            arrayList28.clear();
                                            arrayList28.addAll(arrayList29);
                                            z = true;
                                            boolean B2 = ht9Var.B2();
                                            i3 = 0;
                                            while (i3 < arrayList23.size()) {
                                                vl0 vl0Var3 = (vl0) arrayList23.get(i3);
                                                if (!vl0Var3.i && !ht9.B3(vl0Var3)) {
                                                    vl0 vl0Var4 = i3 > 0 ? (vl0) arrayList23.get(i3 - 1) : null;
                                                    int max2 = vl0Var4 != null ? Math.max(0, vl0Var4.c) : 0;
                                                    if (ht9.I3(vl0Var3.b)) {
                                                        vl0Var3.c = max2;
                                                        if (max2 > 0) {
                                                            vl0Var3.d = vl0Var4.d > 0 ? 1 : 0;
                                                            vl0Var3.e = false;
                                                            vl0Var3.f = false;
                                                        }
                                                    } else {
                                                        int i42 = vl0Var3.c;
                                                        max2++;
                                                        if (i42 > max2) {
                                                            vl0Var3.c = max2;
                                                        } else {
                                                            max2 = i42;
                                                        }
                                                    }
                                                    if (max2 <= 0) {
                                                        vl0Var3.c = 0;
                                                        vl0Var3.d = 0;
                                                        vl0Var3.e = false;
                                                        vl0Var3.f = false;
                                                    }
                                                }
                                                i3++;
                                            }
                                            ht9Var.B4();
                                            ht9Var.d2();
                                            if (!z || B2) {
                                                ht9Var.g3.O(true);
                                                ht9Var.H4();
                                            } else {
                                                ht9Var.H4();
                                            }
                                            wr9Var = ht9Var.R3;
                                            if (wr9Var == null) {
                                                wr9Var.h();
                                                break;
                                            }
                                        }
                                    }
                                }
                                z = false;
                                boolean B22 = ht9Var.B2();
                                i3 = 0;
                                while (i3 < arrayList23.size()) {
                                }
                                ht9Var.B4();
                                ht9Var.d2();
                                if (z) {
                                }
                                ht9Var.g3.O(true);
                                ht9Var.H4();
                                wr9Var = ht9Var.R3;
                                if (wr9Var == null) {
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
                ((ArrayList) obj).add(ykc.k(((uk5) this.b).P1));
                break;
            case 18:
                c(obj, obj2);
                break;
            case 19:
                d(obj, obj2);
                break;
            case 20:
                e(obj, obj2);
                break;
            case 21:
                f(obj, obj2);
                break;
            case 22:
                pia piaVar = (pia) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    piaVar.getMessagesController().b4(updates, false);
                    break;
                }
                break;
            case 23:
                g(obj, obj2);
                break;
            case 24:
                h(obj, obj2);
                break;
            case 25:
                i(obj, obj2);
                break;
            case 26:
                j(obj, obj2);
                break;
            case 27:
                k(obj, obj2);
                break;
            case 28:
                l(obj, obj2);
                break;
            default:
                vab vabVar = (vab) this.b;
                ArrayList arrayList30 = (ArrayList) obj;
                arrayList30.add(ykc.v(wi6.M0(2131743691, null)));
                ArrayList w = a9b.v(vabVar.a, false).w();
                if (w == null || w.isEmpty()) {
                    arrayList30.add(ykc.p(31));
                    arrayList30.add(ykc.p(31));
                    arrayList30.add(ykc.p(31));
                    arrayList30.add(ykc.p(31));
                    arrayList30.add(ykc.p(31));
                } else {
                    int i43 = 0;
                    int i44 = 1;
                    for (int i45 = 0; i45 < w.size(); i45++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i45);
                        if (!tL_starsTopupOption.extended || vabVar.Q1) {
                            arrayList30.add(rab.i(i45, i44, tL_starsTopupOption));
                            i44++;
                        } else {
                            i43++;
                        }
                    }
                    boolean z3 = vabVar.Q1;
                    if (!z3 && i43 > 0) {
                        String M05 = wi6.M0(z3 ? 2131747438 : 2131747429, null);
                        boolean z4 = !vabVar.Q1;
                        int i46 = nab.b;
                        ykc M3 = ykc.M(nab.class);
                        M3.d = -1;
                        M3.m = M05;
                        M3.f = z4;
                        M3.r = true;
                        arrayList30.add(M3);
                    }
                }
                arrayList30.add(ykc.k(vabVar.O1));
                break;
        }
    }
}
