// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.Xml;
import android.widget.ImageView;
import java.io.IOException;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public class wp implements mj0, nv4, oja {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;

    public wp(byte b) {
        this.a = b;
        switch (b) {
            case 17:
                this.c = new Object[8];
                this.b = 0;
                break;
            default:
                int i = bl0.y;
                this.c = new zr5[i];
                this.d = new Bitmap[i];
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01e9, code lost:
    
        r0 = new sp4(r6, r11, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01ef, code lost:
    
        r0 = new sp4(r6, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01e2, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01da, code lost:
    
        if (r9.size() <= 0) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01dc, code lost:
    
        r0 = new sp4(r9, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01e3, code lost:
    
        if (r0 == null) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01f5, code lost:
    
        if (r10 == 1) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01f8, code lost:
    
        if (r10 == 2) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01fa, code lost:
    
        r17 = (int[]) r0.b;
        r18 = (float[]) r0.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0208, code lost:
    
        if (r13 == 1) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x020a, code lost:
    
        if (r13 == 2) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x020c, code lost:
    
        r0 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x021d, code lost:
    
        r12 = new android.graphics.LinearGradient(r21, r24, r25, r16, r17, r18, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0268, code lost:
    
        return new wp(r12, (java.lang.Object) null, 0, (byte) 3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0217, code lost:
    
        r0 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x021a, code lost:
    
        r0 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0221, code lost:
    
        r12 = new android.graphics.SweepGradient(r8, r12, (int[]) r0.b, (float[]) r0.c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0234, code lost:
    
        if (r23 <= 0.0f) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0236, code lost:
    
        r21 = (int[]) r0.b;
        r22 = (float[]) r0.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0246, code lost:
    
        if (r13 == 1) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0248, code lost:
    
        if (r13 == 2) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x024a, code lost:
    
        r0 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x025b, code lost:
    
        r12 = new android.graphics.RadialGradient(r8, r12, r23, r21, r22, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0255, code lost:
    
        r0 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0258, code lost:
    
        r0 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0270, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01e7, code lost:
    
        if (r19 == false) goto L98;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static wp g(Resources resources, int i, Resources.Theme theme) {
        int next;
        float f;
        int i2;
        float f2;
        XmlResourceParser xml = resources.getXml(i);
        AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                String name = xml.getName();
                name.getClass();
                byte b = 3;
                Object obj = null;
                if (!name.equals("gradient")) {
                    if (name.equals("selector")) {
                        ColorStateList b2 = ko2.b(resources, xml, asAttributeSet, theme);
                        return new wp(obj, b2, b2.getDefaultColor(), b);
                    }
                    throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
                }
                String name2 = xml.getName();
                if (!name2.equals("gradient")) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
                }
                TypedArray d = k8f.d(resources, theme, asAttributeSet, c79.d);
                float f3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startX") != null ? d.getFloat(8, 0.0f) : 0.0f;
                float f4 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startY") != null ? d.getFloat(9, 0.0f) : 0.0f;
                float f5 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endX") != null ? d.getFloat(10, 0.0f) : 0.0f;
                float f6 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endY") != null ? d.getFloat(11, 0.0f) : 0.0f;
                float f7 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerX") != null ? d.getFloat(3, 0.0f) : 0.0f;
                float f8 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerY") != null ? d.getFloat(4, 0.0f) : 0.0f;
                int i3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", TeXSymbolParser.TYPE_ATTR) != null ? d.getInt(2, 0) : 0;
                int color = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "startColor") != null ? d.getColor(0, 0) : 0;
                boolean z = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null;
                int color2 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "centerColor") != null ? d.getColor(7, 0) : 0;
                int color3 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "endColor") != null ? d.getColor(1, 0) : 0;
                if (xml.getAttributeValue("http://schemas.android.com/apk/res/android", "tileMode") != null) {
                    f = f3;
                    i2 = d.getInt(6, 0);
                } else {
                    f = f3;
                    i2 = 0;
                }
                float f9 = xml.getAttributeValue("http://schemas.android.com/apk/res/android", "gradientRadius") != null ? d.getFloat(5, 0.0f) : 0.0f;
                d.recycle();
                int depth = xml.getDepth() + 1;
                ArrayList arrayList = new ArrayList(20);
                float f10 = f9;
                ArrayList arrayList2 = new ArrayList(20);
                while (true) {
                    int next2 = xml.next();
                    float f11 = f4;
                    if (next2 == 1) {
                        f2 = f5;
                        break;
                    }
                    int depth2 = xml.getDepth();
                    f2 = f5;
                    if (depth2 < depth && next2 == 3) {
                        break;
                    }
                    if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                        TypedArray d2 = k8f.d(resources, theme, asAttributeSet, c79.e);
                        boolean hasValue = d2.hasValue(0);
                        boolean hasValue2 = d2.hasValue(1);
                        if (!hasValue || !hasValue2) {
                            break;
                        }
                        int color4 = d2.getColor(0, 0);
                        float f12 = d2.getFloat(1, 0.0f);
                        d2.recycle();
                        arrayList2.add(Integer.valueOf(color4));
                        arrayList.add(Float.valueOf(f12));
                    }
                    f4 = f11;
                    f5 = f2;
                }
                throw new XmlPullParserException(xml.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
            }
        } while (next != 1);
        throw new XmlPullParserException("No start tag found");
    }

    public final void A(int i, long j, j63 j63Var) {
        ValueAnimator valueAnimator = (ValueAnimator) this.c;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) this.c).cancel();
        }
        int[] iArr = new int[1];
        this.b = 0;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, i);
        this.c = ofInt;
        ofInt.addUpdateListener(new sk(this, iArr, (byte) 25));
        ((ValueAnimator) this.c).addListener(new mc9(this, i, iArr));
        ((ValueAnimator) this.c).setDuration(j);
        ((ValueAnimator) this.c).setInterpolator(j63Var);
        ((ValueAnimator) this.c).start();
    }

    public final void B(long j, int i, long j2) {
        fx6 fx6Var = new fx6(1, i, null, 3, null, gic.i0(j), gic.i0(j2));
        r37 r37Var = (r37) this.c;
        r37Var.getClass();
        h(new bw2((Object) this, (Object) r37Var, (Object) fx6Var, (byte) 18));
    }

    public final void C(String str, ab4 ab4Var) {
        int i = this.b + 1;
        Object[] objArr = (Object[]) this.c;
        int length = objArr.length;
        int i2 = i << 1;
        if (i2 > length) {
            if (i2 < 0) {
                a37.c("cannot store more than MAX_VALUE elements");
                return;
            }
            int i3 = length + (length >> 1) + 1;
            if (i3 < i2) {
                i3 = Integer.highestOneBit(i2 - 1) << 1;
            }
            if (i3 < 0) {
                i3 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            }
            objArr = Arrays.copyOf(objArr, i3);
            this.c = objArr;
        }
        int i4 = this.b;
        int i5 = i4 << 1;
        objArr[i5] = str;
        objArr[i5 + 1] = ab4Var;
        this.b = i4 + 1;
    }

    @Override // oja
    public final boolean D() {
        wq7 wq7Var = (wq7) this.d;
        wq7Var.e1(wq7Var.t0(this.b, (s87) this.c, "forward", "copy_link"));
        return false;
    }

    public final void a(int i, int i2) {
        Bitmap bitmap;
        int i3 = (i2 << 16) + i;
        boolean z = this.b != i3;
        this.b = i3;
        for (int i4 = 0; i4 < bl0.y; i4++) {
            if (z || (bitmap = ((Bitmap[]) this.d)[i4]) == null || bitmap.isRecycled()) {
                Bitmap bitmap2 = ((Bitmap[]) this.d)[i4];
                if (bitmap2 != null) {
                    Utilities.e.c(new e00(bitmap2, (byte) 10));
                }
                ((Bitmap[]) this.d)[i4] = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            }
            zr5[] zr5VarArr = (zr5[]) this.c;
            if (zr5VarArr[i4] == null) {
                zr5VarArr[i4] = new zr5((i2 * i) << 1);
            }
        }
    }

    @Override // mj0
    public final lj0 b(bd3 bd3Var, long j) {
        long j2;
        switch (this.a) {
            case 4:
                long j3 = bd3Var.d;
                long j4 = j(bd3Var);
                long e = bd3Var.e();
                bd3Var.a(Math.max(6, ((ym4) this.c).c), false);
                long j5 = j(bd3Var);
                return (j4 > j || j5 <= j) ? j5 <= j ? new lj0(j5, -2, bd3Var.e()) : new lj0(j4, -1, j3) : new lj0(-9223372036854775807L, 0, e);
            default:
                long j6 = bd3Var.d;
                int min = (int) Math.min(112800L, bd3Var.c - j6);
                c38 c38Var = (c38) this.d;
                c38Var.K(min);
                bd3Var.d(c38Var.a, 0, min, false);
                int i = c38Var.c;
                long j7 = -1;
                long j8 = -1;
                long j9 = -9223372036854775807L;
                while (true) {
                    if (c38Var.a() >= 188) {
                        byte[] bArr = c38Var.a;
                        int i2 = c38Var.b;
                        while (true) {
                            if (i2 < i) {
                                j2 = -9223372036854775807L;
                                if (bArr[i2] != 71) {
                                    i2++;
                                }
                            } else {
                                j2 = -9223372036854775807L;
                            }
                        }
                        int i3 = i2 + ds7.R2;
                        if (i3 <= i) {
                            long a = f8f.a(c38Var, i2, this.b);
                            if (a != j2) {
                                long b = ((ryb) this.c).b(a);
                                if (b > j) {
                                    return j9 == j2 ? new lj0(b, -1, j6) : new lj0(-9223372036854775807L, 0, j6 + j8);
                                }
                                j9 = b;
                                if (100000 + j9 > j) {
                                    return new lj0(-9223372036854775807L, 0, j6 + i2);
                                }
                                j8 = i2;
                            }
                            c38Var.N(i3);
                            j7 = i3;
                        }
                    } else {
                        j2 = -9223372036854775807L;
                    }
                }
                return j9 != j2 ? new lj0(j9, -2, j6 + j7) : lj0.d;
        }
    }

    public final void c() {
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            dt3.a(drawable);
            f54 f54Var = (f54) this.d;
            if (f54Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = rp.b;
                fj9.n(drawable, f54Var, drawableState);
            }
        }
    }

    @Override // mj0
    public final void d() {
        switch (this.a) {
            case 4:
                break;
            default:
                c38 c38Var = (c38) this.d;
                byte[] bArr = gic.b;
                c38Var.L(bArr.length, bArr);
                break;
        }
    }

    public final xe9 e(boolean z) {
        ls5 ls5Var;
        ls5 ls5Var2;
        if (z && (ls5Var2 = (ls5) this.d) != null) {
            throw ls5Var2.a();
        }
        xe9 g = xe9.g(this.b, (Object[]) this.c, this);
        if (!z || (ls5Var = (ls5) this.d) == null) {
            return g;
        }
        throw ls5Var.a();
    }

    public ms5 f() {
        return e(false);
    }

    public final void h(kv2 kv2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            u37 u37Var = (u37) it.next();
            gic.X(u37Var.a, new lr6((Object) kv2Var, (Object) u37Var.b, (byte) 14));
        }
    }

    public final void i(int i, cr4 cr4Var, int i2, Object obj, long j) {
        h(new pq6(this, new fx6(1, i, cr4Var, i2, obj, gic.i0(j), -9223372036854775807L), (byte) 7));
    }

    public final long j(bd3 bd3Var) {
        long j;
        boolean a;
        int i;
        long j2 = bd3Var.c;
        t21 t21Var = (t21) this.d;
        ym4 ym4Var = (ym4) this.c;
        while (true) {
            if (bd3Var.e() >= j2 - 6) {
                j = 6;
                break;
            }
            int i2 = this.b;
            long e = bd3Var.e();
            c38 c38Var = new c38(17);
            bd3Var.d(c38Var.a, 0, 2, false);
            if (c38Var.g(0, ByteOrder.BIG_ENDIAN) != i2) {
                bd3Var.f = 0;
                bd3Var.a((int) (e - bd3Var.d), false);
                a = false;
                j = 6;
            } else {
                byte[] bArr = c38Var.a;
                int i3 = 0;
                j = 6;
                while (i3 < 15 && (i = bd3Var.i(2 + i3, 15 - i3, bArr)) != -1) {
                    i3 += i;
                }
                c38Var.M(i3 + 2);
                bd3Var.f = 0;
                bd3Var.a((int) (e - bd3Var.d), false);
                a = jse.a(c38Var, ym4Var, i2, t21Var);
            }
            if (a) {
                break;
            }
            bd3Var.a(1, false);
        }
        if (bd3Var.e() < j2 - j) {
            return t21Var.a;
        }
        bd3Var.a((int) (j2 - bd3Var.e()), false);
        return ym4Var.j;
    }

    public final Object l(int i) {
        SparseArray sparseArray = (SparseArray) this.c;
        if (this.b == -1) {
            this.b = 0;
        }
        while (true) {
            int i2 = this.b;
            if (i2 <= 0 || i >= sparseArray.keyAt(i2)) {
                break;
            }
            this.b--;
        }
        while (this.b < sparseArray.size() - 1 && i >= sparseArray.keyAt(this.b + 1)) {
            this.b++;
        }
        return sparseArray.valueAt(this.b);
    }

    public final String m() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.b + 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ((Object[]) this.c)[i2];
            if (obj instanceof aea) {
                aea aeaVar = (aea) obj;
                boolean a = ov5.a(aeaVar.e(), pjb.c);
                int[] iArr = (int[]) this.d;
                if (!a) {
                    int i3 = iArr[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(aeaVar.g(i3));
                    }
                } else if (iArr[i2] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.d)[i2]);
                    sb.append("]");
                }
            } else if (obj != wk7.c) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        return sb.toString();
    }

    public final boolean n() {
        ColorStateList colorStateList;
        return ((Shader) this.c) == null && (colorStateList = (ColorStateList) this.d) != null && colorStateList.isStateful();
    }

    public final void o(ie6 ie6Var, int i, int i2, cr4 cr4Var, int i3, Object obj, long j, long j2) {
        h(new t37(this, ie6Var, new fx6(i, i2, cr4Var, i3, obj, gic.i0(j), gic.i0(j2)), (byte) 1));
    }

    @Override // nv4
    public final void onSuccess(Object obj) {
        List list = (List) obj;
        m27 m27Var = (m27) this.d;
        u17 u17Var = m27Var.j;
        t07 t07Var = (t07) this.c;
        int i = this.b;
        u17Var.getClass();
        u17 u17Var2 = m27Var.j;
        if (i == -1) {
            u17Var2.t();
            u17Var2.t.w0(list);
        } else {
            u17Var2.t();
            u17Var2.t.Z(i, list);
        }
        dl8 dl8Var = new dl8();
        dl8Var.a.b(20);
        dl8Var.b();
        u17Var2.n(t07Var);
    }

    public final void p(ie6 ie6Var, int i) {
        q(ie6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void q(ie6 ie6Var, int i, int i2, cr4 cr4Var, int i3, Object obj, long j, long j2) {
        h(new t37(this, ie6Var, new fx6(i, i2, cr4Var, i3, obj, gic.i0(j), gic.i0(j2)), (byte) 0));
    }

    public final void r(ie6 ie6Var, int i, int i2, cr4 cr4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        h(new zf(this, ie6Var, new fx6(i, i2, cr4Var, i3, obj, gic.i0(j), gic.i0(j2)), iOException, z));
    }

    public final void s(ie6 ie6Var, int i, IOException iOException, boolean z) {
        r(ie6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
    }

    public final void t(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.c;
        Context context = imageView.getContext();
        int[] iArr = f79.f;
        xs9 v = xs9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        jnc.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = vxd.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                dt3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(v.n(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(dt3.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            v.y();
        }
    }

    public final String toString() {
        switch (this.a) {
            case 6:
                return m();
            default:
                return super.toString();
        }
    }

    public final void v(ie6 ie6Var, int i, int i2, cr4 cr4Var, int i3, Object obj, long j, long j2, int i4) {
        h(new mn((Object) this, (Object) ie6Var, (Object) new fx6(i, i2, cr4Var, i3, obj, gic.i0(j), gic.i0(j2)), i4, (byte) 5));
    }

    public wp x(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, bs5.b(objArr.length, i));
        }
        e3e.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public wp y(Set set) {
        if (np8.A(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, bs5.b(objArr.length, size));
            }
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            x(entry.getKey(), entry.getValue());
        }
        return this;
    }

    public final void z(int i) {
        A(i, 200L, j63.f);
    }

    private final void w() {
    }

    @Override // oja
    public final void u() {
    }

    @Override // nv4
    public final void k(Throwable th) {
    }

    public wp(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 18;
        this.b = i;
        this.d = str;
        this.c = arrayList;
    }

    public /* synthetic */ wp(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    public /* synthetic */ wp(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public wp(lc9 lc9Var) {
        this.a = (byte) 12;
        this.d = lc9Var;
    }

    public wp(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public wp(cx9 cx9Var) {
        this.a = (byte) 14;
        this.c = new SparseArray();
        this.d = cx9Var;
        this.b = -1;
    }

    public wp(ym4 ym4Var, int i) {
        this.a = (byte) 4;
        this.c = ym4Var;
        this.b = i;
        this.d = new t21();
    }

    public wp(int i, ryb rybVar) {
        this.a = (byte) 16;
        this.b = i;
        this.c = rybVar;
        this.d = new c38();
    }

    public wp(int i) {
        this.a = (byte) 5;
        this.c = new Object[i << 1];
        this.b = 0;
    }

    public /* synthetic */ wp(byte b, boolean z) {
        this.a = b;
    }

    public wp(cr4 cr4Var, int i, String str) {
        this.a = (byte) 7;
        this.c = cr4Var;
        this.b = i;
        this.d = str;
    }

    public wp(m27 m27Var, t07 t07Var, int i) {
        this.a = (byte) 8;
        this.d = m27Var;
        this.c = t07Var;
        this.b = i;
    }
}
