// default package

import android.content.Context;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class y53 extends r63 {
    public final /* synthetic */ byte Q;
    public final /* synthetic */ FrameLayout R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y53(FrameLayout frameLayout, Context context, byte b) {
        super(context);
        this.Q = b;
        this.R = frameLayout;
    }

    @Override // r63
    public final int getCurrentHeight() {
        int currentHeight;
        int currentHeight2;
        byte b = this.Q;
        FrameLayout frameLayout = this.R;
        switch (b) {
            case 0:
                currentHeight = ((b63) frameLayout).getCurrentHeight();
                return currentHeight;
            default:
                currentHeight2 = ((g63) frameLayout).getCurrentHeight();
                return currentHeight2;
        }
    }

    @Override // r63
    public final int getCurrentWidth() {
        int currentWidth;
        int currentWidth2;
        byte b = this.Q;
        FrameLayout frameLayout = this.R;
        switch (b) {
            case 0:
                currentWidth = ((b63) frameLayout).getCurrentWidth();
                return currentWidth;
            default:
                currentWidth2 = ((g63) frameLayout).getCurrentWidth();
                return currentWidth2;
        }
    }
}
