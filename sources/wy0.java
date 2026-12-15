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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wy0 extends dg9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wy0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // dg9
    public final boolean D(fh9 fh9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
                return true;
            case 4:
                int i = fh9Var.f;
                return i == 1 || (i == 0 && ((z05) this.d).n1 == Integer.MAX_VALUE);
            case 5:
                return true;
            case 6:
                int i2 = fh9Var.f;
                return i2 == 0 || i2 == 2;
            case 7:
                return fh9Var.f == 1;
            case 8:
                int i3 = fh9Var.f;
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

    public final bb7 E(int i) {
        y4a y4aVar = (y4a) this.d;
        int i2 = y4aVar.w;
        if (i >= i2 && i < y4aVar.x) {
            return (bb7) y4aVar.e.get(i - i2);
        }
        int i3 = y4aVar.E;
        if (i < i3 || i >= y4aVar.F) {
            return null;
        }
        return (bb7) y4aVar.f.get(i - i3);
    }

    public final void H(int i, int i2) {
        int[] iArr = ((t4b) this.d).N2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    @Override // jg9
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
                ArrayList arrayList = ((z05) obj).j1;
                return (arrayList.isEmpty() ? 0 : arrayList.size() + 1) + 1;
            case 5:
                return ((mc7) obj).c.size();
            case 6:
                return ((iy7) obj).h;
            case 7:
                return ((fu8) obj).W1;
            case 8:
                return ((y4a) obj).r;
            case 9:
                return ((m5a) obj).r.size();
            case 10:
                return ((t4b) obj).N2.length;
            case 11:
                return ((uac) obj).U.size();
            default:
                return 12;
        }
    }

    @Override // jg9
    public final long c(int i) {
        gy7 gy7Var;
        switch (this.c) {
            case 6:
                iy7 iy7Var = (iy7) this.d;
                int i2 = iy7Var.E;
                if (i < i2 || i >= iy7Var.F) {
                    int i3 = iy7Var.n;
                    gy7Var = (i < i3 || i >= iy7Var.r) ? null : (gy7) iy7Var.a.get(i - i3);
                } else {
                    gy7Var = (gy7) iy7Var.b.get(i - i2);
                }
                if (gy7Var != null) {
                    return gy7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == iy7Var.y) {
                    return 2L;
                }
                if (i == iy7Var.s) {
                    return 3L;
                }
                if (i == iy7Var.w) {
                    return 4L;
                }
                if (i == iy7Var.x) {
                    return 5L;
                }
                throw new RuntimeException();
            default:
                return super.c(i);
        }
    }

    @Override // jg9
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
                iy7 iy7Var = (iy7) obj;
                if (i < iy7Var.E || i >= iy7Var.F) {
                    if (i == 0 || i == iy7Var.y) {
                        return 1;
                    }
                    if (i == iy7Var.s) {
                        return 2;
                    }
                    if (i == iy7Var.w || i == iy7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 7:
                fu8 fu8Var = (fu8) obj;
                if (i != fu8Var.X1) {
                    if (i >= fu8Var.Y1 && i < fu8Var.Z1) {
                        return fu8Var.V0();
                    }
                    if (i >= fu8Var.a2 && i < fu8Var.b2) {
                        return 1;
                    }
                    if (i == fu8Var.c2) {
                        return 2;
                    }
                    if (i == fu8Var.d2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == fu8Var.e2) {
                        return 5;
                    }
                }
                return 0;
            case 8:
                y4a y4aVar = (y4a) obj;
                if (i == y4aVar.s || i == y4aVar.y) {
                    return 0;
                }
                bb7 E = E(i);
                return (E == null || !E.K3()) ? 1 : 2;
        }
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        TextView textView;
        byte b;
        String l;
        boolean z;
        k5a k5aVar;
        byte b2 = this.c;
        gy7 gy7Var = null;
        Object obj = this.d;
        switch (b2) {
            case 0:
            case 1:
                break;
            case 2:
                kc4 kc4Var = (kc4) obj;
                ArrayList arrayList = kc4Var.d;
                if (((ic4) arrayList.get(i)).a == 1) {
                    jc4 jc4Var = (jc4) fh9Var.a;
                    jc4Var.c.setColorFilter(new PorterDuffColorFilter(kc4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    jc4Var.c.setImageDrawable(kc4Var.getContext().getDrawable(((ic4) arrayList.get(i)).b));
                    jc4Var.a.setText(((ic4) arrayList.get(i)).c);
                    jc4Var.b.setText(((ic4) arrayList.get(i)).d);
                    break;
                }
                break;
            case 3:
                ((rl4) fh9Var).v.setData((ql4) ((sl4) obj).g3.get(i));
                break;
            case 4:
                z05 z05Var = (z05) obj;
                HashSet hashSet = z05Var.p1;
                int i2 = fh9Var.f;
                View view = fh9Var.a;
                if (i2 != 2) {
                    if (i != 0) {
                        v05 v05Var = (v05) z05Var.j1.get(i - 1);
                        w05 w05Var = (w05) view;
                        mf0 mf0Var = w05Var.b;
                        TextView textView2 = w05Var.f;
                        TextView textView3 = w05Var.e;
                        r05 r05Var = w05Var.a;
                        z05 z05Var2 = w05Var.h;
                        HashSet hashSet2 = z05Var2.k1;
                        byte b3 = z05Var2.h1;
                        r05Var.setChecked(hashSet2.contains(Long.valueOf(v05Var.a)));
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = v05Var.e;
                        y05 y05Var = w05Var.c;
                        if (stargiftattributebackdrop != null) {
                            y05Var.setVisibility(0);
                            mf0Var.setVisibility(8);
                            y05Var.c = v05Var.e;
                            y05Var.a.setShader(null);
                            y05Var.invalidate();
                            textView = textView3;
                        } else {
                            y05Var.setVisibility(8);
                            mf0Var.setVisibility(0);
                            TLRPC.Document document = v05Var.d;
                            if (document != null) {
                                textView = textView3;
                                mf0Var.k(tt5.b(document), "56_56_firstframe", tt5.c(xf4.x(document.thumbs, bm.M(56.0f), false, null, false), document), "56_56", ls3.f(document, eyb.U6, 0.3f, null), document);
                            } else {
                                textView = textView3;
                                mf0Var.c();
                            }
                        }
                        String str = v05Var.b;
                        if (str == null) {
                            str = "";
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                        if (v05Var.c < 0 || b3 == 0) {
                            b = b3;
                        } else {
                            b = b3;
                            if (b != 2) {
                                spannableStringBuilder.append((CharSequence) " ");
                                int length = spannableStringBuilder.length();
                                spannableStringBuilder.append((CharSequence) Integer.toString(v05Var.c));
                                spannableStringBuilder.setSpan(new fic(bm.o()), length, spannableStringBuilder.length(), 33);
                            }
                        }
                        w05Var.d.setText(spannableStringBuilder);
                        if (b == 0 && v05Var.j) {
                            textView.setVisibility(0);
                            textView.setText(ii6.M0(2131750043, null).toUpperCase());
                            textView.setTypeface(bm.o());
                            textView.setTextColor(eyb.u0(eyb.Bi, z05Var2.H0));
                            textView.setBackground(eyb.Y(bm.M(4.4f), eyb.u0(eyb.xi, z05Var2.H0)));
                            textView.setTranslationY(bm.M(1.0f));
                        } else if (b != 1 || TextUtils.isEmpty(v05Var.f)) {
                            textView.setVisibility(8);
                        } else {
                            textView.setTypeface(null);
                            textView.setTranslationY(0.0f);
                            textView.setVisibility(0);
                            textView.setText(v05Var.f);
                            Integer num = v05Var.g;
                            int intValue = num != null ? num.intValue() : eyb.u0(eyb.C6, z05Var2.H0);
                            textView.setTextColor(intValue);
                            textView.setBackground(eyb.Y(bm.M(7.0f), eyb.p1(v05Var.g != null ? 0.15f : 0.13f, intValue)));
                        }
                        if (z05Var2.B0()) {
                            textView2.setVisibility(0);
                            double d = v05Var.h;
                            if (d >= 0.0d) {
                                if (d >= 100.0d) {
                                    l = ii6.E(Math.round(d), ',');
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
                        if (z05Var.B0() && v05Var.h < 0.0d && z05Var.l1 != null && !hashSet.contains(Long.valueOf(v05Var.a))) {
                            hashSet.add(Long.valueOf(v05Var.a));
                            xp1 xp1Var = z05Var.l1;
                            im9 im9Var = (im9) xp1Var.c;
                            boolean[] zArr = (boolean[]) xp1Var.d;
                            z05 z05Var3 = (z05) xp1Var.e;
                            long j = xp1Var.b;
                            HashMap hashMap = (HashMap) xp1Var.f;
                            im9Var.getClass();
                            if (!zArr[0]) {
                                z05Var3.p1.remove(Long.valueOf(v05Var.a));
                                break;
                            } else {
                                TL_stars.getResaleStarGifts getresalestargifts = new TL_stars.getResaleStarGifts();
                                getresalestargifts.gift_id = j;
                                getresalestargifts.offset = "";
                                getresalestargifts.limit = 1;
                                getresalestargifts.sort_by_price = true;
                                im9Var.d.x(getresalestargifts);
                                getresalestargifts.flags |= 8;
                                TL_stars.starGiftAttributeIdModel stargiftattributeidmodel = new TL_stars.starGiftAttributeIdModel();
                                stargiftattributeidmodel.document_id = v05Var.a;
                                getresalestargifts.attributes.add(stargiftattributeidmodel);
                                im9Var.L.add(Integer.valueOf(im9Var.getConnectionsManager().sendRequest(getresalestargifts, new iw8(hashMap, v05Var, z05Var3, (byte) 7))));
                                break;
                            }
                        }
                    } else {
                        x05 x05Var = (x05) view;
                        r05 r05Var2 = x05Var.a;
                        z05 z05Var4 = x05Var.c;
                        Object obj2 = z05.N1;
                        r05Var2.setChecked(z05Var4.y0());
                        break;
                    }
                } else {
                    view.requestLayout();
                    break;
                }
                break;
            case 5:
                mc7 mc7Var = (mc7) obj;
                ((lc7) fh9Var.a).a((TLObject) mc7Var.c.get(i), ((Integer) mc7Var.b.get(i)).intValue(), false);
                break;
            case 6:
                iy7 iy7Var = (iy7) obj;
                ayb aybVar = iy7Var.f;
                int i3 = fh9Var.f;
                View view2 = fh9Var.a;
                if (i3 == 0) {
                    hy7 hy7Var = (hy7) view2;
                    int i4 = iy7Var.E;
                    if (i >= i4 && i < iy7Var.F) {
                        gy7Var = (gy7) iy7Var.b.get(i - i4);
                    }
                    int i5 = iy7Var.n;
                    if (i >= i5 && i < iy7Var.r) {
                        gy7Var = (gy7) iy7Var.a.get(i - i5);
                    }
                    if (gy7Var != null) {
                        boolean z2 = hy7Var.e == gy7Var;
                        boolean z3 = gy7Var == iy7Var.H;
                        boolean z4 = iy7Var.J.get(gy7Var.c) != null;
                        hy7Var.e = gy7Var;
                        hy7Var.a.setText(gy7Var.f);
                        hy7Var.d = i != iy7Var.F - 1;
                        hy7Var.b.a(z3, z2);
                        hy7Var.c.a(z4, z2);
                        break;
                    }
                } else if (i3 == 1) {
                    wl5 wl5Var = (wl5) view2;
                    if (i != 0) {
                        if (i == iy7Var.y) {
                            wl5Var.setText(ii6.M0(2131743845, null));
                            break;
                        }
                    } else {
                        wl5Var.setText(ii6.M0(2131743767, null));
                        break;
                    }
                } else if (i3 == 2) {
                    y43 y43Var = (y43) view2;
                    Drawable drawable = y43Var.getContext().getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable2 = y43Var.getContext().getResources().getDrawable(R.drawable.poll_add_plus);
                    int i6 = eyb.H6;
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    gzb.x(y43Var, drawable, i6, aybVar, mode);
                    gzb.x(y43Var, drawable2, eyb.e7, aybVar, mode);
                    lp2 lp2Var = new lp2(drawable, drawable2);
                    y43Var.a.l(ii6.M0(2131743361, null), false);
                    y43Var.b.setImageDrawable(lp2Var);
                    y43Var.c = false;
                    break;
                }
                break;
            case 7:
                View view3 = fh9Var.a;
                fu8 fu8Var = (fu8) obj;
                int i7 = fu8Var.a2;
                if (i >= i7 && i < fu8Var.b2) {
                    ((tt8) view3).a((ou8) fu8Var.O1.get(i - i7), i != fu8Var.b2 - 1);
                    break;
                } else if (i >= fu8Var.Y1 && i < fu8Var.Z1) {
                    fu8Var.W0(view3);
                    break;
                }
                break;
            case 8:
                y4a y4aVar = (y4a) obj;
                rk4 rk4Var = y4aVar.K;
                int i8 = fh9Var.f;
                View view4 = fh9Var.a;
                if (i8 != 0) {
                    bb7 E = E(i);
                    if (E != null) {
                        boolean z5 = y4aVar.J.u() && i >= y4aVar.w && i < y4aVar.x;
                        if (i8 != 1) {
                            if (i8 == 2) {
                                foa foaVar = (foa) view4;
                                int f1 = foaVar.getMessage() == null ? 0 : foaVar.getMessage().f1();
                                foaVar.f(E, true);
                                int f12 = foaVar.getMessage().f1();
                                rk4Var.a = bb7.B0(foaVar.getMessage().k);
                                rk4Var.b = f12;
                                foaVar.e(y4aVar.J.b(rk4Var), f1 == E.f1());
                                z = f1 == E.f1();
                                if (foaVar.e0 != z5) {
                                    foaVar.e0 = z5;
                                    if (!z) {
                                        foaVar.f0 = z5 ? 1.0f : 0.0f;
                                    }
                                    foaVar.invalidate();
                                    break;
                                }
                            }
                        } else {
                            v4a v4aVar = (v4a) view4;
                            gzb.h(eyb.X5, null, v4aVar);
                            joa joaVar = v4aVar.a;
                            int f13 = joaVar.getMessage() == null ? 0 : joaVar.getMessage().f1();
                            joaVar.c(E, true);
                            int f14 = joaVar.getMessage().f1();
                            rk4Var.a = bb7.B0(joaVar.getMessage().k);
                            rk4Var.b = f14;
                            joaVar.b(y4aVar.J.b(rk4Var), f13 == E.f1());
                            z = f13 == E.f1();
                            if (joaVar.P != z5) {
                                joaVar.P = z5;
                                if (!z) {
                                    joaVar.Q = z5 ? 1.0f : 0.0f;
                                }
                                joaVar.invalidate();
                                break;
                            }
                        }
                    }
                } else {
                    vb5 vb5Var = (vb5) view4;
                    if (i != y4aVar.s) {
                        if (i == y4aVar.y) {
                            vb5Var.b(ii6.M0(2131746004, null), ii6.M0(2131745129, null), new qu8(this, (byte) 18));
                            break;
                        }
                    } else {
                        String M0 = ii6.M0(2131751303, null);
                        boolean equals = vb5Var.getText().equals(M0);
                        boolean z6 = y4aVar.I;
                        if (!equals) {
                            vb5Var.b(M0, z6 ? ii6.M0(2131747075, null) : ii6.M0(2131745692, null), new x4a(this));
                            break;
                        } else {
                            String M02 = z6 ? ii6.M0(2131747075, null) : ii6.M0(2131745692, null);
                            boolean z7 = y4aVar.I;
                            mj mjVar = vb5Var.b;
                            mjVar.c(M02, true, z7);
                            mjVar.setVisibility(0);
                            break;
                        }
                    }
                }
                break;
            case 9:
                View view5 = fh9Var.a;
                m5a m5aVar = (m5a) obj;
                ArrayList arrayList2 = m5aVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    j5a j5aVar = (j5a) arrayList2.get(i);
                    l5a l5aVar = (l5a) view5;
                    yd9 yd9Var = l5aVar.d;
                    boolean z8 = yd9Var == null || !yd9Var.equals(j5aVar.a);
                    if (z8) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = j5aVar.a.g();
                        tL_reactionCount.count = j5aVar.b;
                        m5a m5aVar2 = l5aVar.s;
                        k5a k5aVar2 = new k5a(l5aVar, m5aVar2.a, l5aVar, tL_reactionCount, m5aVar2.c);
                        l5aVar.a = k5aVar2;
                        k5aVar2.E.d(bm.M(29.0f), bm.M(100.0f));
                        k5aVar = l5aVar.a;
                        k5aVar.p = true;
                        k5aVar.R = true;
                    } else {
                        k5aVar = l5aVar.a;
                        k5aVar.v = j5aVar.b;
                    }
                    l5aVar.d = j5aVar.a;
                    if (!z8) {
                        k5aVar.e = k5aVar.z;
                    }
                    k5aVar.z = bm.M(44.33f);
                    l5aVar.a.t = !TextUtils.isEmpty(j5aVar.c);
                    k5a k5aVar3 = l5aVar.a;
                    boolean z9 = k5aVar3.t;
                    io ioVar = k5aVar3.F;
                    if (z9) {
                        ioVar.t(ry3.m(j5aVar.c, ioVar.a.getFontMetricsInt(), false, null, 0), !z8, true);
                    } else if (ioVar != null) {
                        ioVar.t("", !z8, true);
                    }
                    l5aVar.a.getClass();
                    l5aVar.a.E.c(j5aVar.b, !z8);
                    k5a k5aVar4 = l5aVar.a;
                    if (k5aVar4.E != null && (k5aVar4.v > 0 || k5aVar4.t)) {
                        float f = k5aVar4.z;
                        float M = bm.M(l5aVar.a.t ? 4.0f : 0.0f) + ((int) Math.ceil(r4.l));
                        k5a k5aVar5 = l5aVar.a;
                        k5aVar4.z = (int) (M + k5aVar5.F.d + f);
                        k5aVar4 = k5aVar5;
                    }
                    if (z8) {
                        k5aVar4.e = k5aVar4.z;
                    }
                    k5aVar4.A = bm.M(28.0f);
                    k5a k5aVar6 = l5aVar.a;
                    k5aVar6.o = l5aVar.e;
                    if (l5aVar.r) {
                        k5aVar6.a();
                    }
                    if (!z8) {
                        l5aVar.requestLayout();
                    }
                    ((l5a) view5).a(j5aVar.a.h == m5aVar.h, false);
                    break;
                }
                break;
            case 10:
                int[] iArr = ((t4b) obj).N2;
                int length2 = (iArr.length - 1) - i;
                xy0 xy0Var = (xy0) fh9Var.a;
                int i9 = iArr[length2];
                if (xy0Var.a != i9) {
                    xy0Var.a = i9;
                    xy0Var.requestLayout();
                    break;
                }
                break;
            case 11:
                sac sacVar = (sac) fh9Var.a;
                rac racVar = (rac) ((uac) obj).U.get(i);
                uac uacVar = sacVar.s;
                mf0 mf0Var2 = sacVar.a;
                rac racVar2 = sacVar.e;
                z = racVar2 != null && racVar2.a == racVar.a && Objects.equals(racVar2.b, racVar.b);
                if (uacVar.a0 >= 1.0f && uacVar.k0 == null) {
                    sacVar.setScaleX(1.0f);
                    sacVar.setScaleY(1.0f);
                    sacVar.setAlpha(1.0f);
                }
                sacVar.e = racVar;
                if (!z) {
                    mf0Var2.setAnimatedEmojiDrawable(null);
                    sacVar.h = null;
                    sacVar.n = 0;
                    if (racVar.a != 0) {
                        sacVar.f = null;
                        mf0Var2.setVisibility(0);
                        qm qmVar = new qm(3, uacVar.a, racVar.a);
                        sacVar.h = qmVar;
                        mf0Var2.setAnimatedEmojiDrawable(qmVar);
                    } else {
                        sacVar.f = ii6.M0(racVar.b.booleanValue() ? 2131743549 : 2131743548, null);
                        mf0Var2.setVisibility(8);
                    }
                    sacVar.setContentDescription(sacVar.f);
                }
                sacVar.a(z);
                sacVar.requestLayout();
                sacVar.invalidate();
                break;
            default:
                ((a7d) fh9Var.a).a = WallpapersListActivity.j0[i];
                break;
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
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
                return new of9(((yy0) obj).O1);
            case 1:
                yh3 yh3Var = (yh3) obj;
                if (i == 0) {
                    view = yh3Var.U1;
                } else if (i == 2) {
                    View view5 = yh3Var.V1;
                    rg9 rg9Var = new rg9(-1, -2);
                    int i2 = yh3Var.s0;
                    ((ViewGroup.MarginLayoutParams) rg9Var).leftMargin = i2;
                    ((ViewGroup.MarginLayoutParams) rg9Var).rightMargin = i2;
                    view5.setLayoutParams(rg9Var);
                    view = view5;
                } else {
                    ovb ovbVar = new ovb(viewGroup.getContext());
                    ovbVar.setFixedSize(12);
                    int i3 = eyb.U6;
                    ColorDrawable colorDrawable = new ColorDrawable(eyb.v0(null, i3, false));
                    gzb.x(ovbVar, colorDrawable, i3, null, PorterDuff.Mode.SRC_IN);
                    lp2 lp2Var = new lp2(colorDrawable, eyb.W0(viewGroup.getContext(), R.drawable.greydivider_bottom, eyb.V6));
                    lp2Var.x = true;
                    ovbVar.setBackgroundDrawable(lp2Var);
                    view = ovbVar;
                }
                return new of9(view);
            case 2:
                kc4 kc4Var = (kc4) obj;
                ayb aybVar = kc4Var.a;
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
                    jc4Var.addView(imageView, j3f.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    jc4Var.a = textView;
                    textView.setTypeface(bm.o());
                    gzb.X(textView, eyb.A6, aybVar);
                    textView.setTextSize(1, 14.0f);
                    jc4Var.addView(textView, j3f.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    jc4Var.b = textView2;
                    gzb.X(textView2, eyb.s6, aybVar);
                    textView2.setTextSize(1, 14.0f);
                    jc4Var.addView(textView2, j3f.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view2 = jc4Var;
                }
                return e37.h(view2, view2, -1, -2);
            case 3:
                pl4 pl4Var = new pl4(viewGroup.getContext(), ((sl4) obj).o2);
                rl4 rl4Var = new rl4(pl4Var);
                rl4Var.v = pl4Var;
                pl4Var.setLayoutParams(new rg9(-2, bm.M(30.0f)));
                return rl4Var;
            case 4:
                z05 z05Var = (z05) obj;
                if (i == 2) {
                    u05 u05Var = new u05(z05Var, viewGroup.getContext());
                    u05Var.setLayoutParams(new rg9(-1, -2));
                    return new of9(u05Var);
                }
                View x05Var = i == 0 ? new x05(z05Var, viewGroup.getContext()) : new w05(z05Var, viewGroup.getContext());
                x05Var.setLayoutParams(new rg9(-1, bm.M(44.0f)));
                return new of9(x05Var);
            case 5:
                lc7 lc7Var = new lc7(viewGroup.getContext());
                lc7Var.setLayoutParams(new rg9(-1, bm.M(50.0f)));
                return new of9(lc7Var);
            case 6:
                ayb aybVar2 = ((iy7) obj).f;
                Context context2 = viewGroup.getContext();
                if (i == 0) {
                    hy7 hy7Var = new hy7(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    hy7Var.b = radioButton;
                    radioButton.setSize(bm.M(20.0f));
                    gzb.O(radioButton, eyb.a7, eyb.b7, aybVar2);
                    boolean z = ii6.a0;
                    hy7Var.addView(radioButton, j3f.d(22, 22.0f, (z ? 5 : 3) | 16, z ? 0 : 20, 0.0f, z ? (byte) 20 : (byte) 0, 0.0f));
                    yi2 yi2Var = new yi2(24, aybVar2, context2);
                    hy7Var.c = yi2Var;
                    int i4 = eyb.X5;
                    yi2Var.b(-1, i4, eyb.e7);
                    yi2Var.setDrawUnchecked(false);
                    yi2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = ii6.a0;
                    hy7Var.addView(yi2Var, j3f.d(26, 26.0f, (z2 ? 5 : 3) | 16, z2 ? 0 : 18, 0.0f, z2 ? 18 : 0, 0.0f));
                    yi2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    hy7Var.a = textView3;
                    gzb.X(textView3, eyb.A6, aybVar2);
                    dt8.x(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity((ii6.a0 ? 5 : 3) | 16);
                    boolean z3 = ii6.a0;
                    hy7Var.addView(textView3, j3f.d(-2, -2.0f, (z3 ? (byte) 5 : (byte) 3) | 16, z3 ? 23 : 61, 0.0f, z3 ? 61 : 23, 0.0f));
                    gzb.h(i4, aybVar2, hy7Var);
                    view3 = hy7Var;
                } else if (i == 2) {
                    y43 y43Var = new y43(70, aybVar2, context2);
                    y43Var.d = (byte) 61;
                    gzb.h(eyb.X5, aybVar2, y43Var);
                    view3 = y43Var;
                } else if (i != 3) {
                    wl5 wl5Var = new wl5(context2, aybVar2);
                    gzb.h(eyb.X5, aybVar2, wl5Var);
                    view3 = wl5Var;
                } else {
                    view3 = new ama(context2, (qs9) null);
                }
                return e37.h(view3, view3, -1, -2);
            case 7:
                Context context3 = viewGroup.getContext();
                fu8 fu8Var = (fu8) obj;
                View X0 = fu8Var.X0(context3, i);
                if (X0 != null) {
                    return e37.h(X0, X0, -1, -2);
                }
                if (i == 0) {
                    syb sybVar = new syb((byte) 9, context3, this);
                    fu8Var.j2 = sybVar;
                    sybVar.setOrientation(1);
                    View view6 = fu8Var.s2;
                    if (view6 == null) {
                        fu8Var.i2 = new gc4(context3, b3, b4, r8);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i5 = eyb.vk;
                        canvas.drawColor(hp2.f(0.5f, eyb.u0(i5, fu8Var.H0), eyb.u0(eyb.b5, fu8Var.H0)));
                        fu8Var.i2.setBackgroundBitmap(createBitmap);
                        xw4 xw4Var = fu8Var.i2.b;
                        xw4Var.z = i5;
                        xw4Var.A = eyb.uk;
                        xw4Var.b();
                        sybVar.addView(fu8Var.i2, j3f.r(sv7.p2, sv7.p2, 1));
                    } else {
                        if (view6.getParent() != null) {
                            ((ViewGroup) fu8Var.s2.getParent()).removeView(fu8Var.s2);
                        }
                        fu8Var.U0(sybVar);
                    }
                    if (fu8Var.E2 == null) {
                        FrameLayout frameLayout2 = new FrameLayout(context3);
                        fu8Var.E2 = frameLayout2;
                        frameLayout2.setClipChildren(false);
                        Integer num = fu8Var.l2;
                        new PorterDuffColorFilter(num == null ? eyb.u0(eyb.p6, fu8Var.H0) : num.intValue(), PorterDuff.Mode.SRC_IN);
                        fu8Var.F2 = new gd6[2];
                        int i6 = 0;
                        while (i6 < 2) {
                            fu8Var.F2[i6] = new k31(context3, fu8Var.H0, (byte) 5);
                            fu8Var.F2[i6].setVisibility(i6 == 0 ? 0 : 8);
                            fu8Var.F2[i6].setTextSize(1, 16.0f);
                            fu8Var.F2[i6].setTypeface(bm.o());
                            fu8Var.F2[i6].setGravity(1);
                            gzb.X(fu8Var.F2[i6], eyb.A6, fu8Var.H0);
                            gzb.G(fu8Var.F2[i6], eyb.D6, fu8Var.H0);
                            fu8Var.E2.addView(fu8Var.F2[i6], j3f.c(-2.0f, -1));
                            i6++;
                        }
                    }
                    if (fu8Var.E2.getParent() != null) {
                        ((ViewGroup) fu8Var.E2.getParent()).removeView(fu8Var.E2);
                    }
                    sybVar.addView(fu8Var.E2, j3f.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (fu8Var.G2 == null) {
                        gd6 gd6Var = new gd6(fu8Var.getContext(), fu8Var.H0);
                        fu8Var.G2 = gd6Var;
                        gd6Var.setTextSize(1, 14.0f);
                        fu8Var.G2.setGravity(1);
                        gzb.X(fu8Var.G2, eyb.A6, fu8Var.H0);
                        gzb.G(fu8Var.G2, eyb.D6, fu8Var.H0);
                    }
                    if (fu8Var.G2.getParent() != null) {
                        ((ViewGroup) fu8Var.G2.getParent()).removeView(fu8Var.G2);
                    }
                    sybVar.addView(fu8Var.G2, j3f.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    fu8Var.Z0(false);
                    fu8Var.h2 = new yb(context3, b2);
                    t86 t86Var = new t86((byte) 14, context3, this);
                    t86Var.setClipChildren(false);
                    t86Var.addView(fu8Var.h2);
                    t86Var.addView(sybVar);
                    gc4 gc4Var = fu8Var.i2;
                    view4 = t86Var;
                    if (gc4Var != null) {
                        gc4Var.setStarParticlesView(fu8Var.h2);
                        view4 = t86Var;
                    }
                } else if (i == 2) {
                    int i7 = eyb.U6;
                    ama amaVar = new ama(context3, eyb.u0(i7, fu8Var.H0), 0);
                    gzb.h(i7, fu8Var.H0, amaVar);
                    view4 = amaVar;
                } else if (i == 3) {
                    view4 = new n82(context3, r6);
                } else if (i == 4) {
                    view4 = new u1(context3, (byte) 0);
                } else if (i != 5) {
                    view4 = new eu8(this, context3, fu8Var.H0);
                } else {
                    nvb nvbVar = new nvb(context3, fu8Var.H0);
                    nvbVar.setBackground(true);
                    String M0 = ii6.M0(2131749418, "GiftPremiumPrivacyPolicyAndTerms");
                    int i8 = eyb.Rc;
                    nvbVar.setText(bm.J2(bm.Q2(M0, i8, 0, new Runnable(this) { // from class: du8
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
                                    v11.u(((fu8) wy0Var.d).k2.getParentActivity(), ii6.M0(2131743752, null));
                                    break;
                                default:
                                    v11.u(((fu8) wy0Var.d).k2.getParentActivity(), ii6.M0(2131746425, null));
                                    break;
                            }
                        }
                    }, null), bm.Q2(ii6.M0(2131749419, "GiftPremiumPrivacyPolicy"), i8, 0, new Runnable(this) { // from class: du8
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
                                    v11.u(((fu8) wy0Var.d).k2.getParentActivity(), ii6.M0(2131743752, null));
                                    break;
                                default:
                                    v11.u(((fu8) wy0Var.d).k2.getParentActivity(), ii6.M0(2131746425, null));
                                    break;
                            }
                        }
                    }, null), "%1$s"));
                    view4 = nvbVar;
                }
                view4.setLayoutParams(new rg9(-1, -2));
                fu8Var.T0(i, view4);
                return new of9(view4);
            case 8:
                if (i == 0) {
                    frameLayout = new vb5(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context4 = viewGroup.getContext();
                    v4a v4aVar = new v4a(context4);
                    joa joaVar = new joa(2, null, context4);
                    v4aVar.a = joaVar;
                    joaVar.r.setVisibility(8);
                    v4aVar.addView(joaVar);
                    frameLayout = v4aVar;
                } else {
                    frameLayout = new w4a(0, null, viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new rg9(-1, -2));
                return new of9(frameLayout);
            case 9:
                m5a m5aVar = (m5a) obj;
                return new of9(new l5a(m5aVar, m5aVar.getContext()));
            case 10:
                xy0 xy0Var = new xy0(((t4b) obj).getContext());
                xy0Var.a = 0;
                return new of9(xy0Var);
            case 11:
                sac sacVar = new sac((uac) obj, viewGroup.getContext());
                sacVar.setLayoutParams(new rg9(-2, -1));
                return new of9(sacVar);
            default:
                e7d e7dVar = (e7d) obj;
                return new of9(new a7d(e7dVar.F, e7dVar.c));
        }
    }

    @Override // jg9
    public final void y(fh9 fh9Var) {
        switch (this.c) {
            case 9:
                m5a m5aVar = (m5a) this.d;
                ArrayList arrayList = m5aVar.r;
                int b = fh9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    ((l5a) fh9Var.a).a(((j5a) arrayList.get(b)).a.h == m5aVar.h, false);
                    break;
                }
                break;
        }
    }

    private final void F(fh9 fh9Var, int i) {
    }

    private final void G(fh9 fh9Var, int i) {
    }
}
