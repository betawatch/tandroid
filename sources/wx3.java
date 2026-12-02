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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class wx3 extends cc9 {
    public final TLRPC.TL_inputStickerSetShortName F;
    public TLRPC.TL_messages_stickerSet G;
    public TLRPC.TL_messages_stickerSet H;
    public String I;
    public String J;
    public String[] K;
    public int L;
    public final /* synthetic */ xx3 O;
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
    public final zw3 N = new zw3((Object) this, (byte) 3);

    public wx3(xx3 xx3Var) {
        this.O = xx3Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.F = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x02e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(String str) {
        ux3 ux3Var;
        xx3 xx3Var;
        TLRPC.TL_messages_stickerSet n0;
        int i;
        xx3 xx3Var2;
        ux3 ux3Var2;
        iy3 iy3Var;
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        ArrayList arrayList2;
        int i2;
        ux3 ux3Var3;
        ArrayList arrayList3;
        SparseIntArray sparseIntArray;
        this.I = str;
        xx3 xx3Var3 = this.O;
        ux3 ux3Var4 = xx3Var3.e;
        iy3 iy3Var2 = xx3Var3.s;
        zw3 zw3Var = this.N;
        int i3 = 1;
        if (str != null) {
            xx3Var3.f.c(true);
            ux3Var4.n(false);
            gl.r(zw3Var);
            gl.e3(zw3Var, 100L);
            return;
        }
        ux3Var4.n(true);
        gl.r(zw3Var);
        int i4 = iy3.y1;
        nv6 d0 = nv6.d0(iy3Var2.a);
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
        if (xx3Var3.a == 1) {
            if (iy3Var2.w1 != null && (iy3Var2.z0(0) || iy3Var2.z0(1) || iy3Var2.z0(2) || iy3Var2.z0(3) || iy3Var2.z0(4))) {
                arrayList4.add(iy3Var2.j1);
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
                this.G.set.title = ue6.M0(2131750798, null);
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
                if (iy3Var2.v1 != null) {
                    j02.add(0, iy3Var2.k1);
                }
                this.H.set = new TLRPC.TL_stickerSet();
                this.H.set.title = ue6.M0(2131746078, null);
                arrayList5.add(this.H);
            }
        }
        arrayList5.addAll(d0.t0(xx3Var3.a == 0 ? 5 : 0));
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
            k24 k24Var = new k24();
            k24Var.c = tL_messages_stickerSet4.documents;
            k24Var.b = tL_messages_stickerSet4.set;
            k24Var.f = true;
            k24Var.g = false;
            k24Var.h = true;
            k24Var.e = true;
            if (tL_messages_stickerSet4 == this.G) {
                k24Var.j = R.drawable.emoji_tabs_faves;
            } else if (tL_messages_stickerSet4 == this.H) {
                k24Var.j = R.drawable.msg_emoji_recent;
            }
            arrayList7.add(k24Var);
            arrayList6.add(tL_messages_stickerSet4);
            i5++;
            sparseIntArray2 = sparseIntArray3;
            i3 = 1;
            z = false;
        }
        SparseIntArray sparseIntArray4 = sparseIntArray2;
        if (xx3Var3.a == 0) {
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
                                iy3Var = iy3Var2;
                                int i8 = 0;
                                while (i8 < tL_messages_stickerSet5.documents.size()) {
                                    TLRPC.Document document = tL_messages_stickerSet5.documents.get(i8);
                                    if (document == null) {
                                        ux3Var3 = ux3Var4;
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                    } else {
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                        ArrayList j = yw3.j(z77.V(document, null, null), null);
                                        ux3Var3 = ux3Var4;
                                        int i9 = 0;
                                        while (i9 < j.size()) {
                                            String charSequence = ((ww3) j.get(i9)).c.toString();
                                            ArrayList arrayList11 = (ArrayList) hashMap3.get(charSequence);
                                            ArrayList arrayList12 = j;
                                            if (arrayList11 == null) {
                                                arrayList3 = new ArrayList();
                                                hashMap3.put(charSequence, arrayList3);
                                            } else {
                                                arrayList3 = arrayList11;
                                            }
                                            xx3 xx3Var4 = xx3Var3;
                                            i9 = ute.c(i9, 1, document.id, arrayList3);
                                            xx3Var3 = xx3Var4;
                                            j = arrayList12;
                                            document = document;
                                        }
                                    }
                                    i8 = i2 + 1;
                                    arrayList9 = arrayList2;
                                    ux3Var4 = ux3Var3;
                                    xx3Var3 = xx3Var3;
                                }
                                xx3Var2 = xx3Var3;
                                ux3Var2 = ux3Var4;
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
                                xx3Var2 = xx3Var3;
                                ux3Var2 = ux3Var4;
                                iy3Var = iy3Var2;
                                arrayList = arrayList9;
                            }
                            tL_messages_stickerSet = tL_messages_stickerSet5;
                            if (tL_messages_stickerSet.set != null) {
                            }
                            sparseIntArray = sparseIntArray4;
                            break;
                            break;
                        }
                        xx3Var2 = xx3Var3;
                        ux3Var2 = ux3Var4;
                        iy3Var = iy3Var2;
                        arrayList = arrayList8;
                        i = i7;
                        sparseIntArray = sparseIntArray4;
                        break;
                        break;
                    }
                    tL_messages_stickerSet = nv6.d0(iy3Var2.a).n0(nv6.b0(stickerSetCovered.set), false);
                    if (tL_messages_stickerSet != null) {
                        xx3Var2 = xx3Var3;
                        ux3Var2 = ux3Var4;
                        iy3Var = iy3Var2;
                        arrayList = arrayList8;
                        i = i7;
                        if (tL_messages_stickerSet.set != null) {
                            for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                                TLRPC.StickerSet stickerSet2 = ((k24) arrayList7.get(i10)).b;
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
                            k24 k24Var2 = new k24();
                            k24Var2.c = tL_messages_stickerSet.documents;
                            k24Var2.b = tL_messages_stickerSet.set;
                            k24Var2.f = false;
                            k24Var2.g = true;
                            k24Var2.h = true;
                            k24Var2.e = true;
                            arrayList7.add(k24Var2);
                        }
                        sparseIntArray = sparseIntArray4;
                        break;
                    }
                    xx3Var2 = xx3Var3;
                    ux3Var2 = ux3Var4;
                    iy3Var = iy3Var2;
                    arrayList = arrayList8;
                    i = i7;
                    sparseIntArray = sparseIntArray4;
                    break;
                    break;
                    i7 = i + 1;
                    sparseIntArray4 = sparseIntArray;
                    iy3Var2 = iy3Var;
                    arrayList8 = arrayList;
                    ux3Var4 = ux3Var2;
                    xx3Var3 = xx3Var2;
                }
            }
            xx3 xx3Var5 = xx3Var3;
            ux3Var = ux3Var4;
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
            xx3Var = xx3Var5;
        } else {
            ux3Var = ux3Var4;
            xx3Var = xx3Var3;
        }
        xx3Var.r = true;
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
        ux3Var.p(arrayList7);
        this.J = null;
        f();
    }

    @Override // cc9
    public final int b() {
        return this.y;
    }

    @Override // cc9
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
        return (i >= arrayList.size() || arrayList.get(i) != this.O.s.j1) ? 2 : 4;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        TLRPC.StickerSet stickerSet;
        xx3 xx3Var = this.O;
        iy3 iy3Var = xx3Var.s;
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new lc9(-1, (int) iy3Var.n1));
            return;
        }
        if (i2 == 1) {
            int i3 = this.E.get(i);
            if (i3 >= 0) {
                ArrayList arrayList = this.n;
                if (i3 < arrayList.size()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
                    String str = (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null) ? "" : stickerSet.title;
                    v8b v8bVar = (v8b) view;
                    if (this.J == null) {
                        v8bVar.a(0, str);
                        return;
                    }
                    int indexOf = str.toLowerCase().indexOf(this.J.toLowerCase());
                    if (indexOf < 0) {
                        v8bVar.a(0, str);
                        return;
                    } else {
                        v8bVar.b(str, 0, null, indexOf, this.J.length());
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                tx3 tx3Var = (tx3) view;
                int i4 = this.L;
                if (tx3Var.b != i4) {
                    tx3Var.b = i4;
                    i6a.D(dgc.t0, tx3Var.a);
                    return;
                }
                return;
            }
            return;
        }
        ArrayList arrayList2 = this.s;
        TLRPC.Document document = i >= arrayList2.size() ? null : (TLRPC.Document) arrayList2.get(i);
        mx3 mx3Var = (mx3) view;
        if (document == iy3Var.k1) {
            mx3Var.setSticker(null);
            co2 co2Var = mx3Var.a;
            if (co2Var == null) {
                ShapeDrawable b0 = etb.b0(gl.M(28.0f), -1);
                int i5 = etb.Ef;
                ytb K = cub.K(0.12f, i5);
                cub.k(mx3Var, b0, K.a, -1, 2, K.d, iy3Var.H0, PorterDuff.Mode.SRC_IN);
                Drawable mutate = xx3Var.getResources().getDrawable(R.drawable.filled_add_sticker).mutate();
                cub.x(mx3Var, mutate, i5, iy3Var.H0, PorterDuff.Mode.MULTIPLY);
                co2Var = new co2(b0, mutate);
                int M = gl.M(56.0f);
                int M2 = gl.M(56.0f);
                co2Var.h = M;
                co2Var.n = M2;
                int M3 = gl.M(24.0f);
                int M4 = gl.M(24.0f);
                co2Var.e = M3;
                co2Var.f = M4;
                co2Var.r = true;
                mx3Var.a = co2Var;
            }
            mx3Var.setDrawable(co2Var);
            return;
        }
        ArrayList arrayList3 = this.w;
        long longValue = i >= arrayList3.size() ? 0L : ((Long) arrayList3.get(i)).longValue();
        if (document == null && longValue == 0) {
            return;
        }
        int i6 = xx3Var.a;
        if (i6 != 0) {
            mx3Var.a(null, i6 == 1);
            mx3Var.setSticker(document);
            return;
        }
        if (document != null) {
            mx3Var.setSticker(null);
            mx3Var.a(document, xx3Var.a == 1);
            return;
        }
        mx3Var.setSticker(null);
        boolean z = xx3Var.a == 1;
        if (mx3Var.h != longValue) {
            vl vlVar = mx3Var.d;
            if (vlVar != null) {
                vlVar.o(mx3Var);
            }
            if (longValue == 0) {
                mx3Var.b = false;
                mx3Var.h = 0L;
                mx3Var.d = null;
                return;
            }
            mx3Var.b = true;
            mx3Var.h = longValue;
            vl m = vl.m(mx3Var.c, longValue, null, mb6.e(z ? 1 : 16388) ? 3 : 13);
            mx3Var.d = m;
            if (mx3Var.w) {
                m.b(mx3Var);
            }
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        xx3 xx3Var = this.O;
        iy3 iy3Var = xx3Var.s;
        if (i == 0) {
            view = new View(xx3Var.getContext());
        } else if (i == 1) {
            Context context = xx3Var.getContext();
            int i2 = iy3.y1;
            view = new v8b(context, true, false, iy3Var.H0, false);
        } else if (i == 3) {
            Context context2 = xx3Var.getContext();
            boolean z = xx3Var.a == 0;
            tx3 tx3Var = new tx3(context2);
            tx3Var.b = -1;
            ne0 ne0Var = new ne0(context2);
            tx3Var.a = ne0Var;
            tx3Var.addView(ne0Var, vxe.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            textView.setText(ue6.M0(z ? 2131747931 : 2131747867, null));
            tx3Var.addView(textView, vxe.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            view = tx3Var;
        } else if (i == 4) {
            gy3 gy3Var = new gy3(iy3Var, xx3Var.getContext());
            iy3Var.x1.add(gy3Var);
            gy3Var.e = new ex3(iy3Var, (byte) 2);
            view = gy3Var;
        } else {
            view = new mx3(xx3Var.getContext(), xx3Var.b);
        }
        return new eb9(view);
    }
}
