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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class yib extends FrameLayout implements c6c {
    public final Window a;
    public final ih0 b;
    public final ih0 c;
    public final ym1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final d79 h;
    public final ArrayList n;
    public ajb r;
    public final int s;

    public yib(Context context, int i, hh0 hh0Var, f6c f6cVar) {
        super(context);
        ih0 ih0Var;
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
        LinearLayout k = le9.k(context, 1);
        this.h = new d79(context, (byte) 11);
        ym1 ym1Var = new ym1(getContext(), f6cVar);
        this.d = ym1Var;
        km9 km9Var = new km9();
        TextView textView = ym1Var.d;
        textView.setOnTouchListener(km9Var);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: uib
            public final /* synthetic */ yib b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                yib yibVar = this.b;
                switch (b3) {
                    case 0:
                        yibVar.h(true);
                        break;
                    case 1:
                        yibVar.c();
                        break;
                    default:
                        yibVar.c.c(false);
                        break;
                }
            }
        });
        final byte b3 = 2;
        if (i == 1) {
            this.b = new jv3(getContext(), f6cVar);
            ih0 jv3Var = new jv3(getContext(), f6cVar);
            this.c = jv3Var;
            jv3Var.x0.H = true;
            ih0Var = jv3Var;
        } else if (i == 2) {
            this.b = new t7b(getContext(), f6cVar);
            ih0 t7bVar = new t7b(getContext(), f6cVar);
            this.c = t7bVar;
            t7bVar.x0.H = true;
            ih0Var = t7bVar;
        } else if (i == 3) {
            fg0 fg0Var = new fg0(getContext(), null);
            fg0Var.A0 = true;
            fg0Var.B0 = true;
            this.b = fg0Var;
            ih0 ng6Var = new ng6(getContext(), null);
            this.c = ng6Var;
            ng6Var.x0.H = true;
            ih0Var = ng6Var;
        } else if (i == 4) {
            x7b x7bVar = new x7b(getContext());
            this.b = x7bVar;
            x7bVar.x0.I = true;
            et8 et8Var = new et8(getContext());
            et8Var.Q1 = -1;
            et8Var.R1 = new RectF();
            et8Var.T1 = cm.M(9.0f);
            et8Var.U1 = cm.M(13.0f);
            et8Var.V1 = new String[101];
            et8Var.X1 = 1.0f;
            et8Var.Y1 = 0;
            et8Var.Z1 = -1;
            et8Var.a2 = -1;
            for (int i2 = 1; i2 <= 100; i2++) {
                et8Var.V1[i2] = fr1.o(i2, "%");
            }
            TextPaint textPaint = new TextPaint(1);
            et8Var.S1 = textPaint;
            textPaint.setTextAlign(Paint.Align.CENTER);
            textPaint.setColor(-1);
            textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
            et8Var.l1 = true;
            this.c = et8Var;
            ih0Var = et8Var;
        } else if (i != 5) {
            this.b = new ng6(getContext(), null);
            ih0 ng6Var2 = new ng6(getContext(), null);
            this.c = ng6Var2;
            ng6Var2.x0.H = true;
            ih0Var = ng6Var2;
        } else {
            this.b = new mg6(getContext(), null);
            ih0 mg6Var = new mg6(getContext(), null);
            this.c = mg6Var;
            mg6Var.x0.H = true;
            ih0Var = mg6Var;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.b.a = hh0Var;
        ih0Var.a = hh0Var;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.e = radialProgressView;
        frameLayout.addView(this.b);
        frameLayout.addView(this.b.x0, -2, -2);
        frameLayout.addView(ih0Var);
        frameLayout.addView(ih0Var.x0, -2, -2);
        frameLayout.addView(radialProgressView, zdf.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, zdf.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        m7c.X(textView2, j6c.m5, f6cVar);
        this.b.setDateSelectionListener(new uva(this, (byte) 14));
        this.b.x0.d(false, false);
        this.b.x0.setOnTouchListener(new km9());
        this.b.x0.setOnClickListener(new View.OnClickListener(this) { // from class: uib
            public final /* synthetic */ yib b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                yib yibVar = this.b;
                switch (b32) {
                    case 0:
                        yibVar.h(true);
                        break;
                    case 1:
                        yibVar.c();
                        break;
                    default:
                        yibVar.c.c(false);
                        break;
                }
            }
        });
        ih0Var.x0.setOnClickListener(new View.OnClickListener(this) { // from class: uib
            public final /* synthetic */ yib b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                yib yibVar = this.b;
                switch (b32) {
                    case 0:
                        yibVar.h(true);
                        break;
                    case 1:
                        yibVar.c();
                        break;
                    default:
                        yibVar.c.c(false);
                        break;
                }
            }
        });
        this.b.setVisibility(0);
        ih0Var.setVisibility(4);
        this.b.setHeader(this.d);
        k.addView(this.d, zdf.c(52.0f, -1));
        k.addView(frameLayout, zdf.c(-2.0f, -1));
        k.addView(this.h, zdf.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
        if (this.s == 4) {
            frameLayout.setClipChildren(false);
            frameLayout.setClipToPadding(false);
            k.setClipChildren(false);
            k.setClipToPadding(false);
        }
        addView(k);
    }

    public final ValueAnimator a(long j, boolean z) {
        Window window = this.a;
        if (window != null) {
            window.setFlags(16, 16);
        }
        ih0 ih0Var = this.b;
        ih0Var.N = false;
        ih0 ih0Var2 = this.c;
        ih0Var2.N = false;
        ih0Var.C0 = (byte) 2;
        ih0Var2.C0 = (byte) 1;
        final zlc zlcVar = new zlc();
        cn1 cn1Var = ih0Var.k0;
        zlcVar.b = cn1Var.l;
        zlcVar.a = cn1Var.k;
        int binarySearch = Arrays.binarySearch(this.r.d.a, j);
        if (binarySearch < 0) {
            binarySearch = this.r.d.a.length - 1;
        }
        zlcVar.c = this.r.d.b[binarySearch];
        ih0Var2.setVisibility(0);
        ih0Var2.D0 = zlcVar;
        ih0Var.D0 = zlcVar;
        long j2 = 0;
        long j3 = 2147483647L;
        for (int i = 0; i < this.r.d.d.size(); i++) {
            if (((vm1) this.r.d.d.get(i)).a[binarySearch] > j2) {
                j2 = ((vm1) this.r.d.d.get(i)).a[binarySearch];
            }
            if (((vm1) this.r.d.d.get(i)).a[binarySearch] < j3) {
                j3 = ((vm1) this.r.d.d.get(i)).a[binarySearch];
            }
        }
        float f = j3 + (j2 - j3);
        float f2 = ih0Var.x;
        final float f3 = (f - f2) / (ih0Var.w - f2);
        ih0Var.q(zlcVar);
        ih0Var2.q(zlcVar);
        float f4 = 1.0f;
        float f5 = 0.0f;
        if (!z) {
            f5 = 1.0f;
            f4 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f4);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: vib
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                yib yibVar = yib.this;
                ih0 ih0Var3 = yibVar.b;
                float f6 = ih0Var3.J0;
                cn1 cn1Var2 = ih0Var3.k0;
                float f7 = cn1Var2.l;
                float f8 = cn1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - ih0.o1;
                RectF rectF = ih0Var3.L0;
                float height = (rectF.height() * (1.0f - f3)) + rectF.top;
                zlc zlcVar2 = zlcVar;
                zlcVar2.e = height;
                zlcVar2.d = (ih0Var3.K0 * zlcVar2.c) - f9;
                zlcVar2.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ih0 ih0Var4 = yibVar.c;
                ih0Var4.invalidate();
                ih0Var4.q(zlcVar2);
                ih0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new if4((byte) 1));
        return ofFloat;
    }

    public final void d() {
        wm1 wm1Var;
        ArrayList arrayList;
        int i;
        ih0 ih0Var = this.b;
        ih0Var.G();
        ih0Var.invalidate();
        ih0 ih0Var2 = this.c;
        ih0Var2.G();
        ih0Var2.invalidate();
        ym1 ym1Var = this.d;
        ym1Var.a();
        ym1Var.invalidate();
        ajb ajbVar = this.r;
        if (ajbVar != null && (wm1Var = ajbVar.d) != null && (arrayList = wm1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((vm1) this.r.d.d.get(i2)).g < 0 || !j6c.d1(((vm1) this.r.d.d.get(i2)).g)) {
                    double h = lq2.h(j6c.v0(null, j6c.X5, false));
                    ajb ajbVar2 = this.r;
                    i = h < 0.5d ? ((vm1) ajbVar2.d.d.get(i2)).i : ((vm1) ajbVar2.d.d.get(i2)).h;
                } else {
                    i = j6c.v0(null, ((vm1) this.r.d.d.get(i2)).g, false);
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    is4 is4Var = ((xib) arrayList2.get(i2)).a;
                    is4Var.getClass();
                    is4Var.r = j6c.v0(null, j6c.X5, false);
                    is4Var.w = -1;
                    is4Var.s = i;
                    is4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(j6c.v0(null, j6c.b6, false));
        this.f.setTextColor(j6c.v0(null, j6c.m5, false));
    }

    public final void e(ajb ajbVar, boolean z) {
        if (ajbVar != null) {
            String str = ajbVar.j;
            ym1 ym1Var = this.d;
            ym1Var.setTitle(str);
            boolean z2 = getContext().getResources().getConfiguration().orientation == 2;
            ih0 ih0Var = this.b;
            ih0Var.setLandscape(z2);
            ArrayList arrayList = ih0Var.d;
            cn1 cn1Var = ih0Var.k0;
            ih0 ih0Var2 = this.c;
            ih0Var2.setLandscape(z2);
            this.r = ajbVar;
            boolean z3 = ajbVar.l;
            ArrayList arrayList2 = this.n;
            d79 d79Var = this.h;
            RadialProgressView radialProgressView = this.e;
            TextView textView = this.f;
            if (z3 || ajbVar.a) {
                radialProgressView.setVisibility(8);
                String str2 = ajbVar.b;
                if (str2 != null) {
                    textView.setText(str2);
                    if (textView.getVisibility() == 8) {
                        textView.setAlpha(0.0f);
                        textView.animate().alpha(1.0f);
                    }
                    textView.setVisibility(0);
                }
                d79Var.removeAllViews();
                arrayList2.clear();
                ih0Var.D(null);
                return;
            }
            textView.setVisibility(8);
            me6 me6Var = ih0Var.x0;
            boolean z4 = ajbVar.n;
            me6Var.a = z4;
            ym1Var.c(!z4);
            if (ajbVar.d == null && ajbVar.f != null) {
                radialProgressView.setAlpha(1.0f);
                radialProgressView.setVisibility(0);
                b(ajbVar);
                ih0Var.D(null);
                return;
            }
            if (!z) {
                radialProgressView.setVisibility(8);
            }
            if (ih0Var.D(ajbVar.d) && ajbVar.h) {
                cn1Var.k = 0.0f;
                cn1Var.l = 1.0f;
                cn1Var.a.A(true, false, false);
            }
            ym1Var.setUseWeekInterval(ajbVar.o);
            ih0Var.x0.setUseWeek(ajbVar.o);
            me6 me6Var2 = ih0Var.x0;
            me6Var2.J = this.r.g != null || this.s == 4;
            ih0Var2.x0.J = false;
            me6Var2.setEnabled(me6Var2.J);
            me6 me6Var3 = ih0Var2.x0;
            me6Var3.setEnabled(me6Var3.J);
            int size = arrayList.size();
            d79Var.removeAllViews();
            arrayList2.clear();
            if (size > 1) {
                for (int i = 0; i < size; i++) {
                    lg6 lg6Var = (lg6) arrayList.get(i);
                    xib xibVar = new xib(this, i);
                    xibVar.b = lg6Var;
                    String str3 = lg6Var.a.d;
                    is4 is4Var = xibVar.a;
                    is4Var.setText(str3);
                    is4Var.a(lg6Var.n, false);
                    is4Var.setOnTouchListener(new km9());
                    is4Var.setOnClickListener(new g59(xibVar, lg6Var, (byte) 25));
                    is4Var.setOnLongClickListener(new u0(xibVar, lg6Var, (byte) 10));
                }
            }
            long j = this.r.c;
            if (j > 0) {
                ih0Var.w0 = Arrays.binarySearch(ih0Var.l0.a, j);
                ih0Var.y0 = true;
                ih0Var.x0.setVisibility(0);
                ih0Var.z0 = 1.0f;
                ih0Var.x((ih0Var.K0 * cn1Var.k) - ih0.o1);
                try {
                    ih0Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                g(true);
            } else {
                h(false);
                ih0Var.invalidate();
            }
            d();
            if (z) {
                ih0Var.C0 = (byte) 3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                zlc zlcVar = new zlc();
                ih0Var.D0 = zlcVar;
                zlcVar.f = 0.0f;
                ofFloat.addUpdateListener(new vha(this, (byte) 21));
                ofFloat.addListener(new wib(this, (byte) 2));
                ofFloat.start();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(boolean z) {
        ArrayList arrayList;
        Object[] objArr;
        ih0 ih0Var = this.b;
        long selectedDate = ih0Var.getSelectedDate();
        wm1 wm1Var = this.r.e;
        ih0 ih0Var2 = this.c;
        if (!z || ih0Var2.getVisibility() != 0) {
            ih0Var2.J(wm1Var, selectedDate);
        }
        ih0Var2.D(wm1Var);
        ArrayList arrayList2 = ih0Var2.d;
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
                    if (i3 >= wm1Var.d.size()) {
                        objArr = false;
                        break;
                    }
                    if (((vm1) wm1Var.d.get(i3)).c.equals(((vm1) this.r.d.d.get(i)).c)) {
                        boolean z2 = ((xib) arrayList.get(i)).a.b;
                        ((lg6) arrayList2.get(i3)).n = z2;
                        ((lg6) arrayList2.get(i3)).o = z2 ? 1.0f : 0.0f;
                        ((xib) arrayList.get(i)).a.c = true;
                        ((xib) arrayList.get(i)).a.animate().alpha(1.0f).start();
                        if (z2) {
                            i2++;
                        }
                        objArr = true;
                    } else {
                        i3++;
                    }
                }
                if (objArr == false) {
                    ((xib) arrayList.get(i)).a.c = false;
                    ((xib) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((xib) arrayList.get(i4)).a.c = true;
                    ((xib) arrayList.get(i4)).a.animate().alpha(1.0f).start();
                }
                return;
            }
        }
        this.r.c = selectedDate;
        ih0Var.x0.setAlpha(0.0f);
        ih0Var.z0 = 0.0f;
        ih0Var.y0 = false;
        ih0Var.m1 = false;
        ih0Var2.G();
        ym1 ym1Var = this.d;
        if (!z) {
            ih0Var2.d();
            ym1Var.d(selectedDate, true);
        }
        ih0Var2.setHeader(ym1Var);
        ih0Var.setHeader(null);
        if (!z) {
            ValueAnimator a = a(selectedDate, true);
            a.addListener(new wib(this, objArr2 == true ? 1 : 0));
            a.start();
            return;
        }
        ih0Var.setVisibility(4);
        ih0Var2.setVisibility(0);
        ih0Var.C0 = (byte) 0;
        ih0Var2.C0 = (byte) 0;
        ih0Var.N = false;
        ih0Var2.N = true;
        ym1Var.d(selectedDate, false);
    }

    public final void h(boolean z) {
        wm1 wm1Var;
        ajb ajbVar = this.r;
        if (ajbVar == null || (wm1Var = ajbVar.d) == null || wm1Var.a == null) {
            return;
        }
        ym1 ym1Var = this.d;
        TextView textView = ym1Var.d;
        ih0 ih0Var = this.b;
        ym1Var.b(ih0Var.getStartDate(), ih0Var.getEndDate());
        TextView textView2 = ym1Var.a;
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
            textView.setPivotY(cm.M(40.0f));
            textView.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(200L).start();
        } else {
            textView2.setAlpha(1.0f);
            textView2.setScaleX(1.0f);
            textView2.setScaleY(1.0f);
            textView.setAlpha(0.0f);
        }
        ih0Var.x0.f.setAlpha(1.0f);
        ih0 ih0Var2 = this.c;
        ih0Var2.setHeader(null);
        long selectedDate = ih0Var.getSelectedDate();
        this.r.c = 0L;
        int i = 0;
        ih0Var.setVisibility(0);
        ih0Var2.d();
        ih0Var2.setHeader(null);
        ih0Var.setHeader(ym1Var);
        ArrayList arrayList = this.n;
        byte b = 1;
        if (z) {
            ValueAnimator a = a(selectedDate, false);
            a.addListener(new wib(this, b));
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                xib xibVar = (xib) obj;
                xibVar.a.animate().alpha(1.0f).start();
                xibVar.a.c = true;
            }
            a.start();
            return;
        }
        ih0Var2.setVisibility(4);
        ih0Var.N = true;
        ih0Var2.N = false;
        ih0Var.invalidate();
        Window window = this.a;
        if (window != null) {
            window.clearFlags(16);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            xib xibVar2 = (xib) obj2;
            xibVar2.a.setAlpha(1.0f);
            xibVar2.a.c = true;
        }
    }

    @Override // c6c
    public final void updateColors() {
        try {
            if (this.b == null || this.c == null || this.d == null || this.e == null || this.f == null) {
                return;
            }
            d();
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public void c() {
    }

    public void f() {
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(ajb ajbVar) {
    }
}
