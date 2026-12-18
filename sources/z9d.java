// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class z9d extends ucd {
    public final /* synthetic */ byte H = 0;
    public final /* synthetic */ Object I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z9d(led ledVar, Context context, m6d m6dVar) {
        super(context, m6dVar, 0);
        this.I = ledVar;
    }

    @Override // ucd
    public final void a() {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 0:
                aad aadVar = (aad) obj;
                aadVar.o = true;
                setPaused(true);
                setVisibility(8);
                aadVar.a.invalidate();
                break;
            default:
                setPaused(true);
                setVisibility(8);
                ((led) obj).a.setVisibility(0);
                break;
        }
    }

    @Override // ucd, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.H) {
            case 1:
                ImageView imageView = ((led) this.I).a;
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
    public z9d(aad aadVar, Context context, w9d w9dVar) {
        super(context, w9dVar, 2);
        this.I = aadVar;
    }
}
