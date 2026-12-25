// default package

import android.graphics.drawable.Animatable;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class vo extends qde {
    public final /* synthetic */ byte a;
    public final Animatable b;

    public /* synthetic */ vo(Animatable animatable, byte b) {
        this.a = b;
        this.b = animatable;
    }

    @Override // qde
    public final void c() {
        switch (this.a) {
            case 0:
                this.b.start();
                break;
            default:
                ((op) this.b).start();
                break;
        }
    }

    @Override // qde
    public final void d() {
        switch (this.a) {
            case 0:
                this.b.stop();
                break;
            default:
                ((op) this.b).stop();
                break;
        }
    }
}
