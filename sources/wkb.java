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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class wkb extends FrameLayout implements e8c {
    public final Window a;
    public final ji0 b;
    public final ji0 c;
    public final wn1 d;
    public final RadialProgressView e;
    public final TextView f;
    public final p89 h;
    public final ArrayList n;
    public ykb r;
    public final int s;

    public wkb(Context context, int i, ii0 ii0Var, h8c h8cVar) {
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
        LinearLayout j = dg9.j(context, 1);
        this.h = new p89(context, (byte) 11);
        wn1 wn1Var = new wn1(getContext(), h8cVar);
        this.d = wn1Var;
        do9 do9Var = new do9();
        TextView textView = wn1Var.d;
        textView.setOnTouchListener(do9Var);
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: skb
            public final /* synthetic */ wkb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                wkb wkbVar = this.b;
                switch (b3) {
                    case 0:
                        wkbVar.h(true);
                        break;
                    case 1:
                        wkbVar.c();
                        break;
                    default:
                        wkbVar.c.c(false);
                        break;
                }
            }
        });
        final byte b3 = 2;
        if (i == 1) {
            this.b = new qw3(getContext(), h8cVar);
            ji0 qw3Var = new qw3(getContext(), h8cVar);
            this.c = qw3Var;
            qw3Var.x0.H = true;
            ji0Var = qw3Var;
        } else if (i == 2) {
            this.b = new q9b(getContext(), h8cVar);
            ji0 q9bVar = new q9b(getContext(), h8cVar);
            this.c = q9bVar;
            q9bVar.x0.H = true;
            ji0Var = q9bVar;
        } else if (i == 3) {
            gh0 gh0Var = new gh0(getContext(), null);
            gh0Var.A0 = true;
            gh0Var.B0 = true;
            this.b = gh0Var;
            ji0 wh6Var = new wh6(getContext(), null);
            this.c = wh6Var;
            wh6Var.x0.H = true;
            ji0Var = wh6Var;
        } else if (i == 4) {
            u9b u9bVar = new u9b(getContext());
            this.b = u9bVar;
            u9bVar.x0.I = true;
            ru8 ru8Var = new ru8(getContext());
            ru8Var.Q1 = -1;
            ru8Var.R1 = new RectF();
            ru8Var.T1 = cn.M(9.0f);
            ru8Var.U1 = cn.M(13.0f);
            ru8Var.V1 = new String[101];
            ru8Var.X1 = 1.0f;
            ru8Var.Y1 = 0;
            ru8Var.Z1 = -1;
            ru8Var.a2 = -1;
            for (int i2 = 1; i2 <= 100; i2++) {
                ru8Var.V1[i2] = ds1.o(i2, "%");
            }
            TextPaint textPaint = new TextPaint(1);
            ru8Var.S1 = textPaint;
            textPaint.setTextAlign(Paint.Align.CENTER);
            textPaint.setColor(-1);
            textPaint.setTypeface(Typeface.create("sans-serif-medium", 0));
            ru8Var.l1 = true;
            this.c = ru8Var;
            ji0Var = ru8Var;
        } else if (i != 5) {
            this.b = new wh6(getContext(), null);
            ji0 wh6Var2 = new wh6(getContext(), null);
            this.c = wh6Var2;
            wh6Var2.x0.H = true;
            ji0Var = wh6Var2;
        } else {
            this.b = new vh6(getContext(), null);
            ji0 vh6Var = new vh6(getContext(), null);
            this.c = vh6Var;
            vh6Var.x0.H = true;
            ji0Var = vh6Var;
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
        frameLayout.addView(radialProgressView, mgf.d(44, 44.0f, 17, 0.0f, 0.0f, 0.0f, 60.0f));
        TextView textView2 = new TextView(context);
        this.f = textView2;
        textView2.setTextSize(1, 15.0f);
        frameLayout.addView(textView2, mgf.d(-2, -2.0f, 17, 0.0f, 0.0f, 0.0f, 30.0f));
        radialProgressView.setVisibility(8);
        n9c.X(textView2, l8c.m5, h8cVar);
        this.b.setDateSelectionListener(new wka(this, (byte) 18));
        this.b.x0.d(false, false);
        this.b.x0.setOnTouchListener(new do9());
        this.b.x0.setOnClickListener(new View.OnClickListener(this) { // from class: skb
            public final /* synthetic */ wkb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b2;
                wkb wkbVar = this.b;
                switch (b32) {
                    case 0:
                        wkbVar.h(true);
                        break;
                    case 1:
                        wkbVar.c();
                        break;
                    default:
                        wkbVar.c.c(false);
                        break;
                }
            }
        });
        ji0Var.x0.setOnClickListener(new View.OnClickListener(this) { // from class: skb
            public final /* synthetic */ wkb b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                wkb wkbVar = this.b;
                switch (b32) {
                    case 0:
                        wkbVar.h(true);
                        break;
                    case 1:
                        wkbVar.c();
                        break;
                    default:
                        wkbVar.c.c(false);
                        break;
                }
            }
        });
        this.b.setVisibility(0);
        ji0Var.setVisibility(4);
        this.b.setHeader(this.d);
        j.addView(this.d, mgf.c(52.0f, -1));
        j.addView(frameLayout, mgf.c(-2.0f, -1));
        j.addView(this.h, mgf.d(-1, -2.0f, 7, 10.0f, 0.0f, 10.0f, 0.0f));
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
        final doc docVar = new doc();
        ao1 ao1Var = ji0Var.k0;
        docVar.b = ao1Var.l;
        docVar.a = ao1Var.k;
        int binarySearch = Arrays.binarySearch(this.r.d.a, j);
        if (binarySearch < 0) {
            binarySearch = this.r.d.a.length - 1;
        }
        docVar.c = this.r.d.b[binarySearch];
        ji0Var2.setVisibility(0);
        ji0Var2.D0 = docVar;
        ji0Var.D0 = docVar;
        long j2 = 0;
        long j3 = 2147483647L;
        for (int i = 0; i < this.r.d.d.size(); i++) {
            if (((tn1) this.r.d.d.get(i)).a[binarySearch] > j2) {
                j2 = ((tn1) this.r.d.d.get(i)).a[binarySearch];
            }
            if (((tn1) this.r.d.d.get(i)).a[binarySearch] < j3) {
                j3 = ((tn1) this.r.d.d.get(i)).a[binarySearch];
            }
        }
        float f = j3 + (j2 - j3);
        float f2 = ji0Var.x;
        final float f3 = (f - f2) / (ji0Var.w - f2);
        ji0Var.q(docVar);
        ji0Var2.q(docVar);
        float f4 = 1.0f;
        float f5 = 0.0f;
        if (!z) {
            f5 = 1.0f;
            f4 = 0.0f;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(f5, f4);
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: tkb
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                wkb wkbVar = wkb.this;
                ji0 ji0Var3 = wkbVar.b;
                float f6 = ji0Var3.J0;
                ao1 ao1Var2 = ji0Var3.k0;
                float f7 = ao1Var2.l;
                float f8 = ao1Var2.k;
                float f9 = ((f6 / (f7 - f8)) * f8) - ji0.o1;
                RectF rectF = ji0Var3.L0;
                float height = (rectF.height() * (1.0f - f3)) + rectF.top;
                doc docVar2 = docVar;
                docVar2.e = height;
                docVar2.d = (ji0Var3.K0 * docVar2.c) - f9;
                docVar2.f = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                ji0 ji0Var4 = wkbVar.c;
                ji0Var4.invalidate();
                ji0Var4.q(docVar2);
                ji0Var3.invalidate();
            }
        });
        ofFloat.setDuration(400L);
        ofFloat.setInterpolator(new mg4((byte) 1));
        return ofFloat;
    }

    public final void d() {
        un1 un1Var;
        ArrayList arrayList;
        int i;
        ji0 ji0Var = this.b;
        ji0Var.G();
        ji0Var.invalidate();
        ji0 ji0Var2 = this.c;
        ji0Var2.G();
        ji0Var2.invalidate();
        wn1 wn1Var = this.d;
        wn1Var.a();
        wn1Var.invalidate();
        ykb ykbVar = this.r;
        if (ykbVar != null && (un1Var = ykbVar.d) != null && (arrayList = un1Var.d) != null && arrayList.size() > 1) {
            for (int i2 = 0; i2 < this.r.d.d.size(); i2++) {
                if (((tn1) this.r.d.d.get(i2)).g < 0 || !l8c.e1(((tn1) this.r.d.d.get(i2)).g)) {
                    double h = or2.h(l8c.v0(null, l8c.X5, false));
                    ykb ykbVar2 = this.r;
                    i = h < 0.5d ? ((tn1) ykbVar2.d.d.get(i2)).i : ((tn1) ykbVar2.d.d.get(i2)).h;
                } else {
                    i = l8c.v0(null, ((tn1) this.r.d.d.get(i2)).g, false);
                }
                ArrayList arrayList2 = this.n;
                if (i2 < arrayList2.size()) {
                    ot4 ot4Var = ((vkb) arrayList2.get(i2)).a;
                    ot4Var.getClass();
                    ot4Var.r = l8c.v0(null, l8c.X5, false);
                    ot4Var.w = -1;
                    ot4Var.s = i;
                    ot4Var.invalidate();
                }
            }
        }
        this.e.setProgressColor(l8c.v0(null, l8c.b6, false));
        this.f.setTextColor(l8c.v0(null, l8c.m5, false));
    }

    public final void e(ykb ykbVar, boolean z) {
        if (ykbVar != null) {
            String str = ykbVar.j;
            wn1 wn1Var = this.d;
            wn1Var.setTitle(str);
            boolean z2 = getContext().getResources().getConfiguration().orientation == 2;
            ji0 ji0Var = this.b;
            ji0Var.setLandscape(z2);
            ArrayList arrayList = ji0Var.d;
            ao1 ao1Var = ji0Var.k0;
            ji0 ji0Var2 = this.c;
            ji0Var2.setLandscape(z2);
            this.r = ykbVar;
            boolean z3 = ykbVar.l;
            ArrayList arrayList2 = this.n;
            p89 p89Var = this.h;
            RadialProgressView radialProgressView = this.e;
            TextView textView = this.f;
            if (z3 || ykbVar.a) {
                radialProgressView.setVisibility(8);
                String str2 = ykbVar.b;
                if (str2 != null) {
                    textView.setText(str2);
                    if (textView.getVisibility() == 8) {
                        textView.setAlpha(0.0f);
                        textView.animate().alpha(1.0f);
                    }
                    textView.setVisibility(0);
                }
                p89Var.removeAllViews();
                arrayList2.clear();
                ji0Var.D(null);
                return;
            }
            textView.setVisibility(8);
            vf6 vf6Var = ji0Var.x0;
            boolean z4 = ykbVar.n;
            vf6Var.a = z4;
            wn1Var.c(!z4);
            if (ykbVar.d == null && ykbVar.f != null) {
                radialProgressView.setAlpha(1.0f);
                radialProgressView.setVisibility(0);
                b(ykbVar);
                ji0Var.D(null);
                return;
            }
            if (!z) {
                radialProgressView.setVisibility(8);
            }
            if (ji0Var.D(ykbVar.d) && ykbVar.h) {
                ao1Var.k = 0.0f;
                ao1Var.l = 1.0f;
                ao1Var.a.A(true, false, false);
            }
            wn1Var.setUseWeekInterval(ykbVar.o);
            ji0Var.x0.setUseWeek(ykbVar.o);
            vf6 vf6Var2 = ji0Var.x0;
            vf6Var2.J = this.r.g != null || this.s == 4;
            ji0Var2.x0.J = false;
            vf6Var2.setEnabled(vf6Var2.J);
            vf6 vf6Var3 = ji0Var2.x0;
            vf6Var3.setEnabled(vf6Var3.J);
            int size = arrayList.size();
            p89Var.removeAllViews();
            arrayList2.clear();
            if (size > 1) {
                for (int i = 0; i < size; i++) {
                    uh6 uh6Var = (uh6) arrayList.get(i);
                    vkb vkbVar = new vkb(this, i);
                    vkbVar.b = uh6Var;
                    String str3 = uh6Var.a.d;
                    ot4 ot4Var = vkbVar.a;
                    ot4Var.setText(str3);
                    ot4Var.a(uh6Var.n, false);
                    ot4Var.setOnTouchListener(new do9());
                    ot4Var.setOnClickListener(new s69(vkbVar, uh6Var, (byte) 25));
                    ot4Var.setOnLongClickListener(new u0(vkbVar, uh6Var, (byte) 10));
                }
            }
            long j = this.r.c;
            if (j > 0) {
                ji0Var.w0 = Arrays.binarySearch(ji0Var.l0.a, j);
                ji0Var.y0 = true;
                ji0Var.x0.setVisibility(0);
                ji0Var.z0 = 1.0f;
                ji0Var.x((ji0Var.K0 * ao1Var.k) - ji0.o1);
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
                doc docVar = new doc();
                ji0Var.D0 = docVar;
                docVar.f = 0.0f;
                ofFloat.addUpdateListener(new mia(this, (byte) 22));
                ofFloat.addListener(new ukb(this, (byte) 2));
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
        un1 un1Var = this.r.e;
        ji0 ji0Var2 = this.c;
        if (!z || ji0Var2.getVisibility() != 0) {
            ji0Var2.J(un1Var, selectedDate);
        }
        ji0Var2.D(un1Var);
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
                    if (i3 >= un1Var.d.size()) {
                        objArr = false;
                        break;
                    }
                    if (((tn1) un1Var.d.get(i3)).c.equals(((tn1) this.r.d.d.get(i)).c)) {
                        boolean z2 = ((vkb) arrayList.get(i)).a.b;
                        ((uh6) arrayList2.get(i3)).n = z2;
                        ((uh6) arrayList2.get(i3)).o = z2 ? 1.0f : 0.0f;
                        ((vkb) arrayList.get(i)).a.c = true;
                        ((vkb) arrayList.get(i)).a.animate().alpha(1.0f).start();
                        if (z2) {
                            i2++;
                        }
                        objArr = true;
                    } else {
                        i3++;
                    }
                }
                if (objArr == false) {
                    ((vkb) arrayList.get(i)).a.c = false;
                    ((vkb) arrayList.get(i)).a.animate().alpha(0.0f).start();
                }
                i++;
            }
            if (i2 == 0) {
                for (int i4 = 0; i4 < this.r.d.d.size(); i4++) {
                    ((vkb) arrayList.get(i4)).a.c = true;
                    ((vkb) arrayList.get(i4)).a.animate().alpha(1.0f).start();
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
        wn1 wn1Var = this.d;
        if (!z) {
            ji0Var2.d();
            wn1Var.d(selectedDate, true);
        }
        ji0Var2.setHeader(wn1Var);
        ji0Var.setHeader(null);
        if (!z) {
            ValueAnimator a = a(selectedDate, true);
            a.addListener(new ukb(this, objArr2 == true ? 1 : 0));
            a.start();
            return;
        }
        ji0Var.setVisibility(4);
        ji0Var2.setVisibility(0);
        ji0Var.C0 = (byte) 0;
        ji0Var2.C0 = (byte) 0;
        ji0Var.N = false;
        ji0Var2.N = true;
        wn1Var.d(selectedDate, false);
    }

    public final void h(boolean z) {
        un1 un1Var;
        ykb ykbVar = this.r;
        if (ykbVar == null || (un1Var = ykbVar.d) == null || un1Var.a == null) {
            return;
        }
        wn1 wn1Var = this.d;
        TextView textView = wn1Var.d;
        ji0 ji0Var = this.b;
        wn1Var.b(ji0Var.getStartDate(), ji0Var.getEndDate());
        TextView textView2 = wn1Var.a;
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
        ji0Var.setHeader(wn1Var);
        ArrayList arrayList = this.n;
        byte b = 1;
        if (z) {
            ValueAnimator a = a(selectedDate, false);
            a.addListener(new ukb(this, b));
            int size = arrayList.size();
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                vkb vkbVar = (vkb) obj;
                vkbVar.a.animate().alpha(1.0f).start();
                vkbVar.a.c = true;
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
            vkb vkbVar2 = (vkb) obj2;
            vkbVar2.a.setAlpha(1.0f);
            vkbVar2.a.c = true;
        }
    }

    @Override // e8c
    public final void updateColors() {
        try {
            if (this.b == null || this.c == null || this.d == null || this.e == null || this.f == null) {
                return;
            }
            d();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public void c() {
    }

    public void f() {
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }

    public void b(ykb ykbVar) {
    }
}
