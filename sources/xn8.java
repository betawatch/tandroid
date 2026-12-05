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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class xn8 extends Drawable implements ms3 {
    public final dn0 E;
    public final RadialProgress2 F;
    public e97 G;
    public final xp H;
    public String I;
    public final int J;
    public boolean K;
    public int L;
    public int M;
    public final un a;
    public final jd0 b;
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

    public xn8(int i, View view) {
        Paint paint = new Paint(1);
        this.x = paint;
        this.y = new Paint(1);
        this.H = new xp((byte) 11, false);
        this.e = i;
        this.d = view;
        this.E = new dn0(380L, view, j63.h);
        un unVar = new un(false, false, false);
        this.a = unVar;
        unVar.b = 21;
        unVar.w(pl.M(11.0f));
        unVar.setCallback(view);
        this.b = new jd0(i, view, pl.M(18.0f), pl.M(8.33f), pl.O(1.0f));
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.c = imageReceiver;
        imageReceiver.q0(pl.M(5.0f));
        paint.setColor(TLObject.FLAG_30);
        RadialProgress2 radialProgress2 = new RadialProgress2(view, null);
        this.F = radialProgress2;
        radialProgress2.setCircleRadius(pl.M(18.0f));
        radialProgress2.d = -1;
        this.J = os3.q(i).k();
    }

    public final void a(TLRPC.Photo photo, e97 e97Var) {
        TLRPC.PhotoSize x = ze4.x(photo.sizes, 40, false, null, false);
        TLRPC.PhotoSize x2 = ze4.x(photo.sizes, pl.M(36.0f), false, x, true);
        this.c.Z(lr5.f(x2, photo), "36_36", lr5.f(x, photo), "36_36_b", null, x2 != null ? x2.size : 0L, null, e97Var, 1);
    }

    public final void b(boolean z) {
        if (this.G.o4() || this.G.Z2()) {
            return;
        }
        if (TextUtils.isEmpty(this.I) || !ze4.H(this.e).U(this.I)) {
            f(this.w ? 0 : 4, z);
        } else {
            f(3, z);
        }
    }

    public final void c(Canvas canvas) {
        int w0;
        Rect bounds = getBounds();
        int M = pl.M(this.f ? 56.33f : 19.0f);
        if (this.E.e > 0.0f) {
            jb6 jb6Var = this.b.c.d;
            float f = jb6Var.c.a;
            int i = (int) jb6Var.f.a;
            int W1 = (bounds.right - M) - pl.W1(f, pl.M(2.0f), pl.M(4.0f) + i);
            if (f > 0.0f) {
                jd0 jd0Var = this.b;
                jd0Var.i = (int) (this.E.e * 255.0f);
                jd0Var.setBounds((bounds.right - M) - i, bounds.bottom - pl.M(31.33f), bounds.right - M, bounds.bottom);
                this.b.c(canvas);
            }
            int M2 = bounds.bottom - pl.M(21.33f);
            un unVar = this.a;
            unVar.C = (int) (this.E.e * 255.0f);
            unVar.setBounds(bounds.left, pl.M(15.0f) + M2, W1, M2 - pl.M(15.0f));
            this.a.draw(canvas);
        }
        if (this.h) {
            int M3 = pl.M(36.0f);
            Rect rect = pl.Q;
            rect.set(wx6.y(9.0f, bounds.right, M3), wx6.y(4.0f, bounds.bottom, M3), bounds.right - pl.M(9.0f), bounds.bottom - pl.M(4.0f));
            RectF rectF = pl.P;
            rectF.set(rect);
            this.F.a.set(rectF.left, rectF.top, rectF.right, rectF.bottom);
            this.c.j0(rect);
            if (!this.n || this.r) {
                this.c.h(canvas, null);
            }
            if (this.w || this.n) {
                if (!this.n || this.r) {
                    canvas.drawRoundRect(rectF, pl.M(5.0f), pl.M(5.0f), this.x);
                } else {
                    this.y.setColor(mo2.o(lvb.w0(null, this.G.P3() ? lvb.Wc : lvb.Vc, false), 16));
                    canvas.drawRoundRect(rectF, pl.M(5.0f), pl.M(5.0f), this.y);
                }
            }
            if (this.n) {
                Drawable drawable = this.s;
                if (drawable == null) {
                    drawable = a10.e(a.b, R.drawable.media_link_24);
                    this.s = drawable;
                }
                xp xpVar = this.H;
                if (this.r) {
                    w0 = -1;
                } else {
                    w0 = lvb.w0(null, this.G.P3() ? lvb.jc : lvb.ee, false);
                }
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                xpVar.getClass();
                PorterDuffColorFilter porterDuffColorFilter = (PorterDuffColorFilter) xpVar.c;
                if (porterDuffColorFilter == null || xpVar.b != w0 || ((PorterDuff.Mode) xpVar.d) != mode) {
                    porterDuffColorFilter = new PorterDuffColorFilter(w0, mode);
                    xpVar.c = porterDuffColorFilter;
                    xpVar.b = w0;
                    xpVar.d = mode;
                }
                drawable.setColorFilter(porterDuffColorFilter);
                et3.e(this.s, rectF.centerX(), rectF.centerY(), pl.M(24.0f), pl.M(24.0f), 17);
                this.s.draw(canvas);
            }
            b(true);
            if (this.K) {
                this.F.draw(canvas);
            }
        }
    }

    public final float d(float f) {
        jd0 jd0Var = this.b;
        float c = this.a.c() + jd0Var.c.d.f.a;
        float M = jd0Var.c.d.c.a * pl.M(4.0f);
        float f2 = this.E.e;
        return (f * f2) + (M * f2) + c;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        c(canvas);
    }

    public final float e() {
        return this.a.d + (this.L > 0 ? pl.M((r2 * 9.34f) + 8.66f) : 0);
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
    public final void g(e97 e97Var, TLRPC.MessageMedia messageMedia, e97 e97Var2, String str, boolean z) {
        ImageReceiver imageReceiver;
        boolean z2;
        boolean z3;
        TLRPC.GeoPoint geoPoint;
        this.G = e97Var;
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
                    a(photo, e97Var2);
                } else {
                    imageReceiver2.f();
                }
            } else {
                if (!(messageMedia instanceof TLRPC.TL_messageMediaPhoto)) {
                    if (messageMedia instanceof TLRPC.TL_messageMediaDocument) {
                        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) messageMedia;
                        TLRPC.Document document = tL_messageMediaDocument.document;
                        if (document != null) {
                            this.I = !TextUtils.isEmpty(str) ? str : e97.V0(messageMedia);
                            if (e97.K4(tL_messageMediaDocument.document)) {
                                TLRPC.PhotoSize x = ze4.x(document.thumbs, 40, false, null, false);
                                TLRPC.PhotoSize x2 = ze4.x(document.thumbs, pl.M(36.0f), false, x, true);
                                this.w = true;
                                this.K = true;
                                lr5 f = lr5.f(x2, document);
                                lr5 f2 = lr5.f(x, document);
                                imageReceiver = imageReceiver2;
                                imageReceiver.Z(f, "36_36", f2, "36_36_b", null, x2 != null ? x2.size : 0L, null, e97Var2, 1);
                            } else {
                                imageReceiver = imageReceiver2;
                                boolean z4 = e97.u4(document) || e97.N4(document);
                                boolean L2 = e97.L2(document, true);
                                if (z4 || L2) {
                                    imageReceiver.c0(lr5.b(document), "36_36", nr3.f(document, lvb.cd, 1.0f, null), document.size, z4 ? "webp" : null, e97Var2, 1);
                                }
                                z2 = false;
                            }
                        }
                    } else if (((messageMedia instanceof TLRPC.TL_messageMediaGeo) || (messageMedia instanceof TLRPC.TL_messageMediaVenue)) && (geoPoint = messageMedia.geo) != null) {
                        int min = Math.min(2, (int) Math.ceil(pl.p));
                        int i = q5d.i;
                        lr5 p = lr5.p(q5d.a(geoPoint.lat, geoPoint._long, geoPoint.access_hash, 36, 36, 13, min));
                        imageReceiver = imageReceiver2;
                        imageReceiver.a0(p, null, null, null, null, e97Var2, 0);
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
                        radialProgress2.setColors(0, 0, lvb.w0(null, lvb.ef, false), lvb.w0(null, lvb.ff, false));
                    } else {
                        int i2 = lvb.cf;
                        int w0 = lvb.w0(null, i2, false);
                        int i3 = lvb.df;
                        int w02 = lvb.w0(null, i3, false);
                        int i4 = lvb.ef;
                        int w03 = lvb.w0(null, i4, false);
                        int i5 = lvb.ff;
                        radialProgress2.setColors(w0, w02, w03, lvb.w0(null, i5, false));
                        radialProgress2.g(i2, i3, i4, i5);
                    }
                    if (!TextUtils.equals(str2, this.I)) {
                        boolean isEmpty = TextUtils.isEmpty(str2);
                        int i6 = this.e;
                        if (!isEmpty) {
                            os3.q(i6).v(this);
                        }
                        if (!TextUtils.isEmpty(this.I)) {
                            os3.q(i6).a(this.I, null, this);
                        }
                    }
                    b(z);
                }
                TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = (TLRPC.TL_messageMediaPhoto) messageMedia;
                this.K = true;
                this.I = !TextUtils.isEmpty(str) ? str : e97.V0(messageMedia);
                a(tL_messageMediaPhoto.photo, e97Var2);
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

    @Override // ms3
    public final int getObserverTag() {
        return this.J;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    public final void h(ArrayList arrayList, boolean z) {
        this.L = arrayList != null ? arrayList.size() : 0;
        this.b.d(arrayList, z);
    }

    @Override // ms3
    public final void i(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.F.o(true, min);
        f(min < 1.0f ? 3 : this.w ? 0 : 4, true);
        this.d.invalidate();
    }

    public final void j(int i, boolean z) {
        this.a.t(i > 0 ? ag6.S(null, i) : null, z, true);
    }

    public final void k(int i) {
        this.a.u(i);
    }

    @Override // ms3
    public final void m(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.F.o(true, min);
        f(min < 1.0f ? 3 : this.w ? 0 : 4, true);
        this.d.invalidate();
    }

    @Override // ms3
    public final void C(boolean z) {
    }

    @Override // ms3
    public final void O(String str) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
