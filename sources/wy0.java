// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wy0 extends fg9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wy0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // fg9
    public final boolean D(hh9 hh9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
                return true;
            case 4:
                int i = hh9Var.f;
                return i == 1 || (i == 0 && ((b15) this.d).n1 == Integer.MAX_VALUE);
            case 5:
                return true;
            case 6:
                int i2 = hh9Var.f;
                return i2 == 0 || i2 == 2;
            case 7:
                return hh9Var.f == 1;
            case 8:
                int i3 = hh9Var.f;
                return i3 == 1 || i3 == 2;
            case 9:
                return true;
            case 10:
                return false;
            case 11:
            default:
                return true;
        }
    }

    public final db7 E(int i) {
        a5a a5aVar = (a5a) this.d;
        int i2 = a5aVar.w;
        if (i >= i2 && i < a5aVar.x) {
            return (db7) a5aVar.e.get(i - i2);
        }
        int i3 = a5aVar.E;
        if (i < i3 || i >= a5aVar.F) {
            return null;
        }
        return (db7) a5aVar.f.get(i - i3);
    }

    public final void H(int i, int i2) {
        int[] iArr = ((v4b) this.d).N2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    @Override // lg9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return 1;
            case 1:
                return !((yh3) obj).X1.h() ? 3 : 1;
            case 2:
                return ((kc4) obj).d.size();
            case 3:
                return ((sl4) obj).g3.size();
            case 4:
                ArrayList arrayList = ((b15) obj).j1;
                return (arrayList.isEmpty() ? 0 : arrayList.size() + 1) + 1;
            case 5:
                return ((oc7) obj).c.size();
            case 6:
                return ((ky7) obj).h;
            case 7:
                return ((hu8) obj).W1;
            case 8:
                return ((a5a) obj).r;
            case 9:
                return ((o5a) obj).r.size();
            case 10:
                return ((v4b) obj).N2.length;
            case 11:
                return ((wac) obj).U.size();
            default:
                return 12;
        }
    }

    @Override // lg9
    public final long c(int i) {
        iy7 iy7Var;
        switch (this.c) {
            case 6:
                ky7 ky7Var = (ky7) this.d;
                int i2 = ky7Var.E;
                if (i < i2 || i >= ky7Var.F) {
                    int i3 = ky7Var.n;
                    iy7Var = (i < i3 || i >= ky7Var.r) ? null : (iy7) ky7Var.a.get(i - i3);
                } else {
                    iy7Var = (iy7) ky7Var.b.get(i - i2);
                }
                if (iy7Var != null) {
                    return iy7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == ky7Var.y) {
                    return 2L;
                }
                if (i == ky7Var.s) {
                    return 3L;
                }
                if (i == ky7Var.w) {
                    return 4L;
                }
                if (i == ky7Var.x) {
                    return 5L;
                }
                throw new RuntimeException();
            default:
                return super.c(i);
        }
    }

    @Override // lg9
    public final int d(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
            case 1:
                return i;
            case 2:
                return ((ic4) ((kc4) obj).d.get(i)).a;
            case 3:
            case 5:
            default:
                return super.d(i);
            case 4:
                if (i == b() - 1) {
                    return 2;
                }
                return i != 0 ? 1 : 0;
            case 6:
                ky7 ky7Var = (ky7) obj;
                if (i < ky7Var.E || i >= ky7Var.F) {
                    if (i == 0 || i == ky7Var.y) {
                        return 1;
                    }
                    if (i == ky7Var.s) {
                        return 2;
                    }
                    if (i == ky7Var.w || i == ky7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 7:
                hu8 hu8Var = (hu8) obj;
                if (i != hu8Var.X1) {
                    if (i >= hu8Var.Y1 && i < hu8Var.Z1) {
                        return hu8Var.V0();
                    }
                    if (i >= hu8Var.a2 && i < hu8Var.b2) {
                        return 1;
                    }
                    if (i == hu8Var.c2) {
                        return 2;
                    }
                    if (i == hu8Var.d2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == hu8Var.e2) {
                        return 5;
                    }
                }
                return 0;
            case 8:
                a5a a5aVar = (a5a) obj;
                if (i == a5aVar.s || i == a5aVar.y) {
                    return 0;
                }
                db7 E = E(i);
                return (E == null || !E.K3()) ? 1 : 2;
        }
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        TextView textView;
        byte b;
        String l;
        boolean z;
        m5a m5aVar;
        byte b2 = this.c;
        iy7 iy7Var = null;
        Object obj = this.d;
        switch (b2) {
            case 0:
            case 1:
                break;
            case 2:
                kc4 kc4Var = (kc4) obj;
                ArrayList arrayList = kc4Var.d;
                if (((ic4) arrayList.get(i)).a == 1) {
                    jc4 jc4Var = (jc4) hh9Var.a;
                    jc4Var.c.setColorFilter(new PorterDuffColorFilter(kc4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    jc4Var.c.setImageDrawable(kc4Var.getContext().getDrawable(((ic4) arrayList.get(i)).b));
                    jc4Var.a.setText(((ic4) arrayList.get(i)).c);
                    jc4Var.b.setText(((ic4) arrayList.get(i)).d);
                    break;
                }
                break;
            case 3:
                ((rl4) hh9Var).v.setData((ql4) ((sl4) obj).g3.get(i));
                break;
            case 4:
                b15 b15Var = (b15) obj;
                HashSet hashSet = b15Var.p1;
                int i2 = hh9Var.f;
                View view = hh9Var.a;
                if (i2 != 2) {
                    if (i != 0) {
                        x05 x05Var = (x05) b15Var.j1.get(i - 1);
                        y05 y05Var = (y05) view;
                        mf0 mf0Var = y05Var.b;
                        TextView textView2 = y05Var.f;
                        TextView textView3 = y05Var.e;
                        t05 t05Var = y05Var.a;
                        b15 b15Var2 = y05Var.h;
                        HashSet hashSet2 = b15Var2.k1;
                        byte b3 = b15Var2.h1;
                        t05Var.setChecked(hashSet2.contains(Long.valueOf(x05Var.a)));
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = x05Var.e;
                        a15 a15Var = y05Var.c;
                        if (stargiftattributebackdrop != null) {
                            a15Var.setVisibility(0);
                            mf0Var.setVisibility(8);
                            a15Var.c = x05Var.e;
                            a15Var.a.setShader(null);
                            a15Var.invalidate();
                            textView = textView3;
                        } else {
                            a15Var.setVisibility(8);
                            mf0Var.setVisibility(0);
                            TLRPC.Document document = x05Var.d;
                            if (document != null) {
                                textView = textView3;
                                mf0Var.k(vt5.b(document), "56_56_firstframe", vt5.c(xf4.x(document.thumbs, bm.M(56.0f), false, null, false), document), "56_56", ls3.f(document, gyb.U6, 0.3f, null), document);
                            } else {
                                textView = textView3;
                                mf0Var.c();
                            }
                        }
                        String str = x05Var.b;
                        if (str == null) {
                            str = "";
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                        if (x05Var.c < 0 || b3 == 0) {
                            b = b3;
                        } else {
                            b = b3;
                            if (b != 2) {
                                spannableStringBuilder.append((CharSequence) " ");
                                int length = spannableStringBuilder.length();
                                spannableStringBuilder.append((CharSequence) Integer.toString(x05Var.c));
                                spannableStringBuilder.setSpan(new hic(bm.o()), length, spannableStringBuilder.length(), 33);
                            }
                        }
                        y05Var.d.setText(spannableStringBuilder);
                        if (b == 0 && x05Var.j) {
                            textView.setVisibility(0);
                            textView.setText(ki6.M0(2131750043, null).toUpperCase());
                            textView.setTypeface(bm.o());
                            textView.setTextColor(gyb.u0(gyb.Bi, b15Var2.H0));
                            textView.setBackground(gyb.Y(bm.M(4.4f), gyb.u0(gyb.xi, b15Var2.H0)));
                            textView.setTranslationY(bm.M(1.0f));
                        } else if (b != 1 || TextUtils.isEmpty(x05Var.f)) {
                            textView.setVisibility(8);
                        } else {
                            textView.setTypeface(null);
                            textView.setTranslationY(0.0f);
                            textView.setVisibility(0);
                            textView.setText(x05Var.f);
                            Integer num = x05Var.g;
                            int intValue = num != null ? num.intValue() : gyb.u0(gyb.C6, b15Var2.H0);
                            textView.setTextColor(intValue);
                            textView.setBackground(gyb.Y(bm.M(7.0f), gyb.p1(x05Var.g != null ? 0.15f : 0.13f, intValue)));
                        }
                        if (b15Var2.B0()) {
                            textView2.setVisibility(0);
                            double d = x05Var.h;
                            if (d >= 0.0d) {
                                if (d >= 100.0d) {
                                    l = ki6.E(Math.round(d), ',');
                                } else {
                                    double round = Math.round(d * 10.0d) / 10.0d;
                                    l = round == Math.floor(round) ? Long.toString((long) round) : Double.toString(round);
                                }
                                textView2.setText(l);
                                textView2.setAlpha(1.0f);
                            } else if (d == -2.0d) {
                                textView2.setText("—");
                                textView2.setAlpha(0.5f);
                            } else {
                                textView2.setText("…");
                                textView2.setAlpha(0.5f);
                            }
                        } else {
                            textView2.setVisibility(8);
                        }
                        if (b15Var.B0() && x05Var.h < 0.0d && b15Var.l1 != null && !hashSet.contains(Long.valueOf(x05Var.a))) {
                            hashSet.add(Long.valueOf(x05Var.a));
                            xp1 xp1Var = b15Var.l1;
                            km9 km9Var = (km9) xp1Var.c;
                            boolean[] zArr = (boolean[]) xp1Var.d;
                            b15 b15Var3 = (b15) xp1Var.e;
                            long j = xp1Var.b;
                            HashMap hashMap = (HashMap) xp1Var.f;
                            km9Var.getClass();
                            if (!zArr[0]) {
                                b15Var3.p1.remove(Long.valueOf(x05Var.a));
                                break;
                            } else {
                                TL_stars.getResaleStarGifts getresalestargifts = new TL_stars.getResaleStarGifts();
                                getresalestargifts.gift_id = j;
                                getresalestargifts.offset = "";
                                getresalestargifts.limit = 1;
                                getresalestargifts.sort_by_price = true;
                                km9Var.d.x(getresalestargifts);
                                getresalestargifts.flags |= 8;
                                TL_stars.starGiftAttributeIdModel stargiftattributeidmodel = new TL_stars.starGiftAttributeIdModel();
                                stargiftattributeidmodel.document_id = x05Var.a;
                                getresalestargifts.attributes.add(stargiftattributeidmodel);
                                km9Var.L.add(Integer.valueOf(km9Var.getConnectionsManager().sendRequest(getresalestargifts, new kw8(hashMap, x05Var, b15Var3, (byte) 7))));
                                break;
                            }
                        }
                    } else {
                        z05 z05Var = (z05) view;
                        t05 t05Var2 = z05Var.a;
                        b15 b15Var4 = z05Var.c;
                        Object obj2 = b15.N1;
                        t05Var2.setChecked(b15Var4.y0());
                        break;
                    }
                } else {
                    view.requestLayout();
                    break;
                }
                break;
            case 5:
                oc7 oc7Var = (oc7) obj;
                ((nc7) hh9Var.a).a((TLObject) oc7Var.c.get(i), ((Integer) oc7Var.b.get(i)).intValue(), false);
                break;
            case 6:
                ky7 ky7Var = (ky7) obj;
                cyb cybVar = ky7Var.f;
                int i3 = hh9Var.f;
                View view2 = hh9Var.a;
                if (i3 == 0) {
                    jy7 jy7Var = (jy7) view2;
                    int i4 = ky7Var.E;
                    if (i >= i4 && i < ky7Var.F) {
                        iy7Var = (iy7) ky7Var.b.get(i - i4);
                    }
                    int i5 = ky7Var.n;
                    if (i >= i5 && i < ky7Var.r) {
                        iy7Var = (iy7) ky7Var.a.get(i - i5);
                    }
                    if (iy7Var != null) {
                        boolean z2 = jy7Var.e == iy7Var;
                        boolean z3 = iy7Var == ky7Var.H;
                        boolean z4 = ky7Var.J.get(iy7Var.c) != null;
                        jy7Var.e = iy7Var;
                        jy7Var.a.setText(iy7Var.f);
                        jy7Var.d = i != ky7Var.F - 1;
                        jy7Var.b.a(z3, z2);
                        jy7Var.c.a(z4, z2);
                        break;
                    }
                } else if (i3 == 1) {
                    yl5 yl5Var = (yl5) view2;
                    if (i != 0) {
                        if (i == ky7Var.y) {
                            yl5Var.setText(ki6.M0(2131743845, null));
                            break;
                        }
                    } else {
                        yl5Var.setText(ki6.M0(2131743767, null));
                        break;
                    }
                } else if (i3 == 2) {
                    y43 y43Var = (y43) view2;
                    Drawable drawable = y43Var.getContext().getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable2 = y43Var.getContext().getResources().getDrawable(R.drawable.poll_add_plus);
                    int i6 = gyb.H6;
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    izb.x(y43Var, drawable, i6, cybVar, mode);
                    izb.x(y43Var, drawable2, gyb.e7, cybVar, mode);
                    lp2 lp2Var = new lp2(drawable, drawable2);
                    y43Var.a.l(ki6.M0(2131743361, null), false);
                    y43Var.b.setImageDrawable(lp2Var);
                    y43Var.c = false;
                    break;
                }
                break;
            case 7:
                View view3 = hh9Var.a;
                hu8 hu8Var = (hu8) obj;
                int i7 = hu8Var.a2;
                if (i >= i7 && i < hu8Var.b2) {
                    ((vt8) view3).a((qu8) hu8Var.O1.get(i - i7), i != hu8Var.b2 - 1);
                    break;
                } else if (i >= hu8Var.Y1 && i < hu8Var.Z1) {
                    hu8Var.W0(view3);
                    break;
                }
                break;
            case 8:
                a5a a5aVar = (a5a) obj;
                rk4 rk4Var = a5aVar.K;
                int i8 = hh9Var.f;
                View view4 = hh9Var.a;
                if (i8 != 0) {
                    db7 E = E(i);
                    if (E != null) {
                        boolean z5 = a5aVar.J.u() && i >= a5aVar.w && i < a5aVar.x;
                        if (i8 != 1) {
                            if (i8 == 2) {
                                hoa hoaVar = (hoa) view4;
                                int f1 = hoaVar.getMessage() == null ? 0 : hoaVar.getMessage().f1();
                                hoaVar.f(E, true);
                                int f12 = hoaVar.getMessage().f1();
                                rk4Var.a = db7.B0(hoaVar.getMessage().k);
                                rk4Var.b = f12;
                                hoaVar.e(a5aVar.J.b(rk4Var), f1 == E.f1());
                                z = f1 == E.f1();
                                if (hoaVar.e0 != z5) {
                                    hoaVar.e0 = z5;
                                    if (!z) {
                                        hoaVar.f0 = z5 ? 1.0f : 0.0f;
                                    }
                                    hoaVar.invalidate();
                                    break;
                                }
                            }
                        } else {
                            x4a x4aVar = (x4a) view4;
                            izb.h(gyb.X5, null, x4aVar);
                            loa loaVar = x4aVar.a;
                            int f13 = loaVar.getMessage() == null ? 0 : loaVar.getMessage().f1();
                            loaVar.c(E, true);
                            int f14 = loaVar.getMessage().f1();
                            rk4Var.a = db7.B0(loaVar.getMessage().k);
                            rk4Var.b = f14;
                            loaVar.b(a5aVar.J.b(rk4Var), f13 == E.f1());
                            z = f13 == E.f1();
                            if (loaVar.P != z5) {
                                loaVar.P = z5;
                                if (!z) {
                                    loaVar.Q = z5 ? 1.0f : 0.0f;
                                }
                                loaVar.invalidate();
                                break;
                            }
                        }
                    }
                } else {
                    yb5 yb5Var = (yb5) view4;
                    if (i != a5aVar.s) {
                        if (i == a5aVar.y) {
                            yb5Var.b(ki6.M0(2131746004, null), ki6.M0(2131745129, null), new su8(this, (byte) 18));
                            break;
                        }
                    } else {
                        String M0 = ki6.M0(2131751303, null);
                        boolean equals = yb5Var.getText().equals(M0);
                        boolean z6 = a5aVar.I;
                        if (!equals) {
                            yb5Var.b(M0, z6 ? ki6.M0(2131747075, null) : ki6.M0(2131745692, null), new z4a(this));
                            break;
                        } else {
                            String M02 = z6 ? ki6.M0(2131747075, null) : ki6.M0(2131745692, null);
                            boolean z7 = a5aVar.I;
                            mj mjVar = yb5Var.b;
                            mjVar.c(M02, true, z7);
                            mjVar.setVisibility(0);
                            break;
                        }
                    }
                }
                break;
            case 9:
                View view5 = hh9Var.a;
                o5a o5aVar = (o5a) obj;
                ArrayList arrayList2 = o5aVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    l5a l5aVar = (l5a) arrayList2.get(i);
                    n5a n5aVar = (n5a) view5;
                    ae9 ae9Var = n5aVar.d;
                    boolean z8 = ae9Var == null || !ae9Var.equals(l5aVar.a);
                    if (z8) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = l5aVar.a.g();
                        tL_reactionCount.count = l5aVar.b;
                        o5a o5aVar2 = n5aVar.s;
                        m5a m5aVar2 = new m5a(n5aVar, o5aVar2.a, n5aVar, tL_reactionCount, o5aVar2.c);
                        n5aVar.a = m5aVar2;
                        m5aVar2.E.d(bm.M(29.0f), bm.M(100.0f));
                        m5aVar = n5aVar.a;
                        m5aVar.p = true;
                        m5aVar.R = true;
                    } else {
                        m5aVar = n5aVar.a;
                        m5aVar.v = l5aVar.b;
                    }
                    n5aVar.d = l5aVar.a;
                    if (!z8) {
                        m5aVar.e = m5aVar.z;
                    }
                    m5aVar.z = bm.M(44.33f);
                    n5aVar.a.t = !TextUtils.isEmpty(l5aVar.c);
                    m5a m5aVar3 = n5aVar.a;
                    boolean z9 = m5aVar3.t;
                    io ioVar = m5aVar3.F;
                    if (z9) {
                        ioVar.t(ry3.m(l5aVar.c, ioVar.a.getFontMetricsInt(), false, null, 0), !z8, true);
                    } else if (ioVar != null) {
                        ioVar.t("", !z8, true);
                    }
                    n5aVar.a.getClass();
                    n5aVar.a.E.c(l5aVar.b, !z8);
                    m5a m5aVar4 = n5aVar.a;
                    if (m5aVar4.E != null && (m5aVar4.v > 0 || m5aVar4.t)) {
                        float f = m5aVar4.z;
                        float M = bm.M(n5aVar.a.t ? 4.0f : 0.0f) + ((int) Math.ceil(r4.l));
                        m5a m5aVar5 = n5aVar.a;
                        m5aVar4.z = (int) (M + m5aVar5.F.d + f);
                        m5aVar4 = m5aVar5;
                    }
                    if (z8) {
                        m5aVar4.e = m5aVar4.z;
                    }
                    m5aVar4.A = bm.M(28.0f);
                    m5a m5aVar6 = n5aVar.a;
                    m5aVar6.o = n5aVar.e;
                    if (n5aVar.r) {
                        m5aVar6.a();
                    }
                    if (!z8) {
                        n5aVar.requestLayout();
                    }
                    ((n5a) view5).a(l5aVar.a.h == o5aVar.h, false);
                    break;
                }
                break;
            case 10:
                int[] iArr = ((v4b) obj).N2;
                int length2 = (iArr.length - 1) - i;
                xy0 xy0Var = (xy0) hh9Var.a;
                int i9 = iArr[length2];
                if (xy0Var.a != i9) {
                    xy0Var.a = i9;
                    xy0Var.requestLayout();
                    break;
                }
                break;
            case 11:
                uac uacVar = (uac) hh9Var.a;
                tac tacVar = (tac) ((wac) obj).U.get(i);
                wac wacVar = uacVar.s;
                mf0 mf0Var2 = uacVar.a;
                tac tacVar2 = uacVar.e;
                z = tacVar2 != null && tacVar2.a == tacVar.a && Objects.equals(tacVar2.b, tacVar.b);
                if (wacVar.a0 >= 1.0f && wacVar.k0 == null) {
                    uacVar.setScaleX(1.0f);
                    uacVar.setScaleY(1.0f);
                    uacVar.setAlpha(1.0f);
                }
                uacVar.e = tacVar;
                if (!z) {
                    mf0Var2.setAnimatedEmojiDrawable(null);
                    uacVar.h = null;
                    uacVar.n = 0;
                    if (tacVar.a != 0) {
                        uacVar.f = null;
                        mf0Var2.setVisibility(0);
                        qm qmVar = new qm(3, wacVar.a, tacVar.a);
                        uacVar.h = qmVar;
                        mf0Var2.setAnimatedEmojiDrawable(qmVar);
                    } else {
                        uacVar.f = ki6.M0(tacVar.b.booleanValue() ? 2131743549 : 2131743548, null);
                        mf0Var2.setVisibility(8);
                    }
                    uacVar.setContentDescription(uacVar.f);
                }
                uacVar.a(z);
                uacVar.requestLayout();
                uacVar.invalidate();
                break;
            default:
                ((c7d) hh9Var.a).a = WallpapersListActivity.j0[i];
                break;
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        View view3;
        View view4;
        FrameLayout frameLayout;
        byte b = this.c;
        byte b2 = 5;
        final byte b3 = 1;
        final byte b4 = 0;
        Object obj = this.d;
        switch (b) {
            case 0:
                return new qf9(((yy0) obj).O1);
            case 1:
                yh3 yh3Var = (yh3) obj;
                if (i == 0) {
                    view = yh3Var.U1;
                } else if (i == 2) {
                    View view5 = yh3Var.V1;
                    tg9 tg9Var = new tg9(-1, -2);
                    int i2 = yh3Var.s0;
                    ((ViewGroup.MarginLayoutParams) tg9Var).leftMargin = i2;
                    ((ViewGroup.MarginLayoutParams) tg9Var).rightMargin = i2;
                    view5.setLayoutParams(tg9Var);
                    view = view5;
                } else {
                    qvb qvbVar = new qvb(viewGroup.getContext());
                    qvbVar.setFixedSize(12);
                    int i3 = gyb.U6;
                    ColorDrawable colorDrawable = new ColorDrawable(gyb.v0(null, i3, false));
                    izb.x(qvbVar, colorDrawable, i3, null, PorterDuff.Mode.SRC_IN);
                    lp2 lp2Var = new lp2(colorDrawable, gyb.W0(viewGroup.getContext(), R.drawable.greydivider_bottom, gyb.V6));
                    lp2Var.x = true;
                    qvbVar.setBackgroundDrawable(lp2Var);
                    view = qvbVar;
                }
                return new qf9(view);
            case 2:
                kc4 kc4Var = (kc4) obj;
                cyb cybVar = kc4Var.a;
                if (i == 0) {
                    view2 = new hc4(kc4Var, kc4Var.getContext());
                } else if (i == 2) {
                    view2 = new yn4(kc4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = kc4Var.getContext();
                    jc4 jc4Var = new jc4(context);
                    ImageView imageView = new ImageView(context);
                    jc4Var.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    jc4Var.addView(imageView, l3f.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    jc4Var.a = textView;
                    textView.setTypeface(bm.o());
                    izb.X(textView, gyb.A6, cybVar);
                    textView.setTextSize(1, 14.0f);
                    jc4Var.addView(textView, l3f.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    jc4Var.b = textView2;
                    izb.X(textView2, gyb.s6, cybVar);
                    textView2.setTextSize(1, 14.0f);
                    jc4Var.addView(textView2, l3f.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view2 = jc4Var;
                }
                return g37.h(view2, view2, -1, -2);
            case 3:
                pl4 pl4Var = new pl4(viewGroup.getContext(), ((sl4) obj).o2);
                rl4 rl4Var = new rl4(pl4Var);
                rl4Var.v = pl4Var;
                pl4Var.setLayoutParams(new tg9(-2, bm.M(30.0f)));
                return rl4Var;
            case 4:
                b15 b15Var = (b15) obj;
                if (i == 2) {
                    w05 w05Var = new w05(b15Var, viewGroup.getContext());
                    w05Var.setLayoutParams(new tg9(-1, -2));
                    return new qf9(w05Var);
                }
                View z05Var = i == 0 ? new z05(b15Var, viewGroup.getContext()) : new y05(b15Var, viewGroup.getContext());
                z05Var.setLayoutParams(new tg9(-1, bm.M(44.0f)));
                return new qf9(z05Var);
            case 5:
                nc7 nc7Var = new nc7(viewGroup.getContext());
                nc7Var.setLayoutParams(new tg9(-1, bm.M(50.0f)));
                return new qf9(nc7Var);
            case 6:
                cyb cybVar2 = ((ky7) obj).f;
                Context context2 = viewGroup.getContext();
                if (i == 0) {
                    jy7 jy7Var = new jy7(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    jy7Var.b = radioButton;
                    radioButton.setSize(bm.M(20.0f));
                    izb.O(radioButton, gyb.a7, gyb.b7, cybVar2);
                    boolean z = ki6.a0;
                    jy7Var.addView(radioButton, l3f.d(22, 22.0f, (z ? 5 : 3) | 16, z ? 0 : 20, 0.0f, z ? (byte) 20 : (byte) 0, 0.0f));
                    yi2 yi2Var = new yi2(24, cybVar2, context2);
                    jy7Var.c = yi2Var;
                    int i4 = gyb.X5;
                    yi2Var.b(-1, i4, gyb.e7);
                    yi2Var.setDrawUnchecked(false);
                    yi2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = ki6.a0;
                    jy7Var.addView(yi2Var, l3f.d(26, 26.0f, (z2 ? 5 : 3) | 16, z2 ? 0 : 18, 0.0f, z2 ? 18 : 0, 0.0f));
                    yi2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    jy7Var.a = textView3;
                    izb.X(textView3, gyb.A6, cybVar2);
                    ft8.x(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity((ki6.a0 ? 5 : 3) | 16);
                    boolean z3 = ki6.a0;
                    jy7Var.addView(textView3, l3f.d(-2, -2.0f, (z3 ? (byte) 5 : (byte) 3) | 16, z3 ? 23 : 61, 0.0f, z3 ? 61 : 23, 0.0f));
                    izb.h(i4, cybVar2, jy7Var);
                    view3 = jy7Var;
                } else if (i == 2) {
                    y43 y43Var = new y43(70, cybVar2, context2);
                    y43Var.d = (byte) 61;
                    izb.h(gyb.X5, cybVar2, y43Var);
                    view3 = y43Var;
                } else if (i != 3) {
                    yl5 yl5Var = new yl5(context2, cybVar2);
                    izb.h(gyb.X5, cybVar2, yl5Var);
                    view3 = yl5Var;
                } else {
                    view3 = new cma(context2, (ss9) null);
                }
                return g37.h(view3, view3, -1, -2);
            case 7:
                Context context3 = viewGroup.getContext();
                hu8 hu8Var = (hu8) obj;
                View X0 = hu8Var.X0(context3, i);
                if (X0 != null) {
                    return g37.h(X0, X0, -1, -2);
                }
                if (i == 0) {
                    uyb uybVar = new uyb((byte) 9, context3, this);
                    hu8Var.j2 = uybVar;
                    uybVar.setOrientation(1);
                    View view6 = hu8Var.s2;
                    if (view6 == null) {
                        hu8Var.i2 = new gc4(context3, b3, b4, r8);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i5 = gyb.vk;
                        canvas.drawColor(hp2.f(0.5f, gyb.u0(i5, hu8Var.H0), gyb.u0(gyb.b5, hu8Var.H0)));
                        hu8Var.i2.setBackgroundBitmap(createBitmap);
                        zw4 zw4Var = hu8Var.i2.b;
                        zw4Var.z = i5;
                        zw4Var.A = gyb.uk;
                        zw4Var.b();
                        uybVar.addView(hu8Var.i2, l3f.r(uv7.p2, uv7.p2, 1));
                    } else {
                        if (view6.getParent() != null) {
                            ((ViewGroup) hu8Var.s2.getParent()).removeView(hu8Var.s2);
                        }
                        hu8Var.U0(uybVar);
                    }
                    if (hu8Var.E2 == null) {
                        FrameLayout frameLayout2 = new FrameLayout(context3);
                        hu8Var.E2 = frameLayout2;
                        frameLayout2.setClipChildren(false);
                        Integer num = hu8Var.l2;
                        new PorterDuffColorFilter(num == null ? gyb.u0(gyb.p6, hu8Var.H0) : num.intValue(), PorterDuff.Mode.SRC_IN);
                        hu8Var.F2 = new id6[2];
                        int i6 = 0;
                        while (i6 < 2) {
                            hu8Var.F2[i6] = new k31(context3, hu8Var.H0, (byte) 5);
                            hu8Var.F2[i6].setVisibility(i6 == 0 ? 0 : 8);
                            hu8Var.F2[i6].setTextSize(1, 16.0f);
                            hu8Var.F2[i6].setTypeface(bm.o());
                            hu8Var.F2[i6].setGravity(1);
                            izb.X(hu8Var.F2[i6], gyb.A6, hu8Var.H0);
                            izb.G(hu8Var.F2[i6], gyb.D6, hu8Var.H0);
                            hu8Var.E2.addView(hu8Var.F2[i6], l3f.c(-2.0f, -1));
                            i6++;
                        }
                    }
                    if (hu8Var.E2.getParent() != null) {
                        ((ViewGroup) hu8Var.E2.getParent()).removeView(hu8Var.E2);
                    }
                    uybVar.addView(hu8Var.E2, l3f.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (hu8Var.G2 == null) {
                        id6 id6Var = new id6(hu8Var.getContext(), hu8Var.H0);
                        hu8Var.G2 = id6Var;
                        id6Var.setTextSize(1, 14.0f);
                        hu8Var.G2.setGravity(1);
                        izb.X(hu8Var.G2, gyb.A6, hu8Var.H0);
                        izb.G(hu8Var.G2, gyb.D6, hu8Var.H0);
                    }
                    if (hu8Var.G2.getParent() != null) {
                        ((ViewGroup) hu8Var.G2.getParent()).removeView(hu8Var.G2);
                    }
                    uybVar.addView(hu8Var.G2, l3f.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    hu8Var.Z0(false);
                    hu8Var.h2 = new yb(context3, b2);
                    v86 v86Var = new v86((byte) 14, context3, this);
                    v86Var.setClipChildren(false);
                    v86Var.addView(hu8Var.h2);
                    v86Var.addView(uybVar);
                    gc4 gc4Var = hu8Var.i2;
                    view4 = v86Var;
                    if (gc4Var != null) {
                        gc4Var.setStarParticlesView(hu8Var.h2);
                        view4 = v86Var;
                    }
                } else if (i == 2) {
                    int i7 = gyb.U6;
                    cma cmaVar = new cma(context3, gyb.u0(i7, hu8Var.H0), 0);
                    izb.h(i7, hu8Var.H0, cmaVar);
                    view4 = cmaVar;
                } else if (i == 3) {
                    view4 = new n82(context3, r6);
                } else if (i == 4) {
                    view4 = new u1(context3, (byte) 0);
                } else if (i != 5) {
                    view4 = new gu8(this, context3, hu8Var.H0);
                } else {
                    pvb pvbVar = new pvb(context3, hu8Var.H0);
                    pvbVar.setBackground(true);
                    String M0 = ki6.M0(2131749418, "GiftPremiumPrivacyPolicyAndTerms");
                    int i8 = gyb.Rc;
                    pvbVar.setText(bm.J2(bm.Q2(M0, i8, 0, new Runnable(this) { // from class: fu8
                        public final /* synthetic */ wy0 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b4;
                            wy0 wy0Var = this.b;
                            switch (b5) {
                                case 0:
                                    v11.u(((hu8) wy0Var.d).k2.getParentActivity(), ki6.M0(2131743752, null));
                                    break;
                                default:
                                    v11.u(((hu8) wy0Var.d).k2.getParentActivity(), ki6.M0(2131746425, null));
                                    break;
                            }
                        }
                    }, null), bm.Q2(ki6.M0(2131749419, "GiftPremiumPrivacyPolicy"), i8, 0, new Runnable(this) { // from class: fu8
                        public final /* synthetic */ wy0 b;

                        {
                            this.b = this;
                        }

                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b5 = b3;
                            wy0 wy0Var = this.b;
                            switch (b5) {
                                case 0:
                                    v11.u(((hu8) wy0Var.d).k2.getParentActivity(), ki6.M0(2131743752, null));
                                    break;
                                default:
                                    v11.u(((hu8) wy0Var.d).k2.getParentActivity(), ki6.M0(2131746425, null));
                                    break;
                            }
                        }
                    }, null), "%1$s"));
                    view4 = pvbVar;
                }
                view4.setLayoutParams(new tg9(-1, -2));
                hu8Var.T0(i, view4);
                return new qf9(view4);
            case 8:
                if (i == 0) {
                    frameLayout = new yb5(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context4 = viewGroup.getContext();
                    x4a x4aVar = new x4a(context4);
                    loa loaVar = new loa(2, null, context4);
                    x4aVar.a = loaVar;
                    loaVar.r.setVisibility(8);
                    x4aVar.addView(loaVar);
                    frameLayout = x4aVar;
                } else {
                    frameLayout = new y4a(0, null, viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new tg9(-1, -2));
                return new qf9(frameLayout);
            case 9:
                o5a o5aVar = (o5a) obj;
                return new qf9(new n5a(o5aVar, o5aVar.getContext()));
            case 10:
                xy0 xy0Var = new xy0(((v4b) obj).getContext());
                xy0Var.a = 0;
                return new qf9(xy0Var);
            case 11:
                uac uacVar = new uac((wac) obj, viewGroup.getContext());
                uacVar.setLayoutParams(new tg9(-2, -1));
                return new qf9(uacVar);
            default:
                g7d g7dVar = (g7d) obj;
                return new qf9(new c7d(g7dVar.F, g7dVar.c));
        }
    }

    @Override // lg9
    public final void y(hh9 hh9Var) {
        switch (this.c) {
            case 9:
                o5a o5aVar = (o5a) this.d;
                ArrayList arrayList = o5aVar.r;
                int b = hh9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    ((n5a) hh9Var.a).a(((l5a) arrayList.get(b)).a.h == o5aVar.h, false);
                    break;
                }
                break;
        }
    }

    private final void F(hh9 hh9Var, int i) {
    }

    private final void G(hh9 hh9Var, int i) {
    }
}
