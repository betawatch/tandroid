// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract class yvc extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final vvc[] y = new vvc[3];
    public final vvc a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public xvc e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public yvc(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        vvc[] vvcVarArr = y;
        if (vvcVarArr[i] == null) {
            vvcVarArr[i] = new vvc(context.getApplicationContext(), i);
        }
        vvc vvcVar = vvcVarArr[i];
        this.a = vvcVar;
        vvcVar.getClass();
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
            this.e.e = z ? new wvc(this.r, this.s, this.w, this.x) : null;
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
        xvc xvcVar = new xvc(this, new Surface(surfaceTexture), this.d);
        this.e = xvcVar;
        vvc vvcVar = this.a;
        vvcVar.e.add(xvcVar);
        vvcVar.f = (xvc[]) vvcVar.e.toArray(new xvc[0]);
        vvcVar.c();
        setPaused(this.h);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        xvc xvcVar = this.e;
        this.e = null;
        if (xvcVar == null) {
            return true;
        }
        vvc vvcVar = this.a;
        vvcVar.getClass();
        xvcVar.c = false;
        vvcVar.e.remove(xvcVar);
        vvcVar.f = (xvc[]) vvcVar.e.toArray(new xvc[0]);
        vvcVar.b.post(new nnc(vvcVar, xvcVar, (byte) 23));
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
    }

    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        xvc xvcVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (this.n || (xvcVar = this.e) == null || !xvcVar.d) {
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
        xvc xvcVar = this.e;
        if (xvcVar != null) {
            xvcVar.e = null;
            this.a.c();
        }
    }
}
