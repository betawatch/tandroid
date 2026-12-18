// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yw8 extends Drawable implements zv3 {
    public final fo0 H;
    public final RadialProgress2 I;
    public ug7 J;
    public final lq K;
    public String L;
    public final int M;
    public boolean N;
    public int O;
    public int P;
    public final jo a;
    public final fe0 b;
    public final ImageReceiver c;
    public final View d;
    public final int e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public Drawable s;
    public boolean w;
    public final Paint x;
    public final Paint y;

    public yw8(int i, View view) {
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Paint(1);
        this.K = new lq((byte) 12, false);
        this.e = i;
        this.d = view;
        this.H = new fo0(380L, view, i83.h);
        jo joVar = new jo(false, false, false);
        this.a = joVar;
        joVar.b = 21;
        joVar.w(cm.M(11.0f));
        joVar.setCallback(view);
        this.b = new fe0(i, view, cm.M(18.0f), cm.M(8.33f), cm.O(1.0f));
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.c = imageReceiver;
        imageReceiver.p0(cm.M(5.0f));
        paint.setColor(TLObject.FLAG_30);
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        this.I = radialProgress2;
        radialProgress2.setCircleRadius(cm.M(18.0f));
        radialProgress2.d = -1;
        this.M = bw3.q(i).k();
    }

    public final void a(TLRPC.Photo photo, ug7 ug7Var) {
        TLRPC.PhotoSize x = kj4.x(photo.sizes, 40, false, null, false);
        TLRPC.PhotoSize x2 = kj4.x(photo.sizes, cm.M(36.0f), false, x, true);
        this.c.Y(qy5.f(x2, photo), "36_36", qy5.f(x, photo), "36_36_b", null, x2 != null ? x2.size : 0L, null, ug7Var, 1);
    }

    public final void b(boolean z) {
        if (this.J.s4() || this.J.d3()) {
            return;
        }
        if (TextUtils.isEmpty(this.L) || !kj4.H(this.e).U(this.L)) {
            f(this.w ? 0 : 4, z);
        } else {
            f(3, z);
        }
    }

    public final void c(Canvas canvas) {
        int v0;
        Rect bounds = getBounds();
        int M = cm.M(this.f ? 56.33f : 19.0f);
        if (this.H.e > 0.0f) {
            xi6 xi6Var = this.b.c.d;
            float f = xi6Var.c.a;
            int i = (int) xi6Var.f.a;
            int X1 = (bounds.right - M) - cm.X1(f, cm.M(2.0f), cm.M(4.0f) + i);
            if (f > 0.0f) {
                fe0 fe0Var = this.b;
                fe0Var.i = (int) (this.H.e * 255.0f);
                fe0Var.setBounds((bounds.right - M) - i, bounds.bottom - cm.M(31.33f), bounds.right - M, bounds.bottom);
                this.b.c(canvas);
            }
            int M2 = bounds.bottom - cm.M(21.33f);
            jo joVar = this.a;
            joVar.C = (int) (this.H.e * 255.0f);
            joVar.setBounds(bounds.left, cm.M(15.0f) + M2, X1, M2 - cm.M(15.0f));
            this.a.draw(canvas);
        }
        if (this.h) {
            int M3 = cm.M(36.0f);
            Rect rect = cm.Q;
            rect.set(ny6.y(9.0f, bounds.right, M3), ny6.y(4.0f, bounds.bottom, M3), bounds.right - cm.M(9.0f), bounds.bottom - cm.M(4.0f));
            RectF rectF = cm.P;
            rectF.set(rect);
            this.I.a.set(rectF.left, rectF.top, rectF.right, rectF.bottom);
            this.c.i0(rect);
            if (!this.n || this.r) {
                this.c.g(canvas);
            }
            if (this.w || this.n) {
                if (!this.n || this.r) {
                    canvas.drawRoundRect(rectF, cm.M(5.0f), cm.M(5.0f), this.x);
                } else {
                    this.y.setColor(lq2.o(j6c.v0(null, this.J.T3() ? j6c.Qc : j6c.Pc, false), 16));
                    canvas.drawRoundRect(rectF, cm.M(5.0f), cm.M(5.0f), this.y);
                }
            }
            if (this.n) {
                Drawable drawable = this.s;
                if (drawable == null) {
                    drawable = y40.e(a.b, R.drawable.media_link_24);
                    this.s = drawable;
                }
                lq lqVar = this.K;
                if (this.r) {
                    v0 = -1;
                } else {
                    v0 = j6c.v0(null, this.J.T3() ? j6c.dc : j6c.Yd, false);
                }
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                lqVar.getClass();
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) lqVar.c;
                if (porterDuffColorFilter == null || lqVar.b != v0 || ((PorterDuff.Mode) lqVar.d) != mode) {
                    porterDuffColorFilter = new PorterDuffColorFilter(v0, mode);
                    lqVar.c = porterDuffColorFilter;
                    lqVar.b = v0;
                    lqVar.d = mode;
                }
                drawable.setColorFilter(porterDuffColorFilter);
                rw3.e(this.s, rectF.centerX(), rectF.centerY(), cm.M(24.0f), cm.M(24.0f), 17);
                this.s.draw(canvas);
            }
            b(true);
            if (this.N) {
                this.I.draw(canvas);
            }
        }
    }

    public final float d(float f) {
        fe0 fe0Var = this.b;
        float c = this.a.c() + fe0Var.c.d.f.a;
        float M = fe0Var.c.d.c.a * cm.M(4.0f);
        float f2 = this.H.e;
        return (f * f2) + (M * f2) + c;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        c(canvas);
    }

    public final float e() {
        return this.a.d + (this.O > 0 ? cm.M((r2 * 9.34f) + 8.66f) : 0);
    }

    public final void f(int i, boolean z) {
        if (this.P != i) {
            this.P = i;
            this.I.setIcon(i, true, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(ug7 ug7Var, TLRPC.MessageMedia messageMedia, ug7 ug7Var2, String str, boolean z) {
        ImageReceiver imageReceiver;
        boolean z2;
        boolean z3;
        TLRPC.GeoPoint geoPoint;
        this.J = ug7Var;
        String str2 = this.L;
        this.N = false;
        this.L = null;
        ImageReceiver imageReceiver2 = this.c;
        if (messageMedia != null && !(messageMedia instanceof TLRPC.TL_messageMediaEmpty)) {
            this.r = false;
            this.n = false;
            this.w = false;
            z2 = true;
            if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                TLRPC.WebPage webPage = ((TLRPC.TL_messageMediaWebPage) messageMedia).webpage;
                this.n = true;
                TLRPC.Photo photo = webPage.photo;
                if (photo != null) {
                    this.r = true;
                    a(photo, ug7Var2);
                } else {
                    imageReceiver2.f();
                }
            } else {
                if (!(messageMedia instanceof TLRPC.TL_messageMediaPhoto)) {
                    if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) messageMedia;
                        TLRPC.Document document = tL_messageMediaDocument.document;
                        if (document != null) {
                            this.L = !TextUtils.isEmpty(str) ? str : ug7.V0(messageMedia);
                            if (ug7.P4(tL_messageMediaDocument.document)) {
                                TLRPC.PhotoSize x = kj4.x(document.thumbs, 40, false, null, false);
                                TLRPC.PhotoSize x2 = kj4.x(document.thumbs, cm.M(36.0f), false, x, true);
                                this.w = true;
                                this.N = true;
                                qy5 f = qy5.f(x2, document);
                                qy5 f2 = qy5.f(x, document);
                                imageReceiver = imageReceiver2;
                                imageReceiver.Y(f, "36_36", f2, "36_36_b", null, x2 != null ? x2.size : 0L, null, ug7Var2, 1);
                            } else {
                                imageReceiver = imageReceiver2;
                                boolean z4 = ug7.y4(document) || ug7.S4(document);
                                boolean P2 = ug7.P2(document, true);
                                if (z4 || P2) {
                                    imageReceiver.b0(qy5.b(document), "36_36", av3.f(document, j6c.Wc, 1.0f, null), document.size, z4 ? "webp" : null, ug7Var2, 1);
                                }
                                z2 = false;
                            }
                        }
                    } else if (((messageMedia instanceof TLRPC.TL_messageMediaGeo) || (messageMedia instanceof TLRPC.TL_messageMediaVenue)) && (geoPoint = messageMedia.geo) != null) {
                        int min = Math.min(2, (int) Math.ceil(cm.p));
                        int i = vid.i;
                        qy5 p = qy5.p(vid.a(geoPoint.lat, geoPoint._long, geoPoint.access_hash, 36, 36, 13, min));
                        imageReceiver = imageReceiver2;
                        imageReceiver.Z(p, null, null, null, null, ug7Var2, 0);
                    } else {
                        imageReceiver = imageReceiver2;
                        z2 = false;
                    }
                    this.h = z2;
                    if (!z2) {
                        imageReceiver.f();
                    }
                    z3 = this.w;
                    RadialProgress2 radialProgress2 = this.I;
                    if (z3) {
                        radialProgress2.setColors(0, 0, j6c.v0(null, j6c.Ye, false), j6c.v0(null, j6c.Ze, false));
                    } else {
                        int i2 = j6c.We;
                        int v0 = j6c.v0(null, i2, false);
                        int i3 = j6c.Xe;
                        int v02 = j6c.v0(null, i3, false);
                        int i4 = j6c.Ye;
                        int v03 = j6c.v0(null, i4, false);
                        int i5 = j6c.Ze;
                        radialProgress2.setColors(v0, v02, v03, j6c.v0(null, i5, false));
                        radialProgress2.f(i2, i3, i4, i5);
                    }
                    if (!TextUtils.equals(str2, this.L)) {
                        boolean isEmpty = TextUtils.isEmpty(str2);
                        int i6 = this.e;
                        if (!isEmpty) {
                            bw3.q(i6).v(this);
                        }
                        if (!TextUtils.isEmpty(this.L)) {
                            bw3.q(i6).a(this.L, null, this);
                        }
                    }
                    b(z);
                }
                TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = (TLRPC.TL_messageMediaPhoto) messageMedia;
                this.N = true;
                this.L = !TextUtils.isEmpty(str) ? str : ug7.V0(messageMedia);
                a(tL_messageMediaPhoto.photo, ug7Var2);
            }
            imageReceiver = imageReceiver2;
            this.h = z2;
            if (!z2) {
            }
            z3 = this.w;
            RadialProgress2 radialProgress22 = this.I;
            if (z3) {
            }
            if (!TextUtils.equals(str2, this.L)) {
            }
            b(z);
        }
        imageReceiver = imageReceiver2;
        z2 = false;
        this.h = z2;
        if (!z2) {
        }
        z3 = this.w;
        RadialProgress2 radialProgress222 = this.I;
        if (z3) {
        }
        if (!TextUtils.equals(str2, this.L)) {
        }
        b(z);
    }

    @Override // zv3
    public final int getObserverTag() {
        return this.M;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    public final void h(ArrayList arrayList, boolean z) {
        this.O = arrayList != null ? arrayList.size() : 0;
        this.b.d(arrayList, z);
    }

    @Override // zv3
    public final void i(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.I.n(true, min);
        f(min < 1.0f ? 3 : this.w ? 0 : 4, true);
        this.d.invalidate();
    }

    public final void j(int i, boolean z) {
        this.a.t(i > 0 ? on6.S(null, i) : null, z, true);
    }

    public final void k(int i) {
        this.a.u(i);
    }

    @Override // zv3
    public final void n(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.I.n(true, min);
        f(min < 1.0f ? 3 : this.w ? 0 : 4, true);
        this.d.invalidate();
    }

    @Override // zv3
    public final void F(boolean z) {
    }

    @Override // zv3
    public final void S(String str) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
