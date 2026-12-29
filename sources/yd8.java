// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yd8 extends bh9 {
    public final /* synthetic */ Context c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ fe8 e;

    /* JADX WARN: Multi-variable type inference failed */
    public yd8(fe8 fe8Var, Context context, int i) {
        this.e = fe8Var;
        this.c = context;
        this.d = i;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        int i = ci9Var.f;
        return i == 3 || i == 6 || i == 8 || i == 12;
    }

    @Override // gh9
    public final int b() {
        return this.e.o0;
    }

    @Override // gh9
    public final int d(int i) {
        fe8 fe8Var = this.e;
        if (i == fe8Var.V || i == fe8Var.k0 || i == fe8Var.a0 || i == fe8Var.d0) {
            return 2;
        }
        if (i == fe8Var.U) {
            return 1;
        }
        if (i == fe8Var.W) {
            return 3;
        }
        if (i == fe8Var.b0) {
            return 5;
        }
        if (i == fe8Var.c0) {
            return 6;
        }
        if (i == fe8Var.l0) {
            return 10;
        }
        if (i == fe8Var.m0) {
            return 11;
        }
        if (i == fe8Var.e0) {
            return 7;
        }
        if (i >= fe8Var.f0 && i < fe8Var.g0) {
            return fe8Var.O == null ? 8 : 12;
        }
        if (i < fe8Var.h0 || i >= fe8Var.i0) {
            return (i == fe8Var.o0 - 1 || i == fe8Var.n0) ? 4 : 2;
        }
        return 9;
    }

    @Override // gh9
    public final void t(ci9 ci9Var, int i) {
        String M0;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        int i2;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        View view = ci9Var.a;
        fe8 fe8Var = this.e;
        HashMap hashMap = fe8Var.Q;
        ArrayList arrayList = fe8Var.p0;
        ne8 ne8Var = fe8Var.t0;
        ArrayList arrayList2 = fe8Var.P;
        int d = d(i);
        boolean z = this.d;
        int i3 = 1;
        r11 = true;
        boolean z2 = true;
        byte b = 0;
        switch (d) {
            case 1:
                ane.h(yle.X5, ne8Var.getResourceProvider(), view);
                ((ie8) view).updateColors();
                break;
            case 2:
                fje fjeVar = (fje) view;
                fjeVar.setFixedSize(0);
                if (i != fe8Var.V) {
                    if (i != fe8Var.d0) {
                        if (i == fe8Var.k0) {
                            fjeVar.setText(fj6.M0(2131743155, null));
                            break;
                        }
                    } else {
                        fjeVar.setText("");
                        fjeVar.setFixedSize(12);
                        break;
                    }
                } else {
                    if (z) {
                        M0 = fj6.M0(ne8Var.a ? 2131752367 : 2131743167, null);
                    } else {
                        M0 = fj6.M0(ne8Var.a ? 2131752251 : 2131743149, null);
                    }
                    fjeVar.setText(nm.I2(nm.S2(M0, -1, 0, new f18(this, z ? 1 : 0), null), true));
                    break;
                }
                break;
            case 3:
                ((ee8) view).updateColors();
                break;
            case 6:
                pie pieVar = (pie) view;
                pieVar.updateColors();
                ane.h(yle.X5, ne8Var.getResourceProvider(), pieVar);
                pieVar.updateColors();
                if (i == fe8Var.c0) {
                    pieVar.k(fj6.M0(ne8Var.a ? 2131752253 : 2131743152, null), false);
                    break;
                }
                break;
            case 7:
                bm5 bm5Var = (bm5) view;
                if (i == fe8Var.e0) {
                    bm5Var.c(fj6.M0(2131743156, null), false);
                }
                ane.h(yle.X5, ne8Var.getResourceProvider(), bm5Var);
                break;
            case 8:
                td8 td8Var = (td8) view;
                int i4 = i - fe8Var.f0;
                if (i4 >= 0 && i4 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(i4);
                    td8Var.a(i4, tL_starGiftUnique);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = fe8Var.r;
                    td8Var.b((tL_emojiStatusCollectible != null && tL_emojiStatusCollectible.collectible_id == tL_starGiftUnique.id) || ((tL_peerColorCollectible = fe8Var.s) != null && tL_peerColorCollectible.collectible_id == tL_starGiftUnique.id), false);
                    td8Var.d.invalidate();
                    break;
                }
                break;
            case 10:
                fe8Var.J = view;
                me8 me8Var = fe8Var.I;
                arrayList2.clear();
                hashMap.clear();
                i2 = ((e) ne8Var).currentAccount;
                ArrayList arrayList3 = h7b.v(i2, false).I;
                arrayList2.add(fj6.M0(2131749812, null));
                int i5 = 0;
                int i6 = 0;
                while (i5 < arrayList3.size()) {
                    TL_stars.StarGift starGift = (TL_stars.StarGift) arrayList3.get(i5);
                    if ((!z || (z == i3 && starGift.peer_color_available)) && starGift.availability_resale > 0) {
                        if (fe8Var.O == starGift) {
                            i6 = arrayList2.size();
                        }
                        hashMap.put(Integer.valueOf(arrayList2.size()), starGift);
                        TextPaint textPaint = new TextPaint(i3);
                        textPaint.setTextSize(nm.M(14.0f));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("x ");
                        nn nnVar = new nn(starGift.getDocument(), textPaint.getFontMetricsInt());
                        nnVar.size = nm.M(14.0f);
                        spannableStringBuilder.setSpan(nnVar, 0, 1, 33);
                        spannableStringBuilder.append(starGift.title);
                        arrayList2.add(spannableStringBuilder);
                    }
                    i5++;
                    i3 = 1;
                }
                xd8 xd8Var = new xd8(this, b);
                ArrayList arrayList4 = me8Var.f;
                boolean z3 = me8Var.O == 0;
                me8Var.O = 0;
                me8Var.h = xd8Var;
                arrayList4.clear();
                arrayList4.addAll(arrayList2);
                me8Var.c.f();
                me8Var.a(i6, z3);
                fe8Var.l(me8Var);
                view.post(new vd8(fe8Var, (byte) 2));
                break;
            case 11:
                ((de8) view).updateColors();
                break;
            case 12:
                q45 q45Var = (q45) view;
                int i7 = i - fe8Var.f0;
                if (fe8Var.N != null && i7 >= 0 && i7 < arrayList.size()) {
                    TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(i7);
                    q45Var.h(tL_starGiftUnique2, false, false, false, true, false);
                    TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = fe8Var.r;
                    if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible2 = fe8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique2.id)) {
                        z2 = false;
                    }
                    q45Var.f(z2, false);
                    break;
                }
                break;
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        int i2;
        ule uleVar;
        View view;
        ule uleVar2;
        ule uleVar3;
        ule uleVar4;
        int i3;
        ule uleVar5;
        fe8 fe8Var = this.e;
        ne8 ne8Var = fe8Var.t0;
        byte b = 1;
        switch (i) {
            case 1:
                Context context = fe8Var.getContext();
                i2 = ((e) ne8Var).currentAccount;
                uleVar = ((e) ne8Var).resourceProvider;
                ie8 ie8Var = new ie8(this.d ? 1 : 0, i2, uleVar, context);
                fe8Var.f = ie8Var;
                ane.h(yle.X5, ne8Var.getResourceProvider(), ie8Var);
                ie8Var.a(fe8Var.h, false);
                ie8Var.setOnColorClick(new xd8(this, b));
                view = ie8Var;
                break;
            case 2:
            default:
                view = new fje(fe8Var.getContext(), ne8Var.getResourceProvider());
                break;
            case 3:
                ee8 ee8Var = new ee8(fe8Var, fe8Var.getContext());
                fe8Var.H = ee8Var;
                ee8Var.b(false);
                view = ee8Var;
                break;
            case 4:
                View h82Var = new h82(fe8Var.getContext(), (byte) 19);
                h82Var.setTag(-33024);
                view = h82Var;
                break;
            case 5:
                View view2 = new View(fe8Var.getContext());
                view2.setTag(-33024);
                view = view2;
                break;
            case 6:
                View pieVar = new pie(fe8Var.getContext(), ne8Var.getResourceProvider());
                ane.h(yle.X5, ne8Var.getResourceProvider(), pieVar);
                view = pieVar;
                break;
            case 7:
                Context context2 = fe8Var.getContext();
                uleVar2 = ((e) ne8Var).resourceProvider;
                View bm5Var = new bm5(context2, uleVar2);
                ane.h(yle.X5, ne8Var.getResourceProvider(), bm5Var);
                view = bm5Var;
                break;
            case 8:
                Context context3 = fe8Var.getContext();
                uleVar3 = ((e) ne8Var).resourceProvider;
                View td8Var = new td8(uleVar3, context3, false);
                td8Var.setTag(-33024);
                view = td8Var;
                break;
            case 9:
                Context context4 = this.c;
                uleVar4 = ((e) ne8Var).resourceProvider;
                lp4 lp4Var = new lp4(context4, uleVar4);
                lp4Var.setIsSingleCell(true);
                lp4Var.setViewType(35);
                lp4Var.setTag(-33024);
                view = lp4Var;
                break;
            case 10:
                View h82Var2 = new h82(fe8Var.getContext(), (byte) 20);
                h82Var2.setTag(-33024);
                view = h82Var2;
                break;
            case 11:
                view = new de8(fe8Var, fe8Var.getContext());
                break;
            case 12:
                Context context5 = fe8Var.getContext();
                i3 = ((e) ne8Var).currentAccount;
                uleVar5 = ((e) ne8Var).resourceProvider;
                View q45Var = new q45(i3, uleVar5, context5);
                q45Var.setTag(-33024);
                view = q45Var;
                break;
        }
        return new mg9(view);
    }

    @Override // gh9
    public final void y(ci9 ci9Var) {
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible;
        TLRPC.TL_peerColorCollectible tL_peerColorCollectible2;
        fe8 fe8Var = this.e;
        ArrayList arrayList = fe8Var.p0;
        int i = ci9Var.f;
        View view = ci9Var.a;
        if (i == 10) {
            fe8Var.J = view;
            view.post(new vd8(fe8Var, (byte) 2));
            return;
        }
        boolean z = true;
        if (i == 8) {
            td8 td8Var = (td8) view;
            int b = ci9Var.b() - fe8Var.f0;
            if (b < 0 || b >= arrayList.size()) {
                return;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList.get(b);
            td8Var.a(b, tL_starGiftUnique);
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible = fe8Var.r;
            if ((tL_emojiStatusCollectible == null || tL_emojiStatusCollectible.collectible_id != tL_starGiftUnique.id) && ((tL_peerColorCollectible2 = fe8Var.s) == null || tL_peerColorCollectible2.collectible_id != tL_starGiftUnique.id)) {
                z = false;
            }
            td8Var.b(z, false);
            return;
        }
        if (i == 12) {
            q45 q45Var = (q45) view;
            int b2 = ci9Var.b() - fe8Var.f0;
            if (fe8Var.N == null || b2 < 0 || b2 >= arrayList.size()) {
                return;
            }
            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) arrayList.get(b2);
            q45Var.h(tL_starGiftUnique2, false, false, false, true, false);
            TLRPC.TL_emojiStatusCollectible tL_emojiStatusCollectible2 = fe8Var.r;
            if ((tL_emojiStatusCollectible2 == null || tL_emojiStatusCollectible2.collectible_id != tL_starGiftUnique2.id) && ((tL_peerColorCollectible = fe8Var.s) == null || tL_peerColorCollectible.collectible_id != tL_starGiftUnique2.id)) {
                z = false;
            }
            q45Var.f(z, false);
        }
    }
}
