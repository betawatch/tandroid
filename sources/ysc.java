// default package

import android.content.Context;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ysc extends hw8 {
    public final /* synthetic */ etc W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ysc(etc etcVar, Context context, float f, float f2) {
        super(context, f, f2);
        this.W = etcVar;
    }

    @Override // hw8
    public final int[] getFloatingViewLocation() {
        int[] iArr = new int[2];
        etc etcVar = this.W;
        etcVar.Z.getLocationOnScreen(iArr);
        return new int[]{iArr[0], iArr[1], etcVar.Z.getMeasuredWidth()};
    }
}
