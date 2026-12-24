// default package

import android.graphics.drawable.Animatable;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class vo extends uee {
    public final /* synthetic */ byte a;
    public final Animatable b;

    public /* synthetic */ vo(Animatable animatable, byte b) {
        this.a = b;
        this.b = animatable;
    }

    @Override // uee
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

    @Override // uee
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
