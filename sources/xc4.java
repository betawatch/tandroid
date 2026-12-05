// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class xc4 extends ViewGroup implements nt7 {
    public static View P;
    public static final int Q = pl.M(20.0f);
    public int E;
    public int F;
    public float G;
    public int H;
    public float I;
    public ValueAnimator J;
    public ValueAnimator K;
    public vc4 L;
    public String M;
    public String N;
    public boolean O;
    public final hvb a;
    public final int b;
    public final TextView c;
    public final ArrayList d;
    public final ArrayList e;
    public TextView f;
    public View h;
    public ImageView n;
    public int r;
    public int s;
    public int w;
    public int x;
    public int y;

    public xc4(int i, hvb hvbVar, Context context) {
        super(context);
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.G = 1.0f;
        this.H = -1;
        this.I = 1.0f;
        this.a = hvbVar;
        this.b = i;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(13.0f);
        textView.setTypeface(pl.o());
        textView.setIncludeFontPadding(false);
        textView.setGravity(1);
        jwb.X(textView, lvb.G6, hvbVar);
        addView(textView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00df  */
    /* JADX WARN: Type inference failed for: r10v11, types: [cm] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v3, types: [cm] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, android.view.ViewGroup, java.lang.Object, xc4] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(vc4 vc4Var) {
        float f;
        String str;
        qx3 qx3Var;
        ?? r11;
        qx3 qx3Var2;
        boolean z = vc4Var.d;
        ArrayList arrayList = vc4Var.l;
        this.O = z;
        int i = z ? 8 : 0;
        TextView textView = this.c;
        textView.setVisibility(i);
        textView.setText(vc4Var.c);
        setSubtitle(null);
        if (!TextUtils.equals(this.N, vc4Var.g)) {
            this.N = vc4Var.g;
            wq7 wq7Var = vc4Var.e;
            setArt(wq7Var != null ? (View) wq7Var.a(getContext()) : null);
        }
        setClose(vc4Var.h);
        b();
        ArrayList arrayList2 = vc4Var.i;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            tc4 tc4Var = (tc4) obj;
            long j = tc4Var.d;
            String str2 = tc4Var.a;
            CharSequence charSequence = tc4Var.b;
            String str3 = tc4Var.c;
            if (j != 0) {
                ?? cmVar = new cm(pl.M(19.0f), null);
                cmVar.y = Integer.valueOf(this.b);
                f = 19.0f;
                str = str2;
                cmVar.j(tc4Var.d, false);
                qx3Var = cmVar;
            } else {
                f = 19.0f;
                str = str2;
                if (str3 != null) {
                    qx3 g = ux3.g(str3);
                    qx3 qx3Var3 = g;
                    if (g == null) {
                        qx3Var3 = ux3.g(str3.replace("️", ""));
                    }
                    r11 = 0;
                    qx3Var2 = qx3Var3;
                    if (qx3Var2 == null && str3 != null) {
                        charSequence = str3 + " " + ((Object) charSequence);
                    }
                    CharSequence m = ux3.m(charSequence, null, false, null, 0);
                    sc4 sc4Var = new sc4(this, getContext());
                    sc4Var.setTextSize(13.0f);
                    sc4Var.setTypeface(pl.o());
                    sc4Var.setIncludeFontPadding(false);
                    sc4Var.setGravity(17);
                    sc4Var.setText(m);
                    sc4Var.setPadding(pl.M(qx3Var2 == null ? 8.0f : 11.0f), 0, pl.M(11.0f), 0);
                    if (qx3Var2 != null) {
                        qx3Var2.setBounds(0, 0, pl.M(f), pl.M(f));
                        sc4Var.setCompoundDrawablesRelative(qx3Var2, null, null, null);
                        sc4Var.setCompoundDrawablePadding(pl.M(5.0f));
                    }
                    x6f.a(sc4Var);
                    sc4Var.setContentDescription(m);
                    this.d.add(sc4Var);
                    addView(sc4Var);
                    sc4Var.setTag(str);
                    if (r11 == 0) {
                        sc4Var.a = r11;
                        r11.l(sc4Var);
                        if (sc4Var.isAttachedToWindow()) {
                            r11.a();
                        }
                    }
                    sc4Var.a(vc4Var.j.contains(str), false);
                    sc4Var.setOnClickListener(new ig3(this, tc4Var, (byte) 12));
                } else {
                    qx3Var = null;
                }
            }
            r11 = qx3Var;
            qx3Var2 = qx3Var;
            if (qx3Var2 == null) {
                charSequence = str3 + " " + ((Object) charSequence);
            }
            CharSequence m2 = ux3.m(charSequence, null, false, null, 0);
            sc4 sc4Var2 = new sc4(this, getContext());
            sc4Var2.setTextSize(13.0f);
            sc4Var2.setTypeface(pl.o());
            sc4Var2.setIncludeFontPadding(false);
            sc4Var2.setGravity(17);
            sc4Var2.setText(m2);
            sc4Var2.setPadding(pl.M(qx3Var2 == null ? 8.0f : 11.0f), 0, pl.M(11.0f), 0);
            if (qx3Var2 != null) {
            }
            x6f.a(sc4Var2);
            sc4Var2.setContentDescription(m2);
            this.d.add(sc4Var2);
            addView(sc4Var2);
            sc4Var2.setTag(str);
            if (r11 == 0) {
            }
            sc4Var2.a(vc4Var.j.contains(str), false);
            sc4Var2.setOnClickListener(new ig3(this, tc4Var, (byte) 12));
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            rc4 rc4Var = (rc4) arrayList.get(i3);
            String str4 = rc4Var.a;
            wc4 wc4Var = new wc4(this, getContext(), rc4Var.b);
            wc4Var.setText(str4);
            wc4Var.setContentDescription(str4);
            this.e.add(wc4Var);
            addView(wc4Var);
            wc4Var.setEnabled(true);
            wc4Var.setOnClickListener(new w0(this, i3, (byte) 8));
        }
        requestLayout();
    }

    public final void b() {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            removeView((sc4) obj);
        }
        ArrayList arrayList2 = this.e;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            removeView((wc4) obj2);
        }
        arrayList.clear();
        arrayList2.clear();
    }

    @Override // nt7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((sc4) obj).invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = this.G < 1.0f || this.H >= 0;
        if (z) {
            canvas.save();
            canvas.clipRect(0, 0, getWidth(), getHeight() - 1);
        }
        super.dispatchDraw(canvas);
        if (z) {
            canvas.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rt7.e().b(this, rt7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        rt7.e().n(this, rt7.n4);
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.end();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.O) {
            return;
        }
        canvas.drawLine(pl.M(14.0f), getHeight() - 1, getWidth() - pl.M(14.0f), getHeight() - 1, lvb.j0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int width = getWidth();
        View view = this.h;
        if (view != null) {
            int measuredWidth = (width - view.getMeasuredWidth()) / 2;
            View view2 = this.h;
            view2.layout(measuredWidth, this.r, view2.getMeasuredWidth() + measuredWidth, this.h.getMeasuredHeight() + this.r);
        }
        ImageView imageView = this.n;
        if (imageView != null && imageView.getVisibility() == 0) {
            this.n.layout((width - pl.M(8.0f)) - pl.M(36.0f), pl.M(4.0f), width - pl.M(8.0f), pl.M(40.0f));
        }
        ImageView imageView2 = this.n;
        int M = pl.M((imageView2 == null || imageView2.getVisibility() != 0) ? 14.0f : 40.0f);
        int i6 = this.s;
        int i7 = width - M;
        this.c.layout(M, i6, i7, this.w + i6);
        TextView textView = this.f;
        if (textView != null && textView.getVisibility() == 0) {
            TextView textView2 = this.f;
            int i8 = this.x;
            textView2.layout(M, i8, i7, textView2.getMeasuredHeight() + i8);
        }
        boolean z2 = this.O;
        float f = 28.0f;
        int i9 = Q;
        int M2 = width - (z2 ? pl.M(14.0f) + i9 : pl.M(28.0f));
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i10 = this.y;
        for (int i11 = 0; i11 < size; i11 = i5) {
            i5 = i11;
            int i12 = 0;
            while (i5 < size) {
                int measuredWidth2 = ((sc4) arrayList.get(i5)).getMeasuredWidth();
                if (i12 != 0) {
                    measuredWidth2 = io9.v(5.0f, i12, measuredWidth2);
                }
                if (i12 > 0 && measuredWidth2 > M2) {
                    break;
                }
                i5++;
                i12 = measuredWidth2;
            }
            int i13 = this.O ? ag6.a0 ? (width - i9) - i12 : i9 : (width - i12) / 2;
            int i14 = i11;
            while (i14 < i5) {
                View view3 = (View) arrayList.get(ag6.a0 ? ((i11 + i5) - 1) - i14 : i14);
                float f2 = f;
                view3.layout(i13, i10, view3.getMeasuredWidth() + i13, pl.M(f2) + i10);
                i13 = io9.v(5.0f, view3.getMeasuredWidth(), i13);
                i14++;
                f = f2;
            }
            i10 += pl.M(34.0f);
            f = f;
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2.isEmpty()) {
            return;
        }
        int size2 = arrayList2.size();
        int i15 = 0;
        int i16 = 0;
        while (i16 < size2) {
            Object obj = arrayList2.get(i16);
            i16++;
            i15 += ((wc4) obj).getMeasuredWidth() + (i15 > 0 ? pl.M(8.0f) : 0);
        }
        int i17 = (width - i15) / 2;
        for (int i18 = 0; i18 < arrayList2.size(); i18++) {
            View view4 = (View) arrayList2.get(ag6.a0 ? (arrayList2.size() - 1) - i18 : i18);
            view4.layout(i17, this.E, view4.getMeasuredWidth() + i17, view4.getMeasuredHeight() + this.E);
            i17 = io9.v(8.0f, view4.getMeasuredWidth(), i17);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        float f;
        TextView textView;
        int i3;
        int M;
        int size = View.MeasureSpec.getSize(i);
        float f2 = 28.0f;
        int M2 = size - (this.O ? pl.M(14.0f) + Q : pl.M(28.0f));
        ImageView imageView = this.n;
        boolean z = true;
        boolean z2 = imageView != null && imageView.getVisibility() == 0;
        int M3 = size - (pl.M(z2 ? 40.0f : 14.0f) << 1);
        int M4 = pl.M(11.0f);
        View view = this.h;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            View view2 = this.h;
            if (layoutParams == null || (i3 = layoutParams.width) <= 0) {
                i3 = M2;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30);
            if (layoutParams == null || (M = layoutParams.height) <= 0) {
                M = pl.M(64.0f);
            }
            view2.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
            int M5 = pl.M(15.0f);
            this.r = M5;
            M4 = pl.M(13.0f) + this.h.getMeasuredHeight() + M5;
        }
        if (z2) {
            this.n.measure(View.MeasureSpec.makeMeasureSpec(pl.M(36.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(36.0f), TLObject.FLAG_30));
        }
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_30);
        TextView textView2 = this.c;
        textView2.measure(makeMeasureSpec2, 0);
        if (textView2.getLineCount() <= 1) {
            textView2.measure(View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(20.0f), TLObject.FLAG_30));
        }
        this.s = M4;
        int measuredHeight = textView2.getMeasuredHeight();
        this.w = measuredHeight;
        int v = io9.v(5.0f, measuredHeight, M4);
        if (this.O) {
            this.w = 0;
            v = pl.M(10.0f);
        }
        TextView textView3 = this.f;
        if (textView3 != null && textView3.getVisibility() == 0) {
            this.f.measure(View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_30), 0);
            int M6 = v - pl.M(1.0f);
            this.x = M6;
            v = pl.M(9.0f) + this.f.getMeasuredHeight() + M6;
        }
        this.y = v;
        ArrayList arrayList = this.d;
        int size2 = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (i5 < size2) {
            Object obj = arrayList.get(i5);
            i5++;
            float f3 = f2;
            sc4 sc4Var = (sc4) obj;
            sc4Var.measure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(f3), TLObject.FLAG_30));
            if (i4 > 0 && sc4Var.getMeasuredWidth() + i4 > M2) {
                v = pl.M(34.0f) + v;
                i4 = 0;
            }
            i4 = io9.v(5.0f, sc4Var.getMeasuredWidth(), i4);
            f2 = f3;
        }
        float f4 = f2;
        if (!arrayList.isEmpty()) {
            v += pl.M(f4);
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2.isEmpty()) {
            f = 8.0f;
        } else {
            int M7 = (!arrayList.isEmpty() ? pl.M(12.0f) : pl.M(2.0f)) + v;
            this.E = M7;
            int size3 = arrayList2.size();
            int i6 = 0;
            int i7 = 0;
            while (i7 < size3) {
                Object obj2 = arrayList2.get(i7);
                i7++;
                boolean z3 = z;
                wc4 wc4Var = (wc4) obj2;
                wc4Var.measure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(pl.M(30.0f), TLObject.FLAG_30));
                i6 += wc4Var.getMeasuredWidth() + (i6 > 0 ? pl.M(8.0f) : 0);
                z = z3;
            }
            f = 8.0f;
            int size4 = arrayList2.size();
            int i8 = 0;
            int i9 = 0;
            while (i9 < size4) {
                Object obj3 = arrayList2.get(i9);
                i9++;
                i8 = Math.max(i8, ((wc4) obj3).getMeasuredWidth());
            }
            int min = Math.min(i8, (M2 - ((arrayList2.size() - 1) * pl.M(8.0f))) / arrayList2.size());
            int size5 = arrayList2.size();
            int i10 = 0;
            while (i10 < size5) {
                Object obj4 = arrayList2.get(i10);
                i10++;
                ((wc4) obj4).measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(30.0f), TLObject.FLAG_30));
            }
            v = pl.M(30.0f) + M7;
        }
        if (arrayList.isEmpty() && arrayList2.isEmpty() && (((textView = this.f) == null || textView.getVisibility() != 0) && !this.O)) {
            v -= pl.M(this.h != null ? f : 5.0f);
        }
        int M8 = pl.M(this.O ? 14.0f : 13.0f) + v;
        this.F = M8;
        if (this.H >= 0) {
            M8 = Math.round(pl.W1(this.I, r3, M8));
        }
        setMeasuredDimension(size, Math.round(M8 * this.G));
    }

    public void setArt(View view) {
        View view2 = this.h;
        if (view2 != view) {
            if (view2 != null) {
                removeView(view2);
            }
            this.h = view;
            if (view != null) {
                addView(view);
            }
        }
    }

    public void setClose(Runnable runnable) {
        ImageView imageView = this.n;
        if (runnable == null) {
            if (imageView != null) {
                imageView.setVisibility(8);
                return;
            }
            return;
        }
        if (imageView == null) {
            ImageView imageView2 = new ImageView(getContext());
            this.n = imageView2;
            imageView2.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.n.setImageResource(R.drawable.msg_close);
            this.n.setPadding(pl.M(6.0f), pl.M(6.0f), pl.M(6.0f), pl.M(6.0f));
            jwb.s(this.n, lvb.y6, this.a, PorterDuff.Mode.SRC_IN);
            this.n.setBackground(dvb.c(null, dvb.b(lvb.w0(null, dvb.a, false))));
            this.n.setContentDescription(ag6.M0(2131751998, null));
            addView(this.n);
        }
        this.n.setVisibility(0);
        this.n.setOnClickListener(new bn3(runnable, (byte) 2));
    }

    public void setSubtitle(CharSequence charSequence) {
        boolean isEmpty = TextUtils.isEmpty(charSequence);
        TextView textView = this.f;
        if (isEmpty) {
            if (textView != null) {
                textView.setVisibility(8);
                return;
            }
            return;
        }
        if (textView == null) {
            TextView textView2 = new TextView(getContext());
            this.f = textView2;
            textView2.setTextSize(13.0f);
            this.f.setGravity(1);
            this.f.setLineSpacing(pl.M(1.5f), 1.0f);
            this.f.setIncludeFontPadding(false);
            jwb.X(this.f, lvb.y6, this.a);
            addView(this.f);
        }
        this.f.setVisibility(0);
        this.f.setText(charSequence);
    }
}
