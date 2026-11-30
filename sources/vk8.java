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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vk8 extends Drawable implements wq3 {
    public final fm0 E;
    public final RadialProgress2 F;
    public a77 G;
    public final kp H;
    public String I;
    public final int J;
    public boolean K;
    public int L;
    public int M;
    public final hn a;
    public final lc0 b;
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

    public vk8(int i, View view) {
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Paint(1);
        this.H = new kp((byte) 12, false);
        this.e = i;
        this.d = view;
        this.E = new fm0(380L, view, v43.h);
        hn hnVar = new hn(false, false, false);
        this.a = hnVar;
        hnVar.b = 21;
        hnVar.w(hl.M(11.0f));
        hnVar.setCallback(view);
        this.b = new lc0(i, view, hl.M(18.0f), hl.M(8.33f), hl.O(1.0f));
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.c = imageReceiver;
        imageReceiver.q0(hl.M(5.0f));
        paint.setColor(TLObject.FLAG_30);
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        this.F = radialProgress2;
        radialProgress2.setCircleRadius(hl.M(18.0f));
        radialProgress2.d = -1;
        this.J = yq3.q(i).k();
    }

    public final void a(TLRPC.Photo photo, a77 a77Var) {
        TLRPC.PhotoSize x = zc4.x(photo.sizes, 40, false, null, false);
        TLRPC.PhotoSize x2 = zc4.x(photo.sizes, hl.M(36.0f), false, x, true);
        this.c.Z(mp5.f(x2, photo), "36_36", mp5.f(x, photo), "36_36_b", null, x2 != null ? x2.size : 0L, null, a77Var, 1);
    }

    public final void b(boolean z) {
        if (this.G.n4() || this.G.Y2()) {
            return;
        }
        if (TextUtils.isEmpty(this.I) || !zc4.H(this.e).T(this.I)) {
            f(this.w ? 0 : 4, z);
        } else {
            f(3, z);
        }
    }

    public final void c(Canvas canvas) {
        int w0;
        Rect bounds = getBounds();
        int M = hl.M(this.f ? 56.33f : 19.0f);
        if (this.E.e > 0.0f) {
            g96 g96Var = this.b.c.d;
            float f = g96Var.c.a;
            int i = (int) g96Var.f.a;
            int V1 = (bounds.right - M) - hl.V1(f, hl.M(2.0f), hl.M(4.0f) + i);
            if (f > 0.0f) {
                lc0 lc0Var = this.b;
                lc0Var.i = (int) (this.E.e * 255.0f);
                lc0Var.setBounds((bounds.right - M) - i, bounds.bottom - hl.M(31.33f), bounds.right - M, bounds.bottom);
                this.b.c(canvas);
            }
            int M2 = bounds.bottom - hl.M(21.33f);
            hn hnVar = this.a;
            hnVar.C = (int) (this.E.e * 255.0f);
            hnVar.setBounds(bounds.left, hl.M(15.0f) + M2, V1, M2 - hl.M(15.0f));
            this.a.draw(canvas);
        }
        if (this.h) {
            int M3 = hl.M(36.0f);
            Rect rect = hl.Q;
            rect.set(uv6.y(9.0f, bounds.right, M3), uv6.y(4.0f, bounds.bottom, M3), bounds.right - hl.M(9.0f), bounds.bottom - hl.M(4.0f));
            RectF rectF = hl.P;
            rectF.set(rect);
            this.F.a.set(rectF.left, rectF.top, rectF.right, rectF.bottom);
            this.c.j0(rect);
            if (!this.n || this.r) {
                this.c.h(canvas, null);
            }
            if (this.w || this.n) {
                if (!this.n || this.r) {
                    canvas.drawRoundRect(rectF, hl.M(5.0f), hl.M(5.0f), this.x);
                } else {
                    this.y.setColor(fn2.o(xrb.w0(null, this.G.O3() ? xrb.Wc : xrb.Vc, false), 16));
                    canvas.drawRoundRect(rectF, hl.M(5.0f), hl.M(5.0f), this.y);
                }
            }
            if (this.n) {
                Drawable drawable = this.s;
                if (drawable == null) {
                    drawable = b00.e(a.b, R.drawable.media_link_24);
                    this.s = drawable;
                }
                kp kpVar = this.H;
                if (this.r) {
                    w0 = -1;
                } else {
                    w0 = xrb.w0(null, this.G.O3() ? xrb.jc : xrb.ee, false);
                }
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                kpVar.getClass();
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) kpVar.c;
                if (porterDuffColorFilter == null || kpVar.b != w0 || ((PorterDuff.Mode) kpVar.d) != mode) {
                    porterDuffColorFilter = new PorterDuffColorFilter(w0, mode);
                    kpVar.c = porterDuffColorFilter;
                    kpVar.b = w0;
                    kpVar.d = mode;
                }
                drawable.setColorFilter(porterDuffColorFilter);
                or3.e(this.s, rectF.centerX(), rectF.centerY(), hl.M(24.0f), hl.M(24.0f), 17);
                this.s.draw(canvas);
            }
            b(true);
            if (this.K) {
                this.F.draw(canvas);
            }
        }
    }

    public final float d(float f) {
        lc0 lc0Var = this.b;
        float c = this.a.c() + lc0Var.c.d.f.a;
        float M = lc0Var.c.d.c.a * hl.M(4.0f);
        float f2 = this.E.e;
        return (f * f2) + (M * f2) + c;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        c(canvas);
    }

    public final float e() {
        return this.a.d + (this.L > 0 ? hl.M((r2 * 9.34f) + 8.66f) : 0);
    }

    public final void f(int i, boolean z) {
        if (this.M != i) {
            this.M = i;
            this.F.setIcon(i, true, z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(a77 a77Var, TLRPC.MessageMedia messageMedia, a77 a77Var2, String str, boolean z) {
        ImageReceiver imageReceiver;
        boolean z2;
        boolean z3;
        TLRPC.GeoPoint geoPoint;
        this.G = a77Var;
        String str2 = this.I;
        this.K = false;
        this.I = null;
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
                    a(photo, a77Var2);
                } else {
                    imageReceiver2.f();
                }
            } else {
                if (!(messageMedia instanceof TLRPC.TL_messageMediaPhoto)) {
                    if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) messageMedia;
                        TLRPC.Document document = tL_messageMediaDocument.document;
                        if (document != null) {
                            this.I = !TextUtils.isEmpty(str) ? str : a77.U0(messageMedia);
                            if (a77.J4(tL_messageMediaDocument.document)) {
                                TLRPC.PhotoSize x = zc4.x(document.thumbs, 40, false, null, false);
                                TLRPC.PhotoSize x2 = zc4.x(document.thumbs, hl.M(36.0f), false, x, true);
                                this.w = true;
                                this.K = true;
                                mp5 f = mp5.f(x2, document);
                                mp5 f2 = mp5.f(x, document);
                                imageReceiver = imageReceiver2;
                                imageReceiver.Z(f, "36_36", f2, "36_36_b", null, x2 != null ? x2.size : 0L, null, a77Var2, 1);
                            } else {
                                imageReceiver = imageReceiver2;
                                boolean z4 = a77.t4(document) || a77.M4(document);
                                boolean K2 = a77.K2(document, true);
                                if (z4 || K2) {
                                    imageReceiver.c0(mp5.b(document), "36_36", yp3.f(document, xrb.cd, 1.0f, null), document.size, z4 ? "webp" : null, a77Var2, 1);
                                }
                                z2 = false;
                            }
                        }
                    } else if (((messageMedia instanceof TLRPC.TL_messageMediaGeo) || (messageMedia instanceof TLRPC.TL_messageMediaVenue)) && (geoPoint = messageMedia.geo) != null) {
                        int min = Math.min(2, (int) Math.ceil(hl.p));
                        int i = y1d.i;
                        mp5 p = mp5.p(y1d.a(geoPoint.lat, geoPoint._long, geoPoint.access_hash, 36, 36, 13, min));
                        imageReceiver = imageReceiver2;
                        imageReceiver.a0(p, null, null, null, null, a77Var2, 0);
                    } else {
                        imageReceiver = imageReceiver2;
                        z2 = false;
                    }
                    this.h = z2;
                    if (!z2) {
                        imageReceiver.f();
                    }
                    z3 = this.w;
                    RadialProgress2 radialProgress2 = this.F;
                    if (z3) {
                        radialProgress2.setColors(0, 0, xrb.w0(null, xrb.ef, false), xrb.w0(null, xrb.ff, false));
                    } else {
                        int i2 = xrb.cf;
                        int w0 = xrb.w0(null, i2, false);
                        int i3 = xrb.df;
                        int w02 = xrb.w0(null, i3, false);
                        int i4 = xrb.ef;
                        int w03 = xrb.w0(null, i4, false);
                        int i5 = xrb.ff;
                        radialProgress2.setColors(w0, w02, w03, xrb.w0(null, i5, false));
                        radialProgress2.g(i2, i3, i4, i5);
                    }
                    if (!TextUtils.equals(str2, this.I)) {
                        boolean isEmpty = TextUtils.isEmpty(str2);
                        int i6 = this.e;
                        if (!isEmpty) {
                            yq3.q(i6).v(this);
                        }
                        if (!TextUtils.isEmpty(this.I)) {
                            yq3.q(i6).a(this.I, null, this);
                        }
                    }
                    b(z);
                }
                TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = (TLRPC.TL_messageMediaPhoto) messageMedia;
                this.K = true;
                this.I = !TextUtils.isEmpty(str) ? str : a77.U0(messageMedia);
                a(tL_messageMediaPhoto.photo, a77Var2);
            }
            imageReceiver = imageReceiver2;
            this.h = z2;
            if (!z2) {
            }
            z3 = this.w;
            RadialProgress2 radialProgress22 = this.F;
            if (z3) {
            }
            if (!TextUtils.equals(str2, this.I)) {
            }
            b(z);
        }
        imageReceiver = imageReceiver2;
        z2 = false;
        this.h = z2;
        if (!z2) {
        }
        z3 = this.w;
        RadialProgress2 radialProgress222 = this.F;
        if (z3) {
        }
        if (!TextUtils.equals(str2, this.I)) {
        }
        b(z);
    }

    @Override // wq3
    public final int getObserverTag() {
        return this.J;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // wq3
    public final void h(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.F.o(true, min);
        f(min < 1.0f ? 3 : this.w ? 0 : 4, true);
        this.d.invalidate();
    }

    public final void i(ArrayList arrayList, boolean z) {
        this.L = arrayList != null ? arrayList.size() : 0;
        this.b.d(arrayList, z);
    }

    public final void j(int i, boolean z) {
        this.a.t(i > 0 ? xd6.S(null, i) : null, z, true);
    }

    public final void k(int i) {
        this.a.u(i);
    }

    @Override // wq3
    public final void l(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.F.o(true, min);
        f(min < 1.0f ? 3 : this.w ? 0 : 4, true);
        this.d.invalidate();
    }

    @Override // wq3
    public final void A(boolean z) {
    }

    @Override // wq3
    public final void M(String str) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
