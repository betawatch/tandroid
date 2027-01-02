// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.xml.sax.Attributes;
import org.xml.sax.helpers.DefaultHandler;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ydb extends DefaultHandler {
    public final HashMap H;
    public boolean I;
    public boolean J;
    public StringBuilder K;
    public boolean L;
    public int M;
    public ArrayList N;
    public Canvas a;
    public Bitmap b;
    public final aeb c;
    public final int d;
    public final int e;
    public float f;
    public final Paint h;
    public final RectF n;
    public final RectF r;
    public final Integer s;
    public final float w;
    public final int x;
    public boolean y;

    public ydb(int i, int i2, Integer num, boolean z, float f, int i3) {
        this.f = 1.0f;
        this.h = new Paint(1);
        this.n = new RectF();
        this.r = new RectF();
        this.w = 1.0f;
        this.y = false;
        this.H = new HashMap();
        this.L = false;
        this.M = 0;
        this.w = f;
        this.d = i;
        this.e = i2;
        this.s = num;
        this.x = i3;
        if (z) {
            this.c = new aeb();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(lq8 lq8Var, Integer num, boolean z) {
        Float valueOf;
        Paint paint = this.h;
        Integer num2 = this.s;
        if (num2 != null) {
            paint.setColor(num2.intValue());
        } else {
            paint.setColor((num.intValue() & 16777215) | (-16777216));
        }
        String x = lq8Var.x("opacity");
        Float f = null;
        if (x != null) {
            try {
                valueOf = Float.valueOf(Float.parseFloat(x));
            } catch (NumberFormatException unused) {
            }
            if (valueOf == null) {
                String x2 = lq8Var.x(z ? "fill-opacity" : "stroke-opacity");
                if (x2 != null) {
                    try {
                        f = Float.valueOf(Float.parseFloat(x2));
                    } catch (NumberFormatException unused2) {
                    }
                }
                valueOf = f;
            }
            if (valueOf != null) {
                paint.setAlpha(jq7.d4);
                return;
            } else {
                paint.setAlpha((int) (valueOf.floatValue() * 255.0f));
                return;
            }
        }
        valueOf = null;
        if (valueOf == null) {
        }
        if (valueOf != null) {
        }
    }

    public final boolean b(lq8 lq8Var) {
        if (!"none".equals(lq8Var.x("display"))) {
            String x = lq8Var.x("fill");
            if (x != null && x.startsWith("url(#")) {
                x.substring(5, x.length() - 1);
                return false;
            }
            Integer A = lq8Var.A("fill");
            Paint paint = this.h;
            if (A != null) {
                a(lq8Var, A, true);
                paint.setStyle(Paint.Style.FILL);
                return true;
            }
            if (lq8Var.x("fill") == null && lq8Var.x("stroke") == null) {
                paint.setStyle(Paint.Style.FILL);
                Integer num = this.s;
                if (num != null) {
                    paint.setColor(num.intValue());
                    return true;
                }
                paint.setColor(-16777216);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(lq8 lq8Var) {
        Integer A;
        Float valueOf;
        String x;
        String x2;
        if ("none".equals(lq8Var.x("display")) || (A = lq8Var.A("stroke")) == null) {
            return false;
        }
        a(lq8Var, A, false);
        String x3 = lq8Var.x("stroke-width");
        if (x3 != null) {
            try {
                valueOf = Float.valueOf(Float.parseFloat(x3));
            } catch (NumberFormatException unused) {
            }
            Paint paint = this.h;
            if (valueOf != null) {
                paint.setStrokeWidth(valueOf.floatValue());
            }
            x = lq8Var.x("stroke-linecap");
            if (!"round".equals(x)) {
                paint.setStrokeCap(Paint.Cap.ROUND);
            } else if ("square".equals(x)) {
                paint.setStrokeCap(Paint.Cap.SQUARE);
            } else if ("butt".equals(x)) {
                paint.setStrokeCap(Paint.Cap.BUTT);
            }
            x2 = lq8Var.x("stroke-linejoin");
            if (!"miter".equals(x2)) {
                paint.setStrokeJoin(Paint.Join.MITER);
            } else if ("round".equals(x2)) {
                paint.setStrokeJoin(Paint.Join.ROUND);
            } else if ("bevel".equals(x2)) {
                paint.setStrokeJoin(Paint.Join.BEVEL);
            }
            paint.setStyle(Paint.Style.STROKE);
            return true;
        }
        valueOf = null;
        Paint paint2 = this.h;
        if (valueOf != null) {
        }
        x = lq8Var.x("stroke-linecap");
        if (!"round".equals(x)) {
        }
        x2 = lq8Var.x("stroke-linejoin");
        if (!"miter".equals(x2)) {
        }
        paint2.setStyle(Paint.Style.STROKE);
        return true;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void characters(char[] cArr, int i, int i2) {
        StringBuilder sb = this.K;
        if (sb != null) {
            sb.append(cArr, i, i2);
        }
    }

    public final Bitmap d() {
        return this.b;
    }

    public final List e() {
        return this.N;
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void endElement(String str, String str2, String str3) {
        int indexOf;
        if (this.L) {
            int i = this.M - 1;
            this.M = i;
            if (i == 0) {
                this.L = false;
            }
            return;
        }
        str2.getClass();
        switch (str2) {
            case "g":
            case "defs":
            case "clipPath":
                this.J = false;
                break;
            case "style":
                StringBuilder sb = this.K;
                if (sb != null) {
                    String[] split = sb.toString().split("\\}");
                    for (int i2 = 0; i2 < split.length; i2++) {
                        String replace = split[i2].trim().replace("\t", "").replace("\n", "");
                        split[i2] = replace;
                        if (replace.length() != 0 && split[i2].charAt(0) == '.' && (indexOf = split[i2].indexOf(123)) >= 0) {
                            this.H.put(split[i2].substring(1, indexOf).trim(), new zdb(split[i2].substring(indexOf + 1)));
                        }
                    }
                    this.K = null;
                    break;
                }
                break;
        }
    }

    public final void f() {
        if (this.y) {
            aeb aebVar = this.c;
            if (aebVar == null) {
                this.a.restore();
            } else {
                int[] iArr = aeb.t;
                aebVar.a.add(null);
            }
        }
    }

    public final void g(Attributes attributes) {
        String k = beb.k("transform", attributes);
        boolean z = k != null;
        this.y = z;
        if (z) {
            Matrix n = beb.n(k);
            aeb aebVar = this.c;
            if (aebVar != null) {
                int[] iArr = aeb.t;
                aebVar.a.add(n);
            } else {
                this.a.save();
                this.a.concat(n);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:75:0x022c  */
    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void startElement(String str, String str2, String str3, Attributes attributes) {
        k4g k4gVar;
        jx6 jx6Var;
        String k;
        float min;
        Paint paint;
        char c;
        Float valueOf = Float.valueOf(0.0f);
        if (!"g".equals(str3) || this.L) {
            if (this.L) {
                this.M++;
                if ("rect".equals(str3)) {
                    float f = this.f;
                    try {
                        float parseFloat = Float.parseFloat(attributes.getValue("x"));
                        float parseFloat2 = Float.parseFloat(attributes.getValue("y"));
                        RectF rectF = new RectF(parseFloat, parseFloat2, Float.parseFloat(attributes.getValue("width")) + parseFloat, Float.parseFloat(attributes.getValue("height")) + parseFloat2);
                        Matrix n = beb.n(attributes.getValue("transform"));
                        n.postScale(f, f);
                        k4gVar = new k4g(rectF, n);
                    } catch (Exception e) {
                        xc4.g(e, true);
                        k4gVar = null;
                    }
                    if (k4gVar != null) {
                        ArrayList arrayList = this.N;
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            this.N = arrayList;
                        }
                        arrayList.add(k4gVar);
                        return;
                    }
                    return;
                }
                return;
            }
        } else if ("GiftPatterns".equals(attributes.getValue("id"))) {
            this.L = true;
            this.M = 1;
        }
        if (!this.J || str2.equals("style")) {
            str2.getClass();
            char c2 = 65535;
            switch (str2.hashCode()) {
                case -1656480802:
                    if (str2.equals("ellipse")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1360216880:
                    if (str2.equals("circle")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -397519558:
                    if (str2.equals("polygon")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case jq7.n1 /* 103 */:
                    if (str2.equals("g")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case 114276:
                    if (str2.equals("svg")) {
                        c = 4;
                        c2 = c;
                        break;
                    }
                    break;
                case 3079438:
                    if (str2.equals("defs")) {
                        c = 5;
                        c2 = c;
                        break;
                    }
                    break;
                case 3321844:
                    if (str2.equals("line")) {
                        c = 6;
                        c2 = c;
                        break;
                    }
                    break;
                case 3433509:
                    if (str2.equals("path")) {
                        c = 7;
                        c2 = c;
                        break;
                    }
                    break;
                case 3496420:
                    if (str2.equals("rect")) {
                        c = '\b';
                        c2 = c;
                        break;
                    }
                    break;
                case 109780401:
                    if (str2.equals("style")) {
                        c = '\t';
                        c2 = c;
                        break;
                    }
                    break;
                case 561938880:
                    if (str2.equals("polyline")) {
                        c = '\n';
                        c2 = c;
                        break;
                    }
                    break;
                case 917656469:
                    if (str2.equals("clipPath")) {
                        c = 11;
                        c2 = c;
                        break;
                    }
                    break;
            }
            HashMap hashMap = this.H;
            aeb aebVar = this.c;
            Paint paint2 = this.h;
            switch (c2) {
                case 0:
                    Float j = beb.j("cx", attributes);
                    Float j2 = beb.j("cy", attributes);
                    Float j3 = beb.j("rx", attributes);
                    Float j4 = beb.j("ry", attributes);
                    if (j != null && j2 != null && j3 != null && j4 != null) {
                        g(attributes);
                        lq8 lq8Var = new lq8(attributes, hashMap);
                        float floatValue = j.floatValue() - j3.floatValue();
                        float floatValue2 = j2.floatValue() - j4.floatValue();
                        float floatValue3 = j3.floatValue() + j.floatValue();
                        float floatValue4 = j4.floatValue() + j2.floatValue();
                        RectF rectF2 = this.n;
                        rectF2.set(floatValue, floatValue2, floatValue3, floatValue4);
                        if (b(lq8Var)) {
                            if (aebVar != null) {
                                vdb vdbVar = new vdb(rectF2);
                                int[] iArr = aeb.t;
                                aebVar.a(vdbVar, paint2);
                            } else {
                                this.a.drawOval(rectF2, paint2);
                            }
                        }
                        if (c(lq8Var)) {
                            if (aebVar != null) {
                                vdb vdbVar2 = new vdb(rectF2);
                                int[] iArr2 = aeb.t;
                                aebVar.a(vdbVar2, paint2);
                            } else {
                                this.a.drawOval(rectF2, paint2);
                            }
                        }
                        f();
                        break;
                    }
                    break;
                case 1:
                    Float j5 = beb.j("cx", attributes);
                    Float j6 = beb.j("cy", attributes);
                    Float j7 = beb.j("r", attributes);
                    if (j5 != null && j6 != null && j7 != null) {
                        g(attributes);
                        lq8 lq8Var2 = new lq8(attributes, hashMap);
                        if (b(lq8Var2)) {
                            if (aebVar != null) {
                                tdb tdbVar = new tdb(j5.floatValue(), j6.floatValue(), j7.floatValue());
                                int[] iArr3 = aeb.t;
                                aebVar.a(tdbVar, paint2);
                            } else {
                                this.a.drawCircle(j5.floatValue(), j6.floatValue(), j7.floatValue(), paint2);
                            }
                        }
                        if (c(lq8Var2)) {
                            if (aebVar != null) {
                                tdb tdbVar2 = new tdb(j5.floatValue(), j6.floatValue(), j7.floatValue());
                                int[] iArr4 = aeb.t;
                                aebVar.a(tdbVar2, paint2);
                            } else {
                                this.a.drawCircle(j5.floatValue(), j6.floatValue(), j7.floatValue(), paint2);
                            }
                        }
                        f();
                        break;
                    }
                    break;
                case 2:
                case '\n':
                    int length = attributes.getLength();
                    int i = 0;
                    while (true) {
                        if (i >= length) {
                            jx6Var = null;
                        } else if (attributes.getLocalName(i).equals("points")) {
                            jx6Var = beb.m(attributes.getValue(i));
                        } else {
                            i++;
                        }
                    }
                    if (jx6Var != null) {
                        Path path = new Path();
                        ArrayList arrayList2 = jx6Var.a;
                        if (arrayList2.size() > 1) {
                            g(attributes);
                            lq8 lq8Var3 = new lq8(attributes, hashMap);
                            path.moveTo(((Float) arrayList2.get(0)).floatValue(), ((Float) arrayList2.get(1)).floatValue());
                            for (int i2 = 2; i2 < arrayList2.size(); i2 += 2) {
                                path.lineTo(((Float) arrayList2.get(i2)).floatValue(), ((Float) arrayList2.get(i2 + 1)).floatValue());
                            }
                            if (str2.equals("polygon")) {
                                path.close();
                            }
                            if (b(lq8Var3)) {
                                if (aebVar != null) {
                                    int[] iArr5 = aeb.t;
                                    aebVar.a(path, paint2);
                                } else {
                                    this.a.drawPath(path, paint2);
                                }
                            }
                            if (c(lq8Var3)) {
                                if (aebVar != null) {
                                    int[] iArr6 = aeb.t;
                                    aebVar.a(path, paint2);
                                } else {
                                    this.a.drawPath(path, paint2);
                                }
                            }
                            f();
                            break;
                        }
                    }
                    break;
                case 3:
                    if ("bounds".equalsIgnoreCase(beb.k("id", attributes))) {
                        this.J = true;
                        break;
                    }
                    break;
                case 4:
                    Float j8 = beb.j("width", attributes);
                    Float j9 = beb.j("height", attributes);
                    if ((j8 == null || j9 == null) && (k = beb.k("viewBox", attributes)) != null) {
                        String[] split = k.split(" ");
                        Float valueOf2 = Float.valueOf(Float.parseFloat(split[2]));
                        j9 = Float.valueOf(Float.parseFloat(split[3]));
                        j8 = valueOf2;
                    }
                    int i3 = this.e;
                    int i4 = this.d;
                    if (j8 == null || j9 == null) {
                        j8 = Float.valueOf(i4);
                        j9 = Float.valueOf(i3);
                    }
                    int ceil = (int) Math.ceil(j8.floatValue());
                    int ceil2 = (int) Math.ceil(j9.floatValue());
                    if (ceil != 0 && ceil2 != 0) {
                        if (i4 == 0 || i3 == 0) {
                            i4 = ceil;
                            i3 = ceil2;
                        } else {
                            if (this.x == 2) {
                                min = i4 / ceil;
                                this.f = min;
                            } else {
                                min = Math.min(i4 / ceil, i3 / ceil2);
                                this.f = min;
                            }
                            i4 = (int) (ceil * min);
                            i3 = (int) (ceil2 * min);
                        }
                    }
                    if (aebVar == null) {
                        Bitmap createBitmap = Bitmap.createBitmap(i4, i3, this.I ? Bitmap.Config.ALPHA_8 : Bitmap.Config.ARGB_8888);
                        this.b = createBitmap;
                        createBitmap.eraseColor(0);
                        Canvas canvas = new Canvas(this.b);
                        this.a = canvas;
                        float f2 = this.f;
                        if (f2 != 0.0f) {
                            float f3 = this.w * f2;
                            canvas.scale(f3, f3);
                            break;
                        }
                    } else {
                        aebVar.d = i4;
                        aebVar.e = i3;
                        break;
                    }
                    break;
                case 5:
                case 11:
                    this.J = true;
                    break;
                case 6:
                    Float j10 = beb.j("x1", attributes);
                    Float j11 = beb.j("x2", attributes);
                    Float j12 = beb.j("y1", attributes);
                    Float j13 = beb.j("y2", attributes);
                    if (c(new lq8(attributes, hashMap))) {
                        g(attributes);
                        if (aebVar != null) {
                            float floatValue5 = j10.floatValue();
                            float floatValue6 = j12.floatValue();
                            float floatValue7 = j11.floatValue();
                            float floatValue8 = j13.floatValue();
                            udb udbVar = new udb();
                            udbVar.a = floatValue5;
                            udbVar.b = floatValue6;
                            udbVar.c = floatValue7;
                            udbVar.d = floatValue8;
                            int[] iArr7 = aeb.t;
                            aebVar.a(udbVar, paint2);
                        } else {
                            this.a.drawLine(j10.floatValue(), j12.floatValue(), j11.floatValue(), j13.floatValue(), paint2);
                        }
                        f();
                        break;
                    }
                    break;
                case 7:
                    Path b = beb.b(beb.k("d", attributes));
                    g(attributes);
                    lq8 lq8Var4 = new lq8(attributes, hashMap);
                    if (b(lq8Var4)) {
                        if (aebVar != null) {
                            int[] iArr8 = aeb.t;
                            aebVar.a(b, paint2);
                        } else {
                            this.a.drawPath(b, paint2);
                        }
                    }
                    if (c(lq8Var4)) {
                        if (aebVar != null) {
                            int[] iArr9 = aeb.t;
                            aebVar.a(b, paint2);
                        } else {
                            this.a.drawPath(b, paint2);
                        }
                    }
                    f();
                    break;
                case '\b':
                    Float j14 = beb.j("x", attributes);
                    if (j14 == null) {
                        j14 = valueOf;
                    }
                    Float j15 = beb.j("y", attributes);
                    if (j15 != null) {
                        valueOf = j15;
                    }
                    Float j16 = beb.j("width", attributes);
                    Float j17 = beb.j("height", attributes);
                    Float j18 = beb.j("rx", attributes);
                    g(attributes);
                    lq8 lq8Var5 = new lq8(attributes, hashMap);
                    boolean b2 = b(lq8Var5);
                    RectF rectF3 = this.r;
                    if (b2) {
                        if (aebVar == null) {
                            if (j18 == null) {
                                this.a.drawRect(j14.floatValue(), valueOf.floatValue(), j16.floatValue() + j14.floatValue(), j17.floatValue() + valueOf.floatValue(), paint2);
                                paint = paint2;
                                if (c(lq8Var5)) {
                                    if (aebVar != null) {
                                        if (j18 != null) {
                                            xdb xdbVar = new xdb(new RectF(j14.floatValue(), valueOf.floatValue(), j16.floatValue() + j14.floatValue(), j17.floatValue() + valueOf.floatValue()), j18.floatValue());
                                            int[] iArr10 = aeb.t;
                                            aebVar.a(xdbVar, paint);
                                        } else {
                                            RectF rectF4 = new RectF(j14.floatValue(), valueOf.floatValue(), j16.floatValue() + j14.floatValue(), j17.floatValue() + valueOf.floatValue());
                                            int[] iArr11 = aeb.t;
                                            aebVar.a(rectF4, paint);
                                        }
                                    } else if (j18 != null) {
                                        rectF3.set(j14.floatValue(), valueOf.floatValue(), j16.floatValue() + j14.floatValue(), j17.floatValue() + valueOf.floatValue());
                                        this.a.drawRoundRect(rectF3, j18.floatValue(), j18.floatValue(), paint);
                                    } else {
                                        this.a.drawRect(j14.floatValue(), valueOf.floatValue(), j16.floatValue() + j14.floatValue(), j17.floatValue() + valueOf.floatValue(), paint);
                                    }
                                }
                                f();
                                break;
                            } else {
                                rectF3.set(j14.floatValue(), valueOf.floatValue(), j16.floatValue() + j14.floatValue(), j17.floatValue() + valueOf.floatValue());
                                this.a.drawRoundRect(rectF3, j18.floatValue(), j18.floatValue(), paint2);
                            }
                        } else if (j18 != null) {
                            xdb xdbVar2 = new xdb(new RectF(j14.floatValue(), valueOf.floatValue(), j16.floatValue() + j14.floatValue(), j17.floatValue() + valueOf.floatValue()), j18.floatValue());
                            int[] iArr12 = aeb.t;
                            aebVar.a(xdbVar2, paint2);
                        } else {
                            RectF rectF5 = new RectF(j14.floatValue(), valueOf.floatValue(), j16.floatValue() + j14.floatValue(), j17.floatValue() + valueOf.floatValue());
                            int[] iArr13 = aeb.t;
                            aebVar.a(rectF5, paint2);
                        }
                    }
                    paint = paint2;
                    if (c(lq8Var5)) {
                    }
                    f();
                case '\t':
                    this.K = new StringBuilder();
                    break;
            }
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void endDocument() {
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void startDocument() {
    }

    public ydb(int i, int i2, Integer num, boolean z) {
        this(i, i2, num, z, 1.0f, 1);
    }
}
