// default package

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.SparseIntArray;
import java.io.File;
import java.io.FileInputStream;
import javax.xml.parsers.SAXParserFactory;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.xml.sax.InputSource;
import org.xml.sax.XMLReader;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class x0c extends BitmapDrawable {
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x02b3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x03b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x0c(File file, js3 js3Var) {
        super(r9);
        int i;
        int i2;
        int i3;
        BitmapDrawable bitmapDrawable;
        int i4;
        z97[] z97VarArr;
        xn7 xn7Var;
        Bitmap bitmap;
        int i5;
        float f;
        Bitmap decodeFile;
        int i6;
        Paint paint = new Paint();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        Bitmap a = zd1.a(560, 678);
        Canvas canvas = new Canvas(a);
        SparseIntArray R0 = cyb.R0(null, js3Var.c.d, null);
        SparseIntArray clone = R0.clone();
        js3Var.d.d(R0, clone);
        int F0 = cyb.F0(clone, cyb.m8);
        int F02 = cyb.F0(clone, cyb.p8);
        int F03 = cyb.F0(clone, cyb.De);
        int F04 = cyb.F0(clone, cyb.Ie);
        int F05 = cyb.F0(clone, cyb.la);
        int F06 = cyb.F0(clone, cyb.lb);
        int i7 = clone.get(cyb.ye);
        int i8 = clone.get(cyb.ze);
        int i9 = clone.get(cyb.Ae);
        int i10 = clone.get(cyb.Be);
        int i11 = clone.get(cyb.Ce);
        Drawable mutate = a.b.getResources().getDrawable(R.drawable.preview_back).mutate();
        cyb.A1(F02, mutate);
        Drawable mutate2 = a.b.getResources().getDrawable(R.drawable.preview_dots).mutate();
        cyb.A1(F02, mutate2);
        Drawable mutate3 = a.b.getResources().getDrawable(R.drawable.preview_smile).mutate();
        cyb.A1(F04, mutate3);
        Drawable mutate4 = a.b.getResources().getDrawable(R.drawable.preview_mic).mutate();
        cyb.A1(F04, mutate4);
        int i12 = 2;
        z97[] z97VarArr2 = new z97[2];
        int i13 = 0;
        while (true) {
            byte b = 1;
            i = i12;
            if (i13 >= i12) {
                break;
            }
            int i14 = F05;
            qxb qxbVar = new qxb(i13 == 1, clone, b);
            z97VarArr2[i13] = qxbVar;
            cyb.A1(i13 == 1 ? F06 : i14, qxbVar);
            i13++;
            F05 = i14;
            i12 = i;
        }
        if (i9 != 0) {
            xn7Var = new xn7(false, i7, i8, i9, i10);
            i2 = i7;
            i3 = i8;
            i4 = 120;
            z97VarArr = z97VarArr2;
            bitmapDrawable = null;
        } else {
            i2 = i7;
            i3 = i8;
            int width = a.getWidth();
            int height = a.getHeight() - rv7.E1;
            GradientDrawable.Orientation c = hf0.c(i11);
            i4 = 120;
            Resources resources = a.b.getResources();
            Rect d = hf0.d(c, width, height);
            z97VarArr = z97VarArr2;
            Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
            Utilities.drawDitheredGradient(createBitmap, new int[]{i2, i3}, d.left, d.top, d.right, d.bottom);
            bitmapDrawable = new BitmapDrawable(resources, createBitmap);
            xn7Var = null;
        }
        int W0 = bm.W0(bm.x0(i2, i3), false);
        if (bitmapDrawable != null) {
            bitmapDrawable.setBounds(0, i4, a.getWidth(), a.getHeight() - 120);
            bitmapDrawable.draw(canvas);
        }
        if (file != null) {
            if ("application/x-tgwallpattern".equals(js3Var.mime_type)) {
                double[] dArr = iqb.a;
                Bitmap bitmap2 = null;
                try {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(file);
                        try {
                            XMLReader xMLReader = SAXParserFactory.newInstance().newSAXParser().getXMLReader();
                            fqb fqbVar = new fqb(560, 678, null, false, 1.0f, 1);
                            i9 = 1143570432;
                            try {
                                fqbVar.F = true;
                                xMLReader.setContentHandler(fqbVar);
                                xMLReader.parse(new InputSource(fileInputStream));
                                Bitmap bitmap3 = fqbVar.b;
                                fileInputStream.close();
                                bitmap2 = bitmap3;
                            } catch (Throwable th) {
                                th = th;
                                Throwable th2 = th;
                                try {
                                    fileInputStream.close();
                                    throw th2;
                                } catch (Throwable th3) {
                                    th2.addSuppressed(th3);
                                    throw th2;
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            i9 = 1143570432;
                        }
                    } catch (Exception e) {
                        e = e;
                        i9 = 1143570432;
                        bg4.g(e, true);
                        decodeFile = bitmap2;
                        f = 560.0f;
                        if (decodeFile != null) {
                        }
                        bitmap = decodeFile;
                        if (bitmap == null) {
                        }
                        i5 = 0;
                        paint.setColor(F0);
                        canvas.drawRect(0.0f, 0.0f, a.getWidth(), 120.0f, paint);
                        if (mutate != null) {
                        }
                        if (mutate2 != null) {
                        }
                        z97VarArr[1].setBounds(rv7.q2, rv7.s3, a.getWidth() - 20, rv7.e5);
                        z97VarArr[1].p(i5, 560, 522);
                        z97VarArr[1].draw(canvas);
                        z97VarArr[1].setBounds(rv7.q2, 430, a.getWidth() - 20, 522);
                        z97VarArr[1].p(430, 560, 522);
                        z97VarArr[1].draw(canvas);
                        z97VarArr[i5].setBounds(20, rv7.t5, 399, 415);
                        z97VarArr[i5].p(rv7.t5, 560, 522);
                        z97VarArr[i5].draw(canvas);
                        paint.setColor(F03);
                        canvas.drawRect(0.0f, a.getHeight() - 120, a.getWidth(), a.getHeight(), paint);
                        if (mutate3 != null) {
                        }
                        if (mutate4 != null) {
                        }
                    }
                } catch (Exception e2) {
                    e = e2;
                    bg4.g(e, true);
                    decodeFile = bitmap2;
                    f = 560.0f;
                    if (decodeFile != null) {
                    }
                    bitmap = decodeFile;
                    if (bitmap == null) {
                    }
                    i5 = 0;
                    paint.setColor(F0);
                    canvas.drawRect(0.0f, 0.0f, a.getWidth(), 120.0f, paint);
                    if (mutate != null) {
                    }
                    if (mutate2 != null) {
                    }
                    z97VarArr[1].setBounds(rv7.q2, rv7.s3, a.getWidth() - 20, rv7.e5);
                    z97VarArr[1].p(i5, 560, 522);
                    z97VarArr[1].draw(canvas);
                    z97VarArr[1].setBounds(rv7.q2, 430, a.getWidth() - 20, 522);
                    z97VarArr[1].p(430, 560, 522);
                    z97VarArr[1].draw(canvas);
                    z97VarArr[i5].setBounds(20, rv7.t5, 399, 415);
                    z97VarArr[i5].p(rv7.t5, 560, 522);
                    z97VarArr[i5].draw(canvas);
                    paint.setColor(F03);
                    canvas.drawRect(0.0f, a.getHeight() - 120, a.getWidth(), a.getHeight(), paint);
                    if (mutate3 != null) {
                    }
                    if (mutate4 != null) {
                    }
                }
                decodeFile = bitmap2;
                f = 560.0f;
            } else {
                i9 = 1143570432;
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inSampleSize = 1;
                options.inJustDecodeBounds = true;
                BitmapFactory.decodeFile(file.getAbsolutePath(), options);
                float f2 = options.outWidth;
                float f3 = options.outHeight;
                f = 560.0f;
                float min = Math.min(f2 / 560.0f, f3 / 678.0f);
                min = min < 1.2f ? 1.0f : min;
                options.inJustDecodeBounds = false;
                if (min <= 1.0f || (f2 <= 560.0f && f3 <= 678.0f)) {
                    options.inSampleSize = (int) min;
                } else {
                    int i15 = 1;
                    while (true) {
                        i6 = i15 << 1;
                        if ((i15 << 2) >= min) {
                            break;
                        } else {
                            i15 = i6;
                        }
                    }
                    options.inSampleSize = i6;
                }
                decodeFile = BitmapFactory.decodeFile(file.getAbsolutePath(), options);
            }
            if (decodeFile != null) {
                if (xn7Var != null) {
                    xn7Var.v((int) (js3Var.d.p * 100.0f), decodeFile);
                    xn7Var.setBounds(0, rv7.E1, a.getWidth(), a.getHeight() - rv7.E1);
                    xn7Var.draw(canvas);
                } else {
                    Paint paint2 = new Paint(i);
                    if (js3Var.d.p >= 0.0f) {
                        paint2.setColorFilter(new PorterDuffColorFilter(W0, PorterDuff.Mode.SRC_IN));
                    }
                    paint2.setAlpha(rv7.d4);
                    float max = Math.max(f / decodeFile.getWidth(), i9 / decodeFile.getHeight());
                    int width2 = (int) (decodeFile.getWidth() * max);
                    canvas.save();
                    canvas.translate((560 - width2) / 2, (678 - ((int) (decodeFile.getHeight() * max))) / 2);
                    canvas.scale(max, max);
                    canvas.drawBitmap(decodeFile, 0.0f, 0.0f, paint2);
                    canvas.restore();
                }
            }
            bitmap = decodeFile;
        } else {
            bitmap = null;
        }
        if (bitmap == null || xn7Var == null) {
            i5 = 0;
        } else {
            i5 = 0;
            xn7Var.setBounds(0, rv7.E1, a.getWidth(), a.getHeight() - rv7.E1);
            xn7Var.draw(canvas);
        }
        paint.setColor(F0);
        canvas.drawRect(0.0f, 0.0f, a.getWidth(), 120.0f, paint);
        if (mutate != null) {
            int intrinsicHeight = (120 - mutate.getIntrinsicHeight()) / 2;
            mutate.setBounds(13, intrinsicHeight, mutate.getIntrinsicWidth() + 13, mutate.getIntrinsicHeight() + intrinsicHeight);
            mutate.draw(canvas);
        }
        if (mutate2 != null) {
            int width3 = (a.getWidth() - mutate2.getIntrinsicWidth()) - 10;
            int intrinsicHeight2 = (120 - mutate2.getIntrinsicHeight()) / 2;
            mutate2.setBounds(width3, intrinsicHeight2, mutate2.getIntrinsicWidth() + width3, mutate2.getIntrinsicHeight() + intrinsicHeight2);
            mutate2.draw(canvas);
        }
        z97VarArr[1].setBounds(rv7.q2, rv7.s3, a.getWidth() - 20, rv7.e5);
        z97VarArr[1].p(i5, 560, 522);
        z97VarArr[1].draw(canvas);
        z97VarArr[1].setBounds(rv7.q2, 430, a.getWidth() - 20, 522);
        z97VarArr[1].p(430, 560, 522);
        z97VarArr[1].draw(canvas);
        z97VarArr[i5].setBounds(20, rv7.t5, 399, 415);
        z97VarArr[i5].p(rv7.t5, 560, 522);
        z97VarArr[i5].draw(canvas);
        paint.setColor(F03);
        canvas.drawRect(0.0f, a.getHeight() - 120, a.getWidth(), a.getHeight(), paint);
        if (mutate3 != null) {
            int intrinsicHeight3 = ((120 - mutate3.getIntrinsicHeight()) / 2) + (a.getHeight() - 120);
            mutate3.setBounds(22, intrinsicHeight3, mutate3.getIntrinsicWidth() + 22, mutate3.getIntrinsicHeight() + intrinsicHeight3);
            mutate3.draw(canvas);
        }
        if (mutate4 != null) {
            int width4 = (a.getWidth() - mutate4.getIntrinsicWidth()) - 22;
            int intrinsicHeight4 = ((120 - mutate4.getIntrinsicHeight()) / 2) + (a.getHeight() - 120);
            mutate4.setBounds(width4, intrinsicHeight4, mutate4.getIntrinsicWidth() + width4, mutate4.getIntrinsicHeight() + intrinsicHeight4);
            mutate4.draw(canvas);
        }
    }
}
