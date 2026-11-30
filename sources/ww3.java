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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ww3 extends r99 {
    public final TLRPC.TL_inputStickerSetShortName F;
    public TLRPC.TL_messages_stickerSet G;
    public TLRPC.TL_messages_stickerSet H;
    public String I;
    public String J;
    public String[] K;
    public int L;
    public final /* synthetic */ xw3 O;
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
    public final uw3 N = new uw3((Object) this, (byte) 0);

    public ww3(xw3 xw3Var) {
        this.O = xw3Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.F = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x02e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(String str) {
        tw3 tw3Var;
        xw3 xw3Var;
        TLRPC.TL_messages_stickerSet n0;
        int i;
        xw3 xw3Var2;
        tw3 tw3Var2;
        ix3 ix3Var;
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        ArrayList arrayList2;
        int i2;
        tw3 tw3Var3;
        ArrayList arrayList3;
        SparseIntArray sparseIntArray;
        this.I = str;
        xw3 xw3Var3 = this.O;
        tw3 tw3Var4 = xw3Var3.e;
        ix3 ix3Var2 = xw3Var3.s;
        uw3 uw3Var = this.N;
        int i3 = 1;
        if (str != null) {
            xw3Var3.f.c(true);
            tw3Var4.n(false);
            gl.r(uw3Var);
            gl.e3(uw3Var, 100L);
            return;
        }
        tw3Var4.n(true);
        gl.r(uw3Var);
        int i4 = ix3.C1;
        ot6 d0 = ot6.d0(ix3Var2.a);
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
        if (xw3Var3.a == 1) {
            if (ix3Var2.A1 != null && (ix3Var2.F0(0) || ix3Var2.F0(1) || ix3Var2.F0(2) || ix3Var2.F0(3) || ix3Var2.F0(4))) {
                arrayList4.add(ix3Var2.n1);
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
                this.G.set.title = sc6.M0(2131750798, null);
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
                if (ix3Var2.z1 != null) {
                    j02.add(0, ix3Var2.o1);
                }
                this.H.set = new TLRPC.TL_stickerSet();
                this.H.set.title = sc6.M0(2131746083, null);
                arrayList5.add(this.H);
            }
        }
        arrayList5.addAll(d0.t0(xw3Var3.a == 0 ? 5 : 0));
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
            l14 l14Var = new l14();
            l14Var.c = tL_messages_stickerSet4.documents;
            l14Var.b = tL_messages_stickerSet4.set;
            l14Var.f = true;
            l14Var.g = false;
            l14Var.h = true;
            l14Var.e = true;
            if (tL_messages_stickerSet4 == this.G) {
                l14Var.j = R.drawable.emoji_tabs_faves;
            } else if (tL_messages_stickerSet4 == this.H) {
                l14Var.j = R.drawable.msg_emoji_recent;
            }
            arrayList7.add(l14Var);
            arrayList6.add(tL_messages_stickerSet4);
            i5++;
            sparseIntArray2 = sparseIntArray3;
            i3 = 1;
            z = false;
        }
        SparseIntArray sparseIntArray4 = sparseIntArray2;
        if (xw3Var3.a == 0) {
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
                                ix3Var = ix3Var2;
                                int i8 = 0;
                                while (i8 < tL_messages_stickerSet5.documents.size()) {
                                    TLRPC.Document document = tL_messages_stickerSet5.documents.get(i8);
                                    if (document == null) {
                                        tw3Var3 = tw3Var4;
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                    } else {
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                        ArrayList j = yv3.j(y57.V(document, null, null), null);
                                        tw3Var3 = tw3Var4;
                                        int i9 = 0;
                                        while (i9 < j.size()) {
                                            String charSequence = ((wv3) j.get(i9)).c.toString();
                                            ArrayList arrayList11 = (ArrayList) hashMap3.get(charSequence);
                                            ArrayList arrayList12 = j;
                                            if (arrayList11 == null) {
                                                arrayList3 = new ArrayList();
                                                hashMap3.put(charSequence, arrayList3);
                                            } else {
                                                arrayList3 = arrayList11;
                                            }
                                            xw3 xw3Var4 = xw3Var3;
                                            i9 = a2f.c(i9, 1, document.id, arrayList3);
                                            xw3Var3 = xw3Var4;
                                            j = arrayList12;
                                            document = document;
                                        }
                                    }
                                    i8 = i2 + 1;
                                    arrayList9 = arrayList2;
                                    tw3Var4 = tw3Var3;
                                    xw3Var3 = xw3Var3;
                                }
                                xw3Var2 = xw3Var3;
                                tw3Var2 = tw3Var4;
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
                                xw3Var2 = xw3Var3;
                                tw3Var2 = tw3Var4;
                                ix3Var = ix3Var2;
                                arrayList = arrayList9;
                            }
                            tL_messages_stickerSet = tL_messages_stickerSet5;
                            if (tL_messages_stickerSet.set != null) {
                            }
                            sparseIntArray = sparseIntArray4;
                            break;
                            break;
                        }
                        xw3Var2 = xw3Var3;
                        tw3Var2 = tw3Var4;
                        ix3Var = ix3Var2;
                        arrayList = arrayList8;
                        i = i7;
                        sparseIntArray = sparseIntArray4;
                        break;
                        break;
                    }
                    tL_messages_stickerSet = ot6.d0(ix3Var2.a).n0(ot6.b0(stickerSetCovered.set), false);
                    if (tL_messages_stickerSet != null) {
                        xw3Var2 = xw3Var3;
                        tw3Var2 = tw3Var4;
                        ix3Var = ix3Var2;
                        arrayList = arrayList8;
                        i = i7;
                        if (tL_messages_stickerSet.set != null) {
                            for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                                TLRPC.StickerSet stickerSet2 = ((l14) arrayList7.get(i10)).b;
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
                            l14 l14Var2 = new l14();
                            l14Var2.c = tL_messages_stickerSet.documents;
                            l14Var2.b = tL_messages_stickerSet.set;
                            l14Var2.f = false;
                            l14Var2.g = true;
                            l14Var2.h = true;
                            l14Var2.e = true;
                            arrayList7.add(l14Var2);
                        }
                        sparseIntArray = sparseIntArray4;
                        break;
                    }
                    xw3Var2 = xw3Var3;
                    tw3Var2 = tw3Var4;
                    ix3Var = ix3Var2;
                    arrayList = arrayList8;
                    i = i7;
                    sparseIntArray = sparseIntArray4;
                    break;
                    break;
                    i7 = i + 1;
                    sparseIntArray4 = sparseIntArray;
                    ix3Var2 = ix3Var;
                    arrayList8 = arrayList;
                    tw3Var4 = tw3Var2;
                    xw3Var3 = xw3Var2;
                }
            }
            xw3 xw3Var5 = xw3Var3;
            tw3Var = tw3Var4;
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
            xw3Var = xw3Var5;
        } else {
            tw3Var = tw3Var4;
            xw3Var = xw3Var3;
        }
        xw3Var.r = true;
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
        tw3Var.p(arrayList7);
        this.J = null;
        f();
    }

    @Override // r99
    public final int b() {
        return this.y;
    }

    @Override // r99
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

    @Override // r99
    public final void t(na9 na9Var, int i) {
        TLRPC.StickerSet stickerSet;
        xw3 xw3Var = this.O;
        ix3 ix3Var = xw3Var.s;
        int i2 = na9Var.f;
        View view = na9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new z99(-1, (int) ix3Var.r1));
            return;
        }
        if (i2 == 1) {
            int i3 = this.E.get(i);
            if (i3 >= 0) {
                ArrayList arrayList = this.n;
                if (i3 < arrayList.size()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
                    String str = (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null) ? "" : stickerSet.title;
                    j6b j6bVar = (j6b) view;
                    if (this.J == null) {
                        j6bVar.a(0, str);
                        return;
                    }
                    int indexOf = str.toLowerCase().indexOf(this.J.toLowerCase());
                    if (indexOf < 0) {
                        j6bVar.a(0, str);
                        return;
                    } else {
                        j6bVar.b(str, 0, null, indexOf, this.J.length());
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                sw3 sw3Var = (sw3) view;
                int i4 = this.L;
                if (sw3Var.b != i4) {
                    sw3Var.b = i4;
                    y3a.D(pdc.t0, sw3Var.a);
                    return;
                }
                return;
            }
            return;
        }
        ArrayList arrayList2 = this.s;
        TLRPC.Document document = i >= arrayList2.size() ? null : (TLRPC.Document) arrayList2.get(i);
        lw3 lw3Var = (lw3) view;
        if (document == ix3Var.o1) {
            lw3Var.setSticker(null);
            in2 in2Var = lw3Var.a;
            if (in2Var == null) {
                ShapeDrawable b0 = pqb.b0(gl.M(28.0f), -1);
                int i5 = pqb.Ef;
                jrb K = nrb.K(0.12f, i5);
                nrb.k(lw3Var, b0, K.a, -1, 2, K.d, ix3Var.J0, PorterDuff.Mode.SRC_IN);
                Drawable mutate = xw3Var.getResources().getDrawable(R.drawable.filled_add_sticker).mutate();
                nrb.x(lw3Var, mutate, i5, ix3Var.J0, PorterDuff.Mode.MULTIPLY);
                in2Var = new in2(b0, mutate);
                int M = gl.M(56.0f);
                int M2 = gl.M(56.0f);
                in2Var.h = M;
                in2Var.n = M2;
                int M3 = gl.M(24.0f);
                int M4 = gl.M(24.0f);
                in2Var.e = M3;
                in2Var.f = M4;
                in2Var.r = true;
                lw3Var.a = in2Var;
            }
            lw3Var.setDrawable(in2Var);
            return;
        }
        ArrayList arrayList3 = this.w;
        long longValue = i >= arrayList3.size() ? 0L : ((Long) arrayList3.get(i)).longValue();
        if (document == null && longValue == 0) {
            return;
        }
        int i6 = xw3Var.a;
        if (i6 != 0) {
            lw3Var.a(null, i6 == 1);
            lw3Var.setSticker(document);
            return;
        }
        if (document != null) {
            lw3Var.setSticker(null);
            lw3Var.a(document, xw3Var.a == 1);
            return;
        }
        lw3Var.setSticker(null);
        boolean z = xw3Var.a == 1;
        if (lw3Var.h != longValue) {
            vl vlVar = lw3Var.d;
            if (vlVar != null) {
                vlVar.o(lw3Var);
            }
            if (longValue == 0) {
                lw3Var.b = false;
                lw3Var.h = 0L;
                lw3Var.d = null;
                return;
            }
            lw3Var.b = true;
            lw3Var.h = longValue;
            vl m = vl.m(lw3Var.c, longValue, null, l96.e(z ? 1 : 16388) ? 3 : 13);
            lw3Var.d = m;
            if (lw3Var.w) {
                m.b(lw3Var);
            }
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        xw3 xw3Var = this.O;
        ix3 ix3Var = xw3Var.s;
        if (i == 0) {
            view = new View(xw3Var.getContext());
        } else if (i == 1) {
            Context context = xw3Var.getContext();
            int i2 = ix3.C1;
            view = new j6b(context, true, false, ix3Var.J0, false);
        } else if (i == 3) {
            Context context2 = xw3Var.getContext();
            boolean z = xw3Var.a == 0;
            sw3 sw3Var = new sw3(context2);
            sw3Var.b = -1;
            de0 de0Var = new de0(context2);
            sw3Var.a = de0Var;
            sw3Var.addView(de0Var, que.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            textView.setText(sc6.M0(z ? 2131747936 : 2131747872, null));
            sw3Var.addView(textView, que.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            view = sw3Var;
        } else if (i == 4) {
            gx3 gx3Var = new gx3(ix3Var, xw3Var.getContext());
            ix3Var.B1.add(gx3Var);
            gx3Var.e = new dw3(ix3Var, (byte) 2);
            view = gx3Var;
        } else {
            view = new lw3(xw3Var.getContext(), xw3Var.b);
        }
        return new v89(view);
    }
}
