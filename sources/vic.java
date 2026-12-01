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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class vic extends uq2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public tic c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public vic() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        tic ticVar = new tic();
        ticVar.c = null;
        ticVar.d = w;
        ticVar.b = new sic();
        this.c = ticVar;
    }

    public static vic c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            vic vicVar = new vic();
            ThreadLocal threadLocal = ti9.a;
            vicVar.b = resources.getDrawable(i, theme);
            new uic(((Drawable) vicVar.b).getConstantState());
            return vicVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    vic vicVar2 = new vic();
                    vicVar2.inflate(resources, xml, asAttributeSet, theme);
                    return vicVar2;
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
        tic ticVar = this.c;
        Bitmap bitmap = ticVar.f;
        if (bitmap == null || min != bitmap.getWidth() || min2 != ticVar.f.getHeight()) {
            ticVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
            ticVar.k = true;
        }
        boolean z = this.h;
        tic ticVar2 = this.c;
        if (!z) {
            ticVar2.f.eraseColor(0);
            Canvas canvas2 = new Canvas(ticVar2.f);
            sic sicVar = ticVar2.b;
            sicVar.a(sicVar.g, sic.p, canvas2, min, min2);
        } else if (ticVar2.k || ticVar2.g != ticVar2.c || ticVar2.h != ticVar2.d || ticVar2.j != ticVar2.e || ticVar2.i != ticVar2.b.getRootAlpha()) {
            tic ticVar3 = this.c;
            ticVar3.f.eraseColor(0);
            Canvas canvas3 = new Canvas(ticVar3.f);
            sic sicVar2 = ticVar3.b;
            sicVar2.a(sicVar2.g, sic.p, canvas3, min, min2);
            tic ticVar4 = this.c;
            ticVar4.g = ticVar4.c;
            ticVar4.h = ticVar4.d;
            ticVar4.i = ticVar4.b.getRootAlpha();
            ticVar4.j = ticVar4.e;
            ticVar4.k = false;
        }
        tic ticVar5 = this.c;
        if (ticVar5.b.getRootAlpha() < 255 || colorFilter != null) {
            if (ticVar5.l == null) {
                Paint paint2 = new Paint();
                ticVar5.l = paint2;
                paint2.setFilterBitmap(true);
            }
            ticVar5.l.setAlpha(ticVar5.b.getRootAlpha());
            ticVar5.l.setColorFilter(colorFilter);
            paint = ticVar5.l;
        } else {
            paint = null;
        }
        canvas.drawBitmap(ticVar5.f, (Rect) null, rect, paint);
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
            return new uic(((Drawable) this.b).getConstantState());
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

    @Override // uq2, android.graphics.drawable.Drawable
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
        tic ticVar = this.c;
        ticVar.b = new sic();
        TypedArray d = l7f.d(resources, theme, attributeSet, be0.b);
        tic ticVar2 = this.c;
        sic sicVar = ticVar2.b;
        int i3 = !l7f.c(xmlPullParser, "tintMode") ? -1 : d.getInt(6, -1);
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
        ticVar2.d = mode;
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
                ThreadLocal threadLocal = xn2.a;
                try {
                    colorStateList = xn2.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                }
            } else {
                colorStateList = ColorStateList.valueOf(typedValue.data);
            }
        }
        ColorStateList colorStateList2 = colorStateList;
        if (colorStateList2 != null) {
            ticVar2.c = colorStateList2;
        }
        boolean z = ticVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        ticVar2.e = z;
        float f = sicVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        sicVar.j = f;
        float f2 = sicVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        sicVar.k = f2;
        if (sicVar.j <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        sicVar.h = d.getDimension(3, sicVar.h);
        float dimension = d.getDimension(2, sicVar.i);
        sicVar.i = dimension;
        if (sicVar.h <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = sicVar.getAlpha();
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = d.getFloat(4, alpha);
        }
        sicVar.setAlpha(alpha);
        String string = d.getString(0);
        if (string != null) {
            sicVar.m = string;
            sicVar.o.put(string, sicVar);
        }
        d.recycle();
        ticVar.a = getChangingConfigurations();
        ticVar.k = true;
        tic ticVar3 = this.c;
        sic sicVar2 = ticVar3.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        pic picVar = sicVar2.g;
        os osVar = sicVar2.o;
        arrayDeque.push(picVar);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != i4 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                pic picVar2 = (pic) arrayDeque.peek();
                i = depth;
                if ("path".equals(name)) {
                    oic oicVar = new oic();
                    oicVar.e = 0.0f;
                    oicVar.g = 1.0f;
                    oicVar.h = 1.0f;
                    oicVar.i = 0.0f;
                    oicVar.j = 1.0f;
                    oicVar.k = 0.0f;
                    Paint.Cap cap = Paint.Cap.BUTT;
                    oicVar.l = cap;
                    Paint.Join join = Paint.Join.MITER;
                    oicVar.m = join;
                    oicVar.n = 4.0f;
                    TypedArray d2 = l7f.d(resources, theme, attributeSet, be0.d);
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        String string2 = d2.getString(0);
                        if (string2 != null) {
                            oicVar.b = string2;
                        }
                        String string3 = d2.getString(2);
                        if (string3 != null) {
                            oicVar.a = f1f.c(string3);
                        }
                        oicVar.f = l7f.a(d2, xmlPullParser, theme, "fillColor", 1);
                        float f3 = oicVar.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                            f3 = d2.getFloat(12, f3);
                        }
                        oicVar.h = f3;
                        int i6 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? d2.getInt(8, -1) : -1;
                        oicVar.l = i6 != 0 ? i6 != 1 ? i6 != 2 ? oicVar.l : Paint.Cap.SQUARE : Paint.Cap.ROUND : cap;
                        int i7 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? d2.getInt(9, -1) : -1;
                        oicVar.m = i7 != 0 ? i7 != 1 ? i7 != 2 ? oicVar.m : Paint.Join.BEVEL : Paint.Join.ROUND : join;
                        float f4 = oicVar.n;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                            f4 = d2.getFloat(10, f4);
                        }
                        oicVar.n = f4;
                        oicVar.d = l7f.a(d2, xmlPullParser, theme, "strokeColor", 3);
                        float f5 = oicVar.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                            f5 = d2.getFloat(11, f5);
                        }
                        oicVar.g = f5;
                        float f6 = oicVar.e;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                            f6 = d2.getFloat(4, f6);
                        }
                        oicVar.e = f6;
                        float f7 = oicVar.j;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                            f7 = d2.getFloat(6, f7);
                        }
                        oicVar.j = f7;
                        float f8 = oicVar.k;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                            f8 = d2.getFloat(7, f8);
                        }
                        oicVar.k = f8;
                        float f9 = oicVar.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                            f9 = d2.getFloat(5, f9);
                        }
                        oicVar.i = f9;
                        int i8 = oicVar.c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                            i8 = d2.getInt(13, i8);
                        }
                        oicVar.c = i8;
                    }
                    d2.recycle();
                    picVar2.b.add(oicVar);
                    if (oicVar.getPathName() != null) {
                        osVar.put(oicVar.getPathName(), oicVar);
                    }
                    ticVar3.a = ticVar3.a;
                    z2 = false;
                } else if ("clip-path".equals(name)) {
                    nic nicVar = new nic();
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        TypedArray d3 = l7f.d(resources, theme, attributeSet, be0.e);
                        String string4 = d3.getString(0);
                        if (string4 != null) {
                            nicVar.b = string4;
                        }
                        String string5 = d3.getString(1);
                        if (string5 != null) {
                            nicVar.a = f1f.c(string5);
                        }
                        nicVar.c = !l7f.c(xmlPullParser, "fillType") ? 0 : d3.getInt(2, 0);
                        d3.recycle();
                    }
                    picVar2.b.add(nicVar);
                    if (nicVar.getPathName() != null) {
                        osVar.put(nicVar.getPathName(), nicVar);
                    }
                    ticVar3.a = ticVar3.a;
                } else if ("group".equals(name)) {
                    pic picVar3 = new pic();
                    TypedArray d4 = l7f.d(resources, theme, attributeSet, be0.c);
                    float f10 = picVar3.c;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                        f10 = d4.getFloat(5, f10);
                    }
                    picVar3.c = f10;
                    picVar3.d = d4.getFloat(1, picVar3.d);
                    picVar3.e = d4.getFloat(2, picVar3.e);
                    float f11 = picVar3.f;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                        f11 = d4.getFloat(3, f11);
                    }
                    picVar3.f = f11;
                    float f12 = picVar3.g;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                        f12 = d4.getFloat(4, f12);
                    }
                    picVar3.g = f12;
                    float f13 = picVar3.h;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                        f13 = d4.getFloat(6, f13);
                    }
                    picVar3.h = f13;
                    float f14 = picVar3.i;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                        f14 = d4.getFloat(7, f14);
                    }
                    picVar3.i = f14;
                    String string6 = d4.getString(0);
                    if (string6 != null) {
                        picVar3.k = string6;
                    }
                    picVar3.c();
                    d4.recycle();
                    picVar2.b.add(picVar3);
                    arrayDeque.push(picVar3);
                    if (picVar3.getGroupName() != null) {
                        osVar.put(picVar3.getGroupName(), picVar3);
                    }
                    ticVar3.a = ticVar3.a;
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
        this.d = d(ticVar.c, ticVar.d);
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
        tic ticVar = this.c;
        if (ticVar == null) {
            return false;
        }
        sic sicVar = ticVar.b;
        Boolean bool = sicVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(sicVar.g.a());
            sicVar.n = bool;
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
            tic ticVar = this.c;
            tic ticVar2 = new tic();
            ticVar2.c = null;
            ticVar2.d = w;
            if (ticVar != null) {
                ticVar2.a = ticVar.a;
                sic sicVar = new sic(ticVar.b);
                ticVar2.b = sicVar;
                if (ticVar.b.e != null) {
                    sicVar.e = new Paint(ticVar.b.e);
                }
                if (ticVar.b.d != null) {
                    ticVar2.b.d = new Paint(ticVar.b.d);
                }
                ticVar2.c = ticVar.c;
                ticVar2.d = ticVar.d;
                ticVar2.e = ticVar.e;
            }
            this.c = ticVar2;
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
        tic ticVar = this.c;
        ColorStateList colorStateList = ticVar.c;
        if (colorStateList == null || (mode = ticVar.d) == null) {
            z = false;
        } else {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        sic sicVar = ticVar.b;
        Boolean bool = sicVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(sicVar.g.a());
            sicVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = ticVar.b.g.b(iArr);
            ticVar.k |= b;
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

    @Override // uq2, android.graphics.drawable.Drawable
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

    @Override // uq2, android.graphics.drawable.Drawable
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
        tic ticVar = this.c;
        if (ticVar.c != colorStateList) {
            ticVar.c = colorStateList;
            this.d = d(colorStateList, ticVar.d);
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
        tic ticVar = this.c;
        if (ticVar.d != mode) {
            ticVar.d = mode;
            this.d = d(ticVar.c, mode);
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

    public vic(tic ticVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = ticVar;
        this.d = d(ticVar.c, ticVar.d);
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
