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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class znc extends cs2 {
    public static final PorterDuff.Mode w = PorterDuff.Mode.SRC_IN;
    public xnc c;
    public PorterDuffColorFilter d;
    public ColorFilter e;
    public boolean f;
    public boolean h;
    public final float[] n;
    public final Matrix r;
    public final Rect s;

    public znc() {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        xnc xncVar = new xnc();
        xncVar.c = null;
        xncVar.d = w;
        xncVar.b = new wnc();
        this.c = xncVar;
    }

    public static znc c(Resources resources, int i, Resources.Theme theme) {
        int next;
        if (Build.VERSION.SDK_INT >= 24) {
            znc zncVar = new znc();
            ThreadLocal threadLocal = sm9.a;
            zncVar.b = resources.getDrawable(i, theme);
            new ync(((Drawable) zncVar.b).getConstantState());
            return zncVar;
        }
        try {
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    znc zncVar2 = new znc();
                    zncVar2.inflate(resources, xml, asAttributeSet, theme);
                    return zncVar2;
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
        xnc xncVar = this.c;
        Bitmap bitmap = xncVar.f;
        if (bitmap == null || min != bitmap.getWidth() || min2 != xncVar.f.getHeight()) {
            xncVar.f = Bitmap.createBitmap(min, min2, Bitmap.Config.ARGB_8888);
            xncVar.k = true;
        }
        boolean z = this.h;
        xnc xncVar2 = this.c;
        if (!z) {
            xncVar2.f.eraseColor(0);
            Canvas canvas2 = new Canvas(xncVar2.f);
            wnc wncVar = xncVar2.b;
            wncVar.a(wncVar.g, wnc.p, canvas2, min, min2);
        } else if (xncVar2.k || xncVar2.g != xncVar2.c || xncVar2.h != xncVar2.d || xncVar2.j != xncVar2.e || xncVar2.i != xncVar2.b.getRootAlpha()) {
            xnc xncVar3 = this.c;
            xncVar3.f.eraseColor(0);
            Canvas canvas3 = new Canvas(xncVar3.f);
            wnc wncVar2 = xncVar3.b;
            wncVar2.a(wncVar2.g, wnc.p, canvas3, min, min2);
            xnc xncVar4 = this.c;
            xncVar4.g = xncVar4.c;
            xncVar4.h = xncVar4.d;
            xncVar4.i = xncVar4.b.getRootAlpha();
            xncVar4.j = xncVar4.e;
            xncVar4.k = false;
        }
        xnc xncVar5 = this.c;
        if (xncVar5.b.getRootAlpha() < 255 || colorFilter != null) {
            if (xncVar5.l == null) {
                Paint paint2 = new Paint();
                xncVar5.l = paint2;
                paint2.setFilterBitmap(true);
            }
            xncVar5.l.setAlpha(xncVar5.b.getRootAlpha());
            xncVar5.l.setColorFilter(colorFilter);
            paint = xncVar5.l;
        } else {
            paint = null;
        }
        canvas.drawBitmap(xncVar5.f, (Rect) null, rect, paint);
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
            return new ync(((Drawable) this.b).getConstantState());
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

    @Override // cs2, android.graphics.drawable.Drawable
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
        xnc xncVar = this.c;
        xncVar.b = new wnc();
        TypedArray d = ddf.d(resources, theme, attributeSet, af0.b);
        xnc xncVar2 = this.c;
        wnc wncVar = xncVar2.b;
        int i3 = !ddf.c(xmlPullParser, "tintMode") ? -1 : d.getInt(6, -1);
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
        xncVar2.d = mode;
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
                ThreadLocal threadLocal = gp2.a;
                try {
                    colorStateList = gp2.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
                }
            } else {
                colorStateList = ColorStateList.valueOf(typedValue.data);
            }
        }
        ColorStateList colorStateList2 = colorStateList;
        if (colorStateList2 != null) {
            xncVar2.c = colorStateList2;
        }
        boolean z = xncVar2.e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z = d.getBoolean(5, z);
        }
        xncVar2.e = z;
        float f = wncVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f = d.getFloat(7, f);
        }
        wncVar.j = f;
        float f2 = wncVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f2 = d.getFloat(8, f2);
        }
        wncVar.k = f2;
        if (wncVar.j <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f2 <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
        }
        wncVar.h = d.getDimension(3, wncVar.h);
        float dimension = d.getDimension(2, wncVar.i);
        wncVar.i = dimension;
        if (wncVar.h <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires width > 0");
        }
        if (dimension <= 0.0f) {
            throw new XmlPullParserException(d.getPositionDescription() + "<vector> tag requires height > 0");
        }
        float alpha = wncVar.getAlpha();
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
            alpha = d.getFloat(4, alpha);
        }
        wncVar.setAlpha(alpha);
        String string = d.getString(0);
        if (string != null) {
            wncVar.m = string;
            wncVar.o.put(string, wncVar);
        }
        d.recycle();
        xncVar.a = getChangingConfigurations();
        xncVar.k = true;
        xnc xncVar3 = this.c;
        wnc wncVar2 = xncVar3.b;
        ArrayDeque arrayDeque = new ArrayDeque();
        tnc tncVar = wncVar2.g;
        pt ptVar = wncVar2.o;
        arrayDeque.push(tncVar);
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        boolean z2 = true;
        while (eventType != i4 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                tnc tncVar2 = (tnc) arrayDeque.peek();
                i = depth;
                if ("path".equals(name)) {
                    snc sncVar = new snc();
                    sncVar.e = 0.0f;
                    sncVar.g = 1.0f;
                    sncVar.h = 1.0f;
                    sncVar.i = 0.0f;
                    sncVar.j = 1.0f;
                    sncVar.k = 0.0f;
                    Paint.Cap cap = Paint.Cap.BUTT;
                    sncVar.l = cap;
                    Paint.Join join = Paint.Join.MITER;
                    sncVar.m = join;
                    sncVar.n = 4.0f;
                    TypedArray d2 = ddf.d(resources, theme, attributeSet, af0.d);
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        String string2 = d2.getString(0);
                        if (string2 != null) {
                            sncVar.b = string2;
                        }
                        String string3 = d2.getString(2);
                        if (string3 != null) {
                            sncVar.a = v6f.c(string3);
                        }
                        sncVar.f = ddf.a(d2, xmlPullParser, theme, "fillColor", 1);
                        float f3 = sncVar.h;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                            f3 = d2.getFloat(12, f3);
                        }
                        sncVar.h = f3;
                        int i6 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? d2.getInt(8, -1) : -1;
                        sncVar.l = i6 != 0 ? i6 != 1 ? i6 != 2 ? sncVar.l : Paint.Cap.SQUARE : Paint.Cap.ROUND : cap;
                        int i7 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? d2.getInt(9, -1) : -1;
                        sncVar.m = i7 != 0 ? i7 != 1 ? i7 != 2 ? sncVar.m : Paint.Join.BEVEL : Paint.Join.ROUND : join;
                        float f4 = sncVar.n;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                            f4 = d2.getFloat(10, f4);
                        }
                        sncVar.n = f4;
                        sncVar.d = ddf.a(d2, xmlPullParser, theme, "strokeColor", 3);
                        float f5 = sncVar.g;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                            f5 = d2.getFloat(11, f5);
                        }
                        sncVar.g = f5;
                        float f6 = sncVar.e;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                            f6 = d2.getFloat(4, f6);
                        }
                        sncVar.e = f6;
                        float f7 = sncVar.j;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                            f7 = d2.getFloat(6, f7);
                        }
                        sncVar.j = f7;
                        float f8 = sncVar.k;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                            f8 = d2.getFloat(7, f8);
                        }
                        sncVar.k = f8;
                        float f9 = sncVar.i;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                            f9 = d2.getFloat(5, f9);
                        }
                        sncVar.i = f9;
                        int i8 = sncVar.c;
                        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                            i8 = d2.getInt(13, i8);
                        }
                        sncVar.c = i8;
                    }
                    d2.recycle();
                    tncVar2.b.add(sncVar);
                    if (sncVar.getPathName() != null) {
                        ptVar.put(sncVar.getPathName(), sncVar);
                    }
                    xncVar3.a = xncVar3.a;
                    z2 = false;
                } else if ("clip-path".equals(name)) {
                    rnc rncVar = new rnc();
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                        TypedArray d3 = ddf.d(resources, theme, attributeSet, af0.e);
                        String string4 = d3.getString(0);
                        if (string4 != null) {
                            rncVar.b = string4;
                        }
                        String string5 = d3.getString(1);
                        if (string5 != null) {
                            rncVar.a = v6f.c(string5);
                        }
                        rncVar.c = !ddf.c(xmlPullParser, "fillType") ? 0 : d3.getInt(2, 0);
                        d3.recycle();
                    }
                    tncVar2.b.add(rncVar);
                    if (rncVar.getPathName() != null) {
                        ptVar.put(rncVar.getPathName(), rncVar);
                    }
                    xncVar3.a = xncVar3.a;
                } else if ("group".equals(name)) {
                    tnc tncVar3 = new tnc();
                    TypedArray d4 = ddf.d(resources, theme, attributeSet, af0.c);
                    float f10 = tncVar3.c;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "rotation") != null) {
                        f10 = d4.getFloat(5, f10);
                    }
                    tncVar3.c = f10;
                    tncVar3.d = d4.getFloat(1, tncVar3.d);
                    tncVar3.e = d4.getFloat(2, tncVar3.e);
                    float f11 = tncVar3.f;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleX") != null) {
                        f11 = d4.getFloat(3, f11);
                    }
                    tncVar3.f = f11;
                    float f12 = tncVar3.g;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "scaleY") != null) {
                        f12 = d4.getFloat(4, f12);
                    }
                    tncVar3.g = f12;
                    float f13 = tncVar3.h;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateX") != null) {
                        f13 = d4.getFloat(6, f13);
                    }
                    tncVar3.h = f13;
                    float f14 = tncVar3.i;
                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "translateY") != null) {
                        f14 = d4.getFloat(7, f14);
                    }
                    tncVar3.i = f14;
                    String string6 = d4.getString(0);
                    if (string6 != null) {
                        tncVar3.k = string6;
                    }
                    tncVar3.c();
                    d4.recycle();
                    tncVar2.b.add(tncVar3);
                    arrayDeque.push(tncVar3);
                    if (tncVar3.getGroupName() != null) {
                        ptVar.put(tncVar3.getGroupName(), tncVar3);
                    }
                    xncVar3.a = xncVar3.a;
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
        this.d = d(xncVar.c, xncVar.d);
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
        xnc xncVar = this.c;
        if (xncVar == null) {
            return false;
        }
        wnc wncVar = xncVar.b;
        Boolean bool = wncVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(wncVar.g.a());
            wncVar.n = bool;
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
            xnc xncVar = this.c;
            xnc xncVar2 = new xnc();
            xncVar2.c = null;
            xncVar2.d = w;
            if (xncVar != null) {
                xncVar2.a = xncVar.a;
                wnc wncVar = new wnc(xncVar.b);
                xncVar2.b = wncVar;
                if (xncVar.b.e != null) {
                    wncVar.e = new Paint(xncVar.b.e);
                }
                if (xncVar.b.d != null) {
                    xncVar2.b.d = new Paint(xncVar.b.d);
                }
                xncVar2.c = xncVar.c;
                xncVar2.d = xncVar.d;
                xncVar2.e = xncVar.e;
            }
            this.c = xncVar2;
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
        xnc xncVar = this.c;
        ColorStateList colorStateList = xncVar.c;
        if (colorStateList == null || (mode = xncVar.d) == null) {
            z = false;
        } else {
            this.d = d(colorStateList, mode);
            invalidateSelf();
            z = true;
        }
        wnc wncVar = xncVar.b;
        Boolean bool = wncVar.n;
        if (bool == null) {
            bool = Boolean.valueOf(wncVar.g.a());
            wncVar.n = bool;
        }
        if (bool.booleanValue()) {
            boolean b = xncVar.b.g.b(iArr);
            xncVar.k |= b;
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

    @Override // cs2, android.graphics.drawable.Drawable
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

    @Override // cs2, android.graphics.drawable.Drawable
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
        xnc xncVar = this.c;
        if (xncVar.c != colorStateList) {
            xncVar.c = colorStateList;
            this.d = d(colorStateList, xncVar.d);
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
        xnc xncVar = this.c;
        if (xncVar.d != mode) {
            xncVar.d = mode;
            this.d = d(xncVar.c, mode);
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

    public znc(xnc xncVar) {
        this.h = true;
        this.n = new float[9];
        this.r = new Matrix();
        this.s = new Rect();
        this.c = xncVar;
        this.d = d(xncVar.c, xncVar.d);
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
