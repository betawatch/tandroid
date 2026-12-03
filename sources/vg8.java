// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class vg8 implements ny2 {
    public final /* synthetic */ String a;
    public final /* synthetic */ pkc b;
    public final /* synthetic */ ms6 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ PhotoViewer n;

    public vg8(PhotoViewer photoViewer, String str, pkc pkcVar, ms6 ms6Var, boolean z, int i, int i2, boolean z2) {
        this.n = photoViewer;
        this.a = str;
        this.b = pkcVar;
        this.c = ms6Var;
        this.d = z;
        this.e = i;
        this.f = i2;
        this.h = z2;
    }

    @Override // ny2
    public final boolean A() {
        return false;
    }

    @Override // ny2
    public final boolean B(TLRPC.Document document) {
        return false;
    }

    @Override // ny2
    public final String D(boolean z) {
        return null;
    }

    @Override // ny2
    public final void E(CharSequence charSequence, String str, uy1 uy1Var) {
        PhotoViewer photoViewer = this.n;
        photoViewer.C7 = true;
        w();
        photoViewer.o5.p(this.a, this.b, str, charSequence, false, 0L, null, null, photoViewer.t0(), this.c.c, uy1Var, null);
    }

    @Override // ny2
    public final boolean H() {
        return false;
    }

    @Override // ny2
    public final dy5 J(ViewGroup viewGroup) {
        return null;
    }

    @Override // ny2
    public final boolean M() {
        return this.n.z7 != null;
    }

    @Override // ny2
    public final boolean R(TLRPC.Document document) {
        return false;
    }

    @Override // ny2
    public final void S(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.C7 = true;
        w();
        photoViewer.o5.p(this.a, this.b, str, null, true, 0L, null, null, photoViewer.t0(), this.c.c, null, null);
    }

    @Override // ny2
    public final Boolean T(TLRPC.Document document) {
        return null;
    }

    @Override // ny2
    public final boolean U() {
        return true;
    }

    @Override // ny2
    public final long a() {
        return this.n.D5;
    }

    @Override // ny2
    public final boolean b() {
        return false;
    }

    @Override // ny2
    public final boolean c() {
        return false;
    }

    @Override // ny2
    public final TLRPC.TL_messageMediaPoll d() {
        return null;
    }

    @Override // ny2
    public final boolean e(TLRPC.Document document) {
        return false;
    }

    @Override // ny2
    public final boolean f() {
        return false;
    }

    @Override // ny2
    public final TLRPC.PollAnswer g() {
        return null;
    }

    @Override // ny2
    public final boolean h() {
        return true;
    }

    @Override // ny2
    public final boolean i() {
        return false;
    }

    @Override // ny2
    public final boolean j(int i) {
        return false;
    }

    @Override // ny2
    public final void l(String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.C7 = true;
        w();
        photoViewer.o5.p(this.a, this.b, str, null, false, 0L, null, null, photoViewer.t0(), this.c.c, null, photoViewer.D7);
    }

    @Override // ny2
    public final boolean n() {
        return true;
    }

    @Override // ny2
    public final void s(TLRPC.StickerSet stickerSet, String str) {
        PhotoViewer photoViewer = this.n;
        photoViewer.C7 = true;
        w();
        photoViewer.o5.p(this.a, this.b, str, null, false, 0L, stickerSet, photoViewer.z7, photoViewer.t0(), this.c.c, null, null);
    }

    @Override // ny2
    public final boolean t() {
        hi8 hi8Var;
        TLRPC.Chat chat;
        PhotoViewer photoViewer = this.n;
        cw1 cw1Var = photoViewer.k4;
        if ((cw1Var == null || (chat = cw1Var.e) == null || oe2.t(chat)) && (hi8Var = photoViewer.d) != null) {
            return (hi8Var.Q() && photoViewer.k4 == null) ? false : true;
        }
        return false;
    }

    @Override // ny2
    public final void v(String str) {
        PhotoViewer photoViewer = this.n;
        hi8 hi8Var = photoViewer.d;
        if (hi8Var != null) {
            boolean Q = hi8Var.Q();
            ms6 ms6Var = this.c;
            if (Q) {
                if (photoViewer.k4 == null) {
                    return;
                }
                photoViewer.C7 = true;
                w();
                photoViewer.o5.p(this.a, this.b, str, null, false, photoViewer.k4.a(), null, null, photoViewer.t0(), ms6Var.c, null, null);
                return;
            }
            photoViewer.C7 = true;
            w();
            ms6Var.h = this.a;
            photoViewer.d.L(photoViewer.O4, this.b, this.d, this.e, this.f, this.h);
            es7.f(ygc.t0).m(es7.t3, Boolean.TRUE);
        }
    }

    public final void w() {
        py2 e = py2.e();
        ImageReceiver imageReceiver = e.A;
        ms6 ms6Var = this.c;
        if (ms6Var.c != null) {
            try {
                new File(ms6Var.c).delete();
            } catch (Exception e2) {
                ve4.g(e2, true);
            }
            ms6Var.c = null;
        }
        Bitmap createBitmap = Bitmap.createBitmap(512, 512, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(createBitmap);
        imageReceiver.setAlpha(1.0f);
        imageReceiver.i0(0.0f, 0.0f, createBitmap.getWidth(), createBitmap.getHeight());
        imageReceiver.h(canvas, null);
        if (e.C != null) {
            canvas.save();
            canvas.scale(createBitmap.getWidth() / e.C.getWidth(), createBitmap.getHeight() / e.C.getHeight());
            e.C.setAlpha(1.0f);
            Path path = new Path();
            path.rewind();
            RectF rectF = pl.P;
            rectF.set(0.0f, 0.0f, e.C.getWidth(), e.C.getHeight());
            path.addRoundRect(rectF, e.C.getWidth() / 8.0f, e.C.getHeight() / 8.0f, Path.Direction.CW);
            canvas.clipPath(path);
            e.C.draw(canvas);
            canvas.restore();
        }
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.n;
        TLRPC.PhotoSize W = dr5.W(createBitmap, photoViewer.e0(), 512.0f, 512.0f, 83);
        qe4.H(photoViewer.U);
        ms6Var.c = qe4.L(W, null, true, true).toString();
    }

    @Override // ny2
    public final u87 x() {
        return null;
    }

    @Override // ny2
    public final boolean y() {
        return this.n.D7 != null;
    }

    @Override // ny2
    public final void C(TLRPC.Document document) {
    }

    @Override // ny2
    public final void G(TLRPC.Document document) {
    }

    @Override // ny2
    public final void K(wca wcaVar) {
    }

    @Override // ny2
    public final void N() {
    }

    @Override // ny2
    public final void P() {
    }

    @Override // ny2
    public final void m(TLRPC.Document document) {
    }

    @Override // ny2
    public final void o(TLRPC.Document document) {
    }

    @Override // ny2
    public final void p() {
    }

    @Override // ny2
    public final void q() {
    }

    @Override // ny2
    public final void r(TLRPC.Document document) {
    }

    @Override // ny2
    public final void z(TLRPC.Document document) {
    }

    @Override // ny2
    public final void L(Object obj, Object obj2) {
    }

    @Override // ny2
    public final void Q(TLRPC.InputStickerSet inputStickerSet, boolean z) {
    }

    @Override // ny2
    public final void u(Object obj, Object obj2, boolean z, int i, int i2) {
    }

    @Override // ny2
    public final void k(TLRPC.Document document, String str, Object obj, boolean z, int i, int i2) {
    }
}
