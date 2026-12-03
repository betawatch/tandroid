// default package

import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Choreographer;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class xxc extends TextureView implements TextureView.SurfaceTextureListener, Choreographer.FrameCallback {
    public static final uxc[] y = new uxc[3];
    public final uxc a;
    public final Rect b;
    public final Runnable c;
    public final short d;
    public wxc e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public float s;
    public boolean w;
    public boolean x;

    public xxc(Context context, Runnable runnable, int i) {
        super(context);
        this.b = new Rect();
        this.h = true;
        this.c = runnable;
        uxc[] uxcVarArr = y;
        if (uxcVarArr[i] == null) {
            uxcVarArr[i] = new uxc(context.getApplicationContext(), i);
        }
        uxc uxcVar = uxcVarArr[i];
        this.a = uxcVar;
        uxcVar.getClass();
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
            this.e.e = z ? new vxc(this.r, this.s, this.w, this.x) : null;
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
        wxc wxcVar = new wxc(this, new Surface(surfaceTexture), this.d);
        this.e = wxcVar;
        uxc uxcVar = this.a;
        uxcVar.e.add(wxcVar);
        uxcVar.f = (wxc[]) uxcVar.e.toArray(new wxc[0]);
        uxcVar.c();
        setPaused(this.h);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        this.n = false;
        wxc wxcVar = this.e;
        this.e = null;
        if (wxcVar == null) {
            return true;
        }
        uxc uxcVar = this.a;
        uxcVar.getClass();
        wxcVar.c = false;
        uxcVar.e.remove(wxcVar);
        uxcVar.f = (wxc[]) uxcVar.e.toArray(new wxc[0]);
        uxcVar.b.post(new imc(uxcVar, wxcVar, (byte) 24));
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
    }

    public void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        wxc wxcVar;
        short s = this.d;
        surfaceTexture.setDefaultBufferSize(s, s);
        if (this.n || (wxcVar = this.e) == null || !wxcVar.d) {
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
        wxc wxcVar = this.e;
        if (wxcVar != null) {
            wxcVar.e = null;
            this.a.c();
        }
    }
}
