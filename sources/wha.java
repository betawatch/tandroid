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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class wha extends tn9 {
    public final /* synthetic */ xia c;

    public wha(xia xiaVar) {
        this.c = xiaVar;
    }

    @Override // tn9
    public final boolean D(vo9 vo9Var) {
        int i = vo9Var.f;
        return i == 2 || i == 1 || i == 3 || i == 8;
    }

    @Override // zn9
    public final int b() {
        return this.c.y0;
    }

    @Override // zn9
    public final long c(int i) {
        return Math.abs(((Long) this.c.z0.get(i)).longValue());
    }

    @Override // zn9
    public final int d(int i) {
        xia xiaVar = this.c;
        if (i == xiaVar.a) {
            return 7;
        }
        if (i >= xiaVar.b && i < xiaVar.c) {
            return 1;
        }
        if (i >= xiaVar.d && i < xiaVar.e) {
            return 1;
        }
        if (i >= xiaVar.I && i < xiaVar.J) {
            return 1;
        }
        if (i >= xiaVar.r && i < xiaVar.s) {
            return 3;
        }
        if (xiaVar.C0.indexOfKey(i) >= 0) {
            return 4;
        }
        if (xiaVar.D0.indexOfKey(i) >= 0) {
            return 5;
        }
        if (i == xiaVar.w) {
            return 6;
        }
        if (xiaVar.A0.indexOfKey(i) >= 0 || i == xiaVar.f || i == xiaVar.H || i == xiaVar.n || i == xiaVar.h || i == xiaVar.y) {
            return 0;
        }
        return i == xiaVar.x ? 8 : 3;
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
    @Override // zn9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vo9 vo9Var, int i) {
        boolean z;
        TLRPC.Document document;
        int i2;
        boolean z2;
        co coVar;
        int cacheType;
        int cacheType2;
        b84 b84Var;
        ?? r3;
        int i3;
        ?? r11;
        boolean z3;
        String a0;
        pl9 pl9Var;
        int cacheType3;
        int i4;
        String str;
        xia xiaVar = this.c;
        ArrayList arrayList = xiaVar.K0;
        ArrayList arrayList2 = xiaVar.O0;
        ArrayList arrayList3 = xiaVar.J0;
        SparseIntArray sparseIntArray = xiaVar.A0;
        boolean z4 = xiaVar.R0;
        ArrayList arrayList4 = xiaVar.H0;
        int i5 = xiaVar.d0;
        ArrayList arrayList5 = xiaVar.Q0;
        uha uhaVar = xiaVar.l0;
        HashSet hashSet = xiaVar.O;
        int i6 = xiaVar.c0;
        ArrayList arrayList6 = xiaVar.I0;
        int i7 = vo9Var.f;
        View view = vo9Var.a;
        if (i7 == 8) {
            gia giaVar = (gia) view;
            giaVar.c = i;
            giaVar.N = hashSet.contains(0L);
            return;
        }
        ValueAnimator valueAnimator = xiaVar.Z1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        if (i7 == 6) {
            TextView textView = (TextView) view;
            if (xiaVar.T0 != null) {
                long intValue = r0.intValue() * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i8 = calendar.get(6);
                    int i9 = calendar.get(1);
                    calendar.setTimeInMillis(intValue);
                    str = (calendar.get(6) == i8 && i9 == calendar.get(1)) ? uo6.a0(null, null, 2131743558, uo6.D0().o0().format(new Date(intValue))) : Math.abs(System.currentTimeMillis() - intValue) < 31536000000L ? uo6.D0().v0().format(new Date(intValue)) : uo6.D0().h0().format(new Date(intValue));
                    i4 = 1;
                } catch (Exception e) {
                    i4 = 1;
                    rk4.g(e, true);
                    str = "LOC_ERR";
                }
                Object[] objArr = new Object[i4];
                objArr[0] = str;
                textView.setText(uo6.a0("EmojiStatusExpireHint", null, 2131751088, objArr));
                return;
            }
            return;
        }
        if (i7 == 0) {
            cia ciaVar = (cia) view;
            if (i == xiaVar.y) {
                ciaVar.a(uo6.M0(2131745204, null), false);
                ciaVar.c.setVisibility(8);
                return;
            }
            if (i == xiaVar.f) {
                ciaVar.a(uo6.M0(2131745925, null), false);
                ciaVar.c.setVisibility(8);
                return;
            }
            if (i == xiaVar.H) {
                ciaVar.a(uo6.M0(2131744329, null), false);
                ciaVar.c.setVisibility(8);
                return;
            }
            ciaVar.c.setVisibility(8);
            if (i == xiaVar.h) {
                ciaVar.a(uo6.M0(2131746665, null), false);
                return;
            }
            if (i == xiaVar.n) {
                ciaVar.a(uo6.M0(2131751098, null), false);
                return;
            }
            int i10 = sparseIntArray.get(i);
            if (i10 < 0) {
                ciaVar.a(null, false);
                return;
            }
            b84 b84Var2 = (b84) arrayList5.get(i10);
            if (b84Var2.d != null) {
                i57.e0(i6).o0(b84Var2.d, false);
                b84Var2.d = null;
            }
            ciaVar.a(b84Var2.b.title, (i5 == 5 || i5 == 7 || i5 == 6 || b84Var2.e || yuc.h(i6).p()) ? false : true);
            return;
        }
        if (i7 == 1) {
            gia giaVar2 = (gia) view;
            giaVar2.c = i;
            ImageReceiver imageReceiver = giaVar2.h;
            int i11 = xiaVar.b;
            if (i < i11 || i >= xiaVar.c) {
                int i12 = xiaVar.I;
                pl9Var = (i < i12 || i >= xiaVar.J) ? (pl9) xiaVar.L0.get(i - xiaVar.d) : (pl9) xiaVar.N0.get(i - i12);
            } else {
                pl9Var = (pl9) xiaVar.M0.get(i - i11);
            }
            if (i5 == 13) {
                giaVar2.b = false;
                giaVar2.y = true;
                giaVar2.x = pl9Var;
                giaVar2.setDrawable(s24.g(pl9Var.f));
                giaVar2.d(xiaVar.N.contains(pl9Var), false);
                return;
            }
            giaVar2.a(uhaVar);
            giaVar2.y = true;
            giaVar2.x = pl9Var;
            giaVar2.d(xiaVar.N.contains(pl9Var), false);
            giaVar2.b = false;
            if (pl9Var.b || pl9Var.f == null) {
                giaVar2.r = false;
                giaVar2.e = new co(pl9Var.g, (Paint.FontMetricsInt) null);
                giaVar2.d = null;
                giaVar2.f.f();
                imageReceiver.f();
                Drawable drawable = (Drawable) uhaVar.m3.get(giaVar2.e.getDocumentId());
                if (drawable == null) {
                    cacheType3 = xiaVar.getCacheType();
                    if (cacheType3 == 3 && pl9Var.e) {
                        cacheType3 = 27;
                    }
                    drawable = rn.m(i6, giaVar2.e.getDocumentId(), null, cacheType3);
                    uhaVar.m3.put(giaVar2.e.getDocumentId(), drawable);
                }
                giaVar2.setDrawable(drawable);
            } else {
                giaVar2.r = true;
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) i57.e0(i6).r.get(pl9Var.f);
                if (tL_availableReaction != null) {
                    jzb f = fw3.f(tL_availableReaction.activate_animation, d7c.g6, 0.2f, null);
                    boolean e2 = ml6.e(8200);
                    ImageReceiver imageReceiver2 = giaVar2.f;
                    TLRPC.Document document2 = tL_availableReaction.select_animation;
                    if (e2) {
                        pl9 pl9Var2 = pl9Var;
                        imageReceiver2.X(tz5.b(document2), "60_60_pcache", tz5.b(tL_availableReaction.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", pl9Var2, 0);
                        pl9Var = pl9Var2;
                    } else {
                        imageReceiver2.Y(tz5.b(document2), "60_60_firstframe", null, null, f, 0L, "tgs", pl9Var, 0);
                    }
                    i57.e0(i6);
                    i57.p1(imageReceiver, tz5.b(tL_availableReaction.around_animation), ll9.a());
                } else {
                    giaVar2.f.f();
                    imageReceiver.f();
                }
                giaVar2.e = null;
                giaVar2.d = null;
                giaVar2.setDrawable(null);
                fia fiaVar = giaVar2.L;
                if (fiaVar != null) {
                    fiaVar.setVisibility(8);
                    giaVar2.L.setImageReceiver(null);
                }
            }
            if (!yuc.h(i6).p() && i5 == 14 && pl9Var.b && pl9Var.d) {
                giaVar2.b();
                giaVar2.L.setVisibility(0);
                giaVar2.setEmojicon(null);
                return;
            }
            if (pl9Var.e) {
                giaVar2.setEmojicon(pl9Var.f);
            } else {
                giaVar2.setEmojicon(null);
            }
            fia fiaVar2 = giaVar2.L;
            if (fiaVar2 != null) {
                fiaVar2.setVisibility(4);
                return;
            }
            return;
        }
        if (i7 == 4) {
            bia biaVar = (bia) view;
            int i13 = xiaVar.C0.get(i);
            b84 b84Var3 = (i13 < 0 || i13 >= arrayList5.size()) ? null : (b84) arrayList5.get(i13);
            if (i13 == -1) {
                xiaVar.K = biaVar;
                biaVar.a.setText("+" + ((arrayList4.size() - 40) + (z4 ? 1 : 0) + 1));
                return;
            }
            bia biaVar2 = xiaVar.K;
            if (b84Var3 == null) {
                if (biaVar2 == biaVar) {
                    xiaVar.K = null;
                    return;
                }
                return;
            } else {
                if (biaVar2 == biaVar) {
                    xiaVar.K = null;
                }
                TextView textView2 = biaVar.a;
                StringBuilder sb = new StringBuilder("+");
                sb.append(b84Var3.c.size() - 23);
                textView2.setText(sb.toString());
                return;
            }
        }
        if (i7 == 5) {
            aia aiaVar = (aia) view;
            int i14 = xiaVar.D0.get(i);
            if (i14 < 0 || i14 >= arrayList5.size() || (b84Var = (b84) arrayList5.get(i14)) == null) {
                return;
            }
            String str2 = b84Var.b.title;
            boolean z5 = (b84Var.e || yuc.h(i6).p()) ? false : true;
            boolean z6 = b84Var.f;
            wf wfVar = new wf((Object) this, (Object) b84Var, i14, (byte) 15);
            r09 r09Var = aiaVar.c;
            FrameLayout frameLayout = aiaVar.a;
            aiaVar.d = str2;
            if (z5) {
                i3 = 8;
                frameLayout.setVisibility(8);
                r3 = 0;
                r09Var.setVisibility(0);
                r11 = 0;
                r09Var.b(uo6.a0("UnlockPremiumEmojiPack", null, 2131743311, str2), wfVar, false);
            } else {
                r3 = 0;
                i3 = 8;
                r11 = 0;
                r09Var.setVisibility(8);
                frameLayout.setVisibility(0);
                frameLayout.setOnClickListener(wfVar);
            }
            if (z6) {
                a0 = uo6.M0(2131754355, r11);
                z3 = true;
            } else {
                z3 = true;
                Object[] objArr2 = new Object[1];
                objArr2[r3] = aiaVar.d;
                a0 = uo6.a0("AddStickersCount", r11, 2131754381, objArr2);
            }
            aiaVar.b.c(a0, r3, z3);
            frameLayout.setContentDescription(a0);
            ValueAnimator valueAnimator2 = aiaVar.e;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                aiaVar.e = r11;
            }
            frameLayout.setEnabled(!z6);
            frameLayout.setAlpha(z6 ? 0.6f : 1.0f);
            ValueAnimator valueAnimator3 = aiaVar.n;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                aiaVar.n = null;
            }
            Boolean bool = aiaVar.h;
            if (bool == null || bool.booleanValue() != z5) {
                aiaVar.h = Boolean.valueOf(z5);
                float f2 = z5 ? 1.0f : 0.0f;
                aiaVar.f = f2;
                frameLayout.setAlpha(1.0f - f2);
                r09Var.setAlpha(aiaVar.f);
                r09Var.setScaleX(aiaVar.f);
                r09Var.setScaleY(aiaVar.f);
                r09Var.setVisibility(aiaVar.h.booleanValue() ? 0 : i3);
                return;
            }
            return;
        }
        if (i7 == 7 || i7 == 9) {
            return;
        }
        gia giaVar3 = (gia) view;
        giaVar3.s = null;
        giaVar3.w = null;
        giaVar3.a = false;
        giaVar3.c = i;
        giaVar3.setPadding(cn.M(1.0f), cn.M(1.0f), cn.M(1.0f), cn.M(1.0f));
        int size = ((i5 == 4 && xiaVar.U) || i5 == 6) ? arrayList3.size() : (i5 == 4 || i5 == 3) ? arrayList4.size() : (arrayList4.size() <= 40 || xiaVar.G0) ? arrayList4.size() + (z4 ? 1 : 0) : 40;
        if (z4) {
            if (i == (xiaVar.a != -1 ? 1 : 0) + (xiaVar.w != -1 ? 1 : 0)) {
                z2 = hashSet.contains(null);
                giaVar3.a = true;
                giaVar3.setPadding(cn.M(5.0f), cn.M(5.0f), cn.M(5.0f), cn.M(5.0f));
                giaVar3.e = null;
                giaVar3.d = null;
                giaVar3.S = false;
                ImageReceiver imageReceiver3 = giaVar3.f;
                if (imageReceiver3 != null) {
                    imageReceiver3.f();
                }
                coVar = giaVar3.e;
                if (coVar == null) {
                    rn rnVar = (rn) uhaVar.m3.get(coVar.getDocumentId());
                    if (rnVar == null) {
                        if (giaVar3.e.document != null) {
                            cacheType2 = xiaVar.getCacheType();
                            rnVar = rn.l(i6, cacheType2, giaVar3.e.document);
                        } else {
                            cacheType = xiaVar.getCacheType();
                            rnVar = rn.m(i6, giaVar3.e.getDocumentId(), null, cacheType);
                        }
                        uhaVar.m3.put(giaVar3.e.getDocumentId(), rnVar);
                    }
                    giaVar3.setDrawable(rnVar);
                } else {
                    giaVar3.setDrawable(null);
                }
                giaVar3.d(z2, false);
            }
        }
        if (i5 == 13) {
            if ((i - (xiaVar.a != -1 ? 1 : 0)) - (xiaVar.w != -1 ? 1 : 0) < arrayList.size()) {
                String str3 = (String) arrayList.get(((i - (xiaVar.a != -1 ? 1 : 0)) - (xiaVar.w != -1 ? 1 : 0)) - (z4 ? 1 : 0));
                giaVar3.b = false;
                giaVar3.y = false;
                giaVar3.x = pl9.b(str3);
                giaVar3.setDrawable(s24.g(str3));
                giaVar3.d(xiaVar.N.contains(giaVar3.x), false);
                return;
            }
        }
        int i15 = xiaVar.a;
        int i16 = i - (i15 != -1 ? 1 : 0);
        int i17 = xiaVar.w;
        if (i16 - (i17 != -1 ? 1 : 0) < size) {
            int i18 = ((i - (i15 != -1 ? 1 : 0)) - (i17 != -1 ? 1 : 0)) - (z4 ? 1 : 0);
            if (i5 == 4 && xiaVar.U) {
                giaVar3.c((TLRPC.Document) arrayList3.get(i18), uhaVar);
            } else {
                if (i5 == 6) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList3.get(i18);
                    giaVar3.c(document3, uhaVar);
                    if (document3 != null && hashSet.contains(Long.valueOf(document3.id))) {
                        z = true;
                    }
                } else {
                    co coVar2 = (co) arrayList4.get(i18);
                    giaVar3.e = coVar2;
                    giaVar3.d = coVar2 == null ? null : coVar2.document;
                    z = coVar2 != null && hashSet.contains(Long.valueOf(coVar2.getDocumentId()));
                    giaVar3.S = false;
                    ImageReceiver imageReceiver4 = giaVar3.f;
                    if (imageReceiver4 != null) {
                        imageReceiver4.f();
                    }
                }
                z2 = z;
            }
            z = false;
            z2 = z;
        } else {
            if (arrayList6.isEmpty() || (i2 = i - xiaVar.r) < 0 || i2 >= arrayList6.size()) {
                if (!arrayList2.isEmpty()) {
                    if (((((i - (xiaVar.a != -1 ? 1 : 0)) - (xiaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) >= 0) {
                        if (((((i - (xiaVar.a != -1 ? 1 : 0)) - (xiaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) < arrayList2.size()) {
                            co coVar3 = (co) arrayList2.get(((((i - (xiaVar.a != -1 ? 1 : 0)) - (xiaVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1));
                            giaVar3.e = coVar3;
                            giaVar3.d = coVar3 == null ? null : coVar3.document;
                            z = coVar3 != null && hashSet.contains(Long.valueOf(coVar3.getDocumentId()));
                            giaVar3.S = false;
                            ImageReceiver imageReceiver5 = giaVar3.f;
                            if (imageReceiver5 != null) {
                                imageReceiver5.f();
                            }
                        }
                    }
                }
                for (int i19 = 0; i19 < sparseIntArray.size(); i19++) {
                    int keyAt = sparseIntArray.keyAt(i19);
                    int valueAt = sparseIntArray.valueAt(i19);
                    b84 b84Var4 = valueAt >= 0 ? (b84) arrayList5.get(valueAt) : null;
                    if (b84Var4 != null) {
                        boolean z7 = b84Var4.h;
                        ArrayList arrayList7 = b84Var4.c;
                        int size2 = z7 ? arrayList7.size() : Math.min(arrayList7.size(), 24);
                        int i20 = (i - keyAt) - 1;
                        if (i20 >= 0 && i20 < size2 && (document = (TLRPC.Document) b84Var4.c.get(i20)) != null) {
                            if (xiaVar.U) {
                                giaVar3.c(document, xiaVar.m0);
                            } else {
                                giaVar3.S = false;
                                ImageReceiver imageReceiver6 = giaVar3.f;
                                if (imageReceiver6 != null) {
                                    imageReceiver6.f();
                                }
                                giaVar3.e = new co(document, (Paint.FontMetricsInt) null);
                            }
                            giaVar3.d = document;
                        }
                    }
                }
                co coVar4 = giaVar3.e;
                if (coVar4 != null && hashSet.contains(Long.valueOf(coVar4.getDocumentId()))) {
                    z = true;
                }
                z = false;
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList6.get(i - xiaVar.r);
                TLRPC.Document document4 = tL_starGiftUnique.getDocument();
                giaVar3.e = new co(document4, (Paint.FontMetricsInt) null);
                giaVar3.d = document4;
                giaVar3.s = tL_starGiftUnique;
                TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) zfb.i(tL_starGiftUnique.attributes, TL_stars.starGiftAttributeBackdrop.class);
                if (stargiftattributebackdrop != null) {
                    giaVar3.w = Integer.valueOf(stargiftattributebackdrop.pattern_color | (-1879048192));
                }
                z = giaVar3.e != null && hashSet.contains(Long.valueOf(tL_starGiftUnique.id));
                giaVar3.S = false;
                ImageReceiver imageReceiver7 = giaVar3.f;
                if (imageReceiver7 != null) {
                    imageReceiver7.f();
                }
            }
            z2 = z;
        }
        coVar = giaVar3.e;
        if (coVar == null) {
        }
        giaVar3.d(z2, false);
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        View view;
        ValueAnimator valueAnimator;
        xia xiaVar = this.c;
        int i2 = xiaVar.d0;
        z6c z6cVar = xiaVar.d1;
        if (i == 0) {
            view = new cia(xiaVar, xiaVar.getContext(), i2 == 6);
        } else if (i == 2) {
            view = new ImageView(xiaVar.getContext());
        } else if (i == 3 || i == 1 || i == 8) {
            gia giaVar = new gia(xiaVar, xiaVar.getContext());
            if (i == 8) {
                giaVar.S = true;
                ImageReceiver imageReceiver = new ImageReceiver(giaVar);
                giaVar.f = imageReceiver;
                giaVar.n = imageReceiver;
                imageReceiver.f0(xiaVar.R);
                xiaVar.S = giaVar;
                giaVar.setPadding(cn.M(8.0f), cn.M(8.0f), cn.M(8.0f), cn.M(8.0f));
            }
            view = giaVar;
        } else if (i == 4) {
            Context context = xiaVar.getContext();
            bia biaVar = new bia(context);
            TextView textView = new TextView(context);
            biaVar.a = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(-1);
            int s = xiaVar.k1 ? d7c.s(xiaVar.j1, d7c.q1(0.4f, d7c.v0(null, d7c.X5, false))) : mr2.p(d7c.v0(null, d7c.Ff, false), 99);
            if (xiaVar.k1) {
                textView.setBackground(d7c.Z(cn.M(11.0f), s));
            } else {
                ShapeDrawable Z = d7c.Z(cn.M(11.0f), s);
                b8c g = f8c.g(d7c.Ff, 99);
                textView.setBackground(Z);
                f8c.j(textView, Z, g, null, null);
            }
            textView.setTypeface(cn.o());
            textView.setPadding(cn.M(4.0f), cn.M(1.66f), cn.M(4.0f), cn.M(2.0f));
            biaVar.addView(textView, eff.e(-2, -2, 17));
            view = biaVar;
        } else if (i == 5) {
            aia aiaVar = new aia(xiaVar.getContext());
            nk nkVar = new nk(aiaVar.getContext(), false, false, false, (byte) 3);
            aiaVar.b = nkVar;
            nkVar.b(0.3f, 250L, k93.h);
            nkVar.setTextSize(cn.M(14.0f));
            nkVar.setTypeface(cn.o());
            f8c.U(nkVar, d7c.Bi, z6cVar);
            nkVar.setGravity(17);
            FrameLayout frameLayout = new FrameLayout(aiaVar.getContext());
            aiaVar.a = frameLayout;
            int i3 = d7c.xi;
            k3a e = v6c.e(d7c.u0(i3, z6cVar), 8.0f);
            b8c M = f8c.M(i3);
            b8c e2 = f8c.e(i3);
            frameLayout.setBackground(e);
            f8c.j(frameLayout, e, M, e2, z6cVar);
            frameLayout.addView(nkVar, eff.e(-1, -2, 17));
            aiaVar.addView(frameLayout, eff.c(-1.0f, -1));
            r09 r09Var = new r09(z6cVar, aiaVar.getContext(), false);
            aiaVar.c = r09Var;
            r09Var.setIcon(R.raw.unlock_icon);
            aiaVar.addView(r09Var, eff.c(-1.0f, -1));
            view = aiaVar;
        } else if (i == 6) {
            wh9 wh9Var = new wh9(xiaVar.getContext(), (byte) 1);
            wh9Var.setTextSize(1, 13.0f);
            if (i2 == 3) {
                wh9Var.setText(uo6.M0(2131745204, null));
            } else if (i2 == 0 || i2 == 12 || i2 == 9 || i2 == 10) {
                wh9Var.setText(uo6.M0(2131751099, null));
            } else {
                wh9Var.setText(uo6.M0(2131745944, null));
            }
            wh9Var.setGravity(17);
            f8c.X(wh9Var, d7c.s6, z6cVar);
            view = wh9Var;
        } else if (i == 7) {
            View us4Var = new us4(xiaVar.getContext(), 52, (byte) 0);
            us4Var.setTag("searchbox");
            view = us4Var;
        } else {
            view = new gia(xiaVar, xiaVar.getContext());
        }
        if (xiaVar.a0 || ((valueAnimator = xiaVar.Z1) != null && valueAnimator.isRunning())) {
            view.setScaleX(0.0f);
            view.setScaleY(0.0f);
        }
        return new en9(view);
    }
}
