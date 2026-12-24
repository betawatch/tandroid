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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class xr8 extends Drawable implements mt3 {
    public final mn0 E;
    public final RadialProgress2 F;
    public fc7 G;
    public final kq H;
    public String I;
    public final int J;
    public boolean K;
    public int L;
    public int M;
    public final io a;
    public final ud0 b;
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

    public xr8(int i, View view) {
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Paint(1);
        this.H = new kq((byte) 12, false);
        this.e = i;
        this.d = view;
        this.E = new mn0(380L, view, a73.h);
        io ioVar = new io(false, false, false);
        this.a = ioVar;
        ioVar.b = 21;
        ioVar.w(bm.M(11.0f));
        ioVar.setCallback(view);
        this.b = new ud0(i, view, bm.M(18.0f), bm.M(8.33f), bm.O(1.0f));
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.c = imageReceiver;
        imageReceiver.o0(bm.M(5.0f));
        paint.setColor(TLObject.FLAG_30);
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        this.F = radialProgress2;
        radialProgress2.setCircleRadius(bm.M(18.0f));
        radialProgress2.d = -1;
        this.J = ot3.q(i).k();
    }

    public final void a(TLRPC.Photo photo, Object obj) {
        TLRPC.PhotoSize y = uf4.y(photo.sizes, 40, false, null, false);
        TLRPC.PhotoSize y2 = uf4.y(photo.sizes, bm.M(36.0f), false, y, true);
        this.c.X(gu5.f(y2, photo), "36_36", gu5.f(y, photo), "36_36_b", null, y2 != null ? y2.size : 0L, null, obj, 1);
    }

    public final void b(boolean z) {
        if (this.G.x4() || this.G.i3()) {
            return;
        }
        if (TextUtils.isEmpty(this.I) || !uf4.I(this.e).V(this.I)) {
            f(this.w ? 0 : 4, z);
        } else {
            f(3, z);
        }
    }

    public final void c(Canvas canvas) {
        int v0;
        Rect bounds = getBounds();
        int M = bm.M(this.f ? 56.33f : 19.0f);
        if (this.E.e > 0.0f) {
            fe6 fe6Var = this.b.c.d;
            float f = fe6Var.c.a;
            int i = (int) fe6Var.f.a;
            int Y1 = (bounds.right - M) - bm.Y1(f, bm.M(2.0f), bm.M(4.0f) + i);
            if (f > 0.0f) {
                ud0 ud0Var = this.b;
                ud0Var.i = (int) (this.E.e * 255.0f);
                ud0Var.setBounds((bounds.right - M) - i, bounds.bottom - bm.M(31.33f), bounds.right - M, bounds.bottom);
                this.b.c(canvas);
            }
            int M2 = bounds.bottom - bm.M(21.33f);
            io ioVar = this.a;
            ioVar.C = (int) (this.E.e * 255.0f);
            ioVar.setBounds(bounds.left, bm.M(15.0f) + M2, Y1, M2 - bm.M(15.0f));
            this.a.draw(canvas);
        }
        if (this.h) {
            int M3 = bm.M(36.0f);
            Rect rect = bm.Q;
            rect.set(j47.x(9.0f, bounds.right, M3), j47.x(4.0f, bounds.bottom, M3), bounds.right - bm.M(9.0f), bounds.bottom - bm.M(4.0f));
            RectF rectF = bm.P;
            rectF.set(rect);
            this.F.a.set(rectF.left, rectF.top, rectF.right, rectF.bottom);
            this.c.h0(rect);
            if (!this.n || this.r) {
                this.c.g(canvas);
            }
            if (this.w || this.n) {
                if (!this.n || this.r) {
                    canvas.drawRoundRect(rectF, bm.M(5.0f), bm.M(5.0f), this.x);
                } else {
                    this.y.setColor(fp2.p(p0c.v0(null, this.G.Y3() ? p0c.Qc : p0c.Pc, false), 16));
                    canvas.drawRoundRect(rectF, bm.M(5.0f), bm.M(5.0f), this.y);
                }
            }
            if (this.n) {
                Drawable drawable = this.s;
                if (drawable == null) {
                    drawable = o40.e(a.b, R.drawable.media_link_24);
                    this.s = drawable;
                }
                kq kqVar = this.H;
                if (this.r) {
                    v0 = -1;
                } else {
                    v0 = p0c.v0(null, this.G.Y3() ? p0c.dc : p0c.Yd, false);
                }
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                kqVar.getClass();
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) kqVar.c;
                if (porterDuffColorFilter == null || kqVar.b != v0 || ((PorterDuff.Mode) kqVar.d) != mode) {
                    porterDuffColorFilter = new PorterDuffColorFilter(v0, mode);
                    kqVar.c = porterDuffColorFilter;
                    kqVar.b = v0;
                    kqVar.d = mode;
                }
                drawable.setColorFilter(porterDuffColorFilter);
                eu3.e(this.s, rectF.centerX(), rectF.centerY(), bm.M(24.0f), bm.M(24.0f), 17);
                this.s.draw(canvas);
            }
            b(true);
            if (this.K) {
                this.F.draw(canvas);
            }
        }
    }

    public final float d(float f) {
        ud0 ud0Var = this.b;
        float c = this.a.c() + ud0Var.c.d.f.a;
        float M = ud0Var.c.d.c.a * bm.M(4.0f);
        float f2 = this.E.e;
        return (f * f2) + (M * f2) + c;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        c(canvas);
    }

    public final float e() {
        return this.a.d + (this.L > 0 ? bm.M((r2 * 9.34f) + 8.66f) : 0);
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
    public final void g(fc7 fc7Var, TLRPC.MessageMedia messageMedia, Object obj, String str, boolean z) {
        ImageReceiver imageReceiver;
        boolean z2;
        boolean z3;
        TLRPC.GeoPoint geoPoint;
        this.G = fc7Var;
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
                    a(photo, obj);
                } else {
                    imageReceiver2.f();
                }
            } else {
                if (!(messageMedia instanceof TLRPC.TL_messageMediaPhoto)) {
                    if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) messageMedia;
                        TLRPC.Document document = tL_messageMediaDocument.document;
                        if (document != null) {
                            this.I = !TextUtils.isEmpty(str) ? str : fc7.Y0(messageMedia);
                            if (fc7.U4(tL_messageMediaDocument.document)) {
                                TLRPC.PhotoSize y = uf4.y(document.thumbs, 40, false, null, false);
                                TLRPC.PhotoSize y2 = uf4.y(document.thumbs, bm.M(36.0f), false, y, true);
                                this.w = true;
                                this.K = true;
                                gu5 f = gu5.f(y2, document);
                                gu5 f2 = gu5.f(y, document);
                                imageReceiver = imageReceiver2;
                                imageReceiver.X(f, "36_36", f2, "36_36_b", null, y2 != null ? y2.size : 0L, null, obj, 1);
                            } else {
                                imageReceiver = imageReceiver2;
                                boolean z4 = fc7.D4(document) || fc7.X4(document);
                                boolean Q2 = fc7.Q2(document, true);
                                if (z4 || Q2) {
                                    imageReceiver.a0(gu5.b(document), "36_36", os3.f(document, p0c.Wc, 1.0f, null), document.size, z4 ? "webp" : null, obj, 1);
                                }
                                z2 = false;
                            }
                        }
                    } else if (((messageMedia instanceof TLRPC.TL_messageMediaGeo) || (messageMedia instanceof TLRPC.TL_messageMediaVenue)) && (geoPoint = messageMedia.geo) != null) {
                        int min = Math.min(2, (int) Math.ceil(bm.p));
                        int i = vbd.i;
                        gu5 p = gu5.p(vbd.a(geoPoint.lat, geoPoint._long, geoPoint.access_hash, 36, 36, 13, min));
                        imageReceiver = imageReceiver2;
                        imageReceiver.Y(p, null, null, null, null, obj, 0);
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
                        radialProgress2.setColors(0, 0, p0c.v0(null, p0c.Ye, false), p0c.v0(null, p0c.Ze, false));
                    } else {
                        int i2 = p0c.We;
                        int v0 = p0c.v0(null, i2, false);
                        int i3 = p0c.Xe;
                        int v02 = p0c.v0(null, i3, false);
                        int i4 = p0c.Ye;
                        int v03 = p0c.v0(null, i4, false);
                        int i5 = p0c.Ze;
                        radialProgress2.setColors(v0, v02, v03, p0c.v0(null, i5, false));
                        radialProgress2.f(i2, i3, i4, i5);
                    }
                    if (!TextUtils.equals(str2, this.I)) {
                        boolean isEmpty = TextUtils.isEmpty(str2);
                        int i6 = this.e;
                        if (!isEmpty) {
                            ot3.q(i6).v(this);
                        }
                        if (!TextUtils.isEmpty(this.I)) {
                            ot3.q(i6).a(this.I, null, this);
                        }
                    }
                    b(z);
                }
                TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = (TLRPC.TL_messageMediaPhoto) messageMedia;
                this.K = true;
                this.I = !TextUtils.isEmpty(str) ? str : fc7.Y0(messageMedia);
                a(tL_messageMediaPhoto.photo, obj);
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

    @Override // mt3
    public final int getObserverTag() {
        return this.J;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // mt3
    public final void h(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.F.n(true, min);
        f(min < 1.0f ? 3 : this.w ? 0 : 4, true);
        this.d.invalidate();
    }

    public final void i(ArrayList arrayList, boolean z) {
        this.L = arrayList != null ? arrayList.size() : 0;
        this.b.d(arrayList, z);
    }

    public final void j(int i, boolean z) {
        this.a.t(i > 0 ? wi6.S(null, i) : null, z, true);
    }

    public final void k(int i) {
        this.a.u(i);
    }

    @Override // mt3
    public final void m(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.F.n(true, min);
        f(min < 1.0f ? 3 : this.w ? 0 : 4, true);
        this.d.invalidate();
    }

    @Override // mt3
    public final void C(boolean z) {
    }

    @Override // mt3
    public final void N(String str) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
