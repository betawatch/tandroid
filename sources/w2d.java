// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final class w2d extends s5d {
    public final /* synthetic */ byte E = 1;
    public final /* synthetic */ Object F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2d(j7d j7dVar, Context context, j6d j6dVar) {
        super(context, j6dVar, 0);
        this.F = j7dVar;
    }

    @Override // s5d
    public final void a() {
        byte b = this.E;
        Object obj = this.F;
        switch (b) {
            case 0:
                x2d x2dVar = (x2d) obj;
                x2dVar.o = true;
                setPaused(true);
                setVisibility(8);
                x2dVar.a.invalidate();
                break;
            default:
                setPaused(true);
                setVisibility(8);
                ((j7d) obj).a.setVisibility(0);
                break;
        }
    }

    @Override // s5d, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.E) {
            case 1:
                ImageView imageView = ((j7d) this.F).a;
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
    public w2d(x2d x2dVar, Context context, t2d t2dVar) {
        super(context, t2dVar, 2);
        this.F = x2dVar;
    }
}
