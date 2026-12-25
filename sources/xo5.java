// default package

import android.content.Context;
import android.view.View;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class xo5 extends plb {
    public final /* synthetic */ byte O;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xo5(Context context, View view, int i, z6c z6cVar, byte b) {
        super(context, view, i, z6cVar);
        this.O = b;
    }

    @Override // plb, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        switch (this.O) {
            case 0:
                super.onAttachedToWindow();
                this.b.getImageReceiver().v0(false);
                break;
            case 1:
                super.onAttachedToWindow();
                this.b.getImageReceiver().v0(false);
                break;
            default:
                super.onAttachedToWindow();
                break;
        }
    }

    @Override // plb, android.view.View
    public final void setVisibility(int i) {
        switch (this.O) {
            case 2:
                super.setVisibility(i);
                if (i != 0) {
                    e(false, false);
                    break;
                }
                break;
            default:
                super.setVisibility(i);
                break;
        }
    }
}
