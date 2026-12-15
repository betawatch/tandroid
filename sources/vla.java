// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class vla extends Drawable implements jz, ov7 {
    public final Paint a;
    public final Paint b;
    public final ImageReceiver c;
    public final ImageReceiver d;
    public int e;
    public final qm[] f;
    public final vub h;
    public final RectF n;
    public final boolean r;
    public final gn s;
    public boolean w;
    public boolean x;
    public hb9 y;

    public vla(TLRPC.User user, TLRPC.Document document) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        ImageReceiver imageReceiver2 = new ImageReceiver(null);
        this.d = imageReceiver2;
        this.e = 1;
        this.f = new qm[2];
        this.n = new RectF();
        this.s = new gn(new ula(this, (byte) 1), 320L, f73.h, 0);
        this.r = true;
        int i = eyb.X5;
        paint.setColor(eyb.v0(null, i, false));
        paint2.setColor(eyb.v0(null, i, false));
        paint2.setShadowLayer(bm.M(2.33f), 0.0f, bm.M(2.0f), eyb.p1(0.18f, -16777216));
        ad0 ad0Var = new ad0((ayb) null);
        ad0Var.q(user);
        imageReceiver.U(user, ad0Var, null);
        imageReceiver.q0(bm.M(16.0f));
        imageReceiver2.Z(tt5.b(document), "120_120", tt5.c(xf4.x(document.thumbs, sv7.E1, false, null, false), document), "120_120", ls3.d(document.thumbs, eyb.U6, 0.35f, false), 0L, null, null, 0);
        this.h = new vub(tlc.r(user), 14.0f, null);
    }

    @Override // jz
    public final void a(hb9 hb9Var) {
        this.y = hb9Var;
        this.d.p0(hb9Var);
        this.c.p0(hb9Var);
    }

    @Override // jz
    public final void b(ImageReceiver imageReceiver) {
        this.x = false;
        this.c.K();
        this.d.K();
        sv7.f(glc.t0).n(this, sv7.E1);
        qm[] qmVarArr = this.f;
        qm qmVar = qmVarArr[0];
        if (qmVar != null) {
            qmVar.o(this.y);
        }
        qm qmVar2 = qmVarArr[1];
        if (qmVar2 != null) {
            qmVar2.o(this.y);
        }
    }

    @Override // jz
    public final void c(ImageReceiver imageReceiver) {
        this.x = true;
        this.c.I();
        this.d.I();
        sv7.f(glc.t0).b(this, sv7.E1);
        qm[] qmVarArr = this.f;
        qm qmVar = qmVarArr[0];
        if (qmVar != null) {
            qmVar.b(this.y);
        }
        qm qmVar2 = qmVarArr[1];
        if (qmVar2 != null) {
            qmVar2.b(this.y);
        }
    }

    public final void d() {
        qm qmVar;
        TLRPC.TL_messages_stickerSet n0 = qy6.d0(glc.t0).n0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        if (n0 == null || n0.documents.isEmpty()) {
            this.w = true;
            return;
        }
        TLRPC.Document document = n0.documents.get((int) Math.floor(Math.random() * n0.documents.size()));
        int i = 1 - this.e;
        this.e = i;
        qm[] qmVarArr = this.f;
        qm qmVar2 = qmVarArr[i];
        if (qmVar2 != null) {
            qmVar2.o(this.y);
        }
        qmVarArr[this.e] = qm.l(glc.t0, 9, document);
        qmVarArr[this.e].setColorFilter(new PorterDuffColorFilter(eyb.v0(null, eyb.xi, false), PorterDuff.Mode.SRC_IN));
        if (this.x && (qmVar = qmVarArr[this.e]) != null) {
            qmVar.b(this.y);
        }
        bm.g3(new ula(this, (byte) 0), 2500L);
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == sv7.D0 && this.w && this.x) {
            this.w = false;
            d();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float f;
        float f2;
        float f3;
        float f4;
        qm qmVar;
        qm qmVar2;
        Rect bounds = getBounds();
        int v0 = eyb.v0(null, eyb.X5, false);
        Paint paint = this.a;
        if (paint.getColor() != v0) {
            paint.setColor(v0);
        }
        Paint paint2 = this.b;
        if (paint2.getColor() != v0) {
            paint2.setColor(v0);
        }
        boolean z = this.r;
        float M = bm.M((z ? 48 : 28) + 38 + 6.66f) + this.h.c;
        float f5 = M / 2.0f;
        float M2 = bm.M(32.0f) / 2.0f;
        RectF rectF = this.n;
        rectF.set(bounds.centerX() - f5, bounds.centerY() - M2, bounds.centerX() + f5, bounds.centerY() + M2);
        canvas.drawRoundRect(rectF, M2, M2, paint);
        float f6 = rectF.left;
        float f7 = rectF.top;
        float M3 = bm.M(32.0f);
        float M4 = bm.M(32.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.i0(f6, f7, M3, M4);
        imageReceiver.h(canvas, null);
        this.h.c(bm.M(36.0f) + rectF.left, rectF.centerY(), 1.0f, eyb.v0(null, eyb.A6, false), canvas);
        if (z) {
            float M5 = rectF.right - bm.M(22.66f);
            canvas.drawCircle(M5, rectF.centerY(), bm.M(24.0f), paint2);
            float centerY = rectF.centerY() - bm.M(16.0f);
            float M6 = bm.M(32.0f);
            float M7 = bm.M(32.0f);
            ImageReceiver imageReceiver2 = this.d;
            imageReceiver2.i0(M5 - bm.M(16.0f), centerY, M6, M7);
            imageReceiver2.h(canvas, null);
            return;
        }
        float e = this.s.e(false, this.e);
        canvas.save();
        canvas.translate((int) (rectF.right - bm.M(30.66f)), (int) (rectF.centerY() - bm.M(12.0f)));
        qm[] qmVarArr = this.f;
        if (e >= 1.0f || (qmVar2 = qmVarArr[0]) == null) {
            f = 24.0f;
            f2 = 1.0f;
            f3 = 12.0f;
            f4 = 255.0f;
        } else {
            canvas.save();
            f = 24.0f;
            canvas.translate(0.0f, (this.e == 0 ? -1 : 1) * bm.M(9.0f) * e);
            float f8 = 1.0f - e;
            f2 = 1.0f;
            float f9 = (f8 * 0.4f) + 0.6f;
            f3 = 12.0f;
            f4 = 255.0f;
            canvas.scale(f9, f9, bm.M(12.0f), bm.M(12.0f));
            qmVar2.setBounds(0, 0, bm.M(24.0f), bm.M(24.0f));
            qmVar2.setAlpha((int) (f8 * 255.0f));
            qmVar2.draw(canvas);
            canvas.restore();
        }
        if (e > 0.0f && (qmVar = qmVarArr[1]) != null) {
            canvas.save();
            canvas.translate(0.0f, (f2 - e) * bm.M(9.0f) * (this.e != 1 ? 1 : -1));
            float f10 = (0.4f * e) + 0.6f;
            canvas.scale(f10, f10, bm.M(f3), bm.M(f3));
            qmVar.setBounds(0, 0, bm.M(f), bm.M(f));
            qmVar.setAlpha((int) (e * f4));
            qmVar.draw(canvas);
            canvas.restore();
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    public vla(TLRPC.User user) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        ImageReceiver imageReceiver = new ImageReceiver(null);
        this.c = imageReceiver;
        this.d = new ImageReceiver(null);
        this.e = 1;
        this.f = new qm[2];
        this.n = new RectF();
        this.s = new gn(new ula(this, (byte) 1), 320L, f73.h, 0);
        this.r = false;
        int i = eyb.X5;
        paint.setColor(eyb.v0(null, i, false));
        paint2.setColor(eyb.v0(null, i, false));
        paint2.setShadowLayer(bm.M(2.33f), 0.0f, bm.M(2.0f), eyb.p1(0.18f, -16777216));
        ad0 ad0Var = new ad0((ayb) null);
        ad0Var.q(user);
        imageReceiver.U(user, ad0Var, null);
        imageReceiver.q0(bm.M(16.0f));
        d();
        this.h = new vub(tlc.r(user), 14.0f, null);
    }
}
