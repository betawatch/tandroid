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
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xq8 implements w7f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xq8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        q2a q2aVar = (q2a) this.b;
        q2aVar.c = (Bitmap) obj;
        Paint paint = new Paint(1);
        q2aVar.e = paint;
        Bitmap bitmap = q2aVar.c;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        q2aVar.d = bitmapShader;
        paint.setShader(bitmapShader);
        q2aVar.f = new Matrix();
        y65 y65Var = q2aVar.h;
        y65Var.b((Bitmap) obj2);
        vm0.d(y65Var, q2aVar.s);
        ViewGroup viewGroup = q2aVar.H;
        if (viewGroup != null) {
            viewGroup.invalidate();
        }
    }

    private final void c(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        daa daaVar = (daa) this.b;
        ArrayList arrayList = (ArrayList) obj;
        caa caaVar = daaVar.a2;
        caa caaVar2 = daaVar.Z1;
        qzc qzcVar = daaVar.S1;
        caa caaVar3 = daaVar.Y1;
        if (caaVar3 != null) {
            ArrayList arrayList2 = caaVar3.d;
            if (caaVar2 != null) {
                ArrayList arrayList3 = caaVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(b6f.h(daaVar.a).e()));
                arrayList.add(d3f.G(3, nm.M(64.0f)));
                int i = 29;
                if (caaVar != null && !TextUtils.isEmpty(caaVar.c.q)) {
                    ArrayList arrayList4 = caaVar.d;
                    int size = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList4.get(i2);
                        i2++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(fj3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(fj3.d(tLObject)));
                            d3f x = d3f.x(tLObject);
                            x.N(fj3.d(tLObject) == fj3.d(daaVar.U1));
                            arrayList.add(x);
                        }
                    }
                    if (caaVar.f) {
                        arrayList.add(d3f.p(29));
                        arrayList.add(d3f.p(29));
                        arrayList.add(d3f.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(d3f.k(daaVar.X1));
                        return;
                    }
                    return;
                }
                if (qzcVar != null) {
                    int size2 = arrayList2.size();
                    int i3 = 0;
                    while (true) {
                        if (i3 >= size2) {
                            break;
                        }
                        Object obj4 = arrayList2.get(i3);
                        i3++;
                        if (fj3.d((TLObject) obj4) == fj3.d(qzcVar)) {
                            if (!hashSet.contains(Long.valueOf(fj3.d(qzcVar)))) {
                                arrayList.add(d3f.s(ki6.M0(pe2.V(daaVar.R1) ? 2131752453 : 2131749141, null)));
                                hashSet.add(Long.valueOf(fj3.d(qzcVar)));
                                d3f x2 = d3f.x(qzcVar);
                                x2.N(fj3.d(qzcVar) == fj3.d(daaVar.U1));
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
                    if (!hashSet.contains(Long.valueOf(fj3.d(tLObject2)))) {
                        if (z) {
                            arrayList.add(d3f.s(ki6.M0(pe2.V(daaVar.R1) ? 2131752453 : 2131749141, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(fj3.d(tLObject2)));
                        d3f x3 = d3f.x(tLObject2);
                        x3.N(fj3.d(tLObject2) == fj3.d(daaVar.U1));
                        arrayList.add(x3);
                    }
                    i = i5;
                }
                int i6 = i;
                if (caaVar3.f) {
                    arrayList.add(d3f.p(i6));
                    arrayList.add(d3f.p(i6));
                    arrayList.add(d3f.p(i6));
                }
                if (qzcVar == null || hashSet.contains(Long.valueOf(fj3.d(qzcVar)))) {
                    z2 = true;
                } else {
                    arrayList.add(d3f.s(ki6.M0(pe2.V(daaVar.R1) ? 2131752213 : 2131749070, null)));
                    hashSet.add(Long.valueOf(fj3.d(qzcVar)));
                    d3f x4 = d3f.x(qzcVar);
                    x4.N(fj3.d(qzcVar) == fj3.d(daaVar.U1));
                    arrayList.add(x4);
                    z2 = false;
                }
                int size4 = arrayList3.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj6 = arrayList3.get(i7);
                    i7++;
                    TLObject tLObject3 = (TLObject) obj6;
                    if (!hashSet.contains(Long.valueOf(fj3.d(tLObject3)))) {
                        if (z2) {
                            arrayList.add(d3f.s(ki6.M0(pe2.V(daaVar.R1) ? 2131752213 : 2131749070, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(fj3.d(tLObject3)));
                        d3f x5 = d3f.x(tLObject3);
                        x5.N(fj3.d(tLObject3) == fj3.d(daaVar.U1));
                        arrayList.add(x5);
                    }
                }
                if (arrayList3.isEmpty() || !caaVar2.f) {
                    return;
                }
                arrayList.add(d3f.p(i6));
                arrayList.add(d3f.p(i6));
                arrayList.add(d3f.p(i6));
            }
        }
    }

    private final void d(Object obj, Object obj2) {
        caa caaVar = (caa) this.b;
        ArrayList arrayList = caaVar.e;
        l6d l6dVar = (l6d) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = caaVar.a;
        ArrayList arrayList2 = caaVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (caaVar.r) {
                arrayList2.clear();
                caaVar.r = false;
            }
            caaVar.h = true;
            caaVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        gj7.w1(i).q4(l6dVar.users, false);
        gj7.w1(i).j4(l6dVar.chats, false);
        if (caaVar.r) {
            arrayList2.clear();
            caaVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = l6dVar.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject f2 = gj7.w1(i).f2(fj3.n(channelParticipant.peer));
            if (f2 != null) {
                arrayList2.add(f2);
            }
        }
        if (l6dVar.participants.size() < 30) {
            caaVar.h = true;
        }
        caaVar.f = false;
        int size3 = arrayList.size();
        while (i2 < size3) {
            Object obj4 = arrayList.get(i2);
            i2++;
            ((Runnable) obj4).run();
        }
    }

    private final void e(Object obj, Object obj2) {
        iaa iaaVar = (iaa) this.b;
        ArrayList arrayList = (ArrayList) obj;
        f5b f5bVar = iaaVar.S1;
        if (f5bVar == null) {
            return;
        }
        ArrayList arrayList2 = f5bVar.l;
        arrayList.add(d3f.F(nm.M(16.0f)));
        if (f5bVar.i && arrayList2.isEmpty()) {
            d3f q = d3f.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            d3f q2 = d3f.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            d3f q3 = d3f.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            d3f q4 = d3f.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            d3f q5 = d3f.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            d3f q6 = d3f.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            d3f q7 = d3f.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            d3f q8 = d3f.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            d3f q9 = d3f.q(9, 34);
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
                dmc dmcVar = (dmc) obj3;
                if (!dmcVar.collection_id.contains(Integer.valueOf(iaaVar.R1))) {
                    d3f j = o45.j(dmcVar, true, false);
                    HashSet hashSet = iaaVar.T1;
                    int i4 = dmcVar.msg_id;
                    j.N(hashSet.contains(Long.valueOf(i4 == 0 ? dmcVar.saved_id : i4)));
                    j.v = 1;
                    arrayList.add(j);
                    i2--;
                    if (i2 == 0) {
                        i2 = 3;
                    }
                }
            }
            if (f5bVar.i || !f5bVar.j) {
                while (true) {
                    if (i >= (i2 <= 0 ? 3 : i2)) {
                        break;
                    }
                    i++;
                    d3f q10 = d3f.q(i, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(d3f.F(nm.M(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        TL_stories.StoryItem storyItem;
        laa laaVar = (laa) this.b;
        ArrayList arrayList = (ArrayList) obj;
        int i = laaVar.V1;
        wdb wdbVar = laaVar.T1;
        if (wdbVar == null) {
            return;
        }
        arrayList.add(d3f.F(nm.M(16.0f)));
        ArrayList arrayList2 = wdbVar.i;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = i;
        int i4 = 0;
        while (i4 < size) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            xa7 xa7Var = (xa7) obj3;
            int i5 = agb.c;
            d3f M = d3f.M(agb.class);
            M.v = 1;
            M.A = 0;
            M.H = xa7Var;
            M.C = (xa7Var == null || (storyItem = xa7Var.l) == null) ? -1L : storyItem.id;
            M.f = true;
            M.w = i;
            M.N(laaVar.U1.containsKey(Integer.valueOf(xa7Var.j1())));
            M.v = 1;
            arrayList.add(M);
            i3--;
            if (i3 == 0) {
                i3 = i;
            }
        }
        if (wdbVar.k() || !wdbVar.r) {
            while (true) {
                if (i2 >= (i3 <= 0 ? i : i3)) {
                    break;
                }
                i2++;
                d3f q = d3f.q(i2, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(d3f.F(nm.M(68.0f)));
    }

    private final void g(Object obj, Object obj2) {
        ((zja) this.b).j0((ArrayList) obj);
    }

    private final void h(Object obj, Object obj2) {
        sya syaVar = (sya) this.b;
        ArrayList arrayList = (ArrayList) obj;
        LinearLayout linearLayout = syaVar.S1;
        if (linearLayout != null) {
            arrayList.add(d3f.k(linearLayout));
        }
        LinearLayout linearLayout2 = syaVar.T1;
        if (linearLayout2 != null) {
            arrayList.add(d3f.k(linearLayout2));
        }
    }

    private final void i(Object obj, Object obj2) {
        gza gzaVar = (gza) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = gzaVar.X1;
        boolean z = gzaVar.o2;
        fg0 fg0Var = gzaVar.a2;
        ArrayList arrayList3 = gzaVar.V1;
        ArrayList arrayList4 = gzaVar.U1;
        fg0 fg0Var2 = gzaVar.Z1;
        fg0 fg0Var3 = gzaVar.Y1;
        ArrayList arrayList5 = gzaVar.W1;
        if (arrayList5 == null || arrayList4 == null || arrayList3 == null) {
            return;
        }
        arrayList.add(d3f.F(nm.M(315.0f)));
        int i = 0;
        fg0Var3.a = 0;
        fg0Var3.e();
        fg0Var2.a = 0;
        fg0Var2.e();
        fg0Var.a = 0;
        fg0Var.e();
        int i2 = gzaVar.d2.s;
        if (i2 == 0) {
            arrayList.add(d3f.g(nm.X2(ki6.H(',', z ? "GiftPreviewCountModelsCrafting" : "GiftPreviewCountModels", arrayList5.size()))));
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList5.get(i3);
                i3++;
                arrayList.add(dza.i(i2, new cza((rpc) fg0Var3.e(), (xpc) fg0Var2.e(), (tpc) obj3)));
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(d3f.g(nm.X2(ki6.H(',', z ? "GiftPreviewCountModelsCrafting2" : "GiftPreviewCountModels", arrayList5.size()))));
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                arrayList.add(dza.i(i2, new cza((rpc) fg0Var3.e(), (xpc) fg0Var2.e(), (tpc) obj4)));
            }
            return;
        }
        if (i2 == 1) {
            arrayList.add(d3f.g(nm.X2(ki6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
            int size3 = arrayList4.size();
            while (i < size3) {
                Object obj5 = arrayList4.get(i);
                i++;
                arrayList.add(dza.i(i2, new cza((rpc) obj5, (xpc) fg0Var2.e(), (tpc) fg0Var.e())));
            }
            return;
        }
        if (i2 == 2) {
            arrayList.add(d3f.g(nm.X2(ki6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj6 = arrayList3.get(i);
                i++;
                arrayList.add(dza.i(i2, new cza((rpc) fg0Var3.e(), (xpc) obj6, (tpc) fg0Var.e())));
            }
        }
    }

    private final void j(Object obj, Object obj2) {
        ((s7b) this.b).N0((ArrayList) obj, (o4f) obj2);
    }

    private final void k(Object obj, Object obj2) {
        d7b d7bVar = (d7b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(d3f.k(d7bVar.R1));
        arrayList.add(d3f.v(ki6.M0(2131743663, null)));
        ArrayList r = o5b.v(d7bVar.a, false).r();
        if (r == null || r.isEmpty()) {
            arrayList.add(d3f.p(31));
            arrayList.add(d3f.p(31));
            arrayList.add(d3f.p(31));
        } else {
            int i = 0;
            int i2 = 1;
            for (int i3 = 0; i3 < r.size(); i3++) {
                lqc lqcVar = (lqc) r.get(i3);
                if (d7bVar.W1 || !lqcVar.extended) {
                    int i4 = i2 + 1;
                    int i5 = e7b.b;
                    d3f M = d3f.M(e7b.class);
                    M.d = i3;
                    M.A = i2;
                    long j = lqcVar.stars;
                    M.C = j;
                    M.m = ki6.H(' ', "StarsCount", (int) j);
                    M.n = lqcVar.loadingStorePrice ? null : ck0.h().e(lqcVar.amount, lqcVar.currency);
                    M.H = lqcVar;
                    arrayList.add(M);
                    i2 = i4;
                } else {
                    i++;
                }
            }
            boolean z = d7bVar.W1;
            if (!z && i > 0) {
                String M0 = ki6.M0(z ? 2131747410 : 2131747401, null);
                boolean z2 = !d7bVar.W1;
                int i6 = a7b.b;
                d3f M2 = d3f.M(a7b.class);
                M2.d = -1;
                M2.m = M0;
                M2.f = z2;
                M2.r = true;
                arrayList.add(M2);
            }
        }
        arrayList.add(d3f.k(d7bVar.S1));
    }

    private final void l(Object obj, Object obj2) {
        h7b h7bVar = (h7b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        long j = h7bVar.R1;
        ys0 ys0Var = h7bVar.S1;
        arrayList.add(d3f.m(ys0Var));
        boolean z = h7bVar.X1;
        if (z) {
            arrayList.add(d3f.v(ki6.M0(2131743663, null)));
        }
        ArrayList w = o5b.v(h7bVar.a, false).w();
        if (z) {
            if (w == null || w.isEmpty()) {
                arrayList.add(d3f.p(31));
                arrayList.add(d3f.p(31));
                arrayList.add(d3f.p(31));
            } else {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    uqc uqcVar = (uqc) w.get(i4);
                    if (uqcVar.stars >= j) {
                        if (uqcVar.extended && !h7bVar.Z1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(e7b.i(i4, i3, uqcVar));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(d3f.k(ys0Var));
                    arrayList.add(d3f.v(ki6.M0(2131743663, null)));
                    int i5 = 0;
                    for (int i6 = 0; i6 < w.size(); i6++) {
                        uqc uqcVar2 = (uqc) w.get(i6);
                        if (uqcVar2.stars >= j) {
                            arrayList.add(e7b.i(i6, i3, uqcVar2));
                            i5++;
                            i3++;
                        }
                    }
                    if (i5 == 0) {
                        int i7 = 0;
                        while (i7 < w.size()) {
                            arrayList.add(e7b.i(i7, i3, (uqc) w.get(i7)));
                            i7++;
                            i3++;
                        }
                        boolean z3 = h7bVar.Z1;
                        if (!z3 && i2 > 0) {
                            String M0 = ki6.M0(z3 ? 2131747410 : 2131747401, null);
                            boolean z4 = !h7bVar.Z1;
                            int i8 = a7b.b;
                            d3f M = d3f.M(a7b.class);
                            M.d = -1;
                            M.m = M0;
                            M.f = z4;
                            M.r = true;
                            arrayList.add(M);
                        }
                    } else {
                        h7bVar.Z1 = true;
                    }
                } else if (i > 0) {
                    boolean z5 = h7bVar.Z1;
                    if (!z5 && i2 > 0) {
                        String M02 = ki6.M0(z5 ? 2131747410 : 2131747401, null);
                        boolean z6 = !h7bVar.Z1;
                        int i9 = a7b.b;
                        d3f M2 = d3f.M(a7b.class);
                        M2.d = -1;
                        M2.m = M02;
                        M2.f = z6;
                        M2.r = true;
                        arrayList.add(M2);
                    }
                } else {
                    int i10 = 0;
                    while (i10 < w.size()) {
                        arrayList.add(e7b.i(i10, i3, (uqc) w.get(i10)));
                        i10++;
                        i3++;
                    }
                }
            }
        }
        arrayList.add(d3f.k(h7bVar.T1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x02b2  */
    @Override // w7f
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
        bp9 bp9Var;
        int i4 = -1;
        int i5 = 1;
        switch (this.a) {
            case 0:
                ArrayList arrayList3 = (ArrayList) obj;
                m9b m9bVar = ((yq8) this.b).S1;
                if (m9bVar != null) {
                    arrayList3.add(d3f.F(nm.M(12.0f)));
                    arrayList3.add(d3f.h(0, 0, m9bVar));
                    break;
                }
                break;
            case 1:
                ((x0) this.b).a((ghd) obj);
                break;
            case 2:
                vr8 vr8Var = (vr8) this.b;
                ArrayList arrayList4 = (ArrayList) obj;
                String M0 = ki6.M0(2131754229, null);
                d3f d3fVar = new d3f(2);
                d3fVar.m = M0;
                d3fVar.k = R.raw.bubble;
                arrayList4.add(d3fVar);
                d3f i6 = d3f.i(1, ki6.M0(2131754230, null));
                i6.N(vr8Var.n);
                arrayList4.add(i6);
                arrayList4.add(d3f.D(2, null));
                if (vr8Var.n) {
                    arrayList4.add(d3f.v(ki6.M0(2131746441, null)));
                    int[] a = eva.a(new int[]{0, 10, 50, 100, yv7.d3, yv7.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) vr8Var.getMessagesController().r4.X1.f());
                    q78 q78Var = new q78((byte) 14);
                    dva dvaVar = new dva();
                    dvaVar.c = a;
                    dvaVar.d = (byte) 20;
                    dvaVar.e = q78Var;
                    vr8Var.b.d((int) Utilities.k(vr8Var.r, 10000L, 0L), dvaVar, new gb7(vr8Var, (byte) 18));
                    arrayList4.add(d3f.j(3, vr8Var.b));
                    arrayList4.add(d3f.D(4, vr8Var.r > 0 ? vr8Var.i0() : null));
                    tub O0 = vr8Var.getMessagesController().O0(Long.valueOf(vr8Var.a));
                    if (O0 != null && !TextUtils.isEmpty(pe2.K(O0, false))) {
                        vr8Var.c.setLink(vr8Var.getMessagesController().S2 + "/" + pe2.K(O0, false) + "?direct");
                        arrayList4.add(d3f.v(ki6.M0(2131752318, null)));
                        arrayList4.add(d3f.j(5, vr8Var.c));
                        break;
                    }
                }
                break;
            case 3:
                zr8 zr8Var = (zr8) this.b;
                ArrayList arrayList5 = (ArrayList) obj;
                ArrayList arrayList6 = zr8Var.e;
                ArrayList arrayList7 = zr8Var.n;
                if (zr8Var.d == null) {
                    arrayList5.add(d3f.q(-1, 7));
                    arrayList5.add(d3f.q(-2, 7));
                    arrayList5.add(d3f.q(-3, 7));
                    zr8Var.U = false;
                    break;
                } else {
                    boolean isEmpty = TextUtils.isEmpty(zr8Var.x);
                    if (isEmpty) {
                        if (!arrayList6.isEmpty()) {
                            arrayList5.add(d3f.s(ki6.M0(2131745284, null)));
                        }
                        int size = arrayList6.size();
                        int i7 = 0;
                        while (i7 < size) {
                            Object obj3 = arrayList6.get(i7);
                            i7++;
                            d3f d3fVar2 = new d3f(33);
                            d3fVar2.H = (xa7) obj3;
                            arrayList5.add(d3fVar2);
                        }
                    } else {
                        if (!arrayList7.isEmpty()) {
                            arrayList5.add(d3f.s(ki6.M0(2131745285, null)));
                        }
                        int size2 = arrayList7.size();
                        int i8 = 0;
                        while (i8 < size2) {
                            Object obj4 = arrayList7.get(i8);
                            i8++;
                            d3f d3fVar3 = new d3f(33);
                            d3fVar3.H = (xa7) obj4;
                            arrayList5.add(d3fVar3);
                        }
                    }
                    if (zr8Var.w || ((zr8Var.Q && !zr8Var.R) || (!isEmpty && !arrayList7.isEmpty() && !zr8Var.s))) {
                        arrayList5.add(d3f.q(zr8Var.P * 3, 7));
                        arrayList5.add(d3f.q((zr8Var.P * 3) + 1, 7));
                        arrayList5.add(d3f.q((zr8Var.P * 3) + 2, 7));
                    }
                    zr8Var.U = arrayList5.isEmpty();
                    break;
                }
            case 4:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                o3d o3dVar = (o3d) obj;
                if (o3dVar != null) {
                    privacySettingsActivity.e = o3dVar.passkeys;
                    privacySettingsActivity.N0(true);
                    break;
                }
                break;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                RectF rectF = ProfileActivity.o7;
                y65 y65Var = profileActivity.f7;
                y65Var.b((Bitmap) obj2);
                vm0.d(y65Var, profileActivity.fragmentView);
                profileActivity.g7.d();
                break;
            case 6:
                q29 q29Var = (q29) this.b;
                ArrayList arrayList8 = (ArrayList) obj;
                wie wieVar = q29Var.c;
                loa loaVar = q29Var.a;
                f5b f5bVar = q29Var.e;
                if (f5bVar != null) {
                    if ((!f5bVar.e || f5bVar.g != 783) && f5bVar.l.size() <= 0) {
                        f5b f5bVar2 = q29Var.e;
                        if (f5bVar2.j && !f5bVar2.i) {
                        }
                    }
                    f5b f5bVar3 = q29Var.e;
                    int max = Math.max(1, (f5bVar3 == null || (i = f5bVar3.n) == 0) ? 3 : Math.min(3, i));
                    f5b f5bVar4 = q29Var.e;
                    if (f5bVar4 != null) {
                        ArrayList arrayList9 = f5bVar4.l;
                        int size3 = arrayList9.size();
                        int i9 = 3;
                        int i10 = 0;
                        while (i10 < size3) {
                            Object obj5 = arrayList9.get(i10);
                            i10++;
                            dmc dmcVar = (dmc) obj5;
                            d3f j = o45.j(dmcVar, false, q29Var.d);
                            j.h = q29Var.h && (q29Var.e != loaVar.d || dmcVar.pinned_to_top);
                            arrayList8.add(j);
                            i9--;
                            if (i9 == 0) {
                                i9 = 3;
                            }
                        }
                        f = 12.0f;
                        f5b f5bVar5 = q29Var.e;
                        if (f5bVar5.i || !f5bVar5.j) {
                            int i11 = 0;
                            while (true) {
                                if (i11 < (i9 <= 0 ? 3 : i9)) {
                                    i11++;
                                    d3f q = d3f.q(i11, 34);
                                    q.v = 1;
                                    arrayList8.add(q);
                                }
                            }
                        }
                    } else {
                        f = 12.0f;
                    }
                    if (loaVar.d == q29Var.e) {
                        arrayList8.add(d3f.F(nm.M(20.0f)));
                        if (loaVar.c == b6f.h(q29Var.b).e()) {
                            int i12 = aje.t6;
                            int u0 = aje.u0(i12, wieVar);
                            String M02 = ki6.M0(2131746235, null);
                            int M = nm.M(24.0f);
                            int i13 = r29.b;
                            d3f M2 = d3f.M(r29.class);
                            M2.m = M02;
                            M2.A = 17;
                            M2.C = u0;
                            M2.B = 14.0f;
                            M2.i = M;
                            M2.k = 0;
                            M2.r = false;
                            M2.H = wieVar;
                            M2.I = Integer.valueOf(i12);
                            arrayList8.add(M2);
                        }
                        arrayList8.add(d3f.F(nm.M(82.0f)));
                    } else if (!arrayList8.isEmpty()) {
                        arrayList8.add(d3f.F(nm.M(82.0f)));
                    }
                    if (!arrayList8.isEmpty()) {
                        arrayList8.add(0, d3f.F(nm.M(q29Var.M ? 42.0f : f)));
                    }
                    if (q29Var.f.getSpanCount() != max) {
                        nm.h3(new d29(q29Var, max, (byte) 1));
                    }
                    loaVar.s();
                    loaVar.post(new x19(loaVar, (byte) 3));
                    break;
                }
                break;
            case 7:
                j49 j49Var = (j49) this.b;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                if (!j49Var.W && !j49Var.V) {
                    j49Var.K = bitmap;
                    j49Var.n.invalidate();
                    j49Var.d();
                    j49Var.I.b(bitmap2);
                    j49Var.h.post(new f49(j49Var, (byte) 1));
                    break;
                } else {
                    bitmap.recycle();
                    bitmap2.recycle();
                    break;
                }
                break;
            case 8:
                e79 e79Var = (e79) this.b;
                roc rocVar = (roc) obj;
                ArrayList arrayList10 = e79Var.e;
                e79Var.c = false;
                if (rocVar instanceof soc) {
                    soc socVar = (soc) rocVar;
                    e79Var.b = socVar;
                    try {
                        SerializedData serializedData = new SerializedData(socVar.getObjectSize());
                        e79Var.b.serializeToStream(serializedData);
                        gj7.w1(e79Var.a).d4.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        tg4.g(e, true);
                    }
                }
                e79Var.d = rocVar != null;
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
                tj9 tj9Var = (tj9) this.b;
                ArrayList arrayList12 = (ArrayList) obj;
                t4f t4fVar = tj9Var.f;
                uj9 uj9Var = tj9Var.w;
                ArrayList arrayList13 = uj9Var.q1;
                fq0 fq0Var = tj9Var.h;
                if (fq0Var.getMeasuredHeight() <= 0) {
                    fq0Var.measure(View.MeasureSpec.makeMeasureSpec(nm.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(120.0f), TLObject.FLAG_31));
                }
                d3f F = d3f.F(fq0Var.getMeasuredHeight());
                F.d = -1;
                F.t = true;
                arrayList12.add(F);
                int measuredHeight = (int) ((fq0Var.getMeasuredHeight() / nm.p) + 0.0f);
                r6d r6dVar = tj9Var.b;
                if (r6dVar != null || tj9Var.c != null || tj9Var.d != null) {
                    if (r6dVar != null || tj9Var.c != null) {
                        Context context = tj9Var.getContext();
                        int i15 = aje.F6;
                        int i16 = uj9.u1;
                        zl5 zl5Var = new zl5(context, i15, 21, 0, 0, false, false, uj9Var.K0);
                        r6d r6dVar2 = tj9Var.b;
                        if (r6dVar2 != null) {
                            zl5Var.setText(r6dVar2.title);
                        } else {
                            qlc qlcVar = tj9Var.c;
                            if (qlcVar != null) {
                                zl5Var.setText(qlcVar.title);
                            }
                        }
                        cke.h(aje.b5, uj9Var.K0, zl5Var);
                        d3f k = d3f.k(zl5Var);
                        k.d = -2;
                        arrayList12.add(k);
                        measuredHeight += 40;
                    }
                    if (tj9Var.b != null) {
                        for (int i17 = 0; i17 < tj9Var.b.options.size(); i17++) {
                            d3f d3fVar4 = new d3f(30);
                            d3fVar4.m = tj9Var.b.options.get(i17).text;
                            d3fVar4.k = R.drawable.msg_arrowright;
                            d3fVar4.d = i17;
                            arrayList12.add(d3fVar4);
                            measuredHeight += 50;
                        }
                    } else if (tj9Var.c != null) {
                        for (int i18 = 0; i18 < tj9Var.c.options.size(); i18++) {
                            d3f d3fVar5 = new d3f(30);
                            d3fVar5.m = tj9Var.c.options.get(i18).text;
                            d3fVar5.k = R.drawable.msg_arrowright;
                            d3fVar5.d = i18;
                            arrayList12.add(d3fVar5);
                            measuredHeight += 50;
                        }
                    } else if (tj9Var.d != null) {
                        if (tj9Var.n == null) {
                            Context context2 = tj9Var.getContext();
                            int i19 = uj9.u1;
                            yf1 yf1Var = new yf1(tj9Var, context2, uj9Var.K0);
                            tj9Var.n = yf1Var;
                            yf1Var.setShowLimitWhenNear(100);
                        }
                        tj9Var.n.d.setHint(ki6.M0(tj9Var.d.optional ? 2131745798 : 2131745804, null));
                        d3f k2 = d3f.k(tj9Var.n);
                        k2.d = -3;
                        arrayList12.add(k2);
                        long j2 = uj9Var.s1;
                        if (arrayList13 != null && !arrayList13.isEmpty()) {
                            arrayList12.add(d3f.E(ki6.M0(arrayList13.size() > 1 ? 2131745800 : 2131745803, null)));
                        } else if (fj3.D(j2)) {
                            arrayList12.add(d3f.E(ki6.M0(2131745799, null)));
                        } else if (pe2.V(gj7.w1(uj9Var.a).O0(Long.valueOf(-j2)))) {
                            arrayList12.add(d3f.E(ki6.M0(2131745802, null)));
                        } else {
                            arrayList12.add(d3f.E(ki6.M0(2131745801, null)));
                        }
                        if (tj9Var.r == null) {
                            v61 v61Var = new v61(uj9Var.K0, tj9Var.getContext(), true);
                            tj9Var.s = v61Var;
                            v61Var.i(ki6.M0(2131745797, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(tj9Var.getContext());
                            tj9Var.r = frameLayout;
                            cke.h(aje.b5, uj9Var.K0, frameLayout);
                            tj9Var.r.addView(tj9Var.s, nqh.d(-1, 48.0f, yv7.D1, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(tj9Var.getContext());
                            cke.h(aje.X6, uj9Var.K0, view);
                            tj9Var.r.addView(view, nqh.a(-1.0f, 1.0f / nm.p, 48));
                        }
                        tj9Var.s.setEnabled(tj9Var.d.optional || !TextUtils.isEmpty(tj9Var.n.getText()));
                        tj9Var.s.setOnClickListener(new fr8(tj9Var, (byte) 13));
                        d3f k3 = d3f.k(tj9Var.r);
                        k3.d = -4;
                        arrayList12.add(k3);
                        measuredHeight += yv7.w1;
                    }
                    ((d3f) h50.g(1, arrayList12)).j = true;
                    if (uj9Var.n1 && tj9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(tj9Var.getContext());
                        Drawable mutate = tj9Var.getContext().getResources().getDrawable(R.drawable.greydivider).mutate();
                        cke.x(frameLayout2, mutate, aje.V6, uj9Var.K0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        cke.x(frameLayout2, colorDrawable, aje.U6, uj9Var.K0, PorterDuff.Mode.SRC_IN);
                        vo2 vo2Var = new vo2(colorDrawable, mutate, 0, 0);
                        vo2Var.x = true;
                        frameLayout2.setBackground(vo2Var);
                        kd6 kd6Var = new kd6(tj9Var.getContext(), null);
                        kd6Var.setTextSize(1, 14.0f);
                        kd6Var.setText(nm.M2(ki6.M0(2131745795, null), uj9Var.K0, null));
                        cke.X(kd6Var, aje.u6, uj9Var.K0);
                        kd6Var.setGravity(17);
                        frameLayout2.addView(kd6Var, nqh.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        d3f k4 = d3f.k(frameLayout2);
                        k4.d = -3;
                        arrayList12.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (t4fVar != null) {
                    int i20 = uj9.u1;
                    if (uj9Var.b.getMeasuredHeight() - nm.m < nm.M(measuredHeight)) {
                        t4fVar.i3.j1(false);
                        break;
                    } else {
                        Collections.reverse(arrayList12);
                        t4fVar.i3.j1(true);
                        break;
                    }
                }
                break;
            case 10:
                ((ol9) this.b).l0((ArrayList) obj);
                break;
            case 11:
                nl9 nl9Var = (nl9) this.b;
                ArrayList arrayList14 = (ArrayList) obj;
                HashSet hashSet = nl9Var.e2;
                ml9 ml9Var = nl9Var.S1;
                if (ml9Var != null) {
                    dl9 dl9Var = ml9Var.d;
                    f5b f5bVar6 = ml9Var.c;
                    if (f5bVar6 != null) {
                        ArrayList arrayList15 = f5bVar6.l;
                        if (dl9Var != null) {
                            int currentTime = ConnectionsManager.getInstance(nl9Var.a).getCurrentTime();
                            arrayList14.add(d3f.u(-1, ki6.M0(2131749633, null)));
                            ArrayList arrayList16 = new ArrayList();
                            ja5 ja5Var = ml9Var.e;
                            if (ja5Var != null) {
                                ArrayList arrayList17 = ja5Var.a;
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
                                            if (tL_starGiftUnique.gift_id != ml9Var.b || d28.p(tL_starGiftUnique) || ml9Var.e.e(nftitem.address)) {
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
                                                        TL_stars.StarGift starGift2 = ((dmc) obj8).gift;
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
                                    arrayList14.add(o45.i(0, tL_starGiftUnique2, false, true, false, false, true));
                                    i25++;
                                    i24 = 0;
                                }
                            }
                            int size8 = arrayList19.size();
                            int i27 = 0;
                            while (i27 < size8) {
                                Object obj10 = arrayList19.get(i27);
                                i27++;
                                dmc dmcVar2 = (dmc) obj10;
                                if (!hashSet.contains(Long.valueOf(dmcVar2.gift.id)) && !d28.p(dmcVar2.gift)) {
                                    boolean z2 = dmcVar2.can_craft_at <= currentTime ? i23 : 0;
                                    d3f i28 = o45.i(0, dmcVar2.gift, false, true, false, false, true);
                                    i28.g = z2;
                                    arrayList14.add(i28);
                                    i25++;
                                    i24 = 0;
                                }
                            }
                            if (f5bVar6.i || !f5bVar6.j) {
                                int i29 = i25 % 3;
                                int i30 = 6 - i29;
                                int i31 = 0;
                                while (i31 < i30) {
                                    d3f q2 = d3f.q((i31 - i29) + 1, 35);
                                    q2.v = i23;
                                    arrayList14.add(q2);
                                    i31++;
                                    i23 = 1;
                                }
                            } else if (i24 != 0) {
                                arrayList14.add(d3f.g(ki6.M0(2131749632, null)));
                            }
                            if (dl9Var.f > 0 || nl9Var.h2) {
                                nl9Var.h2 = true;
                                String M03 = ki6.M0(2131749635, null);
                                d3f d3fVar6 = new d3f(42);
                                d3fVar6.d = -2;
                                d3fVar6.p = M03;
                                arrayList14.add(d3fVar6);
                                HorizontalScrollView horizontalScrollView = nl9Var.T1;
                                if (horizontalScrollView != null) {
                                    arrayList14.add(d3f.j(-3, horizontalScrollView));
                                }
                                ArrayList arrayList20 = dl9Var.e;
                                int size9 = arrayList20.size();
                                int i32 = 0;
                                while (i32 < size9) {
                                    Object obj11 = arrayList20.get(i32);
                                    i32++;
                                    TL_stars.TL_starGiftUnique tL_starGiftUnique3 = (TL_stars.TL_starGiftUnique) obj11;
                                    if (!tL_starGiftUnique3.my_sale) {
                                        arrayList14.add(o45.i(0, tL_starGiftUnique3, false, true, false, true, true));
                                    }
                                }
                                if (dl9Var.z || !dl9Var.A) {
                                    d3f q3 = d3f.q(10, 35);
                                    q3.v = 1;
                                    arrayList14.add(q3);
                                    d3f q4 = d3f.q(11, 35);
                                    q4.v = 1;
                                    arrayList14.add(q4);
                                    d3f q5 = d3f.q(12, 35);
                                    q5.v = 1;
                                    arrayList14.add(q5);
                                    d3f q6 = d3f.q(13, 35);
                                    q6.v = 1;
                                    arrayList14.add(q6);
                                    d3f q7 = d3f.q(14, 35);
                                    q7.v = 1;
                                    arrayList14.add(q7);
                                    d3f q8 = d3f.q(15, 35);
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
                ((ArrayList) obj).add(d3f.k(((lk5) this.b).S1));
                break;
            case 13:
                xm9 xm9Var = (xm9) this.b;
                ArrayList arrayList21 = (ArrayList) obj;
                arrayList21.add(d3f.j(1, xm9Var.U1));
                arrayList21.add(d3f.j(3, xm9Var.X1));
                if (xm9Var.c2 != null) {
                    arrayList21.add(d3f.j(2, xm9Var.V1));
                    break;
                }
                break;
            case 14:
                mq9.T3((mq9[]) this.b, (ArrayList) obj, (o4f) obj2);
                break;
            case 15:
                mq9 mq9Var = (mq9) this.b;
                ((Integer) obj).getClass();
                ArrayList arrayList22 = (ArrayList) obj2;
                ArrayList arrayList23 = mq9Var.w3;
                ArrayList arrayList24 = new ArrayList(arrayList22.size());
                int size10 = arrayList22.size();
                int i33 = 0;
                while (i33 < size10) {
                    Object obj12 = arrayList22.get(i33);
                    i33++;
                    Object obj13 = ((d3f) obj12).H;
                    if (obj13 instanceof nm0) {
                        arrayList24.add((nm0) obj13);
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
                        nm0 nm0Var = (nm0) obj14;
                        int indexOf = arrayList23.indexOf(nm0Var);
                        if (indexOf < 0) {
                            break;
                        } else {
                            int i37 = indexOf + 1;
                            if (mq9.C3(nm0Var) && !((TL_iv.pageBlockDetails) nm0Var.b).open) {
                                int V3 = mq9Var.V3(indexOf);
                                i37 = V3 >= arrayList23.size() ? arrayList23.size() : V3 + 1;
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
                                bp9 bp9Var2 = mq9Var.U3;
                                if (bp9Var2 != null) {
                                    bp9Var2.d();
                                }
                                for (int i40 = 0; i40 < arrayList26.size(); i40++) {
                                    arrayList23.set(i34 + i40, (nm0) arrayList26.get(i40));
                                }
                                nm0 nm0Var2 = mq9Var.d4;
                                ArrayList arrayList27 = mq9.D4;
                                if (nm0Var2 != null) {
                                    ArrayList arrayList28 = nm0Var2.k;
                                    int indexOf2 = arrayList23.indexOf(nm0Var2);
                                    if (indexOf2 >= 0) {
                                        ArrayList arrayList29 = indexOf2 > 0 ? ((nm0) arrayList23.get(indexOf2 - 1)).k : arrayList27;
                                        int i41 = indexOf2 + 1;
                                        if (i41 < arrayList23.size()) {
                                            arrayList27 = ((nm0) arrayList23.get(i41)).k;
                                        }
                                        if (arrayList29.size() < arrayList27.size()) {
                                            arrayList29 = arrayList27;
                                        }
                                        if (!arrayList28.equals(arrayList29)) {
                                            arrayList28.clear();
                                            arrayList28.addAll(arrayList29);
                                            z = true;
                                            boolean C2 = mq9Var.C2();
                                            i3 = 0;
                                            while (i3 < arrayList23.size()) {
                                                nm0 nm0Var3 = (nm0) arrayList23.get(i3);
                                                if (!nm0Var3.i && !mq9.C3(nm0Var3)) {
                                                    nm0 nm0Var4 = i3 > 0 ? (nm0) arrayList23.get(i3 - 1) : null;
                                                    int max2 = nm0Var4 != null ? Math.max(0, nm0Var4.c) : 0;
                                                    if (mq9.J3(nm0Var3.b)) {
                                                        nm0Var3.c = max2;
                                                        if (max2 > 0) {
                                                            nm0Var3.d = nm0Var4.d > 0 ? 1 : 0;
                                                            nm0Var3.e = false;
                                                            nm0Var3.f = false;
                                                        }
                                                    } else {
                                                        int i42 = nm0Var3.c;
                                                        max2++;
                                                        if (i42 > max2) {
                                                            nm0Var3.c = max2;
                                                        } else {
                                                            max2 = i42;
                                                        }
                                                    }
                                                    if (max2 <= 0) {
                                                        nm0Var3.c = 0;
                                                        nm0Var3.d = 0;
                                                        nm0Var3.e = false;
                                                        nm0Var3.f = false;
                                                    }
                                                }
                                                i3++;
                                            }
                                            mq9Var.C4();
                                            mq9Var.e2();
                                            if (!z || C2) {
                                                mq9Var.j3.O(true);
                                                mq9Var.I4();
                                            } else {
                                                mq9Var.I4();
                                            }
                                            bp9Var = mq9Var.U3;
                                            if (bp9Var == null) {
                                                bp9Var.h();
                                                break;
                                            }
                                        }
                                    }
                                }
                                z = false;
                                boolean C22 = mq9Var.C2();
                                i3 = 0;
                                while (i3 < arrayList23.size()) {
                                }
                                mq9Var.C4();
                                mq9Var.e2();
                                if (z) {
                                }
                                mq9Var.j3.O(true);
                                mq9Var.I4();
                                bp9Var = mq9Var.U3;
                                if (bp9Var == null) {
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
                ((ArrayList) obj).add(d3f.k(((lk5) this.b).S1));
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
                vfa vfaVar = (vfa) this.b;
                ezc ezcVar = (ezc) obj;
                if (ezcVar != null) {
                    vfaVar.getMessagesController().f4(ezcVar, false);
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
                i7b i7bVar = (i7b) this.b;
                ArrayList arrayList30 = (ArrayList) obj;
                arrayList30.add(d3f.v(ki6.M0(2131743663, null)));
                ArrayList w = o5b.v(i7bVar.a, false).w();
                if (w == null || w.isEmpty()) {
                    arrayList30.add(d3f.p(31));
                    arrayList30.add(d3f.p(31));
                    arrayList30.add(d3f.p(31));
                    arrayList30.add(d3f.p(31));
                    arrayList30.add(d3f.p(31));
                } else {
                    int i43 = 0;
                    int i44 = 1;
                    for (int i45 = 0; i45 < w.size(); i45++) {
                        uqc uqcVar = (uqc) w.get(i45);
                        if (!uqcVar.extended || i7bVar.T1) {
                            arrayList30.add(e7b.i(i45, i44, uqcVar));
                            i44++;
                        } else {
                            i43++;
                        }
                    }
                    boolean z3 = i7bVar.T1;
                    if (!z3 && i43 > 0) {
                        String M04 = ki6.M0(z3 ? 2131747410 : 2131747401, null);
                        boolean z4 = !i7bVar.T1;
                        int i46 = a7b.b;
                        d3f M3 = d3f.M(a7b.class);
                        M3.d = -1;
                        M3.m = M04;
                        M3.f = z4;
                        M3.r = true;
                        arrayList30.add(M3);
                    }
                }
                arrayList30.add(d3f.k(i7bVar.R1));
                break;
        }
    }
}
