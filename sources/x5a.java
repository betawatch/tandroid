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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class x5a extends lc9 {
    public final /* synthetic */ y6a c;

    public x5a(y6a y6aVar) {
        this.c = y6aVar;
    }

    @Override // lc9
    public final boolean D(pd9 pd9Var) {
        int i = pd9Var.f;
        return i == 2 || i == 1 || i == 3 || i == 8;
    }

    @Override // sc9
    public final int b() {
        return this.c.v0;
    }

    @Override // sc9
    public final long c(int i) {
        return Math.abs(((Long) this.c.w0.get(i)).longValue());
    }

    @Override // sc9
    public final int d(int i) {
        y6a y6aVar = this.c;
        if (i == y6aVar.a) {
            return 7;
        }
        if (i >= y6aVar.b && i < y6aVar.c) {
            return 1;
        }
        if (i >= y6aVar.d && i < y6aVar.e) {
            return 1;
        }
        if (i >= y6aVar.F && i < y6aVar.G) {
            return 1;
        }
        if (i >= y6aVar.r && i < y6aVar.s) {
            return 3;
        }
        if (y6aVar.z0.indexOfKey(i) >= 0) {
            return 4;
        }
        if (y6aVar.A0.indexOfKey(i) >= 0) {
            return 5;
        }
        if (i == y6aVar.w) {
            return 6;
        }
        if (y6aVar.x0.indexOfKey(i) >= 0 || i == y6aVar.f || i == y6aVar.E || i == y6aVar.n || i == y6aVar.h || i == y6aVar.y) {
            return 0;
        }
        return i == y6aVar.x ? 8 : 3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0799  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x07dd  */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [android.animation.ValueAnimator, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v26 */
    @Override // sc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(pd9 pd9Var, int i) {
        boolean z;
        TLRPC.Document document;
        int i2;
        boolean z2;
        pm pmVar;
        int cacheType;
        int cacheType2;
        g34 g34Var;
        ?? r3;
        int i3;
        ?? r11;
        boolean z3;
        String a0;
        ga9 ga9Var;
        int cacheType3;
        int i4;
        String str;
        y6a y6aVar = this.c;
        ArrayList arrayList = y6aVar.H0;
        ArrayList arrayList2 = y6aVar.L0;
        ArrayList arrayList3 = y6aVar.G0;
        SparseIntArray sparseIntArray = y6aVar.x0;
        boolean z4 = y6aVar.O0;
        ArrayList arrayList4 = y6aVar.E0;
        int i5 = y6aVar.a0;
        ArrayList arrayList5 = y6aVar.N0;
        v5a v5aVar = y6aVar.i0;
        HashSet hashSet = y6aVar.L;
        int i6 = y6aVar.W;
        ArrayList arrayList6 = y6aVar.F0;
        int i7 = pd9Var.f;
        View view = pd9Var.a;
        if (i7 == 8) {
            h6a h6aVar = (h6a) view;
            h6aVar.c = i;
            h6aVar.M = hashSet.contains(0L);
            return;
        }
        ValueAnimator valueAnimator = y6aVar.W1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        if (i7 == 6) {
            TextView textView = (TextView) view;
            if (y6aVar.Q0 != null) {
                long intValue = r0.intValue() * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i8 = calendar.get(6);
                    int i9 = calendar.get(1);
                    calendar.setTimeInMillis(intValue);
                    str = (calendar.get(6) == i8 && i9 == calendar.get(1)) ? qf6.a0(null, null, 2131743748, qf6.D0().o0().format(new Date(intValue))) : Math.abs(System.currentTimeMillis() - intValue) < 31536000000L ? qf6.D0().v0().format(new Date(intValue)) : qf6.D0().h0().format(new Date(intValue));
                    i4 = 1;
                } catch (Exception e) {
                    i4 = 1;
                    ve4.g(e, true);
                    str = "LOC_ERR";
                }
                Object[] objArr = new Object[i4];
                objArr[0] = str;
                textView.setText(qf6.a0("EmojiStatusExpireHint", null, 2131751122, objArr));
                return;
            }
            return;
        }
        if (i7 == 0) {
            d6a d6aVar = (d6a) view;
            if (i == y6aVar.y) {
                d6aVar.a(qf6.M0(2131745361, null), false);
                d6aVar.c.setVisibility(8);
                return;
            }
            if (i == y6aVar.f) {
                d6aVar.a(qf6.M0(2131746075, null), false);
                d6aVar.c.setVisibility(8);
                return;
            }
            if (i == y6aVar.E) {
                d6aVar.a(qf6.M0(2131744517, null), false);
                d6aVar.c.setVisibility(8);
                return;
            }
            d6aVar.c.setVisibility(8);
            if (i == y6aVar.h) {
                d6aVar.a(qf6.M0(2131746815, null), false);
                return;
            }
            if (i == y6aVar.n) {
                d6aVar.a(qf6.M0(2131751132, null), false);
                return;
            }
            int i10 = sparseIntArray.get(i);
            if (i10 < 0) {
                d6aVar.a(null, false);
                return;
            }
            g34 g34Var2 = (g34) arrayList5.get(i10);
            if (g34Var2.d != null) {
                iw6.d0(i6).n0(g34Var2.d, false);
                g34Var2.d = null;
            }
            d6aVar.a(g34Var2.b.title, (i5 == 5 || i5 == 7 || i5 == 6 || g34Var2.e || ygc.h(i6).p()) ? false : true);
            return;
        }
        if (i7 == 1) {
            h6a h6aVar2 = (h6a) view;
            h6aVar2.c = i;
            ImageReceiver imageReceiver = h6aVar2.n;
            int i11 = y6aVar.b;
            if (i < i11 || i >= y6aVar.c) {
                int i12 = y6aVar.F;
                ga9Var = (i < i12 || i >= y6aVar.G) ? (ga9) y6aVar.I0.get(i - y6aVar.d) : (ga9) y6aVar.K0.get(i - i12);
            } else {
                ga9Var = (ga9) y6aVar.J0.get(i - i11);
            }
            if (i5 == 13) {
                h6aVar2.b = false;
                h6aVar2.E = true;
                h6aVar2.y = ga9Var;
                h6aVar2.setDrawable(tx3.g(ga9Var.f));
                h6aVar2.d(y6aVar.K.contains(ga9Var), false);
                return;
            }
            h6aVar2.a(v5aVar);
            h6aVar2.E = true;
            h6aVar2.y = ga9Var;
            h6aVar2.d(y6aVar.K.contains(ga9Var), false);
            h6aVar2.b = false;
            if (ga9Var.b || ga9Var.f == null) {
                h6aVar2.s = false;
                h6aVar2.e = new pm(ga9Var.g, (Paint.FontMetricsInt) null);
                h6aVar2.d = null;
                h6aVar2.h.f();
                imageReceiver.f();
                Drawable drawable = (Drawable) v5aVar.l3.get(h6aVar2.e.getDocumentId());
                if (drawable == null) {
                    cacheType3 = y6aVar.getCacheType();
                    if (cacheType3 == 3 && ga9Var.e) {
                        cacheType3 = 27;
                    }
                    drawable = em.m(i6, h6aVar2.e.getDocumentId(), null, cacheType3);
                    v5aVar.l3.put(h6aVar2.e.getDocumentId(), drawable);
                }
                h6aVar2.setDrawable(drawable);
            } else {
                h6aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iw6.d0(i6).r.get(ga9Var.f);
                if (tL_availableReaction != null) {
                    cmb f = nr3.f(tL_availableReaction.activate_animation, wtb.m6, 0.2f, null);
                    boolean e2 = hc6.e(8200);
                    ImageReceiver imageReceiver2 = h6aVar2.h;
                    TLRPC.Document document2 = tL_availableReaction.select_animation;
                    if (e2) {
                        ga9 ga9Var2 = ga9Var;
                        imageReceiver2.Y(er5.b(document2), "60_60_pcache", er5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", ga9Var2, 0);
                        ga9Var = ga9Var2;
                    } else {
                        imageReceiver2.Z(er5.b(document2), "60_60_firstframe", null, null, f, 0L, "tgs", ga9Var, 0);
                    }
                    iw6.d0(i6);
                    iw6.o1(imageReceiver, er5.b(tL_availableReaction.around_animation), ca9.a());
                } else {
                    h6aVar2.h.f();
                    imageReceiver.f();
                }
                h6aVar2.e = null;
                h6aVar2.d = null;
                h6aVar2.setDrawable(null);
                g6a g6aVar = h6aVar2.K;
                if (g6aVar != null) {
                    g6aVar.setVisibility(8);
                    h6aVar2.K.setImageReceiver(null);
                }
            }
            if (!ygc.h(i6).p() && i5 == 14 && ga9Var.b && ga9Var.d) {
                h6aVar2.b();
                h6aVar2.K.setVisibility(0);
                h6aVar2.setEmojicon(null);
                return;
            }
            if (ga9Var.e) {
                h6aVar2.setEmojicon(ga9Var.f);
            } else {
                h6aVar2.setEmojicon(null);
            }
            g6a g6aVar2 = h6aVar2.K;
            if (g6aVar2 != null) {
                g6aVar2.setVisibility(4);
                return;
            }
            return;
        }
        if (i7 == 4) {
            c6a c6aVar = (c6a) view;
            int i13 = y6aVar.z0.get(i);
            g34 g34Var3 = (i13 < 0 || i13 >= arrayList5.size()) ? null : (g34) arrayList5.get(i13);
            if (i13 == -1) {
                y6aVar.H = c6aVar;
                c6aVar.a.setText("+" + ((arrayList4.size() - 40) + (z4 ? 1 : 0) + 1));
                return;
            }
            c6a c6aVar2 = y6aVar.H;
            if (g34Var3 == null) {
                if (c6aVar2 == c6aVar) {
                    y6aVar.H = null;
                    return;
                }
                return;
            } else {
                if (c6aVar2 == c6aVar) {
                    y6aVar.H = null;
                }
                TextView textView2 = c6aVar.a;
                StringBuilder sb = new StringBuilder("+");
                sb.append(g34Var3.c.size() - 23);
                textView2.setText(sb.toString());
                return;
            }
        }
        if (i7 == 5) {
            b6a b6aVar = (b6a) view;
            int i14 = y6aVar.A0.get(i);
            if (i14 < 0 || i14 >= arrayList5.size() || (g34Var = (g34) arrayList5.get(i14)) == null) {
                return;
            }
            String str2 = g34Var.b.title;
            boolean z5 = (g34Var.e || ygc.h(i6).p()) ? false : true;
            boolean z6 = g34Var.f;
            ie ieVar = new ie((Object) this, (Object) g34Var, i14, (byte) 15);
            up8 up8Var = b6aVar.c;
            FrameLayout frameLayout = b6aVar.a;
            b6aVar.d = str2;
            if (z5) {
                i3 = 8;
                frameLayout.setVisibility(8);
                r3 = 0;
                up8Var.setVisibility(0);
                r11 = 0;
                up8Var.b(qf6.a0("UnlockPremiumEmojiPack", null, 2131743501, str2), ieVar, false);
            } else {
                r3 = 0;
                i3 = 8;
                r11 = 0;
                up8Var.setVisibility(8);
                frameLayout.setVisibility(0);
                frameLayout.setOnClickListener(ieVar);
            }
            if (z6) {
                a0 = qf6.M0(2131754355, r11);
                z3 = true;
            } else {
                z3 = true;
                Object[] objArr2 = new Object[1];
                objArr2[r3] = b6aVar.d;
                a0 = qf6.a0("AddStickersCount", r11, 2131754381, objArr2);
            }
            b6aVar.b.c(a0, r3, z3);
            frameLayout.setContentDescription(a0);
            ValueAnimator valueAnimator2 = b6aVar.e;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                b6aVar.e = r11;
            }
            frameLayout.setEnabled(!z6);
            frameLayout.setAlpha(z6 ? 0.6f : 1.0f);
            ValueAnimator valueAnimator3 = b6aVar.n;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                b6aVar.n = null;
            }
            Boolean bool = b6aVar.h;
            if (bool == null || bool.booleanValue() != z5) {
                b6aVar.h = Boolean.valueOf(z5);
                float f2 = z5 ? 1.0f : 0.0f;
                b6aVar.f = f2;
                frameLayout.setAlpha(1.0f - f2);
                up8Var.setAlpha(b6aVar.f);
                up8Var.setScaleX(b6aVar.f);
                up8Var.setScaleY(b6aVar.f);
                up8Var.setVisibility(b6aVar.h.booleanValue() ? 0 : i3);
                return;
            }
            return;
        }
        if (i7 == 7 || i7 == 9) {
            return;
        }
        h6a h6aVar3 = (h6a) view;
        h6aVar3.w = null;
        h6aVar3.x = null;
        h6aVar3.a = false;
        h6aVar3.c = i;
        h6aVar3.setPadding(pl.M(1.0f), pl.M(1.0f), pl.M(1.0f), pl.M(1.0f));
        int size = ((i5 == 4 && y6aVar.R) || i5 == 6) ? arrayList3.size() : (i5 == 4 || i5 == 3) ? arrayList4.size() : (arrayList4.size() <= 40 || y6aVar.D0) ? arrayList4.size() + (z4 ? 1 : 0) : 40;
        if (z4) {
            if (i == (y6aVar.a != -1 ? 1 : 0) + (y6aVar.w != -1 ? 1 : 0)) {
                z2 = hashSet.contains(null);
                h6aVar3.a = true;
                h6aVar3.setPadding(pl.M(5.0f), pl.M(5.0f), pl.M(5.0f), pl.M(5.0f));
                h6aVar3.e = null;
                h6aVar3.d = null;
                h6aVar3.R = false;
                ImageReceiver imageReceiver3 = h6aVar3.h;
                if (imageReceiver3 != null) {
                    imageReceiver3.f();
                }
                pmVar = h6aVar3.e;
                if (pmVar == null) {
                    em emVar = (em) v5aVar.l3.get(pmVar.getDocumentId());
                    if (emVar == null) {
                        if (h6aVar3.e.document != null) {
                            cacheType2 = y6aVar.getCacheType();
                            emVar = em.l(i6, cacheType2, h6aVar3.e.document);
                        } else {
                            cacheType = y6aVar.getCacheType();
                            emVar = em.m(i6, h6aVar3.e.getDocumentId(), null, cacheType);
                        }
                        v5aVar.l3.put(h6aVar3.e.getDocumentId(), emVar);
                    }
                    h6aVar3.setDrawable(emVar);
                } else {
                    h6aVar3.setDrawable(null);
                }
                h6aVar3.d(z2, false);
            }
        }
        if (i5 == 13) {
            if ((i - (y6aVar.a != -1 ? 1 : 0)) - (y6aVar.w != -1 ? 1 : 0) < arrayList.size()) {
                String str3 = (String) arrayList.get(((i - (y6aVar.a != -1 ? 1 : 0)) - (y6aVar.w != -1 ? 1 : 0)) - (z4 ? 1 : 0));
                h6aVar3.b = false;
                h6aVar3.E = false;
                h6aVar3.y = ga9.b(str3);
                h6aVar3.setDrawable(tx3.g(str3));
                h6aVar3.d(y6aVar.K.contains(h6aVar3.y), false);
                return;
            }
        }
        int i15 = y6aVar.a;
        int i16 = i - (i15 != -1 ? 1 : 0);
        int i17 = y6aVar.w;
        if (i16 - (i17 != -1 ? 1 : 0) < size) {
            int i18 = ((i - (i15 != -1 ? 1 : 0)) - (i17 != -1 ? 1 : 0)) - (z4 ? 1 : 0);
            if (i5 == 4 && y6aVar.R) {
                h6aVar3.c((TLRPC.Document) arrayList3.get(i18), v5aVar);
            } else {
                if (i5 == 6) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList3.get(i18);
                    h6aVar3.c(document3, v5aVar);
                    if (document3 != null && hashSet.contains(Long.valueOf(document3.id))) {
                        z = true;
                    }
                } else {
                    pm pmVar2 = (pm) arrayList4.get(i18);
                    h6aVar3.e = pmVar2;
                    h6aVar3.d = pmVar2 == null ? null : pmVar2.document;
                    z = pmVar2 != null && hashSet.contains(Long.valueOf(pmVar2.getDocumentId()));
                    h6aVar3.R = false;
                    ImageReceiver imageReceiver4 = h6aVar3.h;
                    if (imageReceiver4 != null) {
                        imageReceiver4.f();
                    }
                }
                z2 = z;
            }
            z = false;
            z2 = z;
        } else {
            if (arrayList6.isEmpty() || (i2 = i - y6aVar.r) < 0 || i2 >= arrayList6.size()) {
                if (!arrayList2.isEmpty()) {
                    if (en4.f(i - (y6aVar.a != -1 ? 1 : 0), y6aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) >= 0) {
                        if (en4.f(i - (y6aVar.a != -1 ? 1 : 0), y6aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) < arrayList2.size()) {
                            pm pmVar3 = (pm) arrayList2.get(en4.f(i - (y6aVar.a != -1 ? 1 : 0), y6aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1));
                            h6aVar3.e = pmVar3;
                            h6aVar3.d = pmVar3 == null ? null : pmVar3.document;
                            z = pmVar3 != null && hashSet.contains(Long.valueOf(pmVar3.getDocumentId()));
                            h6aVar3.R = false;
                            ImageReceiver imageReceiver5 = h6aVar3.h;
                            if (imageReceiver5 != null) {
                                imageReceiver5.f();
                            }
                        }
                    }
                }
                for (int i19 = 0; i19 < sparseIntArray.size(); i19++) {
                    int keyAt = sparseIntArray.keyAt(i19);
                    int valueAt = sparseIntArray.valueAt(i19);
                    g34 g34Var4 = valueAt >= 0 ? (g34) arrayList5.get(valueAt) : null;
                    if (g34Var4 != null) {
                        boolean z7 = g34Var4.h;
                        ArrayList arrayList7 = g34Var4.c;
                        int size2 = z7 ? arrayList7.size() : Math.min(arrayList7.size(), 24);
                        int i20 = (i - keyAt) - 1;
                        if (i20 >= 0 && i20 < size2 && (document = (TLRPC.Document) g34Var4.c.get(i20)) != null) {
                            if (y6aVar.R) {
                                h6aVar3.c(document, y6aVar.j0);
                            } else {
                                h6aVar3.R = false;
                                ImageReceiver imageReceiver6 = h6aVar3.h;
                                if (imageReceiver6 != null) {
                                    imageReceiver6.f();
                                }
                                h6aVar3.e = new pm(document, (Paint.FontMetricsInt) null);
                            }
                            h6aVar3.d = document;
                        }
                    }
                }
                pm pmVar4 = h6aVar3.e;
                if (pmVar4 != null && hashSet.contains(Long.valueOf(pmVar4.getDocumentId()))) {
                    z = true;
                }
                z = false;
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList6.get(i - y6aVar.r);
                TLRPC.Document document4 = tL_starGiftUnique.getDocument();
                h6aVar3.e = new pm(document4, (Paint.FontMetricsInt) null);
                h6aVar3.d = document4;
                h6aVar3.w = tL_starGiftUnique;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) c3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                if (stargiftattributebackdrop != null) {
                    h6aVar3.x = Integer.valueOf(stargiftattributebackdrop.pattern_color | (-1879048192));
                }
                z = h6aVar3.e != null && hashSet.contains(Long.valueOf(tL_starGiftUnique.id));
                h6aVar3.R = false;
                ImageReceiver imageReceiver7 = h6aVar3.h;
                if (imageReceiver7 != null) {
                    imageReceiver7.f();
                }
            }
            z2 = z;
        }
        pmVar = h6aVar3.e;
        if (pmVar == null) {
        }
        h6aVar3.d(z2, false);
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        View view;
        y6a y6aVar = this.c;
        int i2 = y6aVar.a0;
        stb stbVar = y6aVar.a1;
        if (i == 0) {
            view = new d6a(y6aVar, y6aVar.getContext(), i2 == 6);
        } else if (i == 2) {
            view = new ImageView(y6aVar.getContext());
        } else if (i == 3 || i == 1 || i == 8) {
            h6a h6aVar = new h6a(y6aVar, y6aVar.getContext());
            if (i == 8) {
                h6aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(h6aVar);
                h6aVar.h = imageReceiver;
                h6aVar.r = imageReceiver;
                imageReceiver.g0(y6aVar.O);
                y6aVar.P = h6aVar;
                h6aVar.setPadding(pl.M(8.0f), pl.M(8.0f), pl.M(8.0f), pl.M(8.0f));
            }
            view = h6aVar;
        } else if (i == 4) {
            Context context = y6aVar.getContext();
            c6a c6aVar = new c6a(context);
            TextView textView = new TextView(context);
            c6aVar.a = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(-1);
            int v = y6aVar.h1 ? wtb.v(y6aVar.g1, wtb.p1(0.4f, wtb.w0(null, wtb.d6, false))) : mo2.o(wtb.w0(null, wtb.Lf, false), 99);
            if (y6aVar.h1) {
                textView.setBackground(wtb.b0(pl.M(11.0f), v));
            } else {
                ShapeDrawable b0 = wtb.b0(pl.M(11.0f), v);
                qub g = uub.g(wtb.Lf, 99);
                textView.setBackground(b0);
                uub.j(textView, b0, g, null, null);
            }
            textView.setTypeface(pl.o());
            textView.setPadding(pl.M(4.0f), pl.M(1.66f), pl.M(4.0f), pl.M(2.0f));
            c6aVar.addView(textView, sye.e(-2, -2, 17));
            view = c6aVar;
        } else if (i == 5) {
            b6a b6aVar = new b6a(y6aVar.getContext());
            aj ajVar = new aj(b6aVar.getContext(), false, false, false, (byte) 3);
            b6aVar.b = ajVar;
            ajVar.b(0.3f, 250L, k63.h);
            ajVar.setTextSize(pl.M(14.0f));
            ajVar.setTypeface(pl.o());
            uub.U(ajVar, wtb.Ji, stbVar);
            ajVar.setGravity(17);
            FrameLayout frameLayout = new FrameLayout(b6aVar.getContext());
            b6aVar.a = frameLayout;
            int i3 = wtb.Fi;
            fg0 e = otb.e(wtb.v0(i3, stbVar), 8.0f);
            qub M = uub.M(i3);
            qub e2 = uub.e(i3);
            frameLayout.setBackground(e);
            uub.j(frameLayout, e, M, e2, stbVar);
            frameLayout.addView(ajVar, sye.e(-1, -2, 17));
            b6aVar.addView(frameLayout, sye.c(-1.0f, -1));
            up8 up8Var = new up8(stbVar, b6aVar.getContext(), false);
            b6aVar.c = up8Var;
            up8Var.setIcon(R.raw.unlock_icon);
            b6aVar.addView(up8Var, sye.c(-1.0f, -1));
            view = b6aVar;
        } else if (i == 6) {
            m69 m69Var = new m69(y6aVar.getContext(), (byte) 1);
            m69Var.setTextSize(1, 13.0f);
            if (i2 == 3) {
                m69Var.setText(qf6.M0(2131745361, null));
            } else if (i2 == 0 || i2 == 12 || i2 == 9 || i2 == 10) {
                m69Var.setText(qf6.M0(2131751133, null));
            } else {
                m69Var.setText(qf6.M0(2131746094, null));
            }
            m69Var.setGravity(17);
            uub.X(m69Var, wtb.y6, stbVar);
            view = m69Var;
        } else if (i == 7) {
            View tm4Var = new tm4(y6aVar.getContext(), 52, (byte) 0);
            tm4Var.setTag("searchbox");
            view = tm4Var;
        } else {
            view = new h6a(y6aVar, y6aVar.getContext());
        }
        if (y6aVar.g()) {
            view.setScaleX(0.0f);
            view.setScaleY(0.0f);
        }
        return new wb9(view);
    }
}
