// default package

import android.content.Context;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yrc extends wu8 {
    public final /* synthetic */ esc W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yrc(esc escVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = escVar;
    }

    @Override // wu8
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        esc escVar = this.W;
        escVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], escVar.Z.getMeasuredWidth()};
    }
}
