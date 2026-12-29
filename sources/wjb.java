// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class wjb extends FrameLayout implements rle {
    public boolean H;
    private Path I;
    public Paint J;
    public final ule a;
    public final sd0 b;
    public final cg0 c;
    public final bwa d;
    public final bwa e;
    public final ki2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public wjb(Context context, ule uleVar) {
        super(context);
        sd0 sd0Var = new sd0((ule) null);
        this.b = sd0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = uleVar;
        sd0Var.r = nm.M(40.0f);
        cg0 cg0Var = new cg0(context);
        this.c = cg0Var;
        cg0Var.setRoundRadius(nm.M(20.0f));
        addView(cg0Var);
        bwa bwaVar = new bwa(context);
        this.d = bwaVar;
        bwaVar.setTypeface(nm.o());
        bwaVar.setTextSize(16);
        int i = yle.d5;
        ane.W(bwaVar, i, uleVar);
        bwaVar.setGravity(fj6.a0 ? 5 : 3);
        ex7.i(bwaVar);
        addView(bwaVar);
        bwa bwaVar2 = new bwa(context);
        this.e = bwaVar2;
        bwaVar2.setTextSize(14);
        ane.W(bwaVar2, i, uleVar);
        bwaVar2.setGravity(fj6.a0 ? 5 : 3);
        ex7.i(bwaVar2);
        addView(bwaVar2);
        ki2 ki2Var = new ki2(21, uleVar, context);
        this.f = ki2Var;
        int i2 = yle.v5;
        int i3 = yle.d7;
        ki2Var.b(i2, i3, yle.w5);
        ki2Var.setDrawUnchecked(true);
        ki2Var.setDrawBackgroundAsArc(10);
        addView(ki2Var);
        ki2Var.a(false, false);
        ki2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(nm.M(20.0f));
        ane.O(radioButton, i3, yle.y5, uleVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        bwa bwaVar = this.e;
        bwa bwaVar2 = this.d;
        if (charSequence == null) {
            bwaVar2.setTranslationY(0.0f);
            bwaVar.setVisibility(8);
        } else {
            bwaVar2.setTranslationY(nm.M(-9.0f));
            bwaVar.setTranslationY(nm.M(12.0f));
            bwaVar.l(charSequence, false);
            bwaVar.setVisibility(0);
        }
    }

    public final void a(int i, bxb bxbVar) {
        String H;
        this.y = bxbVar == null ? 0L : -bxbVar.id;
        sd0 sd0Var = this.b;
        sd0Var.o(bxbVar);
        int M = nm.M(qe2.c0(bxbVar) ? 12.0f : 20.0f);
        cg0 cg0Var = this.c;
        cg0Var.setRoundRadius(M);
        cg0Var.g(bxbVar, sd0Var);
        String str = bxbVar.title;
        bwa bwaVar = this.d;
        bwaVar.l(h50.f(bwaVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        if (this.r) {
            if (i <= 0) {
                i = bxbVar.participants_count;
            }
            boolean V = qe2.V(bxbVar);
            if (i >= 1) {
                H = fj6.G(i, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                H = fj6.M0(V ? 2131751313 : 2131754872, null);
            }
        } else {
            H = (!qe2.T(bxbVar) || bxbVar.megagroup) ? i >= 1 ? fj6.H(',', "Members", i - 1) : bxbVar.has_geo ? fj6.M0(2131748248, null) : !qe2.t0(bxbVar) ? fj6.M0(2131748247, null).toLowerCase() : fj6.M0(2131748244, null).toLowerCase() : i >= 1 ? fj6.H(',', "Subscribers", i - 1) : !qe2.t0(bxbVar) ? fj6.M0(2131752258, null).toLowerCase() : fj6.M0(2131752247, null).toLowerCase();
        }
        setSubtitle(H);
        ane.W(this.e, zArr[0] ? yle.h5 : yle.l5, this.a);
        this.f.setVisibility(this.s ? 0 : 8);
        this.h.setVisibility(8);
        b(false, i > 200 ? 0.3f : 1.0f);
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.A6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        ki2 ki2Var = this.f;
        if (!z) {
            ki2Var.animate().cancel();
            ki2Var.setAlpha(f);
            radioButton.animate().cancel();
            radioButton.setAlpha(f);
            return;
        }
        if (Math.abs(ki2Var.getAlpha() - f) > 0.1d) {
            ki2Var.animate().cancel();
            ki2Var.animate().alpha(f).start();
        }
        if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
            radioButton.animate().cancel();
            radioButton.animate().alpha(f).start();
        }
    }

    public final void c(boolean z, boolean z2) {
        ki2 ki2Var = this.f;
        if (ki2Var.getVisibility() == 0) {
            ki2Var.a(z, z2);
        }
        RadioButton radioButton = this.h;
        if (radioButton.getVisibility() == 0) {
            radioButton.a(z, z2);
        }
    }

    public final void d(boolean z, boolean z2) {
        this.r = z;
        if (z2 != this.s) {
            this.s = z2;
            f();
        }
        if (!this.s) {
            this.h.setVisibility(8);
            this.f.setVisibility(8);
        }
        setWillNotDraw(!this.H && (this.s || !this.r));
    }

    public final void e(int i, int i2, k2d k2dVar) {
        ule uleVar = this.a;
        bwa bwaVar = this.d;
        bwa bwaVar2 = this.e;
        sd0 sd0Var = this.b;
        if (i == 4) {
            bwaVar.l(fj6.M0(2131743944, null), false);
            if (i2 == 1 && k2dVar != null) {
                setSubtitle(g(h50.f(bwaVar2, fj6.a0(null, null, 2131743940, faf.r(k2dVar)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(fj6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(fj6.M0(2131743945, null)));
            }
            ane.W(bwaVar2, yle.h5, uleVar);
            sd0Var.f(7);
            sd0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            bwaVar.l(fj6.M0(2131743946, null), false);
            if (i2 == 1 && k2dVar != null) {
                setSubtitle(g(h50.f(bwaVar2, fj6.a0(null, null, 2131743940, faf.r(k2dVar)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(fj6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(fj6.M0(2131743945, null)));
            }
            ane.W(bwaVar2, yle.h5, uleVar);
            sd0Var.f(4);
            sd0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            bwaVar.l(fj6.M0(2131743948, null), false);
            if (i2 == 1 && k2dVar != null) {
                setSubtitle(g(h50.f(bwaVar2, faf.r(k2dVar), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(fj6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(fj6.M0(2131743947, null)));
            }
            ane.W(bwaVar2, yle.h5, uleVar);
            sd0Var.f(15);
            sd0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            bwaVar.l(fj6.M0(2131743936, null), false);
            if (i2 == 1 && k2dVar != null) {
                setSubtitle(g(h50.f(bwaVar2, faf.r(k2dVar), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(fj6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(fj6.M0(2131743935, null)));
            }
            ane.W(bwaVar2, yle.h5, uleVar);
            sd0Var.f(6);
            sd0Var.h(-18621, -618956);
        }
        this.f.setVisibility(8);
        this.h.setVisibility(this.s ? 0 : 8);
        cg0 cg0Var = this.c;
        cg0Var.setImageDrawable(sd0Var);
        cg0Var.setRoundRadius(nm.M(20.0f));
    }

    public final void f() {
        float f;
        float f2;
        float f3;
        int i = (fj6.a0 ? 5 : 3) | 16;
        boolean z = this.s;
        this.c.setLayoutParams(euh.d(40, 40.0f, i, z ? 53.0f : 16.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        boolean z2 = fj6.a0;
        int i2 = (z2 ? 5 : 3) | 16;
        float f4 = 20.0f;
        if (z2) {
            f = 20.0f;
        } else {
            f = this.s ? 105 : 68;
        }
        if (z2) {
            f2 = this.s ? 105 : 68;
        } else {
            f2 = 20.0f;
        }
        this.d.setLayoutParams(euh.d(-1, -2.0f, i2, f, 0.0f, f2, 0.0f));
        boolean z3 = fj6.a0;
        int i3 = (z3 ? 5 : 3) | 16;
        if (z3) {
            f3 = 20.0f;
        } else {
            f3 = this.s ? 105 : 68;
        }
        if (z3) {
            f4 = this.s ? 105 : 68;
        }
        this.e.setLayoutParams(euh.d(-1, -2.0f, i3, f3, 0.0f, f4, 0.0f));
        this.f.setLayoutParams(euh.d(24, 24.0f, (fj6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        this.h.setLayoutParams(euh.d(22, 22.0f, (fj6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        to2 to2Var = new to2(2, drawable);
        drawable.setBounds(0, nm.M(1.0f), nm.M(11.0f), nm.M(12.0f));
        spannableString.setSpan(to2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        super.onDraw(canvas);
        if (this.H) {
            int u0 = yle.u0(yle.X6, this.a);
            Paint paint2 = this.n;
            paint2.setColor(u0);
            if (fj6.a0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, getHeight() - 1, getWidth() - nm.M(105.0f), getHeight(), paint2);
            } else {
                canvas2 = canvas;
                canvas2.drawRect(nm.M(105.0f), getHeight() - 1, getWidth(), getHeight(), paint2);
            }
        } else {
            canvas2 = canvas;
        }
        Path path = this.I;
        if (path == null || (paint = this.J) == null || this.s || !this.r || !this.w) {
            return;
        }
        canvas2.drawPath(path, paint);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0026 A[Catch: Exception -> 0x003a, TryCatch #0 {Exception -> 0x003a, blocks: (B:27:0x0009, B:6:0x0016, B:13:0x0021, B:15:0x0026, B:16:0x002d, B:19:0x0037, B:25:0x002b), top: B:26:0x0009 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x002b A[Catch: Exception -> 0x003a, TryCatch #0 {Exception -> 0x003a, blocks: (B:27:0x0009, B:6:0x0016, B:13:0x0021, B:15:0x0026, B:16:0x002d, B:19:0x0037, B:25:0x002b), top: B:26:0x0009 }] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        boolean z;
        RadioButton radioButton;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        boolean z2 = false;
        ki2 ki2Var = this.f;
        if (ki2Var != null) {
            try {
                if (ki2Var.getVisibility() == 0) {
                    z = true;
                    radioButton = this.h;
                    if (radioButton != null && radioButton.getVisibility() == 0) {
                        z2 = true;
                    }
                    if (!z || z2) {
                        accessibilityNodeInfo.setCheckable(true);
                        accessibilityNodeInfo.setChecked(!z ? ki2Var.a.q : radioButton.f);
                        accessibilityNodeInfo.setClassName(!z ? "android.widget.CheckBox" : "android.widget.RadioButton");
                    }
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        z = false;
        radioButton = this.h;
        if (radioButton != null) {
            z2 = true;
        }
        if (z) {
        }
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(!z ? ki2Var.a.q : radioButton.f);
        accessibilityNodeInfo.setClassName(!z ? "android.widget.CheckBox" : "android.widget.RadioButton");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M((!this.r || this.s) ? 56.0f : 62.0f), TLObject.FLAG_30));
        if (this.s || !this.r) {
            return;
        }
        Path path = this.I;
        if (path == null) {
            this.I = new Path();
        } else {
            path.rewind();
        }
        float M = fj6.a0 ? nm.M(31.0f) : getMeasuredWidth() - nm.M(31.0f);
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float f = fj6.a0 ? -1.0f : 1.0f;
        this.I.moveTo(M, measuredHeight - nm.M(6.0f));
        this.I.lineTo((f * nm.M(6.0f)) + M, measuredHeight);
        this.I.lineTo(M, measuredHeight + nm.M(6.0f));
        if (this.J == null) {
            Paint paint = new Paint(1);
            this.J = paint;
            paint.setStyle(Paint.Style.STROKE);
            this.J.setStrokeCap(Paint.Cap.ROUND);
        }
        this.J.setStrokeWidth(nm.O(1.86f));
        this.J.setColor(yle.q1(0.3f, yle.u0(yle.A6, this.a)));
    }

    public void set(Object obj) {
        boolean z = obj instanceof k2d;
        bwa bwaVar = this.d;
        if (z) {
            bwaVar.setTypeface(nm.o());
            bwaVar.setTranslationX(0.0f);
            setUser((k2d) obj);
        } else if (obj instanceof bxb) {
            bwaVar.setTypeface(nm.o());
            bwaVar.setTranslationX(0.0f);
            a(0, (bxb) obj);
        } else if (obj instanceof String) {
            bwaVar.setTypeface(null);
            bwaVar.setTranslationX((-nm.M(52.0f)) * (fj6.a0 ? -1 : 1));
            bwaVar.l((String) obj, false);
        }
    }

    public void setDivider(boolean z) {
        this.H = z;
        setWillNotDraw(!z && (this.s || !this.r));
    }

    public void setRedCheckbox(boolean z) {
        this.f.b(z ? yle.fk : yle.v5, yle.d7, yle.w5);
    }

    public void setUser(k2d k2dVar) {
        this.y = k2dVar == null ? 0L : k2dVar.id;
        sd0 sd0Var = this.b;
        sd0Var.p(k2dVar);
        int M = nm.M(20.0f);
        cg0 cg0Var = this.c;
        cg0Var.setRoundRadius(M);
        cg0Var.g(k2dVar, sd0Var);
        String r = faf.r(k2dVar);
        bwa bwaVar = this.d;
        bwaVar.l(h50.f(bwaVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        ule uleVar = this.a;
        bwa bwaVar2 = this.e;
        if (z) {
            setSubtitle(fj6.M0(2131742759, null));
            ane.W(bwaVar2, yle.l5, uleVar);
        } else {
            setSubtitle(fj6.d0(t9f.w0, k2dVar, zArr, null));
            ane.W(bwaVar2, zArr[0] ? yle.h5 : yle.l5, uleVar);
        }
        int i = this.s ? 0 : 8;
        ki2 ki2Var = this.f;
        ki2Var.setVisibility(i);
        ki2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override // rle
    public final void updateColors() {
        try {
            Paint paint = this.J;
            if (paint != null) {
                paint.setColor(yle.q1(0.3f, yle.u0(yle.A6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }
}
