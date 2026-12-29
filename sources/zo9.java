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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class zo9 extends to9 implements rle {
    public final ArrayList H;
    public xo9 I;
    public int J;
    public int K;
    public final hw6 L;
    public final int n;
    public final ule r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final mq9 x;
    public final TextView y;

    public zo9(int i, ule uleVar, Context context) {
        super(context);
        this.H = new ArrayList();
        this.L = new hw6(this, (byte) 22);
        this.n = i;
        this.r = uleVar;
        f(nm.M(16.0f), nm.M(4.0f), nm.M(16.0f), nm.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        final byte b = 0;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, euh.e(-1, -1, 23));
        mq9 mq9Var = new mq9(R.drawable.msg_add, uleVar, context);
        mq9Var.e = (byte) 19;
        mq9Var.updateColors();
        this.x = mq9Var;
        final byte b2 = 1;
        mq9Var.setSelected(true);
        mq9Var.setContentDescription(fj6.M0(2131754479, null));
        mq9Var.setOnClickListener(new View.OnClickListener(this) { // from class: vo9
            public final /* synthetic */ zo9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                nm0 nm0Var;
                nm0 nm0Var2;
                byte b3 = b;
                zo9 zo9Var = this.b;
                switch (b3) {
                    case 0:
                        xo9 xo9Var = zo9Var.I;
                        if (xo9Var != null && (nm0Var = zo9Var.a) != null) {
                            fs9 fs9Var = ((xr9) xo9Var).a;
                            fs9Var.t3(false);
                            fs9Var.s3.h0(new cs9(fs9Var, nm0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        xo9 xo9Var2 = zo9Var.I;
                        if (xo9Var2 != null && (nm0Var2 = zo9Var.a) != null) {
                            fs9 fs9Var2 = ((xr9) xo9Var2).a;
                            fs9Var2.t3(false);
                            fs9Var2.s3.h0(new cs9(fs9Var2, nm0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(mq9Var, euh.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(fj6.M0(2131745540, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(nm.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(nm.M(7.0f));
        textView.setPadding(nm.M(15.0f), 0, nm.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: vo9
            public final /* synthetic */ zo9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                nm0 nm0Var;
                nm0 nm0Var2;
                byte b3 = b2;
                zo9 zo9Var = this.b;
                switch (b3) {
                    case 0:
                        xo9 xo9Var = zo9Var.I;
                        if (xo9Var != null && (nm0Var = zo9Var.a) != null) {
                            fs9 fs9Var = ((xr9) xo9Var).a;
                            fs9Var.t3(false);
                            fs9Var.s3.h0(new cs9(fs9Var, nm0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        xo9 xo9Var2 = zo9Var.I;
                        if (xo9Var2 != null && (nm0Var2 = zo9Var.a) != null) {
                            fs9 fs9Var2 = ((xr9) xo9Var2).a;
                            fs9Var2.t3(false);
                            fs9Var2.s3.h0(new cs9(fs9Var2, nm0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(textView, euh.e(-2, 38, 17));
        int i2 = yle.xi;
        int u0 = yle.u0(i2, uleVar);
        int s = yle.s(yle.u0(yle.X5, uleVar), yle.q1(0.1f, u0));
        ane.X(textView, i2, uleVar);
        textView.setBackground(yle.X(s, yle.q1(0.16f, u0), nm.M(19.0f), nm.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_add).mutate();
        ane.x(this, mutate, i2, uleVar, PorterDuff.Mode.SRC_IN);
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

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.X5));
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
        ArrayList arrayList2 = this.H;
        arrayList2.clear();
        nm0 nm0Var = this.a;
        if (nm0Var != null) {
            TL_iv.PageBlock pageBlock = nm0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                size = (pageblockbuttonrow != null || (arrayList = pageblockbuttonrow.buttons) == null) ? 0 : arrayList.size();
                i = 0;
                while (i < size) {
                    wo9 wo9Var = new wo9(this, getContext(), pageblockbuttonrow.buttons.get(i), i);
                    arrayList2.add(wo9Var);
                    linearLayout.addView(wo9Var, euh.t(-2, -1, 16, i == 0 ? 0 : 7, 0, 0, 0));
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
        ArrayList arrayList = this.H;
        int size2 = arrayList.size();
        int M3 = (size2 <= 0 || size2 >= 8) ? 0 : nm.M(45.0f);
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
                int max2 = Math.max(0, max - (nm.M(7.0f) * i6));
                int[] iArr = new int[size3];
                int i7 = 0;
                for (int i8 = 0; i8 < size3; i8++) {
                    wo9 wo9Var = (wo9) arrayList.get(i8);
                    wo9Var.getClass();
                    int max3 = Math.max(nm.M(34.0f), wo9Var.a.h());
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
                        wo9 wo9Var2 = (wo9) arrayList.get(i18);
                        wo9Var2.getClass();
                        i17 += i19 - Math.max(nm.M(34.0f), wo9Var2.a.e());
                    }
                    if (i17 <= 0) {
                        for (int i20 = 0; i20 < size3; i20++) {
                            wo9 wo9Var3 = (wo9) arrayList.get(i20);
                            wo9Var3.getClass();
                            iArr[i20] = Math.max(nm.M(34.0f), wo9Var3.a.e());
                        }
                    } else {
                        int min = Math.min(i7 - max2, i17);
                        int i21 = 0;
                        int i22 = 0;
                        while (i21 < size3) {
                            int i23 = iArr[i21];
                            wo9 wo9Var4 = (wo9) arrayList.get(i21);
                            wo9Var4.getClass();
                            int max4 = i23 - Math.max(nm.M(34.0f), wo9Var4.a.e());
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
                    wo9 wo9Var5 = (wo9) arrayList.get(i24);
                    int i25 = iArr[i24];
                    ut9 ut9Var = wo9Var5.a;
                    ut9Var.e = Math.max(nm.M(34.0f), i25);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) wo9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i26 = layoutParams2.width;
                        int i27 = ut9Var.e;
                        if (i26 != i27) {
                            layoutParams2.width = i27;
                            wo9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((wo9) arrayList.get(0)).a.c();
            M2 = nm.M(8.0f);
        } else {
            M = nm.M(apa.S0 + 18);
            M2 = nm.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingBottom, TLObject.FLAG_30));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override // rle
    public final void updateColors() {
        this.x.updateColors();
        int i = yle.xi;
        ule uleVar = this.r;
        int u0 = yle.u0(i, uleVar);
        int i2 = yle.X5;
        int u02 = yle.u0(i2, uleVar);
        if (u0 == this.J && u02 == this.K) {
            return;
        }
        this.J = u0;
        this.K = u02;
        TextView textView = this.y;
        Drawable background = textView.getBackground();
        yle.G1(background, yle.s(u02, yle.q1(0.1f, u0)), false);
        yle.G1(background, yle.q1(0.16f, u0), true);
        textView.invalidate();
        hw6 hw6Var = this.L;
        removeCallbacks(hw6Var);
        postDelayed(hw6Var, 100L);
        try {
            if (getBackground() instanceof nq9) {
                ((nq9) getBackground()).a(yle.u0(i2, uleVar));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
