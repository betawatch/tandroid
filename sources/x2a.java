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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class x2a extends k99 {
    public final /* synthetic */ y3a c;

    public x2a(y3a y3aVar) {
        this.c = y3aVar;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        int i = na9Var.f;
        return i == 2 || i == 1 || i == 3 || i == 8;
    }

    @Override // r99
    public final int b() {
        return this.c.v0;
    }

    @Override // r99
    public final long c(int i) {
        return Math.abs(((Long) this.c.w0.get(i)).longValue());
    }

    @Override // r99
    public final int d(int i) {
        y3a y3aVar = this.c;
        if (i == y3aVar.a) {
            return 7;
        }
        if (i >= y3aVar.b && i < y3aVar.c) {
            return 1;
        }
        if (i >= y3aVar.d && i < y3aVar.e) {
            return 1;
        }
        if (i >= y3aVar.F && i < y3aVar.G) {
            return 1;
        }
        if (i >= y3aVar.r && i < y3aVar.s) {
            return 3;
        }
        if (y3aVar.z0.indexOfKey(i) >= 0) {
            return 4;
        }
        if (y3aVar.A0.indexOfKey(i) >= 0) {
            return 5;
        }
        if (i == y3aVar.w) {
            return 6;
        }
        if (y3aVar.x0.indexOfKey(i) >= 0 || i == y3aVar.f || i == y3aVar.E || i == y3aVar.n || i == y3aVar.h || i == y3aVar.y) {
            return 0;
        }
        return i == y3aVar.x ? 8 : 3;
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
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
        boolean z;
        TLRPC.Document document;
        int i2;
        boolean z2;
        gm gmVar;
        int cacheType;
        int cacheType2;
        l14 l14Var;
        ?? r3;
        int i3;
        ?? r11;
        boolean z3;
        String a0;
        e79 e79Var;
        int cacheType3;
        int i4;
        String str;
        y3a y3aVar = this.c;
        ArrayList arrayList = y3aVar.H0;
        ArrayList arrayList2 = y3aVar.L0;
        ArrayList arrayList3 = y3aVar.G0;
        SparseIntArray sparseIntArray = y3aVar.x0;
        boolean z4 = y3aVar.O0;
        ArrayList arrayList4 = y3aVar.E0;
        int i5 = y3aVar.a0;
        ArrayList arrayList5 = y3aVar.N0;
        v2a v2aVar = y3aVar.i0;
        HashSet hashSet = y3aVar.L;
        int i6 = y3aVar.W;
        ArrayList arrayList6 = y3aVar.F0;
        int i7 = na9Var.f;
        View view = na9Var.a;
        if (i7 == 8) {
            h3a h3aVar = (h3a) view;
            h3aVar.c = i;
            h3aVar.M = hashSet.contains(0L);
            return;
        }
        ValueAnimator valueAnimator = y3aVar.W1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        if (i7 == 6) {
            TextView textView = (TextView) view;
            if (y3aVar.Q0 != null) {
                long intValue = r0.intValue() * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i8 = calendar.get(6);
                    int i9 = calendar.get(1);
                    calendar.setTimeInMillis(intValue);
                    str = (calendar.get(6) == i8 && i9 == calendar.get(1)) ? sc6.a0(null, null, 2131743756, sc6.D0().o0().format(new Date(intValue))) : Math.abs(System.currentTimeMillis() - intValue) < 31536000000L ? sc6.D0().v0().format(new Date(intValue)) : sc6.D0().h0().format(new Date(intValue));
                    i4 = 1;
                } catch (Exception e) {
                    i4 = 1;
                    yc4.g(e, true);
                    str = "LOC_ERR";
                }
                Object[] objArr = new Object[i4];
                objArr[0] = str;
                textView.setText(sc6.a0("EmojiStatusExpireHint", null, 2131751122, objArr));
                return;
            }
            return;
        }
        if (i7 == 0) {
            d3a d3aVar = (d3a) view;
            if (i == y3aVar.y) {
                d3aVar.a(sc6.M0(2131745368, null), false);
                d3aVar.c.setVisibility(8);
                return;
            }
            if (i == y3aVar.f) {
                d3aVar.a(sc6.M0(2131746080, null), false);
                d3aVar.c.setVisibility(8);
                return;
            }
            if (i == y3aVar.E) {
                d3aVar.a(sc6.M0(2131744525, null), false);
                d3aVar.c.setVisibility(8);
                return;
            }
            d3aVar.c.setVisibility(8);
            if (i == y3aVar.h) {
                d3aVar.a(sc6.M0(2131746820, null), false);
                return;
            }
            if (i == y3aVar.n) {
                d3aVar.a(sc6.M0(2131751132, null), false);
                return;
            }
            int i10 = sparseIntArray.get(i);
            if (i10 < 0) {
                d3aVar.a(null, false);
                return;
            }
            l14 l14Var2 = (l14) arrayList5.get(i10);
            if (l14Var2.d != null) {
                ot6.d0(i6).n0(l14Var2.d, false);
                l14Var2.d = null;
            }
            d3aVar.a(l14Var2.b.title, (i5 == 5 || i5 == 7 || i5 == 6 || l14Var2.e || pdc.h(i6).p()) ? false : true);
            return;
        }
        if (i7 == 1) {
            h3a h3aVar2 = (h3a) view;
            h3aVar2.c = i;
            ImageReceiver imageReceiver = h3aVar2.n;
            int i11 = y3aVar.b;
            if (i < i11 || i >= y3aVar.c) {
                int i12 = y3aVar.F;
                e79Var = (i < i12 || i >= y3aVar.G) ? (e79) y3aVar.I0.get(i - y3aVar.d) : (e79) y3aVar.K0.get(i - i12);
            } else {
                e79Var = (e79) y3aVar.J0.get(i - i11);
            }
            if (i5 == 13) {
                h3aVar2.b = false;
                h3aVar2.E = true;
                h3aVar2.y = e79Var;
                h3aVar2.setDrawable(yv3.g(e79Var.f));
                h3aVar2.d(y3aVar.K.contains(e79Var), false);
                return;
            }
            h3aVar2.a(v2aVar);
            h3aVar2.E = true;
            h3aVar2.y = e79Var;
            h3aVar2.d(y3aVar.K.contains(e79Var), false);
            h3aVar2.b = false;
            if (e79Var.b || e79Var.f == null) {
                h3aVar2.s = false;
                h3aVar2.e = new gm(e79Var.g, (Paint.FontMetricsInt) null);
                h3aVar2.d = null;
                h3aVar2.h.f();
                imageReceiver.f();
                Drawable drawable = (Drawable) v2aVar.l3.get(h3aVar2.e.getDocumentId());
                if (drawable == null) {
                    cacheType3 = y3aVar.getCacheType();
                    if (cacheType3 == 3 && e79Var.e) {
                        cacheType3 = 27;
                    }
                    drawable = vl.m(i6, h3aVar2.e.getDocumentId(), null, cacheType3);
                    v2aVar.l3.put(h3aVar2.e.getDocumentId(), drawable);
                }
                h3aVar2.setDrawable(drawable);
            } else {
                h3aVar2.s = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ot6.d0(i6).r.get(e79Var.f);
                if (tL_availableReaction != null) {
                    wib f = vp3.f(tL_availableReaction.activate_animation, pqb.m6, 0.2f, null);
                    boolean e2 = l96.e(8200);
                    ImageReceiver imageReceiver2 = h3aVar2.h;
                    TLRPC.Document document2 = tL_availableReaction.select_animation;
                    if (e2) {
                        e79 e79Var2 = e79Var;
                        imageReceiver2.Y(io5.b(document2), "60_60_pcache", io5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", e79Var2, 0);
                        e79Var = e79Var2;
                    } else {
                        imageReceiver2.Z(io5.b(document2), "60_60_firstframe", null, null, f, 0L, "tgs", e79Var, 0);
                    }
                    ot6.d0(i6);
                    ot6.o1(imageReceiver, io5.b(tL_availableReaction.around_animation), a79.a());
                } else {
                    h3aVar2.h.f();
                    imageReceiver.f();
                }
                h3aVar2.e = null;
                h3aVar2.d = null;
                h3aVar2.setDrawable(null);
                g3a g3aVar = h3aVar2.K;
                if (g3aVar != null) {
                    g3aVar.setVisibility(8);
                    h3aVar2.K.setImageReceiver(null);
                }
            }
            if (!pdc.h(i6).p() && i5 == 14 && e79Var.b && e79Var.d) {
                h3aVar2.b();
                h3aVar2.K.setVisibility(0);
                h3aVar2.setEmojicon(null);
                return;
            }
            if (e79Var.e) {
                h3aVar2.setEmojicon(e79Var.f);
            } else {
                h3aVar2.setEmojicon(null);
            }
            g3a g3aVar2 = h3aVar2.K;
            if (g3aVar2 != null) {
                g3aVar2.setVisibility(4);
                return;
            }
            return;
        }
        if (i7 == 4) {
            c3a c3aVar = (c3a) view;
            int i13 = y3aVar.z0.get(i);
            l14 l14Var3 = (i13 < 0 || i13 >= arrayList5.size()) ? null : (l14) arrayList5.get(i13);
            if (i13 == -1) {
                y3aVar.H = c3aVar;
                c3aVar.a.setText("+" + ((arrayList4.size() - 40) + (z4 ? 1 : 0) + 1));
                return;
            }
            c3a c3aVar2 = y3aVar.H;
            if (l14Var3 == null) {
                if (c3aVar2 == c3aVar) {
                    y3aVar.H = null;
                    return;
                }
                return;
            } else {
                if (c3aVar2 == c3aVar) {
                    y3aVar.H = null;
                }
                TextView textView2 = c3aVar.a;
                StringBuilder sb = new StringBuilder("+");
                sb.append(l14Var3.c.size() - 23);
                textView2.setText(sb.toString());
                return;
            }
        }
        if (i7 == 5) {
            b3a b3aVar = (b3a) view;
            int i14 = y3aVar.A0.get(i);
            if (i14 < 0 || i14 >= arrayList5.size() || (l14Var = (l14) arrayList5.get(i14)) == null) {
                return;
            }
            String str2 = l14Var.b.title;
            boolean z5 = (l14Var.e || pdc.h(i6).p()) ? false : true;
            boolean z6 = l14Var.f;
            zd zdVar = new zd((Object) this, (Object) l14Var, i14, (byte) 15);
            rm8 rm8Var = b3aVar.c;
            FrameLayout frameLayout = b3aVar.a;
            b3aVar.d = str2;
            if (z5) {
                i3 = 8;
                frameLayout.setVisibility(8);
                r3 = 0;
                rm8Var.setVisibility(0);
                r11 = 0;
                rm8Var.b(sc6.a0("UnlockPremiumEmojiPack", null, 2131743509, str2), zdVar, false);
            } else {
                r3 = 0;
                i3 = 8;
                r11 = 0;
                rm8Var.setVisibility(8);
                frameLayout.setVisibility(0);
                frameLayout.setOnClickListener(zdVar);
            }
            if (z6) {
                a0 = sc6.M0(2131754355, r11);
                z3 = true;
            } else {
                z3 = true;
                Object[] objArr2 = new Object[1];
                objArr2[r3] = b3aVar.d;
                a0 = sc6.a0("AddStickersCount", r11, 2131754381, objArr2);
            }
            b3aVar.b.c(a0, r3, z3);
            frameLayout.setContentDescription(a0);
            ValueAnimator valueAnimator2 = b3aVar.e;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                b3aVar.e = r11;
            }
            frameLayout.setEnabled(!z6);
            frameLayout.setAlpha(z6 ? 0.6f : 1.0f);
            ValueAnimator valueAnimator3 = b3aVar.n;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                b3aVar.n = null;
            }
            Boolean bool = b3aVar.h;
            if (bool == null || bool.booleanValue() != z5) {
                b3aVar.h = Boolean.valueOf(z5);
                float f2 = z5 ? 1.0f : 0.0f;
                b3aVar.f = f2;
                frameLayout.setAlpha(1.0f - f2);
                rm8Var.setAlpha(b3aVar.f);
                rm8Var.setScaleX(b3aVar.f);
                rm8Var.setScaleY(b3aVar.f);
                rm8Var.setVisibility(b3aVar.h.booleanValue() ? 0 : i3);
                return;
            }
            return;
        }
        if (i7 == 7 || i7 == 9) {
            return;
        }
        h3a h3aVar3 = (h3a) view;
        h3aVar3.w = null;
        h3aVar3.x = null;
        h3aVar3.a = false;
        h3aVar3.c = i;
        h3aVar3.setPadding(gl.M(1.0f), gl.M(1.0f), gl.M(1.0f), gl.M(1.0f));
        int size = ((i5 == 4 && y3aVar.R) || i5 == 6) ? arrayList3.size() : (i5 == 4 || i5 == 3) ? arrayList4.size() : (arrayList4.size() <= 40 || y3aVar.D0) ? arrayList4.size() + (z4 ? 1 : 0) : 40;
        if (z4) {
            if (i == (y3aVar.a != -1 ? 1 : 0) + (y3aVar.w != -1 ? 1 : 0)) {
                z2 = hashSet.contains(null);
                h3aVar3.a = true;
                h3aVar3.setPadding(gl.M(5.0f), gl.M(5.0f), gl.M(5.0f), gl.M(5.0f));
                h3aVar3.e = null;
                h3aVar3.d = null;
                h3aVar3.R = false;
                ImageReceiver imageReceiver3 = h3aVar3.h;
                if (imageReceiver3 != null) {
                    imageReceiver3.f();
                }
                gmVar = h3aVar3.e;
                if (gmVar == null) {
                    vl vlVar = (vl) v2aVar.l3.get(gmVar.getDocumentId());
                    if (vlVar == null) {
                        if (h3aVar3.e.document != null) {
                            cacheType2 = y3aVar.getCacheType();
                            vlVar = vl.l(i6, cacheType2, h3aVar3.e.document);
                        } else {
                            cacheType = y3aVar.getCacheType();
                            vlVar = vl.m(i6, h3aVar3.e.getDocumentId(), null, cacheType);
                        }
                        v2aVar.l3.put(h3aVar3.e.getDocumentId(), vlVar);
                    }
                    h3aVar3.setDrawable(vlVar);
                } else {
                    h3aVar3.setDrawable(null);
                }
                h3aVar3.d(z2, false);
            }
        }
        if (i5 == 13) {
            if ((i - (y3aVar.a != -1 ? 1 : 0)) - (y3aVar.w != -1 ? 1 : 0) < arrayList.size()) {
                String str3 = (String) arrayList.get(((i - (y3aVar.a != -1 ? 1 : 0)) - (y3aVar.w != -1 ? 1 : 0)) - (z4 ? 1 : 0));
                h3aVar3.b = false;
                h3aVar3.E = false;
                h3aVar3.y = e79.b(str3);
                h3aVar3.setDrawable(yv3.g(str3));
                h3aVar3.d(y3aVar.K.contains(h3aVar3.y), false);
                return;
            }
        }
        int i15 = y3aVar.a;
        int i16 = i - (i15 != -1 ? 1 : 0);
        int i17 = y3aVar.w;
        if (i16 - (i17 != -1 ? 1 : 0) < size) {
            int i18 = ((i - (i15 != -1 ? 1 : 0)) - (i17 != -1 ? 1 : 0)) - (z4 ? 1 : 0);
            if (i5 == 4 && y3aVar.R) {
                h3aVar3.c((TLRPC.Document) arrayList3.get(i18), v2aVar);
            } else {
                if (i5 == 6) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList3.get(i18);
                    h3aVar3.c(document3, v2aVar);
                    if (document3 != null && hashSet.contains(Long.valueOf(document3.id))) {
                        z = true;
                    }
                } else {
                    gm gmVar2 = (gm) arrayList4.get(i18);
                    h3aVar3.e = gmVar2;
                    h3aVar3.d = gmVar2 == null ? null : gmVar2.document;
                    z = gmVar2 != null && hashSet.contains(Long.valueOf(gmVar2.getDocumentId()));
                    h3aVar3.R = false;
                    ImageReceiver imageReceiver4 = h3aVar3.h;
                    if (imageReceiver4 != null) {
                        imageReceiver4.f();
                    }
                }
                z2 = z;
            }
            z = false;
            z2 = z;
        } else {
            if (arrayList6.isEmpty() || (i2 = i - y3aVar.r) < 0 || i2 >= arrayList6.size()) {
                if (!arrayList2.isEmpty()) {
                    if (me4.f(i - (y3aVar.a != -1 ? 1 : 0), y3aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) >= 0) {
                        if (me4.f(i - (y3aVar.a != -1 ? 1 : 0), y3aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) < arrayList2.size()) {
                            gm gmVar3 = (gm) arrayList2.get(me4.f(i - (y3aVar.a != -1 ? 1 : 0), y3aVar.w != -1 ? 1 : 0, size, 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1));
                            h3aVar3.e = gmVar3;
                            h3aVar3.d = gmVar3 == null ? null : gmVar3.document;
                            z = gmVar3 != null && hashSet.contains(Long.valueOf(gmVar3.getDocumentId()));
                            h3aVar3.R = false;
                            ImageReceiver imageReceiver5 = h3aVar3.h;
                            if (imageReceiver5 != null) {
                                imageReceiver5.f();
                            }
                        }
                    }
                }
                for (int i19 = 0; i19 < sparseIntArray.size(); i19++) {
                    int keyAt = sparseIntArray.keyAt(i19);
                    int valueAt = sparseIntArray.valueAt(i19);
                    l14 l14Var4 = valueAt >= 0 ? (l14) arrayList5.get(valueAt) : null;
                    if (l14Var4 != null) {
                        boolean z7 = l14Var4.h;
                        ArrayList arrayList7 = l14Var4.c;
                        int size2 = z7 ? arrayList7.size() : Math.min(arrayList7.size(), 24);
                        int i20 = (i - keyAt) - 1;
                        if (i20 >= 0 && i20 < size2 && (document = (TLRPC.Document) l14Var4.c.get(i20)) != null) {
                            if (y3aVar.R) {
                                h3aVar3.c(document, y3aVar.j0);
                            } else {
                                h3aVar3.R = false;
                                ImageReceiver imageReceiver6 = h3aVar3.h;
                                if (imageReceiver6 != null) {
                                    imageReceiver6.f();
                                }
                                h3aVar3.e = new gm(document, (Paint.FontMetricsInt) null);
                            }
                            h3aVar3.d = document;
                        }
                    }
                }
                gm gmVar4 = h3aVar3.e;
                if (gmVar4 != null && hashSet.contains(Long.valueOf(gmVar4.getDocumentId()))) {
                    z = true;
                }
                z = false;
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList6.get(i - y3aVar.r);
                TLRPC.Document document4 = tL_starGiftUnique.getDocument();
                h3aVar3.e = new gm(document4, (Paint.FontMetricsInt) null);
                h3aVar3.d = document4;
                h3aVar3.w = tL_starGiftUnique;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) wza.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                if (stargiftattributebackdrop != null) {
                    h3aVar3.x = Integer.valueOf(stargiftattributebackdrop.pattern_color | (-1879048192));
                }
                z = h3aVar3.e != null && hashSet.contains(Long.valueOf(tL_starGiftUnique.id));
                h3aVar3.R = false;
                ImageReceiver imageReceiver7 = h3aVar3.h;
                if (imageReceiver7 != null) {
                    imageReceiver7.f();
                }
            }
            z2 = z;
        }
        gmVar = h3aVar3.e;
        if (gmVar == null) {
        }
        h3aVar3.d(z2, false);
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        y3a y3aVar = this.c;
        int i2 = y3aVar.a0;
        kqb kqbVar = y3aVar.a1;
        if (i == 0) {
            view = new d3a(y3aVar, y3aVar.getContext(), i2 == 6);
        } else if (i == 2) {
            view = new ImageView(y3aVar.getContext());
        } else if (i == 3 || i == 1 || i == 8) {
            h3a h3aVar = new h3a(y3aVar, y3aVar.getContext());
            if (i == 8) {
                h3aVar.R = true;
                ImageReceiver imageReceiver = new ImageReceiver(h3aVar);
                h3aVar.h = imageReceiver;
                h3aVar.r = imageReceiver;
                imageReceiver.g0(y3aVar.O);
                y3aVar.P = h3aVar;
                h3aVar.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
            }
            view = h3aVar;
        } else if (i == 4) {
            Context context = y3aVar.getContext();
            c3a c3aVar = new c3a(context);
            TextView textView = new TextView(context);
            c3aVar.a = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(-1);
            int v = y3aVar.h1 ? pqb.v(y3aVar.g1, pqb.p1(0.4f, pqb.w0(null, pqb.d6, false))) : en2.o(pqb.w0(null, pqb.Lf, false), 99);
            if (y3aVar.h1) {
                textView.setBackground(pqb.b0(gl.M(11.0f), v));
            } else {
                ShapeDrawable b0 = pqb.b0(gl.M(11.0f), v);
                jrb g = nrb.g(pqb.Lf, 99);
                textView.setBackground(b0);
                nrb.j(textView, b0, g, null, null);
            }
            textView.setTypeface(gl.o());
            textView.setPadding(gl.M(4.0f), gl.M(1.66f), gl.M(4.0f), gl.M(2.0f));
            c3aVar.addView(textView, que.e(-2, -2, 17));
            view = c3aVar;
        } else if (i == 5) {
            b3a b3aVar = new b3a(y3aVar.getContext());
            ri riVar = new ri(b3aVar.getContext(), false, false, false, (byte) 3);
            b3aVar.b = riVar;
            riVar.b(0.3f, 250L, t43.h);
            riVar.setTextSize(gl.M(14.0f));
            riVar.setTypeface(gl.o());
            nrb.U(riVar, pqb.Ji, kqbVar);
            riVar.setGravity(17);
            FrameLayout frameLayout = new FrameLayout(b3aVar.getContext());
            b3aVar.a = frameLayout;
            int i3 = pqb.Fi;
            hf0 e = gqb.e(pqb.v0(i3, kqbVar), 8.0f);
            jrb M = nrb.M(i3);
            jrb e2 = nrb.e(i3);
            frameLayout.setBackground(e);
            nrb.j(frameLayout, e, M, e2, kqbVar);
            frameLayout.addView(riVar, que.e(-1, -2, 17));
            b3aVar.addView(frameLayout, que.c(-1.0f, -1));
            rm8 rm8Var = new rm8(kqbVar, b3aVar.getContext(), false);
            b3aVar.c = rm8Var;
            rm8Var.setIcon(R.raw.unlock_icon);
            b3aVar.addView(rm8Var, que.c(-1.0f, -1));
            view = b3aVar;
        } else if (i == 6) {
            k39 k39Var = new k39(y3aVar.getContext(), (byte) 1);
            k39Var.setTextSize(1, 13.0f);
            if (i2 == 3) {
                k39Var.setText(sc6.M0(2131745368, null));
            } else if (i2 == 0 || i2 == 12 || i2 == 9 || i2 == 10) {
                k39Var.setText(sc6.M0(2131751133, null));
            } else {
                k39Var.setText(sc6.M0(2131746099, null));
            }
            k39Var.setGravity(17);
            nrb.X(k39Var, pqb.y6, kqbVar);
            view = k39Var;
        } else if (i == 7) {
            View wk4Var = new wk4(y3aVar.getContext(), 52, (byte) 0);
            wk4Var.setTag("searchbox");
            view = wk4Var;
        } else {
            view = new h3a(y3aVar, y3aVar.getContext());
        }
        if (y3aVar.g()) {
            view.setScaleX(0.0f);
            view.setScaleY(0.0f);
        }
        return new v89(view);
    }
}
