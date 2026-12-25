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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract class xjb extends FrameLayout implements w6c {
    public final Window a;
    public final ji0 b;
    public final ji0 c;
    public final un1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final s79 h;
    public final ArrayList n;
    public zjb r;
    public final int s;

    public xjb(Context context, int i, ii0 ii0Var, z6c z6cVar) {
        super(context);
        ji0 ji0Var;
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
        LinearLayout j = hd9.j(context, 1);
        this.h = new s79(context, (byte) 11);
        un1 un1Var = new un1(getContext(), z6cVar);
        this.d = un1Var;
        dn9 dn9Var = new dn9();
        TextView textView = un1Var.d;
        textView.setOnTouchListener(dn9Var);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: tjb
            public final /* synthetic */ xjb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                xjb xjbVar = this.b;
                switch (b3) {
                    case 0:
                        xjbVar.h(true);
                        break;
                    case 1:
                        xjbVar.c();
                        break;
                    default:
                        xjbVar.c.c(false);
                        break;
                }
            }
        });
        final byte b3 = 2;
        if (i == 1) {
            this.b = new ow3(getContext(), z6cVar);
            ji0 ow3Var = new ow3(getContext(), z6cVar);
            this.c = ow3Var;
            ow3Var.x0.H = true;
            ji0Var = ow3Var;
        } else if (i == 2) {
            this.b = new r8b(getContext(), z6cVar);
            ji0 r8bVar = new r8b(getContext(), z6cVar);
            this.c = r8bVar;
            r8bVar.x0.H = true;
            ji0Var = r8bVar;
        } else if (i == 3) {
            gh0 gh0Var = new gh0(getContext(), null);
            gh0Var.A0 = true;
            gh0Var.B0 = true;
            this.b = gh0Var;
            ji0 uh6Var = new uh6(getContext(), null);
            this.c = uh6Var;
            uh6Var.x0.H = true;
            ji0Var = uh6Var;
        } else if (i == 4) {
            v8b v8bVar = new v8b(getContext());
            this.b = v8bVar;
            v8bVar.x0.I = true;
            rt8 rt8Var = new rt8(getContext());
            rt8Var.Q1 = -1;
            rt8Var.R1 = new RectF();
            rt8Var.T1 = cn.M(9.0f);
            rt8Var.U1 = cn.M(13.0f);
            rt8Var.V1 = new String[101];
            rt8Var.X1 = 1.0f;
            rt8Var.Y1 = 0;
            rt8Var.Z1 = -1;
            rt8Var.a2 = -1;
            for (int i2 = 1; i2 <= 100; i2++) {
                rt8Var.V1[i2] = bs1.o(i2, "%");
            }
            TextPaint textPaint = new TextPaint(1);
            rt8Var.S1 = textPaint;
            textPaint.setTextAlign(Paint.Align.CENTER);
            textPaint.setColor(-1);
            textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
            rt8Var.l1 = true;
            this.c = rt8Var;
            ji0Var = rt8Var;
        } else if (i != 5) {
            this.b = new uh6(getContext(), null);
            ji0 uh6Var2 = new uh6(getContext(), null);
            this.c = uh6Var2;
            uh6Var2.x0.H = true;
            ji0Var = uh6Var2;
        } else {
            this.b = new th6(getContext(), null);
            ji0 th6Var = new th6(getContext(), null);
            this.c = th6Var;
            th6Var.x0.H = true;
            ji0Var = th6Var;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        this.b.a = ii0Var;
        ji0Var.a = ii0Var;
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.e = radialProgressView;
        frameLayout.addView(this.b);
        frameLayout.addView(this.b.x0, -2, -2);
        frameLayout.addView(ji0Var);
        frameLayout.addView(ji0Var.x0, -2, -2);
        frameLayout.addView(radialProgressView, eff.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, eff.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        f8c.X(textView2, d7c.m5, z6cVar);
        this.b.setDateSelectionListener(new cka(this, (byte) 17));
        this.b.x0.d(false, false);
        this.b.x0.setOnTouchListener(new dn9());
        this.b.x0.setOnClickListener(new View.OnClickListener(this) { // from class: tjb
            public final /* synthetic */ xjb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                xjb xjbVar = this.b;
                switch (b32) {
                    case 0:
                        xjbVar.h(true);
                        break;
                    case 1:
                        xjbVar.c();
                        break;
                    default:
                        xjbVar.c.c(false);
                        break;
                }
            }
        });
        ji0Var.x0.setOnClickListener(new View.OnClickListener(this) { // from class: tjb
            public final /* synthetic */ xjb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                xjb xjbVar = this.b;
                switch (b32) {
                    case 0:
                        xjbVar.h(true);
                        break;
                    case 1:
                        xjbVar.c();
                        break;
                    default:
                        xjbVar.c.c(false);
                        break;
                }
            }
        });
        this.b.setVisibility(0);
        ji0Var.setVisibility(4);
        this.b.setHeader(this.d);
        j.addView(this.d, eff.c(52.0f, -1));
        j.addView(frameLayout, eff.c(-2.0f, -1));
        j.addView(this.h, eff.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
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
        ji0 ji0Var = this.b;
        ji0Var.N = false;
        ji0 ji0Var2 = this.c;
        ji0Var2.N = false;
        ji0Var.C0 = (byte) 2;
        ji0Var2.C0 = (byte) 1;
        final vmc vmcVar = new vmc();
        yn1 yn1Var = ji0Var.k0;
        vmcVar.b = yn1Var.l;
        vmcVar.a = yn1Var.k;
        int binarySearch = Arrays.binarySearch(this.r.d.a, j);
        if (binarySearch < 0) {
            binarySearch = this.r.d.a.length - 1;
        }
        vmcVar.c = this.r.d.b[binarySearch];
        ji0Var2.setVisibility(0);
        ji0Var2.D0 = vmcVar;
        ji0Var.D0 = vmcVar;
        long j2 = 0;
        long j3 = 2147483647L;
        for (int i = 0; i < this.r.d.d.size(); i++) {
            if (((rn1) this.r.d.d.get(i)).a[binarySearch] > j2) {
                j2 = ((rn1) this.r.d.d.get(i)).a[binarySearch];
            }
            if (((rn1) this.r.d.d.get(i)).a[binarySearch] < j3) {
                j3 = ((rn1) this.r.d.d.get(i)).a[binarySearch];
            }
        }
        float f = j3 + (j2 - j3);
        float f2 = ji0Var.x;
        final float f3 = (f - f2) / (ji0Var.w - f2);
        ji0Var.q(vmcVar);
        ji0Var2.q(vmcVar);
        float f4 = 1.0f;
        float f5 = 0.0f;
        if (!z) {
            f5 = 1.0f;
            f4 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f4);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ujb
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                xjb xjbVar = xjb.this;
                ji0 ji0Var3 = xjbVar.b;
                float f6 = ji0Var3.J0;
                yn1 yn1Var2 = ji0Var3.k0;
                float f7 = yn1Var2.l;
                float f8 = yn1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - ji0.o1;
                RectF rectF = ji0Var3.L0;
                float height = (rectF.height() * (1.0f - f3)) + rectF.top;
                vmc vmcVar2 = vmcVar;
                vmcVar2.e = height;
                vmcVar2.d = (ji0Var3.K0 * vmcVar2.c) - f9;
                vmcVar2.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ji0 ji0Var4 = xjbVar.c;
                ji0Var4.invalidate();
                ji0Var4.q(vmcVar2);
                ji0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new kg4((byte) 1));
        return ofFloat;
    }

    public final void d() {
        sn1 sn1Var;
        ArrayList arrayList;
        int i;
        ji0 ji0Var = this.b;
        ji0Var.G();
        ji0Var.invalidate();
        ji0 ji0Var2 = this.c;
        ji0Var2.G();
        ji0Var2.invalidate();
        un1 un1Var = this.d;
        un1Var.a();
        un1Var.invalidate();
        zjb zjbVar = this.r;
        if (zjbVar != null && (sn1Var = zjbVar.d) != null && (arrayList = sn1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((rn1) this.r.d.d.get(i2)).g < 0 || !d7c.e1(((rn1) this.r.d.d.get(i2)).g)) {
                    double h = mr2.h(d7c.v0(null, d7c.X5, false));
                    zjb zjbVar2 = this.r;
                    i = h < 0.5d ? ((rn1) zjbVar2.d.d.get(i2)).i : ((rn1) zjbVar2.d.d.get(i2)).h;
                } else {
                    i = d7c.v0(null, ((rn1) this.r.d.d.get(i2)).g, false);
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    mt4 mt4Var = ((wjb) arrayList2.get(i2)).a;
                    mt4Var.getClass();
                    mt4Var.r = d7c.v0(null, d7c.X5, false);
                    mt4Var.w = -1;
                    mt4Var.s = i;
                    mt4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(d7c.v0(null, d7c.b6, false));
        this.f.setTextColor(d7c.v0(null, d7c.m5, false));
    }

    public final void e(zjb zjbVar, boolean z) {
        if (zjbVar != null) {
            String str = zjbVar.j;
            un1 un1Var = this.d;
            un1Var.setTitle(str);
            boolean z2 = getContext().getResources().getConfiguration().orientation == 2;
            ji0 ji0Var = this.b;
            ji0Var.setLandscape(z2);
            ArrayList arrayList = ji0Var.d;
            yn1 yn1Var = ji0Var.k0;
            ji0 ji0Var2 = this.c;
            ji0Var2.setLandscape(z2);
            this.r = zjbVar;
            boolean z3 = zjbVar.l;
            ArrayList arrayList2 = this.n;
            s79 s79Var = this.h;
            RadialProgressView radialProgressView = this.e;
            TextView textView = this.f;
            if (z3 || zjbVar.a) {
                radialProgressView.setVisibility(8);
                String str2 = zjbVar.b;
                if (str2 != null) {
                    textView.setText(str2);
                    if (textView.getVisibility() == 8) {
                        textView.setAlpha(0.0f);
                        textView.animate().alpha(1.0f);
                    }
                    textView.setVisibility(0);
                }
                s79Var.removeAllViews();
                arrayList2.clear();
                ji0Var.D(null);
                return;
            }
            textView.setVisibility(8);
            sf6 sf6Var = ji0Var.x0;
            boolean z4 = zjbVar.n;
            sf6Var.a = z4;
            un1Var.c(!z4);
            if (zjbVar.d == null && zjbVar.f != null) {
                radialProgressView.setAlpha(1.0f);
                radialProgressView.setVisibility(0);
                b(zjbVar);
                ji0Var.D(null);
                return;
            }
            if (!z) {
                radialProgressView.setVisibility(8);
            }
            if (ji0Var.D(zjbVar.d) && zjbVar.h) {
                yn1Var.k = 0.0f;
                yn1Var.l = 1.0f;
                yn1Var.a.A(true, false, false);
            }
            un1Var.setUseWeekInterval(zjbVar.o);
            ji0Var.x0.setUseWeek(zjbVar.o);
            sf6 sf6Var2 = ji0Var.x0;
            sf6Var2.J = this.r.g != null || this.s == 4;
            ji0Var2.x0.J = false;
            sf6Var2.setEnabled(sf6Var2.J);
            sf6 sf6Var3 = ji0Var2.x0;
            sf6Var3.setEnabled(sf6Var3.J);
            int size = arrayList.size();
            s79Var.removeAllViews();
            arrayList2.clear();
            if (size > 1) {
                for (int i = 0; i < size; i++) {
                    sh6 sh6Var = (sh6) arrayList.get(i);
                    wjb wjbVar = new wjb(this, i);
                    wjbVar.b = sh6Var;
                    String str3 = sh6Var.a.d;
                    mt4 mt4Var = wjbVar.a;
                    mt4Var.setText(str3);
                    mt4Var.a(sh6Var.n, false);
                    mt4Var.setOnTouchListener(new dn9());
                    mt4Var.setOnClickListener(new t59(wjbVar, sh6Var, (byte) 25));
                    mt4Var.setOnLongClickListener(new u0(wjbVar, sh6Var, (byte) 10));
                }
            }
            long j = this.r.c;
            if (j > 0) {
                ji0Var.w0 = Arrays.binarySearch(ji0Var.l0.a, j);
                ji0Var.y0 = true;
                ji0Var.x0.setVisibility(0);
                ji0Var.z0 = 1.0f;
                ji0Var.x((ji0Var.K0 * yn1Var.k) - ji0.o1);
                try {
                    ji0Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                g(true);
            } else {
                h(false);
                ji0Var.invalidate();
            }
            d();
            if (z) {
                ji0Var.C0 = (byte) 3;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                vmc vmcVar = new vmc();
                ji0Var.D0 = vmcVar;
                vmcVar.f = 0.0f;
                ofFloat.addUpdateListener(new nfa(this, (byte) 23));
                ofFloat.addListener(new vjb(this, (byte) 2));
                ofFloat.start();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g(boolean z) {
        ArrayList arrayList;
        Object[] objArr;
        ji0 ji0Var = this.b;
        long selectedDate = ji0Var.getSelectedDate();
        sn1 sn1Var = this.r.e;
        ji0 ji0Var2 = this.c;
        if (!z || ji0Var2.getVisibility() != 0) {
            ji0Var2.J(sn1Var, selectedDate);
        }
        ji0Var2.D(sn1Var);
        ArrayList arrayList2 = ji0Var2.d;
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
                    if (i3 >= sn1Var.d.size()) {
                        objArr = false;
                        break;
                    }
                    if (((rn1) sn1Var.d.get(i3)).c.equals(((rn1) this.r.d.d.get(i)).c)) {
                        boolean z2 = ((wjb) arrayList.get(i)).a.b;
                        ((sh6) arrayList2.get(i3)).n = z2;
                        ((sh6) arrayList2.get(i3)).o = z2 ? 1.0f : 0.0f;
                        ((wjb) arrayList.get(i)).a.c = true;
                        ((wjb) arrayList.get(i)).a.animate().alpha(1.0f).start();
                        if (z2) {
                            i2++;
                        }
                        objArr = true;
                    } else {
                        i3++;
                    }
                }
                if (objArr == false) {
                    ((wjb) arrayList.get(i)).a.c = false;
                    ((wjb) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((wjb) arrayList.get(i4)).a.c = true;
                    ((wjb) arrayList.get(i4)).a.animate().alpha(1.0f).start();
                }
                return;
            }
        }
        this.r.c = selectedDate;
        ji0Var.x0.setAlpha(0.0f);
        ji0Var.z0 = 0.0f;
        ji0Var.y0 = false;
        ji0Var.m1 = false;
        ji0Var2.G();
        un1 un1Var = this.d;
        if (!z) {
            ji0Var2.d();
            un1Var.d(selectedDate, true);
        }
        ji0Var2.setHeader(un1Var);
        ji0Var.setHeader(null);
        if (!z) {
            ValueAnimator a = a(selectedDate, true);
            a.addListener(new vjb(this, objArr2 == true ? 1 : 0));
            a.start();
            return;
        }
        ji0Var.setVisibility(4);
        ji0Var2.setVisibility(0);
        ji0Var.C0 = (byte) 0;
        ji0Var2.C0 = (byte) 0;
        ji0Var.N = false;
        ji0Var2.N = true;
        un1Var.d(selectedDate, false);
    }

    public final void h(boolean z) {
        sn1 sn1Var;
        zjb zjbVar = this.r;
        if (zjbVar == null || (sn1Var = zjbVar.d) == null || sn1Var.a == null) {
            return;
        }
        un1 un1Var = this.d;
        TextView textView = un1Var.d;
        ji0 ji0Var = this.b;
        un1Var.b(ji0Var.getStartDate(), ji0Var.getEndDate());
        TextView textView2 = un1Var.a;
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
            textView.setPivotY(cn.M(40.0f));
            textView.animate().alpha(0.0f).scaleY(0.3f).scaleX(0.3f).setDuration(200L).start();
        } else {
            textView2.setAlpha(1.0f);
            textView2.setScaleX(1.0f);
            textView2.setScaleY(1.0f);
            textView.setAlpha(0.0f);
        }
        ji0Var.x0.f.setAlpha(1.0f);
        ji0 ji0Var2 = this.c;
        ji0Var2.setHeader(null);
        long selectedDate = ji0Var.getSelectedDate();
        this.r.c = 0L;
        int i = 0;
        ji0Var.setVisibility(0);
        ji0Var2.d();
        ji0Var2.setHeader(null);
        ji0Var.setHeader(un1Var);
        ArrayList arrayList = this.n;
        byte b = 1;
        if (z) {
            ValueAnimator a = a(selectedDate, false);
            a.addListener(new vjb(this, b));
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                wjb wjbVar = (wjb) obj;
                wjbVar.a.animate().alpha(1.0f).start();
                wjbVar.a.c = true;
            }
            a.start();
            return;
        }
        ji0Var2.setVisibility(4);
        ji0Var.N = true;
        ji0Var2.N = false;
        ji0Var.invalidate();
        Window window = this.a;
        if (window != null) {
            window.clearFlags(16);
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            wjb wjbVar2 = (wjb) obj2;
            wjbVar2.a.setAlpha(1.0f);
            wjbVar2.a.c = true;
        }
    }

    @Override // w6c
    public final void updateColors() {
        try {
            if (this.b == null || this.c == null || this.d == null || this.e == null || this.f == null) {
                return;
            }
            d();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public void c() {
    }

    public void f() {
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(zjb zjbVar) {
    }
}
