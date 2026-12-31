// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.LruCache;
import android.util.SparseArray;
import android.util.Xml;
import android.widget.ImageView;
import java.io.IOException;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public class yq implements gk0, jv4, sha, p23 {
    public final /* synthetic */ byte a;
    public int b;
    public Object c;
    public Object d;

    public yq(int i, byte b) {
        this.a = b;
        switch (b) {
            case 20:
                this.c = new LruCache(100);
                this.d = new HashMap();
                this.b = i;
                break;
            case 21:
                this.c = new HashMap();
                this.d = new HashMap();
                this.b = i;
                break;
            default:
                this.c = new Object[i << 1];
                this.b = 0;
                break;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01e9, code lost:
    
        r0 = new sc(r6, r11, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01ef, code lost:
    
        r0 = new sc(r6, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01e2, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01da, code lost:
    
        if (r9.size() <= 0) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01dc, code lost:
    
        r0 = new sc(r9, r7);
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
    
        r1 = r0.a;
        r0 = r0.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0200, code lost:
    
        if (r13 == 1) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0202, code lost:
    
        if (r13 == 2) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0204, code lost:
    
        r2 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0219, code lost:
    
        r12 = new android.graphics.LinearGradient(r21, r24, r25, r16, r1, r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x025c, code lost:
    
        return new yq(r12, (java.lang.Object) null, 0, (byte) 3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0213, code lost:
    
        r2 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0216, code lost:
    
        r2 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x021d, code lost:
    
        r12 = new android.graphics.SweepGradient(r8, r12, r0.a, r0.b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x022c, code lost:
    
        if (r23 <= 0.0f) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x022e, code lost:
    
        r1 = r0.a;
        r0 = r0.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0236, code lost:
    
        if (r13 == 1) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0238, code lost:
    
        if (r13 == 2) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x023a, code lost:
    
        r2 = android.graphics.Shader.TileMode.CLAMP;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x024f, code lost:
    
        r12 = new android.graphics.RadialGradient(r8, r12, r23, r1, r0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0249, code lost:
    
        r2 = android.graphics.Shader.TileMode.MIRROR;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x024c, code lost:
    
        r2 = android.graphics.Shader.TileMode.REPEAT;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0264, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01e7, code lost:
    
        if (r19 == false) goto L98;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static yq h(Resources resources, int i, Resources.Theme theme) {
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
                        ColorStateList b2 = dn2.b(resources, xml, asAttributeSet, theme);
                        return new yq(obj, b2, b2.getDefaultColor(), b);
                    }
                    throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
                }
                String name2 = xml.getName();
                if (!name2.equals("gradient")) {
                    throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
                }
                TypedArray d = vdi.d(resources, theme, asAttributeSet, s69.d);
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
                        TypedArray d2 = vdi.d(resources, theme, asAttributeSet, s69.e);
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

    public static void k(Canvas canvas, en enVar, jy3 jy3Var, float f) {
        if (enVar != null) {
            enVar.setAlpha((int) (f * 255.0f));
            enVar.draw(canvas);
        } else if (jy3Var.f != null) {
            canvas.save();
            ImageReceiver imageReceiver = jy3Var.f;
            canvas.clipRect(imageReceiver.O0, imageReceiver.P0, imageReceiver.v(), jy3Var.f.w());
            jy3Var.f.setAlpha(f);
            jy3Var.f.g(canvas);
            canvas.restore();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final i0f A(String str, String str2, yjf yjfVar) {
        n5e n5eVar;
        hif hifVar;
        HashMap hashMap = (HashMap) this.d;
        LruCache lruCache = (LruCache) this.c;
        if (TextUtils.isEmpty(str2) && (hifVar = (hif) lruCache.get(str)) != null) {
            long j = hifVar.a;
            if (System.currentTimeMillis() - hifVar.b < 3600000) {
                yjfVar.a(Long.valueOf(j));
                qe4.b("resolve username from cache " + str + " " + j);
                return null;
            }
            lruCache.remove(str);
        }
        ArrayList arrayList = (ArrayList) hashMap.get(str);
        if (arrayList != null) {
            arrayList.add(yjfVar);
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(yjfVar);
        hashMap.put(str, arrayList2);
        Typeface typeface = pm.a;
        try {
            Double.parseDouble(str);
            m5e m5eVar = new m5e();
            m5eVar.phone = str;
            n5eVar = m5eVar;
        } catch (NumberFormatException unused) {
            n5e n5eVar2 = new n5e();
            n5eVar2.username = str;
            if (!TextUtils.isEmpty(str2)) {
                n5eVar2.referer = str2;
            }
            n5eVar = n5eVar2;
        }
        return new i0f((Object) this, (Object) str, ConnectionsManager.getInstance(this.b).sendRequest(n5eVar, new boa(this, str, (byte) 26)), (byte) 3);
    }

    public final void B(int i) {
        C(i, 200L, t43.f);
    }

    public final void C(int i, long j, t43 t43Var) {
        ValueAnimator valueAnimator = (ValueAnimator) this.c;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) this.c).cancel();
        }
        int[] iArr = new int[1];
        this.b = 0;
        ValueAnimator ofInt = ValueAnimator.ofInt(0, i);
        this.c = ofInt;
        ofInt.addUpdateListener(new tl(this, iArr, (byte) 27));
        ((ValueAnimator) this.c).addListener(new fc4(this, i, iArr, (byte) 1));
        ((ValueAnimator) this.c).setDuration(j);
        ((ValueAnimator) this.c).setInterpolator(t43Var);
        ((ValueAnimator) this.c).start();
    }

    public final void D(s8d s8dVar, s8d s8dVar2) {
        String str;
        LruCache lruCache = (LruCache) this.c;
        if (s8dVar == null || s8dVar2 == null || (str = s8dVar.username) == null || TextUtils.equals(str, s8dVar2.username)) {
            return;
        }
        lruCache.remove(s8dVar.username);
        String str2 = s8dVar2.username;
        if (str2 != null) {
            lruCache.put(str2, new hif(s8dVar2.id));
        }
    }

    public final void E(long j, int i, long j2) {
        ax6 ax6Var = new ax6(1, i, null, 3, null, pjf.n0(j), pjf.n0(j2));
        k37 k37Var = (k37) this.c;
        k37Var.getClass();
        i(new qu2((Object) this, (Object) k37Var, (Object) ax6Var, (byte) 18));
    }

    public final void G(String str, sa4 sa4Var) {
        int i = this.b + 1;
        Object[] objArr = (Object[]) this.c;
        int length = objArr.length;
        int i2 = i << 1;
        if (i2 > length) {
            if (i2 < 0) {
                xi7.j("cannot store more than MAX_VALUE elements");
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
        objArr[i5 + 1] = sa4Var;
        this.b = i4 + 1;
    }

    @Override // sha
    public final boolean I() {
        rq7 rq7Var = (rq7) this.d;
        rq7Var.O1(rq7Var.M0(this.b, (z77) this.c, "forward", "copy_link"));
        return false;
    }

    public final void a(int i, int i2) {
        Bitmap bitmap;
        int i3 = (i2 << 16) + i;
        byte b = 0;
        boolean z = this.b != i3;
        this.b = i3;
        for (int i4 = 0; i4 < zl0.y; i4++) {
            if (z || (bitmap = ((Bitmap[]) this.d)[i4]) == null || bitmap.isRecycled()) {
                Bitmap bitmap2 = ((Bitmap[]) this.d)[i4];
                if (bitmap2 != null) {
                    Utilities.e.b(new vl0(bitmap2, b));
                }
                ((Bitmap[]) this.d)[i4] = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
            }
            or5[] or5VarArr = (or5[]) this.c;
            if (or5VarArr[i4] == null) {
                or5VarArr[i4] = new or5((i2 * i) << 1);
            }
        }
    }

    @Override // gk0
    public final fk0 b(ec3 ec3Var, long j) {
        long j2;
        switch (this.a) {
            case 5:
                long j3 = ec3Var.d;
                long l = l(ec3Var);
                long i = ec3Var.i();
                ec3Var.a(Math.max(6, ((mm4) this.c).c), false);
                long l2 = l(ec3Var);
                return (l > j || l2 <= j) ? l2 <= j ? new fk0(l2, -2, ec3Var.i()) : new fk0(l, -1, j3) : new fk0(-9223372036854775807L, 0, i);
            default:
                long j4 = ec3Var.d;
                int min = (int) Math.min(112800L, ec3Var.c - j4);
                h48 h48Var = (h48) this.d;
                h48Var.K(min);
                ec3Var.f(h48Var.a, 0, min, false);
                int i2 = h48Var.c;
                long j5 = -1;
                long j6 = -1;
                long j7 = -9223372036854775807L;
                while (true) {
                    if (h48Var.a() >= 188) {
                        byte[] bArr = h48Var.a;
                        int i3 = h48Var.b;
                        while (true) {
                            if (i3 < i2) {
                                j2 = -9223372036854775807L;
                                if (bArr[i3] != 71) {
                                    i3++;
                                }
                            } else {
                                j2 = -9223372036854775807L;
                            }
                        }
                        int i4 = i3 + ws7.R2;
                        if (i4 <= i2) {
                            long a = tdi.a(h48Var, i3, this.b);
                            if (a != j2) {
                                long b = ((yze) this.c).b(a);
                                if (b > j) {
                                    return j7 == j2 ? new fk0(b, -1, j4) : new fk0(-9223372036854775807L, 0, j4 + j6);
                                }
                                j7 = b;
                                if (100000 + j7 > j) {
                                    return new fk0(-9223372036854775807L, 0, j4 + i3);
                                }
                                j6 = i3;
                            }
                            h48Var.N(i4);
                            j5 = i4;
                        }
                    } else {
                        j2 = -9223372036854775807L;
                    }
                }
                return j7 != j2 ? new fk0(j7, -2, j4 + j5) : fk0.d;
        }
    }

    @Override // gk0
    public final void c() {
        switch (this.a) {
            case 5:
                break;
            default:
                h48 h48Var = (h48) this.d;
                byte[] bArr = pjf.b;
                h48Var.L(bArr.length, bArr);
                break;
        }
    }

    public final void d() {
        ImageView imageView = (ImageView) this.c;
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            dt3.a(drawable);
            k44 k44Var = (k44) this.d;
            if (k44Var != null) {
                int[] drawableState = imageView.getDrawableState();
                PorterDuff.Mode mode = tq.b;
                ci9.n(drawable, k44Var, drawableState);
            }
        }
    }

    public final be9 e(boolean z) {
        yr5 yr5Var;
        yr5 yr5Var2;
        if (z && (yr5Var2 = (yr5) this.d) != null) {
            throw yr5Var2.a();
        }
        be9 j = be9.j(this.b, (Object[]) this.c, this);
        if (!z || (yr5Var = (yr5) this.d) == null) {
            return j;
        }
        throw yr5Var.a();
    }

    @Override // p23
    public final void f(Object obj) {
        by4 by4Var = (by4) obj;
        ml6 ml6Var = (ml6) this.c;
        if (by4Var instanceof as7) {
            ml6Var.a(0L, null, "EMPTY");
            return;
        }
        if (by4Var instanceof yx4) {
            ml6Var.a(0L, null, "CANCELLED");
        } else if (by4Var instanceof cy4) {
            ml6Var.a(0L, null, "CANCELLED");
        } else if (by4Var != null) {
            ml6Var.a(0L, null, by4Var.getMessage());
        }
    }

    public zr5 g() {
        return e(false);
    }

    public final void i(zt2 zt2Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            n37 n37Var = (n37) it.next();
            pjf.c0(n37Var.a, new a27(zt2Var, n37Var.b, (byte) 1));
        }
    }

    public final void j(int i, qq4 qq4Var, int i2, Object obj, long j) {
        i(new jk6(this, new ax6(1, i, qq4Var, i2, obj, pjf.n0(j), -9223372036854775807L), (byte) 11));
    }

    public final long l(ec3 ec3Var) {
        long j;
        boolean a;
        int d;
        long j2 = ec3Var.c;
        d31 d31Var = (d31) this.d;
        mm4 mm4Var = (mm4) this.c;
        while (true) {
            if (ec3Var.i() >= j2 - 6) {
                j = 6;
                break;
            }
            int i = this.b;
            long i2 = ec3Var.i();
            h48 h48Var = new h48(17);
            ec3Var.f(h48Var.a, 0, 2, false);
            if (h48Var.g(0, ByteOrder.BIG_ENDIAN) != i) {
                ec3Var.f = 0;
                ec3Var.a((int) (i2 - ec3Var.d), false);
                a = false;
                j = 6;
            } else {
                byte[] bArr = h48Var.a;
                int i3 = 0;
                j = 6;
                while (i3 < 15 && (d = ec3Var.d(2 + i3, 15 - i3, bArr)) != -1) {
                    i3 += d;
                }
                h48Var.M(i3 + 2);
                ec3Var.f = 0;
                ec3Var.a((int) (i2 - ec3Var.d), false);
                a = bxh.a(h48Var, mm4Var, i, d31Var);
            }
            if (a) {
                break;
            }
            ec3Var.a(1, false);
        }
        if (ec3Var.i() < j2 - j) {
            return d31Var.a;
        }
        ec3Var.a((int) (j2 - ec3Var.i()), false);
        return mm4Var.j;
    }

    public final Object m(int i) {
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

    public final String n() {
        StringBuilder sb = new StringBuilder("$");
        int i = this.b + 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = ((Object[]) this.c)[i2];
            if (obj instanceof hca) {
                hca hcaVar = (hca) obj;
                boolean a = lv5.a(hcaVar.e(), pgb.c);
                int[] iArr = (int[]) this.d;
                if (!a) {
                    int i3 = iArr[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(hcaVar.g(i3));
                    }
                } else if (iArr[i2] != -1) {
                    sb.append("[");
                    sb.append(((int[]) this.d)[i2]);
                    sb.append("]");
                }
            } else if (obj != ojh.c) {
                sb.append("['");
                sb.append(obj);
                sb.append("']");
            }
        }
        return sb.toString();
    }

    @Override // p23
    public final void onResult(Object obj) {
        final ml6 ml6Var = (ml6) this.c;
        int i = this.b;
        m23 m23Var = ((ey4) obj).a;
        m0e m0eVar = new m0e();
        m0eVar.credential = new z3c();
        try {
            JSONObject jSONObject = new JSONObject(((Bundle) m23Var.a).getString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON"));
            m0eVar.credential.id = jSONObject.getString("id");
            m0eVar.credential.raw_id = jSONObject.getString("rawId");
            JSONObject jSONObject2 = jSONObject.getJSONObject("response");
            b4c b4cVar = new b4c();
            nub nubVar = new nub();
            b4cVar.client_data = nubVar;
            nubVar.data = new String(Base64.decode(jSONObject2.getString("clientDataJSON"), 8));
            b4cVar.authenticator_data = Base64.decode(jSONObject2.getString("authenticatorData"), 8);
            b4cVar.signature = Base64.decode(jSONObject2.getString("signature"), 8);
            String str = new String(Base64.decode(jSONObject2.getString("userHandle"), 8));
            b4cVar.user_handle = str;
            String[] split = str.split(":");
            byte b = 0;
            int parseInt = Integer.parseInt(split[0]);
            final long parseLong = Long.parseLong(b4cVar.user_handle.split(":")[1]);
            m0eVar.credential.response = b4cVar;
            bf bfVar = new bf(3, null, (Context) this.d);
            bfVar.r(500L);
            if (parseInt != ConnectionsManager.getInstance(i).getCurrentDatacenterId()) {
                int currentDatacenterId = ConnectionsManager.getInstance(i).getCurrentDatacenterId();
                long currentAuthKeyId = ConnectionsManager.getInstance(i).getCurrentAuthKeyId();
                ConnectionsManager.getInstance(i).setDefaultDatacenterId(parseInt);
                m0eVar.flags |= 1;
                m0eVar.from_dc_id = currentDatacenterId;
                m0eVar.from_auth_key_id = currentAuthKeyId;
            }
            final int sendRequestTyped = ConnectionsManager.getInstance(i).sendRequestTyped(m0eVar, new mc(b), new ly4((Object) bfVar, (Object) ml6Var, parseLong, (byte) 4), parseInt, 72);
            final int i2 = this.b;
            bfVar.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: o58
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    ConnectionsManager.getInstance(i2).cancelRequest(sendRequestTyped, true);
                    ml6Var.a(Long.valueOf(parseLong), null, "CANCELLED");
                }
            });
        } catch (Exception e) {
            qe4.g(e, true);
            ml6Var.a(0L, null, e.getMessage());
        }
    }

    @Override // jv4
    public final void onSuccess(Object obj) {
        List list = (List) obj;
        g27 g27Var = (g27) this.d;
        n17 n17Var = g27Var.j;
        l07 l07Var = (l07) this.c;
        int i = this.b;
        n17Var.getClass();
        n17 n17Var2 = g27Var.j;
        if (i == -1) {
            n17Var2.t();
            n17Var2.t.w0(list);
        } else {
            n17Var2.t();
            n17Var2.t.Z(i, list);
        }
        il8 il8Var = new il8();
        il8Var.a.c(20);
        il8Var.b();
        n17Var2.n(l07Var);
    }

    public final boolean p() {
        ColorStateList colorStateList;
        return ((Shader) this.c) == null && (colorStateList = (ColorStateList) this.d) != null && colorStateList.isStateful();
    }

    public final void q(ud6 ud6Var, int i, int i2, qq4 qq4Var, int i3, Object obj, long j, long j2) {
        i(new m37(this, ud6Var, new ax6(i, i2, qq4Var, i3, obj, pjf.n0(j), pjf.n0(j2)), (byte) 1));
    }

    public final void r(ud6 ud6Var, int i) {
        s(ud6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L);
    }

    public final void s(ud6 ud6Var, int i, int i2, qq4 qq4Var, int i3, Object obj, long j, long j2) {
        i(new m37(this, ud6Var, new ax6(i, i2, qq4Var, i3, obj, pjf.n0(j), pjf.n0(j2)), (byte) 0));
    }

    public final void t(ud6 ud6Var, int i, int i2, qq4 qq4Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        i(new lh(this, ud6Var, new ax6(i, i2, qq4Var, i3, obj, pjf.n0(j), pjf.n0(j2)), iOException, z));
    }

    public final String toString() {
        switch (this.a) {
            case 7:
                return n();
            default:
                return super.toString();
        }
    }

    public final void u(ud6 ud6Var, int i, IOException iOException, boolean z) {
        t(ud6Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
    }

    public final void v(AttributeSet attributeSet, int i) {
        int resourceId;
        ImageView imageView = (ImageView) this.c;
        Context context = imageView.getContext();
        int[] iArr = v69.f;
        c27 I = c27.I(context, attributeSet, iArr, i);
        TypedArray typedArray = (TypedArray) I.c;
        fqf.k(imageView, imageView.getContext(), iArr, attributeSet, (TypedArray) I.c, i);
        try {
            Drawable drawable = imageView.getDrawable();
            if (drawable == null && (resourceId = typedArray.getResourceId(1, -1)) != -1 && (drawable = h1h.a(imageView.getContext(), resourceId)) != null) {
                imageView.setImageDrawable(drawable);
            }
            if (drawable != null) {
                dt3.a(drawable);
            }
            if (typedArray.hasValue(2)) {
                imageView.setImageTintList(I.A(2));
            }
            if (typedArray.hasValue(3)) {
                imageView.setImageTintMode(dt3.b(typedArray.getInt(3, -1), null));
            }
        } finally {
            I.N();
        }
    }

    public final void w(ud6 ud6Var, int i, int i2, qq4 qq4Var, int i3, Object obj, long j, long j2, int i4) {
        i(new po((Object) this, (Object) ud6Var, (Object) new ax6(i, i2, qq4Var, i3, obj, pjf.n0(j), pjf.n0(j2)), i4, (byte) 5));
    }

    public yq y(Object obj, Object obj2) {
        int i = (this.b + 1) << 1;
        Object[] objArr = (Object[]) this.c;
        if (i > objArr.length) {
            this.c = Arrays.copyOf(objArr, qr5.b(objArr.length, i));
        }
        knh.a(obj, obj2);
        Object[] objArr2 = (Object[]) this.c;
        int i2 = this.b;
        int i3 = i2 << 1;
        objArr2[i3] = obj;
        objArr2[i3 + 1] = obj2;
        this.b = i2 + 1;
        return this;
    }

    public yq z(Set set) {
        if (qp8.B(set)) {
            int size = (set.size() + this.b) << 1;
            Object[] objArr = (Object[]) this.c;
            if (size > objArr.length) {
                this.c = Arrays.copyOf(objArr, qr5.b(objArr.length, size));
            }
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            y(entry.getKey(), entry.getValue());
        }
        return this;
    }

    private final void x() {
    }

    @Override // sha
    public final void F() {
    }

    @Override // jv4
    public final void o(Throwable th) {
    }

    public yq(int i, String str, ArrayList arrayList, ArrayList arrayList2) {
        this.a = (byte) 23;
        this.b = i;
        this.d = str;
        this.c = arrayList;
    }

    public /* synthetic */ yq(rb9 rb9Var, byte b) {
        this.a = b;
        this.d = rb9Var;
    }

    public /* synthetic */ yq(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = obj2;
    }

    public /* synthetic */ yq(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }

    public yq(ImageView imageView) {
        this.a = (byte) 0;
        this.b = 0;
        this.c = imageView;
    }

    public yq(gp9 gp9Var) {
        this.a = (byte) 16;
        this.c = new SparseArray();
        this.d = gp9Var;
        this.b = -1;
    }

    public yq(mm4 mm4Var, int i) {
        this.a = (byte) 5;
        this.c = mm4Var;
        this.b = i;
        this.d = new d31();
    }

    public yq(int i, yze yzeVar) {
        this.a = (byte) 19;
        this.b = i;
        this.c = yzeVar;
        this.d = new h48();
    }

    public yq(int i, iab iabVar, oh2 oh2Var) {
        this.a = (byte) 17;
        this.b = i;
        this.c = iabVar;
        this.d = oh2Var;
    }

    public /* synthetic */ yq(byte b, boolean z) {
        this.a = b;
    }

    public yq(byte b) {
        this.a = b;
        switch (b) {
            case 22:
                this.c = new Object[8];
                this.b = 0;
                break;
            default:
                int i = zl0.y;
                this.c = new or5[i];
                this.d = new Bitmap[i];
                break;
        }
    }

    public yq(qq4 qq4Var, int i, String str) {
        this.a = (byte) 8;
        this.c = qq4Var;
        this.b = i;
        this.d = str;
    }

    public yq(g27 g27Var, l07 l07Var, int i) {
        this.a = (byte) 9;
        this.d = g27Var;
        this.c = l07Var;
        this.b = i;
    }
}
