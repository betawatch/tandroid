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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zc extends no9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ zc(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // no9
    public final boolean D(pp9 pp9Var) {
        switch (this.c) {
            case 0:
                return pp9Var.f == 0;
            case 1:
                return false;
            case 2:
                return pp9Var.f == 4;
            case 3:
                return pp9Var.f == 1;
            case 4:
            case 5:
                return false;
            case 6:
                return true;
            case 7:
                int i = pp9Var.f;
                if (i != 1) {
                    if (i != 0) {
                        return false;
                    }
                    d65 d65Var = (d65) this.d;
                    if (d65Var.k1 != 0 && d65Var.o1 != Integer.MAX_VALUE) {
                        return false;
                    }
                }
                return true;
            case 8:
                return true;
            case 9:
                int i2 = pp9Var.f;
                return i2 == 0 || i2 == 2;
            case 10:
                return pp9Var.f == 1;
            case 11:
                int i3 = pp9Var.f;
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

    public final vh7 E(int i) {
        yda ydaVar = (yda) this.d;
        int i2 = ydaVar.w;
        if (i >= i2 && i < ydaVar.x) {
            return (vh7) ydaVar.e.get(i - i2);
        }
        int i3 = ydaVar.H;
        if (i < i3 || i >= ydaVar.I) {
            return null;
        }
        return (vh7) ydaVar.f.get(i - i3);
    }

    public final void H(int i, int i2) {
        int[] iArr = ((geb) this.d).R2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    @Override // to9
    public final int b() {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((fd) obj).V.size();
            case 1:
                return 1;
            case 2:
                uh1 uh1Var = (uh1) obj;
                oo9 oo9Var = uh1Var.b;
                ArrayList arrayList = uh1Var.w;
                if (oo9Var != null) {
                    ArrayList arrayList2 = oo9Var.O2;
                    if (arrayList2 != null) {
                        arrayList2.clear();
                    } else {
                        oo9Var.O2 = new ArrayList();
                    }
                    if (arrayList.size() > 0) {
                        uh1Var.b.O2.add(Long.valueOf(an.y2(3, arrayList.size() + 3)));
                    }
                }
                return (arrayList.size() > 0 ? arrayList.size() + 2 : 0) + 3;
            case 3:
                return ((pd2) obj).l3.R.size() + 2;
            case 4:
                return ((kl3) obj).a2.h() ? 1 : 3;
            case 5:
                return ((ug4) obj).d.size();
            case 6:
                return ((gq4) obj).i3.size();
            case 7:
                ArrayList arrayList3 = ((d65) obj).m1;
                return (arrayList3.isEmpty() ? 0 : arrayList3.size() + 1) + 1;
            case 8:
                return ((fj7) obj).c.size();
            case 9:
                return ((v58) obj).h;
            case 10:
                return ((j29) obj).Z1;
            case 11:
                return ((yda) obj).r;
            case 12:
                return ((mea) obj).r.size();
            case 13:
                return ((geb) obj).R2.length;
            case 14:
                return ((n4e) obj).a0.size();
            default:
                return 12;
        }
    }

    @Override // to9
    public final long c(int i) {
        t58 t58Var;
        switch (this.c) {
            case 9:
                v58 v58Var = (v58) this.d;
                int i2 = v58Var.H;
                if (i < i2 || i >= v58Var.I) {
                    int i3 = v58Var.n;
                    t58Var = (i < i3 || i >= v58Var.r) ? null : (t58) v58Var.a.get(i - i3);
                } else {
                    t58Var = (t58) v58Var.b.get(i - i2);
                }
                if (t58Var != null) {
                    return t58Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == v58Var.y) {
                    return 2L;
                }
                if (i == v58Var.s) {
                    return 3L;
                }
                if (i == v58Var.w) {
                    return 4L;
                }
                if (i == v58Var.x) {
                    return 5L;
                }
                throw new RuntimeException();
            default:
                return super.c(i);
        }
    }

    @Override // to9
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
                    return i <= ((pd2) obj).l3.R.size() ? 1 : 2;
                }
                return 0;
            case 4:
                return i;
            case 5:
                return ((sg4) ((ug4) obj).d.get(i)).a;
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
                v58 v58Var = (v58) obj;
                if (i < v58Var.H || i >= v58Var.I) {
                    if (i == 0 || i == v58Var.y) {
                        return 1;
                    }
                    if (i == v58Var.s) {
                        return 2;
                    }
                    if (i == v58Var.w || i == v58Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 10:
                j29 j29Var = (j29) obj;
                if (i != j29Var.a2) {
                    if (i >= j29Var.b2 && i < j29Var.c2) {
                        return j29Var.W0();
                    }
                    if (i >= j29Var.d2 && i < j29Var.e2) {
                        return 1;
                    }
                    if (i == j29Var.f2) {
                        return 2;
                    }
                    if (i == j29Var.g2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == j29Var.h2) {
                        return 5;
                    }
                }
                return 0;
            case 11:
                yda ydaVar = (yda) obj;
                if (i == ydaVar.s || i == ydaVar.y) {
                    return 0;
                }
                vh7 E = E(i);
                return (E == null || !E.U3()) ? 1 : 2;
        }
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        bic bicVar;
        byte b;
        String l;
        boolean z;
        kea keaVar;
        byte b2 = this.c;
        String str = null;
        r12 = null;
        t58 t58Var = null;
        Object obj = this.d;
        switch (b2) {
            case 0:
                fd fdVar = (fd) obj;
                cd cdVar = (cd) fdVar.V.get(i);
                View view = pp9Var.a;
                if ((view instanceof ed) && (bicVar = cdVar.b) != null) {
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
                    edVar.a(bicVar, TextUtils.equals(bicVar.id, str));
                    break;
                } else if (cdVar.a == 3 && (view instanceof TextView)) {
                    ((TextView) view).setText(cdVar.c);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                uh1 uh1Var = (uh1) obj;
                long j = uh1Var.y;
                int i2 = pp9Var.f;
                View view2 = pp9Var.a;
                if (i2 == 0) {
                    ((or5) view2).setText(qo6.M0(i == 0 ? j != 0 ? 2131752928 : 2131745054 : 2131743091, null));
                    break;
                } else if (i2 == 2) {
                    ((xod) view2).setText(qo6.M0(j != 0 ? 2131752880 : 2131743090, null));
                    break;
                } else if (i2 == 3) {
                    uh1Var.n = true;
                    oh1 oh1Var = (oh1) view2;
                    uh1Var.H = oh1Var;
                    oh1Var.a.setText(uh1Var.r);
                    uh1Var.n = false;
                    break;
                } else if (i2 == 4) {
                    cgc cgcVar = (cgc) uh1Var.w.get(i - 4);
                    qh1 qh1Var = (qh1) view2;
                    if (cgcVar.editable) {
                        uh1Var.I = qh1Var;
                    } else if (uh1Var.I == qh1Var) {
                        uh1Var.I = null;
                    }
                    qh1Var.a(cgcVar, i < b() - 2, false, uh1Var.y);
                    break;
                }
                break;
            case 3:
                pd2 pd2Var = (pd2) obj;
                qd2 qd2Var = pd2Var.l3;
                int i3 = pp9Var.f;
                View view3 = pp9Var.a;
                if (i3 == 0) {
                    or5 or5Var = (or5) view3;
                    qsd.h(ord.X5, pd2Var.r2, or5Var);
                    or5Var.setText(qo6.M0(qd2Var.u0 ? 2131752371 : 2131743093, null));
                    break;
                } else if (i3 == 1) {
                    cgc cgcVar2 = (cgc) qd2Var.R.get(i - 1);
                    qh1 qh1Var2 = (qh1) view3;
                    if (qh1Var2.M) {
                        qd2Var.S = null;
                    }
                    qh1Var2.I = !qd2Var.u0;
                    qh1Var2.a(cgcVar2, i < qd2Var.R.size(), false, 0L);
                    if (cgcVar2 != null && cgcVar2.editable) {
                        qd2Var.S = qh1Var2;
                        break;
                    }
                } else if (i3 == 2) {
                    ((xod) view3).setText(qo6.M0(qd2Var.u0 ? 2131752370 : 2131743092, null));
                    break;
                }
                break;
            case 4:
                break;
            case 5:
                ug4 ug4Var = (ug4) obj;
                ArrayList arrayList = ug4Var.d;
                if (((sg4) arrayList.get(i)).a == 1) {
                    tg4 tg4Var = (tg4) pp9Var.a;
                    tg4Var.c.setColorFilter(new PorterDuffColorFilter(ug4Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    tg4Var.c.setImageDrawable(ug4Var.getContext().getDrawable(((sg4) arrayList.get(i)).b));
                    tg4Var.a.setText(((sg4) arrayList.get(i)).c);
                    tg4Var.b.setText(((sg4) arrayList.get(i)).d);
                    break;
                }
                break;
            case 6:
                ((fq4) pp9Var).v.setData((eq4) ((gq4) obj).i3.get(i));
                break;
            case 7:
                int i4 = pp9Var.f;
                View view4 = pp9Var.a;
                if (i4 != 2) {
                    if (i != 0) {
                        z55 z55Var = (z55) ((d65) obj).m1.get(i - 1);
                        a65 a65Var = (a65) view4;
                        vg0 vg0Var = a65Var.b;
                        TextView textView = a65Var.f;
                        TextView textView2 = a65Var.e;
                        v55 v55Var = a65Var.a;
                        d65 d65Var = a65Var.h;
                        byte b3 = d65Var.k1;
                        int i5 = d65.U1;
                        HashSet hashSet = d65Var.n1;
                        v55Var.setChecked(hashSet.contains(Long.valueOf(z55Var.a)) || (b3 == 0 && hashSet.isEmpty() && !d65Var.T1));
                        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = z55Var.f;
                        c65 c65Var = a65Var.c;
                        if (stargiftattributebackdrop != null) {
                            c65Var.setVisibility(0);
                            vg0Var.setVisibility(8);
                            c65Var.c = z55Var.f;
                            c65Var.a.setShader(null);
                            c65Var.invalidate();
                        } else {
                            c65Var.setVisibility(8);
                            vg0Var.setVisibility(0);
                            TLRPC.Document document = z55Var.e;
                            if (document != null) {
                                vg0Var.k(oz5.b(document), "56_56_firstframe", oz5.c(hk4.y(document.thumbs, an.M(56.0f), false, null, false), document), "56_56", bw3.f(document, ord.U6, 0.3f, null), document);
                            } else {
                                vg0Var.c();
                            }
                        }
                        String str3 = z55Var.b;
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str3 != null ? str3 : "");
                        if (z55Var.c < 0 || b3 == 0) {
                            b = b3;
                        } else {
                            b = b3;
                            if (b != 2) {
                                spannableStringBuilder.append((CharSequence) " ");
                                int length = spannableStringBuilder.length();
                                spannableStringBuilder.append((CharSequence) Integer.toString(z55Var.c));
                                spannableStringBuilder.setSpan(new ice(an.o()), length, spannableStringBuilder.length(), 33);
                            }
                        }
                        a65Var.d.setText(spannableStringBuilder);
                        if (b == 0 && z55Var.k) {
                            textView2.setVisibility(0);
                            textView2.setText(qo6.M0(2131749972, null).toUpperCase());
                            textView2.setTypeface(an.o());
                            textView2.setTextColor(ord.u0(ord.Bi, d65Var.K0));
                            textView2.setBackground(ord.Z(an.M(4.4f), ord.u0(ord.xi, d65Var.K0)));
                            textView2.setTranslationY(an.M(1.0f));
                        } else if (b != 1 || TextUtils.isEmpty(z55Var.g)) {
                            textView2.setVisibility(8);
                        } else {
                            textView2.setTypeface(null);
                            textView2.setTranslationY(0.0f);
                            textView2.setVisibility(0);
                            textView2.setText(z55Var.g);
                            Integer num = z55Var.h;
                            int intValue = num != null ? num.intValue() : ord.u0(ord.C6, d65Var.K0);
                            textView2.setTextColor(intValue);
                            textView2.setBackground(ord.Z(an.M(7.0f), ord.q1(z55Var.h != null ? 0.15f : 0.13f, intValue)));
                        }
                        if (b != 0) {
                            textView.setVisibility(8);
                            break;
                        } else {
                            textView.setVisibility(0);
                            double d = z55Var.i;
                            if (d < 0.0d) {
                                textView.setText("—");
                                textView.setAlpha(0.5f);
                                break;
                            } else {
                                if (d >= 100.0d) {
                                    l = qo6.E(Math.round(d), ',');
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
                        b65 b65Var = (b65) view4;
                        v55 v55Var2 = b65Var.a;
                        d65 d65Var2 = b65Var.c;
                        int i6 = d65.U1;
                        v55Var2.setChecked(d65Var2.z0());
                        break;
                    }
                } else {
                    view4.requestLayout();
                    break;
                }
                break;
            case 8:
                fj7 fj7Var = (fj7) obj;
                ((ej7) pp9Var.a).a((TLObject) fj7Var.c.get(i), ((Integer) fj7Var.b.get(i)).intValue(), false);
                break;
            case 9:
                v58 v58Var = (v58) obj;
                krd krdVar = v58Var.f;
                int i7 = pp9Var.f;
                View view5 = pp9Var.a;
                if (i7 == 0) {
                    u58 u58Var = (u58) view5;
                    int i8 = v58Var.H;
                    if (i >= i8 && i < v58Var.I) {
                        t58Var = (t58) v58Var.b.get(i - i8);
                    }
                    int i9 = v58Var.n;
                    if (i >= i9 && i < v58Var.r) {
                        t58Var = (t58) v58Var.a.get(i - i9);
                    }
                    if (t58Var != null) {
                        boolean z2 = u58Var.e == t58Var;
                        boolean z3 = t58Var == v58Var.K;
                        boolean z4 = v58Var.M.get(t58Var.c) != null;
                        u58Var.e = t58Var;
                        u58Var.a.setText(t58Var.f);
                        u58Var.d = i != v58Var.I - 1;
                        u58Var.b.a(z3, z2);
                        u58Var.c.a(z4, z2);
                        break;
                    }
                } else if (i7 == 1) {
                    or5 or5Var2 = (or5) view5;
                    if (i != 0) {
                        if (i == v58Var.y) {
                            or5Var2.setText(qo6.M0(2131743738, null));
                            break;
                        }
                    } else {
                        or5Var2.setText(qo6.M0(2131743660, null));
                        break;
                    }
                } else if (i7 == 2) {
                    y63 y63Var = (y63) view5;
                    Drawable drawable = y63Var.getContext().getResources().getDrawable(R.drawable.poll_add_circle);
                    Drawable drawable2 = y63Var.getContext().getResources().getDrawable(R.drawable.poll_add_plus);
                    int i10 = ord.H6;
                    PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                    qsd.x(y63Var, drawable, i10, krdVar, mode);
                    qsd.x(y63Var, drawable2, ord.e7, krdVar, mode);
                    kr2 kr2Var = new kr2(drawable, drawable2);
                    y63Var.a.l(qo6.M0(2131743252, null), false);
                    y63Var.b.setImageDrawable(kr2Var);
                    y63Var.c = false;
                    break;
                }
                break;
            case 10:
                View view6 = pp9Var.a;
                j29 j29Var = (j29) obj;
                int i11 = j29Var.d2;
                if (i >= i11 && i < j29Var.e2) {
                    ((x19) view6).a((s29) j29Var.R1.get(i - i11), i != j29Var.e2 - 1);
                    break;
                } else if (i >= j29Var.b2 && i < j29Var.c2) {
                    j29Var.X0(view6);
                    break;
                }
                break;
            case 11:
                yda ydaVar = (yda) obj;
                gp4 gp4Var = ydaVar.N;
                int i12 = pp9Var.f;
                View view7 = pp9Var.a;
                if (i12 != 0) {
                    vh7 E = E(i);
                    if (E != null) {
                        boolean z5 = ydaVar.M.z() && i >= ydaVar.w && i < ydaVar.x;
                        if (i12 != 1) {
                            if (i12 == 2) {
                                nxa nxaVar = (nxa) view7;
                                int i1 = nxaVar.getMessage() == null ? 0 : nxaVar.getMessage().i1();
                                nxaVar.f(E, true);
                                int i13 = nxaVar.getMessage().i1();
                                gp4Var.a = vh7.E0(nxaVar.getMessage().k);
                                gp4Var.b = i13;
                                nxaVar.e(ydaVar.M.b(gp4Var), i1 == E.i1());
                                z = i1 == E.i1();
                                if (nxaVar.h0 != z5) {
                                    nxaVar.h0 = z5;
                                    if (!z) {
                                        nxaVar.i0 = z5 ? 1.0f : 0.0f;
                                    }
                                    nxaVar.invalidate();
                                    break;
                                }
                            }
                        } else {
                            vda vdaVar = (vda) view7;
                            qsd.h(ord.X5, null, vdaVar);
                            rxa rxaVar = vdaVar.a;
                            int i14 = rxaVar.getMessage() == null ? 0 : rxaVar.getMessage().i1();
                            rxaVar.c(E, true);
                            int i15 = rxaVar.getMessage().i1();
                            gp4Var.a = vh7.E0(rxaVar.getMessage().k);
                            gp4Var.b = i15;
                            rxaVar.b(ydaVar.M.b(gp4Var), i14 == E.i1());
                            z = i14 == E.i1();
                            if (rxaVar.S != z5) {
                                rxaVar.S = z5;
                                if (!z) {
                                    rxaVar.T = z5 ? 1.0f : 0.0f;
                                }
                                rxaVar.invalidate();
                                break;
                            }
                        }
                    }
                } else {
                    mh5 mh5Var = (mh5) view7;
                    if (i != ydaVar.s) {
                        if (i == ydaVar.y) {
                            mh5Var.b(qo6.M0(2131745926, null), qo6.M0(2131745051, null), new pz8(this, (byte) 21));
                            break;
                        }
                    } else {
                        String M0 = qo6.M0(2131751267, null);
                        boolean equals = mh5Var.getText().equals(M0);
                        boolean z6 = ydaVar.L;
                        if (!equals) {
                            mh5Var.b(M0, z6 ? qo6.M0(2131746998, null) : qo6.M0(2131745614, null), new xda(this));
                            break;
                        } else {
                            String M02 = z6 ? qo6.M0(2131746998, null) : qo6.M0(2131745614, null);
                            boolean z7 = ydaVar.L;
                            mk mkVar = mh5Var.b;
                            mkVar.c(M02, true, z7);
                            mkVar.setVisibility(0);
                            break;
                        }
                    }
                }
                break;
            case 12:
                View view8 = pp9Var.a;
                mea meaVar = (mea) obj;
                ArrayList arrayList2 = meaVar.r;
                if (i >= 0 && i < arrayList2.size()) {
                    jea jeaVar = (jea) arrayList2.get(i);
                    lea leaVar = (lea) view8;
                    jm9 jm9Var = leaVar.d;
                    boolean z8 = jm9Var == null || !jm9Var.equals(jeaVar.a);
                    if (z8) {
                        TLRPC.TL_reactionCount tL_reactionCount = new TLRPC.TL_reactionCount();
                        tL_reactionCount.reaction = jeaVar.a.g();
                        tL_reactionCount.count = jeaVar.b;
                        mea meaVar2 = leaVar.s;
                        kea keaVar2 = new kea(leaVar, meaVar2.a, leaVar, tL_reactionCount, meaVar2.c);
                        leaVar.a = keaVar2;
                        keaVar2.E.d(an.M(29.0f), an.M(100.0f));
                        keaVar = leaVar.a;
                        keaVar.p = true;
                        keaVar.R = true;
                    } else {
                        keaVar = leaVar.a;
                        keaVar.v = jeaVar.b;
                    }
                    leaVar.d = jeaVar.a;
                    if (!z8) {
                        keaVar.e = keaVar.z;
                    }
                    keaVar.z = an.M(44.33f);
                    leaVar.a.t = !TextUtils.isEmpty(jeaVar.c);
                    kea keaVar3 = leaVar.a;
                    boolean z9 = keaVar3.t;
                    hp hpVar = keaVar3.F;
                    if (z9) {
                        hpVar.t(p24.m(jeaVar.c, hpVar.a.getFontMetricsInt(), false, null, 0), !z8, true);
                    } else if (hpVar != null) {
                        hpVar.t("", !z8, true);
                    }
                    leaVar.a.getClass();
                    leaVar.a.E.c(jeaVar.b, !z8);
                    kea keaVar4 = leaVar.a;
                    if (keaVar4.E != null && (keaVar4.v > 0 || keaVar4.t)) {
                        float f = keaVar4.z;
                        float M = an.M(leaVar.a.t ? 4.0f : 0.0f) + ((int) Math.ceil(r5.l));
                        kea keaVar5 = leaVar.a;
                        keaVar4.z = (int) (M + keaVar5.F.d + f);
                        keaVar4 = keaVar5;
                    }
                    if (z8) {
                        keaVar4.e = keaVar4.z;
                    }
                    keaVar4.A = an.M(28.0f);
                    kea keaVar6 = leaVar.a;
                    keaVar6.o = leaVar.e;
                    if (leaVar.r) {
                        keaVar6.a();
                    }
                    if (!z8) {
                        leaVar.requestLayout();
                    }
                    ((lea) view8).a(jeaVar.a.h == meaVar.h, false);
                    break;
                }
                break;
            case 13:
                int[] iArr = ((geb) obj).R2;
                int length2 = (iArr.length - 1) - i;
                e01 e01Var = (e01) pp9Var.a;
                int i16 = iArr[length2];
                if (e01Var.a != i16) {
                    e01Var.a = i16;
                    e01Var.requestLayout();
                    break;
                }
                break;
            case 14:
                l4e l4eVar = (l4e) pp9Var.a;
                k4e k4eVar = (k4e) ((n4e) obj).a0.get(i);
                n4e n4eVar = l4eVar.s;
                vg0 vg0Var2 = l4eVar.a;
                k4e k4eVar2 = l4eVar.e;
                z = k4eVar2 != null && k4eVar2.a == k4eVar.a && Objects.equals(k4eVar2.b, k4eVar.b);
                if (n4eVar.d0 >= 1.0f && n4eVar.n0 == null) {
                    l4eVar.setScaleX(1.0f);
                    l4eVar.setScaleY(1.0f);
                    l4eVar.setAlpha(1.0f);
                }
                l4eVar.e = k4eVar;
                if (!z) {
                    vg0Var2.setAnimatedEmojiDrawable(null);
                    l4eVar.h = null;
                    l4eVar.n = 0;
                    if (k4eVar.a != 0) {
                        l4eVar.f = null;
                        vg0Var2.setVisibility(0);
                        pn pnVar = new pn(3, n4eVar.a, k4eVar.a);
                        l4eVar.h = pnVar;
                        vg0Var2.setAnimatedEmojiDrawable(pnVar);
                    } else {
                        l4eVar.f = qo6.M0(k4eVar.b.booleanValue() ? 2131743440 : 2131743439, null);
                        vg0Var2.setVisibility(8);
                    }
                    l4eVar.setContentDescription(l4eVar.f);
                }
                l4eVar.a(z);
                l4eVar.requestLayout();
                l4eVar.invalidate();
                break;
            default:
                ((f3f) pp9Var.a).a = WallpapersListActivity.m0[i];
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        View view3;
        View view4;
        af6 af6Var;
        View view5;
        View ivaVar;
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
                int q1 = ord.q1(0.5f, ord.u0(ord.y8, fdVar.d));
                int i2 = 55;
                if (i == 0) {
                    view = new ed(fdVar, context);
                } else if (i == 1) {
                    view = new dd(fdVar, context);
                } else if (i == 3) {
                    TextView k = de9.k(context, 1, 13.0f);
                    k.setTypeface(an.o());
                    k.setTextColor(q1);
                    k.setSingleLine();
                    k.setGravity((qo6.a0 ? (byte) 5 : (byte) 3) | 80);
                    k.setPadding(an.M(16.0f), 0, an.M(16.0f), an.M(3.0f));
                    i2 = 26;
                    view = k;
                } else {
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 14.0f);
                    textView.setTextColor(q1);
                    textView.setGravity((qo6.a0 ? (byte) 5 : (byte) 3) | 16);
                    textView.setPadding(an.M(16.0f), 0, an.M(16.0f), 0);
                    textView.setText(qo6.M0(2131754270, null));
                    view = textView;
                    i2 = 48;
                }
                view.setLayoutParams(new bp9(-1, i == 0 ? -2 : an.M(i2)));
                return new yn9(view);
            case 1:
                return new yn9(((f01) obj).R1);
            case 2:
                uh1 uh1Var = (uh1) obj;
                if (i == 0) {
                    return new yn9(new or5(uh1Var.getParentActivity()));
                }
                if (i == 1) {
                    th1 th1Var = new th1(uh1Var, uh1Var.getParentActivity());
                    th1Var.setTag(-33024);
                    return new yn9(th1Var);
                }
                if (i == 2) {
                    return new yn9(new xod(uh1Var.getParentActivity()));
                }
                if (i == 3) {
                    return new yn9(new oh1(uh1Var, uh1Var.getParentActivity()));
                }
                if (i == 4) {
                    return new yn9(new nh1(this, uh1Var.getParentActivity(), uh1Var.getResourceProvider()));
                }
                return null;
            case 3:
                pd2 pd2Var = (pd2) obj;
                krd krdVar = pd2Var.r2;
                if (i == 0) {
                    return new yn9(new or5(pd2Var.getContext(), krdVar));
                }
                if (i == 1) {
                    return new yn9(new nh1(this, pd2Var.getContext(), krdVar));
                }
                if (i == 2) {
                    return new yn9(new xod(12, krdVar, pd2Var.getContext()));
                }
                return null;
            case 4:
                kl3 kl3Var = (kl3) obj;
                if (i == 0) {
                    view2 = kl3Var.X1;
                } else if (i == 2) {
                    View view6 = kl3Var.Y1;
                    bp9 bp9Var = new bp9(-1, -2);
                    int i3 = kl3Var.v0;
                    ((ViewGroup.MarginLayoutParams) bp9Var).leftMargin = i3;
                    ((ViewGroup.MarginLayoutParams) bp9Var).rightMargin = i3;
                    view6.setLayoutParams(bp9Var);
                    view2 = view6;
                } else {
                    xod xodVar = new xod(viewGroup.getContext());
                    xodVar.setFixedSize(12);
                    int i4 = ord.U6;
                    ColorDrawable colorDrawable = new ColorDrawable(ord.v0(null, i4, false));
                    qsd.x(xodVar, colorDrawable, i4, null, PorterDuff.Mode.SRC_IN);
                    kr2 kr2Var = new kr2(colorDrawable, ord.Y0(viewGroup.getContext(), R.drawable.greydivider_bottom, ord.V6));
                    kr2Var.x = true;
                    xodVar.setBackgroundDrawable(kr2Var);
                    view2 = xodVar;
                }
                return new yn9(view2);
            case 5:
                ug4 ug4Var = (ug4) obj;
                krd krdVar2 = ug4Var.a;
                if (i == 0) {
                    view3 = new rg4(ug4Var, ug4Var.getContext());
                } else if (i == 2) {
                    view3 = new os4(ug4Var.getContext(), 16, (byte) 0);
                } else {
                    Context context2 = ug4Var.getContext();
                    tg4 tg4Var = new tg4(context2);
                    ImageView imageView = new ImageView(context2);
                    tg4Var.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    tg4Var.addView(imageView, tzg.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView2 = new TextView(context2);
                    tg4Var.a = textView2;
                    textView2.setTypeface(an.o());
                    qsd.X(textView2, ord.A6, krdVar2);
                    textView2.setTextSize(1, 14.0f);
                    tg4Var.addView(textView2, tzg.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView3 = new TextView(context2);
                    tg4Var.b = textView3;
                    qsd.X(textView3, ord.s6, krdVar2);
                    textView3.setTextSize(1, 14.0f);
                    tg4Var.addView(textView3, tzg.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view3 = tg4Var;
                }
                return qz6.h(view3, view3, -1, -2);
            case 6:
                dq4 dq4Var = new dq4(viewGroup.getContext(), ((gq4) obj).r2);
                fq4 fq4Var = new fq4(dq4Var);
                fq4Var.v = dq4Var;
                dq4Var.setLayoutParams(new bp9(-2, an.M(30.0f)));
                return fq4Var;
            case 7:
                d65 d65Var = (d65) obj;
                if (i == 2) {
                    y55 y55Var = new y55(d65Var, viewGroup.getContext());
                    y55Var.setLayoutParams(new bp9(-1, -2));
                    return new yn9(y55Var);
                }
                View b65Var = i == 0 ? new b65(d65Var, viewGroup.getContext()) : new a65(d65Var, viewGroup.getContext());
                b65Var.setLayoutParams(new bp9(-1, an.M(44.0f)));
                return new yn9(b65Var);
            case 8:
                ej7 ej7Var = new ej7(viewGroup.getContext());
                ej7Var.setLayoutParams(new bp9(-1, an.M(50.0f)));
                return new yn9(ej7Var);
            case 9:
                krd krdVar3 = ((v58) obj).f;
                Context context3 = viewGroup.getContext();
                if (i == 0) {
                    u58 u58Var = new u58(context3);
                    RadioButton radioButton = new RadioButton(context3);
                    u58Var.b = radioButton;
                    radioButton.setSize(an.M(20.0f));
                    qsd.O(radioButton, ord.a7, ord.b7, krdVar3);
                    boolean z = qo6.a0;
                    u58Var.addView(radioButton, tzg.d(22, 22.0f, (z ? 5 : 3) | 16, z ? 0 : 20, 0.0f, z ? (byte) 20 : (byte) 0, 0.0f));
                    wk2 wk2Var = new wk2(24, krdVar3, context3);
                    u58Var.c = wk2Var;
                    int i5 = ord.X5;
                    wk2Var.b(-1, i5, ord.e7);
                    wk2Var.setDrawUnchecked(false);
                    wk2Var.setDrawBackgroundAsArc(3);
                    boolean z2 = qo6.a0;
                    u58Var.addView(wk2Var, tzg.d(26, 26.0f, (z2 ? 5 : 3) | 16, z2 ? 0 : 18, 0.0f, z2 ? 18 : 0, 0.0f));
                    wk2Var.a(true, false);
                    TextView textView4 = new TextView(context3);
                    u58Var.a = textView4;
                    qsd.X(textView4, ord.A6, krdVar3);
                    g19.x(textView4, 1, 16.0f, 1, 1);
                    textView4.setSingleLine(true);
                    textView4.setEllipsize(TextUtils.TruncateAt.END);
                    textView4.setGravity((qo6.a0 ? 5 : 3) | 16);
                    boolean z3 = qo6.a0;
                    u58Var.addView(textView4, tzg.d(-2, -2.0f, (z3 ? (byte) 5 : (byte) 3) | 16, z3 ? 23 : 61, 0.0f, z3 ? 61 : 23, 0.0f));
                    qsd.h(i5, krdVar3, u58Var);
                    view4 = u58Var;
                } else if (i == 2) {
                    y63 y63Var = new y63(70, krdVar3, context3);
                    y63Var.d = (byte) 61;
                    qsd.h(ord.X5, krdVar3, y63Var);
                    view4 = y63Var;
                } else if (i != 3) {
                    or5 or5Var = new or5(context3, krdVar3);
                    qsd.h(ord.X5, krdVar3, or5Var);
                    view4 = or5Var;
                } else {
                    view4 = new iva(context3, (de9) null);
                }
                return qz6.h(view4, view4, -1, -2);
            case 10:
                Context context4 = viewGroup.getContext();
                j29 j29Var = (j29) obj;
                View Y0 = j29Var.Y0(context4, i);
                if (Y0 != null) {
                    return qz6.h(Y0, Y0, -1, -2);
                }
                if (i != 0) {
                    if (i != 2) {
                        if (i == 3) {
                            view5 = new ga2(context4, r5);
                        } else if (i == 4) {
                            ivaVar = new t1(context4, (byte) 0);
                        } else if (i != 5) {
                            view5 = new i29(this, context4, j29Var.K0);
                        } else {
                            wod wodVar = new wod(context4, j29Var.K0);
                            wodVar.setBackground(true);
                            String M0 = qo6.M0(2131749351, "GiftPremiumPrivacyPolicyAndTerms");
                            int i6 = ord.Rc;
                            wodVar.setText(an.L2(an.S2(M0, i6, 0, new Runnable(this) { // from class: h29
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
                                            g31.u(((j29) zcVar.d).n2.getParentActivity(), qo6.M0(2131743645, null));
                                            break;
                                        default:
                                            g31.u(((j29) zcVar.d).n2.getParentActivity(), qo6.M0(2131746347, null));
                                            break;
                                    }
                                }
                            }, null), an.S2(qo6.M0(2131749352, "GiftPremiumPrivacyPolicy"), i6, 0, new Runnable(this) { // from class: h29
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
                                            g31.u(((j29) zcVar.d).n2.getParentActivity(), qo6.M0(2131743645, null));
                                            break;
                                        default:
                                            g31.u(((j29) zcVar.d).n2.getParentActivity(), qo6.M0(2131746347, null));
                                            break;
                                    }
                                }
                            }, null), "%1$s"));
                            af6Var = wodVar;
                        }
                        view5.setLayoutParams(new bp9(-1, -2));
                        j29Var.U0(i, view5);
                        return new yn9(view5);
                    }
                    int i7 = ord.U6;
                    ivaVar = new iva(context4, ord.u0(i7, j29Var.K0), 0);
                    qsd.h(i7, j29Var.K0, ivaVar);
                    view5 = ivaVar;
                    view5.setLayoutParams(new bp9(-1, -2));
                    j29Var.U0(i, view5);
                    return new yn9(view5);
                }
                csd csdVar = new csd((byte) 10, context4, this);
                j29Var.m2 = csdVar;
                csdVar.setOrientation(1);
                View view7 = j29Var.v2;
                if (view7 == null) {
                    j29Var.l2 = new qg4(context4, b3, b4, b2);
                    Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                    Canvas canvas = new Canvas(createBitmap);
                    int i8 = ord.vk;
                    canvas.drawColor(gr2.f(0.5f, ord.u0(i8, j29Var.K0), ord.u0(ord.b5, j29Var.K0)));
                    j29Var.l2.setBackgroundBitmap(createBitmap);
                    a25 a25Var = j29Var.l2.b;
                    a25Var.z = i8;
                    a25Var.A = ord.uk;
                    a25Var.b();
                    csdVar.addView(j29Var.l2, tzg.r(e38.p2, e38.p2, 1));
                } else {
                    if (view7.getParent() != null) {
                        ((ViewGroup) j29Var.v2.getParent()).removeView(j29Var.v2);
                    }
                    j29Var.V0(csdVar);
                }
                if (j29Var.H2 == null) {
                    FrameLayout frameLayout2 = new FrameLayout(context4);
                    j29Var.H2 = frameLayout2;
                    frameLayout2.setClipChildren(false);
                    Integer num = j29Var.o2;
                    new PorterDuffColorFilter(num == null ? ord.u0(ord.p6, j29Var.K0) : num.intValue(), PorterDuff.Mode.SRC_IN);
                    j29Var.I2 = new pj6[2];
                    int i9 = 0;
                    while (i9 < 2) {
                        j29Var.I2[i9] = new w41(context4, j29Var.K0, (byte) 5);
                        j29Var.I2[i9].setVisibility(i9 == 0 ? 0 : 8);
                        j29Var.I2[i9].setTextSize(1, 16.0f);
                        j29Var.I2[i9].setTypeface(an.o());
                        j29Var.I2[i9].setGravity(1);
                        qsd.X(j29Var.I2[i9], ord.A6, j29Var.K0);
                        qsd.G(j29Var.I2[i9], ord.D6, j29Var.K0);
                        j29Var.H2.addView(j29Var.I2[i9], tzg.c(-2.0f, -1));
                        i9++;
                    }
                }
                if (j29Var.H2.getParent() != null) {
                    ((ViewGroup) j29Var.H2.getParent()).removeView(j29Var.H2);
                }
                csdVar.addView(j29Var.H2, tzg.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
                if (j29Var.J2 == null) {
                    pj6 pj6Var = new pj6(j29Var.getContext(), j29Var.K0);
                    j29Var.J2 = pj6Var;
                    pj6Var.setTextSize(1, 14.0f);
                    j29Var.J2.setGravity(1);
                    qsd.X(j29Var.J2, ord.A6, j29Var.K0);
                    qsd.G(j29Var.J2, ord.D6, j29Var.K0);
                }
                if (j29Var.J2.getParent() != null) {
                    ((ViewGroup) j29Var.J2.getParent()).removeView(j29Var.J2);
                }
                csdVar.addView(j29Var.J2, tzg.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
                j29Var.a1(false);
                j29Var.k2 = new yb(context4, r11);
                af6 af6Var2 = new af6((byte) 14, context4, this);
                af6Var2.setClipChildren(false);
                af6Var2.addView(j29Var.k2);
                af6Var2.addView(csdVar);
                qg4 qg4Var = j29Var.l2;
                af6Var = af6Var2;
                if (qg4Var != null) {
                    qg4Var.setStarParticlesView(j29Var.k2);
                    af6Var = af6Var2;
                }
                view5 = af6Var;
                view5.setLayoutParams(new bp9(-1, -2));
                j29Var.U0(i, view5);
                return new yn9(view5);
            case 11:
                if (i == 0) {
                    frameLayout = new mh5(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context5 = viewGroup.getContext();
                    vda vdaVar = new vda(context5);
                    rxa rxaVar = new rxa(2, null, context5);
                    vdaVar.a = rxaVar;
                    rxaVar.r.setVisibility(8);
                    vdaVar.addView(rxaVar);
                    frameLayout = vdaVar;
                } else {
                    frameLayout = new wda(0, null, viewGroup.getContext());
                }
                frameLayout.setLayoutParams(new bp9(-1, -2));
                return new yn9(frameLayout);
            case 12:
                mea meaVar = (mea) obj;
                return new yn9(new lea(meaVar, meaVar.getContext()));
            case 13:
                e01 e01Var = new e01(((geb) obj).getContext());
                e01Var.a = 0;
                return new yn9(e01Var);
            case 14:
                l4e l4eVar = new l4e((n4e) obj, viewGroup.getContext());
                l4eVar.setLayoutParams(new bp9(-2, -1));
                return new yn9(l4eVar);
            default:
                j3f j3fVar = (j3f) obj;
                return new yn9(new f3f(j3fVar.I, j3fVar.c));
        }
    }

    @Override // to9
    public final void y(pp9 pp9Var) {
        switch (this.c) {
            case 12:
                mea meaVar = (mea) this.d;
                ArrayList arrayList = meaVar.r;
                int b = pp9Var.b();
                if (b >= 0 && b < arrayList.size()) {
                    ((lea) pp9Var.a).a(((jea) arrayList.get(b)).a.h == meaVar.h, false);
                    break;
                }
                break;
        }
    }

    private final void F(pp9 pp9Var, int i) {
    }

    private final void G(pp9 pp9Var, int i) {
    }
}
