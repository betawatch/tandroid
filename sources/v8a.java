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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class v8a extends jf9 {
    public final /* synthetic */ v9a c;

    public v8a(v9a v9aVar) {
        this.c = v9aVar;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        int i = kg9Var.f;
        return i == 2 || i == 1 || i == 3 || i == 8;
    }

    @Override // of9
    public final int b() {
        return this.c.y0;
    }

    @Override // of9
    public final long c(int i) {
        return Math.abs(((Long) this.c.z0.get(i)).longValue());
    }

    @Override // of9
    public final int d(int i) {
        v9a v9aVar = this.c;
        if (i == v9aVar.a) {
            return 7;
        }
        if (i >= v9aVar.b && i < v9aVar.c) {
            return 1;
        }
        if (i >= v9aVar.d && i < v9aVar.e) {
            return 1;
        }
        if (i >= v9aVar.I && i < v9aVar.J) {
            return 1;
        }
        if (i >= v9aVar.r && i < v9aVar.s) {
            return 3;
        }
        if (v9aVar.C0.indexOfKey(i) >= 0) {
            return 4;
        }
        if (v9aVar.D0.indexOfKey(i) >= 0) {
            return 5;
        }
        if (i == v9aVar.w) {
            return 6;
        }
        if (v9aVar.A0.indexOfKey(i) >= 0 || i == v9aVar.f || i == v9aVar.H || i == v9aVar.n || i == v9aVar.h || i == v9aVar.y) {
            return 0;
        }
        return i == v9aVar.x ? 8 : 3;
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
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
        boolean z;
        TLRPC.Document document;
        int i2;
        boolean z2;
        nn nnVar;
        int cacheType;
        int cacheType2;
        i44 i44Var;
        ?? r3;
        int i3;
        ?? r11;
        boolean z3;
        String a0;
        id9 id9Var;
        int cacheType3;
        int i4;
        String str;
        v9a v9aVar = this.c;
        ArrayList arrayList = v9aVar.K0;
        ArrayList arrayList2 = v9aVar.O0;
        ArrayList arrayList3 = v9aVar.J0;
        SparseIntArray sparseIntArray = v9aVar.A0;
        boolean z4 = v9aVar.R0;
        ArrayList arrayList4 = v9aVar.H0;
        int i5 = v9aVar.d0;
        ArrayList arrayList5 = v9aVar.Q0;
        t8a t8aVar = v9aVar.l0;
        HashSet hashSet = v9aVar.O;
        int i6 = v9aVar.c0;
        ArrayList arrayList6 = v9aVar.I0;
        int i7 = kg9Var.f;
        View view = kg9Var.a;
        if (i7 == 8) {
            f9a f9aVar = (f9a) view;
            f9aVar.c = i;
            f9aVar.N = hashSet.contains(0L);
            return;
        }
        ValueAnimator valueAnimator = v9aVar.Z1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        if (i7 == 6) {
            TextView textView = (TextView) view;
            if (v9aVar.T0 != null) {
                long intValue = r0.intValue() * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i8 = calendar.get(6);
                    int i9 = calendar.get(1);
                    calendar.setTimeInMillis(intValue);
                    str = (calendar.get(6) == i8 && i9 == calendar.get(1)) ? ki6.a0(null, null, 2131743558, ki6.D0().o0().format(new Date(intValue))) : Math.abs(System.currentTimeMillis() - intValue) < 31536000000L ? ki6.D0().v0().format(new Date(intValue)) : ki6.D0().h0().format(new Date(intValue));
                    i4 = 1;
                } catch (Exception e) {
                    i4 = 1;
                    tg4.g(e, true);
                    str = "LOC_ERR";
                }
                Object[] objArr = new Object[i4];
                objArr[0] = str;
                textView.setText(ki6.a0("EmojiStatusExpireHint", null, 2131751088, objArr));
                return;
            }
            return;
        }
        if (i7 == 0) {
            b9a b9aVar = (b9a) view;
            if (i == v9aVar.y) {
                b9aVar.a(ki6.M0(2131745204, null), false);
                b9aVar.c.setVisibility(8);
                return;
            }
            if (i == v9aVar.f) {
                b9aVar.a(ki6.M0(2131745925, null), false);
                b9aVar.c.setVisibility(8);
                return;
            }
            if (i == v9aVar.H) {
                b9aVar.a(ki6.M0(2131744329, null), false);
                b9aVar.c.setVisibility(8);
                return;
            }
            b9aVar.c.setVisibility(8);
            if (i == v9aVar.h) {
                b9aVar.a(ki6.M0(2131746665, null), false);
                return;
            }
            if (i == v9aVar.n) {
                b9aVar.a(ki6.M0(2131751098, null), false);
                return;
            }
            int i10 = sparseIntArray.get(i);
            if (i10 < 0) {
                b9aVar.a(null, false);
                return;
            }
            i44 i44Var2 = (i44) arrayList5.get(i10);
            if (i44Var2.d != null) {
                sy6.e0(i6).o0(i44Var2.d, false);
                i44Var2.d = null;
            }
            b9aVar.a(i44Var2.b.title, (i5 == 5 || i5 == 7 || i5 == 6 || i44Var2.e || b6f.h(i6).p()) ? false : true);
            return;
        }
        if (i7 == 1) {
            f9a f9aVar2 = (f9a) view;
            f9aVar2.c = i;
            ImageReceiver imageReceiver = f9aVar2.h;
            int i11 = v9aVar.b;
            if (i < i11 || i >= v9aVar.c) {
                int i12 = v9aVar.I;
                id9Var = (i < i12 || i >= v9aVar.J) ? (id9) v9aVar.L0.get(i - v9aVar.d) : (id9) v9aVar.N0.get(i - i12);
            } else {
                id9Var = (id9) v9aVar.M0.get(i - i11);
            }
            if (i5 == 13) {
                f9aVar2.b = false;
                f9aVar2.y = true;
                f9aVar2.x = id9Var;
                f9aVar2.setDrawable(nz3.g(id9Var.f));
                f9aVar2.d(v9aVar.N.contains(id9Var), false);
                return;
            }
            f9aVar2.a(t8aVar);
            f9aVar2.y = true;
            f9aVar2.x = id9Var;
            f9aVar2.d(v9aVar.N.contains(id9Var), false);
            f9aVar2.b = false;
            if (id9Var.b || id9Var.f == null) {
                f9aVar2.r = false;
                f9aVar2.e = new nn(id9Var.g, (Paint.FontMetricsInt) null);
                f9aVar2.d = null;
                f9aVar2.f.f();
                imageReceiver.f();
                Drawable drawable = (Drawable) t8aVar.m3.get(f9aVar2.e.getDocumentId());
                if (drawable == null) {
                    cacheType3 = v9aVar.getCacheType();
                    if (cacheType3 == 3 && id9Var.e) {
                        cacheType3 = 27;
                    }
                    drawable = cn.m(i6, f9aVar2.e.getDocumentId(), null, cacheType3);
                    t8aVar.m3.put(f9aVar2.e.getDocumentId(), drawable);
                }
                f9aVar2.setDrawable(drawable);
            } else {
                f9aVar2.r = true;
                dqb dqbVar = (dqb) sy6.e0(i6).r.get(id9Var.f);
                if (dqbVar != null) {
                    lob f = at3.f(dqbVar.activate_animation, aje.g6, 0.2f, null);
                    boolean e2 = crh.e(8200);
                    ImageReceiver imageReceiver2 = f9aVar2.f;
                    TLRPC.Document document2 = dqbVar.select_animation;
                    if (e2) {
                        id9 id9Var2 = id9Var;
                        imageReceiver2.W(yt5.b(document2), "60_60_pcache", yt5.b(dqbVar.select_animation), "30_30_firstframe", null, null, f, 0L, "tgs", id9Var2, 0);
                        id9Var = id9Var2;
                    } else {
                        imageReceiver2.X(yt5.b(document2), "60_60_firstframe", null, null, f, 0L, "tgs", id9Var, 0);
                    }
                    sy6.e0(i6);
                    sy6.p1(imageReceiver, yt5.b(dqbVar.around_animation), ed9.a());
                } else {
                    f9aVar2.f.f();
                    imageReceiver.f();
                }
                f9aVar2.e = null;
                f9aVar2.d = null;
                f9aVar2.setDrawable(null);
                e9a e9aVar = f9aVar2.L;
                if (e9aVar != null) {
                    e9aVar.setVisibility(8);
                    f9aVar2.L.setImageReceiver(null);
                }
            }
            if (!b6f.h(i6).p() && i5 == 14 && id9Var.b && id9Var.d) {
                f9aVar2.b();
                f9aVar2.L.setVisibility(0);
                f9aVar2.setEmojicon(null);
                return;
            }
            if (id9Var.e) {
                f9aVar2.setEmojicon(id9Var.f);
            } else {
                f9aVar2.setEmojicon(null);
            }
            e9a e9aVar2 = f9aVar2.L;
            if (e9aVar2 != null) {
                e9aVar2.setVisibility(4);
                return;
            }
            return;
        }
        if (i7 == 4) {
            a9a a9aVar = (a9a) view;
            int i13 = v9aVar.C0.get(i);
            i44 i44Var3 = (i13 < 0 || i13 >= arrayList5.size()) ? null : (i44) arrayList5.get(i13);
            if (i13 == -1) {
                v9aVar.K = a9aVar;
                a9aVar.a.setText("+" + ((arrayList4.size() - 40) + (z4 ? 1 : 0) + 1));
                return;
            }
            a9a a9aVar2 = v9aVar.K;
            if (i44Var3 == null) {
                if (a9aVar2 == a9aVar) {
                    v9aVar.K = null;
                    return;
                }
                return;
            } else {
                if (a9aVar2 == a9aVar) {
                    v9aVar.K = null;
                }
                TextView textView2 = a9aVar.a;
                StringBuilder sb = new StringBuilder("+");
                sb.append(i44Var3.c.size() - 23);
                textView2.setText(sb.toString());
                return;
            }
        }
        if (i7 == 5) {
            z8a z8aVar = (z8a) view;
            int i14 = v9aVar.D0.get(i);
            if (i14 < 0 || i14 >= arrayList5.size() || (i44Var = (i44) arrayList5.get(i14)) == null) {
                return;
            }
            String str2 = i44Var.b.title;
            boolean z5 = (i44Var.e || b6f.h(i6).p()) ? false : true;
            boolean z6 = i44Var.f;
            yf yfVar = new yf((Object) this, (Object) i44Var, i14, (byte) 15);
            ct8 ct8Var = z8aVar.c;
            FrameLayout frameLayout = z8aVar.a;
            z8aVar.d = str2;
            if (z5) {
                i3 = 8;
                frameLayout.setVisibility(8);
                r3 = 0;
                ct8Var.setVisibility(0);
                r11 = 0;
                ct8Var.b(ki6.a0("UnlockPremiumEmojiPack", null, 2131743311, str2), yfVar, false);
            } else {
                r3 = 0;
                i3 = 8;
                r11 = 0;
                ct8Var.setVisibility(8);
                frameLayout.setVisibility(0);
                frameLayout.setOnClickListener(yfVar);
            }
            if (z6) {
                a0 = ki6.M0(2131754355, r11);
                z3 = true;
            } else {
                z3 = true;
                Object[] objArr2 = new Object[1];
                objArr2[r3] = z8aVar.d;
                a0 = ki6.a0("AddStickersCount", r11, 2131754381, objArr2);
            }
            z8aVar.b.c(a0, r3, z3);
            frameLayout.setContentDescription(a0);
            ValueAnimator valueAnimator2 = z8aVar.e;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                z8aVar.e = r11;
            }
            frameLayout.setEnabled(!z6);
            frameLayout.setAlpha(z6 ? 0.6f : 1.0f);
            ValueAnimator valueAnimator3 = z8aVar.n;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                z8aVar.n = null;
            }
            Boolean bool = z8aVar.h;
            if (bool == null || bool.booleanValue() != z5) {
                z8aVar.h = Boolean.valueOf(z5);
                float f2 = z5 ? 1.0f : 0.0f;
                z8aVar.f = f2;
                frameLayout.setAlpha(1.0f - f2);
                ct8Var.setAlpha(z8aVar.f);
                ct8Var.setScaleX(z8aVar.f);
                ct8Var.setScaleY(z8aVar.f);
                ct8Var.setVisibility(z8aVar.h.booleanValue() ? 0 : i3);
                return;
            }
            return;
        }
        if (i7 == 7 || i7 == 9) {
            return;
        }
        f9a f9aVar3 = (f9a) view;
        f9aVar3.s = null;
        f9aVar3.w = null;
        f9aVar3.a = false;
        f9aVar3.c = i;
        f9aVar3.setPadding(nm.M(1.0f), nm.M(1.0f), nm.M(1.0f), nm.M(1.0f));
        int size = ((i5 == 4 && v9aVar.U) || i5 == 6) ? arrayList3.size() : (i5 == 4 || i5 == 3) ? arrayList4.size() : (arrayList4.size() <= 40 || v9aVar.G0) ? arrayList4.size() + (z4 ? 1 : 0) : 40;
        if (z4) {
            if (i == (v9aVar.a != -1 ? 1 : 0) + (v9aVar.w != -1 ? 1 : 0)) {
                z2 = hashSet.contains(null);
                f9aVar3.a = true;
                f9aVar3.setPadding(nm.M(5.0f), nm.M(5.0f), nm.M(5.0f), nm.M(5.0f));
                f9aVar3.e = null;
                f9aVar3.d = null;
                f9aVar3.S = false;
                ImageReceiver imageReceiver3 = f9aVar3.f;
                if (imageReceiver3 != null) {
                    imageReceiver3.f();
                }
                nnVar = f9aVar3.e;
                if (nnVar == null) {
                    cn cnVar = (cn) t8aVar.m3.get(nnVar.getDocumentId());
                    if (cnVar == null) {
                        if (f9aVar3.e.document != null) {
                            cacheType2 = v9aVar.getCacheType();
                            cnVar = cn.l(i6, cacheType2, f9aVar3.e.document);
                        } else {
                            cacheType = v9aVar.getCacheType();
                            cnVar = cn.m(i6, f9aVar3.e.getDocumentId(), null, cacheType);
                        }
                        t8aVar.m3.put(f9aVar3.e.getDocumentId(), cnVar);
                    }
                    f9aVar3.setDrawable(cnVar);
                } else {
                    f9aVar3.setDrawable(null);
                }
                f9aVar3.d(z2, false);
            }
        }
        if (i5 == 13) {
            if ((i - (v9aVar.a != -1 ? 1 : 0)) - (v9aVar.w != -1 ? 1 : 0) < arrayList.size()) {
                String str3 = (String) arrayList.get(((i - (v9aVar.a != -1 ? 1 : 0)) - (v9aVar.w != -1 ? 1 : 0)) - (z4 ? 1 : 0));
                f9aVar3.b = false;
                f9aVar3.y = false;
                f9aVar3.x = id9.c(str3);
                f9aVar3.setDrawable(nz3.g(str3));
                f9aVar3.d(v9aVar.N.contains(f9aVar3.x), false);
                return;
            }
        }
        int i15 = v9aVar.a;
        int i16 = i - (i15 != -1 ? 1 : 0);
        int i17 = v9aVar.w;
        if (i16 - (i17 != -1 ? 1 : 0) < size) {
            int i18 = ((i - (i15 != -1 ? 1 : 0)) - (i17 != -1 ? 1 : 0)) - (z4 ? 1 : 0);
            if (i5 == 4 && v9aVar.U) {
                f9aVar3.c((TLRPC.Document) arrayList3.get(i18), t8aVar);
            } else {
                if (i5 == 6) {
                    TLRPC.Document document3 = (TLRPC.Document) arrayList3.get(i18);
                    f9aVar3.c(document3, t8aVar);
                    if (document3 != null && hashSet.contains(Long.valueOf(document3.id))) {
                        z = true;
                    }
                } else {
                    nn nnVar2 = (nn) arrayList4.get(i18);
                    f9aVar3.e = nnVar2;
                    f9aVar3.d = nnVar2 == null ? null : nnVar2.document;
                    z = nnVar2 != null && hashSet.contains(Long.valueOf(nnVar2.getDocumentId()));
                    f9aVar3.S = false;
                    ImageReceiver imageReceiver4 = f9aVar3.f;
                    if (imageReceiver4 != null) {
                        imageReceiver4.f();
                    }
                }
                z2 = z;
            }
            z = false;
            z2 = z;
        } else {
            if (arrayList6.isEmpty() || (i2 = i - v9aVar.r) < 0 || i2 >= arrayList6.size()) {
                if (!arrayList2.isEmpty()) {
                    if (((((i - (v9aVar.a != -1 ? 1 : 0)) - (v9aVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) >= 0) {
                        if (((((i - (v9aVar.a != -1 ? 1 : 0)) - (v9aVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) < arrayList2.size()) {
                            nn nnVar3 = (nn) arrayList2.get(((((i - (v9aVar.a != -1 ? 1 : 0)) - (v9aVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1));
                            f9aVar3.e = nnVar3;
                            f9aVar3.d = nnVar3 == null ? null : nnVar3.document;
                            z = nnVar3 != null && hashSet.contains(Long.valueOf(nnVar3.getDocumentId()));
                            f9aVar3.S = false;
                            ImageReceiver imageReceiver5 = f9aVar3.f;
                            if (imageReceiver5 != null) {
                                imageReceiver5.f();
                            }
                        }
                    }
                }
                for (int i19 = 0; i19 < sparseIntArray.size(); i19++) {
                    int keyAt = sparseIntArray.keyAt(i19);
                    int valueAt = sparseIntArray.valueAt(i19);
                    i44 i44Var4 = valueAt >= 0 ? (i44) arrayList5.get(valueAt) : null;
                    if (i44Var4 != null) {
                        boolean z7 = i44Var4.h;
                        ArrayList arrayList7 = i44Var4.c;
                        int size2 = z7 ? arrayList7.size() : Math.min(arrayList7.size(), 24);
                        int i20 = (i - keyAt) - 1;
                        if (i20 >= 0 && i20 < size2 && (document = (TLRPC.Document) i44Var4.c.get(i20)) != null) {
                            if (v9aVar.U) {
                                f9aVar3.c(document, v9aVar.m0);
                            } else {
                                f9aVar3.S = false;
                                ImageReceiver imageReceiver6 = f9aVar3.f;
                                if (imageReceiver6 != null) {
                                    imageReceiver6.f();
                                }
                                f9aVar3.e = new nn(document, (Paint.FontMetricsInt) null);
                            }
                            f9aVar3.d = document;
                        }
                    }
                }
                nn nnVar4 = f9aVar3.e;
                if (nnVar4 != null && hashSet.contains(Long.valueOf(nnVar4.getDocumentId()))) {
                    z = true;
                }
                z = false;
            } else {
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) arrayList6.get(i - v9aVar.r);
                TLRPC.Document document4 = tL_starGiftUnique.getDocument();
                f9aVar3.e = new nn(document4, (Paint.FontMetricsInt) null);
                f9aVar3.d = document4;
                f9aVar3.s = tL_starGiftUnique;
                rpc rpcVar = (rpc) o5b.i(tL_starGiftUnique.attributes, rpc.class);
                if (rpcVar != null) {
                    f9aVar3.w = Integer.valueOf(rpcVar.pattern_color | (-1879048192));
                }
                z = f9aVar3.e != null && hashSet.contains(Long.valueOf(tL_starGiftUnique.id));
                f9aVar3.S = false;
                ImageReceiver imageReceiver7 = f9aVar3.f;
                if (imageReceiver7 != null) {
                    imageReceiver7.f();
                }
            }
            z2 = z;
        }
        nnVar = f9aVar3.e;
        if (nnVar == null) {
        }
        f9aVar3.d(z2, false);
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        ValueAnimator valueAnimator;
        v9a v9aVar = this.c;
        int i2 = v9aVar.d0;
        wie wieVar = v9aVar.d1;
        if (i == 0) {
            view = new b9a(v9aVar, v9aVar.getContext(), i2 == 6);
        } else if (i == 2) {
            view = new ImageView(v9aVar.getContext());
        } else if (i == 3 || i == 1 || i == 8) {
            f9a f9aVar = new f9a(v9aVar, v9aVar.getContext());
            if (i == 8) {
                f9aVar.S = true;
                ImageReceiver imageReceiver = new ImageReceiver(f9aVar);
                f9aVar.f = imageReceiver;
                f9aVar.n = imageReceiver;
                imageReceiver.e0(v9aVar.R);
                v9aVar.S = f9aVar;
                f9aVar.setPadding(nm.M(8.0f), nm.M(8.0f), nm.M(8.0f), nm.M(8.0f));
            }
            view = f9aVar;
        } else if (i == 4) {
            Context context = v9aVar.getContext();
            a9a a9aVar = new a9a(context);
            TextView textView = new TextView(context);
            a9aVar.a = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(-1);
            int s = v9aVar.k1 ? aje.s(v9aVar.j1, aje.q1(0.4f, aje.v0(null, aje.X5, false))) : ro2.p(aje.v0(null, aje.Ff, false), 99);
            if (v9aVar.k1) {
                textView.setBackground(aje.Z(nm.M(11.0f), s));
            } else {
                ShapeDrawable Z = aje.Z(nm.M(11.0f), s);
                yje g = cke.g(aje.Ff, 99);
                textView.setBackground(Z);
                cke.j(textView, Z, g, null, null);
            }
            textView.setTypeface(nm.o());
            textView.setPadding(nm.M(4.0f), nm.M(1.66f), nm.M(4.0f), nm.M(2.0f));
            a9aVar.addView(textView, nqh.e(-2, -2, 17));
            view = a9aVar;
        } else if (i == 5) {
            z8a z8aVar = new z8a(v9aVar.getContext());
            ck ckVar = new ck(z8aVar.getContext(), false, false, false, (byte) 3);
            z8aVar.b = ckVar;
            ckVar.b(0.3f, 250L, h63.h);
            ckVar.setTextSize(nm.M(14.0f));
            ckVar.setTypeface(nm.o());
            cke.U(ckVar, aje.Bi, wieVar);
            ckVar.setGravity(17);
            FrameLayout frameLayout = new FrameLayout(z8aVar.getContext());
            z8aVar.a = frameLayout;
            int i3 = aje.xi;
            wu9 e = sie.e(aje.u0(i3, wieVar), 8.0f);
            yje M = cke.M(i3);
            yje e2 = cke.e(i3);
            frameLayout.setBackground(e);
            cke.j(frameLayout, e, M, e2, wieVar);
            frameLayout.addView(ckVar, nqh.e(-1, -2, 17));
            z8aVar.addView(frameLayout, nqh.c(-1.0f, -1));
            ct8 ct8Var = new ct8(wieVar, z8aVar.getContext(), false);
            z8aVar.c = ct8Var;
            ct8Var.setIcon(R.raw.unlock_icon);
            z8aVar.addView(ct8Var, nqh.c(-1.0f, -1));
            view = z8aVar;
        } else if (i == 6) {
            l77 l77Var = new l77(v9aVar.getContext(), (byte) 6);
            l77Var.setTextSize(1, 13.0f);
            if (i2 == 3) {
                l77Var.setText(ki6.M0(2131745204, null));
            } else if (i2 == 0 || i2 == 12 || i2 == 9 || i2 == 10) {
                l77Var.setText(ki6.M0(2131751099, null));
            } else {
                l77Var.setText(ki6.M0(2131745944, null));
            }
            l77Var.setGravity(17);
            cke.X(l77Var, aje.s6, wieVar);
            view = l77Var;
        } else if (i == 7) {
            View so4Var = new so4(v9aVar.getContext(), 52, (byte) 0);
            so4Var.setTag("searchbox");
            view = so4Var;
        } else {
            view = new f9a(v9aVar, v9aVar.getContext());
        }
        if (v9aVar.a0 || ((valueAnimator = v9aVar.Z1) != null && valueAnimator.isRunning())) {
            view.setScaleX(0.0f);
            view.setScaleY(0.0f);
        }
        return new ue9(view);
    }
}
