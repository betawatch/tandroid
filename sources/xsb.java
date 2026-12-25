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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xsb extends FrameLayout implements w6c {
    public boolean H;
    private Path I;
    public Paint J;
    public final z6c a;
    public final le0 b;
    public final yg0 c;
    public final q4b d;
    public final q4b e;
    public final dl2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public xsb(Context context, z6c z6cVar) {
        super(context);
        le0 le0Var = new le0((z6c) null);
        this.b = le0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = z6cVar;
        le0Var.r = cn.M(40.0f);
        yg0 yg0Var = new yg0(context);
        this.c = yg0Var;
        yg0Var.setRoundRadius(cn.M(20.0f));
        addView(yg0Var);
        q4b q4bVar = new q4b(context);
        this.d = q4bVar;
        q4bVar.setTypeface(cn.o());
        q4bVar.setTextSize(16);
        int i = d7c.d5;
        f8c.W(q4bVar, i, z6cVar);
        q4bVar.setGravity(uo6.a0 ? 5 : 3);
        v28.i(q4bVar);
        addView(q4bVar);
        q4b q4bVar2 = new q4b(context);
        this.e = q4bVar2;
        q4bVar2.setTextSize(14);
        f8c.W(q4bVar2, i, z6cVar);
        q4bVar2.setGravity(uo6.a0 ? 5 : 3);
        v28.i(q4bVar2);
        addView(q4bVar2);
        dl2 dl2Var = new dl2(21, z6cVar, context);
        this.f = dl2Var;
        int i2 = d7c.v5;
        int i3 = d7c.d7;
        dl2Var.b(i2, i3, d7c.w5);
        dl2Var.setDrawUnchecked(true);
        dl2Var.setDrawBackgroundAsArc(10);
        addView(dl2Var);
        dl2Var.a(false, false);
        dl2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(cn.M(20.0f));
        f8c.O(radioButton, i3, d7c.y5, z6cVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        q4b q4bVar = this.e;
        q4b q4bVar2 = this.d;
        if (charSequence == null) {
            q4bVar2.setTranslationY(0.0f);
            q4bVar.setVisibility(8);
        } else {
            q4bVar2.setTranslationY(cn.M(-9.0f));
            q4bVar.setTranslationY(cn.M(12.0f));
            q4bVar.l(charSequence, false);
            q4bVar.setVisibility(0);
        }
    }

    public final void a(int i, TLRPC.Chat chat) {
        String H;
        this.y = chat == null ? 0L : -chat.id;
        le0 le0Var = this.b;
        le0Var.p(chat);
        int M = cn.M(fh2.c0(chat) ? 12.0f : 20.0f);
        yg0 yg0Var = this.c;
        yg0Var.setRoundRadius(M);
        yg0Var.g(chat, le0Var);
        String str = chat.title;
        q4b q4bVar = this.d;
        q4bVar.l(y50.f(q4bVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        if (this.r) {
            if (i <= 0) {
                i = chat.participants_count;
            }
            boolean V = fh2.V(chat);
            if (i >= 1) {
                H = uo6.G(i, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                H = uo6.M0(V ? 2131751313 : 2131754872, null);
            }
        } else {
            H = (!fh2.T(chat) || chat.megagroup) ? i >= 1 ? uo6.H(',', "Members", i - 1) : chat.has_geo ? uo6.M0(2131748281, null) : !fh2.t0(chat) ? uo6.M0(2131748280, null).toLowerCase() : uo6.M0(2131748277, null).toLowerCase() : i >= 1 ? uo6.H(',', "Subscribers", i - 1) : !fh2.t0(chat) ? uo6.M0(2131752258, null).toLowerCase() : uo6.M0(2131752247, null).toLowerCase();
        }
        setSubtitle(H);
        f8c.W(this.e, zArr[0] ? d7c.h5 : d7c.l5, this.a);
        this.f.setVisibility(this.s ? 0 : 8);
        this.h.setVisibility(8);
        b(false, i > 200 ? 0.3f : 1.0f);
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.A6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        dl2 dl2Var = this.f;
        if (!z) {
            dl2Var.animate().cancel();
            dl2Var.setAlpha(f);
            radioButton.animate().cancel();
            radioButton.setAlpha(f);
            return;
        }
        if (Math.abs(dl2Var.getAlpha() - f) > 0.1d) {
            dl2Var.animate().cancel();
            dl2Var.animate().alpha(f).start();
        }
        if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
            radioButton.animate().cancel();
            radioButton.animate().alpha(f).start();
        }
    }

    public final void c(boolean z, boolean z2) {
        dl2 dl2Var = this.f;
        if (dl2Var.getVisibility() == 0) {
            dl2Var.a(z, z2);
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
        z6c z6cVar = this.a;
        q4b q4bVar = this.d;
        q4b q4bVar2 = this.e;
        le0 le0Var = this.b;
        if (i == 4) {
            q4bVar.l(uo6.M0(2131743978, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(y50.f(q4bVar2, uo6.a0(null, null, 2131743974, lvc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(uo6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(uo6.M0(2131743979, null)));
            }
            f8c.W(q4bVar2, d7c.h5, z6cVar);
            le0Var.f(7);
            le0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            q4bVar.l(uo6.M0(2131743980, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(y50.f(q4bVar2, uo6.a0(null, null, 2131743974, lvc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(uo6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(uo6.M0(2131743979, null)));
            }
            f8c.W(q4bVar2, d7c.h5, z6cVar);
            le0Var.f(4);
            le0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            q4bVar.l(uo6.M0(2131743982, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(y50.f(q4bVar2, lvc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(uo6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(uo6.M0(2131743981, null)));
            }
            f8c.W(q4bVar2, d7c.h5, z6cVar);
            le0Var.f(15);
            le0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            q4bVar.l(uo6.M0(2131743970, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(y50.f(q4bVar2, lvc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(uo6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(uo6.M0(2131743969, null)));
            }
            f8c.W(q4bVar2, d7c.h5, z6cVar);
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
        int i = (uo6.a0 ? 5 : 3) | 16;
        boolean z = this.s;
        this.c.setLayoutParams(eff.d(40, 40.0f, i, z ? 53.0f : 16.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        boolean z2 = uo6.a0;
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
        this.d.setLayoutParams(eff.d(-1, -2.0f, i2, f, 0.0f, f2, 0.0f));
        boolean z3 = uo6.a0;
        int i3 = (z3 ? 5 : 3) | 16;
        if (z3) {
            f3 = 20.0f;
        } else {
            f3 = this.s ? 105 : 68;
        }
        if (z3) {
            f4 = this.s ? 105 : 68;
        }
        this.e.setLayoutParams(eff.d(-1, -2.0f, i3, f3, 0.0f, f4, 0.0f));
        this.f.setLayoutParams(eff.d(24, 24.0f, (uo6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        this.h.setLayoutParams(eff.d(22, 22.0f, (uo6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        nr2 nr2Var = new nr2(2, drawable);
        drawable.setBounds(0, cn.M(1.0f), cn.M(11.0f), cn.M(12.0f));
        spannableString.setSpan(nr2Var, 0, spannableString.length(), 33);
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
            int u0 = d7c.u0(d7c.X6, this.a);
            Paint paint2 = this.n;
            paint2.setColor(u0);
            if (uo6.a0) {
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
        dl2 dl2Var = this.f;
        if (dl2Var != null) {
            try {
                if (dl2Var.getVisibility() == 0) {
                    z = true;
                    radioButton = this.h;
                    if (radioButton != null && radioButton.getVisibility() == 0) {
                        z2 = true;
                    }
                    if (!z || z2) {
                        accessibilityNodeInfo.setCheckable(true);
                        accessibilityNodeInfo.setChecked(!z ? dl2Var.a.q : radioButton.f);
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
        accessibilityNodeInfo.setChecked(!z ? dl2Var.a.q : radioButton.f);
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
        float M = uo6.a0 ? cn.M(31.0f) : getMeasuredWidth() - cn.M(31.0f);
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float f = uo6.a0 ? -1.0f : 1.0f;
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
        this.J.setColor(d7c.q1(0.3f, d7c.u0(d7c.A6, this.a)));
    }

    public void set(Object obj) {
        boolean z = obj instanceof TLRPC.User;
        q4b q4bVar = this.d;
        if (z) {
            q4bVar.setTypeface(cn.o());
            q4bVar.setTranslationX(0.0f);
            setUser((TLRPC.User) obj);
        } else if (obj instanceof TLRPC.Chat) {
            q4bVar.setTypeface(cn.o());
            q4bVar.setTranslationX(0.0f);
            a(0, (TLRPC.Chat) obj);
        } else if (obj instanceof String) {
            q4bVar.setTypeface(null);
            q4bVar.setTranslationX((-cn.M(52.0f)) * (uo6.a0 ? -1 : 1));
            q4bVar.l((String) obj, false);
        }
    }

    public void setDivider(boolean z) {
        this.H = z;
        setWillNotDraw(!z && (this.s || !this.r));
    }

    public void setRedCheckbox(boolean z) {
        this.f.b(z ? d7c.fk : d7c.v5, d7c.d7, d7c.w5);
    }

    public void setUser(TLRPC.User user) {
        this.y = user == null ? 0L : user.id;
        le0 le0Var = this.b;
        le0Var.q(user);
        int M = cn.M(20.0f);
        yg0 yg0Var = this.c;
        yg0Var.setRoundRadius(M);
        yg0Var.g(user, le0Var);
        String r = lvc.r(user);
        q4b q4bVar = this.d;
        q4bVar.l(y50.f(q4bVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        z6c z6cVar = this.a;
        q4b q4bVar2 = this.e;
        if (z) {
            setSubtitle(uo6.M0(2131742794, null));
            f8c.W(q4bVar2, d7c.l5, z6cVar);
        } else {
            setSubtitle(uo6.d0(yuc.w0, user, zArr, null));
            f8c.W(q4bVar2, zArr[0] ? d7c.h5 : d7c.l5, z6cVar);
        }
        int i = this.s ? 0 : 8;
        dl2 dl2Var = this.f;
        dl2Var.setVisibility(i);
        dl2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override // w6c
    public final void updateColors() {
        try {
            Paint paint = this.J;
            if (paint != null) {
                paint.setColor(d7c.q1(0.3f, d7c.u0(d7c.A6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }
}
