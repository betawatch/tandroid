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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadioButton;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vtb extends FrameLayout implements e8c {
    public boolean H;
    private Path I;
    public Paint J;
    public final h8c a;
    public final le0 b;
    public final yg0 c;
    public final p5b d;
    public final p5b e;
    public final fl2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public vtb(Context context, h8c h8cVar) {
        super(context);
        le0 le0Var = new le0((h8c) null);
        this.b = le0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = h8cVar;
        le0Var.r = cn.M(40.0f);
        yg0 yg0Var = new yg0(context);
        this.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(20.0f));
        addView(yg0Var);
        p5b p5bVar = new p5b(context);
        this.d = p5bVar;
        p5bVar.setTypeface(cn.o());
        p5bVar.setTextSize(16);
        int i = l8c.d5;
        n9c.W(p5bVar, i, h8cVar);
        p5bVar.setGravity(xo6.a0 ? 5 : 3);
        j38.i(p5bVar);
        addView(p5bVar);
        p5b p5bVar2 = new p5b(context);
        this.e = p5bVar2;
        p5bVar2.setTextSize(14);
        n9c.W(p5bVar2, i, h8cVar);
        p5bVar2.setGravity(xo6.a0 ? 5 : 3);
        j38.i(p5bVar2);
        addView(p5bVar2);
        fl2 fl2Var = new fl2(21, h8cVar, context);
        this.f = fl2Var;
        int i2 = l8c.v5;
        int i3 = l8c.d7;
        fl2Var.b(i2, i3, l8c.w5);
        fl2Var.setDrawUnchecked(true);
        fl2Var.setDrawBackgroundAsArc(10);
        addView(fl2Var);
        fl2Var.a(false, false);
        fl2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(cn.M(20.0f));
        n9c.O(radioButton, i3, l8c.y5, h8cVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        p5b p5bVar = this.e;
        p5b p5bVar2 = this.d;
        if (charSequence == null) {
            p5bVar2.setTranslationY(0.0f);
            p5bVar.setVisibility(8);
        } else {
            p5bVar2.setTranslationY(cn.M(-9.0f));
            p5bVar.setTranslationY(cn.M(12.0f));
            p5bVar.l(charSequence, false);
            p5bVar.setVisibility(0);
        }
    }

    public final void a(int i, TLRPC.Chat chat) {
        String H;
        this.y = chat == null ? 0L : -chat.id;
        le0 le0Var = this.b;
        le0Var.p(chat);
        int M = cn.M(hh2.c0(chat) ? 12.0f : 20.0f);
        yg0 yg0Var = this.c;
        yg0Var.setRoundRadius(M);
        yg0Var.g(chat, le0Var);
        String str = chat.title;
        p5b p5bVar = this.d;
        p5bVar.l(y50.f(p5bVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        if (this.r) {
            if (i <= 0) {
                i = chat.participants_count;
            }
            boolean V = hh2.V(chat);
            if (i >= 1) {
                H = xo6.G(i, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                H = xo6.M0(V ? 2131751313 : 2131754872, null);
            }
        } else {
            H = (!hh2.T(chat) || chat.megagroup) ? i >= 1 ? xo6.H(',', "Members", i - 1) : chat.has_geo ? xo6.M0(2131748278, null) : !hh2.t0(chat) ? xo6.M0(2131748277, null).toLowerCase() : xo6.M0(2131748274, null).toLowerCase() : i >= 1 ? xo6.H(',', "Subscribers", i - 1) : !hh2.t0(chat) ? xo6.M0(2131752258, null).toLowerCase() : xo6.M0(2131752247, null).toLowerCase();
        }
        setSubtitle(H);
        n9c.W(this.e, zArr[0] ? l8c.h5 : l8c.l5, this.a);
        this.f.setVisibility(this.s ? 0 : 8);
        this.h.setVisibility(8);
        b(false, i > 200 ? 0.3f : 1.0f);
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(l8c.A6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        fl2 fl2Var = this.f;
        if (!z) {
            fl2Var.animate().cancel();
            fl2Var.setAlpha(f);
            radioButton.animate().cancel();
            radioButton.setAlpha(f);
            return;
        }
        if (Math.abs(fl2Var.getAlpha() - f) > 0.1d) {
            fl2Var.animate().cancel();
            fl2Var.animate().alpha(f).start();
        }
        if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
            radioButton.animate().cancel();
            radioButton.animate().alpha(f).start();
        }
    }

    public final void c(boolean z, boolean z2) {
        fl2 fl2Var = this.f;
        if (fl2Var.getVisibility() == 0) {
            fl2Var.a(z, z2);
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

    public final void e(int i, int i2, TLRPC.User user) {
        h8c h8cVar = this.a;
        p5b p5bVar = this.d;
        p5b p5bVar2 = this.e;
        le0 le0Var = this.b;
        if (i == 4) {
            p5bVar.l(xo6.M0(2131743975, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(y50.f(p5bVar2, xo6.a0(null, null, 2131743971, uwc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(xo6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(xo6.M0(2131743976, null)));
            }
            n9c.W(p5bVar2, l8c.h5, h8cVar);
            le0Var.f(7);
            le0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            p5bVar.l(xo6.M0(2131743977, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(y50.f(p5bVar2, xo6.a0(null, null, 2131743971, uwc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(xo6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(xo6.M0(2131743976, null)));
            }
            n9c.W(p5bVar2, l8c.h5, h8cVar);
            le0Var.f(4);
            le0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            p5bVar.l(xo6.M0(2131743979, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(y50.f(p5bVar2, uwc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(xo6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(xo6.M0(2131743978, null)));
            }
            n9c.W(p5bVar2, l8c.h5, h8cVar);
            le0Var.f(15);
            le0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            p5bVar.l(xo6.M0(2131743967, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(y50.f(p5bVar2, uwc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(xo6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(xo6.M0(2131743966, null)));
            }
            n9c.W(p5bVar2, l8c.h5, h8cVar);
            le0Var.f(6);
            le0Var.h(-18621, -618956);
        }
        this.f.setVisibility(8);
        this.h.setVisibility(this.s ? 0 : 8);
        yg0 yg0Var = this.c;
        yg0Var.setImageDrawable(le0Var);
        yg0Var.setRoundRadius(cn.M(20.0f));
    }

    public final void f() {
        float f;
        float f2;
        float f3;
        int i = (xo6.a0 ? 5 : 3) | 16;
        boolean z = this.s;
        this.c.setLayoutParams(mgf.d(40, 40.0f, i, z ? 53.0f : 16.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        boolean z2 = xo6.a0;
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
        this.d.setLayoutParams(mgf.d(-1, -2.0f, i2, f, 0.0f, f2, 0.0f));
        boolean z3 = xo6.a0;
        int i3 = (z3 ? 5 : 3) | 16;
        if (z3) {
            f3 = 20.0f;
        } else {
            f3 = this.s ? 105 : 68;
        }
        if (z3) {
            f4 = this.s ? 105 : 68;
        }
        this.e.setLayoutParams(mgf.d(-1, -2.0f, i3, f3, 0.0f, f4, 0.0f));
        this.f.setLayoutParams(mgf.d(24, 24.0f, (xo6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        this.h.setLayoutParams(mgf.d(22, 22.0f, (xo6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        pr2 pr2Var = new pr2(2, drawable);
        drawable.setBounds(0, cn.M(1.0f), cn.M(11.0f), cn.M(12.0f));
        spannableString.setSpan(pr2Var, 0, spannableString.length(), 33);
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
            int u0 = l8c.u0(l8c.X6, this.a);
            Paint paint2 = this.n;
            paint2.setColor(u0);
            if (xo6.a0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, getHeight() - 1, getWidth() - cn.M(105.0f), getHeight(), paint2);
            } else {
                canvas2 = canvas;
                canvas2.drawRect(cn.M(105.0f), getHeight() - 1, getWidth(), getHeight(), paint2);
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
        fl2 fl2Var = this.f;
        if (fl2Var != null) {
            try {
                if (fl2Var.getVisibility() == 0) {
                    z = true;
                    radioButton = this.h;
                    if (radioButton != null && radioButton.getVisibility() == 0) {
                        z2 = true;
                    }
                    if (!z || z2) {
                        accessibilityNodeInfo.setCheckable(true);
                        accessibilityNodeInfo.setChecked(!z ? fl2Var.a.q : radioButton.f);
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
        accessibilityNodeInfo.setChecked(!z ? fl2Var.a.q : radioButton.f);
        accessibilityNodeInfo.setClassName(!z ? "android.widget.CheckBox" : "android.widget.RadioButton");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M((!this.r || this.s) ? 56.0f : 62.0f), TLObject.FLAG_30));
        if (this.s || !this.r) {
            return;
        }
        Path path = this.I;
        if (path == null) {
            this.I = new Path();
        } else {
            path.rewind();
        }
        float M = xo6.a0 ? cn.M(31.0f) : getMeasuredWidth() - cn.M(31.0f);
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float f = xo6.a0 ? -1.0f : 1.0f;
        this.I.moveTo(M, measuredHeight - cn.M(6.0f));
        this.I.lineTo((f * cn.M(6.0f)) + M, measuredHeight);
        this.I.lineTo(M, measuredHeight + cn.M(6.0f));
        if (this.J == null) {
            Paint paint = new Paint(1);
            this.J = paint;
            paint.setStyle(Paint.Style.STROKE);
            this.J.setStrokeCap(Paint.Cap.ROUND);
        }
        this.J.setStrokeWidth(cn.O(1.86f));
        this.J.setColor(l8c.q1(0.3f, l8c.u0(l8c.A6, this.a)));
    }

    public void set(Object obj) {
        boolean z = obj instanceof TLRPC.User;
        p5b p5bVar = this.d;
        if (z) {
            p5bVar.setTypeface(cn.o());
            p5bVar.setTranslationX(0.0f);
            setUser((TLRPC.User) obj);
        } else if (obj instanceof TLRPC.Chat) {
            p5bVar.setTypeface(cn.o());
            p5bVar.setTranslationX(0.0f);
            a(0, (TLRPC.Chat) obj);
        } else if (obj instanceof String) {
            p5bVar.setTypeface(null);
            p5bVar.setTranslationX((-cn.M(52.0f)) * (xo6.a0 ? -1 : 1));
            p5bVar.l((String) obj, false);
        }
    }

    public void setDivider(boolean z) {
        this.H = z;
        setWillNotDraw(!z && (this.s || !this.r));
    }

    public void setRedCheckbox(boolean z) {
        this.f.b(z ? l8c.fk : l8c.v5, l8c.d7, l8c.w5);
    }

    public void setUser(TLRPC.User user) {
        this.y = user == null ? 0L : user.id;
        le0 le0Var = this.b;
        le0Var.q(user);
        int M = cn.M(20.0f);
        yg0 yg0Var = this.c;
        yg0Var.setRoundRadius(M);
        yg0Var.g(user, le0Var);
        String r = uwc.r(user);
        p5b p5bVar = this.d;
        p5bVar.l(y50.f(p5bVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        h8c h8cVar = this.a;
        p5b p5bVar2 = this.e;
        if (z) {
            setSubtitle(xo6.M0(2131742791, null));
            n9c.W(p5bVar2, l8c.l5, h8cVar);
        } else {
            setSubtitle(xo6.d0(hwc.w0, user, zArr, null));
            n9c.W(p5bVar2, zArr[0] ? l8c.h5 : l8c.l5, h8cVar);
        }
        int i = this.s ? 0 : 8;
        fl2 fl2Var = this.f;
        fl2Var.setVisibility(i);
        fl2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override // e8c
    public final void updateColors() {
        try {
            Paint paint = this.J;
            if (paint != null) {
                paint.setColor(l8c.q1(0.3f, l8c.u0(l8c.A6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }
}
