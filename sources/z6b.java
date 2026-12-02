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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public abstract class z6b extends FrameLayout implements ptb {
    public final Window a;
    public final mg0 b;
    public final mg0 c;
    public final rl1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final sw8 h;
    public final ArrayList n;
    public b7b r;
    public final int s;

    public z6b(Context context, int i, lg0 lg0Var, stb stbVar) {
        super(context);
        mg0 mg0Var;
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
        LinearLayout j = dn9.j(context, 1);
        this.h = new sw8(context, (byte) 12);
        rl1 rl1Var = new rl1(getContext(), stbVar);
        this.d = rl1Var;
        vb9 vb9Var = new vb9();
        TextView textView = rl1Var.d;
        textView.setOnTouchListener(vb9Var);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: v6b
            public final /* synthetic */ z6b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                z6b z6bVar = this.b;
                switch (b3) {
                    case 0:
                        z6bVar.h(true);
                        break;
                    case 1:
                        z6bVar.c();
                        break;
                    default:
                        z6bVar.c.c(false);
                        break;
                }
            }
        });
        final byte b3 = 2;
        if (i == 1) {
            this.b = new ur3(getContext(), stbVar);
            mg0 ur3Var = new ur3(getContext(), stbVar);
            this.c = ur3Var;
            ur3Var.u0.E = true;
            mg0Var = ur3Var;
        } else if (i == 2) {
            this.b = new xva(getContext(), stbVar);
            mg0 xvaVar = new xva(getContext(), stbVar);
            this.c = xvaVar;
            xvaVar.u0.E = true;
            mg0Var = xvaVar;
        } else if (i == 3) {
            if0 if0Var = new if0(getContext(), null);
            if0Var.x0 = true;
            if0Var.y0 = true;
            this.b = if0Var;
            mg0 o86Var = new o86(getContext(), null);
            this.c = o86Var;
            o86Var.u0.E = true;
            mg0Var = o86Var;
        } else if (i == 4) {
            bwa bwaVar = new bwa(getContext());
            this.b = bwaVar;
            bwaVar.u0.F = true;
            wi8 wi8Var = new wi8(getContext());
            wi8Var.N1 = -1;
            wi8Var.O1 = new RectF();
            wi8Var.Q1 = ol.M(9.0f);
            wi8Var.R1 = ol.M(13.0f);
            wi8Var.S1 = new String[101];
            wi8Var.U1 = 1.0f;
            wi8Var.V1 = 0;
            wi8Var.W1 = -1;
            wi8Var.X1 = -1;
            for (int i2 = 1; i2 <= 100; i2++) {
                wi8Var.S1[i2] = cq1.n(i2, "%");
            }
            TextPaint textPaint = new TextPaint(1);
            wi8Var.P1 = textPaint;
            textPaint.setTextAlign(Paint.Align.CENTER);
            textPaint.setColor(-1);
            textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
            wi8Var.i1 = true;
            this.c = wi8Var;
            mg0Var = wi8Var;
        } else if (i != 5) {
            this.b = new o86(getContext(), null);
            mg0 o86Var2 = new o86(getContext(), null);
            this.c = o86Var2;
            o86Var2.u0.E = true;
            mg0Var = o86Var2;
        } else {
            this.b = new n86(getContext(), null);
            mg0 n86Var = new n86(getContext(), null);
            this.c = n86Var;
            n86Var.u0.E = true;
            mg0Var = n86Var;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.b.a = lg0Var;
        mg0Var.a = lg0Var;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.e = radialProgressView;
        frameLayout.addView(this.b);
        frameLayout.addView(this.b.u0, -2, -2);
        frameLayout.addView(mg0Var);
        frameLayout.addView(mg0Var.u0, -2, -2);
        frameLayout.addView(radialProgressView, tye.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, tye.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        vub.X(textView2, xtb.s5, stbVar);
        this.b.setDateSelectionListener(new xoa(this, (byte) 11));
        this.b.u0.d(false, false);
        this.b.u0.setOnTouchListener(new vb9());
        this.b.u0.setOnClickListener(new View.OnClickListener(this) { // from class: v6b
            public final /* synthetic */ z6b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                z6b z6bVar = this.b;
                switch (b32) {
                    case 0:
                        z6bVar.h(true);
                        break;
                    case 1:
                        z6bVar.c();
                        break;
                    default:
                        z6bVar.c.c(false);
                        break;
                }
            }
        });
        mg0Var.u0.setOnClickListener(new View.OnClickListener(this) { // from class: v6b
            public final /* synthetic */ z6b b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                z6b z6bVar = this.b;
                switch (b32) {
                    case 0:
                        z6bVar.h(true);
                        break;
                    case 1:
                        z6bVar.c();
                        break;
                    default:
                        z6bVar.c.c(false);
                        break;
                }
            }
        });
        this.b.setVisibility(0);
        mg0Var.setVisibility(4);
        this.b.setHeader(this.d);
        j.addView(this.d, tye.c(52.0f, -1));
        j.addView(frameLayout, tye.c(-2.0f, -1));
        j.addView(this.h, tye.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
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
        mg0 mg0Var = this.b;
        mg0Var.K = false;
        mg0 mg0Var2 = this.c;
        mg0Var2.K = false;
        mg0Var.z0 = (byte) 2;
        mg0Var2.z0 = (byte) 1;
        final x8c x8cVar = new x8c();
        vl1 vl1Var = mg0Var.h0;
        x8cVar.b = vl1Var.l;
        x8cVar.a = vl1Var.k;
        int binarySearch = Arrays.binarySearch(this.r.d.a, j);
        if (binarySearch < 0) {
            binarySearch = this.r.d.a.length - 1;
        }
        x8cVar.c = this.r.d.b[binarySearch];
        mg0Var2.setVisibility(0);
        mg0Var2.A0 = x8cVar;
        mg0Var.A0 = x8cVar;
        long j2 = 0;
        long j3 = 2147483647L;
        for (int i = 0; i < this.r.d.d.size(); i++) {
            if (((ol1) this.r.d.d.get(i)).a[binarySearch] > j2) {
                j2 = ((ol1) this.r.d.d.get(i)).a[binarySearch];
            }
            if (((ol1) this.r.d.d.get(i)).a[binarySearch] < j3) {
                j3 = ((ol1) this.r.d.d.get(i)).a[binarySearch];
            }
        }
        float f = j3 + (j2 - j3);
        float f2 = mg0Var.x;
        final float f3 = (f - f2) / (mg0Var.w - f2);
        mg0Var.q(x8cVar);
        mg0Var2.q(x8cVar);
        float f4 = 1.0f;
        float f5 = 0.0f;
        if (!z) {
            f5 = 1.0f;
            f4 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f4);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: w6b
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                z6b z6bVar = z6b.this;
                mg0 mg0Var3 = z6bVar.b;
                float f6 = mg0Var3.G0;
                vl1 vl1Var2 = mg0Var3.h0;
                float f7 = vl1Var2.l;
                float f8 = vl1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - mg0.l1;
                RectF rectF = mg0Var3.I0;
                float height = (rectF.height() * (1.0f - f3)) + rectF.top;
                x8c x8cVar2 = x8cVar;
                x8cVar2.e = height;
                x8cVar2.d = (mg0Var3.H0 * x8cVar2.c) - f9;
                x8cVar2.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                mg0 mg0Var4 = z6bVar.c;
                mg0Var4.invalidate();
                mg0Var4.q(x8cVar2);
                mg0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new ya4((byte) 1));
        return ofFloat;
    }

    public final void d() {
        pl1 pl1Var;
        ArrayList arrayList;
        int i;
        mg0 mg0Var = this.b;
        mg0Var.G();
        mg0Var.invalidate();
        mg0 mg0Var2 = this.c;
        mg0Var2.G();
        mg0Var2.invalidate();
        rl1 rl1Var = this.d;
        rl1Var.a();
        rl1Var.invalidate();
        b7b b7bVar = this.r;
        if (b7bVar != null && (pl1Var = b7bVar.d) != null && (arrayList = pl1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((ol1) this.r.d.d.get(i2)).g < 0 || !xtb.d1(((ol1) this.r.d.d.get(i2)).g)) {
                    double h = lo2.h(xtb.w0(null, xtb.d6, false));
                    b7b b7bVar2 = this.r;
                    i = h < 0.5d ? ((ol1) b7bVar2.d.d.get(i2)).i : ((ol1) b7bVar2.d.d.get(i2)).h;
                } else {
                    i = xtb.w0(null, ((ol1) this.r.d.d.get(i2)).g, false);
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    kn4 kn4Var = ((y6b) arrayList2.get(i2)).a;
                    kn4Var.getClass();
                    kn4Var.r = xtb.w0(null, xtb.d6, false);
                    kn4Var.w = -1;
                    kn4Var.s = i;
                    kn4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(xtb.w0(null, xtb.h6, false));
        this.f.setTextColor(xtb.w0(null, xtb.s5, false));
    }

    public final void e(b7b b7bVar, boolean z) {
        if (b7bVar != null) {
            String str = b7bVar.j;
            rl1 rl1Var = this.d;
            rl1Var.setTitle(str);
            boolean z2 = getContext().getResources().getConfiguration().orientation == 2;
            mg0 mg0Var = this.b;
            mg0Var.setLandscape(z2);
            ArrayList arrayList = mg0Var.d;
            vl1 vl1Var = mg0Var.h0;
            mg0 mg0Var2 = this.c;
            mg0Var2.setLandscape(z2);
            this.r = b7bVar;
            boolean z3 = b7bVar.l;
            ArrayList arrayList2 = this.n;
            sw8 sw8Var = this.h;
            RadialProgressView radialProgressView = this.e;
            byte b = 8;
            TextView textView = this.f;
            if (z3 || b7bVar.a) {
                radialProgressView.setVisibility(8);
                String str2 = b7bVar.b;
                if (str2 != null) {
                    textView.setText(str2);
                    if (textView.getVisibility() == 8) {
                        textView.setAlpha(0.0f);
                        textView.animate().alpha(1.0f);
                    }
                    textView.setVisibility(0);
                }
                sw8Var.removeAllViews();
                arrayList2.clear();
                mg0Var.D(null);
                return;
            }
            textView.setVisibility(8);
            n66 n66Var = mg0Var.u0;
            boolean z4 = b7bVar.n;
            n66Var.a = z4;
            rl1Var.c(!z4);
            if (b7bVar.d == null && b7bVar.f != null) {
                radialProgressView.setAlpha(1.0f);
                radialProgressView.setVisibility(0);
                b(b7bVar);
                mg0Var.D(null);
                return;
            }
            if (!z) {
                radialProgressView.setVisibility(8);
            }
            if (mg0Var.D(b7bVar.d) && b7bVar.h) {
                vl1Var.k = 0.0f;
                vl1Var.l = 1.0f;
                vl1Var.a.A(true, false, false);
            }
            rl1Var.setUseWeekInterval(b7bVar.o);
            mg0Var.u0.setUseWeek(b7bVar.o);
            n66 n66Var2 = mg0Var.u0;
            n66Var2.G = this.r.g != null || this.s == 4;
            mg0Var2.u0.G = false;
            n66Var2.setEnabled(n66Var2.G);
            n66 n66Var3 = mg0Var2.u0;
            n66Var3.setEnabled(n66Var3.G);
            int size = arrayList.size();
            sw8Var.removeAllViews();
            arrayList2.clear();
            if (size > 1) {
                for (int i = 0; i < size; i++) {
                    m86 m86Var = (m86) arrayList.get(i);
                    y6b y6bVar = new y6b(this, i);
                    y6bVar.b = m86Var;
                    String str3 = m86Var.a.d;
                    kn4 kn4Var = y6bVar.a;
                    kn4Var.setText(str3);
                    kn4Var.a(m86Var.n, false);
                    kn4Var.setOnTouchListener(new vb9());
                    kn4Var.setOnClickListener(new w29(y6bVar, m86Var, (byte) 24));
                    kn4Var.setOnLongClickListener(new v0(y6bVar, m86Var, b));
                }
            }
            long j = this.r.c;
            if (j > 0) {
                mg0Var.t0 = Arrays.binarySearch(mg0Var.i0.a, j);
                mg0Var.v0 = true;
                mg0Var.u0.setVisibility(0);
                mg0Var.w0 = 1.0f;
                mg0Var.x((mg0Var.H0 * vl1Var.k) - mg0.l1);
                try {
                    mg0Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                g(true);
            } else {
                h(false);
                mg0Var.invalidate();
            }
            d();
            if (z) {
                mg0Var.z0 = (byte) 3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                x8c x8cVar = new x8c();
                mg0Var.A0 = x8cVar;
                x8cVar.f = 0.0f;
                ofFloat.addUpdateListener(new dja(this, (byte) 13));
                ofFloat.addListener(new x6b(this, (byte) 2));
                ofFloat.start();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(boolean z) {
        ArrayList arrayList;
        Object[] objArr;
        mg0 mg0Var = this.b;
        long selectedDate = mg0Var.getSelectedDate();
        pl1 pl1Var = this.r.e;
        mg0 mg0Var2 = this.c;
        if (!z || mg0Var2.getVisibility() != 0) {
            mg0Var2.J(pl1Var, selectedDate);
        }
        mg0Var2.D(pl1Var);
        ArrayList arrayList2 = mg0Var2.d;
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
                    if (i3 >= pl1Var.d.size()) {
                        objArr = false;
                        break;
                    }
                    if (((ol1) pl1Var.d.get(i3)).c.equals(((ol1) this.r.d.d.get(i)).c)) {
                        boolean z2 = ((y6b) arrayList.get(i)).a.b;
                        ((m86) arrayList2.get(i3)).n = z2;
                        ((m86) arrayList2.get(i3)).o = z2 ? 1.0f : 0.0f;
                        ((y6b) arrayList.get(i)).a.c = true;
                        ((y6b) arrayList.get(i)).a.animate().alpha(1.0f).start();
                        if (z2) {
                            i2++;
                        }
                        objArr = true;
                    } else {
                        i3++;
                    }
                }
                if (objArr == false) {
                    ((y6b) arrayList.get(i)).a.c = false;
                    ((y6b) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((y6b) arrayList.get(i4)).a.c = true;
                    ((y6b) arrayList.get(i4)).a.animate().alpha(1.0f).start();
                }
                return;
            }
        }
        this.r.c = selectedDate;
        mg0Var.u0.setAlpha(0.0f);
        mg0Var.w0 = 0.0f;
        mg0Var.v0 = false;
        mg0Var.j1 = false;
        mg0Var2.G();
        rl1 rl1Var = this.d;
        if (!z) {
            mg0Var2.d();
            rl1Var.d(selectedDate, true);
        }
        mg0Var2.setHeader(rl1Var);
        mg0Var.setHeader(null);
        if (!z) {
            ValueAnimator a = a(selectedDate, true);
            a.addListener(new x6b(this, objArr2 == true ? 1 : 0));
            a.start();
            return;
        }
        mg0Var.setVisibility(4);
        mg0Var2.setVisibility(0);
        mg0Var.z0 = (byte) 0;
        mg0Var2.z0 = (byte) 0;
        mg0Var.K = false;
        mg0Var2.K = true;
        rl1Var.d(selectedDate, false);
    }

    public final void h(boolean z) {
        pl1 pl1Var;
        b7b b7bVar = this.r;
        if (b7bVar == null || (pl1Var = b7bVar.d) == null || pl1Var.a == null) {
            return;
        }
        rl1 rl1Var = this.d;
        TextView textView = rl1Var.d;
        mg0 mg0Var = this.b;
        rl1Var.b(mg0Var.getStartDate(), mg0Var.getEndDate());
        TextView textView2 = rl1Var.a;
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
            textView.setPivotY(ol.M(40.0f));
            textView.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(200L).start();
        } else {
            textView2.setAlpha(1.0f);
            textView2.setScaleX(1.0f);
            textView2.setScaleY(1.0f);
            textView.setAlpha(0.0f);
        }
        mg0Var.u0.f.setAlpha(1.0f);
        mg0 mg0Var2 = this.c;
        mg0Var2.setHeader(null);
        long selectedDate = mg0Var.getSelectedDate();
        this.r.c = 0L;
        int i = 0;
        mg0Var.setVisibility(0);
        mg0Var2.d();
        mg0Var2.setHeader(null);
        mg0Var.setHeader(rl1Var);
        ArrayList arrayList = this.n;
        byte b = 1;
        if (z) {
            ValueAnimator a = a(selectedDate, false);
            a.addListener(new x6b(this, b));
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                y6b y6bVar = (y6b) obj;
                y6bVar.a.animate().alpha(1.0f).start();
                y6bVar.a.c = true;
            }
            a.start();
            return;
        }
        mg0Var2.setVisibility(4);
        mg0Var.K = true;
        mg0Var2.K = false;
        mg0Var.invalidate();
        Window window = this.a;
        if (window != null) {
            window.clearFlags(16);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            y6b y6bVar2 = (y6b) obj2;
            y6bVar2.a.setAlpha(1.0f);
            y6bVar2.a.c = true;
        }
    }

    @Override // ptb
    public final void updateColors() {
        try {
            if (this.b == null || this.c == null || this.d == null || this.e == null || this.f == null) {
                return;
            }
            d();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(b7b b7bVar) {
    }

    public void c() {
    }

    public void f() {
    }
}
