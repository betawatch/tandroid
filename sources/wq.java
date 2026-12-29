// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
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
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public class wq implements mk0, zx4, doa {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;

    public wq(byte b) {
        this.a = b;
        switch (b) {
            case 19:
                this.c = new Object[8];
                this.b = 0;
                break;
            default:
                int i = fm0.y;
                this.c = new xu5[i];
                this.d = new Bitmap[i];
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01e9, code lost:
    
        r0 = new kf4(r6, r11, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01ef, code lost:
    
        r0 = new kf4(r6, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01e2, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01da, code lost:
    
        if (r9.size() <= 0) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01dc, code lost:
    
        r0 = new kf4(r9, r7);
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
    
        return new wq(r12, (java.lang.Object) null, 0, (byte) 3);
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
    public static wq f(Resources resources, int i, Resources.Theme theme) {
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
                        ColorStateList b2 = ro2.b(resources, xml, asAttributeSet, theme);
                        return new wq(obj, b2, b2.getDefaultColor(), b);
                    }
                    throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
                }
                String name2 = xml.getName();
                if (!name2.equals("gradient")) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
                }
                TypedArray d = r4i.d(resources, theme, asAttributeSet, ac9.d);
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
                        TypedArray d2 = r4i.d(resources, theme, asAttributeSet, ac9.e);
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

    public static void j(Canvas canvas, cn cnVar, a04 a04Var, float f) {
        if (cnVar != null) {
            cnVar.setAlpha((int) (f * 255.0f));
            cnVar.draw(canvas);
        } else if (a04Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = a04Var.f;
            canvas.clipRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), a04Var.f.w());
            a04Var.f.setAlpha(f);
            a04Var.f.g(canvas);
            canvas.restore();
        }
    }

    public final void A(int i, long j, i63 i63Var) {
        ValueAnimator valueAnimator = (ValueAnimator) this.c;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) this.c).cancel();
        }
        int[] iArr = new int[1];
        this.b = 0;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, i);
        this.c = ofInt;
        ofInt.addUpdateListener(new rl(this, iArr, (byte) 27));
        ((ValueAnimator) this.c).addListener(new ge4(this, i, iArr, (byte) 1));
        ((ValueAnimator) this.c).setDuration(j);
        ((ValueAnimator) this.c).setInterpolator(i63Var);
        ((ValueAnimator) this.c).start();
    }

    public final void B(long j, int i, long j2) {
        y07 y07Var = new y07(1, i, null, 3, null, lbf.n0(j), lbf.n0(j2));
        h77 h77Var = (h77) this.c;
        h77Var.getClass();
        g(new fw2((Object) this, (Object) h77Var, (Object) y07Var, (byte) 18));
    }

    public final void C(String str, tc4 tc4Var) {
        int i = this.b + 1;
        Object[] objArr = (Object[]) this.c;
        int length = objArr.length;
        int i2 = i << 1;
        if (i2 > length) {
            if (i2 < 0) {
                dn7.j("cannot store more than MAX_VALUE elements");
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
        objArr[i5 + 1] = tc4Var;
        this.b = i4 + 1;
    }

    @Override // mk0
    public final lk0 a(td3 td3Var, long j) {
        long j2;
        switch (this.a) {
            case 5:
                long j3 = td3Var.d;
                long k = k(td3Var);
                long l = td3Var.l();
                td3Var.a(Math.max(6, ((zo4) this.c).c), false);
                long k2 = k(td3Var);
                return (k > j || k2 <= j) ? k2 <= j ? new lk0(k2, -2, td3Var.l()) : new lk0(k, -1, j3) : new lk0(-9223372036854775807L, 0, l);
            default:
                long j4 = td3Var.d;
                int min = (int) Math.min(112800L, td3Var.c - j4);
                r88 r88Var = (r88) this.d;
                r88Var.K(min);
                td3Var.i(r88Var.a, 0, min, false);
                int i = r88Var.c;
                long j5 = -1;
                long j6 = -1;
                long j7 = -9223372036854775807L;
                while (true) {
                    if (r88Var.a() >= 188) {
                        byte[] bArr = r88Var.a;
                        int i2 = r88Var.b;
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
                        int i3 = i2 + ex7.R2;
                        if (i3 <= i) {
                            long a = m4i.a(r88Var, i2, this.b);
                            if (a != j2) {
                                long b = ((bre) this.c).b(a);
                                if (b > j) {
                                    return j7 == j2 ? new lk0(b, -1, j4) : new lk0(-9223372036854775807L, 0, j4 + j6);
                                }
                                j7 = b;
                                if (100000 + j7 > j) {
                                    return new lk0(-9223372036854775807L, 0, j4 + i2);
                                }
                                j6 = i2;
                            }
                            r88Var.N(i3);
                            j5 = i3;
                        }
                    } else {
                        j2 = -9223372036854775807L;
                    }
                }
                return j7 != j2 ? new lk0(j7, -2, j4 + j5) : lk0.d;
        }
    }

    public final void b(int i, int i2) {
        Bitmap bitmap;
        int i3 = (i2 << 16) + i;
        byte b = 0;
        boolean z = this.b != i3;
        this.b = i3;
        for (int i4 = 0; i4 < fm0.y; i4++) {
            if (z || (bitmap = ((Bitmap[]) this.d)[i4]) == null || bitmap.isRecycled()) {
                Bitmap bitmap2 = ((Bitmap[]) this.d)[i4];
                if (bitmap2 != null) {
                    Utilities.e.b(new bm0(bitmap2, b));
                }
                ((Bitmap[]) this.d)[i4] = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            }
            xu5[] xu5VarArr = (xu5[]) this.c;
            if (xu5VarArr[i4] == null) {
                xu5VarArr[i4] = new xu5((i2 * i) << 1);
            }
        }
    }

    public final void c() {
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            tu3.a(drawable);
            i64 i64Var = (i64) this.d;
            if (i64Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = rq.b;
                pn9.n(drawable, i64Var, drawableState);
            }
        }
    }

    public final lj9 d(boolean z) {
        iv5 iv5Var;
        iv5 iv5Var2;
        if (z && (iv5Var2 = (iv5) this.d) != null) {
            throw iv5Var2.a();
        }
        lj9 j = lj9.j(this.b, (Object[]) this.c, this);
        if (!z || (iv5Var = (iv5) this.d) == null) {
            return j;
        }
        throw iv5Var.a();
    }

    public jv5 e() {
        return d(false);
    }

    public final void g(ov2 ov2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            k77 k77Var = (k77) it.next();
            lbf.c0(k77Var.a, new y57(ov2Var, k77Var.b, (byte) 1));
        }
    }

    public final void i(int i, et4 et4Var, int i2, Object obj, long j) {
        g(new ao6(this, new y07(1, i, et4Var, i2, obj, lbf.n0(j), -9223372036854775807L), (byte) 12));
    }

    public final long k(td3 td3Var) {
        long j;
        boolean a;
        int c;
        long j2 = td3Var.c;
        p31 p31Var = (p31) this.d;
        zo4 zo4Var = (zo4) this.c;
        while (true) {
            if (td3Var.l() >= j2 - 6) {
                j = 6;
                break;
            }
            int i = this.b;
            long l = td3Var.l();
            r88 r88Var = new r88(17);
            td3Var.i(r88Var.a, 0, 2, false);
            if (r88Var.g(0, ByteOrder.BIG_ENDIAN) != i) {
                td3Var.f = 0;
                td3Var.a((int) (l - td3Var.d), false);
                a = false;
                j = 6;
            } else {
                byte[] bArr = r88Var.a;
                int i2 = 0;
                j = 6;
                while (i2 < 15 && (c = td3Var.c(2 + i2, 15 - i2, bArr)) != -1) {
                    i2 += c;
                }
                r88Var.M(i2 + 2);
                td3Var.f = 0;
                td3Var.a((int) (l - td3Var.d), false);
                a = soh.a(r88Var, zo4Var, i, p31Var);
            }
            if (a) {
                break;
            }
            td3Var.a(1, false);
        }
        if (td3Var.l() < j2 - j) {
            return p31Var.a;
        }
        td3Var.a((int) (j2 - td3Var.l()), false);
        return zo4Var.j;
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
            if (obj instanceof oia) {
                oia oiaVar = (oia) obj;
                boolean a = vy5.a(oiaVar.e(), ynb.c);
                int[] iArr = (int[]) this.d;
                if (!a) {
                    int i3 = iArr[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(oiaVar.g(i3));
                    }
                } else if (iArr[i2] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.d)[i2]);
                    sb.append("]");
                }
            } else if (obj != ach.b) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        return sb.toString();
    }

    @Override // doa
    public final boolean m0() {
        xu7 xu7Var = (xu7) this.d;
        xu7Var.O1(xu7Var.M0(this.b, (dc7) this.c, "forward", "copy_link"));
        return false;
    }

    public final boolean n() {
        ColorStateList colorStateList;
        return ((Shader) this.c) == null && (colorStateList = (ColorStateList) this.d) != null && colorStateList.isStateful();
    }

    public final void o(ih6 ih6Var, int i, int i2, et4 et4Var, int i3, Object obj, long j, long j2) {
        g(new j77(this, ih6Var, new y07(i, i2, et4Var, i3, obj, lbf.n0(j), lbf.n0(j2)), (byte) 1));
    }

    @Override // zx4
    public final void onSuccess(Object obj) {
        List list = (List) obj;
        d67 d67Var = (d67) this.d;
        l57 l57Var = d67Var.j;
        j47 j47Var = (j47) this.c;
        int i = this.b;
        l57Var.getClass();
        l57 l57Var2 = d67Var.j;
        if (i == -1) {
            l57Var2.t();
            l57Var2.t.w0(list);
        } else {
            l57Var2.t();
            l57Var2.t.Z(i, list);
        }
        cq8 cq8Var = new cq8();
        cq8Var.a.c(20);
        cq8Var.b();
        l57Var2.n(j47Var);
    }

    @Override // mk0
    public final void p() {
        switch (this.a) {
            case 5:
                break;
            default:
                r88 r88Var = (r88) this.d;
                byte[] bArr = lbf.b;
                r88Var.L(bArr.length, bArr);
                break;
        }
    }

    public final void q(ih6 ih6Var, int i) {
        r(ih6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void r(ih6 ih6Var, int i, int i2, et4 et4Var, int i3, Object obj, long j, long j2) {
        g(new j77(this, ih6Var, new y07(i, i2, et4Var, i3, obj, lbf.n0(j), lbf.n0(j2)), (byte) 0));
    }

    public final void s(ih6 ih6Var, int i, int i2, et4 et4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        g(new kh(this, ih6Var, new y07(i, i2, et4Var, i3, obj, lbf.n0(j), lbf.n0(j2)), iOException, z));
    }

    public final void t(ih6 ih6Var, int i, IOException iOException, boolean z) {
        s(ih6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                return m();
            default:
                return super.toString();
        }
    }

    public final void u(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.c;
        Context context = imageView.getContext();
        int[] iArr = dc9.f;
        cc7 L = cc7.L(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) L.c;
        cif.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) L.c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = wsg.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                tu3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(L.x(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(tu3.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            L.Q();
        }
    }

    public final void v(ih6 ih6Var, int i, int i2, et4 et4Var, int i3, Object obj, long j, long j2, int i4) {
        g(new no((Object) this, (Object) ih6Var, (Object) new y07(i, i2, et4Var, i3, obj, lbf.n0(j), lbf.n0(j2)), i4, (byte) 5));
    }

    public wq x(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, zu5.b(objArr.length, i));
        }
        seh.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public wq y(Set set) {
        if (nu8.B(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, zu5.b(objArr.length, size));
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
        A(i, 200L, i63.f);
    }

    private final void w() {
    }

    @Override // doa
    public final void G() {
    }

    @Override // zx4
    public final void h(Throwable th) {
    }

    public wq(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 20;
        this.b = i;
        this.d = str;
        this.c = arrayList;
    }

    public /* synthetic */ wq(ch9 ch9Var, byte b) {
        this.a = b;
        this.d = ch9Var;
    }

    public /* synthetic */ wq(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    public /* synthetic */ wq(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public wq(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public wq(yu9 yu9Var) {
        this.a = (byte) 15;
        this.c = new SparseArray();
        this.d = yu9Var;
        this.b = -1;
    }

    public wq(zo4 zo4Var, int i) {
        this.a = (byte) 5;
        this.c = zo4Var;
        this.b = i;
        this.d = new p31();
    }

    public wq(int i, bre breVar) {
        this.a = (byte) 18;
        this.b = i;
        this.c = breVar;
        this.d = new r88();
    }

    public wq(int i, mhb mhbVar, cl2 cl2Var) {
        this.a = (byte) 16;
        this.b = i;
        this.c = mhbVar;
        this.d = cl2Var;
    }

    public wq(int i) {
        this.a = (byte) 6;
        this.c = new Object[i << 1];
        this.b = 0;
    }

    public /* synthetic */ wq(byte b, boolean z) {
        this.a = b;
    }

    public wq(et4 et4Var, int i, String str) {
        this.a = (byte) 8;
        this.c = et4Var;
        this.b = i;
        this.d = str;
    }

    public wq(d67 d67Var, j47 j47Var, int i) {
        this.a = (byte) 9;
        this.d = d67Var;
        this.c = j47Var;
        this.b = i;
    }
}
