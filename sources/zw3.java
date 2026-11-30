// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class zw3 extends xa9 {
    public final TLRPC.TL_inputStickerSetShortName F;
    public TLRPC.TL_messages_stickerSet G;
    public TLRPC.TL_messages_stickerSet H;
    public String I;
    public String J;
    public String[] K;
    public int L;
    public final /* synthetic */ ax3 O;
    public int c;
    public boolean x;
    public final HashMap d = new HashMap();
    public final HashMap e = new HashMap();
    public final HashMap f = new HashMap();
    public final ArrayList h = new ArrayList();
    public final ArrayList n = new ArrayList();
    public final ArrayList r = new ArrayList();
    public final ArrayList s = new ArrayList();
    public final ArrayList w = new ArrayList();
    public int y = 0;
    public final SparseIntArray E = new SparseIntArray();
    public final HashSet M = new HashSet();
    public final xw3 N = new xw3((Object) this, (byte) 0);

    public zw3(ax3 ax3Var) {
        this.O = ax3Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.F = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x02e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(String str) {
        ww3 ww3Var;
        ax3 ax3Var;
        TLRPC.TL_messages_stickerSet n0;
        int i;
        ax3 ax3Var2;
        ww3 ww3Var2;
        lx3 lx3Var;
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        ArrayList arrayList2;
        int i2;
        ww3 ww3Var3;
        ArrayList arrayList3;
        SparseIntArray sparseIntArray;
        this.I = str;
        ax3 ax3Var3 = this.O;
        ww3 ww3Var4 = ax3Var3.e;
        lx3 lx3Var2 = ax3Var3.s;
        xw3 xw3Var = this.N;
        int i3 = 1;
        if (str != null) {
            ax3Var3.f.c(true);
            ww3Var4.n(false);
            hl.r(xw3Var);
            hl.e3(xw3Var, 100L);
            return;
        }
        ww3Var4.n(true);
        hl.r(xw3Var);
        int i4 = lx3.C1;
        qu6 d0 = qu6.d0(lx3Var2.a);
        this.y = 0;
        ArrayList arrayList4 = this.s;
        arrayList4.clear();
        this.w.clear();
        SparseIntArray sparseIntArray2 = this.E;
        sparseIntArray2.clear();
        ArrayList arrayList5 = this.n;
        arrayList5.clear();
        ArrayList arrayList6 = this.h;
        arrayList6.clear();
        HashMap hashMap = this.f;
        hashMap.clear();
        this.y++;
        boolean z = false;
        arrayList4.add(null);
        ArrayList arrayList7 = this.r;
        arrayList7.clear();
        if (ax3Var3.a == 1) {
            if (lx3Var2.A1 != null && (lx3Var2.F0(0) || lx3Var2.F0(1) || lx3Var2.F0(2) || lx3Var2.F0(3) || lx3Var2.F0(4))) {
                arrayList4.add(lx3Var2.n1);
                this.y++;
            }
            ArrayList<TLRPC.Document> j0 = d0.j0(2, false);
            if (!j0.isEmpty()) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = this.G;
                if (tL_messages_stickerSet2 == null) {
                    tL_messages_stickerSet2 = new TLRPC.TL_messages_stickerSet();
                    this.G = tL_messages_stickerSet2;
                }
                tL_messages_stickerSet2.documents = j0;
                tL_messages_stickerSet2.set = new TLRPC.TL_stickerSet();
                this.G.set.title = xd6.M0(2131750798, null);
                arrayList5.add(this.G);
            }
            ArrayList<TLRPC.Document> j02 = d0.j0(0, false);
            if (!j02.isEmpty()) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = this.H;
                if (tL_messages_stickerSet3 == null) {
                    tL_messages_stickerSet3 = new TLRPC.TL_messages_stickerSet();
                    this.H = tL_messages_stickerSet3;
                }
                tL_messages_stickerSet3.documents = j02;
                if (lx3Var2.z1 != null) {
                    j02.add(0, lx3Var2.o1);
                }
                this.H.set = new TLRPC.TL_stickerSet();
                this.H.set.title = xd6.M0(2131746083, null);
                arrayList5.add(this.H);
            }
        }
        arrayList5.addAll(d0.t0(ax3Var3.a == 0 ? 5 : 0));
        int i5 = 0;
        while (i5 < arrayList5.size()) {
            TLRPC.TL_messages_stickerSet tL_messages_stickerSet4 = (TLRPC.TL_messages_stickerSet) arrayList5.get(i5);
            sparseIntArray2.put(this.y, i5);
            arrayList4.add(z);
            this.y += i3;
            arrayList4.addAll(tL_messages_stickerSet4.documents);
            this.y = tL_messages_stickerSet4.documents.size() + this.y;
            String str2 = tL_messages_stickerSet4 == this.H ? "recent" : tL_messages_stickerSet4 == this.G ? "fav" : tL_messages_stickerSet4;
            int i6 = 0;
            while (i6 < tL_messages_stickerSet4.documents.size()) {
                hashMap.put(Long.valueOf(tL_messages_stickerSet4.documents.get(i6).id), str2);
                i6++;
                sparseIntArray2 = sparseIntArray2;
            }
            SparseIntArray sparseIntArray3 = sparseIntArray2;
            o14 o14Var = new o14();
            o14Var.c = tL_messages_stickerSet4.documents;
            o14Var.b = tL_messages_stickerSet4.set;
            o14Var.f = true;
            o14Var.g = false;
            o14Var.h = true;
            o14Var.e = true;
            if (tL_messages_stickerSet4 == this.G) {
                o14Var.j = R.drawable.emoji_tabs_faves;
            } else if (tL_messages_stickerSet4 == this.H) {
                o14Var.j = R.drawable.msg_emoji_recent;
            }
            arrayList7.add(o14Var);
            arrayList6.add(tL_messages_stickerSet4);
            i5++;
            sparseIntArray2 = sparseIntArray3;
            i3 = 1;
            z = false;
        }
        SparseIntArray sparseIntArray4 = sparseIntArray2;
        if (ax3Var3.a == 0) {
            ArrayList arrayList8 = d0.t0[1];
            if (arrayList8 != null) {
                int i7 = 0;
                while (i7 < arrayList8.size()) {
                    TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList8.get(i7);
                    if (!(stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered)) {
                        if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet5 = new TLRPC.TL_messages_stickerSet();
                            TLRPC.StickerSet stickerSet = stickerSetCovered.set;
                            tL_messages_stickerSet5.set = stickerSet;
                            tL_messages_stickerSet5.documents = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                            ArrayList arrayList9 = arrayList8;
                            i = i7;
                            Long valueOf = Long.valueOf(stickerSet.id);
                            HashMap hashMap2 = this.e;
                            ArrayList<TLRPC.TL_stickerPack> arrayList10 = (ArrayList) hashMap2.get(valueOf);
                            tL_messages_stickerSet5.packs = arrayList10;
                            if (arrayList10 == null) {
                                HashMap hashMap3 = new HashMap();
                                lx3Var = lx3Var2;
                                int i8 = 0;
                                while (i8 < tL_messages_stickerSet5.documents.size()) {
                                    TLRPC.Document document = tL_messages_stickerSet5.documents.get(i8);
                                    if (document == null) {
                                        ww3Var3 = ww3Var4;
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                    } else {
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                        ArrayList j = bw3.j(a77.V(document, null, null), null);
                                        ww3Var3 = ww3Var4;
                                        int i9 = 0;
                                        while (i9 < j.size()) {
                                            String charSequence = ((zv3) j.get(i9)).c.toString();
                                            ArrayList arrayList11 = (ArrayList) hashMap3.get(charSequence);
                                            ArrayList arrayList12 = j;
                                            if (arrayList11 == null) {
                                                arrayList3 = new ArrayList();
                                                hashMap3.put(charSequence, arrayList3);
                                            } else {
                                                arrayList3 = arrayList11;
                                            }
                                            ax3 ax3Var4 = ax3Var3;
                                            i9 = rse.c(i9, 1, document.id, arrayList3);
                                            ax3Var3 = ax3Var4;
                                            j = arrayList12;
                                            document = document;
                                        }
                                    }
                                    i8 = i2 + 1;
                                    arrayList9 = arrayList2;
                                    ww3Var4 = ww3Var3;
                                    ax3Var3 = ax3Var3;
                                }
                                ax3Var2 = ax3Var3;
                                ww3Var2 = ww3Var4;
                                arrayList = arrayList9;
                                tL_messages_stickerSet5.packs = new ArrayList<>();
                                for (Map.Entry entry : hashMap3.entrySet()) {
                                    TLRPC.TL_stickerPack tL_stickerPack = new TLRPC.TL_stickerPack();
                                    tL_stickerPack.emoticon = (String) entry.getKey();
                                    tL_stickerPack.documents = (ArrayList) entry.getValue();
                                    tL_messages_stickerSet5.packs.add(tL_stickerPack);
                                }
                                hashMap2.put(Long.valueOf(tL_messages_stickerSet5.set.id), tL_messages_stickerSet5.packs);
                            } else {
                                ax3Var2 = ax3Var3;
                                ww3Var2 = ww3Var4;
                                lx3Var = lx3Var2;
                                arrayList = arrayList9;
                            }
                            tL_messages_stickerSet = tL_messages_stickerSet5;
                            if (tL_messages_stickerSet.set != null) {
                            }
                            sparseIntArray = sparseIntArray4;
                            break;
                            break;
                        }
                        ax3Var2 = ax3Var3;
                        ww3Var2 = ww3Var4;
                        lx3Var = lx3Var2;
                        arrayList = arrayList8;
                        i = i7;
                        sparseIntArray = sparseIntArray4;
                        break;
                        break;
                    }
                    tL_messages_stickerSet = qu6.d0(lx3Var2.a).n0(qu6.b0(stickerSetCovered.set), false);
                    if (tL_messages_stickerSet != null) {
                        ax3Var2 = ax3Var3;
                        ww3Var2 = ww3Var4;
                        lx3Var = lx3Var2;
                        arrayList = arrayList8;
                        i = i7;
                        if (tL_messages_stickerSet.set != null) {
                            for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                                TLRPC.StickerSet stickerSet2 = ((o14) arrayList7.get(i10)).b;
                                if (stickerSet2 == null || stickerSet2.id != tL_messages_stickerSet.set.id) {
                                }
                            }
                            arrayList5.add(tL_messages_stickerSet);
                            arrayList6.add(tL_messages_stickerSet);
                            sparseIntArray = sparseIntArray4;
                            sparseIntArray.put(this.y, i5);
                            i5++;
                            arrayList4.add(null);
                            this.y++;
                            arrayList4.addAll(tL_messages_stickerSet.documents);
                            this.y = tL_messages_stickerSet.documents.size() + this.y;
                            for (int i11 = 0; i11 < tL_messages_stickerSet.documents.size(); i11++) {
                                hashMap.put(Long.valueOf(tL_messages_stickerSet.documents.get(i11).id), tL_messages_stickerSet);
                            }
                            o14 o14Var2 = new o14();
                            o14Var2.c = tL_messages_stickerSet.documents;
                            o14Var2.b = tL_messages_stickerSet.set;
                            o14Var2.f = false;
                            o14Var2.g = true;
                            o14Var2.h = true;
                            o14Var2.e = true;
                            arrayList7.add(o14Var2);
                        }
                        sparseIntArray = sparseIntArray4;
                        break;
                    }
                    ax3Var2 = ax3Var3;
                    ww3Var2 = ww3Var4;
                    lx3Var = lx3Var2;
                    arrayList = arrayList8;
                    i = i7;
                    sparseIntArray = sparseIntArray4;
                    break;
                    break;
                    i7 = i + 1;
                    sparseIntArray4 = sparseIntArray;
                    lx3Var2 = lx3Var;
                    arrayList8 = arrayList;
                    ww3Var4 = ww3Var2;
                    ax3Var3 = ax3Var2;
                }
            }
            ax3 ax3Var5 = ax3Var3;
            ww3Var = ww3Var4;
            boolean z2 = false;
            for (int i12 = 0; i12 < arrayList6.size(); i12++) {
                try {
                    z2 = ((TLRPC.TL_messages_stickerSet) arrayList6.get(i12)).set.title.toLowerCase().contains("staticemoji");
                } catch (Exception unused) {
                }
                if (z2) {
                    break;
                }
            }
            if (!z2 && (n0 = d0.n0(this.F, false)) != null) {
                arrayList6.add(n0);
            }
            ax3Var = ax3Var5;
        } else {
            ww3Var = ww3Var4;
            ax3Var = ax3Var3;
        }
        ax3Var.r = true;
        if (this.c != arrayList6.size()) {
            HashMap hashMap4 = this.d;
            hashMap4.clear();
            for (int i13 = 0; i13 < arrayList6.size(); i13++) {
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet6 = (TLRPC.TL_messages_stickerSet) arrayList6.get(i13);
                if (tL_messages_stickerSet6 != null) {
                    for (int i14 = 0; i14 < tL_messages_stickerSet6.packs.size(); i14++) {
                        String str3 = tL_messages_stickerSet6.packs.get(i14).emoticon;
                        ArrayList arrayList13 = (ArrayList) hashMap4.get(str3);
                        if (arrayList13 == null) {
                            arrayList13 = new ArrayList();
                            hashMap4.put(str3, arrayList13);
                        }
                        arrayList13.addAll(tL_messages_stickerSet6.packs.get(i14).documents);
                    }
                }
            }
            this.c = arrayList6.size();
        }
        this.x = false;
        ww3Var.p(arrayList7);
        this.J = null;
        f();
    }

    @Override // xa9
    public final int b() {
        return this.y;
    }

    @Override // xa9
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        if (this.x && i == this.y - 1) {
            return 3;
        }
        if (this.E.get(i, -1) >= 0) {
            return 1;
        }
        if (i < 0) {
            return 2;
        }
        ArrayList arrayList = this.s;
        return (i >= arrayList.size() || arrayList.get(i) != this.O.s.n1) ? 2 : 4;
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        TLRPC.StickerSet stickerSet;
        ax3 ax3Var = this.O;
        lx3 lx3Var = ax3Var.s;
        int i2 = ub9Var.f;
        View view = ub9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new gb9(-1, (int) lx3Var.r1));
            return;
        }
        if (i2 == 1) {
            int i3 = this.E.get(i);
            if (i3 >= 0) {
                ArrayList arrayList = this.n;
                if (i3 < arrayList.size()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
                    String str = (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null) ? "" : stickerSet.title;
                    p7b p7bVar = (p7b) view;
                    if (this.J == null) {
                        p7bVar.a(0, str);
                        return;
                    }
                    int indexOf = str.toLowerCase().indexOf(this.J.toLowerCase());
                    if (indexOf < 0) {
                        p7bVar.a(0, str);
                        return;
                    } else {
                        p7bVar.b(str, 0, null, indexOf, this.J.length());
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                vw3 vw3Var = (vw3) view;
                int i4 = this.L;
                if (vw3Var.b != i4) {
                    vw3Var.b = i4;
                    f5a.D(wec.t0, vw3Var.a);
                    return;
                }
                return;
            }
            return;
        }
        ArrayList arrayList2 = this.s;
        TLRPC.Document document = i >= arrayList2.size() ? null : (TLRPC.Document) arrayList2.get(i);
        ow3 ow3Var = (ow3) view;
        if (document == lx3Var.o1) {
            ow3Var.setSticker(null);
            jn2 jn2Var = ow3Var.a;
            if (jn2Var == null) {
                ShapeDrawable b0 = xrb.b0(hl.M(28.0f), -1);
                int i5 = xrb.Ef;
                rsb K = vsb.K(0.12f, i5);
                vsb.k(ow3Var, b0, K.a, -1, 2, K.d, lx3Var.J0, PorterDuff.Mode.SRC_IN);
                Drawable mutate = ax3Var.getResources().getDrawable(R.drawable.filled_add_sticker).mutate();
                vsb.x(ow3Var, mutate, i5, lx3Var.J0, PorterDuff.Mode.MULTIPLY);
                jn2Var = new jn2(b0, mutate);
                int M = hl.M(56.0f);
                int M2 = hl.M(56.0f);
                jn2Var.h = M;
                jn2Var.n = M2;
                int M3 = hl.M(24.0f);
                int M4 = hl.M(24.0f);
                jn2Var.e = M3;
                jn2Var.f = M4;
                jn2Var.r = true;
                ow3Var.a = jn2Var;
            }
            ow3Var.setDrawable(jn2Var);
            return;
        }
        ArrayList arrayList3 = this.w;
        long longValue = i >= arrayList3.size() ? 0L : ((Long) arrayList3.get(i)).longValue();
        if (document == null && longValue == 0) {
            return;
        }
        int i6 = ax3Var.a;
        if (i6 != 0) {
            ow3Var.a(null, i6 == 1);
            ow3Var.setSticker(document);
            return;
        }
        if (document != null) {
            ow3Var.setSticker(null);
            ow3Var.a(document, ax3Var.a == 1);
            return;
        }
        ow3Var.setSticker(null);
        boolean z = ax3Var.a == 1;
        if (ow3Var.h != longValue) {
            wl wlVar = ow3Var.d;
            if (wlVar != null) {
                wlVar.o(ow3Var);
            }
            if (longValue == 0) {
                ow3Var.b = false;
                ow3Var.h = 0L;
                ow3Var.d = null;
                return;
            }
            ow3Var.b = true;
            ow3Var.h = longValue;
            wl m = wl.m(ow3Var.c, longValue, null, oa6.e(z ? 1 : 16388) ? 3 : 13);
            ow3Var.d = m;
            if (ow3Var.w) {
                m.b(ow3Var);
            }
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        ax3 ax3Var = this.O;
        lx3 lx3Var = ax3Var.s;
        if (i == 0) {
            view = new View(ax3Var.getContext());
        } else if (i == 1) {
            Context context = ax3Var.getContext();
            int i2 = lx3.C1;
            view = new p7b(context, true, false, lx3Var.J0, false);
        } else if (i == 3) {
            Context context2 = ax3Var.getContext();
            boolean z = ax3Var.a == 0;
            vw3 vw3Var = new vw3(context2);
            vw3Var.b = -1;
            de0 de0Var = new de0(context2);
            vw3Var.a = de0Var;
            vw3Var.addView(de0Var, rwe.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            textView.setText(xd6.M0(z ? 2131747936 : 2131747872, null));
            vw3Var.addView(textView, rwe.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            view = vw3Var;
        } else if (i == 4) {
            jx3 jx3Var = new jx3(lx3Var, ax3Var.getContext());
            lx3Var.B1.add(jx3Var);
            jx3Var.e = new gw3(lx3Var, (byte) 2);
            view = jx3Var;
        } else {
            view = new ow3(ax3Var.getContext(), ax3Var.b);
        }
        return new ba9(view);
    }
}
