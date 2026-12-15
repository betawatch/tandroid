// default package

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.Paint;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.util.SparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yzb implements yxb {
    public yxb a;
    public final SparseIntArray b = new SparseIntArray();
    public final vha c;
    public final TextPaint d;
    public final TextPaint e;
    public final TextPaint f;
    public final /* synthetic */ w0c g;
    public final /* synthetic */ w0c h;

    public yzb(w0c w0cVar) {
        this.h = w0cVar;
        this.g = w0cVar;
        vha vhaVar = new vha();
        this.c = vhaVar;
        TextPaint textPaint = new TextPaint();
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.e = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.f = textPaint3;
        textPaint.setTextSize(bm.M(Math.max(16, goa.S0) - 2));
        textPaint2.setTextSize(bm.M(Math.max(16, goa.S0) - 2));
        textPaint3.setTextSize(bm.M(15.0f));
        textPaint3.setTypeface(bm.o());
        vhaVar.i(3).c.a(TLObject.FLAG_30);
        if (vhaVar.f != Integer.MAX_VALUE) {
            vhaVar.f = ConnectionsManager.DEFAULT_DATACENTER_ID;
            vhaVar.j++;
        }
    }

    @Override // yxb
    public final boolean a() {
        o0c o0cVar = this.h.r1;
        if (o0cVar != null) {
            return o0cVar.a();
        }
        o0c o0cVar2 = this.g.r1;
        if (o0cVar2 != null) {
            return o0cVar2.a();
        }
        yxb yxbVar = this.a;
        return yxbVar != null ? yxbVar.a() : cyb.I.o();
    }

    @Override // yxb
    public final ColorFilter b() {
        return cyb.p3;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // yxb
    public final Paint c(String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1490966183:
                if (str.equals("paintChatActionText2")) {
                    c = 0;
                    break;
                }
                break;
            case 561929466:
                if (str.equals("paintChatActionBackground")) {
                    c = 1;
                    break;
                }
                break;
            case 1712385955:
                if (str.equals("paintChatBotButton")) {
                    c = 2;
                    break;
                }
                break;
            case 1897339317:
                if (str.equals("paintChatActionBackgroundSelected")) {
                    c = 3;
                    break;
                }
                break;
            case 2030114297:
                if (str.equals("paintChatActionText")) {
                    c = 4;
                    break;
                }
                break;
        }
        vha vhaVar = this.c;
        switch (c) {
            case 0:
                return this.e;
            case 1:
                return vhaVar.c(1);
            case 2:
                return this.f;
            case 3:
                return vhaVar.c(2);
            case 4:
                return this.d;
            default:
                yxb yxbVar = this.a;
                return yxbVar != null ? yxbVar.c(str) : cyb.U0(str);
        }
    }

    @Override // yxb
    public final vha d() {
        return this.c;
    }

    @Override // yxb
    public final boolean e() {
        return goa.C0;
    }

    @Override // yxb
    public final int f(int i) {
        return i(i);
    }

    @Override // yxb
    public final boolean g() {
        yxb yxbVar = this.a;
        return yxbVar != null ? yxbVar.g() : cyb.X.e();
    }

    @Override // yxb
    public final Drawable getDrawable(String str) {
        yxb yxbVar = this.a;
        return yxbVar != null ? yxbVar.getDrawable(str) : cyb.P0(str);
    }

    @Override // yxb
    public final int i(int i) {
        yxb yxbVar = this.a;
        return yxbVar != null ? yxbVar.i(i) : cyb.v0(null, i, false);
    }

    @Override // yxb
    public final int k(int i) {
        yxb yxbVar = this.a;
        return yxbVar != null ? yxbVar.k(i) : i(i);
    }

    public final void l(Drawable drawable, Drawable drawable2, Float f) {
        Bitmap bitmap;
        r89 r89Var;
        int i = cyb.Wc;
        int i2 = i(i);
        int i3 = i(cyb.Xc);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof xn7;
        TextPaint textPaint = this.e;
        TextPaint textPaint2 = this.d;
        vha vhaVar = this.c;
        if ((z || (drawable instanceof BitmapDrawable)) && ye6.e(32)) {
            if (z) {
                xn7 xn7Var = (xn7) drawable;
                bitmap = xn7Var.h;
                r89Var = new r89((Object) xn7Var, (byte) 17);
            } else if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                r89Var = null;
            } else {
                bitmap = null;
                r89Var = null;
            }
            vhaVar.h(bitmap, r89Var);
            textPaint2.setColor(-1);
            textPaint.setColor(-1);
            textPaint2.linkColor = -1;
            this.f.setColor(-1);
        } else {
            vhaVar.h(null, null);
            int i4 = cyb.Tc;
            textPaint2.setColor(i(i4));
            textPaint.setColor(i(i4));
            textPaint2.linkColor = i(cyb.Uc);
        }
        vhaVar.i(1).c.a(i2);
        vhaVar.i(2).c.a(i3);
        if (vhaVar.a[0].g == null || !(this.b.indexOfKey(i) < 0 || z || (drawable instanceof BitmapDrawable))) {
            vhaVar.f(1, null, rv7.d4);
            vhaVar.f(2, null, rv7.d4);
        } else {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (z) {
                if (((xn7) drawable).s >= 0.0f) {
                    colorMatrix.setSaturation(1.6f);
                    bm.o2(colorMatrix, a() ? 0.97f : 0.92f);
                    bm.h(colorMatrix, a() ? 0.12f : -0.06f);
                } else {
                    colorMatrix.setSaturation(1.1f);
                    bm.o2(colorMatrix, a() ? 0.4f : 0.8f);
                    bm.h(colorMatrix, a() ? 0.08f : -0.06f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                bm.o2(colorMatrix, a() ? 0.9f : 0.84f);
                bm.h(colorMatrix, a() ? -0.04f : 0.06f);
            }
            if (z) {
                float f2 = ((xn7) drawable).s;
                if (f != null) {
                    f2 = f.floatValue();
                }
                if (f2 >= 0.0f) {
                    colorMatrix.setSaturation(1.8f);
                    bm.o2(colorMatrix, 0.97f);
                    bm.h(colorMatrix, 0.03f);
                } else {
                    colorMatrix.setSaturation(0.5f);
                    bm.o2(colorMatrix, 0.35f);
                    bm.h(colorMatrix, 0.03f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                bm.o2(colorMatrix, 0.97f);
                bm.h(colorMatrix, 0.06f);
            }
            vhaVar.f(1, colorMatrix, rv7.d4);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            bm.o2(colorMatrix2, 0.85f);
            vhaVar.f(2, colorMatrix2, rv7.d4);
        }
        int i5 = g() ? 352321536 : 0;
        if (vhaVar.g != i5) {
            vhaVar.g = i5;
            vhaVar.j++;
        }
    }

    @Override // yxb
    public final yxb h() {
        return this;
    }

    @Override // yxb
    public final void j(int i, int i2) {
    }
}
