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
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_agent;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zc extends on9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zc(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        switch (this.c) {
            case 0:
                return qo9Var.f == 0;
            case 1:
                return false;
            case 2:
                return qo9Var.f == 4;
            case 3:
                return qo9Var.f == 1;
            case 4:
            case 5:
                return false;
            case 6:
                return true;
            case 7:
                int i = qo9Var.f;
                if (i != 1) {
                    if (i != 0) {
                        return false;
                    }
                    c65 c65Var = (c65) this.d;
                    if (c65Var.k1 != 0 && c65Var.o1 != Integer.MAX_VALUE) {
                        return false;
                    }
                }
                return true;
            case 8:
                return true;
            case 9:
                int i2 = qo9Var.f;
                return i2 == 0 || i2 == 2;
            case 10:
                return qo9Var.f == 1;
            case 11:
                int i3 = qo9Var.f;
                return i3 == 1 || i3 == 2;
            case 12:
                return true;
            case 13:
                return false;
            case 14:
            default:
                return true;
        }
    }

    public final hh7 E(int i) {
        zca zcaVar = (zca) this.d;
        int i2 = zcaVar.w;
        if (i >= i2 && i < zcaVar.x) {
            return (hh7) zcaVar.e.get(i - i2);
        }
        int i3 = zcaVar.H;
        if (i < i3 || i >= zcaVar.I) {
            return null;
        }
        return (hh7) zcaVar.f.get(i - i3);
    }

    public final void H(int i, int i2) {
        int[] iArr = ((hdb) this.d).R2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    @Override // un9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((fd) obj).V.size();
            case 1:
                return 1;
            case 2:
                th1 th1Var = (th1) obj;
                pn9 pn9Var = th1Var.b;
                ArrayList arrayList = th1Var.w;
                if (pn9Var != null) {
                    ArrayList arrayList2 = pn9Var.O2;
                    if (arrayList2 != null) {
                        arrayList2.clear();
                    } else {
                        pn9Var.O2 = new ArrayList();
                    }
                    if (arrayList.size() > 0) {
                        th1Var.b.O2.add(Long.valueOf(an.y2(3, arrayList.size() + 3)));
                    }
                }
                return (arrayList.size() > 0 ? arrayList.size() + 2 : 0) + 3;
            case 3:
                return ((od2) obj).l3.R.size() + 2;
            case 4:
                return ((jl3) obj).a2.h() ? 1 : 3;
            case 5:
                return ((tg4) obj).d.size();
            case 6:
                return ((fq4) obj).i3.size();
            case 7:
                ArrayList arrayList3 = ((c65) obj).m1;
                return (arrayList3.isEmpty() ? 0 : arrayList3.size() + 1) + 1;
            case 8:
                return ((ri7) obj).c.size();
            case 9:
                return ((h58) obj).h;
            case 10:
                return ((j19) obj).Z1;
            case 11:
                return ((zca) obj).r;
            case 12:
                return ((nda) obj).r.size();
            case 13:
                return ((hdb) obj).R2.length;
            case 14:
                return ((a3e) obj).a0.size();
            default:
                return 12;
        }
    }

    @Override // un9
    public final long c(int i) {
        f58 f58Var;
        switch (this.c) {
            case 9:
                h58 h58Var = (h58) this.d;
                int i2 = h58Var.H;
                if (i < i2 || i >= h58Var.I) {
                    int i3 = h58Var.n;
                    f58Var = (i < i3 || i >= h58Var.r) ? null : (f58) h58Var.a.get(i - i3);
                } else {
                    f58Var = (f58) h58Var.b.get(i - i2);
                }
                if (f58Var != null) {
                    return f58Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == h58Var.y) {
                    return 2L;
                }
                if (i == h58Var.s) {
                    return 3L;
                }
                if (i == h58Var.w) {
                    return 4L;
                }
                if (i == h58Var.x) {
                    return 5L;
                }
                throw new RuntimeException();
            default:
                return super.c(i);
        }
    }

    @Override // un9
    public final int d(int i) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((cd) ((fd) obj).V.get(i)).a;
            case 1:
                return i;
            case 2:
                if (i != 0) {
                    if (i == 1) {
                        return 3;
                    }
                    if (i == 2) {
                        return 1;
                    }
                    if (i != 3) {
                        return i == b() - 1 ? 2 : 4;
                    }
                }
                return 0;
            case 3:
                if (i != 0) {
                    return i <= ((od2) obj).l3.R.size() ? 1 : 2;
                }
                return 0;
            case 4:
                return i;
            case 5:
                return ((rg4) ((tg4) obj).d.get(i)).a;
            case 6:
            case 8:
            default:
                return super.d(i);
            case 7:
                if (i == b() - 1) {
                    return 2;
                }
                return i != 0 ? 1 : 0;
            case 9:
                h58 h58Var = (h58) obj;
                if (i < h58Var.H || i >= h58Var.I) {
                    if (i == 0 || i == h58Var.y) {
                        return 1;
                    }
                    if (i == h58Var.s) {
                        return 2;
                    }
                    if (i == h58Var.w || i == h58Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 10:
                j19 j19Var = (j19) obj;
                if (i != j19Var.a2) {
                    if (i >= j19Var.b2 && i < j19Var.c2) {
                        return j19Var.W0();
                    }
                    if (i >= j19Var.d2 && i < j19Var.e2) {
                        return 1;
                    }
                    if (i == j19Var.f2) {
                        return 2;
                    }
                    if (i == j19Var.g2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == j19Var.h2) {
                        return 5;
                    }
                }
                return 0;
            case 11:
                zca zcaVar = (zca) obj;
                if (i == zcaVar.s || i == zcaVar.y) {
                    return 0;
                }
                hh7 E = E(i);
                return (E == null || !E.U3()) ? 1 : 2;
        }
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        tgc tgcVar;
        byte b;
        String l;
        boolean z;
        lda ldaVar;
        byte b2 = this.c;
        String str = null;
        r12 = null;
        f58 f58Var = null;
        Object obj = this.d;
        switch (b2) {
            case 0:
                fd fdVar = (fd) obj;
                cd cdVar = (cd) fdVar.V.get(i);
                View view = qo9Var.a;
                if ((view instanceof ed) && (tgcVar = cdVar.b) != null) {
                    ed edVar = (ed) view;
                    String str2 = fdVar.P;
                    if (str2 != null) {
                        str = str2;
                    } else {
                        TL_agent.settings settingsVar = fdVar.y.d;
                        if (settingsVar != null) {
                            str = settingsVar.model;
                        }
                    }
                    edVar.a(tgcVar, TextUtils.equals(tgcVar.id, str));
                    break;
                } else if (cdVar.a == 3 && (view instanceof TextView)) {
                    ((TextView) view).setText(cdVar.c);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                th1 th1Var = (th1) obj;
                long j = th1Var.y;
                int i2 = qo9Var.f;
                View view2 = qo9Var.a;
                if (i2 == 0) {
                    ((mr5) view2).setText(oo6.M0(i == 0 ? j != 0 ? 2131752928 : 2131745054 : 2131743091, null));
                    break;
                } else if (i2 == 2) {
                    ((ond) view2).setText(oo6.M0(j != 0 ? 2131752880 : 2131743090, null));
                    break;
                } else if (i2 == 3) {
                    th1Var.n = true;
                    nh1 nh1Var = (nh1) view2;
                    th1Var.H = nh1Var;
                    nh1Var.a.setText(th1Var.r);
                    th1Var.n = false;
                    break;
                } else if (i2 == 4) {
                    uec uecVar = (uec) th1Var.w.get(i - 4);
                    ph1 ph1Var = (ph1) view2;
                    if (uecVar.editable) {
                        th1Var.I = ph1Var;
                    } else if (th1Var.I == ph1Var) {
                        th1Var.I = null;
                    }
                    ph1Var.a(uecVar, i < b() - 2, false, th1Var.y);
                    break;
                }
                break;
            case 3:
                od2 od2Var = (od2) obj;
                pd2 pd2Var = od2Var.l3;
                int i3 = qo9Var.f;
                View view3 = qo9Var.a;
                if (i3 == 0) {
                    mr5 mr5Var = (mr5) view3;
                    hrd.h(fqd.X5, od2Var.r2, mr5Var);
                    mr5Var.setText(oo6.M0(pd2Var.u0 ? 2131752371 : 2131743093, null));
                    break;
                } else if (i3 == 1) {
                    uec uecVar2 = (uec) pd2Var.R.get(i - 1);
                    ph1 ph1Var2 = (ph1) view3;
                    if (ph1Var2.M) {
                        pd2Var.S = null;
                    }
                    ph1Var2.I = !pd2Var.u0;
                    ph1Var2.a(uecVar2, i < pd2Var.R.size(), false, 0L);
                    if (uecVar2 != null && uecVar2.editable) {
                        pd2Var.S = ph1Var2;
                        break;
                    }
                } else if (i3 == 2) {
                    ((ond) view3).setText(oo6.M0(pd2Var.u0 ? 2131752370 : 2131743092, null));
                    break;
                }
                break;
            case 4:
                break;
            case 5:
                tg4 tg4Var = (tg4) obj;
                ArrayList arrayList = tg4Var.d;
                if (((rg4) arrayList.get(i)).a == 1) {
                    sg4 sg4Var = (sg4) qo9Var.a;
                    sg4Var.c.setColorFilter(new PorterDuffColorFilter(tg4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    sg4Var.c.setImageDrawable(tg4Var.getContext().getDrawable(((rg4) arrayList.get(i)).b));
                    sg4Var.a.setText(((rg4) arrayList.get(i)).c);
                    sg4Var.b.setText(((rg4) arrayList.get(i)).d);
                    break;
                }
                break;
            case 6:
                ((eq4) qo9Var).v.setData((dq4) ((fq4) obj).i3.get(i));
                break;
            case 7:
                int i4 = qo9Var.f;
                View view4 = qo9Var.a;
                if (i4 != 2) {
                    if (i != 0) {
                        y55 y55Var = (y55) ((c65) obj).m1.get(i - 1);
                        z55 z55Var = (z55) view4;
                        vg0 vg0Var = z55Var.b;
                        TextView textView = z55Var.f;
                        TextView textView2 = z55Var.e;
                        u55 u55Var = z55Var.a;
                        c65 c65Var = z55Var.h;
                        byte b3 = c65Var.k1;
                        int i5 = c65.U1;
                        HashSet hashSet = c65Var.n1;
                        u55Var.setChecked(hashSet.contains(Long.valueOf(y55Var.a)) || (b3 == 0 && hashSet.isEmpty() && !c65Var.T1));
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = y55Var.f;
                        b65 b65Var = z55Var.c;
                        if (stargiftattributebackdrop != null) {
                            b65Var.setVisibility(0);
                            vg0Var.setVisibility(8);
                            b65Var.c = y55Var.f;
                            b65Var.a.setShader(null);
                            b65Var.invalidate();
                        } else {
                            b65Var.setVisibility(8);
                            vg0Var.setVisibility(0);
                            TLRPC.Document document = y55Var.e;
                            if (document != null) {
                                vg0Var.k(mz5.b(document), "56_56_firstframe", mz5.c(gk4.y(document.thumbs, an.M(56.0f), false, null, false), document), "56_56", aw3.f(document, fqd.U6, 0.3f, null), document);
                            } else {
                                vg0Var.c();
                            }
                        }
                        String str3 = y55Var.b;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str3 != null ? str3 : "");
                        if (y55Var.c < 0 || b3 == 0) {
                            b = b3;
                        } else {
                            b = b3;
                            if (b != 2) {
                                spannableStringBuilder.append((CharSequence) " ");
                                int length = spannableStringBuilder.length();
                                spannableStringBuilder.append((CharSequence) Integer.toString(y55Var.c));
                                spannableStringBuilder.setSpan(new wae(an.o()), length, spannableStringBuilder.length(), 33);
                            }
                        }
                        z55Var.d.setText(spannableStringBuilder);
                        if (b == 0 && y55Var.k) {
                            textView2.setVisibility(0);
                            textView2.setText(oo6.M0(2131749972, null).toUpperCase());
                            textView2.setTypeface(an.o());
                            textView2.setTextColor(fqd.u0(fqd.Bi, c65Var.K0));
                            textView2.setBackground(fqd.Z(an.M(4.4f), fqd.u0(fqd.xi, c65Var.K0)));
                            textView2.setTranslationY(an.M(1.0f));
                        } else if (b != 1 || TextUtils.isEmpty(y55Var.g)) {
                            textView2.setVisibility(8);
                        } else {
                            textView2.setTypeface(null);
                            textView2.setTranslationY(0.0f);
                            textView2.setVisibility(0);
                            textView2.setText(y55Var.g);
                            Integer num = y55Var.h;
                            int intValue = num != null ? num.intValue() : fqd.u0(fqd.C6, c65Var.K0);
                            textView2.setTextColor(intValue);
                            textView2.setBackground(fqd.Z(an.M(7.0f), fqd.q1(y55Var.h != null ? 0.15f : 0.13f, intValue)));
                        }
                        if (b != 0) {
                            textView.setVisibility(8);
                            break;
                        } else {
                            textView.setVisibility(0);
                            double d = y55Var.i;
                            if (d < 0.0d) {
                                textView.setText("—");
                                textView.setAlpha(0.5f);
                                break;
                            } else {
                                if (d >= 100.0d) {
                                    l = oo6.E(Math.round(d), ',');
                                } else {
                                    double round = Math.round(d * 10.0d) / 10.0d;
                                    l = round == Math.floor(round) ? Long.toString((long) round) : Double.toString(round);
                                }
                                textView.setText(l);
                                textView.setAlpha(1.0f);
                                break;
                            }
                        }
                    } else {
                        a65 a65Var = (a65) view4;
                        u55 u55Var2 = a65Var.a;
                        c65 c65Var2 = a65Var.c;
                        int i6 = c65.U1;
                        u55Var2.setChecked(c65Var2.z0());
                        break;
                    }
                } else {
                    view4.requestLayout();
                    break;
                }
                break;
            case 8:
                ri7 ri7Var = (ri7) obj;
                ((qi7) qo9Var.a).a((TLObject) ri7Var.c.get(i), ((Integer) ri7Var.b.get(i)).intValue(), false);
                break;
            case 9:
                h58 h58Var = (h58) obj;
                bqd bqdVar = h58Var.f;
                int i7 = qo9Var.f;
                View view5 = qo9Var.a;
                if (i7 == 0) {
                    g58 g58Var = (g58) view5;
                    int i8 = h58Var.H;
                    if (i >= i8 && i < h58Var.I) {
                        f58Var = (f58) h58Var.b.get(i - i8);
                    }
                    int i9 = h58Var.n;
                    if (i >= i9 && i < h58Var.r) {
                        f58Var = (f58) h58Var.a.get(i - i9);
                    }
                    if (f58Var != null) {
                        boolean z2 = g58Var.e == f58Var;
                        boolean z3 = f58Var == h58Var.K;
                        boolean z4 = h58Var.M.get(f58Var.c) != null;
                        g58Var.e = f58Var;
                        g58Var.a.setText(f58Var.f);
                        g58Var.d = i != h58Var.I - 1;
                        g58Var.b.a(z3, z2);
                        g58Var.c.a(z4, z2);
                        break;
                    }
                } else if (i7 == 1) {
                    mr5 mr5Var2 = (mr5) view5;
                    if (i != 0) {
                        if (i == h58Var.y) {
                            mr5Var2.setText(oo6.M0(2131743738, null));
                            break;
                        }
                    } else {
                        mr5Var2.setText(oo6.M0(2131743660, null));
                        break;
                    }
                } else if (i7 == 2) {
                    x63 x63Var = (x63) view5;
                    Drawable drawable = x63Var.getContext().getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable2 = x63Var.getContext().getResources().getDrawable(R.drawable.poll_add_plus);
                    int i10 = fqd.H6;
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    hrd.x(x63Var, drawable, i10, bqdVar, mode);
                    hrd.x(x63Var, drawable2, fqd.e7, bqdVar, mode);
                    jr2 jr2Var = new jr2(drawable, drawable2);
                    x63Var.a.l(oo6.M0(2131743252, null), false);
                    x63Var.b.setImageDrawable(jr2Var);
                    x63Var.c = false;
                    break;
                }
                break;
            case 10:
                View view6 = qo9Var.a;
                j19 j19Var = (j19) obj;
                int i11 = j19Var.d2;
                if (i >= i11 && i < j19Var.e2) {
                    ((x09) view6).a((s19) j19Var.R1.get(i - i11), i != j19Var.e2 - 1);
                    break;
                } else if (i >= j19Var.b2 && i < j19Var.c2) {
                    j19Var.X0(view6);
                    break;
                }
                break;
            case 11:
                zca zcaVar = (zca) obj;
                fp4 fp4Var = zcaVar.N;
                int i12 = qo9Var.f;
                View view7 = qo9Var.a;
                if (i12 != 0) {
                    hh7 E = E(i);
                    if (E != null) {
                        boolean z5 = zcaVar.M.z() && i >= zcaVar.w && i < zcaVar.x;
                        if (i12 != 1) {
                            if (i12 == 2) {
                                nwa nwaVar = (nwa) view7;
                                int i1 = nwaVar.getMessage() == null ? 0 : nwaVar.getMessage().i1();
                                nwaVar.f(E, true);
                                int i13 = nwaVar.getMessage().i1();
                                fp4Var.a = hh7.E0(nwaVar.getMessage().k);
                                fp4Var.b = i13;
                                nwaVar.e(zcaVar.M.b(fp4Var), i1 == E.i1());
                                z = i1 == E.i1();
                                if (nwaVar.h0 != z5) {
                                    nwaVar.h0 = z5;
                                    if (!z) {
                                        nwaVar.i0 = z5 ? 1.0f : 0.0f;
                                    }
                                    nwaVar.invalidate();
                                    break;
                                }
                            }
                        } else {
                            wca wcaVar = (wca) view7;
                            hrd.h(fqd.X5, null, wcaVar);
                            rwa rwaVar = wcaVar.a;
                            int i14 = rwaVar.getMessage() == null ? 0 : rwaVar.getMessage().i1();
                            rwaVar.c(E, true);
                            int i15 = rwaVar.getMessage().i1();
                            fp4Var.a = hh7.E0(rwaVar.getMessage().k);
                            fp4Var.b = i15;
                            rwaVar.b(zcaVar.M.b(fp4Var), i14 == E.i1());
                            z = i14 == E.i1();
                            if (rwaVar.S != z5) {
                                rwaVar.S = z5;
                                if (!z) {
                                    rwaVar.T = z5 ? 1.0f : 0.0f;
                                }
                                rwaVar.invalidate();
                                break;
                            }
                        }
                    }
                } else {
                    kh5 kh5Var = (kh5) view7;
                    if (i != zcaVar.s) {
                        if (i == zcaVar.y) {
                            kh5Var.b(oo6.M0(2131745926, null), oo6.M0(2131745051, null), new py8(this, (byte) 21));
                            break;
                        }
                    } else {
                        String M0 = oo6.M0(2131751267, null);
                        boolean equals = kh5Var.getText().equals(M0);
                        boolean z6 = zcaVar.L;
                        if (!equals) {
                            kh5Var.b(M0, z6 ? oo6.M0(2131746998, null) : oo6.M0(2131745614, null), new yca(this));
                            break;
                        } else {
                            String M02 = z6 ? oo6.M0(2131746998, null) : oo6.M0(2131745614, null);
                            boolean z7 = zcaVar.L;
                            mk mkVar = kh5Var.b;
                            mkVar.c(M02, true, z7);
                            mkVar.setVisibility(0);
                            break;
                        }
                    }
                }
                break;
            case 12:
                View view8 = qo9Var.a;
                nda ndaVar = (nda) obj;
                ArrayList arrayList2 = ndaVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    kda kdaVar = (kda) arrayList2.get(i);
                    mda mdaVar = (mda) view8;
                    kl9 kl9Var = mdaVar.d;
                    boolean z8 = kl9Var == null || !kl9Var.equals(kdaVar.a);
                    if (z8) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = kdaVar.a.g();
                        tL_reactionCount.count = kdaVar.b;
                        nda ndaVar2 = mdaVar.s;
                        lda ldaVar2 = new lda(mdaVar, ndaVar2.a, mdaVar, tL_reactionCount, ndaVar2.c);
                        mdaVar.a = ldaVar2;
                        ldaVar2.E.d(an.M(29.0f), an.M(100.0f));
                        ldaVar = mdaVar.a;
                        ldaVar.p = true;
                        ldaVar.R = true;
                    } else {
                        ldaVar = mdaVar.a;
                        ldaVar.v = kdaVar.b;
                    }
                    mdaVar.d = kdaVar.a;
                    if (!z8) {
                        ldaVar.e = ldaVar.z;
                    }
                    ldaVar.z = an.M(44.33f);
                    mdaVar.a.t = !TextUtils.isEmpty(kdaVar.c);
                    lda ldaVar3 = mdaVar.a;
                    boolean z9 = ldaVar3.t;
                    hp hpVar = ldaVar3.F;
                    if (z9) {
                        hpVar.t(o24.m(kdaVar.c, hpVar.a.getFontMetricsInt(), false, null, 0), !z8, true);
                    } else if (hpVar != null) {
                        hpVar.t("", !z8, true);
                    }
                    mdaVar.a.getClass();
                    mdaVar.a.E.c(kdaVar.b, !z8);
                    lda ldaVar4 = mdaVar.a;
                    if (ldaVar4.E != null && (ldaVar4.v > 0 || ldaVar4.t)) {
                        float f = ldaVar4.z;
                        float M = an.M(mdaVar.a.t ? 4.0f : 0.0f) + ((int) Math.ceil(r5.l));
                        lda ldaVar5 = mdaVar.a;
                        ldaVar4.z = (int) (M + ldaVar5.F.d + f);
                        ldaVar4 = ldaVar5;
                    }
                    if (z8) {
                        ldaVar4.e = ldaVar4.z;
                    }
                    ldaVar4.A = an.M(28.0f);
                    lda ldaVar6 = mdaVar.a;
                    ldaVar6.o = mdaVar.e;
                    if (mdaVar.r) {
                        ldaVar6.a();
                    }
                    if (!z8) {
                        mdaVar.requestLayout();
                    }
                    ((mda) view8).a(kdaVar.a.h == ndaVar.h, false);
                    break;
                }
                break;
            case 13:
                int[] iArr = ((hdb) obj).R2;
                int length2 = (iArr.length - 1) - i;
                e01 e01Var = (e01) qo9Var.a;
                int i16 = iArr[length2];
                if (e01Var.a != i16) {
                    e01Var.a = i16;
                    e01Var.requestLayout();
                    break;
                }
                break;
            case 14:
                y2e y2eVar = (y2e) qo9Var.a;
                x2e x2eVar = (x2e) ((a3e) obj).a0.get(i);
                a3e a3eVar = y2eVar.s;
                vg0 vg0Var2 = y2eVar.a;
                x2e x2eVar2 = y2eVar.e;
                z = x2eVar2 != null && x2eVar2.a == x2eVar.a && Objects.equals(x2eVar2.b, x2eVar.b);
                if (a3eVar.d0 >= 1.0f && a3eVar.n0 == null) {
                    y2eVar.setScaleX(1.0f);
                    y2eVar.setScaleY(1.0f);
                    y2eVar.setAlpha(1.0f);
                }
                y2eVar.e = x2eVar;
                if (!z) {
                    vg0Var2.setAnimatedEmojiDrawable(null);
                    y2eVar.h = null;
                    y2eVar.n = 0;
                    if (x2eVar.a != 0) {
                        y2eVar.f = null;
                        vg0Var2.setVisibility(0);
                        pn pnVar = new pn(3, a3eVar.a, x2eVar.a);
                        y2eVar.h = pnVar;
                        vg0Var2.setAnimatedEmojiDrawable(pnVar);
                    } else {
                        y2eVar.f = oo6.M0(x2eVar.b.booleanValue() ? 2131743440 : 2131743439, null);
                        vg0Var2.setVisibility(8);
                    }
                    y2eVar.setContentDescription(y2eVar.f);
                }
                y2eVar.a(z);
                y2eVar.requestLayout();
                y2eVar.invalidate();
                break;
            default:
                ((q1f) qo9Var.a).a = WallpapersListActivity.m0[i];
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        View view3;
        View view4;
        ye6 ye6Var;
        View view5;
        View iuaVar;
        FrameLayout frameLayout;
        byte b = this.c;
        byte b2 = 3;
        final byte b3 = 1;
        final byte b4 = 0;
        Object obj = this.d;
        switch (b) {
            case 0:
                Context context = viewGroup.getContext();
                fd fdVar = (fd) obj;
                int q1 = fqd.q1(0.5f, fqd.u0(fqd.y8, fdVar.d));
                int i2 = 55;
                if (i == 0) {
                    view = new ed(fdVar, context);
                } else if (i == 1) {
                    view = new dd(fdVar, context);
                } else if (i == 3) {
                    TextView k = dd9.k(context, 1, 13.0f);
                    k.setTypeface(an.o());
                    k.setTextColor(q1);
                    k.setSingleLine();
                    k.setGravity((oo6.a0 ? (byte) 5 : (byte) 3) | 80);
                    k.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(3.0f));
                    i2 = 26;
                    view = k;
                } else {
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 14.0f);
                    textView.setTextColor(q1);
                    textView.setGravity((oo6.a0 ? (byte) 5 : (byte) 3) | 16);
                    textView.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
                    textView.setText(oo6.M0(2131754270, null));
                    view = textView;
                    i2 = 48;
                }
                view.setLayoutParams(new co9(-1, i == 0 ? -2 : an.M(i2)));
                return new zm9(view);
            case 1:
                return new zm9(((f01) obj).R1);
            case 2:
                th1 th1Var = (th1) obj;
                if (i == 0) {
                    return new zm9(new mr5(th1Var.getParentActivity()));
                }
                if (i == 1) {
                    sh1 sh1Var = new sh1(th1Var, th1Var.getParentActivity());
                    sh1Var.setTag(-33024);
                    return new zm9(sh1Var);
                }
                if (i == 2) {
                    return new zm9(new ond(th1Var.getParentActivity()));
                }
                if (i == 3) {
                    return new zm9(new nh1(th1Var, th1Var.getParentActivity()));
                }
                if (i == 4) {
                    return new zm9(new mh1(this, th1Var.getParentActivity(), th1Var.getResourceProvider()));
                }
                return null;
            case 3:
                od2 od2Var = (od2) obj;
                bqd bqdVar = od2Var.r2;
                if (i == 0) {
                    return new zm9(new mr5(od2Var.getContext(), bqdVar));
                }
                if (i == 1) {
                    return new zm9(new mh1(this, od2Var.getContext(), bqdVar));
                }
                if (i == 2) {
                    return new zm9(new ond(12, bqdVar, od2Var.getContext()));
                }
                return null;
            case 4:
                jl3 jl3Var = (jl3) obj;
                if (i == 0) {
                    view2 = jl3Var.X1;
                } else if (i == 2) {
                    View view6 = jl3Var.Y1;
                    co9 co9Var = new co9(-1, -2);
                    int i3 = jl3Var.v0;
                    ((ViewGroup.MarginLayoutParams) co9Var).leftMargin = i3;
                    ((ViewGroup.MarginLayoutParams) co9Var).rightMargin = i3;
                    view6.setLayoutParams(co9Var);
                    view2 = view6;
                } else {
                    ond ondVar = new ond(viewGroup.getContext());
                    ondVar.setFixedSize(12);
                    int i4 = fqd.U6;
                    ColorDrawable colorDrawable = new ColorDrawable(fqd.v0(null, i4, false));
                    hrd.x(ondVar, colorDrawable, i4, null, PorterDuff.Mode.SRC_IN);
                    jr2 jr2Var = new jr2(colorDrawable, fqd.Y0(viewGroup.getContext(), R.drawable.greydivider_bottom, fqd.V6));
                    jr2Var.x = true;
                    ondVar.setBackgroundDrawable(jr2Var);
                    view2 = ondVar;
                }
                return new zm9(view2);
            case 5:
                tg4 tg4Var = (tg4) obj;
                bqd bqdVar2 = tg4Var.a;
                if (i == 0) {
                    view3 = new qg4(tg4Var, tg4Var.getContext());
                } else if (i == 2) {
                    view3 = new ns4(tg4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context2 = tg4Var.getContext();
                    sg4 sg4Var = new sg4(context2);
                    ImageView imageView = new ImageView(context2);
                    sg4Var.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    sg4Var.addView(imageView, hyg.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context2);
                    sg4Var.a = textView2;
                    textView2.setTypeface(an.o());
                    hrd.X(textView2, fqd.A6, bqdVar2);
                    textView2.setTextSize(1, 14.0f);
                    sg4Var.addView(textView2, hyg.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView3 = new TextView(context2);
                    sg4Var.b = textView3;
                    hrd.X(textView3, fqd.s6, bqdVar2);
                    textView3.setTextSize(1, 14.0f);
                    sg4Var.addView(textView3, hyg.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view3 = sg4Var;
                }
                return cz6.h(view3, view3, -1, -2);
            case 6:
                cq4 cq4Var = new cq4(viewGroup.getContext(), ((fq4) obj).r2);
                eq4 eq4Var = new eq4(cq4Var);
                eq4Var.v = cq4Var;
                cq4Var.setLayoutParams(new co9(-2, an.M(30.0f)));
                return eq4Var;
            case 7:
                c65 c65Var = (c65) obj;
                if (i == 2) {
                    x55 x55Var = new x55(c65Var, viewGroup.getContext());
                    x55Var.setLayoutParams(new co9(-1, -2));
                    return new zm9(x55Var);
                }
                View a65Var = i == 0 ? new a65(c65Var, viewGroup.getContext()) : new z55(c65Var, viewGroup.getContext());
                a65Var.setLayoutParams(new co9(-1, an.M(44.0f)));
                return new zm9(a65Var);
            case 8:
                qi7 qi7Var = new qi7(viewGroup.getContext());
                qi7Var.setLayoutParams(new co9(-1, an.M(50.0f)));
                return new zm9(qi7Var);
            case 9:
                bqd bqdVar3 = ((h58) obj).f;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    g58 g58Var = new g58(context3);
                    RadioButton radioButton = new RadioButton(context3);
                    g58Var.b = radioButton;
                    radioButton.setSize(an.M(20.0f));
                    hrd.O(radioButton, fqd.a7, fqd.b7, bqdVar3);
                    boolean z = oo6.a0;
                    g58Var.addView(radioButton, hyg.d(22, 22.0f, (z ? 5 : 3) | 16, z ? 0 : 20, 0.0f, z ? (byte) 20 : (byte) 0, 0.0f));
                    vk2 vk2Var = new vk2(24, bqdVar3, context3);
                    g58Var.c = vk2Var;
                    int i5 = fqd.X5;
                    vk2Var.b(-1, i5, fqd.e7);
                    vk2Var.setDrawUnchecked(false);
                    vk2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = oo6.a0;
                    g58Var.addView(vk2Var, hyg.d(26, 26.0f, (z2 ? 5 : 3) | 16, z2 ? 0 : 18, 0.0f, z2 ? 18 : 0, 0.0f));
                    vk2Var.a(true, false);
                    TextView textView4 = new TextView(context3);
                    g58Var.a = textView4;
                    hrd.X(textView4, fqd.A6, bqdVar3);
                    g09.x(textView4, 1, 16.0f, 1, 1);
                    textView4.setSingleLine(true);
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity((oo6.a0 ? 5 : 3) | 16);
                    boolean z3 = oo6.a0;
                    g58Var.addView(textView4, hyg.d(-2, -2.0f, (z3 ? (byte) 5 : (byte) 3) | 16, z3 ? 23 : 61, 0.0f, z3 ? 61 : 23, 0.0f));
                    hrd.h(i5, bqdVar3, g58Var);
                    view4 = g58Var;
                } else if (i == 2) {
                    x63 x63Var = new x63(70, bqdVar3, context3);
                    x63Var.d = (byte) 61;
                    hrd.h(fqd.X5, bqdVar3, x63Var);
                    view4 = x63Var;
                } else if (i != 3) {
                    mr5 mr5Var = new mr5(context3, bqdVar3);
                    hrd.h(fqd.X5, bqdVar3, mr5Var);
                    view4 = mr5Var;
                } else {
                    view4 = new iua(context3, (dd9) null);
                }
                return cz6.h(view4, view4, -1, -2);
            case 10:
                Context context4 = viewGroup.getContext();
                j19 j19Var = (j19) obj;
                View Y0 = j19Var.Y0(context4, i);
                if (Y0 != null) {
                    return cz6.h(Y0, Y0, -1, -2);
                }
                if (i != 0) {
                    if (i != 2) {
                        if (i == 3) {
                            view5 = new fa2(context4, r5);
                        } else if (i == 4) {
                            iuaVar = new t1(context4, (byte) 0);
                        } else if (i != 5) {
                            view5 = new i19(this, context4, j19Var.K0);
                        } else {
                            nnd nndVar = new nnd(context4, j19Var.K0);
                            nndVar.setBackground(true);
                            String M0 = oo6.M0(2131749351, "GiftPremiumPrivacyPolicyAndTerms");
                            int i6 = fqd.Rc;
                            nndVar.setText(an.L2(an.S2(M0, i6, 0, new Runnable(this) { // from class: h19
                                public final /* synthetic */ zc b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b4;
                                    zc zcVar = this.b;
                                    switch (b5) {
                                        case 0:
                                            f31.u(((j19) zcVar.d).n2.getParentActivity(), oo6.M0(2131743645, null));
                                            break;
                                        default:
                                            f31.u(((j19) zcVar.d).n2.getParentActivity(), oo6.M0(2131746347, null));
                                            break;
                                    }
                                }
                            }, null), an.S2(oo6.M0(2131749352, "GiftPremiumPrivacyPolicy"), i6, 0, new Runnable(this) { // from class: h19
                                public final /* synthetic */ zc b;

                                {
                                    this.b = this;
                                }

                                @Override // java.lang.Runnable
                                public final void run() {
                                    byte b5 = b3;
                                    zc zcVar = this.b;
                                    switch (b5) {
                                        case 0:
                                            f31.u(((j19) zcVar.d).n2.getParentActivity(), oo6.M0(2131743645, null));
                                            break;
                                        default:
                                            f31.u(((j19) zcVar.d).n2.getParentActivity(), oo6.M0(2131746347, null));
                                            break;
                                    }
                                }
                            }, null), "%1$s"));
                            ye6Var = nndVar;
                        }
                        view5.setLayoutParams(new co9(-1, -2));
                        j19Var.U0(i, view5);
                        return new zm9(view5);
                    }
                    int i7 = fqd.U6;
                    iuaVar = new iua(context4, fqd.u0(i7, j19Var.K0), 0);
                    hrd.h(i7, j19Var.K0, iuaVar);
                    view5 = iuaVar;
                    view5.setLayoutParams(new co9(-1, -2));
                    j19Var.U0(i, view5);
                    return new zm9(view5);
                }
                tqd tqdVar = new tqd((byte) 10, context4, this);
                j19Var.m2 = tqdVar;
                tqdVar.setOrientation(1);
                View view7 = j19Var.v2;
                if (view7 == null) {
                    j19Var.l2 = new pg4(context4, b3, b4, b2);
                    Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    int i8 = fqd.vk;
                    canvas.drawColor(fr2.f(0.5f, fqd.u0(i8, j19Var.K0), fqd.u0(fqd.b5, j19Var.K0)));
                    j19Var.l2.setBackgroundBitmap(createBitmap);
                    z15 z15Var = j19Var.l2.b;
                    z15Var.z = i8;
                    z15Var.A = fqd.uk;
                    z15Var.b();
                    tqdVar.addView(j19Var.l2, hyg.r(q28.p2, q28.p2, 1));
                } else {
                    if (view7.getParent() != null) {
                        ((ViewGroup) j19Var.v2.getParent()).removeView(j19Var.v2);
                    }
                    j19Var.V0(tqdVar);
                }
                if (j19Var.H2 == null) {
                    FrameLayout frameLayout2 = new FrameLayout(context4);
                    j19Var.H2 = frameLayout2;
                    frameLayout2.setClipChildren(false);
                    Integer num = j19Var.o2;
                    new PorterDuffColorFilter(num == null ? fqd.u0(fqd.p6, j19Var.K0) : num.intValue(), PorterDuff.Mode.SRC_IN);
                    j19Var.I2 = new nj6[2];
                    int i9 = 0;
                    while (i9 < 2) {
                        j19Var.I2[i9] = new v41(context4, j19Var.K0, (byte) 5);
                        j19Var.I2[i9].setVisibility(i9 == 0 ? 0 : 8);
                        j19Var.I2[i9].setTextSize(1, 16.0f);
                        j19Var.I2[i9].setTypeface(an.o());
                        j19Var.I2[i9].setGravity(1);
                        hrd.X(j19Var.I2[i9], fqd.A6, j19Var.K0);
                        hrd.G(j19Var.I2[i9], fqd.D6, j19Var.K0);
                        j19Var.H2.addView(j19Var.I2[i9], hyg.c(-2.0f, -1));
                        i9++;
                    }
                }
                if (j19Var.H2.getParent() != null) {
                    ((ViewGroup) j19Var.H2.getParent()).removeView(j19Var.H2);
                }
                tqdVar.addView(j19Var.H2, hyg.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                if (j19Var.J2 == null) {
                    nj6 nj6Var = new nj6(j19Var.getContext(), j19Var.K0);
                    j19Var.J2 = nj6Var;
                    nj6Var.setTextSize(1, 14.0f);
                    j19Var.J2.setGravity(1);
                    hrd.X(j19Var.J2, fqd.A6, j19Var.K0);
                    hrd.G(j19Var.J2, fqd.D6, j19Var.K0);
                }
                if (j19Var.J2.getParent() != null) {
                    ((ViewGroup) j19Var.J2.getParent()).removeView(j19Var.J2);
                }
                tqdVar.addView(j19Var.J2, hyg.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                j19Var.a1(false);
                j19Var.k2 = new yb(context4, r11);
                ye6 ye6Var2 = new ye6((byte) 14, context4, this);
                ye6Var2.setClipChildren(false);
                ye6Var2.addView(j19Var.k2);
                ye6Var2.addView(tqdVar);
                pg4 pg4Var = j19Var.l2;
                ye6Var = ye6Var2;
                if (pg4Var != null) {
                    pg4Var.setStarParticlesView(j19Var.k2);
                    ye6Var = ye6Var2;
                }
                view5 = ye6Var;
                view5.setLayoutParams(new co9(-1, -2));
                j19Var.U0(i, view5);
                return new zm9(view5);
            case 11:
                if (i == 0) {
                    frameLayout = new kh5(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context5 = viewGroup.getContext();
                    wca wcaVar = new wca(context5);
                    rwa rwaVar = new rwa(2, null, context5);
                    wcaVar.a = rwaVar;
                    rwaVar.r.setVisibility(8);
                    wcaVar.addView(rwaVar);
                    frameLayout = wcaVar;
                } else {
                    frameLayout = new xca(0, null, viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new co9(-1, -2));
                return new zm9(frameLayout);
            case 12:
                nda ndaVar = (nda) obj;
                return new zm9(new mda(ndaVar, ndaVar.getContext()));
            case 13:
                e01 e01Var = new e01(((hdb) obj).getContext());
                e01Var.a = 0;
                return new zm9(e01Var);
            case 14:
                y2e y2eVar = new y2e((a3e) obj, viewGroup.getContext());
                y2eVar.setLayoutParams(new co9(-2, -1));
                return new zm9(y2eVar);
            default:
                u1f u1fVar = (u1f) obj;
                return new zm9(new q1f(u1fVar.I, u1fVar.c));
        }
    }

    @Override // un9
    public final void y(qo9 qo9Var) {
        switch (this.c) {
            case 12:
                nda ndaVar = (nda) this.d;
                ArrayList arrayList = ndaVar.r;
                int b = qo9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    ((mda) qo9Var.a).a(((kda) arrayList.get(b)).a.h == ndaVar.h, false);
                    break;
                }
                break;
        }
    }

    private final void F(qo9 qo9Var, int i) {
    }

    private final void G(qo9 qo9Var, int i) {
    }
}
