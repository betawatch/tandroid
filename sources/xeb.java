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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class xeb extends FrameLayout implements vsb {
    public boolean E;
    private Path F;
    public Paint G;
    public final ysb a;
    public final bc0 b;
    public final ne0 c;
    public final dra d;
    public final dra e;
    public final qh2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public xeb(Context context, ysb ysbVar) {
        super(context);
        bc0 bc0Var = new bc0((ysb) null);
        this.b = bc0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = ysbVar;
        bc0Var.r = gl.M(40.0f);
        ne0 ne0Var = new ne0(context);
        this.c = ne0Var;
        ne0Var.setRoundRadius(gl.M(20.0f));
        addView(ne0Var);
        dra draVar = new dra(context);
        this.d = draVar;
        draVar.setTypeface(gl.o());
        draVar.setTextSize(16);
        int i = ctb.j5;
        aub.W(draVar, i, ysbVar);
        draVar.setGravity(ve6.a0 ? 5 : 3);
        nr7.i(draVar);
        addView(draVar);
        dra draVar2 = new dra(context);
        this.e = draVar2;
        draVar2.setTextSize(14);
        aub.W(draVar2, i, ysbVar);
        draVar2.setGravity(ve6.a0 ? 5 : 3);
        nr7.i(draVar2);
        addView(draVar2);
        qh2 qh2Var = new qh2(21, ysbVar, context);
        this.f = qh2Var;
        int i2 = ctb.B5;
        int i3 = ctb.j7;
        qh2Var.b(i2, i3, ctb.C5);
        qh2Var.setDrawUnchecked(true);
        qh2Var.setDrawBackgroundAsArc(10);
        addView(qh2Var);
        qh2Var.a(false, false);
        qh2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(gl.M(20.0f));
        aub.O(radioButton, i3, ctb.E5, ysbVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        dra draVar = this.e;
        dra draVar2 = this.d;
        if (charSequence == null) {
            draVar2.setTranslationY(0.0f);
            draVar.setVisibility(8);
        } else {
            draVar2.setTranslationY(gl.M(-9.0f));
            draVar.setTranslationY(gl.M(12.0f));
            draVar.l(charSequence, false);
            draVar.setVisibility(0);
        }
    }

    public final void a(int i, TLRPC.Chat chat) {
        String H;
        this.y = chat == null ? 0L : -chat.id;
        bc0 bc0Var = this.b;
        bc0Var.p(chat);
        int M = gl.M(ae2.c0(chat) ? 12.0f : 20.0f);
        ne0 ne0Var = this.c;
        ne0Var.setRoundRadius(M);
        ne0Var.g(chat, bc0Var);
        String str = chat.title;
        dra draVar = this.d;
        draVar.l(m00.f(draVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        if (this.r) {
            if (i <= 0) {
                i = chat.participants_count;
            }
            boolean V = ae2.V(chat);
            if (i >= 1) {
                H = ve6.G(i, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                H = ve6.M0(V ? 2131751347 : 2131754872, null);
            }
        } else {
            H = (!ae2.T(chat) || chat.megagroup) ? i >= 1 ? ve6.H(',', "Members", i - 1) : chat.has_geo ? ve6.M0(2131748388, null) : !ae2.t0(chat) ? ve6.M0(2131748387, null).toLowerCase() : ve6.M0(2131748384, null).toLowerCase() : i >= 1 ? ve6.H(',', "Subscribers", i - 1) : !ae2.t0(chat) ? ve6.M0(2131752291, null).toLowerCase() : ve6.M0(2131752280, null).toLowerCase();
        }
        setSubtitle(H);
        aub.W(this.e, zArr[0] ? ctb.n5 : ctb.r5, this.a);
        this.f.setVisibility(this.s ? 0 : 8);
        this.h.setVisibility(8);
        b(false, i > 200 ? 0.3f : 1.0f);
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.G6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        qh2 qh2Var = this.f;
        if (!z) {
            qh2Var.animate().cancel();
            qh2Var.setAlpha(f);
            radioButton.animate().cancel();
            radioButton.setAlpha(f);
            return;
        }
        if (Math.abs(qh2Var.getAlpha() - f) > 0.1d) {
            qh2Var.animate().cancel();
            qh2Var.animate().alpha(f).start();
        }
        if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
            radioButton.animate().cancel();
            radioButton.animate().alpha(f).start();
        }
    }

    public final void c(boolean z, boolean z2) {
        qh2 qh2Var = this.f;
        if (qh2Var.getVisibility() == 0) {
            qh2Var.a(z, z2);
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
        setWillNotDraw(!this.E && (this.s || !this.r));
    }

    public final void e(int i, int i2, TLRPC.User user) {
        ysb ysbVar = this.a;
        dra draVar = this.d;
        dra draVar2 = this.e;
        bc0 bc0Var = this.b;
        if (i == 4) {
            draVar.l(ve6.M0(2131744174, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(m00.f(draVar2, ve6.a0(null, null, 2131744170, ogc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(ve6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(ve6.M0(2131744175, null)));
            }
            aub.W(draVar2, ctb.n5, ysbVar);
            bc0Var.f(7);
            bc0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            draVar.l(ve6.M0(2131744176, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(m00.f(draVar2, ve6.a0(null, null, 2131744170, ogc.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(ve6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(ve6.M0(2131744175, null)));
            }
            aub.W(draVar2, ctb.n5, ysbVar);
            bc0Var.f(4);
            bc0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            draVar.l(ve6.M0(2131744178, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(m00.f(draVar2, ogc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(ve6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(ve6.M0(2131744177, null)));
            }
            aub.W(draVar2, ctb.n5, ysbVar);
            bc0Var.f(15);
            bc0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            draVar.l(ve6.M0(2131744166, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(m00.f(draVar2, ogc.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(ve6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(ve6.M0(2131744165, null)));
            }
            aub.W(draVar2, ctb.n5, ysbVar);
            bc0Var.f(6);
            bc0Var.h(-18621, -618956);
        }
        this.f.setVisibility(8);
        this.h.setVisibility(this.s ? 0 : 8);
        ne0 ne0Var = this.c;
        ne0Var.setImageDrawable(bc0Var);
        ne0Var.setRoundRadius(gl.M(20.0f));
    }

    public final void f() {
        float f;
        float f2;
        float f3;
        int i = (ve6.a0 ? 5 : 3) | 16;
        boolean z = this.s;
        this.c.setLayoutParams(uxe.d(40, 40.0f, i, z ? 53.0f : 16.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        boolean z2 = ve6.a0;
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
        this.d.setLayoutParams(uxe.d(-1, -2.0f, i2, f, 0.0f, f2, 0.0f));
        boolean z3 = ve6.a0;
        int i3 = (z3 ? 5 : 3) | 16;
        if (z3) {
            f3 = 20.0f;
        } else {
            f3 = this.s ? 105 : 68;
        }
        if (z3) {
            f4 = this.s ? 105 : 68;
        }
        this.e.setLayoutParams(uxe.d(-1, -2.0f, i3, f3, 0.0f, f4, 0.0f));
        this.f.setLayoutParams(uxe.d(24, 24.0f, (ve6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        this.h.setLayoutParams(uxe.d(22, 22.0f, (ve6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        zn2 zn2Var = new zn2(2, drawable);
        drawable.setBounds(0, gl.M(1.0f), gl.M(11.0f), gl.M(12.0f));
        spannableString.setSpan(zn2Var, 0, spannableString.length(), 33);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append(charSequence).append((CharSequence) " ").append((CharSequence) spannableString);
        return spannableStringBuilder;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Paint paint;
        super.onDraw(canvas);
        if (this.E) {
            int v0 = ctb.v0(ctb.d7, this.a);
            Paint paint2 = this.n;
            paint2.setColor(v0);
            if (ve6.a0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, getHeight() - 1, getWidth() - gl.M(105.0f), getHeight(), paint2);
            } else {
                canvas2 = canvas;
                canvas2.drawRect(gl.M(105.0f), getHeight() - 1, getWidth(), getHeight(), paint2);
            }
        } else {
            canvas2 = canvas;
        }
        Path path = this.F;
        if (path == null || (paint = this.G) == null || this.s || !this.r || !this.w) {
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
        qh2 qh2Var = this.f;
        if (qh2Var != null) {
            try {
                if (qh2Var.getVisibility() == 0) {
                    z = true;
                    radioButton = this.h;
                    if (radioButton != null && radioButton.getVisibility() == 0) {
                        z2 = true;
                    }
                    if (!z || z2) {
                        accessibilityNodeInfo.setCheckable(true);
                        accessibilityNodeInfo.setChecked(!z ? qh2Var.a.q : radioButton.f);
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
        accessibilityNodeInfo.setChecked(!z ? qh2Var.a.q : radioButton.f);
        accessibilityNodeInfo.setClassName(!z ? "android.widget.CheckBox" : "android.widget.RadioButton");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M((!this.r || this.s) ? 56.0f : 62.0f), TLObject.FLAG_30));
        if (this.s || !this.r) {
            return;
        }
        Path path = this.F;
        if (path == null) {
            this.F = new Path();
        } else {
            path.rewind();
        }
        float M = ve6.a0 ? gl.M(31.0f) : getMeasuredWidth() - gl.M(31.0f);
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float f = ve6.a0 ? -1.0f : 1.0f;
        this.F.moveTo(M, measuredHeight - gl.M(6.0f));
        this.F.lineTo((f * gl.M(6.0f)) + M, measuredHeight);
        this.F.lineTo(M, measuredHeight + gl.M(6.0f));
        if (this.G == null) {
            Paint paint = new Paint(1);
            this.G = paint;
            paint.setStyle(Paint.Style.STROKE);
            this.G.setStrokeCap(Paint.Cap.ROUND);
        }
        this.G.setStrokeWidth(gl.O(1.86f));
        this.G.setColor(ctb.p1(0.3f, ctb.v0(ctb.G6, this.a)));
    }

    public void set(Object obj) {
        boolean z = obj instanceof TLRPC.User;
        dra draVar = this.d;
        if (z) {
            draVar.setTypeface(gl.o());
            draVar.setTranslationX(0.0f);
            setUser((TLRPC.User) obj);
        } else if (obj instanceof TLRPC.Chat) {
            draVar.setTypeface(gl.o());
            draVar.setTranslationX(0.0f);
            a(0, (TLRPC.Chat) obj);
        } else if (obj instanceof String) {
            draVar.setTypeface(null);
            draVar.setTranslationX((-gl.M(52.0f)) * (ve6.a0 ? -1 : 1));
            draVar.l((String) obj, false);
        }
    }

    public void setDivider(boolean z) {
        this.E = z;
        setWillNotDraw(!z && (this.s || !this.r));
    }

    public void setRedCheckbox(boolean z) {
        this.f.b(z ? ctb.nk : ctb.B5, ctb.j7, ctb.C5);
    }

    public void setUser(TLRPC.User user) {
        this.y = user == null ? 0L : user.id;
        bc0 bc0Var = this.b;
        bc0Var.q(user);
        int M = gl.M(20.0f);
        ne0 ne0Var = this.c;
        ne0Var.setRoundRadius(M);
        ne0Var.g(user, bc0Var);
        String r = ogc.r(user);
        dra draVar = this.d;
        draVar.l(m00.f(draVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        ysb ysbVar = this.a;
        dra draVar2 = this.e;
        if (z) {
            setSubtitle(ve6.M0(2131742993, null));
            aub.W(draVar2, ctb.r5, ysbVar);
        } else {
            setSubtitle(ve6.d0(bgc.t0, user, zArr, null));
            aub.W(draVar2, zArr[0] ? ctb.n5 : ctb.r5, ysbVar);
        }
        int i = this.s ? 0 : 8;
        qh2 qh2Var = this.f;
        qh2Var.setVisibility(i);
        qh2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override // vsb
    public final void updateColors() {
        try {
            Paint paint = this.G;
            if (paint != null) {
                paint.setColor(ctb.p1(0.3f, ctb.v0(ctb.G6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }
}
