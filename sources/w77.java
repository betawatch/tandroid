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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class w77 implements em7 {
    public float H;
    public z77 I;
    public int J;
    public a61 K;
    public boolean L;
    public boolean M;
    public boolean N;
    public String O;
    public ore P;
    public int Q;
    public boolean R;
    public int S;
    public Drawable T;
    public ore U;
    public int V;
    public rq9 W;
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

    @Override // em7
    public final Layout a() {
        return this.e;
    }

    public final int c() {
        return pm.M(this.Y ? 28.0f : 15.0f);
    }

    public final float d(nc2 nc2Var) {
        boolean h;
        if (nc2Var.h3) {
            HashSet hashSet = nc2Var.g3;
            h = true;
            if (hashSet != null && hashSet.contains(Integer.valueOf(this.c))) {
                h = false;
            }
        } else {
            h = h();
        }
        return pm.V1(h ? 1.0f : 0.0f, h() ? 1.0f : 0.0f, nc2Var.N1);
    }

    @Override // em7
    public final boolean e() {
        return false;
    }

    @Override // em7
    public final View f() {
        return null;
    }

    @Override // em7
    public final String g() {
        return null;
    }

    public final boolean h() {
        HashSet hashSet;
        z77 z77Var = this.I;
        return z77Var == null || (hashSet = z77Var.K0) == null || !hashSet.contains(Integer.valueOf(this.c));
    }

    public final int i() {
        return pm.M(this.P != null ? 32.0f : 12.0f);
    }

    public final int j() {
        StaticLayout staticLayout;
        return (this.P != null || (staticLayout = this.e) == null || staticLayout.getLineCount() == 0) ? pm.M(8.0f) + (-i()) : Math.round(((this.e.getLineBottom(0) + this.e.getLineTop(0)) / 2.0f) - (pm.M(18.0f) / 2.0f));
    }

    public final int k() {
        Drawable drawable;
        if (this.U == null || (drawable = this.T) == null) {
            return 0;
        }
        return (int) Math.ceil((drawable.getIntrinsicWidth() * 0.8f) + pm.M(5.0f) + this.U.c + pm.M(24.0f));
    }

    public final void l(Canvas canvas, float f, int i, int i2, boolean z, float f2) {
        Canvas canvas2;
        int i3;
        float f3;
        Paint paint = this.Z;
        if (paint == null) {
            paint = new Paint(1);
            this.Z = paint;
        }
        paint.setColor(ave.q1(f2, i));
        RectF rectF = pm.P;
        rectF.set(0.0f, -i(), f, pm.M(12.0f) + this.w);
        canvas.drawRoundRect(rectF, pm.M(12.0f), pm.M(12.0f), this.Z);
        int M = this.R ? pm.M(28.0f) : 0;
        ore oreVar = this.P;
        if (oreVar != null) {
            oreVar.p = zo6.A(26.0f, (int) f, M);
            canvas2 = canvas;
            i3 = i2;
            f3 = f2;
            oreVar.c(pm.M(14.0f), pm.M(17.0f) + (-i()), f3, i3, canvas2);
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
            int M2 = ((int) f) - pm.M(10.0f);
            int j = j();
            this.T.setBounds(M2 - pm.M(18.0f), j, M2, pm.M(18.0f) + j);
            this.T.draw(canvas2);
        }
    }

    public final void m(Canvas canvas, RectF rectF, int i, int i2, float f) {
        if (this.R) {
            int q1 = ave.q1(0.1f, i);
            if (this.V != q1) {
                rq9 rq9Var = this.W;
                this.V = q1;
                ave.G1(rq9Var, q1, true);
            }
            this.W.setBounds(pm.M(3.0f) + ((int) rectF.left), (int) (rectF.bottom - pm.M(38.0f)), (int) rectF.right, (int) rectF.bottom);
            int i3 = (int) (255.0f * f);
            this.W.setAlpha(i3);
            if (this.W.getCallback() != null) {
                this.W.draw(canvas);
            }
            this.X.setColor(en2.p(i2, 38));
            canvas.drawRect(rectF.left + pm.M(10.0f), (rectF.bottom - pm.M(38.0f)) - pm.i1(), rectF.right - pm.M(6.66f), rectF.bottom - pm.M(38.0f), this.X);
            float centerX = rectF.centerX() - (Math.min(rectF.width() - pm.M(12.0f), ((this.T.getIntrinsicWidth() * 0.8f) + pm.M(5.0f)) + this.U.c) / 2.0f);
            float M = rectF.bottom - (pm.M(38.0f) / 2.0f);
            if (this.S != i) {
                Drawable drawable = this.T;
                this.S = i;
                drawable.setColorFilter(new PorterDuffColorFilter(i, PorterDuff.Mode.SRC_IN));
            }
            this.T.setAlpha(i3);
            this.T.setBounds((int) centerX, (int) (M - ((r1.getIntrinsicHeight() * 0.8f) / 2.0f)), (int) ((this.T.getIntrinsicWidth() * 0.8f) + centerX), (int) zo6.e(this.T.getIntrinsicHeight(), 0.8f, 2.0f, M));
            this.T.draw(canvas);
            float intrinsicWidth = (this.T.getIntrinsicWidth() * 0.8f) + pm.M(5.0f) + centerX;
            ore oreVar = this.U;
            oreVar.p = pm.M(12.0f) + ((int) (r11 - ((this.T.getIntrinsicWidth() * 0.8f) + pm.M(5.0f))));
            oreVar.c(intrinsicWidth, M, f, i, canvas);
        }
    }

    public final int n(nc2 nc2Var) {
        boolean z = this.N;
        int i = this.w;
        if (!z) {
            return i;
        }
        return pm.Y1(d(nc2Var), i, this.J);
    }

    public final boolean o(float f, float f2, float f3) {
        if (!this.R || f < f3 - pm.M(38.0f) || f > f3 || f2 < (-i())) {
            return false;
        }
        return f2 <= ((float) (pm.M(26.0f) + j()));
    }

    public final boolean p() {
        byte b = this.x;
        return (b & 1) != 0 && (b & 2) == 0;
    }

    public final void q(int i, String str, boolean z) {
        boolean z2 = i >= 75 && !z;
        this.R = z2;
        if (z2) {
            this.U = new ore(rf6.M0(2131751688, null).toUpperCase(), oia.S0 - 3, pm.o());
            Drawable e = c50.e(a.b, R.drawable.msg_copy);
            this.T = e;
            e.setColorFilter(new PorterDuffColorFilter(this.S, PorterDuff.Mode.SRC_IN));
            this.W = ave.Y(this.V, 0, 0, Math.min(5, oia.U0), 0);
            this.X = new Paint(1);
        }
        if (TextUtils.isEmpty(str)) {
            this.O = null;
            this.P = null;
            return;
        }
        this.O = str;
        String b = b(str);
        int i2 = oia.S0 - 1;
        fs8 fs8Var = tk2.a;
        ore oreVar = new ore(b, i2 - ((i <= 120 ? i > 50 ? 3 : 2 : 5) / 2), pm.o());
        this.P = oreVar;
        this.Q = pm.M(4.0f) + ((int) (oreVar.a.getTextSize() * 1.714f));
    }

    public final void r(String str, boolean z) {
        this.Y = true;
        this.R = !z;
        if (!z) {
            Drawable e = c50.e(a.b, R.drawable.msg_copy);
            this.T = e;
            e.setColorFilter(new PorterDuffColorFilter(this.S, PorterDuff.Mode.SRC_IN));
            this.W = ave.Y(this.V, 0, 0, Math.min(5, oia.U0), 0);
        }
        if (TextUtils.isEmpty(str)) {
            str = null;
        }
        this.O = str;
        this.P = str != null ? new ore(str, Math.max(8, oia.S0 - 4), null) : null;
        this.Q = 0;
    }

    public final float s(ArrayList arrayList) {
        w77 w77Var;
        if (arrayList == null) {
            return 0.0f;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size() && (w77Var = (w77) arrayList.get(i2)) != this; i2++) {
            i += ((w77Var.N && w77Var.h()) ? w77Var.J : w77Var.w) + w77Var.f + w77Var.h;
        }
        return i;
    }

    public final float t(ArrayList arrayList, nc2 nc2Var) {
        w77 w77Var;
        if (arrayList == null) {
            return 0.0f;
        }
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size() && (w77Var = (w77) arrayList.get(i2)) != this; i2++) {
            i += w77Var.n(nc2Var) + w77Var.f + w77Var.h;
        }
        return i;
    }
}
