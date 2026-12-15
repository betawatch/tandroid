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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class vd4 extends ViewGroup implements qv7 {
    public static View P;
    public static final int Q = bm.M(20.0f);
    public int E;
    public int F;
    public float G;
    public int H;
    public float I;
    public ValueAnimator J;
    public ValueAnimator K;
    public td4 L;
    public String M;
    public String N;
    public boolean O;
    public final cyb a;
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

    public vd4(int i, cyb cybVar, Context context) {
        super(context);
        this.d = new ArrayList();
        this.e = new ArrayList();
        this.G = 1.0f;
        this.H = -1;
        this.I = 1.0f;
        this.a = cybVar;
        this.b = i;
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(13.0f);
        textView.setTypeface(bm.o());
        textView.setIncludeFontPadding(false);
        textView.setGravity(1);
        izb.X(textView, gyb.A6, cybVar);
        addView(textView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00df  */
    /* JADX WARN: Type inference failed for: r10v11, types: [om] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v3, types: [om] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r19v0, types: [android.view.View, android.view.ViewGroup, java.lang.Object, vd4] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(td4 td4Var) {
        float f;
        String str;
        ny3 ny3Var;
        ?? r11;
        ny3 ny3Var2;
        boolean z = td4Var.d;
        ArrayList arrayList = td4Var.l;
        this.O = z;
        int i = z ? 8 : 0;
        TextView textView = this.c;
        textView.setVisibility(i);
        textView.setText(td4Var.c);
        setSubtitle(null);
        if (!TextUtils.equals(this.N, td4Var.g)) {
            this.N = td4Var.g;
            bt7 bt7Var = td4Var.e;
            setArt(bt7Var != null ? (View) bt7Var.a(getContext()) : null);
        }
        setClose(td4Var.h);
        b();
        ArrayList arrayList2 = td4Var.i;
        int size = arrayList2.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList2.get(i2);
            i2++;
            rd4 rd4Var = (rd4) obj;
            long j = rd4Var.d;
            String str2 = rd4Var.a;
            CharSequence charSequence = rd4Var.b;
            String str3 = rd4Var.c;
            if (j != 0) {
                ?? omVar = new om(bm.M(19.0f), null);
                omVar.y = Integer.valueOf(this.b);
                f = 19.0f;
                str = str2;
                omVar.j(rd4Var.d, false);
                ny3Var = omVar;
            } else {
                f = 19.0f;
                str = str2;
                if (str3 != null) {
                    ny3 g = ry3.g(str3);
                    ny3 ny3Var3 = g;
                    if (g == null) {
                        ny3Var3 = ry3.g(str3.replace("️", ""));
                    }
                    r11 = 0;
                    ny3Var2 = ny3Var3;
                    if (ny3Var2 == null && str3 != null) {
                        charSequence = str3 + " " + ((Object) charSequence);
                    }
                    CharSequence m = ry3.m(charSequence, null, false, null, 0);
                    qd4 qd4Var = new qd4(this, getContext());
                    qd4Var.setTextSize(13.0f);
                    qd4Var.setTypeface(bm.o());
                    qd4Var.setIncludeFontPadding(false);
                    qd4Var.setGravity(17);
                    qd4Var.setText(m);
                    qd4Var.setPadding(bm.M(ny3Var2 == null ? 8.0f : 11.0f), 0, bm.M(11.0f), 0);
                    if (ny3Var2 != null) {
                        ny3Var2.setBounds(0, 0, bm.M(f), bm.M(f));
                        qd4Var.setCompoundDrawablesRelative(ny3Var2, null, null, null);
                        qd4Var.setCompoundDrawablePadding(bm.M(5.0f));
                    }
                    v9f.a(qd4Var);
                    qd4Var.setContentDescription(m);
                    this.d.add(qd4Var);
                    addView(qd4Var);
                    qd4Var.setTag(str);
                    if (r11 == 0) {
                        qd4Var.a = r11;
                        r11.l(qd4Var);
                        if (qd4Var.isAttachedToWindow()) {
                            r11.a();
                        }
                    }
                    qd4Var.a(td4Var.j.contains(str), false);
                    qd4Var.setOnClickListener(new eh3(this, rd4Var, (byte) 12));
                } else {
                    ny3Var = null;
                }
            }
            r11 = ny3Var;
            ny3Var2 = ny3Var;
            if (ny3Var2 == null) {
                charSequence = str3 + " " + ((Object) charSequence);
            }
            CharSequence m2 = ry3.m(charSequence, null, false, null, 0);
            qd4 qd4Var2 = new qd4(this, getContext());
            qd4Var2.setTextSize(13.0f);
            qd4Var2.setTypeface(bm.o());
            qd4Var2.setIncludeFontPadding(false);
            qd4Var2.setGravity(17);
            qd4Var2.setText(m2);
            qd4Var2.setPadding(bm.M(ny3Var2 == null ? 8.0f : 11.0f), 0, bm.M(11.0f), 0);
            if (ny3Var2 != null) {
            }
            v9f.a(qd4Var2);
            qd4Var2.setContentDescription(m2);
            this.d.add(qd4Var2);
            addView(qd4Var2);
            qd4Var2.setTag(str);
            if (r11 == 0) {
            }
            qd4Var2.a(td4Var.j.contains(str), false);
            qd4Var2.setOnClickListener(new eh3(this, rd4Var, (byte) 12));
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            pd4 pd4Var = (pd4) arrayList.get(i3);
            String str4 = pd4Var.a;
            ud4 ud4Var = new ud4(this, getContext(), pd4Var.b);
            ud4Var.setText(str4);
            ud4Var.setContentDescription(str4);
            this.e.add(ud4Var);
            addView(ud4Var);
            ud4Var.setEnabled(true);
            ud4Var.setOnClickListener(new w0(this, i3, (byte) 8));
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
            removeView((qd4) obj);
        }
        ArrayList arrayList2 = this.e;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            removeView((ud4) obj2);
        }
        arrayList.clear();
        arrayList2.clear();
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((qd4) obj).invalidate();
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
        uv7.e().b(this, uv7.n4);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        uv7.e().n(this, uv7.n4);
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
        canvas.drawLine(bm.M(14.0f), getHeight() - 1, getWidth() - bm.M(14.0f), getHeight() - 1, gyb.h0);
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
            this.n.layout((width - bm.M(8.0f)) - bm.M(36.0f), bm.M(4.0f), width - bm.M(8.0f), bm.M(40.0f));
        }
        ImageView imageView2 = this.n;
        int M = bm.M((imageView2 == null || imageView2.getVisibility() != 0) ? 14.0f : 40.0f);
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
        int M2 = width - (z2 ? bm.M(14.0f) + i9 : bm.M(28.0f));
        ArrayList arrayList = this.d;
        int size = arrayList.size();
        int i10 = this.y;
        for (int i11 = 0; i11 < size; i11 = i5) {
            i5 = i11;
            int i12 = 0;
            while (i5 < size) {
                int measuredWidth2 = ((qd4) arrayList.get(i5)).getMeasuredWidth();
                if (i12 != 0) {
                    measuredWidth2 = ss9.v(5.0f, i12, measuredWidth2);
                }
                if (i12 > 0 && measuredWidth2 > M2) {
                    break;
                }
                i5++;
                i12 = measuredWidth2;
            }
            int i13 = this.O ? ki6.a0 ? (width - i9) - i12 : i9 : (width - i12) / 2;
            int i14 = i11;
            while (i14 < i5) {
                View view3 = (View) arrayList.get(ki6.a0 ? ((i11 + i5) - 1) - i14 : i14);
                float f2 = f;
                view3.layout(i13, i10, view3.getMeasuredWidth() + i13, bm.M(f2) + i10);
                i13 = ss9.v(5.0f, view3.getMeasuredWidth(), i13);
                i14++;
                f = f2;
            }
            i10 += bm.M(34.0f);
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
            i15 += ((ud4) obj).getMeasuredWidth() + (i15 > 0 ? bm.M(8.0f) : 0);
        }
        int i17 = (width - i15) / 2;
        for (int i18 = 0; i18 < arrayList2.size(); i18++) {
            View view4 = (View) arrayList2.get(ki6.a0 ? (arrayList2.size() - 1) - i18 : i18);
            view4.layout(i17, this.E, view4.getMeasuredWidth() + i17, view4.getMeasuredHeight() + this.E);
            i17 = ss9.v(8.0f, view4.getMeasuredWidth(), i17);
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
        int M2 = size - (this.O ? bm.M(14.0f) + Q : bm.M(28.0f));
        ImageView imageView = this.n;
        boolean z = true;
        boolean z2 = imageView != null && imageView.getVisibility() == 0;
        int M3 = size - (bm.M(z2 ? 40.0f : 14.0f) << 1);
        int M4 = bm.M(11.0f);
        View view = this.h;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            View view2 = this.h;
            if (layoutParams == null || (i3 = layoutParams.width) <= 0) {
                i3 = M2;
            }
            int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i3, TLObject.FLAG_30);
            if (layoutParams == null || (M = layoutParams.height) <= 0) {
                M = bm.M(64.0f);
            }
            view2.measure(makeMeasureSpec, View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_30));
            int M5 = bm.M(15.0f);
            this.r = M5;
            M4 = bm.M(13.0f) + this.h.getMeasuredHeight() + M5;
        }
        if (z2) {
            this.n.measure(View.MeasureSpec.makeMeasureSpec(bm.M(36.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(36.0f), TLObject.FLAG_30));
        }
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_30);
        TextView textView2 = this.c;
        textView2.measure(makeMeasureSpec2, 0);
        if (textView2.getLineCount() <= 1) {
            textView2.measure(View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(20.0f), TLObject.FLAG_30));
        }
        this.s = M4;
        int measuredHeight = textView2.getMeasuredHeight();
        this.w = measuredHeight;
        int v = ss9.v(5.0f, measuredHeight, M4);
        if (this.O) {
            this.w = 0;
            v = bm.M(10.0f);
        }
        TextView textView3 = this.f;
        if (textView3 != null && textView3.getVisibility() == 0) {
            this.f.measure(View.MeasureSpec.makeMeasureSpec(M3, TLObject.FLAG_30), 0);
            int M6 = v - bm.M(1.0f);
            this.x = M6;
            v = bm.M(9.0f) + this.f.getMeasuredHeight() + M6;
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
            qd4 qd4Var = (qd4) obj;
            qd4Var.measure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(f3), TLObject.FLAG_30));
            if (i4 > 0 && qd4Var.getMeasuredWidth() + i4 > M2) {
                v = bm.M(34.0f) + v;
                i4 = 0;
            }
            i4 = ss9.v(5.0f, qd4Var.getMeasuredWidth(), i4);
            f2 = f3;
        }
        float f4 = f2;
        if (!arrayList.isEmpty()) {
            v += bm.M(f4);
        }
        ArrayList arrayList2 = this.e;
        if (arrayList2.isEmpty()) {
            f = 8.0f;
        } else {
            int M7 = (!arrayList.isEmpty() ? bm.M(12.0f) : bm.M(2.0f)) + v;
            this.E = M7;
            int size3 = arrayList2.size();
            int i6 = 0;
            int i7 = 0;
            while (i7 < size3) {
                Object obj2 = arrayList2.get(i7);
                i7++;
                boolean z3 = z;
                ud4 ud4Var = (ud4) obj2;
                ud4Var.measure(View.MeasureSpec.makeMeasureSpec(M2, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(bm.M(30.0f), TLObject.FLAG_30));
                i6 += ud4Var.getMeasuredWidth() + (i6 > 0 ? bm.M(8.0f) : 0);
                z = z3;
            }
            f = 8.0f;
            int size4 = arrayList2.size();
            int i8 = 0;
            int i9 = 0;
            while (i9 < size4) {
                Object obj3 = arrayList2.get(i9);
                i9++;
                i8 = Math.max(i8, ((ud4) obj3).getMeasuredWidth());
            }
            int min = Math.min(i8, (M2 - ((arrayList2.size() - 1) * bm.M(8.0f))) / arrayList2.size());
            int size5 = arrayList2.size();
            int i10 = 0;
            while (i10 < size5) {
                Object obj4 = arrayList2.get(i10);
                i10++;
                ((ud4) obj4).measure(View.MeasureSpec.makeMeasureSpec(min, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(30.0f), TLObject.FLAG_30));
            }
            v = bm.M(30.0f) + M7;
        }
        if (arrayList.isEmpty() && arrayList2.isEmpty() && (((textView = this.f) == null || textView.getVisibility() != 0) && !this.O)) {
            v -= bm.M(this.h != null ? f : 5.0f);
        }
        int M8 = bm.M(this.O ? 14.0f : 13.0f) + v;
        this.F = M8;
        if (this.H >= 0) {
            M8 = Math.round(bm.X1(this.I, r3, M8));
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
            this.n.setPadding(bm.M(6.0f), bm.M(6.0f), bm.M(6.0f), bm.M(6.0f));
            izb.s(this.n, gyb.s6, this.a, PorterDuff.Mode.SRC_IN);
            this.n.setBackground(yxb.c(null, yxb.b(gyb.v0(null, yxb.a, false))));
            this.n.setContentDescription(ki6.M0(2131752000, null));
            addView(this.n);
        }
        this.n.setVisibility(0);
        this.n.setOnClickListener(new xn3(runnable, (byte) 2));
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
            this.f.setLineSpacing(bm.M(1.5f), 1.0f);
            this.f.setIncludeFontPadding(false);
            izb.X(this.f, gyb.s6, this.a);
            addView(this.f);
        }
        this.f.setVisibility(0);
        this.f.setText(charSequence);
    }
}
