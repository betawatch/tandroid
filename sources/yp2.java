// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.view.TextureView;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class yp2 {
    public int a;
    public final io b;
    public final ImageReceiver c;
    public xp2 d;
    public TextureView e;
    public boolean f;
    public op2 h;
    public boolean m;
    public crb n;
    public ValueAnimator o;
    public final /* synthetic */ zp2 p;
    public volatile long g = -1;
    public boolean i = false;
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public float l = 1.0f;

    public yp2(zp2 zp2Var) {
        this.p = zp2Var;
        this.b = new io(zp2Var, 0L, 1200L, k93.g);
        this.c = new ImageReceiver(zp2Var);
    }

    public final void a(crb crbVar) {
        float f;
        xp2 xp2Var = this.d;
        if (xp2Var != null) {
            xp2Var.pause();
            this.d.release(null);
            this.d = null;
        }
        TextureView textureView = this.e;
        if (textureView != null) {
            cn.F2(textureView);
            this.e = null;
        }
        byte b = 0;
        this.f = false;
        this.n = crbVar;
        StringBuilder sb = new StringBuilder();
        Point point = cn.q;
        sb.append((int) Math.ceil(point.x / cn.p));
        sb.append("_");
        sb.append((int) Math.ceil(point.y / cn.p));
        String k = y50.k(sb, (crbVar == null || !crbVar.K) ? "" : "_g", "_exif");
        crb crbVar2 = this.n;
        zp2 zp2Var = this.p;
        ImageReceiver imageReceiver = this.c;
        if (crbVar2 == null) {
            imageReceiver.f();
        } else if (crbVar2.K) {
            Bitmap bitmap = crbVar2.M0;
            if (bitmap != null) {
                imageReceiver.e0(bitmap);
            } else {
                Bitmap bitmap2 = crbVar2.b1;
                if (bitmap2 != null) {
                    imageReceiver.e0(bitmap2);
                } else {
                    String str = crbVar2.N;
                    if (str != null) {
                        imageReceiver.d0(str, k, null, null, 0L);
                    } else {
                        imageReceiver.f();
                    }
                }
            }
            TextureView textureView2 = new TextureView(zp2Var.getContext());
            this.e = textureView2;
            zp2Var.addView(textureView2);
            xp2 xp2Var2 = new xp2(this, b);
            this.d = xp2Var2;
            xp2Var2.allowMultipleInstances(true);
            this.d.with(this.e);
            this.d.preparePlayer(Uri.fromFile(this.n.L), false, 1.0f);
            xp2 xp2Var3 = this.d;
            if (!zp2Var.z0) {
                crb crbVar3 = this.n;
                if (!crbVar3.Y && zp2Var.r0) {
                    f = crbVar3.P;
                    xp2Var3.setVolume(f);
                    if (zp2Var.r0 || zp2Var.u0) {
                        this.d.play();
                    } else {
                        this.d.pause();
                    }
                }
            }
            f = 0.0f;
            xp2Var3.setVolume(f);
            if (zp2Var.r0) {
            }
            this.d.play();
        } else {
            imageReceiver.d0(crbVar2.L.getAbsolutePath(), k, null, null, 0L);
        }
        zp2Var.invalidate();
    }

    public final void b(op2 op2Var, boolean z) {
        op2 op2Var2 = this.h;
        if (op2Var != null) {
            this.h = op2Var;
        }
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o = null;
        }
        RectF rectF = this.k;
        zp2 zp2Var = this.p;
        if (z) {
            boolean z2 = this.i;
            RectF rectF2 = this.j;
            if (z2) {
                cn.Z1(this.l, rectF2, rectF, rectF2);
            } else {
                zp2Var.k(rectF2, op2Var);
            }
            if (op2Var == null) {
                zp2Var.k(rectF, op2Var2);
            } else {
                zp2Var.j(rectF, op2Var);
            }
            this.l = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.o = ofFloat;
            ofFloat.addUpdateListener(new xg0(this, (byte) 2));
            this.o.addListener(new xi2((Object) this, (byte) 4));
            this.o.setInterpolator(k93.h);
            this.o.setDuration(360L);
            this.o.start();
        } else {
            zp2Var.j(rectF, op2Var);
            this.l = 1.0f;
        }
        zp2Var.invalidate();
        this.i = true;
    }
}
