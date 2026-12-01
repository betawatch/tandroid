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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class xx3 extends bc9 {
    public final TLRPC.TL_inputStickerSetShortName F;
    public TLRPC.TL_messages_stickerSet G;
    public TLRPC.TL_messages_stickerSet H;
    public String I;
    public String J;
    public String[] K;
    public int L;
    public final /* synthetic */ yx3 O;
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
    public final px3 N = new px3((Object) this, (byte) 1);

    public xx3(yx3 yx3Var) {
        this.O = yx3Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.F = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x02e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(String str) {
        vx3 vx3Var;
        yx3 yx3Var;
        TLRPC.TL_messages_stickerSet n0;
        int i;
        yx3 yx3Var2;
        vx3 vx3Var2;
        jy3 jy3Var;
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        ArrayList arrayList2;
        int i2;
        vx3 vx3Var3;
        ArrayList arrayList3;
        SparseIntArray sparseIntArray;
        this.I = str;
        yx3 yx3Var3 = this.O;
        vx3 vx3Var4 = yx3Var3.e;
        jy3 jy3Var2 = yx3Var3.s;
        px3 px3Var = this.N;
        int i3 = 1;
        if (str != null) {
            yx3Var3.f.c(true);
            vx3Var4.n(false);
            gl.r(px3Var);
            gl.e3(px3Var, 100L);
            return;
        }
        vx3Var4.n(true);
        gl.r(px3Var);
        int i4 = jy3.y1;
        ov6 d0 = ov6.d0(jy3Var2.a);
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
        if (yx3Var3.a == 1) {
            if (jy3Var2.w1 != null && (jy3Var2.z0(0) || jy3Var2.z0(1) || jy3Var2.z0(2) || jy3Var2.z0(3) || jy3Var2.z0(4))) {
                arrayList4.add(jy3Var2.j1);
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
                this.G.set.title = ve6.M0(2131750798, null);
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
                if (jy3Var2.v1 != null) {
                    j02.add(0, jy3Var2.k1);
                }
                this.H.set = new TLRPC.TL_stickerSet();
                this.H.set.title = ve6.M0(2131746083, null);
                arrayList5.add(this.H);
            }
        }
        arrayList5.addAll(d0.t0(yx3Var3.a == 0 ? 5 : 0));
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
            l24 l24Var = new l24();
            l24Var.c = tL_messages_stickerSet4.documents;
            l24Var.b = tL_messages_stickerSet4.set;
            l24Var.f = true;
            l24Var.g = false;
            l24Var.h = true;
            l24Var.e = true;
            if (tL_messages_stickerSet4 == this.G) {
                l24Var.j = R.drawable.emoji_tabs_faves;
            } else if (tL_messages_stickerSet4 == this.H) {
                l24Var.j = R.drawable.msg_emoji_recent;
            }
            arrayList7.add(l24Var);
            arrayList6.add(tL_messages_stickerSet4);
            i5++;
            sparseIntArray2 = sparseIntArray3;
            i3 = 1;
            z = false;
        }
        SparseIntArray sparseIntArray4 = sparseIntArray2;
        if (yx3Var3.a == 0) {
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
                                jy3Var = jy3Var2;
                                int i8 = 0;
                                while (i8 < tL_messages_stickerSet5.documents.size()) {
                                    TLRPC.Document document = tL_messages_stickerSet5.documents.get(i8);
                                    if (document == null) {
                                        vx3Var3 = vx3Var4;
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                    } else {
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                        ArrayList j = zw3.j(a87.V(document, null, null), null);
                                        vx3Var3 = vx3Var4;
                                        int i9 = 0;
                                        while (i9 < j.size()) {
                                            String charSequence = ((xw3) j.get(i9)).c.toString();
                                            ArrayList arrayList11 = (ArrayList) hashMap3.get(charSequence);
                                            ArrayList arrayList12 = j;
                                            if (arrayList11 == null) {
                                                arrayList3 = new ArrayList();
                                                hashMap3.put(charSequence, arrayList3);
                                            } else {
                                                arrayList3 = arrayList11;
                                            }
                                            yx3 yx3Var4 = yx3Var3;
                                            i9 = tte.c(i9, 1, document.id, arrayList3);
                                            yx3Var3 = yx3Var4;
                                            j = arrayList12;
                                            document = document;
                                        }
                                    }
                                    i8 = i2 + 1;
                                    arrayList9 = arrayList2;
                                    vx3Var4 = vx3Var3;
                                    yx3Var3 = yx3Var3;
                                }
                                yx3Var2 = yx3Var3;
                                vx3Var2 = vx3Var4;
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
                                yx3Var2 = yx3Var3;
                                vx3Var2 = vx3Var4;
                                jy3Var = jy3Var2;
                                arrayList = arrayList9;
                            }
                            tL_messages_stickerSet = tL_messages_stickerSet5;
                            if (tL_messages_stickerSet.set != null) {
                            }
                            sparseIntArray = sparseIntArray4;
                            break;
                            break;
                        }
                        yx3Var2 = yx3Var3;
                        vx3Var2 = vx3Var4;
                        jy3Var = jy3Var2;
                        arrayList = arrayList8;
                        i = i7;
                        sparseIntArray = sparseIntArray4;
                        break;
                        break;
                    }
                    tL_messages_stickerSet = ov6.d0(jy3Var2.a).n0(ov6.b0(stickerSetCovered.set), false);
                    if (tL_messages_stickerSet != null) {
                        yx3Var2 = yx3Var3;
                        vx3Var2 = vx3Var4;
                        jy3Var = jy3Var2;
                        arrayList = arrayList8;
                        i = i7;
                        if (tL_messages_stickerSet.set != null) {
                            for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                                TLRPC.StickerSet stickerSet2 = ((l24) arrayList7.get(i10)).b;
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
                            l24 l24Var2 = new l24();
                            l24Var2.c = tL_messages_stickerSet.documents;
                            l24Var2.b = tL_messages_stickerSet.set;
                            l24Var2.f = false;
                            l24Var2.g = true;
                            l24Var2.h = true;
                            l24Var2.e = true;
                            arrayList7.add(l24Var2);
                        }
                        sparseIntArray = sparseIntArray4;
                        break;
                    }
                    yx3Var2 = yx3Var3;
                    vx3Var2 = vx3Var4;
                    jy3Var = jy3Var2;
                    arrayList = arrayList8;
                    i = i7;
                    sparseIntArray = sparseIntArray4;
                    break;
                    break;
                    i7 = i + 1;
                    sparseIntArray4 = sparseIntArray;
                    jy3Var2 = jy3Var;
                    arrayList8 = arrayList;
                    vx3Var4 = vx3Var2;
                    yx3Var3 = yx3Var2;
                }
            }
            yx3 yx3Var5 = yx3Var3;
            vx3Var = vx3Var4;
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
            yx3Var = yx3Var5;
        } else {
            vx3Var = vx3Var4;
            yx3Var = yx3Var3;
        }
        yx3Var.r = true;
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
        vx3Var.p(arrayList7);
        this.J = null;
        f();
    }

    @Override // bc9
    public final int b() {
        return this.y;
    }

    @Override // bc9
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

    @Override // bc9
    public final void t(yc9 yc9Var, int i) {
        TLRPC.StickerSet stickerSet;
        yx3 yx3Var = this.O;
        jy3 jy3Var = yx3Var.s;
        int i2 = yc9Var.f;
        View view = yc9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new kc9(-1, (int) jy3Var.n1));
            return;
        }
        if (i2 == 1) {
            int i3 = this.E.get(i);
            if (i3 >= 0) {
                ArrayList arrayList = this.n;
                if (i3 < arrayList.size()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
                    String str = (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null) ? "" : stickerSet.title;
                    u8b u8bVar = (u8b) view;
                    if (this.J == null) {
                        u8bVar.a(0, str);
                        return;
                    }
                    int indexOf = str.toLowerCase().indexOf(this.J.toLowerCase());
                    if (indexOf < 0) {
                        u8bVar.a(0, str);
                        return;
                    } else {
                        u8bVar.b(str, 0, null, indexOf, this.J.length());
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                ux3 ux3Var = (ux3) view;
                int i4 = this.L;
                if (ux3Var.b != i4) {
                    ux3Var.b = i4;
                    h6a.D(bgc.t0, ux3Var.a);
                    return;
                }
                return;
            }
            return;
        }
        ArrayList arrayList2 = this.s;
        TLRPC.Document document = i >= arrayList2.size() ? null : (TLRPC.Document) arrayList2.get(i);
        mx3 mx3Var = (mx3) view;
        if (document == jy3Var.k1) {
            mx3Var.setSticker(null);
            co2 co2Var = mx3Var.a;
            if (co2Var == null) {
                ShapeDrawable b0 = ctb.b0(gl.M(28.0f), -1);
                int i5 = ctb.Ef;
                wtb K = aub.K(0.12f, i5);
                aub.k(mx3Var, b0, K.a, -1, 2, K.d, jy3Var.H0, PorterDuff.Mode.SRC_IN);
                Drawable mutate = yx3Var.getResources().getDrawable(R.drawable.filled_add_sticker).mutate();
                aub.x(mx3Var, mutate, i5, jy3Var.H0, PorterDuff.Mode.MULTIPLY);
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
        int i6 = yx3Var.a;
        if (i6 != 0) {
            mx3Var.a(null, i6 == 1);
            mx3Var.setSticker(document);
            return;
        }
        if (document != null) {
            mx3Var.setSticker(null);
            mx3Var.a(document, yx3Var.a == 1);
            return;
        }
        mx3Var.setSticker(null);
        boolean z = yx3Var.a == 1;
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

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        yx3 yx3Var = this.O;
        jy3 jy3Var = yx3Var.s;
        if (i == 0) {
            view = new View(yx3Var.getContext());
        } else if (i == 1) {
            Context context = yx3Var.getContext();
            int i2 = jy3.y1;
            view = new u8b(context, true, false, jy3Var.H0, false);
        } else if (i == 3) {
            Context context2 = yx3Var.getContext();
            boolean z = yx3Var.a == 0;
            ux3 ux3Var = new ux3(context2);
            ux3Var.b = -1;
            ne0 ne0Var = new ne0(context2);
            ux3Var.a = ne0Var;
            ux3Var.addView(ne0Var, uxe.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            textView.setText(ve6.M0(z ? 2131747936 : 2131747872, null));
            ux3Var.addView(textView, uxe.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            view = ux3Var;
        } else if (i == 4) {
            hy3 hy3Var = new hy3(jy3Var, yx3Var.getContext());
            jy3Var.x1.add(hy3Var);
            hy3Var.e = new ex3(jy3Var, (byte) 2);
            view = hy3Var;
        } else {
            view = new mx3(yx3Var.getContext(), yx3Var.b);
        }
        return new db9(view);
    }
}
