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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yy3 extends df9 {
    public final TLRPC.TL_inputStickerSetShortName F;
    public TLRPC.TL_messages_stickerSet G;
    public TLRPC.TL_messages_stickerSet H;
    public String I;
    public String J;
    public String[] K;
    public int L;
    public final /* synthetic */ zy3 O;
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
    public final fy3 N = new fy3((Object) this, (byte) 2);

    public yy3(zy3 zy3Var) {
        this.O = zy3Var;
        TLRPC.TL_inputStickerSetShortName tL_inputStickerSetShortName = new TLRPC.TL_inputStickerSetShortName();
        this.F = tL_inputStickerSetShortName;
        tL_inputStickerSetShortName.short_name = "StaticEmoji";
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x02e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void D(String str) {
        wy3 wy3Var;
        zy3 zy3Var;
        TLRPC.TL_messages_stickerSet n0;
        int i;
        zy3 zy3Var2;
        wy3 wy3Var2;
        kz3 kz3Var;
        ArrayList arrayList;
        TLRPC.TL_messages_stickerSet tL_messages_stickerSet;
        ArrayList arrayList2;
        int i2;
        wy3 wy3Var3;
        ArrayList arrayList3;
        SparseIntArray sparseIntArray;
        this.I = str;
        zy3 zy3Var3 = this.O;
        wy3 wy3Var4 = zy3Var3.e;
        kz3 kz3Var2 = zy3Var3.s;
        fy3 fy3Var = this.N;
        int i3 = 1;
        if (str != null) {
            zy3Var3.f.c(true);
            wy3Var4.n(false);
            am.r(fy3Var);
            am.g3(fy3Var, 100L);
            return;
        }
        wy3Var4.n(true);
        am.r(fy3Var);
        int i4 = kz3.y1;
        rx6 d0 = rx6.d0(kz3Var2.a);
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
        if (zy3Var3.a == 1) {
            if (kz3Var2.w1 != null && (kz3Var2.z0(0) || kz3Var2.z0(1) || kz3Var2.z0(2) || kz3Var2.z0(3) || kz3Var2.z0(4))) {
                arrayList4.add(kz3Var2.j1);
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
                this.G.set.title = jh6.M0(2131750800, null);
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
                if (kz3Var2.v1 != null) {
                    j02.add(0, kz3Var2.k1);
                }
                this.H.set = new TLRPC.TL_stickerSet();
                this.H.set.title = jh6.M0(2131746022, null);
                arrayList5.add(this.H);
            }
        }
        arrayList5.addAll(d0.t0(zy3Var3.a == 0 ? 5 : 0));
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
            m34 m34Var = new m34();
            m34Var.c = tL_messages_stickerSet4.documents;
            m34Var.b = tL_messages_stickerSet4.set;
            m34Var.f = true;
            m34Var.g = false;
            m34Var.h = true;
            m34Var.e = true;
            if (tL_messages_stickerSet4 == this.G) {
                m34Var.j = R.drawable.emoji_tabs_faves;
            } else if (tL_messages_stickerSet4 == this.H) {
                m34Var.j = R.drawable.msg_emoji_recent;
            }
            arrayList7.add(m34Var);
            arrayList6.add(tL_messages_stickerSet4);
            i5++;
            sparseIntArray2 = sparseIntArray3;
            i3 = 1;
            z = false;
        }
        SparseIntArray sparseIntArray4 = sparseIntArray2;
        if (zy3Var3.a == 0) {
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
                                kz3Var = kz3Var2;
                                int i8 = 0;
                                while (i8 < tL_messages_stickerSet5.documents.size()) {
                                    TLRPC.Document document = tL_messages_stickerSet5.documents.get(i8);
                                    if (document == null) {
                                        wy3Var3 = wy3Var4;
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                    } else {
                                        arrayList2 = arrayList9;
                                        i2 = i8;
                                        ArrayList j = ay3.j(ca7.V(document, null, null), null);
                                        wy3Var3 = wy3Var4;
                                        int i9 = 0;
                                        while (i9 < j.size()) {
                                            String charSequence = ((yx3) j.get(i9)).c.toString();
                                            ArrayList arrayList11 = (ArrayList) hashMap3.get(charSequence);
                                            ArrayList arrayList12 = j;
                                            if (arrayList11 == null) {
                                                arrayList3 = new ArrayList();
                                                hashMap3.put(charSequence, arrayList3);
                                            } else {
                                                arrayList3 = arrayList11;
                                            }
                                            zy3 zy3Var4 = zy3Var3;
                                            i9 = z7f.c(i9, 1, document.id, arrayList3);
                                            zy3Var3 = zy3Var4;
                                            j = arrayList12;
                                            document = document;
                                        }
                                    }
                                    i8 = i2 + 1;
                                    arrayList9 = arrayList2;
                                    wy3Var4 = wy3Var3;
                                    zy3Var3 = zy3Var3;
                                }
                                zy3Var2 = zy3Var3;
                                wy3Var2 = wy3Var4;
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
                                zy3Var2 = zy3Var3;
                                wy3Var2 = wy3Var4;
                                kz3Var = kz3Var2;
                                arrayList = arrayList9;
                            }
                            tL_messages_stickerSet = tL_messages_stickerSet5;
                            if (tL_messages_stickerSet.set != null) {
                            }
                            sparseIntArray = sparseIntArray4;
                            break;
                            break;
                        }
                        zy3Var2 = zy3Var3;
                        wy3Var2 = wy3Var4;
                        kz3Var = kz3Var2;
                        arrayList = arrayList8;
                        i = i7;
                        sparseIntArray = sparseIntArray4;
                        break;
                        break;
                    }
                    tL_messages_stickerSet = rx6.d0(kz3Var2.a).n0(rx6.b0(stickerSetCovered.set), false);
                    if (tL_messages_stickerSet != null) {
                        zy3Var2 = zy3Var3;
                        wy3Var2 = wy3Var4;
                        kz3Var = kz3Var2;
                        arrayList = arrayList8;
                        i = i7;
                        if (tL_messages_stickerSet.set != null) {
                            for (int i10 = 0; i10 < arrayList7.size(); i10++) {
                                TLRPC.StickerSet stickerSet2 = ((m34) arrayList7.get(i10)).b;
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
                            m34 m34Var2 = new m34();
                            m34Var2.c = tL_messages_stickerSet.documents;
                            m34Var2.b = tL_messages_stickerSet.set;
                            m34Var2.f = false;
                            m34Var2.g = true;
                            m34Var2.h = true;
                            m34Var2.e = true;
                            arrayList7.add(m34Var2);
                        }
                        sparseIntArray = sparseIntArray4;
                        break;
                    }
                    zy3Var2 = zy3Var3;
                    wy3Var2 = wy3Var4;
                    kz3Var = kz3Var2;
                    arrayList = arrayList8;
                    i = i7;
                    sparseIntArray = sparseIntArray4;
                    break;
                    break;
                    i7 = i + 1;
                    sparseIntArray4 = sparseIntArray;
                    kz3Var2 = kz3Var;
                    arrayList8 = arrayList;
                    wy3Var4 = wy3Var2;
                    zy3Var3 = zy3Var2;
                }
            }
            zy3 zy3Var5 = zy3Var3;
            wy3Var = wy3Var4;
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
            zy3Var = zy3Var5;
        } else {
            wy3Var = wy3Var4;
            zy3Var = zy3Var3;
        }
        zy3Var.r = true;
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
        wy3Var.p(arrayList7);
        this.J = null;
        f();
    }

    @Override // df9
    public final int b() {
        return this.y;
    }

    @Override // df9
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

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        TLRPC.StickerSet stickerSet;
        zy3 zy3Var = this.O;
        kz3 kz3Var = zy3Var.s;
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 == 0) {
            view.setTag(34);
            view.setLayoutParams(new lf9(-1, (int) kz3Var.n1));
            return;
        }
        if (i2 == 1) {
            int i3 = this.E.get(i);
            if (i3 >= 0) {
                ArrayList arrayList = this.n;
                if (i3 < arrayList.size()) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) arrayList.get(i3);
                    String str = (tL_messages_stickerSet == null || (stickerSet = tL_messages_stickerSet.set) == null) ? "" : stickerSet.title;
                    bcb bcbVar = (bcb) view;
                    if (this.J == null) {
                        bcbVar.a(0, str);
                        return;
                    }
                    int indexOf = str.toLowerCase().indexOf(this.J.toLowerCase());
                    if (indexOf < 0) {
                        bcbVar.a(0, str);
                        return;
                    } else {
                        bcbVar.b(str, 0, null, indexOf, this.J.length());
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (i2 != 2) {
            if (i2 == 3) {
                vy3 vy3Var = (vy3) view;
                int i4 = this.L;
                if (vy3Var.b != i4) {
                    vy3Var.b = i4;
                    e9a.D(djc.t0, vy3Var.a);
                    return;
                }
                return;
            }
            return;
        }
        ArrayList arrayList2 = this.s;
        TLRPC.Document document = i >= arrayList2.size() ? null : (TLRPC.Document) arrayList2.get(i);
        oy3 oy3Var = (oy3) view;
        if (document == kz3Var.k1) {
            oy3Var.setSticker(null);
            zo2 zo2Var = oy3Var.a;
            if (zo2Var == null) {
                ShapeDrawable b0 = jwb.b0(am.M(28.0f), -1);
                int i5 = jwb.Ef;
                dxb K = hxb.K(0.12f, i5);
                hxb.k(oy3Var, b0, K.a, -1, 2, K.d, kz3Var.H0, PorterDuff.Mode.SRC_IN);
                Drawable mutate = zy3Var.getResources().getDrawable(R.drawable.filled_add_sticker).mutate();
                hxb.x(oy3Var, mutate, i5, kz3Var.H0, PorterDuff.Mode.MULTIPLY);
                zo2Var = new zo2(b0, mutate);
                int M = am.M(56.0f);
                int M2 = am.M(56.0f);
                zo2Var.h = M;
                zo2Var.n = M2;
                int M3 = am.M(24.0f);
                int M4 = am.M(24.0f);
                zo2Var.e = M3;
                zo2Var.f = M4;
                zo2Var.r = true;
                oy3Var.a = zo2Var;
            }
            oy3Var.setDrawable(zo2Var);
            return;
        }
        ArrayList arrayList3 = this.w;
        long longValue = i >= arrayList3.size() ? 0L : ((Long) arrayList3.get(i)).longValue();
        if (document == null && longValue == 0) {
            return;
        }
        int i6 = zy3Var.a;
        if (i6 != 0) {
            oy3Var.a(null, i6 == 1);
            oy3Var.setSticker(document);
            return;
        }
        if (document != null) {
            oy3Var.setSticker(null);
            oy3Var.a(document, zy3Var.a == 1);
            return;
        }
        oy3Var.setSticker(null);
        boolean z = zy3Var.a == 1;
        if (oy3Var.h != longValue) {
            pm pmVar = oy3Var.d;
            if (pmVar != null) {
                pmVar.o(oy3Var);
            }
            if (longValue == 0) {
                oy3Var.b = false;
                oy3Var.h = 0L;
                oy3Var.d = null;
                return;
            }
            oy3Var.b = true;
            oy3Var.h = longValue;
            pm m = pm.m(oy3Var.c, longValue, null, ae6.e(z ? 1 : 16388) ? 3 : 13);
            oy3Var.d = m;
            if (oy3Var.w) {
                m.b(oy3Var);
            }
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
        View view;
        zy3 zy3Var = this.O;
        kz3 kz3Var = zy3Var.s;
        if (i == 0) {
            view = new View(zy3Var.getContext());
        } else if (i == 1) {
            Context context = zy3Var.getContext();
            int i2 = kz3.y1;
            view = new bcb(context, true, false, kz3Var.H0, false);
        } else if (i == 3) {
            Context context2 = zy3Var.getContext();
            boolean z = zy3Var.a == 0;
            vy3 vy3Var = new vy3(context2);
            vy3Var.b = -1;
            lf0 lf0Var = new lf0(context2);
            vy3Var.a = lf0Var;
            vy3Var.addView(lf0Var, b1f.e(36, 36, 17));
            TextView textView = new TextView(context2);
            textView.setTextSize(1, 14.0f);
            textView.setTextColor(-8553090);
            textView.setText(jh6.M0(z ? 2131747875 : 2131747811, null));
            vy3Var.addView(textView, b1f.d(-2, -2.0f, 17, 0.0f, 34.0f, 0.0f, 0.0f));
            view = vy3Var;
        } else if (i == 4) {
            iz3 iz3Var = new iz3(kz3Var, zy3Var.getContext());
            kz3Var.x1.add(iz3Var);
            iz3Var.e = new gy3(kz3Var, (byte) 2);
            view = iz3Var;
        } else {
            view = new oy3(zy3Var.getContext(), zy3Var.b);
        }
        return new ie9(view);
    }
}
