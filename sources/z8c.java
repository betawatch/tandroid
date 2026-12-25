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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class z8c implements z6c {
    public z6c a;
    public final SparseIntArray b = new SparseIntArray();
    public final mqa c;
    public final TextPaint d;
    public final TextPaint e;
    public final TextPaint f;
    public final /* synthetic */ y9c g;
    public final /* synthetic */ y9c h;

    public z8c(y9c y9cVar) {
        this.h = y9cVar;
        this.g = y9cVar;
        mqa mqaVar = new mqa();
        this.c = mqaVar;
        TextPaint textPaint = new TextPaint();
        this.d = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.e = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.f = textPaint3;
        textPaint.setTextSize(cn.M(Math.max(16, xwa.S0) - 2));
        textPaint2.setTextSize(cn.M(Math.max(16, xwa.S0) - 2));
        textPaint3.setTextSize(cn.M(15.0f));
        textPaint3.setTypeface(cn.o());
        mqaVar.i(3).c.a(TLObject.FLAG_30);
        if (mqaVar.f != Integer.MAX_VALUE) {
            mqaVar.f = ConnectionsManager.DEFAULT_DATACENTER_ID;
            mqaVar.j++;
        }
    }

    @Override // z6c
    public final boolean a() {
        q9c q9cVar = this.h.u1;
        if (q9cVar != null) {
            return q9cVar.a();
        }
        q9c q9cVar2 = this.g.u1;
        if (q9cVar2 != null) {
            return q9cVar2.a();
        }
        z6c z6cVar = this.a;
        return z6cVar != null ? z6cVar.a() : d7c.I.o();
    }

    @Override // z6c
    public final ColorFilter b() {
        return d7c.p3;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // z6c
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
        mqa mqaVar = this.c;
        switch (c) {
            case 0:
                return this.e;
            case 1:
                return mqaVar.c(1);
            case 2:
                return this.f;
            case 3:
                return mqaVar.c(2);
            case 4:
                return this.d;
            default:
                z6c z6cVar = this.a;
                return z6cVar != null ? z6cVar.c(str) : d7c.W0(str);
        }
    }

    @Override // z6c
    public final mqa d() {
        return this.c;
    }

    @Override // z6c
    public final boolean e() {
        return xwa.B0;
    }

    @Override // z6c
    public final int f(int i) {
        return h(i);
    }

    @Override // z6c
    public final boolean g() {
        z6c z6cVar = this.a;
        return z6cVar != null ? z6cVar.g() : d7c.X.e();
    }

    @Override // z6c
    public final Drawable getDrawable(String str) {
        z6c z6cVar = this.a;
        return z6cVar != null ? z6cVar.getDrawable(str) : d7c.R0(str);
    }

    @Override // z6c
    public final int h(int i) {
        z6c z6cVar = this.a;
        return z6cVar != null ? z6cVar.h(i) : d7c.v0(null, i, false);
    }

    @Override // z6c
    public final int j(int i) {
        z6c z6cVar = this.a;
        return z6cVar != null ? z6cVar.j(i) : h(i);
    }

    public final void k(Drawable drawable, Drawable drawable2, Float f) {
        Bitmap bitmap;
        ap8 ap8Var;
        int i = d7c.Wc;
        int h = h(i);
        int h2 = h(d7c.Xc);
        if (drawable == null) {
            drawable = drawable2;
        }
        boolean z = drawable instanceof pu7;
        TextPaint textPaint = this.e;
        TextPaint textPaint2 = this.d;
        mqa mqaVar = this.c;
        if ((z || (drawable instanceof BitmapDrawable)) && ml6.e(32)) {
            if (z) {
                pu7 pu7Var = (pu7) drawable;
                bitmap = pu7Var.h;
                ap8Var = new ap8(pu7Var, (byte) 26);
            } else if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                ap8Var = null;
            } else {
                bitmap = null;
                ap8Var = null;
            }
            mqaVar.h(bitmap, ap8Var);
            textPaint2.setColor(-1);
            textPaint.setColor(-1);
            textPaint2.linkColor = -1;
            this.f.setColor(-1);
        } else {
            mqaVar.h(null, null);
            int i2 = d7c.Tc;
            textPaint2.setColor(h(i2));
            textPaint.setColor(h(i2));
            textPaint2.linkColor = h(d7c.Uc);
        }
        mqaVar.i(1).c.a(h);
        mqaVar.i(2).c.a(h2);
        if (mqaVar.a[0].g == null || !(this.b.indexOfKey(i) < 0 || z || (drawable instanceof BitmapDrawable))) {
            mqaVar.f(1, null, v28.d4);
            mqaVar.f(2, null, v28.d4);
        } else {
            ColorMatrix colorMatrix = new ColorMatrix();
            if (z) {
                if (((pu7) drawable).s >= 0.0f) {
                    colorMatrix.setSaturation(1.6f);
                    cn.p2(colorMatrix, a() ? 0.97f : 0.92f);
                    cn.h(colorMatrix, a() ? 0.12f : -0.06f);
                } else {
                    colorMatrix.setSaturation(1.1f);
                    cn.p2(colorMatrix, a() ? 0.4f : 0.8f);
                    cn.h(colorMatrix, a() ? 0.08f : -0.06f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                cn.p2(colorMatrix, a() ? 0.9f : 0.84f);
                cn.h(colorMatrix, a() ? -0.04f : 0.06f);
            }
            if (z) {
                float f2 = ((pu7) drawable).s;
                if (f != null) {
                    f2 = f.floatValue();
                }
                if (f2 >= 0.0f) {
                    colorMatrix.setSaturation(1.8f);
                    cn.p2(colorMatrix, 0.97f);
                    cn.h(colorMatrix, 0.03f);
                } else {
                    colorMatrix.setSaturation(0.5f);
                    cn.p2(colorMatrix, 0.35f);
                    cn.h(colorMatrix, 0.03f);
                }
            } else {
                colorMatrix.setSaturation(1.6f);
                cn.p2(colorMatrix, 0.97f);
                cn.h(colorMatrix, 0.06f);
            }
            mqaVar.f(1, colorMatrix, v28.d4);
            ColorMatrix colorMatrix2 = new ColorMatrix(colorMatrix);
            cn.p2(colorMatrix2, 0.85f);
            mqaVar.f(2, colorMatrix2, v28.d4);
        }
        int i3 = g() ? 352321536 : 0;
        if (mqaVar.g != i3) {
            mqaVar.g = i3;
            mqaVar.j++;
        }
    }

    @Override // z6c
    public final void i(int i, int i2) {
    }
}
