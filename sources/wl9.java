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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class wl9 extends ql9 implements evb {
    public final ArrayList E;
    public ul9 F;
    public int G;
    public int H;
    public final k97 I;
    public final int n;
    public final hvb r;
    public final HorizontalScrollView s;
    public final LinearLayout w;
    public final jn9 x;
    public final TextView y;

    public wl9(int i, hvb hvbVar, Context context) {
        super(context);
        this.E = new ArrayList();
        this.I = new k97(this, (byte) 19);
        this.n = i;
        this.r = hvbVar;
        f(pl.M(16.0f), pl.M(4.0f), pl.M(16.0f), pl.M(4.0f));
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
        this.s = horizontalScrollView;
        final byte b = 0;
        horizontalScrollView.setHorizontalScrollBarEnabled(false);
        LinearLayout linearLayout = new LinearLayout(context);
        this.w = linearLayout;
        linearLayout.setOrientation(0);
        horizontalScrollView.addView(linearLayout, new FrameLayout.LayoutParams(-2, -1));
        addView(horizontalScrollView, j0f.e(-1, -1, 23));
        jn9 jn9Var = new jn9(R.drawable.msg_add, hvbVar, context);
        jn9Var.e = (byte) 19;
        jn9Var.updateColors();
        this.x = jn9Var;
        final byte b2 = 1;
        jn9Var.setSelected(true);
        jn9Var.setContentDescription(ag6.M0(2131754479, null));
        jn9Var.setOnClickListener(new View.OnClickListener(this) { // from class: sl9
            public final /* synthetic */ wl9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                kl0 kl0Var;
                kl0 kl0Var2;
                byte b3 = b;
                wl9 wl9Var = this.b;
                switch (b3) {
                    case 0:
                        ul9 ul9Var = wl9Var.F;
                        if (ul9Var != null && (kl0Var = wl9Var.a) != null) {
                            dp9 dp9Var = ((vo9) ul9Var).a;
                            dp9Var.q3(false);
                            dp9Var.p3.H(new ap9(dp9Var, kl0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        ul9 ul9Var2 = wl9Var.F;
                        if (ul9Var2 != null && (kl0Var2 = wl9Var.a) != null) {
                            dp9 dp9Var2 = ((vo9) ul9Var2).a;
                            dp9Var2.q3(false);
                            dp9Var2.p3.H(new ap9(dp9Var2, kl0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(jn9Var, j0f.e(38, 38, 21));
        TextView textView = new TextView(context);
        this.y = textView;
        textView.setText(ag6.M0(2131745683, null));
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(pl.o());
        textView.setGravity(17);
        textView.setCompoundDrawablePadding(pl.M(7.0f));
        textView.setPadding(pl.M(15.0f), 0, pl.M(15.0f), 0);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: sl9
            public final /* synthetic */ wl9 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                kl0 kl0Var;
                kl0 kl0Var2;
                byte b3 = b2;
                wl9 wl9Var = this.b;
                switch (b3) {
                    case 0:
                        ul9 ul9Var = wl9Var.F;
                        if (ul9Var != null && (kl0Var = wl9Var.a) != null) {
                            dp9 dp9Var = ((vo9) ul9Var).a;
                            dp9Var.q3(false);
                            dp9Var.p3.H(new ap9(dp9Var, kl0Var, -1), view);
                            break;
                        }
                        break;
                    default:
                        ul9 ul9Var2 = wl9Var.F;
                        if (ul9Var2 != null && (kl0Var2 = wl9Var.a) != null) {
                            dp9 dp9Var2 = ((vo9) ul9Var2).a;
                            dp9Var2.q3(false);
                            dp9Var2.p3.H(new ap9(dp9Var2, kl0Var2, -1), view);
                            break;
                        }
                        break;
                }
            }
        });
        addView(textView, j0f.e(-2, 38, 17));
        int i2 = lvb.Fi;
        int v0 = lvb.v0(i2, hvbVar);
        int v = lvb.v(lvb.v0(lvb.d6, hvbVar), lvb.p1(0.1f, v0));
        jwb.X(textView, i2, hvbVar);
        textView.setBackground(lvb.Z(v, lvb.p1(0.16f, v0), pl.M(19.0f), pl.M(19.0f)));
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_add).mutate();
        jwb.x(this, mutate, i2, hvbVar, PorterDuff.Mode.SRC_IN);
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

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.d6));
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
    public final void h() {
        TL_iv.pageBlockButtonRow pageblockbuttonrow;
        int size;
        int i;
        ArrayList<TL_keyboard.PageButton> arrayList;
        LinearLayout linearLayout = this.w;
        linearLayout.removeAllViews();
        ArrayList arrayList2 = this.E;
        arrayList2.clear();
        kl0 kl0Var = this.a;
        if (kl0Var != null) {
            TL_iv.PageBlock pageBlock = kl0Var.b;
            if (pageBlock instanceof TL_iv.pageBlockButtonRow) {
                pageblockbuttonrow = (TL_iv.pageBlockButtonRow) pageBlock;
                size = (pageblockbuttonrow != null || (arrayList = pageblockbuttonrow.buttons) == null) ? 0 : arrayList.size();
                i = 0;
                while (i < size) {
                    tl9 tl9Var = new tl9(this, getContext(), pageblockbuttonrow.buttons.get(i), i);
                    arrayList2.add(tl9Var);
                    linearLayout.addView(tl9Var, j0f.t(-2, -1, 16, i == 0 ? 0 : 7, 0, 0, 0));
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
        int M3 = (size2 <= 0 || size2 >= 8) ? 0 : pl.M(45.0f);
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
                int max2 = Math.max(0, max - (pl.M(7.0f) * i6));
                int[] iArr = new int[size3];
                int i7 = 0;
                for (int i8 = 0; i8 < size3; i8++) {
                    tl9 tl9Var = (tl9) arrayList.get(i8);
                    tl9Var.getClass();
                    int max3 = Math.max(pl.M(34.0f), tl9Var.a.h());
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
                        tl9 tl9Var2 = (tl9) arrayList.get(i18);
                        tl9Var2.getClass();
                        i17 += i19 - Math.max(pl.M(34.0f), tl9Var2.a.e());
                    }
                    if (i17 <= 0) {
                        for (int i20 = 0; i20 < size3; i20++) {
                            tl9 tl9Var3 = (tl9) arrayList.get(i20);
                            tl9Var3.getClass();
                            iArr[i20] = Math.max(pl.M(34.0f), tl9Var3.a.e());
                        }
                    } else {
                        int min = Math.min(i7 - max2, i17);
                        int i21 = 0;
                        int i22 = 0;
                        while (i21 < size3) {
                            int i23 = iArr[i21];
                            tl9 tl9Var4 = (tl9) arrayList.get(i21);
                            tl9Var4.getClass();
                            int max4 = i23 - Math.max(pl.M(34.0f), tl9Var4.a.e());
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
                    tl9 tl9Var5 = (tl9) arrayList.get(i24);
                    int i25 = iArr[i24];
                    sq9 sq9Var = tl9Var5.a;
                    sq9Var.e = Math.max(pl.M(34.0f), i25);
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) tl9Var5.getLayoutParams();
                    if (layoutParams2 != null) {
                        int i26 = layoutParams2.width;
                        int i27 = sq9Var.e;
                        if (i26 != i27) {
                            layoutParams2.width = i27;
                            tl9Var5.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
        if (size2 > 0) {
            M = ((tl9) arrayList.get(0)).a.c();
            M2 = pl.M(8.0f);
        } else {
            M = pl.M(tla.R0 + 18);
            M2 = pl.M(8.0f);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop() + M2 + M;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingBottom, TLObject.FLAG_30));
        setMeasuredDimension(size, paddingBottom);
    }

    @Override // evb
    public final void updateColors() {
        this.x.updateColors();
        int i = lvb.Fi;
        hvb hvbVar = this.r;
        int v0 = lvb.v0(i, hvbVar);
        int i2 = lvb.d6;
        int v02 = lvb.v0(i2, hvbVar);
        if (v0 == this.G && v02 == this.H) {
            return;
        }
        this.G = v0;
        this.H = v02;
        TextView textView = this.y;
        Drawable background = textView.getBackground();
        lvb.F1(background, lvb.v(v02, lvb.p1(0.1f, v0)), false);
        lvb.F1(background, lvb.p1(0.16f, v0), true);
        textView.invalidate();
        k97 k97Var = this.I;
        removeCallbacks(k97Var);
        postDelayed(k97Var, 100L);
        try {
            if (getBackground() instanceof kn9) {
                ((kn9) getBackground()).a(lvb.v0(i2, hvbVar));
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }
}
