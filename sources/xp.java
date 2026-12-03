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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public class xp implements nj0, pv4, pja {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;

    public xp(byte b) {
        this.a = b;
        switch (b) {
            case 17:
                this.c = new Object[8];
                this.b = 0;
                break;
            default:
                int i = cl0.y;
                this.c = new bs5[i];
                this.d = new Bitmap[i];
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01e9, code lost:
    
        r0 = new up4(r6, r11, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01ef, code lost:
    
        r0 = new up4(r6, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01e2, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01da, code lost:
    
        if (r9.size() <= 0) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01dc, code lost:
    
        r0 = new up4(r9, r7);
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
    
        return new xp(r12, (java.lang.Object) null, 0, (byte) 3);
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
    public static xp g(Resources resources, int i, Resources.Theme theme) {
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
                        ColorStateList b2 = lo2.b(resources, xml, asAttributeSet, theme);
                        return new xp(obj, b2, b2.getDefaultColor(), b);
                    }
                    throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
                }
                String name2 = xml.getName();
                if (!name2.equals("gradient")) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
                }
                TypedArray d = k8f.d(resources, theme, asAttributeSet, d79.d);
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
                        TypedArray d2 = k8f.d(resources, theme, asAttributeSet, d79.e);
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

    public final void A(int i, long j, k63 k63Var) {
        ValueAnimator valueAnimator = (ValueAnimator) this.c;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) this.c).cancel();
        }
        int[] iArr = new int[1];
        this.b = 0;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, i);
        this.c = ofInt;
        ofInt.addUpdateListener(new tk(this, iArr, (byte) 25));
        ((ValueAnimator) this.c).addListener(new nc9(this, i, iArr));
        ((ValueAnimator) this.c).setDuration(j);
        ((ValueAnimator) this.c).setInterpolator(k63Var);
        ((ValueAnimator) this.c).start();
    }

    public final void B(long j, int i, long j2) {
        hx6 hx6Var = new hx6(1, i, null, 3, null, hic.i0(j), hic.i0(j2));
        t37 t37Var = (t37) this.c;
        t37Var.getClass();
        h(new cw2((Object) this, (Object) t37Var, (Object) hx6Var, (byte) 18));
    }

    public final void C(String str, bb4 bb4Var) {
        int i = this.b + 1;
        Object[] objArr = (Object[]) this.c;
        int length = objArr.length;
        int i2 = i << 1;
        if (i2 > length) {
            if (i2 < 0) {
                c37.c("cannot store more than MAX_VALUE elements");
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
        objArr[i5 + 1] = bb4Var;
        this.b = i4 + 1;
    }

    @Override // pja
    public final boolean D() {
        xq7 xq7Var = (xq7) this.d;
        xq7Var.e1(xq7Var.t0(this.b, (u87) this.c, "forward", "copy_link"));
        return false;
    }

    public final void a(int i, int i2) {
        Bitmap bitmap;
        int i3 = (i2 << 16) + i;
        boolean z = this.b != i3;
        this.b = i3;
        for (int i4 = 0; i4 < cl0.y; i4++) {
            if (z || (bitmap = ((Bitmap[]) this.d)[i4]) == null || bitmap.isRecycled()) {
                Bitmap bitmap2 = ((Bitmap[]) this.d)[i4];
                if (bitmap2 != null) {
                    Utilities.e.b(new f00(bitmap2, (byte) 10));
                }
                ((Bitmap[]) this.d)[i4] = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            }
            bs5[] bs5VarArr = (bs5[]) this.c;
            if (bs5VarArr[i4] == null) {
                bs5VarArr[i4] = new bs5((i2 * i) << 1);
            }
        }
    }

    @Override // nj0
    public final mj0 b(cd3 cd3Var, long j) {
        long j2;
        switch (this.a) {
            case 4:
                long j3 = cd3Var.d;
                long j4 = j(cd3Var);
                long e = cd3Var.e();
                cd3Var.a(Math.max(6, ((zm4) this.c).c), false);
                long j5 = j(cd3Var);
                return (j4 > j || j5 <= j) ? j5 <= j ? new mj0(j5, -2, cd3Var.e()) : new mj0(j4, -1, j3) : new mj0(-9223372036854775807L, 0, e);
            default:
                long j6 = cd3Var.d;
                int min = (int) Math.min(112800L, cd3Var.c - j6);
                d38 d38Var = (d38) this.d;
                d38Var.K(min);
                cd3Var.d(d38Var.a, 0, min, false);
                int i = d38Var.c;
                long j7 = -1;
                long j8 = -1;
                long j9 = -9223372036854775807L;
                while (true) {
                    if (d38Var.a() >= 188) {
                        byte[] bArr = d38Var.a;
                        int i2 = d38Var.b;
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
                        int i3 = i2 + es7.R2;
                        if (i3 <= i) {
                            long a = f8f.a(d38Var, i2, this.b);
                            if (a != j2) {
                                long b = ((ryb) this.c).b(a);
                                if (b > j) {
                                    return j9 == j2 ? new mj0(b, -1, j6) : new mj0(-9223372036854775807L, 0, j6 + j8);
                                }
                                j9 = b;
                                if (100000 + j9 > j) {
                                    return new mj0(-9223372036854775807L, 0, j6 + i2);
                                }
                                j8 = i2;
                            }
                            d38Var.N(i3);
                            j7 = i3;
                        }
                    } else {
                        j2 = -9223372036854775807L;
                    }
                }
                return j9 != j2 ? new mj0(j9, -2, j6 + j7) : mj0.d;
        }
    }

    public final void c() {
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            et3.a(drawable);
            g54 g54Var = (g54) this.d;
            if (g54Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = sp.b;
                gj9.n(drawable, g54Var, drawableState);
            }
        }
    }

    @Override // nj0
    public final void d() {
        switch (this.a) {
            case 4:
                break;
            default:
                d38 d38Var = (d38) this.d;
                byte[] bArr = hic.b;
                d38Var.L(bArr.length, bArr);
                break;
        }
    }

    public final ye9 e(boolean z) {
        ns5 ns5Var;
        ns5 ns5Var2;
        if (z && (ns5Var2 = (ns5) this.d) != null) {
            throw ns5Var2.a();
        }
        ye9 g = ye9.g(this.b, (Object[]) this.c, this);
        if (!z || (ns5Var = (ns5) this.d) == null) {
            return g;
        }
        throw ns5Var.a();
    }

    public os5 f() {
        return e(false);
    }

    public final void h(lv2 lv2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            w37 w37Var = (w37) it.next();
            hic.X(w37Var.a, new nr6((Object) lv2Var, (Object) w37Var.b, (byte) 14));
        }
    }

    public final void i(int i, er4 er4Var, int i2, Object obj, long j) {
        h(new rq6(this, new hx6(1, i, er4Var, i2, obj, hic.i0(j), -9223372036854775807L), (byte) 7));
    }

    public final long j(cd3 cd3Var) {
        long j;
        boolean a;
        int i;
        long j2 = cd3Var.c;
        u21 u21Var = (u21) this.d;
        zm4 zm4Var = (zm4) this.c;
        while (true) {
            if (cd3Var.e() >= j2 - 6) {
                j = 6;
                break;
            }
            int i2 = this.b;
            long e = cd3Var.e();
            d38 d38Var = new d38(17);
            cd3Var.d(d38Var.a, 0, 2, false);
            if (d38Var.g(0, ByteOrder.BIG_ENDIAN) != i2) {
                cd3Var.f = 0;
                cd3Var.a((int) (e - cd3Var.d), false);
                a = false;
                j = 6;
            } else {
                byte[] bArr = d38Var.a;
                int i3 = 0;
                j = 6;
                while (i3 < 15 && (i = cd3Var.i(2 + i3, 15 - i3, bArr)) != -1) {
                    i3 += i;
                }
                d38Var.M(i3 + 2);
                cd3Var.f = 0;
                cd3Var.a((int) (e - cd3Var.d), false);
                a = jse.a(d38Var, zm4Var, i2, u21Var);
            }
            if (a) {
                break;
            }
            cd3Var.a(1, false);
        }
        if (cd3Var.e() < j2 - j) {
            return u21Var.a;
        }
        cd3Var.a((int) (j2 - cd3Var.e()), false);
        return zm4Var.j;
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
            if (obj instanceof bea) {
                bea beaVar = (bea) obj;
                boolean a = qv5.a(beaVar.e(), qjb.c);
                int[] iArr = (int[]) this.d;
                if (!a) {
                    int i3 = iArr[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(beaVar.g(i3));
                    }
                } else if (iArr[i2] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.d)[i2]);
                    sb.append("]");
                }
            } else if (obj != xk7.c) {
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

    public final void o(ke6 ke6Var, int i, int i2, er4 er4Var, int i3, Object obj, long j, long j2) {
        h(new v37(this, ke6Var, new hx6(i, i2, er4Var, i3, obj, hic.i0(j), hic.i0(j2)), (byte) 1));
    }

    @Override // pv4
    public final void onSuccess(Object obj) {
        List list = (List) obj;
        o27 o27Var = (o27) this.d;
        w17 w17Var = o27Var.j;
        u07 u07Var = (u07) this.c;
        int i = this.b;
        w17Var.getClass();
        w17 w17Var2 = o27Var.j;
        if (i == -1) {
            w17Var2.t();
            w17Var2.t.w0(list);
        } else {
            w17Var2.t();
            w17Var2.t.Z(i, list);
        }
        el8 el8Var = new el8();
        el8Var.a.b(20);
        el8Var.b();
        w17Var2.n(u07Var);
    }

    public final void p(ke6 ke6Var, int i) {
        q(ke6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void q(ke6 ke6Var, int i, int i2, er4 er4Var, int i3, Object obj, long j, long j2) {
        h(new v37(this, ke6Var, new hx6(i, i2, er4Var, i3, obj, hic.i0(j), hic.i0(j2)), (byte) 0));
    }

    public final void r(ke6 ke6Var, int i, int i2, er4 er4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        h(new ag(this, ke6Var, new hx6(i, i2, er4Var, i3, obj, hic.i0(j), hic.i0(j2)), iOException, z));
    }

    public final void s(ke6 ke6Var, int i, IOException iOException, boolean z) {
        r(ke6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
    }

    public final void t(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.c;
        Context context = imageView.getContext();
        int[] iArr = g79.f;
        ys9 v = ys9.v(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) v.c;
        knc.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) v.c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = vxd.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                et3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(v.n(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(et3.b(typedArray.getInt(3, -1), null));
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

    public final void v(ke6 ke6Var, int i, int i2, er4 er4Var, int i3, Object obj, long j, long j2, int i4) {
        h(new nn((Object) this, (Object) ke6Var, (Object) new hx6(i, i2, er4Var, i3, obj, hic.i0(j), hic.i0(j2)), i4, (byte) 5));
    }

    public xp x(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, ds5.b(objArr.length, i));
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

    public xp y(Set set) {
        if (op8.A(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, ds5.b(objArr.length, size));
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
        A(i, 200L, k63.f);
    }

    private final void w() {
    }

    @Override // pja
    public final void u() {
    }

    @Override // pv4
    public final void k(Throwable th) {
    }

    public xp(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 18;
        this.b = i;
        this.d = str;
        this.c = arrayList;
    }

    public /* synthetic */ xp(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    public /* synthetic */ xp(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public xp(mc9 mc9Var) {
        this.a = (byte) 12;
        this.d = mc9Var;
    }

    public xp(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public xp(dx9 dx9Var) {
        this.a = (byte) 14;
        this.c = new SparseArray();
        this.d = dx9Var;
        this.b = -1;
    }

    public xp(zm4 zm4Var, int i) {
        this.a = (byte) 4;
        this.c = zm4Var;
        this.b = i;
        this.d = new u21();
    }

    public xp(int i, ryb rybVar) {
        this.a = (byte) 16;
        this.b = i;
        this.c = rybVar;
        this.d = new d38();
    }

    public xp(int i) {
        this.a = (byte) 5;
        this.c = new Object[i << 1];
        this.b = 0;
    }

    public /* synthetic */ xp(byte b, boolean z) {
        this.a = b;
    }

    public xp(er4 er4Var, int i, String str) {
        this.a = (byte) 7;
        this.c = er4Var;
        this.b = i;
        this.d = str;
    }

    public xp(o27 o27Var, u07 u07Var, int i) {
        this.a = (byte) 8;
        this.d = o27Var;
        this.c = u07Var;
        this.b = i;
    }
}
