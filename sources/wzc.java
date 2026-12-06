// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class wzc extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final tzc[] y = new tzc[3];
    public final tzc a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public vzc e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public wzc(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        tzc[] tzcVarArr = y;
        if (tzcVarArr[i] == null) {
            tzcVarArr[i] = new tzc(context.getApplicationContext(), i);
        }
        tzc tzcVar = tzcVarArr[i];
        this.a = tzcVar;
        tzcVar.getClass();
        this.d = (short) 378;
        setOpaque(false);
        setSurfaceTextureListener(this);
    }

    public abstract void a();

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        if (!this.f || this.h) {
            return;
        }
        this.c.run();
        if (this.e != null) {
            boolean z = isShown() && getWindowVisibility() == 0 && getGlobalVisibleRect(this.b);
            this.e.e = z ? new uzc(this.r, this.s, this.w, this.x) : null;
            this.a.c();
        }
        Choreographer.getInstance().postFrameCallback(this);
    }

    @Override // android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f = true;
        setPaused(this.h);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        this.n = false;
        this.f = false;
        Choreographer.getInstance().removeFrameCallback(this);
        super.onDetachedFromWindow();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        this.n = false;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        vzc vzcVar = new vzc(this, new Surface(surfaceTexture), this.d);
        this.e = vzcVar;
        tzc tzcVar = this.a;
        tzcVar.e.add(vzcVar);
        tzcVar.f = (vzc[]) tzcVar.e.toArray(new vzc[0]);
        tzcVar.c();
        setPaused(this.h);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        vzc vzcVar = this.e;
        this.e = null;
        if (vzcVar == null) {
            return true;
        }
        tzc tzcVar = this.a;
        tzcVar.getClass();
        vzcVar.c = false;
        tzcVar.e.remove(vzcVar);
        tzcVar.f = (vzc[]) tzcVar.e.toArray(new vzc[0]);
        tzcVar.b.post(new pxc(tzcVar, vzcVar, (byte) 5));
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        vzc vzcVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (this.n || (vzcVar = this.e) == null || !vzcVar.d) {
            return;
        }
        this.n = true;
        if (getParent() instanceof View) {
            ((View) getParent()).invalidate();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public void setPaused(boolean z) {
        this.h = z;
        Choreographer.getInstance().removeFrameCallback(this);
        if (this.f && !z) {
            Choreographer.getInstance().postFrameCallback(this);
            return;
        }
        vzc vzcVar = this.e;
        if (vzcVar != null) {
            vzcVar.e = null;
            this.a.c();
        }
    }
}
