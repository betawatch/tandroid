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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class vna extends Drawable implements jz, tw7 {
    public final Paint a;
    public final Paint b;
    public final ImageReceiver c;
    public final ImageReceiver d;
    public int e;
    public final qm[] f;
    public final dxb h;
    public final RectF n;
    public final boolean r;
    public final gn s;
    public boolean w;
    public boolean x;
    public fd9 y;

    public vna(TLRPC.User user, TLRPC.Document document) {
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
        this.s = new gn(new una(this, (byte) 1), 320L, a73.h, 0);
        this.r = true;
        int i = p0c.X5;
        paint.setColor(p0c.v0(null, i, false));
        paint2.setColor(p0c.v0(null, i, false));
        paint2.setShadowLayer(bm.M(2.33f), 0.0f, bm.M(2.0f), p0c.p1(0.18f, -16777216));
        ad0 ad0Var = new ad0((k0c) null);
        ad0Var.q(user);
        imageReceiver.S(user, ad0Var, null);
        imageReceiver.o0(bm.M(16.0f));
        imageReceiver2.X(gu5.b(document), "120_120", gu5.c(uf4.y(document.thumbs, xw7.E1, false, null, false), document), "120_120", os3.d(document.thumbs, p0c.U6, 0.35f, false), 0L, null, null, 0);
        this.h = new dxb(moc.r(user), 14.0f, null);
    }

    @Override // jz
    public final void a(fd9 fd9Var) {
        this.y = fd9Var;
        this.d.n0(fd9Var);
        this.c.n0(fd9Var);
    }

    @Override // jz
    public final void b(ImageReceiver imageReceiver) {
        this.x = false;
        this.c.J();
        this.d.J();
        xw7.f(znc.t0).n(this, xw7.E1);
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
        this.c.H();
        this.d.H();
        xw7.f(znc.t0).b(this, xw7.E1);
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
        TLRPC.TL_messages_stickerSet o0 = uz6.e0(znc.t0).o0(new TLRPC.TL_inputStickerSetEmojiDefaultStatuses(), false);
        if (o0 == null || o0.documents.isEmpty()) {
            this.w = true;
            return;
        }
        TLRPC.Document document = o0.documents.get((int) Math.floor(Math.random() * o0.documents.size()));
        int i = 1 - this.e;
        this.e = i;
        qm[] qmVarArr = this.f;
        qm qmVar2 = qmVarArr[i];
        if (qmVar2 != null) {
            qmVar2.o(this.y);
        }
        qmVarArr[this.e] = qm.l(znc.t0, 9, document);
        qmVarArr[this.e].setColorFilter(new PorterDuffColorFilter(p0c.v0(null, p0c.xi, false), PorterDuff.Mode.SRC_IN));
        if (this.x && (qmVar = qmVarArr[this.e]) != null) {
            qmVar.b(this.y);
        }
        bm.h3(new una(this, (byte) 0), 2500L);
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == xw7.D0 && this.w && this.x) {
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
        int v0 = p0c.v0(null, p0c.X5, false);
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
        imageReceiver.g0(f6, f7, M3, M4);
        imageReceiver.g(canvas);
        this.h.c(bm.M(36.0f) + rectF.left, rectF.centerY(), 1.0f, p0c.v0(null, p0c.A6, false), canvas);
        if (z) {
            float M5 = rectF.right - bm.M(22.66f);
            canvas.drawCircle(M5, rectF.centerY(), bm.M(24.0f), paint2);
            float centerY = rectF.centerY() - bm.M(16.0f);
            float M6 = bm.M(32.0f);
            float M7 = bm.M(32.0f);
            ImageReceiver imageReceiver2 = this.d;
            imageReceiver2.g0(M5 - bm.M(16.0f), centerY, M6, M7);
            imageReceiver2.g(canvas);
            return;
        }
        float f8 = this.s.f(false, this.e);
        canvas.save();
        canvas.translate((int) (rectF.right - bm.M(30.66f)), (int) (rectF.centerY() - bm.M(12.0f)));
        qm[] qmVarArr = this.f;
        if (f8 >= 1.0f || (qmVar2 = qmVarArr[0]) == null) {
            f = 24.0f;
            f2 = 1.0f;
            f3 = 12.0f;
            f4 = 255.0f;
        } else {
            canvas.save();
            f = 24.0f;
            canvas.translate(0.0f, (this.e == 0 ? -1 : 1) * bm.M(9.0f) * f8);
            float f9 = 1.0f - f8;
            f2 = 1.0f;
            float f10 = (f9 * 0.4f) + 0.6f;
            f3 = 12.0f;
            f4 = 255.0f;
            canvas.scale(f10, f10, bm.M(12.0f), bm.M(12.0f));
            qmVar2.setBounds(0, 0, bm.M(24.0f), bm.M(24.0f));
            qmVar2.setAlpha((int) (f9 * 255.0f));
            qmVar2.draw(canvas);
            canvas.restore();
        }
        if (f8 > 0.0f && (qmVar = qmVarArr[1]) != null) {
            canvas.save();
            canvas.translate(0.0f, (f2 - f8) * bm.M(9.0f) * (this.e != 1 ? 1 : -1));
            float f11 = (0.4f * f8) + 0.6f;
            canvas.scale(f11, f11, bm.M(f3), bm.M(f3));
            qmVar.setBounds(0, 0, bm.M(f), bm.M(f));
            qmVar.setAlpha((int) (f8 * f4));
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

    public vna(TLRPC.User user) {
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
        this.s = new gn(new una(this, (byte) 1), 320L, a73.h, 0);
        this.r = false;
        int i = p0c.X5;
        paint.setColor(p0c.v0(null, i, false));
        paint2.setColor(p0c.v0(null, i, false));
        paint2.setShadowLayer(bm.M(2.33f), 0.0f, bm.M(2.0f), p0c.p1(0.18f, -16777216));
        ad0 ad0Var = new ad0((k0c) null);
        ad0Var.q(user);
        imageReceiver.S(user, ad0Var, null);
        imageReceiver.o0(bm.M(16.0f));
        d();
        this.h = new dxb(moc.r(user), 14.0f, null);
    }
}
