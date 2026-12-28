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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wke implements wie {
    public wie a;
    public final SparseIntArray b = new SparseIntArray();
    public final bha c;
    public final TextPaint d;
    public final TextPaint e;
    public final TextPaint f;
    public final /* synthetic */ ple g;
    public final /* synthetic */ ple h;

    public wke(ple pleVar) {
        this.h = pleVar;
        this.g = pleVar;
        bha bhaVar = new bha();
        this.c = bhaVar;
        TextPaint textPaint = new TextPaint();
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.e = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.f = textPaint3;
        textPaint.setTextSize(nm.M(Math.max(16, fna.S0) - 2));
        textPaint2.setTextSize(nm.M(Math.max(16, fna.S0) - 2));
        textPaint3.setTextSize(nm.M(15.0f));
        textPaint3.setTypeface(nm.o());
        bhaVar.i(3).c.a(TLObject.FLAG_30);
        if (bhaVar.f != Integer.MAX_VALUE) {
            bhaVar.f = ConnectionsManager.DEFAULT_DATACENTER_ID;
            bhaVar.j++;
        }
    }

    @Override // wie
    public final boolean a() {
        ile ileVar = this.h.u1;
        if (ileVar != null) {
            return ileVar.a();
        }
        ile ileVar2 = this.g.u1;
        if (ileVar2 != null) {
            return ileVar2.a();
        }
        wie wieVar = this.a;
        return wieVar != null ? wieVar.a() : aje.I.o();
    }

    @Override // wie
    public final ColorFilter b() {
        return aje.p3;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // wie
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
        bha bhaVar = this.c;
        switch (c) {
            case 0:
                return this.e;
            case 1:
                return bhaVar.c(1);
            case 2:
                return this.f;
            case 3:
                return bhaVar.c(2);
            case 4:
                return this.d;
            default:
                wie wieVar = this.a;
                return wieVar != null ? wieVar.c(str) : aje.W0(str);
        }
    }

    @Override // wie
    public final bha d() {
        return this.c;
    }

    @Override // wie
    public final boolean e() {
        return fna.B0;
    }

    @Override // wie
    public final int f(int i) {
        return h(i);
    }

    @Override // wie
    public final boolean g() {
        wie wieVar = this.a;
        return wieVar != null ? wieVar.g() : aje.X.e();
    }

    @Override // wie
    public final Drawable getDrawable(String str) {
        wie wieVar = this.a;
        return wieVar != null ? wieVar.getDrawable(str) : aje.R0(str);
    }

    @Override // wie
    public final int h(int i) {
        wie wieVar = this.a;
        return wieVar != null ? wieVar.h(i) : aje.v0(null, i, false);
    }

    @Override // wie
    public final int j(int i) {
        wie wieVar = this.a;
        return wieVar != null ? wieVar.j(i) : h(i);
    }

    public final void k(Drawable drawable, Drawable drawable2, Float f) {
        Bitmap bitmap;
        ph8 ph8Var;
        int i = aje.Wc;
        int h = h(i);
        int h2 = h(aje.Xc);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof wn7;
        TextPaint textPaint = this.e;
        TextPaint textPaint2 = this.d;
        bha bhaVar = this.c;
        if ((z || (drawable instanceof BitmapDrawable)) && crh.e(32)) {
            if (z) {
                wn7 wn7Var = (wn7) drawable;
                bitmap = wn7Var.h;
                ph8Var = new ph8((Object) wn7Var, (byte) 26);
            } else if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                ph8Var = null;
            } else {
                bitmap = null;
                ph8Var = null;
            }
            bhaVar.h(bitmap, ph8Var);
            textPaint2.setColor(-1);
            textPaint.setColor(-1);
            textPaint2.linkColor = -1;
            this.f.setColor(-1);
        } else {
            bhaVar.h(null, null);
            int i2 = aje.Tc;
            textPaint2.setColor(h(i2));
            textPaint.setColor(h(i2));
            textPaint2.linkColor = h(aje.Uc);
        }
        bhaVar.i(1).c.a(h);
        bhaVar.i(2).c.a(h2);
        if (bhaVar.a[0].g == null || !(this.b.indexOfKey(i) < 0 || z || (drawable instanceof BitmapDrawable))) {
            bhaVar.f(1, null, yv7.d4);
            bhaVar.f(2, null, yv7.d4);
        } else {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (z) {
                if (((wn7) drawable).s >= 0.0f) {
                    colorMatrix.setSaturation(1.6f);
                    nm.p2(colorMatrix, a() ? 0.97f : 0.92f);
                    nm.h(colorMatrix, a() ? 0.12f : -0.06f);
                } else {
                    colorMatrix.setSaturation(1.1f);
                    nm.p2(colorMatrix, a() ? 0.4f : 0.8f);
                    nm.h(colorMatrix, a() ? 0.08f : -0.06f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                nm.p2(colorMatrix, a() ? 0.9f : 0.84f);
                nm.h(colorMatrix, a() ? -0.04f : 0.06f);
            }
            if (z) {
                float f2 = ((wn7) drawable).s;
                if (f != null) {
                    f2 = f.floatValue();
                }
                if (f2 >= 0.0f) {
                    colorMatrix.setSaturation(1.8f);
                    nm.p2(colorMatrix, 0.97f);
                    nm.h(colorMatrix, 0.03f);
                } else {
                    colorMatrix.setSaturation(0.5f);
                    nm.p2(colorMatrix, 0.35f);
                    nm.h(colorMatrix, 0.03f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                nm.p2(colorMatrix, 0.97f);
                nm.h(colorMatrix, 0.06f);
            }
            bhaVar.f(1, colorMatrix, yv7.d4);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            nm.p2(colorMatrix2, 0.85f);
            bhaVar.f(2, colorMatrix2, yv7.d4);
        }
        int i3 = g() ? 352321536 : 0;
        if (bhaVar.g != i3) {
            bhaVar.g = i3;
            bhaVar.j++;
        }
    }

    @Override // wie
    public final void i(int i, int i2) {
    }
}
