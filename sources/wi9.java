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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class wi9 extends qi9 implements qrb {
    public final ArrayList E;
    public ui9 F;
    public int G;
    public int H;
    public final wk7 I;
    public final int n;
    public final trb r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final jk9 x;
    public final TextView y;

    public wi9(int i, trb trbVar, Context context) {
        super(context);
        this.E = new ArrayList();
        this.I = new wk7(this, (byte) 17);
        this.n = i;
        this.r = trbVar;
        f(hl.M(16.0f), hl.M(4.0f), hl.M(16.0f), hl.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        final byte b = 0;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, rwe.e(-1, -1, 23));
        jk9 jk9Var = new jk9(R.drawable.msg_add, trbVar, context);
        jk9Var.e = (byte) 19;
        jk9Var.updateColors();
        this.x = jk9Var;
        final byte b2 = 1;
        jk9Var.setSelected(true);
        jk9Var.setContentDescription(xd6.M0(2131754479, null));
        jk9Var.setOnClickListener(new View.OnClickListener(this) { // from class: si9
            public final /* synthetic */ wi9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                mk0 mk0Var;
                mk0 mk0Var2;
                byte b3 = b;
                wi9 wi9Var = this.b;
                switch (b3) {
                    case 0:
                        ui9 ui9Var = wi9Var.F;
                        if (ui9Var != null && (mk0Var = wi9Var.a) != null) {
                            em9 em9Var = ((wl9) ui9Var).a;
                            em9Var.n3(false);
                            em9Var.p3.P(new bm9(em9Var, mk0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        ui9 ui9Var2 = wi9Var.F;
                        if (ui9Var2 != null && (mk0Var2 = wi9Var.a) != null) {
                            em9 em9Var2 = ((wl9) ui9Var2).a;
                            em9Var2.n3(false);
                            em9Var2.p3.P(new bm9(em9Var2, mk0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(jk9Var, rwe.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(xd6.M0(2131745731, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hl.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(hl.M(7.0f));
        textView.setPadding(hl.M(15.0f), 0, hl.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: si9
            public final /* synthetic */ wi9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                mk0 mk0Var;
                mk0 mk0Var2;
                byte b3 = b2;
                wi9 wi9Var = this.b;
                switch (b3) {
                    case 0:
                        ui9 ui9Var = wi9Var.F;
                        if (ui9Var != null && (mk0Var = wi9Var.a) != null) {
                            em9 em9Var = ((wl9) ui9Var).a;
                            em9Var.n3(false);
                            em9Var.p3.P(new bm9(em9Var, mk0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        ui9 ui9Var2 = wi9Var.F;
                        if (ui9Var2 != null && (mk0Var2 = wi9Var.a) != null) {
                            em9 em9Var2 = ((wl9) ui9Var2).a;
                            em9Var2.n3(false);
                            em9Var2.p3.P(new bm9(em9Var2, mk0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(textView, rwe.e(-2, 38, 17));
        int i2 = xrb.Fi;
        int v0 = xrb.v0(i2, trbVar);
        int v = xrb.v(xrb.v0(xrb.d6, trbVar), xrb.p1(0.1f, v0));
        vsb.X(textView, i2, trbVar);
        textView.setBackground(xrb.Z(v, xrb.p1(0.16f, v0), hl.M(19.0f), hl.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_add).mutate();
        vsb.x(this, mutate, i2, trbVar, PorterDuff.Mode.SRC_IN);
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

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.d6));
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
        mk0 mk0Var = this.a;
        if (mk0Var != null) {
            TL_iv.PageBlock pageBlock = mk0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                size = (pageblockbuttonrow != null || (arrayList = pageblockbuttonrow.buttons) == null) ? 0 : arrayList.size();
                i = 0;
                while (i < size) {
                    ti9 ti9Var = new ti9(this, getContext(), pageblockbuttonrow.buttons.get(i), i);
                    arrayList2.add(ti9Var);
                    linearLayout.addView(ti9Var, rwe.t(-2, -1, 16, i == 0 ? 0 : 7, 0, 0, 0));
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
        int M3 = (size2 <= 0 || size2 >= 8) ? 0 : hl.M(45.0f);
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
                int max2 = Math.max(0, max - (hl.M(7.0f) * i6));
                int[] iArr = new int[size3];
                int i7 = 0;
                for (int i8 = 0; i8 < size3; i8++) {
                    ti9 ti9Var = (ti9) arrayList.get(i8);
                    ti9Var.getClass();
                    int max3 = Math.max(hl.M(34.0f), ti9Var.a.h());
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
                        ti9 ti9Var2 = (ti9) arrayList.get(i18);
                        ti9Var2.getClass();
                        i17 += i19 - Math.max(hl.M(34.0f), ti9Var2.a.e());
                    }
                    if (i17 <= 0) {
                        for (int i20 = 0; i20 < size3; i20++) {
                            ti9 ti9Var3 = (ti9) arrayList.get(i20);
                            ti9Var3.getClass();
                            iArr[i20] = Math.max(hl.M(34.0f), ti9Var3.a.e());
                        }
                    } else {
                        int min = Math.min(i7 - max2, i17);
                        int i21 = 0;
                        int i22 = 0;
                        while (i21 < size3) {
                            int i23 = iArr[i21];
                            ti9 ti9Var4 = (ti9) arrayList.get(i21);
                            ti9Var4.getClass();
                            int max4 = i23 - Math.max(hl.M(34.0f), ti9Var4.a.e());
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
                    ti9 ti9Var5 = (ti9) arrayList.get(i24);
                    int i25 = iArr[i24];
                    tn9 tn9Var = ti9Var5.a;
                    tn9Var.e = Math.max(hl.M(34.0f), i25);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) ti9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i26 = layoutParams2.width;
                        int i27 = tn9Var.e;
                        if (i26 != i27) {
                            layoutParams2.width = i27;
                            ti9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((ti9) arrayList.get(0)).a.c();
            M2 = hl.M(8.0f);
        } else {
            M = hl.M(qia.S0 + 18);
            M2 = hl.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingBottom, TLObject.FLAG_30));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override // qrb
    public final void updateColors() {
        this.x.updateColors();
        int i = xrb.Fi;
        trb trbVar = this.r;
        int v0 = xrb.v0(i, trbVar);
        int i2 = xrb.d6;
        int v02 = xrb.v0(i2, trbVar);
        if (v0 == this.G && v02 == this.H) {
            return;
        }
        this.G = v0;
        this.H = v02;
        TextView textView = this.y;
        Drawable background = textView.getBackground();
        xrb.F1(background, xrb.v(v02, xrb.p1(0.1f, v0)), false);
        xrb.F1(background, xrb.p1(0.16f, v0), true);
        textView.invalidate();
        wk7 wk7Var = this.I;
        removeCallbacks(wk7Var);
        postDelayed(wk7Var, 100L);
        try {
            if (getBackground() instanceof kk9) {
                ((kk9) getBackground()).a(xrb.v0(i2, trbVar));
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }
}
