// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.CheckBoxBase;
import org.telegram.ui.Components.RadioButton;
import org.telegram.ui.WallpapersListActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xc extends z79 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xc(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01dd  */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [android.graphics.Typeface, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void I(z89 z89Var, int i) {
        ?? r3;
        int i2;
        String l;
        int i3 = z89Var.f;
        View view = z89Var.a;
        if (i3 == 2) {
            view.requestLayout();
            return;
        }
        if (i == 0) {
            rx4 rx4Var = (rx4) view;
            lx4 lx4Var = rx4Var.a;
            sx4 sx4Var = rx4Var.c;
            int i4 = sx4.U1;
            lx4Var.setChecked(sx4Var.z0());
            return;
        }
        px4 px4Var = (px4) ((sx4) this.d).m1.get(i - 1);
        qx4 qx4Var = (qx4) view;
        vf0 vf0Var = qx4Var.b;
        TextView textView = qx4Var.f;
        TextView textView2 = qx4Var.e;
        lx4 lx4Var2 = qx4Var.a;
        sx4 sx4Var2 = qx4Var.h;
        byte b = sx4Var2.k1;
        int i5 = sx4.U1;
        HashSet hashSet = sx4Var2.n1;
        lx4Var2.setChecked(hashSet.contains(Long.valueOf(px4Var.a)) || (b == 0 && hashSet.isEmpty() && !sx4Var2.T1));
        qwc qwcVar = px4Var.f;
        bd bdVar = qx4Var.c;
        if (qwcVar != null) {
            bdVar.setVisibility(0);
            vf0Var.setVisibility(8);
            bdVar.d = px4Var.f;
            ((Paint) bdVar.b).setShader(null);
            bdVar.invalidate();
            r3 = 0;
        } else {
            bdVar.setVisibility(8);
            vf0Var.setVisibility(0);
            dsb dsbVar = px4Var.e;
            if (dsbVar != null) {
                r3 = 0;
                vf0Var.k(vo5.b(dsbVar), "56_56_firstframe", vo5.c(sc4.y(dsbVar.thumbs, pm.M(56.0f), false, null, false), dsbVar), "56_56", iuh.e(dsbVar, eve.U6, 0.3f, null), dsbVar);
            } else {
                r3 = 0;
                vf0Var.c();
            }
        }
        String str = px4Var.b;
        if (str == null) {
            str = "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        if (px4Var.c >= 0 && b != 0 && b != 2) {
            spannableStringBuilder.append((CharSequence) " ");
            int length = spannableStringBuilder.length();
            spannableStringBuilder.append((CharSequence) Integer.toString(px4Var.c));
            spannableStringBuilder.setSpan(new wef(pm.o()), length, spannableStringBuilder.length(), 33);
        }
        qx4Var.d.setText(spannableStringBuilder);
        if (b == 0 && px4Var.k) {
            textView2.setVisibility(0);
            textView2.setText(md6.M0(2131749972, r3).toUpperCase());
            textView2.setTypeface(pm.o());
            textView2.setTextColor(eve.u0(eve.Bi, sx4Var2.K0));
            textView2.setBackground(eve.Z(pm.M(4.4f), eve.u0(eve.xi, sx4Var2.K0)));
            textView2.setTranslationY(pm.M(1.0f));
        } else {
            if (b != 1 || TextUtils.isEmpty(px4Var.g)) {
                i2 = 8;
                textView2.setVisibility(8);
                if (b == 0) {
                    textView.setVisibility(i2);
                    return;
                }
                textView.setVisibility(0);
                double d = px4Var.i;
                if (d < 0.0d) {
                    textView.setText("—");
                    textView.setAlpha(0.5f);
                    return;
                }
                if (d >= 100.0d) {
                    l = md6.E(Math.round(d), ',');
                } else {
                    double round = Math.round(d * 10.0d) / 10.0d;
                    l = round == Math.floor(round) ? Long.toString((long) round) : Double.toString(round);
                }
                textView.setText(l);
                textView.setAlpha(1.0f);
                return;
            }
            textView2.setTypeface(r3);
            textView2.setTranslationY(0.0f);
            textView2.setVisibility(0);
            textView2.setText(px4Var.g);
            Integer num = px4Var.h;
            int intValue = num != null ? num.intValue() : eve.u0(eve.C6, sx4Var2.K0);
            textView2.setTextColor(intValue);
            textView2.setBackground(eve.Z(pm.M(7.0f), eve.q1(px4Var.h != null ? 0.15f : 0.13f, intValue)));
        }
        i2 = 8;
        if (b == 0) {
        }
    }

    private final void J(z89 z89Var, int i) {
        u56 u56Var = (u56) this.d;
        int i2 = u56Var.b2;
        HashSet hashSet = u56Var.s2;
        int i3 = z89Var.f;
        View view = z89Var.a;
        if (i3 == 1) {
            jlb jlbVar = (jlb) u56Var.c2.get(i - u56Var.i2);
            nb nbVar = (nb) view;
            jlb currentChannel = nbVar.getCurrentChannel();
            nbVar.a(false, jlbVar);
            nbVar.r.a(hashSet.contains(jlbVar), currentChannel == jlbVar);
            return;
        }
        if (i3 != 9) {
            if (i3 == 3) {
                bh5 bh5Var = (bh5) view;
                if (i2 != 11 && i2 != 34) {
                    if (i2 == 2) {
                        bh5Var.setText(md6.M0(2131742038, null));
                        return;
                    } else {
                        bh5Var.setText(md6.M0(2131748669, null));
                        return;
                    }
                }
                if (u56Var.S1) {
                    bh5Var.setText(md6.M0(2131752333, null));
                    return;
                } else if (u56Var.v2.size() == 1) {
                    bh5Var.setText(md6.M0(2131752330, null));
                    return;
                } else {
                    bh5Var.setText(md6.M0(2131752329, null));
                    return;
                }
            }
            if (i3 == 4) {
                xe5 xe5Var = (xe5) view;
                if (i2 == 5) {
                    jlb jlbVar2 = (jlb) u56Var.t2.get(i - u56Var.i2);
                    xe5Var.e(jlbVar2, jlbVar2.title, (String) u56Var.u2.get(i - u56Var.i2), ((float) i) != ((float) u56Var.j2) - 1.0f);
                    xe5Var.c(hashSet.contains(jlbVar2), false);
                    return;
                } else {
                    if (i2 == 11 || i2 == 34) {
                        w8d w8dVar = (w8d) u56Var.v2.get(i - u56Var.i2);
                        ArrayList arrayList = u56Var.w2;
                        boolean z = arrayList != null && arrayList.contains(Long.valueOf(w8dVar.id));
                        mrc mrcVar = z ? new mrc() : null;
                        xe5Var.V = true;
                        xe5Var.U = mrcVar;
                        xe5Var.g();
                        xe5Var.e(w8dVar, wu2.m(0, w8dVar.first_name, w8dVar.last_name), z ? md6.M0(2131748768, null) : md6.d0(u56Var.a, w8dVar, null, null), ((float) i) != ((float) u56Var.j2) - 1.0f);
                        xe5Var.c(hashSet.contains(w8dVar), false);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        int i4 = i - u56Var.n2;
        ArrayList arrayList2 = u56Var.o2;
        if (arrayList2 == null || i4 < 0 || i4 >= arrayList2.size()) {
            return;
        }
        p56 p56Var = (p56) view;
        o56 o56Var = (o56) u56Var.o2.get(i4);
        up0 up0Var = p56Var.c;
        ImageView imageView = p56Var.a;
        nka nkaVar = p56Var.b;
        if (o56Var instanceof n56) {
            p56Var.f = (n56) o56Var;
            p56Var.e = null;
            imageView.setVisibility(8);
            nkaVar.setVisibility(8);
            up0Var.setVisibility(0);
            nka nkaVar2 = p56Var.d;
            n56 n56Var = p56Var.f;
            nkaVar2.l(md6.G(n56Var.g, n56Var.h ? "BoostLevelUnlocks" : "BoostLevel", new Object[0]), false);
            return;
        }
        if (o56Var != null) {
            p56Var.f = null;
            p56Var.e = o56Var;
            imageView.setVisibility(0);
            imageView.setImageResource(p56Var.e.a);
            nkaVar.setVisibility(0);
            o56 o56Var2 = p56Var.e;
            if (o56Var2.d != null) {
                StringBuilder sb = new StringBuilder();
                sb.append(p56Var.e.d);
                sb.append("_");
                int i5 = p56Var.e.e;
                md6.D0();
                sb.append(md6.f1(md6.D0().A.a(i5)));
                String N0 = md6.N0(sb.toString());
                if (N0.startsWith("LOC_ERR")) {
                    N0 = md6.N0(p56Var.e.d + "_other");
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
                int indexOf = N0.indexOf("%d");
                if (indexOf >= 0) {
                    spannableStringBuilder = new SpannableStringBuilder(N0);
                    SpannableString spannableString = new SpannableString(dja.k(new StringBuilder(), p56Var.e.e, ""));
                    spannableString.setSpan(new wef(pm.o()), 0, spannableString.length(), 33);
                    spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                }
                nkaVar.l(spannableStringBuilder, false);
            } else {
                String M0 = md6.M0(o56Var2.b, null);
                if (p56Var.e.c != null) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                    int indexOf2 = M0.indexOf("%s");
                    if (indexOf2 >= 0) {
                        spannableStringBuilder2 = new SpannableStringBuilder(M0);
                        SpannableString spannableString2 = new SpannableString(p56Var.e.c);
                        spannableString2.setSpan(new wef(pm.o()), 0, spannableString2.length(), 33);
                        spannableStringBuilder2.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                    }
                    nkaVar.l(spannableStringBuilder2, false);
                } else {
                    nkaVar.l(M0, false);
                }
            }
            up0Var.setVisibility(8);
        }
    }

    private final void K(z89 z89Var, int i) {
        zs7 zs7Var = (zs7) this.d;
        ave aveVar = zs7Var.f;
        int i2 = z89Var.f;
        View view = z89Var.a;
        xs7 xs7Var = null;
        if (i2 == 0) {
            ys7 ys7Var = (ys7) view;
            int i3 = zs7Var.H;
            if (i >= i3 && i < zs7Var.I) {
                xs7Var = (xs7) zs7Var.b.get(i - i3);
            }
            int i4 = zs7Var.n;
            if (i >= i4 && i < zs7Var.r) {
                xs7Var = (xs7) zs7Var.a.get(i - i4);
            }
            if (xs7Var != null) {
                boolean z = ys7Var.e == xs7Var;
                boolean z2 = xs7Var == zs7Var.K;
                boolean z3 = zs7Var.M.get(xs7Var.c) != null;
                ys7Var.e = xs7Var;
                ys7Var.a.setText(xs7Var.f);
                ys7Var.d = i != zs7Var.I - 1;
                ys7Var.b.a(z2, z);
                ys7Var.c.a(z3, z);
                return;
            }
            return;
        }
        if (i2 == 1) {
            bh5 bh5Var = (bh5) view;
            if (i == 0) {
                bh5Var.setText(md6.M0(2131743562, null));
                return;
            } else {
                if (i == zs7Var.y) {
                    bh5Var.setText(md6.M0(2131743640, null));
                    return;
                }
                return;
            }
        }
        if (i2 == 2) {
            j13 j13Var = (j13) view;
            Drawable drawable = j13Var.getContext().getResources().getDrawable(R.drawable.poll_add_circle);
            Drawable drawable2 = j13Var.getContext().getResources().getDrawable(R.drawable.poll_add_plus);
            int i5 = eve.H6;
            PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
            fwe.x(j13Var, drawable, i5, aveVar, mode);
            fwe.x(j13Var, drawable2, eve.e7, aveVar, mode);
            mm2 mm2Var = new mm2(drawable, drawable2);
            j13Var.a.l(md6.M0(2131743154, null), false);
            j13Var.b.setImageDrawable(mm2Var);
            j13Var.c = false;
        }
    }

    private final void L(z89 z89Var, int i) {
        j69 j69Var = (j69) this.d;
        int i2 = z89Var.f;
        View view = z89Var.a;
        if (i2 == 3) {
            vhc vhcVar = (vhc) j69Var.S1.get(i - 3);
            p2a p2aVar = (p2a) view;
            p2aVar.setBoost(vhcVar);
            p2aVar.c(j69Var.R1.contains(vhcVar), false);
            return;
        }
        if (i2 == 2) {
            bh5 bh5Var = (bh5) view;
            bh5Var.setTextSize(15.0f);
            bh5Var.setPadding(0, 0, 0, pm.M(2.0f));
            bh5Var.setText(md6.M0(2131753250, null));
            return;
        }
        if (i2 == 0) {
            i69 i69Var = (i69) view;
            j69Var.V1 = i69Var;
            jlb jlbVar = j69Var.T1;
            x76 x76Var = i69Var.e;
            try {
                SpannableStringBuilder X2 = pm.X2(md6.G(cp0.b(), "BoostingReassignBoostTextPluralWithLink", jlbVar == null ? "" : jlbVar.title, "%3$s"));
                SpannableStringBuilder S2 = pm.S2(md6.M0(2131753275, "BoostingReassignBoostTextLink"), eve.Rc, 2, new ay0(j69Var, (byte) 4), null);
                int indexOf = TextUtils.indexOf(X2, "%3$s");
                X2.replace(indexOf, indexOf + 4, (CharSequence) S2);
                x76Var.setText(X2, TextView.BufferType.EDITABLE);
                x76Var.post(new ff7((Object) i69Var, indexOf, (byte) 17));
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }

    private final void M(z89 z89Var, int i) {
        boolean z;
        rv9 rv9Var = (rv9) this.d;
        jh4 jh4Var = rv9Var.N;
        int i2 = z89Var.f;
        View view = z89Var.a;
        if (i2 == 0) {
            u85 u85Var = (u85) view;
            if (i != rv9Var.s) {
                if (i == rv9Var.y) {
                    u85Var.b(md6.M0(2131745893, null), md6.M0(2131745018, null), new cl8(this, (byte) 21));
                    return;
                }
                return;
            }
            String M0 = md6.M0(2131751267, null);
            boolean equals = u85Var.getText().equals(M0);
            boolean z2 = rv9Var.L;
            if (!equals) {
                u85Var.b(M0, z2 ? md6.M0(2131746965, null) : md6.M0(2131745581, null), new i6(this, (byte) 15));
                return;
            }
            String M02 = z2 ? md6.M0(2131746965, null) : md6.M0(2131745581, null);
            boolean z3 = rv9Var.L;
            ek ekVar = u85Var.b;
            ekVar.c(M02, true, z3);
            ekVar.setVisibility(0);
            return;
        }
        n57 E = E(i);
        if (E != null) {
            boolean z4 = rv9Var.M.r() && i >= rv9Var.w && i < rv9Var.x;
            if (i2 == 1) {
                pv9 pv9Var = (pv9) view;
                fwe.h(eve.X5, null, pv9Var);
                aea aeaVar = pv9Var.a;
                int j1 = aeaVar.getMessage() == null ? 0 : aeaVar.getMessage().j1();
                aeaVar.c(E, true);
                int j12 = aeaVar.getMessage().j1();
                jh4Var.a = n57.E0(aeaVar.getMessage().k);
                jh4Var.b = j12;
                aeaVar.b(rv9Var.M.a(jh4Var), j1 == E.j1());
                z = j1 == E.j1();
                if (aeaVar.S != z4) {
                    aeaVar.S = z4;
                    if (!z) {
                        aeaVar.T = z4 ? 1.0f : 0.0f;
                    }
                    aeaVar.invalidate();
                    return;
                }
                return;
            }
            if (i2 == 2) {
                wda wdaVar = (wda) view;
                int j13 = wdaVar.getMessage() == null ? 0 : wdaVar.getMessage().j1();
                wdaVar.g(E, true);
                int j14 = wdaVar.getMessage().j1();
                jh4Var.a = n57.E0(wdaVar.getMessage().k);
                jh4Var.b = j14;
                wdaVar.e(rv9Var.M.a(jh4Var), j13 == E.j1());
                z = j13 == E.j1();
                if (wdaVar.h0 != z4) {
                    wdaVar.h0 = z4;
                    if (!z) {
                        wdaVar.i0 = z4 ? 1.0f : 0.0f;
                    }
                    wdaVar.invalidate();
                }
            }
        }
    }

    private final void N(z89 z89Var, int i) {
        bw9 bw9Var;
        View view = z89Var.a;
        dw9 dw9Var = (dw9) this.d;
        ArrayList arrayList = dw9Var.r;
        if (i < 0 || i >= arrayList.size()) {
            return;
        }
        aw9 aw9Var = (aw9) arrayList.get(i);
        cw9 cw9Var = (cw9) view;
        a69 a69Var = cw9Var.d;
        boolean z = a69Var == null || !a69Var.equals(aw9Var.a);
        if (z) {
            bqc bqcVar = new bqc();
            bqcVar.reaction = aw9Var.a.g();
            bqcVar.count = aw9Var.b;
            dw9 dw9Var2 = cw9Var.s;
            bw9 bw9Var2 = new bw9(cw9Var, dw9Var2.a, cw9Var, bqcVar, dw9Var2.c);
            cw9Var.a = bw9Var2;
            bw9Var2.E.d(pm.M(29.0f), pm.M(100.0f));
            bw9Var = cw9Var.a;
            bw9Var.p = true;
            bw9Var.R = true;
        } else {
            bw9Var = cw9Var.a;
            bw9Var.v = aw9Var.b;
        }
        cw9Var.d = aw9Var.a;
        if (!z) {
            bw9Var.e = bw9Var.z;
        }
        bw9Var.z = pm.M(44.33f);
        cw9Var.a.t = !TextUtils.isEmpty(aw9Var.c);
        bw9 bw9Var3 = cw9Var.a;
        boolean z2 = bw9Var3.t;
        wo woVar = bw9Var3.F;
        if (z2) {
            woVar.t(lw3.m(aw9Var.c, woVar.a.getFontMetricsInt(), false, null, 0), !z, true);
        } else if (woVar != null) {
            woVar.t("", !z, true);
        }
        cw9Var.a.getClass();
        cw9Var.a.E.c(aw9Var.b, !z);
        bw9 bw9Var4 = cw9Var.a;
        if (bw9Var4.E != null && (bw9Var4.v > 0 || bw9Var4.t)) {
            float f = bw9Var4.z;
            float M = pm.M(cw9Var.a.t ? 4.0f : 0.0f) + ((int) Math.ceil(r2.l));
            bw9 bw9Var5 = cw9Var.a;
            bw9Var4.z = (int) (M + bw9Var5.F.d + f);
            bw9Var4 = bw9Var5;
        }
        if (z) {
            bw9Var4.e = bw9Var4.z;
        }
        bw9Var4.A = pm.M(28.0f);
        bw9 bw9Var6 = cw9Var.a;
        bw9Var6.o = cw9Var.e;
        if (cw9Var.r) {
            bw9Var6.a();
        }
        if (!z) {
            cw9Var.requestLayout();
        }
        ((cw9) view).a(aw9Var.a.h == dw9Var.h, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:229:0x079e  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x07e2  */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [android.animation.ValueAnimator, java.lang.String] */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v27 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void O(z89 z89Var, int i) {
        boolean z;
        dsb dsbVar;
        int i2;
        boolean z2;
        pn pnVar;
        int cacheType;
        int cacheType2;
        x04 x04Var;
        ?? r3;
        int i3;
        ?? r11;
        boolean z3;
        String a0;
        a69 a69Var;
        int cacheType3;
        int i4;
        String str;
        d1a d1aVar = (d1a) this.d;
        ArrayList arrayList = d1aVar.K0;
        ArrayList arrayList2 = d1aVar.O0;
        ArrayList arrayList3 = d1aVar.J0;
        SparseIntArray sparseIntArray = d1aVar.A0;
        boolean z4 = d1aVar.R0;
        ArrayList arrayList4 = d1aVar.H0;
        int i5 = d1aVar.d0;
        ArrayList arrayList5 = d1aVar.Q0;
        c0a c0aVar = d1aVar.l0;
        HashSet hashSet = d1aVar.O;
        int i6 = d1aVar.c0;
        ArrayList arrayList6 = d1aVar.I0;
        int i7 = z89Var.f;
        View view = z89Var.a;
        if (i7 == 8) {
            n0a n0aVar = (n0a) view;
            n0aVar.c = i;
            n0aVar.N = hashSet.contains(0L);
            return;
        }
        ValueAnimator valueAnimator = d1aVar.Z1;
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
        if (i7 == 6) {
            TextView textView = (TextView) view;
            if (d1aVar.T0 != null) {
                long intValue = r0.intValue() * 1000;
                try {
                    Calendar calendar = Calendar.getInstance();
                    int i8 = calendar.get(6);
                    int i9 = calendar.get(1);
                    calendar.setTimeInMillis(intValue);
                    str = (calendar.get(6) == i8 && i9 == calendar.get(1)) ? md6.a0(null, null, 2131743460, md6.D0().o0().format(new Date(intValue))) : Math.abs(System.currentTimeMillis() - intValue) < 31536000000L ? md6.D0().v0().format(new Date(intValue)) : md6.D0().h0().format(new Date(intValue));
                    i4 = 1;
                } catch (Exception e) {
                    i4 = 1;
                    xc4.g(e, true);
                    str = "LOC_ERR";
                }
                Object[] objArr = new Object[i4];
                objArr[0] = str;
                textView.setText(md6.a0("EmojiStatusExpireHint", null, 2131751088, objArr));
                return;
            }
            return;
        }
        if (i7 == 0) {
            j0a j0aVar = (j0a) view;
            if (i == d1aVar.y) {
                j0aVar.a(md6.M0(2131745171, null), false);
                j0aVar.c.setVisibility(8);
                return;
            }
            if (i == d1aVar.f) {
                j0aVar.a(md6.M0(2131745892, null), false);
                j0aVar.c.setVisibility(8);
                return;
            }
            if (i == d1aVar.H) {
                j0aVar.a(md6.M0(2131744259, null), false);
                j0aVar.c.setVisibility(8);
                return;
            }
            j0aVar.c.setVisibility(8);
            if (i == d1aVar.h) {
                j0aVar.a(md6.M0(2131746632, null), false);
                return;
            }
            if (i == d1aVar.n) {
                j0aVar.a(md6.M0(2131751098, null), false);
                return;
            }
            int i10 = sparseIntArray.get(i);
            if (i10 < 0) {
                j0aVar.a(null, false);
                return;
            }
            x04 x04Var2 = (x04) arrayList5.get(i10);
            if (x04Var2.d != null) {
                ut6.e0(i6).o0(x04Var2.d, false);
                x04Var2.d = null;
            }
            j0aVar.a(x04Var2.b.title, (i5 == 5 || i5 == 7 || i5 == 6 || x04Var2.e || yhf.h(i6).p()) ? false : true);
            return;
        }
        if (i7 == 1) {
            n0a n0aVar2 = (n0a) view;
            n0aVar2.c = i;
            ImageReceiver imageReceiver = n0aVar2.h;
            int i11 = d1aVar.b;
            if (i < i11 || i >= d1aVar.c) {
                int i12 = d1aVar.I;
                a69Var = (i < i12 || i >= d1aVar.J) ? (a69) d1aVar.L0.get(i - d1aVar.d) : (a69) d1aVar.N0.get(i - i12);
            } else {
                a69Var = (a69) d1aVar.M0.get(i - i11);
            }
            if (i5 == 13) {
                n0aVar2.b = false;
                n0aVar2.y = true;
                n0aVar2.x = a69Var;
                n0aVar2.setDrawable(lw3.g(a69Var.f));
                n0aVar2.d(d1aVar.N.contains(a69Var), false);
                return;
            }
            n0aVar2.a(c0aVar);
            n0aVar2.y = true;
            n0aVar2.x = a69Var;
            n0aVar2.d(d1aVar.N.contains(a69Var), false);
            n0aVar2.b = false;
            if (a69Var.b || a69Var.f == null) {
                n0aVar2.r = false;
                n0aVar2.e = new pn(a69Var.g, (Paint.FontMetricsInt) null);
                n0aVar2.d = null;
                n0aVar2.f.f();
                imageReceiver.f();
                Drawable drawable = (Drawable) c0aVar.m3.get(n0aVar2.e.getDocumentId());
                if (drawable == null) {
                    cacheType3 = d1aVar.getCacheType();
                    if (cacheType3 == 3 && a69Var.e) {
                        cacheType3 = 27;
                    }
                    drawable = en.m(i6, n0aVar2.e.getDocumentId(), null, cacheType3);
                    c0aVar.m3.put(n0aVar2.e.getDocumentId(), drawable);
                }
                n0aVar2.setDrawable(drawable);
            } else {
                n0aVar2.r = true;
                tfb tfbVar = (tfb) ut6.e0(i6).r.get(a69Var.f);
                if (tfbVar != null) {
                    aeb e2 = iuh.e(tfbVar.activate_animation, eve.g6, 0.2f, null);
                    boolean e3 = a3i.e(8200);
                    ImageReceiver imageReceiver2 = n0aVar2.f;
                    dsb dsbVar2 = tfbVar.select_animation;
                    if (e3) {
                        a69 a69Var2 = a69Var;
                        imageReceiver2.W(vo5.b(dsbVar2), "60_60_pcache", vo5.b(tfbVar.select_animation), "30_30_firstframe", null, null, e2, 0L, "tgs", a69Var2, 0);
                        a69Var = a69Var2;
                    } else {
                        imageReceiver2.X(vo5.b(dsbVar2), "60_60_firstframe", null, null, e2, 0L, "tgs", a69Var, 0);
                    }
                    ut6.e0(i6);
                    ut6.p1(imageReceiver, vo5.b(tfbVar.around_animation), w59.a());
                } else {
                    n0aVar2.f.f();
                    imageReceiver.f();
                }
                n0aVar2.e = null;
                n0aVar2.d = null;
                n0aVar2.setDrawable(null);
                m0a m0aVar = n0aVar2.L;
                if (m0aVar != null) {
                    m0aVar.setVisibility(8);
                    n0aVar2.L.setImageReceiver(null);
                }
            }
            if (!yhf.h(i6).p() && i5 == 14 && a69Var.b && a69Var.d) {
                n0aVar2.b();
                n0aVar2.L.setVisibility(0);
                n0aVar2.setEmojicon(null);
                return;
            }
            if (a69Var.e) {
                n0aVar2.setEmojicon(a69Var.f);
            } else {
                n0aVar2.setEmojicon(null);
            }
            m0a m0aVar2 = n0aVar2.L;
            if (m0aVar2 != null) {
                m0aVar2.setVisibility(4);
                return;
            }
            return;
        }
        if (i7 == 4) {
            i0a i0aVar = (i0a) view;
            int i13 = d1aVar.C0.get(i);
            x04 x04Var3 = (i13 < 0 || i13 >= arrayList5.size()) ? null : (x04) arrayList5.get(i13);
            if (i13 == -1) {
                d1aVar.K = i0aVar;
                i0aVar.a.setText("+" + ((arrayList4.size() - 40) + (z4 ? 1 : 0) + 1));
                return;
            }
            i0a i0aVar2 = d1aVar.K;
            if (x04Var3 == null) {
                if (i0aVar2 == i0aVar) {
                    d1aVar.K = null;
                    return;
                }
                return;
            } else {
                if (i0aVar2 == i0aVar) {
                    d1aVar.K = null;
                }
                TextView textView2 = i0aVar.a;
                StringBuilder sb = new StringBuilder("+");
                sb.append(x04Var3.c.size() - 23);
                textView2.setText(sb.toString());
                return;
            }
        }
        if (i7 == 5) {
            h0a h0aVar = (h0a) view;
            int i14 = d1aVar.D0.get(i);
            if (i14 < 0 || i14 >= arrayList5.size() || (x04Var = (x04) arrayList5.get(i14)) == null) {
                return;
            }
            String str2 = x04Var.b.title;
            boolean z5 = (x04Var.e || yhf.h(i6).p()) ? false : true;
            boolean z6 = x04Var.f;
            ag agVar = new ag((Object) this, (Object) x04Var, i14, (byte) 15);
            xm8 xm8Var = h0aVar.c;
            FrameLayout frameLayout = h0aVar.a;
            h0aVar.d = str2;
            if (z5) {
                i3 = 8;
                frameLayout.setVisibility(8);
                r3 = 0;
                xm8Var.setVisibility(0);
                r11 = 0;
                xm8Var.b(md6.a0("UnlockPremiumEmojiPack", null, 2131743213, str2), agVar, false);
            } else {
                r3 = 0;
                i3 = 8;
                r11 = 0;
                xm8Var.setVisibility(8);
                frameLayout.setVisibility(0);
                frameLayout.setOnClickListener(agVar);
            }
            if (z6) {
                a0 = md6.M0(2131754355, r11);
                z3 = true;
            } else {
                z3 = true;
                Object[] objArr2 = new Object[1];
                objArr2[r3] = h0aVar.d;
                a0 = md6.a0("AddStickersCount", r11, 2131754381, objArr2);
            }
            h0aVar.b.c(a0, r3, z3);
            frameLayout.setContentDescription(a0);
            ValueAnimator valueAnimator2 = h0aVar.e;
            if (valueAnimator2 != null) {
                valueAnimator2.cancel();
                h0aVar.e = r11;
            }
            frameLayout.setEnabled(!z6);
            frameLayout.setAlpha(z6 ? 0.6f : 1.0f);
            ValueAnimator valueAnimator3 = h0aVar.n;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
                h0aVar.n = null;
            }
            Boolean bool = h0aVar.h;
            if (bool == null || bool.booleanValue() != z5) {
                h0aVar.h = Boolean.valueOf(z5);
                float f = z5 ? 1.0f : 0.0f;
                h0aVar.f = f;
                frameLayout.setAlpha(1.0f - f);
                xm8Var.setAlpha(h0aVar.f);
                xm8Var.setScaleX(h0aVar.f);
                xm8Var.setScaleY(h0aVar.f);
                xm8Var.setVisibility(h0aVar.h.booleanValue() ? 0 : i3);
                return;
            }
            return;
        }
        if (i7 == 7 || i7 == 9) {
            return;
        }
        n0a n0aVar3 = (n0a) view;
        n0aVar3.s = null;
        n0aVar3.w = null;
        n0aVar3.a = false;
        n0aVar3.c = i;
        n0aVar3.setPadding(pm.M(1.0f), pm.M(1.0f), pm.M(1.0f), pm.M(1.0f));
        int size = ((i5 == 4 && d1aVar.U) || i5 == 6) ? arrayList3.size() : (i5 == 4 || i5 == 3) ? arrayList4.size() : (arrayList4.size() <= 40 || d1aVar.G0) ? arrayList4.size() + (z4 ? 1 : 0) : 40;
        if (z4) {
            if (i == (d1aVar.a != -1 ? 1 : 0) + (d1aVar.w != -1 ? 1 : 0)) {
                z2 = hashSet.contains(null);
                n0aVar3.a = true;
                n0aVar3.setPadding(pm.M(5.0f), pm.M(5.0f), pm.M(5.0f), pm.M(5.0f));
                n0aVar3.e = null;
                n0aVar3.d = null;
                n0aVar3.S = false;
                ImageReceiver imageReceiver3 = n0aVar3.f;
                if (imageReceiver3 != null) {
                    imageReceiver3.f();
                }
                pnVar = n0aVar3.e;
                if (pnVar == null) {
                    en enVar = (en) c0aVar.m3.get(pnVar.getDocumentId());
                    if (enVar == null) {
                        if (n0aVar3.e.document != null) {
                            cacheType2 = d1aVar.getCacheType();
                            enVar = en.l(i6, cacheType2, n0aVar3.e.document);
                        } else {
                            cacheType = d1aVar.getCacheType();
                            enVar = en.m(i6, n0aVar3.e.getDocumentId(), null, cacheType);
                        }
                        c0aVar.m3.put(n0aVar3.e.getDocumentId(), enVar);
                    }
                    n0aVar3.setDrawable(enVar);
                } else {
                    n0aVar3.setDrawable(null);
                }
                n0aVar3.d(z2, false);
            }
        }
        if (i5 == 13) {
            if ((i - (d1aVar.a != -1 ? 1 : 0)) - (d1aVar.w != -1 ? 1 : 0) < arrayList.size()) {
                String str3 = (String) arrayList.get(((i - (d1aVar.a != -1 ? 1 : 0)) - (d1aVar.w != -1 ? 1 : 0)) - (z4 ? 1 : 0));
                n0aVar3.b = false;
                n0aVar3.y = false;
                n0aVar3.x = a69.c(str3);
                n0aVar3.setDrawable(lw3.g(str3));
                n0aVar3.d(d1aVar.N.contains(n0aVar3.x), false);
                return;
            }
        }
        int i15 = d1aVar.a;
        int i16 = i - (i15 != -1 ? 1 : 0);
        int i17 = d1aVar.w;
        if (i16 - (i17 != -1 ? 1 : 0) < size) {
            int i18 = ((i - (i15 != -1 ? 1 : 0)) - (i17 != -1 ? 1 : 0)) - (z4 ? 1 : 0);
            if (i5 == 4 && d1aVar.U) {
                n0aVar3.c((dsb) arrayList3.get(i18), c0aVar);
            } else {
                if (i5 == 6) {
                    dsb dsbVar3 = (dsb) arrayList3.get(i18);
                    n0aVar3.c(dsbVar3, c0aVar);
                    if (dsbVar3 != null && hashSet.contains(Long.valueOf(dsbVar3.id))) {
                        z = true;
                    }
                } else {
                    pn pnVar2 = (pn) arrayList4.get(i18);
                    n0aVar3.e = pnVar2;
                    n0aVar3.d = pnVar2 == null ? null : pnVar2.document;
                    z = pnVar2 != null && hashSet.contains(Long.valueOf(pnVar2.getDocumentId()));
                    n0aVar3.S = false;
                    ImageReceiver imageReceiver4 = n0aVar3.f;
                    if (imageReceiver4 != null) {
                        imageReceiver4.f();
                    }
                }
                z2 = z;
            }
            z = false;
            z2 = z;
        } else {
            if (arrayList6.isEmpty() || (i2 = i - d1aVar.r) < 0 || i2 >= arrayList6.size()) {
                if (!arrayList2.isEmpty()) {
                    if (((((i - (d1aVar.a != -1 ? 1 : 0)) - (d1aVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) >= 0) {
                        if (((((i - (d1aVar.a != -1 ? 1 : 0)) - (d1aVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) < arrayList2.size()) {
                            pn pnVar3 = (pn) arrayList2.get(((((i - (d1aVar.a != -1 ? 1 : 0)) - (d1aVar.w != -1 ? 1 : 0)) - size) - 1) - (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1));
                            n0aVar3.e = pnVar3;
                            n0aVar3.d = pnVar3 == null ? null : pnVar3.document;
                            z = pnVar3 != null && hashSet.contains(Long.valueOf(pnVar3.getDocumentId()));
                            n0aVar3.S = false;
                            ImageReceiver imageReceiver5 = n0aVar3.f;
                            if (imageReceiver5 != null) {
                                imageReceiver5.f();
                            }
                        }
                    }
                }
                for (int i19 = 0; i19 < sparseIntArray.size(); i19++) {
                    int keyAt = sparseIntArray.keyAt(i19);
                    int valueAt = sparseIntArray.valueAt(i19);
                    x04 x04Var4 = valueAt >= 0 ? (x04) arrayList5.get(valueAt) : null;
                    if (x04Var4 != null) {
                        boolean z7 = x04Var4.h;
                        ArrayList arrayList7 = x04Var4.c;
                        int size2 = z7 ? arrayList7.size() : Math.min(arrayList7.size(), 24);
                        int i20 = (i - keyAt) - 1;
                        if (i20 >= 0 && i20 < size2 && (dsbVar = (dsb) x04Var4.c.get(i20)) != null) {
                            if (d1aVar.U) {
                                n0aVar3.c(dsbVar, d1aVar.m0);
                            } else {
                                n0aVar3.S = false;
                                ImageReceiver imageReceiver6 = n0aVar3.f;
                                if (imageReceiver6 != null) {
                                    imageReceiver6.f();
                                }
                                n0aVar3.e = new pn(dsbVar, (Paint.FontMetricsInt) null);
                            }
                            n0aVar3.d = dsbVar;
                        }
                    }
                }
                pn pnVar4 = n0aVar3.e;
                if (pnVar4 != null && hashSet.contains(Long.valueOf(pnVar4.getDocumentId()))) {
                    z = true;
                }
                z = false;
            } else {
                kxc kxcVar = (kxc) arrayList6.get(i - d1aVar.r);
                dsb b = vci.b(kxcVar);
                n0aVar3.e = new pn(b, (Paint.FontMetricsInt) null);
                n0aVar3.d = b;
                n0aVar3.s = kxcVar;
                qwc qwcVar = (qwc) nva.i(kxcVar.attributes, qwc.class);
                if (qwcVar != null) {
                    n0aVar3.w = Integer.valueOf(qwcVar.pattern_color | (-1879048192));
                }
                z = n0aVar3.e != null && hashSet.contains(Long.valueOf(kxcVar.id));
                n0aVar3.S = false;
                ImageReceiver imageReceiver7 = n0aVar3.f;
                if (imageReceiver7 != null) {
                    imageReceiver7.f();
                }
            }
            z2 = z;
        }
        pnVar = n0aVar3.e;
        if (pnVar == null) {
        }
        n0aVar3.d(z2, false);
    }

    private final void P(z89 z89Var, int i) {
        oy0 oy0Var = (oy0) z89Var.a;
        int i2 = ((bta) this.d).R2[(r1.length - 1) - i];
        if (oy0Var.a != i2) {
            oy0Var.a = i2;
            oy0Var.requestLayout();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void Q(z89 z89Var, int i) {
        boolean z;
        q6b q6bVar = (q6b) this.d;
        int i2 = q6bVar.k1;
        if (z89Var.f == 2) {
            i7b i7bVar = (i7b) z89Var.a;
            i7bVar.d(true, true);
            r2c r2cVar = (r2c) q6bVar.l1.get(i - 2);
            boolean z2 = r2cVar instanceof a3c;
            if (z2) {
                i7bVar.setUser(yhf.h(i2).f());
            } else if (r2cVar instanceof b3c) {
                i7bVar.setUser(rd7.w1(i2).b2(Long.valueOf(r2cVar.user_id)));
            } else if (r2cVar instanceof x2c) {
                i7bVar.a(0, rd7.w1(i2).O0(Long.valueOf(r2cVar.chat_id)));
            } else if (r2cVar instanceof t2c) {
                i7bVar.a(0, rd7.w1(i2).O0(Long.valueOf(r2cVar.channel_id)));
            }
            i7bVar.f.setVisibility(8);
            i7bVar.h.setVisibility(0);
            r2c r2cVar2 = q6bVar.m1;
            if (r2cVar2 != null || i != 2) {
                if ((r2cVar2 instanceof a3c ? yhf.h(q6bVar.k1).e() : pth.m(r2cVar2)) != (z2 ? yhf.h(q6bVar.k1).e() : pth.m(r2cVar))) {
                    z = false;
                    i7bVar.c(z, false);
                    i7bVar.setDivider(i != b() - 1);
                }
            }
            z = true;
            i7bVar.c(z, false);
            i7bVar.setDivider(i != b() - 1);
        }
    }

    private final void R(z89 z89Var, int i) {
        int i2;
        View view = z89Var.a;
        k6f k6fVar = (k6f) this.d;
        n6f n6fVar = k6fVar.z0;
        if (d(i) == 1) {
            u85 u85Var = (u85) view;
            if (i == k6fVar.k0) {
                u85Var.setText(md6.M0(2131743347, null));
            }
            if (i == k6fVar.n0) {
                u85Var.setText(md6.M0(2131745285, null));
            }
        }
        if (d(i) == 2) {
            d5f d5fVar = (d5f) view;
            d5fVar.setTopic((xvb) k6fVar.i0.get(i - k6fVar.l0));
            d5fVar.d = i != k6fVar.m0 - 1;
        }
        if (d(i) == 3) {
            n57 n57Var = (n57) k6fVar.j0.get(i - k6fVar.o0);
            l6f l6fVar = (l6f) view;
            l6fVar.e5 = i != k6fVar.p0 - 1;
            i2 = ((e) n6fVar).currentAccount;
            long j2 = n57.j2(i2, n57Var.k, true, false);
            if (j2 == 0) {
                j2 = 1;
            }
            xvb g = n6fVar.s.g(n6fVar.a, j2);
            if (g != null) {
                l6fVar.c0(g, n57.E0(n57Var.k), n57Var, false, false);
                l6fVar.setTopicIcon(g);
            } else {
                xc4.b("cant find topic " + j2);
            }
        }
    }

    private final void S(z89 z89Var, int i) {
        b7f b7fVar = (b7f) z89Var.a;
        a7f a7fVar = (a7f) ((d7f) this.d).a0.get(i);
        d7f d7fVar = b7fVar.s;
        vf0 vf0Var = b7fVar.a;
        a7f a7fVar2 = b7fVar.e;
        boolean z = a7fVar2 != null && a7fVar2.a == a7fVar.a && Objects.equals(a7fVar2.b, a7fVar.b);
        if (d7fVar.d0 >= 1.0f && d7fVar.n0 == null) {
            b7fVar.setScaleX(1.0f);
            b7fVar.setScaleY(1.0f);
            b7fVar.setAlpha(1.0f);
        }
        b7fVar.e = a7fVar;
        if (!z) {
            vf0Var.setAnimatedEmojiDrawable(null);
            b7fVar.h = null;
            b7fVar.n = 0;
            if (a7fVar.a != 0) {
                b7fVar.f = null;
                vf0Var.setVisibility(0);
                en enVar = new en(3, d7fVar.a, a7fVar.a);
                b7fVar.h = enVar;
                vf0Var.setAnimatedEmojiDrawable(enVar);
            } else {
                b7fVar.f = md6.M0(a7fVar.b.booleanValue() ? 2131743342 : 2131743341, null);
                vf0Var.setVisibility(8);
            }
            b7fVar.setContentDescription(b7fVar.f);
        }
        b7fVar.a(z);
        b7fVar.requestLayout();
        b7fVar.invalidate();
    }

    private final z89 T(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        sn8 sn8Var = (sn8) this.d;
        View Y0 = sn8Var.Y0(context, i);
        if (Y0 != null) {
            return tm6.k(Y0, Y0, -1, -2);
        }
        byte b = 5;
        byte b2 = 3;
        final byte b3 = 0;
        final byte b4 = 1;
        if (i == 0) {
            rve rveVar = new rve((byte) 11, context, this);
            sn8Var.m2 = rveVar;
            rveVar.setOrientation(1);
            View view2 = sn8Var.v2;
            if (view2 == null) {
                sn8Var.l2 = new g94(context, b4, b3, b2);
                Bitmap createBitmap = Bitmap.createBitmap(50, 50, Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                int i2 = eve.vk;
                canvas.drawColor(im2.f(0.5f, eve.u0(i2, sn8Var.K0), eve.u0(eve.b5, sn8Var.K0)));
                sn8Var.l2.setBackgroundBitmap(createBitmap);
                rt4 rt4Var = sn8Var.l2.b;
                rt4Var.z = i2;
                rt4Var.A = eve.uk;
                rt4Var.b();
                rveVar.addView(sn8Var.l2, f2i.r(jq7.p2, jq7.p2, 1));
            } else {
                if (view2.getParent() != null) {
                    ((ViewGroup) sn8Var.v2.getParent()).removeView(sn8Var.v2);
                }
                sn8Var.V0(rveVar);
            }
            if (sn8Var.H2 == null) {
                FrameLayout frameLayout = new FrameLayout(context);
                sn8Var.H2 = frameLayout;
                frameLayout.setClipChildren(false);
                Integer num = sn8Var.o2;
                new PorterDuffColorFilter(num == null ? eve.u0(eve.p6, sn8Var.K0) : num.intValue(), PorterDuff.Mode.SRC_IN);
                sn8Var.I2 = new x76[2];
                int i3 = 0;
                while (i3 < 2) {
                    sn8Var.I2[i3] = new kk(context, sn8Var.K0, (byte) 7);
                    sn8Var.I2[i3].setVisibility(i3 == 0 ? 0 : 8);
                    sn8Var.I2[i3].setTextSize(1, 16.0f);
                    sn8Var.I2[i3].setTypeface(pm.o());
                    sn8Var.I2[i3].setGravity(1);
                    fwe.X(sn8Var.I2[i3], eve.A6, sn8Var.K0);
                    fwe.G(sn8Var.I2[i3], eve.D6, sn8Var.K0);
                    sn8Var.H2.addView(sn8Var.I2[i3], f2i.c(-2.0f, -1));
                    i3++;
                }
            }
            if (sn8Var.H2.getParent() != null) {
                ((ViewGroup) sn8Var.H2.getParent()).removeView(sn8Var.H2);
            }
            rveVar.addView(sn8Var.H2, f2i.q(-2, -2, 0.0f, 1, 40, 0, 40, 0));
            if (sn8Var.J2 == null) {
                x76 x76Var = new x76(sn8Var.getContext(), sn8Var.K0);
                sn8Var.J2 = x76Var;
                x76Var.setTextSize(1, 14.0f);
                sn8Var.J2.setGravity(1);
                fwe.X(sn8Var.J2, eve.A6, sn8Var.K0);
                fwe.G(sn8Var.J2, eve.D6, sn8Var.K0);
            }
            if (sn8Var.J2.getParent() != null) {
                ((ViewGroup) sn8Var.J2.getParent()).removeView(sn8Var.J2);
            }
            rveVar.addView(sn8Var.J2, f2i.q(-1, -2, 0.0f, 0, 24, 9, 24, 20));
            sn8Var.a1(false);
            sn8Var.k2 = new yb(context, b);
            ks5 ks5Var = new ks5((byte) 17, context, this);
            ks5Var.setClipChildren(false);
            ks5Var.addView(sn8Var.k2);
            ks5Var.addView(rveVar);
            g94 g94Var = sn8Var.l2;
            view = ks5Var;
            if (g94Var != null) {
                g94Var.setStarParticlesView(sn8Var.k2);
                view = ks5Var;
            }
        } else if (i == 2) {
            int i4 = eve.U6;
            uba ubaVar = new uba(context, eve.u0(i4, sn8Var.K0), 0);
            fwe.h(i4, sn8Var.K0, ubaVar);
            view = ubaVar;
        } else if (i == 3) {
            view = new m62(context, (byte) 21);
        } else if (i == 4) {
            view = new t1(context, (byte) 0);
        } else if (i != 5) {
            view = new rn8(this, context, sn8Var.K0);
        } else {
            lse lseVar = new lse(context, sn8Var.K0);
            lseVar.setBackground(true);
            String M0 = md6.M0(2131749351, "GiftPremiumPrivacyPolicyAndTerms");
            int i5 = eve.Rc;
            lseVar.setText(pm.L2(pm.S2(M0, i5, 0, new Runnable(this) { // from class: qn8
                public final /* synthetic */ xc b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b5 = b3;
                    xc xcVar = this.b;
                    switch (b5) {
                        case 0:
                            i4h.u(((sn8) xcVar.d).n2.getParentActivity(), md6.M0(2131743547, null));
                            break;
                        default:
                            i4h.u(((sn8) xcVar.d).n2.getParentActivity(), md6.M0(2131746314, null));
                            break;
                    }
                }
            }, null), pm.S2(md6.M0(2131749352, "GiftPremiumPrivacyPolicy"), i5, 0, new Runnable(this) { // from class: qn8
                public final /* synthetic */ xc b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    byte b5 = b4;
                    xc xcVar = this.b;
                    switch (b5) {
                        case 0:
                            i4h.u(((sn8) xcVar.d).n2.getParentActivity(), md6.M0(2131743547, null));
                            break;
                        default:
                            i4h.u(((sn8) xcVar.d).n2.getParentActivity(), md6.M0(2131746314, null));
                            break;
                    }
                }
            }, null), "%1$s"));
            view = lseVar;
        }
        view.setLayoutParams(new l89(-1, -2));
        sn8Var.U0(i, view);
        return new k79(view);
    }

    private final z89 U(ViewGroup viewGroup, int i) {
        View view;
        ValueAnimator valueAnimator;
        d1a d1aVar = (d1a) this.d;
        int i2 = d1aVar.d0;
        ave aveVar = d1aVar.d1;
        byte b = 6;
        if (i == 0) {
            view = new j0a(d1aVar, d1aVar.getContext(), i2 == 6);
        } else if (i == 2) {
            view = new ImageView(d1aVar.getContext());
        } else if (i == 3 || i == 1 || i == 8) {
            n0a n0aVar = new n0a(d1aVar, d1aVar.getContext());
            if (i == 8) {
                n0aVar.S = true;
                ImageReceiver imageReceiver = new ImageReceiver(n0aVar);
                n0aVar.f = imageReceiver;
                n0aVar.n = imageReceiver;
                imageReceiver.e0(d1aVar.R);
                d1aVar.S = n0aVar;
                n0aVar.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
            }
            view = n0aVar;
        } else if (i == 4) {
            Context context = d1aVar.getContext();
            i0a i0aVar = new i0a(context);
            TextView textView = new TextView(context);
            i0aVar.a = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(-1);
            int s = d1aVar.k1 ? eve.s(d1aVar.j1, eve.q1(0.4f, eve.v0(null, eve.X5, false))) : im2.p(eve.v0(null, eve.Ff, false), 99);
            if (d1aVar.k1) {
                textView.setBackground(eve.Z(pm.M(11.0f), s));
            } else {
                ShapeDrawable Z = eve.Z(pm.M(11.0f), s);
                bwe g = fwe.g(eve.Ff, 99);
                textView.setBackground(Z);
                fwe.j(textView, Z, g, null, null);
            }
            textView.setTypeface(pm.o());
            textView.setPadding(pm.M(4.0f), pm.M(1.66f), pm.M(4.0f), pm.M(2.0f));
            i0aVar.addView(textView, f2i.e(-2, -2, 17));
            view = i0aVar;
        } else if (i == 5) {
            h0a h0aVar = new h0a(d1aVar.getContext());
            ek ekVar = new ek(h0aVar.getContext(), r7, r7, r7, (byte) 3);
            h0aVar.b = ekVar;
            ekVar.b(0.3f, 250L, q33.h);
            ekVar.setTextSize(pm.M(14.0f));
            ekVar.setTypeface(pm.o());
            fwe.U(ekVar, eve.Bi, aveVar);
            ekVar.setGravity(17);
            FrameLayout frameLayout = new FrameLayout(h0aVar.getContext());
            h0aVar.a = frameLayout;
            int i3 = eve.xi;
            km9 e = wue.e(eve.u0(i3, aveVar), 8.0f);
            bwe M = fwe.M(i3);
            bwe e2 = fwe.e(i3);
            frameLayout.setBackground(e);
            fwe.j(frameLayout, e, M, e2, aveVar);
            frameLayout.addView(ekVar, f2i.e(-1, -2, 17));
            h0aVar.addView(frameLayout, f2i.c(-1.0f, -1));
            xm8 xm8Var = new xm8(aveVar, h0aVar.getContext(), false);
            h0aVar.c = xm8Var;
            xm8Var.setIcon(R.raw.unlock_icon);
            h0aVar.addView(xm8Var, f2i.c(-1.0f, -1));
            view = h0aVar;
        } else if (i == 6) {
            k27 k27Var = new k27(d1aVar.getContext(), b);
            k27Var.setTextSize(1, 13.0f);
            if (i2 == 3) {
                k27Var.setText(md6.M0(2131745171, null));
            } else if (i2 == 0 || i2 == 12 || i2 == 9 || i2 == 10) {
                k27Var.setText(md6.M0(2131751099, null));
            } else {
                k27Var.setText(md6.M0(2131745911, null));
            }
            k27Var.setGravity(17);
            fwe.X(k27Var, eve.s6, aveVar);
            view = k27Var;
        } else if (i == 7) {
            View nk4Var = new nk4(d1aVar.getContext(), 52, (byte) 0);
            nk4Var.setTag("searchbox");
            view = nk4Var;
        } else {
            view = new n0a(d1aVar, d1aVar.getContext());
        }
        if (d1aVar.a0 || ((valueAnimator = d1aVar.Z1) != null && valueAnimator.isRunning())) {
            view.setScaleX(0.0f);
            view.setScaleY(0.0f);
        }
        return new k79(view);
    }

    private final z89 V(ViewGroup viewGroup, int i) {
        View view;
        q6b q6bVar = (q6b) this.d;
        if (i == 0 || i == 1) {
            view = new View(q6bVar.getContext());
            view.setLayoutParams(new l89(-1, i == 0 ? (pm.q.y + pm.m) - pm.M(306.0f) : pm.M(54.0f)));
        } else {
            view = new i7b(q6bVar.getContext(), q6bVar.K0);
        }
        return new k79(view);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [fg3, l6f] */
    private final z89 W(ViewGroup viewGroup, int i) {
        FrameLayout frameLayout;
        boolean z;
        n6f n6fVar = ((k6f) this.d).z0;
        if (i == 1) {
            frameLayout = new u85(viewGroup.getContext(), null);
        } else if (i == 2) {
            frameLayout = new d5f(viewGroup.getContext());
        } else {
            if (i != 3) {
                zi4.h("unsupported view type");
                return null;
            }
            ?? l6fVar = new l6f(n6fVar, viewGroup.getContext(), true);
            z = ((e) n6fVar).inPreviewMode;
            l6fVar.n0 = z;
            frameLayout = l6fVar;
        }
        frameLayout.setLayoutParams(new l89(-1, -2));
        return new k79(frameLayout);
    }

    @Override // z79
    public final boolean D(z89 z89Var) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                if (z89Var.f == 0) {
                    break;
                }
                break;
            case 2:
                if (z89Var.f == 4) {
                    break;
                }
                break;
            case 3:
                int i = z89Var.f;
                if (i == 5 || i == 6) {
                    break;
                }
                break;
            case 4:
                if (z89Var.f == 1) {
                    break;
                }
                break;
            case 5:
                if (z89Var.f == 3) {
                    break;
                }
                break;
            case 7:
                if (z89Var.f == 1) {
                    break;
                }
                break;
            case 9:
                if (z89Var.f == 4) {
                    break;
                }
                break;
            case 12:
                bo4 bo4Var = (bo4) obj;
                if (z89Var.f == 2 && z89Var.b() >= bo4Var.l2 && z89Var.b() <= bo4Var.m2) {
                    break;
                }
                break;
            case 13:
                int i2 = z89Var.f;
                if (i2 != 1) {
                    if (i2 == 0) {
                        sx4 sx4Var = (sx4) obj;
                        if (sx4Var.k1 != 0 && sx4Var.o1 != Integer.MAX_VALUE) {
                        }
                    }
                }
                break;
            case 14:
                u56 u56Var = (u56) obj;
                int i3 = u56Var.b2;
                if ((i3 != 11 && i3 != 34) || u56Var.S1) {
                    int i4 = z89Var.f;
                    if (i4 == 1 || i4 == 4) {
                        break;
                    }
                }
                break;
            case 15:
                if (z89Var.f == 0) {
                    break;
                }
                break;
            case 17:
                int i5 = z89Var.f;
                if (i5 == 0 || i5 == 2) {
                    break;
                }
            case 18:
                if (z89Var.f == 1) {
                    break;
                }
                break;
            case 20:
                if (z89Var.f == 3) {
                    break;
                }
                break;
            case 21:
                int i6 = z89Var.f;
                if (i6 == 1 || i6 == 2) {
                    break;
                }
            case 23:
                int i7 = z89Var.f;
                if (i7 == 2 || i7 == 1 || i7 == 3 || i7 == 8) {
                    break;
                }
            case 25:
                if (z89Var.f == 2) {
                    break;
                }
                break;
            case 26:
                int i8 = z89Var.f;
                if (i8 == 3 || i8 == 2) {
                    break;
                }
        }
        return true;
    }

    public final n57 E(int i) {
        rv9 rv9Var = (rv9) this.d;
        int i2 = rv9Var.w;
        if (i >= i2 && i < rv9Var.x) {
            return (n57) rv9Var.e.get(i - i2);
        }
        int i3 = rv9Var.H;
        if (i < i3 || i >= rv9Var.I) {
            return null;
        }
        return (n57) rv9Var.f.get(i - i3);
    }

    public final int F(int i) {
        wy3 wy3Var = (wy3) this.d;
        oy3 oy3Var = wy3Var.n1;
        int i2 = wy3Var.B1 ? 2 : 1;
        int i3 = 0;
        while (true) {
            ArrayList[] arrayListArr = oy3Var.c;
            if (i3 >= arrayListArr.length || i3 == i) {
                break;
            }
            int size = arrayListArr[i3].size();
            if (oy3Var.c.length > 1) {
                size = Math.min(wy3Var.w1.J << 1, size);
            }
            i2 += size + 2;
            i3++;
        }
        return i2;
    }

    public final void X(int i, int i2) {
        int[] iArr = ((bta) this.d).R2;
        if (iArr[0] == i && iArr[1] == i2) {
            return;
        }
        iArr[0] = i;
        iArr[1] = i2;
        f();
    }

    public final void Y(List list) {
        a27 a27Var = (a27) this.d;
        ArrayList arrayList = a27Var.c;
        boolean isEmpty = arrayList.isEmpty();
        int i = 0;
        while (i < list.size()) {
            long j = ((inb) list.get(i)).user_id;
            int i2 = i + 1;
            while (true) {
                if (i2 >= list.size()) {
                    break;
                }
                if (((inb) list.get(i2)).user_id == j) {
                    list.remove(i);
                    i--;
                    break;
                }
                i2++;
            }
            i++;
        }
        arrayList.clear();
        arrayList.addAll(list);
        if (isEmpty) {
            p(!a27Var.B ? 1 : 0, arrayList.size());
        } else {
            f();
        }
    }

    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean, int] */
    @Override // d89
    public final int b() {
        int i;
        ArrayList arrayList;
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                return ((dd) obj).V.size();
            case 1:
                return 1;
            case 2:
                sf1 sf1Var = (sf1) obj;
                a89 a89Var = sf1Var.b;
                ArrayList arrayList2 = sf1Var.w;
                if (a89Var != null) {
                    ArrayList arrayList3 = a89Var.O2;
                    if (arrayList3 != null) {
                        arrayList3.clear();
                    } else {
                        a89Var.O2 = new ArrayList();
                    }
                    if (arrayList2.size() > 0) {
                        sf1Var.b.O2.add(Long.valueOf(pm.y2(3, arrayList2.size() + 3)));
                    }
                }
                return (arrayList2.size() > 0 ? arrayList2.size() + 2 : 0) + 3;
            case 3:
                return ((mi1) obj).V;
            case 4:
                return ((l92) obj).l3.R.size() + 2;
            case 5:
                m03 m03Var = (m03) obj;
                return m03Var.T1 ? m03Var.S1.size() + 3 : !m03Var.U1 ? 1 : 2;
            case 6:
                return ((vf3) obj).a2.h() ? 1 : 3;
            case 7:
                wy3 wy3Var = (wy3) obj;
                oy3 oy3Var = wy3Var.n1;
                ?? r1 = (yhf.h(wy3Var.a).p() || (arrayList = oy3Var.b) == null || arrayList.size() != 1 || !n57.i4((jpd) oy3Var.b.get(0))) ? 0 : 1;
                wy3Var.B1 = r1;
                int i2 = r1 + 1;
                if (oy3Var.c == null) {
                    i = 0;
                } else {
                    int i3 = 0;
                    i = 0;
                    while (true) {
                        ArrayList[] arrayListArr = oy3Var.c;
                        if (i3 < arrayListArr.length) {
                            ArrayList arrayList4 = arrayListArr[i3];
                            if (arrayList4 != null) {
                                i = (arrayListArr.length == 1 ? arrayList4.size() : Math.min(oy3Var.f.w1.J << 1, arrayList4.size())) + i + 1;
                            }
                            i3++;
                        }
                    }
                }
                return Math.max(0, oy3Var.c.length - 1) + i2 + i;
            case 8:
                return ((j94) obj).d.size();
            case 9:
                return ((gf4) obj).K;
            case 10:
                oh4 oh4Var = (oh4) obj;
                ArrayList arrayList5 = oh4Var.f;
                if (arrayList5.isEmpty()) {
                    return 0;
                }
                return arrayList5.size() + (!oh4Var.R ? 1 : 0);
            case 11:
                return ((gi4) obj).i3.size();
            case 12:
                return ((bo4) obj).i2;
            case 13:
                ArrayList arrayList6 = ((sx4) obj).m1;
                return (arrayList6.isEmpty() ? 0 : arrayList6.size() + 1) + 1;
            case 14:
                return ((u56) obj).e2;
            case 15:
                a27 a27Var = (a27) obj;
                int size = a27Var.c.size() + (!a27Var.B ? 1 : 0);
                if (!a27Var.c.isEmpty() && a27Var.x) {
                    r3 = 1;
                }
                return r3 + size;
            case 16:
                return ((s67) obj).c.size();
            case 17:
                return ((zs7) obj).h;
            case 18:
                return ((sn8) obj).Z1;
            case 19:
                return ConnectionsManager.DEFAULT_DATACENTER_ID;
            case 20:
                return ((j69) obj).S1.size() + 3;
            case 21:
                return ((rv9) obj).r;
            case 22:
                return ((dw9) obj).r.size();
            case 23:
                return ((d1a) obj).y0;
            case 24:
                return ((bta) obj).R2.length;
            case 25:
                return ((q6b) obj).l1.size() + 2;
            case 26:
                k6f k6fVar = (k6f) obj;
                if (k6fVar.r0) {
                    return 0;
                }
                return k6fVar.q0;
            case 27:
                return ((d7f) obj).a0.size();
            default:
                return 12;
        }
    }

    @Override // d89
    public final long c(int i) {
        xs7 xs7Var;
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 17:
                zs7 zs7Var = (zs7) obj;
                int i2 = zs7Var.H;
                if (i < i2 || i >= zs7Var.I) {
                    int i3 = zs7Var.n;
                    xs7Var = (i < i3 || i >= zs7Var.r) ? null : (xs7) zs7Var.a.get(i - i3);
                } else {
                    xs7Var = (xs7) zs7Var.b.get(i - i2);
                }
                if (xs7Var != null) {
                    return xs7Var.c;
                }
                if (i == 0) {
                    return 1L;
                }
                if (i == zs7Var.y) {
                    return 2L;
                }
                if (i == zs7Var.s) {
                    return 3L;
                }
                if (i == zs7Var.w) {
                    return 4L;
                }
                if (i == zs7Var.x) {
                    return 5L;
                }
                throw new RuntimeException();
            case 23:
                return Math.abs(((Long) ((d1a) obj).z0.get(i)).longValue());
            default:
                return super.c(i);
        }
    }

    @Override // d89
    public final int d(int i) {
        int i2;
        byte b = this.c;
        Object obj = this.d;
        int i3 = 0;
        switch (b) {
            case 0:
                return ((ad) ((dd) obj).V.get(i)).a;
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
                mi1 mi1Var = (mi1) obj;
                if (i == mi1Var.W) {
                    return 0;
                }
                if (i == mi1Var.a0) {
                    return 2;
                }
                if (i == mi1Var.d0) {
                    return 1;
                }
                if (i == mi1Var.X) {
                    return 3;
                }
                if (i == mi1Var.f0) {
                    return 4;
                }
                if (i == mi1Var.Y || i == mi1Var.g0 || i == mi1Var.j0 || i == mi1Var.l0 || i == mi1Var.n0) {
                    return 6;
                }
                return (i == mi1Var.b0 || i == mi1Var.i0) ? 5 : 7;
            case 4:
                if (i == 0) {
                    return 0;
                }
                return i > ((l92) obj).l3.R.size() ? 2 : 1;
            case 5:
                if (i == 0) {
                    return 0;
                }
                if (i != 1) {
                    return i == 2 ? 2 : 3;
                }
                return 1;
            case 6:
                return i;
            case 7:
                wy3 wy3Var = (wy3) obj;
                oy3 oy3Var = wy3Var.n1;
                if (i == 0) {
                    return 0;
                }
                int i4 = i - 1;
                if (wy3Var.B1) {
                    if (i4 == 1) {
                        return 3;
                    }
                    if (i4 > 0) {
                        i4 = i - 2;
                    }
                }
                int i5 = 0;
                while (true) {
                    ArrayList[] arrayListArr = oy3Var.c;
                    if (i3 >= arrayListArr.length) {
                        return 1;
                    }
                    if (i4 == i5) {
                        return 2;
                    }
                    int size = arrayListArr[i3].size();
                    if (oy3Var.c.length > 1) {
                        size = Math.min(wy3Var.w1.J << 1, size);
                    }
                    int i6 = size + 1 + i5;
                    if (i4 == i6) {
                        return 4;
                    }
                    i5 = i6 + 1;
                    i3++;
                }
            case 8:
                return ((h94) ((j94) obj).d.get(i)).a;
            case 9:
                if (i != 0) {
                    gf4 gf4Var = (gf4) obj;
                    if (i == gf4Var.R || i == gf4Var.N) {
                        return 2;
                    }
                    if (i == gf4Var.L) {
                        return 3;
                    }
                    if (i >= gf4Var.P && i < gf4Var.Q) {
                        return 4;
                    }
                    if (i == gf4Var.O || i == gf4Var.M) {
                        return 5;
                    }
                }
                return 0;
            case 10:
                return i < ((oh4) obj).f.size() ? 0 : 3;
            case 11:
            case 16:
            case 19:
            case 22:
            case 24:
            default:
                return super.d(i);
            case 12:
                bo4 bo4Var = (bo4) obj;
                if (i == 0) {
                    return 0;
                }
                if (i == bo4Var.j2 || i == bo4Var.n2 || i == bo4Var.r2) {
                    return 1;
                }
                return (i == bo4Var.k2 || i == bo4Var.o2) ? 3 : 2;
            case 13:
                if (i == b() - 1) {
                    return 2;
                }
                return i == 0 ? 0 : 1;
            case 14:
                u56 u56Var = (u56) obj;
                if (u56Var.f2 == i) {
                    return 0;
                }
                if (u56Var.g2 == i) {
                    return 2;
                }
                if (u56Var.h2 == i) {
                    return 3;
                }
                if (u56Var.k2 == i) {
                    return 5;
                }
                if (u56Var.l2 == i) {
                    return 6;
                }
                if (u56Var.T1 == i) {
                    return 7;
                }
                if (u56Var.m2 == i) {
                    return 8;
                }
                ArrayList arrayList = u56Var.o2;
                if (arrayList != null && i >= (i2 = u56Var.n2) && i <= arrayList.size() + i2) {
                    return 9;
                }
                int i7 = u56Var.b2;
                return (i7 == 5 || i7 == 11 || i7 == 34) ? 4 : 1;
            case 15:
                a27 a27Var = (a27) obj;
                if (i != 0 || a27Var.B) {
                    return (i == b() - 1 && !a27Var.c.isEmpty() && a27Var.x) ? 4 : 0;
                }
                return 2;
            case 17:
                zs7 zs7Var = (zs7) obj;
                if (i < zs7Var.H || i >= zs7Var.I) {
                    if (i == 0 || i == zs7Var.y) {
                        return 1;
                    }
                    if (i == zs7Var.s) {
                        return 2;
                    }
                    if (i == zs7Var.w || i == zs7Var.x) {
                        return 3;
                    }
                }
                return 0;
            case 18:
                sn8 sn8Var = (sn8) obj;
                if (i != sn8Var.a2) {
                    if (i >= sn8Var.b2 && i < sn8Var.c2) {
                        return sn8Var.W0();
                    }
                    if (i >= sn8Var.d2 && i < sn8Var.e2) {
                        return 1;
                    }
                    if (i == sn8Var.f2) {
                        return 2;
                    }
                    if (i == sn8Var.g2) {
                        return 3;
                    }
                    if (i == 0) {
                        return 4;
                    }
                    if (i == sn8Var.h2) {
                        return 5;
                    }
                }
                return 0;
            case 20:
                if (i == 0) {
                    return 0;
                }
                if (i != 1) {
                    return i == 2 ? 2 : 3;
                }
                return 1;
            case 21:
                rv9 rv9Var = (rv9) obj;
                if (i == rv9Var.s || i == rv9Var.y) {
                    return 0;
                }
                n57 E = E(i);
                return (E == null || !E.W3()) ? 1 : 2;
            case 23:
                d1a d1aVar = (d1a) obj;
                if (i == d1aVar.a) {
                    return 7;
                }
                if ((i >= d1aVar.b && i < d1aVar.c) || ((i >= d1aVar.d && i < d1aVar.e) || (i >= d1aVar.I && i < d1aVar.J))) {
                    return 1;
                }
                if (i < d1aVar.r || i >= d1aVar.s) {
                    if (d1aVar.C0.indexOfKey(i) >= 0) {
                        return 4;
                    }
                    if (d1aVar.D0.indexOfKey(i) >= 0) {
                        return 5;
                    }
                    if (i == d1aVar.w) {
                        return 6;
                    }
                    if (d1aVar.A0.indexOfKey(i) >= 0 || i == d1aVar.f || i == d1aVar.H || i == d1aVar.n || i == d1aVar.h || i == d1aVar.y) {
                        return 0;
                    }
                    if (i == d1aVar.x) {
                        return 8;
                    }
                }
                return 3;
            case 25:
                if (i == 0) {
                    return 0;
                }
                return i != 1 ? 2 : 1;
            case 26:
                k6f k6fVar = (k6f) obj;
                if (i == k6fVar.n0 || i == k6fVar.k0) {
                    return 1;
                }
                if (i < k6fVar.l0 || i >= k6fVar.m0) {
                    return (i < k6fVar.o0 || i >= k6fVar.p0) ? 0 : 3;
                }
                return 2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0630  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x06bc  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x06cb  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0700  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0716  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x071c  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x0721  */
    /* JADX WARN: Removed duplicated region for block: B:386:0x0726  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x07d5  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x07dd  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0204  */
    /* JADX WARN: Type inference failed for: r5v13, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v39 */
    @Override // d89
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(z89 z89Var, int i) {
        wfd wfdVar;
        int i2;
        uzc uzcVar;
        int i3;
        uzc uzcVar2;
        int i4;
        int i5;
        boolean z;
        int i6;
        boolean z2;
        TLObject O0;
        String str;
        q04 q04Var;
        dsb dsbVar;
        boolean z3;
        TextView textView;
        boolean z4;
        uzc uzcVar3;
        Matcher matcher;
        ArrayList<dsb> arrayList;
        String str2;
        String str3;
        jlb jlbVar;
        ArrayList arrayList2;
        ylc ylcVar;
        jlb jlbVar2;
        String str4;
        String str5;
        long j;
        CheckBoxBase checkBoxBase;
        float f;
        String M0;
        jlb jlbVar3;
        byte b = this.c;
        String str6 = null;
        r5 = null;
        CharSequence charSequence = null;
        Object obj = this.d;
        switch (b) {
            case 0:
                dd ddVar = (dd) obj;
                ad adVar = (ad) ddVar.V.get(i);
                View view = z89Var.a;
                if ((view instanceof cd) && (wfdVar = adVar.b) != null) {
                    cd cdVar = (cd) view;
                    String str7 = ddVar.P;
                    if (str7 != null) {
                        str6 = str7;
                    } else {
                        dgd dgdVar = (dgd) ddVar.y.h;
                        if (dgdVar != null) {
                            str6 = dgdVar.model;
                        }
                    }
                    cdVar.a(wfdVar, TextUtils.equals(wfdVar.id, str6));
                    break;
                } else if (adVar.a == 3 && (view instanceof TextView)) {
                    ((TextView) view).setText(adVar.c);
                    break;
                }
                break;
            case 1:
                break;
            case 2:
                sf1 sf1Var = (sf1) obj;
                long j2 = sf1Var.y;
                int i7 = z89Var.f;
                View view2 = z89Var.a;
                if (i7 != 0) {
                    if (i7 != 2) {
                        if (i7 != 3) {
                            if (i7 == 4) {
                                wad wadVar = (wad) sf1Var.w.get(i - 4);
                                of1 of1Var = (of1) view2;
                                if (wadVar.editable) {
                                    sf1Var.I = of1Var;
                                } else if (sf1Var.I == of1Var) {
                                    sf1Var.I = null;
                                }
                                of1Var.a(wadVar, i < b() + (-2), false, sf1Var.y);
                                break;
                            }
                        } else {
                            sf1Var.n = true;
                            mf1 mf1Var = (mf1) view2;
                            sf1Var.H = mf1Var;
                            mf1Var.a.setText(sf1Var.r);
                            sf1Var.n = false;
                            break;
                        }
                    } else {
                        ((mse) view2).setText(md6.M0(j2 != 0 ? 2131752880 : 2131742992, null));
                        break;
                    }
                } else {
                    ((bh5) view2).setText(md6.M0(i == 0 ? j2 != 0 ? 2131752928 : 2131745021 : 2131742993, null));
                    break;
                }
                break;
            case 3:
                mi1 mi1Var = (mi1) obj;
                long j3 = mi1Var.a;
                int i8 = z89Var.f;
                View view3 = z89Var.a;
                if (i8 != 1) {
                    if (i8 != 3) {
                        if (i8 != 4) {
                            if (i8 != 5) {
                                if (i8 != 6) {
                                    if (i8 == 7) {
                                        mse mseVar = (mse) view3;
                                        mseVar.setFixedSize(0);
                                        if (i == mi1Var.e0) {
                                            mseVar.setFixedSize(12);
                                            mseVar.setText("");
                                            break;
                                        } else if (i == mi1Var.Z) {
                                            mseVar.setText(md6.M0(2131752235, null));
                                            break;
                                        } else if (i == mi1Var.c0) {
                                            mseVar.setText(md6.M0(mi1Var.Z0(), null));
                                            break;
                                        } else if (i == mi1Var.h0) {
                                            mseVar.setText(md6.M0(mi1Var.W0(), null));
                                            break;
                                        } else if (i == mi1Var.k0) {
                                            mseVar.setText(md6.M0(mi1Var.Q0(), null));
                                            break;
                                        } else if (i == mi1Var.m0) {
                                            mseVar.setText(md6.M0(mi1Var.M0(), null));
                                            break;
                                        } else if (i == mi1Var.o0) {
                                            mseVar.setText(md6.M0(mi1Var.X0(), null));
                                            break;
                                        } else if (i == 0) {
                                            mseVar.setText("");
                                            mseVar.setFixedSize(12);
                                            break;
                                        }
                                    }
                                } else {
                                    bi1 bi1Var = (bi1) view3;
                                    bi1Var.e = false;
                                    nka nkaVar = bi1Var.a;
                                    bi1Var.setWillNotDraw(true);
                                    if (i == mi1Var.Y) {
                                        i6 = ((e) mi1Var).currentAccount;
                                        bi1Var.a(i6, mi1Var.f, true);
                                        nkaVar.l(md6.M0(2131752234, null), false);
                                        if (mi1Var.b < mi1Var.getMessagesController().r4.n2.f()) {
                                            bi1Var.e(mi1Var.getMessagesController().r4.n2.f());
                                            z2 = false;
                                        } else {
                                            z2 = false;
                                            bi1Var.e(0);
                                        }
                                        bi1Var.c(mi1Var.n, z2, z2);
                                        break;
                                    } else if (i == mi1Var.g0) {
                                        i5 = ((e) mi1Var).currentAccount;
                                        bi1Var.a(i5, mi1Var.s, false);
                                        nkaVar.l(md6.M0(2131752248, null), false);
                                        boolean z5 = mi1Var.i0 >= 0;
                                        bi1Var.e = z5;
                                        bi1Var.setWillNotDraw(!z5);
                                        if (mi1Var.b < mi1Var.V0()) {
                                            bi1Var.e(mi1Var.V0());
                                            z = false;
                                        } else {
                                            z = false;
                                            bi1Var.e(0);
                                        }
                                        bi1Var.c(mi1Var.x, z, z);
                                        break;
                                    } else if (i == mi1Var.j0) {
                                        i4 = ((e) mi1Var).currentAccount;
                                        bi1Var.a(i4, mi1Var.s, false);
                                        nkaVar.l(md6.M0(mi1Var.S0(), null), false);
                                        if (mi1Var.b < mi1Var.R0()) {
                                            bi1Var.e(mi1Var.R0());
                                        } else {
                                            bi1Var.e(0);
                                        }
                                        bi1Var.c(pth.f(mi1Var.H), pth.A(mi1Var.H), false);
                                        break;
                                    } else if (i == mi1Var.l0) {
                                        i3 = ((e) mi1Var).currentAccount;
                                        bi1Var.a(i3, mi1Var.s, false);
                                        nkaVar.l(md6.M0(mi1Var.N0(), null), false);
                                        if (mi1Var.b < mi1Var.T0()) {
                                            bi1Var.e(mi1Var.T0());
                                        } else {
                                            bi1Var.e(0);
                                        }
                                        nlb P0 = mi1Var.getMessagesController().P0(-j3);
                                        if (P0 != null && (uzcVar2 = P0.emojiset) != null) {
                                            bi1Var.c(mi1Var.P0(uzcVar2), false, false);
                                            break;
                                        } else {
                                            bi1Var.c(0L, false, false);
                                            break;
                                        }
                                    } else if (i == mi1Var.n0) {
                                        nkaVar.l(md6.M0(mi1Var.Y0(), null), false);
                                        bi1Var.e(0);
                                        nlb P02 = mi1Var.getMessagesController().P0(-j3);
                                        if (P02 != null && (uzcVar = P02.stickerset) != null) {
                                            bi1Var.d(mi1Var.O0(uzcVar));
                                            break;
                                        } else {
                                            bi1Var.c(0L, false, false);
                                            break;
                                        }
                                    }
                                }
                            } else {
                                wre wreVar = (wre) view3;
                                if (i == mi1Var.i0) {
                                    wreVar.k(md6.M0(2131752253, null), false);
                                    break;
                                } else {
                                    wreVar.k(md6.M0(mi1Var.b1(), null), false);
                                    if (mi1Var.b < mi1Var.L0()) {
                                        wreVar.j(mi1Var.L0());
                                        break;
                                    } else {
                                        wreVar.j(0);
                                        break;
                                    }
                                }
                            }
                        } else {
                            ((y68) view3).a(mi1Var.s, false);
                            break;
                        }
                    } else {
                        ((ei1) view3).a(mi1Var.f, false);
                        break;
                    }
                } else {
                    gi1 gi1Var = (gi1) view3;
                    l68 l68Var = gi1Var.a;
                    fi1 fi1Var = gi1Var.b;
                    i2 = ((e) mi1Var).currentAccount;
                    l68Var.b(i2, mi1Var.s, false);
                    fi1Var.b(mi1Var.s, false);
                    fi1Var.d(mi1Var.x, false, false);
                    fi1Var.setForum(mi1Var.d1());
                    fi1Var.e(pth.f(mi1Var.H), false, false);
                    fi1Var.a(mi1Var.f);
                    break;
                }
                break;
            case 4:
                l92 l92Var = (l92) obj;
                m92 m92Var = l92Var.l3;
                int i9 = z89Var.f;
                View view4 = z89Var.a;
                if (i9 != 0) {
                    if (i9 != 1) {
                        if (i9 == 2) {
                            ((mse) view4).setText(md6.M0(m92Var.u0 ? 2131752370 : 2131742994, null));
                            break;
                        }
                    } else {
                        wad wadVar2 = (wad) m92Var.R.get(i - 1);
                        of1 of1Var2 = (of1) view4;
                        if (of1Var2.M) {
                            m92Var.S = null;
                        }
                        of1Var2.I = !m92Var.u0;
                        of1Var2.a(wadVar2, i < m92Var.R.size(), false, 0L);
                        if (wadVar2 != null && wadVar2.editable) {
                            m92Var.S = of1Var2;
                            break;
                        }
                    }
                } else {
                    bh5 bh5Var = (bh5) view4;
                    fwe.h(eve.X5, l92Var.r2, bh5Var);
                    bh5Var.setText(md6.M0(m92Var.u0 ? 2131752371 : 2131742995, null));
                    break;
                }
                break;
            case 5:
                m03 m03Var = (m03) obj;
                int i10 = z89Var.f;
                View view5 = z89Var.a;
                if (i10 == 3) {
                    ylc ylcVar2 = (ylc) m03Var.S1.get(i - 3);
                    long G1 = n57.G1(ylcVar2);
                    int i11 = m03Var.a;
                    if (G1 > 0) {
                        O0 = rd7.w1(i11).b2(Long.valueOf(G1));
                        str = md6.M0(2131742695, null);
                    } else {
                        O0 = rd7.w1(i11).O0(Long.valueOf(-G1));
                        str = null;
                    }
                    xe5 xe5Var = (xe5) view5;
                    xe5Var.e(O0, null, str, i != b() + (-1));
                    xe5Var.c(ylcVar2 == m03Var.X1, false);
                    break;
                } else if (i10 == 2) {
                    bh5 bh5Var2 = (bh5) view5;
                    bh5Var2.setTextSize(15.0f);
                    bh5Var2.setPadding(0, 0, 0, pm.M(2.0f));
                    bh5Var2.setText(md6.M0(2131742789, null).replace(":", ""));
                    break;
                } else if (i10 == 1) {
                    ((mse) view5).setText(pm.J2(pm.S2(md6.M0(2131742776, null), eve.F6, 0, new w82(this, (byte) 23), null), true, pm.M(1.0f), pm.M(1.0f)));
                    break;
                }
                break;
            case 6:
                break;
            case 7:
                wy3 wy3Var = (wy3) obj;
                z85 z85Var = wy3Var.w1;
                oy3 oy3Var = wy3Var.n1;
                int i12 = i - 1;
                int i13 = z89Var.f;
                View view6 = z89Var.a;
                if (i13 != 1) {
                    if (i13 != 2) {
                        if (i13 == 3) {
                            TextView textView2 = (TextView) view6;
                            textView2.setTextSize(1, 13.0f);
                            fwe.X(textView2, eve.If, wy3Var.K0);
                            textView2.setText(pm.X2(md6.M0(2131746538, null)));
                            textView2.setPadding(pm.M(14.0f), 0, pm.M(30.0f), pm.M(14.0f));
                            break;
                        }
                    } else {
                        if (wy3Var.B1 && i12 > 0) {
                            i12 = i - 2;
                        }
                        int i14 = 0;
                        int i15 = 0;
                        while (true) {
                            ArrayList[] arrayListArr = oy3Var.c;
                            if (i14 < arrayListArr.length) {
                                int size = arrayListArr[i14].size();
                                if (oy3Var.c.length > 1) {
                                    size = Math.min(z85Var.J << 1, size);
                                }
                                if (i12 != i15) {
                                    i15 += size + 2;
                                    i14++;
                                }
                            }
                        }
                        ArrayList arrayList3 = oy3Var.b;
                        jpd jpdVar = (arrayList3 == null || i14 >= arrayList3.size()) ? null : (jpd) oy3Var.b.get(i14);
                        if (jpdVar != null && jpdVar.documents != null) {
                            for (int i16 = 0; i16 < jpdVar.documents.size(); i16++) {
                                if (!n57.A3(jpdVar.documents.get(i16))) {
                                    z3 = true;
                                    if (i14 >= oy3Var.c.length) {
                                        sy3 sy3Var = (sy3) view6;
                                        int size2 = (jpdVar == null || (arrayList = jpdVar.documents) == null) ? 0 : arrayList.size();
                                        TextView textView3 = sy3Var.d;
                                        TextView textView4 = sy3Var.c;
                                        wy3 wy3Var2 = sy3Var.y;
                                        xm8 xm8Var = sy3Var.e;
                                        x76 x76Var = sy3Var.a;
                                        sy3Var.r = jpdVar;
                                        if (jpdVar == null || jpdVar.set == null) {
                                            x76Var.setText((CharSequence) null);
                                        } else {
                                            try {
                                                Pattern pattern = wy3.O1;
                                                if (pattern == null) {
                                                    pattern = Pattern.compile("@[a-zA-Z\\d_]{1,32}");
                                                    wy3.O1 = pattern;
                                                }
                                                matcher = pattern.matcher(jpdVar.set.title);
                                            } catch (Exception e) {
                                                e = e;
                                            }
                                            while (true) {
                                                ?? r5 = charSequence;
                                                if (matcher.find()) {
                                                    if (charSequence == null) {
                                                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(jpdVar.set.title);
                                                        try {
                                                            x76Var.setMovementMethod(new lm((byte) 1));
                                                            r5 = spannableStringBuilder;
                                                        } catch (Exception e2) {
                                                            e = e2;
                                                            charSequence = spannableStringBuilder;
                                                            xc4.g(e, true);
                                                            if (charSequence == null) {
                                                            }
                                                            x76Var.setText(charSequence);
                                                            textView = sy3Var.b;
                                                            if (textView != null) {
                                                            }
                                                            if (z3) {
                                                                Pattern pattern2 = wy3.O1;
                                                                if (!yhf.h(wy3Var2.a).p()) {
                                                                }
                                                            }
                                                            if (xm8Var != null) {
                                                            }
                                                            if (textView4 != null) {
                                                            }
                                                            if (textView3 != null) {
                                                            }
                                                            if (jpdVar != null) {
                                                            }
                                                            z4 = false;
                                                            sy3Var.a(z4, false);
                                                            return;
                                                        }
                                                    }
                                                    int start = matcher.start();
                                                    int end = matcher.end();
                                                    if (jpdVar.set.title.charAt(start) != '@') {
                                                        start++;
                                                    }
                                                    r5.setSpan(new lj((Object) sy3Var, jpdVar.set.title.subSequence(start + 1, end).toString(), (byte) 2), start, end, 0);
                                                    charSequence = r5;
                                                } else {
                                                    if (charSequence == null) {
                                                        charSequence = jpdVar.set.title;
                                                    }
                                                    x76Var.setText(charSequence);
                                                }
                                            }
                                        }
                                        textView = sy3Var.b;
                                        if (textView != null) {
                                            if (jpdVar == null || (uzcVar3 = jpdVar.set) == null || uzcVar3.emojis) {
                                                textView.setText(md6.G(size2, "EmojiCount", new Object[0]));
                                            } else {
                                                textView.setText(md6.G(size2, "Stickers", new Object[0]));
                                            }
                                        }
                                        if (z3 && xm8Var != null) {
                                            Pattern pattern22 = wy3.O1;
                                            if (!yhf.h(wy3Var2.a).p()) {
                                                xm8Var.setVisibility(0);
                                                if (textView4 != null) {
                                                    textView4.setVisibility(8);
                                                }
                                                if (textView3 != null) {
                                                    textView3.setVisibility(8);
                                                    break;
                                                }
                                            }
                                        }
                                        if (xm8Var != null) {
                                            xm8Var.setVisibility(8);
                                        }
                                        if (textView4 != null) {
                                            textView4.setVisibility(0);
                                        }
                                        if (textView3 != null) {
                                            textView3.setVisibility(0);
                                        }
                                        if (jpdVar != null) {
                                            Pattern pattern3 = wy3.O1;
                                            if (ut6.e0(wy3Var2.a).E0(jpdVar.set.id, true)) {
                                                z4 = true;
                                                sy3Var.a(z4, false);
                                            }
                                        }
                                        z4 = false;
                                        sy3Var.a(z4, false);
                                    }
                                }
                            }
                        }
                        z3 = false;
                        if (i14 >= oy3Var.c.length) {
                        }
                    }
                } else {
                    if (wy3Var.B1) {
                        i12 = i - 2;
                    }
                    qy3 qy3Var = (qy3) view6;
                    int i17 = 0;
                    int i18 = 0;
                    while (true) {
                        ArrayList[] arrayListArr2 = oy3Var.c;
                        if (i17 < arrayListArr2.length) {
                            int size3 = arrayListArr2[i17].size();
                            if (oy3Var.c.length > 1) {
                                size3 = Math.min(z85Var.J << 1, size3);
                            }
                            if (i12 <= i18 || i12 > i18 + size3) {
                                i18 += size3 + 2;
                                i17++;
                            } else {
                                q04Var = (q04) oy3Var.c[i17].get((i12 - i18) - 1);
                            }
                        } else {
                            q04Var = null;
                        }
                    }
                    pn pnVar = qy3Var.a;
                    if (pnVar != null || q04Var == null) {
                        if (q04Var == null) {
                            if (pnVar == null) {
                            }
                        } else if (pnVar.documentId == q04Var.b) {
                        }
                    }
                    if (q04Var == null) {
                        qy3Var.a = null;
                        break;
                    } else {
                        k5c k5cVar = new k5c();
                        jpd jpdVar2 = q04Var.a;
                        uzc uzcVar4 = jpdVar2.set;
                        k5cVar.id = uzcVar4.id;
                        k5cVar.short_name = uzcVar4.short_name;
                        k5cVar.access_hash = uzcVar4.access_hash;
                        if (jpdVar2.documents != null) {
                            for (int i19 = 0; i19 < q04Var.a.documents.size(); i19++) {
                                dsbVar = q04Var.a.documents.get(i19);
                                if (dsbVar != null && dsbVar.id == q04Var.b) {
                                    if (dsbVar == null) {
                                        qy3Var.a = new pn(dsbVar, (Paint.FontMetricsInt) null);
                                        break;
                                    } else {
                                        qy3Var.a = new pn(q04Var.b, (Paint.FontMetricsInt) null);
                                        break;
                                    }
                                }
                            }
                        }
                        dsbVar = null;
                        if (dsbVar == null) {
                        }
                    }
                }
                break;
            case 8:
                j94 j94Var = (j94) obj;
                ArrayList arrayList4 = j94Var.d;
                if (((h94) arrayList4.get(i)).a == 1) {
                    i94 i94Var = (i94) z89Var.a;
                    i94Var.c.setColorFilter(new PorterDuffColorFilter(j94Var.e.getPixel(i, 0), PorterDuff.Mode.MULTIPLY));
                    i94Var.c.setImageDrawable(j94Var.getContext().getDrawable(((h94) arrayList4.get(i)).b));
                    i94Var.a.setText(((h94) arrayList4.get(i)).c);
                    i94Var.b.setText(((h94) arrayList4.get(i)).d);
                    break;
                }
                break;
            case 9:
                gf4 gf4Var = (gf4) obj;
                ArrayList arrayList5 = gf4Var.f;
                hvb hvbVar = gf4Var.d;
                int i20 = z89Var.f;
                View view7 = z89Var.a;
                if (i20 == 0) {
                    gf4Var.T = (ve4) view7;
                    gf4Var.t0();
                    break;
                } else if (i20 == 2) {
                    mse mseVar2 = (mse) view7;
                    if (i == gf4Var.R) {
                        mseVar2.setFixedSize(0);
                        if (hvbVar != null && !arrayList5.isEmpty()) {
                            mseVar2.setText(md6.M0(2131750670, null));
                            break;
                        } else {
                            mseVar2.setText(md6.M0(2131750669, null));
                            break;
                        }
                    } else {
                        mseVar2.setFixedSize(12);
                        break;
                    }
                } else if (i20 == 3) {
                    ff4 ff4Var = (ff4) view7;
                    String str8 = hvbVar == null ? null : hvbVar.url;
                    TextView textView5 = ff4Var.n;
                    nka nkaVar2 = ff4Var.c;
                    ImageView imageView = ff4Var.d;
                    ac acVar = ff4Var.f;
                    ac acVar2 = ff4Var.h;
                    ff4Var.s = str8;
                    if (str8 != null) {
                        if (str8.startsWith("http://")) {
                            str8 = str8.substring(7);
                        }
                        if (str8.startsWith("https://")) {
                            str8 = str8.substring(8);
                        }
                    }
                    nkaVar2.l(str8, false);
                    if (ff4Var.w != (str8 != null ? 1 : 0)) {
                        ValueAnimator valueAnimator = ff4Var.x;
                        if (valueAnimator != null) {
                            valueAnimator.cancel();
                            ff4Var.x = null;
                        }
                        float f2 = str8 != null ? 1.0f : 0.0f;
                        ff4Var.w = f2;
                        ze4 ze4Var = ff4Var.e;
                        ze4Var.d = f2;
                        ze4Var.invalidate();
                        acVar.setAlpha(ff4Var.w);
                        acVar2.setAlpha(ff4Var.w);
                        imageView.setAlpha(ff4Var.w);
                        ff4Var.n.setAlpha(1.0f - ff4Var.w);
                        nkaVar2.setAlpha(ff4Var.w);
                        ff4Var.b.setAlpha(1.0f - ff4Var.w);
                        if (str8 == null) {
                            textView5.setVisibility(0);
                            imageView.setVisibility(8);
                            acVar.setVisibility(8);
                            acVar2.setVisibility(8);
                            break;
                        } else {
                            textView5.setVisibility(8);
                            imageView.setVisibility(0);
                            acVar.setVisibility(0);
                            acVar2.setVisibility(0);
                            break;
                        }
                    }
                } else if (i20 == 4) {
                    xe5 xe5Var2 = (xe5) view7;
                    Long l = (Long) gf4Var.h.get(i - gf4Var.P);
                    long longValue = l.longValue();
                    if (longValue >= 0) {
                        w8d b2 = gf4Var.getMessagesController().b2(l);
                        str2 = b2 != null ? hif.r(b2) : null;
                        str3 = null;
                        jlbVar = b2;
                    } else {
                        jlb O02 = gf4Var.getMessagesController().O0(Long.valueOf(-longValue));
                        if (O02 != null) {
                            str2 = O02.title;
                            if (O02.participants_count != 0) {
                                boolean V = lc2.V(O02);
                                int i21 = O02.participants_count;
                                if (V) {
                                    str3 = md6.H(',', "Subscribers", i21);
                                    jlbVar = O02;
                                } else {
                                    str3 = md6.H(',', "Members", i21);
                                    jlbVar = O02;
                                }
                            } else if (lc2.V(O02)) {
                                str3 = md6.N0("ChannelPublic");
                                jlbVar = O02;
                            } else {
                                str3 = md6.N0("MegaPublic");
                                jlbVar = O02;
                            }
                        } else {
                            str2 = null;
                            str3 = null;
                            jlbVar = O02;
                        }
                    }
                    if (arrayList5.contains(l)) {
                        xe5Var2.setForbiddenCheck(false);
                        xe5Var2.c(gf4Var.e.contains(l), false);
                    } else {
                        xe5Var2.setForbiddenCheck(true);
                        xe5Var2.c(false, false);
                        if (jlbVar instanceof w8d) {
                            str3 = ((w8d) jlbVar).bot ? md6.M0(2131750694, null) : md6.M0(2131750662, null);
                        } else if (jlbVar instanceof jlb) {
                            str3 = lc2.V(jlbVar) ? md6.M0(2131750692, null) : md6.M0(2131750681, null);
                        }
                    }
                    xe5Var2.setTag(l);
                    xe5Var2.d(jlbVar, str2, str3);
                    break;
                } else if (i20 == 5) {
                    yn4 yn4Var = (yn4) view7;
                    if (yn4Var == gf4Var.S) {
                        gf4Var.S = null;
                    }
                    if (i == gf4Var.M) {
                        yn4Var.b(md6.M0(2131748791, null), false);
                        yn4Var.a("", null);
                        break;
                    } else {
                        gf4Var.S = yn4Var;
                        if (hvbVar != null && !arrayList5.isEmpty()) {
                            gf4Var.s0(false);
                            break;
                        } else {
                            yn4Var.b(md6.M0(2131750676, null), false);
                            yn4Var.a("", null);
                            break;
                        }
                    }
                }
                break;
            case 10:
                oh4 oh4Var = (oh4) obj;
                if (z89Var.f == 0) {
                    fg3 fg3Var = (fg3) z89Var.a;
                    n57 n57Var = (n57) oh4Var.f.get(i);
                    fg3Var.R = oh4Var.t0;
                    fg3Var.Z(n57.E0(n57Var.k), n57Var, n57Var.k.date, false, false);
                    fg3Var.w2 = i != b() + (-1);
                    fg3Var.getViewTreeObserver().addOnPreDrawListener(new j32(this, fg3Var, n57Var, fg3Var.getMessage() != null && fg3Var.getMessage().j1() == n57Var.j1(), (byte) 1));
                    break;
                }
                break;
            case 11:
                ((fi4) z89Var).v.setData((ei4) ((gi4) obj).i3.get(i));
                break;
            case 12:
                bo4 bo4Var = (bo4) obj;
                ArrayList arrayList6 = bo4Var.a2;
                e eVar = bo4Var.q1;
                int i22 = z89Var.f;
                View view8 = z89Var.a;
                if (i22 == 2) {
                    xe5 xe5Var3 = (xe5) view8;
                    int i23 = bo4Var.l2;
                    if (i < i23 || i > bo4Var.m2) {
                        int i24 = bo4Var.p2;
                        if (i >= i24 && i <= bo4Var.q2 && (arrayList2 = bo4Var.d2) != null) {
                            ylcVar = (ylc) arrayList2.get(i - i24);
                        }
                        ylcVar = null;
                    } else {
                        if (arrayList6 != null) {
                            ylcVar = (ylc) arrayList6.get(i - i23);
                        }
                        ylcVar = null;
                    }
                    if (ylcVar != null) {
                        if (ylcVar instanceof umc) {
                            long j4 = ylcVar.user_id;
                            w8d b22 = eVar.getMessagesController().b2(Long.valueOf(ylcVar.user_id));
                            str4 = hif.r(b22);
                            str5 = (b22 == null || !b22.bot) ? md6.M0(2131750662, null) : md6.M0(2131750694, null);
                            j = j4;
                            jlbVar2 = b22;
                        } else {
                            if (ylcVar instanceof smc) {
                                j = -ylcVar.chat_id;
                                jlbVar3 = eVar.getMessagesController().O0(Long.valueOf(ylcVar.chat_id));
                            } else if (ylcVar instanceof qmc) {
                                j = -ylcVar.channel_id;
                                jlbVar3 = eVar.getMessagesController().O0(Long.valueOf(ylcVar.channel_id));
                            }
                            str4 = null;
                            str5 = null;
                            jlbVar2 = jlbVar3;
                        }
                        if (jlbVar2 instanceof jlb) {
                            jlb jlbVar4 = jlbVar2;
                            String str9 = jlbVar4.title;
                            if (jlbVar4.participants_count != 0) {
                                boolean V2 = lc2.V(jlbVar4);
                                int i25 = jlbVar4.participants_count;
                                M0 = V2 ? md6.H(',', "Subscribers", i25) : md6.H(',', "Members", i25);
                            } else {
                                M0 = lc2.V(jlbVar4) ? md6.M0(2131752247, null) : md6.M0(2131748244, null);
                            }
                            str5 = M0;
                            str4 = str9;
                        }
                        xe5Var3.setTag(Long.valueOf(j));
                        checkBoxBase = xe5Var3.getCheckBox().getCheckBoxBase();
                        f = !bo4Var.b2.contains(Long.valueOf(j)) ? 0.5f : 1.0f;
                        if (checkBoxBase.h != f) {
                            checkBoxBase.h = f;
                            checkBoxBase.b();
                        }
                        xe5Var3.c(bo4Var.c2.contains(Long.valueOf(j)), false);
                        xe5Var3.d(jlbVar2, str4, str5);
                        break;
                    }
                    jlbVar2 = null;
                    str4 = null;
                    str5 = null;
                    j = 0;
                    if (jlbVar2 instanceof jlb) {
                    }
                    xe5Var3.setTag(Long.valueOf(j));
                    checkBoxBase = xe5Var3.getCheckBox().getCheckBoxBase();
                    if (!bo4Var.b2.contains(Long.valueOf(j))) {
                    }
                    if (checkBoxBase.h != f) {
                    }
                    xe5Var3.c(bo4Var.c2.contains(Long.valueOf(j)), false);
                    xe5Var3.d(jlbVar2, str4, str5);
                } else if (i22 == 3) {
                    yn4 yn4Var2 = (yn4) view8;
                    if (i == bo4Var.o2) {
                        yn4Var2.b(md6.M0(2131750580, null), false);
                        yn4Var2.a("", null);
                        break;
                    } else {
                        bo4Var.s2 = yn4Var2;
                        bo4Var.Z0();
                        break;
                    }
                } else if (i22 == 1) {
                    mse mseVar3 = (mse) view8;
                    mseVar3.setForeground(eve.Y0(bo4Var.getContext(), R.drawable.greydivider, eve.V6));
                    if (i != bo4Var.r2 && i != bo4Var.j2 && arrayList6 != null && !arrayList6.isEmpty()) {
                        mseVar3.setFixedSize(0);
                        if (bo4Var.V1) {
                            mseVar3.setText(md6.M0(2131750572, null));
                            break;
                        } else {
                            mseVar3.setText(md6.M0(2131750573, null));
                            break;
                        }
                    } else {
                        mseVar3.setFixedSize(12);
                        mseVar3.setText("");
                        break;
                    }
                } else if (i22 == 0) {
                    bo4Var.h2 = (ao4) view8;
                    bo4Var.Y0(false);
                    break;
                }
                break;
            case 13:
                I(z89Var, i);
                break;
            case 14:
                J(z89Var, i);
                break;
            case 15:
                a27 a27Var = (a27) obj;
                ArrayList arrayList7 = a27Var.c;
                int i26 = z89Var.f;
                View view9 = z89Var.a;
                if (i26 == 0) {
                    z17 z17Var = (z17) view9;
                    int i27 = i - (!a27Var.B ? 1 : 0);
                    LongSparseArray longSparseArray = a27Var.d;
                    inb inbVar = (inb) arrayList7.get(i27);
                    boolean z6 = i27 != arrayList7.size() - 1 || a27Var.x;
                    nka nkaVar3 = z17Var.d;
                    z17Var.e = inbVar;
                    z17Var.f = z6;
                    z17Var.setWillNotDraw(!z6);
                    w8d w8dVar = (w8d) longSparseArray.get(inbVar.user_id);
                    md0 md0Var = z17Var.a;
                    md0Var.p(w8dVar);
                    z17Var.b.h(w8dVar, md0Var);
                    z17Var.c.l(hif.r(w8dVar), false);
                    String s = md6.s(inbVar.date, false);
                    if (inbVar.via_chatlist) {
                        nkaVar3.l(md6.M0(2131748711, null), false);
                        break;
                    } else {
                        long j5 = inbVar.approved_by;
                        if (j5 == 0) {
                            nkaVar3.l(md6.a0("RequestedToJoinAt", null, 2131745689, s), false);
                            break;
                        } else {
                            w8d w8dVar2 = (w8d) longSparseArray.get(j5);
                            if (w8dVar2 != null) {
                                nkaVar3.l(md6.a0("AddedBy", null, 2131754354, hif.k(w8dVar2, true), s), false);
                                break;
                            } else {
                                nkaVar3.l("", false);
                                break;
                            }
                        }
                    }
                } else if (i26 == 2) {
                    view9.requestLayout();
                    break;
                }
                break;
            case 16:
                s67 s67Var = (s67) obj;
                ((r67) z89Var.a).a((TLObject) s67Var.c.get(i), ((Integer) s67Var.b.get(i)).intValue(), false);
                break;
            case 17:
                K(z89Var, i);
                break;
            case 18:
                View view10 = z89Var.a;
                sn8 sn8Var = (sn8) obj;
                int i28 = sn8Var.d2;
                if (i >= i28 && i < sn8Var.e2) {
                    ((hn8) view10).a((zn8) sn8Var.R1.get(i - i28), i != sn8Var.e2 - 1);
                    break;
                } else if (i >= sn8Var.b2 && i < sn8Var.c2) {
                    sn8Var.X0(view10);
                    break;
                }
                break;
            case 19:
                ArrayList arrayList8 = ((an8) obj).i3;
                if (!arrayList8.isEmpty()) {
                    go8 go8Var = (go8) z89Var.a;
                    go8Var.r = (dsb) arrayList8.get(i % arrayList8.size());
                    go8Var.s = true;
                    go8Var.a(!r12.n3, false, false);
                    break;
                }
                break;
            case 20:
                L(z89Var, i);
                break;
            case 21:
                M(z89Var, i);
                break;
            case 22:
                N(z89Var, i);
                break;
            case 23:
                O(z89Var, i);
                break;
            case 24:
                P(z89Var, i);
                break;
            case 25:
                Q(z89Var, i);
                break;
            case 26:
                R(z89Var, i);
                break;
            case 27:
                S(z89Var, i);
                break;
            default:
                ((a5g) z89Var.a).a = WallpapersListActivity.m0[i];
                break;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:107:0x02ce. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v140, types: [android.view.ViewGroup, android.widget.FrameLayout, pv9] */
    /* JADX WARN: Type inference failed for: r0v83, types: [fl4] */
    /* JADX WARN: Type inference failed for: r0v84, types: [u85] */
    /* JADX WARN: Type inference failed for: r1v37, types: [android.view.ViewGroup, android.widget.LinearLayout, t1] */
    /* JADX WARN: Type inference failed for: r1v91, types: [android.view.View, android.view.ViewGroup, android.widget.LinearLayout] */
    /* JADX WARN: Type inference failed for: r1v98, types: [android.view.View, cl2, fl4] */
    /* JADX WARN: Type inference failed for: r6v11, types: [fl4] */
    /* JADX WARN: Type inference failed for: r6v15, types: [y68] */
    /* JADX WARN: Type inference failed for: r6v21, types: [android.view.View, txe] */
    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        View view;
        ave aveVar;
        ave aveVar2;
        ave aveVar3;
        int i2;
        ave aveVar4;
        int i3;
        ave aveVar5;
        ave aveVar6;
        int i4;
        ave aveVar7;
        FrameLayout frameLayout;
        hm5 hm5Var;
        ave aveVar8;
        int i5;
        FrameLayout frameLayout2;
        ave aveVar9;
        String a0;
        View view2;
        View view3;
        View view4;
        FrameLayout frameLayout3;
        FrameLayout frameLayout4;
        vl3 vl3Var;
        View view5;
        View yn4Var;
        View nbVar;
        int i6;
        int i7;
        FrameLayout frameLayout5;
        View view6;
        View view7;
        View view8;
        m62 m62Var;
        View view9;
        View view10;
        FrameLayout frameLayout6;
        byte b = this.c;
        byte b2 = 8;
        final byte b3 = 2;
        Object obj = this.d;
        switch (b) {
            case 0:
                Context context = viewGroup.getContext();
                dd ddVar = (dd) obj;
                int q1 = eve.q1(0.5f, eve.u0(eve.y8, ddVar.d));
                int i8 = 55;
                if (i == 0) {
                    view = new cd(ddVar, context);
                } else if (i == 1) {
                    view = new bd(ddVar, context);
                } else if (i == 3) {
                    TextView k = s98.k(context, 1, 13.0f);
                    k.setTypeface(pm.o());
                    k.setTextColor(q1);
                    k.setSingleLine();
                    k.setGravity((md6.a0 ? 5 : 3) | 80);
                    k.setPadding(pm.M(16.0f), 0, pm.M(16.0f), pm.M(3.0f));
                    i8 = 26;
                    view = k;
                } else {
                    TextView textView = new TextView(context);
                    textView.setTextSize(1, 14.0f);
                    textView.setTextColor(q1);
                    textView.setGravity((md6.a0 ? 5 : 3) | 16);
                    textView.setPadding(pm.M(16.0f), 0, pm.M(16.0f), 0);
                    textView.setText(md6.M0(2131754270, null));
                    view = textView;
                    i8 = 48;
                }
                view.setLayoutParams(new l89(-1, i == 0 ? -2 : pm.M(i8)));
                return new k79(view);
            case 1:
                return new k79(((py0) obj).R1);
            case 2:
                sf1 sf1Var = (sf1) obj;
                if (i == 0) {
                    return new k79(new bh5(sf1Var.getParentActivity()));
                }
                if (i == 1) {
                    rf1 rf1Var = new rf1(sf1Var, sf1Var.getParentActivity());
                    rf1Var.setTag(-33024);
                    return new k79(rf1Var);
                }
                if (i == 2) {
                    return new k79(new mse(sf1Var.getParentActivity()));
                }
                if (i == 3) {
                    return new k79(new mf1(sf1Var, sf1Var.getParentActivity()));
                }
                if (i != 4) {
                    return null;
                }
                return new k79(new lf1(this, sf1Var.getParentActivity(), sf1Var.getResourceProvider()));
            case 3:
                mi1 mi1Var = (mi1) obj;
                if (i == 0) {
                    Activity parentActivity = mi1Var.getParentActivity();
                    hm5Var = ((e) mi1Var).parentLayout;
                    int U0 = mi1Var.U0();
                    long j = mi1Var.a;
                    aveVar8 = ((e) mi1Var).resourceProvider;
                    ?? txeVar = new txe(parentActivity, hm5Var, U0, j, aveVar8);
                    txeVar.L = true;
                    txeVar.setImportantForAccessibility(4);
                    txeVar.y = mi1Var;
                    Drawable drawable = mi1Var.L;
                    i5 = ((e) mi1Var).currentAccount;
                    Drawable e = ro8.e(drawable, i5, mi1Var.J, mi1Var.N);
                    mi1Var.L = e;
                    txeVar.setOverrideBackground(e);
                    frameLayout = txeVar;
                } else if (i == 2) {
                    Activity parentActivity2 = mi1Var.getParentActivity();
                    i4 = ((e) mi1Var).currentAccount;
                    aveVar7 = ((e) mi1Var).resourceProvider;
                    ki1 ki1Var = new ki1(i4, aveVar7, parentActivity2);
                    ki1Var.setWithRemovedStub(true);
                    String h = le2.h(mi1Var.J);
                    if (h == null && mi1Var.J == null && mi1Var.K != null) {
                        h = "❌";
                    }
                    ki1Var.a(h, false);
                    ki1Var.setGalleryWallpaper(mi1Var.K);
                    final byte b4 = false ? (byte) 1 : (byte) 0;
                    ki1Var.setOnEmoticonSelected(new xjf(this) { // from class: ai1
                        public final /* synthetic */ xc b;

                        {
                            this.b = this;
                        }

                        @Override // xjf
                        public final void a(Object obj2) {
                            byte b5 = b4;
                            xc xcVar = this.b;
                            switch (b5) {
                                case 0:
                                    String str = (String) obj2;
                                    mi1 mi1Var2 = (mi1) xcVar.d;
                                    if (str == null) {
                                        mi1Var2.J = mi1Var2.K;
                                    } else if (str.equals("❌")) {
                                        mi1Var2.J = null;
                                    } else {
                                        rbd rbdVar = new rbd();
                                        mi1Var2.J = rbdVar;
                                        rbdVar.id = 0L;
                                        rbdVar.flags |= 4;
                                        rbdVar.settings = new obd();
                                        mi1Var2.J.settings.emoticon = str;
                                    }
                                    mi1Var2.m1(true);
                                    mi1Var2.p1(true);
                                    break;
                                default:
                                    mi1 mi1Var3 = (mi1) xcVar.d;
                                    mi1Var3.s = ((Integer) obj2).intValue();
                                    if (mi1Var3.H instanceof ztb) {
                                        mi1Var3.H = null;
                                    }
                                    mi1Var3.m1(true);
                                    mi1Var3.q1();
                                    mi1Var3.o1(true);
                                    break;
                            }
                        }
                    });
                    frameLayout = ki1Var;
                } else if (i == 5) {
                    frameLayout = new wre(mi1Var.getParentActivity(), mi1Var.getResourceProvider());
                } else if (i == 6) {
                    Activity parentActivity3 = mi1Var.getParentActivity();
                    aveVar6 = ((e) mi1Var).resourceProvider;
                    bi1 bi1Var = new bi1(parentActivity3);
                    bi1Var.e = false;
                    bi1Var.d = aveVar6;
                    nka nkaVar = new nka(parentActivity3);
                    bi1Var.a = nkaVar;
                    nkaVar.setTextSize(16);
                    fwe.W(nkaVar, eve.A6, aveVar6);
                    bi1Var.addView(nkaVar, f2i.d(-1, -2.0f, 23, 23.0f, 0.0f, 48.0f, 0.0f));
                    bi1Var.c = new cn(pm.M(24.0f), 13, bi1Var, false);
                    frameLayout = bi1Var;
                } else if (i == 3) {
                    Activity parentActivity4 = mi1Var.getParentActivity();
                    i3 = ((e) mi1Var).currentAccount;
                    aveVar5 = ((e) mi1Var).resourceProvider;
                    ei1 ei1Var = new ei1(i3, aveVar5, parentActivity4);
                    ei1Var.b.setOnItemClickListener(new k0(this, ei1Var, (byte) 6));
                    frameLayout = ei1Var;
                } else if (i == 4) {
                    Activity parentActivity5 = mi1Var.getParentActivity();
                    i2 = ((e) mi1Var).currentAccount;
                    aveVar4 = ((e) mi1Var).resourceProvider;
                    ?? y68Var = new y68(0, i2, aveVar4, parentActivity5);
                    y68Var.setDivider(false);
                    final byte b5 = 1;
                    y68Var.setOnColorClick(new xjf(this) { // from class: ai1
                        public final /* synthetic */ xc b;

                        {
                            this.b = this;
                        }

                        @Override // xjf
                        public final void a(Object obj2) {
                            byte b52 = b5;
                            xc xcVar = this.b;
                            switch (b52) {
                                case 0:
                                    String str = (String) obj2;
                                    mi1 mi1Var2 = (mi1) xcVar.d;
                                    if (str == null) {
                                        mi1Var2.J = mi1Var2.K;
                                    } else if (str.equals("❌")) {
                                        mi1Var2.J = null;
                                    } else {
                                        rbd rbdVar = new rbd();
                                        mi1Var2.J = rbdVar;
                                        rbdVar.id = 0L;
                                        rbdVar.flags |= 4;
                                        rbdVar.settings = new obd();
                                        mi1Var2.J.settings.emoticon = str;
                                    }
                                    mi1Var2.m1(true);
                                    mi1Var2.p1(true);
                                    break;
                                default:
                                    mi1 mi1Var3 = (mi1) xcVar.d;
                                    mi1Var3.s = ((Integer) obj2).intValue();
                                    if (mi1Var3.H instanceof ztb) {
                                        mi1Var3.H = null;
                                    }
                                    mi1Var3.m1(true);
                                    mi1Var3.q1();
                                    mi1Var3.o1(true);
                                    break;
                            }
                        }
                    });
                    frameLayout = y68Var;
                } else if (i == 1) {
                    FrameLayout gi1Var = new gi1(mi1Var, mi1Var.getParentActivity());
                    frameLayout = gi1Var;
                    if (mi1Var.d) {
                        gi1Var.setTag(-33024);
                        frameLayout = gi1Var;
                    }
                } else if (i == 8) {
                    Activity parentActivity6 = mi1Var.getParentActivity();
                    aveVar3 = ((e) mi1Var).resourceProvider;
                    frameLayout = new bh5(parentActivity6, aveVar3);
                } else if (i == 9) {
                    Activity parentActivity7 = mi1Var.getParentActivity();
                    aveVar2 = ((e) mi1Var).resourceProvider;
                    frameLayout = new n68(aveVar2, parentActivity7, false);
                } else if (i == 10) {
                    Activity parentActivity8 = mi1Var.getParentActivity();
                    aveVar = ((e) mi1Var).resourceProvider;
                    ?? fl4Var = new fl4(parentActivity8, aveVar);
                    fl4Var.setIsSingleCell(true);
                    fl4Var.setViewType(35);
                    frameLayout = fl4Var;
                } else {
                    frameLayout = new mse(mi1Var.getParentActivity());
                }
                return new k79(frameLayout);
            case 4:
                l92 l92Var = (l92) obj;
                ave aveVar10 = l92Var.r2;
                if (i == 0) {
                    return new k79(new bh5(l92Var.getContext(), aveVar10));
                }
                if (i == 1) {
                    return new k79(new lf1(this, l92Var.getContext(), aveVar10));
                }
                if (i != 2) {
                    return null;
                }
                return new k79(new mse(12, aveVar10, l92Var.getContext()));
            case 5:
                m03 m03Var = (m03) obj;
                Context context2 = viewGroup.getContext();
                if (i == 1) {
                    mse mseVar = new mse(context2);
                    fwe.h(eve.U6, m03Var.K0, mseVar);
                    mseVar.setTopPadding(17);
                    mseVar.setBottomPadding(17);
                    frameLayout2 = mseVar;
                } else if (i == 2) {
                    frameLayout2 = new bh5(context2, 22);
                } else if (i != 3) {
                    boolean z = m03Var.V1;
                    ?? t1Var = new t1((byte) 7, context2, r5);
                    t1Var.setOrientation(1);
                    p39 p39Var = new p39(context2);
                    p39Var.setAutoRepeat(true);
                    p39Var.f(R.raw.utyan_schedule, jq7.w1, jq7.w1, null);
                    p39Var.d();
                    t1Var.addView(p39Var, f2i.t(jq7.w1, jq7.w1, 49, 0, 24, 0, 0));
                    TextView textView2 = new TextView(context2);
                    textView2.setTypeface(pm.o());
                    if (z) {
                        aveVar9 = null;
                        a0 = md6.a0(null, null, 2131744311, new Object[0]);
                    } else {
                        aveVar9 = null;
                        a0 = md6.a0(null, null, 2131744308, new Object[0]);
                    }
                    textView2.setText(a0);
                    textView2.setTextSize(1, 20.0f);
                    fwe.X(textView2, eve.A6, aveVar9);
                    t1Var.addView(textView2, f2i.t(-2, -2, 1, 0, 14, 0, 7));
                    TextView textView3 = new TextView(context2);
                    textView3.setTextSize(1, 14.0f);
                    textView3.setGravity(1);
                    fwe.X(textView3, eve.d5, null);
                    textView3.setText(z ? md6.a0(null, null, 2131742804, new Object[0]) : md6.a0(null, null, 2131742679, new Object[0]));
                    textView3.setLineSpacing(textView3.getLineSpacingExtra(), textView3.getLineSpacingMultiplier() * 1.1f);
                    t1Var.addView(textView3, f2i.t(-2, -2, 1, 28, 0, 28, 17));
                    frameLayout2 = t1Var;
                } else {
                    frameLayout2 = new xe5(context2, 1, 0, false);
                }
                frameLayout2.setLayoutParams(new l89(-1, -2));
                return new k79(frameLayout2);
            case 6:
                vf3 vf3Var = (vf3) obj;
                if (i == 0) {
                    view2 = vf3Var.X1;
                } else if (i == 2) {
                    View view11 = vf3Var.Y1;
                    l89 l89Var = new l89(-1, -2);
                    int i9 = vf3Var.v0;
                    ((ViewGroup.MarginLayoutParams) l89Var).leftMargin = i9;
                    ((ViewGroup.MarginLayoutParams) l89Var).rightMargin = i9;
                    view11.setLayoutParams(l89Var);
                    view2 = view11;
                } else {
                    mse mseVar2 = new mse(viewGroup.getContext());
                    mseVar2.setFixedSize(12);
                    int i10 = eve.U6;
                    ColorDrawable colorDrawable = new ColorDrawable(eve.v0(null, i10, false));
                    fwe.x(mseVar2, colorDrawable, i10, null, PorterDuff.Mode.SRC_IN);
                    mm2 mm2Var = new mm2(colorDrawable, eve.Y0(viewGroup.getContext(), R.drawable.greydivider_bottom, eve.V6));
                    mm2Var.x = true;
                    mseVar2.setBackgroundDrawable(mm2Var);
                    view2 = mseVar2;
                }
                return new k79(view2);
            case 7:
                wy3 wy3Var = (wy3) obj;
                if (i == 0) {
                    view3 = wy3Var.m1;
                } else if (i == 1) {
                    view3 = new qy3(wy3Var.getContext());
                } else if (i == 2) {
                    view3 = new sy3(wy3Var, wy3Var.getContext(), wy3Var.n1.c.length <= 1);
                } else if (i == 3) {
                    view3 = new TextView(wy3Var.getContext());
                } else if (i == 4) {
                    view3 = new vy3(wy3Var.getContext());
                    int i11 = eve.wf;
                    Pattern pattern = wy3.O1;
                    fwe.h(i11, wy3Var.K0, view3);
                    l89 l89Var2 = new l89(-1, pm.i1());
                    ((ViewGroup.MarginLayoutParams) l89Var2).topMargin = pm.M(14.0f);
                    view3.setLayoutParams(l89Var2);
                } else {
                    view3 = null;
                }
                return new k79(view3);
            case 8:
                j94 j94Var = (j94) obj;
                ave aveVar11 = j94Var.a;
                if (i == 0) {
                    view4 = new c51(j94Var, j94Var.getContext());
                } else if (i == 2) {
                    view4 = new nk4(j94Var.getContext(), 16, (byte) 0);
                } else {
                    Context context3 = j94Var.getContext();
                    i94 i94Var = new i94(context3);
                    ImageView imageView = new ImageView(context3);
                    i94Var.c = imageView;
                    imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                    i94Var.addView(imageView, f2i.d(28, 28.0f, 0, 25.0f, 12.0f, 16.0f, 0.0f));
                    TextView textView4 = new TextView(context3);
                    i94Var.a = textView4;
                    textView4.setTypeface(pm.o());
                    fwe.X(textView4, eve.A6, aveVar11);
                    textView4.setTextSize(1, 14.0f);
                    i94Var.addView(textView4, f2i.d(-1, -2.0f, 0, 68.0f, 8.0f, 16.0f, 0.0f));
                    TextView textView5 = new TextView(context3);
                    i94Var.b = textView5;
                    fwe.X(textView5, eve.s6, aveVar11);
                    textView5.setTextSize(1, 14.0f);
                    i94Var.addView(textView5, f2i.d(-1, -2.0f, 0, 68.0f, 28.0f, 16.0f, 8.0f));
                    view4 = i94Var;
                }
                return tm6.k(view4, view4, -1, -2);
            case 9:
                gf4 gf4Var = (gf4) obj;
                if (i != 0) {
                    if (i == 2) {
                        frameLayout3 = new mse(gf4Var.getParentActivity());
                    } else if (i == 3) {
                        ff4 ff4Var = new ff4(this, gf4Var.getParentActivity(), gf4Var);
                        ff4Var.setLayoutParams(new l89(-1, -2));
                        fwe.h(eve.X5, null, ff4Var);
                        frameLayout3 = ff4Var;
                    } else if (i == 4) {
                        xe5 xe5Var = new xe5(gf4Var.getParentActivity(), 1, 0, false);
                        fwe.h(eve.X5, null, xe5Var);
                        frameLayout4 = xe5Var;
                    } else if (i == 5) {
                        yn4 yn4Var2 = new yn4(gf4Var.getParentActivity());
                        fwe.h(eve.X5, null, yn4Var2);
                        frameLayout4 = yn4Var2;
                    } else {
                        frameLayout3 = null;
                    }
                    return new k79(frameLayout3);
                }
                Activity parentActivity9 = gf4Var.getParentActivity();
                ve4 ve4Var = new ve4(parentActivity9);
                p39 p39Var2 = new p39(parentActivity9);
                p39Var2.f(R.raw.folder_share, 90, 90, null);
                p39Var2.setScaleType(ImageView.ScaleType.CENTER);
                p39Var2.d();
                p39Var2.setImportantForAccessibility(2);
                ve4Var.addView(p39Var2, f2i.d(90, 90.0f, 49, 0.0f, 14.0f, 0.0f, 0.0f));
                coa coaVar = new coa(parentActivity9);
                ve4Var.a = coaVar;
                fwe.X(coaVar, eve.v6, null);
                coaVar.setTextSize(1, 14.0f);
                coaVar.setGravity(17);
                coaVar.setLines(2);
                ve4Var.addView(coaVar, f2i.d(-1, -2.0f, 49, 40.0f, 121.0f, 40.0f, 24.0f));
                frameLayout4 = ve4Var;
                frameLayout3 = frameLayout4;
                return new k79(frameLayout3);
            case 10:
                if (i == 0) {
                    vl3Var = new vl3((byte) 1, viewGroup.getContext(), true ? 1 : 0);
                } else if (i != 3) {
                    ?? u85Var = new u85(viewGroup.getContext(), null);
                    u85Var.setText(md6.M0(2131745285, null));
                    vl3Var = u85Var;
                } else {
                    ?? fl4Var2 = new fl4(viewGroup.getContext(), null);
                    fl4Var2.setIsSingleCell(true);
                    fl4Var2.setViewType(1);
                    vl3Var = fl4Var2;
                }
                return tm6.k(vl3Var, vl3Var, -1, -2);
            case 11:
                di4 di4Var = new di4(viewGroup.getContext(), ((gi4) obj).r2);
                fi4 fi4Var = new fi4(di4Var);
                fi4Var.v = di4Var;
                di4Var.setLayoutParams(new l89(-2, pm.M(30.0f)));
                return fi4Var;
            case 12:
                bo4 bo4Var = (bo4) obj;
                if (i == 0) {
                    ao4 ao4Var = new ao4(bo4Var, bo4Var.getContext(), (bo4Var.T1 instanceof vhd) || bo4Var.U1 != null, bo4Var.Z1, bo4Var.X1, bo4Var.Y1);
                    bo4Var.h2 = ao4Var;
                    view5 = ao4Var;
                } else {
                    if (i == 1) {
                        yn4Var = new mse(bo4Var.getContext());
                        fwe.h(eve.U6, null, yn4Var);
                    } else if (i == 2) {
                        yn4Var = new xe5(bo4Var.getContext(), 1, 0, false);
                        fwe.h(eve.X5, null, yn4Var);
                    } else if (i == 3) {
                        yn4Var = new yn4(bo4Var.getContext());
                        fwe.h(eve.X5, null, yn4Var);
                    } else {
                        view5 = null;
                    }
                    view5 = yn4Var;
                }
                return new k79(view5);
            case 13:
                sx4 sx4Var = (sx4) obj;
                if (i == 2) {
                    ox4 ox4Var = new ox4(sx4Var, viewGroup.getContext());
                    ox4Var.setLayoutParams(new l89(-1, -2));
                    return new k79(ox4Var);
                }
                View rx4Var = i == 0 ? new rx4(sx4Var, viewGroup.getContext()) : new qx4(sx4Var, viewGroup.getContext());
                rx4Var.setLayoutParams(new l89(-1, pm.M(44.0f)));
                return new k79(rx4Var);
            case 14:
                u56 u56Var = (u56) obj;
                Context context4 = viewGroup.getContext();
                switch (i) {
                    case 1:
                        nbVar = new nb(context4, new i6(this, b2), true, 9);
                        i6 = -2;
                        i7 = -1;
                        view6 = nbVar;
                        break;
                    case 2:
                        int i12 = eve.U6;
                        View ubaVar = new uba(context4, eve.u0(i12, u56Var.K0), 0);
                        fwe.h(i12, u56Var.K0, ubaVar);
                        nbVar = ubaVar;
                        i6 = -2;
                        i7 = -1;
                        view6 = nbVar;
                        break;
                    case 3:
                        View bh5Var = new bh5(context4);
                        bh5Var.setPadding(0, 0, 0, pm.M(8.0f));
                        nbVar = bh5Var;
                        i6 = -2;
                        i7 = -1;
                        view6 = nbVar;
                        break;
                    case 4:
                        View xe5Var2 = new xe5(1, 0, u56Var.K0, context4, false, false);
                        int i13 = u56Var.v0;
                        xe5Var2.setPadding(i13, 0, i13, 0);
                        nbVar = xe5Var2;
                        i6 = -2;
                        i7 = -1;
                        view6 = nbVar;
                        break;
                    case 5:
                        fl4 fl4Var3 = new fl4(context4, null);
                        fl4Var3.setViewType(u56Var.b2 != 2 ? 21 : 22);
                        fl4Var3.setIsSingleCell(true);
                        fl4Var3.setIgnoreHeightCheck(true);
                        fl4Var3.setItemsCount(10);
                        nbVar = fl4Var3;
                        i6 = -2;
                        i7 = -1;
                        view6 = nbVar;
                        break;
                    case 6:
                        nbVar = new m62(u56Var.getContext(), (byte) 12);
                        i6 = -2;
                        i7 = -1;
                        view6 = nbVar;
                        break;
                    case 7:
                        FrameLayout frameLayout7 = new FrameLayout(u56Var.getContext());
                        frameLayout7.setPadding(pm.M(6.0f) + u56Var.v0, 0, pm.M(6.0f) + u56Var.v0, 0);
                        TextView textView6 = new TextView(context4);
                        if (u56Var.K2 == null && lc2.N(u56Var.a1())) {
                            u56Var.K2 = new rw5(this, (byte) 6);
                        }
                        textView6.setPadding(pm.M(18.0f), pm.M(13.0f), pm.M(u56Var.K2 == null ? 18.0f : 50.0f), pm.M(13.0f));
                        textView6.setTextSize(1, 16.0f);
                        textView6.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                        textView6.setSingleLine(true);
                        frameLayout7.addView(textView6, f2i.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                        int M = pm.M(8.0f);
                        int i14 = eve.Y6;
                        int u0 = eve.u0(i14, u56Var.K0);
                        int i15 = eve.c6;
                        int p = im2.p(eve.u0(i15, u56Var.K0), 76);
                        km9 h0 = eve.h0(M, M, M, M, u0, p, p);
                        bwe M2 = fwe.M(i14);
                        bwe g = fwe.g(i15, 76);
                        ave aveVar12 = u56Var.K0;
                        textView6.setBackground(h0);
                        fwe.j(textView6, h0, M2, g, aveVar12);
                        fwe.X(textView6, eve.A6, u56Var.K0);
                        textView6.setOnClickListener(new View.OnClickListener(this) { // from class: m56
                            public final /* synthetic */ xc b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view12) {
                                byte b6 = b3;
                                xc xcVar = this.b;
                                switch (b6) {
                                    case 0:
                                        u56 u56Var2 = (u56) xcVar.d;
                                        ro0.z0(u56Var2.q1, u56Var2.K0, u56Var2.U1, null);
                                        break;
                                    case 1:
                                        u56 u56Var3 = (u56) xcVar.d;
                                        pm.g(u56Var3.X0());
                                        u56Var3.dismiss();
                                        break;
                                    case 2:
                                        pm.g(((u56) xcVar.d).X0());
                                        break;
                                    default:
                                        u56 u56Var4 = (u56) xcVar.d;
                                        u56Var4.K2.run();
                                        u56Var4.dismiss();
                                        break;
                                }
                            }
                        });
                        if (u56Var.K2 != null) {
                            ImageView imageView2 = new ImageView(u56Var.getContext());
                            imageView2.setImageResource(R.drawable.msg_stats);
                            fwe.s(imageView2, eve.d5, u56Var.K0, PorterDuff.Mode.SRC_ATOP);
                            imageView2.setPadding(pm.M(8.0f), pm.M(8.0f), pm.M(8.0f), pm.M(8.0f));
                            int M3 = pm.M(20.0f);
                            int p2 = im2.p(eve.u0(i15, u56Var.K0), 76);
                            km9 h02 = eve.h0(M3, M3, M3, M3, 0, p2, p2);
                            bwe g2 = fwe.g(i15, 76);
                            ave aveVar13 = u56Var.K0;
                            imageView2.setBackground(h02);
                            fwe.j(imageView2, h02, null, g2, aveVar13);
                            frameLayout7.addView(imageView2, f2i.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                            final byte b6 = 3;
                            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: m56
                                public final /* synthetic */ xc b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view12) {
                                    byte b62 = b6;
                                    xc xcVar = this.b;
                                    switch (b62) {
                                        case 0:
                                            u56 u56Var2 = (u56) xcVar.d;
                                            ro0.z0(u56Var2.q1, u56Var2.K0, u56Var2.U1, null);
                                            break;
                                        case 1:
                                            u56 u56Var3 = (u56) xcVar.d;
                                            pm.g(u56Var3.X0());
                                            u56Var3.dismiss();
                                            break;
                                        case 2:
                                            pm.g(((u56) xcVar.d).X0());
                                            break;
                                        default:
                                            u56 u56Var4 = (u56) xcVar.d;
                                            u56Var4.K2.run();
                                            u56Var4.dismiss();
                                            break;
                                    }
                                }
                            });
                        }
                        textView6.setText(u56Var.X0());
                        textView6.setGravity(17);
                        frameLayout5 = frameLayout7;
                        nbVar = frameLayout5;
                        i6 = -2;
                        i7 = -1;
                        view6 = nbVar;
                        break;
                    case 8:
                        ?? linearLayout = new LinearLayout(context4);
                        linearLayout.setPadding(pm.M(6.0f) + u56Var.v0, 0, pm.M(6.0f) + u56Var.v0, 0);
                        linearLayout.setOrientation(1);
                        qj6 qj6Var = new qj6(context4);
                        x76 x76Var = new x76(context4, null);
                        SpannableStringBuilder X2 = pm.X2(md6.M0(u56Var.e1() ? 2131753144 : 2131753145, null));
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.M0(2131753143, null));
                        spannableStringBuilder.setSpan(new a41(this, b2), 0, spannableStringBuilder.length(), 33);
                        SpannableString spannableString = new SpannableString(">");
                        Drawable mutate = u56Var.getContext().getResources().getDrawable(R.drawable.msg_arrowright).mutate();
                        int i16 = eve.Rc;
                        mutate.setColorFilter(new PorterDuffColorFilter(i16, PorterDuff.Mode.SRC_IN));
                        jm2 jm2Var = new jm2(0, mutate);
                        jm2Var.a(i16);
                        jm2Var.c(pm.M(18.0f));
                        jm2Var.I = pm.M(11.0f);
                        jm2Var.r = -pm.M(5.0f);
                        spannableString.setSpan(jm2Var, 0, spannableString.length(), 33);
                        x76Var.setText(TextUtils.concat(X2, " ", pm.L2(spannableStringBuilder, spannableString, ">")));
                        x76Var.setTextSize(1, 14.0f);
                        x76Var.setLineSpacing(pm.M(3.0f), 1.0f);
                        ave aveVar14 = u56Var.K0;
                        if (aveVar14 instanceof e53) {
                            fwe.X(x76Var, eve.s6, aveVar14);
                        } else {
                            fwe.X(x76Var, eve.A6, aveVar14);
                        }
                        final byte b7 = 1;
                        x76Var.setGravity(1);
                        final byte b8 = false ? (byte) 1 : (byte) 0;
                        x76Var.setOnClickListener(new View.OnClickListener(this) { // from class: m56
                            public final /* synthetic */ xc b;

                            {
                                this.b = this;
                            }

                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view12) {
                                byte b62 = b8;
                                xc xcVar = this.b;
                                switch (b62) {
                                    case 0:
                                        u56 u56Var2 = (u56) xcVar.d;
                                        ro0.z0(u56Var2.q1, u56Var2.K0, u56Var2.U1, null);
                                        break;
                                    case 1:
                                        u56 u56Var3 = (u56) xcVar.d;
                                        pm.g(u56Var3.X0());
                                        u56Var3.dismiss();
                                        break;
                                    case 2:
                                        pm.g(((u56) xcVar.d).X0());
                                        break;
                                    default:
                                        u56 u56Var4 = (u56) xcVar.d;
                                        u56Var4.K2.run();
                                        u56Var4.dismiss();
                                        break;
                                }
                            }
                        });
                        qj6Var.setOnClickListener(new gz4(x76Var, (byte) 23));
                        if (u56Var.f1()) {
                            e61 e61Var = new e61(u56Var.K0, context4, true);
                            e61Var.i(md6.M0(2131751690, null), false, true);
                            e61Var.setOnClickListener(new View.OnClickListener(this) { // from class: m56
                                public final /* synthetic */ xc b;

                                {
                                    this.b = this;
                                }

                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view12) {
                                    byte b62 = b7;
                                    xc xcVar = this.b;
                                    switch (b62) {
                                        case 0:
                                            u56 u56Var2 = (u56) xcVar.d;
                                            ro0.z0(u56Var2.q1, u56Var2.K0, u56Var2.U1, null);
                                            break;
                                        case 1:
                                            u56 u56Var3 = (u56) xcVar.d;
                                            pm.g(u56Var3.X0());
                                            u56Var3.dismiss();
                                            break;
                                        case 2:
                                            pm.g(((u56) xcVar.d).X0());
                                            break;
                                        default:
                                            u56 u56Var4 = (u56) xcVar.d;
                                            u56Var4.K2.run();
                                            u56Var4.dismiss();
                                            break;
                                    }
                                }
                            });
                            LinearLayout linearLayout2 = new LinearLayout(context4);
                            linearLayout2.addView(u56Var.A2, f2i.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                            linearLayout2.addView(e61Var, f2i.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                            linearLayout.addView(linearLayout2, f2i.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                        } else {
                            linearLayout.addView(u56Var.z2, f2i.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                        }
                        linearLayout.addView(qj6Var, f2i.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                        linearLayout.addView(x76Var, f2i.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                        frameLayout5 = linearLayout;
                        nbVar = frameLayout5;
                        i6 = -2;
                        i7 = -1;
                        view6 = nbVar;
                        break;
                    case 9:
                        view7 = new p56(u56Var, context4, u56Var.K0);
                        i7 = -1;
                        i6 = -2;
                        view6 = view7;
                        break;
                    default:
                        s56 s56Var = new s56(u56Var, context4);
                        u56Var.X1 = s56Var;
                        view7 = s56Var;
                        i7 = -1;
                        i6 = -2;
                        view6 = view7;
                        break;
                }
                return tm6.k(view6, view6, i7, i6);
            case 15:
                a27 a27Var = (a27) obj;
                boolean z2 = a27Var.a;
                if (i != 1) {
                    if (i == 2) {
                        m62 m62Var2 = new m62(viewGroup.getContext(), (byte) 13);
                        m62Var2.setTag(-33024);
                        m62Var = m62Var2;
                    } else if (i == 3) {
                        view8 = new View(viewGroup.getContext());
                    } else if (i != 4) {
                        view8 = new z17(viewGroup.getContext(), a27Var, z2);
                    } else {
                        e eVar = a27Var.g;
                        ?? cl2Var = new cl2(eVar.getParentActivity(), eVar.getResourceProvider(), b3);
                        if (a27Var.B) {
                            fwe.h(eve.X5, eVar.getResourceProvider(), cl2Var);
                        }
                        cl2Var.e(eve.X5, eve.U6, -1);
                        cl2Var.setViewType(15);
                        cl2Var.setMemberRequestButton(z2);
                        cl2Var.setIsSingleCell(true);
                        cl2Var.setItemsCount(1);
                        cl2Var.setTag(-33024);
                        m62Var = cl2Var;
                    }
                    view8 = m62Var;
                } else {
                    view8 = new View(viewGroup.getContext());
                }
                return new k79(view8);
            case 16:
                r67 r67Var = new r67(viewGroup.getContext());
                r67Var.setLayoutParams(new l89(-1, pm.M(50.0f)));
                return new k79(r67Var);
            case 17:
                ave aveVar15 = ((zs7) obj).f;
                Context context5 = viewGroup.getContext();
                if (i == 0) {
                    ys7 ys7Var = new ys7(context5);
                    RadioButton radioButton = new RadioButton(context5);
                    ys7Var.b = radioButton;
                    radioButton.setSize(pm.M(20.0f));
                    fwe.O(radioButton, eve.a7, eve.b7, aveVar15);
                    boolean z3 = md6.a0;
                    ys7Var.addView(radioButton, f2i.d(22, 22.0f, (z3 ? 5 : 3) | 16, z3 ? 0 : 20, 0.0f, z3 ? 20 : 0, 0.0f));
                    cg2 cg2Var = new cg2(24, aveVar15, context5);
                    ys7Var.c = cg2Var;
                    int i17 = eve.X5;
                    cg2Var.b(-1, i17, eve.e7);
                    cg2Var.setDrawUnchecked(false);
                    cg2Var.setDrawBackgroundAsArc(3);
                    boolean z4 = md6.a0;
                    ys7Var.addView(cg2Var, f2i.d(26, 26.0f, (z4 ? 5 : 3) | 16, z4 ? 0 : 18, 0.0f, z4 ? 18 : 0, 0.0f));
                    cg2Var.a(true, false);
                    TextView textView7 = new TextView(context5);
                    ys7Var.a = textView7;
                    fwe.X(textView7, eve.A6, aveVar15);
                    qm8.x(textView7, 1, 16.0f, 1, 1);
                    textView7.setSingleLine(true);
                    textView7.setEllipsize(TextUtils.TruncateAt.END);
                    textView7.setGravity((md6.a0 ? 5 : 3) | 16);
                    boolean z5 = md6.a0;
                    ys7Var.addView(textView7, f2i.d(-2, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 23 : 61, 0.0f, z5 ? 61 : 23, 0.0f));
                    fwe.h(i17, aveVar15, ys7Var);
                    view9 = ys7Var;
                } else if (i == 2) {
                    j13 j13Var = new j13(70, aveVar15, context5);
                    j13Var.d = (byte) 61;
                    fwe.h(eve.X5, aveVar15, j13Var);
                    view9 = j13Var;
                } else if (i != 3) {
                    bh5 bh5Var2 = new bh5(context5, aveVar15);
                    fwe.h(eve.X5, aveVar15, bh5Var2);
                    view9 = bh5Var2;
                } else {
                    view9 = new uba(context5, (s98) null);
                }
                return tm6.k(view9, view9, -1, -2);
            case 18:
                return T(viewGroup, i);
            case 19:
                go8 go8Var = new go8((an8) obj, viewGroup.getContext());
                go8Var.setLayoutParams(new l89(-1, -2));
                return new k79(go8Var);
            case 20:
                j69 j69Var = (j69) obj;
                Context context6 = viewGroup.getContext();
                if (i == 0) {
                    i69 i69Var = new i69(context6);
                    i69Var.a(j69Var.T1, j69Var.R1);
                    view10 = i69Var;
                } else if (i != 1) {
                    view10 = i != 2 ? i != 3 ? new View(context6) : new p2a(context6, true, false, j69Var.K0, true) : new bh5(context6, 22);
                } else {
                    int i18 = eve.U6;
                    View ubaVar2 = new uba(context6, eve.v0(null, i18, false), 0);
                    fwe.h(i18, null, ubaVar2);
                    view10 = ubaVar2;
                }
                return tm6.k(view10, view10, -1, -2);
            case 21:
                if (i == 0) {
                    frameLayout6 = new u85(viewGroup.getContext(), null);
                } else if (i == 1) {
                    Context context7 = viewGroup.getContext();
                    ?? pv9Var = new pv9(context7);
                    aea aeaVar = new aea(2, null, context7);
                    pv9Var.a = aeaVar;
                    aeaVar.r.setVisibility(8);
                    pv9Var.addView(aeaVar);
                    frameLayout6 = pv9Var;
                } else {
                    frameLayout6 = new qv9(0, null, viewGroup.getContext());
                }
                frameLayout6.setLayoutParams(new l89(-1, -2));
                return new k79(frameLayout6);
            case 22:
                dw9 dw9Var = (dw9) obj;
                return new k79(new cw9(dw9Var, dw9Var.getContext()));
            case 23:
                return U(viewGroup, i);
            case 24:
                oy0 oy0Var = new oy0(((bta) obj).getContext());
                oy0Var.a = 0;
                return new k79(oy0Var);
            case 25:
                return V(viewGroup, i);
            case 26:
                return W(viewGroup, i);
            case 27:
                b7f b7fVar = new b7f((d7f) obj, viewGroup.getContext());
                b7fVar.setLayoutParams(new l89(-2, -1));
                return new k79(b7fVar);
            default:
                d5g d5gVar = (d5g) obj;
                return new k79(new a5g(d5gVar.I, d5gVar.c));
        }
    }

    @Override // d89
    public final void y(z89 z89Var) {
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 3:
                mi1 mi1Var = (mi1) obj;
                View view = z89Var.a;
                if (!(view instanceof gi1)) {
                    if (!(view instanceof txe)) {
                        mi1.n1(view);
                        break;
                    } else {
                        ((txe) view).setOverrideBackground(mi1Var.L);
                        break;
                    }
                } else {
                    fi1 fi1Var = ((gi1) view).b;
                    xtb xtbVar = mi1Var.H;
                    if (xtbVar instanceof ztb) {
                        fi1Var.c(hd7.a(xtbVar), false);
                        fi1Var.d(((ztb) mi1Var.H).pattern_document_id, true, false);
                    } else {
                        fi1Var.b(mi1Var.s, false);
                        fi1Var.d(mi1Var.x, false, false);
                    }
                    fi1Var.e(pth.f(mi1Var.H), pth.A(mi1Var.H), false);
                    fi1Var.setForum(mi1Var.d1());
                    fi1Var.a(mi1Var.f);
                    break;
                }
            case 22:
                dw9 dw9Var = (dw9) obj;
                ArrayList arrayList = dw9Var.r;
                int b2 = z89Var.b();
                if (b2 >= 0 && b2 < arrayList.size()) {
                    ((cw9) z89Var.a).a(((aw9) arrayList.get(b2)).a.h == dw9Var.h, false);
                    break;
                }
                break;
        }
    }

    private final void G(z89 z89Var, int i) {
    }

    private final void H(z89 z89Var, int i) {
    }
}
