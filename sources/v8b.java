// default package

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class v8b extends FrameLayout implements kvb {
    public final Window a;
    public final sg0 b;
    public final sg0 c;
    public final xl1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final gy8 h;
    public final ArrayList n;
    public x8b r;
    public final int s;

    public v8b(Context context, int i, rg0 rg0Var, nvb nvbVar) {
        super(context);
        sg0 sg0Var;
        this.n = new ArrayList();
        final byte b = 0;
        setWillNotDraw(false);
        if (context instanceof Activity) {
            this.a = ((Activity) context).getWindow();
        } else {
            this.a = null;
        }
        this.s = i;
        final byte b2 = 1;
        LinearLayout j = to9.j(context, 1);
        this.h = new gy8(context, (byte) 12);
        xl1 xl1Var = new xl1(getContext(), nvbVar);
        this.d = xl1Var;
        ld9 ld9Var = new ld9();
        TextView textView = xl1Var.d;
        textView.setOnTouchListener(ld9Var);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: r8b
            public final /* synthetic */ v8b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                v8b v8bVar = this.b;
                switch (b3) {
                    case 0:
                        v8bVar.h(true);
                        break;
                    case 1:
                        v8bVar.c();
                        break;
                    default:
                        v8bVar.c.c(false);
                        break;
                }
            }
        });
        final byte b3 = 2;
        if (i == 1) {
            this.b = new as3(getContext(), nvbVar);
            sg0 as3Var = new as3(getContext(), nvbVar);
            this.c = as3Var;
            as3Var.u0.E = true;
            sg0Var = as3Var;
        } else if (i == 2) {
            this.b = new txa(getContext(), nvbVar);
            sg0 txaVar = new txa(getContext(), nvbVar);
            this.c = txaVar;
            txaVar.u0.E = true;
            sg0Var = txaVar;
        } else if (i == 3) {
            of0 of0Var = new of0(getContext(), null);
            of0Var.x0 = true;
            of0Var.y0 = true;
            this.b = of0Var;
            sg0 e96Var = new e96(getContext(), null);
            this.c = e96Var;
            e96Var.u0.E = true;
            sg0Var = e96Var;
        } else if (i == 4) {
            xxa xxaVar = new xxa(getContext());
            this.b = xxaVar;
            xxaVar.u0.F = true;
            mk8 mk8Var = new mk8(getContext());
            mk8Var.N1 = -1;
            mk8Var.O1 = new RectF();
            mk8Var.Q1 = ul.M(9.0f);
            mk8Var.R1 = ul.M(13.0f);
            mk8Var.S1 = new String[101];
            mk8Var.U1 = 1.0f;
            mk8Var.V1 = 0;
            mk8Var.W1 = -1;
            mk8Var.X1 = -1;
            for (int i2 = 1; i2 <= 100; i2++) {
                mk8Var.S1[i2] = iq1.p(i2, "%");
            }
            TextPaint textPaint = new TextPaint(1);
            mk8Var.P1 = textPaint;
            textPaint.setTextAlign(Paint.Align.CENTER);
            textPaint.setColor(-1);
            textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
            mk8Var.i1 = true;
            this.c = mk8Var;
            sg0Var = mk8Var;
        } else if (i != 5) {
            this.b = new e96(getContext(), null);
            sg0 e96Var2 = new e96(getContext(), null);
            this.c = e96Var2;
            e96Var2.u0.E = true;
            sg0Var = e96Var2;
        } else {
            this.b = new d96(getContext(), null);
            sg0 d96Var = new d96(getContext(), null);
            this.c = d96Var;
            d96Var.u0.E = true;
            sg0Var = d96Var;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.b.a = rg0Var;
        sg0Var.a = rg0Var;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.e = radialProgressView;
        frameLayout.addView(this.b);
        frameLayout.addView(this.b.u0, -2, -2);
        frameLayout.addView(sg0Var);
        frameLayout.addView(sg0Var.u0, -2, -2);
        frameLayout.addView(radialProgressView, n0f.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, n0f.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        qwb.X(textView2, svb.s5, nvbVar);
        this.b.setDateSelectionListener(new rqa(this, (byte) 11));
        this.b.u0.d(false, false);
        this.b.u0.setOnTouchListener(new ld9());
        this.b.u0.setOnClickListener(new View.OnClickListener(this) { // from class: r8b
            public final /* synthetic */ v8b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                v8b v8bVar = this.b;
                switch (b32) {
                    case 0:
                        v8bVar.h(true);
                        break;
                    case 1:
                        v8bVar.c();
                        break;
                    default:
                        v8bVar.c.c(false);
                        break;
                }
            }
        });
        sg0Var.u0.setOnClickListener(new View.OnClickListener(this) { // from class: r8b
            public final /* synthetic */ v8b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                v8b v8bVar = this.b;
                switch (b32) {
                    case 0:
                        v8bVar.h(true);
                        break;
                    case 1:
                        v8bVar.c();
                        break;
                    default:
                        v8bVar.c.c(false);
                        break;
                }
            }
        });
        this.b.setVisibility(0);
        sg0Var.setVisibility(4);
        this.b.setHeader(this.d);
        j.addView(this.d, n0f.c(52.0f, -1));
        j.addView(frameLayout, n0f.c(-2.0f, -1));
        j.addView(this.h, n0f.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
        if (this.s == 4) {
            frameLayout.setClipChildren(false);
            frameLayout.setClipToPadding(false);
            j.setClipChildren(false);
            j.setClipToPadding(false);
        }
        addView(j);
    }

    public final ValueAnimator a(long j, boolean z) {
        Window window = this.a;
        if (window != null) {
            window.setFlags(16, 16);
        }
        sg0 sg0Var = this.b;
        sg0Var.K = false;
        sg0 sg0Var2 = this.c;
        sg0Var2.K = false;
        sg0Var.z0 = (byte) 2;
        sg0Var2.z0 = (byte) 1;
        final rac racVar = new rac();
        bm1 bm1Var = sg0Var.h0;
        racVar.b = bm1Var.l;
        racVar.a = bm1Var.k;
        int binarySearch = Arrays.binarySearch(this.r.d.a, j);
        if (binarySearch < 0) {
            binarySearch = this.r.d.a.length - 1;
        }
        racVar.c = this.r.d.b[binarySearch];
        sg0Var2.setVisibility(0);
        sg0Var2.A0 = racVar;
        sg0Var.A0 = racVar;
        long j2 = 0;
        long j3 = 2147483647L;
        for (int i = 0; i < this.r.d.d.size(); i++) {
            if (((ul1) this.r.d.d.get(i)).a[binarySearch] > j2) {
                j2 = ((ul1) this.r.d.d.get(i)).a[binarySearch];
            }
            if (((ul1) this.r.d.d.get(i)).a[binarySearch] < j3) {
                j3 = ((ul1) this.r.d.d.get(i)).a[binarySearch];
            }
        }
        float f = j3 + (j2 - j3);
        float f2 = sg0Var.x;
        final float f3 = (f - f2) / (sg0Var.w - f2);
        sg0Var.q(racVar);
        sg0Var2.q(racVar);
        float f4 = 1.0f;
        float f5 = 0.0f;
        if (!z) {
            f5 = 1.0f;
            f4 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f4);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: s8b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                v8b v8bVar = v8b.this;
                sg0 sg0Var3 = v8bVar.b;
                float f6 = sg0Var3.G0;
                bm1 bm1Var2 = sg0Var3.h0;
                float f7 = bm1Var2.l;
                float f8 = bm1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - sg0.l1;
                RectF rectF = sg0Var3.I0;
                float height = (rectF.height() * (1.0f - f3)) + rectF.top;
                rac racVar2 = racVar;
                racVar2.e = height;
                racVar2.d = (sg0Var3.H0 * racVar2.c) - f9;
                racVar2.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                sg0 sg0Var4 = v8bVar.c;
                sg0Var4.invalidate();
                sg0Var4.q(racVar2);
                sg0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new bb4((byte) 1));
        return ofFloat;
    }

    public final void d() {
        vl1 vl1Var;
        ArrayList arrayList;
        int i;
        sg0 sg0Var = this.b;
        sg0Var.G();
        sg0Var.invalidate();
        sg0 sg0Var2 = this.c;
        sg0Var2.G();
        sg0Var2.invalidate();
        xl1 xl1Var = this.d;
        xl1Var.a();
        xl1Var.invalidate();
        x8b x8bVar = this.r;
        if (x8bVar != null && (vl1Var = x8bVar.d) != null && (arrayList = vl1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((ul1) this.r.d.d.get(i2)).g < 0 || !svb.f1(((ul1) this.r.d.d.get(i2)).g)) {
                    double h = qo2.h(svb.x0(null, svb.d6, false));
                    x8b x8bVar2 = this.r;
                    i = h < 0.5d ? ((ul1) x8bVar2.d.d.get(i2)).i : ((ul1) x8bVar2.d.d.get(i2)).h;
                } else {
                    i = svb.x0(null, ((ul1) this.r.d.d.get(i2)).g, false);
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    vn4 vn4Var = ((u8b) arrayList2.get(i2)).a;
                    vn4Var.getClass();
                    vn4Var.r = svb.x0(null, svb.d6, false);
                    vn4Var.w = -1;
                    vn4Var.s = i;
                    vn4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(svb.x0(null, svb.h6, false));
        this.f.setTextColor(svb.x0(null, svb.s5, false));
    }

    public final void e(x8b x8bVar, boolean z) {
        if (x8bVar != null) {
            String str = x8bVar.j;
            xl1 xl1Var = this.d;
            xl1Var.setTitle(str);
            boolean z2 = getContext().getResources().getConfiguration().orientation == 2;
            sg0 sg0Var = this.b;
            sg0Var.setLandscape(z2);
            ArrayList arrayList = sg0Var.d;
            bm1 bm1Var = sg0Var.h0;
            sg0 sg0Var2 = this.c;
            sg0Var2.setLandscape(z2);
            this.r = x8bVar;
            boolean z3 = x8bVar.l;
            ArrayList arrayList2 = this.n;
            gy8 gy8Var = this.h;
            RadialProgressView radialProgressView = this.e;
            byte b = 8;
            TextView textView = this.f;
            if (z3 || x8bVar.a) {
                radialProgressView.setVisibility(8);
                String str2 = x8bVar.b;
                if (str2 != null) {
                    textView.setText(str2);
                    if (textView.getVisibility() == 8) {
                        textView.setAlpha(0.0f);
                        textView.animate().alpha(1.0f);
                    }
                    textView.setVisibility(0);
                }
                gy8Var.removeAllViews();
                arrayList2.clear();
                sg0Var.D(null);
                return;
            }
            textView.setVisibility(8);
            c76 c76Var = sg0Var.u0;
            boolean z4 = x8bVar.n;
            c76Var.a = z4;
            xl1Var.c(!z4);
            if (x8bVar.d == null && x8bVar.f != null) {
                radialProgressView.setAlpha(1.0f);
                radialProgressView.setVisibility(0);
                b(x8bVar);
                sg0Var.D(null);
                return;
            }
            if (!z) {
                radialProgressView.setVisibility(8);
            }
            if (sg0Var.D(x8bVar.d) && x8bVar.h) {
                bm1Var.k = 0.0f;
                bm1Var.l = 1.0f;
                bm1Var.a.A(true, false, false);
            }
            xl1Var.setUseWeekInterval(x8bVar.o);
            sg0Var.u0.setUseWeek(x8bVar.o);
            c76 c76Var2 = sg0Var.u0;
            c76Var2.G = this.r.g != null || this.s == 4;
            sg0Var2.u0.G = false;
            c76Var2.setEnabled(c76Var2.G);
            c76 c76Var3 = sg0Var2.u0;
            c76Var3.setEnabled(c76Var3.G);
            int size = arrayList.size();
            gy8Var.removeAllViews();
            arrayList2.clear();
            if (size > 1) {
                for (int i = 0; i < size; i++) {
                    c96 c96Var = (c96) arrayList.get(i);
                    u8b u8bVar = new u8b(this, i);
                    u8bVar.b = c96Var;
                    String str3 = c96Var.a.d;
                    vn4 vn4Var = u8bVar.a;
                    vn4Var.setText(str3);
                    vn4Var.a(c96Var.n, false);
                    vn4Var.setOnTouchListener(new ld9());
                    vn4Var.setOnClickListener(new x39(u8bVar, c96Var, (byte) 25));
                    vn4Var.setOnLongClickListener(new v0(u8bVar, c96Var, b));
                }
            }
            long j = this.r.c;
            if (j > 0) {
                sg0Var.t0 = Arrays.binarySearch(sg0Var.i0.a, j);
                sg0Var.v0 = true;
                sg0Var.u0.setVisibility(0);
                sg0Var.w0 = 1.0f;
                sg0Var.x((sg0Var.H0 * bm1Var.k) - sg0.l1);
                try {
                    sg0Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                g(true);
            } else {
                h(false);
                sg0Var.invalidate();
            }
            d();
            if (z) {
                sg0Var.z0 = (byte) 3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                rac racVar = new rac();
                sg0Var.A0 = racVar;
                racVar.f = 0.0f;
                ofFloat.addUpdateListener(new dba(this, (byte) 17));
                ofFloat.addListener(new t8b(this, (byte) 2));
                ofFloat.start();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(boolean z) {
        ArrayList arrayList;
        Object[] objArr;
        sg0 sg0Var = this.b;
        long selectedDate = sg0Var.getSelectedDate();
        vl1 vl1Var = this.r.e;
        sg0 sg0Var2 = this.c;
        if (!z || sg0Var2.getVisibility() != 0) {
            sg0Var2.J(vl1Var, selectedDate);
        }
        sg0Var2.D(vl1Var);
        ArrayList arrayList2 = sg0Var2.d;
        Object[] objArr2 = 0;
        if (this.r.d.d.size() > 1) {
            int i = 0;
            int i2 = 0;
            while (true) {
                int size = this.r.d.d.size();
                arrayList = this.n;
                if (i >= size) {
                    break;
                }
                int i3 = 0;
                while (true) {
                    if (i3 >= vl1Var.d.size()) {
                        objArr = false;
                        break;
                    }
                    if (((ul1) vl1Var.d.get(i3)).c.equals(((ul1) this.r.d.d.get(i)).c)) {
                        boolean z2 = ((u8b) arrayList.get(i)).a.b;
                        ((c96) arrayList2.get(i3)).n = z2;
                        ((c96) arrayList2.get(i3)).o = z2 ? 1.0f : 0.0f;
                        ((u8b) arrayList.get(i)).a.c = true;
                        ((u8b) arrayList.get(i)).a.animate().alpha(1.0f).start();
                        if (z2) {
                            i2++;
                        }
                        objArr = true;
                    } else {
                        i3++;
                    }
                }
                if (objArr == false) {
                    ((u8b) arrayList.get(i)).a.c = false;
                    ((u8b) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((u8b) arrayList.get(i4)).a.c = true;
                    ((u8b) arrayList.get(i4)).a.animate().alpha(1.0f).start();
                }
                return;
            }
        }
        this.r.c = selectedDate;
        sg0Var.u0.setAlpha(0.0f);
        sg0Var.w0 = 0.0f;
        sg0Var.v0 = false;
        sg0Var.j1 = false;
        sg0Var2.G();
        xl1 xl1Var = this.d;
        if (!z) {
            sg0Var2.d();
            xl1Var.d(selectedDate, true);
        }
        sg0Var2.setHeader(xl1Var);
        sg0Var.setHeader(null);
        if (!z) {
            ValueAnimator a = a(selectedDate, true);
            a.addListener(new t8b(this, objArr2 == true ? 1 : 0));
            a.start();
            return;
        }
        sg0Var.setVisibility(4);
        sg0Var2.setVisibility(0);
        sg0Var.z0 = (byte) 0;
        sg0Var2.z0 = (byte) 0;
        sg0Var.K = false;
        sg0Var2.K = true;
        xl1Var.d(selectedDate, false);
    }

    public final void h(boolean z) {
        vl1 vl1Var;
        x8b x8bVar = this.r;
        if (x8bVar == null || (vl1Var = x8bVar.d) == null || vl1Var.a == null) {
            return;
        }
        xl1 xl1Var = this.d;
        TextView textView = xl1Var.d;
        sg0 sg0Var = this.b;
        xl1Var.b(sg0Var.getStartDate(), sg0Var.getEndDate());
        TextView textView2 = xl1Var.a;
        if (z) {
            textView2.setAlpha(0.0f);
            textView2.setScaleX(0.3f);
            textView2.setScaleY(0.3f);
            textView2.setPivotX(0.0f);
            textView2.setPivotY(0.0f);
            textView2.animate().alpha(1.0f).scaleY(1.0f).scaleX(1.0f).setDuration(200L).start();
            textView.setAlpha(1.0f);
            textView.setTranslationX(0.0f);
            textView.setTranslationY(0.0f);
            textView.setScaleX(1.0f);
            textView.setScaleY(1.0f);
            textView.setPivotY(ul.M(40.0f));
            textView.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(200L).start();
        } else {
            textView2.setAlpha(1.0f);
            textView2.setScaleX(1.0f);
            textView2.setScaleY(1.0f);
            textView.setAlpha(0.0f);
        }
        sg0Var.u0.f.setAlpha(1.0f);
        sg0 sg0Var2 = this.c;
        sg0Var2.setHeader(null);
        long selectedDate = sg0Var.getSelectedDate();
        this.r.c = 0L;
        int i = 0;
        sg0Var.setVisibility(0);
        sg0Var2.d();
        sg0Var2.setHeader(null);
        sg0Var.setHeader(xl1Var);
        ArrayList arrayList = this.n;
        byte b = 1;
        if (z) {
            ValueAnimator a = a(selectedDate, false);
            a.addListener(new t8b(this, b));
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                u8b u8bVar = (u8b) obj;
                u8bVar.a.animate().alpha(1.0f).start();
                u8bVar.a.c = true;
            }
            a.start();
            return;
        }
        sg0Var2.setVisibility(4);
        sg0Var.K = true;
        sg0Var2.K = false;
        sg0Var.invalidate();
        Window window = this.a;
        if (window != null) {
            window.clearFlags(16);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            u8b u8bVar2 = (u8b) obj2;
            u8bVar2.a.setAlpha(1.0f);
            u8bVar2.a.c = true;
        }
    }

    @Override // kvb
    public final void updateColors() {
        try {
            if (this.b == null || this.c == null || this.d == null || this.e == null || this.f == null) {
                return;
            }
            d();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(x8b x8bVar) {
    }

    public void c() {
    }

    public void f() {
    }
}
