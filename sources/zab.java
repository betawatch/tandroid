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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public abstract class zab extends FrameLayout implements oxb {
    public final Window a;
    public final xg0 b;
    public final xg0 c;
    public final cm1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final e09 h;
    public final ArrayList n;
    public bbb r;
    public final int s;

    public zab(Context context, int i, wg0 wg0Var, rxb rxbVar) {
        super(context);
        xg0 xg0Var;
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
        LinearLayout i2 = ms9.i(context, 1);
        byte b3 = 12;
        this.h = new e09(context, (byte) 12);
        cm1 cm1Var = new cm1(getContext(), rxbVar);
        this.d = cm1Var;
        jf9 jf9Var = new jf9();
        TextView textView = cm1Var.d;
        textView.setOnTouchListener(jf9Var);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: vab
            public final /* synthetic */ zab b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b4 = b;
                zab zabVar = this.b;
                switch (b4) {
                    case 0:
                        zabVar.h(true);
                        break;
                    case 1:
                        zabVar.c();
                        break;
                    default:
                        zabVar.c.c(false);
                        break;
                }
            }
        });
        final byte b4 = 2;
        if (i == 1) {
            this.b = new qs3(getContext(), rxbVar);
            xg0 qs3Var = new qs3(getContext(), rxbVar);
            this.c = qs3Var;
            qs3Var.u0.E = true;
            xg0Var = qs3Var;
        } else if (i == 2) {
            this.b = new tza(getContext(), rxbVar);
            xg0 tzaVar = new tza(getContext(), rxbVar);
            this.c = tzaVar;
            tzaVar.u0.E = true;
            xg0Var = tzaVar;
        } else if (i == 3) {
            uf0 uf0Var = new uf0(getContext(), null);
            uf0Var.x0 = true;
            uf0Var.y0 = true;
            this.b = uf0Var;
            xg0 eb6Var = new eb6(getContext(), null);
            this.c = eb6Var;
            eb6Var.u0.E = true;
            xg0Var = eb6Var;
        } else if (i == 4) {
            xza xzaVar = new xza(getContext());
            this.b = xzaVar;
            xzaVar.u0.F = true;
            jm8 jm8Var = new jm8(getContext());
            jm8Var.N1 = -1;
            jm8Var.O1 = new RectF();
            jm8Var.Q1 = bm.M(9.0f);
            jm8Var.R1 = bm.M(13.0f);
            jm8Var.S1 = new String[101];
            jm8Var.U1 = 1.0f;
            jm8Var.V1 = 0;
            jm8Var.W1 = -1;
            jm8Var.X1 = -1;
            for (int i3 = 1; i3 <= 100; i3++) {
                jm8Var.S1[i3] = ds1.q(i3, "%");
            }
            TextPaint textPaint = new TextPaint(1);
            jm8Var.P1 = textPaint;
            textPaint.setTextAlign(Paint.Align.CENTER);
            textPaint.setColor(-1);
            textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
            jm8Var.i1 = true;
            this.c = jm8Var;
            xg0Var = jm8Var;
        } else if (i != 5) {
            this.b = new eb6(getContext(), null);
            xg0 eb6Var2 = new eb6(getContext(), null);
            this.c = eb6Var2;
            eb6Var2.u0.E = true;
            xg0Var = eb6Var2;
        } else {
            this.b = new db6(getContext(), null);
            xg0 db6Var = new db6(getContext(), null);
            this.c = db6Var;
            db6Var.u0.E = true;
            xg0Var = db6Var;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.b.a = wg0Var;
        xg0Var.a = wg0Var;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.e = radialProgressView;
        frameLayout.addView(this.b);
        frameLayout.addView(this.b.u0, -2, -2);
        frameLayout.addView(xg0Var);
        frameLayout.addView(xg0Var.u0, -2, -2);
        frameLayout.addView(radialProgressView, x2f.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, x2f.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        xyb.X(textView2, vxb.m5, rxbVar);
        this.b.setDateSelectionListener(new jpa(this, b3));
        this.b.u0.d(false, false);
        this.b.u0.setOnTouchListener(new jf9());
        this.b.u0.setOnClickListener(new View.OnClickListener(this) { // from class: vab
            public final /* synthetic */ zab b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b2;
                zab zabVar = this.b;
                switch (b42) {
                    case 0:
                        zabVar.h(true);
                        break;
                    case 1:
                        zabVar.c();
                        break;
                    default:
                        zabVar.c.c(false);
                        break;
                }
            }
        });
        xg0Var.u0.setOnClickListener(new View.OnClickListener(this) { // from class: vab
            public final /* synthetic */ zab b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b42 = b4;
                zab zabVar = this.b;
                switch (b42) {
                    case 0:
                        zabVar.h(true);
                        break;
                    case 1:
                        zabVar.c();
                        break;
                    default:
                        zabVar.c.c(false);
                        break;
                }
            }
        });
        this.b.setVisibility(0);
        xg0Var.setVisibility(4);
        this.b.setHeader(this.d);
        i2.addView(this.d, x2f.c(52.0f, -1));
        i2.addView(frameLayout, x2f.c(-2.0f, -1));
        i2.addView(this.h, x2f.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
        if (this.s == 4) {
            frameLayout.setClipChildren(false);
            frameLayout.setClipToPadding(false);
            i2.setClipChildren(false);
            i2.setClipToPadding(false);
        }
        addView(i2);
    }

    public final ValueAnimator a(long j, boolean z) {
        Window window = this.a;
        if (window != null) {
            window.setFlags(16, 16);
        }
        xg0 xg0Var = this.b;
        xg0Var.K = false;
        xg0 xg0Var2 = this.c;
        xg0Var2.K = false;
        xg0Var.z0 = (byte) 2;
        xg0Var2.z0 = (byte) 1;
        final ycc yccVar = new ycc();
        gm1 gm1Var = xg0Var.h0;
        yccVar.b = gm1Var.l;
        yccVar.a = gm1Var.k;
        int binarySearch = Arrays.binarySearch(this.r.d.a, j);
        if (binarySearch < 0) {
            binarySearch = this.r.d.a.length - 1;
        }
        yccVar.c = this.r.d.b[binarySearch];
        xg0Var2.setVisibility(0);
        xg0Var2.A0 = yccVar;
        xg0Var.A0 = yccVar;
        long j2 = 0;
        long j3 = 2147483647L;
        for (int i = 0; i < this.r.d.d.size(); i++) {
            if (((zl1) this.r.d.d.get(i)).a[binarySearch] > j2) {
                j2 = ((zl1) this.r.d.d.get(i)).a[binarySearch];
            }
            if (((zl1) this.r.d.d.get(i)).a[binarySearch] < j3) {
                j3 = ((zl1) this.r.d.d.get(i)).a[binarySearch];
            }
        }
        float f = j3 + (j2 - j3);
        float f2 = xg0Var.x;
        final float f3 = (f - f2) / (xg0Var.w - f2);
        xg0Var.q(yccVar);
        xg0Var2.q(yccVar);
        float f4 = 1.0f;
        float f5 = 0.0f;
        if (!z) {
            f5 = 1.0f;
            f4 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f4);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: wab
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                zab zabVar = zab.this;
                xg0 xg0Var3 = zabVar.b;
                float f6 = xg0Var3.G0;
                gm1 gm1Var2 = xg0Var3.h0;
                float f7 = gm1Var2.l;
                float f8 = gm1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - xg0.l1;
                RectF rectF = xg0Var3.I0;
                float height = (rectF.height() * (1.0f - f3)) + rectF.top;
                ycc yccVar2 = yccVar;
                yccVar2.e = height;
                yccVar2.d = (xg0Var3.H0 * yccVar2.c) - f9;
                yccVar2.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                xg0 xg0Var4 = zabVar.c;
                xg0Var4.invalidate();
                xg0Var4.q(yccVar2);
                xg0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new sb4((byte) 1));
        return ofFloat;
    }

    public final void d() {
        am1 am1Var;
        ArrayList arrayList;
        int i;
        xg0 xg0Var = this.b;
        xg0Var.G();
        xg0Var.invalidate();
        xg0 xg0Var2 = this.c;
        xg0Var2.G();
        xg0Var2.invalidate();
        cm1 cm1Var = this.d;
        cm1Var.a();
        cm1Var.invalidate();
        bbb bbbVar = this.r;
        if (bbbVar != null && (am1Var = bbbVar.d) != null && (arrayList = am1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((zl1) this.r.d.d.get(i2)).g < 0 || !vxb.d1(((zl1) this.r.d.d.get(i2)).g)) {
                    double h = hp2.h(vxb.v0(null, vxb.X5, false));
                    bbb bbbVar2 = this.r;
                    i = h < 0.5d ? ((zl1) bbbVar2.d.d.get(i2)).i : ((zl1) bbbVar2.d.d.get(i2)).h;
                } else {
                    i = vxb.v0(null, ((zl1) this.r.d.d.get(i2)).g, false);
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    no4 no4Var = ((yab) arrayList2.get(i2)).a;
                    no4Var.getClass();
                    no4Var.r = vxb.v0(null, vxb.X5, false);
                    no4Var.w = -1;
                    no4Var.s = i;
                    no4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(vxb.v0(null, vxb.b6, false));
        this.f.setTextColor(vxb.v0(null, vxb.m5, false));
    }

    public final void e(bbb bbbVar, boolean z) {
        if (bbbVar != null) {
            String str = bbbVar.j;
            cm1 cm1Var = this.d;
            cm1Var.setTitle(str);
            boolean z2 = getContext().getResources().getConfiguration().orientation == 2;
            xg0 xg0Var = this.b;
            xg0Var.setLandscape(z2);
            ArrayList arrayList = xg0Var.d;
            gm1 gm1Var = xg0Var.h0;
            xg0 xg0Var2 = this.c;
            xg0Var2.setLandscape(z2);
            this.r = bbbVar;
            boolean z3 = bbbVar.l;
            ArrayList arrayList2 = this.n;
            e09 e09Var = this.h;
            RadialProgressView radialProgressView = this.e;
            TextView textView = this.f;
            if (z3 || bbbVar.a) {
                radialProgressView.setVisibility(8);
                String str2 = bbbVar.b;
                if (str2 != null) {
                    textView.setText(str2);
                    if (textView.getVisibility() == 8) {
                        textView.setAlpha(0.0f);
                        textView.animate().alpha(1.0f);
                    }
                    textView.setVisibility(0);
                }
                e09Var.removeAllViews();
                arrayList2.clear();
                xg0Var.D(null);
                return;
            }
            textView.setVisibility(8);
            d96 d96Var = xg0Var.u0;
            boolean z4 = bbbVar.n;
            d96Var.a = z4;
            cm1Var.c(!z4);
            if (bbbVar.d == null && bbbVar.f != null) {
                radialProgressView.setAlpha(1.0f);
                radialProgressView.setVisibility(0);
                b(bbbVar);
                xg0Var.D(null);
                return;
            }
            if (!z) {
                radialProgressView.setVisibility(8);
            }
            if (xg0Var.D(bbbVar.d) && bbbVar.h) {
                gm1Var.k = 0.0f;
                gm1Var.l = 1.0f;
                gm1Var.a.A(true, false, false);
            }
            cm1Var.setUseWeekInterval(bbbVar.o);
            xg0Var.u0.setUseWeek(bbbVar.o);
            d96 d96Var2 = xg0Var.u0;
            d96Var2.G = this.r.g != null || this.s == 4;
            xg0Var2.u0.G = false;
            d96Var2.setEnabled(d96Var2.G);
            d96 d96Var3 = xg0Var2.u0;
            d96Var3.setEnabled(d96Var3.G);
            int size = arrayList.size();
            e09Var.removeAllViews();
            arrayList2.clear();
            if (size > 1) {
                for (int i = 0; i < size; i++) {
                    cb6 cb6Var = (cb6) arrayList.get(i);
                    yab yabVar = new yab(this, i);
                    yabVar.b = cb6Var;
                    String str3 = cb6Var.a.d;
                    no4 no4Var = yabVar.a;
                    no4Var.setText(str3);
                    no4Var.a(cb6Var.n, false);
                    no4Var.setOnTouchListener(new jf9());
                    no4Var.setOnClickListener(new gy8(yabVar, cb6Var, (byte) 25));
                    no4Var.setOnLongClickListener(new v0(yabVar, cb6Var, (byte) 10));
                }
            }
            long j = this.r.c;
            if (j > 0) {
                xg0Var.t0 = Arrays.binarySearch(xg0Var.i0.a, j);
                xg0Var.v0 = true;
                xg0Var.u0.setVisibility(0);
                xg0Var.w0 = 1.0f;
                xg0Var.x((xg0Var.H0 * gm1Var.k) - xg0.l1);
                try {
                    xg0Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                g(true);
            } else {
                h(false);
                xg0Var.invalidate();
            }
            d();
            if (z) {
                xg0Var.z0 = (byte) 3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ycc yccVar = new ycc();
                xg0Var.A0 = yccVar;
                yccVar.f = 0.0f;
                ofFloat.addUpdateListener(new aaa(this, (byte) 20));
                ofFloat.addListener(new xab(this, (byte) 2));
                ofFloat.start();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(boolean z) {
        ArrayList arrayList;
        Object[] objArr;
        xg0 xg0Var = this.b;
        long selectedDate = xg0Var.getSelectedDate();
        am1 am1Var = this.r.e;
        xg0 xg0Var2 = this.c;
        if (!z || xg0Var2.getVisibility() != 0) {
            xg0Var2.J(am1Var, selectedDate);
        }
        xg0Var2.D(am1Var);
        ArrayList arrayList2 = xg0Var2.d;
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
                    if (i3 >= am1Var.d.size()) {
                        objArr = false;
                        break;
                    }
                    if (((zl1) am1Var.d.get(i3)).c.equals(((zl1) this.r.d.d.get(i)).c)) {
                        boolean z2 = ((yab) arrayList.get(i)).a.b;
                        ((cb6) arrayList2.get(i3)).n = z2;
                        ((cb6) arrayList2.get(i3)).o = z2 ? 1.0f : 0.0f;
                        ((yab) arrayList.get(i)).a.c = true;
                        ((yab) arrayList.get(i)).a.animate().alpha(1.0f).start();
                        if (z2) {
                            i2++;
                        }
                        objArr = true;
                    } else {
                        i3++;
                    }
                }
                if (objArr == false) {
                    ((yab) arrayList.get(i)).a.c = false;
                    ((yab) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((yab) arrayList.get(i4)).a.c = true;
                    ((yab) arrayList.get(i4)).a.animate().alpha(1.0f).start();
                }
                return;
            }
        }
        this.r.c = selectedDate;
        xg0Var.u0.setAlpha(0.0f);
        xg0Var.w0 = 0.0f;
        xg0Var.v0 = false;
        xg0Var.j1 = false;
        xg0Var2.G();
        cm1 cm1Var = this.d;
        if (!z) {
            xg0Var2.d();
            cm1Var.d(selectedDate, true);
        }
        xg0Var2.setHeader(cm1Var);
        xg0Var.setHeader(null);
        if (!z) {
            ValueAnimator a = a(selectedDate, true);
            a.addListener(new xab(this, objArr2 == true ? 1 : 0));
            a.start();
            return;
        }
        xg0Var.setVisibility(4);
        xg0Var2.setVisibility(0);
        xg0Var.z0 = (byte) 0;
        xg0Var2.z0 = (byte) 0;
        xg0Var.K = false;
        xg0Var2.K = true;
        cm1Var.d(selectedDate, false);
    }

    public final void h(boolean z) {
        am1 am1Var;
        bbb bbbVar = this.r;
        if (bbbVar == null || (am1Var = bbbVar.d) == null || am1Var.a == null) {
            return;
        }
        cm1 cm1Var = this.d;
        TextView textView = cm1Var.d;
        xg0 xg0Var = this.b;
        cm1Var.b(xg0Var.getStartDate(), xg0Var.getEndDate());
        TextView textView2 = cm1Var.a;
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
            textView.setPivotY(bm.M(40.0f));
            textView.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(200L).start();
        } else {
            textView2.setAlpha(1.0f);
            textView2.setScaleX(1.0f);
            textView2.setScaleY(1.0f);
            textView.setAlpha(0.0f);
        }
        xg0Var.u0.f.setAlpha(1.0f);
        xg0 xg0Var2 = this.c;
        xg0Var2.setHeader(null);
        long selectedDate = xg0Var.getSelectedDate();
        this.r.c = 0L;
        int i = 0;
        xg0Var.setVisibility(0);
        xg0Var2.d();
        xg0Var2.setHeader(null);
        xg0Var.setHeader(cm1Var);
        ArrayList arrayList = this.n;
        byte b = 1;
        if (z) {
            ValueAnimator a = a(selectedDate, false);
            a.addListener(new xab(this, b));
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                yab yabVar = (yab) obj;
                yabVar.a.animate().alpha(1.0f).start();
                yabVar.a.c = true;
            }
            a.start();
            return;
        }
        xg0Var2.setVisibility(4);
        xg0Var.K = true;
        xg0Var2.K = false;
        xg0Var.invalidate();
        Window window = this.a;
        if (window != null) {
            window.clearFlags(16);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            yab yabVar2 = (yab) obj2;
            yabVar2.a.setAlpha(1.0f);
            yabVar2.a.c = true;
        }
    }

    @Override // oxb
    public final void updateColors() {
        try {
            if (this.b == null || this.c == null || this.d == null || this.e == null || this.f == null) {
                return;
            }
            d();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(bbb bbbVar) {
    }

    public void c() {
    }

    public void f() {
    }
}
