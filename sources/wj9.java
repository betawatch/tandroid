// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.CharacterStyle;
import android.text.style.StyleSpan;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.CheckBoxBase;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract class wj9 implements pj7 {
    public boolean H;
    public int I;
    public int J;
    public TLObject K;
    public boolean M;
    public u51 N;
    public rj7 O;
    public String P;
    public boolean Q;
    public ck9 R;
    public float S;
    public int T;
    public float U;
    public int V;
    public int Y;
    public int Z;
    public final al9 a;
    public int a0;
    public final Rect b;
    public View b0;
    public final int c;
    public StaticLayout d;
    public float e;
    public int f;
    public int h;
    public int n;
    public CheckBoxBase r;
    public float s;
    public int w;
    public boolean x;
    public boolean y;
    public final RectF L = new RectF();
    public boolean W = true;
    public boolean X = true;

    public wj9(al9 al9Var, Rect rect, int i) {
        this.a = al9Var;
        this.b = new Rect(rect);
        this.c = (i - rect.left) - rect.right;
    }

    public static CharSequence i0(CharSequence charSequence) {
        if (!(charSequence instanceof Spanned)) {
            return charSequence;
        }
        Spanned spanned = (Spanned) charSequence;
        jte[] jteVarArr = (jte[]) spanned.getSpans(0, spanned.length(), jte.class);
        if (jteVarArr == null || jteVarArr.length == 0) {
            return charSequence;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(charSequence);
        Arrays.sort(jteVarArr, new yn(spanned, (byte) 2));
        for (jte jteVar : jteVarArr) {
            int spanStart = spanned.getSpanStart(jteVar);
            int spanEnd = spanned.getSpanEnd(jteVar);
            if (spanStart >= 0 && spanEnd >= 0 && spanStart <= spanEnd && spanEnd <= spannableStringBuilder.length()) {
                String str = jteVar.a;
                if (str == null) {
                    str = "";
                }
                spannableStringBuilder.replace(spanStart, spanEnd, (CharSequence) str);
            }
        }
        return spannableStringBuilder;
    }

    public static void m(SpannableStringBuilder spannableStringBuilder, zk9 zk9Var, zk9[] zk9VarArr) {
        StaticLayout staticLayout;
        StaticLayout staticLayout2;
        if (zk9Var != null && (staticLayout2 = zk9Var.b) != null && !TextUtils.isEmpty(staticLayout2.getText())) {
            spannableStringBuilder.append(i0(staticLayout2.getText()));
            return;
        }
        if (zk9VarArr != null) {
            for (zk9 zk9Var2 : zk9VarArr) {
                if (zk9Var2 != null && (staticLayout = zk9Var2.b) != null && !TextUtils.isEmpty(staticLayout.getText())) {
                    if (spannableStringBuilder.length() > 0 && spannableStringBuilder.charAt(spannableStringBuilder.length() - 1) != '\n') {
                        spannableStringBuilder.append('\n');
                    }
                    spannableStringBuilder.append(i0(staticLayout.getText()));
                }
            }
        }
    }

    public float A() {
        return 1.0f;
    }

    public void B(int i, Rect rect) {
        int i2 = this.b.left;
        float f = this.S;
        rect.set(i2, (int) f, this.c + i2, (int) (f + J()));
    }

    public int C() {
        return 0;
    }

    public CharSequence D() {
        return null;
    }

    public CharSequence E(int i) {
        return null;
    }

    public final RectF G() {
        al9 al9Var = this.a;
        float textY = al9Var.E.getTextY() + this.S;
        Rect rect = this.b;
        float f = textY + rect.top;
        return new RectF(pm.M(4.0f) + (al9Var.E.getTextX() - al9Var.S), f, ((al9Var.E.getTextX() + al9Var.C) + al9Var.T) - pm.M(4.0f), ((J() + f) - rect.top) - rect.bottom);
    }

    public final boolean H() {
        TLObject tLObject = this.K;
        if (tLObject instanceof skc) {
            return ((skc) tLObject).checked;
        }
        if (tLObject instanceof xkc) {
            return ((xkc) tLObject).checked;
        }
        CheckBoxBase checkBoxBase = this.r;
        return checkBoxBase != null && checkBoxBase.q;
    }

    public int I() {
        return 0;
    }

    public int J() {
        Rect rect = this.b;
        return pm.M(62.0f) + rect.top + rect.bottom;
    }

    public int K() {
        return L();
    }

    public int L() {
        Rect rect = this.b;
        return rect.left + this.c + rect.right;
    }

    public ote[] M() {
        return null;
    }

    public final boolean N(int i) {
        return this.r != null && i == 0 && H();
    }

    public final boolean O(int i) {
        return this.r == null || i != 0 || p();
    }

    public final boolean P(int i) {
        return (this.r == null || i != 0) && (this instanceof ck9);
    }

    public boolean Q() {
        return false;
    }

    public final boolean R() {
        int indexOf;
        al9 al9Var = this.a;
        if (al9Var.h.isEmpty() || (indexOf = al9Var.g.indexOf(this)) < 0) {
            return false;
        }
        for (int i = 0; i < al9Var.h.size(); i++) {
            tj9 tj9Var = (tj9) al9Var.h.get(i);
            if (indexOf >= tj9Var.a && indexOf <= tj9Var.b) {
                return true;
            }
        }
        return false;
    }

    public final boolean S() {
        ck9 ck9Var = this.R;
        if (ck9Var == null) {
            return true;
        }
        if (ck9Var.c0.open) {
            return ck9Var.S();
        }
        return false;
    }

    public boolean V(int i, View view) {
        return false;
    }

    public void Y(Canvas canvas, int i, float f) {
        X(canvas);
    }

    public boolean Z(MotionEvent motionEvent) {
        return false;
    }

    @Override // pj7
    public Layout a() {
        return null;
    }

    public void a0(int i, int i2, int i3) {
        this.Y = i;
        this.Z = i2;
        this.a0 = i3;
        ote[] M = M();
        if (M != null) {
            for (ote oteVar : M) {
                if (oteVar instanceof zk9) {
                    zk9 zk9Var = (zk9) oteVar;
                    zk9Var.c = i - zk9Var.f;
                    zk9Var.d = i2;
                    zk9Var.e = i3;
                }
            }
        }
    }

    public final void b0(boolean z) {
        View view = this.b0;
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
                parent.requestDisallowInterceptTouchEvent(z);
            }
        }
    }

    public final void c(boolean z) {
        b0(z);
    }

    public final void c0(TLObject tLObject, boolean z) {
        this.K = tLObject;
        if (this.r == null) {
            CheckBoxBase checkBoxBase = new CheckBoxBase(20, this.a.D, null);
            this.r = checkBoxBase;
            checkBoxBase.h(eve.Ql, eve.t5, eve.e7);
            this.r.d(10);
            this.r.k(true);
            this.r.i(pm.M(5.0f));
        }
        this.r.f(-1, z, false);
        h0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d0(String str) {
        String str2;
        al9 al9Var = this.a;
        al9Var.x.setTextSize(pm.M(yda.S0));
        Layout a = a();
        CharSequence text = a == null ? null : a.getText();
        if (!TextUtils.isEmpty(str) && (text instanceof Spanned) && text.length() > 0) {
            for (xk9 xk9Var : (xk9[]) ((Spanned) text).getSpans(0, 1, xk9.class)) {
                if (TLObject.hasFlag(xk9Var.b, 16)) {
                    SpannableString spannableString = new SpannableString(str);
                    spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                    str2 = spannableString;
                    break;
                }
            }
        }
        str2 = str;
        int i = this.n;
        if (i <= 0) {
            boolean H = al9Var.H();
            Rect rect = this.b;
            i = Math.max(H ? rect.right : rect.left, pm.M(al9Var.M + 4));
        }
        this.d = new StaticLayout(str2, al9Var.x, i, al9Var.H() ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_OPPOSITE, 1.0f, 0.0f, false);
        this.f = pm.M(al9Var.M + 4);
        this.h = 0;
        for (int i2 = 0; i2 < this.d.getLineCount(); i2++) {
            this.f = Math.min(this.f, (int) this.d.getLineLeft(i2));
            this.h = Math.max(this.h, (int) this.d.getLineRight(i2));
        }
        h0();
    }

    @Override // pj7
    public final boolean e() {
        return this.Q;
    }

    public void e0() {
        this.U = this.S;
        this.V = this.T;
        this.X = this.W;
    }

    public final void f0() {
        if (p()) {
            al9 al9Var = this.a;
            if (!rd7.w1(al9Var.a).I4()) {
                new gn8(43, al9Var.D, al9Var.E.getContext()).show();
                return;
            }
            boolean z = !H();
            TLObject tLObject = this.K;
            if (tLObject instanceof skc) {
                ((skc) tLObject).checked = z;
            } else if (tLObject instanceof xkc) {
                ((xkc) tLObject).checked = z;
            }
            View view = al9Var.Q;
            if (view != null) {
                this.r.a = view;
            }
            this.r.f(-1, z, true);
            View view2 = al9Var.Q;
            if (view2 != null) {
                view2.invalidate();
            }
            View view3 = al9Var.Q;
            if (view3 != null) {
                view3.performHapticFeedback(3, 2);
            }
            al9Var.F.W0(al9Var.E, new hu7((Object) this, z, (byte) 7));
        }
    }

    @Override // pj7
    public final View g() {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0073 A[Catch: all -> 0x009a, TryCatch #0 {all -> 0x009a, blocks: (B:3:0x000d, B:5:0x0011, B:9:0x002a, B:11:0x0030, B:13:0x0036, B:15:0x003a, B:17:0x0043, B:18:0x0046, B:20:0x004a, B:24:0x004e, B:29:0x0058, B:31:0x005e, B:37:0x006d, B:39:0x0073, B:41:0x0078, B:42:0x007b, B:44:0x007f, B:47:0x008c), top: B:2:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078 A[Catch: all -> 0x009a, TryCatch #0 {all -> 0x009a, blocks: (B:3:0x000d, B:5:0x0011, B:9:0x002a, B:11:0x0030, B:13:0x0036, B:15:0x003a, B:17:0x0043, B:18:0x0046, B:20:0x004a, B:24:0x004e, B:29:0x0058, B:31:0x005e, B:37:0x006d, B:39:0x0073, B:41:0x0078, B:42:0x007b, B:44:0x007f, B:47:0x008c), top: B:2:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007f A[Catch: all -> 0x009a, TRY_LEAVE, TryCatch #0 {all -> 0x009a, blocks: (B:3:0x000d, B:5:0x0011, B:9:0x002a, B:11:0x0030, B:13:0x0036, B:15:0x003a, B:17:0x0043, B:18:0x0046, B:20:0x004a, B:24:0x004e, B:29:0x0058, B:31:0x005e, B:37:0x006d, B:39:0x0073, B:41:0x0078, B:42:0x007b, B:44:0x007f, B:47:0x008c), top: B:2:0x000d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean g0(MotionEvent motionEvent) {
        boolean z;
        u51 u51Var;
        View view;
        View view2;
        Rect rect = this.b;
        motionEvent.offsetLocation(-rect.left, -rect.top);
        try {
            if (this.r != null) {
                int actionMasked = motionEvent.getActionMasked();
                boolean contains = this.L.contains(motionEvent.getX(), motionEvent.getY());
                al9 al9Var = this.a;
                if (actionMasked == 0) {
                    if (contains && p()) {
                        this.M = true;
                        u51 u51Var2 = this.N;
                        if (u51Var2 == null && (view2 = al9Var.Q) != null) {
                            u51Var2 = new u51(view2);
                            this.N = u51Var2;
                        }
                        if (u51Var2 != null) {
                            u51Var2.c(true);
                        }
                        View view3 = al9Var.Q;
                        if (view3 != null) {
                            view3.invalidate();
                        }
                        return true;
                    }
                } else if (this.M) {
                    if (actionMasked != 2) {
                        if (actionMasked != 1) {
                            if (actionMasked == 3) {
                            }
                        } else if (contains) {
                            z = true;
                            this.M = false;
                            u51Var = this.N;
                            if (u51Var != null) {
                                u51Var.c(false);
                            }
                            if (z) {
                                f0();
                            }
                            view = al9Var.Q;
                            if (view != null) {
                                view.invalidate();
                            }
                        }
                        z = false;
                        this.M = false;
                        u51Var = this.N;
                        if (u51Var != null) {
                        }
                        if (z) {
                        }
                        view = al9Var.Q;
                        if (view != null) {
                        }
                    } else if (!contains) {
                        this.M = false;
                        u51 u51Var3 = this.N;
                        if (u51Var3 != null) {
                            u51Var3.c(false);
                        }
                    }
                    return true;
                }
            }
            return Z(motionEvent);
        } finally {
            motionEvent.offsetLocation(rect.left, rect.top);
        }
    }

    @Override // pj7
    public final String h() {
        return this.P;
    }

    public final void h0() {
        StaticLayout staticLayout = this.d;
        Rect rect = this.b;
        al9 al9Var = this.a;
        if (staticLayout != null) {
            if (a() == null || a().getLineCount() <= 0 || this.d.getLineCount() <= 0) {
                this.e = (Math.min(pm.M(al9Var.M + 14), (J() - rect.top) - rect.bottom) - this.d.getHeight()) / 2.0f;
            } else {
                this.e = (a().getLineBaseline(0) + I()) - this.d.getLineBaseline(0);
            }
        }
        if (this.r != null) {
            if (a() == null || a().getLineCount() <= 0) {
                this.s = (Math.min(pm.M(al9Var.M + 14), (J() - rect.top) - rect.bottom) - pm.M(20.0f)) / 2.0f;
            } else {
                this.s = (a().getLineBaseline(0) + I()) - (pm.M(20.0f) * 0.7f);
            }
        }
    }

    public final void n(View view) {
        View view2 = this.b0;
        if (view2 == view) {
            return;
        }
        if (view2 != null) {
            W();
            CheckBoxBase checkBoxBase = this.r;
            if (checkBoxBase != null) {
                checkBoxBase.l = false;
            }
            this.b0 = null;
        }
        this.b0 = view;
        CheckBoxBase checkBoxBase2 = this.r;
        if (checkBoxBase2 != null) {
            checkBoxBase2.a = view;
            checkBoxBase2.l = true;
        }
        U();
    }

    public final boolean p() {
        al9 al9Var;
        nb2 nb2Var;
        gb2 gb2Var;
        return (this.r == null || this.K == null || (nb2Var = (al9Var = this.a).E) == null || (gb2Var = al9Var.F) == null || !gb2Var.Y0(nb2Var)) ? false : true;
    }

    public void q(ArrayList arrayList) {
        arrayList.add(this);
    }

    public void r(Canvas canvas) {
        s(canvas, TLObject.FLAG_31, 0.0f);
    }

    public final void s(Canvas canvas, int i, float f) {
        float O;
        float f2;
        canvas.save();
        Rect rect = this.b;
        canvas.translate(rect.left, rect.top);
        al9 al9Var = this.a;
        boolean H = al9Var.H();
        TextPaint textPaint = al9Var.x;
        float M = (((al9Var.C + al9Var.T) - pm.M(14.0f)) - rect.right) - rect.left;
        if (this.d != null) {
            textPaint.setTextSize(pm.M(yda.S0));
            textPaint.setColor(eve.u0(al9Var.D() ? eve.Qc : eve.Pc, al9Var.D));
            canvas.save();
            if (!this.x && !this.y) {
                float O2 = pm.O(5.0f);
                if (H) {
                    O = (this.n + M) - pm.O(0.5f);
                    f2 = O2 / 2.0f;
                } else {
                    O = (O2 / 2.0f) + pm.O(0.5f);
                    f2 = this.n;
                }
                canvas.drawCircle(O - f2, (this.e + this.d.getLineBaseline(0)) - (pm.M(yda.S0) * 0.35f), O2 / 2.0f, textPaint);
            } else if (H) {
                canvas.translate(((pm.M(0.0f) + M) - this.f) + (this.r != null ? pm.M(26.0f) : 0), this.e);
                this.d.draw(canvas);
            } else {
                canvas.translate((pm.M(0.0f) - this.n) - this.f, this.e);
                this.d.draw(canvas);
            }
            canvas.restore();
        }
        if (this.r != null) {
            int M2 = H ? (int) (M + pm.M(6.0f)) : -pm.M(26.0f);
            this.L.set(M2 - pm.M(6.0f), this.s - pm.M(6.0f), pm.M(6.0f) + pm.M(20.0f) + M2, this.s + pm.M(20.0f) + pm.M(6.0f));
            View view = al9Var.Q;
            if (view != null) {
                CheckBoxBase checkBoxBase = this.r;
                if (checkBoxBase.a == null) {
                    checkBoxBase.a = view;
                }
            }
            u51 u51Var = this.N;
            float a = u51Var != null ? u51Var.a(0.1f) : 1.0f;
            canvas.save();
            canvas.scale(a, a, pm.M(10.0f) + M2, this.s + pm.M(10.0f));
            this.r.e(M2, (int) this.s, pm.M(20.0f), pm.M(20.0f));
            this.r.a(canvas);
            canvas.restore();
        }
        if (i == Integer.MIN_VALUE) {
            X(canvas);
        } else {
            Y(canvas, i, f);
        }
        canvas.restore();
    }

    public boolean t(Canvas canvas, ColorFilter colorFilter) {
        zk9 zk9Var;
        ln lnVar;
        ote[] M = M();
        if (M == null) {
            return false;
        }
        boolean z = false;
        for (ote oteVar : M) {
            if ((oteVar instanceof zk9) && (lnVar = (zk9Var = (zk9) oteVar).I) != null && !lnVar.a.isEmpty()) {
                canvas.save();
                canvas.translate(zk9Var.c, zk9Var.d - this.S);
                pn.drawAnimatedEmojis(canvas, zk9Var.b, zk9Var.I, 0.0f, zk9Var.x, 0.0f, 0.0f, 0.0f, 1.0f, colorFilter);
                canvas.restore();
                z = true;
            }
        }
        return z;
    }

    public void u(Canvas canvas) {
        rj7 rj7Var = this.O;
        if (rj7Var != null && rj7Var.h && rj7Var.d(this) >= 0) {
            if (!rj7Var.i(this)) {
                return;
            }
            if (rj7Var.g(this)) {
                s(canvas, rj7Var.g(this) ? rj7Var.e : -1, rj7Var.g(this) ? rj7Var.f : 0.0f);
                return;
            }
            float c = rj7Var.c(this);
            if (c <= 0.0f) {
                return;
            }
            if (c < 1.0f) {
                Rect rect = this.b;
                int saveLayerAlpha = canvas.saveLayerAlpha(0.0f, 0.0f, rect.left + this.c + rect.right, J(), (int) (c * 255.0f));
                r(canvas);
                canvas.restoreToCount(saveLayerAlpha);
                return;
            }
        }
        r(canvas);
    }

    public boolean v(CharacterStyle characterStyle, int i, pj9 pj9Var) {
        ote[] M = M();
        if (M != null) {
            for (ote oteVar : M) {
                if (oteVar instanceof zk9) {
                    if (((zk9) oteVar).o(characterStyle, pj9Var)) {
                        Rect rect = this.b;
                        pj9Var.e = rect.left - r4.f;
                        pj9Var.f = i + rect.top;
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean w() {
        return K() >= L();
    }

    public final void x(int i, Rect rect) {
        CheckBoxBase checkBoxBase = this.r;
        if (checkBoxBase == null || i != 0) {
            B(i - (checkBoxBase == null ? 0 : 1), rect);
        } else {
            int i2 = this.b.left;
            float f = this.S;
            rect.set(i2, (int) f, this.c + i2, (int) (f + J()));
        }
        al9 al9Var = this.a;
        int i3 = -al9Var.S;
        int i4 = al9Var.C + al9Var.T;
        int min = Math.min(i4, Math.max(rect.left, i3));
        rect.left = min;
        rect.right = Math.max(min, Math.min(rect.right, i4));
    }

    public final CharSequence y(int i) {
        StaticLayout staticLayout;
        CheckBoxBase checkBoxBase = this.r;
        if (checkBoxBase == null || i != 0) {
            return E(i - (checkBoxBase == null ? 0 : 1));
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        CharSequence text = (!this.x || (staticLayout = this.d) == null) ? null : staticLayout.getText();
        CharSequence z = z();
        if (!TextUtils.isEmpty(text)) {
            spannableStringBuilder.append(text).append(' ');
        }
        if (!TextUtils.isEmpty(z)) {
            spannableStringBuilder.append(z).append(", ");
        }
        l(spannableStringBuilder);
        return spannableStringBuilder.length() > 0 ? spannableStringBuilder : md6.M0(2131754899, null);
    }

    public CharSequence z() {
        int i = this.I;
        String M0 = i == 0 ? null : md6.M0(i, null);
        int i2 = this.J;
        String M02 = i2 != 0 ? md6.M0(i2, null) : null;
        return TextUtils.isEmpty(M0) ? M02 : TextUtils.isEmpty(M02) ? M0 : TextUtils.concat(M0, ", ", M02);
    }

    public void U() {
    }

    public void W() {
    }

    public void X(Canvas canvas) {
    }

    public void l(SpannableStringBuilder spannableStringBuilder) {
    }
}
