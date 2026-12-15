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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class wy0 extends cg9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wy0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // cg9
    public final boolean D(eh9 eh9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
                return true;
            case 4:
                int i = eh9Var.f;
                return i == 1 || (i == 0 && ((y05) this.d).n1 == Integer.MAX_VALUE);
            case 5:
                return true;
            case 6:
                int i2 = eh9Var.f;
                return i2 == 0 || i2 == 2;
            case 7:
                return eh9Var.f == 1;
            case 8:
                int i3 = eh9Var.f;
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

    public final ab7 E(int i) {
        x4a x4aVar = (x4a) this.d;
        int i2 = x4aVar.w;
        if (i >= i2 && i < x4aVar.x) {
            return (ab7) x4aVar.e.get(i - i2);
        }
        int i3 = x4aVar.E;
        if (i < i3 || i >= x4aVar.F) {
            return null;
        }
        return (ab7) x4aVar.f.get(i - i3);
    }

    public final void H(int i, int i2) {
        int[] iArr = ((s4b) this.d).N2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    @Override // ig9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return 1;
            case 1:
                return !((yh3) obj).X1.h() ? 3 : 1;
            case 2:
                return ((jc4) obj).d.size();
            case 3:
                return ((rl4) obj).g3.size();
            case 4:
                ArrayList arrayList = ((y05) obj).j1;
                return (arrayList.isEmpty() ? 0 : arrayList.size() + 1) + 1;
            case 5:
                return ((lc7) obj).c.size();
            case 6:
                return ((hy7) obj).h;
            case 7:
                return ((eu8) obj).W1;
            case 8:
                return ((x4a) obj).r;
            case 9:
                return ((l5a) obj).r.size();
            case 10:
                return ((s4b) obj).N2.length;
            case 11:
                return ((sac) obj).U.size();
            default:
                return 12;
        }
    }

    @Override // ig9
    public final long c(int i) {
        fy7 fy7Var;
        switch (this.c) {
            case 6:
                hy7 hy7Var = (hy7) this.d;
                int i2 = hy7Var.E;
                if (i < i2 || i >= hy7Var.F) {
                    int i3 = hy7Var.n;
                    fy7Var = (i < i3 || i >= hy7Var.r) ? null : (fy7) hy7Var.a.get(i - i3);
                } else {
                    fy7Var = (fy7) hy7Var.b.get(i - i2);
                }
                if (fy7Var != null) {
                    return fy7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == hy7Var.y) {
                    return 2L;
                }
                if (i == hy7Var.s) {
                    return 3L;
                }
                if (i == hy7Var.w) {
                    return 4L;
                }
                if (i == hy7Var.x) {
                    return 5L;
                }
                throw new RuntimeException();
            default:
                return super.c(i);
        }
    }

    @Override // ig9
    public final int d(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
            case 1:
                return i;
            case 2:
                return ((hc4) ((jc4) obj).d.get(i)).a;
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
                hy7 hy7Var = (hy7) obj;
                if (i < hy7Var.E || i >= hy7Var.F) {
                    if (i == 0 || i == hy7Var.y) {
                        return 1;
                    }
                    if (i == hy7Var.s) {
                        return 2;
                    }
                    if (i == hy7Var.w || i == hy7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 7:
                eu8 eu8Var = (eu8) obj;
                if (i != eu8Var.X1) {
                    if (i >= eu8Var.Y1 && i < eu8Var.Z1) {
                        return eu8Var.V0();
                    }
                    if (i >= eu8Var.a2 && i < eu8Var.b2) {
                        return 1;
                    }
                    if (i == eu8Var.c2) {
                        return 2;
                    }
                    if (i == eu8Var.d2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == eu8Var.e2) {
                        return 5;
                    }
                }
                return 0;
            case 8:
                x4a x4aVar = (x4a) obj;
                if (i == x4aVar.s || i == x4aVar.y) {
                    return 0;
                }
                ab7 E = E(i);
                return (E == null || !E.K3()) ? 1 : 2;
        }
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        TextView textView;
        byte b;
        String l;
        boolean z;
        j5a j5aVar;
        byte b2 = this.c;
        fy7 fy7Var = null;
        Object obj = this.d;
        switch (b2) {
            case 0:
            case 1:
                break;
            case 2:
                jc4 jc4Var = (jc4) obj;
                ArrayList arrayList = jc4Var.d;
                if (((hc4) arrayList.get(i)).a == 1) {
                    ic4 ic4Var = (ic4) eh9Var.a;
                    ic4Var.c.setColorFilter(new PorterDuffColorFilter(jc4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    ic4Var.c.setImageDrawable(jc4Var.getContext().getDrawable(((hc4) arrayList.get(i)).b));
                    ic4Var.a.setText(((hc4) arrayList.get(i)).c);
                    ic4Var.b.setText(((hc4) arrayList.get(i)).d);
                    break;
                }
                break;
            case 3:
                ((ql4) eh9Var).v.setData((pl4) ((rl4) obj).g3.get(i));
                break;
            case 4:
                y05 y05Var = (y05) obj;
                HashSet hashSet = y05Var.p1;
                int i2 = eh9Var.f;
                View view = eh9Var.a;
                if (i2 != 2) {
                    if (i != 0) {
                        u05 u05Var = (u05) y05Var.j1.get(i - 1);
                        v05 v05Var = (v05) view;
                        mf0 mf0Var = v05Var.b;
                        TextView textView2 = v05Var.f;
                        TextView textView3 = v05Var.e;
                        q05 q05Var = v05Var.a;
                        y05 y05Var2 = v05Var.h;
                        HashSet hashSet2 = y05Var2.k1;
                        byte b3 = y05Var2.h1;
                        q05Var.setChecked(hashSet2.contains(Long.valueOf(u05Var.a)));
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = u05Var.e;
                        x05 x05Var = v05Var.c;
                        if (stargiftattributebackdrop != null) {
                            x05Var.setVisibility(0);
                            mf0Var.setVisibility(8);
                            x05Var.c = u05Var.e;
                            x05Var.a.setShader(null);
                            x05Var.invalidate();
                            textView = textView3;
                        } else {
                            x05Var.setVisibility(8);
                            mf0Var.setVisibility(0);
                            TLRPC.Document document = u05Var.d;
                            if (document != null) {
                                textView = textView3;
                                mf0Var.k(st5.b(document), "56_56_firstframe", st5.c(wf4.x(document.thumbs, bm.M(56.0f), false, null, false), document), "56_56", ks3.f(document, cyb.U6, 0.3f, null), document);
                            } else {
                                textView = textView3;
                                mf0Var.c();
                            }
                        }
                        String str = u05Var.b;
                        if (str == null) {
                            str = "";
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                        if (u05Var.c < 0 || b3 == 0) {
                            b = b3;
                        } else {
                            b = b3;
                            if (b != 2) {
                                spannableStringBuilder.append((CharSequence) " ");
                                int length = spannableStringBuilder.length();
                                spannableStringBuilder.append((CharSequence) Integer.toString(u05Var.c));
                                spannableStringBuilder.setSpan(new dic(bm.o()), length, spannableStringBuilder.length(), 33);
                            }
                        }
                        v05Var.d.setText(spannableStringBuilder);
                        if (b == 0 && u05Var.j) {
                            textView.setVisibility(0);
                            textView.setText(hi6.M0(2131750043, null).toUpperCase());
                            textView.setTypeface(bm.o());
                            textView.setTextColor(cyb.u0(cyb.Bi, y05Var2.H0));
                            textView.setBackground(cyb.Y(bm.M(4.4f), cyb.u0(cyb.xi, y05Var2.H0)));
                            textView.setTranslationY(bm.M(1.0f));
                        } else if (b != 1 || TextUtils.isEmpty(u05Var.f)) {
                            textView.setVisibility(8);
                        } else {
                            textView.setTypeface(null);
                            textView.setTranslationY(0.0f);
                            textView.setVisibility(0);
                            textView.setText(u05Var.f);
                            Integer num = u05Var.g;
                            int intValue = num != null ? num.intValue() : cyb.u0(cyb.C6, y05Var2.H0);
                            textView.setTextColor(intValue);
                            textView.setBackground(cyb.Y(bm.M(7.0f), cyb.p1(u05Var.g != null ? 0.15f : 0.13f, intValue)));
                        }
                        if (y05Var2.B0()) {
                            textView2.setVisibility(0);
                            double d = u05Var.h;
                            if (d >= 0.0d) {
                                if (d >= 100.0d) {
                                    l = hi6.E(Math.round(d), ',');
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
                        if (y05Var.B0() && u05Var.h < 0.0d && y05Var.l1 != null && !hashSet.contains(Long.valueOf(u05Var.a))) {
                            hashSet.add(Long.valueOf(u05Var.a));
                            xp1 xp1Var = y05Var.l1;
                            hm9 hm9Var = (hm9) xp1Var.c;
                            boolean[] zArr = (boolean[]) xp1Var.d;
                            y05 y05Var3 = (y05) xp1Var.e;
                            long j = xp1Var.b;
                            HashMap hashMap = (HashMap) xp1Var.f;
                            hm9Var.getClass();
                            if (!zArr[0]) {
                                y05Var3.p1.remove(Long.valueOf(u05Var.a));
                                break;
                            } else {
                                TL_stars.getResaleStarGifts getresalestargifts = new TL_stars.getResaleStarGifts();
                                getresalestargifts.gift_id = j;
                                getresalestargifts.offset = "";
                                getresalestargifts.limit = 1;
                                getresalestargifts.sort_by_price = true;
                                hm9Var.d.x(getresalestargifts);
                                getresalestargifts.flags |= 8;
                                TL_stars.starGiftAttributeIdModel stargiftattributeidmodel = new TL_stars.starGiftAttributeIdModel();
                                stargiftattributeidmodel.document_id = u05Var.a;
                                getresalestargifts.attributes.add(stargiftattributeidmodel);
                                hm9Var.L.add(Integer.valueOf(hm9Var.getConnectionsManager().sendRequest(getresalestargifts, new hw8(hashMap, u05Var, y05Var3, (byte) 7))));
                                break;
                            }
                        }
                    } else {
                        w05 w05Var = (w05) view;
                        q05 q05Var2 = w05Var.a;
                        y05 y05Var4 = w05Var.c;
                        Object obj2 = y05.N1;
                        q05Var2.setChecked(y05Var4.y0());
                        break;
                    }
                } else {
                    view.requestLayout();
                    break;
                }
                break;
            case 5:
                lc7 lc7Var = (lc7) obj;
                ((kc7) eh9Var.a).a((TLObject) lc7Var.c.get(i), ((Integer) lc7Var.b.get(i)).intValue(), false);
                break;
            case 6:
                hy7 hy7Var = (hy7) obj;
                yxb yxbVar = hy7Var.f;
                int i3 = eh9Var.f;
                View view2 = eh9Var.a;
                if (i3 == 0) {
                    gy7 gy7Var = (gy7) view2;
                    int i4 = hy7Var.E;
                    if (i >= i4 && i < hy7Var.F) {
                        fy7Var = (fy7) hy7Var.b.get(i - i4);
                    }
                    int i5 = hy7Var.n;
                    if (i >= i5 && i < hy7Var.r) {
                        fy7Var = (fy7) hy7Var.a.get(i - i5);
                    }
                    if (fy7Var != null) {
                        boolean z2 = gy7Var.e == fy7Var;
                        boolean z3 = fy7Var == hy7Var.H;
                        boolean z4 = hy7Var.J.get(fy7Var.c) != null;
                        gy7Var.e = fy7Var;
                        gy7Var.a.setText(fy7Var.f);
                        gy7Var.d = i != hy7Var.F - 1;
                        gy7Var.b.a(z3, z2);
                        gy7Var.c.a(z4, z2);
                        break;
                    }
                } else if (i3 == 1) {
                    vl5 vl5Var = (vl5) view2;
                    if (i != 0) {
                        if (i == hy7Var.y) {
                            vl5Var.setText(hi6.M0(2131743845, null));
                            break;
                        }
                    } else {
                        vl5Var.setText(hi6.M0(2131743767, null));
                        break;
                    }
                } else if (i3 == 2) {
                    y43 y43Var = (y43) view2;
                    Drawable drawable = y43Var.getContext().getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable2 = y43Var.getContext().getResources().getDrawable(R.drawable.poll_add_plus);
                    int i6 = cyb.H6;
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    ezb.x(y43Var, drawable, i6, yxbVar, mode);
                    ezb.x(y43Var, drawable2, cyb.e7, yxbVar, mode);
                    lp2 lp2Var = new lp2(drawable, drawable2);
                    y43Var.a.l(hi6.M0(2131743361, null), false);
                    y43Var.b.setImageDrawable(lp2Var);
                    y43Var.c = false;
                    break;
                }
                break;
            case 7:
                View view3 = eh9Var.a;
                eu8 eu8Var = (eu8) obj;
                int i7 = eu8Var.a2;
                if (i >= i7 && i < eu8Var.b2) {
                    ((st8) view3).a((nu8) eu8Var.O1.get(i - i7), i != eu8Var.b2 - 1);
                    break;
                } else if (i >= eu8Var.Y1 && i < eu8Var.Z1) {
                    eu8Var.W0(view3);
                    break;
                }
                break;
            case 8:
                x4a x4aVar = (x4a) obj;
                qk4 qk4Var = x4aVar.K;
                int i8 = eh9Var.f;
                View view4 = eh9Var.a;
                if (i8 != 0) {
                    ab7 E = E(i);
                    if (E != null) {
                        boolean z5 = x4aVar.J.u() && i >= x4aVar.w && i < x4aVar.x;
                        if (i8 != 1) {
                            if (i8 == 2) {
                                eoa eoaVar = (eoa) view4;
                                int f1 = eoaVar.getMessage() == null ? 0 : eoaVar.getMessage().f1();
                                eoaVar.f(E, true);
                                int f12 = eoaVar.getMessage().f1();
                                qk4Var.a = ab7.B0(eoaVar.getMessage().k);
                                qk4Var.b = f12;
                                eoaVar.e(x4aVar.J.b(qk4Var), f1 == E.f1());
                                z = f1 == E.f1();
                                if (eoaVar.e0 != z5) {
                                    eoaVar.e0 = z5;
                                    if (!z) {
                                        eoaVar.f0 = z5 ? 1.0f : 0.0f;
                                    }
                                    eoaVar.invalidate();
                                    break;
                                }
                            }
                        } else {
                            u4a u4aVar = (u4a) view4;
                            ezb.h(cyb.X5, null, u4aVar);
                            ioa ioaVar = u4aVar.a;
                            int f13 = ioaVar.getMessage() == null ? 0 : ioaVar.getMessage().f1();
                            ioaVar.c(E, true);
                            int f14 = ioaVar.getMessage().f1();
                            qk4Var.a = ab7.B0(ioaVar.getMessage().k);
                            qk4Var.b = f14;
                            ioaVar.b(x4aVar.J.b(qk4Var), f13 == E.f1());
                            z = f13 == E.f1();
                            if (ioaVar.P != z5) {
                                ioaVar.P = z5;
                                if (!z) {
                                    ioaVar.Q = z5 ? 1.0f : 0.0f;
                                }
                                ioaVar.invalidate();
                                break;
                            }
                        }
                    }
                } else {
                    ub5 ub5Var = (ub5) view4;
                    if (i != x4aVar.s) {
                        if (i == x4aVar.y) {
                            ub5Var.b(hi6.M0(2131746004, null), hi6.M0(2131745129, null), new pu8(this, (byte) 18));
                            break;
                        }
                    } else {
                        String M0 = hi6.M0(2131751303, null);
                        boolean equals = ub5Var.getText().equals(M0);
                        boolean z6 = x4aVar.I;
                        if (!equals) {
                            ub5Var.b(M0, z6 ? hi6.M0(2131747075, null) : hi6.M0(2131745692, null), new w4a(this));
                            break;
                        } else {
                            String M02 = z6 ? hi6.M0(2131747075, null) : hi6.M0(2131745692, null);
                            boolean z7 = x4aVar.I;
                            mj mjVar = ub5Var.b;
                            mjVar.c(M02, true, z7);
                            mjVar.setVisibility(0);
                            break;
                        }
                    }
                }
                break;
            case 9:
                View view5 = eh9Var.a;
                l5a l5aVar = (l5a) obj;
                ArrayList arrayList2 = l5aVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    i5a i5aVar = (i5a) arrayList2.get(i);
                    k5a k5aVar = (k5a) view5;
                    xd9 xd9Var = k5aVar.d;
                    boolean z8 = xd9Var == null || !xd9Var.equals(i5aVar.a);
                    if (z8) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = i5aVar.a.g();
                        tL_reactionCount.count = i5aVar.b;
                        l5a l5aVar2 = k5aVar.s;
                        j5a j5aVar2 = new j5a(k5aVar, l5aVar2.a, k5aVar, tL_reactionCount, l5aVar2.c);
                        k5aVar.a = j5aVar2;
                        j5aVar2.E.d(bm.M(29.0f), bm.M(100.0f));
                        j5aVar = k5aVar.a;
                        j5aVar.p = true;
                        j5aVar.R = true;
                    } else {
                        j5aVar = k5aVar.a;
                        j5aVar.v = i5aVar.b;
                    }
                    k5aVar.d = i5aVar.a;
                    if (!z8) {
                        j5aVar.e = j5aVar.z;
                    }
                    j5aVar.z = bm.M(44.33f);
                    k5aVar.a.t = !TextUtils.isEmpty(i5aVar.c);
                    j5a j5aVar3 = k5aVar.a;
                    boolean z9 = j5aVar3.t;
                    io ioVar = j5aVar3.F;
                    if (z9) {
                        ioVar.t(qy3.m(i5aVar.c, ioVar.a.getFontMetricsInt(), false, null, 0), !z8, true);
                    } else if (ioVar != null) {
                        ioVar.t("", !z8, true);
                    }
                    k5aVar.a.getClass();
                    k5aVar.a.E.c(i5aVar.b, !z8);
                    j5a j5aVar4 = k5aVar.a;
                    if (j5aVar4.E != null && (j5aVar4.v > 0 || j5aVar4.t)) {
                        float f = j5aVar4.z;
                        float M = bm.M(k5aVar.a.t ? 4.0f : 0.0f) + ((int) Math.ceil(r4.l));
                        j5a j5aVar5 = k5aVar.a;
                        j5aVar4.z = (int) (M + j5aVar5.F.d + f);
                        j5aVar4 = j5aVar5;
                    }
                    if (z8) {
                        j5aVar4.e = j5aVar4.z;
                    }
                    j5aVar4.A = bm.M(28.0f);
                    j5a j5aVar6 = k5aVar.a;
                    j5aVar6.o = k5aVar.e;
                    if (k5aVar.r) {
                        j5aVar6.a();
                    }
                    if (!z8) {
                        k5aVar.requestLayout();
                    }
                    ((k5a) view5).a(i5aVar.a.h == l5aVar.h, false);
                    break;
                }
                break;
            case 10:
                int[] iArr = ((s4b) obj).N2;
                int length2 = (iArr.length - 1) - i;
                xy0 xy0Var = (xy0) eh9Var.a;
                int i9 = iArr[length2];
                if (xy0Var.a != i9) {
                    xy0Var.a = i9;
                    xy0Var.requestLayout();
                    break;
                }
                break;
            case 11:
                qac qacVar = (qac) eh9Var.a;
                pac pacVar = (pac) ((sac) obj).U.get(i);
                sac sacVar = qacVar.s;
                mf0 mf0Var2 = qacVar.a;
                pac pacVar2 = qacVar.e;
                z = pacVar2 != null && pacVar2.a == pacVar.a && Objects.equals(pacVar2.b, pacVar.b);
                if (sacVar.a0 >= 1.0f && sacVar.k0 == null) {
                    qacVar.setScaleX(1.0f);
                    qacVar.setScaleY(1.0f);
                    qacVar.setAlpha(1.0f);
                }
                qacVar.e = pacVar;
                if (!z) {
                    mf0Var2.setAnimatedEmojiDrawable(null);
                    qacVar.h = null;
                    qacVar.n = 0;
                    if (pacVar.a != 0) {
                        qacVar.f = null;
                        mf0Var2.setVisibility(0);
                        qm qmVar = new qm(3, sacVar.a, pacVar.a);
                        qacVar.h = qmVar;
                        mf0Var2.setAnimatedEmojiDrawable(qmVar);
                    } else {
                        qacVar.f = hi6.M0(pacVar.b.booleanValue() ? 2131743549 : 2131743548, null);
                        mf0Var2.setVisibility(8);
                    }
                    qacVar.setContentDescription(qacVar.f);
                }
                qacVar.a(z);
                qacVar.requestLayout();
                qacVar.invalidate();
                break;
            default:
                ((y6d) eh9Var.a).a = WallpapersListActivity.j0[i];
                break;
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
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
                return new nf9(((yy0) obj).O1);
            case 1:
                yh3 yh3Var = (yh3) obj;
                if (i == 0) {
                    view = yh3Var.U1;
                } else if (i == 2) {
                    View view5 = yh3Var.V1;
                    qg9 qg9Var = new qg9(-1, -2);
                    int i2 = yh3Var.s0;
                    ((ViewGroup.MarginLayoutParams) qg9Var).leftMargin = i2;
                    ((ViewGroup.MarginLayoutParams) qg9Var).rightMargin = i2;
                    view5.setLayoutParams(qg9Var);
                    view = view5;
                } else {
                    mvb mvbVar = new mvb(viewGroup.getContext());
                    mvbVar.setFixedSize(12);
                    int i3 = cyb.U6;
                    ColorDrawable colorDrawable = new ColorDrawable(cyb.v0(null, i3, false));
                    ezb.x(mvbVar, colorDrawable, i3, null, PorterDuff.Mode.SRC_IN);
                    lp2 lp2Var = new lp2(colorDrawable, cyb.W0(viewGroup.getContext(), R.drawable.greydivider_bottom, cyb.V6));
                    lp2Var.x = true;
                    mvbVar.setBackgroundDrawable(lp2Var);
                    view = mvbVar;
                }
                return new nf9(view);
            case 2:
                jc4 jc4Var = (jc4) obj;
                yxb yxbVar = jc4Var.a;
                if (i == 0) {
                    view2 = new gc4(jc4Var, jc4Var.getContext());
                } else if (i == 2) {
                    view2 = new xn4(jc4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = jc4Var.getContext();
                    ic4 ic4Var = new ic4(context);
                    ImageView imageView = new ImageView(context);
                    ic4Var.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    ic4Var.addView(imageView, h3f.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    ic4Var.a = textView;
                    textView.setTypeface(bm.o());
                    ezb.X(textView, cyb.A6, yxbVar);
                    textView.setTextSize(1, 14.0f);
                    ic4Var.addView(textView, h3f.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    ic4Var.b = textView2;
                    ezb.X(textView2, cyb.s6, yxbVar);
                    textView2.setTextSize(1, 14.0f);
                    ic4Var.addView(textView2, h3f.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view2 = ic4Var;
                }
                return d37.h(view2, view2, -1, -2);
            case 3:
                ol4 ol4Var = new ol4(viewGroup.getContext(), ((rl4) obj).o2);
                ql4 ql4Var = new ql4(ol4Var);
                ql4Var.v = ol4Var;
                ol4Var.setLayoutParams(new qg9(-2, bm.M(30.0f)));
                return ql4Var;
            case 4:
                y05 y05Var = (y05) obj;
                if (i == 2) {
                    t05 t05Var = new t05(y05Var, viewGroup.getContext());
                    t05Var.setLayoutParams(new qg9(-1, -2));
                    return new nf9(t05Var);
                }
                View w05Var = i == 0 ? new w05(y05Var, viewGroup.getContext()) : new v05(y05Var, viewGroup.getContext());
                w05Var.setLayoutParams(new qg9(-1, bm.M(44.0f)));
                return new nf9(w05Var);
            case 5:
                kc7 kc7Var = new kc7(viewGroup.getContext());
                kc7Var.setLayoutParams(new qg9(-1, bm.M(50.0f)));
                return new nf9(kc7Var);
            case 6:
                yxb yxbVar2 = ((hy7) obj).f;
                Context context2 = viewGroup.getContext();
                if (i == 0) {
                    gy7 gy7Var = new gy7(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    gy7Var.b = radioButton;
                    radioButton.setSize(bm.M(20.0f));
                    ezb.O(radioButton, cyb.a7, cyb.b7, yxbVar2);
                    boolean z = hi6.a0;
                    gy7Var.addView(radioButton, h3f.d(22, 22.0f, (z ? 5 : 3) | 16, z ? 0 : 20, 0.0f, z ? (byte) 20 : (byte) 0, 0.0f));
                    yi2 yi2Var = new yi2(24, yxbVar2, context2);
                    gy7Var.c = yi2Var;
                    int i4 = cyb.X5;
                    yi2Var.b(-1, i4, cyb.e7);
                    yi2Var.setDrawUnchecked(false);
                    yi2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = hi6.a0;
                    gy7Var.addView(yi2Var, h3f.d(26, 26.0f, (z2 ? 5 : 3) | 16, z2 ? 0 : 18, 0.0f, z2 ? 18 : 0, 0.0f));
                    yi2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    gy7Var.a = textView3;
                    ezb.X(textView3, cyb.A6, yxbVar2);
                    ct8.x(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity((hi6.a0 ? 5 : 3) | 16);
                    boolean z3 = hi6.a0;
                    gy7Var.addView(textView3, h3f.d(-2, -2.0f, (z3 ? (byte) 5 : (byte) 3) | 16, z3 ? 23 : 61, 0.0f, z3 ? 61 : 23, 0.0f));
                    ezb.h(i4, yxbVar2, gy7Var);
                    view3 = gy7Var;
                } else if (i == 2) {
                    y43 y43Var = new y43(70, yxbVar2, context2);
                    y43Var.d = (byte) 61;
                    ezb.h(cyb.X5, yxbVar2, y43Var);
                    view3 = y43Var;
                } else if (i != 3) {
                    vl5 vl5Var = new vl5(context2, yxbVar2);
                    ezb.h(cyb.X5, yxbVar2, vl5Var);
                    view3 = vl5Var;
                } else {
                    view3 = new zla(context2, (ps9) null);
                }
                return d37.h(view3, view3, -1, -2);
            case 7:
                Context context3 = viewGroup.getContext();
                eu8 eu8Var = (eu8) obj;
                View X0 = eu8Var.X0(context3, i);
                if (X0 != null) {
                    return d37.h(X0, X0, -1, -2);
                }
                if (i == 0) {
                    qyb qybVar = new qyb((byte) 9, context3, this);
                    eu8Var.j2 = qybVar;
                    qybVar.setOrientation(1);
                    View view6 = eu8Var.s2;
                    if (view6 == null) {
                        eu8Var.i2 = new fc4(context3, b3, b4, r8);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i5 = cyb.vk;
                        canvas.drawColor(hp2.f(0.5f, cyb.u0(i5, eu8Var.H0), cyb.u0(cyb.b5, eu8Var.H0)));
                        eu8Var.i2.setBackgroundBitmap(createBitmap);
                        ww4 ww4Var = eu8Var.i2.b;
                        ww4Var.z = i5;
                        ww4Var.A = cyb.uk;
                        ww4Var.b();
                        qybVar.addView(eu8Var.i2, h3f.r(rv7.p2, rv7.p2, 1));
                    } else {
                        if (view6.getParent() != null) {
                            ((ViewGroup) eu8Var.s2.getParent()).removeView(eu8Var.s2);
                        }
                        eu8Var.U0(qybVar);
                    }
                    if (eu8Var.E2 == null) {
                        FrameLayout frameLayout2 = new FrameLayout(context3);
                        eu8Var.E2 = frameLayout2;
                        frameLayout2.setClipChildren(false);
                        Integer num = eu8Var.l2;
                        new PorterDuffColorFilter(num == null ? cyb.u0(cyb.p6, eu8Var.H0) : num.intValue(), PorterDuff.Mode.SRC_IN);
                        eu8Var.F2 = new fd6[2];
                        int i6 = 0;
                        while (i6 < 2) {
                            eu8Var.F2[i6] = new k31(context3, eu8Var.H0, (byte) 5);
                            eu8Var.F2[i6].setVisibility(i6 == 0 ? 0 : 8);
                            eu8Var.F2[i6].setTextSize(1, 16.0f);
                            eu8Var.F2[i6].setTypeface(bm.o());
                            eu8Var.F2[i6].setGravity(1);
                            ezb.X(eu8Var.F2[i6], cyb.A6, eu8Var.H0);
                            ezb.G(eu8Var.F2[i6], cyb.D6, eu8Var.H0);
                            eu8Var.E2.addView(eu8Var.F2[i6], h3f.c(-2.0f, -1));
                            i6++;
                        }
                    }
                    if (eu8Var.E2.getParent() != null) {
                        ((ViewGroup) eu8Var.E2.getParent()).removeView(eu8Var.E2);
                    }
                    qybVar.addView(eu8Var.E2, h3f.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (eu8Var.G2 == null) {
                        fd6 fd6Var = new fd6(eu8Var.getContext(), eu8Var.H0);
                        eu8Var.G2 = fd6Var;
                        fd6Var.setTextSize(1, 14.0f);
                        eu8Var.G2.setGravity(1);
                        ezb.X(eu8Var.G2, cyb.A6, eu8Var.H0);
                        ezb.G(eu8Var.G2, cyb.D6, eu8Var.H0);
                    }
                    if (eu8Var.G2.getParent() != null) {
                        ((ViewGroup) eu8Var.G2.getParent()).removeView(eu8Var.G2);
                    }
                    qybVar.addView(eu8Var.G2, h3f.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    eu8Var.Z0(false);
                    eu8Var.h2 = new yb(context3, b2);
                    s86 s86Var = new s86((byte) 14, context3, this);
                    s86Var.setClipChildren(false);
                    s86Var.addView(eu8Var.h2);
                    s86Var.addView(qybVar);
                    fc4 fc4Var = eu8Var.i2;
                    view4 = s86Var;
                    if (fc4Var != null) {
                        fc4Var.setStarParticlesView(eu8Var.h2);
                        view4 = s86Var;
                    }
                } else if (i == 2) {
                    int i7 = cyb.U6;
                    zla zlaVar = new zla(context3, cyb.u0(i7, eu8Var.H0), 0);
                    ezb.h(i7, eu8Var.H0, zlaVar);
                    view4 = zlaVar;
                } else if (i == 3) {
                    view4 = new n82(context3, r6);
                } else if (i == 4) {
                    view4 = new u1(context3, (byte) 0);
                } else if (i != 5) {
                    view4 = new du8(this, context3, eu8Var.H0);
                } else {
                    lvb lvbVar = new lvb(context3, eu8Var.H0);
                    lvbVar.setBackground(true);
                    String M0 = hi6.M0(2131749418, "GiftPremiumPrivacyPolicyAndTerms");
                    int i8 = cyb.Rc;
                    lvbVar.setText(bm.J2(bm.Q2(M0, i8, 0, new Runnable(this) { // from class: cu8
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
                                    v11.u(((eu8) wy0Var.d).k2.getParentActivity(), hi6.M0(2131743752, null));
                                    break;
                                default:
                                    v11.u(((eu8) wy0Var.d).k2.getParentActivity(), hi6.M0(2131746425, null));
                                    break;
                            }
                        }
                    }, null), bm.Q2(hi6.M0(2131749419, "GiftPremiumPrivacyPolicy"), i8, 0, new Runnable(this) { // from class: cu8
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
                                    v11.u(((eu8) wy0Var.d).k2.getParentActivity(), hi6.M0(2131743752, null));
                                    break;
                                default:
                                    v11.u(((eu8) wy0Var.d).k2.getParentActivity(), hi6.M0(2131746425, null));
                                    break;
                            }
                        }
                    }, null), "%1$s"));
                    view4 = lvbVar;
                }
                view4.setLayoutParams(new qg9(-1, -2));
                eu8Var.T0(i, view4);
                return new nf9(view4);
            case 8:
                if (i == 0) {
                    frameLayout = new ub5(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context4 = viewGroup.getContext();
                    u4a u4aVar = new u4a(context4);
                    ioa ioaVar = new ioa(2, null, context4);
                    u4aVar.a = ioaVar;
                    ioaVar.r.setVisibility(8);
                    u4aVar.addView(ioaVar);
                    frameLayout = u4aVar;
                } else {
                    frameLayout = new v4a(0, null, viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new qg9(-1, -2));
                return new nf9(frameLayout);
            case 9:
                l5a l5aVar = (l5a) obj;
                return new nf9(new k5a(l5aVar, l5aVar.getContext()));
            case 10:
                xy0 xy0Var = new xy0(((s4b) obj).getContext());
                xy0Var.a = 0;
                return new nf9(xy0Var);
            case 11:
                qac qacVar = new qac((sac) obj, viewGroup.getContext());
                qacVar.setLayoutParams(new qg9(-2, -1));
                return new nf9(qacVar);
            default:
                c7d c7dVar = (c7d) obj;
                return new nf9(new y6d(c7dVar.F, c7dVar.c));
        }
    }

    @Override // ig9
    public final void y(eh9 eh9Var) {
        switch (this.c) {
            case 9:
                l5a l5aVar = (l5a) this.d;
                ArrayList arrayList = l5aVar.r;
                int b = eh9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    ((k5a) eh9Var.a).a(((i5a) arrayList.get(b)).a.h == l5aVar.h, false);
                    break;
                }
                break;
        }
    }

    private final void F(eh9 eh9Var, int i) {
    }

    private final void G(eh9 eh9Var, int i) {
    }
}
