// default package

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayDeque;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zkf extends yp2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public xkf c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public zkf() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        xkf xkfVar = new xkf();
        xkfVar.c = null;
        xkfVar.d = w;
        xkfVar.b = new wkf();
        this.c = xkfVar;
    }

    public static zkf c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            zkf zkfVar = new zkf();
            ThreadLocal threadLocal = fi9.a;
            zkfVar.b = resources.getDrawable(i, theme);
            new ykf(((Drawable) zkfVar.b).getConstantState());
            return zkfVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    zkf zkfVar2 = new zkf();
                    zkfVar2.inflate(resources, xml, asAttributeSet, theme);
                    return zkfVar2;
                }
            } while (next != 1);
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e) {
            Log.e("VectorDrawableCompat", "parser error", e);
            return null;
        } catch (XmlPullParserException e2) {
            Log.e("VectorDrawableCompat", "parser error", e2);
            return null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = (Drawable) this.b;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    public final PorterDuffColorFilter d(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.s;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.e;
        if (colorFilter == null) {
            colorFilter = this.d;
        }
        Matrix matrix = this.r;
        canvas.getMatrix(matrix);
        float[] fArr = this.n;
        matrix.getValues(fArr);
        float abs = Math.abs(fArr[0]);
        float abs2 = Math.abs(fArr[4]);
        float abs3 = Math.abs(fArr[1]);
        float abs4 = Math.abs(fArr[3]);
        if (abs3 != 0.0f || abs4 != 0.0f) {
            abs = 1.0f;
            abs2 = 1.0f;
        }
        int width = (int) (rect.width() * abs);
        int min = Math.min(2048, width);
        int min2 = Math.min(2048, (int) (rect.height() * abs2));
        if (min <= 0 || min2 <= 0) {
            return;
        }
        int save = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && getLayoutDirection() == 1) {
            canvas.translate(rect.width(), 0.0f);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        xkf xkfVar = this.c;
        Bitmap bitmap = xkfVar.f;
        if (bitmap == null || min != bitmap.getWidth() || min2 != xkfVar.f.getHeight()) {
            xkfVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
            xkfVar.k = true;
        }
        boolean z = this.h;
        xkf xkfVar2 = this.c;
        if (!z) {
            xkfVar2.f.eraseColor(0);
            Canvas canvas2 = new Canvas(xkfVar2.f);
            wkf wkfVar = xkfVar2.b;
            wkfVar.a(wkfVar.g, wkf.p, canvas2, min, min2);
        } else if (xkfVar2.k || xkfVar2.g != xkfVar2.c || xkfVar2.h != xkfVar2.d || xkfVar2.j != xkfVar2.e || xkfVar2.i != xkfVar2.b.getRootAlpha()) {
            xkf xkfVar3 = this.c;
            xkfVar3.f.eraseColor(0);
            Canvas canvas3 = new Canvas(xkfVar3.f);
            wkf wkfVar2 = xkfVar3.b;
            wkfVar2.a(wkfVar2.g, wkf.p, canvas3, min, min2);
            xkf xkfVar4 = this.c;
            xkfVar4.g = xkfVar4.c;
            xkfVar4.h = xkfVar4.d;
            xkfVar4.i = xkfVar4.b.getRootAlpha();
            xkfVar4.j = xkfVar4.e;
            xkfVar4.k = false;
        }
        xkf xkfVar5 = this.c;
        if (xkfVar5.b.getRootAlpha() < 255 || colorFilter != null) {
            if (xkfVar5.l == null) {
                Paint paint2 = new Paint();
                xkfVar5.l = paint2;
                paint2.setFilterBitmap(true);
            }
            xkfVar5.l.setAlpha(xkfVar5.b.getRootAlpha());
            xkfVar5.l.setColorFilter(colorFilter);
            paint = xkfVar5.l;
        } else {
            paint = null;
        }
        canvas.drawBitmap(xkfVar5.f, (Rect) null, rect, paint);
        canvas.restoreToCount(save);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = (Drawable) this.b;
        return drawable != null ? drawable.getAlpha() : this.c.b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = (Drawable) this.b;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.c.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = (Drawable) this.b;
        return drawable != null ? drawable.getColorFilter() : this.e;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (((Drawable) this.b) != null && Build.VERSION.SDK_INT >= 24) {
            return new ykf(((Drawable) this.b).getConstantState());
        }
        this.c.a = getChangingConfigurations();
        return this.c;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = (Drawable) this.b;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.c.b.i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = (Drawable) this.b;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.c.b.h;
    }

    @Override // yp2, android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int i;
        int i2;
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        xkf xkfVar = this.c;
        xkfVar.b = new wkf();
        TypedArray d = vdi.d(resources, theme, attributeSet, jf0.b);
        xkf xkfVar2 = this.c;
        wkf wkfVar = xkfVar2.b;
        int i3 = !vdi.c(xmlPullParser, "tintMode") ? -1 : d.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i3 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i3 != 5) {
            if (i3 != 9) {
                switch (i3) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        xkfVar2.d = mode;
        ColorStateList colorStateList = null;
        int i4 = 1;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
            TypedValue typedValue = new TypedValue();
            d.getValue(1, typedValue);
            int i5 = typedValue.type;
            if (i5 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i5 < 28 || i5 > 31) {
                Resources resources2 = d.getResources();
                int resourceId = d.getResourceId(1, 0);
                ThreadLocal threadLocal = dn2.a;
                try {
                    colorStateList = dn2.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                }
            } else {
                colorStateList = ColorStateList.valueOf(typedValue.data);
            }
        }
        ColorStateList colorStateList2 = colorStateList;
        if (colorStateList2 != null) {
            xkfVar2.c = colorStateList2;
        }
        boolean z = xkfVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        xkfVar2.e = z;
        float f = wkfVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        wkfVar.j = f;
        float f2 = wkfVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        wkfVar.k = f2;
        if (wkfVar.j <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        wkfVar.h = d.getDimension(3, wkfVar.h);
        float dimension = d.getDimension(2, wkfVar.i);
        wkfVar.i = dimension;
        if (wkfVar.h <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = wkfVar.getAlpha();
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = d.getFloat(4, alpha);
        }
        wkfVar.setAlpha(alpha);
        String string = d.getString(0);
        if (string != null) {
            wkfVar.m = string;
            wkfVar.o.put(string, wkfVar);
        }
        d.recycle();
        xkfVar.a = getChangingConfigurations();
        xkfVar.k = true;
        xkf xkfVar3 = this.c;
        wkf wkfVar2 = xkfVar3.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        tkf tkfVar = wkfVar2.g;
        cu cuVar = wkfVar2.o;
        arrayDeque.push(tkfVar);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != i4 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                tkf tkfVar2 = (tkf) arrayDeque.peek();
                i = depth;
                if ("path".equals(name)) {
                    skf skfVar = new skf();
                    skfVar.e = 0.0f;
                    skfVar.g = 1.0f;
                    skfVar.h = 1.0f;
                    skfVar.i = 0.0f;
                    skfVar.j = 1.0f;
                    skfVar.k = 0.0f;
                    Paint.Cap cap = Paint.Cap.BUTT;
                    skfVar.l = cap;
                    Paint.Join join = Paint.Join.MITER;
                    skfVar.m = join;
                    skfVar.n = 4.0f;
                    TypedArray d2 = vdi.d(resources, theme, attributeSet, jf0.d);
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        String string2 = d2.getString(0);
                        if (string2 != null) {
                            skfVar.b = string2;
                        }
                        String string3 = d2.getString(2);
                        if (string3 != null) {
                            skfVar.a = f6i.c(string3);
                        }
                        skfVar.f = vdi.a(d2, xmlPullParser, theme, "fillColor", 1);
                        float f3 = skfVar.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                            f3 = d2.getFloat(12, f3);
                        }
                        skfVar.h = f3;
                        int i6 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? d2.getInt(8, -1) : -1;
                        skfVar.l = i6 != 0 ? i6 != 1 ? i6 != 2 ? skfVar.l : Paint.Cap.SQUARE : Paint.Cap.ROUND : cap;
                        int i7 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? d2.getInt(9, -1) : -1;
                        skfVar.m = i7 != 0 ? i7 != 1 ? i7 != 2 ? skfVar.m : Paint.Join.BEVEL : Paint.Join.ROUND : join;
                        float f4 = skfVar.n;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                            f4 = d2.getFloat(10, f4);
                        }
                        skfVar.n = f4;
                        skfVar.d = vdi.a(d2, xmlPullParser, theme, "strokeColor", 3);
                        float f5 = skfVar.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                            f5 = d2.getFloat(11, f5);
                        }
                        skfVar.g = f5;
                        float f6 = skfVar.e;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                            f6 = d2.getFloat(4, f6);
                        }
                        skfVar.e = f6;
                        float f7 = skfVar.j;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                            f7 = d2.getFloat(6, f7);
                        }
                        skfVar.j = f7;
                        float f8 = skfVar.k;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                            f8 = d2.getFloat(7, f8);
                        }
                        skfVar.k = f8;
                        float f9 = skfVar.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                            f9 = d2.getFloat(5, f9);
                        }
                        skfVar.i = f9;
                        int i8 = skfVar.c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                            i8 = d2.getInt(13, i8);
                        }
                        skfVar.c = i8;
                    }
                    d2.recycle();
                    tkfVar2.b.add(skfVar);
                    if (skfVar.getPathName() != null) {
                        cuVar.put(skfVar.getPathName(), skfVar);
                    }
                    xkfVar3.a = xkfVar3.a;
                    z2 = false;
                } else if ("clip-path".equals(name)) {
                    rkf rkfVar = new rkf();
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        TypedArray d3 = vdi.d(resources, theme, attributeSet, jf0.e);
                        String string4 = d3.getString(0);
                        if (string4 != null) {
                            rkfVar.b = string4;
                        }
                        String string5 = d3.getString(1);
                        if (string5 != null) {
                            rkfVar.a = f6i.c(string5);
                        }
                        rkfVar.c = !vdi.c(xmlPullParser, "fillType") ? 0 : d3.getInt(2, 0);
                        d3.recycle();
                    }
                    tkfVar2.b.add(rkfVar);
                    if (rkfVar.getPathName() != null) {
                        cuVar.put(rkfVar.getPathName(), rkfVar);
                    }
                    xkfVar3.a = xkfVar3.a;
                } else if ("group".equals(name)) {
                    tkf tkfVar3 = new tkf();
                    TypedArray d4 = vdi.d(resources, theme, attributeSet, jf0.c);
                    float f10 = tkfVar3.c;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                        f10 = d4.getFloat(5, f10);
                    }
                    tkfVar3.c = f10;
                    tkfVar3.d = d4.getFloat(1, tkfVar3.d);
                    tkfVar3.e = d4.getFloat(2, tkfVar3.e);
                    float f11 = tkfVar3.f;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                        f11 = d4.getFloat(3, f11);
                    }
                    tkfVar3.f = f11;
                    float f12 = tkfVar3.g;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                        f12 = d4.getFloat(4, f12);
                    }
                    tkfVar3.g = f12;
                    float f13 = tkfVar3.h;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                        f13 = d4.getFloat(6, f13);
                    }
                    tkfVar3.h = f13;
                    float f14 = tkfVar3.i;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                        f14 = d4.getFloat(7, f14);
                    }
                    tkfVar3.i = f14;
                    String string6 = d4.getString(0);
                    if (string6 != null) {
                        tkfVar3.k = string6;
                    }
                    tkfVar3.c();
                    d4.recycle();
                    tkfVar2.b.add(tkfVar3);
                    arrayDeque.push(tkfVar3);
                    if (tkfVar3.getGroupName() != null) {
                        cuVar.put(tkfVar3.getGroupName(), tkfVar3);
                    }
                    xkfVar3.a = xkfVar3.a;
                }
                i2 = 1;
            } else {
                i = depth;
                i2 = 1;
                if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                    arrayDeque.pop();
                }
            }
            eventType = xmlPullParser.next();
            i4 = i2;
            depth = i;
        }
        if (z2) {
            throw new XmlPullParserException("no path defined");
        }
        this.d = d(xkfVar.c, xkfVar.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = (Drawable) this.b;
        return drawable != null ? drawable.isAutoMirrored() : this.c.e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        xkf xkfVar = this.c;
        if (xkfVar == null) {
            return false;
        }
        wkf wkfVar = xkfVar.b;
        Boolean bool = wkfVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(wkfVar.g.a());
            wkfVar.n = bool;
        }
        if (bool.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.c.c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f && super.mutate() == this) {
            xkf xkfVar = this.c;
            xkf xkfVar2 = new xkf();
            xkfVar2.c = null;
            xkfVar2.d = w;
            if (xkfVar != null) {
                xkfVar2.a = xkfVar.a;
                wkf wkfVar = new wkf(xkfVar.b);
                xkfVar2.b = wkfVar;
                if (xkfVar.b.e != null) {
                    wkfVar.e = new Paint(xkfVar.b.e);
                }
                if (xkfVar.b.d != null) {
                    xkfVar2.b.d = new Paint(xkfVar.b.d);
                }
                xkfVar2.c = xkfVar.c;
                xkfVar2.d = xkfVar.d;
                xkfVar2.e = xkfVar.e;
            }
            this.c = xkfVar2;
            this.f = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z;
        PorterDuff.Mode mode;
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        xkf xkfVar = this.c;
        ColorStateList colorStateList = xkfVar.c;
        if (colorStateList == null || (mode = xkfVar.d) == null) {
            z = false;
        } else {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        wkf wkfVar = xkfVar.b;
        Boolean bool = wkfVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(wkfVar.g.a());
            wkfVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = xkfVar.b.g.b(iArr);
            xkfVar.k |= b;
            if (b) {
                invalidateSelf();
                return true;
            }
        }
        return z;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // yp2, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setAlpha(i);
        } else if (this.c.b.getRootAlpha() != i) {
            this.c.b.setRootAlpha(i);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setAutoMirrored(z);
        } else {
            this.c.e = z;
        }
    }

    @Override // yp2, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.e = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setTint(i);
        } else {
            setTintList(ColorStateList.valueOf(i));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        xkf xkfVar = this.c;
        if (xkfVar.c != colorStateList) {
            xkfVar.c = colorStateList;
            this.d = d(colorStateList, xkfVar.d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        xkf xkfVar = this.c;
        if (xkfVar.d != mode) {
            xkfVar.d = mode;
            this.d = d(xkfVar.c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        Drawable drawable = (Drawable) this.b;
        return drawable != null ? drawable.setVisible(z, z2) : super.setVisible(z, z2);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    public zkf(xkf xkfVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = xkfVar;
        this.d = d(xkfVar.c, xkfVar.d);
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) {
        Drawable drawable = (Drawable) this.b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }
}
