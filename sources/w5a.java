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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class w5a extends kc9 {
    public final /* synthetic */ x6a c;

    public w5a(x6a x6aVar) {
        this.c = x6aVar;
    }

    @Override // kc9
    public final boolean D(od9 od9Var) {
        int i = od9Var.f;
        return i == 2 || i == 1 || i == 3 || i == 8;
    }

    @Override // rc9
    public final int b() {
        return this.c.v0;
    }

    @Override // rc9
    public final long c(int i) {
        return Math.abs(((Long) this.c.w0.get(i)).longValue());
    }

    @Override // rc9
    public final int d(int i) {
        x6a x6aVar = this.c;
        if (i == x6aVar.a) {
            return 7;
        }
        if (i >= x6aVar.b && i < x6aVar.c) {
            return 1;
        }
        if (i >= x6aVar.d && i < x6aVar.e) {
            return 1;
        }
        if (i >= x6aVar.F && i < x6aVar.G) {
            return 1;
        }
        if (i >= x6aVar.r && i < x6aVar.s) {
            return 3;
        }
        if (x6aVar.z0.indexOfKey(i) >= 0) {
            return 4;
        }
        if (x6aVar.A0.indexOfKey(i) >= 0) {
            return 5;
        }
        if (i == x6aVar.w) {
            return 6;
        }
        if (x6aVar.x0.indexOfKey(i) >= 0 || i == x6aVar.f || i == x6aVar.E || i == x6aVar.n || i == x6aVar.h || i == x6aVar.y) {
            return 0;
        }
        return i == x6aVar.x ? 8 : 3;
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
    @Override // rc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(od9 od9Var, int i) {
        boolean z;
        TLRPC.Document document;
        int i2;
        boolean z2;
        om omVar;
        int cacheType;
        int cacheType2;
        f34 f34Var;
        ?? r3;
        int i3;
        ?? r11;
        boolean z3;
        String a0;
        ea9 ea9Var;
        int cacheType3;
        int i4;
        String str;
        x6a x6aVar = this.c;
        ArrayList arrayList = x6aVar.H0;
        ArrayList arrayList2 = x6aVar.L0;
        ArrayList arrayList3 = x6aVar.G0;
        SparseIntArray sparseIntArray = x6aVar.x0;
        boolean z4 = x6aVar.O0;
        ArrayList arrayList4 = x6aVar.E0;
        int i5 = x6aVar.a0;
        ArrayList arrayList5 = x6aVar.N0;
        u5a u5aVar = x6aVar.i0;
        HashSet hashSet = x6aVar.L;
        int i6 = x6aVar.W;
        ArrayList arrayList6 = x6aVar.F0;
        int i7 = od9Var.f;
        View view = od9Var.a;
        if (i7 == 8) {
            g6a g6aVar = (g6a) view;
            g6aVar.c = i;
            g6aVar.M = hashSet.contains(0L);
            return;
        }
        ValueAnimator valueAnimator = x6aVar.W1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        if (i7 == 6) {
            TextView textView = (TextView) view;
            if (x6aVar.Q0 != null) {
                long intValue = r0.intValue() * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i8 = calendar.get(6);
                    int i9 = calendar.get(1);
                    calendar.setTimeInMillis(intValue);
                    str = (calendar.get(6) == i8 && i9 == calendar.get(1)) ? of6.a0(null, null, 2131743750, of6.D0().o0().format(new Date(intValue))) : Math.abs(System.currentTimeMillis() - intValue) < 31536000000L ? of6.D0().v0().format(new Date(intValue)) : of6.D0().h0().format(new Date(intValue));
                    i4 = 1;
                } catch (Exception e) {
                    i4 = 1;
                    ue4.g(e, true);
                    str = "LOC_ERR";
                }
                Object[] objArr = new Object[i4];
                objArr[0] = str;
                textView.setText(of6.a0("EmojiStatusExpireHint", null, 2131751122, objArr));
                return;
            }
            return;
        }
        if (i7 == 0) {
            c6a c6aVar = (c6a) view;
            if (i == x6aVar.y) {
                c6aVar.a(of6.M0(2131745363, null), false);
                c6aVar.c.setVisibility(8);
                return;
            }
            if (i == x6aVar.f) {
                c6aVar.a(of6.M0(2131746075, null), false);
                c6aVar.c.setVisibility(8);
                return;
            }
            if (i == x6aVar.E) {
                c6aVar.a(of6.M0(2131744519, null), false);
                c6aVar.c.setVisibility(8);
                return;
            }
            c6aVar.c.setVisibility(8);
            if (i == x6aVar.h) {
                c6aVar.a(of6.M0(2131746815, null), false);
                return;
            }
            if (i == x6aVar.n) {
                c6aVar.a(of6.M0(2131751132, null), false);
                return;
            }
            int i10 = sparseIntArray.get(i);
            if (i10 < 0) {
                c6aVar.a(null, false);
                return;
            }
            f34 f34Var2 = (f34) arrayList5.get(i10);
            if (f34Var2.d != null) {
                gw6.d0(i6).n0(f34Var2.d, false);
                f34Var2.d = null;
            }
            c6aVar.a(f34Var2.b.title, (i5 == 5 || i5 == 7 || i5 == 6 || f34Var2.e || xgc.h(i6).p()) ? false : true);
            return;
        }
        if (i7 == 1) {
            g6a g6aVar2 = (g6a) view;
            g6aVar2.c = i;
            ImageReceiver imageReceiver = g6aVar2.n;
            int i11 = x6aVar.b;
            if (i < i11 || i >= x6aVar.c) {
                int i12 = x6aVar.F;
                ea9Var = (i < i12 || i >= x6aVar.G) ? (ea9) x6aVar.I0.get(i - x6aVar.d) : (ea9) x6aVar.K0.get(i - i12);
            } else {
                ea9Var = (ea9) x6aVar.J0.get(i - i11);
            }
            if (i5 == 13) {
                g6aVar2.b = false;
                g6aVar2.E = true;
                g6aVar2.y = ea9Var;
                g6aVar2.setDrawable(sx3.g(ea9Var.f));
                g6aVar2.d(x6aVar.K.contains(ea9Var), false);
                return;
            }
            g6aVar2.a(u5aVar);
            g6aVar2.E = true;
            g6aVar2.y = ea9Var;
            g6aVar2.d(x6aVar.K.contains(ea9Var), false);
            g6aVar2.b = false;
            if (ea9Var.b || ea9Var.f == null) {
                g6aVar2.s = false;
                g6aVar2.e = new om(ea9Var.g, (Paint.FontMetricsInt) null);
                g6aVar2.d = null;
                g6aVar2.h.f();
                imageReceiver.f();
                Drawable drawable = (Drawable) u5aVar.l3.get(g6aVar2.e.getDocumentId());
                if (drawable == null) {
                    cacheType3 = x6aVar.getCacheType();
                    if (cacheType3 == 3 && ea9Var.e) {
                        cacheType3 = 27;
                    }
                    drawable = dm.m(i6, g6aVar2.e.getDocumentId(), null, cacheType3);
                    u5aVar.l3.put(g6aVar2.e.getDocumentId(), drawable);
                }
                g6aVar2.setDrawable(drawable);
            } else {
                g6aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) gw6.d0(i6).r.get(ea9Var.f);
                if (tL_availableReaction != null) {
                    bmb f = mr3.f(tL_availableReaction.activate_animation, wtb.m6, 0.2f, null);
                    boolean e2 = fc6.e(8200);
                    ImageReceiver imageReceiver2 = g6aVar2.h;
                    TLRPC.Document document2 = tL_availableReaction.select_animation;
                    if (e2) {
                        ea9 ea9Var2 = ea9Var;
                        imageReceiver2.Y(cr5.b(document2), "60_60_pcache", cr5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", ea9Var2, 0);
                        ea9Var = ea9Var2;
                    } else {
                        imageReceiver2.Z(cr5.b(document2), "60_60_firstframe", null, null, f, 0L, "tgs", ea9Var, 0);
                    }
                    gw6.d0(i6);
                    gw6.o1(imageReceiver, cr5.b(tL_availableReaction.around_animation), aa9.a());
                } else {
                    g6aVar2.h.f();
                    imageReceiver.f();
                }
                g6aVar2.e = null;
                g6aVar2.d = null;
                g6aVar2.setDrawable(null);
                f6a f6aVar = g6aVar2.K;
                if (f6aVar != null) {
                    f6aVar.setVisibility(8);
                    g6aVar2.K.setImageReceiver(null);
                }
            }
            if (!xgc.h(i6).p() && i5 == 14 && ea9Var.b && ea9Var.d) {
                g6aVar2.b();
                g6aVar2.K.setVisibility(0);
                g6aVar2.setEmojicon(null);
                return;
            }
            if (ea9Var.e) {
                g6aVar2.setEmojicon(ea9Var.f);
            } else {
                g6aVar2.setEmojicon(null);
            }
            f6a f6aVar2 = g6aVar2.K;
            if (f6aVar2 != null) {
                f6aVar2.setVisibility(4);
                return;
            }
            return;
        }
        if (i7 == 4) {
            b6a b6aVar = (b6a) view;
            int i13 = x6aVar.z0.get(i);
            f34 f34Var3 = (i13 < 0 || i13 >= arrayList5.size()) ? null : (f34) arrayList5.get(i13);
            if (i13 == -1) {
                x6aVar.H = b6aVar;
                b6aVar.a.setText("+" + ((arrayList4.size() - 40) + (z4 ? 1 : 0) + 1));
                return;
            }
            b6a b6aVar2 = x6aVar.H;
            if (f34Var3 == null) {
                if (b6aVar2 == b6aVar) {
                    x6aVar.H = null;
                    return;
                }
                return;
            } else {
                if (b6aVar2 == b6aVar) {
                    x6aVar.H = null;
                }
                TextView textView2 = b6aVar.a;
                StringBuilder sb = new StringBuilder("+");
                sb.append(f34Var3.c.size() - 23);
                textView2.setText(sb.toString());
                return;
            }
        }
        if (i7 == 5) {
            a6a a6aVar = (a6a) view;
            int i14 = x6aVar.A0.get(i);
            if (i14 < 0 || i14 >= arrayList5.size() || (f34Var = (f34) arrayList5.get(i14)) == null) {
                return;
            }
            String str2 = f34Var.b.title;
            boolean z5 = (f34Var.e || xgc.h(i6).p()) ? false : true;
            boolean z6 = f34Var.f;
            he heVar = new he((Object) this, (Object) f34Var, i14, (byte) 15);
            tp8 tp8Var = a6aVar.c;
            FrameLayout frameLayout = a6aVar.a;
            a6aVar.d = str2;
            if (z5) {
                i3 = 8;
                frameLayout.setVisibility(8);
                r3 = 0;
                tp8Var.setVisibility(0);
                r11 = 0;
                tp8Var.b(of6.a0("UnlockPremiumEmojiPack", null, 2131743503, str2), heVar, false);
            } else {
                r3 = 0;
                i3 = 8;
                r11 = 0;
                tp8Var.setVisibility(8);
                frameLayout.setVisibility(0);
                frameLayout.setOnClickListener(heVar);
            }
            if (z6) {
                a0 = of6.M0(2131754355, r11);
                z3 = true;
            } else {
                z3 = true;
                Object[] objArr2 = new Object[1];
                objArr2[r3] = a6aVar.d;
                a0 = of6.a0("AddStickersCount", r11, 2131754381, objArr2);
            }
            a6aVar.b.c(a0, r3, z3);
            frameLayout.setContentDescription(a0);
            ValueAnimator valueAnimator2 = a6aVar.e;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                a6aVar.e = r11;
            }
            frameLayout.setEnabled(!z6);
            frameLayout.setAlpha(z6 ? 0.6f : 1.0f);
            ValueAnimator valueAnimator3 = a6aVar.n;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                a6aVar.n = null;
            }
            Boolean bool = a6aVar.h;
            if (bool == null || bool.booleanValue() != z5) {
                a6aVar.h = Boolean.valueOf(z5);
                float f2 = z5 ? 1.0f : 0.0f;
                a6aVar.f = f2;
                frameLayout.setAlpha(1.0f - f2);
                tp8Var.setAlpha(a6aVar.f);
                tp8Var.setScaleX(a6aVar.f);
                tp8Var.setScaleY(a6aVar.f);
                tp8Var.setVisibility(a6aVar.h.booleanValue() ? 0 : i3);
                return;
            }
            return;
        }
        if (i7 == 7 || i7 == 9) {
            return;
        }
        g6a g6aVar3 = (g6a) view;
        g6aVar3.w = null;
        g6aVar3.x = null;
        g6aVar3.a = false;
        g6aVar3.c = i;
        g6aVar3.setPadding(ol.M(1.0f), ol.M(1.0f), ol.M(1.0f), ol.M(1.0f));
        int size = ((i5 == 4 && x6aVar.R) || i5 == 6) ? arrayList3.size() : (i5 == 4 || i5 == 3) ? arrayList4.size() : (arrayList4.size() <= 40 || x6aVar.D0) ? arrayList4.size() + (z4 ? 1 : 0) : 40;
        if (z4) {
            if (i == (x6aVar.a != -1 ? 1 : 0) + (x6aVar.w != -1 ? 1 : 0)) {
                z2 = hashSet.contains(null);
                g6aVar3.a = true;
                g6aVar3.setPadding(ol.M(5.0f), ol.M(5.0f), ol.M(5.0f), ol.M(5.0f));
                g6aVar3.e = null;
                g6aVar3.d = null;
                g6aVar3.R = false;
                ImageReceiver imageReceiver3 = g6aVar3.h;
                if (imageReceiver3 != null) {
                    imageReceiver3.f();
                }
                omVar = g6aVar3.e;
                if (omVar == null) {
                    dm dmVar = (dm) u5aVar.l3.get(omVar.getDocumentId());
                    if (dmVar == null) {
                        if (g6aVar3.e.document != null) {
                            cacheType2 = x6aVar.getCacheType();
                            dmVar = dm.l(i6, cacheType2, g6aVar3.e.document);
                        } else {
                            cacheType = x6aVar.getCacheType();
                            dmVar = dm.m(i6, g6aVar3.e.getDocumentId(), null, cacheType);
                        }
                        u5aVar.l3.put(g6aVar3.e.getDocumentId(), dmVar);
                    }
                    g6aVar3.setDrawable(dmVar);
                } else {
                    g6aVar3.setDrawable(null);
                }
                g6aVar3.d(z2, false);
            }
        }
        if (i5 == 13) {
            if ((i - (x6aVar.a != -1 ? 1 : 0)) - (x6aVar.w != -1 ? 1 : 0) < arrayList.size()) {
                String str3 = (String) arrayList.get(((i - (x6aVar.a != -1 ? 1 : 0)) - (x6aVar.w != -1 ? 1 : 0)) - (z4 ? 1 : 0));
                g6aVar3.b = false;
                g6aVar3.E = false;
                g6aVar3.y = ea9.b(str3);
                g6aVar3.setDrawable(sx3.g(str3));
                g6aVar3.d(x6aVar.K.contains(g6aVar3.y), false);
                return;
            }
        }
        int i15 = x6aVar.a;
        int i16 = i - (i15 != -1 ? 1 : 0);
        int i17 = x6aVar.w;
        if (i16 - (i17 != -1 ? 1 : 0) < size) {
            int i18 = ((i - (i15 != -1 ? 1 : 0)) - (i17 != -1 ? 1 : 0)) - (z4 ? 1 : 0);
            if (i5 == 4 && x6aVar.R) {
                g6aVar3.c((TLRPC.Document) arrayList3.get(i18), u5aVar);
            } else {
                if (i5 == 6) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList3.get(i18);
                    g6aVar3.c(document3, u5aVar);
                    if (document3 != null && hashSet.contains(Long.valueOf(document3.id))) {
                        z = true;
                    }
                } else {
                    om omVar2 = (om) arrayList4.get(i18);
                    g6aVar3.e = omVar2;
                    g6aVar3.d = omVar2 == null ? null : omVar2.document;
                    z = omVar2 != null && hashSet.contains(Long.valueOf(omVar2.getDocumentId()));
                    g6aVar3.R = false;
                    ImageReceiver imageReceiver4 = g6aVar3.h;
                    if (imageReceiver4 != null) {
                        imageReceiver4.f();
                    }
                }
                z2 = z;
            }
            z = false;
            z2 = z;
        } else {
            if (arrayList6.isEmpty() || (i2 = i - x6aVar.r) < 0 || i2 >= arrayList6.size()) {
                if (!arrayList2.isEmpty()) {
                    if (ig4.f(i - (x6aVar.a != -1 ? 1 : 0), x6aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) >= 0) {
                        if (ig4.f(i - (x6aVar.a != -1 ? 1 : 0), x6aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) < arrayList2.size()) {
                            om omVar3 = (om) arrayList2.get(ig4.f(i - (x6aVar.a != -1 ? 1 : 0), x6aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1));
                            g6aVar3.e = omVar3;
                            g6aVar3.d = omVar3 == null ? null : omVar3.document;
                            z = omVar3 != null && hashSet.contains(Long.valueOf(omVar3.getDocumentId()));
                            g6aVar3.R = false;
                            ImageReceiver imageReceiver5 = g6aVar3.h;
                            if (imageReceiver5 != null) {
                                imageReceiver5.f();
                            }
                        }
                    }
                }
                for (int i19 = 0; i19 < sparseIntArray.size(); i19++) {
                    int keyAt = sparseIntArray.keyAt(i19);
                    int valueAt = sparseIntArray.valueAt(i19);
                    f34 f34Var4 = valueAt >= 0 ? (f34) arrayList5.get(valueAt) : null;
                    if (f34Var4 != null) {
                        boolean z7 = f34Var4.h;
                        ArrayList arrayList7 = f34Var4.c;
                        int size2 = z7 ? arrayList7.size() : Math.min(arrayList7.size(), 24);
                        int i20 = (i - keyAt) - 1;
                        if (i20 >= 0 && i20 < size2 && (document = (TLRPC.Document) f34Var4.c.get(i20)) != null) {
                            if (x6aVar.R) {
                                g6aVar3.c(document, x6aVar.j0);
                            } else {
                                g6aVar3.R = false;
                                ImageReceiver imageReceiver6 = g6aVar3.h;
                                if (imageReceiver6 != null) {
                                    imageReceiver6.f();
                                }
                                g6aVar3.e = new om(document, (Paint.FontMetricsInt) null);
                            }
                            g6aVar3.d = document;
                        }
                    }
                }
                om omVar4 = g6aVar3.e;
                if (omVar4 != null && hashSet.contains(Long.valueOf(omVar4.getDocumentId()))) {
                    z = true;
                }
                z = false;
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList6.get(i - x6aVar.r);
                TLRPC.Document document4 = tL_starGiftUnique.getDocument();
                g6aVar3.e = new om(document4, (Paint.FontMetricsInt) null);
                g6aVar3.d = document4;
                g6aVar3.w = tL_starGiftUnique;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) b3b.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                if (stargiftattributebackdrop != null) {
                    g6aVar3.x = Integer.valueOf(stargiftattributebackdrop.pattern_color | (-1879048192));
                }
                z = g6aVar3.e != null && hashSet.contains(Long.valueOf(tL_starGiftUnique.id));
                g6aVar3.R = false;
                ImageReceiver imageReceiver7 = g6aVar3.h;
                if (imageReceiver7 != null) {
                    imageReceiver7.f();
                }
            }
            z2 = z;
        }
        omVar = g6aVar3.e;
        if (omVar == null) {
        }
        g6aVar3.d(z2, false);
    }

    @Override // rc9
    public final od9 x(ViewGroup viewGroup, int i) {
        View view;
        x6a x6aVar = this.c;
        int i2 = x6aVar.a0;
        rtb rtbVar = x6aVar.a1;
        if (i == 0) {
            view = new c6a(x6aVar, x6aVar.getContext(), i2 == 6);
        } else if (i == 2) {
            view = new ImageView(x6aVar.getContext());
        } else if (i == 3 || i == 1 || i == 8) {
            g6a g6aVar = new g6a(x6aVar, x6aVar.getContext());
            if (i == 8) {
                g6aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(g6aVar);
                g6aVar.h = imageReceiver;
                g6aVar.r = imageReceiver;
                imageReceiver.g0(x6aVar.O);
                x6aVar.P = g6aVar;
                g6aVar.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
            }
            view = g6aVar;
        } else if (i == 4) {
            Context context = x6aVar.getContext();
            b6a b6aVar = new b6a(context);
            TextView textView = new TextView(context);
            b6aVar.a = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(-1);
            int v = x6aVar.h1 ? wtb.v(x6aVar.g1, wtb.p1(0.4f, wtb.w0(null, wtb.d6, false))) : lo2.o(wtb.w0(null, wtb.Lf, false), 99);
            if (x6aVar.h1) {
                textView.setBackground(wtb.b0(ol.M(11.0f), v));
            } else {
                ShapeDrawable b0 = wtb.b0(ol.M(11.0f), v);
                qub g = uub.g(wtb.Lf, 99);
                textView.setBackground(b0);
                uub.j(textView, b0, g, null, null);
            }
            textView.setTypeface(ol.o());
            textView.setPadding(ol.M(4.0f), ol.M(1.66f), ol.M(4.0f), ol.M(2.0f));
            b6aVar.addView(textView, sye.e(-2, -2, 17));
            view = b6aVar;
        } else if (i == 5) {
            a6a a6aVar = new a6a(x6aVar.getContext());
            zi ziVar = new zi(a6aVar.getContext(), false, false, false, (byte) 3);
            a6aVar.b = ziVar;
            ziVar.b(0.3f, 250L, j63.h);
            ziVar.setTextSize(ol.M(14.0f));
            ziVar.setTypeface(ol.o());
            uub.U(ziVar, wtb.Ji, rtbVar);
            ziVar.setGravity(17);
            FrameLayout frameLayout = new FrameLayout(a6aVar.getContext());
            a6aVar.a = frameLayout;
            int i3 = wtb.Fi;
            eg0 e = ntb.e(wtb.v0(i3, rtbVar), 8.0f);
            qub M = uub.M(i3);
            qub e2 = uub.e(i3);
            frameLayout.setBackground(e);
            uub.j(frameLayout, e, M, e2, rtbVar);
            frameLayout.addView(ziVar, sye.e(-1, -2, 17));
            a6aVar.addView(frameLayout, sye.c(-1.0f, -1));
            tp8 tp8Var = new tp8(rtbVar, a6aVar.getContext(), false);
            a6aVar.c = tp8Var;
            tp8Var.setIcon(R.raw.unlock_icon);
            a6aVar.addView(tp8Var, sye.c(-1.0f, -1));
            view = a6aVar;
        } else if (i == 6) {
            l69 l69Var = new l69(x6aVar.getContext(), (byte) 1);
            l69Var.setTextSize(1, 13.0f);
            if (i2 == 3) {
                l69Var.setText(of6.M0(2131745363, null));
            } else if (i2 == 0 || i2 == 12 || i2 == 9 || i2 == 10) {
                l69Var.setText(of6.M0(2131751133, null));
            } else {
                l69Var.setText(of6.M0(2131746094, null));
            }
            l69Var.setGravity(17);
            uub.X(l69Var, wtb.y6, rtbVar);
            view = l69Var;
        } else if (i == 7) {
            View sm4Var = new sm4(x6aVar.getContext(), 52, (byte) 0);
            sm4Var.setTag("searchbox");
            view = sm4Var;
        } else {
            view = new g6a(x6aVar, x6aVar.getContext());
        }
        if (x6aVar.g()) {
            view.setScaleX(0.0f);
            view.setScaleY(0.0f);
        }
        return new vb9(view);
    }
}
