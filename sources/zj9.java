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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class zj9 extends tj9 implements vsb {
    public final ArrayList E;
    public xj9 F;
    public int G;
    public int H;
    public final g87 I;
    public final int n;
    public final ysb r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final ml9 x;
    public final TextView y;

    public zj9(int i, ysb ysbVar, Context context) {
        super(context);
        this.E = new ArrayList();
        this.I = new g87(this, (byte) 19);
        this.n = i;
        this.r = ysbVar;
        f(gl.M(16.0f), gl.M(4.0f), gl.M(16.0f), gl.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        final byte b = 0;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, uxe.e(-1, -1, 23));
        ml9 ml9Var = new ml9(R.drawable.msg_add, ysbVar, context);
        ml9Var.e = (byte) 19;
        ml9Var.updateColors();
        this.x = ml9Var;
        final byte b2 = 1;
        ml9Var.setSelected(true);
        ml9Var.setContentDescription(ve6.M0(2131754479, null));
        ml9Var.setOnClickListener(new View.OnClickListener(this) { // from class: vj9
            public final /* synthetic */ zj9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                xk0 xk0Var;
                xk0 xk0Var2;
                byte b3 = b;
                zj9 zj9Var = this.b;
                switch (b3) {
                    case 0:
                        xj9 xj9Var = zj9Var.F;
                        if (xj9Var != null && (xk0Var = zj9Var.a) != null) {
                            hn9 hn9Var = ((zm9) xj9Var).a;
                            hn9Var.q3(false);
                            hn9Var.p3.F(new en9(hn9Var, xk0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        xj9 xj9Var2 = zj9Var.F;
                        if (xj9Var2 != null && (xk0Var2 = zj9Var.a) != null) {
                            hn9 hn9Var2 = ((zm9) xj9Var2).a;
                            hn9Var2.q3(false);
                            hn9Var2.p3.F(new en9(hn9Var2, xk0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(ml9Var, uxe.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(ve6.M0(2131745731, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(gl.M(7.0f));
        textView.setPadding(gl.M(15.0f), 0, gl.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: vj9
            public final /* synthetic */ zj9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                xk0 xk0Var;
                xk0 xk0Var2;
                byte b3 = b2;
                zj9 zj9Var = this.b;
                switch (b3) {
                    case 0:
                        xj9 xj9Var = zj9Var.F;
                        if (xj9Var != null && (xk0Var = zj9Var.a) != null) {
                            hn9 hn9Var = ((zm9) xj9Var).a;
                            hn9Var.q3(false);
                            hn9Var.p3.F(new en9(hn9Var, xk0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        xj9 xj9Var2 = zj9Var.F;
                        if (xj9Var2 != null && (xk0Var2 = zj9Var.a) != null) {
                            hn9 hn9Var2 = ((zm9) xj9Var2).a;
                            hn9Var2.q3(false);
                            hn9Var2.p3.F(new en9(hn9Var2, xk0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(textView, uxe.e(-2, 38, 17));
        int i2 = ctb.Fi;
        int v0 = ctb.v0(i2, ysbVar);
        int v = ctb.v(ctb.v0(ctb.d6, ysbVar), ctb.p1(0.1f, v0));
        aub.X(textView, i2, ysbVar);
        textView.setBackground(ctb.Z(v, ctb.p1(0.16f, v0), gl.M(19.0f), gl.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_add).mutate();
        aub.x(this, mutate, i2, ysbVar, PorterDuff.Mode.SRC_IN);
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

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.d6));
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
        xk0 xk0Var = this.a;
        if (xk0Var != null) {
            TL_iv.PageBlock pageBlock = xk0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                size = (pageblockbuttonrow != null || (arrayList = pageblockbuttonrow.buttons) == null) ? 0 : arrayList.size();
                i = 0;
                while (i < size) {
                    wj9 wj9Var = new wj9(this, getContext(), pageblockbuttonrow.buttons.get(i), i);
                    arrayList2.add(wj9Var);
                    linearLayout.addView(wj9Var, uxe.t(-2, -1, 16, i == 0 ? 0 : 7, 0, 0, 0));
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
        int M3 = (size2 <= 0 || size2 >= 8) ? 0 : gl.M(45.0f);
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
                int max2 = Math.max(0, max - (gl.M(7.0f) * i6));
                int[] iArr = new int[size3];
                int i7 = 0;
                for (int i8 = 0; i8 < size3; i8++) {
                    wj9 wj9Var = (wj9) arrayList.get(i8);
                    wj9Var.getClass();
                    int max3 = Math.max(gl.M(34.0f), wj9Var.a.i());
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
                        wj9 wj9Var2 = (wj9) arrayList.get(i18);
                        wj9Var2.getClass();
                        i17 += i19 - Math.max(gl.M(34.0f), wj9Var2.a.f());
                    }
                    if (i17 <= 0) {
                        for (int i20 = 0; i20 < size3; i20++) {
                            wj9 wj9Var3 = (wj9) arrayList.get(i20);
                            wj9Var3.getClass();
                            iArr[i20] = Math.max(gl.M(34.0f), wj9Var3.a.f());
                        }
                    } else {
                        int min = Math.min(i7 - max2, i17);
                        int i21 = 0;
                        int i22 = 0;
                        while (i21 < size3) {
                            int i23 = iArr[i21];
                            wj9 wj9Var4 = (wj9) arrayList.get(i21);
                            wj9Var4.getClass();
                            int max4 = i23 - Math.max(gl.M(34.0f), wj9Var4.a.f());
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
                    wj9 wj9Var5 = (wj9) arrayList.get(i24);
                    int i25 = iArr[i24];
                    wo9 wo9Var = wj9Var5.a;
                    wo9Var.e = Math.max(gl.M(34.0f), i25);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) wj9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i26 = layoutParams2.width;
                        int i27 = wo9Var.e;
                        if (i26 != i27) {
                            layoutParams2.width = i27;
                            wj9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((wj9) arrayList.get(0)).a.d();
            M2 = gl.M(8.0f);
        } else {
            M = gl.M(vja.S0 + 18);
            M2 = gl.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingBottom, TLObject.FLAG_30));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override // vsb
    public final void updateColors() {
        this.x.updateColors();
        int i = ctb.Fi;
        ysb ysbVar = this.r;
        int v0 = ctb.v0(i, ysbVar);
        int i2 = ctb.d6;
        int v02 = ctb.v0(i2, ysbVar);
        if (v0 == this.G && v02 == this.H) {
            return;
        }
        this.G = v0;
        this.H = v02;
        TextView textView = this.y;
        Drawable background = textView.getBackground();
        ctb.F1(background, ctb.v(v02, ctb.p1(0.1f, v0)), false);
        ctb.F1(background, ctb.p1(0.16f, v0), true);
        textView.invalidate();
        g87 g87Var = this.I;
        removeCallbacks(g87Var);
        postDelayed(g87Var, 100L);
        try {
            if (getBackground() instanceof nl9) {
                ((nl9) getBackground()).a(ctb.v0(i2, ysbVar));
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
