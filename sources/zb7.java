// default package

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zb7 implements kq7 {
    public float H;
    public dc7 I;
    public int J;
    public m61 K;
    public boolean L;
    public boolean M;
    public boolean N;
    public String O;
    public mie P;
    public int Q;
    public boolean R;
    public int S;
    public Drawable T;
    public mie U;
    public int V;
    public qw9 W;
    public Paint X;
    public boolean Y;
    public Paint Z;
    public boolean a;
    public boolean b;
    public int c;
    public StaticLayout e;
    public int f;
    public int h;
    public int n;
    public int r;
    public int s;
    public int w;
    public byte x;
    public final AtomicReference d = new AtomicReference();
    public final ArrayList y = new ArrayList();

    public static String b(String str) {
        if (str == null) {
            return null;
        }
        String replaceAll = str.toLowerCase().replaceAll("\\W|lang$", "");
        replaceAll.getClass();
        switch (replaceAll) {
            case "actionscript":
                return "ActionScript";
            case "aspnet":
                return "ASP.NET";
            case "bbcode":
                return "BBCode";
            case "csharp":
            case "cs":
                return "C#";
            case "fsharp":
                return "F#";
            case "matlab":
            case "r":
            case "tl":
            case "asm":
            case "css":
            case "csv":
            case "ini":
            case "jsx":
            case "php":
            case "qml":
            case "sql":
            case "tsx":
            case "xml":
            case "yml":
            case "glsl":
            case "hlsl":
            case "html":
            case "http":
            case "json":
            case "less":
            case "nasm":
            case "sass":
            case "scss":
            case "wasm":
            case "yaml":
            case "cobol":
            case "json5":
            case "jsonp":
                return str.toUpperCase();
            case "python":
            case "py":
                return "Python";
            case "typescript":
            case "ts":
                return "TypeScript";
            case "js":
            case "javascript":
                return "JavaScript";
            case "md":
            case "markdown":
                return "Markdown";
            case "rb":
            case "ruby":
                return "Ruby";
            case "cpp":
                return "C++";
            case "tlb":
            case "tl-b":
                return "TL-B";
            case "func":
                return "FunC";
            case "objc":
            case "objectivec":
                return "Objective-C";
            case "vbnet":
                return "VB.NET";
            case "autohotkey":
                return "AutoHotKey";
            case "visual-basic":
                return "Visual Basic";
            case "gdscript":
                return "GDScript";
            default:
                return str.substring(0, 1).toUpperCase() + str.substring(1).toLowerCase();
        }
    }

    @Override // kq7
    public final Layout a() {
        return this.e;
    }

    public final int c() {
        return nm.M(this.Y ? 28.0f : 15.0f);
    }

    public final float d(wd2 wd2Var) {
        boolean h;
        if (wd2Var.h3) {
            HashSet hashSet = wd2Var.g3;
            h = true;
            if (hashSet != null && hashSet.contains(Integer.valueOf(this.c))) {
                h = false;
            }
        } else {
            h = h();
        }
        return nm.V1(h ? 1.0f : 0.0f, h() ? 1.0f : 0.0f, wd2Var.N1);
    }

    @Override // kq7
    public final boolean e() {
        return false;
    }

    @Override // kq7
    public final View f() {
        return null;
    }

    @Override // kq7
    public final String g() {
        return null;
    }

    public final boolean h() {
        HashSet hashSet;
        dc7 dc7Var = this.I;
        return dc7Var == null || (hashSet = dc7Var.K0) == null || !hashSet.contains(Integer.valueOf(this.c));
    }

    public final int i() {
        return nm.M(this.P != null ? 32.0f : 12.0f);
    }

    public final int j() {
        StaticLayout staticLayout;
        return (this.P != null || (staticLayout = this.e) == null || staticLayout.getLineCount() == 0) ? nm.M(8.0f) + (-i()) : Math.round(((this.e.getLineBottom(0) + this.e.getLineTop(0)) / 2.0f) - (nm.M(18.0f) / 2.0f));
    }

    public final void k(Canvas canvas, float f, int i, int i2, boolean z, float f2) {
        Canvas canvas2;
        int i3;
        float f3;
        Paint paint = this.Z;
        if (paint == null) {
            paint = new Paint(1);
            this.Z = paint;
        }
        paint.setColor(yle.q1(f2, i));
        RectF rectF = nm.P;
        rectF.set(0.0f, -i(), f, nm.M(12.0f) + this.w);
        canvas.drawRoundRect(rectF, nm.M(12.0f), nm.M(12.0f), this.Z);
        int M = this.R ? nm.M(28.0f) : 0;
        mie mieVar = this.P;
        if (mieVar != null) {
            mieVar.p = zt6.A(26.0f, (int) f, M);
            canvas2 = canvas;
            i3 = i2;
            f3 = f2;
            mieVar.c(nm.M(14.0f), nm.M(17.0f) + (-i()), f3, i3, canvas2);
        } else {
            canvas2 = canvas;
            i3 = i2;
            f3 = f2;
        }
        if (this.R) {
            if (this.S != i3) {
                Drawable drawable = this.T;
                this.S = i3;
                drawable.setColorFilter(new PorterDuffColorFilter(i3, PorterDuff.Mode.SRC_IN));
            }
            this.T.setAlpha((int) (f3 * 255.0f * (z ? 0.5f : 1.0f)));
            int M2 = ((int) f) - nm.M(10.0f);
            int j = j();
            this.T.setBounds(M2 - nm.M(18.0f), j, M2, nm.M(18.0f) + j);
            this.T.draw(canvas2);
        }
    }

    public final void l(Canvas canvas, RectF rectF, int i, int i2, float f) {
        if (this.R) {
            int q1 = yle.q1(0.1f, i);
            if (this.V != q1) {
                qw9 qw9Var = this.W;
                this.V = q1;
                yle.G1(qw9Var, q1, true);
            }
            this.W.setBounds(nm.M(3.0f) + ((int) rectF.left), (int) (rectF.bottom - nm.M(38.0f)), (int) rectF.right, (int) rectF.bottom);
            int i3 = (int) (255.0f * f);
            this.W.setAlpha(i3);
            if (this.W.getCallback() != null) {
                this.W.draw(canvas);
            }
            this.X.setColor(so2.p(i2, 38));
            canvas.drawRect(rectF.left + nm.M(10.0f), (rectF.bottom - nm.M(38.0f)) - nm.i1(), rectF.right - nm.M(6.66f), rectF.bottom - nm.M(38.0f), this.X);
            float centerX = rectF.centerX() - (Math.min(rectF.width() - nm.M(12.0f), ((this.T.getIntrinsicWidth() * 0.8f) + nm.M(5.0f)) + this.U.c) / 2.0f);
            float M = rectF.bottom - (nm.M(38.0f) / 2.0f);
            if (this.S != i) {
                Drawable drawable = this.T;
                this.S = i;
                drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
            this.T.setAlpha(i3);
            this.T.setBounds((int) centerX, (int) (M - ((r1.getIntrinsicHeight() * 0.8f) / 2.0f)), (int) ((this.T.getIntrinsicWidth() * 0.8f) + centerX), (int) zt6.d(this.T.getIntrinsicHeight(), 0.8f, 2.0f, M));
            this.T.draw(canvas);
            float intrinsicWidth = (this.T.getIntrinsicWidth() * 0.8f) + nm.M(5.0f) + centerX;
            mie mieVar = this.U;
            mieVar.p = nm.M(12.0f) + ((int) (r11 - ((this.T.getIntrinsicWidth() * 0.8f) + nm.M(5.0f))));
            mieVar.c(intrinsicWidth, M, f, i, canvas);
        }
    }

    public final int m(wd2 wd2Var) {
        boolean z = this.N;
        int i = this.w;
        if (!z) {
            return i;
        }
        return nm.Y1(d(wd2Var), i, this.J);
    }

    public final boolean n(float f, float f2, float f3) {
        if (!this.R || f < f3 - nm.M(38.0f) || f > f3 || f2 < (-i())) {
            return false;
        }
        return f2 <= ((float) (nm.M(26.0f) + j()));
    }

    public final boolean o() {
        byte b = this.x;
        return (b & 1) != 0 && (b & 2) == 0;
    }

    public final void p(int i, String str, boolean z) {
        boolean z2 = i >= 75 && !z;
        this.R = z2;
        if (z2) {
            this.U = new mie(fj6.M0(2131751688, null).toUpperCase(), apa.S0 - 3, nm.o());
            Drawable e = h50.e(a.b, R.drawable.msg_copy);
            this.T = e;
            e.setColorFilter(new PorterDuffColorFilter(this.S, PorterDuff.Mode.SRC_IN));
            this.W = yle.Y(this.V, 0, 0, Math.min(5, apa.U0), 0);
            this.X = new Paint(1);
        }
        if (TextUtils.isEmpty(str)) {
            this.O = null;
            this.P = null;
            return;
        }
        this.O = str;
        String b = b(str);
        int i2 = apa.S0 - 1;
        ex8 ex8Var = gm2.a;
        mie mieVar = new mie(b, i2 - ((i <= 120 ? i > 50 ? 3 : 2 : 5) / 2), nm.o());
        this.P = mieVar;
        this.Q = nm.M(4.0f) + ((int) (mieVar.a.getTextSize() * 1.714f));
    }

    public final void q(String str, boolean z) {
        this.Y = true;
        this.R = !z;
        if (!z) {
            Drawable e = h50.e(a.b, R.drawable.msg_copy);
            this.T = e;
            e.setColorFilter(new PorterDuffColorFilter(this.S, PorterDuff.Mode.SRC_IN));
            this.W = yle.Y(this.V, 0, 0, Math.min(5, apa.U0), 0);
        }
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.O = str;
        this.P = str != null ? new mie(str, Math.max(8, apa.S0 - 4), null) : null;
        this.Q = 0;
    }

    public final float r(ArrayList arrayList) {
        zb7 zb7Var;
        if (arrayList == null) {
            return 0.0f;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size() && (zb7Var = (zb7) arrayList.get(i2)) != this; i2++) {
            i += ((zb7Var.N && zb7Var.h()) ? zb7Var.J : zb7Var.w) + zb7Var.f + zb7Var.h;
        }
        return i;
    }

    public final float s(ArrayList arrayList, wd2 wd2Var) {
        zb7 zb7Var;
        if (arrayList == null) {
            return 0.0f;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size() && (zb7Var = (zb7) arrayList.get(i2)) != this; i2++) {
            i += zb7Var.m(wd2Var) + zb7Var.f + zb7Var.h;
        }
        return i;
    }
}
