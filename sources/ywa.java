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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class ywa extends lz0 {
    public final int O1;
    public final LinearLayout P1;
    public final a91[] Q1;
    public final ArrayList R1;
    public final ArrayList S1;
    public final ArrayList T1;
    public final ArrayList U1;
    public final df0 V1;
    public final df0 W1;
    public final df0 X1;
    public final r94 Y1;
    public final rwa Z1;
    public final xwa a2;
    public twa b2;
    public final FrameLayout c2;
    public final ImageView d2;
    public final ImageView e2;
    public final swa f2;
    public final TextView g2;
    public final View h2;
    public final us3 i2;
    public final im0 j2;
    public uwa k2;
    public final boolean l2;
    public boolean m2;
    public final nnc n2;
    public int o2;
    public int p2;
    public int q2;

    public ywa(Context context, stb stbVar, int i, String str, ArrayList arrayList, boolean z) {
        super(context, null, false, false, stbVar);
        im0 im0Var;
        byte b = 1;
        this.q2 = 1;
        this.O1 = i;
        this.l2 = z;
        ArrayList c = zyb.c(TL_stars.starGiftAttributeBackdrop.class, arrayList);
        this.R1 = c;
        df0 df0Var = new df0(c);
        this.V1 = df0Var;
        df0Var.b = false;
        ArrayList c2 = zyb.c(TL_stars.starGiftAttributePattern.class, arrayList);
        this.S1 = c2;
        df0 df0Var2 = new df0(c2);
        this.W1 = df0Var2;
        df0Var2.b = false;
        this.T1 = zyb.c(TL_stars.starGiftAttributeModel.class, arrayList);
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
        List.-EL.sort(this.R1, Comparator$-CC.comparingDouble(new ju7((byte) 3)));
        List.-EL.sort(this.S1, Comparator$-CC.comparingDouble(new ju7((byte) 4)));
        List.-EL.sort(this.T1, Comparator$-CC.comparingDouble(new ju7((byte) 5)));
        List.-EL.sort(this.U1, Comparator$-CC.comparingDouble(new ju7((byte) 5)));
        df0 df0Var3 = new df0(this.T1);
        this.X1 = df0Var3;
        df0Var3.b = false;
        ViewParent parent = this.k1.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.k1);
        }
        this.B1 = false;
        this.A1 = ol.M(6.0f);
        this.w = true;
        int T0 = T0();
        this.p2 = T0;
        o0(T0);
        F();
        y25 d = this.V0.d(new qwa(this));
        if (Build.VERSION.SDK_INT < 31 || !mka.f()) {
            this.i2 = null;
            im0 im0Var2 = new im0(d, d, d);
            this.j2 = im0Var2;
            im0Var = im0Var2;
        } else {
            us3 us3Var = new us3(false);
            this.i2 = us3Var;
            this.V0.a(us3Var);
            b35 b35Var = new b35(d);
            b35Var.f = d;
            b35Var.d = us3Var;
            b35Var.e = -2;
            im0Var = new im0(b35Var, b35Var, b35Var);
            this.j2 = im0Var;
            im0Var.k = true;
            int M = gc6.e(262144) ? ol.M(8.0f) : ol.M(48.0f);
            im0Var.d = M;
            im0Var.e = M;
        }
        im0Var.j = this.V0;
        r94 r94Var = new r94(3, false);
        this.Y1 = r94Var;
        r94Var.O = new as1(this, (byte) 17);
        this.j1.setPadding(ol.M(16.0f), 0, ol.M(16.0f), ol.M(74.0f));
        this.j1.setClipToPadding(false);
        this.j1.setLayoutManager(r94Var);
        this.j1.setSelectorType(9);
        this.j1.setSelectorDrawableColor(0);
        this.j1.j(new mu7(this, (byte) 26));
        this.V0.b(this.j1);
        rwa rwaVar = new rwa();
        this.Z1 = rwaVar;
        rwaVar.C = false;
        rwaVar.m = false;
        rwaVar.n(280L);
        rwaVar.o(j63.h);
        rwaVar.D = (byte) 30;
        this.j1.setItemAnimator(rwaVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c2 = frameLayout;
        frameLayout.setClipChildren(false);
        swa swaVar = new swa(this, context, stbVar, new foa(this, (byte) 5), new v10(b), new v10(b), new v10(b), new v10(b), new v10(b), new v10(b));
        this.f2 = swaVar;
        swaVar.d(new sza(1, 1));
        swaVar.setPreviewingAttributes(arrayList);
        swaVar.removeView(swaVar.Q);
        int i3 = -1;
        frameLayout.addView(swaVar, tye.c(-1.0f, -1));
        int i4 = this.s0;
        frameLayout.setPadding(i4, 0, i4, 0);
        ImageView imageView = new ImageView(context);
        this.d2 = imageView;
        imageView.setBackground(xtb.Z(0, 285212671, 16, 16));
        imageView.setImageResource(R.drawable.ic_ab_back);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER;
        imageView.setScaleType(scaleType);
        imageView.setOnClickListener(new xs8(this, (byte) 29));
        e5f.a(imageView);
        frameLayout.addView(imageView, tye.d(32, 32.0f, 51, 12.0f, 14.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.e2 = imageView2;
        imageView2.setBackground(xtb.Z(0, 285212671, 16, 16));
        imageView2.setImageResource(R.drawable.filled_gift_pause_24);
        imageView2.setScaleType(scaleType);
        imageView2.setOnClickListener(new w29(this, arrayList, (byte) 16));
        e5f.a(imageView2);
        frameLayout.addView(imageView2, tye.d(32, 32.0f, 53, 0.0f, 14.0f, 12.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTypeface(ol.o());
        textView.setTextSize(1, 21.0f);
        textView.setText(str);
        int i5 = 17;
        textView.setGravity(17);
        textView.setTextColor(-1);
        TextView l = op8.l(frameLayout, textView, tye.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 102.0f), context);
        this.g2 = l;
        float f = 13.0f;
        wt2.r(13.0f, 1, 2131750011, l, null);
        l.setGravity(17);
        int i6 = -1879048193;
        l.setTextColor(-1879048193);
        frameLayout.addView(l, tye.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 82.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.P1 = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setClipChildren(false);
        this.Q1 = new a91[3];
        this.a2 = new xwa(context, stbVar, new bn9(this, (byte) 7));
        int i7 = 0;
        while (true) {
            a91[] a91VarArr = this.Q1;
            if (i7 >= a91VarArr.length) {
                this.c2.addView(this.P1, tye.d(-1, -2.0f, 87, 16.0f, 0.0f, 16.0f, 18.0f));
                this.b.addView(this.c2, tye.e(-1, es7.l5, 55));
                int T02 = T0();
                View view = new View(context);
                this.h2 = view;
                view.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{lo2.o(T02, es7.p2), T02 & 16777215}));
                view.setAlpha(0.0f);
                FrameLayout.LayoutParams e = tye.e(-1, 0, 48);
                e.height = ol.m;
                this.b.addView(view, e);
                this.a2.setPadding(ol.M(8.0f), ol.M(8.0f), ol.M(8.0f), ol.M(8.0f));
                gm0 c3 = this.j2.c(this.a2, null, false);
                c3.r(ol.M(4.0f));
                c3.s(ol.M(28.0f));
                c3.q(new zl0(xtb.d6, stbVar));
                this.a2.setBackground(c3);
                this.b.addView(this.a2, tye.d(es7.q4, 64.0f, 81, 0.0f, 0.0f, 0.0f, 5.0f));
                this.k2 = new uwa((TL_stars.starGiftAttributeBackdrop) zyb.d(arrayList, TL_stars.starGiftAttributeBackdrop.class), (TL_stars.starGiftAttributePattern) zyb.d(arrayList, TL_stars.starGiftAttributePattern.class), (TL_stars.starGiftAttributeModel) zyb.d(arrayList, TL_stars.starGiftAttributeModel.class));
                this.b2.O(false);
                X0(false);
                mc9 mc9Var = this.j1;
                ViewGroup viewGroup = this.b;
                Objects.requireNonNull(mc9Var);
                this.n2 = new nnc(mc9Var, viewGroup, new cg5(mc9Var, (byte) 0));
                this.V0.i(this.b);
                this.V0.a = new qwa(this);
                return;
            }
            a91 a91Var = new a91(context);
            float f2 = f;
            a91Var.setClipChildren(false);
            un unVar = new un(context, true, false, false);
            a91Var.c = unVar;
            unVar.setTypeface(ol.o());
            unVar.setTextSize(ol.M(f2));
            unVar.setTextColor(i3);
            unVar.setGravity(i5);
            a91Var.addView(unVar, tye.d(-1, 16.0f, 49, 4.0f, 6.0f, 4.0f, 0.0f));
            TextView textView2 = new TextView(context);
            a91Var.b = textView2;
            textView2.setTextSize(1, 12.0f);
            textView2.setTextColor(i6);
            textView2.setGravity(i5);
            a91Var.addView(textView2, tye.d(-1, -2.0f, 49, 4.0f, 20.0f, 4.0f, 0.0f));
            un unVar2 = new un(context, false, false, false);
            a91Var.d = unVar2;
            unVar2.setTypeface(ol.o());
            unVar2.setTextColor(i3);
            unVar2.setGravity(5);
            unVar2.getDrawable().U = true;
            unVar2.setTextSize(ol.M(11.0f));
            unVar2.setPadding(ol.M(4.0f), ol.M(1.0f), ol.M(4.0f), ol.M(1.0f));
            unVar2.setSizeableBackground(new d0b(ol.M(10.0f), 285212671));
            a91Var.addView(unVar2, tye.d(-1, 16.0f, 53, 0.0f, -9.0f, -4.0f, 0.0f));
            a91VarArr[i7] = a91Var;
            if (i7 == 0) {
                ((TextView) this.Q1[i7].b).setText(pf6.M0(2131749407, null));
            } else if (i7 == 1) {
                ((TextView) this.Q1[i7].b).setText(pf6.M0(2131749424, null));
            } else if (i7 == 2) {
                ((TextView) this.Q1[i7].b).setText(pf6.M0(2131749405, null));
            }
            e5f.a(this.Q1[i7]);
            this.Q1[i7].setOnClickListener(new w0(this, i7, (byte) 25));
            this.Q1[i7].setBackground(xtb.Z(0, 285212671, 10, 10));
            LinearLayout linearLayout2 = this.P1;
            a91[] a91VarArr2 = this.Q1;
            linearLayout2.addView(a91VarArr2[i7], tye.q(0, 42, 1.0f, 7, 0, 0, i7 != a91VarArr2.length - 1 ? 11 : 0, 0));
            i7++;
            f = f2;
            i3 = -1;
            i6 = -1879048193;
            i5 = 17;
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

    @Override // lz0
    public final lc9 B0(mc9 mc9Var) {
        twa twaVar = new twa(this, this.j1, getContext(), this.O1, new rn8(this, (byte) 24), this.H0);
        this.b2 = twaVar;
        twaVar.r = false;
        return twaVar;
    }

    @Override // lz0
    public final mc9 C0(Context context) {
        return new s1a(this, context, this.H0, (byte) 4);
    }

    @Override // lz0
    public final CharSequence E0() {
        return null;
    }

    @Override // ky0
    public final boolean R(float f, float f2) {
        FrameLayout frameLayout = this.c2;
        return frameLayout.getVisibility() == 0 && frameLayout.getY() > f2;
    }

    public final int T0() {
        return lo2.f(0.1f, xtb.v0(xtb.i5, this.H0), xtb.v0(xtb.h5, this.H0));
    }

    public final boolean V0(uwa uwaVar) {
        if (this.q2 == 1) {
            return false;
        }
        int i = this.a2.s;
        uwa uwaVar2 = this.k2;
        if (uwaVar2 == null) {
            return false;
        }
        if (i == 1) {
            if (uwaVar.a != uwaVar2.a) {
                return false;
            }
        } else if (i == 2) {
            if (uwaVar.b != uwaVar2.b) {
                return false;
            }
        } else if (i != 0 || uwaVar.c != uwaVar2.c) {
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
        this.g2.setText(pf6.M0(i == 2 ? 2131750010 : 2131750011, null));
        Y0();
    }

    public final void X0(boolean z) {
        swa swaVar = this.f2;
        if (swaVar.getUpgradeImageViewAttribute() == null || swaVar.getUpgradeBackdropAttribute() == null || swaVar.getUpgradePatternAttribute() == null) {
            return;
        }
        a91[] a91VarArr = this.Q1;
        ((un) a91VarArr[0].c).c(swaVar.getUpgradeImageViewAttribute().name, z, true);
        ((un) a91VarArr[0].d).setText(q0b.u1(swaVar.getUpgradeImageViewAttribute().rarity, new Integer[1]));
        ((un) a91VarArr[1].c).c(swaVar.getUpgradeBackdropAttribute().name, z, true);
        ((un) a91VarArr[1].d).c(cc.J0(swaVar.getUpgradeBackdropAttribute().getRarityPermille()), z, true);
        ((un) a91VarArr[2].c).c(swaVar.getUpgradePatternAttribute().name, z, true);
        ((un) a91VarArr[2].d).c(cc.J0(swaVar.getUpgradePatternAttribute().getRarityPermille()), z, true);
    }

    public final void Y0() {
        wwa wwaVar;
        uwa uwaVar;
        mc9 mc9Var = this.j1;
        int childCount = mc9Var.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = mc9Var.getChildAt(i);
            if ((childAt instanceof wwa) && (uwaVar = (wwaVar = (wwa) childAt).w) != null) {
                boolean V0 = V0(uwaVar);
                wwaVar.c.f(V0, true);
                wwaVar.r.a(V0, true);
            }
        }
    }

    @Override // ky0
    public final void h0() {
        WindowInsets windowInsets = this.f;
        int systemWindowInsetBottom = windowInsets != null ? windowInsets.getSystemWindowInsetBottom() : 0;
        if (this.o2 != systemWindowInsetBottom) {
            this.o2 = systemWindowInsetBottom;
            this.j1.setPadding(ol.M(16.0f), 0, ol.M(16.0f), ol.M(74.0f) + systemWindowInsetBottom);
            xwa xwaVar = this.a2;
            ((ViewGroup.MarginLayoutParams) xwaVar.getLayoutParams()).bottomMargin = ol.M(5.0f) + this.o2;
            xwaVar.requestLayout();
        }
    }

    @Override // ky0
    public final void i0() {
        this.V0.g();
    }

    @Override // ky0
    public final void l0() {
        super.l0();
        try {
            int T0 = T0();
            if (T0 != this.p2) {
                this.p2 = T0;
                o0(T0);
                View view = this.h2;
                if (view != null && (view.getBackground() instanceof GradientDrawable)) {
                    ((GradientDrawable) view.getBackground()).setColors(new int[]{lo2.o(T0, es7.p2), T0 & 16777215});
                }
            }
            xwa xwaVar = this.a2;
            if (xwaVar != null) {
                int i = xtb.Nl;
                stb stbVar = xwaVar.r;
                int p1 = xtb.p1(0.09411765f, xtb.v0(i, stbVar));
                xtb.p1(0.1254902f, xtb.v0(i, stbVar));
                xwaVar.e.setColor(p1);
                xwaVar.invalidate();
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }
}
