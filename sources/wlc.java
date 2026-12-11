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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class wlc {
    public static final Matrix p = new Matrix();
    private final Path a;
    private final Path b;
    public final Matrix c;
    public Paint d;
    public Paint e;
    public PathMeasure f;
    public final tlc g;
    public float h;
    public float i;
    public float j;
    public float k;
    public int l;
    public String m;
    public Boolean n;
    public final ot o;

    public wlc(wlc wlcVar) {
        this.c = new Matrix();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = ru7.d4;
        this.m = null;
        this.n = null;
        ot otVar = new ot(0);
        this.o = otVar;
        this.g = new tlc(wlcVar.g, otVar);
        this.a = new Path(wlcVar.a);
        this.b = new Path(wlcVar.b);
        this.h = wlcVar.h;
        this.i = wlcVar.i;
        this.j = wlcVar.j;
        this.k = wlcVar.k;
        this.l = wlcVar.l;
        this.m = wlcVar.m;
        String str = wlcVar.m;
        if (str != null) {
            otVar.put(str, this);
        }
        this.n = wlcVar.n;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(tlc tlcVar, Matrix matrix, Canvas canvas, int i, int i2) {
        int i3;
        int i4;
        Matrix matrix2 = tlcVar.a;
        ArrayList arrayList = tlcVar.b;
        matrix2.set(matrix);
        Matrix matrix3 = tlcVar.a;
        matrix3.preConcat(tlcVar.j);
        canvas.save();
        char c = 0;
        int i5 = 0;
        while (i5 < arrayList.size()) {
            ulc ulcVar = (ulc) arrayList.get(i5);
            if (ulcVar instanceof tlc) {
                a((tlc) ulcVar, matrix3, canvas, i, i2);
            } else if (ulcVar instanceof vlc) {
                vlc vlcVar = (vlc) ulcVar;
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
                    b98[] b98VarArr = vlcVar.a;
                    if (b98VarArr != null) {
                        o4f.f(b98VarArr, path);
                    }
                    Path path2 = this.a;
                    this.b.reset();
                    if (vlcVar instanceof rlc) {
                        this.b.setFillType(vlcVar.c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                        this.b.addPath(path2, matrix4);
                        canvas.clipPath(this.b);
                    } else {
                        slc slcVar = (slc) vlcVar;
                        float f4 = slcVar.i;
                        if (f4 != 0.0f || slcVar.j != 1.0f) {
                            float f5 = slcVar.k;
                            float f6 = (f4 + f5) % 1.0f;
                            float f7 = (slcVar.j + f5) % 1.0f;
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
                        jq jqVar = slcVar.f;
                        if (((Shader) jqVar.c) == null && jqVar.b == 0) {
                            i4 = 16777215;
                        } else {
                            if (this.e == null) {
                                Paint paint = new Paint(1);
                                this.e = paint;
                                paint.setStyle(Paint.Style.FILL);
                            }
                            Paint paint2 = this.e;
                            Shader shader = (Shader) jqVar.c;
                            if (shader != null) {
                                shader.setLocalMatrix(matrix4);
                                paint2.setShader(shader);
                                paint2.setAlpha(Math.round(slcVar.h * 255.0f));
                                i4 = 16777215;
                            } else {
                                paint2.setShader(null);
                                paint2.setAlpha(ru7.d4);
                                int i6 = jqVar.b;
                                float f10 = slcVar.h;
                                PorterDuff.Mode mode = zlc.w;
                                i4 = 16777215;
                                paint2.setColor((i6 & 16777215) | (((int) (Color.alpha(i6) * f10)) << 24));
                            }
                            paint2.setColorFilter(null);
                            this.b.setFillType(slcVar.c == 0 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                            canvas.drawPath(this.b, paint2);
                        }
                        jq jqVar2 = slcVar.d;
                        if (((Shader) jqVar2.c) != null || jqVar2.b != 0) {
                            if (this.d == null) {
                                Paint paint3 = new Paint(1);
                                this.d = paint3;
                                paint3.setStyle(Paint.Style.STROKE);
                            }
                            Paint paint4 = this.d;
                            Paint.Join join = slcVar.m;
                            if (join != null) {
                                paint4.setStrokeJoin(join);
                            }
                            Paint.Cap cap = slcVar.l;
                            if (cap != null) {
                                paint4.setStrokeCap(cap);
                            }
                            paint4.setStrokeMiter(slcVar.n);
                            Shader shader2 = (Shader) jqVar2.c;
                            if (shader2 != null) {
                                shader2.setLocalMatrix(matrix4);
                                paint4.setShader(shader2);
                                paint4.setAlpha(Math.round(slcVar.g * 255.0f));
                            } else {
                                paint4.setShader(null);
                                paint4.setAlpha(ru7.d4);
                                int i7 = jqVar2.b;
                                float f11 = slcVar.g;
                                PorterDuff.Mode mode2 = zlc.w;
                                paint4.setColor((i7 & i4) | (((int) (Color.alpha(i7) * f11)) << 24));
                            }
                            paint4.setColorFilter(null);
                            paint4.setStrokeWidth(slcVar.e * min * abs);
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

    public wlc() {
        this.c = new Matrix();
        this.h = 0.0f;
        this.i = 0.0f;
        this.j = 0.0f;
        this.k = 0.0f;
        this.l = ru7.d4;
        this.m = null;
        this.n = null;
        this.o = new ot(0);
        this.g = new tlc();
        this.a = new Path();
        this.b = new Path();
    }
}
