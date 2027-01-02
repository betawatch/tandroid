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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ykf extends cp2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public wkf c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public ykf() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        wkf wkfVar = new wkf();
        wkfVar.c = null;
        wkfVar.d = w;
        wkfVar.b = new vkf();
        this.c = wkfVar;
    }

    public static ykf c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            ykf ykfVar = new ykf();
            ThreadLocal threadLocal = ke9.a;
            ykfVar.b = resources.getDrawable(i, theme);
            new xkf(((Drawable) ykfVar.b).getConstantState());
            return ykfVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    ykf ykfVar2 = new ykf();
                    ykfVar2.inflate(resources, xml, asAttributeSet, theme);
                    return ykfVar2;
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
        wkf wkfVar = this.c;
        Bitmap bitmap = wkfVar.f;
        if (bitmap == null || min != bitmap.getWidth() || min2 != wkfVar.f.getHeight()) {
            wkfVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
            wkfVar.k = true;
        }
        boolean z = this.h;
        wkf wkfVar2 = this.c;
        if (!z) {
            wkfVar2.f.eraseColor(0);
            Canvas canvas2 = new Canvas(wkfVar2.f);
            vkf vkfVar = wkfVar2.b;
            vkfVar.a(vkfVar.g, vkf.p, canvas2, min, min2);
        } else if (wkfVar2.k || wkfVar2.g != wkfVar2.c || wkfVar2.h != wkfVar2.d || wkfVar2.j != wkfVar2.e || wkfVar2.i != wkfVar2.b.getRootAlpha()) {
            wkf wkfVar3 = this.c;
            wkfVar3.f.eraseColor(0);
            Canvas canvas3 = new Canvas(wkfVar3.f);
            vkf vkfVar2 = wkfVar3.b;
            vkfVar2.a(vkfVar2.g, vkf.p, canvas3, min, min2);
            wkf wkfVar4 = this.c;
            wkfVar4.g = wkfVar4.c;
            wkfVar4.h = wkfVar4.d;
            wkfVar4.i = wkfVar4.b.getRootAlpha();
            wkfVar4.j = wkfVar4.e;
            wkfVar4.k = false;
        }
        wkf wkfVar5 = this.c;
        if (wkfVar5.b.getRootAlpha() < 255 || colorFilter != null) {
            if (wkfVar5.l == null) {
                Paint paint2 = new Paint();
                wkfVar5.l = paint2;
                paint2.setFilterBitmap(true);
            }
            wkfVar5.l.setAlpha(wkfVar5.b.getRootAlpha());
            wkfVar5.l.setColorFilter(colorFilter);
            paint = wkfVar5.l;
        } else {
            paint = null;
        }
        canvas.drawBitmap(wkfVar5.f, (Rect) null, rect, paint);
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
            return new xkf(((Drawable) this.b).getConstantState());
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

    @Override // cp2, android.graphics.drawable.Drawable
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
        wkf wkfVar = this.c;
        wkfVar.b = new vkf();
        TypedArray d = qei.d(resources, theme, attributeSet, if0.b);
        wkf wkfVar2 = this.c;
        vkf vkfVar = wkfVar2.b;
        int i3 = !qei.c(xmlPullParser, "tintMode") ? -1 : d.getInt(6, -1);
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
        wkfVar2.d = mode;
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
                ThreadLocal threadLocal = hm2.a;
                try {
                    colorStateList = hm2.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                }
            } else {
                colorStateList = ColorStateList.valueOf(typedValue.data);
            }
        }
        ColorStateList colorStateList2 = colorStateList;
        if (colorStateList2 != null) {
            wkfVar2.c = colorStateList2;
        }
        boolean z = wkfVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        wkfVar2.e = z;
        float f = vkfVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        vkfVar.j = f;
        float f2 = vkfVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        vkfVar.k = f2;
        if (vkfVar.j <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        vkfVar.h = d.getDimension(3, vkfVar.h);
        float dimension = d.getDimension(2, vkfVar.i);
        vkfVar.i = dimension;
        if (vkfVar.h <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = vkfVar.getAlpha();
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = d.getFloat(4, alpha);
        }
        vkfVar.setAlpha(alpha);
        String string = d.getString(0);
        if (string != null) {
            vkfVar.m = string;
            vkfVar.o.put(string, vkfVar);
        }
        d.recycle();
        wkfVar.a = getChangingConfigurations();
        wkfVar.k = true;
        wkf wkfVar3 = this.c;
        vkf vkfVar2 = wkfVar3.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        skf skfVar = vkfVar2.g;
        cu cuVar = vkfVar2.o;
        arrayDeque.push(skfVar);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != i4 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                skf skfVar2 = (skf) arrayDeque.peek();
                i = depth;
                if ("path".equals(name)) {
                    rkf rkfVar = new rkf();
                    rkfVar.e = 0.0f;
                    rkfVar.g = 1.0f;
                    rkfVar.h = 1.0f;
                    rkfVar.i = 0.0f;
                    rkfVar.j = 1.0f;
                    rkfVar.k = 0.0f;
                    Paint.Cap cap = Paint.Cap.BUTT;
                    rkfVar.l = cap;
                    Paint.Join join = Paint.Join.MITER;
                    rkfVar.m = join;
                    rkfVar.n = 4.0f;
                    TypedArray d2 = qei.d(resources, theme, attributeSet, if0.d);
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        String string2 = d2.getString(0);
                        if (string2 != null) {
                            rkfVar.b = string2;
                        }
                        String string3 = d2.getString(2);
                        if (string3 != null) {
                            rkfVar.a = o6i.c(string3);
                        }
                        rkfVar.f = qei.a(d2, xmlPullParser, theme, "fillColor", 1);
                        float f3 = rkfVar.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                            f3 = d2.getFloat(12, f3);
                        }
                        rkfVar.h = f3;
                        int i6 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? d2.getInt(8, -1) : -1;
                        rkfVar.l = i6 != 0 ? i6 != 1 ? i6 != 2 ? rkfVar.l : Paint.Cap.SQUARE : Paint.Cap.ROUND : cap;
                        int i7 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? d2.getInt(9, -1) : -1;
                        rkfVar.m = i7 != 0 ? i7 != 1 ? i7 != 2 ? rkfVar.m : Paint.Join.BEVEL : Paint.Join.ROUND : join;
                        float f4 = rkfVar.n;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                            f4 = d2.getFloat(10, f4);
                        }
                        rkfVar.n = f4;
                        rkfVar.d = qei.a(d2, xmlPullParser, theme, "strokeColor", 3);
                        float f5 = rkfVar.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                            f5 = d2.getFloat(11, f5);
                        }
                        rkfVar.g = f5;
                        float f6 = rkfVar.e;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                            f6 = d2.getFloat(4, f6);
                        }
                        rkfVar.e = f6;
                        float f7 = rkfVar.j;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                            f7 = d2.getFloat(6, f7);
                        }
                        rkfVar.j = f7;
                        float f8 = rkfVar.k;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                            f8 = d2.getFloat(7, f8);
                        }
                        rkfVar.k = f8;
                        float f9 = rkfVar.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                            f9 = d2.getFloat(5, f9);
                        }
                        rkfVar.i = f9;
                        int i8 = rkfVar.c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                            i8 = d2.getInt(13, i8);
                        }
                        rkfVar.c = i8;
                    }
                    d2.recycle();
                    skfVar2.b.add(rkfVar);
                    if (rkfVar.getPathName() != null) {
                        cuVar.put(rkfVar.getPathName(), rkfVar);
                    }
                    wkfVar3.a = wkfVar3.a;
                    z2 = false;
                } else if ("clip-path".equals(name)) {
                    qkf qkfVar = new qkf();
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        TypedArray d3 = qei.d(resources, theme, attributeSet, if0.e);
                        String string4 = d3.getString(0);
                        if (string4 != null) {
                            qkfVar.b = string4;
                        }
                        String string5 = d3.getString(1);
                        if (string5 != null) {
                            qkfVar.a = o6i.c(string5);
                        }
                        qkfVar.c = !qei.c(xmlPullParser, "fillType") ? 0 : d3.getInt(2, 0);
                        d3.recycle();
                    }
                    skfVar2.b.add(qkfVar);
                    if (qkfVar.getPathName() != null) {
                        cuVar.put(qkfVar.getPathName(), qkfVar);
                    }
                    wkfVar3.a = wkfVar3.a;
                } else if ("group".equals(name)) {
                    skf skfVar3 = new skf();
                    TypedArray d4 = qei.d(resources, theme, attributeSet, if0.c);
                    float f10 = skfVar3.c;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                        f10 = d4.getFloat(5, f10);
                    }
                    skfVar3.c = f10;
                    skfVar3.d = d4.getFloat(1, skfVar3.d);
                    skfVar3.e = d4.getFloat(2, skfVar3.e);
                    float f11 = skfVar3.f;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                        f11 = d4.getFloat(3, f11);
                    }
                    skfVar3.f = f11;
                    float f12 = skfVar3.g;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                        f12 = d4.getFloat(4, f12);
                    }
                    skfVar3.g = f12;
                    float f13 = skfVar3.h;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                        f13 = d4.getFloat(6, f13);
                    }
                    skfVar3.h = f13;
                    float f14 = skfVar3.i;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                        f14 = d4.getFloat(7, f14);
                    }
                    skfVar3.i = f14;
                    String string6 = d4.getString(0);
                    if (string6 != null) {
                        skfVar3.k = string6;
                    }
                    skfVar3.c();
                    d4.recycle();
                    skfVar2.b.add(skfVar3);
                    arrayDeque.push(skfVar3);
                    if (skfVar3.getGroupName() != null) {
                        cuVar.put(skfVar3.getGroupName(), skfVar3);
                    }
                    wkfVar3.a = wkfVar3.a;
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
        this.d = d(wkfVar.c, wkfVar.d);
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
        wkf wkfVar = this.c;
        if (wkfVar == null) {
            return false;
        }
        vkf vkfVar = wkfVar.b;
        Boolean bool = vkfVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(vkfVar.g.a());
            vkfVar.n = bool;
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
            wkf wkfVar = this.c;
            wkf wkfVar2 = new wkf();
            wkfVar2.c = null;
            wkfVar2.d = w;
            if (wkfVar != null) {
                wkfVar2.a = wkfVar.a;
                vkf vkfVar = new vkf(wkfVar.b);
                wkfVar2.b = vkfVar;
                if (wkfVar.b.e != null) {
                    vkfVar.e = new Paint(wkfVar.b.e);
                }
                if (wkfVar.b.d != null) {
                    wkfVar2.b.d = new Paint(wkfVar.b.d);
                }
                wkfVar2.c = wkfVar.c;
                wkfVar2.d = wkfVar.d;
                wkfVar2.e = wkfVar.e;
            }
            this.c = wkfVar2;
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
        wkf wkfVar = this.c;
        ColorStateList colorStateList = wkfVar.c;
        if (colorStateList == null || (mode = wkfVar.d) == null) {
            z = false;
        } else {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        vkf vkfVar = wkfVar.b;
        Boolean bool = vkfVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(vkfVar.g.a());
            vkfVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = wkfVar.b.g.b(iArr);
            wkfVar.k |= b;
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

    @Override // cp2, android.graphics.drawable.Drawable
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

    @Override // cp2, android.graphics.drawable.Drawable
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
        wkf wkfVar = this.c;
        if (wkfVar.c != colorStateList) {
            wkfVar.c = colorStateList;
            this.d = d(colorStateList, wkfVar.d);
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
        wkf wkfVar = this.c;
        if (wkfVar.d != mode) {
            wkfVar.d = mode;
            this.d = d(wkfVar.c, mode);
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

    public ykf(wkf wkfVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = wkfVar;
        this.d = d(wkfVar.c, wkfVar.d);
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
