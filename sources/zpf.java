// default package

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.widget.ImageView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class zpf extends vsf {
    public final /* synthetic */ byte H = 0;
    public final /* synthetic */ Object I;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zpf(nuf nufVar, Context context, zff zffVar) {
        super(context, zffVar, 0);
        this.I = nufVar;
    }

    @Override // vsf
    public final void a() {
        byte b = this.H;
        Object obj = this.I;
        switch (b) {
            case 0:
                aqf aqfVar = (aqf) obj;
                aqfVar.o = true;
                setPaused(true);
                setVisibility(8);
                aqfVar.a.invalidate();
                break;
            default:
                setPaused(true);
                setVisibility(8);
                ((nuf) obj).a.setVisibility(0);
                break;
        }
    }

    @Override // vsf, android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        switch (this.H) {
            case 1:
                ImageView imageView = ((nuf) this.I).a;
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
    public zpf(aqf aqfVar, Context context, wpf wpfVar) {
        super(context, wpfVar, 2);
        this.I = aqfVar;
    }
}
