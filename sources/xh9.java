// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class xh9 extends rh9 implements tqb {
    public final ArrayList E;
    public vh9 F;
    public int G;
    public int H;
    public final pk7 I;
    public final int n;
    public final wqb r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final mj9 x;
    public final TextView y;

    public xh9(int i, wqb wqbVar, Context context) {
        super(context);
        this.E = new ArrayList();
        this.I = new pk7(this, (byte) 17);
        this.n = i;
        this.r = wqbVar;
        f(hm.L(16.0f), hm.L(4.0f), hm.L(16.0f), hm.L(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        final byte b = 0;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, dve.e(-1, -1, 23));
        mj9 mj9Var = new mj9(R.drawable.msg_add, wqbVar, context);
        mj9Var.e = (byte) 19;
        mj9Var.updateColors();
        this.x = mj9Var;
        final byte b2 = 1;
        mj9Var.setSelected(true);
        mj9Var.setContentDescription(nd6.M0(2131754479, null));
        mj9Var.setOnClickListener(new View.OnClickListener(this) { // from class: th9
            public final /* synthetic */ xh9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ml0 ml0Var;
                ml0 ml0Var2;
                byte b3 = b;
                xh9 xh9Var = this.b;
                switch (b3) {
                    case 0:
                        vh9 vh9Var = xh9Var.F;
                        if (vh9Var != null && (ml0Var = xh9Var.a) != null) {
                            hl9 hl9Var = ((zk9) vh9Var).a;
                            hl9Var.m3(false);
                            hl9Var.p3.R(new el9(hl9Var, ml0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        vh9 vh9Var2 = xh9Var.F;
                        if (vh9Var2 != null && (ml0Var2 = xh9Var.a) != null) {
                            hl9 hl9Var2 = ((zk9) vh9Var2).a;
                            hl9Var2.m3(false);
                            hl9Var2.p3.R(new el9(hl9Var2, ml0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(mj9Var, dve.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(nd6.M0(2131745707, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hm.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(hm.L(7.0f));
        textView.setPadding(hm.L(15.0f), 0, hm.L(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: th9
            public final /* synthetic */ xh9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ml0 ml0Var;
                ml0 ml0Var2;
                byte b3 = b2;
                xh9 xh9Var = this.b;
                switch (b3) {
                    case 0:
                        vh9 vh9Var = xh9Var.F;
                        if (vh9Var != null && (ml0Var = xh9Var.a) != null) {
                            hl9 hl9Var = ((zk9) vh9Var).a;
                            hl9Var.m3(false);
                            hl9Var.p3.R(new el9(hl9Var, ml0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        vh9 vh9Var2 = xh9Var.F;
                        if (vh9Var2 != null && (ml0Var2 = xh9Var.a) != null) {
                            hl9 hl9Var2 = ((zk9) vh9Var2).a;
                            hl9Var2.m3(false);
                            hl9Var2.p3.R(new el9(hl9Var2, ml0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(textView, dve.e(-2, 38, 17));
        int i2 = brb.Fi;
        int v0 = brb.v0(i2, wqbVar);
        int v = brb.v(brb.v0(brb.d6, wqbVar), brb.p1(0.1f, v0));
        asb.X(textView, i2, wqbVar);
        textView.setBackground(brb.Z(v, brb.p1(0.16f, v0), hm.L(19.0f), hm.L(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_add).mutate();
        asb.x(this, mutate, i2, wqbVar, PorterDuff.Mode.SRC_IN);
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(mutate, (Drawable) null, (Drawable) null, (Drawable) null);
    }

    public static boolean g(View view, float f, float f2) {
        if (view.getVisibility() != 0) {
            return false;
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        if (f >= iArr[0] && f <= view.getWidth() + r2) {
            if (f2 >= iArr[1] && f2 <= view.getHeight() + r0) {
                return true;
            }
        }
        return false;
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.d6));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i() {
        TL_iv.pageBlockButtonRow pageblockbuttonrow;
        int size;
        int i;
        ArrayList<TL_keyboard.PageButton> arrayList;
        LinearLayout linearLayout = this.w;
        linearLayout.removeAllViews();
        ArrayList arrayList2 = this.E;
        arrayList2.clear();
        ml0 ml0Var = this.a;
        if (ml0Var != null) {
            TL_iv.PageBlock pageBlock = ml0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                size = (pageblockbuttonrow != null || (arrayList = pageblockbuttonrow.buttons) == null) ? 0 : arrayList.size();
                i = 0;
                while (i < size) {
                    uh9 uh9Var = new uh9(this, getContext(), pageblockbuttonrow.buttons.get(i), i);
                    arrayList2.add(uh9Var);
                    linearLayout.addView(uh9Var, dve.t(-2, -1, 16, i == 0 ? 0 : 7, 0, 0, 0));
                    i++;
                }
                boolean z = size >= 8;
                this.s.setVisibility(size <= 0 ? 0 : 8);
                this.y.setVisibility(size != 0 ? 0 : 8);
                this.x.setVisibility((size > 0 || !z) ? 8 : 0);
                requestLayout();
            }
        }
        pageblockbuttonrow = null;
        if (pageblockbuttonrow != null) {
        }
        i = 0;
        while (i < size) {
        }
        if (size >= 8) {
        }
        this.s.setVisibility(size <= 0 ? 0 : 8);
        this.y.setVisibility(size != 0 ? 0 : 8);
        this.x.setVisibility((size > 0 || !z) ? 8 : 0);
        requestLayout();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int L;
        int L2;
        int i3;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        ArrayList arrayList = this.E;
        int size2 = arrayList.size();
        int L3 = (size2 <= 0 || size2 >= 8) ? 0 : hm.L(45.0f);
        HorizontalScrollView horizontalScrollView = this.s;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) horizontalScrollView.getLayoutParams();
        if (layoutParams.rightMargin != L3) {
            layoutParams.rightMargin = L3;
            horizontalScrollView.setLayoutParams(layoutParams);
        }
        if (size2 > 0) {
            int max = Math.max(0, ((size - getPaddingLeft()) - getPaddingRight()) - L3);
            int size3 = arrayList.size();
            if (size3 != 0) {
                int i6 = size3 - 1;
                int max2 = Math.max(0, max - (hm.L(7.0f) * i6));
                int[] iArr = new int[size3];
                int i7 = 0;
                for (int i8 = 0; i8 < size3; i8++) {
                    uh9 uh9Var = (uh9) arrayList.get(i8);
                    uh9Var.getClass();
                    int max3 = Math.max(hm.L(34.0f), uh9Var.a.i());
                    iArr[i8] = max3;
                    i7 += max3;
                }
                if (i7 <= max2) {
                    boolean[] zArr = new boolean[size3];
                    int i9 = size3;
                    boolean z = true;
                    while (z && i9 > 0) {
                        int i10 = max2 / i9;
                        int i11 = i9;
                        boolean z2 = false;
                        for (int i12 = 0; i12 < size3; i12++) {
                            if (!zArr[i12] && (i5 = iArr[i12]) > i10) {
                                zArr[i12] = true;
                                max2 -= i5;
                                i11--;
                                z2 = true;
                            }
                        }
                        z = z2;
                        i9 = i11;
                    }
                    if (i9 > 0) {
                        int i13 = max2 / i9;
                        int i14 = max2 - (i9 * i13);
                        for (int i15 = 0; i15 < size3; i15++) {
                            if (!zArr[i15]) {
                                int i16 = i14 - 1;
                                iArr[i15] = (i14 > 0 ? 1 : 0) + i13;
                                i14 = i16;
                            }
                        }
                    }
                } else {
                    int i17 = 0;
                    for (int i18 = 0; i18 < size3; i18++) {
                        int i19 = iArr[i18];
                        uh9 uh9Var2 = (uh9) arrayList.get(i18);
                        uh9Var2.getClass();
                        i17 += i19 - Math.max(hm.L(34.0f), uh9Var2.a.f());
                    }
                    if (i17 <= 0) {
                        for (int i20 = 0; i20 < size3; i20++) {
                            uh9 uh9Var3 = (uh9) arrayList.get(i20);
                            uh9Var3.getClass();
                            iArr[i20] = Math.max(hm.L(34.0f), uh9Var3.a.f());
                        }
                    } else {
                        int min = Math.min(i7 - max2, i17);
                        int i21 = 0;
                        int i22 = 0;
                        while (i21 < size3) {
                            int i23 = iArr[i21];
                            uh9 uh9Var4 = (uh9) arrayList.get(i21);
                            uh9Var4.getClass();
                            int max4 = i23 - Math.max(hm.L(34.0f), uh9Var4.a.f());
                            if (i21 == i6) {
                                i4 = min - i22;
                                i3 = min;
                            } else {
                                i3 = min;
                                i4 = (int) ((min * max4) / i17);
                            }
                            int min2 = Math.min(i4, max4);
                            iArr[i21] = iArr[i21] - min2;
                            i22 += min2;
                            i21++;
                            min = i3;
                        }
                    }
                }
                for (int i24 = 0; i24 < size3; i24++) {
                    uh9 uh9Var5 = (uh9) arrayList.get(i24);
                    int i25 = iArr[i24];
                    wm9 wm9Var = uh9Var5.a;
                    wm9Var.e = Math.max(hm.L(34.0f), i25);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) uh9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i26 = layoutParams2.width;
                        int i27 = wm9Var.e;
                        if (i26 != i27) {
                            layoutParams2.width = i27;
                            uh9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            L = ((uh9) arrayList.get(0)).a.d();
            L2 = hm.L(8.0f);
        } else {
            L = hm.L(rha.S0 + 18);
            L2 = hm.L(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + L2 + L;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingBottom, TLObject.FLAG_30));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override // tqb
    public final void updateColors() {
        this.x.updateColors();
        int i = brb.Fi;
        wqb wqbVar = this.r;
        int v0 = brb.v0(i, wqbVar);
        int i2 = brb.d6;
        int v02 = brb.v0(i2, wqbVar);
        if (v0 == this.G && v02 == this.H) {
            return;
        }
        this.G = v0;
        this.H = v02;
        TextView textView = this.y;
        Drawable background = textView.getBackground();
        brb.F1(background, brb.v(v02, brb.p1(0.1f, v0)), false);
        brb.F1(background, brb.p1(0.16f, v0), true);
        textView.invalidate();
        pk7 pk7Var = this.I;
        removeCallbacks(pk7Var);
        postDelayed(pk7Var, 100L);
        try {
            if (getBackground() instanceof nj9) {
                ((nj9) getBackground()).a(brb.v0(i2, wqbVar));
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
