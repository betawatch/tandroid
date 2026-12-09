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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wy0 extends gf9 {
    public final /* synthetic */ byte c;
    public final Object d;

    public wy0(Context context) {
        this.c = (byte) 8;
        this.d = context;
    }

    @Override // gf9
    public final boolean D(ig9 ig9Var) {
        switch (this.c) {
            case 0:
            case 1:
            case 2:
                return false;
            case 3:
                return true;
            case 4:
                int i = ig9Var.f;
                return i == 1 || (i == 0 && ((g05) this.d).m1 == Integer.MAX_VALUE);
            case 5:
                return true;
            case 6:
                int i2 = ig9Var.f;
                return i2 == 0 || i2 == 2;
            case 7:
                return ig9Var.f == 1;
            case 8:
                int b = ig9Var.b();
                return b == 1 || b == 2 || b == 3 || b == 4 || b == 7;
            case 9:
                int i3 = ig9Var.f;
                return i3 == 1 || i3 == 2;
            case 10:
                return true;
            case 11:
                return false;
            case 12:
            default:
                return true;
        }
    }

    public final pa7 E(int i) {
        y3a y3aVar = (y3a) this.d;
        int i2 = y3aVar.w;
        if (i >= i2 && i < y3aVar.x) {
            return (pa7) y3aVar.e.get(i - i2);
        }
        int i3 = y3aVar.E;
        if (i < i3 || i >= y3aVar.F) {
            return null;
        }
        return (pa7) y3aVar.f.get(i - i3);
    }

    public final void H(int i, int i2) {
        int[] iArr = ((h3b) this.d).K2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    @Override // mf9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return 1;
            case 1:
                return !((nh3) obj).X1.h() ? 3 : 1;
            case 2:
                return ((ub4) obj).d.size();
            case 3:
                return ((dl4) obj).g3.size();
            case 4:
                ArrayList arrayList = ((g05) obj).j1;
                return (arrayList.isEmpty() ? 0 : arrayList.size() + 1) + 1;
            case 5:
                return ((zb7) obj).c.size();
            case 6:
                return ((ux7) obj).h;
            case 7:
                return ((lt8) obj).W1;
            case 8:
                return 6;
            case 9:
                return ((y3a) obj).r;
            case 10:
                return ((m4a) obj).r.size();
            case 11:
                return ((h3b) obj).K2.length;
            case 12:
                return ((z8c) obj).U.size();
            default:
                return 12;
        }
    }

    @Override // mf9
    public final long c(int i) {
        sx7 sx7Var;
        switch (this.c) {
            case 6:
                ux7 ux7Var = (ux7) this.d;
                int i2 = ux7Var.E;
                if (i < i2 || i >= ux7Var.F) {
                    int i3 = ux7Var.n;
                    sx7Var = (i < i3 || i >= ux7Var.r) ? null : (sx7) ux7Var.a.get(i - i3);
                } else {
                    sx7Var = (sx7) ux7Var.b.get(i - i2);
                }
                if (sx7Var != null) {
                    return sx7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == ux7Var.y) {
                    return 2L;
                }
                if (i == ux7Var.s) {
                    return 3L;
                }
                if (i == ux7Var.w) {
                    return 4L;
                }
                if (i == ux7Var.x) {
                    return 5L;
                }
                throw new RuntimeException();
            default:
                return super.c(i);
        }
    }

    @Override // mf9
    public final int d(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
            case 1:
                return i;
            case 2:
                return ((sb4) ((ub4) obj).d.get(i)).a;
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
                ux7 ux7Var = (ux7) obj;
                if (i < ux7Var.E || i >= ux7Var.F) {
                    if (i == 0 || i == ux7Var.y) {
                        return 1;
                    }
                    if (i == ux7Var.s) {
                        return 2;
                    }
                    if (i == ux7Var.w || i == ux7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 7:
                lt8 lt8Var = (lt8) obj;
                if (i != lt8Var.X1) {
                    if (i >= lt8Var.Y1 && i < lt8Var.Z1) {
                        return lt8Var.V0();
                    }
                    if (i >= lt8Var.a2 && i < lt8Var.b2) {
                        return 1;
                    }
                    if (i == lt8Var.c2) {
                        return 2;
                    }
                    if (i == lt8Var.d2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == lt8Var.e2) {
                        return 5;
                    }
                }
                return 0;
            case 8:
                if (i == 0 || i == 6) {
                    return 0;
                }
                if (i == 7) {
                    return 1;
                }
                return (i == 5 || i == 8) ? 3 : 2;
            case 9:
                y3a y3aVar = (y3a) obj;
                if (i == y3aVar.s || i == y3aVar.y) {
                    return 0;
                }
                pa7 E = E(i);
                return (E == null || !E.J3()) ? 1 : 2;
        }
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        TLRPC.Document document;
        String l;
        boolean z;
        k4a k4aVar;
        sx7 sx7Var = null;
        switch (this.c) {
            case 0:
            case 1:
                break;
            case 2:
                ub4 ub4Var = (ub4) this.d;
                ArrayList arrayList = ub4Var.d;
                if (((sb4) arrayList.get(i)).a == 1) {
                    tb4 tb4Var = (tb4) ig9Var.a;
                    tb4Var.c.setColorFilter(new PorterDuffColorFilter(ub4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    tb4Var.c.setImageDrawable(ub4Var.getContext().getDrawable(((sb4) arrayList.get(i)).b));
                    tb4Var.a.setText(((sb4) arrayList.get(i)).c);
                    tb4Var.b.setText(((sb4) arrayList.get(i)).d);
                    break;
                }
                break;
            case 3:
                ((cl4) ig9Var).v.setData((bl4) ((dl4) this.d).g3.get(i));
                break;
            case 4:
                g05 g05Var = (g05) this.d;
                HashSet hashSet = g05Var.o1;
                int i2 = ig9Var.f;
                View view = ig9Var.a;
                if (i2 != 2) {
                    if (i != 0) {
                        c05 c05Var = (c05) g05Var.j1.get(i - 1);
                        d05 d05Var = (d05) view;
                        lf0 lf0Var = d05Var.b;
                        TextView textView = d05Var.f;
                        TextView textView2 = d05Var.e;
                        yz4 yz4Var = d05Var.a;
                        g05 g05Var2 = d05Var.h;
                        HashSet hashSet2 = g05Var2.k1;
                        byte b = g05Var2.h1;
                        yz4Var.setChecked(hashSet2.contains(Long.valueOf(c05Var.a)));
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = c05Var.e;
                        f05 f05Var = d05Var.c;
                        if (stargiftattributebackdrop != null) {
                            f05Var.setVisibility(0);
                            lf0Var.setVisibility(8);
                            f05Var.c = c05Var.e;
                            f05Var.a.setShader(null);
                            f05Var.invalidate();
                        } else {
                            f05Var.setVisibility(8);
                            lf0Var.setVisibility(0);
                            if (b != 0 || (document = c05Var.k) == null) {
                                document = c05Var.d;
                            }
                            if (document != null) {
                                lf0Var.k(ws5.b(document), "56_56_firstframe", ws5.c(hf4.x(document.thumbs, bm.M(56.0f), false, null, false), document), "56_56", vr3.f(document, nwb.a7, 0.3f, null), document);
                            } else {
                                lf0Var.c();
                            }
                        }
                        String str = c05Var.b;
                        if (str == null) {
                            str = "";
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                        if (c05Var.c >= 0 && b != 0 && b != 2) {
                            spannableStringBuilder.append((CharSequence) " ");
                            int length = spannableStringBuilder.length();
                            spannableStringBuilder.append((CharSequence) Integer.toString(c05Var.c));
                            spannableStringBuilder.setSpan(new pgc(bm.o()), length, spannableStringBuilder.length(), 33);
                        }
                        d05Var.d.setText(spannableStringBuilder);
                        if (b == 0 && c05Var.j) {
                            textView2.setVisibility(0);
                            textView2.setText(kh6.M0(2131750046, null).toUpperCase());
                            textView2.setTypeface(bm.o());
                            textView2.setTextColor(nwb.w0(nwb.Hi, g05Var2.H0));
                            textView2.setBackground(nwb.b0(bm.M(4.4f), nwb.w0(nwb.Di, g05Var2.H0)));
                            textView2.setTranslationY(bm.M(1.0f));
                        } else if (b != 1 || TextUtils.isEmpty(c05Var.f)) {
                            textView2.setVisibility(8);
                        } else {
                            textView2.setTypeface(null);
                            textView2.setTranslationY(0.0f);
                            textView2.setVisibility(0);
                            textView2.setText(c05Var.f);
                            Integer num = c05Var.g;
                            int intValue = num != null ? num.intValue() : nwb.w0(nwb.I6, g05Var2.H0);
                            textView2.setTextColor(intValue);
                            textView2.setBackground(nwb.b0(bm.M(7.0f), nwb.r1(c05Var.g != null ? 0.15f : 0.13f, intValue)));
                        }
                        if (g05Var2.B0()) {
                            textView.setVisibility(0);
                            double d = c05Var.h;
                            if (d >= 0.0d) {
                                if (d >= 100.0d) {
                                    l = kh6.E(Math.round(d), ',');
                                } else {
                                    double round = Math.round(d * 10.0d) / 10.0d;
                                    l = round == Math.floor(round) ? Long.toString((long) round) : Double.toString(round);
                                }
                                textView.setText(l);
                                textView.setAlpha(1.0f);
                            } else if (d == -2.0d) {
                                textView.setText("—");
                                textView.setAlpha(0.5f);
                            } else {
                                textView.setText("…");
                                textView.setAlpha(0.5f);
                            }
                        } else {
                            textView.setVisibility(8);
                        }
                        if (g05Var.B0() && c05Var.h < 0.0d && g05Var.l1 != null && !hashSet.contains(Long.valueOf(c05Var.a))) {
                            hashSet.add(Long.valueOf(c05Var.a));
                            aq1 aq1Var = g05Var.l1;
                            jl9 jl9Var = (jl9) aq1Var.c;
                            boolean[] zArr = (boolean[]) aq1Var.d;
                            g05 g05Var3 = (g05) aq1Var.e;
                            long j = aq1Var.b;
                            HashMap hashMap = (HashMap) aq1Var.f;
                            jl9Var.getClass();
                            if (!zArr[0]) {
                                g05Var3.o1.remove(Long.valueOf(c05Var.a));
                                break;
                            } else {
                                TL_stars.getResaleStarGifts getresalestargifts = new TL_stars.getResaleStarGifts();
                                getresalestargifts.gift_id = j;
                                getresalestargifts.offset = "";
                                getresalestargifts.limit = 1;
                                getresalestargifts.sort_by_price = true;
                                getresalestargifts.flags |= 8;
                                TL_stars.starGiftAttributeIdModel stargiftattributeidmodel = new TL_stars.starGiftAttributeIdModel();
                                stargiftattributeidmodel.document_id = c05Var.a;
                                getresalestargifts.attributes.add(stargiftattributeidmodel);
                                jl9Var.getConnectionsManager().sendRequest(getresalestargifts, new ov8(hashMap, c05Var, g05Var3, (byte) 7));
                                break;
                            }
                        }
                    } else {
                        e05 e05Var = (e05) view;
                        yz4 yz4Var2 = e05Var.a;
                        g05 g05Var4 = e05Var.c;
                        Object obj = g05.M1;
                        yz4Var2.setChecked(g05Var4.y0());
                        break;
                    }
                } else {
                    view.requestLayout();
                    break;
                }
                break;
            case 5:
                yb7 yb7Var = (yb7) ig9Var.a;
                zb7 zb7Var = (zb7) this.d;
                yb7Var.a((TLObject) zb7Var.c.get(i), ((Integer) zb7Var.b.get(i)).intValue(), false);
                break;
            case 6:
                ux7 ux7Var = (ux7) this.d;
                iwb iwbVar = ux7Var.f;
                int i3 = ig9Var.f;
                View view2 = ig9Var.a;
                if (i3 == 0) {
                    tx7 tx7Var = (tx7) view2;
                    int i4 = ux7Var.E;
                    if (i >= i4 && i < ux7Var.F) {
                        sx7Var = (sx7) ux7Var.b.get(i - i4);
                    }
                    int i5 = ux7Var.n;
                    if (i >= i5 && i < ux7Var.r) {
                        sx7Var = (sx7) ux7Var.a.get(i - i5);
                    }
                    if (sx7Var != null) {
                        boolean z2 = tx7Var.e == sx7Var;
                        boolean z3 = sx7Var == ux7Var.H;
                        boolean z4 = ux7Var.J.get(sx7Var.c) != null;
                        tx7Var.e = sx7Var;
                        tx7Var.a.setText(sx7Var.f);
                        tx7Var.d = i != ux7Var.F - 1;
                        tx7Var.b.a(z3, z2);
                        tx7Var.c.a(z4, z2);
                        break;
                    }
                } else if (i3 == 1) {
                    zk5 zk5Var = (zk5) view2;
                    if (i != 0) {
                        if (i == ux7Var.y) {
                            zk5Var.setText(kh6.M0(2131743875, null));
                            break;
                        }
                    } else {
                        zk5Var.setText(kh6.M0(2131743797, null));
                        break;
                    }
                } else if (i3 == 2) {
                    n43 n43Var = (n43) view2;
                    Drawable drawable = n43Var.getContext().getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable2 = n43Var.getContext().getResources().getDrawable(R.drawable.poll_add_plus);
                    int i6 = nwb.N6;
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    lxb.x(n43Var, drawable, i6, iwbVar, mode);
                    lxb.x(n43Var, drawable2, nwb.k7, iwbVar, mode);
                    zo2 zo2Var = new zo2(drawable, drawable2);
                    n43Var.a.l(kh6.M0(2131743391, null), false);
                    n43Var.b.setImageDrawable(zo2Var);
                    n43Var.c = false;
                    break;
                }
                break;
            case 7:
                View view3 = ig9Var.a;
                lt8 lt8Var = (lt8) this.d;
                int i7 = lt8Var.a2;
                if (i >= i7 && i < lt8Var.b2) {
                    ((zs8) view3).a((ut8) lt8Var.O1.get(i - i7), i != lt8Var.b2 - 1);
                    break;
                } else if (i >= lt8Var.Y1 && i < lt8Var.Z1) {
                    lt8Var.W0(view3);
                    break;
                }
                break;
            case 8:
                int i8 = ig9Var.f;
                if (i8 != 0) {
                    View view4 = ig9Var.a;
                    if (i8 != 1) {
                        if (i8 != 2) {
                            ((wtb) view4).setText(i == 5 ? kh6.M0(2131745650, null) : kh6.M0(2131745653, null));
                            break;
                        } else {
                            evb evbVar = (evb) view4;
                            if (i != 1) {
                                if (i != 2) {
                                    if (i != 3) {
                                        evbVar.c(kh6.M0(2131745660, null), ix9.b0(xqd.f.a()), false, false);
                                        break;
                                    } else {
                                        evbVar.c(kh6.M0(2131745652, null), op9.l(new StringBuilder(), ((ax9) xqd.e.a()).a, " FPS"), false, true);
                                        break;
                                    }
                                } else {
                                    String M0 = kh6.M0(2131745659, null);
                                    zw9 zw9Var = (zw9) xqd.d.a();
                                    evbVar.c(M0, zw9Var == zw9.a ? kh6.M0(2131745658, null) : zw9Var == zw9.b ? kh6.M0(2131745656, null) : kh6.M0(2131745657, null), false, true);
                                    break;
                                }
                            } else {
                                evbVar.c(kh6.M0(2131745649, null), op9.l(new StringBuilder(), ((dx9) xqd.c.a()).a, "p"), false, true);
                                break;
                            }
                        }
                    } else {
                        String M02 = kh6.M0(2131745654, null);
                        qn0 qn0Var = xqd.g;
                        qn0Var.a();
                        ((ktb) view4).f(M02, qn0Var.d, false);
                        break;
                    }
                } else {
                    ((zk5) ig9Var.a).setText(i == 0 ? kh6.M0(2131745651, null) : kh6.M0(2131745655, null));
                    break;
                }
            case 9:
                y3a y3aVar = (y3a) this.d;
                ck4 ck4Var = y3aVar.K;
                int i9 = ig9Var.f;
                View view5 = ig9Var.a;
                if (i9 != 0) {
                    pa7 E = E(i);
                    if (E != null) {
                        boolean z5 = y3aVar.J.x() && i >= y3aVar.w && i < y3aVar.x;
                        if (i9 != 1) {
                            if (i9 == 2) {
                                yma ymaVar = (yma) view5;
                                int f1 = ymaVar.getMessage() == null ? 0 : ymaVar.getMessage().f1();
                                ymaVar.f(E, true);
                                int f12 = ymaVar.getMessage().f1();
                                ck4Var.a = pa7.B0(ymaVar.getMessage().k);
                                ck4Var.b = f12;
                                ymaVar.e(y3aVar.J.e(ck4Var), f1 == E.f1());
                                z = f1 == E.f1();
                                if (ymaVar.e0 != z5) {
                                    ymaVar.e0 = z5;
                                    if (!z) {
                                        ymaVar.f0 = z5 ? 1.0f : 0.0f;
                                    }
                                    ymaVar.invalidate();
                                    break;
                                }
                            }
                        } else {
                            v3a v3aVar = (v3a) view5;
                            lxb.h(nwb.d6, null, v3aVar);
                            dna dnaVar = v3aVar.a;
                            int f13 = dnaVar.getMessage() == null ? 0 : dnaVar.getMessage().f1();
                            dnaVar.c(E, true);
                            int f14 = dnaVar.getMessage().f1();
                            ck4Var.a = pa7.B0(dnaVar.getMessage().k);
                            ck4Var.b = f14;
                            dnaVar.b(y3aVar.J.e(ck4Var), f13 == E.f1());
                            z = f13 == E.f1();
                            if (dnaVar.P != z5) {
                                dnaVar.P = z5;
                                if (!z) {
                                    dnaVar.Q = z5 ? 1.0f : 0.0f;
                                }
                                dnaVar.invalidate();
                                break;
                            }
                        }
                    }
                } else {
                    bb5 bb5Var = (bb5) view5;
                    if (i != y3aVar.s) {
                        if (i == y3aVar.y) {
                            bb5Var.b(kh6.M0(2131746028, null), kh6.M0(2131745159, null), new zt8(this, (byte) 18));
                            break;
                        }
                    } else {
                        String M03 = kh6.M0(2131751302, null);
                        boolean equals = bb5Var.getText().equals(M03);
                        boolean z6 = y3aVar.I;
                        if (!equals) {
                            bb5Var.b(M03, z6 ? kh6.M0(2131747099, null) : kh6.M0(2131745716, null), new x3a(this));
                            break;
                        } else {
                            String M04 = z6 ? kh6.M0(2131747099, null) : kh6.M0(2131745716, null);
                            boolean z7 = y3aVar.I;
                            mj mjVar = bb5Var.b;
                            mjVar.c(M04, true, z7);
                            mjVar.setVisibility(0);
                            break;
                        }
                    }
                }
                break;
            case 10:
                View view6 = ig9Var.a;
                m4a m4aVar = (m4a) this.d;
                ArrayList arrayList2 = m4aVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    j4a j4aVar = (j4a) arrayList2.get(i);
                    l4a l4aVar = (l4a) view6;
                    bd9 bd9Var = l4aVar.d;
                    boolean z8 = bd9Var == null || !bd9Var.equals(j4aVar.a);
                    if (z8) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = j4aVar.a.g();
                        tL_reactionCount.count = j4aVar.b;
                        m4a m4aVar2 = l4aVar.s;
                        k4a k4aVar2 = new k4a(l4aVar, m4aVar2.a, l4aVar, tL_reactionCount, m4aVar2.c);
                        l4aVar.a = k4aVar2;
                        k4aVar2.E.d(bm.M(29.0f), bm.M(100.0f));
                        k4aVar = l4aVar.a;
                        k4aVar.p = true;
                        k4aVar.R = true;
                    } else {
                        k4aVar = l4aVar.a;
                        k4aVar.v = j4aVar.b;
                    }
                    l4aVar.d = j4aVar.a;
                    if (!z8) {
                        k4aVar.e = k4aVar.z;
                    }
                    k4aVar.z = bm.M(44.33f);
                    l4aVar.a.t = !TextUtils.isEmpty(j4aVar.c);
                    k4a k4aVar3 = l4aVar.a;
                    boolean z9 = k4aVar3.t;
                    ho hoVar = k4aVar3.F;
                    if (z9) {
                        hoVar.t(dy3.m(j4aVar.c, hoVar.a.getFontMetricsInt(), false, null, 0), !z8, true);
                    } else if (hoVar != null) {
                        hoVar.t("", !z8, true);
                    }
                    l4aVar.a.getClass();
                    l4aVar.a.E.c(j4aVar.b, !z8);
                    k4a k4aVar4 = l4aVar.a;
                    if (k4aVar4.E != null && (k4aVar4.v > 0 || k4aVar4.t)) {
                        float f = k4aVar4.z;
                        float M = bm.M(l4aVar.a.t ? 4.0f : 0.0f) + ((int) Math.ceil(r5.m));
                        k4a k4aVar5 = l4aVar.a;
                        k4aVar4.z = (int) (M + k4aVar5.F.d + f);
                        k4aVar4 = k4aVar5;
                    }
                    if (z8) {
                        k4aVar4.e = k4aVar4.z;
                    }
                    k4aVar4.A = bm.M(28.0f);
                    k4a k4aVar6 = l4aVar.a;
                    k4aVar6.o = l4aVar.e;
                    if (l4aVar.r) {
                        k4aVar6.a();
                    }
                    if (!z8) {
                        l4aVar.requestLayout();
                    }
                    ((l4a) view6).a(j4aVar.a.h == m4aVar.h, false);
                    break;
                }
                break;
            case 11:
                int[] iArr = ((h3b) this.d).K2;
                int length2 = (iArr.length - 1) - i;
                xy0 xy0Var = (xy0) ig9Var.a;
                int i10 = iArr[length2];
                if (xy0Var.a != i10) {
                    xy0Var.a = i10;
                    xy0Var.requestLayout();
                    break;
                }
                break;
            case 12:
                x8c x8cVar = (x8c) ig9Var.a;
                w8c w8cVar = (w8c) ((z8c) this.d).U.get(i);
                z8c z8cVar = x8cVar.s;
                lf0 lf0Var2 = x8cVar.a;
                w8c w8cVar2 = x8cVar.e;
                z = w8cVar2 != null && w8cVar2.a == w8cVar.a && Objects.equals(w8cVar2.b, w8cVar.b);
                if (z8cVar.a0 >= 1.0f && z8cVar.k0 == null) {
                    x8cVar.setScaleX(1.0f);
                    x8cVar.setScaleY(1.0f);
                    x8cVar.setAlpha(1.0f);
                }
                x8cVar.e = w8cVar;
                if (!z) {
                    lf0Var2.setAnimatedEmojiDrawable(null);
                    x8cVar.h = null;
                    x8cVar.n = 0;
                    if (w8cVar.a != 0) {
                        x8cVar.f = null;
                        lf0Var2.setVisibility(0);
                        qm qmVar = new qm(3, z8cVar.a, w8cVar.a);
                        x8cVar.h = qmVar;
                        lf0Var2.setAnimatedEmojiDrawable(qmVar);
                    } else {
                        x8cVar.f = kh6.M0(w8cVar.b.booleanValue() ? 2131743579 : 2131743578, null);
                        lf0Var2.setVisibility(8);
                    }
                    x8cVar.setContentDescription(x8cVar.f);
                }
                x8cVar.a(z);
                x8cVar.requestLayout();
                x8cVar.invalidate();
                break;
            default:
                ((f5d) ig9Var.a).a = WallpapersListActivity.j0[i];
                break;
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        View view3;
        View view4;
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        byte b = this.c;
        byte b2 = 5;
        final byte b3 = 1;
        final byte b4 = 0;
        Object obj = this.d;
        switch (b) {
            case 0:
                return new re9(((yy0) obj).O1);
            case 1:
                nh3 nh3Var = (nh3) obj;
                if (i == 0) {
                    view = nh3Var.U1;
                } else if (i == 2) {
                    View view5 = nh3Var.V1;
                    uf9 uf9Var = new uf9(-1, -2);
                    int i2 = nh3Var.s0;
                    ((ViewGroup.MarginLayoutParams) uf9Var).leftMargin = i2;
                    ((ViewGroup.MarginLayoutParams) uf9Var).rightMargin = i2;
                    view5.setLayoutParams(uf9Var);
                    view = view5;
                } else {
                    wtb wtbVar = new wtb(viewGroup.getContext());
                    wtbVar.setFixedSize(12);
                    int i3 = nwb.a7;
                    ColorDrawable colorDrawable = new ColorDrawable(nwb.x0(null, i3, false));
                    lxb.x(wtbVar, colorDrawable, i3, null, PorterDuff.Mode.SRC_IN);
                    zo2 zo2Var = new zo2(colorDrawable, nwb.X0(viewGroup.getContext(), R.drawable.greydivider_bottom, nwb.b7));
                    zo2Var.x = true;
                    wtbVar.setBackgroundDrawable(zo2Var);
                    view = wtbVar;
                }
                return new re9(view);
            case 2:
                ub4 ub4Var = (ub4) obj;
                iwb iwbVar = ub4Var.a;
                if (i == 0) {
                    view2 = new rb4(ub4Var, ub4Var.getContext());
                } else if (i == 2) {
                    view2 = new in4(ub4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context = ub4Var.getContext();
                    tb4 tb4Var = new tb4(context);
                    ImageView imageView = new ImageView(context);
                    tb4Var.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    tb4Var.addView(imageView, k1f.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView = new TextView(context);
                    tb4Var.a = textView;
                    textView.setTypeface(bm.o());
                    lxb.X(textView, nwb.G6, iwbVar);
                    textView.setTextSize(1, 14.0f);
                    tb4Var.addView(textView, k1f.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context);
                    tb4Var.b = textView2;
                    lxb.X(textView2, nwb.y6, iwbVar);
                    textView2.setTextSize(1, 14.0f);
                    tb4Var.addView(textView2, k1f.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view2 = tb4Var;
                }
                return j07.h(view2, view2, -1, -2);
            case 3:
                al4 al4Var = new al4(viewGroup.getContext(), ((dl4) obj).o2);
                cl4 cl4Var = new cl4(al4Var);
                cl4Var.v = al4Var;
                al4Var.setLayoutParams(new uf9(-2, bm.M(30.0f)));
                return cl4Var;
            case 4:
                g05 g05Var = (g05) obj;
                if (i == 2) {
                    b05 b05Var = new b05(g05Var, viewGroup.getContext());
                    b05Var.setLayoutParams(new uf9(-1, -2));
                    return new re9(b05Var);
                }
                View e05Var = i == 0 ? new e05(g05Var, viewGroup.getContext()) : new d05(g05Var, viewGroup.getContext());
                e05Var.setLayoutParams(new uf9(-1, bm.M(44.0f)));
                return new re9(e05Var);
            case 5:
                yb7 yb7Var = new yb7(viewGroup.getContext());
                yb7Var.setLayoutParams(new uf9(-1, bm.M(50.0f)));
                return new re9(yb7Var);
            case 6:
                iwb iwbVar2 = ((ux7) obj).f;
                Context context2 = viewGroup.getContext();
                if (i == 0) {
                    tx7 tx7Var = new tx7(context2);
                    RadioButton radioButton = new RadioButton(context2);
                    tx7Var.b = radioButton;
                    radioButton.setSize(bm.M(20.0f));
                    lxb.O(radioButton, nwb.g7, nwb.h7, iwbVar2);
                    boolean z = kh6.a0;
                    tx7Var.addView(radioButton, k1f.d(22, 22.0f, (z ? 5 : 3) | 16, z ? 0 : 20, 0.0f, z ? (byte) 20 : (byte) 0, 0.0f));
                    mi2 mi2Var = new mi2(24, iwbVar2, context2);
                    tx7Var.c = mi2Var;
                    int i4 = nwb.d6;
                    mi2Var.b(-1, i4, nwb.k7);
                    mi2Var.setDrawUnchecked(false);
                    mi2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = kh6.a0;
                    tx7Var.addView(mi2Var, k1f.d(26, 26.0f, (z2 ? 5 : 3) | 16, z2 ? 0 : 18, 0.0f, z2 ? 18 : 0, 0.0f));
                    mi2Var.a(true, false);
                    TextView textView3 = new TextView(context2);
                    tx7Var.a = textView3;
                    lxb.X(textView3, nwb.G6, iwbVar2);
                    js8.w(textView3, 1, 16.0f, 1, 1);
                    textView3.setSingleLine(true);
                    textView3.setEllipsize(TextUtils.TruncateAt.END);
                    textView3.setGravity((kh6.a0 ? 5 : 3) | 16);
                    boolean z3 = kh6.a0;
                    tx7Var.addView(textView3, k1f.d(-2, -2.0f, (z3 ? (byte) 5 : (byte) 3) | 16, z3 ? 23 : 61, 0.0f, z3 ? 61 : 23, 0.0f));
                    lxb.h(i4, iwbVar2, tx7Var);
                    view3 = tx7Var;
                } else if (i == 2) {
                    n43 n43Var = new n43(70, iwbVar2, context2);
                    n43Var.d = (byte) 61;
                    lxb.h(nwb.d6, iwbVar2, n43Var);
                    view3 = n43Var;
                } else if (i != 3) {
                    zk5 zk5Var = new zk5(context2, iwbVar2);
                    lxb.h(nwb.d6, iwbVar2, zk5Var);
                    view3 = zk5Var;
                } else {
                    view3 = new ska(context2, (op9) null);
                }
                return j07.h(view3, view3, -1, -2);
            case 7:
                Context context3 = viewGroup.getContext();
                lt8 lt8Var = (lt8) obj;
                View X0 = lt8Var.X0(context3, i);
                if (X0 != null) {
                    return j07.h(X0, X0, -1, -2);
                }
                if (i == 0) {
                    bxb bxbVar = new bxb((byte) 10, context3, this);
                    lt8Var.j2 = bxbVar;
                    bxbVar.setOrientation(1);
                    View view6 = lt8Var.s2;
                    if (view6 == null) {
                        lt8Var.i2 = new qb4(context3, b3, b4, r8);
                        Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                        Canvas canvas = new Canvas(createBitmap);
                        int i5 = nwb.Bk;
                        canvas.drawColor(vo2.f(0.5f, nwb.w0(i5, lt8Var.H0), nwb.w0(nwb.h5, lt8Var.H0)));
                        lt8Var.i2.setBackgroundBitmap(createBitmap);
                        jw4 jw4Var = lt8Var.i2.b;
                        jw4Var.z = i5;
                        jw4Var.A = nwb.Ak;
                        jw4Var.b();
                        bxbVar.addView(lt8Var.i2, k1f.r(dv7.p2, dv7.p2, 1));
                    } else {
                        if (view6.getParent() != null) {
                            ((ViewGroup) lt8Var.s2.getParent()).removeView(lt8Var.s2);
                        }
                        lt8Var.U0(bxbVar);
                    }
                    if (lt8Var.E2 == null) {
                        FrameLayout frameLayout3 = new FrameLayout(context3);
                        lt8Var.E2 = frameLayout3;
                        frameLayout3.setClipChildren(false);
                        Integer num = lt8Var.l2;
                        new PorterDuffColorFilter(num == null ? nwb.w0(nwb.v6, lt8Var.H0) : num.intValue(), PorterDuff.Mode.SRC_IN);
                        lt8Var.F2 = new ic6[2];
                        int i6 = 0;
                        while (i6 < 2) {
                            lt8Var.F2[i6] = new k31(context3, lt8Var.H0, (byte) 5);
                            lt8Var.F2[i6].setVisibility(i6 == 0 ? 0 : 8);
                            lt8Var.F2[i6].setTextSize(1, 16.0f);
                            lt8Var.F2[i6].setTypeface(bm.o());
                            lt8Var.F2[i6].setGravity(1);
                            lxb.X(lt8Var.F2[i6], nwb.G6, lt8Var.H0);
                            lxb.G(lt8Var.F2[i6], nwb.J6, lt8Var.H0);
                            lt8Var.E2.addView(lt8Var.F2[i6], k1f.c(-2.0f, -1));
                            i6++;
                        }
                    }
                    if (lt8Var.E2.getParent() != null) {
                        ((ViewGroup) lt8Var.E2.getParent()).removeView(lt8Var.E2);
                    }
                    bxbVar.addView(lt8Var.E2, k1f.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                    if (lt8Var.G2 == null) {
                        ic6 ic6Var = new ic6(lt8Var.getContext(), lt8Var.H0);
                        lt8Var.G2 = ic6Var;
                        ic6Var.setTextSize(1, 14.0f);
                        lt8Var.G2.setGravity(1);
                        lxb.X(lt8Var.G2, nwb.G6, lt8Var.H0);
                        lxb.G(lt8Var.G2, nwb.J6, lt8Var.H0);
                    }
                    if (lt8Var.G2.getParent() != null) {
                        ((ViewGroup) lt8Var.G2.getParent()).removeView(lt8Var.G2);
                    }
                    bxbVar.addView(lt8Var.G2, k1f.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                    lt8Var.Z0(false);
                    lt8Var.h2 = new yb(context3, b2);
                    i46 i46Var = new i46((byte) 15, context3, this);
                    i46Var.setClipChildren(false);
                    i46Var.addView(lt8Var.h2);
                    i46Var.addView(bxbVar);
                    qb4 qb4Var = lt8Var.i2;
                    view4 = i46Var;
                    if (qb4Var != null) {
                        qb4Var.setStarParticlesView(lt8Var.h2);
                        view4 = i46Var;
                    }
                } else if (i == 2) {
                    int i7 = nwb.a7;
                    ska skaVar = new ska(context3, nwb.w0(i7, lt8Var.H0), 0);
                    lxb.h(i7, lt8Var.H0, skaVar);
                    view4 = skaVar;
                } else if (i == 3) {
                    view4 = new q82(context3, r6);
                } else if (i == 4) {
                    view4 = new u1(context3, (byte) 0);
                } else if (i != 5) {
                    view4 = new kt8(this, context3, lt8Var.H0);
                } else {
                    vtb vtbVar = new vtb(context3, lt8Var.H0);
                    vtbVar.setBackground(true);
                    String M0 = kh6.M0(2131749435, "GiftPremiumPrivacyPolicyAndTerms");
                    int i8 = nwb.Xc;
                    vtbVar.setText(bm.J2(bm.Q2(M0, i8, 0, new Runnable(this) { // from class: jt8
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
                                    v11.u(((lt8) wy0Var.d).k2.getParentActivity(), kh6.M0(2131743782, null));
                                    break;
                                default:
                                    v11.u(((lt8) wy0Var.d).k2.getParentActivity(), kh6.M0(2131746449, null));
                                    break;
                            }
                        }
                    }, null), bm.Q2(kh6.M0(2131749436, "GiftPremiumPrivacyPolicy"), i8, 0, new Runnable(this) { // from class: jt8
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
                                    v11.u(((lt8) wy0Var.d).k2.getParentActivity(), kh6.M0(2131743782, null));
                                    break;
                                default:
                                    v11.u(((lt8) wy0Var.d).k2.getParentActivity(), kh6.M0(2131746449, null));
                                    break;
                            }
                        }
                    }, null), "%1$s"));
                    view4 = vtbVar;
                }
                view4.setLayoutParams(new uf9(-1, -2));
                lt8Var.T0(i, view4);
                return new re9(view4);
            case 8:
                Context context4 = (Context) obj;
                if (i == 0) {
                    frameLayout = new zk5(context4);
                } else if (i == 1) {
                    frameLayout = new ktb(context4);
                } else if (i == 2) {
                    evb evbVar = new evb(context4);
                    evbVar.setCanDisable(true);
                    frameLayout = evbVar;
                } else {
                    frameLayout = new wtb(context4);
                }
                frameLayout.setLayoutParams(new uf9(-1, -2));
                return new re9(frameLayout);
            case 9:
                if (i == 0) {
                    frameLayout2 = new bb5(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context5 = viewGroup.getContext();
                    v3a v3aVar = new v3a(context5);
                    dna dnaVar = new dna(2, null, context5);
                    v3aVar.a = dnaVar;
                    dnaVar.r.setVisibility(8);
                    v3aVar.addView(dnaVar);
                    frameLayout2 = v3aVar;
                } else {
                    frameLayout2 = new w3a(0, null, viewGroup.getContext());
                }
                frameLayout2.setLayoutParams(new uf9(-1, -2));
                return new re9(frameLayout2);
            case 10:
                m4a m4aVar = (m4a) obj;
                return new re9(new l4a(m4aVar, m4aVar.getContext()));
            case 11:
                xy0 xy0Var = new xy0(((h3b) obj).getContext());
                xy0Var.a = 0;
                return new re9(xy0Var);
            case 12:
                x8c x8cVar = new x8c((z8c) obj, viewGroup.getContext());
                x8cVar.setLayoutParams(new uf9(-2, -1));
                return new re9(x8cVar);
            default:
                j5d j5dVar = (j5d) obj;
                return new re9(new f5d(j5dVar.F, j5dVar.c));
        }
    }

    @Override // mf9
    public final void y(ig9 ig9Var) {
        switch (this.c) {
            case 10:
                m4a m4aVar = (m4a) this.d;
                ArrayList arrayList = m4aVar.r;
                int b = ig9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    ((l4a) ig9Var.a).a(((j4a) arrayList.get(b)).a.h == m4aVar.h, false);
                    break;
                }
                break;
        }
    }

    public /* synthetic */ wy0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    private final void F(ig9 ig9Var, int i) {
    }

    private final void G(ig9 ig9Var, int i) {
    }
}
