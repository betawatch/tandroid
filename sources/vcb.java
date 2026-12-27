// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.text.Layout;
import android.view.View;
import java.lang.reflect.Array;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vcb extends bu2 {
    public hp H;
    public final float I;
    public q23 J;
    public int K;
    public int L;
    public final Paint M;
    public int N;
    public byte O;
    private final Path c;
    public final RectF d;
    public iib e;
    public final short f;
    public final View h;
    public final ImageReceiver n;
    public final nn r;
    public RadialGradient s;
    public final Matrix w;
    public vmd x;
    public vmd y;

    /* JADX WARN: Multi-variable type inference failed */
    public vcb(View view, TL_stars.StarGift starGift, int i, float f) {
        super(view);
        PointF[][] pointFArr;
        float f2;
        int i2;
        float f3;
        int i3;
        int i4;
        PointF pointF;
        int i5;
        int i6;
        this.c = new Path();
        this.d = new RectF();
        this.w = new Matrix();
        this.M = new Paint(1);
        this.N = an.M(16.0f);
        this.O = (byte) 0;
        this.h = view;
        this.I = f;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.n = imageReceiver;
        nn nnVar = new nn(an.M(i > 180 ? 24.0f : 18.0f), view, false);
        this.r = nnVar;
        this.f = i;
        if (starGift instanceof TL_stars.TL_starGift) {
            float f4 = i;
            xhb.m1(imageReceiver, starGift.sticker, (int) (0.75f * f4));
            String str = starGift.title;
            vmd vmdVar = new vmd(str == null ? "Gift" : str, 16.0f, an.o());
            this.x = vmdVar;
            vmdVar.m(-1);
            float f5 = i - 30;
            this.x.o(an.M(f5));
            vmd vmdVar2 = this.x;
            Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
            vmdVar2.a();
            this.x.l(1);
            vmd vmdVar3 = new vmd(starGift.sold_out ? oo6.M0(2131749833, null) : oo6.G(starGift.availability_total, "Gift2SoldAuctionPreviewGifts", new Object[0]), 13.0f, null);
            this.y = vmdVar3;
            vmdVar3.o(an.M(f5));
            this.y.a();
            this.y.l(1);
            iib iibVar = new iib(1, 40);
            this.e = iibVar;
            float f6 = 0.45f * f4;
            iibVar.f(-an.M(f6), -an.M(f6), an.M(f6), an.M(f4 * 0.25f));
            iib iibVar2 = this.e;
            Bitmap bitmap = iibVar2.d;
            ArrayList arrayList = iibVar2.b;
            float M = an.M(30.0f);
            RectF rectF = iibVar2.c;
            int width = (int) rectF.width();
            int height = (int) rectF.height();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            i9f i9fVar = Utilities.c;
            int i7 = 1;
            PointF pointF2 = new PointF(an.Y1(i9fVar.nextFloat(), 0, width), an.Y1(i9fVar.nextFloat(), 0, height));
            float floor = (float) Math.floor(M / 1.4142135623730951d);
            int ceil = (int) Math.ceil(width / floor);
            int i8 = ceil + 1;
            int i9 = 0;
            int ceil2 = (int) Math.ceil(height / floor);
            int i10 = ceil2 + 1;
            PointF[][] pointFArr2 = (PointF[][]) Array.newInstance((Class<?>) PointF.class, i8, i10);
            int i11 = 0;
            while (true) {
                pointFArr = pointFArr2;
                if (i11 >= i8) {
                    break;
                }
                for (int i12 = 0; i12 < i10; i12++) {
                    pointFArr[i11][i12] = null;
                }
                i11++;
                pointFArr2 = pointFArr;
            }
            float f7 = M;
            pointFArr[(int) Math.floor(pointF2.x / floor)][(int) Math.floor(pointF2.y / floor)] = pointF2;
            arrayList2.add(pointF2);
            arrayList3.add(pointF2);
            while (!arrayList3.isEmpty()) {
                int i13 = i7;
                int nextInt = arrayList3.size() > i13 ? Utilities.c.nextInt(arrayList3.size() - i13) : i9;
                PointF pointF3 = (PointF) arrayList3.get(nextInt);
                int i14 = i9;
                while (true) {
                    if (i14 >= 15) {
                        f2 = f7;
                        i2 = ceil2;
                        f3 = floor;
                        i3 = height;
                        arrayList3.remove(nextInt);
                        break;
                    }
                    f2 = f7;
                    int i15 = i14;
                    i3 = height;
                    f3 = floor;
                    double Y1 = an.Y1(r11.nextFloat(), 1, 2) * f2;
                    double Y12 = an.Y1(Utilities.c.nextFloat(), i9, 360);
                    PointF pointF4 = new PointF((float) ((Math.cos(Math.toRadians(Y12)) * Y1) + pointF3.x), (float) ((Math.sin(Math.toRadians(Y12)) * Y1) + pointF3.y));
                    int M2 = an.M(15.0f) / 2;
                    float f8 = pointF4.x;
                    float f9 = M2;
                    if (f8 >= f9 && f8 < width - M2) {
                        float f10 = pointF4.y;
                        if (f10 >= f9 && f10 < i3 - M2) {
                            int floor2 = (int) Math.floor(f8 / f3);
                            int floor3 = (int) Math.floor(pointF4.y / f3);
                            int min = Math.min(floor2 + 1, ceil);
                            pointF = pointF3;
                            int max = Math.max(floor3 - 1, 0);
                            int min2 = Math.min(floor3 + 1, ceil2);
                            for (int max2 = Math.max(floor2 - 1, 0); max2 <= min; max2++) {
                                int i16 = max;
                                while (i16 <= min2) {
                                    int i17 = min;
                                    PointF pointF5 = pointFArr[max2][i16];
                                    i4 = ceil2;
                                    if (pointF5 != null) {
                                        i5 = max;
                                        i6 = min2;
                                        if (izg.a(pointF5.x, pointF5.y, pointF4.x, pointF4.y) < f2) {
                                            break;
                                        }
                                    } else {
                                        i5 = max;
                                        i6 = min2;
                                    }
                                    i16++;
                                    ceil2 = i4;
                                    min = i17;
                                    max = i5;
                                    min2 = i6;
                                }
                            }
                            i2 = ceil2;
                            arrayList2.add(pointF4);
                            pointFArr[(int) Math.floor(pointF4.x / f3)][(int) Math.floor(pointF4.y / f3)] = pointF4;
                            arrayList3.add(pointF4);
                            break;
                        }
                    }
                    i4 = ceil2;
                    pointF = pointF3;
                    i14 = i15 + 1;
                    f7 = f2;
                    height = i3;
                    floor = f3;
                    pointF3 = pointF;
                    ceil2 = i4;
                    i9 = 0;
                }
                f7 = f2;
                height = i3;
                floor = f3;
                ceil2 = i2;
                i9 = 0;
                i7 = 1;
            }
            int size = arrayList2.size() - arrayList.size();
            for (int i18 = 0; i18 < size; i18++) {
                arrayList.add(new hib(iibVar2));
            }
            int size2 = arrayList2.size();
            iibVar2.j = size2;
            if (iibVar2.l != null) {
                s4e s4eVar = new s4e(size2);
                iibVar2.l = s4eVar;
                float width2 = bitmap.getWidth();
                float height2 = bitmap.getHeight();
                int i19 = 0;
                while (i19 < s4eVar.b) {
                    int i20 = i19;
                    s4e.d(0.0f, 0.0f, width2, height2, i20, (float[]) s4eVar.d);
                    i19 = i20 + 1;
                }
            }
            long currentTimeMillis = System.currentTimeMillis();
            for (int i21 = 0; i21 < iibVar2.j; i21++) {
                hib hibVar = (hib) arrayList.get(i21);
                PointF pointF6 = (PointF) arrayList2.get(i21);
                iibVar2.c(hibVar, currentTimeMillis, true);
                hibVar.a = pointF6.x + rectF.left;
                hibVar.b = pointF6.y + rectF.top;
                hibVar.h = an.V1(0.4f, 1.0f, Utilities.c.nextFloat());
                hibVar.e *= 1.25f;
            }
        } else if (starGift != null) {
            TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) tfb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
            TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) tfb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class);
            TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) tfb.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
            if (stargiftattributepattern != null) {
                nnVar.i(stargiftattributepattern.document, false);
            }
            if (stargiftattributebackdrop != null) {
                this.s = new RadialGradient(0.0f, 0.0f, an.O(i) / 2.0f, new int[]{stargiftattributebackdrop.center_color | (-16777216), stargiftattributebackdrop.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
                nnVar.k(Integer.valueOf(stargiftattributebackdrop.pattern_color | (-16777216)));
            }
            if (stargiftattributemodel != null) {
                xhb.m1(imageReceiver, stargiftattributemodel.document, (int) (i * 0.75f));
            }
        }
        ((Paint) this.b).setShader(this.s);
        if (view.isAttachedToWindow()) {
            a();
        }
    }

    @Override // bu2
    public final void a() {
        this.r.a();
        this.n.H();
        if (this.J != null) {
            int currentTime = ConnectionsManager.getInstance(aee.w0).getCurrentTime();
            int i = this.L;
            if (currentTime >= i) {
                i = this.K;
            }
            this.J.a(i - currentTime);
        }
    }

    @Override // bu2
    public final void b() {
        this.r.b();
        this.n.J();
        q23 q23Var = this.J;
        if (q23Var != null) {
            q23Var.b();
        }
    }

    public final void c(int i) {
        vmd vmdVar = this.y;
        if (vmdVar != null) {
            vmdVar.m(i | (-16777216));
        }
    }

    public final void d(int i, int i2) {
        this.L = i;
        this.K = i2;
        if (this.J == null) {
            this.J = new q23(new vja(this, (byte) 10));
        }
        this.J.a(ConnectionsManager.getInstance(aee.w0).getCurrentTime() < i ? i - r0 : i2 - r0);
        if (this.H == null) {
            hp hpVar = new hp(false, false, false);
            this.H = hpVar;
            hpVar.u(-1);
            this.H.w(an.M(12.0f));
            this.H.setCallback(new jp(this, (byte) 11));
        }
        g();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint = (Paint) this.b;
        Rect bounds = getBounds();
        RectF rectF = this.d;
        rectF.set(bounds);
        canvas.save();
        this.c.rewind();
        Path path = this.c;
        float f = this.N;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.c);
        if (this.s != null) {
            Matrix matrix = this.w;
            matrix.reset();
            matrix.postTranslate(rectF.centerX(), rectF.centerY());
            this.s.setLocalMatrix(matrix);
            paint.setShader(this.s);
        }
        canvas.drawPaint(paint);
        canvas.save();
        canvas.translate(rectF.centerX(), rectF.centerY());
        a9b.a(canvas, this.O, this.r, rectF.width(), rectF.height(), 1.0f, this.I);
        iib iibVar = this.e;
        if (iibVar != null) {
            iibVar.b(canvas, -1, 1.0f);
        }
        canvas.restore();
        vmd vmdVar = this.x;
        ImageReceiver imageReceiver = this.n;
        if (vmdVar == null || this.y == null) {
            float min = Math.min(rectF.width(), rectF.height()) * 0.75f;
            float f2 = min / 2.0f;
            imageReceiver.h0(rectF.centerX() - f2, rectF.centerY() - f2, min, min);
            imageReceiver.g(canvas);
        } else {
            if (this.H != null) {
                Paint paint2 = this.M;
                paint2.setColor(1342177280);
                canvas.drawRoundRect(rectF.left + an.M(6.0f), an.M(6.0f) + rectF.top, rectF.left + an.M(20.0f) + Math.max(this.H.c(), an.M(3.0f)), rectF.top + an.M(23.0f), an.M(8.5f), an.M(8.5f), paint2);
                canvas.save();
                canvas.translate(rectF.left + an.M(13.0f), rectF.top + an.M(14.0f));
                this.H.draw(canvas);
                canvas.restore();
            }
            float min2 = Math.min(rectF.width(), rectF.height()) * 0.6f;
            imageReceiver.h0(rectF.centerX() - (min2 / 2.0f), (rectF.height() * 0.12f) + rectF.top, min2, min2);
            imageReceiver.g(canvas);
            this.x.e(canvas, rectF.centerX() - (this.x.j() / 2.0f), rectF.bottom - an.M(50.0f));
            this.y.e(canvas, rectF.centerX() - (this.y.j() / 2.0f), rectF.bottom - an.M(30.0f));
        }
        canvas.restore();
    }

    public final void e(int i, int i2) {
        RadialGradient radialGradient = new RadialGradient(0.0f, 0.0f, an.O(this.f) / 2.0f, new int[]{i | (-16777216), i2 | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
        this.s = radialGradient;
        ((Paint) this.b).setShader(radialGradient);
    }

    public final void f() {
        this.x = null;
        this.y = null;
        this.e = null;
    }

    public final void g() {
        vmd vmdVar;
        int currentTime = ConnectionsManager.getInstance(aee.w0).getCurrentTime();
        int i = this.K;
        if (currentTime > i) {
            this.H.t(oo6.M0(2131750246, null), true, true);
        } else {
            int i2 = this.L;
            hp hpVar = this.H;
            if (currentTime < i2) {
                hpVar.t(oo6.a0(null, null, 2131750245, an.h0(i2 - currentTime, true, false)), true, true);
            } else {
                hpVar.t(an.h0(i - currentTime, true, false), true, true);
            }
        }
        if (currentTime <= this.K || (vmdVar = this.y) == null) {
            return;
        }
        vmdVar.p(oo6.M0(2131749833, null));
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return an.M(this.f);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return an.M(this.f);
    }
}
