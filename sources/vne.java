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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class vne implements ule {
    public ule a;
    public final SparseIntArray b = new SparseIntArray();
    public final via c;
    public final TextPaint d;
    public final TextPaint e;
    public final TextPaint f;
    public final /* synthetic */ ooe g;
    public final /* synthetic */ ooe h;

    public vne(ooe ooeVar) {
        this.h = ooeVar;
        this.g = ooeVar;
        via viaVar = new via();
        this.c = viaVar;
        TextPaint textPaint = new TextPaint();
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.e = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.f = textPaint3;
        textPaint.setTextSize(nm.M(Math.max(16, apa.S0) - 2));
        textPaint2.setTextSize(nm.M(Math.max(16, apa.S0) - 2));
        textPaint3.setTextSize(nm.M(15.0f));
        textPaint3.setTypeface(nm.o());
        viaVar.i(3).c.a(TLObject.FLAG_30);
        if (viaVar.f != Integer.MAX_VALUE) {
            viaVar.f = ConnectionsManager.DEFAULT_DATACENTER_ID;
            viaVar.j++;
        }
    }

    @Override // ule
    public final boolean a() {
        hoe hoeVar = this.h.u1;
        if (hoeVar != null) {
            return hoeVar.a();
        }
        hoe hoeVar2 = this.g.u1;
        if (hoeVar2 != null) {
            return hoeVar2.a();
        }
        ule uleVar = this.a;
        return uleVar != null ? uleVar.a() : yle.I.o();
    }

    @Override // ule
    public final ColorFilter b() {
        return yle.p3;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // ule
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
        via viaVar = this.c;
        switch (c) {
            case 0:
                return this.e;
            case 1:
                return viaVar.c(1);
            case 2:
                return this.f;
            case 3:
                return viaVar.c(2);
            case 4:
                return this.d;
            default:
                ule uleVar = this.a;
                return uleVar != null ? uleVar.c(str) : yle.W0(str);
        }
    }

    @Override // ule
    public final via d() {
        return this.c;
    }

    @Override // ule
    public final boolean e() {
        return apa.B0;
    }

    @Override // ule
    public final int f(int i) {
        return h(i);
    }

    @Override // ule
    public final boolean g() {
        ule uleVar = this.a;
        return uleVar != null ? uleVar.g() : yle.X.e();
    }

    @Override // ule
    public final Drawable getDrawable(String str) {
        ule uleVar = this.a;
        return uleVar != null ? uleVar.getDrawable(str) : yle.R0(str);
    }

    @Override // ule
    public final int h(int i) {
        ule uleVar = this.a;
        return uleVar != null ? uleVar.h(i) : yle.v0(null, i, false);
    }

    @Override // ule
    public final int j(int i) {
        ule uleVar = this.a;
        return uleVar != null ? uleVar.j(i) : h(i);
    }

    public final void k(Drawable drawable, Drawable drawable2, Float f) {
        Bitmap bitmap;
        hj8 hj8Var;
        int i = yle.Wc;
        int h = h(i);
        int h2 = h(yle.Xc);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof bp7;
        TextPaint textPaint = this.e;
        TextPaint textPaint2 = this.d;
        via viaVar = this.c;
        if ((z || (drawable instanceof BitmapDrawable)) && tuh.e(32)) {
            if (z) {
                bp7 bp7Var = (bp7) drawable;
                bitmap = bp7Var.h;
                hj8Var = new hj8((Object) bp7Var, (byte) 26);
            } else if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                hj8Var = null;
            } else {
                bitmap = null;
                hj8Var = null;
            }
            viaVar.h(bitmap, hj8Var);
            textPaint2.setColor(-1);
            textPaint.setColor(-1);
            textPaint2.linkColor = -1;
            this.f.setColor(-1);
        } else {
            viaVar.h(null, null);
            int i2 = yle.Tc;
            textPaint2.setColor(h(i2));
            textPaint.setColor(h(i2));
            textPaint2.linkColor = h(yle.Uc);
        }
        viaVar.i(1).c.a(h);
        viaVar.i(2).c.a(h2);
        if (viaVar.a[0].g == null || !(this.b.indexOfKey(i) < 0 || z || (drawable instanceof BitmapDrawable))) {
            viaVar.f(1, null, ex7.d4);
            viaVar.f(2, null, ex7.d4);
        } else {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (z) {
                if (((bp7) drawable).s >= 0.0f) {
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
                float f2 = ((bp7) drawable).s;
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
            viaVar.f(1, colorMatrix, ex7.d4);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            nm.p2(colorMatrix2, 0.85f);
            viaVar.f(2, colorMatrix2, ex7.d4);
        }
        int i3 = g() ? 352321536 : 0;
        if (viaVar.g != i3) {
            viaVar.g = i3;
            viaVar.j++;
        }
    }

    @Override // ule
    public final void i(int i, int i2) {
    }
}
