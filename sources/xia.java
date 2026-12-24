// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xia extends to9 {
    public final /* synthetic */ xja c;

    public xia(xja xjaVar) {
        this.c = xjaVar;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int i = vp9Var.f;
        return i == 2 || i == 1 || i == 3 || i == 8;
    }

    @Override // zo9
    public final int b() {
        return this.c.y0;
    }

    @Override // zo9
    public final long c(int i) {
        return Math.abs(((Long) this.c.z0.get(i)).longValue());
    }

    @Override // zo9
    public final int d(int i) {
        xja xjaVar = this.c;
        if (i == xjaVar.a) {
            return 7;
        }
        if (i >= xjaVar.b && i < xjaVar.c) {
            return 1;
        }
        if (i >= xjaVar.d && i < xjaVar.e) {
            return 1;
        }
        if (i >= xjaVar.I && i < xjaVar.J) {
            return 1;
        }
        if (i >= xjaVar.r && i < xjaVar.s) {
            return 3;
        }
        if (xjaVar.C0.indexOfKey(i) >= 0) {
            return 4;
        }
        if (xjaVar.D0.indexOfKey(i) >= 0) {
            return 5;
        }
        if (i == xjaVar.w) {
            return 6;
        }
        if (xjaVar.A0.indexOfKey(i) >= 0 || i == xjaVar.f || i == xjaVar.H || i == xjaVar.n || i == xjaVar.h || i == xjaVar.y) {
            return 0;
        }
        return i == xjaVar.x ? 8 : 3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:229:0x079c  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x07e0  */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [android.animation.ValueAnimator, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v26 */
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
        boolean z;
        TLRPC.Document document;
        int i2;
        boolean z2;
        co coVar;
        int cacheType;
        int cacheType2;
        d84 d84Var;
        ?? r3;
        int i3;
        ?? r11;
        boolean z3;
        String a0;
        pm9 pm9Var;
        int cacheType3;
        int i4;
        String str;
        xja xjaVar = this.c;
        ArrayList arrayList = xjaVar.K0;
        ArrayList arrayList2 = xjaVar.O0;
        ArrayList arrayList3 = xjaVar.J0;
        SparseIntArray sparseIntArray = xjaVar.A0;
        boolean z4 = xjaVar.R0;
        ArrayList arrayList4 = xjaVar.H0;
        int i5 = xjaVar.d0;
        ArrayList arrayList5 = xjaVar.Q0;
        via viaVar = xjaVar.l0;
        HashSet hashSet = xjaVar.O;
        int i6 = xjaVar.c0;
        ArrayList arrayList6 = xjaVar.I0;
        int i7 = vp9Var.f;
        View view = vp9Var.a;
        if (i7 == 8) {
            hja hjaVar = (hja) view;
            hjaVar.c = i;
            hjaVar.N = hashSet.contains(0L);
            return;
        }
        ValueAnimator valueAnimator = xjaVar.Z1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        if (i7 == 6) {
            TextView textView = (TextView) view;
            if (xjaVar.T0 != null) {
                long intValue = r0.intValue() * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i8 = calendar.get(6);
                    int i9 = calendar.get(1);
                    calendar.setTimeInMillis(intValue);
                    str = (calendar.get(6) == i8 && i9 == calendar.get(1)) ? xo6.a0(null, null, 2131743555, xo6.D0().o0().format(new Date(intValue))) : Math.abs(System.currentTimeMillis() - intValue) < 31536000000L ? xo6.D0().v0().format(new Date(intValue)) : xo6.D0().h0().format(new Date(intValue));
                    i4 = 1;
                } catch (Exception e) {
                    i4 = 1;
                    tk4.g(e, true);
                    str = "LOC_ERR";
                }
                Object[] objArr = new Object[i4];
                objArr[0] = str;
                textView.setText(xo6.a0("EmojiStatusExpireHint", null, 2131751088, objArr));
                return;
            }
            return;
        }
        if (i7 == 0) {
            dja djaVar = (dja) view;
            if (i == xjaVar.y) {
                djaVar.a(xo6.M0(2131745201, null), false);
                djaVar.c.setVisibility(8);
                return;
            }
            if (i == xjaVar.f) {
                djaVar.a(xo6.M0(2131745922, null), false);
                djaVar.c.setVisibility(8);
                return;
            }
            if (i == xjaVar.H) {
                djaVar.a(xo6.M0(2131744326, null), false);
                djaVar.c.setVisibility(8);
                return;
            }
            djaVar.c.setVisibility(8);
            if (i == xjaVar.h) {
                djaVar.a(xo6.M0(2131746662, null), false);
                return;
            }
            if (i == xjaVar.n) {
                djaVar.a(xo6.M0(2131751098, null), false);
                return;
            }
            int i10 = sparseIntArray.get(i);
            if (i10 < 0) {
                djaVar.a(null, false);
                return;
            }
            d84 d84Var2 = (d84) arrayList5.get(i10);
            if (d84Var2.d != null) {
                x57.e0(i6).o0(d84Var2.d, false);
                d84Var2.d = null;
            }
            djaVar.a(d84Var2.b.title, (i5 == 5 || i5 == 7 || i5 == 6 || d84Var2.e || hwc.h(i6).p()) ? false : true);
            return;
        }
        if (i7 == 1) {
            hja hjaVar2 = (hja) view;
            hjaVar2.c = i;
            ImageReceiver imageReceiver = hjaVar2.h;
            int i11 = xjaVar.b;
            if (i < i11 || i >= xjaVar.c) {
                int i12 = xjaVar.I;
                pm9Var = (i < i12 || i >= xjaVar.J) ? (pm9) xjaVar.L0.get(i - xjaVar.d) : (pm9) xjaVar.N0.get(i - i12);
            } else {
                pm9Var = (pm9) xjaVar.M0.get(i - i11);
            }
            if (i5 == 13) {
                hjaVar2.b = false;
                hjaVar2.y = true;
                hjaVar2.x = pm9Var;
                hjaVar2.setDrawable(u24.g(pm9Var.f));
                hjaVar2.d(xjaVar.N.contains(pm9Var), false);
                return;
            }
            hjaVar2.a(viaVar);
            hjaVar2.y = true;
            hjaVar2.x = pm9Var;
            hjaVar2.d(xjaVar.N.contains(pm9Var), false);
            hjaVar2.b = false;
            if (pm9Var.b || pm9Var.f == null) {
                hjaVar2.r = false;
                hjaVar2.e = new co(pm9Var.g, (Paint.FontMetricsInt) null);
                hjaVar2.d = null;
                hjaVar2.f.f();
                imageReceiver.f();
                Drawable drawable = (Drawable) viaVar.m3.get(hjaVar2.e.getDocumentId());
                if (drawable == null) {
                    cacheType3 = xjaVar.getCacheType();
                    if (cacheType3 == 3 && pm9Var.e) {
                        cacheType3 = 27;
                    }
                    drawable = rn.m(i6, hjaVar2.e.getDocumentId(), null, cacheType3);
                    viaVar.m3.put(hjaVar2.e.getDocumentId(), drawable);
                }
                hjaVar2.setDrawable(drawable);
            } else {
                hjaVar2.r = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) x57.e0(i6).r.get(pm9Var.f);
                if (tL_availableReaction != null) {
                    q0c f = hw3.f(tL_availableReaction.activate_animation, l8c.g6, 0.2f, null);
                    boolean e2 = ol6.e(8200);
                    ImageReceiver imageReceiver2 = hjaVar2.f;
                    TLRPC.Document document2 = tL_availableReaction.select_animation;
                    if (e2) {
                        pm9 pm9Var2 = pm9Var;
                        imageReceiver2.X(xz5.b(document2), "60_60_pcache", xz5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", pm9Var2, 0);
                        pm9Var = pm9Var2;
                    } else {
                        imageReceiver2.Y(xz5.b(document2), "60_60_firstframe", null, null, f, 0L, "tgs", pm9Var, 0);
                    }
                    x57.e0(i6);
                    x57.p1(imageReceiver, xz5.b(tL_availableReaction.around_animation), lm9.a());
                } else {
                    hjaVar2.f.f();
                    imageReceiver.f();
                }
                hjaVar2.e = null;
                hjaVar2.d = null;
                hjaVar2.setDrawable(null);
                gja gjaVar = hjaVar2.L;
                if (gjaVar != null) {
                    gjaVar.setVisibility(8);
                    hjaVar2.L.setImageReceiver(null);
                }
            }
            if (!hwc.h(i6).p() && i5 == 14 && pm9Var.b && pm9Var.d) {
                hjaVar2.b();
                hjaVar2.L.setVisibility(0);
                hjaVar2.setEmojicon(null);
                return;
            }
            if (pm9Var.e) {
                hjaVar2.setEmojicon(pm9Var.f);
            } else {
                hjaVar2.setEmojicon(null);
            }
            gja gjaVar2 = hjaVar2.L;
            if (gjaVar2 != null) {
                gjaVar2.setVisibility(4);
                return;
            }
            return;
        }
        if (i7 == 4) {
            cja cjaVar = (cja) view;
            int i13 = xjaVar.C0.get(i);
            d84 d84Var3 = (i13 < 0 || i13 >= arrayList5.size()) ? null : (d84) arrayList5.get(i13);
            if (i13 == -1) {
                xjaVar.K = cjaVar;
                cjaVar.a.setText("+" + ((arrayList4.size() - 40) + (z4 ? 1 : 0) + 1));
                return;
            }
            cja cjaVar2 = xjaVar.K;
            if (d84Var3 == null) {
                if (cjaVar2 == cjaVar) {
                    xjaVar.K = null;
                    return;
                }
                return;
            } else {
                if (cjaVar2 == cjaVar) {
                    xjaVar.K = null;
                }
                TextView textView2 = cjaVar.a;
                StringBuilder sb = new StringBuilder("+");
                sb.append(d84Var3.c.size() - 23);
                textView2.setText(sb.toString());
                return;
            }
        }
        if (i7 == 5) {
            bja bjaVar = (bja) view;
            int i14 = xjaVar.D0.get(i);
            if (i14 < 0 || i14 >= arrayList5.size() || (d84Var = (d84) arrayList5.get(i14)) == null) {
                return;
            }
            String str2 = d84Var.b.title;
            boolean z5 = (d84Var.e || hwc.h(i6).p()) ? false : true;
            boolean z6 = d84Var.f;
            wf wfVar = new wf((Object) this, (Object) d84Var, i14, (byte) 15);
            q19 q19Var = bjaVar.c;
            FrameLayout frameLayout = bjaVar.a;
            bjaVar.d = str2;
            if (z5) {
                i3 = 8;
                frameLayout.setVisibility(8);
                r3 = 0;
                q19Var.setVisibility(0);
                r11 = 0;
                q19Var.b(xo6.a0("UnlockPremiumEmojiPack", null, 2131743308, str2), wfVar, false);
            } else {
                r3 = 0;
                i3 = 8;
                r11 = 0;
                q19Var.setVisibility(8);
                frameLayout.setVisibility(0);
                frameLayout.setOnClickListener(wfVar);
            }
            if (z6) {
                a0 = xo6.M0(2131754355, r11);
                z3 = true;
            } else {
                z3 = true;
                Object[] objArr2 = new Object[1];
                objArr2[r3] = bjaVar.d;
                a0 = xo6.a0("AddStickersCount", r11, 2131754381, objArr2);
            }
            bjaVar.b.c(a0, r3, z3);
            frameLayout.setContentDescription(a0);
            ValueAnimator valueAnimator2 = bjaVar.e;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                bjaVar.e = r11;
            }
            frameLayout.setEnabled(!z6);
            frameLayout.setAlpha(z6 ? 0.6f : 1.0f);
            ValueAnimator valueAnimator3 = bjaVar.n;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                bjaVar.n = null;
            }
            Boolean bool = bjaVar.h;
            if (bool == null || bool.booleanValue() != z5) {
                bjaVar.h = Boolean.valueOf(z5);
                float f2 = z5 ? 1.0f : 0.0f;
                bjaVar.f = f2;
                frameLayout.setAlpha(1.0f - f2);
                q19Var.setAlpha(bjaVar.f);
                q19Var.setScaleX(bjaVar.f);
                q19Var.setScaleY(bjaVar.f);
                q19Var.setVisibility(bjaVar.h.booleanValue() ? 0 : i3);
                return;
            }
            return;
        }
        if (i7 == 7 || i7 == 9) {
            return;
        }
        hja hjaVar3 = (hja) view;
        hjaVar3.s = null;
        hjaVar3.w = null;
        hjaVar3.a = false;
        hjaVar3.c = i;
        hjaVar3.setPadding(cn.M(1.0f), cn.M(1.0f), cn.M(1.0f), cn.M(1.0f));
        int size = ((i5 == 4 && xjaVar.U) || i5 == 6) ? arrayList3.size() : (i5 == 4 || i5 == 3) ? arrayList4.size() : (arrayList4.size() <= 40 || xjaVar.G0) ? arrayList4.size() + (z4 ? 1 : 0) : 40;
        if (z4) {
            if (i == (xjaVar.a != -1 ? 1 : 0) + (xjaVar.w != -1 ? 1 : 0)) {
                z2 = hashSet.contains(null);
                hjaVar3.a = true;
                hjaVar3.setPadding(cn.M(5.0f), cn.M(5.0f), cn.M(5.0f), cn.M(5.0f));
                hjaVar3.e = null;
                hjaVar3.d = null;
                hjaVar3.S = false;
                ImageReceiver imageReceiver3 = hjaVar3.f;
                if (imageReceiver3 != null) {
                    imageReceiver3.f();
                }
                coVar = hjaVar3.e;
                if (coVar == null) {
                    rn rnVar = (rn) viaVar.m3.get(coVar.getDocumentId());
                    if (rnVar == null) {
                        if (hjaVar3.e.document != null) {
                            cacheType2 = xjaVar.getCacheType();
                            rnVar = rn.l(i6, cacheType2, hjaVar3.e.document);
                        } else {
                            cacheType = xjaVar.getCacheType();
                            rnVar = rn.m(i6, hjaVar3.e.getDocumentId(), null, cacheType);
                        }
                        viaVar.m3.put(hjaVar3.e.getDocumentId(), rnVar);
                    }
                    hjaVar3.setDrawable(rnVar);
                } else {
                    hjaVar3.setDrawable(null);
                }
                hjaVar3.d(z2, false);
            }
        }
        if (i5 == 13) {
            if ((i - (xjaVar.a != -1 ? 1 : 0)) - (xjaVar.w != -1 ? 1 : 0) < arrayList.size()) {
                String str3 = (String) arrayList.get(((i - (xjaVar.a != -1 ? 1 : 0)) - (xjaVar.w != -1 ? 1 : 0)) - (z4 ? 1 : 0));
                hjaVar3.b = false;
                hjaVar3.y = false;
                hjaVar3.x = pm9.b(str3);
                hjaVar3.setDrawable(u24.g(str3));
                hjaVar3.d(xjaVar.N.contains(hjaVar3.x), false);
                return;
            }
        }
        int i15 = xjaVar.a;
        int i16 = i - (i15 != -1 ? 1 : 0);
        int i17 = xjaVar.w;
        if (i16 - (i17 != -1 ? 1 : 0) < size) {
            int i18 = ((i - (i15 != -1 ? 1 : 0)) - (i17 != -1 ? 1 : 0)) - (z4 ? 1 : 0);
            if (i5 == 4 && xjaVar.U) {
                hjaVar3.c((TLRPC.Document) arrayList3.get(i18), viaVar);
            } else {
                if (i5 == 6) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList3.get(i18);
                    hjaVar3.c(document3, viaVar);
                    if (document3 != null && hashSet.contains(Long.valueOf(document3.id))) {
                        z = true;
                    }
                } else {
                    co coVar2 = (co) arrayList4.get(i18);
                    hjaVar3.e = coVar2;
                    hjaVar3.d = coVar2 == null ? null : coVar2.document;
                    z = coVar2 != null && hashSet.contains(Long.valueOf(coVar2.getDocumentId()));
                    hjaVar3.S = false;
                    ImageReceiver imageReceiver4 = hjaVar3.f;
                    if (imageReceiver4 != null) {
                        imageReceiver4.f();
                    }
                }
                z2 = z;
            }
            z = false;
            z2 = z;
        } else {
            if (arrayList6.isEmpty() || (i2 = i - xjaVar.r) < 0 || i2 >= arrayList6.size()) {
                if (!arrayList2.isEmpty()) {
                    if (((((i - (xjaVar.a != -1 ? 1 : 0)) - (xjaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) >= 0) {
                        if (((((i - (xjaVar.a != -1 ? 1 : 0)) - (xjaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) < arrayList2.size()) {
                            co coVar3 = (co) arrayList2.get(((((i - (xjaVar.a != -1 ? 1 : 0)) - (xjaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1));
                            hjaVar3.e = coVar3;
                            hjaVar3.d = coVar3 == null ? null : coVar3.document;
                            z = coVar3 != null && hashSet.contains(Long.valueOf(coVar3.getDocumentId()));
                            hjaVar3.S = false;
                            ImageReceiver imageReceiver5 = hjaVar3.f;
                            if (imageReceiver5 != null) {
                                imageReceiver5.f();
                            }
                        }
                    }
                }
                for (int i19 = 0; i19 < sparseIntArray.size(); i19++) {
                    int keyAt = sparseIntArray.keyAt(i19);
                    int valueAt = sparseIntArray.valueAt(i19);
                    d84 d84Var4 = valueAt >= 0 ? (d84) arrayList5.get(valueAt) : null;
                    if (d84Var4 != null) {
                        boolean z7 = d84Var4.h;
                        ArrayList arrayList7 = d84Var4.c;
                        int size2 = z7 ? arrayList7.size() : Math.min(arrayList7.size(), 24);
                        int i20 = (i - keyAt) - 1;
                        if (i20 >= 0 && i20 < size2 && (document = (TLRPC.Document) d84Var4.c.get(i20)) != null) {
                            if (xjaVar.U) {
                                hjaVar3.c(document, xjaVar.m0);
                            } else {
                                hjaVar3.S = false;
                                ImageReceiver imageReceiver6 = hjaVar3.f;
                                if (imageReceiver6 != null) {
                                    imageReceiver6.f();
                                }
                                hjaVar3.e = new co(document, (Paint.FontMetricsInt) null);
                            }
                            hjaVar3.d = document;
                        }
                    }
                }
                co coVar4 = hjaVar3.e;
                if (coVar4 != null && hashSet.contains(Long.valueOf(coVar4.getDocumentId()))) {
                    z = true;
                }
                z = false;
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList6.get(i - xjaVar.r);
                TLRPC.Document document4 = tL_starGiftUnique.getDocument();
                hjaVar3.e = new co(document4, (Paint.FontMetricsInt) null);
                hjaVar3.d = document4;
                hjaVar3.s = tL_starGiftUnique;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) ygb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                if (stargiftattributebackdrop != null) {
                    hjaVar3.w = Integer.valueOf(stargiftattributebackdrop.pattern_color | (-1879048192));
                }
                z = hjaVar3.e != null && hashSet.contains(Long.valueOf(tL_starGiftUnique.id));
                hjaVar3.S = false;
                ImageReceiver imageReceiver7 = hjaVar3.f;
                if (imageReceiver7 != null) {
                    imageReceiver7.f();
                }
            }
            z2 = z;
        }
        coVar = hjaVar3.e;
        if (coVar == null) {
        }
        hjaVar3.d(z2, false);
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        ValueAnimator valueAnimator;
        xja xjaVar = this.c;
        int i2 = xjaVar.d0;
        h8c h8cVar = xjaVar.d1;
        if (i == 0) {
            view = new dja(xjaVar, xjaVar.getContext(), i2 == 6);
        } else if (i == 2) {
            view = new ImageView(xjaVar.getContext());
        } else if (i == 3 || i == 1 || i == 8) {
            hja hjaVar = new hja(xjaVar, xjaVar.getContext());
            if (i == 8) {
                hjaVar.S = true;
                ImageReceiver imageReceiver = new ImageReceiver(hjaVar);
                hjaVar.f = imageReceiver;
                hjaVar.n = imageReceiver;
                imageReceiver.f0(xjaVar.R);
                xjaVar.S = hjaVar;
                hjaVar.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
            }
            view = hjaVar;
        } else if (i == 4) {
            Context context = xjaVar.getContext();
            cja cjaVar = new cja(context);
            TextView textView = new TextView(context);
            cjaVar.a = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(-1);
            int s = xjaVar.k1 ? l8c.s(xjaVar.j1, l8c.q1(0.4f, l8c.v0(null, l8c.X5, false))) : or2.p(l8c.v0(null, l8c.Ff, false), 99);
            if (xjaVar.k1) {
                textView.setBackground(l8c.Z(cn.M(11.0f), s));
            } else {
                ShapeDrawable Z = l8c.Z(cn.M(11.0f), s);
                j9c g = n9c.g(l8c.Ff, 99);
                textView.setBackground(Z);
                n9c.j(textView, Z, g, null, null);
            }
            textView.setTypeface(cn.o());
            textView.setPadding(cn.M(4.0f), cn.M(1.66f), cn.M(4.0f), cn.M(2.0f));
            cjaVar.addView(textView, mgf.e(-2, -2, 17));
            view = cjaVar;
        } else if (i == 5) {
            bja bjaVar = new bja(xjaVar.getContext());
            nk nkVar = new nk(bjaVar.getContext(), false, false, false, (byte) 3);
            bjaVar.b = nkVar;
            nkVar.b(0.3f, 250L, m93.h);
            nkVar.setTextSize(cn.M(14.0f));
            nkVar.setTypeface(cn.o());
            n9c.U(nkVar, l8c.Bi, h8cVar);
            nkVar.setGravity(17);
            FrameLayout frameLayout = new FrameLayout(bjaVar.getContext());
            bjaVar.a = frameLayout;
            int i3 = l8c.xi;
            l4a e = d8c.e(l8c.u0(i3, h8cVar), 8.0f);
            j9c M = n9c.M(i3);
            j9c e2 = n9c.e(i3);
            frameLayout.setBackground(e);
            n9c.j(frameLayout, e, M, e2, h8cVar);
            frameLayout.addView(nkVar, mgf.e(-1, -2, 17));
            bjaVar.addView(frameLayout, mgf.c(-1.0f, -1));
            q19 q19Var = new q19(h8cVar, bjaVar.getContext(), false);
            bjaVar.c = q19Var;
            q19Var.setIcon(R.raw.unlock_icon);
            bjaVar.addView(q19Var, mgf.c(-1.0f, -1));
            view = bjaVar;
        } else if (i == 6) {
            wi9 wi9Var = new wi9(xjaVar.getContext(), (byte) 1);
            wi9Var.setTextSize(1, 13.0f);
            if (i2 == 3) {
                wi9Var.setText(xo6.M0(2131745201, null));
            } else if (i2 == 0 || i2 == 12 || i2 == 9 || i2 == 10) {
                wi9Var.setText(xo6.M0(2131751099, null));
            } else {
                wi9Var.setText(xo6.M0(2131745941, null));
            }
            wi9Var.setGravity(17);
            n9c.X(wi9Var, l8c.s6, h8cVar);
            view = wi9Var;
        } else if (i == 7) {
            View ws4Var = new ws4(xjaVar.getContext(), 52, (byte) 0);
            ws4Var.setTag("searchbox");
            view = ws4Var;
        } else {
            view = new hja(xjaVar, xjaVar.getContext());
        }
        if (xjaVar.a0 || ((valueAnimator = xjaVar.Z1) != null && valueAnimator.isRunning())) {
            view.setScaleX(0.0f);
            view.setScaleY(0.0f);
        }
        return new eo9(view);
    }
}
