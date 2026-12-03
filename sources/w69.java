// default package

import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.Layout;
import android.text.StaticLayout;
import android.view.View;
import android.view.ViewParent;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public class w69 extends Path {
    public static final /* synthetic */ int v = 0;
    public final ld2 a;
    public final int b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final byte[] g;
    public int h;
    public final Paint i;
    public final gz2 j;
    public final tm k;
    public final ArrayList l;
    public final ArrayList m;
    public final float n;
    public final float o;
    public final float p;
    public v69 q;
    public final int r;
    public final jsb s;
    public final int t;
    public final ArrayList u;

    public w69(final View view, final ViewParent viewParent, int i, ArrayList<q87> arrayList, int i2, int i3, float f) {
        int i4;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new gz2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        final byte b = 0;
        this.k = new tm(0.0f, new Runnable() { // from class: u69
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                Object obj = viewParent;
                View view2 = view;
                switch (b2) {
                    case 0:
                        int i5 = w69.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (obj instanceof View) {
                            ((View) obj).invalidate();
                            break;
                        }
                        break;
                    default:
                        int i6 = w69.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (obj instanceof View) {
                            ((View) obj).invalidate();
                            break;
                        }
                        break;
                }
            }
        }, 350L, 420L, j63.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (arrayList == null) {
            return;
        }
        int M = ol.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
        boolean z = false;
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            q87 q87Var = arrayList.get(i5);
            if (q87Var != null && i2 <= q87Var.r && i3 >= (i4 = q87Var.n)) {
                int max = Math.max(0, i2 - i4);
                int i6 = q87Var.n;
                int min = Math.min(i3 - i6, q87Var.r - i6);
                float f2 = -f;
                this.n = f2;
                if (q87Var.I && !q87Var.J) {
                    this.n = f2 + (q87Var.V ? ol.M(14.0f) : ol.M(10.0f));
                }
                this.o = q87Var.q(arrayList) + q87Var.f;
                this.p = q87Var.J ? ol.M(10.0f) : 0.0f;
                z = z || ol.K1(q87Var.e.getText());
                StaticLayout staticLayout = q87Var.e;
                if (z) {
                    staticLayout.getSelectionPath(max, min, this);
                } else {
                    e(staticLayout, max, min);
                }
                if (q87Var.K && q87Var.h()) {
                    this.m.add(Integer.valueOf(q87Var.c));
                }
            }
        }
        d();
    }

    public static void b(gz2 gz2Var, v69 v69Var, float f, float f2, Rect rect, float f3) {
        float x = v69Var.j != null ? r0.getX() - v69Var.k : 0.0f;
        float y = v69Var.j != null ? r2.getY() - v69Var.l : 0.0f;
        gz2Var.addRect(ol.S1(rect.left - f, v69Var.a + x, f3), ol.S1(v69Var.e ? rect.top - f2 : v69Var.g + y, v69Var.c + y, f3), ol.S1(rect.right - f, v69Var.b + x, f3), ol.S1(v69Var.f ? rect.bottom - f2 : v69Var.h + y, v69Var.d + y, f3), Path.Direction.CW);
    }

    public final void a(float f, float f2, float f3, float f4) {
        if (f >= f3) {
            return;
        }
        float f5 = this.p;
        float max = Math.max(f5, f);
        float max2 = Math.max(f5, f3);
        float f6 = this.n;
        float f7 = max + f6;
        float f8 = this.o;
        float f9 = f2 + f8;
        float f10 = max2 + f6;
        v69 v69Var = new v69();
        v69Var.a = f7 - ol.M(3.0f);
        v69Var.b = f10 + ol.M(3.0f);
        v69Var.c = f9;
        v69Var.d = f4 + f8;
        v69Var.i = this.r;
        jsb jsbVar = this.s;
        v69Var.j = jsbVar;
        if (jsbVar != null) {
            v69Var.k = jsbVar.getX();
            v69Var.l = jsbVar.getY();
        }
        v69 v69Var2 = this.q;
        if (v69Var2 != null) {
            float f11 = v69Var2.d;
            v69Var2.h = (f11 + f9) / 2.0f;
            v69Var.g = (f11 + f9) / 2.0f;
        }
        this.l.add(v69Var);
        this.q = v69Var;
    }

    @Override // android.graphics.Path
    public final void addRect(float f, float f2, float f3, float f4, Path.Direction direction) {
        a(f, f2, f3, f4);
    }

    public final void c(Canvas canvas, float f, float f2, Rect rect, float f3) {
        gz2 gz2Var;
        ArrayList arrayList;
        Rect rect2 = rect;
        int i = 0;
        float e = this.k.e(false, 1.0f);
        canvas.save();
        boolean z = this.f;
        gz2 gz2Var2 = this.j;
        ld2 ld2Var = this.a;
        Paint paint = this.i;
        if (z) {
            int V1 = ol.V1(e, ol.M(4.0f), 0);
            if (this.h != V1) {
                this.h = V1;
                paint.setPathEffect(new CornerPathEffect(V1));
            }
            gz2Var2.rewind();
            int Y1 = ld2Var.Y1(this.g);
            RectF rectF = ol.P;
            rectF.set(ld2Var.getBackgroundDrawableLeft(), ld2Var.X1(Y1), ld2Var.getBackgroundDrawableRight(), ld2Var.W1(Y1));
            ol.Y1(rect2, rectF, e, rectF);
            gz2Var2.addRect(rectF, Path.Direction.CW);
            gz2Var2.a();
        } else {
            if (!this.e) {
                int i2 = this.t;
                ArrayList arrayList2 = this.l;
                if (i2 <= 1) {
                    canvas.translate(f, f2);
                    gz2Var2.rewind();
                    while (i < arrayList2.size()) {
                        gz2 gz2Var3 = gz2Var2;
                        b(gz2Var3, (v69) arrayList2.get(i), f, f2, rect2, e);
                        i++;
                        rect2 = rect;
                        gz2Var2 = gz2Var3;
                    }
                    gz2Var = gz2Var2;
                    gz2Var.a();
                    int alpha = paint.getAlpha();
                    paint.setAlpha((int) (alpha * f3));
                    canvas.drawPath(gz2Var, paint);
                    paint.setAlpha(alpha);
                    canvas.restore();
                }
                canvas.translate(f, f2);
                gz2 gz2Var4 = null;
                int i3 = -1;
                int i4 = 0;
                while (true) {
                    int size = arrayList2.size();
                    arrayList = this.u;
                    if (i4 >= size) {
                        break;
                    }
                    v69 v69Var = (v69) arrayList2.get(i4);
                    if (gz2Var4 != null) {
                        if (v69Var.e) {
                            gz2Var4.a();
                        }
                        gz2 gz2Var5 = gz2Var4;
                        float f4 = e;
                        Rect rect3 = rect2;
                        b(gz2Var5, v69Var, f, f2, rect3, f4);
                        gz2Var4 = gz2Var5;
                        rect2 = rect3;
                        e = f4;
                        i4++;
                    }
                    i3++;
                    if (i3 >= arrayList.size()) {
                        arrayList.add(new gz2());
                    }
                    gz2Var4 = (gz2) arrayList.get(i3);
                    gz2Var4.rewind();
                    gz2 gz2Var52 = gz2Var4;
                    float f42 = e;
                    Rect rect32 = rect2;
                    b(gz2Var52, v69Var, f, f2, rect32, f42);
                    gz2Var4 = gz2Var52;
                    rect2 = rect32;
                    e = f42;
                    i4++;
                }
                if (gz2Var4 != null) {
                    gz2Var4.a();
                }
                int alpha2 = paint.getAlpha();
                canvas.saveLayerAlpha(rect2.left - f, rect2.top - f2, rect2.right - f, rect2.bottom - f2, (int) (alpha2 * f3), 31);
                paint.setAlpha(es7.d4);
                while (i <= i3) {
                    canvas.drawPath((Path) arrayList.get(i), paint);
                    i++;
                }
                paint.setAlpha(alpha2);
                canvas.restore();
                canvas.restore();
                return;
            }
            int V12 = ol.V1(e, ol.M(4.0f), 0);
            if (this.h != V12) {
                this.h = V12;
                paint.setPathEffect(new CornerPathEffect(V12));
            }
            gz2Var2.rewind();
            int e2 = ld2Var.e2(-this.c);
            RectF rectF2 = ol.P;
            rectF2.set(ld2Var.getBackgroundDrawableLeft(), ld2Var.X1(e2), ld2Var.getBackgroundDrawableRight(), ld2Var.W1(e2));
            ol.Y1(rect2, rectF2, e, rectF2);
            gz2Var2.addRect(rectF2, Path.Direction.CW);
            gz2Var2.a();
        }
        gz2Var = gz2Var2;
        int alpha3 = paint.getAlpha();
        paint.setAlpha((int) (alpha3 * f3));
        canvas.drawPath(gz2Var, paint);
        paint.setAlpha(alpha3);
        canvas.restore();
    }

    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.l;
            if (i >= arrayList.size()) {
                return;
            }
            v69 v69Var = (v69) arrayList.get(i);
            if (i == 0 || ((v69) arrayList.get(i - 1)).i != v69Var.i) {
                v69Var.e = true;
                v69Var.c -= ol.M(0.66f);
            }
            if (i == arrayList.size() - 1 || ((v69) arrayList.get(i + 1)).i != v69Var.i) {
                v69Var.f = true;
                v69Var.d += ol.M(0.66f);
            }
            i++;
        }
    }

    public final void e(Layout layout, int i, int i2) {
        if (i != i2) {
            if (i2 < i) {
                i2 = i;
                i = i2;
            }
            int lineForOffset = layout.getLineForOffset(i);
            int lineForOffset2 = layout.getLineForOffset(i2);
            int i3 = lineForOffset;
            while (i3 <= lineForOffset2) {
                int lineStart = layout.getLineStart(i3);
                int lineEnd = layout.getLineEnd(i3);
                if (lineEnd != lineStart && (lineStart + 1 != lineEnd || !Character.isWhitespace(layout.getText().charAt(lineStart)))) {
                    float lineLeft = (i3 != lineForOffset || i <= lineStart) ? layout.getLineLeft(i3) : layout.getPrimaryHorizontal(i);
                    float lineRight = (i3 != lineForOffset2 || i2 >= lineEnd) ? layout.getLineRight(i3) : layout.getPrimaryHorizontal(i2);
                    a(Math.min(lineLeft, lineRight), layout.getLineTop(i3), Math.max(lineLeft, lineRight), layout.getLineBottom(i3));
                }
                i3++;
            }
        }
    }

    public w69(ld2 ld2Var, int i, byte[] bArr) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new gz2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = ld2Var;
        this.k = new tm(0.0f, new vc2(ld2Var, (byte) 13), 350L, 420L, j63.h);
        this.b = i;
        this.g = bArr;
        this.c = 0;
        this.d = 0;
        this.e = false;
        this.f = true;
        int M = ol.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public w69(ld2 ld2Var, int i, int i2) {
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new gz2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = ld2Var;
        this.k = new tm(0.0f, new vc2(ld2Var, (byte) 12), 350L, 420L, j63.h);
        this.b = i;
        int i3 = -i2;
        this.c = i3;
        this.d = i3;
        this.e = true;
        this.f = false;
        int M = ol.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
    }

    public w69(final View view, final ViewParent viewParent, int i, rq9 rq9Var, int i2, int i3) {
        final byte b = 1;
        Paint paint = new Paint(1);
        this.i = paint;
        this.j = new gz2();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.t = 1;
        this.u = new ArrayList();
        this.a = null;
        this.k = new tm(0.0f, new Runnable() { // from class: u69
            @Override // java.lang.Runnable
            public final void run() {
                byte b2 = b;
                Object obj = viewParent;
                View view2 = view;
                switch (b2) {
                    case 0:
                        int i5 = w69.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (obj instanceof View) {
                            ((View) obj).invalidate();
                            break;
                        }
                        break;
                    default:
                        int i6 = w69.v;
                        if (view2 != null) {
                            view2.invalidate();
                        }
                        if (obj instanceof View) {
                            ((View) obj).invalidate();
                            break;
                        }
                        break;
                }
            }
        }, 350L, 420L, j63.h);
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = false;
        this.f = false;
        if (rq9Var == null) {
            return;
        }
        ArrayList arrayList = rq9Var.n;
        int M = ol.M(4.0f);
        this.h = M;
        paint.setPathEffect(new CornerPathEffect(M));
        this.p = -3.4028235E38f;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            jsb jsbVar = (jsb) arrayList.get(i4);
            Layout a = jsbVar == null ? null : jsbVar.a();
            if (a != null && a.getText() != null) {
                int intValue = ((Integer) rq9Var.o.get(i4)).intValue();
                int length = a.getText().length();
                int j = Utilities.j(i2 - intValue, length, 0);
                int j2 = Utilities.j(i3 - intValue, length, 0);
                if (j < j2) {
                    this.n = jsbVar.getX();
                    this.o = jsbVar.getY();
                    this.s = jsbVar;
                    this.q = null;
                    int size = this.l.size();
                    if (ol.K1(a.getText())) {
                        a.getSelectionPath(j, j2, this);
                    } else {
                        e(a, j, j2);
                    }
                    if (this.l.size() > size) {
                        this.r++;
                    }
                }
            }
        }
        this.t = Math.max(1, this.r);
        d();
    }
}
