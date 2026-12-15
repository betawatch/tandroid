// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.view.TextureView;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class vn2 {
    public int a;
    public final gn b;
    public final ImageReceiver c;
    public un2 d;
    public TextureView e;
    public boolean f;
    public ln2 h;
    public boolean m;
    public iib n;
    public ValueAnimator o;
    public final /* synthetic */ wn2 p;
    public volatile long g = -1;
    public boolean i = false;
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public float l = 1.0f;

    public vn2(wn2 wn2Var) {
        this.p = wn2Var;
        this.b = new gn(wn2Var, 0L, 1200L, f73.g);
        this.c = new ImageReceiver(wn2Var);
    }

    public final void a(iib iibVar) {
        float f;
        un2 un2Var = this.d;
        if (un2Var != null) {
            un2Var.pause();
            this.d.release(null);
            this.d = null;
        }
        TextureView textureView = this.e;
        if (textureView != null) {
            bm.E2(textureView);
            this.e = null;
        }
        byte b = 0;
        this.f = false;
        this.n = iibVar;
        StringBuilder sb = new StringBuilder();
        Point point = bm.q;
        sb.append((int) Math.ceil(point.x / bm.p));
        sb.append("_");
        sb.append((int) Math.ceil(point.y / bm.p));
        String l = o40.l(sb, (iibVar == null || !iibVar.K) ? "" : "_g", "_exif");
        iib iibVar2 = this.n;
        wn2 wn2Var = this.p;
        ImageReceiver imageReceiver = this.c;
        if (iibVar2 == null) {
            imageReceiver.f();
        } else if (iibVar2.K) {
            Bitmap bitmap = iibVar2.M0;
            if (bitmap != null) {
                imageReceiver.f0(bitmap);
            } else {
                Bitmap bitmap2 = iibVar2.b1;
                if (bitmap2 != null) {
                    imageReceiver.f0(bitmap2);
                } else {
                    String str = iibVar2.N;
                    if (str != null) {
                        imageReceiver.e0(str, l, null, null, 0L);
                    } else {
                        imageReceiver.f();
                    }
                }
            }
            TextureView textureView2 = new TextureView(wn2Var.getContext());
            this.e = textureView2;
            wn2Var.addView(textureView2);
            un2 un2Var2 = new un2(this, b);
            this.d = un2Var2;
            un2Var2.allowMultipleInstances(true);
            this.d.with(this.e);
            this.d.preparePlayer(Uri.fromFile(this.n.L), false, 1.0f);
            un2 un2Var3 = this.d;
            if (!wn2Var.w0) {
                iib iibVar3 = this.n;
                if (!iibVar3.Y && wn2Var.o0) {
                    f = iibVar3.P;
                    un2Var3.setVolume(f);
                    if (wn2Var.o0 || wn2Var.r0) {
                        this.d.play();
                    } else {
                        this.d.pause();
                    }
                }
            }
            f = 0.0f;
            un2Var3.setVolume(f);
            if (wn2Var.o0) {
            }
            this.d.play();
        } else {
            imageReceiver.e0(iibVar2.L.getAbsolutePath(), l, null, null, 0L);
        }
        wn2Var.invalidate();
    }

    public final void b(ln2 ln2Var, boolean z) {
        ln2 ln2Var2 = this.h;
        if (ln2Var != null) {
            this.h = ln2Var;
        }
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o = null;
        }
        byte b = 1;
        RectF rectF = this.k;
        wn2 wn2Var = this.p;
        if (z) {
            boolean z2 = this.i;
            RectF rectF2 = this.j;
            if (z2) {
                bm.Y1(this.l, rectF2, rectF, rectF2);
            } else {
                wn2Var.k(rectF2, ln2Var);
            }
            if (ln2Var == null) {
                wn2Var.k(rectF, ln2Var2);
            } else {
                wn2Var.j(rectF, ln2Var);
            }
            this.l = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.o = ofFloat;
            ofFloat.addUpdateListener(new lf0(this, (byte) 3));
            this.o.addListener(new zi2(this, b));
            this.o.setInterpolator(f73.h);
            this.o.setDuration(360L);
            this.o.start();
        } else {
            wn2Var.j(rectF, ln2Var);
            this.l = 1.0f;
        }
        wn2Var.invalidate();
        this.i = true;
    }
}
