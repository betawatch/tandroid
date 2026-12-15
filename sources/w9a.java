// default package

import android.animation.ValueAnimator;
import android.graphics.Paint;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class w9a extends dg9 {
    public int c;
    public int d;
    public int h;
    public final /* synthetic */ naa s;
    public int e = -1;
    public int f = -1;
    public int n = 1;
    public final ArrayList r = new ArrayList();

    public w9a(naa naaVar) {
        this.s = naaVar;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
        return i == 3 || i == 4;
    }

    public final void E(boolean z) {
        naa naaVar = this.s;
        int i = naaVar.a0;
        ArrayList arrayList = this.r;
        new ArrayList(arrayList);
        this.h = -1;
        this.c = -1;
        boolean z2 = false;
        this.n = 0;
        arrayList.clear();
        ArrayList arrayList2 = naaVar.C1;
        byte b = 1;
        if (arrayList2 != null) {
            if (i == 4 && !arrayList2.isEmpty()) {
                int i2 = this.n;
                this.n = i2 + 1;
                this.e = i2;
                arrayList.add(1);
            }
            this.d = this.n;
            for (int i3 = 0; i3 < naaVar.C1.size(); i3++) {
                this.n++;
                arrayList.add(Integer.valueOf(Objects.hash(-4342, naaVar.C1.get(i3))));
            }
        }
        if (i == 14) {
            ArrayList arrayList3 = naaVar.D1;
            if (arrayList3 != null && !arrayList3.isEmpty()) {
                int i4 = this.n;
                this.n = i4 + 1;
                this.f = i4;
                arrayList.add(2);
                this.c = this.n;
                for (int i5 = 0; i5 < naaVar.D1.size(); i5++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, naaVar.D1.get(i5))));
                }
            }
        } else {
            ArrayList arrayList4 = naaVar.E1;
            if (arrayList4 != null) {
                if (i == 4 && !arrayList4.isEmpty()) {
                    int i6 = this.n;
                    this.n = i6 + 1;
                    this.f = i6;
                    arrayList.add(2);
                }
                this.c = this.n;
                for (int i7 = 0; i7 < naaVar.E1.size(); i7++) {
                    this.n++;
                    arrayList.add(Integer.valueOf(Objects.hash(-7453, naaVar.E1.get(i7))));
                }
            }
        }
        ArrayList arrayList5 = naaVar.F1;
        if (arrayList5 != null) {
            int i8 = this.n;
            this.h = i8;
            this.n = arrayList5.size() + i8;
        }
        f();
        if (naaVar.A1 && this.n == 0) {
            z2 = true;
        }
        if (naaVar.I1 != z2) {
            naaVar.I1 = z2;
            ValueAnimator valueAnimator = naaVar.J1;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            naaVar.J1 = ofFloat;
            ofFloat.addUpdateListener(new s8a(naaVar, z2, b));
            naaVar.J1.addListener(new f9a(naaVar, z2, b));
            naaVar.J1.setInterpolator(f73.h);
            naaVar.J1.setDuration(100L);
            naaVar.J1.start();
            if (z2) {
                naa.D(naaVar.W, naaVar.m0);
            }
        }
    }

    @Override // jg9
    public final int b() {
        return this.n;
    }

    @Override // jg9
    public final int d(int i) {
        int i2;
        naa naaVar = this.s;
        int i3 = naaVar.a0;
        if (i == this.e || i == this.f) {
            return 6;
        }
        if (i3 == 14) {
            ArrayList arrayList = naaVar.D1;
            if (arrayList != null && i >= (i2 = this.c) && i - i2 < arrayList.size()) {
                return 4;
            }
        } else {
            if (i > this.c && (i - r2) - 1 < naaVar.E1.size()) {
                return 5;
            }
        }
        ArrayList arrayList2 = naaVar.C1;
        if (arrayList2 == null) {
            return 3;
        }
        if (i > this.d && (i - r3) - 1 < arrayList2.size() && (i3 == 13 || ((yd9) naaVar.C1.get((i - this.d) - 1)).g != 0)) {
            return 3;
        }
        int i4 = i - this.h;
        if (i4 < 0 || i4 >= naaVar.F1.size()) {
            return 4;
        }
        return !(naaVar.F1.get(i - this.h) instanceof kaa) ? 3 : 6;
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        TLRPC.Document document;
        Long l;
        int i2;
        boolean contains;
        int cacheType;
        int i3;
        yd9 yd9Var;
        int cacheType2;
        int i4;
        int indexOf;
        naa naaVar = this.s;
        HashSet hashSet = naaVar.L;
        int i5 = naaVar.a0;
        int i6 = naaVar.W;
        z8a z8aVar = naaVar.j0;
        int i7 = fh9Var.f;
        View view = fh9Var.a;
        if (i7 == 6) {
            r9a r9aVar = (r9a) view;
            ArrayList arrayList = naaVar.F1;
            if (arrayList != null && (i4 = i - this.h) >= 0 && i4 < arrayList.size()) {
                TLRPC.Document document2 = (TLRPC.Document) naaVar.F1.get(i - this.h);
                if (document2 instanceof kaa) {
                    CharSequence charSequence = ((kaa) document2).a;
                    String str = naaVar.B1;
                    r9aVar.getClass();
                    if (charSequence != null && str != null && (indexOf = charSequence.toString().toLowerCase().indexOf(str.toLowerCase())) >= 0) {
                        SpannableString spannableString = new SpannableString(charSequence);
                        spannableString.setSpan(new ForegroundColorSpan(eyb.u0(eyb.Gf, r9aVar.f.a1)), indexOf, str.length() + indexOf, 33);
                        charSequence = spannableString;
                    }
                    r9aVar.a.setText(charSequence);
                    r9aVar.b(false);
                }
            } else if (i == this.e) {
                r9aVar.a(ii6.M0(2131751155, null), false);
            } else if (i5 == 14) {
                r9aVar.a(ii6.M0(2131744436, null), false);
            } else {
                r9aVar.a(ii6.M0(2131754751, null), false);
            }
            r9aVar.c.setVisibility(8);
            return;
        }
        if (i7 == 5) {
            TLRPC.Document document3 = (TLRPC.Document) naaVar.E1.get((i - this.c) - 1);
            v9a v9aVar = (v9a) view;
            v9aVar.a(z8aVar);
            v9aVar.h.Z(tt5.b(document3), "100_100_firstframe", null, null, ls3.f(document3, eyb.g6, 0.2f, null), 0L, "tgs", document3, 0);
            v9aVar.R = true;
            v9aVar.d = document3;
            v9aVar.e = null;
            return;
        }
        if (i7 != 4) {
            if (i7 == 3) {
                v9a v9aVar2 = (v9a) view;
                v9aVar2.a = false;
                v9aVar2.c = i;
                v9aVar2.setPadding(bm.M(1.0f), bm.M(1.0f), bm.M(1.0f), bm.M(1.0f));
                v9aVar2.setDrawable(null);
                ArrayList arrayList2 = naaVar.C1;
                if (arrayList2 == null || i < 0 || i >= arrayList2.size()) {
                    ArrayList arrayList3 = naaVar.F1;
                    if (arrayList3 != null && (i2 = i - this.h) >= 0 && i2 < arrayList3.size()) {
                        document = (TLRPC.Document) naaVar.F1.get(i - this.h);
                        if (!(document instanceof kaa)) {
                            l = null;
                        }
                    }
                    document = null;
                    l = null;
                } else {
                    yd9 yd9Var2 = (yd9) naaVar.C1.get(i);
                    v9aVar2.y = yd9Var2;
                    long j = yd9Var2.g;
                    if (j == 0) {
                        boolean contains2 = naaVar.K.contains(yd9Var2);
                        v9aVar2.E = true;
                        v9aVar2.setDrawable(ry3.g(yd9Var2.f));
                        v9aVar2.d(contains2, false);
                        return;
                    }
                    l = Long.valueOf(j);
                    if (i5 == 14 && !glc.h(i6).p() && yd9Var2.b && yd9Var2.d) {
                        v9aVar2.b();
                        v9aVar2.K.setVisibility(0);
                    } else {
                        u9a u9aVar = v9aVar2.K;
                        if (u9aVar != null) {
                            u9aVar.setVisibility(4);
                        }
                    }
                    document = null;
                }
                if (l == null && document == null) {
                    contains = false;
                } else {
                    if (document != null) {
                        v9aVar2.e = new bn(document, (Paint.FontMetricsInt) null);
                        v9aVar2.d = document;
                        contains = hashSet.contains(Long.valueOf(document.id));
                    } else {
                        bn bnVar = new bn(l.longValue(), (Paint.FontMetricsInt) null);
                        v9aVar2.e = bnVar;
                        v9aVar2.d = bnVar.document;
                        contains = hashSet.contains(l);
                    }
                    qm qmVar = (qm) z8aVar.m3.get(v9aVar2.e.getDocumentId());
                    if (qmVar == null) {
                        cacheType = naaVar.getCacheType();
                        qmVar = qm.m(i6, v9aVar2.e.getDocumentId(), null, cacheType);
                        z8aVar.m3.put(v9aVar2.e.getDocumentId(), qmVar);
                    }
                    v9aVar2.setDrawable(qmVar);
                }
                v9aVar2.d(contains, false);
                return;
            }
            return;
        }
        v9a v9aVar3 = (v9a) view;
        v9aVar3.c = i;
        ImageReceiver imageReceiver = v9aVar3.n;
        ArrayList arrayList4 = naaVar.C1;
        if (arrayList4 == null || i < 0 || i >= arrayList4.size()) {
            ArrayList arrayList5 = naaVar.D1;
            if (arrayList5 == null || i < (i3 = this.c) || i - i3 >= arrayList5.size()) {
                return;
            } else {
                yd9Var = (yd9) naaVar.D1.get(i - this.c);
            }
        } else {
            yd9Var = (yd9) naaVar.C1.get(i);
        }
        if (v9aVar3.h == null) {
            ImageReceiver imageReceiver2 = new ImageReceiver(v9aVar3);
            v9aVar3.h = imageReceiver2;
            imageReceiver2.m0(7);
            v9aVar3.h.I();
        }
        v9aVar3.h.p0(z8aVar);
        v9aVar3.y = yd9Var;
        v9aVar3.E = false;
        v9aVar3.d(naaVar.K.contains(yd9Var), false);
        v9aVar3.b = false;
        v9aVar3.invalidate();
        if (i5 == 13) {
            v9aVar3.setDrawable(ry3.g(yd9Var.f));
        } else if (yd9Var.b || yd9Var.f == null) {
            v9aVar3.s = false;
            v9aVar3.e = new bn(yd9Var.g, (Paint.FontMetricsInt) null);
            v9aVar3.d = null;
            v9aVar3.h.f();
            imageReceiver.f();
            qm qmVar2 = (qm) z8aVar.m3.get(v9aVar3.e.getDocumentId());
            if (qmVar2 == null) {
                cacheType2 = naaVar.getCacheType();
                qmVar2 = qm.m(i6, v9aVar3.e.getDocumentId(), null, cacheType2);
                z8aVar.m3.put(v9aVar3.e.getDocumentId(), qmVar2);
            }
            v9aVar3.setDrawable(qmVar2);
        } else {
            v9aVar3.s = true;
            TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) qy6.d0(i6).r.get(yd9Var.f);
            if (tL_availableReaction != null) {
                lqb f = ls3.f(tL_availableReaction.activate_animation, eyb.g6, 0.2f, null);
                boolean e = ze6.e(8200);
                ImageReceiver imageReceiver3 = v9aVar3.h;
                TLRPC.Document document4 = tL_availableReaction.select_animation;
                if (e) {
                    yd9 yd9Var3 = yd9Var;
                    imageReceiver3.Y(tt5.b(document4), "60_60_pcache", tt5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", yd9Var3, 0);
                    yd9Var = yd9Var3;
                } else {
                    imageReceiver3.Z(tt5.b(document4), "60_60_firstframe", null, null, f, 0L, "tgs", yd9Var, 0);
                }
                qy6.d0(i6);
                qy6.o1(imageReceiver, tt5.b(tL_availableReaction.around_animation), ud9.a());
            } else {
                v9aVar3.h.f();
                imageReceiver.f();
            }
            v9aVar3.e = null;
            v9aVar3.d = null;
            v9aVar3.setDrawable(null);
            u9a u9aVar2 = v9aVar3.K;
            if (u9aVar2 != null) {
                u9aVar2.setVisibility(8);
                v9aVar3.K.setImageReceiver(null);
            }
            if (tL_availableReaction == null && yd9Var.b) {
                v9aVar3.setDrawable(ry3.g(yd9Var.f));
            }
        }
        if (!glc.h(i6).p() && i5 == 14 && yd9Var.b && yd9Var.d) {
            v9aVar3.b();
            v9aVar3.K.setVisibility(0);
            v9aVar3.setEmojicon(null);
            return;
        }
        if (yd9Var.e) {
            v9aVar3.setEmojicon(yd9Var.f);
        } else {
            v9aVar3.setEmojicon(null);
        }
        u9a u9aVar3 = v9aVar3.K;
        if (u9aVar3 != null) {
            u9aVar3.setVisibility(4);
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        View v9aVar;
        naa naaVar = this.s;
        if (i == 6) {
            v9aVar = new r9a(naaVar, naaVar.getContext(), naaVar.a0 == 6);
        } else if (i == 7) {
            v9aVar = new n82(naaVar.getContext(), (byte) 25);
            v9aVar.setTag("searchbox");
        } else {
            v9aVar = new v9a(naaVar, naaVar.getContext());
        }
        if (naaVar.g()) {
            v9aVar.setScaleX(0.0f);
            v9aVar.setScaleY(0.0f);
        }
        return new of9(v9aVar);
    }
}
