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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class yp9 extends sp9 implements h0c {
    public final ArrayList E;
    public wp9 F;
    public int G;
    public int H;
    public final ke7 I;
    public final int n;
    public final k0c r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final or9 x;
    public final TextView y;

    public yp9(int i, k0c k0cVar, Context context) {
        super(context);
        this.E = new ArrayList();
        this.I = new ke7(this, (byte) 18);
        this.n = i;
        this.r = k0cVar;
        f(bm.M(16.0f), bm.M(4.0f), bm.M(16.0f), bm.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        final byte b = 0;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, n6f.e(-1, -1, 23));
        or9 or9Var = new or9(R.drawable.msg_add, k0cVar, context);
        or9Var.e = (byte) 19;
        or9Var.updateColors();
        this.x = or9Var;
        final byte b2 = 1;
        or9Var.setSelected(true);
        or9Var.setContentDescription(wi6.M0(2131754479, null));
        or9Var.setOnClickListener(new View.OnClickListener(this) { // from class: up9
            public final /* synthetic */ yp9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                vl0 vl0Var;
                vl0 vl0Var2;
                byte b3 = b;
                yp9 yp9Var = this.b;
                switch (b3) {
                    case 0:
                        wp9 wp9Var = yp9Var.F;
                        if (wp9Var != null && (vl0Var = yp9Var.a) != null) {
                            ht9 ht9Var = ((zs9) wp9Var).a;
                            ht9Var.s3(false);
                            ht9Var.p3.d0(new et9(ht9Var, vl0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        wp9 wp9Var2 = yp9Var.F;
                        if (wp9Var2 != null && (vl0Var2 = yp9Var.a) != null) {
                            ht9 ht9Var2 = ((zs9) wp9Var2).a;
                            ht9Var2.s3(false);
                            ht9Var2.p3.d0(new et9(ht9Var2, vl0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(or9Var, n6f.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(wi6.M0(2131745601, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(bm.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(bm.M(7.0f));
        textView.setPadding(bm.M(15.0f), 0, bm.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: up9
            public final /* synthetic */ yp9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                vl0 vl0Var;
                vl0 vl0Var2;
                byte b3 = b2;
                yp9 yp9Var = this.b;
                switch (b3) {
                    case 0:
                        wp9 wp9Var = yp9Var.F;
                        if (wp9Var != null && (vl0Var = yp9Var.a) != null) {
                            ht9 ht9Var = ((zs9) wp9Var).a;
                            ht9Var.s3(false);
                            ht9Var.p3.d0(new et9(ht9Var, vl0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        wp9 wp9Var2 = yp9Var.F;
                        if (wp9Var2 != null && (vl0Var2 = yp9Var.a) != null) {
                            ht9 ht9Var2 = ((zs9) wp9Var2).a;
                            ht9Var2.s3(false);
                            ht9Var2.p3.d0(new et9(ht9Var2, vl0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(textView, n6f.e(-2, 38, 17));
        int i2 = p0c.xi;
        int u0 = p0c.u0(i2, k0cVar);
        int s = p0c.s(p0c.u0(p0c.X5, k0cVar), p0c.p1(0.1f, u0));
        r1c.X(textView, i2, k0cVar);
        textView.setBackground(p0c.X(s, p0c.p1(0.16f, u0), bm.M(19.0f), bm.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_add).mutate();
        r1c.x(this, mutate, i2, k0cVar, PorterDuff.Mode.SRC_IN);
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

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.X5));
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
        vl0 vl0Var = this.a;
        if (vl0Var != null) {
            TL_iv.PageBlock pageBlock = vl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                size = (pageblockbuttonrow != null || (arrayList = pageblockbuttonrow.buttons) == null) ? 0 : arrayList.size();
                i = 0;
                while (i < size) {
                    vp9 vp9Var = new vp9(this, getContext(), pageblockbuttonrow.buttons.get(i), i);
                    arrayList2.add(vp9Var);
                    linearLayout.addView(vp9Var, n6f.t(-2, -1, 16, i == 0 ? 0 : 7, 0, 0, 0));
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
        int M;
        int M2;
        int i3;
        int i4;
        int i5;
        int size = View.MeasureSpec.getSize(i);
        ArrayList arrayList = this.E;
        int size2 = arrayList.size();
        int M3 = (size2 <= 0 || size2 >= 8) ? 0 : bm.M(45.0f);
        HorizontalScrollView horizontalScrollView = this.s;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) horizontalScrollView.getLayoutParams();
        if (layoutParams.rightMargin != M3) {
            layoutParams.rightMargin = M3;
            horizontalScrollView.setLayoutParams(layoutParams);
        }
        if (size2 > 0) {
            int max = Math.max(0, ((size - getPaddingLeft()) - getPaddingRight()) - M3);
            int size3 = arrayList.size();
            if (size3 != 0) {
                int i6 = size3 - 1;
                int max2 = Math.max(0, max - (bm.M(7.0f) * i6));
                int[] iArr = new int[size3];
                int i7 = 0;
                for (int i8 = 0; i8 < size3; i8++) {
                    vp9 vp9Var = (vp9) arrayList.get(i8);
                    vp9Var.getClass();
                    int max3 = Math.max(bm.M(34.0f), vp9Var.a.h());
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
                        vp9 vp9Var2 = (vp9) arrayList.get(i18);
                        vp9Var2.getClass();
                        i17 += i19 - Math.max(bm.M(34.0f), vp9Var2.a.e());
                    }
                    if (i17 <= 0) {
                        for (int i20 = 0; i20 < size3; i20++) {
                            vp9 vp9Var3 = (vp9) arrayList.get(i20);
                            vp9Var3.getClass();
                            iArr[i20] = Math.max(bm.M(34.0f), vp9Var3.a.e());
                        }
                    } else {
                        int min = Math.min(i7 - max2, i17);
                        int i21 = 0;
                        int i22 = 0;
                        while (i21 < size3) {
                            int i23 = iArr[i21];
                            vp9 vp9Var4 = (vp9) arrayList.get(i21);
                            vp9Var4.getClass();
                            int max4 = i23 - Math.max(bm.M(34.0f), vp9Var4.a.e());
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
                    vp9 vp9Var5 = (vp9) arrayList.get(i24);
                    int i25 = iArr[i24];
                    xu9 xu9Var = vp9Var5.a;
                    xu9Var.e = Math.max(bm.M(34.0f), i25);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) vp9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i26 = layoutParams2.width;
                        int i27 = xu9Var.e;
                        if (i26 != i27) {
                            layoutParams2.width = i27;
                            vp9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((vp9) arrayList.get(0)).a.c();
            M2 = bm.M(8.0f);
        } else {
            M = bm.M(hqa.T0 + 18);
            M2 = bm.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingBottom, TLObject.FLAG_30));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override // h0c
    public final void updateColors() {
        this.x.updateColors();
        int i = p0c.xi;
        k0c k0cVar = this.r;
        int u0 = p0c.u0(i, k0cVar);
        int i2 = p0c.X5;
        int u02 = p0c.u0(i2, k0cVar);
        if (u0 == this.G && u02 == this.H) {
            return;
        }
        this.G = u0;
        this.H = u02;
        TextView textView = this.y;
        Drawable background = textView.getBackground();
        p0c.F1(background, p0c.s(u02, p0c.p1(0.1f, u0)), false);
        p0c.F1(background, p0c.p1(0.16f, u0), true);
        textView.invalidate();
        ke7 ke7Var = this.I;
        removeCallbacks(ke7Var);
        postDelayed(ke7Var, 100L);
        try {
            if (getBackground() instanceof pr9) {
                ((pr9) getBackground()).a(p0c.u0(i2, k0cVar));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }
}
