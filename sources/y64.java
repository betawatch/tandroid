// default package

import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.TextureView;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class y64 implements ujc, o30, SurfaceHolder.Callback, TextureView.SurfaceTextureListener {
    public final /* synthetic */ d74 a;

    public y64(d74 d74Var) {
        this.a = d74Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        d74 d74Var = this.a;
        ze2 ze2Var = d74Var.s0;
        if (ze2Var != null) {
            ze2Var.execute(new cq1((Object) this, (Object) surfaceTexture, i, i2, (byte) 5));
            return;
        }
        Surface surface = new Surface(surfaceTexture);
        d74Var.q1(surface);
        d74Var.U = surface;
        d74Var.f1(i, i2);
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        d74 d74Var = this.a;
        ArrayList arrayList = d74Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            if (((jjc) ((bjc) obj)).K.onSurfaceDestroyed(surfaceTexture)) {
                return false;
            }
        }
        ze2 ze2Var = d74Var.s0;
        if (ze2Var != null) {
            ze2Var.execute(new xw3(this, surfaceTexture));
            return true;
        }
        d74Var.q1(null);
        d74Var.f1(0, 0);
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        d74 d74Var = this.a;
        ze2 ze2Var = d74Var.s0;
        if (ze2Var != null) {
            ze2Var.execute(new at(this, surfaceTexture, i, i2));
        } else {
            d74Var.f1(i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        d74 d74Var = this.a;
        ze2 ze2Var = d74Var.s0;
        if (ze2Var != null) {
            ze2Var.execute(new hy3(this, surfaceTexture, (byte) 10));
            return;
        }
        ArrayList arrayList = d74Var.t0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((jjc) ((bjc) obj)).K.onSurfaceTextureUpdated(surfaceTexture);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        this.a.f1(i2, i3);
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        d74 d74Var = this.a;
        if (d74Var.W) {
            d74Var.q1(surfaceHolder.getSurface());
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        d74 d74Var = this.a;
        if (d74Var.W) {
            d74Var.q1(null);
        }
        d74Var.f1(0, 0);
    }
}
