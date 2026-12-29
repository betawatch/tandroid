// default package

import android.content.Context;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zc4 extends ly4 {
    public final /* synthetic */ byte m0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc4(yv8 yv8Var, Context context, int i, int i2, Context context2) {
        super(context, i, i2);
        this.m0 = (byte) 4;
    }

    @Override // ly4
    public final void g() {
        switch (this.m0) {
            case 4:
                boolean z = z21.a;
                break;
        }
    }

    @Override // ly4
    public final void n() {
        switch (this.m0) {
            case 5:
                break;
            default:
                super.n();
                break;
        }
    }

    @Override // ly4, android.view.TextureView, android.view.View
    public final void onAttachedToWindow() {
        switch (this.m0) {
            case 0:
                super.onAttachedToWindow();
                setPaused(false);
                break;
            case 1:
                super.onAttachedToWindow();
                setPaused(false);
                break;
            case 2:
                super.onAttachedToWindow();
                setPaused(false);
                break;
            case 3:
                super.onAttachedToWindow();
                setPaused(false);
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // ly4, android.view.View
    public final void onDetachedFromWindow() {
        switch (this.m0) {
            case 0:
                super.onDetachedFromWindow();
                setPaused(true);
                break;
            case 1:
                super.onDetachedFromWindow();
                setPaused(true);
                break;
            case 2:
                super.onDetachedFromWindow();
                setPaused(true);
                break;
            case 3:
                super.onDetachedFromWindow();
                setPaused(true);
                break;
            default:
                super.onDetachedFromWindow();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zc4(Context context, int i, int i2, byte b) {
        super(context, i, i2);
        this.m0 = b;
    }

    private final void p() {
    }
}
