// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class zwc extends wzc {
    public final /* synthetic */ byte E = 0;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zwc(l1d l1dVar, Context context, unc uncVar) {
        super(context, uncVar, 0);
        this.F = l1dVar;
    }

    @Override // wzc
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                axc axcVar = (axc) obj;
                axcVar.o = true;
                setPaused(true);
                setVisibility(8);
                axcVar.a.invalidate();
                break;
            default:
                setPaused(true);
                setVisibility(8);
                ((l1d) obj).a.setVisibility(0);
                break;
        }
    }

    @Override // wzc, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((l1d) this.F).a;
                super.onSurfaceTextureUpdated(surfaceTexture);
                if (this.n && imageView.getVisibility() == 0) {
                    imageView.setVisibility(4);
                    break;
                }
                break;
            default:
                super.onSurfaceTextureUpdated(surfaceTexture);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zwc(axc axcVar, Context context, vwc vwcVar) {
        super(context, vwcVar, 2);
        this.F = axcVar;
    }
}
