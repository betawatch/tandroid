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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zx8 implements rvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ zx8(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    private final void b(Object obj, Object obj2) {
        boolean z;
        boolean z2;
        wia wiaVar = (wia) this.b;
        ArrayList arrayList = (ArrayList) obj;
        via viaVar = wiaVar.a2;
        via viaVar2 = wiaVar.Z1;
        TLRPC.User user = wiaVar.S1;
        via viaVar3 = wiaVar.Y1;
        if (viaVar3 != null) {
            ArrayList arrayList2 = viaVar3.d;
            if (viaVar2 != null) {
                ArrayList arrayList3 = viaVar2.d;
                HashSet hashSet = new HashSet();
                hashSet.add(Long.valueOf(ztc.h(wiaVar.a).e()));
                arrayList.add(zqc.G(3, cm.M(64.0f)));
                int i = 29;
                if (viaVar != null && !TextUtils.isEmpty(viaVar.c.q)) {
                    ArrayList arrayList4 = viaVar.d;
                    int size = arrayList4.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj3 = arrayList4.get(i2);
                        i2++;
                        TLObject tLObject = (TLObject) obj3;
                        if (!hashSet.contains(Long.valueOf(gl3.d(tLObject)))) {
                            hashSet.add(Long.valueOf(gl3.d(tLObject)));
                            zqc x = zqc.x(tLObject);
                            x.N(gl3.d(tLObject) == gl3.d(wiaVar.U1));
                            arrayList.add(x);
                        }
                    }
                    if (viaVar.f) {
                        arrayList.add(zqc.p(29));
                        arrayList.add(zqc.p(29));
                        arrayList.add(zqc.p(29));
                    }
                    if (arrayList.size() == 1) {
                        arrayList.add(zqc.k(wiaVar.X1));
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
                        if (gl3.d((TLObject) obj4) == gl3.d(user)) {
                            if (!hashSet.contains(Long.valueOf(gl3.d(user)))) {
                                arrayList.add(zqc.s(on6.M0(dg2.V(wiaVar.R1) ? 2131752485 : 2131749184, null)));
                                hashSet.add(Long.valueOf(gl3.d(user)));
                                zqc x2 = zqc.x(user);
                                x2.N(gl3.d(user) == gl3.d(wiaVar.U1));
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
                    if (!hashSet.contains(Long.valueOf(gl3.d(tLObject2)))) {
                        if (z) {
                            arrayList.add(zqc.s(on6.M0(dg2.V(wiaVar.R1) ? 2131752485 : 2131749184, null)));
                            z = false;
                        }
                        hashSet.add(Long.valueOf(gl3.d(tLObject2)));
                        zqc x3 = zqc.x(tLObject2);
                        x3.N(gl3.d(tLObject2) == gl3.d(wiaVar.U1));
                        arrayList.add(x3);
                    }
                    i = i5;
                }
                int i6 = i;
                if (viaVar3.f) {
                    arrayList.add(zqc.p(i6));
                    arrayList.add(zqc.p(i6));
                    arrayList.add(zqc.p(i6));
                }
                if (user == null || hashSet.contains(Long.valueOf(gl3.d(user)))) {
                    z2 = true;
                } else {
                    arrayList.add(zqc.s(on6.M0(dg2.V(wiaVar.R1) ? 2131752248 : 2131749113, null)));
                    hashSet.add(Long.valueOf(gl3.d(user)));
                    zqc x4 = zqc.x(user);
                    x4.N(gl3.d(user) == gl3.d(wiaVar.U1));
                    arrayList.add(x4);
                    z2 = false;
                }
                int size4 = arrayList3.size();
                int i7 = 0;
                while (i7 < size4) {
                    Object obj6 = arrayList3.get(i7);
                    i7++;
                    TLObject tLObject3 = (TLObject) obj6;
                    if (!hashSet.contains(Long.valueOf(gl3.d(tLObject3)))) {
                        if (z2) {
                            arrayList.add(zqc.s(on6.M0(dg2.V(wiaVar.R1) ? 2131752248 : 2131749113, null)));
                            z2 = false;
                        }
                        hashSet.add(Long.valueOf(gl3.d(tLObject3)));
                        zqc x5 = zqc.x(tLObject3);
                        x5.N(gl3.d(tLObject3) == gl3.d(wiaVar.U1));
                        arrayList.add(x5);
                    }
                }
                if (arrayList3.isEmpty() || !viaVar2.f) {
                    return;
                }
                arrayList.add(zqc.p(i6));
                arrayList.add(zqc.p(i6));
                arrayList.add(zqc.p(i6));
            }
        }
    }

    private final void c(Object obj, Object obj2) {
        via viaVar = (via) this.b;
        ArrayList arrayList = viaVar.e;
        TLRPC.channels_ChannelParticipants channels_channelparticipants = (TLRPC.channels_ChannelParticipants) obj;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
        int i = viaVar.a;
        ArrayList arrayList2 = viaVar.d;
        int i2 = 0;
        if (tL_error != null) {
            if (viaVar.r) {
                arrayList2.clear();
                viaVar.r = false;
            }
            viaVar.h = true;
            viaVar.f = false;
            int size = arrayList.size();
            while (i2 < size) {
                Object obj3 = arrayList.get(i2);
                i2++;
                ((Runnable) obj3).run();
            }
            return;
        }
        ep7.s1(i).k4(channels_channelparticipants.users, false);
        ep7.s1(i).d4(channels_channelparticipants.chats, false);
        if (viaVar.r) {
            arrayList2.clear();
            viaVar.r = false;
        }
        ArrayList<TLRPC.ChannelParticipant> arrayList3 = channels_channelparticipants.participants;
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            TLRPC.ChannelParticipant channelParticipant = arrayList3.get(i3);
            i3++;
            TLObject b2 = ep7.s1(i).b2(gl3.n(channelParticipant.peer));
            if (b2 != null) {
                arrayList2.add(b2);
            }
        }
        if (channels_channelparticipants.participants.size() < 30) {
            viaVar.h = true;
        }
        viaVar.f = false;
        int size3 = arrayList.size();
        while (i2 < size3) {
            Object obj4 = arrayList.get(i2);
            i2++;
            ((Runnable) obj4).run();
        }
    }

    private final void d(Object obj, Object obj2) {
        bja bjaVar = (bja) this.b;
        ArrayList arrayList = (ArrayList) obj;
        reb rebVar = bjaVar.S1;
        if (rebVar == null) {
            return;
        }
        ArrayList arrayList2 = rebVar.l;
        arrayList.add(zqc.F(cm.M(16.0f)));
        if (rebVar.i && arrayList2.isEmpty()) {
            zqc q = zqc.q(1, 34);
            q.v = 1;
            arrayList.add(q);
            zqc q2 = zqc.q(2, 34);
            q2.v = 1;
            arrayList.add(q2);
            zqc q3 = zqc.q(3, 34);
            q3.v = 1;
            arrayList.add(q3);
            zqc q4 = zqc.q(4, 34);
            q4.v = 1;
            arrayList.add(q4);
            zqc q5 = zqc.q(5, 34);
            q5.v = 1;
            arrayList.add(q5);
            zqc q6 = zqc.q(6, 34);
            q6.v = 1;
            arrayList.add(q6);
            zqc q7 = zqc.q(7, 34);
            q7.v = 1;
            arrayList.add(q7);
            zqc q8 = zqc.q(8, 34);
            q8.v = 1;
            arrayList.add(q8);
            zqc q9 = zqc.q(9, 34);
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
                if (!savedStarGift.collection_id.contains(Integer.valueOf(bjaVar.R1))) {
                    zqc j = n75.j(savedStarGift, true, false);
                    HashSet hashSet = bjaVar.T1;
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
            if (rebVar.i || !rebVar.j) {
                while (true) {
                    if (i >= (i2 <= 0 ? 3 : i2)) {
                        break;
                    }
                    i++;
                    zqc q10 = zqc.q(i, 34);
                    q10.v = 1;
                    arrayList.add(q10);
                }
            }
        }
        arrayList.add(zqc.F(cm.M(68.0f)));
    }

    private final void e(Object obj, Object obj2) {
        TL_stories.StoryItem storyItem;
        eja ejaVar = (eja) this.b;
        ArrayList arrayList = (ArrayList) obj;
        int i = ejaVar.V1;
        onb onbVar = ejaVar.T1;
        if (onbVar == null) {
            return;
        }
        arrayList.add(zqc.F(cm.M(16.0f)));
        ArrayList arrayList2 = onbVar.i;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = i;
        int i4 = 0;
        while (i4 < size) {
            Object obj3 = arrayList2.get(i4);
            i4++;
            ug7 ug7Var = (ug7) obj3;
            int i5 = qpb.c;
            zqc M = zqc.M(qpb.class);
            M.v = 1;
            M.A = 0;
            M.H = ug7Var;
            M.C = (ug7Var == null || (storyItem = ug7Var.l) == null) ? -1L : storyItem.id;
            M.f = true;
            M.w = i;
            M.N(ejaVar.U1.containsKey(Integer.valueOf(ug7Var.f1())));
            M.v = 1;
            arrayList.add(M);
            i3--;
            if (i3 == 0) {
                i3 = i;
            }
        }
        if (onbVar.k() || !onbVar.r) {
            while (true) {
                if (i2 >= (i3 <= 0 ? i : i3)) {
                    break;
                }
                i2++;
                zqc q = zqc.q(i2, 34);
                q.v = 1;
                arrayList.add(q);
            }
        }
        arrayList.add(zqc.F(cm.M(68.0f)));
    }

    private final void f(Object obj, Object obj2) {
        t8b t8bVar = (t8b) this.b;
        ArrayList arrayList = (ArrayList) obj;
        ArrayList arrayList2 = t8bVar.X1;
        boolean z = t8bVar.o2;
        ag0 ag0Var = t8bVar.a2;
        ArrayList arrayList3 = t8bVar.V1;
        ArrayList arrayList4 = t8bVar.U1;
        ag0 ag0Var2 = t8bVar.Z1;
        ag0 ag0Var3 = t8bVar.Y1;
        ArrayList arrayList5 = t8bVar.W1;
        if (arrayList5 == null || arrayList4 == null || arrayList3 == null) {
            return;
        }
        arrayList.add(zqc.F(cm.M(315.0f)));
        int i = 0;
        ag0Var3.a = 0;
        ag0Var3.e();
        ag0Var2.a = 0;
        ag0Var2.e();
        ag0Var.a = 0;
        ag0Var.e();
        int i2 = t8bVar.d2.s;
        if (i2 == 0) {
            arrayList.add(zqc.g(cm.V2(on6.H(',', z ? "GiftPreviewCountModelsCrafting" : "GiftPreviewCountModels", arrayList5.size()))));
            int size = arrayList5.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj3 = arrayList5.get(i3);
                i3++;
                arrayList.add(q8b.i(i2, new p8b((TL_stars.starGiftAttributeBackdrop) ag0Var3.e(), (TL_stars.starGiftAttributePattern) ag0Var2.e(), (TL_stars.starGiftAttributeModel) obj3)));
            }
            if (arrayList2.isEmpty()) {
                return;
            }
            arrayList.add(zqc.g(cm.V2(on6.H(',', z ? "GiftPreviewCountModelsCrafting2" : "GiftPreviewCountModels", arrayList5.size()))));
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj4 = arrayList2.get(i);
                i++;
                arrayList.add(q8b.i(i2, new p8b((TL_stars.starGiftAttributeBackdrop) ag0Var3.e(), (TL_stars.starGiftAttributePattern) ag0Var2.e(), (TL_stars.starGiftAttributeModel) obj4)));
            }
            return;
        }
        if (i2 == 1) {
            arrayList.add(zqc.g(cm.V2(on6.H(',', "GiftPreviewCountBackdrops", arrayList4.size()))));
            int size3 = arrayList4.size();
            while (i < size3) {
                Object obj5 = arrayList4.get(i);
                i++;
                arrayList.add(q8b.i(i2, new p8b((TL_stars.starGiftAttributeBackdrop) obj5, (TL_stars.starGiftAttributePattern) ag0Var2.e(), (TL_stars.starGiftAttributeModel) ag0Var.e())));
            }
            return;
        }
        if (i2 == 2) {
            arrayList.add(zqc.g(cm.V2(on6.H(',', "GiftPreviewCountSymbols", arrayList3.size()))));
            int size4 = arrayList3.size();
            while (i < size4) {
                Object obj6 = arrayList3.get(i);
                i++;
                arrayList.add(q8b.i(i2, new p8b((TL_stars.starGiftAttributeBackdrop) ag0Var3.e(), (TL_stars.starGiftAttributePattern) obj6, (TL_stars.starGiftAttributeModel) ag0Var.e())));
            }
        }
    }

    private final void g(Object obj, Object obj2) {
        qgb qgbVar = (qgb) this.b;
        ArrayList arrayList = (ArrayList) obj;
        arrayList.add(zqc.k(qgbVar.R1));
        arrayList.add(zqc.v(on6.M0(2131743734, null)));
        ArrayList r = afb.v(qgbVar.a, false).r();
        if (r == null || r.isEmpty()) {
            arrayList.add(zqc.p(31));
            arrayList.add(zqc.p(31));
            arrayList.add(zqc.p(31));
        } else {
            int i = 0;
            int i2 = 1;
            for (int i3 = 0; i3 < r.size(); i3++) {
                TL_stars.TL_starsGiftOption tL_starsGiftOption = (TL_stars.TL_starsGiftOption) r.get(i3);
                if (qgbVar.W1 || !tL_starsGiftOption.extended) {
                    int i4 = i2 + 1;
                    int i5 = rgb.b;
                    zqc M = zqc.M(rgb.class);
                    M.d = i3;
                    M.A = i2;
                    long j = tL_starsGiftOption.stars;
                    M.C = j;
                    M.m = on6.H(' ', "StarsCount", (int) j);
                    M.n = tL_starsGiftOption.loadingStorePrice ? null : yj0.h().e(tL_starsGiftOption.amount, tL_starsGiftOption.currency);
                    M.H = tL_starsGiftOption;
                    arrayList.add(M);
                    i2 = i4;
                } else {
                    i++;
                }
            }
            boolean z = qgbVar.W1;
            if (!z && i > 0) {
                String M0 = on6.M0(z ? 2131747451 : 2131747442, null);
                boolean z2 = !qgbVar.W1;
                int i6 = ngb.b;
                zqc M2 = zqc.M(ngb.class);
                M2.d = -1;
                M2.m = M0;
                M2.f = z2;
                M2.r = true;
                arrayList.add(M2);
            }
        }
        arrayList.add(zqc.k(qgbVar.S1));
    }

    private final void h(Object obj, Object obj2) {
        ugb ugbVar = (ugb) this.b;
        ArrayList arrayList = (ArrayList) obj;
        long j = ugbVar.R1;
        at0 at0Var = ugbVar.S1;
        arrayList.add(zqc.m(at0Var));
        boolean z = ugbVar.X1;
        if (z) {
            arrayList.add(zqc.v(on6.M0(2131743734, null)));
        }
        ArrayList w = afb.v(ugbVar.a, false).w();
        if (z) {
            if (w == null || w.isEmpty()) {
                arrayList.add(zqc.p(31));
                arrayList.add(zqc.p(31));
                arrayList.add(zqc.p(31));
            } else {
                int i = 0;
                int i2 = 0;
                boolean z2 = false;
                int i3 = 1;
                for (int i4 = 0; i4 < w.size(); i4++) {
                    TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i4);
                    if (tL_starsTopupOption.stars >= j) {
                        if (tL_starsTopupOption.extended && !ugbVar.Z1 && z2) {
                            i2++;
                        } else {
                            arrayList.add(rgb.i(i4, i3, tL_starsTopupOption));
                            i++;
                            z2 = true;
                            i3++;
                        }
                    }
                }
                if (i < 3) {
                    arrayList.clear();
                    arrayList.add(zqc.k(at0Var));
                    arrayList.add(zqc.v(on6.M0(2131743734, null)));
                    int i5 = 0;
                    for (int i6 = 0; i6 < w.size(); i6++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption2 = (TL_stars.TL_starsTopupOption) w.get(i6);
                        if (tL_starsTopupOption2.stars >= j) {
                            arrayList.add(rgb.i(i6, i3, tL_starsTopupOption2));
                            i5++;
                            i3++;
                        }
                    }
                    if (i5 == 0) {
                        int i7 = 0;
                        while (i7 < w.size()) {
                            arrayList.add(rgb.i(i7, i3, (TL_stars.TL_starsTopupOption) w.get(i7)));
                            i7++;
                            i3++;
                        }
                        boolean z3 = ugbVar.Z1;
                        if (!z3 && i2 > 0) {
                            String M0 = on6.M0(z3 ? 2131747451 : 2131747442, null);
                            boolean z4 = !ugbVar.Z1;
                            int i8 = ngb.b;
                            zqc M = zqc.M(ngb.class);
                            M.d = -1;
                            M.m = M0;
                            M.f = z4;
                            M.r = true;
                            arrayList.add(M);
                        }
                    } else {
                        ugbVar.Z1 = true;
                    }
                } else if (i > 0) {
                    boolean z5 = ugbVar.Z1;
                    if (!z5 && i2 > 0) {
                        String M02 = on6.M0(z5 ? 2131747451 : 2131747442, null);
                        boolean z6 = !ugbVar.Z1;
                        int i9 = ngb.b;
                        zqc M2 = zqc.M(ngb.class);
                        M2.d = -1;
                        M2.m = M02;
                        M2.f = z6;
                        M2.r = true;
                        arrayList.add(M2);
                    }
                } else {
                    int i10 = 0;
                    while (i10 < w.size()) {
                        arrayList.add(rgb.i(i10, i3, (TL_stars.TL_starsTopupOption) w.get(i10)));
                        i10++;
                        i3++;
                    }
                }
            }
        }
        arrayList.add(zqc.k(ugbVar.T1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0313  */
    @Override // rvc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        float f;
        int i;
        Object[] objArr;
        int i2;
        xw9 xw9Var;
        byte b = this.a;
        byte b2 = 17;
        int i3 = -1;
        char c = 1;
        char c2 = 1;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                ajb ajbVar = ((ay8) obj3).S1;
                if (ajbVar != null) {
                    arrayList.add(zqc.F(cm.M(12.0f)));
                    arrayList.add(zqc.h(0, 0, ajbVar));
                    break;
                }
                break;
            case 1:
                ((x0) obj3).a((TL_stats.TL_statsPollStats) obj);
                break;
            case 2:
                wy8 wy8Var = (wy8) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                String M0 = on6.M0(2131754261, null);
                zqc zqcVar = new zqc(2);
                zqcVar.m = M0;
                zqcVar.k = R.raw.bubble;
                arrayList2.add(zqcVar);
                zqc i4 = zqc.i(1, on6.M0(2131754262, null));
                i4.N(wy8Var.n);
                arrayList2.add(i4);
                arrayList2.add(zqc.D(2, null));
                if (wy8Var.n) {
                    arrayList2.add(zqc.v(on6.M0(2131746483, null)));
                    int[] a = q4b.a(new int[]{0, 10, 50, 100, v18.d3, v18.Y3, 400, 500, 1000, 2500, 5000, 7500, 9000, 10000}, (int) wy8Var.getMessagesController().q4.R1.f());
                    ce8 ce8Var = new ce8((byte) 14);
                    p4b p4bVar = new p4b();
                    p4bVar.c = a;
                    p4bVar.d = (byte) 20;
                    p4bVar.e = ce8Var;
                    wy8Var.b.d((int) Utilities.k(wy8Var.r, 10000L, 0L), p4bVar, new hi7(wy8Var, b2));
                    arrayList2.add(zqc.j(3, wy8Var.b));
                    arrayList2.add(zqc.D(4, wy8Var.r > 0 ? wy8Var.h0() : null));
                    TLRPC.Chat M02 = wy8Var.getMessagesController().M0(Long.valueOf(wy8Var.a));
                    if (M02 != null && !TextUtils.isEmpty(dg2.K(M02, false))) {
                        wy8Var.c.setLink(wy8Var.getMessagesController().S2 + "/" + dg2.K(M02, false) + "?direct");
                        arrayList2.add(zqc.v(on6.M0(2131752353, null)));
                        arrayList2.add(zqc.j(5, wy8Var.c));
                        break;
                    }
                }
                break;
            case 3:
                az8 az8Var = (az8) obj3;
                ArrayList arrayList3 = (ArrayList) obj;
                ArrayList arrayList4 = az8Var.e;
                ArrayList arrayList5 = az8Var.n;
                if (az8Var.d == null) {
                    arrayList3.add(zqc.q(-1, 7));
                    arrayList3.add(zqc.q(-2, 7));
                    arrayList3.add(zqc.q(-3, 7));
                    az8Var.U = false;
                    break;
                } else {
                    boolean isEmpty = TextUtils.isEmpty(az8Var.x);
                    if (isEmpty) {
                        if (!arrayList4.isEmpty()) {
                            arrayList3.add(zqc.s(on6.M0(2131745326, null)));
                        }
                        int size = arrayList4.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj4 = arrayList4.get(i5);
                            i5++;
                            zqc zqcVar2 = new zqc(33);
                            zqcVar2.H = (ug7) obj4;
                            arrayList3.add(zqcVar2);
                        }
                    } else {
                        if (!arrayList5.isEmpty()) {
                            arrayList3.add(zqc.s(on6.M0(2131745327, null)));
                        }
                        int size2 = arrayList5.size();
                        int i6 = 0;
                        while (i6 < size2) {
                            Object obj5 = arrayList5.get(i6);
                            i6++;
                            zqc zqcVar3 = new zqc(33);
                            zqcVar3.H = (ug7) obj5;
                            arrayList3.add(zqcVar3);
                        }
                    }
                    if (az8Var.w || ((az8Var.Q && !az8Var.R) || (!isEmpty && !arrayList5.isEmpty() && !az8Var.s))) {
                        arrayList3.add(zqc.q(az8Var.P * 3, 7));
                        arrayList3.add(zqc.q((az8Var.P * 3) + 1, 7));
                        arrayList3.add(zqc.q((az8Var.P * 3) + 2, 7));
                    }
                    az8Var.U = arrayList3.isEmpty();
                    break;
                }
            case 4:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj3;
                TL_account.Passkeys passkeys = (TL_account.Passkeys) obj;
                if (passkeys != null) {
                    privacySettingsActivity.e = passkeys.passkeys;
                    privacySettingsActivity.N0(true);
                    break;
                }
                break;
            case 5:
                ProfileActivity profileActivity = (ProfileActivity) obj3;
                RectF rectF = ProfileActivity.v7;
                x95 x95Var = profileActivity.m7;
                x95Var.c((Bitmap) obj2);
                um0.d(x95Var, profileActivity.fragmentView);
                profileActivity.n7.d();
                break;
            case 6:
                aa9 aa9Var = (aa9) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                f6c f6cVar = aa9Var.c;
                mxa mxaVar = aa9Var.a;
                reb rebVar = aa9Var.e;
                if (rebVar != null) {
                    if ((!rebVar.e || rebVar.g != 783) && rebVar.l.size() <= 0) {
                        reb rebVar2 = aa9Var.e;
                        if (rebVar2.j && !rebVar2.i) {
                        }
                    }
                    reb rebVar3 = aa9Var.e;
                    int max = Math.max(1, (rebVar3 == null || (i = rebVar3.n) == 0) ? 3 : Math.min(3, i));
                    reb rebVar4 = aa9Var.e;
                    if (rebVar4 != null) {
                        ArrayList arrayList7 = rebVar4.l;
                        int size3 = arrayList7.size();
                        int i7 = 3;
                        int i8 = 0;
                        while (i8 < size3) {
                            Object obj6 = arrayList7.get(i8);
                            i8++;
                            TL_stars.SavedStarGift savedStarGift = (TL_stars.SavedStarGift) obj6;
                            zqc j = n75.j(savedStarGift, false, aa9Var.d);
                            j.h = aa9Var.h && (aa9Var.e != mxaVar.d || savedStarGift.pinned_to_top);
                            arrayList6.add(j);
                            i7--;
                            if (i7 == 0) {
                                i7 = 3;
                            }
                        }
                        f = 12.0f;
                        reb rebVar5 = aa9Var.e;
                        if (rebVar5.i || !rebVar5.j) {
                            int i9 = 0;
                            while (true) {
                                if (i9 < (i7 <= 0 ? 3 : i7)) {
                                    i9++;
                                    zqc q = zqc.q(i9, 34);
                                    q.v = 1;
                                    arrayList6.add(q);
                                }
                            }
                        }
                    } else {
                        f = 12.0f;
                    }
                    if (mxaVar.d == aa9Var.e) {
                        arrayList6.add(zqc.F(cm.M(20.0f)));
                        if (mxaVar.c == ztc.h(aa9Var.b).e()) {
                            int i10 = j6c.t6;
                            int u0 = j6c.u0(i10, f6cVar);
                            String M03 = on6.M0(2131746277, null);
                            int M = cm.M(24.0f);
                            int i11 = ba9.b;
                            zqc M2 = zqc.M(ba9.class);
                            M2.m = M03;
                            M2.A = 17;
                            M2.C = u0;
                            M2.B = 14.0f;
                            M2.i = M;
                            M2.k = 0;
                            M2.r = false;
                            M2.H = f6cVar;
                            M2.I = Integer.valueOf(i10);
                            arrayList6.add(M2);
                        }
                        arrayList6.add(zqc.F(cm.M(82.0f)));
                    } else if (!arrayList6.isEmpty()) {
                        arrayList6.add(zqc.F(cm.M(82.0f)));
                    }
                    if (!arrayList6.isEmpty()) {
                        arrayList6.add(0, zqc.F(cm.M(aa9Var.M ? 42.0f : f)));
                    }
                    if (aa9Var.f.getSpanCount() != max) {
                        cm.f3(new m99(aa9Var, max, c == true ? 1 : 0));
                    }
                    mxaVar.s();
                    mxaVar.post(new g99(mxaVar, (byte) 3));
                    break;
                }
                break;
            case 7:
                sb9 sb9Var = (sb9) obj3;
                Bitmap bitmap = (Bitmap) obj;
                Bitmap bitmap2 = (Bitmap) obj2;
                if (!sb9Var.W && !sb9Var.V) {
                    sb9Var.K = bitmap;
                    sb9Var.n.invalidate();
                    sb9Var.d();
                    sb9Var.I.c(bitmap2);
                    sb9Var.h.post(new ob9(sb9Var, c2 == true ? 1 : 0));
                    break;
                } else {
                    bitmap.recycle();
                    bitmap2.recycle();
                    break;
                }
                break;
            case 8:
                qe9 qe9Var = (qe9) obj3;
                TLRPC.ShareThemeBackdrops shareThemeBackdrops = (TLRPC.ShareThemeBackdrops) obj;
                ArrayList arrayList8 = qe9Var.e;
                qe9Var.c = false;
                if (shareThemeBackdrops instanceof TLRPC.TL_shareThemeBackdrops) {
                    TLRPC.TL_shareThemeBackdrops tL_shareThemeBackdrops = (TLRPC.TL_shareThemeBackdrops) shareThemeBackdrops;
                    qe9Var.b = tL_shareThemeBackdrops;
                    try {
                        SerializedData serializedData = new SerializedData(tL_shareThemeBackdrops.getObjectSize());
                        qe9Var.b.serializeToStream(serializedData);
                        ep7.s1(qe9Var.a).d4.edit().putString("qrBackdrops", Utilities.f(serializedData.toByteArray())).apply();
                        serializedData.cleanup();
                    } catch (Exception e) {
                        pj4.g(e, true);
                    }
                }
                qe9Var.d = shareThemeBackdrops != null;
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
            case 9:
                nr9 nr9Var = (nr9) obj3;
                ArrayList arrayList10 = (ArrayList) obj;
                qsc qscVar = nr9Var.f;
                or9 or9Var = nr9Var.w;
                ArrayList arrayList11 = or9Var.q1;
                iq0 iq0Var = nr9Var.h;
                if (iq0Var.getMeasuredHeight() <= 0) {
                    iq0Var.measure(View.MeasureSpec.makeMeasureSpec(cm.q.x, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(120.0f), TLObject.FLAG_31));
                }
                zqc F = zqc.F(iq0Var.getMeasuredHeight());
                F.d = -1;
                F.t = true;
                arrayList10.add(F);
                int measuredHeight = (int) ((iq0Var.getMeasuredHeight() / cm.p) + 0.0f);
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = nr9Var.b;
                if (tL_channels_sponsoredMessageReportResultChooseOption != null || nr9Var.c != null || nr9Var.d != null) {
                    if (tL_channels_sponsoredMessageReportResultChooseOption != null || nr9Var.c != null) {
                        Context context = nr9Var.getContext();
                        int i13 = j6c.F6;
                        int i14 = or9.u1;
                        qq5 qq5Var = new qq5(context, i13, 21, 0, 0, false, false, or9Var.K0);
                        TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption2 = nr9Var.b;
                        if (tL_channels_sponsoredMessageReportResultChooseOption2 != null) {
                            qq5Var.setText(tL_channels_sponsoredMessageReportResultChooseOption2.title);
                        } else {
                            TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = nr9Var.c;
                            if (tL_reportResultChooseOption != null) {
                                qq5Var.setText(tL_reportResultChooseOption.title);
                            }
                        }
                        m7c.h(j6c.b5, or9Var.K0, qq5Var);
                        zqc k = zqc.k(qq5Var);
                        k.d = -2;
                        arrayList10.add(k);
                        measuredHeight += 40;
                    }
                    if (nr9Var.b != null) {
                        for (int i15 = 0; i15 < nr9Var.b.options.size(); i15++) {
                            zqc zqcVar4 = new zqc(30);
                            zqcVar4.m = nr9Var.b.options.get(i15).text;
                            zqcVar4.k = R.drawable.msg_arrowright;
                            zqcVar4.d = i15;
                            arrayList10.add(zqcVar4);
                            measuredHeight += 50;
                        }
                    } else if (nr9Var.c != null) {
                        for (int i16 = 0; i16 < nr9Var.c.options.size(); i16++) {
                            zqc zqcVar5 = new zqc(30);
                            zqcVar5.m = nr9Var.c.options.get(i16).text;
                            zqcVar5.k = R.drawable.msg_arrowright;
                            zqcVar5.d = i16;
                            arrayList10.add(zqcVar5);
                            measuredHeight += 50;
                        }
                    } else if (nr9Var.d != null) {
                        if (nr9Var.n == null) {
                            Context context2 = nr9Var.getContext();
                            int i17 = or9.u1;
                            mr9 mr9Var = new mr9(nr9Var, context2, or9Var.K0);
                            nr9Var.n = mr9Var;
                            mr9Var.setShowLimitWhenNear(100);
                        }
                        nr9Var.n.d.setHint(on6.M0(nr9Var.d.optional ? 2131745840 : 2131745846, null));
                        zqc k2 = zqc.k(nr9Var.n);
                        k2.d = -3;
                        arrayList10.add(k2);
                        long j2 = or9Var.s1;
                        if (arrayList11 != null && !arrayList11.isEmpty()) {
                            arrayList10.add(zqc.E(on6.M0(arrayList11.size() > 1 ? 2131745842 : 2131745845, null)));
                        } else if (gl3.D(j2)) {
                            arrayList10.add(zqc.E(on6.M0(2131745841, null)));
                        } else if (dg2.V(ep7.s1(or9Var.a).M0(Long.valueOf(-j2)))) {
                            arrayList10.add(zqc.E(on6.M0(2131745844, null)));
                        } else {
                            arrayList10.add(zqc.E(on6.M0(2131745843, null)));
                        }
                        if (nr9Var.r == null) {
                            f71 f71Var = new f71(or9Var.K0, nr9Var.getContext(), true);
                            nr9Var.s = f71Var;
                            f71Var.i(on6.M0(2131745839, null), false, true);
                            FrameLayout frameLayout = new FrameLayout(nr9Var.getContext());
                            nr9Var.r = frameLayout;
                            m7c.h(j6c.b5, or9Var.K0, frameLayout);
                            nr9Var.r.addView(nr9Var.s, zdf.d(-1, 48.0f, v18.D1, 12.0f, 12.0f, 12.0f, 12.0f));
                            View view = new View(nr9Var.getContext());
                            m7c.h(j6c.X6, or9Var.K0, view);
                            nr9Var.r.addView(view, zdf.a(-1.0f, 1.0f / cm.p, 48));
                        }
                        nr9Var.s.setEnabled(nr9Var.d.optional || !TextUtils.isEmpty(nr9Var.n.getText()));
                        nr9Var.s.setOnClickListener(new b19(nr9Var, (byte) 11));
                        zqc k3 = zqc.k(nr9Var.r);
                        k3.d = -4;
                        arrayList10.add(k3);
                        measuredHeight += v18.w1;
                    }
                    ((zqc) y40.g(1, arrayList10)).j = true;
                    if (or9Var.n1 && nr9Var.a == 0) {
                        FrameLayout frameLayout2 = new FrameLayout(nr9Var.getContext());
                        Drawable mutate = nr9Var.getContext().getResources().getDrawable(R.drawable.greydivider).mutate();
                        m7c.x(frameLayout2, mutate, j6c.V6, or9Var.K0, PorterDuff.Mode.MULTIPLY);
                        ColorDrawable colorDrawable = new ColorDrawable(-1);
                        m7c.x(frameLayout2, colorDrawable, j6c.U6, or9Var.K0, PorterDuff.Mode.SRC_IN);
                        pq2 pq2Var = new pq2(colorDrawable, mutate, 0, 0);
                        pq2Var.x = true;
                        frameLayout2.setBackground(pq2Var);
                        mi6 mi6Var = new mi6(nr9Var.getContext(), null);
                        mi6Var.setTextSize(1, 14.0f);
                        mi6Var.setText(cm.K2(on6.M0(2131745837, null), or9Var.K0, null));
                        m7c.X(mi6Var, j6c.u6, or9Var.K0);
                        mi6Var.setGravity(17);
                        frameLayout2.addView(mi6Var, zdf.d(-1, -2.0f, 17, 16.0f, 16.0f, 16.0f, 16.0f));
                        zqc k4 = zqc.k(frameLayout2);
                        k4.d = -3;
                        arrayList10.add(k4);
                        measuredHeight += 46;
                    }
                }
                if (qscVar != null) {
                    int i18 = or9.u1;
                    if (or9Var.b.getMeasuredHeight() - cm.m < cm.M(measuredHeight)) {
                        qscVar.j3.j1(false);
                        break;
                    } else {
                        Collections.reverse(arrayList10);
                        qscVar.j3.j1(true);
                        break;
                    }
                }
                break;
            case 10:
                ((it9) obj3).m0((ArrayList) obj);
                break;
            case 11:
                ht9 ht9Var = (ht9) obj3;
                ArrayList arrayList12 = (ArrayList) obj;
                gt9 gt9Var = ht9Var.S1;
                if (gt9Var != null) {
                    reb rebVar6 = gt9Var.b;
                    ys9 ys9Var = gt9Var.c;
                    if (rebVar6 != null && ys9Var != null) {
                        int currentTime = ConnectionsManager.getInstance(ht9Var.a).getCurrentTime();
                        arrayList12.add(zqc.u(-1, on6.M0(2131749680, null)));
                        ArrayList arrayList13 = rebVar6.l;
                        int size5 = arrayList13.size();
                        int i19 = 0;
                        int i20 = 0;
                        boolean z = true;
                        while (i19 < size5) {
                            Object obj8 = arrayList13.get(i19);
                            i19++;
                            TL_stars.SavedStarGift savedStarGift2 = (TL_stars.SavedStarGift) obj8;
                            if (!ht9Var.e2.contains(Long.valueOf(savedStarGift2.gift.id)) && !j88.p(savedStarGift2.gift)) {
                                boolean z2 = savedStarGift2.can_craft_at <= currentTime;
                                zqc i21 = n75.i(0, savedStarGift2.gift, false, true, false, false, true);
                                i21.g = z2;
                                arrayList12.add(i21);
                                i20++;
                                z = false;
                            }
                        }
                        if (rebVar6.i || !rebVar6.j) {
                            int i22 = i20 % 3;
                            int i23 = 6 - i22;
                            for (int i24 = 0; i24 < i23; i24++) {
                                zqc q2 = zqc.q((i24 - i22) + 1, 35);
                                q2.v = 1;
                                arrayList12.add(q2);
                            }
                        } else if (z) {
                            arrayList12.add(zqc.g(on6.M0(2131749679, null)));
                        }
                        if (ys9Var.f > 0 || ht9Var.h2) {
                            ht9Var.h2 = true;
                            String M04 = on6.M0(2131749682, null);
                            zqc zqcVar6 = new zqc(42);
                            zqcVar6.d = -2;
                            zqcVar6.p = M04;
                            arrayList12.add(zqcVar6);
                            HorizontalScrollView horizontalScrollView = ht9Var.T1;
                            if (horizontalScrollView != null) {
                                arrayList12.add(zqc.j(-3, horizontalScrollView));
                            }
                            ArrayList arrayList14 = ys9Var.e;
                            int size6 = arrayList14.size();
                            int i25 = 0;
                            while (i25 < size6) {
                                Object obj9 = arrayList14.get(i25);
                                i25++;
                                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) obj9;
                                if (!tL_starGiftUnique.my_sale) {
                                    arrayList12.add(n75.i(0, tL_starGiftUnique, false, true, false, true, true));
                                }
                            }
                            if (ys9Var.z || !ys9Var.A) {
                                zqc q3 = zqc.q(10, 35);
                                q3.v = 1;
                                arrayList12.add(q3);
                                zqc q4 = zqc.q(11, 35);
                                q4.v = 1;
                                arrayList12.add(q4);
                                zqc q5 = zqc.q(12, 35);
                                q5.v = 1;
                                arrayList12.add(q5);
                                zqc q6 = zqc.q(13, 35);
                                q6.v = 1;
                                arrayList12.add(q6);
                                zqc q7 = zqc.q(14, 35);
                                q7.v = 1;
                                arrayList12.add(q7);
                                zqc q8 = zqc.q(15, 35);
                                q8.v = 1;
                                arrayList12.add(q8);
                                break;
                            }
                        }
                    }
                }
                break;
            case 12:
                ((ArrayList) obj).add(zqc.k(((bp5) obj3).S1));
                break;
            case 13:
                ru9 ru9Var = (ru9) obj3;
                ArrayList arrayList15 = (ArrayList) obj;
                arrayList15.add(zqc.j(1, ru9Var.U1));
                arrayList15.add(zqc.j(3, ru9Var.X1));
                if (ru9Var.c2 != null) {
                    arrayList15.add(zqc.j(2, ru9Var.V1));
                    break;
                }
                break;
            case 14:
                ky9.R3((ky9[]) obj3, (ArrayList) obj, (ksc) obj2);
                break;
            case 15:
                ky9 ky9Var = (ky9) obj3;
                ((Integer) obj).getClass();
                ArrayList arrayList16 = (ArrayList) obj2;
                ArrayList arrayList17 = ky9Var.x3;
                ArrayList arrayList18 = new ArrayList(arrayList16.size());
                int size7 = arrayList16.size();
                int i26 = 0;
                while (i26 < size7) {
                    Object obj10 = arrayList16.get(i26);
                    i26++;
                    Object obj11 = ((zqc) obj10).H;
                    if (obj11 instanceof mm0) {
                        arrayList18.add((mm0) obj11);
                    }
                }
                if (arrayList18.size() >= 2) {
                    ArrayList arrayList19 = new ArrayList();
                    int size8 = arrayList18.size();
                    int i27 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    int i28 = 0;
                    int i29 = 0;
                    while (i29 < size8) {
                        Object obj12 = arrayList18.get(i29);
                        i29++;
                        mm0 mm0Var = (mm0) obj12;
                        int indexOf = arrayList17.indexOf(mm0Var);
                        if (indexOf < 0) {
                            break;
                        } else {
                            int i30 = indexOf + 1;
                            if (ky9.A3(mm0Var) && !((TL_iv.pageBlockDetails) mm0Var.b).open) {
                                int T3 = ky9Var.T3(indexOf);
                                i30 = T3 >= arrayList17.size() ? arrayList17.size() : T3 + 1;
                            }
                            arrayList19.add(new ArrayList(arrayList17.subList(indexOf, i30)));
                            i27 = Math.min(i27, indexOf);
                            i3 = Math.max(i3, i30);
                            i28 += i30 - indexOf;
                        }
                    }
                    if (i28 == i3 - i27) {
                        ArrayList arrayList20 = new ArrayList(i28);
                        int size9 = arrayList19.size();
                        int i31 = 0;
                        while (i31 < size9) {
                            Object obj13 = arrayList19.get(i31);
                            i31++;
                            arrayList20.addAll((ArrayList) obj13);
                        }
                        for (int i32 = 0; i32 < arrayList20.size(); i32++) {
                            if (arrayList17.get(i27 + i32) != arrayList20.get(i32)) {
                                xw9 xw9Var2 = ky9Var.V3;
                                if (xw9Var2 != null) {
                                    xw9Var2.d();
                                }
                                for (int i33 = 0; i33 < arrayList20.size(); i33++) {
                                    arrayList17.set(i27 + i33, (mm0) arrayList20.get(i33));
                                }
                                mm0 mm0Var2 = ky9Var.e4;
                                ArrayList arrayList21 = ky9.E4;
                                if (mm0Var2 != null) {
                                    ArrayList arrayList22 = mm0Var2.k;
                                    int indexOf2 = arrayList17.indexOf(mm0Var2);
                                    if (indexOf2 >= 0) {
                                        ArrayList arrayList23 = indexOf2 > 0 ? ((mm0) arrayList17.get(indexOf2 - 1)).k : arrayList21;
                                        int i34 = indexOf2 + 1;
                                        if (i34 < arrayList17.size()) {
                                            arrayList21 = ((mm0) arrayList17.get(i34)).k;
                                        }
                                        if (arrayList23.size() < arrayList21.size()) {
                                            arrayList23 = arrayList21;
                                        }
                                        if (!arrayList22.equals(arrayList23)) {
                                            arrayList22.clear();
                                            arrayList22.addAll(arrayList23);
                                            objArr = true;
                                            boolean A2 = ky9Var.A2();
                                            i2 = 0;
                                            while (i2 < arrayList17.size()) {
                                                mm0 mm0Var3 = (mm0) arrayList17.get(i2);
                                                if (!mm0Var3.i && !ky9.A3(mm0Var3)) {
                                                    mm0 mm0Var4 = i2 > 0 ? (mm0) arrayList17.get(i2 - 1) : null;
                                                    int max2 = mm0Var4 != null ? Math.max(0, mm0Var4.c) : 0;
                                                    if (ky9.H3(mm0Var3.b)) {
                                                        mm0Var3.c = max2;
                                                        if (max2 > 0) {
                                                            mm0Var3.d = mm0Var4.d > 0 ? 1 : 0;
                                                            mm0Var3.e = false;
                                                            mm0Var3.f = false;
                                                        }
                                                    } else {
                                                        int i35 = mm0Var3.c;
                                                        max2++;
                                                        if (i35 > max2) {
                                                            mm0Var3.c = max2;
                                                        } else {
                                                            max2 = i35;
                                                        }
                                                    }
                                                    if (max2 <= 0) {
                                                        mm0Var3.c = 0;
                                                        mm0Var3.d = 0;
                                                        mm0Var3.e = false;
                                                        mm0Var3.f = false;
                                                    }
                                                }
                                                i2++;
                                            }
                                            ky9Var.A4();
                                            ky9Var.c2();
                                            if (!objArr == true || A2) {
                                                ky9Var.k3.O(true);
                                                ky9Var.G4();
                                            } else {
                                                ky9Var.G4();
                                            }
                                            xw9Var = ky9Var.V3;
                                            if (xw9Var == null) {
                                                xw9Var.h();
                                                break;
                                            }
                                        }
                                    }
                                }
                                objArr = false;
                                boolean A22 = ky9Var.A2();
                                i2 = 0;
                                while (i2 < arrayList17.size()) {
                                }
                                ky9Var.A4();
                                ky9Var.c2();
                                if (objArr == true) {
                                }
                                ky9Var.k3.O(true);
                                ky9Var.G4();
                                xw9Var = ky9Var.V3;
                                if (xw9Var == null) {
                                }
                            }
                        }
                        break;
                    }
                }
                break;
            case 16:
                cba cbaVar = (cba) obj3;
                cbaVar.c = (Bitmap) obj;
                Paint paint = new Paint(1);
                cbaVar.e = paint;
                Bitmap bitmap3 = cbaVar.c;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap3, tileMode, tileMode);
                cbaVar.d = bitmapShader;
                paint.setShader(bitmapShader);
                cbaVar.f = new Matrix();
                x95 x95Var2 = cbaVar.h;
                x95Var2.c((Bitmap) obj2);
                um0.d(x95Var2, cbaVar.s);
                ViewGroup viewGroup = cbaVar.H;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                    break;
                }
                break;
            case 17:
                ((ArrayList) obj).add(zqc.k(((bp5) obj3).S1));
                break;
            case 18:
                b(obj, obj2);
                break;
            case 19:
                c(obj, obj2);
                break;
            case 20:
                d(obj, obj2);
                break;
            case 21:
                e(obj, obj2);
                break;
            case 22:
                noa noaVar = (noa) obj3;
                TLRPC.Updates updates = (TLRPC.Updates) obj;
                if (updates != null) {
                    noaVar.getMessagesController().Z3(updates, false);
                    break;
                }
                break;
            case 23:
                ((ata) obj3).i0((ArrayList) obj);
                break;
            case 24:
                f8b f8bVar = (f8b) obj3;
                ArrayList arrayList24 = (ArrayList) obj;
                LinearLayout linearLayout = f8bVar.S1;
                if (linearLayout != null) {
                    arrayList24.add(zqc.k(linearLayout));
                }
                LinearLayout linearLayout2 = f8bVar.T1;
                if (linearLayout2 != null) {
                    arrayList24.add(zqc.k(linearLayout2));
                    break;
                }
                break;
            case 25:
                f(obj, obj2);
                break;
            case 26:
                ((fhb) obj3).N0((ArrayList) obj, (ksc) obj2);
                break;
            case 27:
                g(obj, obj2);
                break;
            case 28:
                h(obj, obj2);
                break;
            default:
                vgb vgbVar = (vgb) obj3;
                ArrayList arrayList25 = (ArrayList) obj;
                arrayList25.add(zqc.v(on6.M0(2131743734, null)));
                ArrayList w = afb.v(vgbVar.a, false).w();
                if (w == null || w.isEmpty()) {
                    arrayList25.add(zqc.p(31));
                    arrayList25.add(zqc.p(31));
                    arrayList25.add(zqc.p(31));
                    arrayList25.add(zqc.p(31));
                    arrayList25.add(zqc.p(31));
                } else {
                    int i36 = 0;
                    int i37 = 1;
                    for (int i38 = 0; i38 < w.size(); i38++) {
                        TL_stars.TL_starsTopupOption tL_starsTopupOption = (TL_stars.TL_starsTopupOption) w.get(i38);
                        if (!tL_starsTopupOption.extended || vgbVar.T1) {
                            arrayList25.add(rgb.i(i38, i37, tL_starsTopupOption));
                            i37++;
                        } else {
                            i36++;
                        }
                    }
                    boolean z3 = vgbVar.T1;
                    if (!z3 && i36 > 0) {
                        String M05 = on6.M0(z3 ? 2131747451 : 2131747442, null);
                        boolean z4 = !vgbVar.T1;
                        int i39 = ngb.b;
                        zqc M3 = zqc.M(ngb.class);
                        M3.d = -1;
                        M3.m = M05;
                        M3.f = z4;
                        M3.r = true;
                        arrayList25.add(M3);
                    }
                }
                arrayList25.add(zqc.k(vgbVar.R1));
                break;
        }
    }
}
