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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wy0 extends zf9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ wy0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // zf9
    public final boolean D(bh9 bh9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
                return true;
            case 4:
                int i = bh9Var.f;
                return i == 1 || (i == 0 && ((w05) this.d).n1 == Integer.MAX_VALUE);
            case 5:
                return true;
            case 6:
                int i2 = bh9Var.f;
                return i2 == 0 || i2 == 2;
            case 7:
                return bh9Var.f == 1;
            case 8:
                int i3 = bh9Var.f;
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

    public final xa7 E(int i) {
        u4a u4aVar = (u4a) this.d;
        int i2 = u4aVar.w;
        if (i >= i2 && i < u4aVar.x) {
            return (xa7) u4aVar.e.get(i - i2);
        }
        int i3 = u4aVar.E;
        if (i < i3 || i >= u4aVar.F) {
            return null;
        }
        return (xa7) u4aVar.f.get(i - i3);
    }

    public final void H(int i, int i2) {
        int[] iArr = ((p4b) this.d).N2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    @Override // fg9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return 1;
            case 1:
                return !((yh3) obj).X1.h() ? 3 : 1;
            case 2:
                return ((hc4) obj).d.size();
            case 3:
                return ((pl4) obj).g3.size();
            case 4:
                ArrayList arrayList = ((w05) obj).j1;
                return (arrayList.isEmpty() ? 0 : arrayList.size() + 1) + 1;
            case 5:
                return ((hc7) obj).c.size();
            case 6:
                return ((ey7) obj).h;
            case 7:
                return ((bu8) obj).W1;
            case 8:
                return ((u4a) obj).r;
            case 9:
                return ((i5a) obj).r.size();
            case 10:
                return ((p4b) obj).N2.length;
            case 11:
                return ((lac) obj).U.size();
            default:
                return 12;
        }
    }

    @Override // fg9
    public final long c(int i) {
        cy7 cy7Var;
        switch (this.c) {
            case 6:
                ey7 ey7Var = (ey7) this.d;
                int i2 = ey7Var.E;
                if (i < i2 || i >= ey7Var.F) {
                    int i3 = ey7Var.n;
                    cy7Var = (i < i3 || i >= ey7Var.r) ? null : (cy7) ey7Var.a.get(i - i3);
                } else {
                    cy7Var = (cy7) ey7Var.b.get(i - i2);
                }
                if (cy7Var != null) {
                    return cy7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == ey7Var.y) {
                    return 2L;
                }
                if (i == ey7Var.s) {
                    return 3L;
                }
                if (i == ey7Var.w) {
                    return 4L;
                }
                if (i == ey7Var.x) {
                    return 5L;
                }
                throw new RuntimeException();
            default:
                return super.c(i);
        }
    }

    @Override // fg9
    public final int d(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
            case 1:
                return i;
            case 2:
                return ((fc4) ((hc4) obj).d.get(i)).a;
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
                ey7 ey7Var = (ey7) obj;
                if (i < ey7Var.E || i >= ey7Var.F) {
                    if (i == 0 || i == ey7Var.y) {
                        return 1;
                    }
                    if (i == ey7Var.s) {
                        return 2;
                    }
                    if (i == ey7Var.w || i == ey7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 7:
                bu8 bu8Var = (bu8) obj;
                if (i != bu8Var.X1) {
                    if (i >= bu8Var.Y1 && i < bu8Var.Z1) {
                        return bu8Var.V0();
                    }
                    if (i >= bu8Var.a2 && i < bu8Var.b2) {
                        return 1;
                    }
                    if (i == bu8Var.c2) {
                        return 2;
                    }
                    if (i == bu8Var.d2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == bu8Var.e2) {
                        return 5;
                    }
                }
                return 0;
            case 8:
                u4a u4aVar = (u4a) obj;
                if (i == u4aVar.s || i == u4aVar.y) {
                    return 0;
                }
                xa7 E = E(i);
                return (E == null || !E.K3()) ? 1 : 2;
        }
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        TextView textView;
        byte b;
        String l;
        boolean z;
        g5a g5aVar;
        byte b2 = this.c;
        cy7 cy7Var = null;
        Object obj = this.d;
        switch (b2) {
            case 0:
            case 1:
                break;
            case 2:
                hc4 hc4Var = (hc4) obj;
                ArrayList arrayList = hc4Var.d;
                if (((fc4) arrayList.get(i)).a == 1) {
                    gc4 gc4Var = (gc4) bh9Var.a;
                    gc4Var.c.setColorFilter(new PorterDuffColorFilter(hc4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    gc4Var.c.setImageDrawable(hc4Var.getContext().getDrawable(((fc4) arrayList.get(i)).b));
                    gc4Var.a.setText(((fc4) arrayList.get(i)).c);
                    gc4Var.b.setText(((fc4) arrayList.get(i)).d);
                    break;
                }
                break;
            case 3:
                ((ol4) bh9Var).v.setData((nl4) ((pl4) obj).g3.get(i));
                break;
            case 4:
                w05 w05Var = (w05) obj;
                HashSet hashSet = w05Var.p1;
                int i2 = bh9Var.f;
                View view = bh9Var.a;
                if (i2 != 2) {
                    if (i != 0) {
                        s05 s05Var = (s05) w05Var.j1.get(i - 1);
                        t05 t05Var = (t05) view;
                        mf0 mf0Var = t05Var.b;
                        TextView textView2 = t05Var.f;
                        TextView textView3 = t05Var.e;
                        o05 o05Var = t05Var.a;
                        w05 w05Var2 = t05Var.h;
                        HashSet hashSet2 = w05Var2.k1;
                        byte b3 = w05Var2.h1;
                        o05Var.setChecked(hashSet2.contains(Long.valueOf(s05Var.a)));
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = s05Var.e;
                        v05 v05Var = t05Var.c;
                        if (stargiftattributebackdrop != null) {
                            v05Var.setVisibility(0);
                            mf0Var.setVisibility(8);
                            v05Var.c = s05Var.e;
                            v05Var.a.setShader(null);
                            v05Var.invalidate();
                            textView = textView3;
                        } else {
                            v05Var.setVisibility(8);
                            mf0Var.setVisibility(0);
                            TLRPC.Document document = s05Var.d;
                            if (document != null) {
                                textView = textView3;
                                mf0Var.k(qt5.b(document), "56_56_firstframe", qt5.c(uf4.x(document.thumbs, bm.M(56.0f), false, null, false), document), "56_56", is3.f(document, vxb.U6, 0.3f, null), document);
                            } else {
                                textView = textView3;
                                mf0Var.c();
                            }
                        }
                        String str = s05Var.b;
                        if (str == null) {
                            str = "";
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                        if (s05Var.c < 0 || b3 == 0) {
                            b = b3;
                        } else {
                            b = b3;
                            if (b != 2) {
                                spannableStringBuilder.append((CharSequence) " ");
                                int length = spannableStringBuilder.length();
                                spannableStringBuilder.append((CharSequence) Integer.toString(s05Var.c));
                                spannableStringBuilder.setSpan(new whc(bm.o()), length, spannableStringBuilder.length(), 33);
                            }
                        }
                        t05Var.d.setText(spannableStringBuilder);
                        if (b == 0 && s05Var.j) {
                            textView.setVisibility(0);
                            textView.setText(fi6.M0(2131750043, null).toUpperCase());
                            textView.setTypeface(bm.o());
                            textView.setTextColor(vxb.u0(vxb.Bi, w05Var2.H0));
                            textView.setBackground(vxb.Y(bm.M(4.4f), vxb.u0(vxb.xi, w05Var2.H0)));
                            textView.setTranslationY(bm.M(1.0f));
                        } else if (b != 1 || TextUtils.isEmpty(s05Var.f)) {
                            textView.setVisibility(8);
                        } else {
                            textView.setTypeface(null);
                            textView.setTranslationY(0.0f);
                            textView.setVisibility(0);
                            textView.setText(s05Var.f);
                            Integer num = s05Var.g;
                            int intValue = num != null ? num.intValue() : vxb.u0(vxb.C6, w05Var2.H0);
                            textView.setTextColor(intValue);
                            textView.setBackground(vxb.Y(bm.M(7.0f), vxb.p1(s05Var.g != null ? 0.15f : 0.13f, intValue)));
                        }
                        if (w05Var2.B0()) {
                            textView2.setVisibility(0);
                            double d = s05Var.h;
                            if (d >= 0.0d) {
                                if (d >= 100.0d) {
                                    l = fi6.E(Math.round(d), ',');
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
                        if (w05Var.B0() && s05Var.h < 0.0d && w05Var.l1 != null && !hashSet.contains(Long.valueOf(s05Var.a))) {
                            hashSet.add(Long.valueOf(s05Var.a));
                            xp1 xp1Var = w05Var.l1;
                            em9 em9Var = (em9) xp1Var.c;
                            boolean[] zArr = (boolean[]) xp1Var.d;
                            w05 w05Var3 = (w05) xp1Var.e;
                            long j = xp1Var.b;
                            HashMap hashMap = (HashMap) xp1Var.f;
                            em9Var.getClass();
                            if (!zArr[0]) {
                                w05Var3.p1.remove(Long.valueOf(s05Var.a));
                                break;
                            } else {
                                TL_stars.getResaleStarGifts getresalestargifts = new TL_stars.getResaleStarGifts();
                                getresalestargifts.gift_id = j;
                                getresalestargifts.offset = "";
                                getresalestargifts.limit = 1;
                                getresalestargifts.sort_by_price = true;
                                em9Var.d.x(getresalestargifts);
                                getresalestargifts.flags |= 8;
                                TL_stars.starGiftAttributeIdModel stargiftattributeidmodel = new TL_stars.starGiftAttributeIdModel();
                                stargiftattributeidmodel.document_id = s05Var.a;
                                getresalestargifts.attributes.add(stargiftattributeidmodel);
                                em9Var.L.add(Integer.valueOf(em9Var.getConnectionsManager().sendRequest(getresalestargifts, new ew8(hashMap, s05Var, w05Var3, (byte) 7))));
                                break;
                            }
                        }
                    } else {
                        u05 u05Var = (u05) view;
                        o05 o05Var2 = u05Var.a;
                        w05 w05Var4 = u05Var.c;
                        Object obj2 = w05.N1;
                        o05Var2.setChecked(w05Var4.y0());
                        break;
                    }
                } else {
                    view.requestLayout();
                    break;
                }
                break;
            case 5:
                hc7 hc7Var = (hc7) obj;
                ((gc7) bh9Var.a).a((TLObject) hc7Var.c.get(i), ((Integer) hc7Var.b.get(i)).intValue(), false);
                break;
            case 6:
                ey7 ey7Var = (ey7) obj;
                rxb rxbVar = ey7Var.f;
                int i3 = bh9Var.f;
                View view2 = bh9Var.a;
                if (i3 == 0) {
                    dy7 dy7Var = (dy7) view2;
                    int i4 = ey7Var.E;
                    if (i >= i4 && i < ey7Var.F) {
                        cy7Var = (cy7) ey7Var.b.get(i - i4);
                    }
                    int i5 = ey7Var.n;
                    if (i >= i5 && i < ey7Var.r) {
                        cy7Var = (cy7) ey7Var.a.get(i - i5);
                    }
                    if (cy7Var != null) {
                        boolean z2 = dy7Var.e == cy7Var;
                        boolean z3 = cy7Var == ey7Var.H;
                        boolean z4 = ey7Var.J.get(cy7Var.c) != null;
                        dy7Var.e = cy7Var;
                        dy7Var.a.setText(cy7Var.f);
                        dy7Var.d = i != ey7Var.F - 1;
                        dy7Var.b.a(z3, z2);
                        dy7Var.c.a(z4, z2);
                        break;
                    }
                } else if (i3 == 1) {
                    tl5 tl5Var = (tl5) view2;
                    if (i != 0) {
                        if (i == ey7Var.y) {
                            tl5Var.setText(fi6.M0(2131743845, null));
                            break;
                        }
                    } else {
                        tl5Var.setText(fi6.M0(2131743767, null));
                        break;
                    }
                } else if (i3 == 2) {
                    y43 y43Var = (y43) view2;
                    Drawable drawable = y43Var.getContext().getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable2 = y43Var.getContext().getResources().getDrawable(R.drawable.poll_add_plus);
                    int i6 = vxb.H6;
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    xyb.x(y43Var, drawable, i6, rxbVar, mode);
                    xyb.x(y43Var, drawable2, vxb.e7, rxbVar, mode);
                    lp2 lp2Var = new lp2(drawable, drawable2);
                    y43Var.a.l(fi6.M0(2131743361, null), false);
                    y43Var.b.setImageDrawable(lp2Var);
                    y43Var.c = false;
                    break;
                }
                break;
            case 7:
                View view3 = bh9Var.a;
                bu8 bu8Var = (bu8) obj;
                int i7 = bu8Var.a2;
                if (i >= i7 && i < bu8Var.b2) {
                    ((pt8) view3).a((ku8) bu8Var.O1.get(i - i7), i != bu8Var.b2 - 1);
                    break;
                } else if (i >= bu8Var.Y1 && i < bu8Var.Z1) {
                    bu8Var.W0(view3);
                    break;
                }
                break;
            case 8:
                u4a u4aVar = (u4a) obj;
                ok4 ok4Var = u4aVar.K;
                int i8 = bh9Var.f;
                View view4 = bh9Var.a;
                if (i8 != 0) {
                    xa7 E = E(i);
                    if (E != null) {
                        boolean z5 = u4aVar.J.u() && i >= u4aVar.w && i < u4aVar.x;
                        if (i8 != 1) {
                            if (i8 == 2) {
                                boa boaVar = (boa) view4;
                                int f1 = boaVar.getMessage() == null ? 0 : boaVar.getMessage().f1();
                                boaVar.f(E, true);
                                int f12 = boaVar.getMessage().f1();
                                ok4Var.a = xa7.B0(boaVar.getMessage().k);
                                ok4Var.b = f12;
                                boaVar.e(u4aVar.J.b(ok4Var), f1 == E.f1());
                                z = f1 == E.f1();
                                if (boaVar.e0 != z5) {
                                    boaVar.e0 = z5;
                                    if (!z) {
                                        boaVar.f0 = z5 ? 1.0f : 0.0f;
                                    }
                                    boaVar.invalidate();
                                    break;
                                }
                            }
                        } else {
                            r4a r4aVar = (r4a) view4;
                            xyb.h(vxb.X5, null, r4aVar);
                            foa foaVar = r4aVar.a;
                            int f13 = foaVar.getMessage() == null ? 0 : foaVar.getMessage().f1();
                            foaVar.c(E, true);
                            int f14 = foaVar.getMessage().f1();
                            ok4Var.a = xa7.B0(foaVar.getMessage().k);
                            ok4Var.b = f14;
                            foaVar.b(u4aVar.J.b(ok4Var), f13 == E.f1());
                            z = f13 == E.f1();
                            if (foaVar.P != z5) {
                                foaVar.P = z5;
                                if (!z) {
                                    foaVar.Q = z5 ? 1.0f : 0.0f;
                                }
                                foaVar.invalidate();
                                break;
                            }
                        }
                    }
                } else {
                    sb5 sb5Var = (sb5) view4;
                    if (i != u4aVar.s) {
                        if (i == u4aVar.y) {
                            sb5Var.b(fi6.M0(2131746004, null), fi6.M0(2131745129, null), new mu8(this, (byte) 18));
                            break;
                        }
                    } else {
                        String M0 = fi6.M0(2131751303, null);
                        boolean equals = sb5Var.getText().equals(M0);
                        boolean z6 = u4aVar.I;
                        if (!equals) {
                            sb5Var.b(M0, z6 ? fi6.M0(2131747075, null) : fi6.M0(2131745692, null), new t4a(this));
                            break;
                        } else {
                            String M02 = z6 ? fi6.M0(2131747075, null) : fi6.M0(2131745692, null);
                            boolean z7 = u4aVar.I;
                            mj mjVar = sb5Var.b;
                            mjVar.c(M02, true, z7);
                            mjVar.setVisibility(0);
                            break;
                        }
                    }
                }
                break;
            case 9:
                View view5 = bh9Var.a;
                i5a i5aVar = (i5a) obj;
                ArrayList arrayList2 = i5aVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    f5a f5aVar = (f5a) arrayList2.get(i);
                    h5a h5aVar = (h5a) view5;
                    ud9 ud9Var = h5aVar.d;
                    boolean z8 = ud9Var == null || !ud9Var.equals(f5aVar.a);
                    if (z8) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = f5aVar.a.g();
                        tL_reactionCount.count = f5aVar.b;
                        i5a i5aVar2 = h5aVar.s;
                        g5a g5aVar2 = new g5a(h5aVar, i5aVar2.a, h5aVar, tL_reactionCount, i5aVar2.c);
                        h5aVar.a = g5aVar2;
                        g5aVar2.E.d(bm.M(29.0f), bm.M(100.0f));
                        g5aVar = h5aVar.a;
                        g5aVar.p = true;
                        g5aVar.R = true;
                    } else {
                        g5aVar = h5aVar.a;
                        g5aVar.v = f5aVar.b;
                    }
                    h5aVar.d = f5aVar.a;
                    if (!z8) {
                        g5aVar.e = g5aVar.z;
                    }
                    g5aVar.z = bm.M(44.33f);
                    h5aVar.a.t = !TextUtils.isEmpty(f5aVar.c);
                    g5a g5aVar3 = h5aVar.a;
                    boolean z9 = g5aVar3.t;
                    io ioVar = g5aVar3.F;
                    if (z9) {
                        ioVar.t(oy3.m(f5aVar.c, ioVar.a.getFontMetricsInt(), false, null, 0), !z8, true);
                    } else if (ioVar != null) {
                        ioVar.t("", !z8, true);
                    }
                    h5aVar.a.getClass();
                    h5aVar.a.E.c(f5aVar.b, !z8);
                    g5a g5aVar4 = h5aVar.a;
                    if (g5aVar4.E != null && (g5aVar4.v > 0 || g5aVar4.t)) {
                        float f = g5aVar4.z;
                        float M = bm.M(h5aVar.a.t ? 4.0f : 0.0f) + ((int) Math.ceil(r4.l));
                        g5a g5aVar5 = h5aVar.a;
                        g5aVar4.z = (int) (M + g5aVar5.F.d + f);
                        g5aVar4 = g5aVar5;
                    }
                    if (z8) {
                        g5aVar4.e = g5aVar4.z;
                    }
                    g5aVar4.A = bm.M(28.0f);
                    g5a g5aVar6 = h5aVar.a;
                    g5aVar6.o = h5aVar.e;
                    if (h5aVar.r) {
                        g5aVar6.a();
                    }
                    if (!z8) {
                        h5aVar.requestLayout();
                    }
                    ((h5a) view5).a(f5aVar.a.h == i5aVar.h, false);
                    break;
                }
                break;
            case 10:
                int[] iArr = ((p4b) obj).N2;
                int length2 = (iArr.length - 1) - i;
                xy0 xy0Var = (xy0) bh9Var.a;
                int i9 = iArr[length2];
                if (xy0Var.a != i9) {
                    xy0Var.a = i9;
                    xy0Var.requestLayout();
                    break;
                }
                break;
            case 11:
                jac jacVar = (jac) bh9Var.a;
                iac iacVar = (iac) ((lac) obj).U.get(i);
                lac lacVar = jacVar.s;
                mf0 mf0Var2 = jacVar.a;
                iac iacVar2 = jacVar.e;
                z = iacVar2 != null && iacVar2.a == iacVar.a && Objects.equals(iacVar2.b, iacVar.b);
                if (lacVar.a0 >= 1.0f && lacVar.k0 == null) {
                    jacVar.setScaleX(1.0f);
                    jacVar.setScaleY(1.0f);
                    jacVar.setAlpha(1.0f);
                }
                jacVar.e = iacVar;
                if (!z) {
                    mf0Var2.setAnimatedEmojiDrawable(null);
                    jacVar.h = null;
                    jacVar.n = 0;
                    if (iacVar.a != 0) {
                        jacVar.f = null;
                        mf0Var2.setVisibility(0);
                        qm qmVar = new qm(3, lacVar.a, iacVar.a);
                        jacVar.h = qmVar;
                        mf0Var2.setAnimatedEmojiDrawable(qmVar);
                    } else {
                        jacVar.f = fi6.M0(iacVar.b.booleanValue() ? 2131743549 : 2131743548, null);
                        mf0Var2.setVisibility(8);
                    }
                    jacVar.setContentDescription(jacVar.f);
                }
                jacVar.a(z);
                jacVar.requestLayout();
                jacVar.invalidate();
                break;
            default:
                ((o6d) bh9Var.a).a = WallpapersListActivity.j0[i];
                break;
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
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
                return new kf9(((yy0) obj).O1);
            case 1:
                yh3 yh3Var = (yh3) obj;
                if (i == 0) {
                    view = yh3Var.U1;
                } else if (i == 2) {
                    View view5 = yh3Var.V1;
                    ng9 ng9Var = new ng9(-1, -2);
                    int i2 = yh3Var.s0;
                    ((ViewGroup.MarginLayoutParams) ng9Var).leftMargin = i2;
                    ((ViewGroup.MarginLayoutParams) ng9Var).rightMargin = i2;
                    view5.setLayoutParams(ng9Var);
                    view = view5;
                } else {
                    fvb fvbVar = new fvb(viewGroup.getContext());
                    fvbVar.setFixedSize(12);
                    int i3 = vxb.U6;
                    ColorDrawable colorDrawable = new ColorDrawable(vxb.v0(null, i3, false));
                    xyb.x(fvbVar, colorDrawable, i3, null, PorterDuff.Mode.SRC_IN);
                    lp2 lp2Var = new lp2(colorDrawable, vxb.W0(viewGroup.getContext(), R.drawable.greydivider_bottom, vxb.V6));
                    lp2Var.x = true;
                    fvbVar.setBackgroundDrawable(lp2Var);
                    view = fvbVar;
                }
                return new kf9(view);
            case 2:
                hc4 hc4Var = (hc4) obj;
                rxb rxbVar = hc4Var.a;
                if (i == 0) {
                    view2 = new ec4(hc4Var, hc4Var.getContext());
                } else if (i == 2) {
                    view2 = new vn4(hc4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = hc4Var.getContext();
                    gc4 gc4Var = new gc4(context);
                    ImageView imageView = new ImageView(context);
                    gc4Var.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    gc4Var.addView(imageView, x2f.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    gc4Var.a = textView;
                    textView.setTypeface(bm.o());
                    xyb.X(textView, vxb.A6, rxbVar);
                    textView.setTextSize(1, 14.0f);
                    gc4Var.addView(textView, x2f.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    gc4Var.b = textView2;
                    xyb.X(textView2, vxb.s6, rxbVar);
                    textView2.setTextSize(1, 14.0f);
                    gc4Var.addView(textView2, x2f.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view2 = gc4Var;
                }
                return a37.h(view2, view2, -1, -2);
            case 3:
                ml4 ml4Var = new ml4(viewGroup.getContext(), ((pl4) obj).o2);
                ol4 ol4Var = new ol4(ml4Var);
                ol4Var.v = ml4Var;
                ml4Var.setLayoutParams(new ng9(-2, bm.M(30.0f)));
                return ol4Var;
            case 4:
                w05 w05Var = (w05) obj;
                if (i == 2) {
                    r05 r05Var = new r05(w05Var, viewGroup.getContext());
                    r05Var.setLayoutParams(new ng9(-1, -2));
                    return new kf9(r05Var);
                }
                View u05Var = i == 0 ? new u05(w05Var, viewGroup.getContext()) : new t05(w05Var, viewGroup.getContext());
                u05Var.setLayoutParams(new ng9(-1, bm.M(44.0f)));
                return new kf9(u05Var);
            case 5:
                gc7 gc7Var = new gc7(viewGroup.getContext());
                gc7Var.setLayoutParams(new ng9(-1, bm.M(50.0f)));
                return new kf9(gc7Var);
            case 6:
                rxb rxbVar2 = ((ey7) obj).f;
                Context context2 = viewGroup.getContext();
                if (i == 0) {
                    dy7 dy7Var = new dy7(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    dy7Var.b = radioButton;
                    radioButton.setSize(bm.M(20.0f));
                    xyb.O(radioButton, vxb.a7, vxb.b7, rxbVar2);
                    boolean z = fi6.a0;
                    dy7Var.addView(radioButton, x2f.d(22, 22.0f, (z ? 5 : 3) | 16, z ? 0 : 20, 0.0f, z ? (byte) 20 : (byte) 0, 0.0f));
                    yi2 yi2Var = new yi2(24, rxbVar2, context2);
                    dy7Var.c = yi2Var;
                    int i4 = vxb.X5;
                    yi2Var.b(-1, i4, vxb.e7);
                    yi2Var.setDrawUnchecked(false);
                    yi2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = fi6.a0;
                    dy7Var.addView(yi2Var, x2f.d(26, 26.0f, (z2 ? 5 : 3) | 16, z2 ? 0 : 18, 0.0f, z2 ? 18 : 0, 0.0f));
                    yi2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    dy7Var.a = textView3;
                    xyb.X(textView3, vxb.A6, rxbVar2);
                    zs8.x(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity((fi6.a0 ? 5 : 3) | 16);
                    boolean z3 = fi6.a0;
                    dy7Var.addView(textView3, x2f.d(-2, -2.0f, (z3 ? (byte) 5 : (byte) 3) | 16, z3 ? 23 : 61, 0.0f, z3 ? 61 : 23, 0.0f));
                    xyb.h(i4, rxbVar2, dy7Var);
                    view3 = dy7Var;
                } else if (i == 2) {
                    y43 y43Var = new y43(70, rxbVar2, context2);
                    y43Var.d = (byte) 61;
                    xyb.h(vxb.X5, rxbVar2, y43Var);
                    view3 = y43Var;
                } else if (i != 3) {
                    tl5 tl5Var = new tl5(context2, rxbVar2);
                    xyb.h(vxb.X5, rxbVar2, tl5Var);
                    view3 = tl5Var;
                } else {
                    view3 = new wla(context2, (ms9) null);
                }
                return a37.h(view3, view3, -1, -2);
            case 7:
                Context context3 = viewGroup.getContext();
                bu8 bu8Var = (bu8) obj;
                View X0 = bu8Var.X0(context3, i);
                if (X0 != null) {
                    return a37.h(X0, X0, -1, -2);
                }
                if (i == 0) {
                    jyb jybVar = new jyb((byte) 9, context3, this);
                    bu8Var.j2 = jybVar;
                    jybVar.setOrientation(1);
                    View view6 = bu8Var.s2;
                    if (view6 == null) {
                        bu8Var.i2 = new dc4(context3, b3, b4, r8);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i5 = vxb.vk;
                        canvas.drawColor(hp2.f(0.5f, vxb.u0(i5, bu8Var.H0), vxb.u0(vxb.b5, bu8Var.H0)));
                        bu8Var.i2.setBackgroundBitmap(createBitmap);
                        uw4 uw4Var = bu8Var.i2.b;
                        uw4Var.z = i5;
                        uw4Var.A = vxb.uk;
                        uw4Var.b();
                        jybVar.addView(bu8Var.i2, x2f.r(ov7.p2, ov7.p2, 1));
                    } else {
                        if (view6.getParent() != null) {
                            ((ViewGroup) bu8Var.s2.getParent()).removeView(bu8Var.s2);
                        }
                        bu8Var.U0(jybVar);
                    }
                    if (bu8Var.E2 == null) {
                        FrameLayout frameLayout2 = new FrameLayout(context3);
                        bu8Var.E2 = frameLayout2;
                        frameLayout2.setClipChildren(false);
                        Integer num = bu8Var.l2;
                        new PorterDuffColorFilter(num == null ? vxb.u0(vxb.p6, bu8Var.H0) : num.intValue(), PorterDuff.Mode.SRC_IN);
                        bu8Var.F2 = new dd6[2];
                        int i6 = 0;
                        while (i6 < 2) {
                            bu8Var.F2[i6] = new k31(context3, bu8Var.H0, (byte) 5);
                            bu8Var.F2[i6].setVisibility(i6 == 0 ? 0 : 8);
                            bu8Var.F2[i6].setTextSize(1, 16.0f);
                            bu8Var.F2[i6].setTypeface(bm.o());
                            bu8Var.F2[i6].setGravity(1);
                            xyb.X(bu8Var.F2[i6], vxb.A6, bu8Var.H0);
                            xyb.G(bu8Var.F2[i6], vxb.D6, bu8Var.H0);
                            bu8Var.E2.addView(bu8Var.F2[i6], x2f.c(-2.0f, -1));
                            i6++;
                        }
                    }
                    if (bu8Var.E2.getParent() != null) {
                        ((ViewGroup) bu8Var.E2.getParent()).removeView(bu8Var.E2);
                    }
                    jybVar.addView(bu8Var.E2, x2f.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (bu8Var.G2 == null) {
                        dd6 dd6Var = new dd6(bu8Var.getContext(), bu8Var.H0);
                        bu8Var.G2 = dd6Var;
                        dd6Var.setTextSize(1, 14.0f);
                        bu8Var.G2.setGravity(1);
                        xyb.X(bu8Var.G2, vxb.A6, bu8Var.H0);
                        xyb.G(bu8Var.G2, vxb.D6, bu8Var.H0);
                    }
                    if (bu8Var.G2.getParent() != null) {
                        ((ViewGroup) bu8Var.G2.getParent()).removeView(bu8Var.G2);
                    }
                    jybVar.addView(bu8Var.G2, x2f.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    bu8Var.Z0(false);
                    bu8Var.h2 = new yb(context3, b2);
                    q86 q86Var = new q86((byte) 14, context3, this);
                    q86Var.setClipChildren(false);
                    q86Var.addView(bu8Var.h2);
                    q86Var.addView(jybVar);
                    dc4 dc4Var = bu8Var.i2;
                    view4 = q86Var;
                    if (dc4Var != null) {
                        dc4Var.setStarParticlesView(bu8Var.h2);
                        view4 = q86Var;
                    }
                } else if (i == 2) {
                    int i7 = vxb.U6;
                    wla wlaVar = new wla(context3, vxb.u0(i7, bu8Var.H0), 0);
                    xyb.h(i7, bu8Var.H0, wlaVar);
                    view4 = wlaVar;
                } else if (i == 3) {
                    view4 = new n82(context3, r6);
                } else if (i == 4) {
                    view4 = new u1(context3, (byte) 0);
                } else if (i != 5) {
                    view4 = new au8(this, context3, bu8Var.H0);
                } else {
                    evb evbVar = new evb(context3, bu8Var.H0);
                    evbVar.setBackground(true);
                    String M0 = fi6.M0(2131749418, "GiftPremiumPrivacyPolicyAndTerms");
                    int i8 = vxb.Rc;
                    evbVar.setText(bm.J2(bm.Q2(M0, i8, 0, new Runnable(this) { // from class: zt8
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
                                    v11.u(((bu8) wy0Var.d).k2.getParentActivity(), fi6.M0(2131743752, null));
                                    break;
                                default:
                                    v11.u(((bu8) wy0Var.d).k2.getParentActivity(), fi6.M0(2131746425, null));
                                    break;
                            }
                        }
                    }, null), bm.Q2(fi6.M0(2131749419, "GiftPremiumPrivacyPolicy"), i8, 0, new Runnable(this) { // from class: zt8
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
                                    v11.u(((bu8) wy0Var.d).k2.getParentActivity(), fi6.M0(2131743752, null));
                                    break;
                                default:
                                    v11.u(((bu8) wy0Var.d).k2.getParentActivity(), fi6.M0(2131746425, null));
                                    break;
                            }
                        }
                    }, null), "%1$s"));
                    view4 = evbVar;
                }
                view4.setLayoutParams(new ng9(-1, -2));
                bu8Var.T0(i, view4);
                return new kf9(view4);
            case 8:
                if (i == 0) {
                    frameLayout = new sb5(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context4 = viewGroup.getContext();
                    r4a r4aVar = new r4a(context4);
                    foa foaVar = new foa(2, null, context4);
                    r4aVar.a = foaVar;
                    foaVar.r.setVisibility(8);
                    r4aVar.addView(foaVar);
                    frameLayout = r4aVar;
                } else {
                    frameLayout = new s4a(0, null, viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new ng9(-1, -2));
                return new kf9(frameLayout);
            case 9:
                i5a i5aVar = (i5a) obj;
                return new kf9(new h5a(i5aVar, i5aVar.getContext()));
            case 10:
                xy0 xy0Var = new xy0(((p4b) obj).getContext());
                xy0Var.a = 0;
                return new kf9(xy0Var);
            case 11:
                jac jacVar = new jac((lac) obj, viewGroup.getContext());
                jacVar.setLayoutParams(new ng9(-2, -1));
                return new kf9(jacVar);
            default:
                s6d s6dVar = (s6d) obj;
                return new kf9(new o6d(s6dVar.F, s6dVar.c));
        }
    }

    @Override // fg9
    public final void y(bh9 bh9Var) {
        switch (this.c) {
            case 9:
                i5a i5aVar = (i5a) this.d;
                ArrayList arrayList = i5aVar.r;
                int b = bh9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    ((h5a) bh9Var.a).a(((f5a) arrayList.get(b)).a.h == i5aVar.h, false);
                    break;
                }
                break;
        }
    }

    private final void F(bh9 bh9Var, int i) {
    }

    private final void G(bh9 bh9Var, int i) {
    }
}
