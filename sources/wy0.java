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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wy0 extends xe9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wy0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // xe9
    public final boolean D(zf9 zf9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
                return true;
            case 4:
                int i = zf9Var.f;
                return i == 1 || (i == 0 && ((g05) this.d).n1 == Integer.MAX_VALUE);
            case 5:
                return true;
            case 6:
                int i2 = zf9Var.f;
                return i2 == 0 || i2 == 2;
            case 7:
                return zf9Var.f == 1;
            case 8:
                int i3 = zf9Var.f;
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

    public final ca7 E(int i) {
        p3a p3aVar = (p3a) this.d;
        int i2 = p3aVar.w;
        if (i >= i2 && i < p3aVar.x) {
            return (ca7) p3aVar.e.get(i - i2);
        }
        int i3 = p3aVar.E;
        if (i < i3 || i >= p3aVar.F) {
            return null;
        }
        return (ca7) p3aVar.f.get(i - i3);
    }

    public final void H(int i, int i2) {
        int[] iArr = ((d3b) this.d).N2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    @Override // df9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return 1;
            case 1:
                return !((mh3) obj).X1.h() ? 3 : 1;
            case 2:
                return ((tb4) obj).d.size();
            case 3:
                return ((dl4) obj).g3.size();
            case 4:
                ArrayList arrayList = ((g05) obj).j1;
                return (arrayList.isEmpty() ? 0 : arrayList.size() + 1) + 1;
            case 5:
                return ((nb7) obj).c.size();
            case 6:
                return ((hx7) obj).h;
            case 7:
                return ((bt8) obj).W1;
            case 8:
                return ((p3a) obj).r;
            case 9:
                return ((d4a) obj).r.size();
            case 10:
                return ((d3b) obj).N2.length;
            case 11:
                return ((s8c) obj).U.size();
            default:
                return 12;
        }
    }

    @Override // df9
    public final long c(int i) {
        fx7 fx7Var;
        switch (this.c) {
            case 6:
                hx7 hx7Var = (hx7) this.d;
                int i2 = hx7Var.E;
                if (i < i2 || i >= hx7Var.F) {
                    int i3 = hx7Var.n;
                    fx7Var = (i < i3 || i >= hx7Var.r) ? null : (fx7) hx7Var.a.get(i - i3);
                } else {
                    fx7Var = (fx7) hx7Var.b.get(i - i2);
                }
                if (fx7Var != null) {
                    return fx7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == hx7Var.y) {
                    return 2L;
                }
                if (i == hx7Var.s) {
                    return 3L;
                }
                if (i == hx7Var.w) {
                    return 4L;
                }
                if (i == hx7Var.x) {
                    return 5L;
                }
                throw new RuntimeException();
            default:
                return super.c(i);
        }
    }

    @Override // df9
    public final int d(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
            case 1:
                return i;
            case 2:
                return ((rb4) ((tb4) obj).d.get(i)).a;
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
                hx7 hx7Var = (hx7) obj;
                if (i < hx7Var.E || i >= hx7Var.F) {
                    if (i == 0 || i == hx7Var.y) {
                        return 1;
                    }
                    if (i == hx7Var.s) {
                        return 2;
                    }
                    if (i == hx7Var.w || i == hx7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 7:
                bt8 bt8Var = (bt8) obj;
                if (i != bt8Var.X1) {
                    if (i >= bt8Var.Y1 && i < bt8Var.Z1) {
                        return bt8Var.V0();
                    }
                    if (i >= bt8Var.a2 && i < bt8Var.b2) {
                        return 1;
                    }
                    if (i == bt8Var.c2) {
                        return 2;
                    }
                    if (i == bt8Var.d2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == bt8Var.e2) {
                        return 5;
                    }
                }
                return 0;
            case 8:
                p3a p3aVar = (p3a) obj;
                if (i == p3aVar.s || i == p3aVar.y) {
                    return 0;
                }
                ca7 E = E(i);
                return (E == null || !E.J3()) ? 1 : 2;
        }
    }

    @Override // df9
    public final void t(zf9 zf9Var, int i) {
        TextView textView;
        byte b;
        String l;
        boolean z;
        b4a b4aVar;
        byte b2 = this.c;
        fx7 fx7Var = null;
        Object obj = this.d;
        switch (b2) {
            case 0:
            case 1:
                break;
            case 2:
                tb4 tb4Var = (tb4) obj;
                ArrayList arrayList = tb4Var.d;
                if (((rb4) arrayList.get(i)).a == 1) {
                    sb4 sb4Var = (sb4) zf9Var.a;
                    sb4Var.c.setColorFilter(new PorterDuffColorFilter(tb4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    sb4Var.c.setImageDrawable(tb4Var.getContext().getDrawable(((rb4) arrayList.get(i)).b));
                    sb4Var.a.setText(((rb4) arrayList.get(i)).c);
                    sb4Var.b.setText(((rb4) arrayList.get(i)).d);
                    break;
                }
                break;
            case 3:
                ((cl4) zf9Var).v.setData((bl4) ((dl4) obj).g3.get(i));
                break;
            case 4:
                g05 g05Var = (g05) obj;
                HashSet hashSet = g05Var.p1;
                int i2 = zf9Var.f;
                View view = zf9Var.a;
                if (i2 != 2) {
                    if (i != 0) {
                        c05 c05Var = (c05) g05Var.j1.get(i - 1);
                        d05 d05Var = (d05) view;
                        lf0 lf0Var = d05Var.b;
                        TextView textView2 = d05Var.f;
                        TextView textView3 = d05Var.e;
                        yz4 yz4Var = d05Var.a;
                        g05 g05Var2 = d05Var.h;
                        HashSet hashSet2 = g05Var2.k1;
                        byte b3 = g05Var2.h1;
                        yz4Var.setChecked(hashSet2.contains(Long.valueOf(c05Var.a)));
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = c05Var.e;
                        f05 f05Var = d05Var.c;
                        if (stargiftattributebackdrop != null) {
                            f05Var.setVisibility(0);
                            lf0Var.setVisibility(8);
                            f05Var.c = c05Var.e;
                            f05Var.a.setShader(null);
                            f05Var.invalidate();
                            textView = textView3;
                        } else {
                            f05Var.setVisibility(8);
                            lf0Var.setVisibility(0);
                            TLRPC.Document document = c05Var.d;
                            if (document != null) {
                                textView = textView3;
                                lf0Var.k(vs5.b(document), "56_56_firstframe", vs5.c(gf4.x(document.thumbs, am.M(56.0f), false, null, false), document), "56_56", ur3.f(document, jwb.a7, 0.3f, null), document);
                            } else {
                                textView = textView3;
                                lf0Var.c();
                            }
                        }
                        String str = c05Var.b;
                        if (str == null) {
                            str = "";
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                        if (c05Var.c < 0 || b3 == 0) {
                            b = b3;
                        } else {
                            b = b3;
                            if (b != 2) {
                                spannableStringBuilder.append((CharSequence) " ");
                                int length = spannableStringBuilder.length();
                                spannableStringBuilder.append((CharSequence) Integer.toString(c05Var.c));
                                spannableStringBuilder.setSpan(new dgc(am.o()), length, spannableStringBuilder.length(), 33);
                            }
                        }
                        d05Var.d.setText(spannableStringBuilder);
                        if (b == 0 && c05Var.j) {
                            textView.setVisibility(0);
                            textView.setText(jh6.M0(2131750047, null).toUpperCase());
                            textView.setTypeface(am.o());
                            textView.setTextColor(jwb.w0(jwb.Hi, g05Var2.H0));
                            textView.setBackground(jwb.b0(am.M(4.4f), jwb.w0(jwb.Di, g05Var2.H0)));
                            textView.setTranslationY(am.M(1.0f));
                        } else if (b != 1 || TextUtils.isEmpty(c05Var.f)) {
                            textView.setVisibility(8);
                        } else {
                            textView.setTypeface(null);
                            textView.setTranslationY(0.0f);
                            textView.setVisibility(0);
                            textView.setText(c05Var.f);
                            Integer num = c05Var.g;
                            int intValue = num != null ? num.intValue() : jwb.w0(jwb.I6, g05Var2.H0);
                            textView.setTextColor(intValue);
                            textView.setBackground(jwb.b0(am.M(7.0f), jwb.r1(c05Var.g != null ? 0.15f : 0.13f, intValue)));
                        }
                        if (g05Var2.B0()) {
                            textView2.setVisibility(0);
                            double d = c05Var.h;
                            if (d >= 0.0d) {
                                if (d >= 100.0d) {
                                    l = jh6.E(Math.round(d), ',');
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
                        if (g05Var.B0() && c05Var.h < 0.0d && g05Var.l1 != null && !hashSet.contains(Long.valueOf(c05Var.a))) {
                            hashSet.add(Long.valueOf(c05Var.a));
                            yp1 yp1Var = g05Var.l1;
                            bl9 bl9Var = (bl9) yp1Var.c;
                            boolean[] zArr = (boolean[]) yp1Var.d;
                            g05 g05Var3 = (g05) yp1Var.e;
                            long j = yp1Var.b;
                            HashMap hashMap = (HashMap) yp1Var.f;
                            bl9Var.getClass();
                            if (!zArr[0]) {
                                g05Var3.p1.remove(Long.valueOf(c05Var.a));
                                break;
                            } else {
                                TL_stars.getResaleStarGifts getresalestargifts = new TL_stars.getResaleStarGifts();
                                getresalestargifts.gift_id = j;
                                getresalestargifts.offset = "";
                                getresalestargifts.limit = 1;
                                getresalestargifts.sort_by_price = true;
                                bl9Var.d.w(getresalestargifts);
                                getresalestargifts.flags |= 8;
                                TL_stars.starGiftAttributeIdModel stargiftattributeidmodel = new TL_stars.starGiftAttributeIdModel();
                                stargiftattributeidmodel.document_id = c05Var.a;
                                getresalestargifts.attributes.add(stargiftattributeidmodel);
                                bl9Var.J.add(Integer.valueOf(bl9Var.getConnectionsManager().sendRequest(getresalestargifts, new fv8(hashMap, c05Var, g05Var3, (byte) 7))));
                                break;
                            }
                        }
                    } else {
                        e05 e05Var = (e05) view;
                        yz4 yz4Var2 = e05Var.a;
                        g05 g05Var4 = e05Var.c;
                        Object obj2 = g05.N1;
                        yz4Var2.setChecked(g05Var4.y0());
                        break;
                    }
                } else {
                    view.requestLayout();
                    break;
                }
                break;
            case 5:
                nb7 nb7Var = (nb7) obj;
                ((mb7) zf9Var.a).a((TLObject) nb7Var.c.get(i), ((Integer) nb7Var.b.get(i)).intValue(), false);
                break;
            case 6:
                hx7 hx7Var = (hx7) obj;
                ewb ewbVar = hx7Var.f;
                int i3 = zf9Var.f;
                View view2 = zf9Var.a;
                if (i3 == 0) {
                    gx7 gx7Var = (gx7) view2;
                    int i4 = hx7Var.E;
                    if (i >= i4 && i < hx7Var.F) {
                        fx7Var = (fx7) hx7Var.b.get(i - i4);
                    }
                    int i5 = hx7Var.n;
                    if (i >= i5 && i < hx7Var.r) {
                        fx7Var = (fx7) hx7Var.a.get(i - i5);
                    }
                    if (fx7Var != null) {
                        boolean z2 = gx7Var.e == fx7Var;
                        boolean z3 = fx7Var == hx7Var.H;
                        boolean z4 = hx7Var.J.get(fx7Var.c) != null;
                        gx7Var.e = fx7Var;
                        gx7Var.a.setText(fx7Var.f);
                        gx7Var.d = i != hx7Var.F - 1;
                        gx7Var.b.a(z3, z2);
                        gx7Var.c.a(z4, z2);
                        break;
                    }
                } else if (i3 == 1) {
                    yk5 yk5Var = (yk5) view2;
                    if (i != 0) {
                        if (i == hx7Var.y) {
                            yk5Var.setText(jh6.M0(2131743861, null));
                            break;
                        }
                    } else {
                        yk5Var.setText(jh6.M0(2131743783, null));
                        break;
                    }
                } else if (i3 == 2) {
                    l43 l43Var = (l43) view2;
                    Drawable drawable = l43Var.getContext().getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable2 = l43Var.getContext().getResources().getDrawable(R.drawable.poll_add_plus);
                    int i6 = jwb.N6;
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    hxb.x(l43Var, drawable, i6, ewbVar, mode);
                    hxb.x(l43Var, drawable2, jwb.k7, ewbVar, mode);
                    zo2 zo2Var = new zo2(drawable, drawable2);
                    l43Var.a.l(jh6.M0(2131743377, null), false);
                    l43Var.b.setImageDrawable(zo2Var);
                    l43Var.c = false;
                    break;
                }
                break;
            case 7:
                View view3 = zf9Var.a;
                bt8 bt8Var = (bt8) obj;
                int i7 = bt8Var.a2;
                if (i >= i7 && i < bt8Var.b2) {
                    ((ps8) view3).a((kt8) bt8Var.O1.get(i - i7), i != bt8Var.b2 - 1);
                    break;
                } else if (i >= bt8Var.Y1 && i < bt8Var.Z1) {
                    bt8Var.W0(view3);
                    break;
                }
                break;
            case 8:
                p3a p3aVar = (p3a) obj;
                ck4 ck4Var = p3aVar.K;
                int i8 = zf9Var.f;
                View view4 = zf9Var.a;
                if (i8 != 0) {
                    ca7 E = E(i);
                    if (E != null) {
                        boolean z5 = p3aVar.J.U() && i >= p3aVar.w && i < p3aVar.x;
                        if (i8 != 1) {
                            if (i8 == 2) {
                                rma rmaVar = (rma) view4;
                                int f1 = rmaVar.getMessage() == null ? 0 : rmaVar.getMessage().f1();
                                rmaVar.f(E, true);
                                int f12 = rmaVar.getMessage().f1();
                                ck4Var.a = ca7.B0(rmaVar.getMessage().k);
                                ck4Var.b = f12;
                                rmaVar.e(p3aVar.J.e(ck4Var), f1 == E.f1());
                                z = f1 == E.f1();
                                if (rmaVar.e0 != z5) {
                                    rmaVar.e0 = z5;
                                    if (!z) {
                                        rmaVar.f0 = z5 ? 1.0f : 0.0f;
                                    }
                                    rmaVar.invalidate();
                                    break;
                                }
                            }
                        } else {
                            m3a m3aVar = (m3a) view4;
                            hxb.h(jwb.d6, null, m3aVar);
                            wma wmaVar = m3aVar.a;
                            int f13 = wmaVar.getMessage() == null ? 0 : wmaVar.getMessage().f1();
                            wmaVar.c(E, true);
                            int f14 = wmaVar.getMessage().f1();
                            ck4Var.a = ca7.B0(wmaVar.getMessage().k);
                            ck4Var.b = f14;
                            wmaVar.b(p3aVar.J.e(ck4Var), f13 == E.f1());
                            z = f13 == E.f1();
                            if (wmaVar.P != z5) {
                                wmaVar.P = z5;
                                if (!z) {
                                    wmaVar.Q = z5 ? 1.0f : 0.0f;
                                }
                                wmaVar.invalidate();
                                break;
                            }
                        }
                    }
                } else {
                    ab5 ab5Var = (ab5) view4;
                    if (i != p3aVar.s) {
                        if (i == p3aVar.y) {
                            ab5Var.b(jh6.M0(2131746020, null), jh6.M0(2131745145, null), new mt8(this, (byte) 19));
                            break;
                        }
                    } else {
                        String M0 = jh6.M0(2131751303, null);
                        boolean equals = ab5Var.getText().equals(M0);
                        boolean z6 = p3aVar.I;
                        if (!equals) {
                            ab5Var.b(M0, z6 ? jh6.M0(2131747091, null) : jh6.M0(2131745708, null), new o3a(this));
                            break;
                        } else {
                            String M02 = z6 ? jh6.M0(2131747091, null) : jh6.M0(2131745708, null);
                            boolean z7 = p3aVar.I;
                            lj ljVar = ab5Var.b;
                            ljVar.c(M02, true, z7);
                            ljVar.setVisibility(0);
                            break;
                        }
                    }
                }
                break;
            case 9:
                View view5 = zf9Var.a;
                d4a d4aVar = (d4a) obj;
                ArrayList arrayList2 = d4aVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    a4a a4aVar = (a4a) arrayList2.get(i);
                    c4a c4aVar = (c4a) view5;
                    sc9 sc9Var = c4aVar.d;
                    boolean z8 = sc9Var == null || !sc9Var.equals(a4aVar.a);
                    if (z8) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = a4aVar.a.g();
                        tL_reactionCount.count = a4aVar.b;
                        d4a d4aVar2 = c4aVar.s;
                        b4a b4aVar2 = new b4a(c4aVar, d4aVar2.a, c4aVar, tL_reactionCount, d4aVar2.c);
                        c4aVar.a = b4aVar2;
                        b4aVar2.E.d(am.M(29.0f), am.M(100.0f));
                        b4aVar = c4aVar.a;
                        b4aVar.p = true;
                        b4aVar.R = true;
                    } else {
                        b4aVar = c4aVar.a;
                        b4aVar.v = a4aVar.b;
                    }
                    c4aVar.d = a4aVar.a;
                    if (!z8) {
                        b4aVar.e = b4aVar.z;
                    }
                    b4aVar.z = am.M(44.33f);
                    c4aVar.a.t = !TextUtils.isEmpty(a4aVar.c);
                    b4a b4aVar3 = c4aVar.a;
                    boolean z9 = b4aVar3.t;
                    ho hoVar = b4aVar3.F;
                    if (z9) {
                        hoVar.t(ay3.m(a4aVar.c, hoVar.a.getFontMetricsInt(), false, null, 0), !z8, true);
                    } else if (hoVar != null) {
                        hoVar.t("", !z8, true);
                    }
                    c4aVar.a.getClass();
                    c4aVar.a.E.c(a4aVar.b, !z8);
                    b4a b4aVar4 = c4aVar.a;
                    if (b4aVar4.E != null && (b4aVar4.v > 0 || b4aVar4.t)) {
                        float f = b4aVar4.z;
                        float M = am.M(c4aVar.a.t ? 4.0f : 0.0f) + ((int) Math.ceil(r4.m));
                        b4a b4aVar5 = c4aVar.a;
                        b4aVar4.z = (int) (M + b4aVar5.F.d + f);
                        b4aVar4 = b4aVar5;
                    }
                    if (z8) {
                        b4aVar4.e = b4aVar4.z;
                    }
                    b4aVar4.A = am.M(28.0f);
                    b4a b4aVar6 = c4aVar.a;
                    b4aVar6.o = c4aVar.e;
                    if (c4aVar.r) {
                        b4aVar6.a();
                    }
                    if (!z8) {
                        c4aVar.requestLayout();
                    }
                    ((c4a) view5).a(a4aVar.a.h == d4aVar.h, false);
                    break;
                }
                break;
            case 10:
                int[] iArr = ((d3b) obj).N2;
                int length2 = (iArr.length - 1) - i;
                xy0 xy0Var = (xy0) zf9Var.a;
                int i9 = iArr[length2];
                if (xy0Var.a != i9) {
                    xy0Var.a = i9;
                    xy0Var.requestLayout();
                    break;
                }
                break;
            case 11:
                q8c q8cVar = (q8c) zf9Var.a;
                p8c p8cVar = (p8c) ((s8c) obj).U.get(i);
                s8c s8cVar = q8cVar.s;
                lf0 lf0Var2 = q8cVar.a;
                p8c p8cVar2 = q8cVar.e;
                z = p8cVar2 != null && p8cVar2.a == p8cVar.a && Objects.equals(p8cVar2.b, p8cVar.b);
                if (s8cVar.a0 >= 1.0f && s8cVar.k0 == null) {
                    q8cVar.setScaleX(1.0f);
                    q8cVar.setScaleY(1.0f);
                    q8cVar.setAlpha(1.0f);
                }
                q8cVar.e = p8cVar;
                if (!z) {
                    lf0Var2.setAnimatedEmojiDrawable(null);
                    q8cVar.h = null;
                    q8cVar.n = 0;
                    if (p8cVar.a != 0) {
                        q8cVar.f = null;
                        lf0Var2.setVisibility(0);
                        pm pmVar = new pm(3, s8cVar.a, p8cVar.a);
                        q8cVar.h = pmVar;
                        lf0Var2.setAnimatedEmojiDrawable(pmVar);
                    } else {
                        q8cVar.f = jh6.M0(p8cVar.b.booleanValue() ? 2131743565 : 2131743564, null);
                        lf0Var2.setVisibility(8);
                    }
                    q8cVar.setContentDescription(q8cVar.f);
                }
                q8cVar.a(z);
                q8cVar.requestLayout();
                q8cVar.invalidate();
                break;
            default:
                ((v4d) zf9Var.a).a = WallpapersListActivity.j0[i];
                break;
        }
    }

    @Override // df9
    public final zf9 x(ViewGroup viewGroup, int i) {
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
                return new ie9(((yy0) obj).O1);
            case 1:
                mh3 mh3Var = (mh3) obj;
                if (i == 0) {
                    view = mh3Var.U1;
                } else if (i == 2) {
                    View view5 = mh3Var.V1;
                    lf9 lf9Var = new lf9(-1, -2);
                    int i2 = mh3Var.s0;
                    ((ViewGroup.MarginLayoutParams) lf9Var).leftMargin = i2;
                    ((ViewGroup.MarginLayoutParams) lf9Var).rightMargin = i2;
                    view5.setLayoutParams(lf9Var);
                    view = view5;
                } else {
                    rtb rtbVar = new rtb(viewGroup.getContext());
                    rtbVar.setFixedSize(12);
                    int i3 = jwb.a7;
                    ColorDrawable colorDrawable = new ColorDrawable(jwb.x0(null, i3, false));
                    hxb.x(rtbVar, colorDrawable, i3, null, PorterDuff.Mode.SRC_IN);
                    zo2 zo2Var = new zo2(colorDrawable, jwb.X0(viewGroup.getContext(), R.drawable.greydivider_bottom, jwb.b7));
                    zo2Var.x = true;
                    rtbVar.setBackgroundDrawable(zo2Var);
                    view = rtbVar;
                }
                return new ie9(view);
            case 2:
                tb4 tb4Var = (tb4) obj;
                ewb ewbVar = tb4Var.a;
                if (i == 0) {
                    view2 = new qb4(tb4Var, tb4Var.getContext());
                } else if (i == 2) {
                    view2 = new hn4(tb4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = tb4Var.getContext();
                    sb4 sb4Var = new sb4(context);
                    ImageView imageView = new ImageView(context);
                    sb4Var.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    sb4Var.addView(imageView, b1f.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    sb4Var.a = textView;
                    textView.setTypeface(am.o());
                    hxb.X(textView, jwb.G6, ewbVar);
                    textView.setTextSize(1, 14.0f);
                    sb4Var.addView(textView, b1f.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    sb4Var.b = textView2;
                    hxb.X(textView2, jwb.y6, ewbVar);
                    textView2.setTextSize(1, 14.0f);
                    sb4Var.addView(textView2, b1f.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view2 = sb4Var;
                }
                return xz6.h(view2, view2, -1, -2);
            case 3:
                al4 al4Var = new al4(viewGroup.getContext(), ((dl4) obj).o2);
                cl4 cl4Var = new cl4(al4Var);
                cl4Var.v = al4Var;
                al4Var.setLayoutParams(new lf9(-2, am.M(30.0f)));
                return cl4Var;
            case 4:
                g05 g05Var = (g05) obj;
                if (i == 2) {
                    b05 b05Var = new b05(g05Var, viewGroup.getContext());
                    b05Var.setLayoutParams(new lf9(-1, -2));
                    return new ie9(b05Var);
                }
                View e05Var = i == 0 ? new e05(g05Var, viewGroup.getContext()) : new d05(g05Var, viewGroup.getContext());
                e05Var.setLayoutParams(new lf9(-1, am.M(44.0f)));
                return new ie9(e05Var);
            case 5:
                mb7 mb7Var = new mb7(viewGroup.getContext());
                mb7Var.setLayoutParams(new lf9(-1, am.M(50.0f)));
                return new ie9(mb7Var);
            case 6:
                ewb ewbVar2 = ((hx7) obj).f;
                Context context2 = viewGroup.getContext();
                if (i == 0) {
                    gx7 gx7Var = new gx7(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    gx7Var.b = radioButton;
                    radioButton.setSize(am.M(20.0f));
                    hxb.O(radioButton, jwb.g7, jwb.h7, ewbVar2);
                    boolean z = jh6.a0;
                    gx7Var.addView(radioButton, b1f.d(22, 22.0f, (z ? 5 : 3) | 16, z ? 0 : 20, 0.0f, z ? (byte) 20 : (byte) 0, 0.0f));
                    mi2 mi2Var = new mi2(24, ewbVar2, context2);
                    gx7Var.c = mi2Var;
                    int i4 = jwb.d6;
                    mi2Var.b(-1, i4, jwb.k7);
                    mi2Var.setDrawUnchecked(false);
                    mi2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = jh6.a0;
                    gx7Var.addView(mi2Var, b1f.d(26, 26.0f, (z2 ? 5 : 3) | 16, z2 ? 0 : 18, 0.0f, z2 ? 18 : 0, 0.0f));
                    mi2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    gx7Var.a = textView3;
                    hxb.X(textView3, jwb.G6, ewbVar2);
                    zr8.w(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity((jh6.a0 ? 5 : 3) | 16);
                    boolean z3 = jh6.a0;
                    gx7Var.addView(textView3, b1f.d(-2, -2.0f, (z3 ? (byte) 5 : (byte) 3) | 16, z3 ? 23 : 61, 0.0f, z3 ? 61 : 23, 0.0f));
                    hxb.h(i4, ewbVar2, gx7Var);
                    view3 = gx7Var;
                } else if (i == 2) {
                    l43 l43Var = new l43(70, ewbVar2, context2);
                    l43Var.d = (byte) 61;
                    hxb.h(jwb.d6, ewbVar2, l43Var);
                    view3 = l43Var;
                } else if (i != 3) {
                    yk5 yk5Var = new yk5(context2, ewbVar2);
                    hxb.h(jwb.d6, ewbVar2, yk5Var);
                    view3 = yk5Var;
                } else {
                    view3 = new mka(context2, (gp9) null);
                }
                return xz6.h(view3, view3, -1, -2);
            case 7:
                Context context3 = viewGroup.getContext();
                bt8 bt8Var = (bt8) obj;
                View X0 = bt8Var.X0(context3, i);
                if (X0 != null) {
                    return xz6.h(X0, X0, -1, -2);
                }
                if (i == 0) {
                    xwb xwbVar = new xwb((byte) 9, context3, this);
                    bt8Var.j2 = xwbVar;
                    xwbVar.setOrientation(1);
                    View view6 = bt8Var.s2;
                    if (view6 == null) {
                        bt8Var.i2 = new pb4(context3, b3, b4, r8);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i5 = jwb.Bk;
                        canvas.drawColor(vo2.f(0.5f, jwb.w0(i5, bt8Var.H0), jwb.w0(jwb.h5, bt8Var.H0)));
                        bt8Var.i2.setBackgroundBitmap(createBitmap);
                        hw4 hw4Var = bt8Var.i2.b;
                        hw4Var.z = i5;
                        hw4Var.A = jwb.Ak;
                        hw4Var.b();
                        xwbVar.addView(bt8Var.i2, b1f.r(ru7.p2, ru7.p2, 1));
                    } else {
                        if (view6.getParent() != null) {
                            ((ViewGroup) bt8Var.s2.getParent()).removeView(bt8Var.s2);
                        }
                        bt8Var.U0(xwbVar);
                    }
                    if (bt8Var.E2 == null) {
                        FrameLayout frameLayout2 = new FrameLayout(context3);
                        bt8Var.E2 = frameLayout2;
                        frameLayout2.setClipChildren(false);
                        Integer num = bt8Var.l2;
                        new PorterDuffColorFilter(num == null ? jwb.w0(jwb.v6, bt8Var.H0) : num.intValue(), PorterDuff.Mode.SRC_IN);
                        bt8Var.F2 = new hc6[2];
                        int i6 = 0;
                        while (i6 < 2) {
                            bt8Var.F2[i6] = new k31(context3, bt8Var.H0, (byte) 5);
                            bt8Var.F2[i6].setVisibility(i6 == 0 ? 0 : 8);
                            bt8Var.F2[i6].setTextSize(1, 16.0f);
                            bt8Var.F2[i6].setTypeface(am.o());
                            bt8Var.F2[i6].setGravity(1);
                            hxb.X(bt8Var.F2[i6], jwb.G6, bt8Var.H0);
                            hxb.G(bt8Var.F2[i6], jwb.J6, bt8Var.H0);
                            bt8Var.E2.addView(bt8Var.F2[i6], b1f.c(-2.0f, -1));
                            i6++;
                        }
                    }
                    if (bt8Var.E2.getParent() != null) {
                        ((ViewGroup) bt8Var.E2.getParent()).removeView(bt8Var.E2);
                    }
                    xwbVar.addView(bt8Var.E2, b1f.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (bt8Var.G2 == null) {
                        hc6 hc6Var = new hc6(bt8Var.getContext(), bt8Var.H0);
                        bt8Var.G2 = hc6Var;
                        hc6Var.setTextSize(1, 14.0f);
                        bt8Var.G2.setGravity(1);
                        hxb.X(bt8Var.G2, jwb.G6, bt8Var.H0);
                        hxb.G(bt8Var.G2, jwb.J6, bt8Var.H0);
                    }
                    if (bt8Var.G2.getParent() != null) {
                        ((ViewGroup) bt8Var.G2.getParent()).removeView(bt8Var.G2);
                    }
                    xwbVar.addView(bt8Var.G2, b1f.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    bt8Var.Z0(false);
                    bt8Var.h2 = new xb(context3, b2);
                    u76 u76Var = new u76((byte) 14, context3, this);
                    u76Var.setClipChildren(false);
                    u76Var.addView(bt8Var.h2);
                    u76Var.addView(xwbVar);
                    pb4 pb4Var = bt8Var.i2;
                    view4 = u76Var;
                    if (pb4Var != null) {
                        pb4Var.setStarParticlesView(bt8Var.h2);
                        view4 = u76Var;
                    }
                } else if (i == 2) {
                    int i7 = jwb.a7;
                    mka mkaVar = new mka(context3, jwb.w0(i7, bt8Var.H0), 0);
                    hxb.h(i7, bt8Var.H0, mkaVar);
                    view4 = mkaVar;
                } else if (i == 3) {
                    view4 = new n82(context3, r6);
                } else if (i == 4) {
                    view4 = new u1(context3, (byte) 0);
                } else if (i != 5) {
                    view4 = new at8(this, context3, bt8Var.H0);
                } else {
                    qtb qtbVar = new qtb(context3, bt8Var.H0);
                    qtbVar.setBackground(true);
                    String M0 = jh6.M0(2131749427, "GiftPremiumPrivacyPolicyAndTerms");
                    int i8 = jwb.Xc;
                    qtbVar.setText(am.J2(am.Q2(M0, i8, 0, new Runnable(this) { // from class: zs8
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
                                    v11.u(((bt8) wy0Var.d).k2.getParentActivity(), jh6.M0(2131743768, null));
                                    break;
                                default:
                                    v11.u(((bt8) wy0Var.d).k2.getParentActivity(), jh6.M0(2131746441, null));
                                    break;
                            }
                        }
                    }, null), am.Q2(jh6.M0(2131749428, "GiftPremiumPrivacyPolicy"), i8, 0, new Runnable(this) { // from class: zs8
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
                                    v11.u(((bt8) wy0Var.d).k2.getParentActivity(), jh6.M0(2131743768, null));
                                    break;
                                default:
                                    v11.u(((bt8) wy0Var.d).k2.getParentActivity(), jh6.M0(2131746441, null));
                                    break;
                            }
                        }
                    }, null), "%1$s"));
                    view4 = qtbVar;
                }
                view4.setLayoutParams(new lf9(-1, -2));
                bt8Var.T0(i, view4);
                return new ie9(view4);
            case 8:
                if (i == 0) {
                    frameLayout = new ab5(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context4 = viewGroup.getContext();
                    m3a m3aVar = new m3a(context4);
                    wma wmaVar = new wma(2, null, context4);
                    m3aVar.a = wmaVar;
                    wmaVar.r.setVisibility(8);
                    m3aVar.addView(wmaVar);
                    frameLayout = m3aVar;
                } else {
                    frameLayout = new n3a(0, null, viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new lf9(-1, -2));
                return new ie9(frameLayout);
            case 9:
                d4a d4aVar = (d4a) obj;
                return new ie9(new c4a(d4aVar, d4aVar.getContext()));
            case 10:
                xy0 xy0Var = new xy0(((d3b) obj).getContext());
                xy0Var.a = 0;
                return new ie9(xy0Var);
            case 11:
                q8c q8cVar = new q8c((s8c) obj, viewGroup.getContext());
                q8cVar.setLayoutParams(new lf9(-2, -1));
                return new ie9(q8cVar);
            default:
                z4d z4dVar = (z4d) obj;
                return new ie9(new v4d(z4dVar.F, z4dVar.c));
        }
    }

    @Override // df9
    public final void y(zf9 zf9Var) {
        switch (this.c) {
            case 9:
                d4a d4aVar = (d4a) this.d;
                ArrayList arrayList = d4aVar.r;
                int b = zf9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    ((c4a) zf9Var.a).a(((a4a) arrayList.get(b)).a.h == d4aVar.h, false);
                    break;
                }
                break;
        }
    }

    private final void F(zf9 zf9Var, int i) {
    }

    private final void G(zf9 zf9Var, int i) {
    }
}
