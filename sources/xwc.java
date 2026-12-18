// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xwc {
    public static final Matrix p = new Matrix();
    private final Path a;
    private final Path b;
    public final Matrix c;
    public Paint d;
    public Paint e;
    public PathMeasure f;
    public final uwc g;
    public float h;
    public float i;
    public float j;
    public float k;
    public int l;
    public String m;
    public Boolean n;
    public final rt o;

    public xwc(xwc xwcVar) {
        this.c = new Matrix();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = v18.d4;
        this.m = null;
        this.n = null;
        rt rtVar = new rt(0);
        this.o = rtVar;
        this.g = new uwc(xwcVar.g, rtVar);
        this.a = new Path(xwcVar.a);
        this.b = new Path(xwcVar.b);
        this.h = xwcVar.h;
        this.i = xwcVar.i;
        this.j = xwcVar.j;
        this.k = xwcVar.k;
        this.l = xwcVar.l;
        this.m = xwcVar.m;
        String str = xwcVar.m;
        if (str != null) {
            rtVar.put(str, this);
        }
        this.n = xwcVar.n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(uwc uwcVar, Matrix matrix, Canvas canvas, int i, int i2) {
        int i3;
        int i4;
        Matrix matrix2 = uwcVar.a;
        ArrayList arrayList = uwcVar.b;
        matrix2.set(matrix);
        Matrix matrix3 = uwcVar.a;
        matrix3.preConcat(uwcVar.j);
        canvas.save();
        char c = 0;
        int i5 = 0;
        while (i5 < arrayList.size()) {
            vwc vwcVar = (vwc) arrayList.get(i5);
            if (vwcVar instanceof uwc) {
                a((uwc) vwcVar, matrix3, canvas, i, i2);
            } else if (vwcVar instanceof wwc) {
                wwc wwcVar = (wwc) vwcVar;
                float f = i / this.j;
                float f2 = i2 / this.k;
                float min = Math.min(f, f2);
                Matrix matrix4 = this.c;
                matrix4.set(matrix3);
                matrix4.postScale(f, f2);
                float[] fArr = {0.0f, 1.0f, 1.0f, 0.0f};
                matrix3.mapVectors(fArr);
                float hypot = (float) Math.hypot(fArr[c], fArr[1]);
                boolean z = c;
                i3 = i5;
                float hypot2 = (float) Math.hypot(fArr[2], fArr[3]);
                float f3 = (fArr[z ? 1 : 0] * fArr[3]) - (fArr[1] * fArr[2]);
                float max = Math.max(hypot, hypot2);
                float abs = max > 0.0f ? Math.abs(f3) / max : 0.0f;
                if (abs != 0.0f) {
                    Path path = this.a;
                    path.reset();
                    ah8[] ah8VarArr = wwcVar.a;
                    if (ah8VarArr != null) {
                        qhf.f(ah8VarArr, path);
                    }
                    Path path2 = this.a;
                    this.b.reset();
                    if (wwcVar instanceof swc) {
                        this.b.setFillType(wwcVar.c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                        this.b.addPath(path2, matrix4);
                        canvas.clipPath(this.b);
                    } else {
                        twc twcVar = (twc) wwcVar;
                        float f4 = twcVar.i;
                        if (f4 != 0.0f || twcVar.j != 1.0f) {
                            float f5 = twcVar.k;
                            float f6 = (f4 + f5) % 1.0f;
                            float f7 = (twcVar.j + f5) % 1.0f;
                            PathMeasure pathMeasure = this.f;
                            PathMeasure pathMeasure2 = pathMeasure;
                            if (pathMeasure == null) {
                                PathMeasure pathMeasure3 = new PathMeasure();
                                this.f = pathMeasure3;
                                pathMeasure2 = pathMeasure3;
                            }
                            pathMeasure2.setPath(this.a, z);
                            float length = this.f.getLength();
                            float f8 = f6 * length;
                            float f9 = f7 * length;
                            path2.reset();
                            PathMeasure pathMeasure4 = this.f;
                            if (f8 > f9) {
                                pathMeasure4.getSegment(f8, length, path2, true);
                                this.f.getSegment(0.0f, f9, path2, true);
                            } else {
                                pathMeasure4.getSegment(f8, f9, path2, true);
                            }
                            path2.rLineTo(0.0f, 0.0f);
                        }
                        this.b.addPath(path2, matrix4);
                        lq lqVar = twcVar.f;
                        if (((Shader) lqVar.c) == null && lqVar.b == 0) {
                            i4 = 16777215;
                        } else {
                            if (this.e == null) {
                                Paint paint = new Paint(1);
                                this.e = paint;
                                paint.setStyle(Paint.Style.FILL);
                            }
                            Paint paint2 = this.e;
                            Shader shader = (Shader) lqVar.c;
                            if (shader != null) {
                                shader.setLocalMatrix(matrix4);
                                paint2.setShader(shader);
                                paint2.setAlpha(Math.round(twcVar.h * 255.0f));
                                i4 = 16777215;
                            } else {
                                paint2.setShader(null);
                                paint2.setAlpha(v18.d4);
                                int i6 = lqVar.b;
                                float f10 = twcVar.h;
                                PorterDuff.Mode mode = axc.w;
                                i4 = 16777215;
                                paint2.setColor((i6 & 16777215) | (((int) (Color.alpha(i6) * f10)) << 24));
                            }
                            paint2.setColorFilter(null);
                            this.b.setFillType(twcVar.c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            canvas.drawPath(this.b, paint2);
                        }
                        lq lqVar2 = twcVar.d;
                        if (((Shader) lqVar2.c) != null || lqVar2.b != 0) {
                            if (this.d == null) {
                                Paint paint3 = new Paint(1);
                                this.d = paint3;
                                paint3.setStyle(Paint.Style.STROKE);
                            }
                            Paint paint4 = this.d;
                            Paint.Join join = twcVar.m;
                            if (join != null) {
                                paint4.setStrokeJoin(join);
                            }
                            Paint.Cap cap = twcVar.l;
                            if (cap != null) {
                                paint4.setStrokeCap(cap);
                            }
                            paint4.setStrokeMiter(twcVar.n);
                            Shader shader2 = (Shader) lqVar2.c;
                            if (shader2 != null) {
                                shader2.setLocalMatrix(matrix4);
                                paint4.setShader(shader2);
                                paint4.setAlpha(Math.round(twcVar.g * 255.0f));
                            } else {
                                paint4.setShader(null);
                                paint4.setAlpha(v18.d4);
                                int i7 = lqVar2.b;
                                float f11 = twcVar.g;
                                PorterDuff.Mode mode2 = axc.w;
                                paint4.setColor((i7 & i4) | (((int) (Color.alpha(i7) * f11)) << 24));
                            }
                            paint4.setColorFilter(null);
                            paint4.setStrokeWidth(twcVar.e * min * abs);
                            canvas.drawPath(this.b, paint4);
                        }
                    }
                }
                i5 = i3 + 1;
                c = 0;
            }
            i3 = i5;
            i5 = i3 + 1;
            c = 0;
        }
        canvas.restore();
    }

    public float getAlpha() {
        return getRootAlpha() / 255.0f;
    }

    public int getRootAlpha() {
        return this.l;
    }

    public void setAlpha(float f) {
        setRootAlpha((int) (f * 255.0f));
    }

    public void setRootAlpha(int i) {
        this.l = i;
    }

    public xwc() {
        this.c = new Matrix();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = v18.d4;
        this.m = null;
        this.n = null;
        this.o = new rt(0);
        this.g = new uwc();
        this.a = new Path();
        this.b = new Path();
    }
}
