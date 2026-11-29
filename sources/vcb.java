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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class vcb extends FrameLayout implements tqb {
    public boolean E;
    private Path F;
    public Paint G;
    public final wqb a;
    public final rc0 b;
    public final df0 c;
    public final yoa d;
    public final yoa e;
    public final vh2 f;
    public final RadioButton h;
    public final Paint n;
    public boolean r;
    public boolean s;
    public boolean w;
    public final boolean[] x;
    public long y;

    public vcb(Context context, wqb wqbVar) {
        super(context);
        rc0 rc0Var = new rc0((wqb) null);
        this.b = rc0Var;
        this.n = new Paint(1);
        this.r = false;
        this.s = true;
        this.w = true;
        this.x = new boolean[1];
        this.a = wqbVar;
        rc0Var.r = hm.L(40.0f);
        df0 df0Var = new df0(context);
        this.c = df0Var;
        df0Var.setRoundRadius(hm.L(20.0f));
        addView(df0Var);
        yoa yoaVar = new yoa(context);
        this.d = yoaVar;
        yoaVar.setTypeface(hm.o());
        yoaVar.setTextSize(16);
        int i = brb.j5;
        asb.W(yoaVar, i, wqbVar);
        yoaVar.setGravity(nd6.a0 ? 5 : 3);
        op7.i(yoaVar);
        addView(yoaVar);
        yoa yoaVar2 = new yoa(context);
        this.e = yoaVar2;
        yoaVar2.setTextSize(14);
        asb.W(yoaVar2, i, wqbVar);
        yoaVar2.setGravity(nd6.a0 ? 5 : 3);
        op7.i(yoaVar2);
        addView(yoaVar2);
        vh2 vh2Var = new vh2(21, wqbVar, context);
        this.f = vh2Var;
        int i2 = brb.B5;
        int i3 = brb.j7;
        vh2Var.b(i2, i3, brb.C5);
        vh2Var.setDrawUnchecked(true);
        vh2Var.setDrawBackgroundAsArc(10);
        addView(vh2Var);
        vh2Var.a(false, false);
        vh2Var.setVisibility(8);
        RadioButton radioButton = new RadioButton(context);
        this.h = radioButton;
        radioButton.setSize(hm.L(20.0f));
        asb.O(radioButton, i3, brb.E5, wqbVar);
        addView(radioButton);
        radioButton.setVisibility(8);
        f();
    }

    private void setSubtitle(CharSequence charSequence) {
        yoa yoaVar = this.e;
        yoa yoaVar2 = this.d;
        if (charSequence == null) {
            yoaVar2.setTranslationY(0.0f);
            yoaVar.setVisibility(8);
        } else {
            yoaVar2.setTranslationY(hm.L(-9.0f));
            yoaVar.setTranslationY(hm.L(12.0f));
            yoaVar.l(charSequence, false);
            yoaVar.setVisibility(0);
        }
    }

    public final void a(int i, TLRPC.Chat chat) {
        String H;
        this.y = chat == null ? 0L : -chat.id;
        rc0 rc0Var = this.b;
        rc0Var.p(chat);
        int L = hm.L(de2.c0(chat) ? 12.0f : 20.0f);
        df0 df0Var = this.c;
        df0Var.setRoundRadius(L);
        df0Var.g(chat, rc0Var);
        String str = chat.title;
        yoa yoaVar = this.d;
        yoaVar.l(b10.f(yoaVar, str, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        if (this.r) {
            if (i <= 0) {
                i = chat.participants_count;
            }
            boolean V = de2.V(chat);
            if (i >= 1) {
                H = nd6.G(i, V ? "Subscribers" : "Members", new Object[0]);
            } else {
                H = nd6.M0(V ? 2131751323 : 2131754872, null);
            }
        } else {
            H = (!de2.T(chat) || chat.megagroup) ? i >= 1 ? nd6.H(',', "Members", i - 1) : chat.has_geo ? nd6.M0(2131748364, null) : !de2.t0(chat) ? nd6.M0(2131748363, null).toLowerCase() : nd6.M0(2131748360, null).toLowerCase() : i >= 1 ? nd6.H(',', "Subscribers", i - 1) : !de2.t0(chat) ? nd6.M0(2131752267, null).toLowerCase() : nd6.M0(2131752256, null).toLowerCase();
        }
        setSubtitle(H);
        asb.W(this.e, zArr[0] ? brb.n5 : brb.r5, this.a);
        this.f.setVisibility(this.s ? 0 : 8);
        this.h.setVisibility(8);
        b(false, i > 200 ? 0.3f : 1.0f);
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.G6));
    }

    public final void b(boolean z, float f) {
        RadioButton radioButton = this.h;
        vh2 vh2Var = this.f;
        if (!z) {
            vh2Var.animate().cancel();
            vh2Var.setAlpha(f);
            radioButton.animate().cancel();
            radioButton.setAlpha(f);
            return;
        }
        if (Math.abs(vh2Var.getAlpha() - f) > 0.1d) {
            vh2Var.animate().cancel();
            vh2Var.animate().alpha(f).start();
        }
        if (Math.abs(radioButton.getAlpha() - f) > 0.1d) {
            radioButton.animate().cancel();
            radioButton.animate().alpha(f).start();
        }
    }

    public final void c(boolean z, boolean z2) {
        vh2 vh2Var = this.f;
        if (vh2Var.getVisibility() == 0) {
            vh2Var.a(z, z2);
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
        wqb wqbVar = this.a;
        yoa yoaVar = this.d;
        yoa yoaVar2 = this.e;
        rc0 rc0Var = this.b;
        if (i == 4) {
            yoaVar.l(nd6.M0(2131744150, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(b10.f(yoaVar2, nd6.a0(null, null, 2131744146, nec.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(nd6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(nd6.M0(2131744151, null)));
            }
            asb.W(yoaVar2, brb.n5, wqbVar);
            rc0Var.f(7);
            rc0Var.h(-15292942, -15630089);
        } else if (i == 2) {
            yoaVar.l(nd6.M0(2131744152, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(b10.f(yoaVar2, nd6.a0(null, null, 2131744146, nec.r(user)), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(nd6.G(i2, "StoryPrivacyOptionExcludePeople", new Object[0])));
            } else {
                setSubtitle(g(nd6.M0(2131744151, null)));
            }
            asb.W(yoaVar2, brb.n5, wqbVar);
            rc0Var.f(4);
            rc0Var.h(-3905294, -6923014);
        } else if (i == 1) {
            yoaVar.l(nd6.M0(2131744154, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(b10.f(yoaVar2, nec.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(nd6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(nd6.M0(2131744153, null)));
            }
            asb.W(yoaVar2, brb.n5, wqbVar);
            rc0Var.f(15);
            rc0Var.h(-7808710, -13781445);
        } else if (i == 3) {
            yoaVar.l(nd6.M0(2131744142, null), false);
            if (i2 == 1 && user != null) {
                setSubtitle(g(b10.f(yoaVar2, nec.r(user), false, null, 0)));
            } else if (i2 > 0) {
                setSubtitle(g(nd6.G(i2, "StoryPrivacyOptionPeople", new Object[0])));
            } else {
                setSubtitle(g(nd6.M0(2131744141, null)));
            }
            asb.W(yoaVar2, brb.n5, wqbVar);
            rc0Var.f(6);
            rc0Var.h(-18621, -618956);
        }
        this.f.setVisibility(8);
        this.h.setVisibility(this.s ? 0 : 8);
        df0 df0Var = this.c;
        df0Var.setImageDrawable(rc0Var);
        df0Var.setRoundRadius(hm.L(20.0f));
    }

    public final void f() {
        float f;
        float f2;
        float f3;
        int i = (nd6.a0 ? 5 : 3) | 16;
        boolean z = this.s;
        this.c.setLayoutParams(dve.d(40, 40.0f, i, z ? 53.0f : 16.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        boolean z2 = nd6.a0;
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
        this.d.setLayoutParams(dve.d(-1, -2.0f, i2, f, 0.0f, f2, 0.0f));
        boolean z3 = nd6.a0;
        int i3 = (z3 ? 5 : 3) | 16;
        if (z3) {
            f3 = 20.0f;
        } else {
            f3 = this.s ? 105 : 68;
        }
        if (z3) {
            f4 = this.s ? 105 : 68;
        }
        this.e.setLayoutParams(dve.d(-1, -2.0f, i3, f3, 0.0f, f4, 0.0f));
        this.f.setLayoutParams(dve.d(24, 24.0f, (nd6.a0 ? 5 : 3) | 16, 13.0f, 0.0f, 14.0f, 0.0f));
        this.h.setLayoutParams(dve.d(22, 22.0f, (nd6.a0 ? 5 : 3) | 16, 14.0f, 0.0f, 15.0f, 0.0f));
    }

    public final SpannableStringBuilder g(CharSequence charSequence) {
        SpannableString spannableString = new SpannableString(">");
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.attach_arrow_right);
        do2 do2Var = new do2(2, drawable);
        drawable.setBounds(0, hm.L(1.0f), hm.L(11.0f), hm.L(12.0f));
        spannableString.setSpan(do2Var, 0, spannableString.length(), 33);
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
            int v0 = brb.v0(brb.d7, this.a);
            Paint paint2 = this.n;
            paint2.setColor(v0);
            if (nd6.a0) {
                canvas2 = canvas;
                canvas2.drawRect(0.0f, getHeight() - 1, getWidth() - hm.L(105.0f), getHeight(), paint2);
            } else {
                canvas2 = canvas;
                canvas2.drawRect(hm.L(105.0f), getHeight() - 1, getWidth(), getHeight(), paint2);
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
        vh2 vh2Var = this.f;
        if (vh2Var != null) {
            try {
                if (vh2Var.getVisibility() == 0) {
                    z = true;
                    radioButton = this.h;
                    if (radioButton != null && radioButton.getVisibility() == 0) {
                        z2 = true;
                    }
                    if (!z || z2) {
                        accessibilityNodeInfo.setCheckable(true);
                        accessibilityNodeInfo.setChecked(!z ? vh2Var.a.q : radioButton.f);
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
        accessibilityNodeInfo.setChecked(!z ? vh2Var.a.q : radioButton.f);
        accessibilityNodeInfo.setClassName(!z ? "android.widget.CheckBox" : "android.widget.RadioButton");
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hm.L((!this.r || this.s) ? 56.0f : 62.0f), TLObject.FLAG_30));
        if (this.s || !this.r) {
            return;
        }
        Path path = this.F;
        if (path == null) {
            this.F = new Path();
        } else {
            path.rewind();
        }
        float L = nd6.a0 ? hm.L(31.0f) : getMeasuredWidth() - hm.L(31.0f);
        float measuredHeight = getMeasuredHeight() / 2.0f;
        float f = nd6.a0 ? -1.0f : 1.0f;
        this.F.moveTo(L, measuredHeight - hm.L(6.0f));
        this.F.lineTo((f * hm.L(6.0f)) + L, measuredHeight);
        this.F.lineTo(L, measuredHeight + hm.L(6.0f));
        if (this.G == null) {
            Paint paint = new Paint(1);
            this.G = paint;
            paint.setStyle(Paint.Style.STROKE);
            this.G.setStrokeCap(Paint.Cap.ROUND);
        }
        this.G.setStrokeWidth(hm.N(1.86f));
        this.G.setColor(brb.p1(0.3f, brb.v0(brb.G6, this.a)));
    }

    public void set(Object obj) {
        boolean z = obj instanceof TLRPC.User;
        yoa yoaVar = this.d;
        if (z) {
            yoaVar.setTypeface(hm.o());
            yoaVar.setTranslationX(0.0f);
            setUser((TLRPC.User) obj);
        } else if (obj instanceof TLRPC.Chat) {
            yoaVar.setTypeface(hm.o());
            yoaVar.setTranslationX(0.0f);
            a(0, (TLRPC.Chat) obj);
        } else if (obj instanceof String) {
            yoaVar.setTypeface(null);
            yoaVar.setTranslationX((-hm.L(52.0f)) * (nd6.a0 ? -1 : 1));
            yoaVar.l((String) obj, false);
        }
    }

    public void setDivider(boolean z) {
        this.E = z;
        setWillNotDraw(!z && (this.s || !this.r));
    }

    public void setRedCheckbox(boolean z) {
        this.f.b(z ? brb.nk : brb.B5, brb.j7, brb.C5);
    }

    public void setUser(TLRPC.User user) {
        this.y = user == null ? 0L : user.id;
        rc0 rc0Var = this.b;
        rc0Var.q(user);
        int L = hm.L(20.0f);
        df0 df0Var = this.c;
        df0Var.setRoundRadius(L);
        df0Var.g(user, rc0Var);
        String r = nec.r(user);
        yoa yoaVar = this.d;
        yoaVar.l(b10.f(yoaVar, r, false, null, 0), false);
        boolean[] zArr = this.x;
        zArr[0] = false;
        boolean z = this.r;
        wqb wqbVar = this.a;
        yoa yoaVar2 = this.e;
        if (z) {
            setSubtitle(nd6.M0(2131742969, null));
            asb.W(yoaVar2, brb.r5, wqbVar);
        } else {
            setSubtitle(nd6.d0(aec.t0, user, zArr, null));
            asb.W(yoaVar2, zArr[0] ? brb.n5 : brb.r5, wqbVar);
        }
        int i = this.s ? 0 : 8;
        vh2 vh2Var = this.f;
        vh2Var.setVisibility(i);
        vh2Var.setAlpha(1.0f);
        this.h.setVisibility(8);
    }

    @Override // tqb
    public final void updateColors() {
        try {
            Paint paint = this.G;
            if (paint != null) {
                paint.setColor(brb.p1(0.3f, brb.v0(brb.G6, this.a)));
                invalidate();
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }
}
