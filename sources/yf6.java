// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class yf6 extends TextureView implements fz9, TextureView.SurfaceTextureListener {
    public final dd3 a;
    public volatile Surface b;
    public volatile boolean c;
    public int d;
    public int e;

    public yf6(Context context, dd3 dd3Var) {
        super(context);
        this.a = dd3Var;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    @Override // fz9
    public final void a(int i, int i2) {
        am.f3(new zt((Object) this, i, i2, (byte) 9));
    }

    @Override // fz9
    public final boolean b() {
        return this.c;
    }

    public final void c() {
        this.c = isAttachedToWindow() && getWindowVisibility() == 0 && isShown();
    }

    @Override // fz9
    public Surface getSurface() {
        return this.b;
    }

    public int getVideoHeight() {
        return this.e;
    }

    public int getVideoWidth() {
        return this.d;
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        c();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        c();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int defaultSize = View.getDefaultSize(ConnectionsManager.DEFAULT_DATACENTER_ID, i);
        int defaultSize2 = View.getDefaultSize(ConnectionsManager.DEFAULT_DATACENTER_ID, i2);
        int i4 = this.d;
        if (i4 <= 0 || (i3 = this.e) <= 0 || defaultSize <= 0 || defaultSize2 <= 0) {
            setMeasuredDimension(defaultSize, defaultSize2);
        } else {
            float f = i4 / i3;
            setMeasuredDimension(Math.min(defaultSize, Math.round(defaultSize2 * f)), Math.min(defaultSize2, Math.round(defaultSize / f)));
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        this.b = new Surface(surfaceTexture);
        ay9.I(this, null);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Surface surface = this.b;
        this.b = null;
        ay9.I(this, new wf6(surface, surfaceTexture, (byte) 2));
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        int i;
        sf6 sf6Var = (sf6) this.a.b;
        if (!sf6Var.y) {
            sf6Var.onFirstFrameRendered();
        }
        yf6 yf6Var = sf6Var.e;
        if (yf6Var != null && yf6Var.isAvailable() && ae6.e(512)) {
            int videoWidth = sf6Var.e.getVideoWidth();
            int videoHeight = sf6Var.e.getVideoHeight();
            if (videoWidth <= 0 || videoHeight <= 0) {
                return;
            }
            if (sf6Var.e.getMeasuredWidth() < sf6Var.getMeasuredWidth() || sf6Var.e.getMeasuredHeight() < sf6Var.getMeasuredHeight()) {
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - sf6Var.n >= 100) {
                    sf6Var.n = elapsedRealtime;
                    int i2 = 48;
                    if (videoWidth >= videoHeight) {
                        i = Math.max(1, Math.round((videoHeight * 48) / videoWidth));
                    } else {
                        i2 = Math.max(1, Math.round((videoWidth * 48) / videoHeight));
                        i = 48;
                    }
                    Bitmap bitmap = sf6Var.h;
                    if (bitmap == null || bitmap.getWidth() != i2 || sf6Var.h.getHeight() != i) {
                        sf6Var.h = Bitmap.createBitmap(i2, i, Bitmap.Config.ARGB_8888);
                    }
                    try {
                        sf6Var.e.getBitmap(sf6Var.h);
                        Utilities.stackBlurBitmap(sf6Var.h, 3);
                        k91 k91Var = sf6Var.f;
                        k91Var.c = sf6Var.h;
                        k91Var.invalidate();
                    } catch (Exception e) {
                        lf4.g(e, true);
                    }
                }
            }
        }
    }

    @Override // android.view.TextureView, android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        c();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        this.c = isAttachedToWindow() && i == 0 && isShown();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
    }
}
