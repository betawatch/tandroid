// default package

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Comparator$-CC;
import j$.util.List;
import j$.util.Objects;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vya extends rz0 {
    public final int O1;
    public final LinearLayout P1;
    public final g91[] Q1;
    public final ArrayList R1;
    public final ArrayList S1;
    public final ArrayList T1;
    public final ArrayList U1;
    public final jf0 V1;
    public final jf0 W1;
    public final jf0 X1;
    public final v94 Y1;
    public final oya Z1;
    public final uya a2;
    public qya b2;
    public final FrameLayout c2;
    public final ImageView d2;
    public final ImageView e2;
    public final pya f2;
    public final TextView g2;
    public final View h2;
    public final at3 i2;
    public final nm0 j2;
    public rya k2;
    public final boolean l2;
    public boolean m2;
    public final jpc n2;
    public int o2;
    public int p2;
    public int q2;

    public vya(Context context, nvb nvbVar, int i, String str, ArrayList arrayList, boolean z) {
        super(context, null, false, false, nvbVar);
        nm0 nm0Var;
        byte b = 1;
        this.q2 = 1;
        this.O1 = i;
        this.l2 = z;
        ArrayList c = u0c.c(TL_stars.starGiftAttributeBackdrop.class, arrayList);
        this.R1 = c;
        jf0 jf0Var = new jf0(c);
        this.V1 = jf0Var;
        jf0Var.b = false;
        ArrayList c2 = u0c.c(TL_stars.starGiftAttributePattern.class, arrayList);
        this.S1 = c2;
        jf0 jf0Var2 = new jf0(c2);
        this.W1 = jf0Var2;
        jf0Var2.b = false;
        this.T1 = u0c.c(TL_stars.starGiftAttributeModel.class, arrayList);
        ArrayList arrayList2 = new ArrayList();
        this.U1 = arrayList2;
        if (z) {
            int i2 = 0;
            while (i2 < this.T1.size()) {
                TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) this.T1.get(i2);
                if (stargiftattributemodel.rarity instanceof TL_stars.TL_starGiftAttributeRarity) {
                    this.U1.add(stargiftattributemodel);
                    this.T1.remove(i2);
                    i2--;
                }
                i2++;
            }
        } else {
            arrayList2.clear();
        }
        List.-EL.sort(this.R1, Comparator$-CC.comparingDouble(new bw7((byte) 3)));
        List.-EL.sort(this.S1, Comparator$-CC.comparingDouble(new bw7((byte) 4)));
        List.-EL.sort(this.T1, Comparator$-CC.comparingDouble(new bw7((byte) 5)));
        List.-EL.sort(this.U1, Comparator$-CC.comparingDouble(new bw7((byte) 5)));
        jf0 jf0Var3 = new jf0(this.T1);
        this.X1 = jf0Var3;
        jf0Var3.b = false;
        ViewParent parent = this.k1.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.k1);
        }
        this.B1 = false;
        this.A1 = ul.M(6.0f);
        this.w = true;
        int T0 = T0();
        this.p2 = T0;
        o0(T0);
        F();
        n35 d = this.V0.d(new nya(this));
        if (Build.VERSION.SDK_INT < 31 || !fma.f()) {
            this.i2 = null;
            nm0 nm0Var2 = new nm0(d, d, d);
            this.j2 = nm0Var2;
            nm0Var = nm0Var2;
        } else {
            at3 at3Var = new at3(false);
            this.i2 = at3Var;
            this.V0.a(at3Var);
            q35 q35Var = new q35(d);
            q35Var.f = d;
            q35Var.d = at3Var;
            q35Var.e = -2;
            nm0Var = new nm0(q35Var, q35Var, q35Var);
            this.j2 = nm0Var;
            nm0Var.k = true;
            int M = wc6.e(262144) ? ul.M(8.0f) : ul.M(48.0f);
            nm0Var.d = M;
            nm0Var.e = M;
        }
        nm0Var.j = this.V0;
        v94 v94Var = new v94(3, false);
        this.Y1 = v94Var;
        v94Var.O = new gs1(this, (byte) 17);
        this.j1.setPadding(ul.M(16.0f), 0, ul.M(16.0f), ul.M(74.0f));
        this.j1.setClipToPadding(false);
        this.j1.setLayoutManager(v94Var);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.j(new wr7(this, (byte) 27));
        this.V0.b(this.j1);
        oya oyaVar = new oya();
        this.Z1 = oyaVar;
        oyaVar.C = false;
        oyaVar.m = false;
        oyaVar.n(280L);
        oyaVar.o(n63.h);
        oyaVar.D = (byte) 30;
        this.j1.setItemAnimator(oyaVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c2 = frameLayout;
        frameLayout.setClipChildren(false);
        pya pyaVar = new pya(this, context, nvbVar, new kna(this, (byte) 11), new b20(b), new b20(b), new b20(b), new b20(b), new b20(b), new b20(b));
        this.f2 = pyaVar;
        pyaVar.d(new o1b(1, 1));
        pyaVar.setPreviewingAttributes(arrayList);
        pyaVar.removeView(pyaVar.Q);
        int i3 = -1;
        frameLayout.addView(pyaVar, n0f.c(-1.0f, -1));
        int i4 = this.s0;
        frameLayout.setPadding(i4, 0, i4, 0);
        ImageView imageView = new ImageView(context);
        this.d2 = imageView;
        imageView.setBackground(svb.Z(0, 285212671, 16, 16));
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setOnClickListener(new mya(this, (byte) 0));
        b7f.a(imageView);
        frameLayout.addView(imageView, n0f.d(32, 32.0f, 51, 12.0f, 14.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.e2 = imageView2;
        imageView2.setBackground(svb.Z(0, 285212671, 16, 16));
        imageView2.setImageResource(R.drawable.filled_gift_pause_24);
        imageView2.setScaleType(scaleType);
        byte b2 = 17;
        imageView2.setOnClickListener(new x39(this, arrayList, b2));
        b7f.a(imageView2);
        frameLayout.addView(imageView2, n0f.d(32, 32.0f, 53, 0.0f, 14.0f, 12.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(ul.o());
        textView.setTextSize(1, 21.0f);
        textView.setText(str);
        textView.setGravity(17);
        textView.setTextColor(-1);
        TextView l = er8.l(frameLayout, textView, n0f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 102.0f), context);
        this.g2 = l;
        float f = 13.0f;
        gu2.q(13.0f, 1, 2131750012, l, null);
        l.setGravity(17);
        int i5 = -1879048193;
        l.setTextColor(-1879048193);
        frameLayout.addView(l, n0f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 82.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        this.Q1 = new g91[3];
        this.a2 = new uya(context, nvbVar, new ax9(this, (byte) 6));
        int i6 = 0;
        while (true) {
            g91[] g91VarArr = this.Q1;
            if (i6 >= g91VarArr.length) {
                this.c2.addView(this.P1, n0f.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 18.0f));
                this.b.addView(this.c2, n0f.e(-1, yt7.l5, 55));
                int T02 = T0();
                View view = new View(context);
                this.h2 = view;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{qo2.o(T02, yt7.p2), T02 & 16777215}));
                view.setAlpha(0.0f);
                FrameLayout.LayoutParams e = n0f.e(-1, 0, 48);
                e.height = ul.m;
                this.b.addView(view, e);
                this.a2.setPadding(ul.M(8.0f), ul.M(8.0f), ul.M(8.0f), ul.M(8.0f));
                lm0 c3 = this.j2.c(this.a2, null, false);
                c3.r(ul.M(4.0f));
                c3.s(ul.M(28.0f));
                c3.q(new em0(svb.d6, nvbVar));
                this.a2.setBackground(c3);
                this.b.addView(this.a2, n0f.d(yt7.q4, 64.0f, 81, 0.0f, 0.0f, 0.0f, 5.0f));
                this.k2 = new rya((TL_stars.starGiftAttributeBackdrop) u0c.d(arrayList, TL_stars.starGiftAttributeBackdrop.class), (TL_stars.starGiftAttributePattern) u0c.d(arrayList, TL_stars.starGiftAttributePattern.class), (TL_stars.starGiftAttributeModel) u0c.d(arrayList, TL_stars.starGiftAttributeModel.class));
                this.b2.O(false);
                X0(false);
                ce9 ce9Var = this.j1;
                ViewGroup viewGroup = this.b;
                Objects.requireNonNull(ce9Var);
                this.n2 = new jpc(ce9Var, viewGroup, new qg5(ce9Var, (byte) 0));
                this.V0.i(this.b);
                this.V0.a = new nya(this);
                return;
            }
            g91 g91Var = new g91(context);
            float f2 = f;
            g91Var.setClipChildren(false);
            ao aoVar = new ao(context, true, false, false);
            g91Var.c = aoVar;
            aoVar.setTypeface(ul.o());
            aoVar.setTextSize(ul.M(f2));
            aoVar.setTextColor(i3);
            aoVar.setGravity(b2);
            g91Var.addView(aoVar, n0f.d(-1, 16.0f, 49, 4.0f, 6.0f, 4.0f, 0.0f));
            TextView textView2 = new TextView(context);
            g91Var.b = textView2;
            textView2.setTextSize(1, 12.0f);
            textView2.setTextColor(i5);
            textView2.setGravity(b2);
            g91Var.addView(textView2, n0f.d(-1, -2.0f, 49, 4.0f, 20.0f, 4.0f, 0.0f));
            ao aoVar2 = new ao(context, false, false, false);
            g91Var.d = aoVar2;
            aoVar2.setTypeface(ul.o());
            aoVar2.setTextColor(i3);
            aoVar2.setGravity(5);
            aoVar2.getDrawable().U = true;
            aoVar2.setTextSize(ul.M(11.0f));
            aoVar2.setPadding(ul.M(4.0f), ul.M(1.0f), ul.M(4.0f), ul.M(1.0f));
            aoVar2.setSizeableBackground(new z1b(ul.M(10.0f), 285212671));
            g91Var.addView(aoVar2, n0f.d(-1, 16.0f, 53, 0.0f, -9.0f, -4.0f, 0.0f));
            g91VarArr[i6] = g91Var;
            if (i6 == 0) {
                ((TextView) this.Q1[i6].b).setText(fg6.M0(2131749408, null));
            } else if (i6 == 1) {
                ((TextView) this.Q1[i6].b).setText(fg6.M0(2131749425, null));
            } else if (i6 == 2) {
                ((TextView) this.Q1[i6].b).setText(fg6.M0(2131749406, null));
            }
            b7f.a(this.Q1[i6]);
            this.Q1[i6].setOnClickListener(new w0(this, i6, (byte) 26));
            this.Q1[i6].setBackground(svb.Z(0, 285212671, 10, 10));
            LinearLayout linearLayout2 = this.P1;
            g91[] g91VarArr2 = this.Q1;
            linearLayout2.addView(g91VarArr2[i6], n0f.q(0, 42, 1.0f, 7, 0, 0, i6 != g91VarArr2.length - 1 ? 11 : 0, 0));
            i6++;
            f = f2;
            i3 = -1;
            i5 = -1879048193;
            b2 = 17;
        }
    }

    public static double U0(TL_stars.StarGiftAttribute starGiftAttribute) {
        TL_stars.StarGiftAttributeRarity starGiftAttributeRarity = starGiftAttribute.rarity;
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarity) {
            return ((TL_stars.TL_starGiftAttributeRarity) starGiftAttributeRarity).permille;
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityLegendary) {
            return 0.01d;
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityEpic) {
            return 0.02d;
        }
        if (starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityRare) {
            return 0.03d;
        }
        return starGiftAttributeRarity instanceof TL_stars.TL_starGiftAttributeRarityUncommon ? 0.04d : 0.0d;
    }

    @Override // rz0
    public final be9 B0(ce9 ce9Var) {
        qya qyaVar = new qya(this, this.j1, getContext(), this.O1, new hp8(this, (byte) 25), this.H0);
        this.b2 = qyaVar;
        qyaVar.r = false;
        return qyaVar;
    }

    @Override // rz0
    public final ce9 C0(Context context) {
        return new j3a(this, context, this.H0, (byte) 4);
    }

    @Override // rz0
    public final CharSequence E0() {
        return null;
    }

    @Override // qy0
    public final boolean R(float f, float f2) {
        FrameLayout frameLayout = this.c2;
        return frameLayout.getVisibility() == 0 && frameLayout.getY() > f2;
    }

    public final int T0() {
        return qo2.f(0.1f, svb.w0(svb.i5, this.H0), svb.w0(svb.h5, this.H0));
    }

    public final boolean V0(rya ryaVar) {
        if (this.q2 == 1) {
            return false;
        }
        int i = this.a2.s;
        rya ryaVar2 = this.k2;
        if (ryaVar2 == null) {
            return false;
        }
        if (i == 1) {
            if (ryaVar.a != ryaVar2.a) {
                return false;
            }
        } else if (i == 2) {
            if (ryaVar.b != ryaVar2.b) {
                return false;
            }
        } else if (i != 0 || ryaVar.c != ryaVar2.c) {
            return false;
        }
        return true;
    }

    public final void W0(int i) {
        if (this.q2 == i) {
            return;
        }
        this.q2 = i;
        this.e2.setImageResource(i == 2 ? R.drawable.filled_gift_play_24 : R.drawable.filled_gift_pause_24);
        this.g2.setText(fg6.M0(i == 2 ? 2131750011 : 2131750012, null));
        Y0();
    }

    public final void X0(boolean z) {
        pya pyaVar = this.f2;
        if (pyaVar.getUpgradeImageViewAttribute() == null || pyaVar.getUpgradeBackdropAttribute() == null || pyaVar.getUpgradePatternAttribute() == null) {
            return;
        }
        g91[] g91VarArr = this.Q1;
        ((ao) g91VarArr[0].c).c(pyaVar.getUpgradeImageViewAttribute().name, z, true);
        ((ao) g91VarArr[0].d).setText(m2b.u1(pyaVar.getUpgradeImageViewAttribute().rarity, new Integer[1]));
        ((ao) g91VarArr[1].c).c(pyaVar.getUpgradeBackdropAttribute().name, z, true);
        ((ao) g91VarArr[1].d).c(ec.J0(pyaVar.getUpgradeBackdropAttribute().getRarityPermille()), z, true);
        ((ao) g91VarArr[2].c).c(pyaVar.getUpgradePatternAttribute().name, z, true);
        ((ao) g91VarArr[2].d).c(ec.J0(pyaVar.getUpgradePatternAttribute().getRarityPermille()), z, true);
    }

    public final void Y0() {
        tya tyaVar;
        rya ryaVar;
        ce9 ce9Var = this.j1;
        int childCount = ce9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = ce9Var.getChildAt(i);
            if ((childAt instanceof tya) && (ryaVar = (tyaVar = (tya) childAt).w) != null) {
                boolean V0 = V0(ryaVar);
                tyaVar.c.g(V0, true);
                tyaVar.r.a(V0, true);
            }
        }
    }

    @Override // qy0
    public final void h0() {
        WindowInsets windowInsets = this.f;
        int systemWindowInsetBottom = windowInsets != null ? windowInsets.getSystemWindowInsetBottom() : 0;
        if (this.o2 != systemWindowInsetBottom) {
            this.o2 = systemWindowInsetBottom;
            this.j1.setPadding(ul.M(16.0f), 0, ul.M(16.0f), ul.M(74.0f) + systemWindowInsetBottom);
            uya uyaVar = this.a2;
            ((ViewGroup.MarginLayoutParams) uyaVar.getLayoutParams()).bottomMargin = ul.M(5.0f) + this.o2;
            uyaVar.requestLayout();
        }
    }

    @Override // qy0
    public final void i0() {
        this.V0.g();
    }

    @Override // qy0
    public final void l0() {
        super.l0();
        try {
            int T0 = T0();
            if (T0 != this.p2) {
                this.p2 = T0;
                o0(T0);
                View view = this.h2;
                if (view != null && (view.getBackground() instanceof GradientDrawable)) {
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{qo2.o(T0, yt7.p2), T0 & 16777215});
                }
            }
            uya uyaVar = this.a2;
            if (uyaVar != null) {
                int i = svb.Ll;
                nvb nvbVar = uyaVar.r;
                int r1 = svb.r1(0.09411765f, svb.w0(i, nvbVar));
                svb.r1(0.1254902f, svb.w0(i, nvbVar));
                uyaVar.e.setColor(r1);
                uyaVar.invalidate();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }
}
